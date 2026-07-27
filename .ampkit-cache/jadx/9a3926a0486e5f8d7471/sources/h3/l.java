package h3;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;

/* JADX INFO: loaded from: classes.dex */
public class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final m[] f10934a = new m[4];

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Matrix[] f10935b = new Matrix[4];

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Matrix[] f10936c = new Matrix[4];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final PointF f10937d = new PointF();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Path f10938e = new Path();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Path f10939f = new Path();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final m f10940g = new m();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final float[] f10941h = new float[2];

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final float[] f10942i = new float[2];

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final Path f10943j = new Path();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Path f10944k = new Path();

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private boolean f10945l = true;

    private static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final l f10946a = new l();
    }

    public interface b {
        void a(m mVar, Matrix matrix, int i6);

        void b(m mVar, Matrix matrix, int i6);
    }

    static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final k f10947a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Path f10948b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final RectF f10949c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final b f10950d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final float f10951e;

        c(k kVar, float f6, RectF rectF, b bVar, Path path) {
            this.f10950d = bVar;
            this.f10947a = kVar;
            this.f10951e = f6;
            this.f10949c = rectF;
            this.f10948b = path;
        }
    }

    public l() {
        for (int i6 = 0; i6 < 4; i6++) {
            this.f10934a[i6] = new m();
            this.f10935b[i6] = new Matrix();
            this.f10936c[i6] = new Matrix();
        }
    }

    private float a(int i6) {
        return (i6 + 1) * 90;
    }

    private void b(c cVar, int i6) {
        this.f10941h[0] = this.f10934a[i6].k();
        this.f10941h[1] = this.f10934a[i6].l();
        this.f10935b[i6].mapPoints(this.f10941h);
        Path path = cVar.f10948b;
        float[] fArr = this.f10941h;
        if (i6 == 0) {
            path.moveTo(fArr[0], fArr[1]);
        } else {
            path.lineTo(fArr[0], fArr[1]);
        }
        this.f10934a[i6].d(this.f10935b[i6], cVar.f10948b);
        b bVar = cVar.f10950d;
        if (bVar != null) {
            bVar.b(this.f10934a[i6], this.f10935b[i6], i6);
        }
    }

    private void c(c cVar, int i6) {
        m mVar;
        Matrix matrix;
        Path path;
        int i7 = (i6 + 1) % 4;
        this.f10941h[0] = this.f10934a[i6].i();
        this.f10941h[1] = this.f10934a[i6].j();
        this.f10935b[i6].mapPoints(this.f10941h);
        this.f10942i[0] = this.f10934a[i7].k();
        this.f10942i[1] = this.f10934a[i7].l();
        this.f10935b[i7].mapPoints(this.f10942i);
        float f6 = this.f10941h[0];
        float[] fArr = this.f10942i;
        float fMax = Math.max(((float) Math.hypot(f6 - fArr[0], r1[1] - fArr[1])) - 0.001f, 0.0f);
        float fI = i(cVar.f10949c, i6);
        this.f10940g.n(0.0f, 0.0f);
        f fVarJ = j(i6, cVar.f10947a);
        fVarJ.b(fMax, fI, cVar.f10951e, this.f10940g);
        this.f10943j.reset();
        this.f10940g.d(this.f10936c[i6], this.f10943j);
        if (this.f10945l && (fVarJ.a() || l(this.f10943j, i6) || l(this.f10943j, i7))) {
            Path path2 = this.f10943j;
            path2.op(path2, this.f10939f, Path.Op.DIFFERENCE);
            this.f10941h[0] = this.f10940g.k();
            this.f10941h[1] = this.f10940g.l();
            this.f10936c[i6].mapPoints(this.f10941h);
            Path path3 = this.f10938e;
            float[] fArr2 = this.f10941h;
            path3.moveTo(fArr2[0], fArr2[1]);
            mVar = this.f10940g;
            matrix = this.f10936c[i6];
            path = this.f10938e;
        } else {
            mVar = this.f10940g;
            matrix = this.f10936c[i6];
            path = cVar.f10948b;
        }
        mVar.d(matrix, path);
        b bVar = cVar.f10950d;
        if (bVar != null) {
            bVar.a(this.f10940g, this.f10936c[i6], i6);
        }
    }

    private void f(int i6, RectF rectF, PointF pointF) {
        float f6;
        float f7;
        if (i6 == 1) {
            f6 = rectF.right;
        } else {
            if (i6 != 2) {
                f6 = i6 != 3 ? rectF.right : rectF.left;
                f7 = rectF.top;
                pointF.set(f6, f7);
            }
            f6 = rectF.left;
        }
        f7 = rectF.bottom;
        pointF.set(f6, f7);
    }

    private h3.c g(int i6, k kVar) {
        return i6 != 1 ? i6 != 2 ? i6 != 3 ? kVar.t() : kVar.r() : kVar.j() : kVar.l();
    }

    private d h(int i6, k kVar) {
        return i6 != 1 ? i6 != 2 ? i6 != 3 ? kVar.s() : kVar.q() : kVar.i() : kVar.k();
    }

    private float i(RectF rectF, int i6) {
        float fCenterX;
        float f6;
        float[] fArr = this.f10941h;
        m mVar = this.f10934a[i6];
        fArr[0] = mVar.f10954c;
        fArr[1] = mVar.f10955d;
        this.f10935b[i6].mapPoints(fArr);
        if (i6 == 1 || i6 == 3) {
            fCenterX = rectF.centerX();
            f6 = this.f10941h[0];
        } else {
            fCenterX = rectF.centerY();
            f6 = this.f10941h[1];
        }
        return Math.abs(fCenterX - f6);
    }

    private f j(int i6, k kVar) {
        return i6 != 1 ? i6 != 2 ? i6 != 3 ? kVar.o() : kVar.p() : kVar.n() : kVar.h();
    }

    public static l k() {
        return a.f10946a;
    }

    private boolean l(Path path, int i6) {
        this.f10944k.reset();
        this.f10934a[i6].d(this.f10935b[i6], this.f10944k);
        RectF rectF = new RectF();
        path.computeBounds(rectF, true);
        this.f10944k.computeBounds(rectF, true);
        path.op(this.f10944k, Path.Op.INTERSECT);
        path.computeBounds(rectF, true);
        if (rectF.isEmpty()) {
            return rectF.width() > 1.0f && rectF.height() > 1.0f;
        }
        return true;
    }

    private void m(c cVar, int i6) {
        h(i6, cVar.f10947a).b(this.f10934a[i6], 90.0f, cVar.f10951e, cVar.f10949c, g(i6, cVar.f10947a));
        float fA = a(i6);
        this.f10935b[i6].reset();
        f(i6, cVar.f10949c, this.f10937d);
        Matrix matrix = this.f10935b[i6];
        PointF pointF = this.f10937d;
        matrix.setTranslate(pointF.x, pointF.y);
        this.f10935b[i6].preRotate(fA);
    }

    private void n(int i6) {
        this.f10941h[0] = this.f10934a[i6].i();
        this.f10941h[1] = this.f10934a[i6].j();
        this.f10935b[i6].mapPoints(this.f10941h);
        float fA = a(i6);
        this.f10936c[i6].reset();
        Matrix matrix = this.f10936c[i6];
        float[] fArr = this.f10941h;
        matrix.setTranslate(fArr[0], fArr[1]);
        this.f10936c[i6].preRotate(fA);
    }

    public void d(k kVar, float f6, RectF rectF, Path path) {
        e(kVar, f6, rectF, null, path);
    }

    public void e(k kVar, float f6, RectF rectF, b bVar, Path path) {
        path.rewind();
        this.f10938e.rewind();
        this.f10939f.rewind();
        this.f10939f.addRect(rectF, Path.Direction.CW);
        c cVar = new c(kVar, f6, rectF, bVar, path);
        for (int i6 = 0; i6 < 4; i6++) {
            m(cVar, i6);
            n(i6);
        }
        for (int i7 = 0; i7 < 4; i7++) {
            b(cVar, i7);
            c(cVar, i7);
        }
        path.close();
        this.f10938e.close();
        if (this.f10938e.isEmpty()) {
            return;
        }
        path.op(this.f10938e, Path.Op.UNION);
    }
}
