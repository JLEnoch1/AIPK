package com.baidu.platform.comapi.map.d0;

import android.view.MotionEvent;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0116a f5910a = new C0116a(new b(0.0d, 0.0d), new b(1.0d, 0.0d));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0116a f5911b = new C0116a(new b(0.0d, 0.0d), new b(0.0d, 1.0d));

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0116a f5912c = new C0116a(new b(0.0d, 1.0d), new b(0.0d, 0.0d));

    /* JADX INFO: renamed from: com.baidu.platform.comapi.map.d0.a$a, reason: collision with other inner class name */
    public static class C0116a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public b f5913a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public b f5914b;

        public C0116a(b bVar, b bVar2) {
            this.f5913a = bVar;
            this.f5914b = bVar2;
        }

        public b a() {
            b bVar = this.f5913a;
            double d = bVar.f5915a;
            b bVar2 = this.f5914b;
            return new b((d + bVar2.f5915a) / 2.0d, (bVar.f5916b + bVar2.f5916b) / 2.0d);
        }

        public double b() {
            b bVar = this.f5913a;
            double d = bVar.f5915a;
            b bVar2 = this.f5914b;
            double d2 = d - bVar2.f5915a;
            double d3 = bVar.f5916b - bVar2.f5916b;
            return Math.sqrt((d2 * d2) + (d3 * d3));
        }

        public d c() {
            b bVar = this.f5914b;
            double d = bVar.f5915a;
            b bVar2 = this.f5913a;
            return new d(d - bVar2.f5915a, bVar.f5916b - bVar2.f5916b);
        }

        public String toString() {
            return C0116a.class.getSimpleName() + "  a : " + this.f5913a.toString() + " b : " + this.f5914b.toString();
        }

        public static C0116a a(MotionEvent motionEvent) {
            return new C0116a(new b(motionEvent.getX(0), motionEvent.getY(0)), new b(motionEvent.getX(1), motionEvent.getY(1)));
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public double f5915a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public double f5916b;

        public b(double d, double d2) {
            this.f5915a = d;
            this.f5916b = d2;
        }

        public String toString() {
            return b.class.getSimpleName() + " x : " + this.f5915a + " y : " + this.f5916b;
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final double f5917a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final double f5918b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d f5919c;

        public c(C0116a c0116a, C0116a c0116a2) {
            this.f5919c = new d(c0116a.a(), c0116a2.a());
            this.f5918b = c0116a2.b() / c0116a.b();
            this.f5917a = d.a(c0116a.c(), c0116a2.c());
        }

        public String toString() {
            return c.class.getSimpleName() + " rotate : " + this.f5917a + " scale : " + (this.f5918b * 100.0d) + " move : " + this.f5919c.toString();
        }
    }

    public static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public double f5920a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public double f5921b;

        public d(double d, double d2) {
            this.f5920a = d;
            this.f5921b = d2;
        }

        public static double a(d dVar, d dVar2) {
            double dAtan2 = Math.atan2(dVar.f5921b, dVar.f5920a) - Math.atan2(dVar2.f5921b, dVar2.f5920a);
            if (dAtan2 > 3.141592653589793d) {
                dAtan2 -= 6.283185307179586d;
            } else if (dAtan2 < -3.141592653589793d) {
                dAtan2 += 6.283185307179586d;
            }
            return (dAtan2 * 180.0d) / 3.141592653589793d;
        }

        public String toString() {
            return d.class.getSimpleName() + " x : " + this.f5920a + " y : " + this.f5921b;
        }

        public d(b bVar, b bVar2) {
            this.f5920a = bVar2.f5915a - bVar.f5915a;
            this.f5921b = bVar2.f5916b - bVar.f5916b;
        }
    }
}
