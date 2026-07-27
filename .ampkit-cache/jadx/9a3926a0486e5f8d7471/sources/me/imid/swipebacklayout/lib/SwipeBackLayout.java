package me.imid.swipebacklayout.lib;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import me.imid.swipebacklayout.lib.a;

/* JADX INFO: loaded from: classes.dex */
public class SwipeBackLayout extends FrameLayout {

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private static final int[] f12219t = {1, 2, 8, 11};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f12220b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f12221c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Activity f12222d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f12223e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private View f12224f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private me.imid.swipebacklayout.lib.a f12225g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private float f12226h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f12227i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f12228j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private List f12229k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private Drawable f12230l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private Drawable f12231m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private Drawable f12232n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private float f12233o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f12234p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f12235q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Rect f12236r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f12237s;

    public interface b {
        void b();

        void c(int i6);

        void d(int i6, float f6);
    }

    public interface c extends b {
        void a();
    }

    private class d extends a.c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f12238a;

        private d() {
        }

        @Override // me.imid.swipebacklayout.lib.a.c
        public int a(View view, int i6, int i7) {
            if ((SwipeBackLayout.this.f12237s & 1) != 0) {
                return Math.min(view.getWidth(), Math.max(i6, 0));
            }
            if ((SwipeBackLayout.this.f12237s & 2) != 0) {
                return Math.min(0, Math.max(i6, -view.getWidth()));
            }
            return 0;
        }

        @Override // me.imid.swipebacklayout.lib.a.c
        public int b(View view, int i6, int i7) {
            if ((SwipeBackLayout.this.f12237s & 8) != 0) {
                return Math.min(0, Math.max(i6, -view.getHeight()));
            }
            return 0;
        }

        @Override // me.imid.swipebacklayout.lib.a.c
        public int d(View view) {
            return SwipeBackLayout.this.f12220b & 3;
        }

        @Override // me.imid.swipebacklayout.lib.a.c
        public int e(View view) {
            return SwipeBackLayout.this.f12220b & 8;
        }

        @Override // me.imid.swipebacklayout.lib.a.c
        public void j(int i6) {
            super.j(i6);
            if (SwipeBackLayout.this.f12229k == null || SwipeBackLayout.this.f12229k.isEmpty()) {
                return;
            }
            Iterator it = SwipeBackLayout.this.f12229k.iterator();
            while (it.hasNext()) {
                ((b) it.next()).d(i6, SwipeBackLayout.this.f12226h);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:25:0x00b2 A[LOOP:0: B:23:0x00ac->B:25:0x00b2, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:39:0x0113 A[LOOP:1: B:37:0x010d->B:39:0x0113, LOOP_END] */
        @Override // me.imid.swipebacklayout.lib.a.c
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void k(View view, int i6, int i7, int i8, int i9) {
            SwipeBackLayout swipeBackLayout;
            float f6;
            int height;
            int intrinsicHeight;
            Drawable drawable;
            Iterator it;
            Iterator it2;
            super.k(view, i6, i7, i8, i9);
            if ((SwipeBackLayout.this.f12237s & 1) != 0) {
                swipeBackLayout = SwipeBackLayout.this;
                f6 = i6;
                height = swipeBackLayout.f12224f.getWidth();
                drawable = SwipeBackLayout.this.f12230l;
            } else {
                if ((SwipeBackLayout.this.f12237s & 2) == 0) {
                    if ((SwipeBackLayout.this.f12237s & 8) != 0) {
                        swipeBackLayout = SwipeBackLayout.this;
                        f6 = i7;
                        height = swipeBackLayout.f12224f.getHeight();
                        intrinsicHeight = SwipeBackLayout.this.f12232n.getIntrinsicHeight();
                        swipeBackLayout.f12226h = Math.abs(f6 / (height + intrinsicHeight));
                    }
                    SwipeBackLayout.this.f12227i = i6;
                    SwipeBackLayout.this.f12228j = i7;
                    SwipeBackLayout.this.invalidate();
                    if (SwipeBackLayout.this.f12226h < SwipeBackLayout.this.f12221c && !this.f12238a) {
                        this.f12238a = true;
                    }
                    if (SwipeBackLayout.this.f12229k != null && !SwipeBackLayout.this.f12229k.isEmpty()) {
                        it2 = SwipeBackLayout.this.f12229k.iterator();
                        while (it2.hasNext()) {
                            ((b) it2.next()).d(SwipeBackLayout.this.f12225g.u(), SwipeBackLayout.this.f12226h);
                        }
                    }
                    if (SwipeBackLayout.this.f12229k != null && !SwipeBackLayout.this.f12229k.isEmpty() && SwipeBackLayout.this.f12225g.u() == 1 && SwipeBackLayout.this.f12226h >= SwipeBackLayout.this.f12221c && this.f12238a) {
                        this.f12238a = false;
                        it = SwipeBackLayout.this.f12229k.iterator();
                        while (it.hasNext()) {
                            ((b) it.next()).b();
                        }
                    }
                    if (SwipeBackLayout.this.f12226h >= 1.0f || SwipeBackLayout.this.f12229k == null || SwipeBackLayout.this.f12229k.isEmpty()) {
                        return;
                    }
                    for (b bVar : SwipeBackLayout.this.f12229k) {
                        if (bVar instanceof c) {
                            ((c) bVar).a();
                        }
                    }
                    return;
                }
                swipeBackLayout = SwipeBackLayout.this;
                f6 = i6;
                height = swipeBackLayout.f12224f.getWidth();
                drawable = SwipeBackLayout.this.f12231m;
            }
            intrinsicHeight = drawable.getIntrinsicWidth();
            swipeBackLayout.f12226h = Math.abs(f6 / (height + intrinsicHeight));
            SwipeBackLayout.this.f12227i = i6;
            SwipeBackLayout.this.f12228j = i7;
            SwipeBackLayout.this.invalidate();
            if (SwipeBackLayout.this.f12226h < SwipeBackLayout.this.f12221c) {
                this.f12238a = true;
            }
            if (SwipeBackLayout.this.f12229k != null) {
                it2 = SwipeBackLayout.this.f12229k.iterator();
                while (it2.hasNext()) {
                }
            }
            if (SwipeBackLayout.this.f12229k != null) {
                this.f12238a = false;
                it = SwipeBackLayout.this.f12229k.iterator();
                while (it.hasNext()) {
                }
            }
            if (SwipeBackLayout.this.f12226h >= 1.0f) {
            }
        }

        @Override // me.imid.swipebacklayout.lib.a.c
        public void l(View view, float f6, float f7) {
            int i6;
            int width = view.getWidth();
            int height = view.getHeight();
            int intrinsicWidth = 0;
            if ((SwipeBackLayout.this.f12237s & 1) != 0) {
                intrinsicWidth = (f6 > 0.0f || (f6 == 0.0f && SwipeBackLayout.this.f12226h > SwipeBackLayout.this.f12221c)) ? width + SwipeBackLayout.this.f12230l.getIntrinsicWidth() + 10 : 0;
            } else {
                if ((SwipeBackLayout.this.f12237s & 2) == 0) {
                    if ((SwipeBackLayout.this.f12237s & 8) != 0 && (f7 < 0.0f || (f7 == 0.0f && SwipeBackLayout.this.f12226h > SwipeBackLayout.this.f12221c))) {
                        i6 = -(height + SwipeBackLayout.this.f12232n.getIntrinsicHeight() + 10);
                    }
                    SwipeBackLayout.this.f12225g.J(intrinsicWidth, i6);
                    SwipeBackLayout.this.invalidate();
                }
                intrinsicWidth = (f6 < 0.0f || (f6 == 0.0f && SwipeBackLayout.this.f12226h > SwipeBackLayout.this.f12221c)) ? -(width + SwipeBackLayout.this.f12230l.getIntrinsicWidth() + 10) : 0;
            }
            i6 = 0;
            SwipeBackLayout.this.f12225g.J(intrinsicWidth, i6);
            SwipeBackLayout.this.invalidate();
        }

        @Override // me.imid.swipebacklayout.lib.a.c
        public boolean m(View view, int i6) {
            boolean zD;
            boolean zW = SwipeBackLayout.this.f12225g.w(SwipeBackLayout.this.f12220b, i6);
            boolean z5 = true;
            if (zW) {
                if (SwipeBackLayout.this.f12225g.w(1, i6)) {
                    SwipeBackLayout.this.f12237s = 1;
                } else if (SwipeBackLayout.this.f12225g.w(2, i6)) {
                    SwipeBackLayout.this.f12237s = 2;
                } else if (SwipeBackLayout.this.f12225g.w(8, i6)) {
                    SwipeBackLayout.this.f12237s = 8;
                }
                if (SwipeBackLayout.this.f12229k != null && !SwipeBackLayout.this.f12229k.isEmpty()) {
                    Iterator it = SwipeBackLayout.this.f12229k.iterator();
                    while (it.hasNext()) {
                        ((b) it.next()).c(SwipeBackLayout.this.f12237s);
                    }
                }
                this.f12238a = true;
            }
            if (SwipeBackLayout.this.f12220b == 1 || SwipeBackLayout.this.f12220b == 2) {
                zD = SwipeBackLayout.this.f12225g.d(2, i6);
            } else {
                if (SwipeBackLayout.this.f12220b != 8) {
                    if (SwipeBackLayout.this.f12220b != 11) {
                        z5 = false;
                    }
                    return zW & z5;
                }
                zD = SwipeBackLayout.this.f12225g.d(1, i6);
            }
            z5 = true ^ zD;
            return zW & z5;
        }
    }

    public SwipeBackLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.SwipeBackLayoutStyle);
    }

    private void q(Canvas canvas, View view) {
        int i6 = (this.f12234p & 16777215) | (((int) ((((-16777216) & r0) >>> 24) * this.f12233o)) << 24);
        int i7 = this.f12237s;
        if ((i7 & 1) != 0) {
            canvas.clipRect(0, 0, view.getLeft(), getHeight());
        } else if ((i7 & 2) != 0) {
            canvas.clipRect(view.getRight(), 0, getRight(), getHeight());
        } else if ((i7 & 8) != 0) {
            canvas.clipRect(view.getLeft(), view.getBottom(), getRight(), getHeight());
        }
        canvas.drawColor(i6);
    }

    private void r(Canvas canvas, View view) {
        Rect rect = this.f12236r;
        view.getHitRect(rect);
        if ((this.f12220b & 1) != 0) {
            Drawable drawable = this.f12230l;
            drawable.setBounds(rect.left - drawable.getIntrinsicWidth(), rect.top, rect.left, rect.bottom);
            this.f12230l.setAlpha((int) (this.f12233o * 255.0f));
            this.f12230l.draw(canvas);
        }
        if ((this.f12220b & 2) != 0) {
            Drawable drawable2 = this.f12231m;
            int i6 = rect.right;
            drawable2.setBounds(i6, rect.top, drawable2.getIntrinsicWidth() + i6, rect.bottom);
            this.f12231m.setAlpha((int) (this.f12233o * 255.0f));
            this.f12231m.draw(canvas);
        }
        if ((this.f12220b & 8) != 0) {
            Drawable drawable3 = this.f12232n;
            int i7 = rect.left;
            int i8 = rect.bottom;
            drawable3.setBounds(i7, i8, rect.right, drawable3.getIntrinsicHeight() + i8);
            this.f12232n.setAlpha((int) (this.f12233o * 255.0f));
            this.f12232n.draw(canvas);
        }
    }

    @Override // android.view.View
    public void computeScroll() {
        this.f12233o = 1.0f - this.f12226h;
        if (this.f12225g.l(true)) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j6) {
        boolean z5 = view == this.f12224f;
        boolean zDrawChild = super.drawChild(canvas, view, j6);
        if (this.f12233o > 0.0f && z5 && this.f12225g.u() != 0) {
            r(canvas, view);
            q(canvas, view);
        }
        return zDrawChild;
    }

    public void o(b bVar) {
        if (this.f12229k == null) {
            this.f12229k = new ArrayList();
        }
        this.f12229k.add(bVar);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (!this.f12223e) {
            return false;
        }
        try {
            return this.f12225g.K(motionEvent);
        } catch (ArrayIndexOutOfBoundsException unused) {
            return false;
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        this.f12235q = true;
        View view = this.f12224f;
        if (view != null) {
            int i10 = this.f12227i;
            view.layout(i10, this.f12228j, view.getMeasuredWidth() + i10, this.f12228j + this.f12224f.getMeasuredHeight());
        }
        this.f12235q = false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!this.f12223e) {
            return false;
        }
        this.f12225g.z(motionEvent);
        return true;
    }

    public void p(Activity activity) {
        this.f12222d = activity;
        TypedArray typedArrayObtainStyledAttributes = activity.getTheme().obtainStyledAttributes(new int[]{android.R.attr.windowBackground});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, 0);
        typedArrayObtainStyledAttributes.recycle();
        ViewGroup viewGroup = (ViewGroup) activity.getWindow().getDecorView();
        ViewGroup viewGroup2 = (ViewGroup) viewGroup.getChildAt(0);
        viewGroup2.setBackgroundResource(resourceId);
        viewGroup.removeView(viewGroup2);
        addView(viewGroup2);
        setContentView(viewGroup2);
        o(new v4.b(activity));
        viewGroup.addView(this);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f12235q) {
            return;
        }
        super.requestLayout();
    }

    public void s(int i6, int i7) {
        t(getResources().getDrawable(i6), i7);
    }

    public void setContentView(View view) {
        this.f12224f = view;
    }

    public void setEdgeSize(int i6) {
        this.f12225g.F(i6);
    }

    public void setEdgeTrackingEnabled(int i6) {
        this.f12220b = i6;
        this.f12225g.G(i6);
    }

    public void setEnableGesture(boolean z5) {
        this.f12223e = z5;
    }

    public void setScrimColor(int i6) {
        this.f12234p = i6;
        invalidate();
    }

    public void setScrollThresHold(float f6) {
        if (f6 >= 1.0f || f6 <= 0.0f) {
            throw new IllegalArgumentException("Threshold value should be between 0 and 1.0");
        }
        this.f12221c = f6;
    }

    @Deprecated
    public void setSwipeListener(b bVar) {
        o(bVar);
    }

    public void t(Drawable drawable, int i6) {
        if ((i6 & 1) != 0) {
            this.f12230l = drawable;
        } else if ((i6 & 2) != 0) {
            this.f12231m = drawable;
        } else if ((i6 & 8) != 0) {
            this.f12232n = drawable;
        }
        invalidate();
    }

    public SwipeBackLayout(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet);
        this.f12221c = 0.3f;
        this.f12223e = true;
        this.f12234p = -1728053248;
        this.f12236r = new Rect();
        this.f12225g = me.imid.swipebacklayout.lib.a.m(this, new d());
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, n.f8852v1, i6, R.style.SwipeBackLayout);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, -1);
        if (dimensionPixelSize > 0) {
            setEdgeSize(dimensionPixelSize);
        }
        setEdgeTrackingEnabled(f12219t[typedArrayObtainStyledAttributes.getInt(0, 0)]);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(3, R.drawable.shadow_left);
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(4, R.drawable.shadow_right);
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(2, R.drawable.shadow_bottom);
        s(resourceId, 1);
        s(resourceId2, 2);
        s(resourceId3, 8);
        typedArrayObtainStyledAttributes.recycle();
        float f6 = getResources().getDisplayMetrics().density * 400.0f;
        this.f12225g.I(f6);
        this.f12225g.H(f6 * 2.0f);
    }
}
