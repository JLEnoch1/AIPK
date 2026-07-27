package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes3.dex */
public class g02 implements yn {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected final wx2<Bitmap> f21412a = new bo();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f21413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f21414c;
    private final ay2 d;
    private int e;

    public g02(int i, int i2, ay2 ay2Var) {
        this.f21413b = i;
        this.f21414c = i2;
        this.d = ay2Var;
    }

    private Bitmap a(int i) {
        this.d.d(i);
        return Bitmap.createBitmap(1, i, Bitmap.Config.ALPHA_8);
    }

    private synchronized void d(int i) {
        Bitmap bitmapPop;
        while (this.e > i && (bitmapPop = this.f21412a.pop()) != null) {
            int iA = this.f21412a.a(bitmapPop);
            this.e -= iA;
            this.d.b(iA);
        }
    }

    @Override // defpackage.vx2
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public synchronized Bitmap get(int i) {
        int i2 = this.e;
        int i3 = this.f21413b;
        if (i2 > i3) {
            d(i3);
        }
        Bitmap bitmap = this.f21412a.get(i);
        if (bitmap == null) {
            return a(i);
        }
        int iA = this.f21412a.a(bitmap);
        this.e -= iA;
        this.d.e(iA);
        return bitmap;
    }

    @Override // defpackage.vx2, defpackage.p73
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public synchronized void release(Bitmap bitmap) {
        int iA = this.f21412a.a(bitmap);
        if (iA <= this.f21414c) {
            this.d.c(iA);
            this.f21412a.put(bitmap);
            this.e += iA;
        }
    }
}
