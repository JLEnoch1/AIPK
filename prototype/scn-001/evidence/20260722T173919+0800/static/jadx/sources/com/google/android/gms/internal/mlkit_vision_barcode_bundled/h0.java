package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import defpackage.h16;
import defpackage.p26;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
final class h0 implements x2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g0 f10804a;

    private h0(g0 g0Var) {
        byte[] bArr = z0.f10889b;
        this.f10804a = g0Var;
        g0Var.f10799a = this;
    }

    public static h0 L(g0 g0Var) {
        h0 h0Var = g0Var.f10799a;
        return h0Var != null ? h0Var : new h0(g0Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void A(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof y0)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f10804a.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.f10804a.u(i, 2);
            int iB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iB += g0.b(((Integer) list.get(i3)).intValue());
            }
            this.f10804a.w(iB);
            while (i2 < list.size()) {
                this.f10804a.o(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        y0 y0Var = (y0) list;
        if (!z) {
            while (i2 < y0Var.size()) {
                this.f10804a.n(i, y0Var.c(i2));
                i2++;
            }
            return;
        }
        this.f10804a.u(i, 2);
        int iB2 = 0;
        for (int i4 = 0; i4 < y0Var.size(); i4++) {
            iB2 += g0.b(y0Var.c(i4));
        }
        this.f10804a.w(iB2);
        while (i2 < y0Var.size()) {
            this.f10804a.o(y0Var.c(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void B(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof y0)) {
            if (!z) {
                while (i2 < list.size()) {
                    g0 g0Var = this.f10804a;
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    g0Var.v(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i2++;
                }
                return;
            }
            this.f10804a.u(i, 2);
            int iA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                int iIntValue2 = ((Integer) list.get(i3)).intValue();
                iA += g0.a((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2));
            }
            this.f10804a.w(iA);
            while (i2 < list.size()) {
                g0 g0Var2 = this.f10804a;
                int iIntValue3 = ((Integer) list.get(i2)).intValue();
                g0Var2.w((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i2++;
            }
            return;
        }
        y0 y0Var = (y0) list;
        if (!z) {
            while (i2 < y0Var.size()) {
                g0 g0Var3 = this.f10804a;
                int iC = y0Var.c(i2);
                g0Var3.v(i, (iC >> 31) ^ (iC + iC));
                i2++;
            }
            return;
        }
        this.f10804a.u(i, 2);
        int iA2 = 0;
        for (int i4 = 0; i4 < y0Var.size(); i4++) {
            int iC2 = y0Var.c(i4);
            iA2 += g0.a((iC2 >> 31) ^ (iC2 + iC2));
        }
        this.f10804a.w(iA2);
        while (i2 < y0Var.size()) {
            g0 g0Var4 = this.f10804a;
            int iC3 = y0Var.c(i2);
            g0Var4.w((iC3 >> 31) ^ (iC3 + iC3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void C(int i, Object obj, a2 a2Var) throws IOException {
        g0 g0Var = this.f10804a;
        g0Var.u(i, 3);
        a2Var.H((p26) obj, g0Var.f10799a);
        g0Var.u(i, 4);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void D(int i, float f) throws IOException {
        this.f10804a.j(i, Float.floatToRawIntBits(f));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void E(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof g1)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f10804a.x(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            this.f10804a.u(i, 2);
            int iB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iB += g0.b(((Long) list.get(i3)).longValue());
            }
            this.f10804a.w(iB);
            while (i2 < list.size()) {
                this.f10804a.y(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        g1 g1Var = (g1) list;
        if (!z) {
            while (i2 < g1Var.size()) {
                this.f10804a.x(i, g1Var.c(i2));
                i2++;
            }
            return;
        }
        this.f10804a.u(i, 2);
        int iB2 = 0;
        for (int i4 = 0; i4 < g1Var.size(); i4++) {
            iB2 += g0.b(g1Var.c(i4));
        }
        this.f10804a.w(iB2);
        while (i2 < g1Var.size()) {
            this.f10804a.y(g1Var.c(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void F(int i, Object obj) throws IOException {
        if (obj instanceof zzdf) {
            this.f10804a.s(i, (zzdf) obj);
        } else {
            this.f10804a.r(i, (p26) obj);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void G(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof g1)) {
            if (!z) {
                while (i2 < list.size()) {
                    g0 g0Var = this.f10804a;
                    long jLongValue = ((Long) list.get(i2)).longValue();
                    g0Var.x(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i2++;
                }
                return;
            }
            this.f10804a.u(i, 2);
            int iB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                long jLongValue2 = ((Long) list.get(i3)).longValue();
                iB += g0.b((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2));
            }
            this.f10804a.w(iB);
            while (i2 < list.size()) {
                g0 g0Var2 = this.f10804a;
                long jLongValue3 = ((Long) list.get(i2)).longValue();
                g0Var2.y((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i2++;
            }
            return;
        }
        g1 g1Var = (g1) list;
        if (!z) {
            while (i2 < g1Var.size()) {
                g0 g0Var3 = this.f10804a;
                long jC = g1Var.c(i2);
                g0Var3.x(i, (jC >> 63) ^ (jC + jC));
                i2++;
            }
            return;
        }
        this.f10804a.u(i, 2);
        int iB2 = 0;
        for (int i4 = 0; i4 < g1Var.size(); i4++) {
            long jC2 = g1Var.c(i4);
            iB2 += g0.b((jC2 >> 63) ^ (jC2 + jC2));
        }
        this.f10804a.w(iB2);
        while (i2 < g1Var.size()) {
            g0 g0Var4 = this.f10804a;
            long jC3 = g1Var.c(i2);
            g0Var4.y((jC3 >> 63) ^ (jC3 + jC3));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void H(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof i0)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f10804a.l(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            this.f10804a.u(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Double) list.get(i4)).doubleValue();
                i3 += 8;
            }
            this.f10804a.w(i3);
            while (i2 < list.size()) {
                this.f10804a.m(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        i0 i0Var = (i0) list;
        if (!z) {
            while (i2 < i0Var.size()) {
                this.f10804a.l(i, Double.doubleToRawLongBits(i0Var.c(i2)));
                i2++;
            }
            return;
        }
        this.f10804a.u(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < i0Var.size(); i6++) {
            i0Var.c(i6);
            i5 += 8;
        }
        this.f10804a.w(i5);
        while (i2 < i0Var.size()) {
            this.f10804a.m(Double.doubleToRawLongBits(i0Var.c(i2)));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void I(int i, long j) throws IOException {
        this.f10804a.l(i, j);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void J(int i, List list) throws IOException {
        int i2 = 0;
        if (!(list instanceof h16)) {
            while (i2 < list.size()) {
                this.f10804a.t(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        h16 h16Var = (h16) list;
        while (i2 < list.size()) {
            Object objZza = h16Var.zza();
            if (objZza instanceof String) {
                this.f10804a.t(i, (String) objZza);
            } else {
                this.f10804a.i(i, (zzdf) objZza);
            }
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void K(int i, long j) throws IOException {
        this.f10804a.x(i, j);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void a(int i, List list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.f10804a.i(i, (zzdf) list.get(i2));
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void b(int i, String str) throws IOException {
        this.f10804a.t(i, str);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void c(int i, boolean z) throws IOException {
        this.f10804a.h(i, z);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void d(int i, Object obj, a2 a2Var) throws IOException {
        this.f10804a.q(i, (p26) obj, a2Var);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void e(int i, long j) throws IOException {
        this.f10804a.x(i, j);
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void f(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof z)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f10804a.h(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            this.f10804a.u(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Boolean) list.get(i4)).booleanValue();
                i3++;
            }
            this.f10804a.w(i3);
            while (i2 < list.size()) {
                this.f10804a.g(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        z zVar = (z) list;
        if (!z) {
            while (i2 < zVar.size()) {
                this.f10804a.h(i, zVar.e(i2));
                i2++;
            }
            return;
        }
        this.f10804a.u(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zVar.size(); i6++) {
            zVar.e(i6);
            i5++;
        }
        this.f10804a.w(i5);
        while (i2 < zVar.size()) {
            this.f10804a.g(zVar.e(i2) ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void g(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof g1)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f10804a.l(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            this.f10804a.u(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).longValue();
                i3 += 8;
            }
            this.f10804a.w(i3);
            while (i2 < list.size()) {
                this.f10804a.m(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        g1 g1Var = (g1) list;
        if (!z) {
            while (i2 < g1Var.size()) {
                this.f10804a.l(i, g1Var.c(i2));
                i2++;
            }
            return;
        }
        this.f10804a.u(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < g1Var.size(); i6++) {
            g1Var.c(i6);
            i5 += 8;
        }
        this.f10804a.w(i5);
        while (i2 < g1Var.size()) {
            this.f10804a.m(g1Var.c(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void h(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof y0)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f10804a.n(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.f10804a.u(i, 2);
            int iB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iB += g0.b(((Integer) list.get(i3)).intValue());
            }
            this.f10804a.w(iB);
            while (i2 < list.size()) {
                this.f10804a.o(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        y0 y0Var = (y0) list;
        if (!z) {
            while (i2 < y0Var.size()) {
                this.f10804a.n(i, y0Var.c(i2));
                i2++;
            }
            return;
        }
        this.f10804a.u(i, 2);
        int iB2 = 0;
        for (int i4 = 0; i4 < y0Var.size(); i4++) {
            iB2 += g0.b(y0Var.c(i4));
        }
        this.f10804a.w(iB2);
        while (i2 < y0Var.size()) {
            this.f10804a.o(y0Var.c(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void i(int i, int i2) throws IOException {
        this.f10804a.n(i, i2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void j(int i, zzdf zzdfVar) throws IOException {
        this.f10804a.i(i, zzdfVar);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void k(int i, double d) throws IOException {
        this.f10804a.l(i, Double.doubleToRawLongBits(d));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void l(int i, long j) throws IOException {
        this.f10804a.x(i, (j >> 63) ^ (j + j));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void m(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof g1)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f10804a.x(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            this.f10804a.u(i, 2);
            int iB = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iB += g0.b(((Long) list.get(i3)).longValue());
            }
            this.f10804a.w(iB);
            while (i2 < list.size()) {
                this.f10804a.y(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        g1 g1Var = (g1) list;
        if (!z) {
            while (i2 < g1Var.size()) {
                this.f10804a.x(i, g1Var.c(i2));
                i2++;
            }
            return;
        }
        this.f10804a.u(i, 2);
        int iB2 = 0;
        for (int i4 = 0; i4 < g1Var.size(); i4++) {
            iB2 += g0.b(g1Var.c(i4));
        }
        this.f10804a.w(iB2);
        while (i2 < g1Var.size()) {
            this.f10804a.y(g1Var.c(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void n(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof g1)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f10804a.l(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            this.f10804a.u(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).longValue();
                i3 += 8;
            }
            this.f10804a.w(i3);
            while (i2 < list.size()) {
                this.f10804a.m(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        g1 g1Var = (g1) list;
        if (!z) {
            while (i2 < g1Var.size()) {
                this.f10804a.l(i, g1Var.c(i2));
                i2++;
            }
            return;
        }
        this.f10804a.u(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < g1Var.size(); i6++) {
            g1Var.c(i6);
            i5 += 8;
        }
        this.f10804a.w(i5);
        while (i2 < g1Var.size()) {
            this.f10804a.m(g1Var.c(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void o(int i, int i2) throws IOException {
        this.f10804a.j(i, i2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void p(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof p0)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f10804a.j(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            this.f10804a.u(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Float) list.get(i4)).floatValue();
                i3 += 4;
            }
            this.f10804a.w(i3);
            while (i2 < list.size()) {
                this.f10804a.k(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        p0 p0Var = (p0) list;
        if (!z) {
            while (i2 < p0Var.size()) {
                this.f10804a.j(i, Float.floatToRawIntBits(p0Var.c(i2)));
                i2++;
            }
            return;
        }
        this.f10804a.u(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < p0Var.size(); i6++) {
            p0Var.c(i6);
            i5 += 4;
        }
        this.f10804a.w(i5);
        while (i2 < p0Var.size()) {
            this.f10804a.k(Float.floatToRawIntBits(p0Var.c(i2)));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void q(int i, int i2) throws IOException {
        this.f10804a.v(i, (i2 >> 31) ^ (i2 + i2));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    @Deprecated
    public final void r(int i) throws IOException {
        this.f10804a.u(i, 4);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    @Deprecated
    public final void s(int i) throws IOException {
        this.f10804a.u(i, 3);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void t(int i, int i2) throws IOException {
        this.f10804a.v(i, i2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void u(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof y0)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f10804a.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.f10804a.u(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).intValue();
                i3 += 4;
            }
            this.f10804a.w(i3);
            while (i2 < list.size()) {
                this.f10804a.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        y0 y0Var = (y0) list;
        if (!z) {
            while (i2 < y0Var.size()) {
                this.f10804a.j(i, y0Var.c(i2));
                i2++;
            }
            return;
        }
        this.f10804a.u(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < y0Var.size(); i6++) {
            y0Var.c(i6);
            i5 += 4;
        }
        this.f10804a.w(i5);
        while (i2 < y0Var.size()) {
            this.f10804a.k(y0Var.c(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void v(int i, int i2) throws IOException {
        this.f10804a.j(i, i2);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void w(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof y0)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f10804a.v(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.f10804a.u(i, 2);
            int iA = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iA += g0.a(((Integer) list.get(i3)).intValue());
            }
            this.f10804a.w(iA);
            while (i2 < list.size()) {
                this.f10804a.w(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        y0 y0Var = (y0) list;
        if (!z) {
            while (i2 < y0Var.size()) {
                this.f10804a.v(i, y0Var.c(i2));
                i2++;
            }
            return;
        }
        this.f10804a.u(i, 2);
        int iA2 = 0;
        for (int i4 = 0; i4 < y0Var.size(); i4++) {
            iA2 += g0.a(y0Var.c(i4));
        }
        this.f10804a.w(iA2);
        while (i2 < y0Var.size()) {
            this.f10804a.w(y0Var.c(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void x(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof y0)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.f10804a.j(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            this.f10804a.u(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).intValue();
                i3 += 4;
            }
            this.f10804a.w(i3);
            while (i2 < list.size()) {
                this.f10804a.k(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        y0 y0Var = (y0) list;
        if (!z) {
            while (i2 < y0Var.size()) {
                this.f10804a.j(i, y0Var.c(i2));
                i2++;
            }
            return;
        }
        this.f10804a.u(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < y0Var.size(); i6++) {
            y0Var.c(i6);
            i5 += 4;
        }
        this.f10804a.w(i5);
        while (i2 < y0Var.size()) {
            this.f10804a.k(y0Var.c(i2));
            i2++;
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void y(int i, long j) throws IOException {
        this.f10804a.l(i, j);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x2
    public final void z(int i, int i2) throws IOException {
        this.f10804a.n(i, i2);
    }
}
