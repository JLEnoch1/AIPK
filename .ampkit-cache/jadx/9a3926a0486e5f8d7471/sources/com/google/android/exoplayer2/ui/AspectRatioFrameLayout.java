package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* JADX INFO: loaded from: classes.dex */
public final class AspectRatioFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f4617b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private float f4618c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f4619d;

    public interface b {
    }

    private final class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f4620a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f4621b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f4622c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f4623d;

        private c() {
        }

        public void a(float f6, float f7, boolean z5) {
            this.f4620a = f6;
            this.f4621b = f7;
            this.f4622c = z5;
            if (this.f4623d) {
                return;
            }
            this.f4623d = true;
            AspectRatioFrameLayout.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f4623d = false;
            AspectRatioFrameLayout.a(AspectRatioFrameLayout.this);
        }
    }

    public AspectRatioFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f4619d = 0;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, p2.d.f12848a, 0, 0);
            try {
                this.f4619d = typedArrayObtainStyledAttributes.getInt(p2.d.f12849b, 0);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        this.f4617b = new c();
    }

    static /* synthetic */ b a(AspectRatioFrameLayout aspectRatioFrameLayout) {
        aspectRatioFrameLayout.getClass();
        return null;
    }

    public int getResizeMode() {
        return this.f4619d;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0049  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        if (this.f4618c <= 0.0f) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f6 = measuredWidth;
        float f7 = measuredHeight;
        float f8 = f6 / f7;
        float f9 = (this.f4618c / f8) - 1.0f;
        if (Math.abs(f9) <= 0.01f) {
            this.f4617b.a(this.f4618c, f8, false);
            return;
        }
        int i8 = this.f4619d;
        if (i8 != 0) {
            if (i8 == 1) {
                measuredHeight = (int) (f6 / this.f4618c);
            } else if (i8 == 2) {
                measuredWidth = (int) (f7 * this.f4618c);
            } else if (i8 == 4) {
                if (f9 > 0.0f) {
                }
            }
        } else if (f9 > 0.0f) {
        }
        this.f4617b.a(this.f4618c, f8, true);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
    }

    public void setAspectRatio(float f6) {
        if (this.f4618c != f6) {
            this.f4618c = f6;
            requestLayout();
        }
    }

    public void setAspectRatioListener(b bVar) {
    }

    public void setResizeMode(int i6) {
        if (this.f4619d != i6) {
            this.f4619d = i6;
            requestLayout();
        }
    }
}
