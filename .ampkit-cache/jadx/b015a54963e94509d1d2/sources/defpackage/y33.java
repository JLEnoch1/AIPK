package defpackage;

/* JADX INFO: loaded from: classes5.dex */
class y33 {
    public static final void a(boolean z, Number number) {
        pn1.f(number, "step");
        if (z) {
            return;
        }
        throw new IllegalArgumentException("Step must be positive, was: " + number + '.');
    }
}
