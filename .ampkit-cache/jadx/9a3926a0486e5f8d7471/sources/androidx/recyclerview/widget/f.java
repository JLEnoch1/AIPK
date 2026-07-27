package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f2486b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    int f2487c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    int f2488d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f2489e;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    boolean f2492h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    boolean f2493i;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f2485a = true;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    int f2490f = 0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    int f2491g = 0;

    f() {
    }

    boolean a(RecyclerView.z zVar) {
        int i6 = this.f2487c;
        return i6 >= 0 && i6 < zVar.b();
    }

    View b(RecyclerView.u uVar) {
        View viewO = uVar.o(this.f2487c);
        this.f2487c += this.f2488d;
        return viewO;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f2486b + ", mCurrentPosition=" + this.f2487c + ", mItemDirection=" + this.f2488d + ", mLayoutDirection=" + this.f2489e + ", mStartLine=" + this.f2490f + ", mEndLine=" + this.f2491g + '}';
    }
}
