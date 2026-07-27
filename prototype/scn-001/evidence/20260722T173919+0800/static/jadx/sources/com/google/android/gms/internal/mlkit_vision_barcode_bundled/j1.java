package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: loaded from: classes3.dex */
final class j1 implements b2 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final n1 f10816b = new h1();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n1 f10817a;

    public j1() {
        n1 n1Var = f10816b;
        int i = t1.d;
        i1 i1Var = new i1(r0.c(), n1Var);
        byte[] bArr = z0.f10889b;
        this.f10817a = i1Var;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.b2
    public final a2 a(Class cls) {
        int i = c2.f10782b;
        if (!x0.class.isAssignableFrom(cls)) {
            int i2 = t1.d;
        }
        m1 m1VarA = this.f10817a.a(cls);
        if (m1VarA.zzb()) {
            int i3 = t1.d;
            return q1.a(c2.r(), n0.a(), m1VarA.zza());
        }
        int i4 = t1.d;
        return p1.r(cls, m1VarA, s1.a(), f1.a(), c2.r(), m1VarA.S() + (-1) != 1 ? n0.a() : null, l1.a());
    }
}
