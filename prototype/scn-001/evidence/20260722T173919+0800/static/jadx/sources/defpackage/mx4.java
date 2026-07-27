package defpackage;

import android.view.SurfaceHolder;

/* JADX INFO: loaded from: classes5.dex */
public class mx4 implements SurfaceHolder.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c45 f24432a;

    public mx4(c45 c45Var) {
        this.f24432a = c45Var;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        c45.d(this.f24432a, surfaceHolder);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        c45.d(this.f24432a, null);
    }
}
