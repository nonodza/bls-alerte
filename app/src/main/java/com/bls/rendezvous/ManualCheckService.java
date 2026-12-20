package com.bls.rendezvous;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.RemoteViews;

import androidx.annotation.Nullable;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.HashMap;
import java.util.Map;

public class ManualCheckService extends Service {

    public static final String ACTION_START =
            "com.bls.rendezvous.MANUAL_CHECK_START";

    public static final String ACTION_CANCEL =
            "com.bls.rendezvous.MANUAL_CHECK_CANCEL";

    public static final String ACTION_DISMISS =
            "com.bls.rendezvous.MANUAL_CHECK_DISMISS";

    public static final String PREFS_NAME =
            "manual_check_results";

    public static final String KEY_STATUS = "status";
    public static final String KEY_MESSAGE = "message";
    public static final String KEY_DURATION = "duration";
    public static final String KEY_FINISHED = "finished";
    public static final String KEY_START_BLOCKED = "start_blocked";

    private static final String CHANNEL_ID =
            "manual_check_channel_v3";

    private static final int NOTIFICATION_ID = 2001;

    // Minimum time before showing final notification
    private static final long MIN_PROGRESS_TIME = 15000L;

    private final Handler mainHandler =
            new Handler(Looper.getMainLooper());

    private volatile boolean cancelled = false;

    public static volatile boolean isRunning = false;

    private String selectedCountry = "Unknown country";

    private Thread checkThread;

    private String progressMessage = "";

    private long progressStartTime = 0L;

    private int pulseFrameIndex = 0;

    private boolean pulseExpanded = false;

    private boolean pulseStarted = false;

    private final int[] pulseFrames = {
            R.drawable.notification_pulse_ring_1,
            R.drawable.notification_pulse_ring_2,
            R.drawable.notification_pulse_ring_3,
            R.drawable.notification_pulse_ring_4
    };


    // =====================================================
    // PULSE ANIMATION
    // =====================================================

    private final Runnable pulseRunnable = new Runnable() {

        @Override
        public void run() {

            if (cancelled || !isRunning || !pulseStarted) {
                return;
            }

            pulseFrameIndex =
                    (pulseFrameIndex + 1) % pulseFrames.length;

            pulseExpanded = !pulseExpanded;

            NotificationManager manager =
                    getSystemService(NotificationManager.class);

            if (manager != null) {

                manager.notify(
                        NOTIFICATION_ID,
                        buildProgressNotification(progressMessage)
                );
            }

            mainHandler.postDelayed(this, 250);
        }
    };


    // =====================================================
    // PROGRESS TIMER
    // =====================================================

    private final Runnable progressTickerRunnable = new Runnable() {

        @Override
        public void run() {

            if (cancelled || !isRunning) {
                return;
            }

            long elapsed =
                    System.currentTimeMillis() - progressStartTime;

            // Start pulse only after 15 seconds
            if (elapsed >= MIN_PROGRESS_TIME && !pulseStarted) {

                pulseStarted = true;

                mainHandler.post(pulseRunnable);
            }

            NotificationManager manager =
                    getSystemService(NotificationManager.class);

            if (manager != null) {

                manager.notify(
                        NOTIFICATION_ID,
                        buildProgressNotification(progressMessage)
                );
            }

            mainHandler.postDelayed(this, 1000);
        }
    };


    // =====================================================
    // COUNTRY DISPLAY
    // =====================================================

    private String getCountryDisplay() {

        String value = selectedCountry;

        if (value == null || value.trim().isEmpty()) {
            return "🌍 Unknown country";
        }

        value = value.trim();

        Map<String, String[]> countries = new HashMap<>();

        countries.put("BE", new String[]{"🇧🇪", "Belgium"});
        countries.put("BELGIUM", new String[]{"🇧🇪", "Belgium"});

        countries.put("FR", new String[]{"🇫🇷", "France"});
        countries.put("FRANCE", new String[]{"🇫🇷", "France"});

        countries.put("ES", new String[]{"🇪🇸", "Spain"});
        countries.put("SPAIN", new String[]{"🇪🇸", "Spain"});

        countries.put("DE", new String[]{"🇩🇪", "Germany"});
        countries.put("GERMANY", new String[]{"🇩🇪", "Germany"});

        countries.put("IT", new String[]{"🇮🇹", "Italy"});
        countries.put("ITALY", new String[]{"🇮🇹", "Italy"});

        countries.put("NL", new String[]{"🇳🇱", "Netherlands"});
        countries.put("NETHERLANDS", new String[]{"🇳🇱", "Netherlands"});

        countries.put("PT", new String[]{"🇵🇹", "Portugal"});
        countries.put("PORTUGAL", new String[]{"🇵🇹", "Portugal"});

        countries.put("CH", new String[]{"🇨🇭", "Switzerland"});
        countries.put("SWITZERLAND", new String[]{"🇨🇭", "Switzerland"});

        countries.put("AT", new String[]{"🇦🇹", "Austria"});
        countries.put("AUSTRIA", new String[]{"🇦🇹", "Austria"});

        countries.put("GB", new String[]{"🇬🇧", "United Kingdom"});
        countries.put("UK", new String[]{"🇬🇧", "United Kingdom"});
        countries.put("UNITED KINGDOM", new String[]{"🇬🇧", "United Kingdom"});

        countries.put("US", new String[]{"🇺🇸", "United States"});
        countries.put("USA", new String[]{"🇺🇸", "United States"});
        countries.put("UNITED STATES", new String[]{"🇺🇸", "United States"});

        countries.put("CA", new String[]{"🇨🇦", "Canada"});
        countries.put("CANADA", new String[]{"🇨🇦", "Canada"});

        countries.put("AU", new String[]{"🇦🇺", "Australia"});
        countries.put("AUSTRALIA", new String[]{"🇦🇺", "Australia"});

        countries.put("DZ", new String[]{"🇩🇿", "Algeria"});
        countries.put("ALGERIA", new String[]{"🇩🇿", "Algeria"});

        countries.put("SE", new String[]{"🇸🇪", "Sweden"});
        countries.put("SWEDEN", new String[]{"🇸🇪", "Sweden"});

        countries.put("NO", new String[]{"🇳🇴", "Norway"});
        countries.put("NORWAY", new String[]{"🇳🇴", "Norway"});

        countries.put("DK", new String[]{"🇩🇰", "Denmark"});
        countries.put("DENMARK", new String[]{"🇩🇰", "Denmark"});

        countries.put("FI", new String[]{"🇫🇮", "Finland"});
        countries.put("FINLAND", new String[]{"🇫🇮", "Finland"});

        countries.put("GR", new String[]{"🇬🇷", "Greece"});
        countries.put("GREECE", new String[]{"🇬🇷", "Greece"});

        countries.put("PL", new String[]{"🇵🇱", "Poland"});
        countries.put("POLAND", new String[]{"🇵🇱", "Poland"});

        countries.put("IE", new String[]{"🇮🇪", "Ireland"});
        countries.put("IRELAND", new String[]{"🇮🇪", "Ireland"});

        countries.put("CZ", new String[]{"🇨🇿", "Czech Republic"});
        countries.put("CZECH REPUBLIC", new String[]{"🇨🇿", "Czech Republic"});

        countries.put("HU", new String[]{"🇭🇺", "Hungary"});
        countries.put("HUNGARY", new String[]{"🇭🇺", "Hungary"});

        countries.put("RO", new String[]{"🇷🇴", "Romania"});
        countries.put("ROMANIA", new String[]{"🇷🇴", "Romania"});

        countries.put("BG", new String[]{"🇧🇬", "Bulgaria"});
        countries.put("BULGARIA", new String[]{"🇧🇬", "Bulgaria"});

        countries.put("HR", new String[]{"🇭🇷", "Croatia"});
        countries.put("CROATIA", new String[]{"🇭🇷", "Croatia"});

        countries.put("SI", new String[]{"🇸🇮", "Slovenia"});
        countries.put("SLOVENIA", new String[]{"🇸🇮", "Slovenia"});

        countries.put("SK", new String[]{"🇸🇰", "Slovakia"});
        countries.put("SLOVAKIA", new String[]{"🇸🇰", "Slovakia"});

        countries.put("EE", new String[]{"🇪🇪", "Estonia"});
        countries.put("ESTONIA", new String[]{"🇪🇪", "Estonia"});

        countries.put("LV", new String[]{"🇱🇻", "Latvia"});
        countries.put("LATVIA", new String[]{"🇱🇻", "Latvia"});

        countries.put("LT", new String[]{"🇱🇹", "Lithuania"});
        countries.put("LITHUANIA", new String[]{"🇱🇹", "Lithuania"});

        countries.put("LU", new String[]{"🇱🇺", "Luxembourg"});
        countries.put("LUXEMBOURG", new String[]{"🇱🇺", "Luxembourg"});

        countries.put("MT", new String[]{"🇲🇹", "Malta"});
        countries.put("MALTA", new String[]{"🇲🇹", "Malta"});

        countries.put("CY", new String[]{"🇨🇾", "Cyprus"});
        countries.put("CYPRUS", new String[]{"🇨🇾", "Cyprus"});

        String key = value.toUpperCase(Locale.ROOT);

        String[] result = countries.get(key);

        if (result != null) {
            return result[0] + " " + result[1];
        }

        return "🌍 " + value;
    }


    // =====================================================
    // ON CREATE
    // =====================================================

    @Override
    public void onCreate() {
        super.onCreate();
        createNotificationChannel();
    }


    // =====================================================
    // ON START COMMAND
    // =====================================================

    @Override
    public int onStartCommand(
            Intent intent,
            int flags,
            int startId
    ) {

        if (intent == null) {
            stopSelf(startId);
            return START_NOT_STICKY;
        }

        String action = intent.getAction();


        // =================================================
        // DISMISS
        // =================================================

        if (ACTION_DISMISS.equals(action)) {

            cancelled = true;
            isRunning = false;

            mainHandler.removeCallbacks(pulseRunnable);
            mainHandler.removeCallbacks(progressTickerRunnable);

            NotificationManager manager =
                    getSystemService(NotificationManager.class);

            if (manager != null) {
                manager.cancel(NOTIFICATION_ID);
            }

            stopSelf(startId);

            return START_NOT_STICKY;
        }


        // =================================================
        // CANCEL
        // =================================================

        if (ACTION_CANCEL.equals(action)) {

            cancelled = true;
            isRunning = false;

            mainHandler.removeCallbacks(pulseRunnable);
            mainHandler.removeCallbacks(progressTickerRunnable);

            getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
                    .edit()
                    .putBoolean(KEY_START_BLOCKED, false)
                    .apply();

            if (checkThread != null) {
                checkThread.interrupt();
            }

            stopForeground(true);

            NotificationManager manager =
                    getSystemService(NotificationManager.class);

            if (manager != null) {
                manager.cancel(NOTIFICATION_ID);
            }

            stopSelf();

            return START_NOT_STICKY;
        }


        // =================================================
        // START
        // =================================================

        if (ACTION_START.equals(action)) {

            if (checkThread != null &&
                    checkThread.isAlive()) {
                return START_NOT_STICKY;
            }

            isRunning = true;

            String center =
                    intent.getStringExtra("center");

            if (center == null ||
                    center.trim().isEmpty()) {
                center = "Algiers";
            }

            selectedCountry =
                    intent.getStringExtra("country");

            if (selectedCountry == null ||
                    selectedCountry.trim().isEmpty()) {
                selectedCountry = "Unknown country";
            }

            cancelled = false;

            String checkingMessage =
                    "Checking appointment portal · "
                            + getCountryDisplay();

            getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
                    .edit()
                    .putBoolean(KEY_START_BLOCKED, true)
                    .apply();

            saveResult(
                    "CHECKING",
                    checkingMessage,
                    0L,
                    false
            );

            progressMessage = checkingMessage;

            progressStartTime =
                    System.currentTimeMillis();

            pulseFrameIndex = 0;
            pulseExpanded = false;
            pulseStarted = false;

            mainHandler.removeCallbacks(pulseRunnable);
            mainHandler.removeCallbacks(progressTickerRunnable);

            startForeground(
                    NOTIFICATION_ID,
                    buildProgressNotification(progressMessage)
            );

            // Start elapsed-time counter
            // Pulse will begin after 15 seconds
            mainHandler.postDelayed(
                    progressTickerRunnable,
                    1000
            );

            startManualCheck(center, startId);
        }

        return START_NOT_STICKY;
    }


    // =====================================================
    // START MANUAL CHECK
    // =====================================================

    private void startManualCheck(
            String center,
            int startId
    ) {

        final String selectedCenter = center;

        checkThread = new Thread(() -> {

            long startTime =
                    System.currentTimeMillis();

            String finalStatus;
            String finalMessage;
            long duration;

            try {

                BLSMonitor monitor =
                        new BLSMonitor();

                BLSMonitor.Result result =
                        monitor.check(selectedCenter);

                duration =
                        System.currentTimeMillis()
                                - startTime;

                if (cancelled ||
                        Thread.currentThread().isInterrupted()) {
                    return;
                }

                finalStatus =
                        result.getStatus().name();

                finalMessage =
                        result.getMessage();

                if (finalMessage == null ||
                        finalMessage.trim().isEmpty()) {
                    finalMessage = "Check finished.";
                }

            } catch (Exception e) {

                if (cancelled ||
                        Thread.currentThread().isInterrupted()) {
                    return;
                }

                duration =
                        System.currentTimeMillis()
                                - startTime;

                finalStatus = "ERROR";

                finalMessage =
                        "Appointment portal check failed. Please try again.";
            }

            if (cancelled ||
                    Thread.currentThread().isInterrupted()) {
                return;
            }

            saveResult(
                    finalStatus,
                    finalMessage,
                    duration,
                    true
            );

            final String notificationMessage =
                    "Result: "
                            + finalStatus
                            + " — "
                            + finalMessage;

            mainHandler.post(() -> {

                if (cancelled) {

                    mainHandler.removeCallbacks(pulseRunnable);
                    mainHandler.removeCallbacks(progressTickerRunnable);

                    isRunning = false;
                    return;
                }

                long elapsed =
                        System.currentTimeMillis() - progressStartTime;

                long remaining =
                        Math.max(
                                0L,
                                MIN_PROGRESS_TIME - elapsed
                        );

                mainHandler.postDelayed(() -> {

                    if (cancelled) {

                        mainHandler.removeCallbacks(pulseRunnable);
                        mainHandler.removeCallbacks(progressTickerRunnable);

                        isRunning = false;
                        return;
                    }

                    mainHandler.removeCallbacks(pulseRunnable);
                    mainHandler.removeCallbacks(progressTickerRunnable);

                    isRunning = false;

                    stopForeground(true);

                    showFinalNotification(notificationMessage);

                    checkThread = null;

                    stopSelfResult(startId);

                }, remaining);

            });

        });

        checkThread.start();
    }


    // =====================================================
    // SAVE RESULT
    // =====================================================

    private void saveResult(
            String status,
            String message,
            long duration,
            boolean finished
    ) {

        SharedPreferences prefs =
                getSharedPreferences(
                        PREFS_NAME,
                        MODE_PRIVATE
                );

        prefs.edit()
                .putString(KEY_STATUS, status)
                .putString(
                        KEY_MESSAGE,
                        message == null ? "" : message
                )
                .putLong(KEY_DURATION, duration)
                .putBoolean(KEY_FINISHED, finished)
                .apply();
    }


    // =====================================================
    // PROGRESS NOTIFICATION
    // =====================================================

    private Notification buildProgressNotification(String message) {

        Intent cancelIntent =
                new Intent(this, ManualCheckService.class);

        cancelIntent.setAction(ACTION_CANCEL);

        PendingIntent cancelPendingIntent =
                PendingIntent.getService(
                        this,
                        2002,
                        cancelIntent,
                        PendingIntent.FLAG_UPDATE_CURRENT
                                | PendingIntent.FLAG_IMMUTABLE
                );

        RemoteViews remoteViews =
                new RemoteViews(
                        getPackageName(),
                        R.layout.notification_manual_check
                );

        remoteViews.setImageViewResource(
                R.id.notification_rv,
                R.drawable.rv_premium_logo
        );

        remoteViews.setTextViewText(
                R.id.notification_title,
                "Visa Slot Tracker"
        );

        remoteViews.setTextViewText(
                R.id.notification_description,
                "Checking appointment portal"
        );

        // Elapsed time counter
        long elapsed =
                Math.max(
                        0L,
                        System.currentTimeMillis() - progressStartTime
                );

        long totalSeconds = elapsed / 1000L;

        long minutes = totalSeconds / 60L;
        long seconds = totalSeconds % 60L;

        String timerText =
                String.format(
                        Locale.getDefault(),
                        "%02d:%02d",
                        minutes,
                        seconds
                );

        remoteViews.setTextViewText(
                R.id.notification_active,
                timerText
        );

        remoteViews.setViewVisibility(
                R.id.notification_active,
                View.VISIBLE
        );

        // Pulse appears only after 15 seconds
        boolean showPulse =
                elapsed >= MIN_PROGRESS_TIME;

        // Animated light rings
        if (showPulse) {

            remoteViews.setImageViewResource(
                    R.id.notification_pulse_ring,
                    pulseFrames[pulseFrameIndex]
            );

            remoteViews.setViewVisibility(
                    R.id.notification_pulse_ring,
                    View.VISIBLE
            );

            // Small green center dot
            remoteViews.setImageViewResource(
                    R.id.notification_pulse_dot,
                    R.drawable.notification_pulse_dot
            );

            remoteViews.setInt(
                    R.id.notification_pulse_dot,
                    "setImageAlpha",
                    pulseExpanded ? 255 : 125
            );

            remoteViews.setViewVisibility(
                    R.id.notification_pulse_dot,
                    View.VISIBLE
            );

            remoteViews.setViewVisibility(
                    R.id.notification_pulse_container,
                    View.VISIBLE
            );

        } else {

            remoteViews.setViewVisibility(
                    R.id.notification_pulse_ring,
                    View.GONE
            );

            remoteViews.setViewVisibility(
                    R.id.notification_pulse_dot,
                    View.GONE
            );

            remoteViews.setViewVisibility(
                    R.id.notification_pulse_container,
                    View.GONE
            );
        }

        remoteViews.setTextViewText(
                R.id.notification_info,
                "MANUAL CHECK - IN PROGRESS · "
                        + getCountryDisplay()
        );

        Notification.Builder builder =
                new Notification.Builder(this, CHANNEL_ID);

        builder.setSmallIcon(
                        android.R.drawable.stat_notify_sync
                )
                .setCustomContentView(remoteViews)
                .setCustomBigContentView(remoteViews)
                .setCustomHeadsUpContentView(remoteViews)
                .setContentTitle("Visa Slot Tracker")
                .setContentText(message)
                .setOngoing(true)
                .setOnlyAlertOnce(true)
                .setPriority(Notification.PRIORITY_HIGH)
                .addAction(
                        android.R.drawable.ic_menu_close_clear_cancel,
                        "CANCEL",
                        cancelPendingIntent
                );

        return builder.build();
    }


    // =====================================================
    // SHOW FINAL NOTIFICATION
    // =====================================================

    private void showFinalNotification(String message) {

        NotificationManager manager =
                getSystemService(NotificationManager.class);

        if (manager == null) {
            return;
        }

        SharedPreferences prefs =
                getSharedPreferences(
                        PREFS_NAME,
                        MODE_PRIVATE
                );

        String status =
                prefs.getString(KEY_STATUS, "UNKNOWN");

        String description;

        switch (status) {

            case "WEBSITE_OK":
                description = "Appointment portal is reachable";
                break;

            case "NO_APPOINTMENT":
                description = "No appointment was detected";
                break;

            case "ACCESS_BLOCKED":
                description = "Portal access is blocked";
                break;

            case "TOO_MANY_REQUESTS":
                description = "Please wait before trying again";
                break;

            case "WEBSITE_UNAVAILABLE":
            case "SERVER_ERROR":
                description =
                        "Appointment portal is temporarily unavailable";
                break;

            case "CONNECTION_ERROR":
                description = "Check your internet connection";
                break;

            case "ERROR":
                description = "Appointment portal check failed";
                break;

            default:
                description =
                        "Your appointment portal check has finished";
                break;
        }

        String checkTime =
                new SimpleDateFormat(
                        "HH:mm:ss",
                        Locale.getDefault()
                ).format(new Date());

        SpannableStringBuilder statusInfo =
                new SpannableStringBuilder();

        int labelColor =
                Color.rgb(220, 235, 255);

        int valueColor =
                Color.rgb(0, 255, 255);

        int start = statusInfo.length();

        statusInfo.append("Last check: ");

        statusInfo.setSpan(
                new ForegroundColorSpan(labelColor),
                start,
                statusInfo.length(),
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        );

        start = statusInfo.length();

        statusInfo.append(checkTime);

        statusInfo.setSpan(
                new ForegroundColorSpan(valueColor),
                start,
                statusInfo.length(),
                Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        );

        RemoteViews remoteViews =
                new RemoteViews(
                        getPackageName(),
                        R.layout.notification_manual_check
                );

        remoteViews.setImageViewResource(
                R.id.notification_rv,
                R.drawable.rv_premium_logo
        );

        remoteViews.setTextViewText(
                R.id.notification_title,
                "Visa Slot Tracker"
        );

        remoteViews.setTextViewText(
                R.id.notification_description,
                description
        );

        // Keep final ACTIVE label
        remoteViews.setTextViewText(
                R.id.notification_active,
                "ACTIVE"
        );

        remoteViews.setViewVisibility(
                R.id.notification_active,
                View.VISIBLE
        );

        // Static glowing ring
        remoteViews.setImageViewResource(
                R.id.notification_pulse_ring,
                R.drawable.notification_pulse_ring_2
        );

        remoteViews.setViewVisibility(
                R.id.notification_pulse_ring,
                View.VISIBLE
        );

        // Static green center dot
        remoteViews.setImageViewResource(
                R.id.notification_pulse_dot,
                R.drawable.notification_pulse_dot
        );

        remoteViews.setInt(
                R.id.notification_pulse_dot,
                "setImageAlpha",
                255
        );

        remoteViews.setViewVisibility(
                R.id.notification_pulse_dot,
                View.VISIBLE
        );

        remoteViews.setViewVisibility(
                R.id.notification_pulse_container,
                View.VISIBLE
        );

        remoteViews.setTextViewText(
                R.id.notification_info,
                statusInfo
        );

        // Open selected country portal when tapped
        String portalUrl =
                MainActivity.getVisaPortalUrl(selectedCountry);

        if (portalUrl == null || portalUrl.trim().isEmpty()) {
            portalUrl = "https://www.google.com";
        }

        Intent openIntent =
                new Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse(portalUrl)
                );

        PendingIntent openPendingIntent =
                PendingIntent.getActivity(
                        this,
                        2010,
                        openIntent,
                        PendingIntent.FLAG_UPDATE_CURRENT
                                | PendingIntent.FLAG_IMMUTABLE
                );

        Notification notification =
                new Notification.Builder(this, CHANNEL_ID)
                        .setSmallIcon(
                                android.R.drawable.stat_notify_sync
                        )
                        .setCustomContentView(remoteViews)
                        .setCustomBigContentView(remoteViews)
                        .setCustomHeadsUpContentView(remoteViews)
                        .setContentTitle("Visa Slot Tracker")
                        .setContentText(
                                description + " · " + getCountryDisplay()
                        )
                        .setContentIntent(openPendingIntent)
                        .setAutoCancel(true)
                        .setOngoing(false)
                        .setOnlyAlertOnce(true)
                        .setPriority(Notification.PRIORITY_HIGH)
                        .build();

        manager.notify(
                NOTIFICATION_ID,
                notification
        );
    }


    // =====================================================
    // NOTIFICATION CHANNEL
    // =====================================================

    private void createNotificationChannel() {

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {

            NotificationChannel channel =
                    new NotificationChannel(
                            CHANNEL_ID,
                            "Appointment Availability",
                            NotificationManager.IMPORTANCE_HIGH
                    );

            channel.setDescription(
                    "Progress and results of an appointment portal check"
            );

            NotificationManager manager =
                    getSystemService(NotificationManager.class);

            if (manager != null) {
                manager.createNotificationChannel(channel);
            }
        }
    }


    // =====================================================
    // ON DESTROY
    // =====================================================

    @Override
    public void onDestroy() {

        android.util.Log.d(
                "MANUAL_CHECK",
                "onDestroy called | isRunning=" + isRunning
        );

        cancelled = true;

        mainHandler.removeCallbacks(pulseRunnable);
        mainHandler.removeCallbacks(progressTickerRunnable);

        SharedPreferences prefs =
                getSharedPreferences(
                        PREFS_NAME,
                        MODE_PRIVATE
                );

        boolean finished =
                prefs.getBoolean(KEY_FINISHED, true);

        if (!finished) {

            saveResult(
                    "CANCELLED",
                    "Manual check was interrupted.",
                    0L,
                    true
            );
        }

        isRunning = false;

        if (checkThread != null) {
            checkThread.interrupt();
        }

        mainHandler.removeCallbacksAndMessages(null);

        super.onDestroy();
    }


    // =====================================================
    // BIND
    // =====================================================

    @Nullable
    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
}
