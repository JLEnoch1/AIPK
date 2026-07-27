package com.google.android.material.textfield;

import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.AutoCompleteTextView;
import android.widget.EditText;
import android.widget.Spinner;
import com.google.android.material.textfield.TextInputLayout;
import e0.b0;
import f0.y;

/* JADX INFO: loaded from: classes.dex */
class d extends com.google.android.material.textfield.e {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final boolean f5541q = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final TextWatcher f5542d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final View.OnFocusChangeListener f5543e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final TextInputLayout.e f5544f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final TextInputLayout.f f5545g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final TextInputLayout.g f5546h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f5547i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private boolean f5548j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f5549k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private StateListDrawable f5550l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private h3.g f5551m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private AccessibilityManager f5552n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private ValueAnimator f5553o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private ValueAnimator f5554p;

    class a extends com.google.android.material.internal.i {

        /* JADX INFO: renamed from: com.google.android.material.textfield.d$a$a, reason: collision with other inner class name */
        class RunnableC0051a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ AutoCompleteTextView f5556a;

            RunnableC0051a(AutoCompleteTextView autoCompleteTextView) {
                this.f5556a = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public void run() {
                boolean zIsPopupShowing = this.f5556a.isPopupShowing();
                d.this.E(zIsPopupShowing);
                d.this.f5547i = zIsPopupShowing;
            }
        }

        a() {
        }

        @Override // com.google.android.material.internal.i, android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            AutoCompleteTextView autoCompleteTextViewY = d.y(d.this.f5570a.getEditText());
            if (d.this.f5552n.isTouchExplorationEnabled() && d.D(autoCompleteTextViewY) && !d.this.f5572c.hasFocus()) {
                autoCompleteTextViewY.dismissDropDown();
            }
            autoCompleteTextViewY.post(new RunnableC0051a(autoCompleteTextViewY));
        }
    }

    class b implements ValueAnimator.AnimatorUpdateListener {
        b() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            d.this.f5572c.setAlpha(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    class c implements View.OnFocusChangeListener {
        c() {
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z5) {
            d.this.f5570a.setEndIconActivated(z5);
            if (z5) {
                return;
            }
            d.this.E(false);
            d.this.f5547i = false;
        }
    }

    /* JADX INFO: renamed from: com.google.android.material.textfield.d$d, reason: collision with other inner class name */
    class C0052d extends TextInputLayout.e {
        C0052d(TextInputLayout textInputLayout) {
            super(textInputLayout);
        }

        @Override // com.google.android.material.textfield.TextInputLayout.e, e0.a
        public void g(View view, y yVar) {
            super.g(view, yVar);
            if (!d.D(d.this.f5570a.getEditText())) {
                yVar.W(Spinner.class.getName());
            }
            if (yVar.J()) {
                yVar.h0(null);
            }
        }

        @Override // e0.a
        public void h(View view, AccessibilityEvent accessibilityEvent) {
            super.h(view, accessibilityEvent);
            AutoCompleteTextView autoCompleteTextViewY = d.y(d.this.f5570a.getEditText());
            if (accessibilityEvent.getEventType() == 1 && d.this.f5552n.isTouchExplorationEnabled() && !d.D(d.this.f5570a.getEditText())) {
                d.this.H(autoCompleteTextViewY);
            }
        }
    }

    class e implements TextInputLayout.f {
        e() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.f
        public void a(TextInputLayout textInputLayout) {
            AutoCompleteTextView autoCompleteTextViewY = d.y(textInputLayout.getEditText());
            d.this.F(autoCompleteTextViewY);
            d.this.v(autoCompleteTextViewY);
            d.this.G(autoCompleteTextViewY);
            autoCompleteTextViewY.setThreshold(0);
            autoCompleteTextViewY.removeTextChangedListener(d.this.f5542d);
            autoCompleteTextViewY.addTextChangedListener(d.this.f5542d);
            textInputLayout.setEndIconCheckable(true);
            textInputLayout.setErrorIconDrawable((Drawable) null);
            if (!d.D(autoCompleteTextViewY)) {
                b0.u0(d.this.f5572c, 2);
            }
            textInputLayout.setTextInputAccessibilityDelegate(d.this.f5544f);
            textInputLayout.setEndIconVisible(true);
        }
    }

    class f implements TextInputLayout.g {

        class a implements Runnable {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            final /* synthetic */ AutoCompleteTextView f5563a;

            a(AutoCompleteTextView autoCompleteTextView) {
                this.f5563a = autoCompleteTextView;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f5563a.removeTextChangedListener(d.this.f5542d);
            }
        }

        f() {
        }

        @Override // com.google.android.material.textfield.TextInputLayout.g
        public void a(TextInputLayout textInputLayout, int i6) {
            AutoCompleteTextView autoCompleteTextView = (AutoCompleteTextView) textInputLayout.getEditText();
            if (autoCompleteTextView == null || i6 != 3) {
                return;
            }
            autoCompleteTextView.post(new a(autoCompleteTextView));
            if (autoCompleteTextView.getOnFocusChangeListener() == d.this.f5543e) {
                autoCompleteTextView.setOnFocusChangeListener(null);
            }
            autoCompleteTextView.setOnTouchListener(null);
            if (d.f5541q) {
                autoCompleteTextView.setOnDismissListener(null);
            }
        }
    }

    class g implements View.OnClickListener {
        g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            d.this.H((AutoCompleteTextView) d.this.f5570a.getEditText());
        }
    }

    class h implements View.OnTouchListener {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ AutoCompleteTextView f5566b;

        h(AutoCompleteTextView autoCompleteTextView) {
            this.f5566b = autoCompleteTextView;
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (motionEvent.getAction() == 1) {
                if (d.this.C()) {
                    d.this.f5547i = false;
                }
                d.this.H(this.f5566b);
            }
            return false;
        }
    }

    class i implements AutoCompleteTextView.OnDismissListener {
        i() {
        }

        @Override // android.widget.AutoCompleteTextView.OnDismissListener
        public void onDismiss() {
            d.this.f5547i = true;
            d.this.f5549k = System.currentTimeMillis();
            d.this.E(false);
        }
    }

    class j extends AnimatorListenerAdapter {
        j() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            d dVar = d.this;
            dVar.f5572c.setChecked(dVar.f5548j);
            d.this.f5554p.start();
        }
    }

    d(TextInputLayout textInputLayout) {
        super(textInputLayout);
        this.f5542d = new a();
        this.f5543e = new c();
        this.f5544f = new C0052d(this.f5570a);
        this.f5545g = new e();
        this.f5546h = new f();
        this.f5547i = false;
        this.f5548j = false;
        this.f5549k = Long.MAX_VALUE;
    }

    private h3.g A(float f6, float f7, float f8, int i6) {
        h3.k kVarM = h3.k.a().A(f6).E(f6).s(f7).w(f7).m();
        h3.g gVarM = h3.g.m(this.f5571b, f8);
        gVarM.setShapeAppearanceModel(kVarM);
        gVarM.W(0, i6, 0, i6);
        return gVarM;
    }

    private void B() {
        this.f5554p = z(67, 0.0f, 1.0f);
        ValueAnimator valueAnimatorZ = z(50, 1.0f, 0.0f);
        this.f5553o = valueAnimatorZ;
        valueAnimatorZ.addListener(new j());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean C() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f5549k;
        return jCurrentTimeMillis < 0 || jCurrentTimeMillis > 300;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean D(EditText editText) {
        return editText.getKeyListener() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E(boolean z5) {
        if (this.f5548j != z5) {
            this.f5548j = z5;
            this.f5554p.cancel();
            this.f5553o.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F(AutoCompleteTextView autoCompleteTextView) {
        Drawable drawable;
        if (f5541q) {
            int boxBackgroundMode = this.f5570a.getBoxBackgroundMode();
            if (boxBackgroundMode == 2) {
                drawable = this.f5551m;
            } else if (boxBackgroundMode != 1) {
                return;
            } else {
                drawable = this.f5550l;
            }
            autoCompleteTextView.setDropDownBackgroundDrawable(drawable);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G(AutoCompleteTextView autoCompleteTextView) {
        autoCompleteTextView.setOnTouchListener(new h(autoCompleteTextView));
        autoCompleteTextView.setOnFocusChangeListener(this.f5543e);
        if (f5541q) {
            autoCompleteTextView.setOnDismissListener(new i());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H(AutoCompleteTextView autoCompleteTextView) {
        if (autoCompleteTextView == null) {
            return;
        }
        if (C()) {
            this.f5547i = false;
        }
        if (this.f5547i) {
            this.f5547i = false;
            return;
        }
        if (f5541q) {
            E(!this.f5548j);
        } else {
            this.f5548j = !this.f5548j;
            this.f5572c.toggle();
        }
        if (!this.f5548j) {
            autoCompleteTextView.dismissDropDown();
        } else {
            autoCompleteTextView.requestFocus();
            autoCompleteTextView.showDropDown();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void v(AutoCompleteTextView autoCompleteTextView) {
        if (D(autoCompleteTextView)) {
            return;
        }
        int boxBackgroundMode = this.f5570a.getBoxBackgroundMode();
        h3.g boxBackground = this.f5570a.getBoxBackground();
        int iC = y2.a.c(autoCompleteTextView, u2.a.f13705h);
        int[][] iArr = {new int[]{R.attr.state_pressed}, new int[0]};
        if (boxBackgroundMode == 2) {
            x(autoCompleteTextView, iC, iArr, boxBackground);
        } else if (boxBackgroundMode == 1) {
            w(autoCompleteTextView, iC, iArr, boxBackground);
        }
    }

    private void w(AutoCompleteTextView autoCompleteTextView, int i6, int[][] iArr, h3.g gVar) {
        int boxBackgroundColor = this.f5570a.getBoxBackgroundColor();
        int[] iArr2 = {y2.a.g(i6, boxBackgroundColor, 0.1f), boxBackgroundColor};
        if (f5541q) {
            b0.o0(autoCompleteTextView, new RippleDrawable(new ColorStateList(iArr, iArr2), gVar, gVar));
            return;
        }
        h3.g gVar2 = new h3.g(gVar.B());
        gVar2.U(new ColorStateList(iArr, iArr2));
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{gVar, gVar2});
        int iG = b0.G(autoCompleteTextView);
        int paddingTop = autoCompleteTextView.getPaddingTop();
        int iF = b0.F(autoCompleteTextView);
        int paddingBottom = autoCompleteTextView.getPaddingBottom();
        b0.o0(autoCompleteTextView, layerDrawable);
        b0.x0(autoCompleteTextView, iG, paddingTop, iF, paddingBottom);
    }

    private void x(AutoCompleteTextView autoCompleteTextView, int i6, int[][] iArr, h3.g gVar) {
        LayerDrawable layerDrawable;
        int iC = y2.a.c(autoCompleteTextView, u2.a.f13709l);
        h3.g gVar2 = new h3.g(gVar.B());
        int iG = y2.a.g(i6, iC, 0.1f);
        gVar2.U(new ColorStateList(iArr, new int[]{iG, 0}));
        if (f5541q) {
            gVar2.setTint(iC);
            ColorStateList colorStateList = new ColorStateList(iArr, new int[]{iG, iC});
            h3.g gVar3 = new h3.g(gVar.B());
            gVar3.setTint(-1);
            layerDrawable = new LayerDrawable(new Drawable[]{new RippleDrawable(colorStateList, gVar2, gVar3), gVar});
        } else {
            layerDrawable = new LayerDrawable(new Drawable[]{gVar2, gVar});
        }
        b0.o0(autoCompleteTextView, layerDrawable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static AutoCompleteTextView y(EditText editText) {
        if (editText instanceof AutoCompleteTextView) {
            return (AutoCompleteTextView) editText;
        }
        throw new RuntimeException("EditText needs to be an AutoCompleteTextView if an Exposed Dropdown Menu is being used.");
    }

    private ValueAnimator z(int i6, float... fArr) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.setInterpolator(v2.a.f14086a);
        valueAnimatorOfFloat.setDuration(i6);
        valueAnimatorOfFloat.addUpdateListener(new b());
        return valueAnimatorOfFloat;
    }

    @Override // com.google.android.material.textfield.e
    void a() {
        float dimensionPixelOffset = this.f5571b.getResources().getDimensionPixelOffset(u2.c.K);
        float dimensionPixelOffset2 = this.f5571b.getResources().getDimensionPixelOffset(u2.c.H);
        int dimensionPixelOffset3 = this.f5571b.getResources().getDimensionPixelOffset(u2.c.I);
        h3.g gVarA = A(dimensionPixelOffset, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        h3.g gVarA2 = A(0.0f, dimensionPixelOffset, dimensionPixelOffset2, dimensionPixelOffset3);
        this.f5551m = gVarA;
        StateListDrawable stateListDrawable = new StateListDrawable();
        this.f5550l = stateListDrawable;
        stateListDrawable.addState(new int[]{R.attr.state_above_anchor}, gVarA);
        this.f5550l.addState(new int[0], gVarA2);
        this.f5570a.setEndIconDrawable(e.b.d(this.f5571b, f5541q ? u2.d.f13759d : u2.d.f13760e));
        TextInputLayout textInputLayout = this.f5570a;
        textInputLayout.setEndIconContentDescription(textInputLayout.getResources().getText(u2.h.f13815g));
        this.f5570a.setEndIconOnClickListener(new g());
        this.f5570a.e(this.f5545g);
        this.f5570a.f(this.f5546h);
        B();
        this.f5552n = (AccessibilityManager) this.f5571b.getSystemService("accessibility");
    }

    @Override // com.google.android.material.textfield.e
    boolean b(int i6) {
        return i6 != 0;
    }

    @Override // com.google.android.material.textfield.e
    boolean d() {
        return true;
    }
}
