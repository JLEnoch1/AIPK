package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes3.dex */
public class co implements b13<yx<vx>> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b13<yx<vx>> f3123a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3124b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f3125c;
    private final boolean d;

    private static class a extends oh0<yx<vx>, yx<vx>> {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f3126c;
        private final int d;

        a(w20<yx<vx>> w20Var, int i, int i2) {
            super(w20Var);
            this.f3126c = i;
            this.d = i2;
        }

        private void p(yx<vx> yxVar) {
            vx vxVarA;
            Bitmap bitmapI;
            int rowBytes;
            if (yxVar == null || !yxVar.E() || (vxVarA = yxVar.A()) == null || vxVarA.isClosed() || !(vxVarA instanceof zx) || (bitmapI = ((zx) vxVarA).I()) == null || (rowBytes = bitmapI.getRowBytes() * bitmapI.getHeight()) < this.f3126c || rowBytes > this.d) {
                return;
            }
            bitmapI.prepareToDraw();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.pk
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public void h(yx<vx> yxVar, int i) {
            p(yxVar);
            o().b(yxVar, i);
        }
    }

    public co(b13<yx<vx>> b13Var, int i, int i2, boolean z) {
        kz2.b(i <= i2);
        this.f3123a = (b13) kz2.g(b13Var);
        this.f3124b = i;
        this.f3125c = i2;
        this.d = z;
    }

    @Override // defpackage.b13
    public void a(w20<yx<vx>> w20Var, c13 c13Var) {
        if (!c13Var.d() || this.d) {
            this.f3123a.a(new a(w20Var, this.f3124b, this.f3125c), c13Var);
        } else {
            this.f3123a.a(w20Var, c13Var);
        }
    }
}
