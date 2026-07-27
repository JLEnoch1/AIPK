package com.baidu.xclient.gdid.jni;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.baidu.xclient.gdid.j.d;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile c f6212a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Native f6213b = new Native();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Context f6214c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;

    public c(Context context) {
        this.f6214c = context;
    }

    public static c a(Context context) {
        if (f6212a == null) {
            synchronized (c.class) {
                if (f6212a == null) {
                    f6212a = new c(context);
                }
            }
        }
        return f6212a;
    }

    public Object a(int i, Object obj, Object obj2, Object obj3) {
        try {
            return this.f6213b.jnictl(i, obj, obj2, obj3);
        } catch (Throwable th) {
            d.a(th);
            return null;
        }
    }

    public String a() {
        return this.f6213b.a();
    }

    public String a(String str) {
        String str2 = null;
        try {
            str2 = (String) this.f6213b.jnictl(8, str, null, null);
        } catch (Throwable th) {
            d.a(th);
        }
        return str2 == null ? "" : str2;
    }

    public byte[] a(byte[] bArr) {
        if (bArr != null) {
            try {
                if (bArr.length != 0) {
                    byte[] bArr2 = new byte[8];
                    new SecureRandom().nextBytes(bArr2);
                    byte[] bArr3 = new byte[bArr.length + 8];
                    System.arraycopy(bArr2, 0, bArr3, 0, 8);
                    System.arraycopy(bArr, 0, bArr3, 8, bArr.length);
                    return (byte[]) this.f6213b.jnictl(12, bArr3, null, null);
                }
            } catch (Throwable th) {
                d.a(th);
            }
        }
        return null;
    }

    public String b() {
        String str = null;
        try {
            str = (String) this.f6213b.jnictl(6, null, null, null);
        } catch (Throwable th) {
            d.a(th);
        }
        return str == null ? "" : str;
    }

    public String b(String str) {
        String str2 = null;
        try {
            byte[] bArr = (byte[]) this.f6213b.jnictl(9, str, null, null);
            if (bArr != null) {
                str2 = new String(bArr);
            }
        } catch (Throwable th) {
            d.a(th);
        }
        return str2 == null ? "" : str2;
    }

    public int c() {
        String str = null;
        try {
            str = (String) this.f6213b.jnictl(7, null, null, null);
        } catch (Throwable th) {
            d.a(th);
        }
        if (str == null) {
            return 0;
        }
        return Integer.parseInt(str);
    }

    public String c(String str) {
        String str2 = null;
        try {
            str2 = (String) this.f6213b.jnictl(10, str, null, null);
        } catch (Throwable th) {
            d.a(th);
        }
        return str2 == null ? "" : str2;
    }

    public String d() {
        String str = null;
        try {
            str = (String) this.f6213b.jnictl(14, null, null, null);
        } catch (Throwable th) {
            d.a(th);
        }
        return TextUtils.isEmpty(str) ? "" : str;
    }

    public String d(String str) {
        String str2 = null;
        try {
            str2 = (String) this.f6213b.jnictl(11, str, null, null);
        } catch (Throwable th) {
            d.a(th);
        }
        return str2 == null ? "" : str2;
    }

    public String e() {
        try {
            return (String) this.f6213b.jnictl(17, null, null, null);
        } catch (Throwable th) {
            d.a(th);
            return "";
        }
    }

    public String e(String str) {
        String str2;
        try {
            str2 = (String) this.f6213b.jnictl(13, str, null, null);
        } catch (Throwable th) {
            d.a(th);
            str2 = "";
        }
        return TextUtils.isEmpty(str2) ? HiAnalyticsConstant.REPORT_VAL_SEPARATOR : str2;
    }

    public String f() {
        if (!com.baidu.sec.privacy.e.a.a(this.f6214c).a()) {
            return "";
        }
        if (TextUtils.isEmpty(this.d)) {
            this.d = c("ro.product.manufacturer");
        }
        if (TextUtils.isEmpty(this.d)) {
            this.d = Build.MANUFACTURER;
        }
        return this.d;
    }

    public String g() {
        if (!com.baidu.sec.privacy.e.a.a(this.f6214c).a()) {
            return "";
        }
        if (TextUtils.isEmpty(this.e)) {
            this.e = c("ro.product.name");
        }
        if (TextUtils.isEmpty(this.e)) {
            this.e = Build.PRODUCT;
        }
        return this.e;
    }

    public String h() {
        if (!com.baidu.sec.privacy.e.a.a(this.f6214c).a()) {
            return "";
        }
        if (TextUtils.isEmpty(this.f)) {
            this.f = c("ro.hardware");
        }
        if (TextUtils.isEmpty(this.f)) {
            this.f = Build.HARDWARE;
        }
        return this.f;
    }

    public String i() {
        if (!com.baidu.sec.privacy.e.a.a(this.f6214c).a()) {
            return "";
        }
        if (TextUtils.isEmpty(this.g)) {
            this.g = c("ro.product.device");
        }
        if (TextUtils.isEmpty(this.g)) {
            this.g = Build.DEVICE;
        }
        return this.g;
    }

    public String j() {
        if (!com.baidu.sec.privacy.e.a.a(this.f6214c).a()) {
            return "";
        }
        if (TextUtils.isEmpty(this.h)) {
            this.h = c("ro.product.board");
        }
        if (TextUtils.isEmpty(this.h)) {
            this.h = Build.BOARD;
        }
        return this.h;
    }

    public String k() {
        if (!com.baidu.sec.privacy.e.a.a(this.f6214c).a()) {
            return "";
        }
        if (TextUtils.isEmpty(this.i)) {
            this.i = c("ro.product.brand");
        }
        if (TextUtils.isEmpty(this.i)) {
            this.i = Build.BRAND;
        }
        return this.i;
    }
}
