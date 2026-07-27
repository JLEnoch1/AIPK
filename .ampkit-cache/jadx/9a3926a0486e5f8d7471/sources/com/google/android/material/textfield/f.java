package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.n0;
import androidx.core.widget.v;
import e0.b0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f5573a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final TextInputLayout f5574b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private LinearLayout f5575c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f5576d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private FrameLayout f5577e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Animator f5578f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final float f5579g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f5580h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f5581i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private CharSequence f5582j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f5583k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private TextView f5584l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private CharSequence f5585m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f5586n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ColorStateList f5587o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private CharSequence f5588p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f5589q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private TextView f5590r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f5591s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ColorStateList f5592t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private Typeface f5593u;

    class a extends AnimatorListenerAdapter {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f5594a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ TextView f5595b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f5596c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ TextView f5597d;

        a(int i6, TextView textView, int i7, TextView textView2) {
            this.f5594a = i6;
            this.f5595b = textView;
            this.f5596c = i7;
            this.f5597d = textView2;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            f.this.f5580h = this.f5594a;
            f.this.f5578f = null;
            TextView textView = this.f5595b;
            if (textView != null) {
                textView.setVisibility(4);
                if (this.f5596c == 1 && f.this.f5584l != null) {
                    f.this.f5584l.setText((CharSequence) null);
                }
            }
            TextView textView2 = this.f5597d;
            if (textView2 != null) {
                textView2.setTranslationY(0.0f);
                this.f5597d.setAlpha(1.0f);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            TextView textView = this.f5597d;
            if (textView != null) {
                textView.setVisibility(0);
            }
        }
    }

    public f(TextInputLayout textInputLayout) {
        this.f5573a = textInputLayout.getContext();
        this.f5574b = textInputLayout;
        this.f5579g = r0.getResources().getDimensionPixelSize(u2.c.f13734e);
    }

    private void A(int i6, int i7) {
        TextView textViewL;
        TextView textViewL2;
        if (i6 == i7) {
            return;
        }
        if (i7 != 0 && (textViewL2 = l(i7)) != null) {
            textViewL2.setVisibility(0);
            textViewL2.setAlpha(1.0f);
        }
        if (i6 != 0 && (textViewL = l(i6)) != null) {
            textViewL.setVisibility(4);
            if (i6 == 1) {
                textViewL.setText((CharSequence) null);
            }
        }
        this.f5580h = i7;
    }

    private void I(TextView textView, Typeface typeface) {
        if (textView != null) {
            textView.setTypeface(typeface);
        }
    }

    private void K(ViewGroup viewGroup, int i6) {
        if (i6 == 0) {
            viewGroup.setVisibility(8);
        }
    }

    private boolean L(TextView textView, CharSequence charSequence) {
        return b0.R(this.f5574b) && this.f5574b.isEnabled() && !(this.f5581i == this.f5580h && textView != null && TextUtils.equals(textView.getText(), charSequence));
    }

    private void O(int i6, int i7, boolean z5) {
        if (i6 == i7) {
            return;
        }
        if (z5) {
            AnimatorSet animatorSet = new AnimatorSet();
            this.f5578f = animatorSet;
            ArrayList arrayList = new ArrayList();
            h(arrayList, this.f5589q, this.f5590r, 2, i6, i7);
            h(arrayList, this.f5583k, this.f5584l, 1, i6, i7);
            v2.b.a(animatorSet, arrayList);
            animatorSet.addListener(new a(i7, l(i6), i6, l(i7)));
            animatorSet.start();
        } else {
            A(i6, i7);
        }
        this.f5574b.s0();
        this.f5574b.v0(z5);
        this.f5574b.F0();
    }

    private boolean f() {
        return (this.f5575c == null || this.f5574b.getEditText() == null) ? false : true;
    }

    private void h(List list, boolean z5, TextView textView, int i6, int i7, int i8) {
        if (textView == null || !z5) {
            return;
        }
        if (i6 == i8 || i6 == i7) {
            list.add(i(textView, i8 == i6));
            if (i8 == i6) {
                list.add(j(textView));
            }
        }
    }

    private ObjectAnimator i(TextView textView, boolean z5) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.ALPHA, z5 ? 1.0f : 0.0f);
        objectAnimatorOfFloat.setDuration(167L);
        objectAnimatorOfFloat.setInterpolator(v2.a.f14086a);
        return objectAnimatorOfFloat;
    }

    private ObjectAnimator j(TextView textView) {
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(textView, (Property<TextView, Float>) View.TRANSLATION_Y, -this.f5579g, 0.0f);
        objectAnimatorOfFloat.setDuration(217L);
        objectAnimatorOfFloat.setInterpolator(v2.a.f14089d);
        return objectAnimatorOfFloat;
    }

    private TextView l(int i6) {
        if (i6 == 1) {
            return this.f5584l;
        }
        if (i6 != 2) {
            return null;
        }
        return this.f5590r;
    }

    private int s(boolean z5, int i6, int i7) {
        return z5 ? this.f5573a.getResources().getDimensionPixelSize(i6) : i7;
    }

    private boolean v(int i6) {
        return (i6 != 1 || this.f5584l == null || TextUtils.isEmpty(this.f5582j)) ? false : true;
    }

    void B(CharSequence charSequence) {
        this.f5585m = charSequence;
        TextView textView = this.f5584l;
        if (textView != null) {
            textView.setContentDescription(charSequence);
        }
    }

    void C(boolean z5) {
        if (this.f5583k == z5) {
            return;
        }
        g();
        if (z5) {
            n0 n0Var = new n0(this.f5573a);
            this.f5584l = n0Var;
            n0Var.setId(u2.e.T);
            this.f5584l.setTextAlignment(5);
            Typeface typeface = this.f5593u;
            if (typeface != null) {
                this.f5584l.setTypeface(typeface);
            }
            D(this.f5586n);
            E(this.f5587o);
            B(this.f5585m);
            this.f5584l.setVisibility(4);
            b0.n0(this.f5584l, 1);
            d(this.f5584l, 0);
        } else {
            t();
            z(this.f5584l, 0);
            this.f5584l = null;
            this.f5574b.s0();
            this.f5574b.F0();
        }
        this.f5583k = z5;
    }

    void D(int i6) {
        this.f5586n = i6;
        TextView textView = this.f5584l;
        if (textView != null) {
            this.f5574b.e0(textView, i6);
        }
    }

    void E(ColorStateList colorStateList) {
        this.f5587o = colorStateList;
        TextView textView = this.f5584l;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    void F(int i6) {
        this.f5591s = i6;
        TextView textView = this.f5590r;
        if (textView != null) {
            v.n(textView, i6);
        }
    }

    void G(boolean z5) {
        if (this.f5589q == z5) {
            return;
        }
        g();
        if (z5) {
            n0 n0Var = new n0(this.f5573a);
            this.f5590r = n0Var;
            n0Var.setId(u2.e.U);
            this.f5590r.setTextAlignment(5);
            Typeface typeface = this.f5593u;
            if (typeface != null) {
                this.f5590r.setTypeface(typeface);
            }
            this.f5590r.setVisibility(4);
            b0.n0(this.f5590r, 1);
            F(this.f5591s);
            H(this.f5592t);
            d(this.f5590r, 1);
        } else {
            u();
            z(this.f5590r, 1);
            this.f5590r = null;
            this.f5574b.s0();
            this.f5574b.F0();
        }
        this.f5589q = z5;
    }

    void H(ColorStateList colorStateList) {
        this.f5592t = colorStateList;
        TextView textView = this.f5590r;
        if (textView == null || colorStateList == null) {
            return;
        }
        textView.setTextColor(colorStateList);
    }

    void J(Typeface typeface) {
        if (typeface != this.f5593u) {
            this.f5593u = typeface;
            I(this.f5584l, typeface);
            I(this.f5590r, typeface);
        }
    }

    void M(CharSequence charSequence) {
        g();
        this.f5582j = charSequence;
        this.f5584l.setText(charSequence);
        int i6 = this.f5580h;
        if (i6 != 1) {
            this.f5581i = 1;
        }
        O(i6, this.f5581i, L(this.f5584l, charSequence));
    }

    void N(CharSequence charSequence) {
        g();
        this.f5588p = charSequence;
        this.f5590r.setText(charSequence);
        int i6 = this.f5580h;
        if (i6 != 2) {
            this.f5581i = 2;
        }
        O(i6, this.f5581i, L(this.f5590r, charSequence));
    }

    void d(TextView textView, int i6) {
        if (this.f5575c == null && this.f5577e == null) {
            LinearLayout linearLayout = new LinearLayout(this.f5573a);
            this.f5575c = linearLayout;
            linearLayout.setOrientation(0);
            this.f5574b.addView(this.f5575c, -1, -2);
            this.f5577e = new FrameLayout(this.f5573a);
            this.f5575c.addView(this.f5577e, new LinearLayout.LayoutParams(0, -2, 1.0f));
            if (this.f5574b.getEditText() != null) {
                e();
            }
        }
        if (w(i6)) {
            this.f5577e.setVisibility(0);
            this.f5577e.addView(textView);
        } else {
            this.f5575c.addView(textView, new LinearLayout.LayoutParams(-2, -2));
        }
        this.f5575c.setVisibility(0);
        this.f5576d++;
    }

    void e() {
        if (f()) {
            EditText editText = this.f5574b.getEditText();
            boolean zG = e3.c.g(this.f5573a);
            LinearLayout linearLayout = this.f5575c;
            int i6 = u2.c.f13746q;
            b0.x0(linearLayout, s(zG, i6, b0.G(editText)), s(zG, u2.c.f13747r, this.f5573a.getResources().getDimensionPixelSize(u2.c.f13745p)), s(zG, i6, b0.F(editText)), 0);
        }
    }

    void g() {
        Animator animator = this.f5578f;
        if (animator != null) {
            animator.cancel();
        }
    }

    boolean k() {
        return v(this.f5581i);
    }

    CharSequence m() {
        return this.f5585m;
    }

    CharSequence n() {
        return this.f5582j;
    }

    int o() {
        TextView textView = this.f5584l;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    ColorStateList p() {
        TextView textView = this.f5584l;
        if (textView != null) {
            return textView.getTextColors();
        }
        return null;
    }

    CharSequence q() {
        return this.f5588p;
    }

    int r() {
        TextView textView = this.f5590r;
        if (textView != null) {
            return textView.getCurrentTextColor();
        }
        return -1;
    }

    void t() {
        this.f5582j = null;
        g();
        if (this.f5580h == 1) {
            this.f5581i = (!this.f5589q || TextUtils.isEmpty(this.f5588p)) ? 0 : 2;
        }
        O(this.f5580h, this.f5581i, L(this.f5584l, null));
    }

    void u() {
        g();
        int i6 = this.f5580h;
        if (i6 == 2) {
            this.f5581i = 0;
        }
        O(i6, this.f5581i, L(this.f5590r, null));
    }

    boolean w(int i6) {
        return i6 == 0 || i6 == 1;
    }

    boolean x() {
        return this.f5583k;
    }

    boolean y() {
        return this.f5589q;
    }

    void z(TextView textView, int i6) {
        ViewGroup viewGroup;
        if (this.f5575c == null) {
            return;
        }
        if (!w(i6) || (viewGroup = this.f5577e) == null) {
            viewGroup = this.f5575c;
        }
        viewGroup.removeView(textView);
        int i7 = this.f5576d - 1;
        this.f5576d = i7;
        K(this.f5575c, i7);
    }
}
