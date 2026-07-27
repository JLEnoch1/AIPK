package com.baidu.location.h;

import android.content.Context;
import android.os.Build;
import com.baidu.lbsapi.auth.LBSAuthManager;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.xiaomi.mipush.sdk.Constants;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes.dex */
public class b {
    public static String e = null;
    public static String f = null;
    public static String g = null;
    public static String h = null;
    public static String i = null;
    public static int j = 0;
    public static int k = -2;
    public static long l = -1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f4367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f4368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f4369c;
    public String d;
    private boolean m;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final b f4370a = new b();
    }

    private b() {
        this.f4367a = null;
        this.f4368b = null;
        this.f4369c = null;
        this.d = null;
        this.m = false;
        if (com.baidu.location.f.getServiceContext() != null) {
            a(com.baidu.location.f.getServiceContext());
        }
    }

    public static b a() {
        return a.f4370a;
    }

    public String a(boolean z) {
        return a(z, (String) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String a(boolean r4, java.lang.String r5) {
        /*
            Method dump skipped, instruction units count: 295
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.h.b.a(boolean, java.lang.String):java.lang.String");
    }

    public void a(Context context) {
        if (context == null || this.m) {
            return;
        }
        try {
            this.f4369c = LBSAuthManager.getInstance(context).getCUID();
        } catch (Exception unused) {
            this.f4369c = null;
        }
        try {
            e = context.getPackageName();
        } catch (Exception unused2) {
            e = null;
        }
        try {
            i = i.g(context);
        } catch (Exception unused3) {
            i = null;
        }
        i.n = "" + this.f4369c;
        this.m = true;
    }

    public void a(String str, String str2) {
        f = str;
        e = str2;
    }

    public String b() {
        return this.f4369c;
    }

    public String c() {
        StringBuilder sb;
        String str;
        if (this.f4369c != null) {
            sb = new StringBuilder();
            sb.append("v9.521|");
            str = this.f4369c;
        } else {
            sb = new StringBuilder();
            sb.append("v9.521|");
            str = this.f4367a;
        }
        sb.append(str);
        sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        sb.append(Build.MODEL);
        return sb.toString();
    }

    public String d() {
        String str;
        StringBuffer stringBuffer = new StringBuffer(200);
        if (this.f4369c != null) {
            stringBuffer.append("&cu=");
            str = this.f4369c;
        } else {
            stringBuffer.append("&im=");
            str = this.f4367a;
        }
        stringBuffer.append(str);
        try {
            stringBuffer.append("&mb=");
            stringBuffer.append(Build.MODEL);
        } catch (Exception unused) {
        }
        stringBuffer.append("&pack=");
        try {
            stringBuffer.append(e);
        } catch (Exception unused2) {
        }
        stringBuffer.append("&sdk=");
        stringBuffer.append(9.521f);
        return stringBuffer.toString();
    }

    public String e() {
        String str;
        StringBuffer stringBuffer = new StringBuffer();
        if (this.f4369c == null) {
            stringBuffer.append("&im=");
            str = this.f4367a;
        } else {
            stringBuffer.append("&cu=");
            str = this.f4369c;
        }
        stringBuffer.append(str);
        stringBuffer.append("&sdk=");
        stringBuffer.append(9.521f);
        stringBuffer.append("&mb=");
        stringBuffer.append(Build.MODEL);
        stringBuffer.append("&stp=1");
        stringBuffer.append("&os=A");
        stringBuffer.append(Build.VERSION.SDK);
        stringBuffer.append("&prod=");
        stringBuffer.append(f + Constants.COLON_SEPARATOR + e);
        stringBuffer.append(i.f(com.baidu.location.f.getServiceContext()));
        stringBuffer.append("&resid=");
        stringBuffer.append(AgooConstants.ACK_PACK_NULL);
        return stringBuffer.toString();
    }
}
