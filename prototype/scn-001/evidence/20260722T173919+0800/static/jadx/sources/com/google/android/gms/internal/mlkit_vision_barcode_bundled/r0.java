package com.google.android.gms.internal.mlkit_vision_barcode_bundled;

/* JADX INFO: loaded from: classes3.dex */
final class r0 implements n1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final r0 f10846a = new r0();

    private r0() {
    }

    public static r0 c() {
        return f10846a;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.n1
    public final m1 a(Class cls) {
        if (!x0.class.isAssignableFrom(cls)) {
            throw new IllegalArgumentException("Unsupported message type: ".concat(cls.getName()));
        }
        try {
            return (m1) x0.n(cls.asSubclass(x0.class)).F(3, null, null);
        } catch (Exception e) {
            throw new RuntimeException("Unable to get message info for ".concat(cls.getName()), e);
        }
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.n1
    public final boolean b(Class cls) {
        return x0.class.isAssignableFrom(cls);
    }
}
