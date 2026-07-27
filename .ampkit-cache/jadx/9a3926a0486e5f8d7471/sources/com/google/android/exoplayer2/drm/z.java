package com.google.android.exoplayer2.drm;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public interface z {

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f3858a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f3859b;

        public a(byte[] bArr, String str) {
            this.f3858a = bArr;
            this.f3859b = str;
        }

        public byte[] a() {
            return this.f3858a;
        }

        public String b() {
            return this.f3859b;
        }
    }

    public interface b {
        void a(z zVar, byte[] bArr, int i6, int i7, byte[] bArr2);
    }

    public interface c {
        z a(UUID uuid);
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f3860a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f3861b;

        public d(byte[] bArr, String str) {
            this.f3860a = bArr;
            this.f3861b = str;
        }

        public byte[] a() {
            return this.f3860a;
        }

        public String b() {
            return this.f3861b;
        }
    }

    void a();

    Class b();

    void c(byte[] bArr, byte[] bArr2);

    Map d(byte[] bArr);

    void e(byte[] bArr);

    void f(b bVar);

    byte[] g(byte[] bArr, byte[] bArr2);

    y h(byte[] bArr);

    d i();

    void j(byte[] bArr);

    a k(byte[] bArr, List list, int i6, HashMap map);

    byte[] l();
}
