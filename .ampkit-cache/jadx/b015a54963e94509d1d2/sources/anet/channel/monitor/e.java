package anet.channel.monitor;

/* JADX INFO: loaded from: classes.dex */
class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double f1619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f1620c;
    private double d;
    private double e;
    private double f;
    private double g;
    private double h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f1618a = 0;
    private double i = 0.0d;
    private double j = 0.0d;
    private double k = 0.0d;

    e() {
    }

    public double a(double d, double d2) {
        char c2;
        double d3 = d / d2;
        if (d3 < 8.0d) {
            if (this.f1618a != 0) {
                return this.k;
            }
            this.k = d3;
            return d3;
        }
        long j = this.f1618a;
        if (j == 0) {
            this.i = d3;
            this.h = d3;
            this.d = d3 * 0.1d;
            this.f1620c = 0.02d * d3;
            this.e = 0.1d * d3 * d3;
        } else if (j == 1) {
            this.j = d3;
            this.h = d3;
        } else {
            double d4 = this.j;
            double d5 = d3 - d4;
            this.i = d4;
            this.j = d3;
            double d6 = d3 / 0.95d;
            this.f1619b = d6;
            this.g = d6 - (this.h * 0.95d);
            double dSqrt = Math.sqrt(this.d);
            double d7 = this.g;
            if (d7 >= 4.0d * dSqrt) {
                this.g = (d7 * 0.75d) + (dSqrt * 2.0d);
                c2 = 1;
            } else if (d7 <= (-4.0d) * dSqrt) {
                this.g = (dSqrt * (-1.0d)) + (d7 * 0.75d);
                c2 = 2;
            } else {
                c2 = 0;
            }
            double d8 = this.d * 1.05d;
            double d9 = this.g;
            double dMin = Math.min(Math.max(Math.abs(d8 - ((0.0025d * d9) * d9)), this.d * 0.8d), this.d * 1.25d);
            this.d = dMin;
            double d10 = this.e;
            double d11 = d10 / ((0.9025d * d10) + dMin);
            this.f = d11;
            double d12 = this.h + (1.0526315789473684d * d5) + (d11 * this.g);
            this.h = d12;
            if (c2 == 1) {
                this.h = Math.min(d12, this.f1619b);
            } else if (c2 == 2) {
                this.h = Math.max(d12, this.f1619b);
            }
            this.e = (1.0d - (0.95d * this.f)) * (this.e + this.f1620c);
        }
        double d13 = this.h;
        if (d13 < 0.0d) {
            double d14 = this.j * 0.7d;
            this.k = d14;
            this.h = d14;
        } else {
            this.k = d13;
        }
        return this.k;
    }

    public void a() {
        this.f1618a = 0L;
        this.k = 0.0d;
    }
}
