package com.netease.nimlib.push.packet.asymmetric;

import android.content.Context;
import com.netease.nimlib.push.packet.symmetry.SymmetryType;
import java.security.PublicKey;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static b f16140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Object f16141b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Context f16142c;
    private c d;
    private AsymmetricType e;
    private SymmetryType f;
    private a g;

    /* JADX INFO: renamed from: com.netease.nimlib.push.packet.asymmetric.b$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16143a;

        static {
            int[] iArr = new int[AsymmetricType.values().length];
            f16143a = iArr;
            try {
                iArr[AsymmetricType.SM2.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16143a[AsymmetricType.RSA_OAEP_1.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16143a[AsymmetricType.RSA_OAEP_256.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16143a[AsymmetricType.RSA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private b(Context context) {
        this.f16142c = context;
    }

    public static b a(Context context) {
        if (f16140a == null) {
            synchronized (f16141b) {
                if (f16140a == null) {
                    f16140a = new b(context);
                }
            }
        }
        return f16140a;
    }

    public SymmetryType b() {
        return this.f;
    }

    public void c() {
        this.d = c.a(this.f16142c);
    }

    public void d() {
        this.e = com.netease.nimlib.d.e.e();
        this.f = com.netease.nimlib.d.e.f();
        int i = AnonymousClass1.f16143a[this.e.ordinal()];
        if (i == 1) {
            this.g = new f(this.f16142c);
            return;
        }
        if (i == 2) {
            this.g = new e(this.f16142c, AsymmetricType.RSA_OAEP_1);
        } else if (i != 3) {
            this.g = new e(this.f16142c, AsymmetricType.RSA);
        } else {
            this.g = new e(this.f16142c, AsymmetricType.RSA_OAEP_256);
        }
    }

    public PublicKey e() {
        return this.g.f16139c;
    }

    public int f() {
        return this.g.f16138b;
    }

    public a g() {
        return this.g;
    }

    public PublicKey h() {
        if (this.d == null) {
            this.d = c.a(this.f16142c);
        }
        return this.d.f16145b;
    }

    public int i() {
        return this.d.f16144a;
    }

    public void j() {
        this.d.a();
    }

    public AsymmetricType a() {
        return this.e;
    }

    public void a(int i, byte[] bArr, long j) throws Throwable {
        this.d.a(i, bArr, j);
    }
}
