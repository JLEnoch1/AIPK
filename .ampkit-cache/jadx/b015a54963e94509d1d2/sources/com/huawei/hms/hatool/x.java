package com.huawei.hms.hatool;

import android.text.TextUtils;
import com.huawei.secure.android.common.encrypt.utils.EncryptUtil;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes4.dex */
public class x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static x f12405b = new x();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public a f12406a = new a();

    public class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f12407a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f12408b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f12409c;
        public long d = 0;

        public a() {
        }

        public void a(long j) {
            x.this.f12406a.d = j;
        }

        public void a(String str) {
            x.this.f12406a.f12409c = str;
        }

        public void b(String str) {
            x.this.f12406a.f12407a = str;
        }

        public void c(String str) {
            x.this.f12406a.f12408b = str;
        }
    }

    public static x f() {
        return f12405b;
    }

    public String a() {
        return this.f12406a.f12409c;
    }

    public long b() {
        return this.f12406a.d;
    }

    public String c() {
        return this.f12406a.f12408b;
    }

    public void d() throws Throwable {
        long jB = b();
        if (jB != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - jB > 43200000) {
                String str = this.f12406a.f12407a;
                String strGenerateSecureRandomStr = EncryptUtil.generateSecureRandomStr(16);
                String strA = e.a(str, strGenerateSecureRandomStr);
                this.f12406a.a(jCurrentTimeMillis);
                this.f12406a.c(strGenerateSecureRandomStr);
                this.f12406a.a(strA);
                return;
            }
            return;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        String strE = e();
        if (TextUtils.isEmpty(strE)) {
            y.f("hmsSdk", "get rsa pubkey config error");
            return;
        }
        String strGenerateSecureRandomStr2 = EncryptUtil.generateSecureRandomStr(16);
        String strA2 = e.a(strE, strGenerateSecureRandomStr2);
        this.f12406a.b(strE);
        this.f12406a.a(jCurrentTimeMillis2);
        this.f12406a.c(strGenerateSecureRandomStr2);
        this.f12406a.a(strA2);
    }

    public final String e() throws Throwable {
        InputStream inputStreamOpen;
        Throwable th;
        try {
            inputStreamOpen = b.f().getResources().getAssets().open("hianalytics_njjn");
            try {
                try {
                    String strA = r0.a(inputStreamOpen);
                    r0.a((Closeable) inputStreamOpen);
                    return strA;
                } catch (IOException unused) {
                    y.f("hmsSdk", "read pubKey error,the file is corrupted");
                    r0.a((Closeable) inputStreamOpen);
                    return null;
                }
            } catch (Throwable th2) {
                th = th2;
                r0.a((Closeable) inputStreamOpen);
                throw th;
            }
        } catch (IOException unused2) {
            inputStreamOpen = null;
        } catch (Throwable th3) {
            inputStreamOpen = null;
            th = th3;
            r0.a((Closeable) inputStreamOpen);
            throw th;
        }
    }
}
