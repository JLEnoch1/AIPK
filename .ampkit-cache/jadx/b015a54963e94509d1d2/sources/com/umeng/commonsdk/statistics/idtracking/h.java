package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.AnalyticsConstants;
import com.umeng.commonsdk.statistics.common.DeviceConfig;

/* JADX INFO: loaded from: classes5.dex */
public class h extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f18777a = "mac";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Context f18778b;

    public h(Context context) {
        super(f18777a);
        this.f18778b = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.a
    public String f() {
        try {
            return DeviceConfig.getMac(this.f18778b);
        } catch (Exception e) {
            if (AnalyticsConstants.UM_DEBUG) {
                e.printStackTrace();
            }
            UMCrashManager.reportCrash(this.f18778b, e);
            return null;
        }
    }
}
