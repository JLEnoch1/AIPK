package defpackage;

import android.graphics.Bitmap;
import javax.annotation.Nullable;
import javax.annotation.concurrent.GuardedBy;
import javax.annotation.concurrent.ThreadSafe;

/* JADX INFO: loaded from: classes3.dex */
@ThreadSafe
public class zx extends ux {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy
    private yx<Bitmap> f28804a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile Bitmap f28805b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final b33 f28806c;
    private final int d;
    private final int e;

    public zx(Bitmap bitmap, p73<Bitmap> p73Var, b33 b33Var, int i) {
        this(bitmap, p73Var, b33Var, i, 0);
    }

    private synchronized yx<Bitmap> A() {
        yx<Bitmap> yxVar;
        yxVar = this.f28804a;
        this.f28804a = null;
        this.f28805b = null;
        return yxVar;
    }

    private static int D(@Nullable Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getHeight();
    }

    private static int E(@Nullable Bitmap bitmap) {
        if (bitmap == null) {
            return 0;
        }
        return bitmap.getWidth();
    }

    public int F() {
        return this.e;
    }

    public int H() {
        return this.d;
    }

    public Bitmap I() {
        return this.f28805b;
    }

    @Override // defpackage.vx, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        yx<Bitmap> yxVarA = A();
        if (yxVarA != null) {
            yxVarA.close();
        }
    }

    @Override // defpackage.xi1
    public int getHeight() {
        int i;
        return (this.d % 180 != 0 || (i = this.e) == 5 || i == 7) ? E(this.f28805b) : D(this.f28805b);
    }

    @Override // defpackage.xi1
    public int getWidth() {
        int i;
        return (this.d % 180 != 0 || (i = this.e) == 5 || i == 7) ? D(this.f28805b) : E(this.f28805b);
    }

    @Override // defpackage.vx
    public b33 h() {
        return this.f28806c;
    }

    @Override // defpackage.vx
    public synchronized boolean isClosed() {
        return this.f28804a == null;
    }

    @Override // defpackage.vx
    public int q() {
        return go.e(this.f28805b);
    }

    public zx(Bitmap bitmap, p73<Bitmap> p73Var, b33 b33Var, int i, int i2) {
        this.f28805b = (Bitmap) kz2.g(bitmap);
        this.f28804a = yx.I(this.f28805b, (p73) kz2.g(p73Var));
        this.f28806c = b33Var;
        this.d = i;
        this.e = i2;
    }

    public zx(yx<Bitmap> yxVar, b33 b33Var, int i, int i2) {
        yx<Bitmap> yxVar2 = (yx) kz2.g(yxVar.q());
        this.f28804a = yxVar2;
        this.f28805b = yxVar2.A();
        this.f28806c = b33Var;
        this.d = i;
        this.e = i2;
    }
}
