package com.bls.rendezvous;

public class UniversalMonitoringEngine {

    private final MonitoringAdapter adapter;

    public UniversalMonitoringEngine(MonitoringAdapter adapter) {
        this.adapter = adapter;
    }

    public MonitoringResult check(String target) {

        if (adapter == null) {
            return new MonitoringResult(
                    MonitoringResult.Status.UNKNOWN_ERROR,
                    -1,
                    "Monitoring adapter is not configured",
                    0
            );
        }

        if (target == null || target.trim().isEmpty()) {
            return new MonitoringResult(
                    MonitoringResult.Status.UNKNOWN_ERROR,
                    -1,
                    "Monitoring target is empty",
                    0
            );
        }

        return adapter.check(target);
    }
}
