package com.baidu.mapapi.map;

/* JADX INFO: loaded from: classes.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f4912a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f4913b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f4914c;
    public final double d;
    public final double e;
    public final double f;

    public c(double d, double d2, double d3, double d4) {
        this.f4912a = d;
        this.f4913b = d3;
        this.f4914c = d2;
        this.d = d4;
        this.e = (d + d2) / 2.0d;
        this.f = (d3 + d4) / 2.0d;
    }

    public boolean a(double d, double d2) {
        return this.f4912a <= d && d <= this.f4914c && this.f4913b <= d2 && d2 <= this.d;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("minX: " + this.f4912a);
        sb.append(" minY: " + this.f4913b);
        sb.append(" maxX: " + this.f4914c);
        sb.append(" maxY: " + this.d);
        sb.append(" midX: " + this.e);
        sb.append(" midY: " + this.f);
        return sb.toString();
    }
}
