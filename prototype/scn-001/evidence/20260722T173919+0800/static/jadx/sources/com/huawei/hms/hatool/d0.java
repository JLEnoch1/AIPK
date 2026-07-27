package com.huawei.hms.hatool;

import android.os.Build;
import android.text.TextUtils;
import com.huawei.secure.android.common.encrypt.keystore.aes.AesGcmKS;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;

/* JADX INFO: loaded from: classes4.dex */
public class d0 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static d0 f12316c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f12317a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f12318b;

    public static d0 f() {
        if (f12316c == null) {
            g();
        }
        return f12316c;
    }

    public static synchronized void g() {
        if (f12316c == null) {
            f12316c = new d0();
        }
    }

    public String a() {
        if (TextUtils.isEmpty(this.f12317a)) {
            this.f12317a = c();
        }
        return this.f12317a;
    }

    public final String a(String str) {
        String strDecrypt = e() ? AesGcmKS.decrypt("analytics_keystore", str) : "";
        if (TextUtils.isEmpty(strDecrypt)) {
            y.c("hmsSdk", "deCrypt work key first");
            strDecrypt = d.a(str, d());
            if (TextUtils.isEmpty(strDecrypt)) {
                strDecrypt = EncryptUtil.generateSecureRandomStr(16);
                c(b(strDecrypt));
                if (e()) {
                    c0.d();
                }
            } else if (e()) {
                c(b(strDecrypt));
                c0.d();
            }
        }
        return strDecrypt;
    }

    public final String b(String str) {
        return e() ? AesGcmKS.encrypt("analytics_keystore", str) : d.b(str, d());
    }

    public void b() {
        String strGenerateSecureRandomStr = EncryptUtil.generateSecureRandomStr(16);
        if (c(b(strGenerateSecureRandomStr))) {
            this.f12317a = strGenerateSecureRandomStr;
        }
    }

    public final String c() {
        String strA = g0.a(b.f(), "Privacy_MY", "PrivacyData", "");
        if (!TextUtils.isEmpty(strA)) {
            return a(strA);
        }
        String strGenerateSecureRandomStr = EncryptUtil.generateSecureRandomStr(16);
        c(b(strGenerateSecureRandomStr));
        return strGenerateSecureRandomStr;
    }

    public final boolean c(String str) {
        y.c("hmsSdk", "refresh sp aes key");
        if (TextUtils.isEmpty(str)) {
            y.c("hmsSdk", "refreshLocalKey(): encrypted key is empty");
            return false;
        }
        g0.b(b.f(), "Privacy_MY", "PrivacyData", str);
        g0.b(b.f(), "Privacy_MY", "flashKeyTime", System.currentTimeMillis());
        return true;
    }

    public final String d() {
        if (TextUtils.isEmpty(this.f12318b)) {
            this.f12318b = new c0().a();
        }
        return this.f12318b;
    }

    public final boolean e() {
        return Build.VERSION.SDK_INT >= 23;
    }
}
