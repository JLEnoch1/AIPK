package defpackage;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.a;
import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public abstract class rk implements x70 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f25936a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ArrayList<xz3> f25937b = new ArrayList<>(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f25938c;

    @Nullable
    private a d;

    protected rk(boolean z) {
        this.f25936a = z;
    }

    @Override // defpackage.x70
    public /* synthetic */ Map d() {
        return w70.a(this);
    }

    @Override // defpackage.x70
    public final void g(xz3 xz3Var) {
        mf.e(xz3Var);
        if (this.f25937b.contains(xz3Var)) {
            return;
        }
        this.f25937b.add(xz3Var);
        this.f25938c++;
    }

    protected final void p(int i) {
        a aVar = (a) p54.j(this.d);
        for (int i2 = 0; i2 < this.f25938c; i2++) {
            this.f25937b.get(i2).g(this, aVar, this.f25936a, i);
        }
    }

    protected final void q() {
        a aVar = (a) p54.j(this.d);
        for (int i = 0; i < this.f25938c; i++) {
            this.f25937b.get(i).e(this, aVar, this.f25936a);
        }
        this.d = null;
    }

    protected final void r(a aVar) {
        for (int i = 0; i < this.f25938c; i++) {
            this.f25937b.get(i).a(this, aVar, this.f25936a);
        }
    }

    protected final void s(a aVar) {
        this.d = aVar;
        for (int i = 0; i < this.f25938c; i++) {
            this.f25937b.get(i).f(this, aVar, this.f25936a);
        }
    }
}
