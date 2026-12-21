package com.bls.rendezvous;

public class BLSMonitoringAdapter implements MonitoringAdapter {

    @Override
    public MonitoringResult check(String target) {

        BLSMonitor monitor = new BLSMonitor();

        BLSMonitor.Result result = monitor.check(target);

        MonitoringResult.Status status;

        try {
            status = MonitoringResult.Status.valueOf(
                    result.getStatus().name()
            );
        } catch (Exception e) {
            status = MonitoringResult.Status.UNKNOWN_ERROR;
        }

        return new MonitoringResult(
                status,
                result.getHttpCode(),
                result.getMessage(),
                result.getResponseTime()
        );
    }
}
