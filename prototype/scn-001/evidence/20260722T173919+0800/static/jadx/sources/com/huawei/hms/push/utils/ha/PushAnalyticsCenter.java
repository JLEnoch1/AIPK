package com.huawei.hms.push.utils.ha;

/* JADX INFO: loaded from: classes4.dex */
public class PushAnalyticsCenter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public PushBaseAnalytics f12496a;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static PushAnalyticsCenter f12497a = new PushAnalyticsCenter();
    }

    public static PushAnalyticsCenter getInstance() {
        return a.f12497a;
    }

    public PushBaseAnalytics getPushAnalytics() {
        return this.f12496a;
    }

    public void register(PushBaseAnalytics pushBaseAnalytics) {
        this.f12496a = pushBaseAnalytics;
    }
}
