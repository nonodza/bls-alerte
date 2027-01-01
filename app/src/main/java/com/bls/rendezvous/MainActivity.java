package com.bls.rendezvous;

import android.app.Activity;
import android.app.AlertDialog;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;

import android.os.Bundle;
import android.os.Handler;
import android.os.Build;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.view.MotionEvent;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PixelFormat;
import android.graphics.PorterDuff;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;

import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;

import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.Space;
import android.graphics.SweepGradient;
import android.widget.PopupWindow;
import android.widget.TextView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;
import android.widget.FrameLayout;

import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.ContextCompat;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.widget.EditText;
import android.widget.ListView;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import java.util.Map;
import java.util.HashMap;
import java.util.Locale;
import android.net.Uri;
import android.app.Dialog;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.widget.Switch;

public class MainActivity extends Activity {

    private final int NAVY = Color.rgb(25, 35, 70);
    private final int BLUE = Color.rgb(55, 105, 205);
    private final int PURPLE = Color.rgb(58, 35, 125);
    private final int CYAN = Color.rgb(45, 185, 205);
    private final int GREEN = Color.rgb(35, 175, 105);
    private final int GRAY = Color.rgb(105, 120, 145);
    private final int LIGHT = Color.rgb(245, 248, 253);
    private final int WHITE = Color.WHITE;
    private android.content.BroadcastReceiver monitoringStateReceiver;
    private LinearLayout root;

   // =========================================================
// PAGE NAVIGATION
// =========================================================

private String currentPage = "HOME";

private String selectedWilaya = "";
private String selectedCenter = "";
private String selectedCountry = "";
private TextView availabilityCountry;
private String selectedCategory = "";

private TextView appointmentWilayaValue;
private TextView appointmentWilayaHint;
private TextView appointmentCenterValue;
private TextView appointmentCenterHint;
    
    // =========================================================
    // CREATE
    // =========================================================

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        Window window = getWindow();

        window.setStatusBarColor(
                Color.parseColor("#0A1E3C")
        );

        window.setNavigationBarColor(
                Color.WHITE
        );

        showSplash();
    // =====================================================
    // MONITORING STATE RECEIVER
    // =====================================================

    monitoringStateReceiver =
            new android.content.BroadcastReceiver() {

        @Override
        public void onReceive(
                android.content.Context context,
                Intent intent
        ) {

            if (intent != null &&
                    AppointmentMonitoringService.ACTION_MONITORING_STATE_CHANGED
                            .equals(intent.getAction())) {

                if ("MY_APPLICATIONS".equals(currentPage)) {
                    showMyApplications();
                }
            }
        }
    };

    android.content.IntentFilter monitoringFilter =
            new android.content.IntentFilter(
                    AppointmentMonitoringService.ACTION_MONITORING_STATE_CHANGED
            );

    if (Build.VERSION.SDK_INT >= 33) {

        registerReceiver(
                monitoringStateReceiver,
                monitoringFilter,
                android.content.Context.RECEIVER_NOT_EXPORTED
        );

    } else {

        registerReceiver(
                monitoringStateReceiver,
                monitoringFilter
        );
    }
}  
    
    // =========================================================
    // SPLASH
    // =========================================================


private void showSplash() {
getWindow().addFlags(android.view.WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS);
getWindow().setStatusBarColor(android.graphics.Color.TRANSPARENT);
    android.widget.FrameLayout splash =
            new android.widget.FrameLayout(this);

    splash.setBackgroundResource(
            R.drawable.rv_background
    );

    android.widget.LinearLayout logoContainer =
            new android.widget.LinearLayout(this);

    logoContainer.setOrientation(
            android.widget.LinearLayout.VERTICAL
    );

    logoContainer.setGravity(
            android.view.Gravity.CENTER
    );

    android.widget.FrameLayout logoCircle =
            new android.widget.FrameLayout(this);

    android.view.View ringView =
            new android.view.View(this) {

        private final android.graphics.Paint paint =
                new android.graphics.Paint(
                        android.graphics.Paint.ANTI_ALIAS_FLAG
                );

        @Override
        protected void onDraw(android.graphics.Canvas canvas) {

            super.onDraw(canvas);

            float cx = getWidth() / 2f;
            float cy = getHeight() / 2f;

            float radius =
                    Math.min(cx, cy) - dp(5);

            android.graphics.RectF oval =
                    new android.graphics.RectF(
                            cx - radius,
                            cy - radius,
                            cx + radius,
                            cy + radius
                    );

            paint.setStyle(
                    android.graphics.Paint.Style.STROKE
            );

            paint.setStrokeWidth(dp(3));

            paint.setStrokeCap(
                    android.graphics.Paint.Cap.ROUND
            );

            int[] colors = {
                    android.graphics.Color.TRANSPARENT,
                    android.graphics.Color.rgb(20, 100, 180),
                    android.graphics.Color.rgb(40, 230, 255),
                    android.graphics.Color.WHITE,
                    android.graphics.Color.rgb(25, 150, 230),
                    android.graphics.Color.TRANSPARENT
            };

            float[] positions = {
                    0f, 0.20f, 0.42f,
                    0.48f, 0.72f, 1f
            };

            android.graphics.SweepGradient gradient =
                    new android.graphics.SweepGradient(
                            cx,
                            cy,
                            colors,
                            positions
                    );

            paint.setShader(gradient);

            paint.setShadowLayer(
                    dp(9),
                    0,
                    0,
                    android.graphics.Color.rgb(25, 200, 255)
            );

            canvas.drawOval(oval, paint);

            paint.clearShadowLayer();
            paint.setShader(null);
        }
    };

    ringView.setLayerType(
            android.view.View.LAYER_TYPE_SOFTWARE,
            null
    );

    android.widget.FrameLayout.LayoutParams ringParams =
            new android.widget.FrameLayout.LayoutParams(
                    -1,
                    -1
            );

    logoCircle.addView(
            ringView,
            ringParams
    );

    android.widget.TextView rv =
            new android.widget.TextView(this);

    rv.setText("RV");
    rv.setTextSize(72);
    rv.setTextColor(
            android.graphics.Color.WHITE
    );

    rv.setTypeface(
            android.graphics.Typeface.create(
                    "sans-serif-black",
                    android.graphics.Typeface.NORMAL
            )
    );

    rv.setLetterSpacing(0.03f);

    rv.setGravity(
            android.view.Gravity.CENTER
    );

    rv.setShadowLayer(
            dp(9),
            0,
            0,
            android.graphics.Color.rgb(30, 200, 255)
    );

    android.widget.FrameLayout.LayoutParams rvParams =
            new android.widget.FrameLayout.LayoutParams(
                    -1,
                    -1
            );

    logoCircle.addView(
            rv,
            rvParams
    );

    logoContainer.addView(
            logoCircle,
            new android.widget.LinearLayout.LayoutParams(
                    dp(190),
                    dp(190)
            )
    );

    // =========================================
    // INTERNATIONAL
    // =========================================

    final String word = "INTERNATIONAL";

    android.widget.TextView international =
            new android.widget.TextView(this);

    international.setText(word);
    international.setTextSize(13);

    international.setTextColor(
            android.graphics.Color.rgb(220, 240, 255)
    );

    international.setGravity(
            android.view.Gravity.CENTER
    );

    international.setLetterSpacing(0.18f);

    android.widget.LinearLayout.LayoutParams internationalParams =
            new android.widget.LinearLayout.LayoutParams(
                    -1,
                    -2
            );

    internationalParams.topMargin = dp(22);

    logoContainer.addView(
            international,
            internationalParams
    );

    // =========================================
    // LETTER BY LETTER NEON EFFECT
    // =========================================

    android.os.Handler letterGlowHandler =
            new android.os.Handler(
                    android.os.Looper.getMainLooper()
            );

    final int[] letterIndex = {0};

    final Runnable[] letterGlow = new Runnable[1];

    letterGlow[0] = () -> {

        android.text.SpannableString effect =
                new android.text.SpannableString(word);

        effect.setSpan(
                new android.text.style.ForegroundColorSpan(
                        android.graphics.Color.rgb(220, 240, 255)
                ),
                0,
                word.length(),
                android.text.Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        );

        int current = letterIndex[0];

        effect.setSpan(
                new android.text.style.ForegroundColorSpan(
                        android.graphics.Color.rgb(40, 220, 255)
                ),
                current,
                current + 1,
                android.text.Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        );

        effect.setSpan(
                new android.text.style.RelativeSizeSpan(1.12f),
                current,
                current + 1,
                android.text.Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
        );

        international.setText(effect);

        letterIndex[0]++;

        if (letterIndex[0] >= word.length()) {
            letterIndex[0] = 0;
        }

        letterGlowHandler.postDelayed(
                letterGlow[0],
                110
        );
    };

    android.widget.FrameLayout.LayoutParams logoParams =
            new android.widget.FrameLayout.LayoutParams(
                    -1,
                    -2,
                    android.view.Gravity.CENTER
            );

    splash.addView(
            logoContainer,
            logoParams
    );

    setContentView(splash);

    // =========================================
    // INITIAL STATES
    // =========================================

    ringView.setAlpha(0f);

    rv.setAlpha(0f);
    rv.setScaleX(0.15f);
    rv.setScaleY(0.15f);

    international.setAlpha(0f);
    international.setTranslationY(dp(12));

    // =========================================
    // SHOW RING
    // =========================================

    ringView.animate()
            .alpha(1f)
            .setDuration(550)
            .start();

    new android.os.Handler(
            android.os.Looper.getMainLooper()
    ).postDelayed(() -> {

        // =====================================
        // RV ZOOM ANIMATION
        // =====================================

        rv.animate()
                .alpha(1f)
                .scaleX(1f)
                .scaleY(1f)
                .setDuration(750)
                .setInterpolator(
                        new android.view.animation.DecelerateInterpolator()
                )
                .start();

        // =====================================
        // RING ROTATION
        // =====================================

        android.animation.ObjectAnimator ringRotation =
                android.animation.ObjectAnimator.ofFloat(
                        ringView,
                        "rotation",
                        0f,
                        360f
                );

        ringRotation.setDuration(2200);

        ringRotation.setRepeatCount(
                android.animation.ValueAnimator.INFINITE
        );

        ringRotation.setInterpolator(
                new android.view.animation.LinearInterpolator()
        );

        ringRotation.start();

        // =====================================
        // SHOW INTERNATIONAL
        // =====================================

        new android.os.Handler(
                android.os.Looper.getMainLooper()
        ).postDelayed(() -> {

            international.animate()
                    .alpha(1f)
                    .translationY(0)
                    .setDuration(650)
                    .setInterpolator(
                            new android.view.animation.DecelerateInterpolator()
                    )
                    .withEndAction(() -> {

                        letterGlowHandler.post(
                                letterGlow[0]
                        );

                    })
                    .start();

        }, 850);

        // =====================================
        // EXIT SPLASH
        // =====================================

        new android.os.Handler(
                android.os.Looper.getMainLooper()
        ).postDelayed(() -> {

            letterGlowHandler.removeCallbacks(
                    letterGlow[0]
            );

            splash.animate()
                    .alpha(0f)
                    .setDuration(450)
                    .withEndAction(() -> {

                        ringRotation.cancel();
                        showHome();

                    })
                    .start();

        }, 3650);

    }, 550);
}

          
// =====================================================
// MAIN APP SHELL
// =====================================================

private LinearLayout mainShell;
private FrameLayout mainContent;
private LinearLayout bottomNavigation;
    
// =========================================================  
// HOME  
// =========================================================  

private void showHome() {  
getWindow().clearFlags(android.view.WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS);
getWindow().setStatusBarColor(android.graphics.Color.parseColor("#0A1E3C"));
    currentPage = "HOME";  

    root =  
            new LinearLayout(this);  

    root.setOrientation(  
            LinearLayout.VERTICAL  
    );  

  // =====================================================
// RV MAIN BACKGROUND
// =====================================================

android.graphics.drawable.Drawable background =
        getDrawable(R.drawable.rv_background_main);

// =====================================================
// MAIN SHELL
// =====================================================

mainShell =
        new LinearLayout(this);

mainShell.setOrientation(
        LinearLayout.VERTICAL
);

mainShell.setBackground(
        background
);

mainContent =
        new FrameLayout(this);

mainShell.addView(
        mainContent,
        new LinearLayout.LayoutParams(
                -1,
                0,
                1f
        )
);

mainContent.addView(
        root,
        new FrameLayout.LayoutParams(
                -1,
                -1
        )
);

setContentView(mainShell);
   
// =====================================================
// HEADER
// =====================================================

LinearLayout header =
        new LinearLayout(this);

header.setOrientation(
        LinearLayout.HORIZONTAL
);

header.setGravity(
        Gravity.CENTER_VERTICAL
);

header.setPadding(
        dp(6),
        dp(4),
        dp(6),
        dp(4)
);
GradientDrawable headerBg = new GradientDrawable();
headerBg.setShape(GradientDrawable.RECTANGLE);
headerBg.setColor(Color.parseColor("#0A1E3C"));
headerBg.setCornerRadius(0f);
header.setBackground(headerBg);
// =====================================================
// MENU
// =====================================================

ImageView menuIcon =
        new ImageView(this);

menuIcon.setImageResource(
        R.drawable.ic_menu
);
menuIcon.setColorFilter(
        Color.parseColor("#4FC3F7"),
        PorterDuff.Mode.SRC_IN
);
menuIcon.setPadding(
        dp(8),
        dp(8),
        dp(8),
        dp(8)
);

menuIcon.setOnClickListener(
        v -> showMainMenu()
);

header.addView(
        menuIcon,
        new LinearLayout.LayoutParams(
                dp(42),
                dp(42)
        )
);

// =====================================================
// NOTIFICATION AREA
// =====================================================

FrameLayout notificationContainer =
        new FrameLayout(this);

notificationContainer.setClipChildren(
        false
);

notificationContainer.setClipToPadding(
        false
);


// =====================================================
// HEADER SPACER
// =====================================================

android.widget.Space headerSpacer =
        new android.widget.Space(this);

header.addView(
        headerSpacer,
        new LinearLayout.LayoutParams(
                0,
                1,
                1
        )
);


// =====================================================
// NOTIFICATION AREA
// =====================================================

header.addView(
        notificationContainer,
        new LinearLayout.LayoutParams(
                dp(42),
                dp(42)
        )
);

// =====================================================
// BELL - PREMIUM BLUE GLOW
// =====================================================
FrameLayout bellWrapper = new FrameLayout(this);

// =====================================================
// BELL PREMIUM BACKGROUND
// =====================================================
GradientDrawable bellBackground = new GradientDrawable();
bellBackground.setShape(GradientDrawable.OVAL);
bellBackground.setColor(Color.parseColor("#1A0B2A4A"));
bellBackground.setStroke(dp(1), Color.parseColor("#334FC3F7"));
bellWrapper.setBackground(bellBackground);
bellWrapper.setClipChildren(false);
bellWrapper.setClipToPadding(false);

// =====================================================
// MAIN BELL
// =====================================================
ImageView bell = new ImageView(this);
bell.setImageResource(R.drawable.ic_bell_outline_blue);
bell.setColorFilter(Color.parseColor("#4FC3F7"), PorterDuff.Mode.SRC_IN);
bell.setPadding(dp(8), dp(8), dp(8), dp(8));

FrameLayout.LayoutParams bellParams = new FrameLayout.LayoutParams(dp(42), dp(42), Gravity.CENTER);
bellWrapper.addView(bell, bellParams);


// =====================================================
// CLICK - NOTIFICATIONS POPUP
// =====================================================

bellWrapper.setOnClickListener(
        v -> {

            View popupView =
                    getLayoutInflater().inflate(
                            R.layout.bottomsheet_notifications_empty,
                            null
                    );

            PopupWindow notificationPopup =
                    new PopupWindow(
                            popupView,
                            dp(310),
                            dp(170),
                            true
                    );

            notificationPopup.setBackgroundDrawable(
                    new android.graphics.drawable.ColorDrawable(
                            Color.TRANSPARENT
                    )
            );

            notificationPopup.setOutsideTouchable(true);
            notificationPopup.setFocusable(true);
            notificationPopup.setElevation(dp(12));


            // =================================================
            // SHOW POPUP UNDER BELL
            // =================================================

            notificationPopup.showAsDropDown(
                    bellWrapper,
                    -dp(265),
                    dp(8)
            );


            // =================================================
            // BELL CLICK ANIMATION
            // =================================================

            bell.animate()
                    .scaleX(0.90f)
                    .scaleY(0.90f)
                    .setDuration(100)
                    .withEndAction(() ->
                            bell.animate()
                                    .scaleX(1f)
                                    .scaleY(1f)
                                    .setDuration(120)
                                    .start()
                    )
                    .start();
        }
);

// =====================================================
// ADD TO HEADER
// =====================================================

notificationContainer.addView(
        bellWrapper,
        new FrameLayout.LayoutParams(
                dp(42),
                dp(42),
                Gravity.CENTER
        )
);
// =====================================================
// NOTIFICATION DOT
// =====================================================

View notificationDot =
        new View(this);

GradientDrawable dotBg =
        new GradientDrawable();

dotBg.setShape(
        GradientDrawable.OVAL
);

dotBg.setColor(
        Color.rgb(235, 65, 85)
);

notificationDot.setBackground(
        dotBg
);

android.widget.FrameLayout.LayoutParams dotParams =
        new android.widget.FrameLayout.LayoutParams(
                dp(8),
                dp(8)
);

dotParams.gravity =
        Gravity.TOP | Gravity.RIGHT;

dotParams.rightMargin =
        dp(5);

dotParams.topMargin =
        dp(4);

notificationContainer.addView(
        notificationDot,
        dotParams
);



// =====================================================
// ADD TOP BAR
// =====================================================

root.addView(
        header,
        new LinearLayout.LayoutParams(
                -1,
                dp(52)
        )
);

// =====================================================
// SCROLL CONTENT
// =====================================================

ScrollView scroll = new ScrollView(this);
scroll.setFillViewport(true);
scroll.setClipToPadding(false);

LinearLayout content = new LinearLayout(this);
content.setOrientation(LinearLayout.VERTICAL);
content.setPadding(
        dp(18),
        dp(5),
        dp(18),
        dp(28)
);

scroll.addView(content);

root.addView(
        scroll,
        new LinearLayout.LayoutParams(
                -1,
                0,
                1
        )
);
       
// =====================================================
// HERO - FINAL - 
// =====================================================
FrameLayout heroContainer = new FrameLayout(this);
GradientDrawable heroBg = new GradientDrawable();
heroBg.setCornerRadius(dp(22));
heroBg.setColor(Color.rgb(7, 11, 42));
heroContainer.setBackground(heroBg);
heroContainer.setClipToOutline(true);

ImageView heroImage = new ImageView(this);
heroImage.setImageResource(R.drawable.hero_final);
heroImage.setScaleType(ImageView.ScaleType.CENTER_CROP);
FrameLayout.LayoutParams imgParams = new FrameLayout.LayoutParams(
        FrameLayout.LayoutParams.MATCH_PARENT,
        FrameLayout.LayoutParams.MATCH_PARENT );
heroContainer.addView(heroImage, imgParams);

// - Container
LinearLayout.LayoutParams containerParams = new LinearLayout.LayoutParams( LinearLayout.LayoutParams.MATCH_PARENT, dp(140) );
containerParams.setMargins(dp(6), dp(6), dp(8), dp(12));
content.addView(heroContainer, containerParams);

// =====================================================
// CURRENT APPLICATION TOP
// =====================================================

LinearLayout curTop =
        new LinearLayout(this);

curTop.setOrientation(
        LinearLayout.HORIZONTAL
);

curTop.setGravity(
        Gravity.CENTER_VERTICAL
);


// =====================================================
// COUNTRY INFORMATION
// =====================================================

LinearLayout curMid =
        new LinearLayout(this);

curMid.setOrientation(
        LinearLayout.VERTICAL
);

curMid.setGravity(
        Gravity.CENTER_VERTICAL
);

curMid.setLayoutParams(
       new LinearLayout.LayoutParams(
                0,
                -2,
                1
        )
);

// =====================================================
// ADD CENTER CONTENT
// =====================================================

curTop.addView(
        curMid
);

// =====================================================
// ADD CURRENT APPLICATION
// =====================================================

content.addView(curTop);





// =====================================================
// START BUTTON
// =====================================================

TextView startBtn =
        text(
                "START",
                13,
                Color.WHITE
        );

startBtn.setGravity(
        Gravity.CENTER
);


   // =====================================================
        // SERVICES CONTAINER
        // =====================================================

        LinearLayout servicesContainer =
        new LinearLayout(this);

servicesContainer.setOrientation(
        LinearLayout.VERTICAL
);

servicesContainer.setPadding(
        dp(12),
        dp(14),
        dp(12),
        dp(10)
);

// =====================================================
// SERVICES TITLE
// =====================================================

TextView servicesTitle =
        text(
                "Services",
                20,
                NAVY
        );

servicesTitle.setTypeface(
        Typeface.DEFAULT_BOLD
);

servicesContainer.addView(
        servicesTitle,
        margin(2, 0, 0, 10)
);
  
       
    // =====================================================
// BOTTOM NAVIGATION
// =====================================================

LinearLayout bottom =
        new LinearLayout(this);

bottom.setOrientation(
        LinearLayout.HORIZONTAL
);

bottom.setGravity(
        Gravity.CENTER
);

bottom.setPadding(
        dp(4),
        dp(4),
        dp(4),
        dp(4)
);

// ==============================================
// PREMIUM BOTTOM BACKGROUND
//================================================
GradientDrawable bottomBg = new GradientDrawable(
    GradientDrawable.Orientation.TL_BR,
    new int[]{
        Color.parseColor("#162040"),
        Color.parseColor("#162040")
    }
);
bottomBg.setCornerRadius(0);
bottomBg.setStroke(
    0,
    Color.TRANSPARENT
);
bottom.setBackground(
    bottomBg
);

if (
    Build.VERSION.SDK_INT >=
    Build.VERSION_CODES.LOLLIPOP
) {
    bottom.setElevation(
        dp(8)
    );
}  
// =====================================================
// BOTTOM NAV ITEMS
// =====================================================

LinearLayout homeItem =
        navItem(
                R.drawable.ic_home,
                "Home",
                true
        );

LinearLayout activityItem =
        navItem(
                R.drawable.ic_activity,
                "Monitoring",
                false
        );

LinearLayout notificationsItem =
        navItem(
                R.drawable.ic_notifications,
                "Notifications",
                false
        );

LinearLayout profileItem =
        navItem(
                R.drawable.ic_profile,
                "Profile",
                false
        );

bottom.addView(homeItem);
bottom.addView(activityItem);
bottom.addView(notificationsItem);
bottom.addView(profileItem);
// =====================================================
// ADD BOTTOM NAVIGATION TO MAIN SHELL
// =====================================================

mainShell.addView(
        bottom,
        new LinearLayout.LayoutParams(
                -1,
                dp(64)
        )
);
}  

// =========================================================
// SERVICE GRID ITEM - HORIZONTAL PROFESSIONAL
// =========================================================

private LinearLayout serviceGridItem(
        String icon,
        String title,
        String description,
        boolean purple,
                View.OnClickListener listener
) {
    // =====================================================
    // CARD
    // =====================================================

    LinearLayout item =
            new LinearLayout(this);

    item.setOrientation(
            LinearLayout.HORIZONTAL
    );

    item.setGravity(
            Gravity.CENTER_VERTICAL
    );

    item.setPadding(
            dp(10),
            dp(8),
            dp(10),
            dp(8)
    );

    // =====================================================
    // CARD BACKGROUND
    // =====================================================

    GradientDrawable cardBg;

if (purple) {

    cardBg =
            new GradientDrawable(
                    GradientDrawable.Orientation.TL_BR,
                    new int[]{
                            Color.rgb(255, 255, 255),
                            Color.rgb(245, 239, 255),
                            Color.rgb(235, 225, 250)
                    }
            );

} else {

    cardBg =
            new GradientDrawable(
                    GradientDrawable.Orientation.TL_BR,
                    new int[]{
                            Color.rgb(255, 255, 255),
                            Color.rgb(239, 247, 255),
                            Color.rgb(222, 237, 255)
                    }
            );
}

cardBg.setCornerRadius(
        dp(18)
);

cardBg.setStroke(
        dp(1),
        Color.rgb(225, 230, 242)
);

item.setBackground(
        cardBg
);

if (Build.VERSION.SDK_INT >=
        Build.VERSION_CODES.LOLLIPOP) {

    item.setElevation(
            dp(2)
    );
}

    // =====================================================
    // CARD SIZE
    // =====================================================

    LinearLayout.LayoutParams itemParams =
        new LinearLayout.LayoutParams(
                0,
                dp(70),
                1
        );

    itemParams.setMargins(
            dp(6),
            dp(6),
            dp(6),
            dp(6)
    );

    item.setLayoutParams(
            itemParams
    );

    // =====================================================
// ICON CIRCLE - PROFESSIONAL VECTOR
// =====================================================

ImageView iconView =
        new ImageView(this);

// =====================================================
// SELECT VECTOR ICON
// =====================================================

int iconRes = 0;

if (icon.equals("calendar")) {

    iconRes = R.drawable.ic_calendar;

} else if (icon.equals("bell")) {

    iconRes = R.drawable.ic_bell;

} else if (icon.equals("building")) {

    iconRes = R.drawable.ic_building;

} else if (icon.equals("tracking")) {

    iconRes = R.drawable.ic_tracking;

} else if (icon.equals("globe")) {

    iconRes = R.drawable.ic_globe;

} else if (icon.equals("stats")) {

    iconRes = R.drawable.ic_statistics;
}

// =====================================================
// SET VECTOR ICON
// =====================================================

if (iconRes != 0) {

    iconView.setImageResource(
            iconRes
    );
}

// =====================================================
// ICON SIZE
// =====================================================

iconView.setScaleType(
        ImageView.ScaleType.CENTER_INSIDE
);

iconView.setPadding(
        dp(9),
        dp(9),
        dp(9),
        dp(9)
);

// =====================================================
// CIRCLE BACKGROUND
// =====================================================

GradientDrawable iconBg =
        new GradientDrawable();

iconBg.setColor(
        purple
                ? Color.rgb(241, 233, 255)
                : Color.rgb(232, 242, 255)
);

iconBg.setShape(
        GradientDrawable.OVAL
);

iconBg.setStroke(
        dp(1),
        purple
                ? Color.rgb(226, 214, 245)
                : Color.rgb(213, 229, 250)
);

iconView.setBackground(
        iconBg
);

// =====================================================
// ICON SIZE / MARGIN
// =====================================================

LinearLayout.LayoutParams iconParams =
        new LinearLayout.LayoutParams(
                dp(42),
                dp(42)
        );

iconParams.setMargins(
        0,
        0,
        dp(6),
        0
);

// =====================================================
// ADD ICON
// =====================================================

item.addView(
        iconView,
        iconParams
);

    // =====================================================
    // TEXT CONTAINER
    // =====================================================

    LinearLayout textContainer =
            new LinearLayout(this);

    textContainer.setOrientation(
            LinearLayout.VERTICAL
    );

    textContainer.setGravity(
            Gravity.CENTER_VERTICAL
    );

    LinearLayout.LayoutParams textParams =
            new LinearLayout.LayoutParams(
                    0,
                    -1,
                    1
            );

    item.addView(
            textContainer,
            textParams
    );

    // =====================================================
    // TITLE
    // =====================================================

    TextView titleView =
            text(
                    title,
                    12,
                    NAVY
            );

    titleView.setTypeface(
            Typeface.DEFAULT,
            Typeface.BOLD
    );

    titleView.setMaxLines(
            1
    );

    titleView.setEllipsize(
            android.text.TextUtils.TruncateAt.END
    );

    textContainer.addView(
            titleView,
            new LinearLayout.LayoutParams(
                    -1,
                    dp(21)
            )
    );

    // =====================================================
    // DESCRIPTION
    // =====================================================

    TextView descriptionView =
            text(
                    description,
                    10,
                    Color.rgb(145, 150, 165)
            );

    descriptionView.setMaxLines(
            1
    );

    descriptionView.setEllipsize(
            android.text.TextUtils.TruncateAt.END
    );

    textContainer.addView(
            descriptionView,
            new LinearLayout.LayoutParams(
                    -1,
                    dp(19)
            )
    );

    // =====================================================
    // ARROW
    // =====================================================

    TextView arrowView =
            new TextView(this);

    arrowView.setText(
            ">"
    );

    arrowView.setTextSize(
            20
    );

    arrowView.setTextColor(
            Color.rgb(145, 148, 158)
    );

    arrowView.setGravity(
            Gravity.CENTER
    );

    arrowView.setIncludeFontPadding(
            false
    );

    item.addView(
            arrowView,
            new LinearLayout.LayoutParams(
                    dp(20),
                    -1
            )
    );

    // =====================================================
    // CLICK
    // =====================================================

    item.setOnClickListener(
            listener
    );

    return item;
}
// =====================================================
// APPLICATIONS — GLOBAL
// =====================================================

private void showApplications() {

    currentPage = "APPLICATIONS";

    // =================================================
    // ROOT
    // =================================================

    LinearLayout applicationsRoot =
            new LinearLayout(this);

    applicationsRoot.setOrientation(
            LinearLayout.VERTICAL
    );

    GradientDrawable applicationsBackground =
            new GradientDrawable(
                    GradientDrawable.Orientation.TL_BR,
                    new int[]{
                            Color.rgb(242, 246, 255),
                            Color.rgb(235, 241, 255),
                            Color.rgb(246, 240, 252)
                    }
            );

    applicationsRoot.setBackground(
            applicationsBackground
    );

    // =================================================
    // HEADER
    // =================================================

    LinearLayout header =
            new LinearLayout(this);

    header.setOrientation(
            LinearLayout.HORIZONTAL
    );

    header.setGravity(
            Gravity.CENTER_VERTICAL
    );

    header.setPadding(
            dp(18),
            dp(14),
            dp(18),
            dp(8)
    );

    // BACK BUTTON
    TextView backButton =
            text(
                    "‹",
                    34,
                    Color.parseColor("#102B52")
            );

    backButton.setGravity(
            Gravity.CENTER
    );

    header.addView(
            backButton,
            new LinearLayout.LayoutParams(
                    dp(42),
                    dp(42)
            )
    );

    backButton.setOnClickListener(
            new View.OnClickListener() {

                @Override
                public void onClick(View v) {
                    showHome();
                }
            }
    );

    // HEADER TEXT
    LinearLayout headerText =
            new LinearLayout(this);

    headerText.setOrientation(
            LinearLayout.VERTICAL
    );

    headerText.setGravity(
            Gravity.CENTER_VERTICAL
    );

    LinearLayout.LayoutParams headerTextParams =
            new LinearLayout.LayoutParams(
                    0,
                    dp(52),
                    1f
            );

    headerTextParams.setMargins(
            dp(8),
            0,
            dp(8),
            0
    );

    header.addView(
            headerText,
            headerTextParams
    );

    TextView title =
            text(
                    "My Applications",
                    23,
                    Color.parseColor("#102B52")
            );

    title.setTypeface(
            Typeface.create(
                    "sans-serif",
                    Typeface.BOLD
            )
    );

    headerText.addView(
            title
    );

    TextView subtitle =
            text(
                    "Manage your global visa applications",
                    12,
                    Color.parseColor("#71809A")
            );

    headerText.addView(
            subtitle
    );

    // GLOBAL BADGE
    TextView globalBadge =
            text(
                    "GLOBAL",
                    9,
                    Color.WHITE
            );

    globalBadge.setGravity(
            Gravity.CENTER
    );

    globalBadge.setTypeface(
            Typeface.create(
                    "sans-serif",
                    Typeface.BOLD
            )
    );

    globalBadge.setLetterSpacing(
            0.08f
    );

    GradientDrawable globalBg =
            new GradientDrawable(
                    GradientDrawable.Orientation.TL_BR,
                    new int[]{
                            Color.parseColor("#7C3AED"),
                            Color.parseColor("#2563EB")
                    }
            );

    globalBg.setCornerRadius(
            dp(7)
    );

    globalBadge.setBackground(
            globalBg
    );

    header.addView(
            globalBadge,
            new LinearLayout.LayoutParams(
                    dp(54),
                    dp(22)
            )
    );
    
    applicationsRoot.addView(
        header
);
// =================================================
// CONTENT SCROLL
// =================================================

ScrollView scroll =
        new ScrollView(this);

scroll.setFillViewport(true);

scroll.setVerticalScrollBarEnabled(
        false
);

LinearLayout content =
        new LinearLayout(this);

content.setOrientation(
        LinearLayout.VERTICAL
);

content.setPadding(
        dp(18),
        dp(8),
        dp(18),
        dp(30)
);

scroll.addView(
        content,
        new ScrollView.LayoutParams(
                -1,
                -2
        )
);
    
// =================================================
// HERO CARD — PREMIUM DESIGN
// =================================================

LinearLayout heroCard =
        new LinearLayout(this);

heroCard.setOrientation(
        LinearLayout.VERTICAL
);

heroCard.setPadding(
        dp(18),
        dp(11),
        dp(18),
        dp(11)
);

// =================================================
// HERO BACKGROUND — NAVY TO PURPLE
// =================================================

GradientDrawable heroBg =
        new GradientDrawable(
                GradientDrawable.Orientation.LEFT_RIGHT,
                new int[]{
                        Color.parseColor("#25245F"),
                        Color.parseColor("#40358F"),
                        Color.parseColor("#6546B8"),
                        Color.parseColor("#7948C8")
                }
        );

heroBg.setCornerRadius(
        dp(22)
);

heroBg.setStroke(
        dp(1),
        Color.parseColor("#8876E8")
);

heroCard.setBackground(
        heroBg
);    

// =================================================
// HERO TITLE
// =================================================

TextView heroTitle =
        text(
                "Your visa journey",
                21,
                Color.WHITE
        );

heroTitle.setTypeface(
        Typeface.DEFAULT_BOLD
);

heroCard.addView(
        heroTitle
);

// =================================================
// HERO SUBTITLE
// =================================================

TextView heroSubtitle =
        text(
                "Keep applications, documents and appointment details organized in one place.",
                13,
                Color.parseColor("#DDE6FF")
        );

heroSubtitle.setLineSpacing(
        0,
        1.15f
);

LinearLayout.LayoutParams heroSubtitleParams =
        new LinearLayout.LayoutParams(
                -1,
                -2
        );

heroSubtitleParams.setMargins(
        0,
        dp(5),
        0,
        dp(10)
);

heroCard.addView(
        heroSubtitle,
        heroSubtitleParams
);

// =================================================
// NEW APPLICATION BUTTON — COMPACT
// =================================================

TextView newApplication =
        text(
                "+  New Application",
                14,
                Color.parseColor("#FFFFFF")
        );

newApplication.setGravity(
        Gravity.CENTER
);

newApplication.setTypeface(
        Typeface.DEFAULT_BOLD
);

GradientDrawable newApplicationBg =
        new GradientDrawable(
                GradientDrawable.Orientation.LEFT_RIGHT,
                new int[]{
                        Color.parseColor("#00D8EE"),
                        Color.parseColor("#168DE0"),
                        Color.parseColor("#7946D8"),
                        Color.parseColor("#F02AA3")
                }
        );

newApplicationBg.setCornerRadius(
        dp(12)
);

newApplication.setBackground(
        newApplicationBg
);

LinearLayout.LayoutParams newApplicationParams =
        new LinearLayout.LayoutParams(
                -1,
                dp(34)
        );

heroCard.addView(
        newApplication,
        newApplicationParams
);
// =================================================
// HERO NEW APPLICATION — CLICK
// =================================================

newApplication.setOnClickListener(
        v -> showNewApplication()
);
// =================================================
// ADD HERO CARD
// =================================================

content.addView(
        heroCard,
        new LinearLayout.LayoutParams(
                -1,
                -2
        )
);

    // =================================================
    // SECTION TITLE
    // =================================================

    TextView applicationsSection =
            text(
                    "Applications",
                    18,
                    Color.parseColor("#102B52")
            );

    applicationsSection.setTypeface(
            Typeface.DEFAULT_BOLD
    );

    LinearLayout.LayoutParams sectionParams =
            new LinearLayout.LayoutParams(
                    -1,
                    -2
            );

    sectionParams.setMargins(
        dp(2),
        dp(14),
        dp(2),
        dp(10)
);

content.addView(
        applicationsSection,
        sectionParams
);

        // =================================================
    // EMPTY STATE CARD
    // =================================================

    LinearLayout emptyCard =
            new LinearLayout(this);

    emptyCard.setOrientation(
            LinearLayout.VERTICAL
    );

    emptyCard.setGravity(
            Gravity.CENTER
    );

    emptyCard.setPadding(
        dp(12),
        dp(6),
        dp(12),
        dp(6)
);
        GradientDrawable emptyBg =
            new GradientDrawable(
                    GradientDrawable.Orientation.LEFT_RIGHT,
                    new int[]{
                            Color.parseColor("#CFFF99"),
                            Color.parseColor("#25E7D8"),
                            Color.parseColor("#22E6B9"),
                            Color.parseColor("#7525B9")
                    }
            );

    emptyBg.setCornerRadius(
            dp(20)
    );

    emptyBg.setStroke(
            dp(1),
            Color.parseColor("#D5DDF5")
    );

    emptyCard.setBackground(
            emptyBg
    );

// =====================================================
// EMPTY HEADER ROW
// =====================================================

LinearLayout emptyHeader =
        new LinearLayout(this);

emptyHeader.setOrientation(
        LinearLayout.HORIZONTAL
);

emptyHeader.setGravity(
        Gravity.CENTER_VERTICAL
);

// =====================================================
// PREMIUM APPLICATION ICON
// =====================================================

FrameLayout emptyIconBox =
        new FrameLayout(this);

GradientDrawable emptyIconBg =
        new GradientDrawable();

emptyIconBg.setShape(
        GradientDrawable.OVAL
);

emptyIconBg.setColor(
        Color.parseColor("#EDE9FE")
);

emptyIconBox.setBackground(
        emptyIconBg
);

ImageView emptyIcon =
        new ImageView(this);

emptyIcon.setImageResource(
        R.drawable.ic_applications_premium
);

emptyIcon.setScaleType(
        ImageView.ScaleType.CENTER
);

emptyIconBox.addView(
        emptyIcon,
        new FrameLayout.LayoutParams(
                -1,
                -1
        )
);

// =====================================================
// EMPTY STATE — PREMIUM GLOBAL DESIGN
// =====================================================

// CARD BACKGROUND
GradientDrawable premiumEmptyCardBg =
        new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{
                        Color.parseColor("#101D36"),
                        Color.parseColor("#142B4B"),
                        Color.parseColor("#10213D")
                }
        );

premiumEmptyCardBg.setCornerRadius(dp(20));

premiumEmptyCardBg.setStroke(
        dp(1),
        Color.parseColor("#315B86")
);

emptyCard.setBackground(premiumEmptyCardBg);

emptyCard.setPadding(
        dp(16),
        dp(17),
        dp(16),
        dp(17)
);

// =====================================================
// PREMIUM ICON BOX
// =====================================================

GradientDrawable premiumEmptyIconBg =
        new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{
                        Color.parseColor("#174C70"),
                        Color.parseColor("#18365D")
                }
        );

premiumEmptyIconBg.setCornerRadius(dp(14));

premiumEmptyIconBg.setStroke(
        dp(1),
        Color.parseColor("#398DB5")
);

emptyIconBox.setBackground(premiumEmptyIconBg);

// =====================================================
// TITLE + DESCRIPTION
// =====================================================

LinearLayout emptyTextColumn =
        new LinearLayout(this);

emptyTextColumn.setOrientation(
        LinearLayout.VERTICAL
);

emptyTextColumn.setGravity(
        Gravity.CENTER_VERTICAL
);

// TITLE
TextView emptyTitle =
        text(
                "No appointment monitors yet",
                15,
                Color.parseColor("#F4F8FF")
        );

emptyTitle.setTypeface(
        Typeface.DEFAULT_BOLD
);

emptyTextColumn.addView(
        emptyTitle,
        new LinearLayout.LayoutParams(-1, -2)
);

// DESCRIPTION
TextView emptySubtitle =
        text(
                "Create your first monitor and get notified when appointments become available.",
                11,
                Color.parseColor("#B4C7DF")
        );

emptySubtitle.setGravity(Gravity.START);
emptySubtitle.setLineSpacing(dp(2), 1.05f);

LinearLayout.LayoutParams premiumSubtitleParams =
        new LinearLayout.LayoutParams(-1, -2);

premiumSubtitleParams.setMargins(
        0,
        dp(5),
        0,
        0
);

emptyTextColumn.addView(
        emptySubtitle,
        premiumSubtitleParams
);

// =====================================================
// HEADER
// =====================================================

emptyHeader.setGravity(Gravity.CENTER_VERTICAL);

emptyHeader.addView(
        emptyIconBox,
        new LinearLayout.LayoutParams(
                dp(46),
                dp(46)
        )
);

LinearLayout.LayoutParams premiumTextColumnParams =
        new LinearLayout.LayoutParams(
                0,
                -2,
                1f
        );

premiumTextColumnParams.setMargins(
        dp(13),
        0,
        0,
        0
);

emptyHeader.addView(
        emptyTextColumn,
        premiumTextColumnParams
);

emptyCard.addView(
        emptyHeader,
        new LinearLayout.LayoutParams(-1, -2)
);


// =====================================================
// NEW APPLICATION — COMPACT PREMIUM BUTTON
// =====================================================

TextView newApplicationButton =
        new TextView(this);

newApplicationButton.setText("+  New Application");
newApplicationButton.setTextSize(12);
newApplicationButton.setTextColor(
        Color.parseColor("#EAF7FF")
);

newApplicationButton.setTypeface(
        Typeface.DEFAULT_BOLD
);

newApplicationButton.setGravity(
        Gravity.CENTER
);

GradientDrawable compactButtonBg =
        new GradientDrawable(
                GradientDrawable.Orientation.LEFT_RIGHT,
                new int[]{
                        Color.parseColor("#164A75"),
                        Color.parseColor("#183D69")
                }
        );

compactButtonBg.setCornerRadius(dp(11));

compactButtonBg.setStroke(
        dp(1),
        Color.parseColor("#42B9E8")
);

newApplicationButton.setBackground(compactButtonBg);

newApplicationButton.setPadding(
        dp(17),
        dp(10),
        dp(17),
        dp(10)
);

newApplicationButton.setElevation(dp(2));

LinearLayout.LayoutParams compactButtonParams =
        new LinearLayout.LayoutParams(
                -2,
                -2
        );

compactButtonParams.gravity = Gravity.START;

compactButtonParams.setMargins(
        0,
        dp(13),
        0,
        0
);

emptyCard.addView(
        newApplicationButton,
        compactButtonParams
);

newApplicationButton.setOnClickListener(v -> {
    showNewApplication();
});


// =====================================================
// ADD PREMIUM EMPTY STATE CARD
// =====================================================

LinearLayout.LayoutParams premiumEmptyCardParams =
        new LinearLayout.LayoutParams(
                -1,
                -2
        );

premiumEmptyCardParams.setMargins(
        0,
        dp(10),
        0,
        dp(8)
);

content.addView(
        emptyCard,
        premiumEmptyCardParams
);


// =====================================================
// HOW IT WORKS — PREMIUM APPOINTMENT FLOW
// =====================================================

LinearLayout howItWorks =
        new LinearLayout(this);

howItWorks.setOrientation(
        LinearLayout.VERTICAL
);

howItWorks.setPadding(
        dp(14),
        dp(13),
        dp(14),
        dp(14)
);

// PREMIUM BACKGROUND
GradientDrawable howItWorksBg =
        new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{
                        Color.parseColor("#101D36"),
                        Color.parseColor("#142B4B"),
                        Color.parseColor("#10213D")
                }
        );

howItWorksBg.setCornerRadius(dp(20));

howItWorksBg.setStroke(
        dp(1),
        Color.parseColor("#315B86")
);

howItWorks.setBackground(howItWorksBg);
howItWorks.setElevation(dp(3));

// =====================================================
// HEADER
// =====================================================

LinearLayout howTitleRow =
        new LinearLayout(this);

howTitleRow.setOrientation(
        LinearLayout.HORIZONTAL
);

howTitleRow.setGravity(
        Gravity.CENTER_VERTICAL
);

TextView howTitle =
        text(
                "How it works",
                15,
                Color.parseColor("#F4F8FF")
        );

howTitle.setTypeface(Typeface.DEFAULT_BOLD);

howTitleRow.addView(
        howTitle,
        new LinearLayout.LayoutParams(-2, -2)
);

TextView howSubtitle =
        text(
                "Your path to an appointment",
                10,
                Color.parseColor("#AFC5E8")
        );

LinearLayout.LayoutParams howSubtitleParams =
        new LinearLayout.LayoutParams(
                0,
                -2,
                1f
        );

howSubtitleParams.setMargins(
        dp(9),
        0,
        dp(5),
        0
);

howTitleRow.addView(
        howSubtitle,
        howSubtitleParams
);

// STEPS BADGE
TextView stepsBadge =
        text(
                "3 STEPS",
                9,
                Color.parseColor("#75DFFF")
        );

stepsBadge.setGravity(Gravity.CENTER);
stepsBadge.setTypeface(Typeface.DEFAULT_BOLD);

GradientDrawable stepsBadgeBg =
        new GradientDrawable();

stepsBadgeBg.setColor(
        Color.parseColor("#193D60")
);

stepsBadgeBg.setCornerRadius(dp(8));

stepsBadgeBg.setStroke(
        dp(1),
        Color.parseColor("#347DA8")
);

stepsBadge.setBackground(stepsBadgeBg);

howTitleRow.addView(
        stepsBadge,
        new LinearLayout.LayoutParams(
                dp(58),
                dp(24)
        )
);

howItWorks.addView(howTitleRow);

// =====================================================
// THREE STEPS — APPOINTMENT WORKFLOW
// =====================================================

LinearLayout stepsRow =
        new LinearLayout(this);

stepsRow.setOrientation(
        LinearLayout.HORIZONTAL
);

stepsRow.setGravity(
        Gravity.CENTER_VERTICAL
);

stepsRow.addView(
        applicationStepItem(
                "1",
                "◎",
                "Choose destination",
                "Select your visa destination"
        ),
        new LinearLayout.LayoutParams(
                0,
                -2,
                1f
        )
);

stepsRow.addView(
        applicationStepItem(
                "2",
                "◷",
                "Monitor appointments",
                "Track appointment availability"
        ),
        new LinearLayout.LayoutParams(
                0,
                -2,
                1f
        )
);

stepsRow.addView(
        applicationStepItem(
                "3",
                "✓",
                "Book appointment",
                "Continue on official portal"
        ),
        new LinearLayout.LayoutParams(
                0,
                -2,
                1f
        )
);

LinearLayout.LayoutParams stepsRowParams =
        new LinearLayout.LayoutParams(
                -1,
                -2
        );

stepsRowParams.setMargins(
        0,
        dp(13),
        0,
        0
);

howItWorks.addView(
        stepsRow,
        stepsRowParams
);

// =====================================================
// ADD HOW IT WORKS CARD TO CONTENT
// =====================================================

LinearLayout.LayoutParams howItWorksParams =
        new LinearLayout.LayoutParams(
                -1,
                -2
        );

howItWorksParams.setMargins(
        0,
        dp(8),
        0,
        dp(8)
);

content.addView(
        howItWorks,
        howItWorksParams
);


// =====================================================
// SUPPORTED DESTINATIONS — INTERACTIVE PREMIUM CARD
// =====================================================

LinearLayout destinationsContainer =
        new LinearLayout(this);

destinationsContainer.setOrientation(
        LinearLayout.VERTICAL
);

destinationsContainer.setPadding(
        dp(14),
        dp(10),
        dp(14),
        dp(10)
);

GradientDrawable destinationsBg =
        new GradientDrawable(
                GradientDrawable.Orientation.LEFT_RIGHT,
                new int[]{
                        Color.parseColor("#CFFF99"),
                        Color.parseColor("#22E6B9"),
                        Color.parseColor("#7525B9")
                }
        );

destinationsBg.setCornerRadius(dp(16));

destinationsBg.setStroke(
        dp(1),
        Color.parseColor("#25E7D8")
);

destinationsContainer.setBackground(destinationsBg);

// =====================================================
// DESTINATIONS TITLE
// =====================================================

TextView destinationsTitle =
        text(
                "Supported destinations",
                14,
                Color.parseColor("#102B52")
        );

destinationsTitle.setTypeface(
        Typeface.DEFAULT_BOLD
);

LinearLayout.LayoutParams destinationsTitleParams =
        new LinearLayout.LayoutParams(-1, -2);

destinationsTitleParams.setMargins(
        0, 0, 0, dp(8)
);

destinationsContainer.addView(
        destinationsTitle,
        destinationsTitleParams
);

// =====================================================
// DESTINATIONS ROW
// =====================================================

LinearLayout destinationsRow =
        new LinearLayout(this);

destinationsRow.setOrientation(
        LinearLayout.HORIZONTAL
);

destinationsRow.setGravity(
        Gravity.CENTER_VERTICAL
);

// SCHENGEN
TextView schengen =
        text("Schengen", 11, Color.parseColor("#3156B8"));

schengen.setGravity(Gravity.CENTER);
schengen.setTypeface(Typeface.DEFAULT_BOLD);

// UK
TextView uk =
        text("UK", 11, Color.parseColor("#3156B8"));

uk.setGravity(Gravity.CENTER);
uk.setTypeface(Typeface.DEFAULT_BOLD);

// USA
TextView usa =
        text("USA", 11, Color.parseColor("#3156B8"));

usa.setGravity(Gravity.CENTER);
usa.setTypeface(Typeface.DEFAULT_BOLD);

// CANADA
TextView canada =
        text("Canada", 11, Color.parseColor("#3156B8"));

canada.setGravity(Gravity.CENTER);
canada.setTypeface(Typeface.DEFAULT_BOLD);

// =====================================================
// DESTINATION BUTTON STYLING
// =====================================================

TextView[] destinationLabels = {
        schengen,
        uk,
        usa,
        canada
};

for (TextView label : destinationLabels) {

    GradientDrawable labelBg =
            new GradientDrawable();

    labelBg.setColor(Color.WHITE);
    labelBg.setCornerRadius(dp(8));

    labelBg.setStroke(
            dp(1),
            Color.parseColor("#DDE5FA")
    );

    label.setBackground(labelBg);

    label.setClickable(true);
    label.setFocusable(true);

    label.setPadding(
            dp(3), 0, dp(3), 0
    );

    LinearLayout.LayoutParams labelParams =
            new LinearLayout.LayoutParams(
                    0,
                    dp(34),
                    1f
            );

    labelParams.setMargins(
            dp(2), 0, dp(2), 0
    );

    destinationsRow.addView(
            label,
            labelParams
    );
}

destinationsContainer.addView(destinationsRow);

// =====================================================
// DESTINATION CLICK ACTIONS
// =====================================================

// SCHENGEN
schengen.setOnClickListener(v -> {
    showSchengenCountries();
});

// UK
uk.setOnClickListener(v -> {

    getSharedPreferences(
            "RV_SETTINGS",
            MODE_PRIVATE
    ).edit()
     .putString("selected_country", "United Kingdom")
     .apply();

    showApplicationCenters();
});

// USA
usa.setOnClickListener(v -> {

    getSharedPreferences(
            "RV_SETTINGS",
            MODE_PRIVATE
    ).edit()
     .putString("selected_country", "USA")
     .apply();

    showApplicationCenters();
});

// CANADA
canada.setOnClickListener(v -> {

    getSharedPreferences(
            "RV_SETTINGS",
            MODE_PRIVATE
    ).edit()
     .putString("selected_country", "Canada")
     .apply();

    showApplicationCenters();
});

// =====================================================
// ADD DESTINATIONS CARD
// =====================================================

LinearLayout.LayoutParams destinationsContainerParams =
        new LinearLayout.LayoutParams(-1, -2);

destinationsContainerParams.setMargins(
        0, dp(8), 0, dp(4)
);

content.addView(
        destinationsContainer,
        destinationsContainerParams
);

// =====================================================
// QUICK ACTIONS — PREMIUM APPLICATIONS CARD
// =====================================================

LinearLayout quickActionsCard =
        new LinearLayout(this);

quickActionsCard.setOrientation(
        LinearLayout.VERTICAL
);

quickActionsCard.setPadding(
        dp(14),
        dp(0),
        dp(14),
        dp(0)
);

// =====================================================
// QUICK ACTIONS — PREMIUM GRADIENT
// =====================================================

GradientDrawable quickActionsBg =
        new GradientDrawable(
                GradientDrawable.Orientation.LEFT_RIGHT,
                new int[]{
                        Color.parseColor("#CFFF99"),
                        Color.parseColor("#22E6B9"),
                        Color.parseColor("#7525B9")
                }
        );

quickActionsBg.setCornerRadius(
        dp(20)
);

quickActionsBg.setStroke(
        dp(1),
        Color.parseColor("#22E6B9")
);

quickActionsCard.setBackground(
        quickActionsBg
);
    
// =====================================================
// QUICK ACTIONS HEADER — INLINE
// =====================================================

LinearLayout quickActionsHeader =
        new LinearLayout(this);

quickActionsHeader.setOrientation(
        LinearLayout.HORIZONTAL
);

quickActionsHeader.setGravity(
        Gravity.CENTER_VERTICAL
);

quickActionsHeader.setPadding(
        dp(8),
        dp(6),
        dp(8),
        dp(4)
);

TextView quickActionsTitle =
        text(
                "Quick Actions",
                16,
                Color.parseColor("#102B52")
        );

quickActionsTitle.setTypeface(
        Typeface.DEFAULT_BOLD
);

quickActionsHeader.addView(
        quickActionsTitle
);

TextView quickActionsSubtitle =
        text(
                "Manage your visa applications",
                10,
                Color.parseColor("#263238")
        );

LinearLayout.LayoutParams subtitleHeaderParams =
        new LinearLayout.LayoutParams(
                0,
                -2,
                1f
        );

subtitleHeaderParams.setMargins(
        dp(8),
        0,
        0,
        0
);

quickActionsHeader.addView(
        quickActionsSubtitle,
        subtitleHeaderParams
);

quickActionsCard.addView(
        quickActionsHeader
);

// =====================================================
// ACTIONS ROW
// =====================================================

LinearLayout quickActionsRow =
        new LinearLayout(this);

quickActionsRow.setOrientation(
        LinearLayout.HORIZONTAL
);

quickActionsRow.setGravity(
        Gravity.CENTER_VERTICAL
);

// ACTION 1 — MY APPLICATIONS

LinearLayout myApplicationsAction =
        createQuickAction(
                "My Applications",
                "View applications",
                R.drawable.ic_slots_premium,
                false
        );
myApplicationsAction.setOnClickListener(
        v -> showMyApplications()
);
// ACTION 2 — NEW APPLICATION

LinearLayout newApplicationAction =
        createQuickAction(
                "New Application",
                "Create new",
                R.drawable.ic_dashboard_premium,
                true
        );
// =====================================================
// NEW APPLICATION — CLICK
// =====================================================

newApplicationAction.setOnClickListener(
        v -> showNewApplication()
);
// ACTION 3 — DOCUMENTS

LinearLayout documentsAction =
        createQuickAction(
                "Documents",
                "Open documents",
                R.drawable.ic_documents_premium,
                false
        );

LinearLayout[] quickActions = {
        myApplicationsAction,
        newApplicationAction,
        documentsAction
};

for (LinearLayout action : quickActions) {

    LinearLayout.LayoutParams actionParams =
            new LinearLayout.LayoutParams(
                    0,
                    dp(84),
                    1f
            );

    actionParams.setMargins(
            dp(3),
            0,
            dp(3),
            0
    );

    quickActionsRow.addView(
            action,
            actionParams
    );
}

quickActionsCard.addView(
        quickActionsRow
);

// =====================================================
// ADD QUICK ACTIONS CARD
// =====================================================

LinearLayout.LayoutParams quickActionsCardParams =
        new LinearLayout.LayoutParams(
                -1,
                -2
        );

quickActionsCardParams.setMargins(
        0,
        dp(10),
        0,
        dp(8)
);

content.addView(
        quickActionsCard,
        quickActionsCardParams
);


// =====================================================
// NEED HELP
// =====================================================

LinearLayout helpCard =
        new LinearLayout(this);

helpCard.setOrientation(
        LinearLayout.HORIZONTAL
);

helpCard.setGravity(
        Gravity.CENTER_VERTICAL
);

helpCard.setPadding(
        dp(16),
        dp(14),
        dp(16),
        dp(14)
);

GradientDrawable helpBg =
        new GradientDrawable(
                GradientDrawable.Orientation.LEFT_RIGHT,
                new int[]{
                        Color.parseColor("#25245F"),
                        Color.parseColor("#40358F"),
                        Color.parseColor("#6546B8"),
                        Color.parseColor("#7948C8")
                }
        );

helpBg.setCornerRadius(
        dp(18)
);

helpBg.setStroke(
        dp(1),
        Color.parseColor("#6546B8")
);

helpCard.setBackground(
        helpBg
);

// =====================================================
// HELP ICON — PREMIUM HEADSET
// =====================================================

FrameLayout helpIconBox =
        new FrameLayout(this);

GradientDrawable helpIconBg =
        new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{
                        Color.parseColor("#DCEBFF"),
                        Color.parseColor("#E8DEFF")
                }
        );

helpIconBg.setShape(
        GradientDrawable.OVAL
);

helpIconBg.setStroke(
        dp(1),
        Color.parseColor("#C7D8FA")
);

helpIconBox.setBackground(
        helpIconBg
);

ImageView helpIcon =
        new ImageView(this);

helpIcon.setImageResource(
        R.drawable.ic_support_headset_premium
);

helpIcon.setScaleType(
        ImageView.ScaleType.FIT_CENTER
);

helpIcon.setPadding(
        dp(10),
        dp(10),
        dp(10),
        dp(10)
);

helpIconBox.addView(
        helpIcon,
        new FrameLayout.LayoutParams(
                -1,
                -1
        )
);

helpCard.addView(
        helpIconBox,
        new LinearLayout.LayoutParams(
                dp(46),
                dp(46)
        )
);

// =====================================================
// HELP TEXT
// =====================================================

LinearLayout helpText =
        new LinearLayout(this);

helpText.setOrientation(
        LinearLayout.VERTICAL
);

helpText.setGravity(
        Gravity.CENTER_VERTICAL
);

TextView helpTitle =
        text(
                "Need help?",
                15,
                Color.parseColor("#FFFFFF")
        );

helpTitle.setTypeface(
        Typeface.DEFAULT_BOLD
);

helpText.addView(
        helpTitle
);

TextView helpSubtitle =
        text(
                "Get support with your visa application",
                11,
                Color.parseColor("#E0E5FF")
        );

helpText.addView(
        helpSubtitle
);

LinearLayout.LayoutParams helpTextParams =
        new LinearLayout.LayoutParams(
                0,
                -2,
                1f
);

helpTextParams.setMargins(
        dp(12),
        0,
        dp(8),
        0
);

helpCard.addView(
        helpText,
        helpTextParams
);

// =====================================================
// ARROW
// =====================================================

TextView helpArrow =
        text(
                "›",
                28,
                Color.parseColor("#FFFFFF")
        );

helpArrow.setGravity(
        Gravity.CENTER
);

helpCard.addView(
        helpArrow,
        new LinearLayout.LayoutParams(
                dp(28),
                dp(46)
        )
);

// =====================================================
// ADD HELP CARD
// =====================================================

LinearLayout.LayoutParams helpCardParams =
        new LinearLayout.LayoutParams(
                -1,
                -2
        );

helpCardParams.setMargins(
        0,
        dp(14),
        0,
        dp(4)
);

content.addView(
        helpCard,
        helpCardParams
);    
// =================================================
// ADD CONTENT SCROLL
// =================================================

applicationsRoot.addView(
        scroll,
        new LinearLayout.LayoutParams(
                -1,
                0,
                1f
        )
);

// =================================================
// SHOW
// =================================================

setContentView(
    applicationsRoot
);
getWindow().setStatusBarColor(android.graphics.Color.parseColor("#0A1E3C"));
}
// =====================================================
// PREMIUM DESTINATION ITEM
// =====================================================

private LinearLayout destinationPremiumItem(
        int iconRes,
        String code
) {

    LinearLayout item =
            new LinearLayout(this);

    item.setOrientation(
            LinearLayout.VERTICAL
    );

    item.setGravity(
            Gravity.CENTER
    );


    // =================================================
    // OUTER SHADOW / GLOW
    // =================================================

    FrameLayout logoFrame =
            new FrameLayout(this);

    GradientDrawable outerBg =
            new GradientDrawable();

    outerBg.setShape(
            GradientDrawable.OVAL
    );

    outerBg.setColor(
            Color.argb(
                    55,
                    255,
                    255,
                    255
            )
    );

    logoFrame.setBackground(
            outerBg
    );


    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {

        logoFrame.setElevation(
                dp(6)
        );
    }


    // =================================================
    // INNER FLAG CIRCLE
    // =================================================

    FrameLayout flagCircle =
            new FrameLayout(this);

    GradientDrawable flagBg =
            new GradientDrawable();

    flagBg.setShape(
            GradientDrawable.OVAL
    );

    flagBg.setColor(
            Color.WHITE
    );

    flagBg.setStroke(
            dp(2),
            Color.argb(
                    130,
                    255,
                    255,
                    255
            )
    );

    flagCircle.setBackground(
            flagBg
    );


    // =================================================
    // FLAG
    // =================================================

    ImageView flag =
            new ImageView(this);

    flag.setImageResource(
            iconRes
    );

    flag.setScaleType(
            ImageView.ScaleType.CENTER_CROP
    );

    flag.setPadding(
            dp(5),
            dp(5),
            dp(5),
            dp(5)
    );


    flagCircle.addView(
            flag,
            new FrameLayout.LayoutParams(
                    -1,
                    -1
            )
    );


    logoFrame.addView(
            flagCircle,
            new FrameLayout.LayoutParams(
                    dp(56),
                    dp(56)
            )
    );


    item.addView(
            logoFrame,
            new LinearLayout.LayoutParams(
                    dp(58),
                    dp(58)
            )
    );


    // =================================================
    // COUNTRY CODE
    // =================================================

    TextView codeText =
            text(
                    code,
                    10,
                    Color.WHITE
            );

    codeText.setGravity(
            Gravity.CENTER
    );

    codeText.setTypeface(
            Typeface.create(
                    "sans-serif",
                    Typeface.BOLD
            )
    );

    codeText.setLetterSpacing(
            0.08f
    );

    LinearLayout.LayoutParams codeParams =
            new LinearLayout.LayoutParams(
                    -1,
                    dp(20)
            );

    codeParams.setMargins(
            0,
            dp(3),
            0,
            0
    );

    item.addView(
            codeText,
            codeParams
    );


    return item;
}

// =====================================================
// DESTINATION CARD
// =====================================================

private LinearLayout destinationCard(
        int iconRes,
        String name,
        String backgroundColor,
        String accentColor
) {

    LinearLayout card =
            new LinearLayout(this);

    card.setOrientation(
            LinearLayout.HORIZONTAL
    );

    card.setGravity(
            Gravity.CENTER_VERTICAL
    );

    card.setPadding(
            dp(10),
            0,
            dp(10),
            0
    );

    GradientDrawable cardBg =
            new GradientDrawable();

    cardBg.setColor(
            Color.parseColor(backgroundColor)
    );

    cardBg.setCornerRadius(
            dp(16)
    );

    cardBg.setStroke(
            dp(1),
            Color.parseColor("#DCE5F5")
    );

    card.setBackground(
            cardBg
    );

    // =================================================
    // COUNTRY LOGO
    // =================================================

    FrameLayout logoBox =
            new FrameLayout(this);

    GradientDrawable logoBg =
            new GradientDrawable();

    logoBg.setColor(
            Color.WHITE
    );

    logoBg.setCornerRadius(
            dp(11)
    );

    logoBox.setBackground(
            logoBg
    );

    ImageView logo =
            new ImageView(this);

    logo.setImageResource(
            iconRes
    );

    logo.setScaleType(
            ImageView.ScaleType.CENTER_INSIDE
    );

    logo.setPadding(
            dp(3),
            dp(3),
            dp(3),
            dp(3)
    );

    logoBox.addView(
            logo,
            new FrameLayout.LayoutParams(
                    -1,
                    -1
            )
    );

    card.addView(
            logoBox,
            new LinearLayout.LayoutParams(
                    dp(40),
                    dp(40)
            )
    );

    // =================================================
    // COUNTRY NAME
    // =================================================

    TextView nameText =
            text(
                    name,
                    12,
                    Color.parseColor("#102B52")
            );

    nameText.setTypeface(
            Typeface.create(
                    "sans-serif",
                    Typeface.BOLD
            )
    );

    nameText.setGravity(
            Gravity.CENTER_VERTICAL
    );

    LinearLayout.LayoutParams nameParams =
            new LinearLayout.LayoutParams(
                    0,
                    -1,
                    1f
            );

    nameParams.setMargins(
            dp(10),
            0,
            0,
            0
    );

    card.addView(
            nameText,
            nameParams
    );

    return card;
}
   
// =====================================================
// APPLICATION OVERVIEW STAT
// =====================================================

private LinearLayout applicationOverviewStat(
        String number,
        String label
) {

    LinearLayout block =
            new LinearLayout(this);

    block.setOrientation(
            LinearLayout.VERTICAL
    );

    block.setGravity(
            Gravity.CENTER_VERTICAL
    );

    TextView numberText =
            text(
                    number,
                    20,
                    Color.WHITE
            );

    numberText.setTypeface(
            Typeface.create(
                    "sans-serif",
                    Typeface.BOLD
            )
    );

    block.addView(
            numberText,
            new LinearLayout.LayoutParams(
                    -1,
                    dp(27)
            )
    );

    TextView labelText =
            text(
                    label,
                    10,
                    Color.parseColor("#C9D6F5")
            );

    labelText.setTypeface(
            Typeface.create(
                    "sans-serif",
                    Typeface.NORMAL
            )
    );

    block.addView(
            labelText,
            new LinearLayout.LayoutParams(
                    -1,
                    dp(20)
            )
    );

    return block;
}   
    

// =====================================================
// APPLICATION STEP ITEM — PREMIUM NAVY
// =====================================================

private LinearLayout applicationStepItem(
        String number,
        String icon,
        String title,
        String subtitle
) {

    LinearLayout item =
            new LinearLayout(this);

    item.setOrientation(
            LinearLayout.VERTICAL
    );

    item.setGravity(
            Gravity.CENTER_HORIZONTAL
    );

    item.setPadding(
            dp(5),
            dp(7),
            dp(5),
            dp(7)
    );

    // =================================================
    // ICON CONTAINER
    // =================================================

    FrameLayout finalIcon =
            new FrameLayout(this);

    GradientDrawable iconBg =
            new GradientDrawable(
                    GradientDrawable.Orientation.TL_BR,
                    new int[]{
                            Color.parseColor("#193B70"),
                            Color.parseColor("#10264A")
                    }
            );

    iconBg.setShape(
            GradientDrawable.OVAL
    );

    iconBg.setStroke(
            dp(1),
            Color.parseColor("#397FEA")
    );

    finalIcon.setBackground(iconBg);

    finalIcon.setElevation(dp(3));

    // =================================================
    // MAIN ICON
    // =================================================

    TextView iconText =
            text(
                    icon,
                    21,
                    Color.parseColor("#65D9FF")
            );

    iconText.setGravity(
            Gravity.CENTER
    );

    iconText.setTypeface(
            Typeface.DEFAULT_BOLD
    );

    finalIcon.addView(
            iconText,
            new FrameLayout.LayoutParams(
                    -1,
                    -1
            )
    );

    // =================================================
    // NUMBER BADGE
    // =================================================

    TextView numberBadge =
            text(
                    number,
                    9,
                    Color.WHITE
            );

    numberBadge.setGravity(
            Gravity.CENTER
    );

    numberBadge.setTypeface(
            Typeface.DEFAULT_BOLD
    );

    GradientDrawable numberBg =
            new GradientDrawable(
                    GradientDrawable.Orientation.TL_BR,
                    new int[]{
                            Color.parseColor("#36B9FF"),
                            Color.parseColor("#5365E8")
                    }
            );

    numberBg.setShape(
            GradientDrawable.OVAL
    );

    numberBadge.setBackground(numberBg);

    FrameLayout.LayoutParams numberParams =
            new FrameLayout.LayoutParams(
                    dp(19),
                    dp(19),
                    Gravity.TOP | Gravity.END
            );

    numberParams.setMargins(
            0,
            -dp(2),
            -dp(2),
            0
    );

    finalIcon.addView(
            numberBadge,
            numberParams
    );

    item.addView(
            finalIcon,
            new LinearLayout.LayoutParams(
                    dp(44),
                    dp(44)
            )
    );

    // =================================================
    // TITLE
    // =================================================

    TextView titleText =
            text(
                    title,
                    11,
                    Color.WHITE
            );

    titleText.setGravity(
            Gravity.CENTER
    );

    titleText.setTypeface(
            Typeface.DEFAULT_BOLD
    );

    titleText.setMaxLines(2);

    LinearLayout.LayoutParams titleParams =
            new LinearLayout.LayoutParams(
                    -1,
                    -2
            );

    titleParams.setMargins(
            0,
            dp(7),
            0,
            dp(2)
    );

    item.addView(
            titleText,
            titleParams
    );

    // =================================================
    // SUBTITLE
    // =================================================

    TextView subtitleText =
            text(
                    subtitle,
                    9,
                    Color.parseColor("#AFC5E8")
            );

    subtitleText.setGravity(
            Gravity.CENTER
    );

    subtitleText.setMaxLines(2);

    item.addView(
            subtitleText,
            new LinearLayout.LayoutParams(
                    -1,
                    -2
            )
    );

    return item;
}


// =====================================================
// MAIN MENU - NAVIGATION DRAWER
// =====================================================

private void showMainMenu() {

    // =================================================
    // PREVENT DUPLICATE DRAWER
    // =================================================

    View existingDrawer =
            getWindow()
                    .getDecorView()
                    .findViewWithTag("MAIN_DRAWER");

    if (existingDrawer != null) {
        return;
    }


    // =================================================
    // FULL SCREEN OVERLAY
    // =================================================

    final FrameLayout drawerOverlay =
            new FrameLayout(this);

    drawerOverlay.setTag(
            "MAIN_DRAWER"
    );

    drawerOverlay.setBackgroundColor(
            Color.TRANSPARENT
    );


    // =================================================
    // DARK SCRIM
    // =================================================

    final View scrim =
            new View(this);

    scrim.setBackgroundColor(
            Color.parseColor("#66000000")
    );

    scrim.setAlpha(0f);


    drawerOverlay.addView(
            scrim,
            new FrameLayout.LayoutParams(
                    -1,
                    -1
            )
    );


    // =================================================
    // DRAWER
    // =================================================

    final int screenWidth =
            getResources()
                    .getDisplayMetrics()
                    .widthPixels;

    final int drawerWidth =
        (int) (screenWidth * 0.70f);

    final LinearLayout drawer =
            new LinearLayout(this);

    drawer.setOrientation(
            LinearLayout.VERTICAL
    );

    drawer.setPadding(
        0,
        0,
        0,
        dp(20)
);

    drawer.setBackgroundColor(
            Color.rgb(
                    245,
                    247,
                    252
            )
    );

    drawer.setElevation(
            dp(16)
    );


    // =================================================
// DRAWER HEADER
// =================================================

LinearLayout drawerHeader =
        new LinearLayout(this);

drawerHeader.setOrientation(
        LinearLayout.HORIZONTAL
);

drawerHeader.setGravity(
        Gravity.CENTER_VERTICAL
);

drawerHeader.setPadding(
        dp(16),
        dp(14),
        dp(16),
        dp(14)
);
    
// =================================================
// HEADER BACKGROUND — SAME AS NEW APPLICATION
// =================================================

drawerHeader.setBackgroundResource(
        R.drawable.drawer_world_bg
);
    
// =================================================
// ADD HEADER
// =================================================

LinearLayout.LayoutParams headerParams =
        new LinearLayout.LayoutParams(
                -1,
                dp(120)
        );

headerParams.setMargins(
        0,
        0,
        0,
        dp(10)
);

drawer.addView(
        drawerHeader,
        headerParams
);
// =================================================
// DRAWER CONTENT
// =================================================

LinearLayout drawerContent =
        new LinearLayout(this);

drawerContent.setOrientation(
        LinearLayout.VERTICAL
);   
   // =================================================
// DRAWER CONTENT BACKGROUND
// =================================================

FrameLayout contentFrame =
        new FrameLayout(this);

contentFrame.setBackgroundResource(
        R.drawable.drawer_content_bg
);

ScrollView drawerScroll =
        new ScrollView(this);

drawerScroll.setFillViewport(true);
drawerScroll.setVerticalScrollBarEnabled(false);

drawerContent.setBackgroundColor(
        Color.TRANSPARENT
);

drawerScroll.addView(
        drawerContent,
        new ScrollView.LayoutParams(
                -1,
                -2
        )
);

contentFrame.addView(
        drawerScroll,
        new FrameLayout.LayoutParams(
                -1,
                -1
        )
);

drawer.addView(
        contentFrame,
        new LinearLayout.LayoutParams(
                -1,
                0,
                1f
        )
); 
    
// =====================================================
// DASHBOARD
// =====================================================

LinearLayout dashboardItem =
        new LinearLayout(this);

dashboardItem.setOrientation(
        LinearLayout.HORIZONTAL
);

dashboardItem.setGravity(
        Gravity.CENTER_VERTICAL
);

dashboardItem.setPadding(
        dp(12),
        0,
        dp(12),
        0
);

// =====================================================
// DASHBOARD — PREMIUM AQUA GRADIENT
// =====================================================

GradientDrawable dashboardBg =
        new GradientDrawable(
                GradientDrawable.Orientation.RIGHT_LEFT,
                new int[]{
                        Color.parseColor("#F2FCFE"),
                        Color.parseColor("#00FFF0"),
                        Color.parseColor("#78FFD6")
                }
        );

dashboardBg.setCornerRadius(dp(16));

dashboardBg.setStroke(
        dp(1),
        Color.parseColor("#B8F5EE")
);

dashboardItem.setBackground(dashboardBg);

dashboardItem.setElevation(dp(3));
  
// =====================================================
// DASHBOARD ACTIVE LEFT ACCENT
// =====================================================

View dashboardLeftAccent =
        new View(this);

GradientDrawable dashboardLeftAccentBg =
        new GradientDrawable();

dashboardLeftAccentBg.setColor(
        Color.parseColor("#4F46E5")
);

dashboardLeftAccentBg.setCornerRadii(
        new float[]{
                dp(4), dp(4),
                0, 0,
                0, 0,
                dp(4), dp(4)
        }
);

dashboardLeftAccent.setBackground(
        dashboardLeftAccentBg
);

LinearLayout.LayoutParams dashboardLeftAccentParams =
        new LinearLayout.LayoutParams(
                dp(4),
                dp(42)
        );

dashboardLeftAccentParams.gravity =
        Gravity.CENTER_VERTICAL;

dashboardItem.addView(
        dashboardLeftAccent,
        0,
        dashboardLeftAccentParams
);
    
// =====================================================
// DASHBOARD ICON BOX
// =====================================================

FrameLayout dashboardIconBox =
        new FrameLayout(this);

GradientDrawable dashboardIconBg =
        new GradientDrawable();

dashboardIconBg.setShape(
        GradientDrawable.OVAL
);

dashboardIconBg.setColor(
        Color.parseColor("#D8E9FF")
);

dashboardIconBg.setStroke(
        dp(1),
        Color.parseColor("#C7DDFF")
);

dashboardIconBox.setBackground(
        dashboardIconBg
);

// =====================================================
// DASHBOARD ICON
// =====================================================

ImageView dashboardIcon =
        new ImageView(this);

dashboardIcon.setImageResource(
        R.drawable.ic_dashboard_premium
);

dashboardIcon.setScaleType(
        ImageView.ScaleType.CENTER
);

dashboardIconBox.addView(
        dashboardIcon,
        new FrameLayout.LayoutParams(
                -1,
                -1
        )
);

LinearLayout.LayoutParams dashboardIconParams =
        new LinearLayout.LayoutParams(
                dp(42),
                dp(42)
        );

dashboardIconParams.setMargins(
        dp(10),
        0,
        0,
        0
);

dashboardItem.addView(
        dashboardIconBox,
        dashboardIconParams
);

// =====================================================
// DASHBOARD TEXT CONTAINER
// =====================================================

LinearLayout dashboardTextContainer =
        new LinearLayout(this);

dashboardTextContainer.setOrientation(
        LinearLayout.VERTICAL
);

dashboardTextContainer.setGravity(
        Gravity.CENTER_VERTICAL
);

// =====================================================
// DASHBOARD TITLE
// =====================================================

TextView dashboardText =
        text(
                "Dashboard",
                16,
                Color.parseColor("#102B52")
        );

dashboardText.setTypeface(
        Typeface.create(
                "sans-serif-medium",
                Typeface.NORMAL
        )
);

dashboardText.setLetterSpacing(
        0.01f
);

// =====================================================
// ADD TEXTS
// =====================================================

dashboardTextContainer.addView(
        dashboardText,
        new LinearLayout.LayoutParams(
                -1,
                dp(22)
        )
);


// =====================================================
// TEXT CONTAINER PARAMS
// =====================================================

LinearLayout.LayoutParams dashboardTextParams =
        new LinearLayout.LayoutParams(
                0,
                -1,
                1f
);

dashboardTextParams.setMargins(
        dp(14),
        0,
        dp(8),
        0
);

// =====================================================
// ADD TEXT CONTAINER
// =====================================================

dashboardItem.addView(
        dashboardTextContainer,
        dashboardTextParams
);

// =====================================================
// DASHBOARD ARROW
// =====================================================

TextView dashboardArrow =
        text(
                "›",
                25,
                Color.parseColor("#4A75B5")
        );

dashboardArrow.setGravity(
        Gravity.CENTER
);

dashboardArrow.setTypeface(
        Typeface.create(
                "sans-serif",
                Typeface.NORMAL
        )
);

dashboardItem.addView(
        dashboardArrow,
        new LinearLayout.LayoutParams(
                dp(26),
                -1
        )
);

// =====================================================
// DASHBOARD MARGINS
// =====================================================

LinearLayout.LayoutParams dashboardParams =
        new LinearLayout.LayoutParams(
                -1,
                dp(62)
        );

dashboardParams.setMargins(
        dp(16),
        dp(2),
        dp(16),
        dp(6)
);

// =====================================================
// ADD DASHBOARD
// =====================================================

drawerContent.addView(
        dashboardItem,
        dashboardParams
);
// =====================================================
// DASHBOARD CLICK
// =====================================================

dashboardItem.setOnClickListener(
        v -> {

            drawerOverlay.animate()
                    .translationX(-drawerOverlay.getWidth())
                    .setDuration(250)
                    .withEndAction(() -> {

                        drawerOverlay.setVisibility(
                                View.GONE
                        );

                        ViewParent parent =
                                drawerOverlay.getParent();

                        if (parent instanceof ViewGroup) {
                            ((ViewGroup) parent).removeView(
                                    drawerOverlay
                            );
                        }

                    })
                    .start();
        }
);
// =====================================================
// SLOTS AVAILABILITY
// =====================================================

LinearLayout slotsItem =
        new LinearLayout(this);

slotsItem.setOrientation(
        LinearLayout.HORIZONTAL
);

slotsItem.setGravity(
        Gravity.CENTER_VERTICAL
);

slotsItem.setPadding(
        dp(12),
        0,
        dp(12),
        0
);

// =====================================================
// SLOTS AVAILABILITY — PREMIUM AQUA GRADIENT
// =====================================================

GradientDrawable slotsBg =
        new GradientDrawable(
                GradientDrawable.Orientation.RIGHT_LEFT,
                new int[]{
                        Color.parseColor("#F2FCFE"),
                        Color.parseColor("#00FFF0"),
                        Color.parseColor("#78FFD6")
                }
        );

slotsBg.setCornerRadius(dp(16));

slotsBg.setStroke(
        dp(1),
        Color.parseColor("#B8F5EE")
);

slotsItem.setBackground(slotsBg);

slotsItem.setElevation(dp(3));

// =====================================================
// ICON BOX
// =====================================================

FrameLayout slotsIconBox =
        new FrameLayout(this);

GradientDrawable slotsIconBg =
        new GradientDrawable();

slotsIconBg.setShape(
        GradientDrawable.OVAL
);

slotsIconBg.setColor(
        Color.parseColor("#D5ECFF")
);

slotsIconBox.setBackground(
        slotsIconBg
);

// =====================================================
// ICON
// =====================================================

ImageView slotsIcon =
        new ImageView(this);

slotsIcon.setImageResource(
        R.drawable.ic_slots_premium
);

slotsIcon.setScaleType(
        ImageView.ScaleType.CENTER
);

slotsIconBox.addView(
        slotsIcon,
        new FrameLayout.LayoutParams(
                -1,
                -1
        )
);

slotsItem.addView(
        slotsIconBox,
        new LinearLayout.LayoutParams(
                dp(42),
                dp(42)
        )
);

// =====================================================
// TEXT
// =====================================================

TextView slotsText =
        text(
                "Slots Availability",
                16,
                Color.parseColor("#102B52")
        );

slotsText.setTypeface(
        Typeface.create(
                "sans-serif",
                Typeface.BOLD
        )
);

slotsText.setGravity(
        Gravity.CENTER_VERTICAL
);

slotsText.setLetterSpacing(
        0.01f
);

LinearLayout.LayoutParams slotsTextParams =
        new LinearLayout.LayoutParams(
                0,
                -1,
                1f
);

slotsTextParams.setMargins(
        dp(14),
        0,
        dp(8),
        0
);

slotsItem.addView(
        slotsText,
        slotsTextParams
);

// =====================================================
// ARROW
// =====================================================

TextView slotsArrow =
        text(
                "›",
                28,
                Color.parseColor("#1656A8")
        );

slotsArrow.setGravity(
        Gravity.CENTER
);

slotsItem.addView(
        slotsArrow,
        new LinearLayout.LayoutParams(
                dp(28),
                -1
        )
);

// =====================================================
// MARGINS
// =====================================================

LinearLayout.LayoutParams slotsParams =
        new LinearLayout.LayoutParams(
                -1,
                dp(62)
        );

slotsParams.setMargins(
        dp(16),
        dp(2),
        dp(16),
        dp(6)
);

// =====================================================
// ADD SLOTS
// =====================================================

drawerContent.addView(
        slotsItem,
        slotsParams
);
   // =====================================================
// SLOTS AVAILABILITY CLICK
// =====================================================

slotsItem.setOnClickListener(
        v -> {

            // Close drawer
            ViewParent parent =
                    drawerOverlay.getParent();

            if (parent instanceof ViewGroup) {

                ((ViewGroup) parent).removeView(
                        drawerOverlay
                );
            }

            // Open Appointments
            showAppointments();
        }
); 
// =====================================================
// APPLICATIONS
// =====================================================

LinearLayout applicationsItem =
        new LinearLayout(this);

applicationsItem.setOrientation(
        LinearLayout.HORIZONTAL
);

applicationsItem.setGravity(
        Gravity.CENTER_VERTICAL
);

applicationsItem.setPadding(
        dp(12),
        0,
        dp(12),
        0
);

// =====================================================
// APPLICATIONS — PREMIUM AQUA GRADIENT
// =====================================================

GradientDrawable applicationsBg =
        new GradientDrawable(
                GradientDrawable.Orientation.RIGHT_LEFT,
                new int[]{
                        Color.parseColor("#F2FCFE"),
                        Color.parseColor("#00FFF0"),
                        Color.parseColor("#78FFD6")
                }
        );

applicationsBg.setCornerRadius(dp(16));

applicationsBg.setStroke(
        dp(1),
        Color.parseColor("#B8F5EE")
);

applicationsItem.setBackground(applicationsBg);

applicationsItem.setElevation(dp(3));

// =====================================================
// APPLICATIONS ICON BOX
// =====================================================

FrameLayout applicationsIconBox =
        new FrameLayout(this);

GradientDrawable applicationsIconBg =
        new GradientDrawable();

applicationsIconBg.setShape(
        GradientDrawable.OVAL
);

applicationsIconBg.setColor(
        Color.parseColor("#E3DAFF")
);

applicationsIconBox.setBackground(
        applicationsIconBg
);

// =====================================================
// APPLICATIONS ICON
// =====================================================

ImageView applicationsIcon =
        new ImageView(this);

applicationsIcon.setImageResource(
        R.drawable.ic_applications_premium
);

applicationsIcon.setScaleType(
        ImageView.ScaleType.CENTER
);

applicationsIconBox.addView(
        applicationsIcon,
        new FrameLayout.LayoutParams(
                -1,
                -1
        )
);

applicationsItem.addView(
        applicationsIconBox,
        new LinearLayout.LayoutParams(
                dp(42),
                dp(42)
        )
);

// =====================================================
// APPLICATIONS TITLE ROW
// =====================================================

LinearLayout applicationsTitleRow =
        new LinearLayout(this);

applicationsTitleRow.setOrientation(
        LinearLayout.HORIZONTAL
);

applicationsTitleRow.setGravity(
        Gravity.CENTER_VERTICAL
);

// TITLE
TextView applicationsText =
        text(
                "Applications",
                16,
                Color.parseColor("#102B52")
        );

applicationsText.setTypeface(
        Typeface.create(
                "sans-serif",
                Typeface.BOLD
        )
);

applicationsText.setGravity(
        Gravity.CENTER_VERTICAL
);

applicationsText.setLetterSpacing(
        0.01f
);

applicationsTitleRow.addView(
        applicationsText,
        new LinearLayout.LayoutParams(
                -2,
                dp(28)
        )
);

// GLOBAL BADGE
TextView applicationsGlobal =
        text(
                "GLOBAL",
                8,
                Color.WHITE
        );

applicationsGlobal.setGravity(
        Gravity.CENTER
);

applicationsGlobal.setTypeface(
        Typeface.create(
                "sans-serif",
                Typeface.BOLD
        )
);

applicationsGlobal.setLetterSpacing(
        0.08f
);

GradientDrawable applicationsGlobalBg =
        new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{
                        Color.parseColor("#7C3AED"),
                        Color.parseColor("#4F46E5")
                }
        );

applicationsGlobalBg.setCornerRadius(
        dp(6)
);

applicationsGlobal.setBackground(
        applicationsGlobalBg
);

LinearLayout.LayoutParams globalParams =
        new LinearLayout.LayoutParams(
                dp(48),
                dp(17)
        );

globalParams.setMargins(
        dp(8),
        0,
        0,
        0
);

applicationsTitleRow.addView(
        applicationsGlobal,
        globalParams
);

// ADD TITLE ROW
applicationsItem.addView(
        applicationsTitleRow,
        new LinearLayout.LayoutParams(
                0,
                -1,
                1f
        )
);


// =====================================================
// APPLICATIONS ARROW
// =====================================================

TextView applicationsArrow =
        text(
                "›",
                28,
                Color.parseColor("#6B4FD3")
        );

applicationsArrow.setGravity(
        Gravity.CENTER
);

applicationsArrow.setTypeface(
        Typeface.create(
                "sans-serif",
                Typeface.NORMAL
        )
);

applicationsItem.addView(
        applicationsArrow,
        new LinearLayout.LayoutParams(
                dp(28),
                -1
        )
);

// =====================================================
// APPLICATIONS MARGINS
// =====================================================

LinearLayout.LayoutParams applicationsParams =
        new LinearLayout.LayoutParams(
                -1,
                dp(62)
        );

applicationsParams.setMargins(
        dp(16),
        dp(2),
        dp(16),
        dp(6)
);

// =====================================================
// ADD APPLICATIONS
// =====================================================

drawerContent.addView(
        applicationsItem,
        applicationsParams
);
// =====================================================
// APPLICATIONS CLICK
// =====================================================

applicationsItem.setOnClickListener(
        new View.OnClickListener() {

            @Override
            public void onClick(View v) {

                View drawerView =
                        getWindow()
                                .getDecorView()
                                .findViewWithTag(
                                        "MAIN_DRAWER"
                                );

                if (drawerView != null) {

                    ((ViewGroup) drawerView.getParent())
                            .removeView(drawerView);
                }

                showApplications();
            }
        }
);
// =====================================================
// SMART ALERTS — PRO
// =====================================================

LinearLayout smartAlertsItem =
        new LinearLayout(this);

smartAlertsItem.setOrientation(
        LinearLayout.HORIZONTAL
);

smartAlertsItem.setGravity(
        Gravity.CENTER_VERTICAL
);

smartAlertsItem.setPadding(
        dp(16),
        0,
        dp(12),
        0
);

// =====================================================
// ICON BOX
// =====================================================

FrameLayout smartAlertsIconBox =
        new FrameLayout(this);

GradientDrawable smartAlertsIconBg =
        new GradientDrawable();

smartAlertsIconBg.setShape(
        GradientDrawable.OVAL
);

smartAlertsIconBg.setColor(
        Color.parseColor("#E8F2FF")
);

smartAlertsIconBox.setBackground(
        smartAlertsIconBg
);

// =====================================================
// ICON
// =====================================================

ImageView smartAlertsIcon =
        new ImageView(this);

smartAlertsIcon.setImageResource(
        R.drawable.ic_notifications_premium
);

smartAlertsIcon.setScaleType(
        ImageView.ScaleType.CENTER
);

smartAlertsIconBox.addView(
        smartAlertsIcon,
        new FrameLayout.LayoutParams(
                -1,
                -1
        )
);

smartAlertsItem.addView(
        smartAlertsIconBox,
        new LinearLayout.LayoutParams(
                dp(42),
                dp(42)
        )
);

// =====================================================
// TEXT CONTAINER
// =====================================================

LinearLayout smartAlertsTextContainer =
        new LinearLayout(this);

smartAlertsTextContainer.setOrientation(
        LinearLayout.VERTICAL
);

smartAlertsTextContainer.setGravity(
        Gravity.CENTER_VERTICAL
);

LinearLayout.LayoutParams smartAlertsTextContainerParams =
        new LinearLayout.LayoutParams(
                0,
                -1,
                1f
);

smartAlertsTextContainerParams.setMargins(
        dp(14),
        0,
        dp(8),
        0
);

smartAlertsItem.addView(
        smartAlertsTextContainer,
        smartAlertsTextContainerParams
);

// =====================================================
// TITLE
// =====================================================

TextView smartAlertsText =
        text(
                "Smart Alerts",
                16,
                Color.parseColor("#102B52")
        );

smartAlertsText.setTypeface(
        Typeface.create(
                "sans-serif",
                Typeface.BOLD
        )
);

smartAlertsText.setGravity(
        Gravity.CENTER_VERTICAL
);

smartAlertsText.setLetterSpacing(
        0.01f
);

smartAlertsTextContainer.addView(
        smartAlertsText,
        new LinearLayout.LayoutParams(
                -1,
                dp(28)
        )
);

// =====================================================
// PRO BADGE
// =====================================================

TextView smartAlertsPro =
        text(
                "PRO",
                9,
                Color.WHITE
        );

smartAlertsPro.setGravity(
        Gravity.CENTER
);

smartAlertsPro.setTypeface(
        Typeface.create(
                "sans-serif",
                Typeface.BOLD
        )
);

GradientDrawable smartAlertsProBg =
        new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{
                        Color.parseColor("#7C3AED"),
                        Color.parseColor("#2563EB")
                }
        );

smartAlertsProBg.setCornerRadius(
        dp(6)
);

smartAlertsPro.setBackground(
        smartAlertsProBg
);

smartAlertsTextContainer.addView(
        smartAlertsPro,
        new LinearLayout.LayoutParams(
                dp(34),
                dp(17)
        )
);

// =====================================================
// ARROW
// =====================================================

TextView smartAlertsArrow =
        text(
                "›",
                28,
                Color.parseColor("#1656A8")
        );

smartAlertsArrow.setGravity(
        Gravity.CENTER
);

smartAlertsItem.addView(
        smartAlertsArrow,
        new LinearLayout.LayoutParams(
                dp(28),
                -1
        )
);

// =====================================================
// MARGINS
// =====================================================

LinearLayout.LayoutParams smartAlertsParams =
        new LinearLayout.LayoutParams(
                -1,
                dp(58)
        );

smartAlertsParams.setMargins(
        dp(16),
        dp(0),
        dp(16),
        dp(2)
);

// =====================================================
// ADD
// =====================================================

drawerContent.addView(
        smartAlertsItem,
        smartAlertsParams
);

    // =====================================================
// DOCUMENTS
// =====================================================

LinearLayout documentsItem =
        new LinearLayout(this);

documentsItem.setOrientation(
        LinearLayout.HORIZONTAL
);

documentsItem.setGravity(
        Gravity.CENTER_VERTICAL
);

documentsItem.setPadding(
        dp(16),
        0,
        dp(12),
        0
);

// =====================================================
// ICON BOX
// =====================================================

FrameLayout documentsIconBox =
        new FrameLayout(this);

GradientDrawable documentsIconBg =
        new GradientDrawable();

documentsIconBg.setShape(
        GradientDrawable.OVAL
);

documentsIconBg.setColor(
        Color.parseColor("#E8F2FF")
);

documentsIconBox.setBackground(
        documentsIconBg
);

// =====================================================
// ICON
// =====================================================

ImageView documentsIcon =
        new ImageView(this);

documentsIcon.setImageResource(
        R.drawable.ic_documents_premium
);

documentsIcon.setScaleType(
        ImageView.ScaleType.CENTER
);

documentsIconBox.addView(
        documentsIcon,
        new FrameLayout.LayoutParams(
                -1,
                -1
        )
);

documentsItem.addView(
        documentsIconBox,
        new LinearLayout.LayoutParams(
                dp(42),
                dp(42)
        )
);

// =====================================================
// TEXT
// =====================================================

TextView documentsText =
        text(
                "Documents",
                16,
                Color.parseColor("#102B52")
        );

documentsText.setTypeface(
        Typeface.create(
                "sans-serif",
                Typeface.BOLD
        )
);

documentsText.setGravity(
        Gravity.CENTER_VERTICAL
);

documentsText.setLetterSpacing(
        0.01f
);

LinearLayout.LayoutParams documentsTextParams =
        new LinearLayout.LayoutParams(
                0,
                -1,
                1f
);

documentsTextParams.setMargins(
        dp(14),
        0,
        dp(8),
        0
);

documentsItem.addView(
        documentsText,
        documentsTextParams
);

// =====================================================
// ARROW
// =====================================================

TextView documentsArrow =
        text(
                "›",
                28,
                Color.parseColor("#1656A8")
        );

documentsArrow.setGravity(
        Gravity.CENTER
);

documentsItem.addView(
        documentsArrow,
        new LinearLayout.LayoutParams(
                dp(28),
                -1
        )
);

// =====================================================
// MARGINS
// =====================================================

LinearLayout.LayoutParams documentsParams =
        new LinearLayout.LayoutParams(
                -1,
                dp(58)
        );

documentsParams.setMargins(
        dp(16),
        dp(0),
        dp(16),
        dp(2)
);

// =====================================================
// ADD
// =====================================================

drawerContent.addView(
        documentsItem,
        documentsParams
);
   // =====================================================
// PAYMENTS
// =====================================================

LinearLayout paymentsItem =
        new LinearLayout(this);

paymentsItem.setOrientation(
        LinearLayout.HORIZONTAL
);

paymentsItem.setGravity(
        Gravity.CENTER_VERTICAL
);

paymentsItem.setPadding(
        dp(16),
        0,
        dp(12),
        0
);

// =====================================================
// ICON BOX
// =====================================================

FrameLayout paymentsIconBox =
        new FrameLayout(this);

GradientDrawable paymentsIconBg =
        new GradientDrawable();

paymentsIconBg.setShape(
        GradientDrawable.OVAL
);

paymentsIconBg.setColor(
        Color.parseColor("#E8F2FF")
);

paymentsIconBox.setBackground(
        paymentsIconBg
);

// =====================================================
// ICON
// =====================================================

ImageView paymentsIcon =
        new ImageView(this);

paymentsIcon.setImageResource(
        R.drawable.ic_payments_premium
);

paymentsIcon.setScaleType(
        ImageView.ScaleType.CENTER
);

paymentsIconBox.addView(
        paymentsIcon,
        new FrameLayout.LayoutParams(
                -1,
                -1
        )
);

paymentsItem.addView(
        paymentsIconBox,
        new LinearLayout.LayoutParams(
                dp(42),
                dp(42)
        )
);

// =====================================================
// TEXT
// =====================================================

TextView paymentsText =
        text(
                "Payments",
                16,
                Color.parseColor("#102B52")
        );

paymentsText.setTypeface(
        Typeface.create(
                "sans-serif",
                Typeface.BOLD
        )
);

paymentsText.setGravity(
        Gravity.CENTER_VERTICAL
);

paymentsText.setLetterSpacing(
        0.01f
);

LinearLayout.LayoutParams paymentsTextParams =
        new LinearLayout.LayoutParams(
                0,
                -1,
                1f
);

paymentsTextParams.setMargins(
        dp(14),
        0,
        dp(8),
        0
);

paymentsItem.addView(
        paymentsText,
        paymentsTextParams
);

// =====================================================
// ARROW
// =====================================================

TextView paymentsArrow =
        text(
                "›",
                28,
                Color.parseColor("#1656A8")
        );

paymentsArrow.setGravity(
        Gravity.CENTER
);

paymentsItem.addView(
        paymentsArrow,
        new LinearLayout.LayoutParams(
                dp(28),
                -1
        )
);

// =====================================================
// MARGINS
// =====================================================

LinearLayout.LayoutParams paymentsParams =
        new LinearLayout.LayoutParams(
                -1,
                dp(58)
        );

paymentsParams.setMargins(
        dp(16),
        dp(0),
        dp(16),
        dp(2)
);

// =====================================================
// ADD
// =====================================================

drawerContent.addView(
        paymentsItem,
        paymentsParams
);
   
// =====================================================
// MULTI-CENTER MONITORING — PRO
// =====================================================

LinearLayout multiCenterItem =
        new LinearLayout(this);

multiCenterItem.setOrientation(
        LinearLayout.HORIZONTAL
);

multiCenterItem.setGravity(
        Gravity.CENTER_VERTICAL
);

multiCenterItem.setPadding(
        dp(16),
        0,
        dp(12),
        0
);

// =====================================================
// ICON BOX
// =====================================================

FrameLayout multiCenterIconBox =
        new FrameLayout(this);

GradientDrawable multiCenterIconBg =
        new GradientDrawable();

multiCenterIconBg.setShape(
        GradientDrawable.OVAL
);

multiCenterIconBg.setColor(
        Color.parseColor("#E8F2FF")
);

multiCenterIconBox.setBackground(
        multiCenterIconBg
);

// =====================================================
// ICON
// =====================================================

ImageView multiCenterIcon =
        new ImageView(this);

multiCenterIcon.setImageResource(
        R.drawable.ic_monitoring_premium
);

multiCenterIcon.setScaleType(
        ImageView.ScaleType.CENTER
);

multiCenterIconBox.addView(
        multiCenterIcon,
        new FrameLayout.LayoutParams(
                -1,
                -1
        )
);

multiCenterItem.addView(
        multiCenterIconBox,
        new LinearLayout.LayoutParams(
                dp(42),
                dp(42)
        )
);

// =====================================================
// TEXT CONTAINER
// =====================================================

LinearLayout multiCenterTextContainer =
        new LinearLayout(this);

multiCenterTextContainer.setOrientation(
        LinearLayout.VERTICAL
);

multiCenterTextContainer.setGravity(
        Gravity.CENTER_VERTICAL
);

LinearLayout.LayoutParams multiCenterTextContainerParams =
        new LinearLayout.LayoutParams(
                0,
                -1,
                1f
);

multiCenterTextContainerParams.setMargins(
        dp(14),
        0,
        dp(8),
        0
);

multiCenterItem.addView(
        multiCenterTextContainer,
        multiCenterTextContainerParams
);

// =====================================================
// TITLE
// =====================================================

TextView multiCenterText =
        text(
                "Multi-Center Monitoring",
                16,
                Color.parseColor("#102B52")
        );

multiCenterText.setTypeface(
        Typeface.create(
                "sans-serif",
                Typeface.BOLD
        )
);

multiCenterText.setGravity(
        Gravity.CENTER_VERTICAL
);

multiCenterText.setLetterSpacing(
        0.01f
);

multiCenterTextContainer.addView(
        multiCenterText,
        new LinearLayout.LayoutParams(
                -1,
                dp(28)
        )
);

// =====================================================
// PRO BADGE
// =====================================================

TextView multiCenterPro =
        text(
                "PRO",
                9,
                Color.WHITE
        );

multiCenterPro.setGravity(
        Gravity.CENTER
);

multiCenterPro.setTypeface(
        Typeface.create(
                "sans-serif",
                Typeface.BOLD
        )
);

GradientDrawable multiCenterProBg =
        new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{
                        Color.parseColor("#7C3AED"),
                        Color.parseColor("#2563EB")
                }
        );

multiCenterProBg.setCornerRadius(
        dp(6)
);

multiCenterPro.setBackground(
        multiCenterProBg
);

multiCenterTextContainer.addView(
        multiCenterPro,
        new LinearLayout.LayoutParams(
                dp(34),
                dp(17)
        )
);

// =====================================================
// ARROW
// =====================================================

TextView multiCenterArrow =
        text(
                "›",
                28,
                Color.parseColor("#1656A8")
        );

multiCenterArrow.setGravity(
        Gravity.CENTER
);

multiCenterItem.addView(
        multiCenterArrow,
        new LinearLayout.LayoutParams(
                dp(28),
                -1
        )
);

// =====================================================
// MARGINS
// =====================================================

LinearLayout.LayoutParams multiCenterParams =
        new LinearLayout.LayoutParams(
                -1,
                dp(58)
        );

multiCenterParams.setMargins(
        dp(16),
        dp(0),
        dp(16),
        dp(2)
);

// =====================================================
// ADD
// =====================================================

drawerContent.addView(
        multiCenterItem,
        multiCenterParams
);

    // =====================================================
// SETTINGS
// =====================================================

LinearLayout settingsItem =
        new LinearLayout(this);

settingsItem.setOrientation(
        LinearLayout.HORIZONTAL
);

settingsItem.setGravity(
        Gravity.CENTER_VERTICAL
);

settingsItem.setPadding(
        dp(16),
        0,
        dp(12),
        0
);

// =====================================================
// ICON BOX
// =====================================================

FrameLayout settingsIconBox =
        new FrameLayout(this);

GradientDrawable settingsIconBg =
        new GradientDrawable();

settingsIconBg.setShape(
        GradientDrawable.OVAL
);

settingsIconBg.setColor(
        Color.parseColor("#E8F2FF")
);

settingsIconBox.setBackground(
        settingsIconBg
);

// =====================================================
// ICON
// =====================================================

ImageView settingsIcon =
        new ImageView(this);

settingsIcon.setImageResource(
        R.drawable.ic_settings_premium
);

settingsIcon.setScaleType(
        ImageView.ScaleType.CENTER
);

settingsIconBox.addView(
        settingsIcon,
        new FrameLayout.LayoutParams(
                -1,
                -1
        )
);

settingsItem.addView(
        settingsIconBox,
        new LinearLayout.LayoutParams(
                dp(42),
                dp(42)
        )
);

// =====================================================
// TEXT
// =====================================================

TextView settingsText =
        text(
                "Settings",
                16,
                Color.parseColor("#102B52")
        );

settingsText.setTypeface(
        Typeface.create(
                "sans-serif",
                Typeface.BOLD
        )
);

settingsText.setGravity(
        Gravity.CENTER_VERTICAL
);

settingsText.setLetterSpacing(
        0.01f
);

LinearLayout.LayoutParams settingsTextParams =
        new LinearLayout.LayoutParams(
                0,
                -1,
                1f
);

settingsTextParams.setMargins(
        dp(14),
        0,
        dp(8),
        0
);

settingsItem.addView(
        settingsText,
        settingsTextParams
);

// =====================================================
// ARROW
// =====================================================

TextView settingsArrow =
        text(
                "›",
                28,
                Color.parseColor("#1656A8")
        );

settingsArrow.setGravity(
        Gravity.CENTER
);

settingsItem.addView(
        settingsArrow,
        new LinearLayout.LayoutParams(
                dp(28),
                -1
        )
);

// =====================================================
// MARGINS
// =====================================================

LinearLayout.LayoutParams settingsParams =
        new LinearLayout.LayoutParams(
                -1,
                dp(58)
        );

settingsParams.setMargins(
        dp(16),
        dp(0),
        dp(16),
        dp(2)
);

// =====================================================
// ADD
// =====================================================

drawerContent.addView(
        settingsItem,
        settingsParams
);
   // =====================================================
// HELP & SUPPORT
// =====================================================

LinearLayout helpItem =
        new LinearLayout(this);

helpItem.setOrientation(
        LinearLayout.HORIZONTAL
);

helpItem.setGravity(
        Gravity.CENTER_VERTICAL
);

helpItem.setPadding(
        dp(16),
        0,
        dp(12),
        0
);

// =====================================================
// ICON BOX
// =====================================================

FrameLayout helpIconBox =
        new FrameLayout(this);

GradientDrawable helpIconBg =
        new GradientDrawable();

helpIconBg.setShape(
        GradientDrawable.OVAL
);

helpIconBg.setColor(
        Color.parseColor("#E8F2FF")
);

helpIconBox.setBackground(
        helpIconBg
);

// =====================================================
// ICON
// =====================================================

ImageView helpIcon =
        new ImageView(this);

helpIcon.setImageResource(
        R.drawable.ic_help_premium
);

helpIcon.setScaleType(
        ImageView.ScaleType.CENTER
);

helpIconBox.addView(
        helpIcon,
        new FrameLayout.LayoutParams(
                -1,
                -1
        )
);

helpItem.addView(
        helpIconBox,
        new LinearLayout.LayoutParams(
                dp(42),
                dp(42)
        )
);

// =====================================================
// TEXT
// =====================================================

TextView helpText =
        text(
                "Help & Support",
                16,
                Color.parseColor("#102B52")
        );

helpText.setTypeface(
        Typeface.create(
                "sans-serif",
                Typeface.BOLD
        )
);

helpText.setGravity(
        Gravity.CENTER_VERTICAL
);

helpText.setLetterSpacing(
        0.01f
);

LinearLayout.LayoutParams helpTextParams =
        new LinearLayout.LayoutParams(
                0,
                -1,
                1f
);

helpTextParams.setMargins(
        dp(14),
        0,
        dp(8),
        0
);

helpItem.addView(
        helpText,
        helpTextParams
);

// =====================================================
// ARROW
// =====================================================

TextView helpArrow =
        text(
                "›",
                28,
                Color.parseColor("#1656A8")
        );

helpArrow.setGravity(
        Gravity.CENTER
);

helpItem.addView(
        helpArrow,
        new LinearLayout.LayoutParams(
                dp(28),
                -1
        )
);

// =====================================================
// MARGINS
// =====================================================

LinearLayout.LayoutParams helpParams =
        new LinearLayout.LayoutParams(
                -1,
                dp(58)
        );

helpParams.setMargins(
        dp(16),
        dp(0),
        dp(16),
        dp(2)
);

// =====================================================
// ADD
// =====================================================

drawerContent.addView(
        helpItem,
        helpParams
);
    // =====================================================
// MORE SECTION
// =====================================================

TextView moreTitle =
        text(
                "MORE",
                12,
                Color.parseColor("#6B7C93")
        );

moreTitle.setTypeface(
        Typeface.create(
                "sans-serif",
                Typeface.BOLD
        )
);

moreTitle.setLetterSpacing(
        0.12f
);

LinearLayout.LayoutParams moreTitleParams =
        new LinearLayout.LayoutParams(
                -1,
                dp(36)
        );

moreTitleParams.setMargins(
        dp(20),
        dp(10),
        dp(16),
        dp(0)
);

drawerContent.addView(
        moreTitle,
        moreTitleParams
);
  // =====================================================
// SHARE APP
// =====================================================

LinearLayout shareItem =
        new LinearLayout(this);

shareItem.setOrientation(
        LinearLayout.HORIZONTAL
);

shareItem.setGravity(
        Gravity.CENTER_VERTICAL
);

shareItem.setPadding(
        dp(16),
        0,
        dp(12),
        0
);

// =====================================================
// ICON BOX
// =====================================================

FrameLayout shareIconBox =
        new FrameLayout(this);

GradientDrawable shareIconBg =
        new GradientDrawable();

shareIconBg.setShape(
        GradientDrawable.OVAL
);

shareIconBg.setColor(
        Color.parseColor("#E8F2FF")
);

shareIconBox.setBackground(
        shareIconBg
);

// =====================================================
// ICON
// =====================================================

ImageView shareIcon =
        new ImageView(this);

shareIcon.setImageResource(
        R.drawable.ic_share_premium
);

shareIcon.setScaleType(
        ImageView.ScaleType.CENTER
);

shareIconBox.addView(
        shareIcon,
        new FrameLayout.LayoutParams(
                -1,
                -1
        )
);

shareItem.addView(
        shareIconBox,
        new LinearLayout.LayoutParams(
                dp(42),
                dp(42)
        )
);

// =====================================================
// TEXT
// =====================================================

TextView shareText =
        text(
                "Share App",
                16,
                Color.parseColor("#102B52")
        );

shareText.setTypeface(
        Typeface.create(
                "sans-serif",
                Typeface.BOLD
        )
);

shareText.setGravity(
        Gravity.CENTER_VERTICAL
);

shareText.setLetterSpacing(
        0.01f
);

LinearLayout.LayoutParams shareTextParams =
        new LinearLayout.LayoutParams(
                0,
                -1,
                1f
);

shareTextParams.setMargins(
        dp(14),
        0,
        dp(8),
        0
);

shareItem.addView(
        shareText,
        shareTextParams
);

// =====================================================
// ARROW
// =====================================================

TextView shareArrow =
        text(
                "›",
                28,
                Color.parseColor("#1656A8")
        );

shareArrow.setGravity(
        Gravity.CENTER
);

shareItem.addView(
        shareArrow,
        new LinearLayout.LayoutParams(
                dp(28),
                -1
        )
);

// =====================================================
// MARGINS
// =====================================================

LinearLayout.LayoutParams shareParams =
        new LinearLayout.LayoutParams(
                -1,
                dp(58)
        );

shareParams.setMargins(
        dp(16),
        dp(0),
        dp(16),
        dp(2)
);

// =====================================================
// ADD
// =====================================================

drawerContent.addView(
        shareItem,
        shareParams
);
 // =====================================================
// RATE US
// =====================================================

LinearLayout rateItem =
        new LinearLayout(this);

rateItem.setOrientation(
        LinearLayout.HORIZONTAL
);

rateItem.setGravity(
        Gravity.CENTER_VERTICAL
);

rateItem.setPadding(
        dp(16),
        0,
        dp(12),
        0
);

// =====================================================
// ICON BOX
// =====================================================

FrameLayout rateIconBox =
        new FrameLayout(this);

GradientDrawable rateIconBg =
        new GradientDrawable();

rateIconBg.setShape(
        GradientDrawable.OVAL
);

rateIconBg.setColor(
        Color.parseColor("#E8F2FF")
);

rateIconBox.setBackground(
        rateIconBg
);

// =====================================================
// ICON
// =====================================================

ImageView rateIcon =
        new ImageView(this);

rateIcon.setImageResource(
        R.drawable.ic_rate_premium
);

rateIcon.setScaleType(
        ImageView.ScaleType.CENTER
);

rateIconBox.addView(
        rateIcon,
        new FrameLayout.LayoutParams(
                -1,
                -1
        )
);

rateItem.addView(
        rateIconBox,
        new LinearLayout.LayoutParams(
                dp(42),
                dp(42)
        )
);

// =====================================================
// TEXT
// =====================================================

TextView rateText =
        text(
                "Rate us",
                16,
                Color.parseColor("#102B52")
        );

rateText.setTypeface(
        Typeface.create(
                "sans-serif",
                Typeface.BOLD
        )
);

rateText.setGravity(
        Gravity.CENTER_VERTICAL
);

rateText.setLetterSpacing(
        0.01f
);

LinearLayout.LayoutParams rateTextParams =
        new LinearLayout.LayoutParams(
                0,
                -1,
                1f
);

rateTextParams.setMargins(
        dp(14),
        0,
        dp(8),
        0
);

rateItem.addView(
        rateText,
        rateTextParams
);

// =====================================================
// ARROW
// =====================================================

TextView rateArrow =
        text(
                "›",
                28,
                Color.parseColor("#1656A8")
        );

rateArrow.setGravity(
        Gravity.CENTER
);

rateItem.addView(
        rateArrow,
        new LinearLayout.LayoutParams(
                dp(28),
                -1
        )
);

// =====================================================
// MARGINS
// =====================================================

LinearLayout.LayoutParams rateParams =
        new LinearLayout.LayoutParams(
                -1,
                dp(58)
        );

rateParams.setMargins(
        dp(16),
        dp(0),
        dp(16),
        dp(2)
);

// =====================================================
// ADD
// =====================================================

drawerContent.addView(
        rateItem,
        rateParams
);
    // =====================================================
// FEEDBACK
// =====================================================

LinearLayout feedbackItem =
        new LinearLayout(this);

feedbackItem.setOrientation(
        LinearLayout.HORIZONTAL
);

feedbackItem.setGravity(
        Gravity.CENTER_VERTICAL
);

feedbackItem.setPadding(
        dp(16),
        0,
        dp(12),
        0
);

// =====================================================
// ICON BOX
// =====================================================

FrameLayout feedbackIconBox =
        new FrameLayout(this);

GradientDrawable feedbackIconBg =
        new GradientDrawable();

feedbackIconBg.setShape(
        GradientDrawable.OVAL
);

feedbackIconBg.setColor(
        Color.parseColor("#E8F2FF")
);

feedbackIconBox.setBackground(
        feedbackIconBg
);

// =====================================================
// ICON
// =====================================================

ImageView feedbackIcon =
        new ImageView(this);

feedbackIcon.setImageResource(
        R.drawable.ic_feedback_premium
);

feedbackIcon.setScaleType(
        ImageView.ScaleType.CENTER
);

feedbackIconBox.addView(
        feedbackIcon,
        new FrameLayout.LayoutParams(
                -1,
                -1
        )
);

feedbackItem.addView(
        feedbackIconBox,
        new LinearLayout.LayoutParams(
                dp(42),
                dp(42)
        )
);

// =====================================================
// TEXT
// =====================================================

TextView feedbackText =
        text(
                "Feedback",
                16,
                Color.parseColor("#102B52")
        );

feedbackText.setTypeface(
        Typeface.create(
                "sans-serif",
                Typeface.BOLD
        )
);

feedbackText.setGravity(
        Gravity.CENTER_VERTICAL
);

feedbackText.setLetterSpacing(
        0.01f
);

LinearLayout.LayoutParams feedbackTextParams =
        new LinearLayout.LayoutParams(
                0,
                -1,
                1f
);

feedbackTextParams.setMargins(
        dp(14),
        0,
        dp(8),
        0
);

feedbackItem.addView(
        feedbackText,
        feedbackTextParams
);

// =====================================================
// ARROW
// =====================================================

TextView feedbackArrow =
        text(
                "›",
                28,
                Color.parseColor("#1656A8")
        );

feedbackArrow.setGravity(
        Gravity.CENTER
);

feedbackItem.addView(
        feedbackArrow,
        new LinearLayout.LayoutParams(
                dp(28),
                -1
        )
);

// =====================================================
// MARGINS
// =====================================================

LinearLayout.LayoutParams feedbackParams =
        new LinearLayout.LayoutParams(
                -1,
                dp(58)
        );

feedbackParams.setMargins(
        dp(16),
        dp(0),
        dp(16),
        dp(2)
);

// =====================================================
// ADD
// =====================================================

drawerContent.addView(
        feedbackItem,
        feedbackParams
);
  // =====================================================
// LOG OUT
// =====================================================

LinearLayout logoutItem =
        new LinearLayout(this);

logoutItem.setOrientation(
        LinearLayout.HORIZONTAL
);

logoutItem.setGravity(
        Gravity.CENTER_VERTICAL
);

logoutItem.setPadding(
        dp(16),
        0,
        dp(12),
        0
);

// =====================================================
// ICON BOX
// =====================================================

FrameLayout logoutIconBox =
        new FrameLayout(this);

GradientDrawable logoutIconBg =
        new GradientDrawable();

logoutIconBg.setShape(
        GradientDrawable.OVAL
);

logoutIconBg.setColor(
        Color.parseColor("#FDECEF")
);

logoutIconBox.setBackground(
        logoutIconBg
);

// =====================================================
// ICON
// =====================================================

ImageView logoutIcon =
        new ImageView(this);

logoutIcon.setImageResource(
        R.drawable.ic_logout_premium
);

logoutIcon.setScaleType(
        ImageView.ScaleType.CENTER
);

logoutIconBox.addView(
        logoutIcon,
        new FrameLayout.LayoutParams(
                -1,
                -1
        )
);

logoutItem.addView(
        logoutIconBox,
        new LinearLayout.LayoutParams(
                dp(42),
                dp(42)
        )
);

// =====================================================
// TEXT
// =====================================================

TextView logoutText =
        text(
                "Log out",
                16,
                Color.parseColor("#B43F50")
        );

logoutText.setTypeface(
        Typeface.create(
                "sans-serif",
                Typeface.BOLD
        )
);

logoutText.setGravity(
        Gravity.CENTER_VERTICAL
);

logoutText.setLetterSpacing(
        0.01f
);

LinearLayout.LayoutParams logoutTextParams =
        new LinearLayout.LayoutParams(
                0,
                -1,
                1f
);

logoutTextParams.setMargins(
        dp(14),
        0,
        dp(8),
        0
);

logoutItem.addView(
        logoutText,
        logoutTextParams
);

// =====================================================
// ARROW
// =====================================================

TextView logoutArrow =
        text(
                "›",
                28,
                Color.parseColor("#C94B5B")
        );

logoutArrow.setGravity(
        Gravity.CENTER
);

logoutItem.addView(
        logoutArrow,
        new LinearLayout.LayoutParams(
                dp(28),
                -1
        )
);

// =====================================================
// MARGINS
// =====================================================

LinearLayout.LayoutParams logoutParams =
        new LinearLayout.LayoutParams(
                -1,
                dp(58)
        );

logoutParams.setMargins(
        dp(16),
        dp(0),
        dp(16),
        dp(12)
);

// =====================================================
// ADD
// =====================================================

drawerContent.addView(
        logoutItem,
        logoutParams
);
    
    // =================================================
    // ADD DRAWER
    // =================================================

    FrameLayout.LayoutParams drawerParams =
            new FrameLayout.LayoutParams(
                    drawerWidth,
                    -1
            );

    drawerParams.gravity =
            Gravity.START;


    drawerOverlay.addView(
            drawer,
            drawerParams
    );


    // =================================================
    // ADD OVERLAY ABOVE CURRENT SCREEN
    // =================================================

    addContentView(
            drawerOverlay,
            new ViewGroup.LayoutParams(
                    -1,
                    -1
            )
    );


    // =================================================
    // START POSITION
    // =================================================

    drawer.setTranslationX(
            -drawerWidth
    );


    // =================================================
    // OPEN ANIMATION
    // =================================================

    drawer.animate()
            .translationX(0)
            .setDuration(280)
            .setInterpolator(
                    new android.view.animation.DecelerateInterpolator()
            )
            .start();

    scrim.animate()
            .alpha(1f)
            .setDuration(240)
            .start();


    // =================================================
    // CLOSE DRAWER
    // =================================================

    final Runnable closeDrawer =
            () -> {

                drawer.animate()
                        .translationX(
                                -drawerWidth
                        )
                        .setDuration(220)
                        .setInterpolator(
                                new android.view.animation.DecelerateInterpolator()
                        )
                        .withEndAction(
                                () -> {

                                    ViewParent parent =
                                            drawerOverlay.getParent();

                                    if (parent instanceof ViewGroup) {

                                        ((ViewGroup) parent)
                                                .removeView(
                                                        drawerOverlay
                                                );
                                    }
                                }
                        )
                        .start();


                scrim.animate()
                        .alpha(0f)
                        .setDuration(180)
                        .start();
            };


    // =================================================
    // CLOSE WHEN CLICKING OUTSIDE
    // =================================================

    scrim.setOnClickListener(
            v -> closeDrawer.run()
    );
}  
// =========================================================
// EARTH SPACE DRAWABLE
// =========================================================

private static class EarthSpaceDrawable
        extends Drawable {

    private final Paint paint =
            new Paint(Paint.ANTI_ALIAS_FLAG);

    private final Paint lightPaint =
            new Paint(Paint.ANTI_ALIAS_FLAG);

    @Override
    public void draw(Canvas canvas) {

        int width = getBounds().width();
        int height = getBounds().height();

        // =================================================
        // DARK SPACE
        // =================================================

        LinearGradient spaceGradient =
                new LinearGradient(
                        0,
                        0,
                        width,
                        height,
                        new int[]{
                                Color.rgb(2, 7, 20),
                                Color.rgb(5, 18, 42),
                                Color.rgb(8, 30, 58)
                        },
                        null,
                        Shader.TileMode.CLAMP
                );

        paint.setShader(spaceGradient);

        canvas.drawRect(
                0,
                0,
                width,
                height,
                paint
        );

        paint.setShader(null);


        // =================================================
        // EARTH GLOW
        // =================================================

        float earthRadius =
                height * 1.35f;

        float earthX =
                width * 0.82f;

        float earthY =
                height * 1.05f;

        RadialGradient earthGlow =
                new RadialGradient(
                        earthX,
                        earthY,
                        earthRadius,
                        new int[]{
                                Color.argb(190, 35, 120, 210),
                                Color.argb(100, 15, 65, 130),
                                Color.argb(0, 5, 20, 45)
                        },
                        new float[]{
                                0f,
                                0.65f,
                                1f
                        },
                        Shader.TileMode.CLAMP
                );

        paint.setShader(earthGlow);

        canvas.drawCircle(
                earthX,
                earthY,
                earthRadius,
                paint
        );

        paint.setShader(null);


        // =================================================
        // EARTH SURFACE
        // =================================================

        float surfaceRadius =
                height * 1.02f;

        RadialGradient earthSurface =
                new RadialGradient(
                        earthX - height * 0.20f,
                        earthY - height * 0.20f,
                        surfaceRadius,
                        new int[]{
                                Color.rgb(20, 75, 125),
                                Color.rgb(8, 42, 78),
                                Color.rgb(2, 15, 35)
                        },
                        null,
                        Shader.TileMode.CLAMP
                );

        paint.setShader(earthSurface);

        canvas.drawCircle(
                earthX,
                earthY,
                surfaceRadius,
                paint
        );

        paint.setShader(null);


        // =================================================
        // CITY LIGHTS
        // =================================================

        lightPaint.setStyle(
                Paint.Style.FILL
        );

        lightPaint.setColor(
                Color.rgb(255, 210, 105)
        );

        float[][] lights = {

                {0.66f, 0.63f},
                {0.71f, 0.69f},
                {0.76f, 0.58f},
                {0.80f, 0.72f},
                {0.70f, 0.80f},
                {0.84f, 0.64f},
                {0.61f, 0.74f},
                {0.75f, 0.87f},
                {0.87f, 0.78f},
                {0.65f, 0.88f},
                {0.81f, 0.54f},
                {0.91f, 0.69f}
        };

        for (float[] point : lights) {

            float x =
                    width * point[0];

            float y =
                    height * point[1];

            canvas.drawCircle(
                    x,
                    y,
                    dpStatic(1.2f),
                    lightPaint
            );
        }
    }


    private float dpStatic(float value) {

        return value *
                Resources.getSystem()
                        .getDisplayMetrics()
                        .density;
    }


    @Override
    public void setAlpha(int alpha) {
        paint.setAlpha(alpha);
    }

@Override
public void setColorFilter(
        ColorFilter colorFilter) {
    paint.setColorFilter(colorFilter);
}

    @Override
    public int getOpacity() {
        return PixelFormat.TRANSLUCENT;
    }
}

        
  // =========================================================
// APPOINTMENTS / MONITORING
// =========================================================

private void showAppointments() {

    currentPage = "APPOINTMENTS";

    root.removeAllViews();

    // =====================================================
    // SCROLL
    // =====================================================

    ScrollView scroll =
            new ScrollView(this);

    scroll.setFillViewport(true);
    scroll.setVerticalScrollBarEnabled(false);

    // =====================================================
    // PAGE
    // =====================================================

    LinearLayout page =
            new LinearLayout(this);

    page.setOrientation(
            LinearLayout.VERTICAL
    );

    page.setPadding(
            dp(20),
            dp(20),
            dp(20),
            dp(25)
    );

    // =====================================================
    // PREMIUM BACKGROUND
    // =====================================================

    GradientDrawable pageBg =
            new GradientDrawable(
                    GradientDrawable.Orientation.TL_BR,
                    new int[]{
                            Color.rgb(245, 248, 255),
                            Color.rgb(238, 244, 255),
                            Color.rgb(247, 243, 252)
                    }
            );

    page.setBackground(pageBg);

    scroll.addView(
            page,
            new ScrollView.LayoutParams(
                    -1,
                    -2
            )
    );

    root.addView(
            scroll,
            new LinearLayout.LayoutParams(
                    -1,
                    0,
                    1f
            )
    );

    // =====================================================
    // BACK
    // =====================================================

    TextView back = text( "‹ Back", 17, Color.parseColor("#0284C7") );
back.setTypeface( Typeface.create( "sans-serif", Typeface.BOLD ) );
back.setOnClickListener( v -> showHome() );
page.addView( back, margin(0, 0, 0, 10) );
// =====================================================
// VISA MONITORING BACKGROUND
// =====================================================

page.setBackgroundResource(
        R.drawable.visa_monitoring_bg
);
      
    // =====================================================
// VISA MONITORING BANNER — PREMIUM HEADER
// =====================================================

ImageView monitoringBanner = new ImageView(this);
monitoringBanner.setImageResource(R.drawable.monitoring_banner);
monitoringBanner.setScaleType(ImageView.ScaleType.CENTER_CROP);

GradientDrawable bannerShape = new GradientDrawable();
bannerShape.setShape(GradientDrawable.RECTANGLE);
bannerShape.setCornerRadius(dp(18));
monitoringBanner.setBackground(bannerShape);
monitoringBanner.setClipToOutline(true);

LinearLayout.LayoutParams bannerParams = new LinearLayout.LayoutParams(
        LinearLayout.LayoutParams.MATCH_PARENT, dp(130));
bannerParams.setMargins(dp(12), dp(8), dp(12), 0);
page.addView(monitoringBanner, bannerParams);
    // =====================================================
    // DESTINATION SECTION TITLE
    // =====================================================

    LinearLayout destinationTitleRow =
            new LinearLayout(this);

    destinationTitleRow.setOrientation(
            LinearLayout.HORIZONTAL
    );

    destinationTitleRow.setGravity(
            Gravity.CENTER_VERTICAL
    );

    TextView destinationTitle =
        text(
                "Monitoring Destination",
                20,
                NAVY
        );

    destinationTitle.setTypeface(
            Typeface.DEFAULT_BOLD
    );

    destinationTitleRow.addView(
            destinationTitle
    );

    TextView verifiedBadge =
            text(
                    "✓",
                    9,
                    Color.WHITE
            );

    verifiedBadge.setGravity(
            Gravity.CENTER
    );

    GradientDrawable verifiedBg =
            new GradientDrawable();

    verifiedBg.setShape(
            GradientDrawable.OVAL
    );

    verifiedBg.setColor(
            Color.parseColor("#2878F0")
    );

    verifiedBadge.setBackground(
            verifiedBg
    );

    LinearLayout.LayoutParams verifiedParams =
            new LinearLayout.LayoutParams(
                    dp(20),
                    dp(20)
            );

    verifiedParams.setMargins(
            dp(7), 0, 0, 0
    );

    destinationTitleRow.addView(
            verifiedBadge,
            verifiedParams
    );

    page.addView( destinationTitleRow, margin(12, 18, 0, 8) );
 
    // =====================================================
    // COUNTRY DESCRIPTION — ABOVE THE CARD
    // =====================================================

    LinearLayout countryMetaRow =
            new LinearLayout(this);

    countryMetaRow.setOrientation(
            LinearLayout.HORIZONTAL
    );

    countryMetaRow.setGravity(
            Gravity.CENTER_VERTICAL
    );

    TextView countryLabel = text(
            "MONITORING COUNTRY",
            13,
            Color.parseColor("#8194B8")
    );

    countryLabel.setTypeface(
            Typeface.create(
                    "sans-serif-medium",
                    Typeface.NORMAL
            )
    );

    countryMetaRow.addView(countryLabel);

    TextView countryHint = text(
            "  ·  Choose your visa destination",
            12,
            Color.parseColor("#8194B8")
    );

    countryHint.setSingleLine(true);

    countryHint.setEllipsize(
            android.text.TextUtils.TruncateAt.END
    );

    countryMetaRow.addView(
            countryHint,
            new LinearLayout.LayoutParams(
                    0,
                    -2,
                    1f
            )
    );

    page.addView(
            countryMetaRow,
            margin(12, 0, 0, 6)
    );
   
  // =====================================================
// COUNTRY CARD — PREMIUM HORIZONTAL DESIGN
// =====================================================

LinearLayout countryCard = appointmentCard();
   // PREMIUM COUNTRY CARD BACKGROUND

GradientDrawable countryCardBackground =
        new GradientDrawable();

countryCardBackground.setShape(
        GradientDrawable.RECTANGLE
);

countryCardBackground.setColor(
        Color.parseColor("#FFFFFF")
);

countryCardBackground.setCornerRadius(
        dp(18)
);

countryCardBackground.setStroke(
        dp(1),
        Color.parseColor("#D9E5FA")
);

countryCard.setBackground(
        countryCardBackground
);

countryCard.setElevation(
        dp(3)
); 

countryCard.setOrientation(
        LinearLayout.HORIZONTAL
);

countryCard.setGravity(
        Gravity.CENTER_VERTICAL
);

countryCard.setPadding(
        dp(12),
        dp(9),
        dp(12),
        dp(9)
);

// Country flag circle
FrameLayout flagFrame = new FrameLayout(this);

GradientDrawable flagCircle =
        new GradientDrawable();

flagCircle.setShape(
        GradientDrawable.OVAL
);

flagCircle.setColor(
        Color.parseColor("#E7F0FF")
);

flagCircle.setStroke(
        dp(1),
        Color.parseColor("#C7D9FF")
);

flagFrame.setBackground(flagCircle);

TextView countryFlag = text(
        "🌐",
        18,
        Color.WHITE
);

countryFlag.setGravity(
        Gravity.CENTER
);

flagFrame.addView(
        countryFlag,
        new FrameLayout.LayoutParams(
                -1,
                -1
        )
);

countryCard.addView(
        flagFrame,
        new LinearLayout.LayoutParams(
                dp(42),
                dp(42)
        )
);

// Country information
LinearLayout countryInfo =
        new LinearLayout(this);

countryInfo.setOrientation(
        LinearLayout.VERTICAL
);

countryInfo.setGravity(
        Gravity.CENTER_VERTICAL
);

LinearLayout.LayoutParams infoParams =
        new LinearLayout.LayoutParams(
                0,
                -2,
                1f
        );

infoParams.setMargins(
        dp(10),
        0,
        dp(6),
        0
);
    
// =====================================================
// SELECTED COUNTRY
// =====================================================

selectedCountry = getSharedPreferences(
        "RV_SETTINGS",
        MODE_PRIVATE
).getString("selected_country", "");

if (selectedCountry == null) {
    selectedCountry = "";
}

TextView countryValue = text(
        selectedCountry.isEmpty()
                ? "Select Country"
                : selectedCountry,
        16,
        selectedCountry.isEmpty()
                ? Color.parseColor("#3770C8")
                : NAVY
);

countryValue.setTypeface(
        Typeface.create(
                "sans-serif-medium",
                Typeface.BOLD
        )
);

countryValue.setSingleLine(true);
countryValue.setEllipsize(
        android.text.TextUtils.TruncateAt.END
);

countryInfo.addView(
        countryValue,
        margin(0, 0, 0, 0)
);

countryCard.addView(
        countryInfo,
        infoParams
);


// =====================================================
// PREMIUM DROPDOWN ARROW
// =====================================================

TextView countryArrow = text(
        "▼",
        11,
        Color.parseColor("#3770C8")
);

countryArrow.setGravity(
        Gravity.CENTER
);

GradientDrawable arrowBackground =
        new GradientDrawable();

arrowBackground.setShape(
        GradientDrawable.OVAL
);

arrowBackground.setColor(
        Color.parseColor("#EAF1FF")
);

countryArrow.setBackground(
        arrowBackground
);

countryCard.addView(
        countryArrow,
        new LinearLayout.LayoutParams(
                dp(30),
                dp(30)
        )
); 

// =====================================================
// COUNTRY SELECTOR — PREMIUM DARK SEARCH
// =====================================================

countryCard.setOnClickListener(v -> {

    countryArrow.animate()
            .rotation(180f)
            .setDuration(180)
            .start();

    final String[] countryNames = {
            "Austria", "Belgium", "Bulgaria", "Croatia",
            "Czech Republic", "Denmark", "Estonia", "Finland",
            "France", "Germany", "Greece", "Hungary",
            "Iceland", "Italy", "Latvia", "Liechtenstein",
            "Lithuania", "Luxembourg", "Malta", "Netherlands",
            "Norway", "Poland", "Portugal", "Romania",
            "Slovakia", "Slovenia", "Spain", "Sweden",
            "Switzerland",
            "Canada", "USA", "United Kingdom",
            "Australia", "Other Countries"
    };

    final String[] flags = {
            "🇦🇹", "🇧🇪", "🇧🇬", "🇭🇷",
            "🇨🇿", "🇩🇰", "🇪🇪", "🇫🇮",
            "🇫🇷", "🇩🇪", "🇬🇷", "🇭🇺",
            "🇮🇸", "🇮🇹", "🇱🇻", "🇱🇮",
            "🇱🇹", "🇱🇺", "🇲🇹", "🇳🇱",
            "🇳🇴", "🇵🇱", "🇵🇹", "🇷🇴",
            "🇸🇰", "🇸🇮", "🇪🇸", "🇸🇪",
            "🇨🇭",
            "🇨🇦", "🇺🇸", "🇬🇧",
            "🇦🇺", "🌍"
    };

    LinearLayout dialogLayout = new LinearLayout(this);
    dialogLayout.setOrientation(LinearLayout.VERTICAL);
    dialogLayout.setPadding(
            dp(20), dp(18), dp(20), dp(12)
    );

    GradientDrawable dialogBackground = new GradientDrawable();
    dialogBackground.setColor(Color.parseColor("#101B35"));
    dialogBackground.setCornerRadius(dp(22));
    dialogLayout.setBackground(dialogBackground);

    TextView dialogTitle = text(
            "Select Destination",
            21,
            Color.WHITE
    );
    dialogTitle.setTypeface(Typeface.DEFAULT_BOLD);

    dialogLayout.addView(
            dialogTitle,
            new LinearLayout.LayoutParams(-1, -2)
    );

    TextView dialogSubtitle = text(
            "Choose the country you want to monitor.",
            12,
            Color.parseColor("#A9B9D8")
    );

    LinearLayout.LayoutParams subtitleParams =
            new LinearLayout.LayoutParams(-1, -2);

    subtitleParams.setMargins(0, dp(5), 0, dp(16));
    dialogLayout.addView(dialogSubtitle, subtitleParams);

    EditText searchInput = new EditText(this);
    searchInput.setSingleLine(true);
    searchInput.setTextColor(Color.WHITE);
    searchInput.setHintTextColor(Color.parseColor("#8798B8"));
    searchInput.setHint("Search country...");
    searchInput.setTextSize(14);
    searchInput.setPadding(dp(14), 0, dp(14), 0);

    GradientDrawable searchBackground = new GradientDrawable();
    searchBackground.setColor(Color.parseColor("#1B2947"));
    searchBackground.setCornerRadius(dp(12));
    searchBackground.setStroke(
            dp(1),
            Color.parseColor("#35496F")
    );

    searchInput.setBackground(searchBackground);

    dialogLayout.addView(
            searchInput,
            new LinearLayout.LayoutParams(-1, dp(46))
    );

    ListView countryList = new ListView(this);

    countryList.setDivider(
            new android.graphics.drawable.ColorDrawable(
                    Color.parseColor("#263653")
            )
    );

    countryList.setDividerHeight(dp(1));
    countryList.setBackgroundColor(Color.TRANSPARENT);
    countryList.setCacheColorHint(Color.TRANSPARENT);

    LinearLayout.LayoutParams listParams =
            new LinearLayout.LayoutParams(-1, dp(320));

    listParams.setMargins(0, dp(12), 0, 0);
    dialogLayout.addView(countryList, listParams);

    java.util.ArrayList<String> displayedCountries =
            new java.util.ArrayList<>();

    displayedCountries.addAll(
            java.util.Arrays.asList(countryNames)
    );

    android.widget.ArrayAdapter<String> adapter =
            new android.widget.ArrayAdapter<String>(
                    this,
                    android.R.layout.simple_list_item_1,
                    displayedCountries
            ) {
                @Override
                public View getView(
                        int position,
                        View convertView,
                        android.view.ViewGroup parent
                ) {
                    TextView row = new TextView(
                            MainActivity.this
                    );

                    String name = getItem(position);
                    int originalIndex = -1;

                    for (int i = 0; i < countryNames.length; i++) {
                        if (countryNames[i].equals(name)) {
                            originalIndex = i;
                            break;
                        }
                    }

                    row.setText(
                            (originalIndex >= 0
                                    ? flags[originalIndex]
                                    : "🌍")
                                    + "    " + name
                    );

                    row.setTextSize(15);
                    row.setTextColor(Color.WHITE);
                    row.setGravity(Gravity.CENTER_VERTICAL);
                    row.setPadding(dp(10), 0, dp(10), 0);

                    if (name.equals(selectedCountry)) {
                        row.setTextColor(
                                Color.parseColor("#77B8FF")
                        );
                        row.setTypeface(Typeface.DEFAULT_BOLD);
                    }

                    row.setBackgroundColor(Color.TRANSPARENT);

                    return row;
                }
            };

    countryList.setAdapter(adapter);

    AlertDialog dialog =
            new AlertDialog.Builder(this).create();

    dialog.setView(dialogLayout);

    dialog.setOnShowListener(d -> {
        if (dialog.getWindow() != null) {
            dialog.getWindow().setBackgroundDrawable(
                    new android.graphics.drawable.ColorDrawable(
                            Color.TRANSPARENT
                    )
            );
        }
    });

    searchInput.addTextChangedListener(
            new android.text.TextWatcher() {
                @Override
                public void beforeTextChanged(
                        CharSequence s,
                        int start,
                        int count,
                        int after
                ) {}

                @Override
                public void onTextChanged(
                        CharSequence s,
                        int start,
                        int before,
                        int count
                ) {
                    String query = s.toString()
                            .trim()
                            .toLowerCase(java.util.Locale.ROOT);

                    displayedCountries.clear();

                    for (String country : countryNames) {
                        if (country.toLowerCase(
                                java.util.Locale.ROOT
                        ).contains(query)) {
                            displayedCountries.add(country);
                        }
                    }

                    adapter.notifyDataSetChanged();
                }

                @Override
                public void afterTextChanged(
                        android.text.Editable s
                ) {}
            }
    );

    countryList.setOnItemClickListener(
            (parent, view, position, id) -> {

                String chosen =
                        displayedCountries.get(position);

                int originalIndex = -1;

                for (int i = 0; i < countryNames.length; i++) {
                    if (countryNames[i].equals(chosen)) {
                        originalIndex = i;
                        break;
                    }
                }

                if (originalIndex >= 0) {

                    selectedCountry = chosen;

                    getSharedPreferences(
                            "RV_SETTINGS",
                            MODE_PRIVATE
                    ).edit()
                            .putString(
                                    "selected_country",
                                    selectedCountry
                            )
                            .apply();

                    countryValue.setText(selectedCountry);
                    countryValue.setTextColor(NAVY);

                    countryValue.setText(selectedCountry);
countryValue.setTextColor(NAVY);

countryFlag.setText(
        flags[originalIndex]
);
if (availabilityCountry != null) {
    availabilityCountry.setText(selectedCountry);
    }
                }

                dialog.dismiss();
            }
    );

    dialog.setButton(
            AlertDialog.BUTTON_NEGATIVE,
            "CLOSE",
            (d, which) -> dialog.dismiss()
    );

    dialog.setOnDismissListener(
            d -> countryArrow.animate()
                    .rotation(0f)
                    .setDuration(180)
                    .start()
    );

    dialog.show();
});
                    
    
    // =====================================================
    // ADD COUNTRY CARD TO PAGE
    // =====================================================

    page.addView(
            countryCard,
            margin(0, 0, 0, 12)
    );  


// =====================================================
// OFFICIAL VISA PORTAL — PREMIUM GLOBAL CARD
// =====================================================

LinearLayout offCard = card();

offCard.setOrientation(LinearLayout.VERTICAL);
offCard.setPadding(
        dp(17), dp(17),
        dp(17), dp(17)
);
offCard.setElevation(dp(5));

GradientDrawable offBg = new GradientDrawable(
        GradientDrawable.Orientation.TL_BR,
        new int[]{
                Color.rgb(12, 29, 58),
                Color.rgb(20, 54, 105),
                Color.rgb(29, 75, 137)
        }
);

offBg.setCornerRadius(dp(20));
offBg.setStroke(
        dp(1),
        Color.rgb(49, 105, 173)
);

offCard.setBackground(offBg);

// =====================================================
// TOP ROW
// =====================================================

LinearLayout offTop = new LinearLayout(this);
offTop.setOrientation(LinearLayout.HORIZONTAL);
offTop.setGravity(Gravity.CENTER_VERTICAL);

// =====================================================
// GLOBAL ICON
// =====================================================

TextView offIcon = new TextView(this);
offIcon.setText("🌐");
offIcon.setTextSize(22);
offIcon.setGravity(Gravity.CENTER);

GradientDrawable iconBg = new GradientDrawable();
iconBg.setShape(GradientDrawable.OVAL);
iconBg.setColor(Color.rgb(29, 76, 135));
iconBg.setStroke(
        dp(1),
        Color.rgb(75, 153, 235)
);

offIcon.setBackground(iconBg);

LinearLayout.LayoutParams offIconParams =
        new LinearLayout.LayoutParams(
                dp(48),
                dp(48)
        );

offTop.addView(offIcon, offIconParams);

// =====================================================
// TITLE AREA
// =====================================================

LinearLayout offTexts = new LinearLayout(this);
offTexts.setOrientation(LinearLayout.VERTICAL);

LinearLayout.LayoutParams offTextParams =
        new LinearLayout.LayoutParams(
                0,
                -2,
                1f
        );

offTextParams.leftMargin = dp(12);

TextView offTitle = new TextView(this);
offTitle.setText("Official Visa Portal");
offTitle.setTextSize(16);
offTitle.setTextColor(Color.WHITE);
offTitle.setTypeface(null, Typeface.BOLD);

TextView offSubtitle = new TextView(this);
offSubtitle.setText(
        "Official visa information & services"
);
offSubtitle.setTextSize(11);
offSubtitle.setTextColor(
        Color.rgb(190, 211, 239)
);

LinearLayout.LayoutParams offSubtitleParams =
        new LinearLayout.LayoutParams(-1, -2);

offSubtitleParams.topMargin = dp(4);

offTexts.addView(offTitle);
offTexts.addView(offSubtitle, offSubtitleParams);

offTop.addView(offTexts, offTextParams);

// =====================================================
// OFFICIAL BADGE
// =====================================================

TextView officialBadge = new TextView(this);
officialBadge.setText("OFFICIAL");
officialBadge.setTextSize(9);
officialBadge.setTextColor(
        Color.rgb(111, 220, 190)
);
officialBadge.setTypeface(null, Typeface.BOLD);
officialBadge.setGravity(Gravity.CENTER);
officialBadge.setPadding(
        dp(8), dp(5),
        dp(8), dp(5)
);

GradientDrawable badgeBg = new GradientDrawable();
badgeBg.setColor(Color.rgb(23, 68, 83));
badgeBg.setCornerRadius(dp(8));
badgeBg.setStroke(
        dp(1),
        Color.rgb(48, 137, 133)
);

officialBadge.setBackground(badgeBg);

offTop.addView(officialBadge);

offCard.addView(offTop);

// =====================================================
// DIVIDER
// =====================================================

View offDivider = new View(this);

offDivider.setBackgroundColor(
        Color.rgb(55, 91, 139)
);

LinearLayout.LayoutParams dividerParams =
        new LinearLayout.LayoutParams(
                -1,
                dp(1)
        );

dividerParams.topMargin = dp(16);
dividerParams.bottomMargin = dp(13);

offCard.addView(offDivider, dividerParams);

// =====================================================
// DESCRIPTION
// =====================================================

TextView offDescription = new TextView(this);

offDescription.setText(
        "Access the official government visa website "
        + "for your selected destination."
);

offDescription.setTextSize(12);
offDescription.setTextColor(
        Color.rgb(211, 225, 244)
);
offDescription.setLineSpacing(dp(3), 1f);

offCard.addView(offDescription);

// =====================================================
// OPEN OFFICIAL WEBSITE BUTTON
// =====================================================

TextView openBtn = new TextView(this);

openBtn.setText("OPEN OFFICIAL WEBSITE    →");
openBtn.setTextSize(12);
openBtn.setTextColor(Color.WHITE);
openBtn.setTypeface(null, Typeface.BOLD);
openBtn.setGravity(Gravity.CENTER);
openBtn.setLetterSpacing(0.04f);
openBtn.setPadding(
        dp(12), dp(14),
        dp(12), dp(14)
);

GradientDrawable openBg = new GradientDrawable(
        GradientDrawable.Orientation.LEFT_RIGHT,
        new int[]{
                Color.rgb(35, 125, 238),
                Color.rgb(65, 91, 224)
        }
);

openBg.setCornerRadius(dp(13));

openBtn.setBackground(openBg);

LinearLayout.LayoutParams openParams =
        new LinearLayout.LayoutParams(
                -1,
                -2
        );

openParams.topMargin = dp(16);

offCard.addView(openBtn, openParams);

// =====================================================
// OPEN OFFICIAL PORTAL
// =====================================================

openBtn.setOnClickListener(v -> {

    String country =
            getSharedPreferences(
                    "RV_SETTINGS",
                    MODE_PRIVATE
            ).getString("selected_country", "");

    if (country.isEmpty()) {

        new AlertDialog.Builder(this)
                .setTitle("Select Country")
                .setMessage(
                        "Please select a country first."
                )
                .setPositiveButton("OK", null)
                .show();

        return;
    }

    String visaUrl =
            getVisaPortalUrl(country);

    if (visaUrl == null) {

        new AlertDialog.Builder(this)
                .setTitle("Portal Not Configured")
                .setMessage(
                        "The official visa portal for "
                                + country
                                + " is not configured yet."
                )
                .setPositiveButton("OK", null)
                .show();

        return;
    }

    try {

        Intent browserIntent =
                new Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse(visaUrl)
                );

        startActivity(browserIntent);

    } catch (Exception e) {

        new AlertDialog.Builder(this)
                .setTitle("Unable to Open Website")
                .setMessage(
                        "Please try again later."
                )
                .setPositiveButton("OK", null)
                .show();
    }
});

// =====================================================
// ADD OFFICIAL PORTAL CARD
// =====================================================

page.addView(
        offCard,
        margin(0, 0, 0, 12)
);
    // =====================================================
    // APPOINTMENT MONITORING — PREMIUM CARD
    // =====================================================

    LinearLayout mainCard = new LinearLayout(this);
    mainCard.setOrientation(LinearLayout.VERTICAL);
    mainCard.setClipToOutline(true);
    mainCard.setElevation(dp(6));

    GradientDrawable mainBg = new GradientDrawable();
    mainBg.setColor(Color.WHITE);
    mainBg.setCornerRadius(dp(20));
    mainCard.setBackground(mainBg);

    // =====================================================
    // TOP SECTION
    // =====================================================

    LinearLayout topPart = new LinearLayout(this);
    topPart.setOrientation(LinearLayout.HORIZONTAL);
    topPart.setGravity(Gravity.CENTER_VERTICAL);
    topPart.setPadding(0, dp(6), dp(12), dp(6));

    // LEFT BLUE ACCENT

    View blueStrip = new View(this);

    GradientDrawable stripBg = new GradientDrawable();
    stripBg.setColor(Color.parseColor("#2563EB"));
    stripBg.setCornerRadii(new float[]{
            dp(20), dp(20),
            0, 0,
            0, 0,
            dp(20), dp(20)
    });

    blueStrip.setBackground(stripBg);

    LinearLayout.LayoutParams stripLp =
        new LinearLayout.LayoutParams(
                dp(5),
                dp(76)
        );

    topPart.addView(blueStrip, stripLp);


    // =====================================================
    // CALENDAR ICON
    // =====================================================

    ImageView calIcon = new ImageView(this);

    GradientDrawable circleBg = new GradientDrawable();
    circleBg.setShape(GradientDrawable.OVAL);
    circleBg.setColor(Color.parseColor("#E8F0FF"));
    circleBg.setStroke(
            dp(1),
            Color.parseColor("#D6E4FF")
    );

    calIcon.setBackground(circleBg);
    calIcon.setImageResource(android.R.drawable.ic_menu_today);
    calIcon.setColorFilter(
            Color.parseColor("#2459C4")
    );
    calIcon.setPadding(
            dp(13), dp(13), dp(13), dp(13)
    );
    calIcon.setScaleType(ImageView.ScaleType.FIT_CENTER);

    LinearLayout.LayoutParams iconLp =
            new LinearLayout.LayoutParams(
                    dp(54),
                    dp(54)
            );

    iconLp.setMargins(
            dp(12), 0, dp(12), 0
    );

    topPart.addView(calIcon, iconLp);


    // =====================================================
    // CENTER CONTENT
    // =====================================================

    LinearLayout centerCol = new LinearLayout(this);
    centerCol.setOrientation(LinearLayout.VERTICAL);

    centerCol.setGravity(Gravity.CENTER_VERTICAL);

    LinearLayout.LayoutParams centerLp =
            new LinearLayout.LayoutParams(
                    0,
                    LinearLayout.LayoutParams.WRAP_CONTENT,
                    1f
            );

    centerCol.setLayoutParams(centerLp);


    // TITLE

    TextView monitoringTitle = text(
        "Appointment Monitoring",
        16,
        Color.parseColor("#101B3C")
);

    monitoringTitle.setTypeface(
        Typeface.create(
                "sans-serif-medium",
                Typeface.BOLD
        )
); 

    centerCol.addView(monitoringTitle);


    // SUBTITLE

    TextView sub = text(
            "Real-time appointment tracking",
            11,
            Color.parseColor("#758099")
    );

    LinearLayout.LayoutParams subLp =
            new LinearLayout.LayoutParams(
                    -1,
                    -2
            );

    subLp.topMargin = dp(4);

    centerCol.addView(sub, subLp);


    // =====================================================
    // COUNTRY + LAST CHECK — LIVE UPDATE
    // =====================================================

    LinearLayout flagLine = new LinearLayout(this);
    flagLine.setOrientation(LinearLayout.HORIZONTAL);
    flagLine.setGravity(Gravity.CENTER_VERTICAL);

    LinearLayout.LayoutParams flagLineLp =
            new LinearLayout.LayoutParams(
                    -1,
                    -2
            );

    flagLineLp.topMargin = dp(10);

    TextView countryLine = text(
            "",
            11,
            Color.parseColor("#536078")
    );

    countryLine.setMaxLines(2);
    countryLine.setEllipsize(
            android.text.TextUtils.TruncateAt.END
    );

    // Read the latest saved country
    selectedCountry = getSharedPreferences(
            "RV_SETTINGS",
            MODE_PRIVATE
    ).getString(
            "selected_country",
            selectedCountry == null ? "" : selectedCountry
    );

    if (selectedCountry != null
            && !selectedCountry.trim().isEmpty()) {

        countryLine.setText(
                selectedCountry + " • Ready to monitor"
        );

        countryLine.setTextColor(
                Color.parseColor("#536078")
        );

    } else {

        countryLine.setText(
                "Select a country to start"
        );

        countryLine.setTextColor(
                Color.parseColor("#344563")
        );
    }

    flagLine.addView(
            countryLine,
            new LinearLayout.LayoutParams(0, -2, 1f)
    );

    centerCol.addView(flagLine, flagLineLp);

    topPart.addView(
            centerCol,
            centerLp
    );

     
// =====================================================
// START / STOP BUTTON
// =====================================================

SmallNeonStartButton startBtn =
        new SmallNeonStartButton(this);

startBtn.setActive(false);

LinearLayout.LayoutParams startBtnLp =
        new LinearLayout.LayoutParams(
                dp(92),
                dp(42)
        );

startBtnLp.leftMargin = dp(8);

topPart.addView(
        startBtn,
        startBtnLp
);

startBtn.setOnClickListener(v -> {
  Toast.makeText(
        MainActivity.this,
        "START BUTTON CLICKED",
        Toast.LENGTH_LONG
).show();  

    // =============================================
    // STOP MONITORING
    // =============================================

    if (startBtn.isActive()) {

        Intent stopIntent = new Intent(
                MainActivity.this,
                AppointmentMonitoringService.class
        );

        stopIntent.setAction("STOP_MONITORING");

        try {

            android.content.ComponentName result =
                    startService(stopIntent);

            if (result == null) {

                Toast.makeText(
                        MainActivity.this,
                        "Unable to send stop command",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            startBtn.setActive(false);

            Toast.makeText(
                    MainActivity.this,
                    "Monitoring stopped",
                    Toast.LENGTH_SHORT
            ).show();

        } catch (Exception e) {

            android.util.Log.e(
                    "BLS_STOP",
                    "Failed to stop monitoring",
                    e
            );

            Toast.makeText(
                    MainActivity.this,
                    "Unable to stop monitoring",
                    Toast.LENGTH_SHORT
            ).show();
        }

    } else {

        // =============================================
        // CHECK COUNTRY BEFORE START
        // =============================================

        String monitoringCountry =
                getSharedPreferences(
                        "RV_SETTINGS",
                        MODE_PRIVATE
                ).getString(
                        "selected_country",
                        ""
                );

        if (selectedCountry == null
                || selectedCountry.trim().isEmpty()
                || monitoringCountry.trim().isEmpty()
                || monitoringCountry.equalsIgnoreCase("Other Countries")) {

            new AlertDialog.Builder(MainActivity.this)
                    .setTitle("Select a Supported Country")
                    .setMessage(
                            "Please select a supported visa destination "
                            + "before starting appointment monitoring."
                    )
                    .setPositiveButton("OK", null)
                    .show();

            return;
        }

// =============================================
// PREVENT MONITORING DURING MANUAL CHECK
// =============================================

android.content.SharedPreferences manualPrefs =
        getSharedPreferences(
                ManualCheckService.PREFS_NAME,
                MODE_PRIVATE
        );

boolean runningState =
        ManualCheckService.isRunning;

boolean blockedState =
        manualPrefs.getBoolean(
                ManualCheckService.KEY_START_BLOCKED,
                false
        );

if (runningState || blockedState) {

    Toast.makeText(
            MainActivity.this,
            "A manual availability check is already running. Please wait until it finishes.",
            Toast.LENGTH_LONG
    ).show();

    return;
}
        // =============================================
        // START MONITORING
        // =============================================

        String startCountry =
                getSharedPreferences(
                        "RV_SETTINGS",
                        MODE_PRIVATE
                ).getString(
                        "selected_country",
                        ""
                );

        if (startCountry.trim().isEmpty()
                || startCountry.equalsIgnoreCase("Other Countries")) {

            Toast.makeText(
                    MainActivity.this,
                    "Please select a supported country first",
                    Toast.LENGTH_SHORT
            ).show();

            return;
        }

        selectedCountry = startCountry;

        Intent startIntent = new Intent(
                MainActivity.this,
                AppointmentMonitoringService.class
        );

        startIntent.putExtra(
                "center",
                startCountry
        );

        try {

            if (android.os.Build.VERSION.SDK_INT >=
                    android.os.Build.VERSION_CODES.O) {

                startForegroundService(startIntent);

            } else {

                startService(startIntent);
            }

            startBtn.setActive(true);

            Toast.makeText(
                    MainActivity.this,
                    "Monitoring started",
                    Toast.LENGTH_SHORT
            ).show();

        } catch (Exception e) {

            android.util.Log.e(
                    "BLS_START",
                    "Failed to start monitoring",
                    e
            );

            Toast.makeText(
                    MainActivity.this,
                    "Unable to start monitoring",
                    Toast.LENGTH_SHORT
            ).show();
        }
    }
});
     
    // =====================================================
    // DIVIDER
    // =====================================================

    View divider = new View(this);

    divider.setBackgroundColor(
            Color.parseColor("#E8EDF5")
    );

    mainCard.addView(topPart);

    mainCard.addView(
            divider,
            new LinearLayout.LayoutParams(
                    -1,
                    dp(1)
            )
    );


    
    // =====================================================
    // BOTTOM SECTION
    // =====================================================

    LinearLayout bottomPart = new LinearLayout(this);
    bottomPart.setOrientation(LinearLayout.VERTICAL);
    bottomPart.setPadding(
            dp(14), dp(12), dp(14), dp(12)
    );

    GradientDrawable bottomBg = new GradientDrawable();
    bottomBg.setColor(Color.parseColor("#F8FAFF"));

    bottomPart.setBackground(bottomBg);


    // FEATURES LABEL

    TextView enhanced = text(
            "SMART MONITORING FEATURES",
            10,
            Color.parseColor("#53678C")
    );

    enhanced.setTypeface(
            Typeface.DEFAULT_BOLD
    );

    enhanced.setLetterSpacing(0.04f);

    bottomPart.addView(enhanced);


    // FEATURE DESCRIPTION

    TextView featureDesc = text(
            "Appointment checks and alert preferences",
            11,
            Color.parseColor("#7A849A")
    );

    LinearLayout.LayoutParams featureDescLp =
            new LinearLayout.LayoutParams(-1, -2);

    featureDescLp.topMargin = dp(4);

    bottomPart.addView(
            featureDesc,
            featureDescLp
    );


    // =====================================================
    // ADD FINAL CARD TO PAGE
    // =====================================================

    page.addView(
            mainCard,
            margin(0, 0, 0, 12)
    );
   
// =====================================================
// APPOINTMENT AVAILABILITY — NEON CARD
// =====================================================

LinearLayout availabilityCard = new LinearLayout(this);
availabilityCard.setOrientation(LinearLayout.HORIZONTAL);
availabilityCard.setGravity(Gravity.CENTER_VERTICAL);
availabilityCard.setPadding(
        dp(14), dp(14), dp(10), dp(14)
);
availabilityCard.setClipToOutline(true);
availabilityCard.setElevation(dp(4));

GradientDrawable availabilityBg = new GradientDrawable();

availabilityBg.setColor(Color.WHITE);

availabilityBg.setCornerRadius(dp(18));

availabilityBg.setStroke(
        dp(1),
        Color.parseColor("#E1E9F5")
);

availabilityCard.setBackground(availabilityBg);
// =====================================================
// LEFT CONTENT
// =====================================================

LinearLayout availabilityContent = new LinearLayout(this);
availabilityContent.setOrientation(LinearLayout.VERTICAL);
availabilityContent.setGravity(Gravity.CENTER_VERTICAL);

LinearLayout.LayoutParams contentLp =
        new LinearLayout.LayoutParams(
                0,
                -2,
                1f
        );

contentLp.rightMargin = dp(8);
    
// =====================================================
// AVAILABILITY TITLE
// =====================================================

TextView availabilityTitle = text(
        "Appointment Availability",
        15,
        Color.parseColor("#102B52")
);

availabilityTitle.setTypeface(Typeface.DEFAULT_BOLD);

availabilityContent.addView(
        availabilityTitle
);
// =====================================================
// APPOINTMENT AVAILABILITY — COUNTRY DISPLAY
// =====================================================

String countryDisplay = getSharedPreferences(
        "RV_SETTINGS",
        MODE_PRIVATE
).getString(
        "selected_country",
        ""
);

if (countryDisplay == null || countryDisplay.trim().isEmpty()) {
    countryDisplay = selectedCountry;
}

if (countryDisplay == null || countryDisplay.trim().isEmpty()) {
    countryDisplay = "";
}

// =====================================================
// COUNTRY DISPLAY TEXT
// =====================================================

availabilityCountry = text(
        countryDisplay.isEmpty()
                ? "🌍 Unknown country"
                : countryDisplay,
        12,
        Color.parseColor("#344563")
);

availabilityCountry.setTypeface(
        Typeface.DEFAULT_BOLD
);

LinearLayout.LayoutParams countryLp =
        new LinearLayout.LayoutParams(
                -1,
                -2
        );

countryLp.topMargin = dp(5);

availabilityContent.addView(
        availabilityCountry,
        countryLp
);

// =====================================================
// STATUS
// =====================================================

TextView availabilityStatus = text(
        "No appointment detected yet",
        12,
        Color.parseColor("#344563")
);

availabilityStatus.setTypeface(Typeface.DEFAULT_BOLD);

LinearLayout.LayoutParams statusLp =
        new LinearLayout.LayoutParams(-1, -2);

statusLp.topMargin = dp(8);

availabilityContent.addView(
        availabilityStatus,
        statusLp
);


// =====================================================
// DESCRIPTION
// =====================================================

TextView availabilityDescription = text(
        "You will be notified when an available appointment is detected.",
        10,
        Color.parseColor("#758099")
);

LinearLayout.LayoutParams descriptionLp =
        new LinearLayout.LayoutParams(-1, -2);

descriptionLp.topMargin = dp(4);

availabilityContent.addView(
        availabilityDescription,
        descriptionLp
);

// =====================================================
// LAST CHECK — PREMIUM TIME
// =====================================================

TextView availabilityLastCheck = text(
        "Last check: --:--:--",
        11,
        Color.parseColor("#05FFCF")
);

LinearLayout.LayoutParams lastCheckLp =
        new LinearLayout.LayoutParams(-1, -2);

lastCheckLp.topMargin = dp(7);


// Initial two-tone text

android.text.SpannableString refreshedTime =
        new android.text.SpannableString(
                "Last check: --:--:--"
        );

refreshedTime.setSpan(
        new android.text.style.ForegroundColorSpan(
                Color.parseColor("#000C40")
        ),
        0,
        12,
        android.text.Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
);

refreshedTime.setSpan(
        new android.text.style.ForegroundColorSpan(
                Color.parseColor("#0575E6")
        ),
        12,
        refreshedTime.length(),
        android.text.Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
);

availabilityLastCheck.setText(refreshedTime);

availabilityContent.addView(
        availabilityLastCheck,
        lastCheckLp
);


availabilityCard.addView(
        availabilityContent,
        contentLp
);


// =====================================================
// RIGHT VERTICAL BUTTON COLUMN
// =====================================================

LinearLayout buttonColumn = new LinearLayout(this);
buttonColumn.setOrientation(LinearLayout.VERTICAL);
buttonColumn.setGravity(Gravity.CENTER);

LinearLayout.LayoutParams buttonColumnLp =
        new LinearLayout.LayoutParams(
                dp(104),
                -2
        );

buttonColumnLp.leftMargin = dp(8);

// =====================================================
// REFRESH BUTTON
// =====================================================

SmallNeonRefreshButton refreshButton =
        new SmallNeonRefreshButton(this);

LinearLayout.LayoutParams refreshLp =
        new LinearLayout.LayoutParams(
                dp(92),
                dp(42)
        );

refreshButton.setVisibility(View.GONE);

buttonColumn.addView(
        refreshButton,
        refreshLp
);

// =====================================================
// STOP CHECK BUTTON
// =====================================================
SmallNeonStopCheckButton stopCheckButton =
        new SmallNeonStopCheckButton(this);

LinearLayout.LayoutParams stopCheckButtonLp =
        new LinearLayout.LayoutParams(
                dp(92),
                dp(42)
        );

stopCheckButtonLp.topMargin = dp(8);
stopCheckButton.setVisibility(View.GONE);

buttonColumn.addView(
        stopCheckButton,
        stopCheckButtonLp
);

// CHECK NOW BUTTON
SmallNeonCheckButton checkButton =
        new SmallNeonCheckButton(this);

LinearLayout.LayoutParams checkButtonLp =
        new LinearLayout.LayoutParams(
                dp(92),
                dp(42)
        );

checkButtonLp.topMargin = dp(8);

buttonColumn.addView(
        checkButton,
        checkButtonLp
);

availabilityCard.addView(
        buttonColumn,
        buttonColumnLp
);
 
refreshButton.setOnClickListener(v -> {

    // Clear previous manual check result
    getSharedPreferences(
            ManualCheckService.PREFS_NAME,
            MODE_PRIVATE
    ).edit()
            .remove(ManualCheckService.KEY_STATUS)
            .remove(ManualCheckService.KEY_MESSAGE)
            .remove(ManualCheckService.KEY_DURATION)
            .remove(ManualCheckService.KEY_FINISHED)

.apply();

    // Restore initial status
    availabilityStatus.setText(
            "No appointment detected yet"
    );

    availabilityStatus.setTextColor(
            Color.parseColor("#344563")
    );

    // Restore initial last check time
    android.text.SpannableString initialTime =
            new android.text.SpannableString(
                    "Last check: --:--:--"
            );

    initialTime.setSpan(
        new android.text.style.ForegroundColorSpan(
                Color.parseColor("#000C40")
        ),
        0,
        12,
        android.text.Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
);

initialTime.setSpan(
        new android.text.style.ForegroundColorSpan(
                Color.parseColor("#0575E6")
        ),
        12,
        initialTime.length(),
        android.text.Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
);

    availabilityLastCheck.setText(initialTime);

    // Hide refresh button
    refreshButton.setVisibility(View.GONE);
});
   
// STOP CHECK CLICK
stopCheckButton.setOnClickListener(v -> {

    Intent cancelIntent =
        new Intent(
                MainActivity.this,
                ManualCheckService.class
        );

cancelIntent.setAction(
        ManualCheckService.ACTION_CANCEL
);

startService(cancelIntent);

    // Switch STOP to REFRESH
    stopCheckButton.setVisibility(View.GONE);
    refreshButton.setVisibility(View.VISIBLE);

    // Restore CHECK NOW
    checkButton.setChecking(false);

    availabilityStatus.setText("Manual check cancelled.");
    availabilityStatus.setTextColor(
            Color.parseColor("#DC2626")
    );
});
    
// =====================================================
// CHECK BUTTON ACTION
// =====================================================

checkButton.setOnClickListener(v -> {

    if (selectedCountry == null
            || selectedCountry.trim().isEmpty()) {

        new AlertDialog.Builder(MainActivity.this)
                .setTitle("Select a country")
                .setMessage("Please select a country first.")
                .setPositiveButton("OK", null)
                .show();

        return;
    }
   // =============================================
// GET SELECTED CENTER
// =============================================

String center = selectedCenter;

if (center == null || center.trim().isEmpty()) {
    center = "Algiers";
} 
    
// =============================================
// PREVENT MANUAL CHECK DURING MONITORING
// =============================================

boolean monitoringActive =
        getSharedPreferences(
                AppointmentMonitoringService.MONITOR_PREFS,
                MODE_PRIVATE
        ).getBoolean(
                AppointmentMonitoringService.KEY_MONITORING_ACTIVE,
                false
        );

if (monitoringActive) {
    showCheckingConfirmation(center);
    return;
}

    if (checkButton.isChecking()) {
        return;
    }

    android.content.SharedPreferences prefs =
            getSharedPreferences(
                    ManualCheckService.PREFS_NAME,
                    MODE_PRIVATE
            );

    // Reset previous result before starting a new check.

    prefs.edit()
            .putString(
                    ManualCheckService.KEY_STATUS,
                    "CHECKING"
            )
            .putString(
                    ManualCheckService.KEY_MESSAGE,
                    "Checking BLS website..."
            )
            .putLong(
                    ManualCheckService.KEY_DURATION,
                    0L
            )
            .putBoolean(
        ManualCheckService.KEY_FINISHED,
        false
)
            .apply();


    availabilityStatus.setText(
            "Checking BLS website..."
    );

    availabilityStatus.setTextColor(
            Color.parseColor("#2563EB")
    );

    checkButton.setChecking(true);
    refreshButton.setVisibility(View.GONE);
    stopCheckButton.setVisibility(View.VISIBLE);

    Intent manualCheckIntent =
            new Intent(
                    MainActivity.this,
                    ManualCheckService.class
            );

    manualCheckIntent.setAction(
            ManualCheckService.ACTION_START
    );

    manualCheckIntent.putExtra(
            "center",
            center
    );

manualCheckIntent.putExtra("country", selectedCountry);
    try {

        if (android.os.Build.VERSION.SDK_INT >= 26) {

            startForegroundService(manualCheckIntent);

        } else {

            startService(manualCheckIntent);
        }

    } catch (Exception e) {

        checkButton.setChecking(false);
        stopCheckButton.setVisibility(View.GONE);
        prefs.edit()
        .putString(ManualCheckService.KEY_STATUS, "ERROR")
        .putBoolean(ManualCheckService.KEY_FINISHED, true)
        .apply();
        availabilityStatus.setText(
                "Could not start check. Please try again."
        );

        availabilityStatus.setTextColor(
                Color.parseColor("#DC2626")
        );

        return;
    }

    // =================================================
    // RESULT CHECKER
    // =================================================

    android.os.Handler handler =
            new android.os.Handler(
                    android.os.Looper.getMainLooper()
            );

    Runnable[] resultChecker = new Runnable[1];

    resultChecker[0] = () -> {

        if (isFinishing() || isDestroyed()) {
            return;
        }

        String status = prefs.getString(
                ManualCheckService.KEY_STATUS,
                "CHECKING"
        );

        boolean finished = prefs.getBoolean(
                ManualCheckService.KEY_FINISHED,
                false
        );
        
        boolean manualServiceStillActive =
        ManualCheckService.isRunning
        || getSharedPreferences(
                ManualCheckService.PREFS_NAME,
                MODE_PRIVATE
        ).getBoolean(
                ManualCheckService.KEY_START_BLOCKED,
                false
        );
         
        if (finished
        && !"CHECKING".equals(status)
        && !manualServiceStillActive) {

            String message = prefs.getString(
                    ManualCheckService.KEY_MESSAGE,
                    "Check finished."
            );

            long duration = prefs.getLong(
                    ManualCheckService.KEY_DURATION,
                    0L
            );


            // =========================================
            // RESULT
            // =========================================

            availabilityStatus.setText(
                    message + "\nResponse time: "
                            + (duration / 1000.0) + " s"
            );

            availabilityStatus.setTextColor(
                    "WEBSITE_OK".equals(status)
                            ? Color.parseColor("#059669")
                            : Color.parseColor("#DC2626")
            );

            // =========================================
            // UPDATE LAST CHECK TIME
            // =========================================

            String checkTime =
                    new java.text.SimpleDateFormat(
                            "HH:mm:ss",
                            java.util.Locale.getDefault()
                    ).format(
                            new java.util.Date()
                    );

            android.text.SpannableString timeText =
                    new android.text.SpannableString(
                            "Last check: " + checkTime
                    );

            timeText.setSpan(
                    new android.text.style.ForegroundColorSpan(
                            Color.parseColor("#000C40")
                    ),
                    0,
                    12,
                    android.text.Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
            );

            timeText.setSpan(
                    new android.text.style.ForegroundColorSpan(
                            Color.parseColor("#0575E6")
                    ),
                    12,
                    timeText.length(),
                    android.text.Spanned.SPAN_EXCLUSIVE_EXCLUSIVE
            );

            availabilityLastCheck.setText(timeText);
            
 // =========================================
// RESTORE CHECK BUTTONS
// =========================================

checkButton.setChecking(false);

stopCheckButton.setVisibility(View.GONE);

refreshButton.setVisibility(View.VISIBLE);
            // =========================================
            // RESUME AUTOMATIC MONITORING
            // =========================================

            android.content.SharedPreferences resumePrefs =
                    getSharedPreferences(
                            AppointmentMonitoringService.MONITOR_PREFS,
                            MODE_PRIVATE
                    );

            boolean shouldResume =
                    resumePrefs.getBoolean(
                            "resume_after_manual_check",
                            false
                    );

            String resumeCenter =
                    resumePrefs.getString(
                            "manual_check_resume_center",
                            ""
                    );

            // Clear saved state first to prevent duplicate restart
            resumePrefs.edit()
                    .putBoolean(
                            "resume_after_manual_check",
                            false
                    )
                    .remove("manual_check_resume_center")
                    .apply();

            if (shouldResume && !resumeCenter.isEmpty()) {

                Intent resumeIntent =
                        new Intent(
                                MainActivity.this,
                                AppointmentMonitoringService.class
                        );

                resumeIntent.putExtra(
                        "center",
                        resumeCenter
                );

                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    startForegroundService(resumeIntent);
                } else {
                    startService(resumeIntent);
                }
            }

        } else {

            handler.postDelayed(
                    resultChecker[0],
                    700
            );
        }
    };

    handler.postDelayed(
            resultChecker[0],
            700
    );
});
            
// =====================================================
// ADD CARD
// =====================================================

page.addView(
        availabilityCard,
        margin(0, 0, 0, 12)
);
 
   
    
    // =====================================================
    // HOW IT WORKS — PREMIUM
    // =====================================================

    LinearLayout howItWorksCard =
            card();

    GradientDrawable howItWorksBg =
            new GradientDrawable(
                    GradientDrawable.Orientation.TL_BR,
                    new int[]{
                            Color.parseColor("#142D52"),
                            Color.parseColor("#102440"),
                            Color.parseColor("#0B1930")
                    }
            );

    howItWorksBg.setCornerRadius(dp(20));
    howItWorksBg.setStroke(
            dp(1),
            Color.parseColor("#3479C9")
    );

    howItWorksCard.setBackground(howItWorksBg);
    howItWorksCard.setPadding(
            dp(16), dp(14), dp(16), dp(14)
    );
    howItWorksCard.setElevation(dp(4));

    LinearLayout howHeader =
            new LinearLayout(this);
    howHeader.setOrientation(
            LinearLayout.HORIZONTAL
    );
    howHeader.setGravity(
            Gravity.CENTER_VERTICAL
    );

    LinearLayout howHeaderText =
            new LinearLayout(this);
    howHeaderText.setOrientation(
            LinearLayout.VERTICAL
    );
    howHeaderText.setLayoutParams(
            new LinearLayout.LayoutParams(
                    0,
                    -2,
                    1
            )
    );

    TextView howTitle =
            text(
                    "How it works",
                    14,
                    Color.parseColor("#F4F8FF")
            );
    howTitle.setTypeface(Typeface.DEFAULT_BOLD);

    TextView howSubtitle =
            text(
                    "A simple way to stay organized",
                    10,
                    Color.parseColor("#AFC5E8")
            );

    howHeaderText.addView(howTitle);
    howHeaderText.addView(
            howSubtitle,
            margin(0, 3, 0, 0)
    );

    TextView stepsBadge =
            text(
                    "3 STEPS",
                    9,
                    Color.parseColor("#74CFFF")
            );
    stepsBadge.setTypeface(Typeface.DEFAULT_BOLD);
    stepsBadge.setPadding(
            dp(10), dp(6), dp(10), dp(6)
    );

    GradientDrawable stepsBadgeBg =
            new GradientDrawable();
    stepsBadgeBg.setColor(
            Color.parseColor("#1B3B68")
    );
    stepsBadgeBg.setCornerRadius(dp(12));
    stepsBadge.setBackground(stepsBadgeBg);

    howHeader.addView(howHeaderText);
    howHeader.addView(stepsBadge);

    howItWorksCard.addView(howHeader);

    LinearLayout stepsRow =
            new LinearLayout(this);
    stepsRow.setOrientation(
            LinearLayout.HORIZONTAL
    );
    stepsRow.setGravity(
            Gravity.CENTER
    );

    stepsRow.addView(
            applicationStepItem(
                    "1", "◎",
                    "Choose destination",
                    "Select your country"
            ),
            new LinearLayout.LayoutParams(
                    0, -2, 1
            )
    );

    stepsRow.addView(
            applicationStepItem(
                    "2", "▤",
                    "Prepare documents",
                    "Keep details ready"
            ),
            new LinearLayout.LayoutParams(
                    0, -2, 1
            )
    );

    stepsRow.addView(
            applicationStepItem(
                    "3", "✓",
                    "Get notified",
                    "When slots appear"
            ),
            new LinearLayout.LayoutParams(
                    0, -2, 1
            )
    );

    howItWorksCard.addView(
            stepsRow,
            margin(0, 14, 0, 0)
    );

    page.addView(
        howItWorksCard,
        margin(0, 0, 0, 12)
);
}          
    
    // =========================================================
    // APPOINTMENT CATEGORY
    // =========================================================

    private void selectAppointmentCategory(
            String category
    ) {

        selectedCategory =
                category;

        showAppointmentCategoryPage();
    }

    private void showAppointmentCategoryPage() {

        currentPage = "CATEGORY";

        root.removeAllViews();

        ScrollView scroll =
                new ScrollView(this);

        LinearLayout page =
                new LinearLayout(this);

        page.setOrientation(
                LinearLayout.VERTICAL
        );

        page.setPadding(
                dp(20),
                dp(25),
                dp(20),
                dp(30)
        );

        TextView back =
                text(
                        "< Back",
                        16,
                        BLUE
                );

        back.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        if (selectedCategory.equals("ALG1")) {

                            showPreviousSpainVisaPage();

                        } else {

                            showVisaValidityPage();
                        }
                    }
                }
        );

        page.addView(
                back,
                margin(0, 0, 0, 18)
        );

        TextView title =
                text(
                        "Appointment Category",
                        26,
                        NAVY
                );

        title.setTypeface(
                Typeface.DEFAULT_BOLD
        );

        page.addView(
                title,
                margin(0, 0, 0, 8)
        );

        TextView selected =
                text(
                        selectedCategory,
                        28,
                        BLUE
                );

        selected.setGravity(
                Gravity.CENTER
        );

        selected.setTypeface(
                Typeface.DEFAULT_BOLD
        );

        page.addView(
                selected,
                margin(0, 0, 0, 20)
        );

        String description;

        if (selectedCategory.equals("ALG1")) {

            description =
                    "No Spain Schengen visa since 1 January 2021.";

        } else if (selectedCategory.equals("ALG2")) {

            description =
                    "Spain Schengen visa issued since 1 January 2021 and valid for less than 6 months.";

        } else if (selectedCategory.equals("ALG3")) {

            description =
                    "Spain Schengen visa issued since 1 January 2021 and valid for 6 months to less than 2 years.";

        } else {

            description =
                    "Spain Schengen visa issued since 1 January 2021 and valid for 2 years or more.";
        }

        LinearLayout infoCard =
                card();

        TextView infoTitle =
                text(
                        "Selected category",
                        17,
                        NAVY
                );

        infoTitle.setTypeface(
                Typeface.DEFAULT_BOLD
        );

        infoCard.addView(infoTitle);

        infoCard.addView(
                text(
                        description,
                        15,
                        GRAY
                ),
                margin(0, 5, 0, 0)
        );

        page.addView(
                infoCard,
                margin(0, 0, 0, 20)
        );

        LinearLayout centerCard =
                card();

        centerCard.addView(
                text(
                        "Visa Center",
                        16,
                        GRAY
                )
        );

        centerCard.addView(
                text(
                        selectedCenter,
                        18,
                        NAVY
                ),
                margin(0, 5, 0, 0)
        );

        page.addView(
                centerCard,
                margin(0, 0, 0, 20)
        );

        TextView confirmation =
                text(
                        "✓ Appointment category selected",
                        15,
                        GREEN
                );

        confirmation.setTypeface(
                Typeface.DEFAULT_BOLD
        );

        page.addView(
                confirmation,
                margin(0, 0, 0, 25)
        );

        Button continueButton =
                smallButton(
                        "CONTINUE"
                );

        continueButton.setTextSize(16);

        continueButton.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        showAppointmentDetailsPage();
                    }
                }
        );

        page.addView(
                continueButton,
                margin(0, 0, 0, 10)
        );

        scroll.addView(page);

        root.addView(scroll);
    }

    // =========================================================
    // APPOINTMENT DETAILS
    // =========================================================

    private void showAppointmentDetailsPage() {

        currentPage = "DETAILS";

        root.removeAllViews();

        ScrollView scroll =
                new ScrollView(this);

        LinearLayout page =
                new LinearLayout(this);

        page.setOrientation(
                LinearLayout.VERTICAL
        );

        page.setPadding(
                dp(20),
                dp(25),
                dp(20),
                dp(30)
        );

        TextView back =
                text(
                        "< Back",
                        16,
                        BLUE
                );

        back.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        showAppointmentCategoryPage();
                    }
                }
        );

        page.addView(
                back,
                margin(0, 0, 0, 18)
        );

        TextView title =
                text(
                        "Appointment Details",
                        26,
                        NAVY
                );

        title.setTypeface(
                Typeface.DEFAULT_BOLD
        );

        page.addView(
                title,
                margin(0, 0, 0, 8)
        );

        page.addView(
                text(
                        "Review your appointment information before continuing.",
                        16,
                        GRAY
                ),
                margin(0, 0, 0, 20)
        );

        LinearLayout categoryCard =
                card();

        categoryCard.addView(
                text(
                        "Appointment Category",
                        15,
                        GRAY
                )
        );

        TextView categoryValue =
                text(
                        selectedCategory,
                        20,
                        NAVY
                );

        categoryValue.setTypeface(
                Typeface.DEFAULT_BOLD
        );

        categoryCard.addView(
                categoryValue,
                margin(0, 5, 0, 0)
        );

        page.addView(
                categoryCard,
                margin(0, 0, 0, 15)
        );

        LinearLayout centerCard =
                card();

        centerCard.addView(
                text(
                        "Visa Center",
                        15,
                        GRAY
                )
        );

        TextView centerValue =
                text(
                        selectedCenter,
                        20,
                        NAVY
                );

        centerValue.setTypeface(
                Typeface.DEFAULT_BOLD
        );

        centerCard.addView(
                centerValue,
                margin(0, 5, 0, 0)
        );

        page.addView(
                centerCard,
                margin(0, 0, 0, 15)
        );

        LinearLayout residenceCard =
                card();

        residenceCard.addView(
                text(
                        "Residence",
                        15,
                        GRAY
                )
        );

        TextView residenceValue =
                text(
                        selectedWilaya,
                        20,
                        NAVY
                );

        residenceValue.setTypeface(
                Typeface.DEFAULT_BOLD
        );

        residenceCard.addView(
                residenceValue,
                margin(0, 5, 0, 0)
        );

        page.addView(
                residenceCard,
                margin(0, 0, 0, 20)
        );

        TextView info =
                text(
                        "✓ Your appointment information is ready.",
                        15,
                        GREEN
                );

        info.setTypeface(
                Typeface.DEFAULT_BOLD
        );

        page.addView(
                info,
                margin(0, 0, 0, 25)
        );

        Button openBlsButton =
                smallButton(
                        "OPEN OFFICIAL BLS"
                );

        openBlsButton.setTextSize(13);

        openBlsButton.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        AlertDialog.Builder builder =
                                new AlertDialog.Builder(
                                        MainActivity.this
                                );

                        builder.setTitle(
                                "Official BLS Spain"
                        );

                        builder.setMessage(
                                "You are about to open the official BLS Spain website for Algeria."
                        );

                        builder.setNegativeButton(
                                "CANCEL",
                                null
                        );

                        builder.setPositiveButton(
                                "OPEN",
                                new android.content.DialogInterface.OnClickListener() {
                                    @Override
                                    public void onClick(
                                            android.content.DialogInterface dialog,
                                            int which
                                    ) {

                                        android.content.Intent intent =
                                                new android.content.Intent(
                                                        android.content.Intent.ACTION_VIEW
                                                );

                                        intent.setData(
                                                android.net.Uri.parse(
                                                        "https://algeria.blsspainvisa.com/"
                                                )
                                        );

                                        startActivity(intent);
                                    }
                                }
                        );

                        builder.show();
                    }
                }
        );

        page.addView(
                openBlsButton,
                margin(0, 0, 0, 10)
        );

        scroll.addView(page);

        root.addView(scroll);
    }

    
    // =====================================================
    // PREMIUM SETTINGS TOGGLE - SAVED PREFERENCES
    // =====================================================

    private LinearLayout createToggle(
            String label,
            boolean defaultChecked
    ) {

        LinearLayout row = new LinearLayout(this);

        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(
                dp(4),
                dp(8),
                dp(4),
                dp(8)
        );

        TextView labelView = new TextView(this);
        labelView.setText(label);
        labelView.setTextSize(14);
        labelView.setTextColor(
                Color.parseColor("#253858")
        );

        labelView.setTypeface(
                Typeface.create(
                        "sans-serif-medium",
                        Typeface.NORMAL
                )
        );

        LinearLayout.LayoutParams labelParams =
                new LinearLayout.LayoutParams(
                        0,
                        -2,
                        1f
                );

        row.addView(labelView, labelParams);

        android.widget.Switch toggle =
                new android.widget.Switch(this);

        android.content.SharedPreferences preferences =
                getSharedPreferences(
                        "monitoring_preferences",
                        MODE_PRIVATE
                );

        String key;

        if ("Sound alerts".equals(label)) {
            key = "sound_alerts";
        } else if ("Push notifications".equals(label)) {
            key = "push_notifications";
        } else if ("Appointment alerts".equals(label)) {
            key = "appointment_alerts";
        } else {
            key = label;
        }

        toggle.setChecked(
                preferences.getBoolean(key, defaultChecked)
        );

        toggle.setOnCheckedChangeListener(
                (buttonView, isChecked) -> {

                    preferences.edit()
                            .putBoolean(key, isChecked)
                            .apply();
                }
        );

        row.addView(
                toggle,
                new LinearLayout.LayoutParams(-2, -2)
        );

        return row;
    }
 
 
    // =========================================================
    // CENTERS
    // =========================================================

    private void showCenters() {

        currentPage = "CENTERS";

        root.removeAllViews();

        ScrollView scroll =
                new ScrollView(this);

        LinearLayout page =
                new LinearLayout(this);

        page.setOrientation(
                LinearLayout.VERTICAL
        );

        page.setPadding(
                dp(20),
                dp(25),
                dp(20),
                dp(30)
        );

        GradientDrawable bg =
                new GradientDrawable(
                        GradientDrawable.Orientation.TL_BR,
                        new int[]{
                                Color.rgb(245, 248, 255),
                                Color.rgb(238, 244, 255),
                                Color.rgb(247, 243, 252)
                        }
                );

        page.setBackground(bg);

        scroll.addView(page);

        root.addView(
                scroll,
                new LinearLayout.LayoutParams(
                        -1,
                        0,
                        1
                )
        );

        TextView back =
                text(
                        "‹  Back",
                        17,
                        BLUE
                );

        back.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        showHome();
                    }
                }
        );

        page.addView(
                back,
                margin(0, 0, 0, 15)
        );

        TextView title =
                text(
                        "Visa Centers",
                        28,
                        NAVY
                );

        title.setTypeface(
                Typeface.DEFAULT_BOLD
        );

        page.addView(title);

        page.addView(
                text(
                        "Select the BLS Spain visa center you want to use.",
                        13,
                        GRAY
                ),
                margin(0, 5, 0, 20)
        );

        final android.content.SharedPreferences preferences =
                getSharedPreferences(
                        "BLS_SETTINGS",
                        MODE_PRIVATE
                );

        final String savedCenter =
                preferences.getString(
                        "selected_center",
                        ""
                );

        LinearLayout currentCard =
                card();

        currentCard.addView(
                text(
                        "CURRENT CENTER",
                        10,
                        GRAY
                )
        );

        final TextView currentValue =
                text(
                        savedCenter.length() == 0
                                ? "No center selected"
                                : savedCenter + " Visa Center",
                        18,
                        savedCenter.length() == 0
                                ? GRAY
                                : GREEN
                );

        currentValue.setTypeface(
                Typeface.DEFAULT_BOLD
        );

        currentCard.addView(
                currentValue,
                margin(0, 5, 0, 0)
        );

        currentCard.addView(
                text(
                        savedCenter.length() == 0
                                ? "Choose a center below"
                                : "Your selected center",
                        11,
                        GRAY
                ),
                margin(0, 3, 0, 0)
        );

        page.addView(
                currentCard,
                margin(0, 0, 0, 15)
        );

        LinearLayout algiersCard =
                appointmentCard();

        TextView algiersTitle =
                text(
                        "🇩🇿  Algiers Visa Center",
                        18,
                        NAVY
                );

        algiersTitle.setTypeface(
                Typeface.DEFAULT_BOLD
        );

        algiersCard.addView(algiersTitle);

        TextView algiersStatus =
                text(
                        savedCenter.equalsIgnoreCase("Algiers")
                                ? "✓ Selected"
                                : "Tap to select",
                        12,
                        savedCenter.equalsIgnoreCase("Algiers")
                                ? GREEN
                                : GRAY
                );

        algiersCard.addView(
                algiersStatus,
                margin(0, 5, 0, 0)
        );

        algiersCard.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        preferences.edit()
                                .putString(
                                        "selected_center",
                                        "Algiers"
                                )
                                .apply();

                        selectedCenter =
                                "Algiers";

                        currentValue.setText(
                                "Algiers Visa Center"
                        );

                        currentValue.setTextColor(
                                GREEN
                        );

                        appointmentCenterValue =
                                null;

                        android.widget.Toast.makeText(
                                MainActivity.this,
                                "تم اختيار: Algiers",
                                android.widget.Toast.LENGTH_SHORT
                        ).show();

                        showCenters();
                    }
                }
        );

        page.addView(
                algiersCard,
                margin(0, 0, 0, 10)
        );

        LinearLayout oranCard =
                appointmentCard();

        TextView oranTitle =
                text(
                        "🇩🇿  Oran Visa Center",
                        18,
                        NAVY
                );

        oranTitle.setTypeface(
                Typeface.DEFAULT_BOLD
        );

        oranCard.addView(oranTitle);

        TextView oranStatus =
                text(
                        savedCenter.equalsIgnoreCase("Oran")
                                ? "✓ Selected"
                                : "Tap to select",
                        12,
                        savedCenter.equalsIgnoreCase("Oran")
                                ? GREEN
                                : GRAY
                );

        oranCard.addView(
                oranStatus,
                margin(0, 5, 0, 0)
        );

        oranCard.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {

                        preferences.edit()
                                .putString(
                                        "selected_center",
                                        "Oran"
                                )
                                .apply();

                        selectedCenter =
                                "Oran";

                        currentValue.setText(
                                "Oran Visa Center"
                        );

                        currentValue.setTextColor(
                                GREEN
                        );

                        appointmentCenterValue =
                                null;

                        android.widget.Toast.makeText(
                                MainActivity.this,
                                "تم اختيار: Oran",
                                android.widget.Toast.LENGTH_SHORT
                        ).show();

                        showCenters();
                    }
                }
        );

        page.addView(
                oranCard,
                margin(0, 0, 0, 15)
        );

        LinearLayout info =
                card();

        TextView infoTitle =
                text(
                        "BLS Spain Algeria",
                        15,
                        NAVY
                );

        infoTitle.setTypeface(
                Typeface.DEFAULT_BOLD
        );

        info.addView(infoTitle);

        info.addView(
                text(
                        "Choose the visa center that corresponds to your application.",
                        12,
                        GRAY
                ),
                margin(0, 5, 0, 0)
        );

        page.addView(
                info,
                margin(0, 0, 0, 10)
        );
    }

    // =========================================================
    // TRACKING
    // =========================================================

    private void showTracking() {

        currentPage = "TRACKING";

        page(
                "Application Tracking",
                "Track your BLS Spain visa application.",
                new String[]{
                        "Application reference",
                        "Passport number",
                        "Check application status"
                }
        );
    }

    // =========================================================
    // COUNTRIES
    // =========================================================

    private void showCountries() {

        currentPage = "COUNTRIES";

        page(
                "Countries",
                "Choose the country for your visa appointment.",
                new String[]{
                        "🇪🇸 Spain",
                        "More countries coming soon"
               }
        );
    }

    // =========================================================
    // STATISTICS
    // =========================================================

    private void showStatistics() {

        currentPage = "STATISTICS";

        page(
                "Statistics",
                "Monitoring and appointment data.",
                new String[]{
                        "Appointments checked",
                        "Availability checks",
                        "Monitoring activity"
                }
        );
    }

        // =========================================================
    // SETTINGS - PREMIUM
    // =========================================================

    private LinearLayout switchRow(
            int iconType,
            String title,
            String subtitle,
            boolean checked
    ) {

        LinearLayout row =
                new LinearLayout(this);

        row.setOrientation(
                LinearLayout.HORIZONTAL
        );

        row.setGravity(
                Gravity.CENTER_VERTICAL
        );

        row.addView(
                vectorIcon(
                        iconType,
                        Color.parseColor("#16408B")
                )
        );

        LinearLayout texts =
                new LinearLayout(this);

        texts.setOrientation(
                LinearLayout.VERTICAL
        );

        texts.setPadding(
                dp(14),
                0,
                dp(10),
                0
        );

        TextView titleView =
                text(
                        title,
                        15,
                        NAVY
                );

        titleView.setTypeface(
                Typeface.DEFAULT_BOLD
        );

        texts.addView(titleView);

        texts.addView(
                text(
                        subtitle,
                        12,
                        GRAY
                ),
                margin(0, 3, 0, 0)
        );

        row.addView(
                texts,
                new LinearLayout.LayoutParams(
                        0,
                        -2,
                        1
                )
        );

        Switch sw =
                new Switch(this);

        sw.setChecked(checked);
        sw.setText("");
        sw.setShowText(false);

        row.addView(sw);

        return row;
    }

    private void showSettings() {

        currentPage = "PROFILE";
 
                LinearLayout page = premiumPage(
                "● ACCOUNT",
                "Profile",
                "Your account, payment and preferences."
        );
                page.addView(
                accountCard(),
                margin(0, 0, 0, 18)
        );

        page.addView(
                profileSection(
                        "Personal information",
                        new String[][]{
                                {"3", "Full name", "As in your passport", "›"},
                                {"0", "Passport number", "Used for fast booking", "›"},
                                {"1", "Phone number", "For appointment alerts", "›"},
                                {"2", "Wilaya", "Your residence wilaya", "›"}
                        }
                ),
                margin(0, 0, 0, 18)
        );

        page.addView(
                profileSection(
                        "Payment and subscription",
                        new String[][]{
                                {"2", "Current plan", "Free plan", "FREE"},
                                {"3", "Payment method", "Card or local payment", "›"},
                                {"0", "Billing history", "Receipts and invoices", "›"},
                                {"1", "Restore purchase", "Recover your subscription", "›"}
                        }
                ),
                margin(0, 0, 0, 18)
        );

        page.addView(
                profileSection(
                        "Security",
                        new String[][]{
                                {"3", "Change password", "Update your password", "›"},
                                {"2", "Two-step verification", "Extra account protection", "OFF"},
                                {"0", "Connected devices", "Sessions on your devices", "›"}
                        }
                ),
                margin(0, 0, 0, 18)
        );

        page.addView(
                profileSection(
                        "Support and legal",
                        new String[][]{
                                {"1", "Help center", "Guides and answers", "›"},
                                {"3", "Privacy policy", "How your data is used", "›"},
                                {"0", "Terms of use", "Service conditions", "›"},
                                {"2", "Delete account", "Permanently remove your data", "›"}
                        }
                ),
                margin(0, 0, 0, 18)
        );
        
        LinearLayout prefs =
                glassCard();

        TextView prefsTitle =
                text(
                        "Monitoring Preferences",
                        16,
                        NAVY
                );

        prefsTitle.setTypeface(
                Typeface.DEFAULT_BOLD
        );

        prefs.addView(
                prefsTitle,
                margin(0, 0, 0, 18)
        );

        prefs.addView(
                switchRow(
                        2,
                        "Sound alerts",
                        "Play a sound when a slot opens",
                        true
                )
        );

        prefs.addView(
                switchRow(
                        1,
                        "Push notifications",
                        "Notify me instantly on this phone",
                        true
                ),
                margin(0, 18, 0, 0)
        );

        prefs.addView(
                switchRow(
                        0,
                        "Appointment alerts",
                        "Alert me for every new availability",
                        true
                ),
                margin(0, 18, 0, 0)
        );

        page.addView(
                prefs,
                margin(0, 0, 0, 14)
        );

        LinearLayout menu =
                glassCard();

        menu.addView(
                premiumRow(
                        1,
                        "Notifications",
                        "Alert history and delivery",
                        "›"
                )
        );

        menu.addView(
                premiumRow(
                        0,
                        "Language",
                        "English",
                        "›"
                ),
                margin(0, 18, 0, 0)
        );

        menu.addView(
                premiumRow(
                        3,
                        "About BLS Rendez-Vous",
                        "Version and legal information",
                        "›"
                ),
                margin(0, 18, 0, 0)
        );

        page.addView(menu);
    }
    

    // =========================================================
    // APPOINTMENT CARD
    // =========================================================

    private LinearLayout appointmentCard() {

        LinearLayout c =
                new LinearLayout(this);

        c.setOrientation(
                LinearLayout.VERTICAL
        );

        c.setPadding(
                dp(16),
                dp(13),
                dp(16),
                dp(13)
        );

        GradientDrawable bg =
                new GradientDrawable(
                        GradientDrawable.Orientation.TL_BR,
                        new int[]{
                                Color.WHITE,
                                Color.rgb(247, 249, 253)
                        }
                );

        bg.setCornerRadius(
                dp(18)
        );

        bg.setStroke(
                dp(1),
                Color.rgb(225, 230, 240)
        );

        c.setBackground(bg);

        if (Build.VERSION.SDK_INT >=
                Build.VERSION_CODES.LOLLIPOP) {

            c.setElevation(
                    dp(1)
            );
        }

        return c;
    }

    // =========================================================
    // OLD SERVICE CARD
    // =========================================================

    private LinearLayout service(
            String icon,
            String title,
            String subtitle,
            View.OnClickListener listener
    ) {

        LinearLayout card =
                new LinearLayout(this);

        card.setOrientation(
                LinearLayout.VERTICAL
        );

        card.setGravity(
                Gravity.CENTER
        );

        card.setPadding(
                dp(8),
                dp(10),
                dp(8),
                dp(8)
        );

        GradientDrawable bg =
                new GradientDrawable(
                        GradientDrawable.Orientation.TL_BR,
                        new int[]{
                                Color.WHITE,
                                Color.rgb(246, 249, 254)
                        }
                );

        bg.setCornerRadius(
                dp(19)
        );

        bg.setStroke(
                dp(1),
                Color.rgb(226, 231, 240)
        );

        card.setBackground(bg);

        TextView i =
                text(
                        icon,
                        25,
                        NAVY
                );

        i.setGravity(
                Gravity.CENTER
        );

        card.addView(i);

        TextView t =
                text(
                        title,
                        14,
                        NAVY
                );

        t.setTypeface(
                Typeface.DEFAULT_BOLD
        );

        t.setGravity(
                Gravity.CENTER
        );

        card.addView(t);

        TextView s =
                text(
                        subtitle,
                        10,
                        GRAY
                );

        s.setGravity(
                Gravity.CENTER
        );

        card.addView(s);

        card.setOnClickListener(
                listener
        );

        LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(
                        0,
                        dp(112),
                        1
                );

        p.setMargins(
                dp(5),
                dp(5),
                dp(5),
                dp(5)
        );

        card.setLayoutParams(p);

        return card;
    } 
       // =========================================================
    // MONITORING - PREMIUM
    // =========================================================

    private void showMonitoring() {

        currentPage = "MONITORING";

        LinearLayout page =
                premiumPage(
                        "●  LIVE TRACKING",
                        "Monitoring",
                        "Real-time appointment availability tracking."
                );

        LinearLayout readiness =
                glassCard();

        TextView readinessTitle =
                text(
                        "Booking readiness",
                        16,
                        NAVY
                );

        readinessTitle.setTypeface(
                Typeface.DEFAULT_BOLD
        );

        readiness.addView(
                readinessTitle,
                margin(0, 0, 0, 18)
        );

        readiness.addView(
                premiumRow(
                        0,
                        "Availability radar",
                        "Scanning BLS centers for open slots",
                        "ON"
                )
        );

        readiness.addView(
                premiumRow(
                        1,
                        "Instant alerts",
                        "Notified the moment a slot opens",
                        "ON"
                ),
                margin(0, 18, 0, 0)
        );

        readiness.addView(
                premiumRow(
                        2,
                        "Fast booking",
                        "Your details ready for checkout",
                        "READY"
                ),
                margin(0, 18, 0, 0)
        );

        readiness.addView(
                premiumRow(
                        3,
                        "Secure session",
                        "Protected connection to BLS",
                        "ON"
                ),
                margin(0, 18, 0, 0)
        );

        page.addView(readiness);
    }

    // =========================================================
    // ALERTS - PREMIUM
    // =========================================================

    private void showAlerts() {

        currentPage = "ALERTS";

        LinearLayout page =
                premiumPage(
                        "●  SMART ALERTS",
                        "Alerts",
                        "Instant notifications when appointments open."
                );

        LinearLayout card =
                glassCard();

        TextView cardTitle =
                text(
                        "Alert channels",
                        16,
                        NAVY
                );

        cardTitle.setTypeface(
                Typeface.DEFAULT_BOLD
        );

        card.addView(
                cardTitle,
                margin(0, 0, 0, 18)
        );

        card.addView(
                premiumRow(
                        1,
                        "Push notifications",
                        "Instant alert on this phone",
                        "ON"
                )
        );

        card.addView(
                premiumRow(
                        2,
                        "Sound alerts",
                        "Play a sound when a slot opens",
                        "ON"
                ),
                margin(0, 18, 0, 0)
        );

        card.addView(
                premiumRow(
                        0,
                        "Availability radar",
                        "Watching BLS centers in real time",
                        "ON"
                ),
                margin(0, 18, 0, 0)
        );

        card.addView(
                premiumRow(
                        3,
                        "Quiet hours",
                        "Pause alerts at night",
                        "OFF"
                ),
                margin(0, 18, 0, 0)
        );

        page.addView(card);
    } 
    // =========================================================
    // UPDATE BOTTOM NAV ACTIVE ITEM
    // =========================================================

    private void updateBottomNav(
            View selected
    ) {

        if (selected == null
                || !(selected.getParent()
                instanceof LinearLayout)) {

            return;
        }

        LinearLayout bottom =
                (LinearLayout) selected.getParent();

        for (int i = 0;
             i < bottom.getChildCount();
             i++) {

            View child =
                    bottom.getChildAt(i);

            if (!(child instanceof LinearLayout)) {
                continue;
            }

            LinearLayout item =
                    (LinearLayout) child;

            if (item.getChildCount() < 2) {
                continue;
            }

            View holder =
                    item.getChildAt(0);

            View label =
                    item.getChildAt(1);

            boolean active =
                    item == selected;

            LinearLayout.LayoutParams holderLp =
                    new LinearLayout.LayoutParams(
                            active ? dp(56) : dp(38),
                            active ? dp(32) : dp(38)
                    );

            holderLp.gravity =
                    Gravity.CENTER;

            holder.setLayoutParams(holderLp);

            if (active) {

                holder.setBackgroundResource(
                        R.drawable.bg_home_pill
                );

            } else {

                holder.setBackground(null);
            }

            if (holder instanceof FrameLayout) {

                FrameLayout frame =
                        (FrameLayout) holder;

                                if (frame.getChildCount() > 0
                        && frame.getChildAt(0)
                        instanceof ImageView
                        && frame.getChildAt(0).getTag() == null) {

                    ((ImageView) frame.getChildAt(0))
                            .setColorFilter(
                                    active
                                            ? Color.WHITE
                                            : Color.parseColor(
                                                    "#8A94AD"
                                            )
                            );
                }
            }

            if (label instanceof TextView) {

                TextView labelView =
                        (TextView) label;

                labelView.setTextColor(
                        active
                                ? Color.WHITE
                                : Color.parseColor("#8A94AD")
                );

                labelView.setTypeface(
                        active
                                ? Typeface.DEFAULT_BOLD
                                : Typeface.DEFAULT
                );
            }
        }
    }
   private void refreshProfileNavPhoto() {
    if (mainShell == null || mainShell.getChildCount() < 2) return;
    View bottomView = mainShell.getChildAt(1);
    if (!(bottomView instanceof LinearLayout)) return;
    LinearLayout bottom = (LinearLayout) bottomView;
    if (bottom.getChildCount() < 4) return;
    View item = bottom.getChildAt(3);
    if (!(item instanceof LinearLayout)) return;
    View holder = ((LinearLayout) item).getChildAt(0);
    if (!(holder instanceof FrameLayout)) return;
    View iconView = ((FrameLayout) holder).getChildAt(0);
    if (!(iconView instanceof ImageView)) return;
    ImageView icon = (ImageView) iconView;
    String photo = getSharedPreferences("account", MODE_PRIVATE).getString("photo", null);
    String email = getSharedPreferences("account", MODE_PRIVATE).getString("email", null);
if (email == null || photo == null || !(photo.startsWith("content://") || photo.startsWith("file://"))) {
    icon.setTag(null);
    icon.setBackground(null);
    icon.setClipToOutline(false);
    icon.setScaleType(ImageView.ScaleType.FIT_CENTER);
    icon.setImageResource(R.drawable.ic_profile);
    icon.setColorFilter(Color.WHITE);
    FrameLayout.LayoutParams resetLp = new FrameLayout.LayoutParams(dp(24), dp(24));
    resetLp.gravity = Gravity.CENTER;
    icon.setLayoutParams(resetLp);
    return;
}
    icon.setTag("profilePhoto");
    icon.setColorFilter(null);
    icon.setScaleType(ImageView.ScaleType.CENTER_CROP);
    GradientDrawable bg = new GradientDrawable();
    bg.setShape(GradientDrawable.OVAL);
    icon.setBackground(bg);
    icon.setClipToOutline(true);
    icon.setImageURI(android.net.Uri.parse(photo));
    FrameLayout.LayoutParams lp = new FrameLayout.LayoutParams(dp(28), dp(28));
    lp.gravity = Gravity.CENTER;
    icon.setLayoutParams(lp);
} 
// =========================================================
// PREMIUM BOTTOM NAV ITEM
// =========================================================
private LinearLayout navItem(
        int iconRes,
        String label,
        boolean isHome
) {

    LinearLayout item =
            new LinearLayout(this);

    item.setOrientation(
            LinearLayout.VERTICAL
    );

    item.setGravity(
            Gravity.CENTER
    );

    item.setLayoutParams(
            new LinearLayout.LayoutParams(
                    0,
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    1f
            )
    );

    // =================================================
    // ICON HOLDER
    // =================================================

    FrameLayout holder =
            new FrameLayout(this);

    LinearLayout.LayoutParams holderLp;

    if (isHome) {

        holder.setBackgroundResource(
                R.drawable.bg_home_pill
        );

        holderLp =
                new LinearLayout.LayoutParams(
                        dp(56),
                        dp(32)
                );

    } else {

        holder.setBackground(null);

        holderLp =
                new LinearLayout.LayoutParams(
                        dp(38),
                        dp(38)
                );
    }

    holderLp.gravity =
            Gravity.CENTER;

    holderLp.bottomMargin =
            dp(2);

    holder.setLayoutParams(
            holderLp
    );

    // =================================================
    // ICON
    // =================================================

        ImageView icon =
            new ImageView(this);

    String savedPhoto = label.equals("Profile") ? getSharedPreferences("account", MODE_PRIVATE) .getString("photo", null) : null;
String navPhoto = savedPhoto != null && (savedPhoto.startsWith("content://") || savedPhoto.startsWith("file://")) ? savedPhoto : null;

    if (navPhoto != null) {

        icon.setTag("profilePhoto");
        icon.setScaleType(ImageView.ScaleType.CENTER_CROP);

        GradientDrawable navBg = new GradientDrawable();
        navBg.setShape(GradientDrawable.OVAL);
        icon.setBackground(navBg);
        icon.setClipToOutline(true);

        try {
            icon.setImageURI(android.net.Uri.parse(navPhoto));
        } catch (Exception e) {
            icon.setTag(null);
            icon.setImageResource(iconRes);
        }

    } else {

        icon.setImageResource(iconRes);
        icon.setScaleType(ImageView.ScaleType.FIT_CENTER);
    }

    int iconSize =
            navPhoto != null ? dp(28)
                    : isHome ? dp(20) : dp(24);

    FrameLayout.LayoutParams iconLp =
            new FrameLayout.LayoutParams(
                    iconSize,
                    iconSize
            );

    iconLp.gravity =
            Gravity.CENTER;

    icon.setLayoutParams(
            iconLp
    );

    holder.addView(icon);
    // =================================================
    // TEXT
    // =================================================

    TextView text =
            new TextView(this);

    text.setText(label);

    text.setTextSize(11);

    text.setGravity(
            Gravity.CENTER
    );

    text.setMaxLines(1);

    text.setTranslationY(
            isHome ? 0 : dp(-2)
    );

    // =================================================
    // TEXT COLOR
    // =================================================

    if (isHome) {

        text.setTextColor(
                Color.WHITE
        );

        text.setTypeface(
                null,
                android.graphics.Typeface.BOLD
        );

    } else {

        text.setTextColor(
                Color.parseColor(
                        "#8A9BB5"
                )
        );
    }

    // =================================================
    // ADD VIEWS
    // =================================================

    item.addView(
            holder
    );

    item.addView(
            text
    );

     // =================================================
    // CLICK
    // =================================================

    item.setOnClickListener(
            new View.OnClickListener() {

                @Override
                public void onClick(View v) {

                    updateBottomNav(v);

                    if (label.equals("Home")) {

                        showHome();

                    } else if (
                            label.equals("Monitoring")
                    ) {

                        showMonitoring();

                    } else if (
                            label.equals("Notifications")
                    ) {

                        showAlerts();

                    } else if (
                            label.equals("Profile")
                    ) {

                        showSettings();
                    }
                }
            }
    );

    return item;
}
     // =========================================================
    // GENERIC PAGE
    // =========================================================

    private void page(
            String title,
            String subtitle,
            String[] items
    ) {

        currentPage = "MONITORING";

        root.removeAllViews();

        ScrollView scroll =
                new ScrollView(this);

        scroll.setFillViewport(true);

        LinearLayout page =
                new LinearLayout(this);

        page.setOrientation(
                LinearLayout.VERTICAL
        );

        page.setPadding(
                dp(20),
                dp(25),
                dp(20),
                dp(30)
        );

        GradientDrawable bg =
                new GradientDrawable(
                        GradientDrawable.Orientation.TL_BR,
                        new int[]{
                                Color.parseColor("#EEF4FF"),
                                Color.parseColor("#CDEFF7"),
                                Color.parseColor("#7EDFF2")
                        }
                );

        page.setBackground(bg);

        page.setLayoutParams(
                new ScrollView.LayoutParams(
                        -1,
                        -1
                )
        );

        scroll.addView(page);

        root.addView(
                scroll,
                new LinearLayout.LayoutParams(
                        -1,
                        0,
                        1
                )
        );

        TextView back =
                text(
                        "‹  Back",
                        15,
                        BLUE
                );

        back.setTypeface(
                Typeface.DEFAULT_BOLD
        );

        back.setPadding(
                dp(16),
                dp(8),
                dp(18),
                dp(8)
        );

        GradientDrawable backBg =
                new GradientDrawable();

        backBg.setColor(
                Color.argb(140, 255, 255, 255)
        );

        backBg.setCornerRadius(
                dp(30)
        );

        backBg.setStroke(
                dp(1),
                Color.argb(190, 255, 255, 255)
        );

        back.setBackground(backBg);

        back.setOnClickListener(
                new View.OnClickListener() {
                    @Override
                    public void onClick(View v) {
                        showHome();
                    }
                }
        );

        page.addView(
                back,
                new LinearLayout.LayoutParams(
                        -2,
                        -2
                )
        );

        TextView eyebrow =
                text(
                        "●  LIVE TRACKING",
                        11,
                        Color.parseColor("#0284C7")
                );

        eyebrow.setTypeface(
                Typeface.DEFAULT_BOLD
        );

        eyebrow.setLetterSpacing(0.18f);

        page.addView(
                eyebrow,
                margin(2, 26, 0, 0)
        );

        TextView titleView =
                text(
                        title,
                        34,
                        NAVY
                );

        titleView.setTypeface(
                Typeface.DEFAULT_BOLD
        );

        page.addView(
                titleView,
                margin(0, 6, 0, 0)
        );

        page.addView(
                text(
                        subtitle,
                        14,
                        GRAY
                ),
                margin(2, 6, 30, 22)
        );

        for (String item : items) {

            LinearLayout c =
                    new LinearLayout(this);

            c.setOrientation(
                    LinearLayout.HORIZONTAL
            );

            c.setGravity(
                    Gravity.CENTER_VERTICAL
            );

            c.setPadding(
                    dp(18),
                    dp(18),
                    dp(18),
                    dp(18)
            );

            GradientDrawable cardBg =
                    new GradientDrawable();

            cardBg.setColor(
                    Color.argb(150, 255, 255, 255)
            );

            cardBg.setCornerRadius(
                    dp(24)
            );

            cardBg.setStroke(
                    dp(1),
                    Color.argb(200, 255, 255, 255)
            );

            c.setBackground(cardBg);

            if (Build.VERSION.SDK_INT >=
                    Build.VERSION_CODES.LOLLIPOP) {

                c.setElevation(
                        dp(6)
                );
            }

            c.addView(
                    text(
                            "●",
                            13,
                            Color.parseColor("#F59E0B")
                    )
            );

            TextView itemText =
                    text(
                            item,
                            15,
                            NAVY
                    );

            itemText.setTypeface(
                    Typeface.DEFAULT_BOLD
            );

            itemText.setPadding(
                    dp(12),
                    0,
                    0,
                    0
            );

            c.addView(itemText);

            page.addView(
                    c,
                    margin(0, 0, 0, 12)
            );
        }
    }     

    // =========================================================
    // MAIN CARD
    // =========================================================

    private LinearLayout card() {

        LinearLayout c =
                new LinearLayout(this);

        c.setOrientation(
                LinearLayout.VERTICAL
        );

        c.setPadding(
                dp(16),
                dp(14),
                dp(16),
                dp(14)
        );

        GradientDrawable bg =
                new GradientDrawable(
                        GradientDrawable.Orientation.TL_BR,
                        new int[]{
                                Color.rgb(255, 255, 255),
                                Color.rgb(246, 248, 253)
                        }
                );

        bg.setCornerRadius(
                dp(19)
        );

        bg.setStroke(
                dp(1),
                Color.rgb(228, 233, 243)
        );

        c.setBackground(bg);

        if (Build.VERSION.SDK_INT >=
                Build.VERSION_CODES.LOLLIPOP) {

            c.setElevation(
                    dp(2)
            );
        }

        return c;
    }
 // =========================================================
// SMALL BUTTON — PREMIUM (للـ cards لخرين)
// =========================================================
private Button smallButton(String label) {
    Button b = new Button(this);
    b.setText(label);
    b.setTextSize(10);
    b.setTextColor(Color.WHITE);
    b.setTypeface(Typeface.DEFAULT_BOLD);
    b.setAllCaps(false);
    b.setLetterSpacing(0.04f);
    b.setMinHeight(0);
    b.setMinimumHeight(0);
    b.setMinWidth(0);
    b.setMinimumWidth(0);
    b.setPadding(dp(16), dp(8), dp(16), dp(8));
    GradientDrawable bg = new GradientDrawable(
        GradientDrawable.Orientation.TL_BR,
        new int[]{ Color.parseColor("#245FE8"), Color.parseColor("#5148D8"), Color.parseColor("#783FE0") }
    );
    bg.setCornerRadius(dp(11));
    bg.setStroke((int) dp(1), Color.parseColor("#8CA8FF"));
    b.setBackground(bg);
    b.setBackgroundTintList(null);
    b.setStateListAnimator(null);
    b.setElevation(dp(5));
    return b;
}
    
    // =========================================================
    // TEXT HELPER
    // =========================================================

    private TextView text(
            String value,
            float size,
            int color
    ) {

        TextView t =
                new TextView(this);

        t.setText(value);
        t.setTextSize(size);
        t.setTextColor(color);

        return t;
    }

    // =========================================================
    // MARGIN HELPER
    // =========================================================

    private LinearLayout.LayoutParams margin(
            int left,
            int top,
            int right,
            int bottom
    ) {

        LinearLayout.LayoutParams p =
                new LinearLayout.LayoutParams(
                        -1,
                        -2
                );

        p.setMargins(
                dp(left),
                dp(top),
                dp(right),
                dp(bottom)
        );

        return p;
    }

    // =========================================================
    // DP HELPER
    // =========================================================

    private int dp(
            int value
    ) {

        return (int)(
                value *
                getResources()
                        .getDisplayMetrics()
                        .density
                        + 0.5f
        );
    }

    // =========================================================
    // HARDWARE BACK NAVIGATION
    // =========================================================

    @Override
    public void onBackPressed() {

        if (currentPage.equals("HOME")) {

            super.onBackPressed();

        } else if (currentPage.equals("APPOINTMENTS")) {

            showHome();

        } else if (currentPage.equals("VISA_TYPE")) {

            showAppointments();

        } else if (currentPage.equals("PREVIOUS_VISA")) {

            showVisaTypePage();

        } else if (currentPage.equals("ISSUING_COUNTRY")) {

            showPreviousSpainVisaPage();

        } else if (currentPage.equals("VISA_VALIDITY")) {

            showVisaIssuingCountryPage();

        } else if (currentPage.equals("CATEGORY")) {

            if (selectedCategory.equals("ALG1")) {

                showPreviousSpainVisaPage();

            } else {

                showVisaValidityPage();
            }

        } else if (currentPage.equals("DETAILS")) {

            showAppointmentCategoryPage();

        } else if (currentPage.equals("ALERTS")) {

            showHome();

        } else if (currentPage.equals("CENTERS")) {

            showHome();

        } else if (currentPage.equals("TRACKING")) {

            showHome();

        } else if (currentPage.equals("COUNTRIES")) {

            showHome();

        } else if (currentPage.equals("STATISTICS")) {

            showHome();

        } else if (currentPage.equals("SETTINGS")) {

            showHome();

        } else {

          showHome();
        }
    }



// =====================================================
// OFFICIAL VISA PORTAL URL
// =====================================================

public static String getVisaPortalUrl(String selectedCountry) {

    if (selectedCountry == null || selectedCountry.trim().isEmpty()) {
        return null;
    }

    // Normalize country value
    String country = selectedCountry.trim();

    switch (country) {

        // ================= SCHENGEN COUNTRIES =================

        case "AT":
        case "Austria":
            return "https://www.bmeia.gv.at/en/travel-stay/entry-and-residence-in-austria/visa";

        case "BE":
        case "Belgium":
            return "https://diplomatie.belgium.be/en/travel-belgium/visa-belgium";

        case "BG":
        case "Bulgaria":
            return "https://www.mfa.bg/en/services-travel/consular-services/travel-to-bulgaria/visas";

        case "HR":
        case "Croatia":
            return "https://mvep.gov.hr/consular-information-22801/visas-22807/22807";

        case "CZ":
        case "Czechia":
        case "Czech Republic":
            return "https://mzv.gov.cz/jnp/en/information_for_aliens/visa/index.html";

        case "DK":
        case "Denmark":
            return "https://um.dk/en/travel-and-residence/how-to-apply-for-a-visa";

        case "EE":
        case "Estonia":
            return "https://vm.ee/en/consular-visa-and-travel-information/visa";

        case "FI":
        case "Finland":
            return "https://um.fi/visa-to-visit-finland";

        case "FR":
        case "France":
            return "https://france-visas.gouv.fr/en";

        case "DE":
        case "Germany":
            return "https://www.auswaertiges-amt.de/en/visa-service";

        case "GR":
        case "Greece":
            return "https://www.mfa.gr/en/visas";

        case "HU":
        case "Hungary":
            return "https://konzinfo.mfa.gov.hu/en";

        case "IS":
        case "Iceland":
            return "https://island.is/en/visa";

        case "IT":
        case "Italy":
            return "https://vistoperitalia.esteri.it/home/en";

        case "LV":
        case "Latvia":
            return "https://www.mfa.gov.lv/en/visas";

        case "LI":
        case "Liechtenstein":
            return "https://www.llv.li/en/national-administration/office-for-construction-and-infrastructure/immigration-and-passports/entry-and-residence/visa";

        case "LT":
        case "Lithuania":
            return "https://keliauk.urm.lt/en/entry-to-lithuania/visas";

        case "LU":
        case "Luxembourg":
            return "https://guichet.public.lu/en/citoyens/immigration/plus-3-mois/entree-sejour/visa.html";

        case "MT":
        case "Malta":
            return "https://identita.gov.mt/visas-and-citizenship/visa-applications";

        case "NL":
        case "Netherlands":
            return "https://www.netherlandsworldwide.nl/visa-the-netherlands";

        case "NO":
        case "Norway":
            return "https://www.udi.no/en/want-to-apply/visit-and-holiday/";

        case "PL":
        case "Poland":
            return "https://www.gov.pl/web/diplomacy/visas";

        case "PT":
        case "Portugal":
            return "https://vistos.mne.gov.pt/en";

        case "RO":
        case "Romania":
            return "https://eviza.mae.ro";

        case "SK":
        case "Slovakia":
            return "https://www.mzv.sk/web/en/visa-and-services";

        case "SI":
        case "Slovenia":
            return "https://www.gov.si/en/topics/entry-and-residence/visas";

        case "ES":
        case "Spain":
            return "https://www.exteriores.gob.es/en/ServiciosAlCiudadano/Paginas/Visados.aspx";

        case "SE":
        case "Sweden":
            return "https://www.migrationsverket.se/en/you-want-to-apply/visit-sweden.html";

        case "CH":
        case "Switzerland":
            return "https://www.eda.admin.ch/countries/algeria/en/home/visa/entry-ch.html";


        // ================= AMERICAS =================

        case "US":
        case "USA":
        case "United States":
            return "https://travel.state.gov/content/travel/en/us-visas.html";

        case "CA":
        case "Canada":
            return "https://www.canada.ca/en/immigration-refugees-citizenship/services/visit-canada.html";


        // ================= UNITED KINGDOM =================

        case "GB":
        case "UK":
        case "United Kingdom":
            return "https://www.gov.uk/standard-visitor";


        // ================= AUSTRALIA =================

        case "AU":
        case "Australia":
            return "https://immi.homeaffairs.gov.au/visas/getting-a-visa/visa-finder/visit";


        // ================= UNKNOWN COUNTRY =================

        default:
            return null;
    }
}       
            
// =========================================================
// OLD VISA METHODS — TEMPORARY
// =========================================================

private void showPreviousSpainVisaPage() {
}

private void showVisaValidityPage() {
}

private void showVisaTypePage() {
}

private void showVisaIssuingCountryPage() {
}

// =====================================================
// QUICK ACTION ITEM — PREMIUM COMPACT DESIGN
// =====================================================

private LinearLayout createQuickAction(
        String title,
        String subtitle,
        int iconRes,
        boolean highlighted
) {

    LinearLayout item =
            new LinearLayout(this);

    item.setOrientation(
            LinearLayout.VERTICAL
    );

    item.setGravity(
            Gravity.CENTER
    );

    item.setPadding(
            dp(4),
            dp(2),
            dp(4),
            dp(4)
    );

    // =====================================================
    // ICON — COMPACT WHITE CIRCLE
    // =====================================================

    ImageView icon =
            new ImageView(this);

    icon.setImageResource(
            iconRes
    );

    icon.setScaleType(
            ImageView.ScaleType.FIT_CENTER
    );

    icon.setPadding(
            dp(5),
            dp(5),
            dp(5),
            dp(5)
    );

    GradientDrawable iconBg =
            new GradientDrawable();

    iconBg.setShape(
            GradientDrawable.OVAL
    );

    iconBg.setColor(
            Color.WHITE
    );

    icon.setBackground(
            iconBg
    );

    LinearLayout.LayoutParams iconParams =
            new LinearLayout.LayoutParams(
                    dp(32),
                    dp(32)
            );

    iconParams.setMargins(
            0,
            0,
            0,
            dp(3)
    );

    item.addView(
            icon,
            iconParams
    );

  // =====================================================
// TITLE — BLACK
// =====================================================

TextView titleView =
        text(
                title,
                12,
                Color.parseColor("#111827")
        );

titleView.setGravity(
        Gravity.CENTER
);

titleView.setTypeface(
        Typeface.DEFAULT_BOLD
);

item.addView(
        titleView
);

// =====================================================
// SUBTITLE — DARK GRAY
// =====================================================

TextView subtitleView =
        text(
                subtitle,
                10,
                Color.parseColor("#263238")
        );

subtitleView.setGravity(
        Gravity.CENTER
);

subtitleView.setMaxLines(2);

subtitleView.setLineSpacing(
        0,
        1.0f
);

LinearLayout.LayoutParams subtitleParams =
        new LinearLayout.LayoutParams(
                -1,
                -2
        );

subtitleParams.setMargins(
        0,
        dp(2),
        0,
        0
);

item.addView(
        subtitleView,
        subtitleParams
);

return item;
    }
   // =====================================================
// NEW APPLICATION — DESTINATION SELECTION
// =====================================================

private void showNewApplication() {

    // =================================================
    // EDGE-TO-EDGE — NEW APPLICATION
    // =================================================

    getWindow()
    .setStatusBarColor(
        Color.parseColor("#29234F")
    );

getWindow()
    .getDecorView()
    .setSystemUiVisibility(
        0
    );

    LinearLayout page =
            new LinearLayout(this);

    page.setOrientation(
            LinearLayout.VERTICAL
    );

    page
    .setPadding(
        0,
        -dp(2),
        0,
        dp(20)
    );

page.setBackgroundResource(R.drawable.bg_main);
    
        // =================================================
// MAIN CARD — PREMIUM GRADIENT
// =================================================

LinearLayout mainCard =
        new LinearLayout(this);

mainCard.setOrientation(
        LinearLayout.VERTICAL
);

mainCard.setPadding(
        dp(14),
        dp(12),
        dp(14),
        dp(18)
);

GradientDrawable mainCardBackground =
        new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{
        Color.parseColor("#3B356A"),
        Color.parseColor("#29234F"),
        Color.parseColor("#1A1840")
}
);
    
mainCardBackground.setCornerRadius(
        dp(24)
);

mainCardBackground.setStroke(
        dp(1),
        Color.parseColor("#6B65A8")
);

mainCard.setBackground(
        mainCardBackground
);

mainCard.setElevation(
        dp(5)
);
  // =================================================
// HEADER INSIDE MAIN CARD
// =================================================

LinearLayout cardHeader =
        new LinearLayout(this);

cardHeader.setOrientation(
        LinearLayout.HORIZONTAL
);

cardHeader.setGravity(
        Gravity.CENTER_VERTICAL
);
    
// =================================================
// BACK GROUP — FIX
// =================================================

LinearLayout backGroup =
        new LinearLayout(this);

backGroup.setOrientation(
        LinearLayout.HORIZONTAL
);

backGroup.setGravity(
        Gravity.CENTER_VERTICAL
);

backGroup.setClickable(true);

backGroup.setFocusable(true);
    
// =================================================
// BACK LABEL ONLY
// =================================================

TextView backLabel = text(
        "< Back",
        17,
        Color.parseColor("#0284C7")
);
backLabel.setTypeface(
        Typeface.create(
                "sans-serif",
                Typeface.BOLD
        )
);

backLabel.setGravity(Gravity.CENTER_VERTICAL);

// =================================================
// BACK GROUP
// =================================================

backGroup.setOrientation(LinearLayout.HORIZONTAL);
backGroup.setGravity(Gravity.CENTER_VERTICAL);
backGroup.removeAllViews();

LinearLayout.LayoutParams backLabelParams = new LinearLayout.LayoutParams(
        -2, dp(44)
);
TextView backArrow = text(
        "<",
        20,
        Color.parseColor("#0284C7")
);
backArrow.setTypeface(Typeface.create("sans-serif", Typeface.BOLD));
backArrow.setGravity(Gravity.CENTER_VERTICAL);

LinearLayout.LayoutParams backArrowParams = new LinearLayout.LayoutParams(-2, dp(44));
backArrowParams.setMargins(dp(-12), 0, dp(4), 0);
backGroup.addView(backArrow, backArrowParams);

backLabelParams.setMargins(0, 0, 0, 0);
backGroup.addView(backLabel, backLabelParams);

backGroup.setOnClickListener(v -> showApplications());

// =================================================
// ADD BACK GROUP TO HEADER
// =================================================

LinearLayout.LayoutParams cardHeaderParams = new LinearLayout.LayoutParams(-2, dp(32));
cardHeaderParams.setMargins(0, dp(-6), 0, 0);
cardHeader.addView(backGroup, cardHeaderParams);

mainCard.addView(cardHeader);

// =================================================
// NEW APPLICATION BANNER — PREMIUM HEADER
// =================================================

ImageView applicationBanner = new ImageView(this);
applicationBanner.setImageResource(R.drawable.application_banner);
applicationBanner.setScaleType(ImageView.ScaleType.CENTER_CROP);

GradientDrawable applicationBannerShape = new GradientDrawable();
applicationBannerShape.setShape(GradientDrawable.RECTANGLE);
applicationBannerShape.setCornerRadius(dp(28));
applicationBanner.setBackground(applicationBannerShape);
applicationBanner.setClipToOutline(true);

LinearLayout.LayoutParams applicationBannerParams = new LinearLayout.LayoutParams(
        LinearLayout.LayoutParams.MATCH_PARENT, dp(130));
applicationBannerParams.setMargins(dp(4), dp(8), dp(4), 0);
mainCard.addView(applicationBanner, applicationBannerParams);

// =================================================
// DESCRIPTION — DARK TEXT
// =================================================

TextView description = text(
        "Where are you planning to apply?",
        16,
        Color.parseColor("#102B52")
);

description.setTypeface(
        Typeface.create(
                "sans-serif-medium",
                Typeface.BOLD
        )
);

description.setLineSpacing(dp(3), 1.05f);

LinearLayout.LayoutParams descriptionParams = new LinearLayout.LayoutParams(
        -1, -2
);
descriptionParams.setMargins(dp(14), dp(14), 0, dp(8));
mainCard.addView(description, descriptionParams);
    
// =================================================
// DESTINATION FILTERS — PREMIUM PILLS WITH ICONS
// =================================================

LinearLayout filterRow = new LinearLayout(this);
filterRow.setOrientation(LinearLayout.HORIZONTAL);
filterRow.setGravity(Gravity.CENTER_VERTICAL);

String[] filterNames = {
        "Popular", "Schengen", "Americas"
};

int[] filterIcons = {
        R.drawable.ic_filter_popular,
        R.drawable.ic_filter_schengen,
        R.drawable.ic_filter_americas
};

for (int i = 0; i < filterNames.length; i++) {

    final int filterIndex = i;

    LinearLayout filter = new LinearLayout(this);
    filter.setOrientation(LinearLayout.HORIZONTAL);
    filter.setGravity(Gravity.CENTER);
    filter.setPadding(dp(7), dp(8), dp(7), dp(8));

    GradientDrawable filterBackground = new GradientDrawable();
    filterBackground.setCornerRadius(dp(24));

    if (i == 0) {
        filterBackground.setColor(Color.parseColor("#6548F5"));
    } else {
        filterBackground.setColor(Color.TRANSPARENT);
        filterBackground.setStroke(dp(1), Color.parseColor("#8E8BFA"));
    }

    filter.setBackground(filterBackground);

    // Small filter icon
    ImageView filterIcon = new ImageView(this);
    filterIcon.setImageResource(filterIcons[i]);
    filterIcon.setColorFilter(
            i == 0 ? Color.WHITE : Color.parseColor("#6548F5")
    );
    filterIcon.setScaleType(ImageView.ScaleType.FIT_CENTER);

    int iconSize = filterIndex == 1 ? dp(17) : dp(15);

    LinearLayout.LayoutParams iconParams = new LinearLayout.LayoutParams(
            iconSize, iconSize
    );
    iconParams.setMargins(0, 0, dp(5), 0);
    filter.addView(filterIcon, iconParams);

    // Filter label
    TextView label = text(
            filterNames[i],
            12,
            i == 0 ? Color.WHITE : Color.parseColor("#6548F5")
    );
    label.setTypeface(Typeface.DEFAULT_BOLD);
    label.setSingleLine(true);
    filter.addView(label);

    LinearLayout.LayoutParams filterParams = new LinearLayout.LayoutParams(
        0, dp(42), 1f
);
filterParams.setMargins(dp(3), 0, dp(3), 0);
    filterRow.addView(filter, filterParams);

    filter.setOnClickListener(v -> {

        for (int j = 0; j < filterRow.getChildCount(); j++) {

            LinearLayout other = (LinearLayout) filterRow.getChildAt(j);
            boolean selected = j == filterIndex;

            GradientDrawable bg = new GradientDrawable();
            bg.setCornerRadius(dp(24));

            if (selected) {
                bg.setColor(Color.parseColor("#6548F5"));
            } else {
                bg.setColor(Color.TRANSPARENT);
                bg.setStroke(dp(1), Color.parseColor("#8E8BFA"));
            }

            other.setBackground(bg);

            ImageView otherIcon = (ImageView) other.getChildAt(0);
            TextView otherLabel = (TextView) other.getChildAt(1);

            int tint = selected ? Color.WHITE : Color.parseColor("#6548F5");
            otherIcon.setColorFilter(tint);
            otherLabel.setTextColor(tint);
        }

        // Destination filtering will be connected later.
    });
}

// =================================================
// ADD FILTERS OUTSIDE THE WAVE
// =================================================

LinearLayout.LayoutParams filterRowOutsideParams = new LinearLayout.LayoutParams(
        -1, -2
);

filterRowOutsideParams.setMargins(
        dp(16), dp(-6), dp(16), dp(-2)
);

filterRow.setPadding(
        0, 0, 0, 0
);

// =================================================
// ADD MAIN CARD TO PAGE — CLEAN BACKGROUND
// =================================================

mainCard.setBackgroundColor(Color.TRANSPARENT);
mainCard.setElevation(0);

LinearLayout.LayoutParams mainCardParams =
        new LinearLayout.LayoutParams(
                -1,
                -2
        );

mainCardParams.setMargins(
        dp(22),
        dp(12),
        dp(22),
        dp(8)
);

page.addView(
        mainCard,
        mainCardParams
);

// =================================================
// ADD FILTER ROW TO PAGE
// =================================================

page.addView(
        filterRow,
        filterRowOutsideParams
);
// =================================================
// DESTINATION TITLE + MODERN VERIFIED BADGE
// =================================================

LinearLayout destinationHeader =
        new LinearLayout(this);

destinationHeader.setOrientation(
        LinearLayout.HORIZONTAL
);

destinationHeader.setGravity(
        Gravity.CENTER_VERTICAL
);

// Destination title
TextView destinationTitle = text(
        "Destination",
        20,
        Color.parseColor("#243B78")
);

destinationTitle.setTypeface(
        Typeface.create(
                "sans-serif",
                Typeface.BOLD
        )
);

destinationHeader.addView(
        destinationTitle
);

// Modern blue verified badge AFTER title
TextView verifiedBadge = text(
        "✓",
        11,
        Color.WHITE
);

verifiedBadge.setTypeface(
        Typeface.DEFAULT_BOLD
);

verifiedBadge.setGravity(
        Gravity.CENTER
);

GradientDrawable verifiedBg =
        new GradientDrawable();

verifiedBg.setShape(
        GradientDrawable.OVAL
);

verifiedBg.setColor(
        Color.parseColor("#3897F0")
);

verifiedBadge.setBackground(
        verifiedBg
);

LinearLayout.LayoutParams verifiedParams =
        new LinearLayout.LayoutParams(
                dp(17),
                dp(17)
        );

verifiedParams.setMargins(
        dp(7),
        dp(2),
        0,
        0
);

destinationHeader.addView(
        verifiedBadge,
        verifiedParams
);

// Position and spacing
LinearLayout.LayoutParams destinationHeaderParams =
        new LinearLayout.LayoutParams(
                -1,
                -2
        );

destinationHeaderParams.setMargins(
        dp(20),
        dp(14),
        dp(18),
        dp(10)
);

page.addView(
        destinationHeader,
        destinationHeaderParams
);
    
// =================================================
// DESTINATION LIST — COMPACT PREMIUM VISA CARDS
// =================================================

LinearLayout grid = new LinearLayout(this);
grid.setOrientation(LinearLayout.VERTICAL);
grid.setPadding(dp(16), dp(2), dp(16), dp(6));

String[] names = {
        "Schengen",
        "United States",
        "United Kingdom",
        "Canada",
        "Australia",
        "Other Countries"
};

String[] subtitles = {
        "26 European countries • Multiple entry",
        "Tourist / Business Visa • Up to 90 days",
        "Standard Visitor • Up to 6 months",
        "Visitor Visa / eTA • Up to 6 months",
        "Visitor Visa • Explore Australia",
        "Discover more destinations"
};

String[] details = {
        "High approval rate",
        "Processing time: 2–4 weeks",
        "High approval rate",
        "Processing time: 1–3 weeks",
        "Visa requirements vary",
        "Explore available visa options"
};

int[] icons = {
        R.drawable.ic_schengen,
        R.drawable.ic_usa,
        R.drawable.ic_england,
        R.drawable.ic_canada,
        R.drawable.ic_australia,
        R.drawable.ic_other
};
    
final int[] selectedDestination = {-1};
for (int i = 0; i < names.length; i++) {

    final int index = i;

    // CARD
    LinearLayout item = new LinearLayout(this);
    item.setOrientation(LinearLayout.HORIZONTAL);
    item.setGravity(Gravity.CENTER_VERTICAL);
    item.setPadding(dp(10), dp(7), dp(8), dp(7));

    GradientDrawable cardBg = new GradientDrawable();
    cardBg.setColor(Color.WHITE);
    cardBg.setCornerRadius(dp(20));
    cardBg.setStroke(
            dp(1),
            Color.parseColor("#EEF0FF")
    );

    item.setBackground(cardBg);
    item.setElevation(dp(2));

    LinearLayout.LayoutParams itemParams =
            new LinearLayout.LayoutParams(
                    -1,
                    -2
            );

    itemParams.setMargins(
            0,
            dp(3),
            0,
            dp(4)
    );

    // CIRCULAR FLAG HALO
    FrameLayout iconFrame = new FrameLayout(this);

    GradientDrawable haloBg = new GradientDrawable();
    haloBg.setShape(GradientDrawable.OVAL);
    haloBg.setColor(Color.parseColor("#F0F3FF"));
    haloBg.setStroke(
            dp(1),
            Color.parseColor("#E1E8FF")
    );

    iconFrame.setBackground(haloBg);

    LinearLayout.LayoutParams iconFrameParams =
            new LinearLayout.LayoutParams(
                    dp(54),
                    dp(54)
            );

    iconFrameParams.setMargins(
            0,
            0,
            dp(9),
            0
    );

    ImageView flag = new ImageView(this);
    flag.setImageResource(icons[i]);
    flag.setColorFilter(null);
    flag.setScaleType(ImageView.ScaleType.FIT_CENTER);
    flag.setPadding(dp(5), dp(5), dp(5), dp(5));

    FrameLayout.LayoutParams flagParams =
            new FrameLayout.LayoutParams(
                    -1,
                    -1
            );

    iconFrame.addView(flag, flagParams);
// =================================================
// NEON ORBIT — HIDDEN UNTIL CARD PRESS
// =================================================

NeonOrbitView neonOrbit =
        new NeonOrbitView(this);

FrameLayout.LayoutParams orbitParams =
        new FrameLayout.LayoutParams(
                -1,
                -1
        );

neonOrbit.setVisibility(View.GONE);

iconFrame.addView(
        neonOrbit,
        orbitParams
);
    // TEXT CONTENT
    LinearLayout labels = new LinearLayout(this);
    labels.setOrientation(LinearLayout.VERTICAL);
    labels.setGravity(Gravity.CENTER_VERTICAL);

    TextView title = text(
            names[i],
            16,
            Color.parseColor("#142B55")
    );

    title.setTypeface(
            Typeface.create(
                    "sans-serif",
                    Typeface.BOLD
            )
    );

    TextView subtitle = text(
            subtitles[i],
            11,
            Color.parseColor("#7180A4")
    );

    subtitle.setMaxLines(2);
    subtitle.setLineSpacing(0, 1.0f);

    LinearLayout.LayoutParams subtitleParams =
            new LinearLayout.LayoutParams(
                    -1,
                    -2
            );

    subtitleParams.setMargins(
            0,
            dp(2),
            0,
            0
    );

    // DETAIL ROW
    LinearLayout detailRow = new LinearLayout(this);
    detailRow.setOrientation(LinearLayout.HORIZONTAL);
    detailRow.setGravity(Gravity.CENTER_VERTICAL);

    TextView detailIcon = text(
            (i == 1 || i == 3) ? "◷" : "✓",
            13,
            Color.parseColor("#6554E8")
    );

    detailIcon.setGravity(Gravity.CENTER);

    LinearLayout.LayoutParams detailIconParams =
            new LinearLayout.LayoutParams(
                    dp(18),
                    dp(18)
            );

    TextView detailText = text(
            details[i],
            11,
            Color.parseColor("#6554D9")
    );

    LinearLayout.LayoutParams detailTextParams =
            new LinearLayout.LayoutParams(
                    0,
                    -2,
                    1f
            );

    detailTextParams.setMargins(
            dp(4),
            0,
            0,
            0
    );

    detailRow.addView(detailIcon, detailIconParams);
    detailRow.addView(detailText, detailTextParams);

    LinearLayout.LayoutParams detailRowParams =
            new LinearLayout.LayoutParams(
                    -1,
                    -2
            );

    detailRowParams.setMargins(
            0,
            dp(2),
            0,
            0
    );

    labels.addView(title);
    labels.addView(subtitle, subtitleParams);
    labels.addView(detailRow, detailRowParams);

    // RIGHT ARROW
    TextView arrow = text(
            "›",
            27,
            Color.parseColor("#8AA2E8")
    );

    arrow.setGravity(Gravity.CENTER);

    // ASSEMBLE CARD
    item.addView(iconFrame, iconFrameParams);

    item.addView(
            labels,
            new LinearLayout.LayoutParams(
                    0,
                    -2,
                    1f
            )
    );

    item.addView(
            arrow,
            new LinearLayout.LayoutParams(
                    dp(20),
                    dp(40)
            )
    );

  
item.setOnClickListener(v -> {
    selectedDestination[0] = index;

// Reset all destination cards
for (int j = 0; j < grid.getChildCount(); j++) {

    View child = grid.getChildAt(j);

    if (child instanceof LinearLayout) {

        LinearLayout oldCard = (LinearLayout) child;

        GradientDrawable normalBg =
                new GradientDrawable();

        normalBg.setColor(Color.WHITE);
        normalBg.setCornerRadius(dp(20));

        normalBg.setStroke(
                dp(1),
                Color.parseColor("#EEF0FF")
        );

        oldCard.setBackground(normalBg);
        oldCard.setElevation(dp(2));

        // Reset destination title color
        if (oldCard.getChildCount() > 1
                && oldCard.getChildAt(1) instanceof LinearLayout) {

            LinearLayout oldLabels =
                    (LinearLayout) oldCard.getChildAt(1);

            if (oldLabels.getChildCount() > 0
                    && oldLabels.getChildAt(0) instanceof TextView) {

                TextView oldTitle =
                        (TextView) oldLabels.getChildAt(0);

                oldTitle.setTextColor(
                        Color.parseColor("#142B55")
                );
            }
        }
    }
}

// Premium selected-card border
   
    GradientDrawable selectedBg =
            new GradientDrawable();

    selectedBg.setColor(Color.WHITE);
    selectedBg.setCornerRadius(dp(20));

    selectedBg.setStroke(
            dp(2),
            Color.parseColor("#7657E8")
    );

    item.setBackground(selectedBg);
    item.setElevation(dp(5));
    
// Premium selected destination title
title.setTextColor(
        Color.parseColor("#6548F5")
);

title.setTypeface(
        Typeface.create(
                "sans-serif",
                Typeface.BOLD
        )
);
    // Stop any previous orbit animation
    for (int j = 0; j < grid.getChildCount(); j++) {

        View child = grid.getChildAt(j);

        if (child instanceof LinearLayout) {

            LinearLayout card = (LinearLayout) child;

            if (card.getChildCount() > 0
                    && card.getChildAt(0) instanceof FrameLayout) {

                FrameLayout frame =
                        (FrameLayout) card.getChildAt(0);

                for (int k = 0; k < frame.getChildCount(); k++) {

                    View overlay = frame.getChildAt(k);

                    if (overlay instanceof NeonOrbitView) {
                        ((NeonOrbitView) overlay).stopOrbit();
                        overlay.setVisibility(View.GONE);
                    }
                }
            }
        }
    }

    // Start orbit on the selected card
    neonOrbit.setVisibility(View.VISIBLE);
    neonOrbit.startOrbit();

    // Stop after a short glow effect
    neonOrbit.postDelayed(() -> {
        neonOrbit.stopOrbit();
        neonOrbit.setVisibility(View.GONE);
    }, 1200);

    // =================================================
// DESTINATION NAVIGATION
// =================================================


switch (selectedDestination[0]) {

    case 0:
        // SCHENGEN
        showSchengenCountries();
        break;

    case 1:
        // UNITED STATES
        selectedCountry = "US";
        getSharedPreferences("RV_SETTINGS", MODE_PRIVATE)
                .edit()
                .putString("selected_country", "US")
                .apply();
        showApplicationCenters();
        break;

    case 2:
        // UNITED KINGDOM
        selectedCountry = "GB";
        getSharedPreferences("RV_SETTINGS", MODE_PRIVATE)
                .edit()
                .putString("selected_country", "GB")
                .apply();
        showApplicationCenters();
        break;

    case 3:
        // CANADA
        selectedCountry = "CA";
        getSharedPreferences("RV_SETTINGS", MODE_PRIVATE)
                .edit()
                .putString("selected_country", "CA")
                .apply();
        showApplicationCenters();
        break;

    case 4:
        // AUSTRALIA
        selectedCountry = "AU";
        getSharedPreferences("RV_SETTINGS", MODE_PRIVATE)
                .edit()
                .putString("selected_country", "AU")
                .apply();
        showApplicationCenters();
        break;

    case 5:
        // OTHER COUNTRIES
        Toast.makeText(
                this,
                "More destinations coming soon.",
                Toast.LENGTH_SHORT
        ).show();
        break;
}
});
      
item.setTag(index);
    grid.addView(item, itemParams);
}

page.addView(grid);
    
// =================================================
// FUNCTIONAL DESTINATION FILTERS
// =================================================

for (int f = 0; f < filterRow.getChildCount(); f++) {

    final int filterIndex = f;

    LinearLayout filter =
            (LinearLayout) filterRow.getChildAt(f);

    filter.setOnClickListener(v -> {

        // Update selected filter appearance
        for (int j = 0; j < filterRow.getChildCount(); j++) {

            LinearLayout other =
                    (LinearLayout) filterRow.getChildAt(j);

            boolean selected = j == filterIndex;

            GradientDrawable bg =
                    new GradientDrawable();

            bg.setCornerRadius(dp(24));

            if (selected) {
                bg.setColor(Color.parseColor("#6548F5"));
            } else {
                bg.setColor(Color.TRANSPARENT);
                bg.setStroke(
                        dp(1),
                        Color.parseColor("#8E8BFA")
                );
            }

            other.setBackground(bg);

            ImageView icon =
                    (ImageView) other.getChildAt(0);

            TextView label =
                    (TextView) other.getChildAt(1);

            int tint = selected ? Color.WHITE : Color.parseColor("#6548F5");

            icon.setColorFilter(tint);
            label.setTextColor(tint);
        }

        // Filter destination cards
        for (int i = 0; i < grid.getChildCount(); i++) {

            View card = grid.getChildAt(i);

            Object tag = card.getTag();

            if (!(tag instanceof Integer)) {
                continue;
            }

            int destinationIndex = (Integer) tag;

            boolean show;

            if (filterIndex == 0) {
                // Popular: show all destinations
                show = true;

            } else if (filterIndex == 1) {
                // Schengen
                show = destinationIndex == 0;

            } else {
                // Americas: United States and Canada
                show = destinationIndex == 1
                        || destinationIndex == 3;
            }

            card.setVisibility(
                    show ? View.VISIBLE : View.GONE
            );
        }
    });
}
// =================================================
// CONTENT SCROLL
// =================================================

ScrollView pageScroll =
        new ScrollView(this);

pageScroll.setBackgroundColor(
        Color.parseColor("#E8E5F8")
);

pageScroll.setFillViewport(true);

pageScroll.setClipToPadding(false);

pageScroll.addView(page);

setContentView(pageScroll);
    
} // END showNewApplication()   


// =====================================================
// SCHENGEN COUNTRIES
// =====================================================

private void showSchengenCountries() {

    LinearLayout page = new LinearLayout(this);
    page.setOrientation(LinearLayout.VERTICAL);
    page.setPadding(dp(18), dp(18), dp(18), dp(18));
    page.setBackgroundColor(Color.parseColor("#0B1630"));

    // HEADER
    LinearLayout header = new LinearLayout(this);
    header.setGravity(Gravity.CENTER_VERTICAL);

    TextView back = new TextView(this);
    back.setText("‹");
    back.setTextSize(34);
    back.setTextColor(Color.WHITE);
    back.setGravity(Gravity.CENTER);
    header.addView(back, new LinearLayout.LayoutParams(dp(42), dp(48)));

    back.setOnClickListener(v -> showNewApplication());

    TextView title = new TextView(this);
    title.setText("Schengen Countries");
    title.setTextSize(21);
    title.setTextColor(Color.WHITE);
    title.setTypeface(null, android.graphics.Typeface.BOLD);

    LinearLayout.LayoutParams titleParams =
            new LinearLayout.LayoutParams(
                    0, dp(48), 1
            );
    titleParams.leftMargin = dp(8);
    header.addView(title, titleParams);

    page.addView(header);

    TextView subtitle = new TextView(this);
    subtitle.setText("Select your visa destination");
    subtitle.setTextSize(13);
    subtitle.setTextColor(Color.parseColor("#AFC5E8"));
    subtitle.setPadding(dp(4), dp(4), 0, dp(18));
    page.addView(subtitle);

    // COUNTRY LIST
    ScrollView scroll = new ScrollView(this);

    LinearLayout list = new LinearLayout(this);
    list.setOrientation(LinearLayout.VERTICAL);

    String[][] countries = {
            {"Austria", "🇦🇹", "AT"},
            {"Belgium", "🇧🇪", "BE"},
            {"Bulgaria", "🇧🇬", "BG"},
            {"Croatia", "🇭🇷", "HR"},
            {"Czechia", "🇨🇿", "CZ"},
            {"Denmark", "🇩🇰", "DK"},
            {"Estonia", "🇪🇪", "EE"},
            {"Finland", "🇫🇮", "FI"},
            {"France", "🇫🇷", "FR"},
            {"Germany", "🇩🇪", "DE"},
            {"Greece", "🇬🇷", "GR"},
            {"Hungary", "🇭🇺", "HU"},
            {"Iceland", "🇮🇸", "IS"},
            {"Italy", "🇮🇹", "IT"},
            {"Latvia", "🇱🇻", "LV"},
            {"Liechtenstein", "🇱🇮", "LI"},
            {"Lithuania", "🇱🇹", "LT"},
            {"Luxembourg", "🇱🇺", "LU"},
            {"Malta", "🇲🇹", "MT"},
            {"Netherlands", "🇳🇱", "NL"},
            {"Norway", "🇳🇴", "NO"},
            {"Poland", "🇵🇱", "PL"},
            {"Portugal", "🇵🇹", "PT"},
            {"Romania", "🇷🇴", "RO"},
            {"Slovakia", "🇸🇰", "SK"},
            {"Slovenia", "🇸🇮", "SI"},
            {"Spain", "🇪🇸", "ES"},
            {"Sweden", "🇸🇪", "SE"},
            {"Switzerland", "🇨🇭", "CH"}
    };

    for (String[] country : countries) {

        LinearLayout row = new LinearLayout(this);
        row.setOrientation(LinearLayout.HORIZONTAL);
        row.setGravity(Gravity.CENTER_VERTICAL);
        row.setPadding(dp(14), 0, dp(14), 0);

        GradientDrawable rowBg = new GradientDrawable();
        rowBg.setColor(Color.parseColor("#142744"));
        rowBg.setCornerRadius(dp(13));
        rowBg.setStroke(dp(1), Color.parseColor("#29466D"));
        row.setBackground(rowBg);

        TextView flag = new TextView(this);
        flag.setText(country[1]);
        flag.setTextSize(25);
        row.addView(flag, new LinearLayout.LayoutParams(dp(42), dp(54)));

        TextView name = new TextView(this);
        name.setText(country[0]);
        name.setTextSize(15);
        name.setTextColor(Color.WHITE);
        name.setTypeface(null, android.graphics.Typeface.BOLD);

        LinearLayout.LayoutParams nameParams =
                new LinearLayout.LayoutParams(
                        0, dp(54), 1
                );
        row.addView(name, nameParams);

        TextView arrow = new TextView(this);
        arrow.setText("›");
        arrow.setTextSize(25);
        arrow.setTextColor(Color.parseColor("#74CFFF"));
        row.addView(arrow);

        row.setOnClickListener(v -> {

            getSharedPreferences(
                    "RV_SETTINGS",
                    MODE_PRIVATE
            ).edit()
             .putString("selected_country", country[2])
             .apply();

            Toast.makeText(
        this,
        country[0] + " selected",
        Toast.LENGTH_SHORT
).show();

showApplicationCenters();
        });

        LinearLayout.LayoutParams rowParams =
                new LinearLayout.LayoutParams(
                        -1, dp(54)
                );
        rowParams.bottomMargin = dp(9);

        list.addView(row, rowParams);
    }

    scroll.addView(list);

    page.addView(
            scroll,
            new LinearLayout.LayoutParams(
                    -1, 0, 1
            )
    );

    setContentView(page);
}

// =====================================================
// GLOBAL APPLICATION CENTER SELECTION
// =====================================================

private void showApplicationCenters() {

    LinearLayout page = new LinearLayout(this);
    page.setOrientation(LinearLayout.VERTICAL);
    page.setPadding(dp(18), dp(18), dp(18), dp(18));
    page.setBackgroundColor(Color.parseColor("#0B1630"));

    // HEADER
    LinearLayout header = new LinearLayout(this);
    header.setGravity(Gravity.CENTER_VERTICAL);

    TextView back = new TextView(this);
    back.setText("‹");
    back.setTextSize(34);
    back.setTextColor(Color.WHITE);
    back.setGravity(Gravity.CENTER);

    header.addView(
            back,
            new LinearLayout.LayoutParams(dp(42), dp(48))
    );

    back.setOnClickListener(v -> showSchengenCountries());

    TextView title = new TextView(this);
    title.setText("Select Application Center");
    title.setTextSize(19);
    title.setTextColor(Color.WHITE);
    title.setTypeface(null, Typeface.BOLD);

    header.addView(
            title,
            new LinearLayout.LayoutParams(0, dp(48), 1)
    );

    page.addView(header);

    // SUBTITLE
    TextView subtitle = new TextView(this);
    subtitle.setText("Choose the center for your visa appointment");
    subtitle.setTextSize(13);
    subtitle.setTextColor(Color.parseColor("#AFC5E8"));
    subtitle.setPadding(0, dp(8), 0, dp(22));

    page.addView(subtitle);

    // SELECTED DESTINATION
    LinearLayout countryCard = new LinearLayout(this);
    countryCard.setOrientation(LinearLayout.VERTICAL);
    countryCard.setPadding(dp(18), dp(16), dp(18), dp(16));

    GradientDrawable countryBg = new GradientDrawable();
    countryBg.setColor(Color.parseColor("#142744"));
    countryBg.setCornerRadius(dp(15));
    countryBg.setStroke(dp(1), Color.parseColor("#3479C9"));

    countryCard.setBackground(countryBg);

    TextView countryLabel = new TextView(this);
    countryLabel.setText("SELECTED DESTINATION");
    countryLabel.setTextSize(11);
    countryLabel.setTextColor(Color.parseColor("#74CFFF"));
    countryLabel.setTypeface(null, Typeface.BOLD);

    countryCard.addView(countryLabel);

    TextView countryName = new TextView(this);
    countryName.setText(getCountryDisplay());
    countryName.setTextSize(20);
    countryName.setTextColor(Color.WHITE);
    countryName.setTypeface(null, Typeface.BOLD);
    countryName.setPadding(0, dp(8), 0, 0);

    countryCard.addView(countryName);

    LinearLayout.LayoutParams countryParams =
            new LinearLayout.LayoutParams(-1, -2);
    countryParams.bottomMargin = dp(22);

    page.addView(countryCard, countryParams);

    // CENTER INFORMATION
    LinearLayout infoCard = new LinearLayout(this);
    infoCard.setOrientation(LinearLayout.VERTICAL);
    infoCard.setGravity(Gravity.CENTER);
    infoCard.setPadding(dp(22), dp(28), dp(22), dp(28));

    GradientDrawable infoBg = new GradientDrawable();
    infoBg.setColor(Color.parseColor("#12223E"));
    infoBg.setCornerRadius(dp(16));
    infoBg.setStroke(dp(1), Color.parseColor("#29466D"));

    infoCard.setBackground(infoBg);

    TextView centerIcon = new TextView(this);
    centerIcon.setText("◎");
    centerIcon.setTextSize(42);
    centerIcon.setTextColor(Color.parseColor("#74CFFF"));
    centerIcon.setGravity(Gravity.CENTER);

    infoCard.addView(centerIcon);

    TextView infoTitle = new TextView(this);
    infoTitle.setText("Center Availability");
    infoTitle.setTextSize(17);
    infoTitle.setTextColor(Color.WHITE);
    infoTitle.setTypeface(null, Typeface.BOLD);
    infoTitle.setGravity(Gravity.CENTER);
    infoTitle.setPadding(0, dp(12), 0, dp(8));

    infoCard.addView(infoTitle);

    TextView infoMessage = new TextView(this);
    infoMessage.setText(
            "Available application centers will be displayed "
            + "according to the selected country's official "
            + "appointment portal."
    );
    infoMessage.setTextSize(14);
    infoMessage.setTextColor(Color.parseColor("#AFC5E8"));
    infoMessage.setGravity(Gravity.CENTER);
    infoMessage.setLineSpacing(dp(4), 1f);

    infoCard.addView(infoMessage);

    LinearLayout.LayoutParams infoParams =
            new LinearLayout.LayoutParams(-1, -2);

    LinearLayout.LayoutParams infoCardParams =
        new LinearLayout.LayoutParams(-1, -2);

infoCardParams.bottomMargin = dp(16);

page.addView(infoCard, infoCardParams);

    // =====================================================
    // OFFICIAL VISA PORTAL — PREMIUM GLOBAL CARD
    // =====================================================

    LinearLayout offCard = card();

    offCard.setOrientation(LinearLayout.VERTICAL);
    offCard.setPadding(
            dp(17), dp(17),
            dp(17), dp(17)
    );
    offCard.setElevation(dp(5));

    GradientDrawable offBg = new GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            new int[]{
                    Color.rgb(12, 29, 58),
                    Color.rgb(20, 54, 105),
                    Color.rgb(29, 75, 137)
            }
    );

    offBg.setCornerRadius(dp(20));
    offBg.setStroke(dp(1), Color.rgb(49, 105, 173));
    offCard.setBackground(offBg);

    // TOP ROW
    LinearLayout offTop = new LinearLayout(this);
    offTop.setOrientation(LinearLayout.HORIZONTAL);
    offTop.setGravity(Gravity.CENTER_VERTICAL);

    // GLOBAL ICON
    TextView offIcon = new TextView(this);
    offIcon.setText("🌐");
    offIcon.setTextSize(22);
    offIcon.setGravity(Gravity.CENTER);

    GradientDrawable iconBg = new GradientDrawable();
    iconBg.setShape(GradientDrawable.OVAL);
    iconBg.setColor(Color.rgb(29, 76, 135));
    iconBg.setStroke(dp(1), Color.rgb(75, 153, 235));
    offIcon.setBackground(iconBg);

    offTop.addView(
            offIcon,
            new LinearLayout.LayoutParams(dp(48), dp(48))
    );

    // TITLE AREA
    LinearLayout offTexts = new LinearLayout(this);
    offTexts.setOrientation(LinearLayout.VERTICAL);

    LinearLayout.LayoutParams offTextParams =
            new LinearLayout.LayoutParams(0, -2, 1f);

    offTextParams.leftMargin = dp(12);

    TextView offTitle = new TextView(this);
    offTitle.setText("Official Visa Portal");
    offTitle.setTextSize(16);
    offTitle.setTextColor(Color.WHITE);
    offTitle.setTypeface(null, Typeface.BOLD);

    TextView offSubtitle = new TextView(this);
    offSubtitle.setText("Official visa information & services");
    offSubtitle.setTextSize(11);
    offSubtitle.setTextColor(Color.rgb(190, 211, 239));

    LinearLayout.LayoutParams offSubtitleParams =
            new LinearLayout.LayoutParams(-1, -2);

    offSubtitleParams.topMargin = dp(4);

    offTexts.addView(offTitle);
    offTexts.addView(offSubtitle, offSubtitleParams);
    offTop.addView(offTexts, offTextParams);

    // OFFICIAL BADGE
    TextView officialBadge = new TextView(this);
    officialBadge.setText("OFFICIAL");
    officialBadge.setTextSize(9);
    officialBadge.setTextColor(Color.rgb(111, 220, 190));
    officialBadge.setTypeface(null, Typeface.BOLD);
    officialBadge.setGravity(Gravity.CENTER);
    officialBadge.setPadding(dp(8), dp(5), dp(8), dp(5));

    GradientDrawable badgeBg = new GradientDrawable();
    badgeBg.setColor(Color.rgb(23, 68, 83));
    badgeBg.setCornerRadius(dp(8));
    badgeBg.setStroke(dp(1), Color.rgb(48, 137, 133));
    officialBadge.setBackground(badgeBg);

    offTop.addView(officialBadge);
    offCard.addView(offTop);

    // DIVIDER
    View offDivider = new View(this);
    offDivider.setBackgroundColor(Color.rgb(55, 91, 139));

    LinearLayout.LayoutParams dividerParams =
            new LinearLayout.LayoutParams(-1, dp(1));

    dividerParams.topMargin = dp(16);
    dividerParams.bottomMargin = dp(13);

    offCard.addView(offDivider, dividerParams);

    // DESCRIPTION
    TextView offDescription = new TextView(this);

    offDescription.setText(
            "Access the official government visa website "
            + "for your selected destination."
    );

    offDescription.setTextSize(12);
    offDescription.setTextColor(Color.rgb(211, 225, 244));
    offDescription.setLineSpacing(dp(3), 1f);

    offCard.addView(offDescription);

    // OPEN OFFICIAL WEBSITE BUTTON
    TextView openBtn = new TextView(this);

    openBtn.setText("OPEN OFFICIAL WEBSITE    →");
    openBtn.setTextSize(12);
    openBtn.setTextColor(Color.WHITE);
    openBtn.setTypeface(null, Typeface.BOLD);
    openBtn.setGravity(Gravity.CENTER);
    openBtn.setLetterSpacing(0.04f);
    openBtn.setPadding(dp(12), dp(14), dp(12), dp(14));

    GradientDrawable openBg = new GradientDrawable(
            GradientDrawable.Orientation.LEFT_RIGHT,
            new int[]{
                    Color.rgb(35, 125, 238),
                    Color.rgb(65, 91, 224)
            }
    );

    openBg.setCornerRadius(dp(13));
    openBtn.setBackground(openBg);

    LinearLayout.LayoutParams openParams =
            new LinearLayout.LayoutParams(-1, -2);

    openParams.topMargin = dp(16);

    offCard.addView(openBtn, openParams);

    
    // OPEN OFFICIAL PORTAL
    openBtn.setOnClickListener(v -> {

        String country = getSharedPreferences(
                "RV_SETTINGS",
                MODE_PRIVATE
        ).getString("selected_country", "");

        // Fallback to selectedCountry variable
        if (country == null || country.trim().isEmpty()) {
            country = selectedCountry;
        }

        if (country == null || country.trim().isEmpty()) {

            new AlertDialog.Builder(this)
                    .setTitle("Select Country")
                    .setMessage("Please select a country first.")
                    .setPositiveButton("OK", null)
                    .show();

            return;
        }

        String visaUrl = getVisaPortalUrl(country);

        if (visaUrl == null) {

            new AlertDialog.Builder(this)
                    .setTitle("Portal Not Configured")
                    .setMessage(
                            "The official visa portal for "
                                    + country
                                    + " is not configured yet."
                    )
                    .setPositiveButton("OK", null)
                    .show();

            return;
        }

        try {

            Intent browserIntent = new Intent(
                    Intent.ACTION_VIEW,
                    Uri.parse(visaUrl)
            );

            startActivity(browserIntent);

        } catch (Exception e) {

            new AlertDialog.Builder(this)
                    .setTitle("Unable to Open Website")
                    .setMessage("Please try again later.")
                    .setPositiveButton("OK", null)
                    .show();
        }
    });

    // ADD OFFICIAL PORTAL CARD
    page.addView(
            offCard,
            margin(0, 0, 0, 12)
    );

    setContentView(page);
}


 // =================================================
// PREMIUM WAVE BACKGROUND
// =================================================

private class PremiumWaveView extends View {

    private final Paint wavePaint =
            new Paint(Paint.ANTI_ALIAS_FLAG);

    private final Paint edgePaint =
            new Paint(Paint.ANTI_ALIAS_FLAG);

    private final Path wavePath = new Path();
    private final Path waveEdge = new Path();
    private final Path clipPath = new Path();

    private final RectF cardRect = new RectF();

    public PremiumWaveView(Context context) {
        super(context);

        setLayerType(
                View.LAYER_TYPE_SOFTWARE,
                null
        );
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        float w = getWidth();
        float h = getHeight();

        if (w <= 0 || h <= 0) {
            return;
        }

        float radius = 0f;

        cardRect.set(0, 0, w, h);

        canvas.save();

        clipPath.reset();

        clipPath.addRoundRect(
                cardRect,
                radius,
                radius,
                Path.Direction.CW
        );

        canvas.clipPath(clipPath);

        // PREMIUM CURVED WAVE SHAPE

        wavePath.reset();

        wavePath.moveTo(0, 0);
        wavePath.lineTo(w, 0);
        wavePath.lineTo(w, h * 0.70f);

        wavePath.cubicTo(
                w * 0.82f, h * 0.91f,
                w * 0.60f, h * 0.98f,
                w * 0.40f, h * 0.85f
        );

        wavePath.cubicTo(
                w * 0.24f, h * 0.75f,
                w * 0.12f, h * 0.76f,
                0, h * 0.88f
        );

        wavePath.close();

        LinearGradient gradient =
                new LinearGradient(
                        0,
                        0,
                        w,
                        h,
                        new int[]{
                                Color.parseColor("#10152F"),
                                Color.parseColor("#24205A"),
                                Color.parseColor("#40318A"),
                                Color.parseColor("#6546B8"),
                                Color.parseColor("#18BFD0")
                        },
                        new float[]{
                                0.0f,
                                0.30f,
                                0.55f,
                                0.80f,
                                1.0f
                        },
                        Shader.TileMode.CLAMP
                );

        wavePaint.setShader(gradient);
        wavePaint.setStyle(Paint.Style.FILL);

        canvas.drawPath(wavePath, wavePaint);

        wavePaint.setShader(null);

        // LUMINOUS WAVE EDGE

        waveEdge.reset();

        waveEdge.moveTo(0, h * 0.87f);

        waveEdge.cubicTo(
                w * 0.40f, h * 0.72f,
                w * 0.82f, h * 0.94f,
                w, h * 0.76f
        );

        edgePaint.setStyle(Paint.Style.STROKE);
        edgePaint.setStrokeCap(Paint.Cap.ROUND);
        edgePaint.setStrokeJoin(Paint.Join.ROUND);
        edgePaint.setStrokeWidth(dp(2));

        // Soft outer glow

        edgePaint.setShader(null);
        edgePaint.setColor(
                Color.parseColor("#7046F0FF")
        );

        edgePaint.setShadowLayer(
                dp(7),
                0,
                0,
                Color.parseColor("#7046F0FF")
        );

        canvas.drawPath(waveEdge, edgePaint);

        // Crisp neon edge

        edgePaint.clearShadowLayer();

        edgePaint.setShader(
                new LinearGradient(
                        0,
                        0,
                        w,
                        h,
                        new int[]{
                                Color.parseColor("#46F0FF"),
                                Color.parseColor("#A18BFF"),
                                Color.parseColor("#53D8FF")
                        },
                        null,
                        Shader.TileMode.CLAMP
                )
        );

        edgePaint.setStrokeWidth(dp(2));

        canvas.drawPath(waveEdge, edgePaint);

        edgePaint.setShader(null);
        edgePaint.clearShadowLayer();

        canvas.restore();
    }
}


// =================================================
// NEON ORBIT — PRESS ACTIVATION
// =================================================

private class NeonOrbitView extends View {

    private final Paint orbitPaint =
            new Paint(Paint.ANTI_ALIAS_FLAG);

    private final RectF bounds = new RectF();

    private float rotation = 0f;

    private boolean running = false;

    private final Runnable animator = new Runnable() {
        @Override
        public void run() {

            if (!running) {
                return;
            }

            rotation = (rotation + 8f) % 360f;

            invalidate();

            postDelayed(this, 16);
        }
    };

    public NeonOrbitView(Context context) {
        super(context);

        setLayerType(
                View.LAYER_TYPE_SOFTWARE,
                null
        );

        setClickable(false);
        setFocusable(false);
    }

    public void startOrbit() {

        stopOrbit();

        rotation = 0f;
        running = true;

        post(animator);
    }

    public void stopOrbit() {

        running = false;

        removeCallbacks(animator);

        invalidate();
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        float w = getWidth();
        float h = getHeight();

        if (w <= 0 || h <= 0) {
            return;
        }

        float inset = dp(3);

        bounds.set(
                inset,
                inset,
                w - inset,
                h - inset
        );

        canvas.save();

        canvas.rotate(
                rotation,
                w / 2f,
                h / 2f
        );

        orbitPaint.setStyle(Paint.Style.STROKE);
        orbitPaint.setStrokeWidth(dp(2) + dp(1) / 2f);
        orbitPaint.setStrokeCap(Paint.Cap.ROUND);
        orbitPaint.setShader(null);

        // Soft cyan glow

        orbitPaint.setColor(
                Color.parseColor("#8046F0FF")
        );

        orbitPaint.setShadowLayer(
                dp(7),
                0,
                0,
                Color.parseColor("#FF46EFFF")
        );

        canvas.drawArc(
                bounds,
                0,
                115,
                false,
                orbitPaint
        );

        orbitPaint.clearShadowLayer();

        // Bright neon segment

        orbitPaint.setShader(
                new SweepGradient(
                        w / 2f,
                        h / 2f,
                        new int[]{
                                Color.TRANSPARENT,
                                Color.parseColor("#6546F0FF"),
                                Color.parseColor("#FF46F0FF"),
                                Color.parseColor("#FFA78BFF"),
                                Color.TRANSPARENT
                        },
                        new float[]{
                                0f,
                                0.25f,
                                0.50f,
                                0.75f,
                                1f
                        }
                )
        );

        canvas.drawArc(
                bounds,
                0,
                115,
                false,
                orbitPaint
        );

        orbitPaint.setShader(null);

        canvas.restore();
    }

    @Override
    protected void onDetachedFromWindow() {
        stopOrbit();

        super.onDetachedFromWindow();
    }
}


// =================================================
// COUNTRY ICON VIEW — ORIGINAL
// =================================================

private class CountryIconView extends View {

    private final Paint p =
            new Paint(Paint.ANTI_ALIAS_FLAG);

    private final String country;

    public CountryIconView(Context context, String country) {
        super(context);
        this.country = country;
    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        float w = getWidth();
        float h = getHeight();

        if (w <= 0 || h <= 0) return;

        float size = Math.min(w, h);

        int c1;
        int c2;

        switch (country) {
            case "CANADA":
                c1 = Color.parseColor("#FF416C");
                c2 = Color.parseColor("#A50045");
                break;

            case "USA":
                c1 = Color.parseColor("#3288FF");
                c2 = Color.parseColor("#1026A8");
                break;

            case "UK":
                c1 = Color.parseColor("#793BFF");
                c2 = Color.parseColor("#241078");
                break;

            case "AUSTRALIA":
                c1 = Color.parseColor("#16B8FF");
                c2 = Color.parseColor("#0739B9");
                break;

            case "OTHER":
                c1 = Color.parseColor("#B33DFF");
                c2 = Color.parseColor("#3620A8");
                break;

            default:
                c1 = Color.parseColor("#526BFF");
                c2 = Color.parseColor("#2512A5");
                break;
        }

        p.setStyle(Paint.Style.FILL);

        p.setShader(
                new LinearGradient(
                        0, 0, w, h,
                        c1, c2,
                        Shader.TileMode.CLAMP
                )
        );

        canvas.drawRoundRect(
                new RectF(0, 0, w, h),
                size * 0.22f,
                size * 0.22f,
                p
        );

        p.setShader(null);

        p.setStyle(Paint.Style.FILL);
        p.setColor(Color.WHITE);
        p.setTextAlign(Paint.Align.CENTER);

        p.setTypeface(
                Typeface.create(
                        "sans-serif",
                        Typeface.BOLD
                )
        );

        p.setTextSize(size * 0.42f);

        String symbol;

        switch (country) {
            case "CANADA":
                symbol = "✦";
                break;

            case "USA":
                symbol = "★";
                break;

            case "UK":
                symbol = "✚";
                break;

            case "AUSTRALIA":
                symbol = "★";
                break;

            case "OTHER":
                symbol = "◎";
                break;

            default:
                symbol = "◎";
                break;
        }

        Paint.FontMetrics fm = p.getFontMetrics();

        float baseline =
                h / 2f - (fm.ascent + fm.descent) / 2f;

        canvas.drawText(
                symbol,
                w / 2f,
                baseline,
                p
        );
    }

    @Override
    protected void onMeasure(
            int widthMeasureSpec,
            int heightMeasureSpec
    ) {
        int d = (int) (
                52 * getResources()
                        .getDisplayMetrics().density
        );

        setMeasuredDimension(d, d);
    }
}
    

// =====================================================
// PREMIUM CHECKING CONFIRMATION DIALOG
// =====================================================

private void showCheckingConfirmation(String center) {

    Dialog dialog = new Dialog(this);

    LinearLayout mainLayout = new LinearLayout(this);
    mainLayout.setOrientation(LinearLayout.VERTICAL);
    mainLayout.setGravity(Gravity.CENTER_HORIZONTAL);
    mainLayout.setPadding(
            dp(22), dp(24), dp(22), dp(20)
    );

    GradientDrawable background = new GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            new int[]{
                    Color.rgb(19, 38, 72),
                    Color.rgb(13, 25, 49),
                    Color.rgb(10, 21, 42)
            }
    );

    background.setCornerRadius(dp(22));
    background.setStroke(
            dp(1),
            Color.rgb(55, 112, 174)
    );

    mainLayout.setBackground(background);

    // PREMIUM ICON

    TextView alertIcon = new TextView(this);
    alertIcon.setText("↻");
    alertIcon.setTextColor(Color.WHITE);
    alertIcon.setTextSize(30);
    alertIcon.setTypeface(null, Typeface.BOLD);
    alertIcon.setGravity(Gravity.CENTER);

    GradientDrawable iconBackground = new GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            new int[]{
                    Color.rgb(35, 117, 225),
                    Color.rgb(37, 166, 225)
            }
    );

    iconBackground.setShape(GradientDrawable.OVAL);
    iconBackground.setStroke(
            dp(2),
            Color.rgb(105, 190, 255)
    );

    alertIcon.setBackground(iconBackground);

    LinearLayout.LayoutParams iconParams =
            new LinearLayout.LayoutParams(
                    dp(62),
                    dp(62)
            );

    iconParams.gravity = Gravity.CENTER;
    iconParams.bottomMargin = dp(17);

    mainLayout.addView(alertIcon, iconParams);

    // TITLE

    TextView title = new TextView(this);
    title.setText("Switch to Manual Check?");
    title.setTextColor(Color.WHITE);
    title.setTextSize(18);
    title.setTypeface(null, Typeface.BOLD);
    title.setGravity(Gravity.CENTER);

    mainLayout.addView(
            title,
            new LinearLayout.LayoutParams(-1, -2)
    );

    // SUBTITLE

    TextView subtitle = new TextView(this);
    subtitle.setText("Automatic monitoring is currently active");
    subtitle.setTextColor(Color.rgb(111, 190, 255));
    subtitle.setTextSize(12);
    subtitle.setGravity(Gravity.CENTER);

    LinearLayout.LayoutParams subtitleParams =
            new LinearLayout.LayoutParams(-1, -2);

    subtitleParams.topMargin = dp(7);
    subtitleParams.bottomMargin = dp(19);

    mainLayout.addView(subtitle, subtitleParams);

    // INFORMATION CARD

    LinearLayout infoCard = new LinearLayout(this);
    infoCard.setOrientation(LinearLayout.VERTICAL);
    infoCard.setPadding(
            dp(15), dp(15), dp(15), dp(15)
    );

    GradientDrawable infoBackground = new GradientDrawable();
    infoBackground.setColor(Color.rgb(23, 44, 75));
    infoBackground.setCornerRadius(dp(14));
    infoBackground.setStroke(
            dp(1),
            Color.rgb(45, 75, 112)
    );

    infoCard.setBackground(infoBackground);

    TextView message = new TextView(this);

    message.setText(
            "To perform a manual availability check, "
            + "automatic monitoring must be paused temporarily."
    );

    message.setTextColor(Color.rgb(225, 235, 250));
    message.setTextSize(13);
    message.setGravity(Gravity.CENTER);
    message.setLineSpacing(dp(5), 1f);

    infoCard.addView(
            message,
            new LinearLayout.LayoutParams(-1, -2)
    );

    TextView resumeInfo = new TextView(this);

    resumeInfo.setText(
            "✓  Monitoring can resume automatically "
            + "after the manual check is completed."
    );

    resumeInfo.setTextColor(Color.rgb(92, 224, 180));
    resumeInfo.setTextSize(11);
    resumeInfo.setGravity(Gravity.CENTER);
    resumeInfo.setLineSpacing(dp(4), 1f);

    LinearLayout.LayoutParams resumeParams =
            new LinearLayout.LayoutParams(-1, -2);

    resumeParams.topMargin = dp(13);

    infoCard.addView(resumeInfo, resumeParams);

    mainLayout.addView(
            infoCard,
            new LinearLayout.LayoutParams(-1, -2)
    );

    // BUTTONS

    LinearLayout buttonsRow = new LinearLayout(this);
    buttonsRow.setOrientation(LinearLayout.HORIZONTAL);
    buttonsRow.setGravity(Gravity.CENTER_VERTICAL);

    LinearLayout.LayoutParams buttonsParams =
            new LinearLayout.LayoutParams(-1, dp(46));

    buttonsParams.topMargin = dp(20);

    // CANCEL BUTTON

    TextView cancelButton = new TextView(this);
    cancelButton.setText("CANCEL");
    cancelButton.setTextColor(
            Color.rgb(210, 224, 243)
    );
    cancelButton.setTextSize(12);
    cancelButton.setTypeface(null, Typeface.BOLD);
    cancelButton.setGravity(Gravity.CENTER);

    GradientDrawable cancelBackground = new GradientDrawable();
    cancelBackground.setColor(Color.rgb(34, 49, 73));
    cancelBackground.setCornerRadius(dp(12));
    cancelBackground.setStroke(
            dp(1),
            Color.rgb(65, 88, 120)
    );

    cancelButton.setBackground(cancelBackground);

    LinearLayout.LayoutParams cancelParams =
            new LinearLayout.LayoutParams(
                    0, -1, 1f
            );

    cancelParams.rightMargin = dp(9);

    buttonsRow.addView(cancelButton, cancelParams);

    // CONTINUE BUTTON

    TextView continueButton = new TextView(this);
    continueButton.setText("CONTINUE");
    continueButton.setTextColor(Color.WHITE);
    continueButton.setTextSize(12);
    continueButton.setTypeface(null, Typeface.BOLD);
    continueButton.setGravity(Gravity.CENTER);

    GradientDrawable continueBackground =
            new GradientDrawable(
                    GradientDrawable.Orientation.LEFT_RIGHT,
                    new int[]{
                            Color.rgb(35, 117, 225),
                            Color.rgb(37, 166, 225)
                    }
            );

    continueBackground.setCornerRadius(dp(12));
    continueButton.setBackground(continueBackground);

    LinearLayout.LayoutParams continueParams =
            new LinearLayout.LayoutParams(
                    0, -1, 1f
            );

    buttonsRow.addView(
            continueButton,
            continueParams
    );

    mainLayout.addView(buttonsRow, buttonsParams);

    // SHOW DIALOG

    dialog.setContentView(mainLayout);
    dialog.setCancelable(true);

    cancelButton.setOnClickListener(v -> dialog.dismiss());

    continueButton.setOnClickListener(v -> {

        dialog.dismiss();

        android.content.SharedPreferences monitorPrefs =
                getSharedPreferences(
                        AppointmentMonitoringService.MONITOR_PREFS,
                        MODE_PRIVATE
                );

        boolean wasMonitoringActive =
                monitorPrefs.getBoolean(
                        AppointmentMonitoringService.KEY_MONITORING_ACTIVE,
                        false
                );

        monitorPrefs.edit()
                .putBoolean(
                        "resume_after_manual_check",
                        wasMonitoringActive
                )
                .putString(
                        "manual_check_resume_center",
                        center
                )
                .apply();

        if (!wasMonitoringActive) {
            launchManualCheckAfterPause(center);
            return;
        }

        android.content.BroadcastReceiver pauseReceiver =
                new android.content.BroadcastReceiver() {

            @Override
            public void onReceive(
                    android.content.Context context,
                    Intent intent
            ) {

                if (intent == null ||
                        !AppointmentMonitoringService.ACTION_MONITORING_PAUSED
                                .equals(intent.getAction())) {
                    return;
                }

                unregisterReceiver(this);

                launchManualCheckAfterPause(center);
            }
        };

        android.content.IntentFilter filter =
                new android.content.IntentFilter(
                        AppointmentMonitoringService.ACTION_MONITORING_PAUSED
                );

        if (Build.VERSION.SDK_INT >= 33) {

            registerReceiver(
                    pauseReceiver,
                    filter,
                    android.content.Context.RECEIVER_NOT_EXPORTED
            );

        } else {

            registerReceiver(
                    pauseReceiver,
                    filter
            );
        }

        Intent pauseIntent =
                new Intent(
                        MainActivity.this,
                        AppointmentMonitoringService.class
                );

        pauseIntent.setAction(
                AppointmentMonitoringService.ACTION_PAUSE_FOR_MANUAL_CHECK
        );

        startService(pauseIntent);
    });

    dialog.show();

    if (dialog.getWindow() != null) {

        dialog.getWindow().setBackgroundDrawableResource(
                android.R.color.transparent
        );

        dialog.getWindow().setLayout(
                (int) (
                        getResources().getDisplayMetrics().widthPixels
                                * 0.88f
                ),
                WindowManager.LayoutParams.WRAP_CONTENT
        );

        WindowManager.LayoutParams windowParams =
                dialog.getWindow().getAttributes();

        windowParams.dimAmount = 0.70f;

        dialog.getWindow().addFlags(
                WindowManager.LayoutParams.FLAG_DIM_BEHIND
        );

        dialog.getWindow().setAttributes(windowParams);
    }

    // PREMIUM FADE + ZOOM ANIMATION

    mainLayout.setAlpha(0f);
    mainLayout.setScaleX(0.90f);
    mainLayout.setScaleY(0.90f);

    mainLayout.animate()
            .alpha(1f)
            .scaleX(1f)
            .scaleY(1f)
            .setDuration(250)
            .start();
}

// =====================================================
// LAUNCH MANUAL CHECK AFTER MONITORING PAUSE
// =====================================================

private void launchManualCheckAfterPause(String center) {

    String country = getSharedPreferences(
            "RV_SETTINGS",
            MODE_PRIVATE
    ).getString("selected_country", "");

    if (country.isEmpty()) {
        country = selectedCountry;
    }

    Intent manualCheckIntent =
            new Intent(
                    MainActivity.this,
                    ManualCheckService.class
            );

    manualCheckIntent.setAction(
            ManualCheckService.ACTION_START
    );

    manualCheckIntent.putExtra("center", center);
    manualCheckIntent.putExtra("country", country);

    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
        startForegroundService(manualCheckIntent);
    } else {
        startService(manualCheckIntent);
    }
}
// =====================================================
// COUNTRY DISPLAY
// =====================================================

private String getCountryDisplay() {

    String value = getSharedPreferences(
        "RV_SETTINGS",
        MODE_PRIVATE
).getString("selected_country", "");

if (value == null || value.trim().isEmpty()) {
    value = selectedCountry;
}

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

    String[] result = countries.get(value.toUpperCase(Locale.ROOT));

    if (result != null) {
        return result[0] + " " + result[1];
    }

    return "🌍 " + value;    
}

// =====================================================
// MY APPLICATIONS — PREMIUM PAGE
// =====================================================

private void showMyApplications() {

    currentPage = "MY_APPLICATIONS";

    LinearLayout pageRoot = new LinearLayout(this);
    pageRoot.setOrientation(LinearLayout.VERTICAL);

    GradientDrawable pageBg = new GradientDrawable(
            GradientDrawable.Orientation.TL_BR,
            new int[]{
                    Color.parseColor("#101D36"),
                    Color.parseColor("#172D50"),
                    Color.parseColor("#101D36")
            }
    );

    pageRoot.setBackground(pageBg);

    // HEADER
    LinearLayout header = new LinearLayout(this);
    header.setOrientation(LinearLayout.HORIZONTAL);
    header.setGravity(Gravity.CENTER_VERTICAL);
    header.setPadding(dp(16), dp(12), dp(16), dp(12));

    TextView backButton = text(
            "‹",
            34,
            Color.WHITE
    );

    backButton.setGravity(Gravity.CENTER);

    header.addView(
            backButton,
            new LinearLayout.LayoutParams(dp(42), dp(42))
    );

    backButton.setOnClickListener(v -> showApplications());

    LinearLayout headerText = new LinearLayout(this);
    headerText.setOrientation(LinearLayout.VERTICAL);

    LinearLayout.LayoutParams headerTextParams =
            new LinearLayout.LayoutParams(0, -2, 1f);

    headerTextParams.setMargins(dp(8), 0, 0, 0);

    header.addView(headerText, headerTextParams);

    TextView pageTitle = text(
            "My Applications",
            20,
            Color.WHITE
    );

    pageTitle.setTypeface(Typeface.DEFAULT_BOLD);
    headerText.addView(pageTitle);

    TextView pageSubtitle = text(
            "Your appointment monitoring tasks",
            11,
            Color.parseColor("#AFC5E8")
    );

    headerText.addView(pageSubtitle);

    pageRoot.addView(header);

    // CONTENT SCROLL
    ScrollView pageScroll = new ScrollView(this);
    pageScroll.setFillViewport(true);
    pageScroll.setVerticalScrollBarEnabled(false);

    LinearLayout pageContent = new LinearLayout(this);
    pageContent.setOrientation(LinearLayout.VERTICAL);
    pageContent.setPadding(
            dp(18),
            dp(12),
            dp(18),
            dp(28)
    );

    pageScroll.addView(
            pageContent,
            new ScrollView.LayoutParams(-1, -2)
    );

    // INTRO CARD
    LinearLayout introCard = new LinearLayout(this);
    introCard.setOrientation(LinearLayout.VERTICAL);
    introCard.setPadding(dp(17), dp(17), dp(17), dp(17));

    GradientDrawable introBg = new GradientDrawable(
            GradientDrawable.Orientation.LEFT_RIGHT,
            new int[]{
                    Color.parseColor("#263D72"),
                    Color.parseColor("#493B91"),
                    Color.parseColor("#315C9A")
            }
    );

    introBg.setCornerRadius(dp(20));
    introBg.setStroke(dp(1), Color.parseColor("#527BB8"));
    introCard.setBackground(introBg);

    TextView introTitle = text(
            "Appointment monitors",
            17,
            Color.WHITE
    );

    introTitle.setTypeface(Typeface.DEFAULT_BOLD);
    introCard.addView(introTitle);

    TextView introDescription = text(
            "Manage your monitoring tasks and follow appointment availability.",
            12,
            Color.parseColor("#DCE8FF")
    );

    introDescription.setLineSpacing(0, 1.15f);

    LinearLayout.LayoutParams introDescriptionParams =
            new LinearLayout.LayoutParams(-1, -2);

    introDescriptionParams.setMargins(0, dp(6), 0, 0);

    introCard.addView(
            introDescription,
            introDescriptionParams
    );

    pageContent.addView(
            introCard,
            new LinearLayout.LayoutParams(-1, -2)
    );
// =====================================================
// MONITORING TASK — SAVED TASK DISPLAY
// =====================================================

android.content.SharedPreferences monitorPrefs =
        getSharedPreferences(
                AppointmentMonitoringService.MONITOR_PREFS,
                MODE_PRIVATE
        );

boolean monitorExists = monitorPrefs.getBoolean(
        AppointmentMonitoringService.KEY_MONITOR_EXISTS,
        false
);

if (monitorExists) {

    String monitorCountry = monitorPrefs.getString(
            AppointmentMonitoringService.KEY_MONITOR_COUNTRY,
            "Unknown"
    );

    boolean isActive = monitorPrefs.getBoolean(
            AppointmentMonitoringService.KEY_MONITORING_ACTIVE,
            false
    );

    LinearLayout taskCard = new LinearLayout(this);
    taskCard.setOrientation(LinearLayout.VERTICAL);
    taskCard.setPadding(dp(18), dp(18), dp(18), dp(18));

    GradientDrawable taskBg = new GradientDrawable();
    taskBg.setColor(Color.parseColor("#192B49"));
    taskBg.setCornerRadius(dp(20));
    taskBg.setStroke(dp(1), Color.parseColor("#34577F"));

    taskCard.setBackground(taskBg);

    TextView taskTitle = text(
            "Appointment Monitor",
            17,
            Color.WHITE
    );

    taskTitle.setTypeface(Typeface.DEFAULT_BOLD);
    taskCard.addView(taskTitle);

    TextView countryText = text(
            "Destination: " + monitorCountry,
            13,
            Color.parseColor("#DCE8FF")
    );

    LinearLayout.LayoutParams countryParams =
            new LinearLayout.LayoutParams(-1, -2);

    countryParams.setMargins(0, dp(12), 0, dp(12));

    taskCard.addView(countryText, countryParams);
// =====================================================
// PREMIUM MONITORING STATUS
// =====================================================

LinearLayout statusRow = new LinearLayout(this);
statusRow.setOrientation(LinearLayout.HORIZONTAL);
statusRow.setGravity(Gravity.CENTER_VERTICAL);

// Pulsing dot container
android.widget.FrameLayout dotContainer =
        new android.widget.FrameLayout(this);

LinearLayout.LayoutParams dotParams =
        new LinearLayout.LayoutParams(
                dp(30),
                dp(30)
        );

dotParams.setMargins(0, 0, dp(9), 0);

// Outer glow
View glowRing = new View(this);

GradientDrawable glowBg = new GradientDrawable();
glowBg.setShape(GradientDrawable.OVAL);
glowBg.setColor(Color.parseColor("#5535E6A0"));

glowRing.setBackground(glowBg);

android.widget.FrameLayout.LayoutParams glowParams =
        new android.widget.FrameLayout.LayoutParams(
                dp(24),
                dp(24),
                Gravity.CENTER
        );

dotContainer.addView(glowRing, glowParams);

// Inner dot
View centerDot = new View(this);

GradientDrawable dotBg = new GradientDrawable();
dotBg.setShape(GradientDrawable.OVAL);
dotBg.setColor(
        Color.parseColor(
                isActive ? "#35F5B5" : "#8993A7"
        )
);

centerDot.setBackground(dotBg);

android.widget.FrameLayout.LayoutParams centerParams =
        new android.widget.FrameLayout.LayoutParams(
                dp(12),
                dp(12),
                Gravity.CENTER
        );

dotContainer.addView(centerDot, centerParams);

statusRow.addView(dotContainer, dotParams);

// ACTIVE text — no border or background
TextView statusText = text(
        isActive ? "ACTIVE" : "STOPPED",
        13,
        isActive
                ? Color.parseColor("#E8FFF7")
                : Color.parseColor("#AAB6C8")
);

statusText.setTypeface(Typeface.DEFAULT_BOLD);

statusRow.addView(statusText);

taskCard.addView(statusRow);

// Pulse animation only when active
if (isActive) {

    android.animation.ValueAnimator pulse =
            android.animation.ValueAnimator.ofFloat(0f, 1f);

    pulse.setDuration(1200);
    pulse.setRepeatCount(
            android.animation.ValueAnimator.INFINITE
    );

    pulse.addUpdateListener(animation -> {

        float value = (float) animation.getAnimatedValue();

        float scale = 0.8f + (value * 0.7f);

        glowRing.setScaleX(scale);
        glowRing.setScaleY(scale);

        glowRing.setAlpha(0.75f * (1f - value));
    });

    pulse.start();
}
    
    
    LinearLayout.LayoutParams taskParams =
            new LinearLayout.LayoutParams(-1, -2);

    taskParams.setMargins(0, dp(16), 0, 0);

    pageContent.addView(taskCard, taskParams);

} else {

    // EMPTY STATE
    LinearLayout emptyCard = new LinearLayout(this);
    emptyCard.setOrientation(LinearLayout.VERTICAL);
    emptyCard.setGravity(Gravity.CENTER);
    emptyCard.setPadding(dp(18), dp(28), dp(18), dp(28));

    GradientDrawable emptyBg = new GradientDrawable();
    emptyBg.setColor(Color.parseColor("#192B49"));
    emptyBg.setCornerRadius(dp(20));
    emptyBg.setStroke(dp(1), Color.parseColor("#34577F"));

    emptyCard.setBackground(emptyBg);

    TextView emptyIcon = text(
            "◷",
            42,
            Color.parseColor("#61D8FF")
    );

    emptyIcon.setGravity(Gravity.CENTER);

    emptyCard.addView(
            emptyIcon,
            new LinearLayout.LayoutParams(-1, dp(55))
    );

    TextView emptyTitle = text(
            "No monitoring tasks yet",
            16,
            Color.WHITE
    );

    emptyTitle.setTypeface(Typeface.DEFAULT_BOLD);
    emptyTitle.setGravity(Gravity.CENTER);

    LinearLayout.LayoutParams emptyTitleParams =
            new LinearLayout.LayoutParams(-1, -2);

    emptyTitleParams.setMargins(0, dp(10), 0, dp(5));

    emptyCard.addView(emptyTitle, emptyTitleParams);

    TextView emptyDescription = text(
            "Create a new appointment monitor to get started.",
            12,
            Color.parseColor("#B7C8E2")
    );

    emptyDescription.setGravity(Gravity.CENTER);

    emptyCard.addView(
            emptyDescription,
            new LinearLayout.LayoutParams(-1, -2)
    );

    // NEW APPLICATION BUTTON
    TextView createButton = text(
            "+  New Application",
            13,
            Color.WHITE
    );

    createButton.setGravity(Gravity.CENTER);
    createButton.setTypeface(Typeface.DEFAULT_BOLD);

    GradientDrawable createButtonBg = new GradientDrawable(
            GradientDrawable.Orientation.LEFT_RIGHT,
            new int[]{
                    Color.parseColor("#168DE0"),
                    Color.parseColor("#6552CE")
            }
    );

    createButtonBg.setCornerRadius(dp(11));
    createButton.setBackground(createButtonBg);

    LinearLayout.LayoutParams createButtonParams =
            new LinearLayout.LayoutParams(
                    dp(190),
                    dp(42)
            );

    createButtonParams.setMargins(0, dp(18), 0, 0);

    emptyCard.addView(createButton, createButtonParams);

    createButton.setOnClickListener(
            v -> showNewApplication()
    );

    LinearLayout.LayoutParams emptyCardParams =
            new LinearLayout.LayoutParams(-1, -2);

    emptyCardParams.setMargins(0, dp(16), 0, 0);

    pageContent.addView(emptyCard, emptyCardParams);
}
    
    pageRoot.addView(
            pageScroll,
            new LinearLayout.LayoutParams(-1, 0, 1f)
    );

    setContentView(pageRoot);
}
  // =====================================================
// DESTROY — UNREGISTER MONITORING RECEIVER
// =====================================================

@Override
protected void onDestroy() {

    if (monitoringStateReceiver != null) {

        try {
            unregisterReceiver(monitoringStateReceiver);

        } catch (IllegalArgumentException e) {
            android.util.Log.w(
                    "BLS_MONITOR",
                    "Monitoring receiver was not registered",
                    e
            );
        }

        monitoringStateReceiver = null;
    }

    super.onDestroy();
} 
    
         // =========================================================
    // ACCOUNT CARD - PREMIUM COMPACT
    // =========================================================

    private LinearLayout accountCard() {

        LinearLayout card =
                glassCard();

                com.google.firebase.auth.FirebaseUser currentUser =
        com.google.firebase.auth.FirebaseAuth
                .getInstance()
                .getCurrentUser();

boolean signedIn =
        currentUser != null
                && currentUser.isEmailVerified();

String email =
        signedIn
                ? currentUser.getEmail()
                : null;
String savedName =
        getSharedPreferences(
                "account",
                MODE_PRIVATE
        ).getString("name", null);
        // ---------- HEADER ----------

        LinearLayout header =
                new LinearLayout(this);

        header.setOrientation(
                LinearLayout.HORIZONTAL
        );

        header.setGravity(
                Gravity.CENTER_VERTICAL
        );

                android.widget.FrameLayout avatarBox =
                new android.widget.FrameLayout(this);

        TextView avatar = text(
                signedIn
                        ? (savedName != null ? savedName : email)
                                .substring(0, 1)
                                .toUpperCase()
                        : "G",
                18,
                Color.WHITE
        );

        avatar.setTypeface(Typeface.DEFAULT_BOLD);
        avatar.setGravity(Gravity.CENTER);

        GradientDrawable avatarBg = new GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                new int[]{
                        Color.parseColor("#2F7CF6"),
                        Color.parseColor("#7C3AED")
                }
        );

        avatarBg.setShape(GradientDrawable.OVAL);
        avatar.setBackground(avatarBg);

        avatarBox.addView(
                avatar,
                new android.widget.FrameLayout.LayoutParams(-1, -1)
        );

        String photoUri = getSharedPreferences("account", MODE_PRIVATE)
                .getString("photo", null);

        if (signedIn && photoUri != null) {

            android.widget.ImageView photo =
                    new android.widget.ImageView(this);

            photo.setScaleType(
                    android.widget.ImageView.ScaleType.CENTER_CROP
            );

                        GradientDrawable photoBg = new GradientDrawable();
            photoBg.setShape(GradientDrawable.OVAL);
            photo.setBackground(photoBg);
            photo.setClipToOutline(true);

            try {
                photo.setImageURI(android.net.Uri.parse(photoUri));
                avatarBox.addView(
                        photo,
                        new android.widget.FrameLayout.LayoutParams(-1, -1)
                );

                View ring = new View(this);
                GradientDrawable ringBg = new GradientDrawable();
                ringBg.setShape(GradientDrawable.OVAL);
                ringBg.setColor(Color.TRANSPARENT);
                ringBg.setStroke(dp(2), Color.parseColor("#1877F2"));
                ring.setBackground(ringBg);

                avatarBox.addView(
                        ring,
                        new android.widget.FrameLayout.LayoutParams(-1, -1)
                );
            } catch (Exception ignored) {
            }
        }
       if (signedIn) {
    android.widget.ImageView cameraBadge = new android.widget.ImageView(this);
    cameraBadge.setImageResource(android.R.drawable.ic_menu_camera);
    cameraBadge.setColorFilter(Color.WHITE);
    cameraBadge.setPadding(dp(3), dp(3), dp(3), dp(3));
    GradientDrawable badgeBg = new GradientDrawable(
        GradientDrawable.Orientation.TL_BR,
        new int[]{ Color.parseColor("#2F7CF6"), Color.parseColor("#7C3AED") }
    );
    badgeBg.setShape(GradientDrawable.OVAL);
    badgeBg.setStroke(dp(2), Color.WHITE);
    cameraBadge.setBackground(badgeBg);
    android.widget.FrameLayout.LayoutParams badgeParams =
        new android.widget.FrameLayout.LayoutParams(dp(18), dp(18));
    badgeParams.gravity = Gravity.BOTTOM | Gravity.END;
    avatarBox.addView(cameraBadge, badgeParams);
} 
        avatarBox.setOnClickListener(v -> {

            if (!signedIn) {
    showAuth(false);
    return;
}

Runnable pickPhoto = () -> {
    android.content.Intent intent = new android.content.Intent(
        android.content.Intent.ACTION_OPEN_DOCUMENT
    );
    intent.addCategory(android.content.Intent.CATEGORY_OPENABLE);
    intent.setType("image/*");
    intent.addFlags(
        android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION
        | android.content.Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION
    );
    startActivityForResult(intent, 7001);
};

if (photoUri == null) {
    pickPhoto.run();
    return;
}

android.app.Dialog sheet = new android.app.Dialog(this);
sheet.requestWindowFeature(android.view.Window.FEATURE_NO_TITLE);

LinearLayout sheetBox = new LinearLayout(this);
sheetBox.setOrientation(LinearLayout.VERTICAL);
sheetBox.setPadding(dp(20), dp(12), dp(20), dp(20));
GradientDrawable sheetBg = new GradientDrawable();
sheetBg.setColor(Color.WHITE);
sheetBg.setCornerRadii(new float[]{dp(28), dp(28), dp(28), dp(28), 0, 0, 0, 0});
sheetBox.setBackground(sheetBg);

View handle = new View(this);
GradientDrawable handleBg = new GradientDrawable();
handleBg.setColor(Color.parseColor("#D9DEE8"));
handleBg.setCornerRadius(dp(3));
handle.setBackground(handleBg);
LinearLayout.LayoutParams handleParams = new LinearLayout.LayoutParams(dp(44), dp(5));
handleParams.gravity = Gravity.CENTER_HORIZONTAL;
handleParams.bottomMargin = dp(16);
sheetBox.addView(handle, handleParams);

TextView sheetTitle = text("Profile photo", 20, Color.parseColor("#0B1B33"));
sheetTitle.setTypeface(Typeface.DEFAULT_BOLD);
sheetBox.addView(sheetTitle);

TextView sheetSub = text("Choose what you want to do with your photo.", 13, Color.parseColor("#6B7A90"));
sheetSub.setPadding(0, dp(4), 0, dp(16));
sheetBox.addView(sheetSub);

LinearLayout changeRow = new LinearLayout(this);
changeRow.setOrientation(LinearLayout.HORIZONTAL);
changeRow.setGravity(Gravity.CENTER_VERTICAL);
changeRow.setPadding(dp(14), dp(14), dp(14), dp(14));
GradientDrawable changeBg = new GradientDrawable(
    GradientDrawable.Orientation.TL_BR,
    new int[]{ Color.parseColor("#2F7CF6"), Color.parseColor("#7C3AED") }
);
changeBg.setCornerRadius(dp(18));
changeRow.setBackground(changeBg);

android.widget.ImageView changeIcon = new android.widget.ImageView(this);
changeIcon.setImageResource(android.R.drawable.ic_menu_camera);
changeIcon.setColorFilter(Color.WHITE);
changeRow.addView(changeIcon, new LinearLayout.LayoutParams(dp(24), dp(24)));

TextView changeLabel = text("Change photo", 16, Color.WHITE);
changeLabel.setTypeface(Typeface.DEFAULT_BOLD);
changeLabel.setPadding(dp(12), 0, 0, 0);
changeRow.addView(changeLabel);

changeRow.setOnClickListener(v2 -> {
    sheet.dismiss();
    pickPhoto.run();
});
sheetBox.addView(changeRow, new LinearLayout.LayoutParams(-1, -2));

LinearLayout removeRow = new LinearLayout(this);
removeRow.setOrientation(LinearLayout.HORIZONTAL);
removeRow.setGravity(Gravity.CENTER_VERTICAL);
removeRow.setPadding(dp(14), dp(14), dp(14), dp(14));
GradientDrawable removeBg = new GradientDrawable();
removeBg.setColor(Color.parseColor("#FEF2F2"));
removeBg.setCornerRadius(dp(18));
removeRow.setBackground(removeBg);

android.widget.ImageView removeIcon = new android.widget.ImageView(this);
removeIcon.setImageResource(android.R.drawable.ic_menu_delete);
removeIcon.setColorFilter(Color.parseColor("#DC2626"));
removeRow.addView(removeIcon, new LinearLayout.LayoutParams(dp(24), dp(24)));

TextView removeLabel = text("Remove photo", 16, Color.parseColor("#DC2626"));
removeLabel.setTypeface(Typeface.DEFAULT_BOLD);
removeLabel.setPadding(dp(12), 0, 0, 0);
removeRow.addView(removeLabel);

removeRow.setOnClickListener(v2 -> {
    sheet.dismiss();
    getSharedPreferences("account", MODE_PRIVATE)
        .edit()
        .remove("photo")
        .apply();
    refreshProfileNavPhoto();
    showSettings();
});

LinearLayout.LayoutParams removeParams = new LinearLayout.LayoutParams(-1, -2);
removeParams.topMargin = dp(10);
sheetBox.addView(removeRow, removeParams);

TextView cancel = text("Cancel", 15, Color.parseColor("#0B1B33"));
cancel.setTypeface(Typeface.DEFAULT_BOLD);
cancel.setGravity(Gravity.CENTER);
cancel.setPadding(dp(14), dp(14), dp(14), dp(14));
GradientDrawable cancelBg = new GradientDrawable();
cancelBg.setColor(Color.parseColor("#EEF2F7"));
cancelBg.setCornerRadius(dp(18));
cancel.setBackground(cancelBg);
cancel.setOnClickListener(v2 -> sheet.dismiss());

LinearLayout.LayoutParams cancelParams = new LinearLayout.LayoutParams(-1, -2);
cancelParams.topMargin = dp(10);
sheetBox.addView(cancel, cancelParams);

if (sheet.getWindow() != null) {
    sheet.getWindow().setBackgroundDrawable(new android.graphics.drawable.ColorDrawable(Color.TRANSPARENT));
    sheet.getWindow().setGravity(Gravity.BOTTOM);
}
sheet.setContentView(sheetBox);
if (sheet.getWindow() != null) {
    sheet.getWindow().setLayout(-1, -2);
}
sheet.show();
        });

        header.addView(
                avatarBox,
                new LinearLayout.LayoutParams(dp(48), dp(48))
        );

        LinearLayout texts =
                new LinearLayout(this);

        texts.setOrientation(
                LinearLayout.VERTICAL
        );

        LinearLayout.LayoutParams textsParams =
                new LinearLayout.LayoutParams(
                        0,
                        -2,
                        1
                );

        textsParams.setMargins(
                dp(12), 0, dp(8), 0
        );

        TextView name =
                text(
                        signedIn
                                ? (savedName != null
                                        ? savedName
                                        : email)
                                : "Guest user",
                        16,
                        Color.parseColor("#172D50")
                );

        name.setTypeface(
                Typeface.DEFAULT_BOLD
        );

        name.setSingleLine(true);

        name.setEllipsize(
                android.text.TextUtils
                        .TruncateAt.END
        );

        texts.addView(name);

        texts.addView(
                text(
                        signedIn
                                ? email
                                : "Sign in to sync your bookings",
                        12,
                        Color.parseColor("#8291A8")
                ),
                margin(0, 3, 0, 0)
        );

        header.addView(
                texts,
                textsParams
        );

       TextView plan = text(
    signedIn ? "Sign out" : "FREE",
    signedIn ? 12 : 10,
    Color.parseColor(signedIn ? "#DC2626" : "#64748B")
);
plan.setTypeface(Typeface.DEFAULT_BOLD);
plan.setPadding(dp(12), dp(6), dp(12), dp(6));
GradientDrawable planBg = new GradientDrawable();
planBg.setColor(Color.parseColor(signedIn ? "#FEF2F2" : "#EEF2F7"));
planBg.setCornerRadius(dp(30));
plan.setBackground(planBg);
if (signedIn) {
    plan.setOnClickListener(v -> {
        getSharedPreferences("account", MODE_PRIVATE).edit()
            .remove("email")
            .remove("name")
            .remove("photo")
            .apply();
        com.google.firebase.auth.FirebaseAuth.getInstance().signOut();
        refreshProfileNavPhoto();
        showSettings();
    });
}
header.addView(plan);
card.addView(header, margin(0, 0, 0, signedIn ? 12 : 16));

if (signedIn) {
    View divider = new View(this);
    divider.setBackgroundColor(Color.parseColor("#EEF2F7"));
    card.addView(divider, new LinearLayout.LayoutParams(-1, dp(1)));

    LinearLayout changeRow = new LinearLayout(this);
    changeRow.setOrientation(LinearLayout.HORIZONTAL);
    changeRow.setGravity(Gravity.CENTER_VERTICAL);
    changeRow.setPadding(0, dp(10), 0, dp(10));

    android.widget.FrameLayout changeIconBox = new android.widget.FrameLayout(this);
    GradientDrawable changeIconBg = new GradientDrawable(
        GradientDrawable.Orientation.TL_BR,
        new int[]{ Color.parseColor("#2F7CF6"), Color.parseColor("#7C3AED") }
    );
    changeIconBg.setCornerRadius(dp(10));
    changeIconBox.setBackground(changeIconBg);
    android.widget.ImageView changeIcon = new android.widget.ImageView(this);
    changeIcon.setImageResource(android.R.drawable.ic_menu_camera);
    changeIcon.setColorFilter(Color.WHITE);
    changeIconBox.addView(changeIcon, new android.widget.FrameLayout.LayoutParams(dp(18), dp(18), Gravity.CENTER));
    changeRow.addView(changeIconBox, new LinearLayout.LayoutParams(dp(32), dp(32)));

    TextView changeLabel = text("Change photo", 14, Color.parseColor("#0B1B33"));
    changeLabel.setTypeface(Typeface.DEFAULT_BOLD);
    changeLabel.setPadding(dp(12), 0, 0, 0);
    changeRow.addView(changeLabel, new LinearLayout.LayoutParams(0, -2, 1));
    changeRow.addView(text("›", 18, Color.parseColor("#94A3B8")));

    changeRow.setOnClickListener(v -> {
        android.content.Intent intent = new android.content.Intent(
            android.content.Intent.ACTION_OPEN_DOCUMENT
        );
        intent.addCategory(android.content.Intent.CATEGORY_OPENABLE);
        intent.setType("image/*");
        intent.addFlags(
            android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION
            | android.content.Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION
        );
        startActivityForResult(intent, 7001);
    });
    card.addView(changeRow);

    if (photoUri != null) {
        View divider2 = new View(this);
        divider2.setBackgroundColor(Color.parseColor("#EEF2F7"));
        card.addView(divider2, new LinearLayout.LayoutParams(-1, dp(1)));

        LinearLayout removeRow = new LinearLayout(this);
        removeRow.setOrientation(LinearLayout.HORIZONTAL);
        removeRow.setGravity(Gravity.CENTER_VERTICAL);
        removeRow.setPadding(0, dp(10), 0, dp(2));

        android.widget.FrameLayout removeIconBox = new android.widget.FrameLayout(this);
        GradientDrawable removeIconBg = new GradientDrawable();
        removeIconBg.setColor(Color.parseColor("#FEF2F2"));
        removeIconBg.setCornerRadius(dp(10));
        removeIconBox.setBackground(removeIconBg);
        android.widget.ImageView removeIcon = new android.widget.ImageView(this);
        removeIcon.setImageResource(android.R.drawable.ic_menu_delete);
        removeIcon.setColorFilter(Color.parseColor("#DC2626"));
        removeIconBox.addView(removeIcon, new android.widget.FrameLayout.LayoutParams(dp(18), dp(18), Gravity.CENTER));
        removeRow.addView(removeIconBox, new LinearLayout.LayoutParams(dp(32), dp(32)));

        TextView removeLabel = text("Remove photo", 14, Color.parseColor("#0B1B33"));
        removeLabel.setTypeface(Typeface.DEFAULT_BOLD);
        removeLabel.setPadding(dp(12), 0, 0, 0);
        removeRow.addView(removeLabel, new LinearLayout.LayoutParams(0, -2, 1));
        removeRow.addView(text("›", 18, Color.parseColor("#94A3B8")));

        removeRow.setOnClickListener(v -> {
            getSharedPreferences("account", MODE_PRIVATE)
                .edit()
                .remove("photo")
                .apply();
            refreshProfileNavPhoto();
            showSettings();
        });
        card.addView(removeRow);
    }
    return card;
} 

        // ---------- EMAIL BUTTON ----------

        TextView emailButton =
                text(
                        "✉   Continue with Email",
                        15,
                        Color.WHITE
                );

        emailButton.setTypeface(
                Typeface.DEFAULT_BOLD
        );

        emailButton.setGravity(Gravity.CENTER);

        emailButton.setPadding(
                dp(14), dp(13),
                dp(14), dp(13)
        );

        GradientDrawable emailBg =
                new GradientDrawable(
                        GradientDrawable.Orientation.LEFT_RIGHT,
                        new int[]{
                                Color.parseColor("#102A5C"),
                                Color.parseColor("#2563EB")
                        }
                );

        emailBg.setCornerRadius(dp(16));

        emailButton.setBackground(emailBg);

        emailButton.setElevation(dp(4));

        emailButton.setOnClickListener(v ->
                showAuth(false)
        );

        card.addView(emailButton);

        // ---------- CREATE ACCOUNT ----------

        LinearLayout createRow =
                new LinearLayout(this);

        createRow.setOrientation(
                LinearLayout.HORIZONTAL
        );

        createRow.setGravity(Gravity.CENTER);

        createRow.addView(
                text(
                        "New here?  ",
                        13,
                        Color.parseColor("#64748B")
                )
        );

        TextView create =
                text(
                        "Create account",
                        13,
                        Color.parseColor("#2563EB")
                );

        create.setTypeface(
                Typeface.DEFAULT_BOLD
        );

        createRow.addView(create);

        createRow.setOnClickListener(v ->
                showAuth(true)
        );

        card.addView(
                createRow,
                margin(0, 12, 0, 14)
        );

        // ---------- DIVIDER ----------

        LinearLayout divider =
                new LinearLayout(this);

        divider.setOrientation(
                LinearLayout.HORIZONTAL
        );

        divider.setGravity(
                Gravity.CENTER_VERTICAL
        );

        View lineLeft = new View(this);

        lineLeft.setBackgroundColor(
                Color.parseColor("#E2E8F0")
        );

        divider.addView(
                lineLeft,
                new LinearLayout.LayoutParams(
                        0, dp(1), 1
                )
        );

        TextView orText =
                text(
                        "  or continue with  ",
                        11,
                        Color.parseColor("#94A3B8")
                );

        divider.addView(orText);

        View lineRight = new View(this);

        lineRight.setBackgroundColor(
                Color.parseColor("#E2E8F0")
        );

        divider.addView(
                lineRight,
                new LinearLayout.LayoutParams(
                        0, dp(1), 1
                )
        );

        card.addView(
                divider,
                margin(0, 0, 0, 12)
        );

        // ---------- SOCIAL PILLS ----------
LinearLayout social = new LinearLayout(this);
social.setOrientation(LinearLayout.HORIZONTAL);
String[][] methods = {
        {"G", "Google"},
        {"f", "Facebook"},
        {"✆", "WhatsApp"}
};
for (int i = 0; i < methods.length; i++) {
    LinearLayout pill = new LinearLayout(this);
    pill.setOrientation(LinearLayout.HORIZONTAL);
    pill.setGravity(Gravity.CENTER);
    pill.setPadding(dp(6), dp(9), dp(6), dp(9));
    GradientDrawable pillBg = new GradientDrawable();
    pillBg.setColor(Color.WHITE);
    pillBg.setCornerRadius(dp(30));
    pillBg.setStroke(dp(1), Color.parseColor("#E2E8F0"));
    pill.setBackground(pillBg);
    pill.addView(brandBadge(i));
    TextView label = text(" " + methods[i][1], 12, Color.parseColor("#253858"));
    label.setTypeface(Typeface.DEFAULT_BOLD);
    pill.addView(label);
    final String method = methods[i][1];
    pill.setOnClickListener(v -> {
        if (method.equals("Google")) startGoogleSignIn();
        else android.widget.Toast.makeText(this, method,
                android.widget.Toast.LENGTH_SHORT).show();
    });
    LinearLayout.LayoutParams pillParams =
            new LinearLayout.LayoutParams(0, -2, 1);
    if (i > 0) {
        pillParams.setMargins(dp(8), 0, 0, 0);
    }
    social.addView(pill, pillParams);
}
card.addView(social, margin(0, 0, 0, 12));

        // ---------- TRUST LINE ----------

        TextView trust =
                text(
                        "🛡  Secure sign-in  •  No password stored on device",
                        11,
                        Color.parseColor("#64748B")
                );

        trust.setGravity(Gravity.CENTER);

        trust.setPadding(
                dp(10), dp(8),
                dp(10), dp(8)
        );

        GradientDrawable trustBg =
                new GradientDrawable();

        trustBg.setColor(
                Color.parseColor("#EEF4FF")
        );

        trustBg.setCornerRadius(dp(12));

        trust.setBackground(trustBg);

        card.addView(trust);

        return card;
    }
   private void startGoogleSignIn() {
    int id = getResources().getIdentifier(
            "default_web_client_id", "string", getPackageName());
    if (id == 0) {
        android.widget.Toast.makeText(this,
                "google-services.json outdated",
                android.widget.Toast.LENGTH_LONG).show();
        return;
    }
    com.google.android.gms.auth.api.signin.GoogleSignInOptions gso =
            new com.google.android.gms.auth.api.signin.GoogleSignInOptions.Builder(
                    com.google.android.gms.auth.api.signin.GoogleSignInOptions.DEFAULT_SIGN_IN)
                    .requestIdToken(getString(id))
                    .requestEmail()
                    .build();
    com.google.android.gms.auth.api.signin.GoogleSignInClient client =
            com.google.android.gms.auth.api.signin.GoogleSignIn.getClient(this, gso);
    client.signOut().addOnCompleteListener(t ->
            startActivityForResult(client.getSignInIntent(), 7002));
}

private void handleGoogleResult(android.content.Intent data) {
    try {
        com.google.android.gms.auth.api.signin.GoogleSignInAccount account =
                com.google.android.gms.auth.api.signin.GoogleSignIn
                        .getSignedInAccountFromIntent(data)
                        .getResult(com.google.android.gms.common.api.ApiException.class);
        com.google.firebase.auth.AuthCredential credential =
                com.google.firebase.auth.GoogleAuthProvider
                        .getCredential(account.getIdToken(), null);
        com.google.firebase.auth.FirebaseAuth.getInstance()
                .signInWithCredential(credential)
                .addOnSuccessListener(result -> {
                    com.google.firebase.auth.FirebaseUser user = result.getUser();
                    if (user == null) return;
                    android.content.SharedPreferences.Editor editor =
                            getSharedPreferences("account", MODE_PRIVATE).edit()
                                    .putString("name", user.getDisplayName())
                                    .putString("email", user.getEmail());
                    if (user.getPhotoUrl() != null)
                        editor.putString("photo", user.getPhotoUrl().toString());
                    editor.apply();
                    android.widget.Toast.makeText(this,
                            "Welcome " + user.getDisplayName(),
                            android.widget.Toast.LENGTH_LONG).show();
                    showSettings();
                })
                .addOnFailureListener(e ->
                        android.widget.Toast.makeText(this, e.getMessage(),
                                android.widget.Toast.LENGTH_LONG).show());
    } catch (com.google.android.gms.common.api.ApiException e) {
    if (e.getStatusCode() != 12501) {
        android.widget.Toast.makeText(this, e.getMessage(), android.widget.Toast.LENGTH_LONG).show();
    }
} catch (Exception e) {
    android.widget.Toast.makeText(this, e.getMessage(), android.widget.Toast.LENGTH_LONG).show();
}
} 
       @Override
    protected void onActivityResult(
            int requestCode,
            int resultCode,
            android.content.Intent data
    ) {
        super.onActivityResult(requestCode, resultCode, data);
    if (requestCode == 7002) {
    handleGoogleResult(data);
    return;
}
        if (requestCode == 7001
                && resultCode == RESULT_OK
                && data != null
                && data.getData() != null) {

            android.net.Uri uri = data.getData();

            try {
                getContentResolver().takePersistableUriPermission(
                        uri,
                        android.content.Intent.FLAG_GRANT_READ_URI_PERMISSION
                );
            } catch (Exception ignored) {
            }

            getSharedPreferences("account", MODE_PRIVATE)
                    .edit()
                    .putString("photo", uri.toString())
                    .apply();
refreshProfileNavPhoto();
showSettings();
        }
    }

    private TextView brandBadge(int type) {

        String[] letters = {"G", "f", "✆"};

        int[] colors = {
                Color.parseColor("#4285F4"),
                Color.WHITE,
                Color.WHITE
        };

        TextView badge =
                text(
                        letters[type],
                        type == 0 ? 15 : 13,
                        colors[type]
                );

        badge.setTypeface(
                Typeface.DEFAULT_BOLD
        );

        badge.setGravity(Gravity.CENTER);

        if (type > 0) {

            GradientDrawable bg =
                    new GradientDrawable();

            bg.setShape(
                    GradientDrawable.OVAL
            );

            bg.setColor(
                    type == 1
                            ? Color.parseColor("#1877F2")
                            : Color.parseColor("#25D366")
            );

            badge.setBackground(bg);
        }

        badge.setLayoutParams(
                new LinearLayout.LayoutParams(
                        dp(20),
                        dp(20)
                )
        );

        return badge;
    }               
    
      // =========================================================
// PROFILE SECTION
// =========================================================

private LinearLayout profileSection(
        String title,
        String[][] rows
) {

    LinearLayout card = glassCard();

    TextView titleView = text(
            title,
            16,
            Color.parseColor("#253858")
    );

    titleView.setTypeface(Typeface.DEFAULT_BOLD);

    card.addView(
            titleView,
            margin(0, 0, 0, 10)
    );

    for (String[] row : rows) {

        LinearLayout item = premiumRow(
                Integer.parseInt(row[0]),
                row[1],
                row[2],
                row[3]
        );

        item.setOnClickListener(v -> {

            if (row[1].equals("Full name")) {

                android.widget.EditText input =
                        new android.widget.EditText(this);

                input.setHint("As in your passport");

                input.setText(
                        getSharedPreferences("account", MODE_PRIVATE)
                                .getString("name", "")
                );

                input.setSelection(input.getText().length());

                new android.app.AlertDialog.Builder(this)
                        .setTitle("Full name")
                        .setView(input)
                        .setPositiveButton("Save", (d, w) -> {

                            getSharedPreferences("account", MODE_PRIVATE)
                                    .edit()
                                    .putString(
                                            "name",
                                            input.getText().toString().trim()
                                    )
                                    .apply();

                            showSettings();

                        })
                        .setNegativeButton("Cancel", null)
                        .show();

            } else {

                android.widget.Toast.makeText(
                        this,
                        row[1],
                        android.widget.Toast.LENGTH_SHORT
                ).show();

            }

        });

        card.addView(item);
    }

    return card;
}
    
        // =========================================================
    // EMAIL SIGN IN / CREATE ACCOUNT
    // =========================================================

    private void showEmailSignIn() {

        showAuth(false);
    }

    
private void showAuth(boolean create) {

    currentPage = "SIGN_IN";

    LinearLayout page =
            premiumPage(
                    "●  ACCOUNT",
                    create
                            ? "Create account"
                            : "Welcome back",
                    create
                            ? "Create your account to sync bookings and alerts."
                            : "Sign in to sync your bookings and alerts."
            );

    LinearLayout card = glassCard();

    android.widget.EditText name = null;

    if (create) {

        name = authField(
                "Full name",
                android.text.InputType.TYPE_CLASS_TEXT
                        | android.text.InputType.TYPE_TEXT_VARIATION_PERSON_NAME
        );

        card.addView(
                name,
                margin(0, 0, 0, 12)
        );
    }

    android.widget.EditText email =
            authField(
                    "Email address",
                    android.text.InputType.TYPE_CLASS_TEXT
                            | android.text.InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS
            );

    card.addView(
            email,
            margin(0, 0, 0, 12)
    );

    android.widget.EditText password =
            authField(
                    "Password",
                    android.text.InputType.TYPE_CLASS_TEXT
                            | android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD
            );

    card.addView(
            passwordRow(password),
            margin(0, 0, 0, create ? 10 : 12)
    );

    if (create) {

        card.addView(
                passwordRules(password),
                margin(0, 0, 0, 12)
        );
    }

    android.widget.EditText confirm = null;

    if (create) {

        confirm = authField(
                "Confirm password",
                android.text.InputType.TYPE_CLASS_TEXT
                        | android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD
        );

        card.addView(
                passwordRow(confirm),
                margin(0, 0, 0, 12)
        );
    }

    final android.widget.EditText nameField = name;
    final android.widget.EditText confirmField = confirm;

    TextView action =
            text(
                    create
                            ? "Create account"
                            : "Sign in",
                    15,
                    Color.WHITE
            );

    action.setTypeface(Typeface.DEFAULT_BOLD);
    action.setGravity(Gravity.CENTER);

    action.setPadding(
            dp(16), dp(14), dp(16), dp(14)
    );

    GradientDrawable actionBg =
            new GradientDrawable(
                    GradientDrawable.Orientation.LEFT_RIGHT,
                    new int[]{
                            Color.parseColor("#102A5C"),
                            Color.parseColor("#2563EB")
                    }
            );

    actionBg.setCornerRadius(dp(16));
    action.setBackground(actionBg);

    action.setOnClickListener(v -> {

        String emailValue =
                email.getText()
                        .toString()
                        .trim();

        if (create
                && nameField.getText()
                        .toString()
                        .trim()
                        .length() < 3) {

            nameField.setError(
                    "Enter your full name"
            );

            return;
        }

        if (!android.util.Patterns.EMAIL_ADDRESS
                .matcher(emailValue)
                .matches()) {

            email.setError(
                    "Enter a valid email"
            );

            return;
        }

        String passValue =
                password.getText().toString();

        if (create
                && !(passValue.length() >= 8
                        && passValue.matches(".*[A-Z].*")
                        && passValue.matches(".*[a-z].*")
                        && passValue.matches(".*[0-9].*")
                        && passValue.matches(".*[^A-Za-z0-9].*"))) {

            password.setError(
                    "Password does not meet all rules"
            );

            return;
        }

        if (!create
                && password.getText().length() < 8) {

            password.setError(
                    "Minimum 8 characters"
            );

            return;
        }

        if (create
                && !passValue.equals(
                        confirmField.getText().toString()
                )) {

            confirmField.setError(
                    "Passwords do not match"
            );

            return;
        }

        action.setEnabled(false);
        action.setText("Please wait...");

        com.google.firebase.auth.FirebaseAuth auth =
                com.google.firebase.auth.FirebaseAuth.getInstance();

        com.google.android.gms.tasks.Task<com.google.firebase.auth.AuthResult> task =
                create
                        ? auth.createUserWithEmailAndPassword(
                                emailValue,
                                passValue
                        )
                        : auth.signInWithEmailAndPassword(
                                emailValue,
                                passValue
                        );

        task.addOnSuccessListener(result -> {

            com.google.firebase.auth.FirebaseUser user =
                    result.getUser();

            if (user == null) {

                auth.signOut();

                Toast.makeText(
                        this,
                        "Unable to access your account",
                        Toast.LENGTH_LONG
                ).show();

                showAuth(create);
                return;
            }

            // =====================================
            // CREATE ACCOUNT
            // =====================================

            if (create) {

                String displayName =
                        nameField.getText()
                                .toString()
                                .trim();

                com.google.firebase.auth.UserProfileChangeRequest profile =
                        new com.google.firebase.auth.UserProfileChangeRequest.Builder()
                                .setDisplayName(displayName)
                                .build();

                user.updateProfile(profile)
                        .addOnCompleteListener(profileTask -> {

                            user.sendEmailVerification()
                                    .addOnCompleteListener(verificationTask -> {

                                        auth.signOut();

                                        if (verificationTask.isSuccessful()) {

                                            getSharedPreferences(
                                                    "account",
                                                    MODE_PRIVATE
                                            ).edit()
                                                    .remove("email")
                                                    .remove("name")
                                                    .apply();

                                            Toast.makeText(
                                                    this,
                                                    "Verification email sent. Please check your inbox and verify your email before signing in.",
                                                    Toast.LENGTH_LONG
                                            ).show();

                                            showAuth(false);

                                        } else {

                                            String error =
                                                    verificationTask.getException() != null
                                                            ? verificationTask.getException().getMessage()
                                                            : "Could not send verification email";

                                            Toast.makeText(
                                                    this,
                                                    error,
                                                    Toast.LENGTH_LONG
                                            ).show();

                                            showAuth(false);
                                        }
                                    });
                        });

                return;
            }

            // =====================================
            // SIGN IN - RELOAD USER
            // =====================================

            user.reload()
                    .addOnCompleteListener(reloadTask -> {

                        if (!reloadTask.isSuccessful()) {

                            auth.signOut();

                            Toast.makeText(
                                    this,
                                    "Could not verify account status. Please try again.",
                                    Toast.LENGTH_LONG
                            ).show();

                            showAuth(false);
                            return;
                        }

                        // =================================
                        // EMAIL VERIFIED
                        // =================================

                        if (user.isEmailVerified()) {

                            String displayName =
                                    user.getDisplayName();

                            android.content.SharedPreferences.Editor editor =
                                    getSharedPreferences(
                                            "account",
                                            MODE_PRIVATE
                                    ).edit()
                                            .putString("email", emailValue);

                            if (displayName != null
                                    && !displayName.isEmpty()) {

                                editor.putString(
                                        "name",
                                        displayName
                                );
                            }

                            editor.apply();

                            showSettings();
                            return;
                        }

                        // =================================
                        // EMAIL NOT VERIFIED
                        // RESEND VERIFICATION
                        // =================================

                        user.sendEmailVerification()
                                .addOnCompleteListener(verificationTask -> {

                                    auth.signOut();

                                    if (verificationTask.isSuccessful()) {

                                        Toast.makeText(
                                                this,
                                                "Your email is not verified. A new verification email has been sent.",
                                                Toast.LENGTH_LONG
                                        ).show();

                                    } else {

                                        Toast.makeText(
                                                this,
                                                "Your email is not verified. Please try again later.",
                                                Toast.LENGTH_LONG
                                        ).show();
                                    }

                                    showAuth(false);
                                });
                    });

        }).addOnFailureListener(e -> {

            action.setEnabled(true);
            action.setText(
                    create ? "Create account" : "Sign in"
            );

            Toast.makeText(
                    this,
                    e.getMessage() != null
                            ? e.getMessage()
                            : "Authentication failed",
                    Toast.LENGTH_LONG
            ).show();
        });
    });

    card.addView(
            action,
            margin(0, 4, 0, 0)
    );

    // =====================================
    // FORGOT PASSWORD
    // =====================================

    if (!create) {

        TextView forgot =
                text(
                        "Forgot password?",
                        13,
                        Color.parseColor("#2563EB")
                );

        forgot.setGravity(Gravity.CENTER);

        forgot.setOnClickListener(v -> {

            String emailValue =
                    email.getText()
                            .toString()
                            .trim();

            if (!android.util.Patterns.EMAIL_ADDRESS
                    .matcher(emailValue)
                    .matches()) {

                email.setError(
                        "Enter your email first"
                );

                return;
            }

            com.google.firebase.auth.FirebaseAuth
                    .getInstance()
                    .sendPasswordResetEmail(emailValue)
                    .addOnSuccessListener(unused ->

                            Toast.makeText(
                                    this,
                                    "Password reset email sent",
                                    Toast.LENGTH_LONG
                            ).show()

                    )
                    .addOnFailureListener(e ->

                            Toast.makeText(
                                    this,
                                    e.getMessage(),
                                    Toast.LENGTH_LONG
                            ).show()

                    );
        });

        card.addView(
                forgot,
                margin(0, 16, 0, 0)
        );
    }

    // =====================================
    // SWITCH SIGN IN / CREATE ACCOUNT
    // =====================================

    TextView toggle =
            text(
                    create
                            ? "Already have an account? Sign in"
                            : "New here? Create account",
                    13,
                    Color.parseColor("#2563EB")
            );

    toggle.setTypeface(Typeface.DEFAULT_BOLD);
    toggle.setGravity(Gravity.CENTER);

    toggle.setOnClickListener(v ->
            showAuth(!create)
    );

    card.addView(
            toggle,
            margin(0, 18, 0, 0)
    );

    page.addView(card);
}

    private android.widget.EditText authField(
            String hint,
            int inputType
    ) {

        android.widget.EditText field =
                new android.widget.EditText(this);

        field.setHint(hint);
        field.setSingleLine(true);
        field.setInputType(inputType);

        field.setPadding(
                dp(16), dp(14), dp(16), dp(14)
        );

        GradientDrawable bg =
                new GradientDrawable();

        bg.setColor(Color.WHITE);
        bg.setCornerRadius(dp(16));
        bg.setStroke(
                dp(1),
                Color.parseColor("#D7E3F5")
        );

        field.setBackground(bg);

        return field;
    }

    private LinearLayout passwordRow(
            android.widget.EditText field
    ) {

        LinearLayout row =
                new LinearLayout(this);

        row.setOrientation(
                LinearLayout.HORIZONTAL
        );

        row.setGravity(
                Gravity.CENTER_VERTICAL
        );

        GradientDrawable bg =
                new GradientDrawable();

        bg.setColor(Color.WHITE);
        bg.setCornerRadius(dp(16));
        bg.setStroke(
                dp(1),
                Color.parseColor("#D7E3F5")
        );

        row.setBackground(bg);

        field.setBackground(null);

        row.addView(
                field,
                new LinearLayout.LayoutParams(
                        0, -2, 1
                )
        );

        TextView eye = text(
        "◉",
        21,
        Color.parseColor("#64748B")
);

eye.setGravity(Gravity.CENTER);

eye.setPadding(
        dp(12), dp(8),
        dp(12), dp(8)
);

eye.setBackgroundResource(
        android.R.drawable.list_selector_background
);

final boolean[] visible = {false};

eye.setOnClickListener(v -> {

    visible[0] = !visible[0];

    field.setInputType(
            android.text.InputType.TYPE_CLASS_TEXT
                    | (visible[0]
                            ? android.text.InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD
                            : android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD)
    );

    eye.setText(
            visible[0] ? "◎" : "◉"
    );

    eye.setTextColor(
            Color.parseColor(
                    visible[0] ? "#3B82F6" : "#64748B"
            )
    );

    field.setSelection(
            field.getText().length()
    );
});

row.addView(eye);

return row;
    }
    private LinearLayout passwordRules(
            android.widget.EditText password
    ) {

        LinearLayout box =
                new LinearLayout(this);

        box.setOrientation(
                LinearLayout.VERTICAL
        );

        box.setPadding(
                dp(14), dp(12),
                dp(14), dp(12)
        );

        GradientDrawable bg =
                new GradientDrawable();

        bg.setColor(
                Color.parseColor("#F8FAFF")
        );

        bg.setCornerRadius(dp(16));

        box.setBackground(bg);

        TextView strength =
                text(
                        "Password strength",
                        12,
                        Color.parseColor("#64748B")
                );

        strength.setTypeface(
                Typeface.DEFAULT_BOLD
        );

        box.addView(
                strength,
                margin(0, 0, 0, 8)
        );

        String[] labels = {
                "At least 8 characters",
                "Uppercase and lowercase letters",
                "At least one number",
                "At least one symbol  (! @ # $ %)"
        };

        TextView[] rules =
                new TextView[labels.length];

        for (int i = 0; i < labels.length; i++) {

            rules[i] =
                    text(
                            "○  " + labels[i],
                            12,
                            Color.parseColor("#94A3B8")
                    );

            box.addView(
                    rules[i],
                    margin(0, 0, 0,
                            i == labels.length - 1
                                    ? 0 : 5)
            );
        }

        Runnable update = () -> {

            String value =
                    password.getText().toString();

            boolean[] ok = {
                    value.length() >= 8,
                    value.matches(".*[A-Z].*")
                            && value.matches(".*[a-z].*"),
                    value.matches(".*[0-9].*"),
                    value.matches(".*[^A-Za-z0-9].*")
            };

            int score = 0;

            for (int i = 0; i < ok.length; i++) {

                if (ok[i]) {
                    score++;
                }

                rules[i].setText(
                        (ok[i] ? "✓  " : "○  ")
                                + labels[i]
                );

                rules[i].setTextColor(
                        ok[i]
                                ? Color.parseColor("#059669")
                                : Color.parseColor("#94A3B8")
                );
            }

            if (value.isEmpty()) {

                strength.setText(
                        "Password strength"
                );

                strength.setTextColor(
                        Color.parseColor("#64748B")
                );

            } else if (score <= 1) {

                strength.setText(
                        "Weak password"
                );

                strength.setTextColor(
                        Color.parseColor("#DC2626")
                );

            } else if (score <= 3) {

                strength.setText(
                        "Good password"
                );

                strength.setTextColor(
                        Color.parseColor("#D97706")
                );

            } else {

                strength.setText(
                        "✓  Strong password"
                );

                strength.setTextColor(
                        Color.parseColor("#059669")
                );
            }
        };

        password.addTextChangedListener(
                new android.text.TextWatcher() {

                    @Override
                    public void beforeTextChanged(
                            CharSequence s,
                            int start,
                            int count,
                            int after
                    ) {
                    }

                    @Override
                    public void onTextChanged(
                            CharSequence s,
                            int start,
                            int before,
                            int count
                    ) {

                        update.run();
                    }

                    @Override
                    public void afterTextChanged(
                            android.text.Editable s
                    ) {
                    }
                }
        );

        return box;
    }
// =====================================================
// PREMIUM PAGE
// =====================================================

private LinearLayout premiumPage(
        String eyebrow,
        String title,
        String subtitle
) {

    root.removeAllViews();

    ScrollView scroll = new ScrollView(this);
    scroll.setFillViewport(true);
    scroll.setVerticalScrollBarEnabled(false);

    LinearLayout page = new LinearLayout(this);
    page.setOrientation(LinearLayout.VERTICAL);

    page.setPadding(
            dp(20),
            dp(25),
            dp(20),
            dp(30)
    );

    GradientDrawable background =
            new GradientDrawable(
                    GradientDrawable.Orientation.TL_BR,
                    new int[]{
                            Color.parseColor("#F2F7FF"),
                            Color.parseColor("#DDF3F8"),
                            Color.parseColor("#9BE7F2")
                    }
            );

    page.setBackground(background);

    TextView back = text(
            "‹  Back",
            16,
            Color.parseColor("#4267A8")
    );

    back.setTypeface(Typeface.DEFAULT_BOLD);

    back.setOnClickListener(v -> showHome());

    page.addView(
            back,
            margin(0, 0, 0, 22)
    );

    TextView eyebrowView = text(
            eyebrow,
            11,
            Color.parseColor("#557CA9")
    );

    eyebrowView.setTypeface(Typeface.DEFAULT_BOLD);

    page.addView(
            eyebrowView,
            margin(0, 0, 0, 7)
    );

    TextView titleView = text(
            title,
            28,
            Color.parseColor("#172D50")
    );

    titleView.setTypeface(Typeface.DEFAULT_BOLD);

    page.addView(
            titleView,
            margin(0, 0, 0, 7)
    );

    TextView subtitleView = text(
            subtitle,
            13,
            Color.parseColor("#647C99")
    );

    page.addView(
            subtitleView,
            margin(0, 0, 0, 22)
    );

    scroll.addView(
            page,
            new ScrollView.LayoutParams(
                    -1,
                    -2
            )
    );

    root.addView(
            scroll,
            new LinearLayout.LayoutParams(
                    -1,
                    0,
                    1
            )
    );

    return page;
}             
// =====================================================
// GLASS CARD
// =====================================================

private LinearLayout glassCard() {

    LinearLayout card = new LinearLayout(this);

    card.setOrientation(
            LinearLayout.VERTICAL
    );

    card.setPadding(
            dp(16),
            dp(16),
            dp(16),
            dp(16)
    );

    GradientDrawable background =
            new GradientDrawable();

    background.setColor(
            Color.parseColor("#F7FFFFFF")
    );

    background.setCornerRadius(
            dp(25)
    );

    background.setStroke(
            dp(1),
            Color.parseColor("#FFFFFF")
    );

    card.setBackground(background);

    card.setElevation(dp(7));

    card.setTranslationZ(dp(1));

    return card;
}
 // =====================================================
// VECTOR ICON
// =====================================================

private View vectorIcon(
        final int type,
        final int color
) {

    View icon = new View(this) {

        private final android.graphics.Paint paint =
                new android.graphics.Paint(
                        android.graphics.Paint.ANTI_ALIAS_FLAG
                );

        @Override
        protected void onDraw(
                android.graphics.Canvas canvas
        ) {

            super.onDraw(canvas);

            float cx = getWidth() / 2f;
            float cy = getHeight() / 2f;

            float radius = dp(12);

            paint.setColor(color);
            paint.setStyle(
                    android.graphics.Paint.Style.STROKE
            );
            paint.setStrokeWidth(dp(2));
            paint.setStrokeCap(
                    android.graphics.Paint.Cap.ROUND
            );
            paint.setStrokeJoin(
                    android.graphics.Paint.Join.ROUND
            );

            android.graphics.Path path =
                    new android.graphics.Path();

            if (type == 0) {

                // RADAR

                canvas.drawCircle(
                        cx,
                        cy,
                        radius,
                        paint
                );

                canvas.drawCircle(
                        cx,
                        cy,
                        dp(6),
                        paint
                );

                canvas.drawLine(
                        cx,
                        cy,
                        cx + dp(9),
                        cy - dp(9),
                        paint
                );

            } else if (type == 1) {

                // BELL

                android.graphics.RectF bell =
                        new android.graphics.RectF(
                                cx - dp(9),
                                cy - dp(11),
                                cx + dp(9),
                                cy + dp(8)
                        );

                canvas.drawArc(
                        bell,
                        180,
                        180,
                        false,
                        paint
                );

                canvas.drawLine(
                        cx - dp(9),
                        cy + dp(8),
                        cx + dp(9),
                        cy + dp(8),
                        paint
                );

                canvas.drawLine(
                        cx - dp(12),
                        cy + dp(10),
                        cx + dp(12),
                        cy + dp(10),
                        paint
                );

                canvas.drawCircle(
                        cx,
                        cy + dp(13),
                        dp(2),
                        paint
                );

            } else if (type == 2) {

                // LIGHTNING

                path.moveTo(
                        cx + dp(3),
                        cy - dp(13)
                );

                path.lineTo(
                        cx - dp(7),
                        cy + dp(1)
                );

                path.lineTo(
                        cx,
                        cy + dp(1)
                );

                path.lineTo(
                        cx - dp(3),
                        cy + dp(13)
                );

                path.lineTo(
                        cx + dp(8),
                        cy - dp(2)
                );

                path.lineTo(
                        cx + dp(1),
                        cy - dp(2)
                );

                path.close();

                paint.setStyle(
                        android.graphics.Paint.Style.FILL
                );

                canvas.drawPath(path, paint);

            } else {

                // SHIELD + CHECK

                path.moveTo(
                        cx,
                        cy - dp(13)
                );

                path.lineTo(
                        cx + dp(11),
                        cy - dp(8)
                );

                path.lineTo(
                        cx + dp(9),
                        cy + dp(5)
                );

                path.lineTo(
                        cx,
                        cy + dp(13)
                );

                path.lineTo(
                        cx - dp(9),
                        cy + dp(5)
                );

                path.lineTo(
                        cx - dp(11),
                        cy - dp(8)
                );

                path.close();

                canvas.drawPath(
                        path,
                        paint
                );

                path.reset();

                path.moveTo(
                        cx - dp(5),
                        cy
                );

                path.lineTo(
                        cx - dp(1),
                        cy + dp(4)
                );

                path.lineTo(
                        cx + dp(6),
                        cy - dp(4)
                );

                canvas.drawPath(
                        path,
                        paint
                );
            }
        }
    };

    icon.setLayoutParams(
            new LinearLayout.LayoutParams(
                    dp(42),
                    dp(42)
            )
    );

    GradientDrawable iconBackground =
            new GradientDrawable();

    iconBackground.setColor(
            Color.parseColor("#EAF2FF")
    );

    iconBackground.setCornerRadius(
            dp(14)
    );

    icon.setBackground(iconBackground);

    return icon;
}   

      // =====================================================
    // PREMIUM ROW
    // =====================================================

    private LinearLayout premiumRow(
            int iconType,
            String title,
            String subtitle,
            String value
    ) {

        LinearLayout row =
                new LinearLayout(this);

        row.setOrientation(
                LinearLayout.HORIZONTAL
        );

        row.setGravity(
                Gravity.CENTER_VERTICAL
        );

        row.setPadding(
                dp(2),
                dp(9),
                dp(2),
                dp(9)
        );

        row.addView(
                vectorIcon(
                        iconType,
                        Color.parseColor("#547EDB")
                )
        );

        LinearLayout textContainer =
                new LinearLayout(this);

        textContainer.setOrientation(
                LinearLayout.VERTICAL
        );

        LinearLayout.LayoutParams textParams =
                new LinearLayout.LayoutParams(
                        0,
                        -2,
                        1
                );

        textParams.setMargins(
                dp(12),
                0,
                dp(8),
                0
        );

        TextView titleView =
                text(
                        title,
                        14,
                        Color.parseColor("#253858")
                );

        titleView.setTypeface(
                Typeface.DEFAULT_BOLD
        );

        TextView subtitleView =
                text(
                        subtitle,
                        11,
                        Color.parseColor("#8291A8")
                );

        textContainer.addView(titleView);

        textContainer.addView(
                subtitleView,
                margin(0, 4, 0, 0)
        );

        row.addView(
                textContainer,
                textParams
        );

        if (value != null) {

            boolean arrow =
                    value.equals("›");

            boolean off =
                    value.equals("OFF");

            TextView valueView =
                    text(
                            value,
                            arrow ? 20 : 11,
                            arrow
                                    ? Color.parseColor("#94A3B8")
                                    : off
                                            ? Color.parseColor("#64748B")
                                            : Color.parseColor("#059669")
                    );

            valueView.setTypeface(
                    Typeface.DEFAULT_BOLD
            );

            if (!arrow) {

                valueView.setPadding(
                        dp(10),
                        dp(5),
                        dp(10),
                        dp(5)
                );

                GradientDrawable valueBg =
                        new GradientDrawable();

                valueBg.setColor(
                        off
                                ? Color.parseColor("#E2E8F0")
                                : Color.parseColor("#D9F7EA")
                );

                valueBg.setCornerRadius(
                        dp(30)
                );

                valueView.setBackground(valueBg);
            }

            row.addView(valueView);
        }

        return row;
    }   
// =================================================
// END MAINACTIVITY CLASS
// =================================================
} 
