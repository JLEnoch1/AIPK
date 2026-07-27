package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes3.dex */
final class p2 extends q2 {
    p2(Unsafe unsafe) {
        super(unsafe);
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.q2
    public final double a(Object obj, long j) {
        return Double.longBitsToDouble(this.f10844a.getLong(obj, j));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.q2
    public final float b(Object obj, long j) {
        return Float.intBitsToFloat(this.f10844a.getInt(obj, j));
    }

    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.mlkit_vision_barcode_bundled.r2.n(java.lang.Object, long, boolean):void */
    /* JADX WARN: Failed to inline method: com.google.android.gms.internal.mlkit_vision_barcode_bundled.r2.o(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 'z' boolean)' in method call: com.google.android.gms.internal.mlkit_vision_barcode_bundled.r2.n(java.lang.Object, long, boolean):void */
    /* JADX WARN: Unknown register number '(r5v0 'z' boolean)' in method call: com.google.android.gms.internal.mlkit_vision_barcode_bundled.r2.o(java.lang.Object, long, boolean):void */
    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.q2
    public final void c(Object obj, long j, boolean z) {
        if (r2.h) {
            r2.n(obj, j, z);
        } else {
            r2.o(obj, j, z);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.q2
    public final void d(Object obj, long j, byte b2) {
        if (r2.h) {
            r2.d(obj, j, b2);
        } else {
            r2.e(obj, j, b2);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.q2
    public final void e(Object obj, long j, double d) {
        this.f10844a.putLong(obj, j, Double.doubleToLongBits(d));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.q2
    public final void f(Object obj, long j, float f) {
        this.f10844a.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.q2
    public final boolean g(Object obj, long j) {
        return r2.h ? r2.y(obj, j) : r2.z(obj, j);
    }
}
