package com.bun.miitmdid.utils;

import android.content.Context;
import android.content.pm.PackageInfo;
import androidx.annotation.Keep;
import com.umeng.commonsdk.statistics.AnalyticsConstants;

/* JADX INFO: loaded from: classes2.dex */
public class sysParamters {
    private static volatile sysParamters e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f7995a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f7996b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f7997c;
    private String d = AnalyticsConstants.SDK_TYPE;

    @Keep
    private String sdk_version = "10010";

    @Keep
    private String sdk_vname = "1.0.10";

    private sysParamters() {
    }

    private static native PackageInfo a(Context context, String str);

    public static native sysParamters a();

    public static native String a(Context context);

    public static native String f();

    public static native String g();

    private static native String h();

    public native String b();

    public native String c();

    public native String d();

    public native String e();
}
