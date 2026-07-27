package defpackage;

/* JADX INFO: loaded from: classes3.dex */
final class uw6 extends xw6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final float f26921a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final float f26922b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final float f26923c;
    private final float d;

    uw6(float f, float f2, float f3, float f4, float f5) {
        this.f26921a = f;
        this.f26922b = f2;
        this.f26923c = f3;
        this.d = f4;
    }

    @Override // defpackage.xw6
    final float a() {
        return 0.0f;
    }

    @Override // defpackage.xw6
    final float b() {
        return this.f26923c;
    }

    @Override // defpackage.xw6
    final float c() {
        return this.f26921a;
    }

    @Override // defpackage.xw6
    final float d() {
        return this.d;
    }

    @Override // defpackage.xw6
    final float e() {
        return this.f26922b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof xw6) {
            xw6 xw6Var = (xw6) obj;
            if (Float.floatToIntBits(this.f26921a) == Float.floatToIntBits(xw6Var.c()) && Float.floatToIntBits(this.f26922b) == Float.floatToIntBits(xw6Var.e()) && Float.floatToIntBits(this.f26923c) == Float.floatToIntBits(xw6Var.b()) && Float.floatToIntBits(this.d) == Float.floatToIntBits(xw6Var.d())) {
                int iFloatToIntBits = Float.floatToIntBits(0.0f);
                xw6Var.a();
                if (iFloatToIntBits == Float.floatToIntBits(0.0f)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((((((Float.floatToIntBits(this.f26921a) ^ 1000003) * 1000003) ^ Float.floatToIntBits(this.f26922b)) * 1000003) ^ Float.floatToIntBits(this.f26923c)) * 1000003) ^ Float.floatToIntBits(this.d)) * 1000003) ^ Float.floatToIntBits(0.0f);
    }

    public final String toString() {
        return "PredictedArea{xMin=" + this.f26921a + ", yMin=" + this.f26922b + ", xMax=" + this.f26923c + ", yMax=" + this.d + ", confidenceScore=0.0}";
    }
}
