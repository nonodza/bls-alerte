package com.bls.rendezvous;

public class BLSMonitoringAdapter implements MonitoringAdapter {

    @Override
    public MonitoringResult check(String target) {

        BLSMonitor monitor = new BLSMonitor();

        BLSMonitor.Result result = monitor.check(target);

        return new MonitoringResult(
                result.getStatus(),
                result.getHttpCode(),
                result.getMessage(),
                result.getResponseTime()
        );
    }
}
