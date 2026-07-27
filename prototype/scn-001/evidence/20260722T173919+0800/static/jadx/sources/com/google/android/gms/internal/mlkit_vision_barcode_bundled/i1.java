package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: loaded from: classes3.dex */
final class i1 implements n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final n1[] f10811a;

    i1(n1... n1VarArr) {
        this.f10811a = n1VarArr;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.n1
    public final m1 a(Class cls) {
        for (int i = 0; i < 2; i++) {
            n1 n1Var = this.f10811a[i];
            if (n1Var.b(cls)) {
                return n1Var.a(cls);
            }
        }
        throw new UnsupportedOperationException("No factory is available for message type: ".concat(cls.getName()));
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.n1
    public final boolean b(Class cls) {
        for (int i = 0; i < 2; i++) {
            if (this.f10811a[i].b(cls)) {
                return true;
            }
        }
        return false;
    }
}
