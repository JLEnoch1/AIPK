package com.umeng.commonsdk.statistics.idtracking;

import android.content.Context;
import android.content.SharedPreferences;
import com.umeng.analytics.pro.bd;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.config.FieldManager;
import com.umeng.commonsdk.debug.UMRTLog;

/* JADX INFO: loaded from: classes5.dex */
public class c extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f18763a = bd.b().b(bd.l);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f18764b = "key_umeng_sp_honor_oaid";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f18765c = "honor_oaid";
    private Context d;

    public c(Context context) {
        super(f18765c);
        this.d = context;
    }

    @Override // com.umeng.commonsdk.statistics.idtracking.a
    public String f() {
        if (!UMConfigure.shouldCollectOaid()) {
            UMRTLog.i(UMRTLog.RTLOG_TAG, "--->>>*** HonorOaidTracker.getId(): oaid开关已关闭。");
            return null;
        }
        if (!FieldManager.allow(com.umeng.commonsdk.utils.d.G)) {
            return null;
        }
        try {
            SharedPreferences sharedPreferences = this.d.getSharedPreferences(f18763a, 0);
            if (sharedPreferences != null) {
                return sharedPreferences.getString(f18764b, "");
            }
            return null;
        } catch (Throwable unused) {
            return null;
        }
    }
}
