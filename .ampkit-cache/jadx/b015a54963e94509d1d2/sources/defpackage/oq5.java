package defpackage;

import com.google.android.gms.internal.mlkit_vision_common.zzah;

/* JADX INFO: loaded from: classes3.dex */
final class oq5 implements jr5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f24910a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zzah f24911b;

    oq5(int i, zzah zzahVar) {
        this.f24910a = i;
        this.f24911b = zzahVar;
    }

    @Override // java.lang.annotation.Annotation
    public final Class annotationType() {
        return jr5.class;
    }

    @Override // java.lang.annotation.Annotation
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jr5)) {
            return false;
        }
        jr5 jr5Var = (jr5) obj;
        return this.f24910a == jr5Var.zza() && this.f24911b.equals(jr5Var.zzb());
    }

    @Override // java.lang.annotation.Annotation
    public final int hashCode() {
        return (this.f24910a ^ 14552422) + (this.f24911b.hashCode() ^ 2041407134);
    }

    @Override // java.lang.annotation.Annotation
    public final String toString() {
        return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.f24910a + "intEncoding=" + this.f24911b + ')';
    }

    @Override // defpackage.jr5
    public final int zza() {
        return this.f24910a;
    }

    @Override // defpackage.jr5
    public final zzah zzb() {
        return this.f24911b;
    }
}
