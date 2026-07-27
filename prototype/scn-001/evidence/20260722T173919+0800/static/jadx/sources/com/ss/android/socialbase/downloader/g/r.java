package com.ss.android.socialbase.downloader.g;

/* JADX INFO: loaded from: classes5.dex */
class r {
    private double cw = -1.0d;
    private final double j;
    private int r;
    private final int xt;

    public r(double d) {
        this.j = d;
        this.xt = d == 0.0d ? Integer.MAX_VALUE : (int) Math.ceil(1.0d / d);
    }

    public void j(double d) {
        double d2 = 1.0d - this.j;
        int i = this.r;
        if (i > this.xt) {
            this.cw = Math.exp((d2 * Math.log(this.cw)) + (this.j * Math.log(d)));
        } else if (i > 0) {
            double d3 = (d2 * ((double) i)) / (((double) i) + 1.0d);
            this.cw = Math.exp((d3 * Math.log(this.cw)) + ((1.0d - d3) * Math.log(d)));
        } else {
            this.cw = d;
        }
        this.r++;
    }

    public double j() {
        return this.cw;
    }
}
