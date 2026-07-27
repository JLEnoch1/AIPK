package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class AspectRatioFrameLayout extends FrameLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f10072a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private float f10073b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f10074c;

    public interface b {
    }

    private final class c implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private float f10075a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private float f10076b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f10077c;
        private boolean d;

        private c() {
        }

        public void a(float f, float f2, boolean z) {
            this.f10075a = f;
            this.f10076b = f2;
            this.f10077c = z;
            if (this.d) {
                return;
            }
            this.d = true;
            AspectRatioFrameLayout.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            this.d = false;
            AspectRatioFrameLayout.a(AspectRatioFrameLayout.this);
        }
    }

    public AspectRatioFrameLayout(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f10074c = 0;
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.AspectRatioFrameLayout, 0, 0);
            try {
                this.f10074c = typedArrayObtainStyledAttributes.getInt(R.styleable.AspectRatioFrameLayout_resize_mode, 0);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        this.f10072a = new c();
    }

    static /* synthetic */ b a(AspectRatioFrameLayout aspectRatioFrameLayout) {
        aspectRatioFrameLayout.getClass();
        return null;
    }

    public int getResizeMode() {
        return this.f10074c;
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i, int i2) {
        float f;
        float f2;
        super.onMeasure(i, i2);
        if (this.f10073b <= 0.0f) {
            return;
        }
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        float f3 = measuredWidth;
        float f4 = measuredHeight;
        float f5 = f3 / f4;
        float f6 = (this.f10073b / f5) - 1.0f;
        if (Math.abs(f6) <= 0.01f) {
            this.f10072a.a(this.f10073b, f5, false);
            return;
        }
        int i3 = this.f10074c;
        if (i3 != 0) {
            if (i3 != 1) {
                if (i3 == 2) {
                    f = this.f10073b;
                } else if (i3 == 4) {
                    if (f6 > 0.0f) {
                        f = this.f10073b;
                    } else {
                        f2 = this.f10073b;
                    }
                }
                measuredWidth = (int) (f4 * f);
            } else {
                f2 = this.f10073b;
            }
            measuredHeight = (int) (f3 / f2);
        } else if (f6 > 0.0f) {
            f2 = this.f10073b;
            measuredHeight = (int) (f3 / f2);
        } else {
            f = this.f10073b;
            measuredWidth = (int) (f4 * f);
        }
        this.f10072a.a(this.f10073b, f5, true);
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(measuredWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(measuredHeight, 1073741824));
    }

    public void setAspectRatio(float f) {
        if (this.f10073b != f) {
            this.f10073b = f;
            requestLayout();
        }
    }

    public void setAspectRatioListener(@Nullable b bVar) {
    }

    public void setResizeMode(int i) {
        if (this.f10074c != i) {
            this.f10074c = i;
            requestLayout();
        }
    }
}
