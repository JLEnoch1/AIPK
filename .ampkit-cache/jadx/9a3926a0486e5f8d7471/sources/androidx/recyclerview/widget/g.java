package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: loaded from: classes.dex */
public class g extends RecyclerView.y {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected PointF f2496k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final DisplayMetrics f2497l;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private float f2499n;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected final LinearInterpolator f2494i = new LinearInterpolator();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected final DecelerateInterpolator f2495j = new DecelerateInterpolator();

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f2498m = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected int f2500o = 0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected int f2501p = 0;

    public g(Context context) {
        this.f2497l = context.getResources().getDisplayMetrics();
    }

    private float A() {
        if (!this.f2498m) {
            this.f2499n = v(this.f2497l);
            this.f2498m = true;
        }
        return this.f2499n;
    }

    private int y(int i6, int i7) {
        int i8 = i6 - i7;
        if (i6 * i8 <= 0) {
            return 0;
        }
        return i8;
    }

    protected int B() {
        PointF pointF = this.f2496k;
        if (pointF != null) {
            float f6 = pointF.y;
            if (f6 != 0.0f) {
                return f6 > 0.0f ? 1 : -1;
            }
        }
        return 0;
    }

    protected void C(RecyclerView.y.a aVar) {
        PointF pointFA = a(f());
        if (pointFA == null || (pointFA.x == 0.0f && pointFA.y == 0.0f)) {
            aVar.b(f());
            r();
            return;
        }
        i(pointFA);
        this.f2496k = pointFA;
        this.f2500o = (int) (pointFA.x * 10000.0f);
        this.f2501p = (int) (pointFA.y * 10000.0f);
        aVar.d((int) (this.f2500o * 1.2f), (int) (this.f2501p * 1.2f), (int) (x(10000) * 1.2f), this.f2494i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.y
    protected void l(int i6, int i7, RecyclerView.z zVar, RecyclerView.y.a aVar) {
        if (c() == 0) {
            r();
            return;
        }
        this.f2500o = y(this.f2500o, i6);
        int iY = y(this.f2501p, i7);
        this.f2501p = iY;
        if (this.f2500o == 0 && iY == 0) {
            C(aVar);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.y
    protected void m() {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.y
    protected void n() {
        this.f2501p = 0;
        this.f2500o = 0;
        this.f2496k = null;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.y
    protected void o(View view, RecyclerView.z zVar, RecyclerView.y.a aVar) {
        int iT = t(view, z());
        int iU = u(view, B());
        int iW = w((int) Math.sqrt((iT * iT) + (iU * iU)));
        if (iW > 0) {
            aVar.d(-iT, -iU, iW, this.f2495j);
        }
    }

    public int s(int i6, int i7, int i8, int i9, int i10) {
        if (i10 == -1) {
            return i8 - i6;
        }
        if (i10 != 0) {
            if (i10 == 1) {
                return i9 - i7;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i11 = i8 - i6;
        if (i11 > 0) {
            return i11;
        }
        int i12 = i9 - i7;
        if (i12 < 0) {
            return i12;
        }
        return 0;
    }

    public int t(View view, int i6) {
        RecyclerView.o oVarE = e();
        if (oVarE == null || !oVarE.k()) {
            return 0;
        }
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        return s(oVarE.Q(view) - ((ViewGroup.MarginLayoutParams) pVar).leftMargin, oVarE.T(view) + ((ViewGroup.MarginLayoutParams) pVar).rightMargin, oVarE.e0(), oVarE.o0() - oVarE.f0(), i6);
    }

    public int u(View view, int i6) {
        RecyclerView.o oVarE = e();
        if (oVarE == null || !oVarE.l()) {
            return 0;
        }
        RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
        return s(oVarE.U(view) - ((ViewGroup.MarginLayoutParams) pVar).topMargin, oVarE.O(view) + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin, oVarE.g0(), oVarE.W() - oVarE.d0(), i6);
    }

    protected float v(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    protected int w(int i6) {
        return (int) Math.ceil(((double) x(i6)) / 0.3356d);
    }

    protected int x(int i6) {
        return (int) Math.ceil(Math.abs(i6) * A());
    }

    protected int z() {
        PointF pointF = this.f2496k;
        if (pointF != null) {
            float f6 = pointF.x;
            if (f6 != 0.0f) {
                return f6 > 0.0f ? 1 : -1;
            }
        }
        return 0;
    }
}
