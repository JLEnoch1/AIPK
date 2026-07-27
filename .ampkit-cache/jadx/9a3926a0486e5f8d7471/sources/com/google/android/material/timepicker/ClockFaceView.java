package com.google.android.material.timepicker;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.TextView;
import com.google.android.material.timepicker.ClockHandView;
import e0.b0;
import f0.y;
import java.util.Arrays;
import okhttp3.HttpUrl;
import u2.j;

/* JADX INFO: loaded from: classes.dex */
class ClockFaceView extends d implements ClockHandView.d {
    private final ClockHandView B;
    private final Rect C;
    private final RectF D;
    private final SparseArray E;
    private final e0.a F;
    private final int[] G;
    private final float[] H;
    private final int I;
    private final int J;
    private final int K;
    private final int L;
    private String[] M;
    private float N;
    private final ColorStateList O;

    class a implements ViewTreeObserver.OnPreDrawListener {
        a() {
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            if (!ClockFaceView.this.isShown()) {
                return true;
            }
            ClockFaceView.this.getViewTreeObserver().removeOnPreDrawListener(this);
            ClockFaceView.this.v(((ClockFaceView.this.getHeight() / 2) - ClockFaceView.this.B.g()) - ClockFaceView.this.I);
            return true;
        }
    }

    class b extends e0.a {
        b() {
        }

        @Override // e0.a
        public void g(View view, y yVar) {
            super.g(view, yVar);
            int iIntValue = ((Integer) view.getTag(u2.e.f13787y)).intValue();
            if (iIntValue > 0) {
                yVar.t0((View) ClockFaceView.this.E.get(iIntValue - 1));
            }
            yVar.Z(y.c.a(0, 1, iIntValue, 1, false, view.isSelected()));
        }
    }

    public ClockFaceView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, u2.a.f13718u);
    }

    private void C() {
        RectF rectFD = this.B.d();
        for (int i6 = 0; i6 < this.E.size(); i6++) {
            TextView textView = (TextView) this.E.get(i6);
            if (textView != null) {
                textView.getDrawingRect(this.C);
                this.C.offset(textView.getPaddingLeft(), textView.getPaddingTop());
                offsetDescendantRectToMyCoords(textView, this.C);
                this.D.set(this.C);
                textView.getPaint().setShader(D(rectFD, this.D));
                textView.invalidate();
            }
        }
    }

    private RadialGradient D(RectF rectF, RectF rectF2) {
        if (RectF.intersects(rectF, rectF2)) {
            return new RadialGradient(rectF.centerX() - this.D.left, rectF.centerY() - this.D.top, rectF.width() * 0.5f, this.G, this.H, Shader.TileMode.CLAMP);
        }
        return null;
    }

    private static float E(float f6, float f7, float f8) {
        return Math.max(Math.max(f6, f7), f8);
    }

    private void G(int i6) {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int size = this.E.size();
        for (int i7 = 0; i7 < Math.max(this.M.length, size); i7++) {
            TextView textView = (TextView) this.E.get(i7);
            if (i7 >= this.M.length) {
                removeView(textView);
                this.E.remove(i7);
            } else {
                if (textView == null) {
                    textView = (TextView) layoutInflaterFrom.inflate(u2.g.f13794e, (ViewGroup) this, false);
                    this.E.put(i7, textView);
                    addView(textView);
                }
                textView.setVisibility(0);
                textView.setText(this.M[i7]);
                textView.setTag(u2.e.f13787y, Integer.valueOf(i7));
                b0.l0(textView, this.F);
                textView.setTextColor(this.O);
                if (i6 != 0) {
                    textView.setContentDescription(getResources().getString(i6, this.M[i7]));
                }
            }
        }
    }

    public void F(String[] strArr, int i6) {
        this.M = strArr;
        G(i6);
    }

    @Override // com.google.android.material.timepicker.ClockHandView.d
    public void e(float f6, boolean z5) {
        if (Math.abs(this.N - f6) > 0.001f) {
            this.N = f6;
            C();
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        y.w0(accessibilityNodeInfo).Y(y.b.a(1, this.M.length, false, 1));
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        C();
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        int iE = (int) (this.L / E(this.J / displayMetrics.heightPixels, this.K / displayMetrics.widthPixels, 1.0f));
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iE, 1073741824);
        setMeasuredDimension(iE, iE);
        super.onMeasure(iMakeMeasureSpec, iMakeMeasureSpec);
    }

    @Override // com.google.android.material.timepicker.d
    public void v(int i6) {
        if (i6 != u()) {
            super.v(i6);
            this.B.k(u());
        }
    }

    public ClockFaceView(Context context, AttributeSet attributeSet, int i6) {
        super(context, attributeSet, i6);
        this.C = new Rect();
        this.D = new RectF();
        this.E = new SparseArray();
        this.H = new float[]{0.0f, 0.9f, 1.0f};
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, j.P0, i6, u2.i.f13848p);
        Resources resources = getResources();
        ColorStateList colorStateListA = e3.c.a(context, typedArrayObtainStyledAttributes, j.R0);
        this.O = colorStateListA;
        LayoutInflater.from(context).inflate(u2.g.f13795f, (ViewGroup) this, true);
        ClockHandView clockHandView = (ClockHandView) findViewById(u2.e.f13773k);
        this.B = clockHandView;
        this.I = resources.getDimensionPixelSize(u2.c.f13736g);
        int colorForState = colorStateListA.getColorForState(new int[]{R.attr.state_selected}, colorStateListA.getDefaultColor());
        this.G = new int[]{colorForState, colorForState, colorStateListA.getDefaultColor()};
        clockHandView.b(this);
        int defaultColor = e.b.c(context, u2.b.f13725b).getDefaultColor();
        ColorStateList colorStateListA2 = e3.c.a(context, typedArrayObtainStyledAttributes, j.Q0);
        setBackgroundColor(colorStateListA2 != null ? colorStateListA2.getDefaultColor() : defaultColor);
        getViewTreeObserver().addOnPreDrawListener(new a());
        setFocusable(true);
        typedArrayObtainStyledAttributes.recycle();
        this.F = new b();
        String[] strArr = new String[12];
        Arrays.fill(strArr, HttpUrl.FRAGMENT_ENCODE_SET);
        F(strArr, 0);
        this.J = resources.getDimensionPixelSize(u2.c.f13749t);
        this.K = resources.getDimensionPixelSize(u2.c.f13750u);
        this.L = resources.getDimensionPixelSize(u2.c.f13738i);
    }
}
