package com.google.android.exoplayer2.ui;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import androidx.annotation.ColorInt;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.core.location.LocationRequestCompat;
import com.google.android.exoplayer2.ui.k;
import defpackage.mf;
import defpackage.p54;
import java.util.Collections;
import java.util.Formatter;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* JADX INFO: loaded from: classes3.dex */
public class DefaultTimeBar extends View implements k {
    private int A;
    private long B;
    private int C;
    private Rect D;
    private float E;
    private boolean F;
    private boolean G;
    private long H;
    private long I;
    private long J;
    private long K;
    private int L;

    @Nullable
    private long[] M;

    @Nullable
    private boolean[] N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f10078a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Rect f10079b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Rect f10080c;
    private final Rect d;
    private final Paint e;
    private final Paint f;
    private final Paint g;
    private final Paint h;
    private final Paint i;
    private final Paint j;

    @Nullable
    private final Drawable k;
    private final int l;
    private final int m;
    private final int n;
    private final int o;
    private final int p;
    private final int q;
    private final int r;
    private final int s;
    private final int t;
    private final StringBuilder u;
    private final Formatter v;
    private final Runnable w;
    private final CopyOnWriteArraySet<k.a> x;
    private final Point y;
    private final float z;

    private void b(Canvas canvas) {
        if (this.I <= 0) {
            return;
        }
        Rect rect = this.d;
        int iQ = p54.q(rect.right, rect.left, this.f10079b.right);
        int iCenterY = this.d.centerY();
        if (this.k == null) {
            canvas.drawCircle(iQ, iCenterY, (int) ((((this.G || isFocused()) ? this.r : isEnabled() ? this.p : this.q) * this.E) / 2.0f), this.j);
            return;
        }
        int intrinsicWidth = ((int) (r2.getIntrinsicWidth() * this.E)) / 2;
        int intrinsicHeight = ((int) (this.k.getIntrinsicHeight() * this.E)) / 2;
        this.k.setBounds(iQ - intrinsicWidth, iCenterY - intrinsicHeight, iQ + intrinsicWidth, iCenterY + intrinsicHeight);
        this.k.draw(canvas);
    }

    private void c(Canvas canvas) {
        int iHeight = this.f10079b.height();
        int iCenterY = this.f10079b.centerY() - (iHeight / 2);
        int i = iHeight + iCenterY;
        if (this.I <= 0) {
            Rect rect = this.f10079b;
            canvas.drawRect(rect.left, iCenterY, rect.right, i, this.g);
            return;
        }
        Rect rect2 = this.f10080c;
        int i2 = rect2.left;
        int i3 = rect2.right;
        int iMax = Math.max(Math.max(this.f10079b.left, i3), this.d.right);
        int i4 = this.f10079b.right;
        if (iMax < i4) {
            canvas.drawRect(iMax, iCenterY, i4, i, this.g);
        }
        int iMax2 = Math.max(i2, this.d.right);
        if (i3 > iMax2) {
            canvas.drawRect(iMax2, iCenterY, i3, i, this.f);
        }
        if (this.d.width() > 0) {
            Rect rect3 = this.d;
            canvas.drawRect(rect3.left, iCenterY, rect3.right, i, this.e);
        }
        if (this.L == 0) {
            return;
        }
        long[] jArr = (long[]) mf.e(this.M);
        boolean[] zArr = (boolean[]) mf.e(this.N);
        int i5 = this.o / 2;
        for (int i6 = 0; i6 < this.L; i6++) {
            int iWidth = ((int) ((((long) this.f10079b.width()) * p54.r(jArr[i6], 0L, this.I)) / this.I)) - i5;
            Rect rect4 = this.f10079b;
            canvas.drawRect(rect4.left + Math.min(rect4.width() - this.o, Math.max(0, iWidth)), iCenterY, r10 + this.o, i, zArr[i6] ? this.i : this.h);
        }
    }

    private boolean d(float f, float f2) {
        return this.f10078a.contains((int) f, (int) f2);
    }

    private void e(float f) {
        Rect rect = this.d;
        Rect rect2 = this.f10079b;
        rect.right = p54.q((int) f, rect2.left, rect2.right);
    }

    private static int f(float f, int i) {
        return (int) (i / f);
    }

    private Point g(MotionEvent motionEvent) {
        this.y.set((int) motionEvent.getX(), (int) motionEvent.getY());
        return this.y;
    }

    private long getPositionIncrement() {
        long j = this.B;
        if (j != -9223372036854775807L) {
            return j;
        }
        long j2 = this.I;
        if (j2 == -9223372036854775807L) {
            return 0L;
        }
        return j2 / ((long) this.A);
    }

    private String getProgressText() {
        return p54.h0(this.u, this.v, this.J);
    }

    private long getScrubberPosition() {
        if (this.f10079b.width() <= 0 || this.I == -9223372036854775807L) {
            return 0L;
        }
        return (((long) this.d.width()) * this.I) / ((long) this.f10079b.width());
    }

    private boolean h(long j) {
        long j2 = this.I;
        if (j2 <= 0) {
            return false;
        }
        long j3 = this.G ? this.H : this.J;
        long jR = p54.r(j3 + j, 0L, j2);
        if (jR == j3) {
            return false;
        }
        if (this.G) {
            n(jR);
        } else {
            k(jR);
        }
        update();
        return true;
    }

    private static boolean i(Drawable drawable, int i) {
        return p54.f25124a >= 23 && drawable.setLayoutDirection(i);
    }

    @RequiresApi(29)
    private void j(int i, int i2) {
        Rect rect = this.D;
        if (rect != null && rect.width() == i && this.D.height() == i2) {
            return;
        }
        Rect rect2 = new Rect(0, 0, i, i2);
        this.D = rect2;
        setSystemGestureExclusionRects(Collections.singletonList(rect2));
    }

    private void k(long j) {
        this.H = j;
        this.G = true;
        setPressed(true);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        Iterator<k.a> it = this.x.iterator();
        while (it.hasNext()) {
            it.next().c(this, j);
        }
    }

    private void l(boolean z) {
        removeCallbacks(this.w);
        this.G = false;
        setPressed(false);
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        invalidate();
        Iterator<k.a> it = this.x.iterator();
        while (it.hasNext()) {
            it.next().b(this, this.H, z);
        }
    }

    private void m() {
        Drawable drawable = this.k;
        if (drawable != null && drawable.isStateful() && this.k.setState(getDrawableState())) {
            invalidate();
        }
    }

    private void n(long j) {
        if (this.H == j) {
            return;
        }
        this.H = j;
        Iterator<k.a> it = this.x.iterator();
        while (it.hasNext()) {
            it.next().a(this, j);
        }
    }

    private void update() {
        this.f10080c.set(this.f10079b);
        this.d.set(this.f10079b);
        long j = this.G ? this.H : this.J;
        if (this.I > 0) {
            int iWidth = (int) ((((long) this.f10079b.width()) * this.K) / this.I);
            Rect rect = this.f10080c;
            Rect rect2 = this.f10079b;
            rect.right = Math.min(rect2.left + iWidth, rect2.right);
            int iWidth2 = (int) ((((long) this.f10079b.width()) * j) / this.I);
            Rect rect3 = this.d;
            Rect rect4 = this.f10079b;
            rect3.right = Math.min(rect4.left + iWidth2, rect4.right);
        } else {
            Rect rect5 = this.f10080c;
            int i = this.f10079b.left;
            rect5.right = i;
            this.d.right = i;
        }
        invalidate(this.f10078a);
    }

    @Override // com.google.android.exoplayer2.ui.k
    public void a(@Nullable long[] jArr, @Nullable boolean[] zArr, int i) {
        mf.a(i == 0 || !(jArr == null || zArr == null));
        this.L = i;
        this.M = jArr;
        this.N = zArr;
        update();
    }

    @Override // android.view.View
    protected void drawableStateChanged() {
        super.drawableStateChanged();
        m();
    }

    @Override // com.google.android.exoplayer2.ui.k
    public long getPreferredUpdateDelay() {
        int iF = f(this.z, this.f10079b.width());
        if (iF != 0) {
            long j = this.I;
            if (j != 0 && j != -9223372036854775807L) {
                return j / ((long) iF);
            }
        }
        return LocationRequestCompat.PASSIVE_INTERVAL;
    }

    @Override // android.view.View
    public void jumpDrawablesToCurrentState() {
        super.jumpDrawablesToCurrentState();
        Drawable drawable = this.k;
        if (drawable != null) {
            drawable.jumpToCurrentState();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        canvas.save();
        c(canvas);
        b(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z, int i, @Nullable Rect rect) {
        super.onFocusChanged(z, i, rect);
        if (!this.G || z) {
            return;
        }
        l(false);
    }

    @Override // android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (accessibilityEvent.getEventType() == 4) {
            accessibilityEvent.getText().add(getProgressText());
        }
        accessibilityEvent.setClassName("android.widget.SeekBar");
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.SeekBar");
        accessibilityNodeInfo.setContentDescription(getProgressText());
        if (this.I <= 0) {
            return;
        }
        if (p54.f25124a >= 21) {
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
        } else {
            accessibilityNodeInfo.addAction(4096);
            accessibilityNodeInfo.addAction(8192);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:11:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    @Override // android.view.View, android.view.KeyEvent.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onKeyDown(int r5, android.view.KeyEvent r6) {
        /*
            r4 = this;
            boolean r0 = r4.isEnabled()
            if (r0 == 0) goto L30
            long r0 = r4.getPositionIncrement()
            r2 = 66
            r3 = 1
            if (r5 == r2) goto L27
            switch(r5) {
                case 21: goto L13;
                case 22: goto L14;
                case 23: goto L27;
                default: goto L12;
            }
        L12:
            goto L30
        L13:
            long r0 = -r0
        L14:
            boolean r0 = r4.h(r0)
            if (r0 == 0) goto L30
            java.lang.Runnable r5 = r4.w
            r4.removeCallbacks(r5)
            java.lang.Runnable r5 = r4.w
            r0 = 1000(0x3e8, double:4.94E-321)
            r4.postDelayed(r5, r0)
            return r3
        L27:
            boolean r0 = r4.G
            if (r0 == 0) goto L30
            r5 = 0
            r4.l(r5)
            return r3
        L30:
            boolean r5 = super.onKeyDown(r5, r6)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.DefaultTimeBar.onKeyDown(int, android.view.KeyEvent):boolean");
    }

    @Override // android.view.View
    protected void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int paddingBottom;
        int iMax;
        int i5 = i3 - i;
        int i6 = i4 - i2;
        int paddingLeft = getPaddingLeft();
        int paddingRight = i5 - getPaddingRight();
        int i7 = this.F ? 0 : this.s;
        if (this.n == 1) {
            paddingBottom = (i6 - getPaddingBottom()) - this.m;
            int paddingBottom2 = i6 - getPaddingBottom();
            int i8 = this.l;
            iMax = (paddingBottom2 - i8) - Math.max(i7 - (i8 / 2), 0);
        } else {
            paddingBottom = (i6 - this.m) / 2;
            iMax = (i6 - this.l) / 2;
        }
        this.f10078a.set(paddingLeft, paddingBottom, paddingRight, this.m + paddingBottom);
        Rect rect = this.f10079b;
        Rect rect2 = this.f10078a;
        rect.set(rect2.left + i7, iMax, rect2.right - i7, this.l + iMax);
        if (p54.f25124a >= 29) {
            j(i5, i6);
        }
        update();
    }

    @Override // android.view.View
    protected void onMeasure(int i, int i2) {
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        if (mode == 0) {
            size = this.m;
        } else if (mode != 1073741824) {
            size = Math.min(this.m, size);
        }
        setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        m();
    }

    @Override // android.view.View
    public void onRtlPropertiesChanged(int i) {
        Drawable drawable = this.k;
        if (drawable == null || !i(drawable, i)) {
            return;
        }
        invalidate();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004e  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r8) {
        /*
            r7 = this;
            boolean r0 = r7.isEnabled()
            r1 = 0
            if (r0 == 0) goto L76
            long r2 = r7.I
            r4 = 0
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 > 0) goto L10
            goto L76
        L10:
            android.graphics.Point r0 = r7.g(r8)
            int r2 = r0.x
            int r0 = r0.y
            int r3 = r8.getAction()
            r4 = 1
            if (r3 == 0) goto L5d
            r5 = 3
            if (r3 == r4) goto L4e
            r6 = 2
            if (r3 == r6) goto L28
            if (r3 == r5) goto L4e
            goto L76
        L28:
            boolean r8 = r7.G
            if (r8 == 0) goto L76
            int r8 = r7.t
            if (r0 >= r8) goto L3a
            int r8 = r7.C
            int r2 = r2 - r8
            int r2 = r2 / r5
            int r8 = r8 + r2
            float r8 = (float) r8
            r7.e(r8)
            goto L40
        L3a:
            r7.C = r2
            float r8 = (float) r2
            r7.e(r8)
        L40:
            long r0 = r7.getScrubberPosition()
            r7.n(r0)
            r7.update()
            r7.invalidate()
            return r4
        L4e:
            boolean r0 = r7.G
            if (r0 == 0) goto L76
            int r8 = r8.getAction()
            if (r8 != r5) goto L59
            r1 = 1
        L59:
            r7.l(r1)
            return r4
        L5d:
            float r8 = (float) r2
            float r0 = (float) r0
            boolean r0 = r7.d(r8, r0)
            if (r0 == 0) goto L76
            r7.e(r8)
            long r0 = r7.getScrubberPosition()
            r7.k(r0)
            r7.update()
            r7.invalidate()
            return r4
        L76:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.ui.DefaultTimeBar.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i, @Nullable Bundle bundle) {
        if (super.performAccessibilityAction(i, bundle)) {
            return true;
        }
        if (this.I <= 0) {
            return false;
        }
        if (i == 8192) {
            if (h(-getPositionIncrement())) {
                l(false);
            }
        } else {
            if (i != 4096) {
                return false;
            }
            if (h(getPositionIncrement())) {
                l(false);
            }
        }
        sendAccessibilityEvent(4);
        return true;
    }

    public void setAdMarkerColor(@ColorInt int i) {
        this.h.setColor(i);
        invalidate(this.f10078a);
    }

    public void setBufferedColor(@ColorInt int i) {
        this.f.setColor(i);
        invalidate(this.f10078a);
    }

    @Override // com.google.android.exoplayer2.ui.k
    public void setBufferedPosition(long j) {
        if (this.K == j) {
            return;
        }
        this.K = j;
        update();
    }

    @Override // com.google.android.exoplayer2.ui.k
    public void setDuration(long j) {
        if (this.I == j) {
            return;
        }
        this.I = j;
        if (this.G && j == -9223372036854775807L) {
            l(true);
        }
        update();
    }

    @Override // android.view.View, com.google.android.exoplayer2.ui.k
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (!this.G || z) {
            return;
        }
        l(true);
    }

    public void setKeyCountIncrement(int i) {
        mf.a(i > 0);
        this.A = i;
        this.B = -9223372036854775807L;
    }

    public void setKeyTimeIncrement(long j) {
        mf.a(j > 0);
        this.A = -1;
        this.B = j;
    }

    public void setPlayedAdMarkerColor(@ColorInt int i) {
        this.i.setColor(i);
        invalidate(this.f10078a);
    }

    public void setPlayedColor(@ColorInt int i) {
        this.e.setColor(i);
        invalidate(this.f10078a);
    }

    @Override // com.google.android.exoplayer2.ui.k
    public void setPosition(long j) {
        if (this.J == j) {
            return;
        }
        this.J = j;
        setContentDescription(getProgressText());
        update();
    }

    public void setScrubberColor(@ColorInt int i) {
        this.j.setColor(i);
        invalidate(this.f10078a);
    }

    public void setUnplayedColor(@ColorInt int i) {
        this.g.setColor(i);
        invalidate(this.f10078a);
    }
}
