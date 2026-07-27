package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.p26;
import defpackage.rx5;
import defpackage.wy5;
import java.io.IOException;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
public abstract class g0 extends rx5 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Logger f10797b = Logger.getLogger(g0.class.getName());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final boolean f10798c = r2.C();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    h0 f10799a;

    private g0() {
        throw null;
    }

    /* synthetic */ g0(wy5 wy5Var) {
    }

    public static int A(p26 p26Var) {
        int iA = p26Var.a();
        return a(iA) + iA;
    }

    static int B(p26 p26Var, a2 a2Var) {
        int iH = ((u) p26Var).h(a2Var);
        return a(iH) + iH;
    }

    public static int C(String str) {
        int length;
        try {
            length = w2.e(str);
        } catch (zzhd unused) {
            length = str.getBytes(z0.f10888a).length;
        }
        return a(length) + length;
    }

    public static int a(int i) {
        return (352 - (Integer.numberOfLeadingZeros(i) * 9)) >>> 6;
    }

    public static int b(long j) {
        return (640 - (Long.numberOfLeadingZeros(j) * 9)) >>> 6;
    }

    @Deprecated
    static int z(int i, p26 p26Var, a2 a2Var) {
        int iA = a(i << 3);
        return iA + iA + ((u) p26Var).h(a2Var);
    }

    public final void c() {
        if (f() != 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
    }

    final void d(String str, zzhd zzhdVar) throws IOException {
        f10797b.logp(Level.WARNING, "com.google.protobuf.CodedOutputStream", "inefficientWriteStringNoTag", "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) zzhdVar);
        byte[] bytes = str.getBytes(z0.f10888a);
        try {
            int length = bytes.length;
            w(length);
            p(bytes, 0, length);
        } catch (IndexOutOfBoundsException e) {
            throw new zzdl(e);
        }
    }

    public abstract int f();

    public abstract void g(byte b2) throws IOException;

    public abstract void h(int i, boolean z) throws IOException;

    public abstract void i(int i, zzdf zzdfVar) throws IOException;

    public abstract void j(int i, int i2) throws IOException;

    public abstract void k(int i) throws IOException;

    public abstract void l(int i, long j) throws IOException;

    public abstract void m(long j) throws IOException;

    public abstract void n(int i, int i2) throws IOException;

    public abstract void o(int i) throws IOException;

    public abstract void p(byte[] bArr, int i, int i2) throws IOException;

    abstract void q(int i, p26 p26Var, a2 a2Var) throws IOException;

    public abstract void r(int i, p26 p26Var) throws IOException;

    public abstract void s(int i, zzdf zzdfVar) throws IOException;

    public abstract void t(int i, String str) throws IOException;

    public abstract void u(int i, int i2) throws IOException;

    public abstract void v(int i, int i2) throws IOException;

    public abstract void w(int i) throws IOException;

    public abstract void x(int i, long j) throws IOException;

    public abstract void y(long j) throws IOException;
}
