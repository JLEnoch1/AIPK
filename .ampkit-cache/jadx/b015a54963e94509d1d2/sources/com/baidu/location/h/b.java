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
    */
    public String a(boolean z, String str) {
        String str2;
        StringBuffer stringBuffer = new StringBuffer(256);
        stringBuffer.append("&sdk=");
        stringBuffer.append(9.521f);
        if (z) {
            if (i.e.equals("all")) {
                stringBuffer.append("&addr=allj2");
            }
            if (i.h) {
                stringBuffer.append("&adtp=n2");
            }
            if (i.g || i.j || i.k || i.i) {
                stringBuffer.append("&sema=");
                if (i.g) {
                    stringBuffer.append("aptag|");
                }
                if (i.i) {
                    stringBuffer.append("aptagd2|");
                }
                if (i.j) {
                    stringBuffer.append("poiregion|");
                }
                if (i.k) {
                    stringBuffer.append("regular");
                }
            }
        }
        if (z) {
            if (str == null) {
                str = "&coor=gcj02";
            } else {
                stringBuffer.append("&coor=");
            }
            stringBuffer.append(str);
            String strM = com.baidu.location.f.d.m();
            if (strM != null) {
                stringBuffer.append(strM);
            }
        }
        if (this.f4369c != null) {
            stringBuffer.append("&cu=");
            stringBuffer.append(this.f4369c);
            String str3 = this.f4367a;
            str2 = (str3 == null || str3.equals("NULL") || this.f4369c.contains(new StringBuffer(this.f4367a).reverse().toString())) ? "&im=" : "&Aim=";
            if (this.f4368b != null) {
                stringBuffer.append("&snd=");
                stringBuffer.append(this.f4368b);
            }
            if (this.d != null) {
                stringBuffer.append("&Aid=");
                stringBuffer.append(this.d);
            }
            stringBuffer.append("&fw=");
            stringBuffer.append(com.baidu.location.f.getFrameVersion());
            stringBuffer.append("&lt=1");
            stringBuffer.append("&mb=");
            stringBuffer.append(Build.MODEL);
            stringBuffer.append("&resid=");
            stringBuffer.append(AgooConstants.ACK_PACK_NULL);
            stringBuffer.append("&os=A");
            stringBuffer.append(Build.VERSION.SDK_INT);
            if (z) {
                stringBuffer.append("&sv=");
                String strSubstring = Build.VERSION.RELEASE;
                if (strSubstring != null && strSubstring.length() > 6) {
                    strSubstring = strSubstring.substring(0, 6);
                }
                stringBuffer.append(strSubstring);
            }
            return stringBuffer.toString();
        }
        stringBuffer.append(str2);
        stringBuffer.append(this.f4367a);
        if (this.f4368b != null) {
        }
        if (this.d != null) {
        }
        stringBuffer.append("&fw=");
        stringBuffer.append(com.baidu.location.f.getFrameVersion());
        stringBuffer.append("&lt=1");
        stringBuffer.append("&mb=");
        stringBuffer.append(Build.MODEL);
        stringBuffer.append("&resid=");
        stringBuffer.append(AgooConstants.ACK_PACK_NULL);
        stringBuffer.append("&os=A");
        stringBuffer.append(Build.VERSION.SDK_INT);
        if (z) {
        }
        return stringBuffer.toString();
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
