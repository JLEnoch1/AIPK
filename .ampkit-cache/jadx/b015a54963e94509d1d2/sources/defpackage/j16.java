package defpackage;

import com.google.android.gms.internal.mlkit_vision_barcode.zzfd;

/* JADX INFO: loaded from: classes3.dex */
final class j16 implements y16 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f22925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zzfd f22926b;

    j16(int i, zzfd zzfdVar) {
        this.f22925a = i;
        this.f22926b = zzfdVar;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return y16.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y16)) {
            return false;
        }
        y16 y16Var = (y16) obj;
        return this.f22925a == y16Var.zza() && this.f22926b.equals(y16Var.zzb());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f22925a ^ 14552422) + (this.f22926b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f22925a + "intEncoding=" + this.f22926b + ')';
    }

    @Override // defpackage.y16
    public final int zza() {
        return this.f22925a;
    }

    @Override // defpackage.y16
    public final zzfd zzb() {
        return this.f22926b;
    }
}
