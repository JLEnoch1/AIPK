package androidx.core.graphics;

import android.graphics.Point;
import android.graphics.PointF;
import defpackage.pn1;

/* JADX INFO: loaded from: classes.dex */
public final class PointKt {
    public static final int component1(Point point) {
        pn1.f(point, "<this>");
        return point.x;
    }

    public static final int component2(Point point) {
        pn1.f(point, "<this>");
        return point.y;
    }

    public static final Point div(Point point, float f) {
        pn1.f(point, "<this>");
        return new Point(Math.round(point.x / f), Math.round(point.y / f));
    }

    public static final Point minus(Point point, Point point2) {
        pn1.f(point, "<this>");
        pn1.f(point2, "p");
        Point point3 = new Point(point.x, point.y);
        point3.offset(-point2.x, -point2.y);
        return point3;
    }

    public static final Point plus(Point point, Point point2) {
        pn1.f(point, "<this>");
        pn1.f(point2, "p");
        Point point3 = new Point(point.x, point.y);
        point3.offset(point2.x, point2.y);
        return point3;
    }

    public static final Point times(Point point, float f) {
        pn1.f(point, "<this>");
        return new Point(Math.round(point.x * f), Math.round(point.y * f));
    }

    public static final Point toPoint(PointF pointF) {
        pn1.f(pointF, "<this>");
        return new Point((int) pointF.x, (int) pointF.y);
    }

    public static final PointF toPointF(Point point) {
        pn1.f(point, "<this>");
        return new PointF(point);
    }

    public static final Point unaryMinus(Point point) {
        pn1.f(point, "<this>");
        return new Point(-point.x, -point.y);
    }

    public static final float component1(PointF pointF) {
        pn1.f(pointF, "<this>");
        return pointF.x;
    }

    public static final float component2(PointF pointF) {
        pn1.f(pointF, "<this>");
        return pointF.y;
    }

    public static final PointF div(PointF pointF, float f) {
        pn1.f(pointF, "<this>");
        return new PointF(pointF.x / f, pointF.y / f);
    }

    public static final PointF times(PointF pointF, float f) {
        pn1.f(pointF, "<this>");
        return new PointF(pointF.x * f, pointF.y * f);
    }

    public static final PointF unaryMinus(PointF pointF) {
        pn1.f(pointF, "<this>");
        return new PointF(-pointF.x, -pointF.y);
    }

    public static final PointF minus(PointF pointF, PointF pointF2) {
        pn1.f(pointF, "<this>");
        pn1.f(pointF2, "p");
        PointF pointF3 = new PointF(pointF.x, pointF.y);
        pointF3.offset(-pointF2.x, -pointF2.y);
        return pointF3;
    }

    public static final PointF plus(PointF pointF, PointF pointF2) {
        pn1.f(pointF, "<this>");
        pn1.f(pointF2, "p");
        PointF pointF3 = new PointF(pointF.x, pointF.y);
        pointF3.offset(pointF2.x, pointF2.y);
        return pointF3;
    }

    public static final Point minus(Point point, int i) {
        pn1.f(point, "<this>");
        Point point2 = new Point(point.x, point.y);
        int i2 = -i;
        point2.offset(i2, i2);
        return point2;
    }

    public static final Point plus(Point point, int i) {
        pn1.f(point, "<this>");
        Point point2 = new Point(point.x, point.y);
        point2.offset(i, i);
        return point2;
    }

    public static final PointF minus(PointF pointF, float f) {
        pn1.f(pointF, "<this>");
        PointF pointF2 = new PointF(pointF.x, pointF.y);
        float f2 = -f;
        pointF2.offset(f2, f2);
        return pointF2;
    }

    public static final PointF plus(PointF pointF, float f) {
        pn1.f(pointF, "<this>");
        PointF pointF2 = new PointF(pointF.x, pointF.y);
        pointF2.offset(f, f);
        return pointF2;
    }
}
