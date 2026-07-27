package defpackage;

import androidx.annotation.CallSuper;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.h2;
import com.google.android.exoplayer2.source.o;

/* JADX INFO: loaded from: classes3.dex */
public abstract class kz3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private a f23762a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private xj f23763b;

    public interface a {
        void a();
    }

    protected final xj a() {
        return (xj) mf.i(this.f23763b);
    }

    @CallSuper
    public void b(a aVar, xj xjVar) {
        this.f23762a = aVar;
        this.f23763b = xjVar;
    }

    protected final void c() {
        a aVar = this.f23762a;
        if (aVar != null) {
            aVar.a();
        }
    }

    public boolean d() {
        return false;
    }

    public abstract void e(@Nullable Object obj);

    @CallSuper
    public void f() {
        this.f23762a = null;
        this.f23763b = null;
    }

    public abstract lz3 g(x53[] x53VarArr, zy3 zy3Var, o.b bVar, h2 h2Var) throws ExoPlaybackException;

    public void h(com.google.android.exoplayer2.audio.a aVar) {
    }
}
