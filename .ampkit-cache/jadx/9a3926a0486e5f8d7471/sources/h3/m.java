package h3;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.RectF;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f10952a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f10953b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float f10954c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f10955d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f10956e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public float f10957f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final List f10958g = new ArrayList();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List f10959h = new ArrayList();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f10960i;

    class a extends g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ List f10961b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ Matrix f10962c;

        a(List list, Matrix matrix) {
            this.f10961b = list;
            this.f10962c = matrix;
        }

        @Override // h3.m.g
        public void a(Matrix matrix, g3.a aVar, int i6, Canvas canvas) {
            Iterator it = this.f10961b.iterator();
            while (it.hasNext()) {
                ((g) it.next()).a(this.f10962c, aVar, i6, canvas);
            }
        }
    }

    static class b extends g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d f10964b;

        public b(d dVar) {
            this.f10964b = dVar;
        }

        @Override // h3.m.g
        public void a(Matrix matrix, g3.a aVar, int i6, Canvas canvas) {
            aVar.a(canvas, matrix, new RectF(this.f10964b.k(), this.f10964b.o(), this.f10964b.l(), this.f10964b.j()), i6, this.f10964b.m(), this.f10964b.n());
        }
    }

    static class c extends g {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final e f10965b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final float f10966c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final float f10967d;

        public c(e eVar, float f6, float f7) {
            this.f10965b = eVar;
            this.f10966c = f6;
            this.f10967d = f7;
        }

        @Override // h3.m.g
        public void a(Matrix matrix, g3.a aVar, int i6, Canvas canvas) {
            RectF rectF = new RectF(0.0f, 0.0f, (float) Math.hypot(this.f10965b.f10976c - this.f10967d, this.f10965b.f10975b - this.f10966c), 0.0f);
            Matrix matrix2 = new Matrix(matrix);
            matrix2.preTranslate(this.f10966c, this.f10967d);
            matrix2.preRotate(c());
            aVar.b(canvas, matrix2, rectF, i6);
        }

        float c() {
            return (float) Math.toDegrees(Math.atan((this.f10965b.f10976c - this.f10967d) / (this.f10965b.f10975b - this.f10966c)));
        }
    }

    public static class d extends f {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final RectF f10968h = new RectF();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public float f10969b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public float f10970c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public float f10971d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public float f10972e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public float f10973f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public float f10974g;

        public d(float f6, float f7, float f8, float f9) {
            q(f6);
            u(f7);
            r(f8);
            p(f9);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float j() {
            return this.f10972e;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float k() {
            return this.f10969b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float l() {
            return this.f10971d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float m() {
            return this.f10973f;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float n() {
            return this.f10974g;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public float o() {
            return this.f10970c;
        }

        private void p(float f6) {
            this.f10972e = f6;
        }

        private void q(float f6) {
            this.f10969b = f6;
        }

        private void r(float f6) {
            this.f10971d = f6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void s(float f6) {
            this.f10973f = f6;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void t(float f6) {
            this.f10974g = f6;
        }

        private void u(float f6) {
            this.f10970c = f6;
        }

        @Override // h3.m.f
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f10977a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            RectF rectF = f10968h;
            rectF.set(k(), o(), l(), j());
            path.arcTo(rectF, m(), n(), false);
            path.transform(matrix);
        }
    }

    public static class e extends f {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f10975b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private float f10976c;

        @Override // h3.m.f
        public void a(Matrix matrix, Path path) {
            Matrix matrix2 = this.f10977a;
            matrix.invert(matrix2);
            path.transform(matrix2);
            path.lineTo(this.f10975b, this.f10976c);
            path.transform(matrix);
        }
    }

    public static abstract class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        protected final Matrix f10977a = new Matrix();

        public abstract void a(Matrix matrix, Path path);
    }

    static abstract class g {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Matrix f10978a = new Matrix();

        g() {
        }

        public abstract void a(Matrix matrix, g3.a aVar, int i6, Canvas canvas);

        public final void b(g3.a aVar, int i6, Canvas canvas) {
            a(f10978a, aVar, i6, canvas);
        }
    }

    public m() {
        n(0.0f, 0.0f);
    }

    private void b(float f6) {
        if (g() == f6) {
            return;
        }
        float fG = ((f6 - g()) + 360.0f) % 360.0f;
        if (fG > 180.0f) {
            return;
        }
        d dVar = new d(i(), j(), i(), j());
        dVar.s(g());
        dVar.t(fG);
        this.f10959h.add(new b(dVar));
        p(f6);
    }

    private void c(g gVar, float f6, float f7) {
        b(f6);
        this.f10959h.add(gVar);
        p(f7);
    }

    private float g() {
        return this.f10956e;
    }

    private float h() {
        return this.f10957f;
    }

    private void p(float f6) {
        this.f10956e = f6;
    }

    private void q(float f6) {
        this.f10957f = f6;
    }

    private void r(float f6) {
        this.f10954c = f6;
    }

    private void s(float f6) {
        this.f10955d = f6;
    }

    private void t(float f6) {
        this.f10952a = f6;
    }

    private void u(float f6) {
        this.f10953b = f6;
    }

    public void a(float f6, float f7, float f8, float f9, float f10, float f11) {
        d dVar = new d(f6, f7, f8, f9);
        dVar.s(f10);
        dVar.t(f11);
        this.f10958g.add(dVar);
        b bVar = new b(dVar);
        float f12 = f10 + f11;
        boolean z5 = f11 < 0.0f;
        if (z5) {
            f10 = (f10 + 180.0f) % 360.0f;
        }
        c(bVar, f10, z5 ? (180.0f + f12) % 360.0f : f12);
        double d6 = f12;
        r(((f6 + f8) * 0.5f) + (((f8 - f6) / 2.0f) * ((float) Math.cos(Math.toRadians(d6)))));
        s(((f7 + f9) * 0.5f) + (((f9 - f7) / 2.0f) * ((float) Math.sin(Math.toRadians(d6)))));
    }

    public void d(Matrix matrix, Path path) {
        int size = this.f10958g.size();
        for (int i6 = 0; i6 < size; i6++) {
            ((f) this.f10958g.get(i6)).a(matrix, path);
        }
    }

    boolean e() {
        return this.f10960i;
    }

    g f(Matrix matrix) {
        b(h());
        return new a(new ArrayList(this.f10959h), new Matrix(matrix));
    }

    float i() {
        return this.f10954c;
    }

    float j() {
        return this.f10955d;
    }

    float k() {
        return this.f10952a;
    }

    float l() {
        return this.f10953b;
    }

    public void m(float f6, float f7) {
        e eVar = new e();
        eVar.f10975b = f6;
        eVar.f10976c = f7;
        this.f10958g.add(eVar);
        c cVar = new c(eVar, i(), j());
        c(cVar, cVar.c() + 270.0f, cVar.c() + 270.0f);
        r(f6);
        s(f7);
    }

    public void n(float f6, float f7) {
        o(f6, f7, 270.0f, 0.0f);
    }

    public void o(float f6, float f7, float f8, float f9) {
        t(f6);
        u(f7);
        r(f6);
        s(f7);
        p(f8);
        q((f8 + f9) % 360.0f);
        this.f10958g.clear();
        this.f10959h.clear();
        this.f10960i = false;
    }
}
