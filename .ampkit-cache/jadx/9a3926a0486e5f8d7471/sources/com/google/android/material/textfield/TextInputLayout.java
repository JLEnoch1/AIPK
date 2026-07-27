package com.google.android.material.textfield;

import android.R;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.c2;
import androidx.appcompat.widget.f1;
import androidx.appcompat.widget.n0;
import androidx.core.widget.v;
import com.google.android.material.internal.CheckableImageButton;
import e0.b0;
import f0.y;
import h3.k;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class TextInputLayout extends LinearLayout {
    private static final int N0 = u2.i.f13838f;
    private final TextView A;
    private ColorStateList A0;
    private boolean B;
    private int B0;
    private CharSequence C;
    private int C0;
    private boolean D;
    private int D0;
    private h3.g E;
    private int E0;
    private h3.g F;
    private int F0;
    private h3.k G;
    private boolean G0;
    private final int H;
    final com.google.android.material.internal.a H0;
    private int I;
    private boolean I0;
    private int J;
    private boolean J0;
    private int K;
    private ValueAnimator K0;
    private int L;
    private boolean L0;
    private int M;
    private boolean M0;
    private int N;
    private int O;
    private int P;
    private final Rect Q;
    private final Rect R;
    private final RectF S;
    private Typeface T;
    private final CheckableImageButton U;
    private ColorStateList V;
    private boolean W;

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    private PorterDuff.Mode f5462a0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final FrameLayout f5463b;

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    private boolean f5464b0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final LinearLayout f5465c;

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    private Drawable f5466c0;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final LinearLayout f5467d;

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    private int f5468d0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final FrameLayout f5469e;

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    private View.OnLongClickListener f5470e0;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    EditText f5471f;

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    private final LinkedHashSet f5472f0;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CharSequence f5473g;

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    private int f5474g0;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f5475h;

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    private final SparseArray f5476h0;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f5477i;

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    private final CheckableImageButton f5478i0;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final com.google.android.material.textfield.f f5479j;

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    private final LinkedHashSet f5480j0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    boolean f5481k;

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    private ColorStateList f5482k0;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f5483l;

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    private boolean f5484l0;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private boolean f5485m;

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    private PorterDuff.Mode f5486m0;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private TextView f5487n;

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    private boolean f5488n0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f5489o;

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    private Drawable f5490o0;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f5491p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    private int f5492p0;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private CharSequence f5493q;

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    private Drawable f5494q0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f5495r;

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    private View.OnLongClickListener f5496r0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private TextView f5497s;

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    private View.OnLongClickListener f5498s0;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ColorStateList f5499t;

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    private final CheckableImageButton f5500t0;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f5501u;

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    private ColorStateList f5502u0;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ColorStateList f5503v;

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    private ColorStateList f5504v0;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private ColorStateList f5505w;

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    private ColorStateList f5506w0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private CharSequence f5507x;

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    private int f5508x0;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final TextView f5509y;

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    private int f5510y0;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private CharSequence f5511z;

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    private int f5512z0;

    class a implements TextWatcher {
        a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout.this.v0(!r0.M0);
            TextInputLayout textInputLayout = TextInputLayout.this;
            if (textInputLayout.f5481k) {
                textInputLayout.n0(editable.length());
            }
            if (TextInputLayout.this.f5495r) {
                TextInputLayout.this.z0(editable.length());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        }
    }

    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f5478i0.performClick();
            TextInputLayout.this.f5478i0.jumpDrawablesToCurrentState();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.f5471f.requestLayout();
        }
    }

    class d implements ValueAnimator.AnimatorUpdateListener {
        d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.H0.a0(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    public static class e extends e0.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final TextInputLayout f5517d;

        public e(TextInputLayout textInputLayout) {
            this.f5517d = textInputLayout;
        }

        @Override // e0.a
        public void g(View view, y yVar) {
            super.g(view, yVar);
            EditText editText = this.f5517d.getEditText();
            CharSequence text = editText != null ? editText.getText() : null;
            CharSequence hint = this.f5517d.getHint();
            CharSequence error = this.f5517d.getError();
            CharSequence placeholderText = this.f5517d.getPlaceholderText();
            int counterMaxLength = this.f5517d.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.f5517d.getCounterOverflowDescription();
            boolean z5 = !TextUtils.isEmpty(text);
            boolean z6 = !TextUtils.isEmpty(hint);
            boolean z7 = !this.f5517d.N();
            boolean z8 = !TextUtils.isEmpty(error);
            boolean z9 = z8 || !TextUtils.isEmpty(counterOverflowDescription);
            String string = z6 ? hint.toString() : HttpUrl.FRAGMENT_ENCODE_SET;
            if (z5) {
                yVar.s0(text);
            } else if (!TextUtils.isEmpty(string)) {
                yVar.s0(string);
                if (z7 && placeholderText != null) {
                    placeholderText = string + ", " + ((Object) placeholderText);
                    yVar.s0(placeholderText);
                }
            } else if (placeholderText != null) {
                yVar.s0(placeholderText);
            }
            if (!TextUtils.isEmpty(string)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    yVar.h0(string);
                } else {
                    if (z5) {
                        string = ((Object) text) + ", " + string;
                    }
                    yVar.s0(string);
                }
                yVar.p0(!z5);
            }
            if (text == null || text.length() != counterMaxLength) {
                counterMaxLength = -1;
            }
            yVar.i0(counterMaxLength);
            if (z9) {
                if (!z8) {
                    error = counterOverflowDescription;
                }
                yVar.d0(error);
            }
            if (editText != null) {
                editText.setLabelFor(u2.e.U);
            }
        }
    }

    public interface f {
        void a(TextInputLayout textInputLayout);
    }

    public interface g {
        void a(TextInputLayout textInputLayout, int i6);
    }

    static class h extends h0.a {
        public static final Parcelable.Creator<h> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        CharSequence f5518c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        boolean f5519d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        CharSequence f5520e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        CharSequence f5521f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        CharSequence f5522g;

        static class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public h createFromParcel(Parcel parcel) {
                return new h(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public h createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new h(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public h[] newArray(int i6) {
                return new h[i6];
            }
        }

        h(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f5518c = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f5519d = parcel.readInt() == 1;
            this.f5520e = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f5521f = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
            this.f5522g = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(parcel);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.f5518c) + " hint=" + ((Object) this.f5520e) + " helperText=" + ((Object) this.f5521f) + " placeholderText=" + ((Object) this.f5522g) + "}";
        }

        @Override // h0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            TextUtils.writeToParcel(this.f5518c, parcel, i6);
            parcel.writeInt(this.f5519d ? 1 : 0);
            TextUtils.writeToParcel(this.f5520e, parcel, i6);
            TextUtils.writeToParcel(this.f5521f, parcel, i6);
            TextUtils.writeToParcel(this.f5522g, parcel, i6);
        }

        h(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public TextInputLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, u2.a.B);
    }

    private boolean A() {
        return this.B && !TextUtils.isEmpty(this.C) && (this.E instanceof com.google.android.material.textfield.c);
    }

    private void A0() {
        if (this.f5471f == null) {
            return;
        }
        b0.x0(this.f5509y, Q() ? 0 : b0.G(this.f5471f), this.f5471f.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(u2.c.f13748s), this.f5471f.getCompoundPaddingBottom());
    }

    private void B() {
        Iterator it = this.f5472f0.iterator();
        while (it.hasNext()) {
            ((f) it.next()).a(this);
        }
    }

    private void B0() {
        this.f5509y.setVisibility((this.f5507x == null || N()) ? 8 : 0);
        r0();
    }

    private void C(int i6) {
        Iterator it = this.f5480j0.iterator();
        while (it.hasNext()) {
            ((g) it.next()).a(this, i6);
        }
    }

    private void C0(boolean z5, boolean z6) {
        int defaultColor = this.A0.getDefaultColor();
        int colorForState = this.A0.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, defaultColor);
        int colorForState2 = this.A0.getColorForState(new int[]{R.attr.state_activated, R.attr.state_enabled}, defaultColor);
        if (z5) {
            this.O = colorForState2;
        } else if (z6) {
            this.O = colorForState;
        } else {
            this.O = defaultColor;
        }
    }

    private void D(Canvas canvas) {
        h3.g gVar = this.F;
        if (gVar != null) {
            Rect bounds = gVar.getBounds();
            bounds.top = bounds.bottom - this.L;
            this.F.draw(canvas);
        }
    }

    private void D0() {
        if (this.f5471f == null) {
            return;
        }
        b0.x0(this.A, getContext().getResources().getDimensionPixelSize(u2.c.f13748s), this.f5471f.getPaddingTop(), (K() || L()) ? 0 : b0.F(this.f5471f), this.f5471f.getPaddingBottom());
    }

    private void E(Canvas canvas) {
        if (this.B) {
            this.H0.m(canvas);
        }
    }

    private void E0() {
        int visibility = this.A.getVisibility();
        boolean z5 = (this.f5511z == null || N()) ? false : true;
        this.A.setVisibility(z5 ? 0 : 8);
        if (visibility != this.A.getVisibility()) {
            getEndIconDelegate().c(z5);
        }
        r0();
    }

    private void F(boolean z5) {
        ValueAnimator valueAnimator = this.K0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.K0.cancel();
        }
        if (z5 && this.J0) {
            i(0.0f);
        } else {
            this.H0.a0(0.0f);
        }
        if (A() && ((com.google.android.material.textfield.c) this.E).f0()) {
            y();
        }
        this.G0 = true;
        J();
        B0();
        E0();
    }

    private int G(int i6, boolean z5) {
        int compoundPaddingLeft = i6 + this.f5471f.getCompoundPaddingLeft();
        return (this.f5507x == null || z5) ? compoundPaddingLeft : (compoundPaddingLeft - this.f5509y.getMeasuredWidth()) + this.f5509y.getPaddingLeft();
    }

    private int H(int i6, boolean z5) {
        int compoundPaddingRight = i6 - this.f5471f.getCompoundPaddingRight();
        return (this.f5507x == null || !z5) ? compoundPaddingRight : compoundPaddingRight + (this.f5509y.getMeasuredWidth() - this.f5509y.getPaddingRight());
    }

    private boolean I() {
        return this.f5474g0 != 0;
    }

    private void J() {
        TextView textView = this.f5497s;
        if (textView == null || !this.f5495r) {
            return;
        }
        textView.setText((CharSequence) null);
        this.f5497s.setVisibility(4);
    }

    private boolean L() {
        return this.f5500t0.getVisibility() == 0;
    }

    private boolean P() {
        return this.J == 1 && this.f5471f.getMinLines() <= 1;
    }

    private int[] R(CheckableImageButton checkableImageButton) {
        int[] drawableState = getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        return iArrCopyOf;
    }

    private void S() {
        p();
        a0();
        F0();
        k0();
        h();
        if (this.J != 0) {
            u0();
        }
    }

    private void T() {
        if (A()) {
            RectF rectF = this.S;
            this.H0.p(rectF, this.f5471f.getWidth(), this.f5471f.getGravity());
            l(rectF);
            int i6 = this.L;
            this.I = i6;
            rectF.top = 0.0f;
            rectF.bottom = i6;
            rectF.offset(-getPaddingLeft(), 0.0f);
            ((com.google.android.material.textfield.c) this.E).l0(rectF);
        }
    }

    private static void U(ViewGroup viewGroup, boolean z5) {
        int childCount = viewGroup.getChildCount();
        for (int i6 = 0; i6 < childCount; i6++) {
            View childAt = viewGroup.getChildAt(i6);
            childAt.setEnabled(z5);
            if (childAt instanceof ViewGroup) {
                U((ViewGroup) childAt, z5);
            }
        }
    }

    private void X(CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int colorForState = colorStateList.getColorForState(R(checkableImageButton), colorStateList.getDefaultColor());
        Drawable drawableMutate = x.b.r(drawable).mutate();
        x.b.o(drawableMutate, ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    private void Z() {
        TextView textView = this.f5497s;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    private void a0() {
        if (h0()) {
            b0.o0(this.f5471f, this.E);
        }
    }

    private static void b0(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        boolean zM = b0.M(checkableImageButton);
        boolean z5 = onLongClickListener != null;
        boolean z6 = zM || z5;
        checkableImageButton.setFocusable(z6);
        checkableImageButton.setClickable(zM);
        checkableImageButton.setPressable(zM);
        checkableImageButton.setLongClickable(z5);
        b0.u0(checkableImageButton, z6 ? 1 : 2);
    }

    private static void c0(CheckableImageButton checkableImageButton, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnClickListener(onClickListener);
        b0(checkableImageButton, onLongClickListener);
    }

    private static void d0(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        b0(checkableImageButton, onLongClickListener);
    }

    private boolean f0() {
        return (this.f5500t0.getVisibility() == 0 || ((I() && K()) || this.f5511z != null)) && this.f5467d.getMeasuredWidth() > 0;
    }

    private void g() {
        TextView textView = this.f5497s;
        if (textView != null) {
            this.f5463b.addView(textView);
            this.f5497s.setVisibility(0);
        }
    }

    private boolean g0() {
        return !(getStartIconDrawable() == null && this.f5507x == null) && this.f5465c.getMeasuredWidth() > 0;
    }

    private com.google.android.material.textfield.e getEndIconDelegate() {
        com.google.android.material.textfield.e eVar = (com.google.android.material.textfield.e) this.f5476h0.get(this.f5474g0);
        return eVar != null ? eVar : (com.google.android.material.textfield.e) this.f5476h0.get(0);
    }

    private CheckableImageButton getEndIconToUpdateDummyDrawable() {
        if (this.f5500t0.getVisibility() == 0) {
            return this.f5500t0;
        }
        if (I() && K()) {
            return this.f5478i0;
        }
        return null;
    }

    private void h() {
        EditText editText;
        int iG;
        int dimensionPixelSize;
        int iF;
        Resources resources;
        int i6;
        if (this.f5471f == null || this.J != 1) {
            return;
        }
        if (e3.c.h(getContext())) {
            editText = this.f5471f;
            iG = b0.G(editText);
            dimensionPixelSize = getResources().getDimensionPixelSize(u2.c.f13742m);
            iF = b0.F(this.f5471f);
            resources = getResources();
            i6 = u2.c.f13741l;
        } else {
            if (!e3.c.g(getContext())) {
                return;
            }
            editText = this.f5471f;
            iG = b0.G(editText);
            dimensionPixelSize = getResources().getDimensionPixelSize(u2.c.f13740k);
            iF = b0.F(this.f5471f);
            resources = getResources();
            i6 = u2.c.f13739j;
        }
        b0.x0(editText, iG, dimensionPixelSize, iF, resources.getDimensionPixelSize(i6));
    }

    private boolean h0() {
        EditText editText = this.f5471f;
        return (editText == null || this.E == null || editText.getBackground() != null || this.J == 0) ? false : true;
    }

    private void i0() {
        TextView textView = this.f5497s;
        if (textView == null || !this.f5495r) {
            return;
        }
        textView.setText(this.f5493q);
        this.f5497s.setVisibility(0);
        this.f5497s.bringToFront();
    }

    private void j() {
        h3.g gVar = this.E;
        if (gVar == null) {
            return;
        }
        gVar.setShapeAppearanceModel(this.G);
        if (w()) {
            this.E.Y(this.L, this.O);
        }
        int iQ = q();
        this.P = iQ;
        this.E.U(ColorStateList.valueOf(iQ));
        if (this.f5474g0 == 3) {
            this.f5471f.getBackground().invalidateSelf();
        }
        k();
        invalidate();
    }

    private void j0(boolean z5) {
        if (!z5 || getEndIconDrawable() == null) {
            m();
            return;
        }
        Drawable drawableMutate = x.b.r(getEndIconDrawable()).mutate();
        x.b.n(drawableMutate, this.f5479j.o());
        this.f5478i0.setImageDrawable(drawableMutate);
    }

    private void k() {
        if (this.F == null) {
            return;
        }
        if (x()) {
            this.F.U(ColorStateList.valueOf(this.O));
        }
        invalidate();
    }

    private void k0() {
        Resources resources;
        int i6;
        if (this.J == 1) {
            if (e3.c.h(getContext())) {
                resources = getResources();
                i6 = u2.c.f13744o;
            } else {
                if (!e3.c.g(getContext())) {
                    return;
                }
                resources = getResources();
                i6 = u2.c.f13743n;
            }
            this.K = resources.getDimensionPixelSize(i6);
        }
    }

    private void l(RectF rectF) {
        float f6 = rectF.left;
        int i6 = this.H;
        rectF.left = f6 - i6;
        rectF.right += i6;
    }

    private void l0(Rect rect) {
        h3.g gVar = this.F;
        if (gVar != null) {
            int i6 = rect.bottom;
            gVar.setBounds(rect.left, i6 - this.N, rect.right, i6);
        }
    }

    private void m() {
        n(this.f5478i0, this.f5484l0, this.f5482k0, this.f5488n0, this.f5486m0);
    }

    private void m0() {
        if (this.f5487n != null) {
            EditText editText = this.f5471f;
            n0(editText == null ? 0 : editText.getText().length());
        }
    }

    private void n(CheckableImageButton checkableImageButton, boolean z5, ColorStateList colorStateList, boolean z6, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null && (z5 || z6)) {
            drawable = x.b.r(drawable).mutate();
            if (z5) {
                x.b.o(drawable, colorStateList);
            }
            if (z6) {
                x.b.p(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    private void o() {
        n(this.U, this.W, this.V, this.f5464b0, this.f5462a0);
    }

    private static void o0(Context context, TextView textView, int i6, int i7, boolean z5) {
        textView.setContentDescription(context.getString(z5 ? u2.h.f13811c : u2.h.f13810b, Integer.valueOf(i6), Integer.valueOf(i7)));
    }

    private void p() {
        int i6 = this.J;
        if (i6 == 0) {
            this.E = null;
        } else if (i6 == 1) {
            this.E = new h3.g(this.G);
            this.F = new h3.g();
            return;
        } else {
            if (i6 != 2) {
                throw new IllegalArgumentException(this.J + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            this.E = (!this.B || (this.E instanceof com.google.android.material.textfield.c)) ? new h3.g(this.G) : new com.google.android.material.textfield.c(this.G);
        }
        this.F = null;
    }

    private void p0() {
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.f5487n;
        if (textView != null) {
            e0(textView, this.f5485m ? this.f5489o : this.f5491p);
            if (!this.f5485m && (colorStateList2 = this.f5503v) != null) {
                this.f5487n.setTextColor(colorStateList2);
            }
            if (!this.f5485m || (colorStateList = this.f5505w) == null) {
                return;
            }
            this.f5487n.setTextColor(colorStateList);
        }
    }

    private int q() {
        return this.J == 1 ? y2.a.f(y2.a.d(this, u2.a.f13709l, 0), this.P) : this.P;
    }

    private void q0() {
        if (!A() || this.G0 || this.I == this.L) {
            return;
        }
        y();
        T();
    }

    private Rect r(Rect rect) {
        int paddingTop;
        int iH;
        if (this.f5471f == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.R;
        boolean z5 = b0.B(this) == 1;
        rect2.bottom = rect.bottom;
        int i6 = this.J;
        if (i6 == 1) {
            rect2.left = G(rect.left, z5);
            paddingTop = rect.top + this.K;
        } else {
            if (i6 == 2) {
                rect2.left = rect.left + this.f5471f.getPaddingLeft();
                rect2.top = rect.top - v();
                iH = rect.right - this.f5471f.getPaddingRight();
                rect2.right = iH;
                return rect2;
            }
            rect2.left = G(rect.left, z5);
            paddingTop = getPaddingTop();
        }
        rect2.top = paddingTop;
        iH = H(rect.right, z5);
        rect2.right = iH;
        return rect2;
    }

    private boolean r0() {
        boolean z5;
        Drawable drawable;
        EditText editText;
        Drawable drawable2;
        Drawable drawable3;
        Drawable drawable4;
        if (this.f5471f == null) {
            return false;
        }
        boolean z6 = true;
        if (g0()) {
            int measuredWidth = this.f5465c.getMeasuredWidth() - this.f5471f.getPaddingLeft();
            if (this.f5466c0 == null || this.f5468d0 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.f5466c0 = colorDrawable;
                this.f5468d0 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] drawableArrA = v.a(this.f5471f);
            Drawable drawable5 = drawableArrA[0];
            Drawable drawable6 = this.f5466c0;
            if (drawable5 != drawable6) {
                v.i(this.f5471f, drawable6, drawableArrA[1], drawableArrA[2], drawableArrA[3]);
                z5 = true;
            }
            z5 = false;
        } else {
            if (this.f5466c0 != null) {
                Drawable[] drawableArrA2 = v.a(this.f5471f);
                v.i(this.f5471f, null, drawableArrA2[1], drawableArrA2[2], drawableArrA2[3]);
                this.f5466c0 = null;
                z5 = true;
            }
            z5 = false;
        }
        if (f0()) {
            int measuredWidth2 = this.A.getMeasuredWidth() - this.f5471f.getPaddingRight();
            CheckableImageButton endIconToUpdateDummyDrawable = getEndIconToUpdateDummyDrawable();
            if (endIconToUpdateDummyDrawable != null) {
                measuredWidth2 = measuredWidth2 + endIconToUpdateDummyDrawable.getMeasuredWidth() + e0.g.b((ViewGroup.MarginLayoutParams) endIconToUpdateDummyDrawable.getLayoutParams());
            }
            Drawable[] drawableArrA3 = v.a(this.f5471f);
            Drawable drawable7 = this.f5490o0;
            if (drawable7 == null || this.f5492p0 == measuredWidth2) {
                if (drawable7 == null) {
                    ColorDrawable colorDrawable2 = new ColorDrawable();
                    this.f5490o0 = colorDrawable2;
                    this.f5492p0 = measuredWidth2;
                    colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
                }
                Drawable drawable8 = drawableArrA3[2];
                drawable = this.f5490o0;
                if (drawable8 != drawable) {
                    this.f5494q0 = drawable8;
                    editText = this.f5471f;
                    drawable2 = drawableArrA3[0];
                    drawable3 = drawableArrA3[1];
                    drawable4 = drawableArrA3[3];
                } else {
                    z6 = z5;
                }
            } else {
                this.f5492p0 = measuredWidth2;
                drawable7.setBounds(0, 0, measuredWidth2, 1);
                editText = this.f5471f;
                drawable2 = drawableArrA3[0];
                drawable3 = drawableArrA3[1];
                drawable = this.f5490o0;
                drawable4 = drawableArrA3[3];
            }
            v.i(editText, drawable2, drawable3, drawable, drawable4);
        } else {
            if (this.f5490o0 == null) {
                return z5;
            }
            Drawable[] drawableArrA4 = v.a(this.f5471f);
            if (drawableArrA4[2] == this.f5490o0) {
                v.i(this.f5471f, drawableArrA4[0], drawableArrA4[1], this.f5494q0, drawableArrA4[3]);
            } else {
                z6 = z5;
            }
            this.f5490o0 = null;
        }
        return z6;
    }

    private int s(Rect rect, Rect rect2, float f6) {
        return P() ? (int) (rect2.top + f6) : rect.bottom - this.f5471f.getCompoundPaddingBottom();
    }

    private void setEditText(EditText editText) {
        if (this.f5471f != null) {
            throw new IllegalArgumentException("We already have an EditText, can only have one");
        }
        if (this.f5474g0 != 3 && !(editText instanceof TextInputEditText)) {
            Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
        }
        this.f5471f = editText;
        setMinWidth(this.f5475h);
        setMaxWidth(this.f5477i);
        S();
        setTextInputAccessibilityDelegate(new e(this));
        this.H0.g0(this.f5471f.getTypeface());
        this.H0.Y(this.f5471f.getTextSize());
        int gravity = this.f5471f.getGravity();
        this.H0.Q((gravity & (-113)) | 48);
        this.H0.X(gravity);
        this.f5471f.addTextChangedListener(new a());
        if (this.f5504v0 == null) {
            this.f5504v0 = this.f5471f.getHintTextColors();
        }
        if (this.B) {
            if (TextUtils.isEmpty(this.C)) {
                CharSequence hint = this.f5471f.getHint();
                this.f5473g = hint;
                setHint(hint);
                this.f5471f.setHint((CharSequence) null);
            }
            this.D = true;
        }
        if (this.f5487n != null) {
            n0(this.f5471f.getText().length());
        }
        s0();
        this.f5479j.e();
        this.f5465c.bringToFront();
        this.f5467d.bringToFront();
        this.f5469e.bringToFront();
        this.f5500t0.bringToFront();
        B();
        A0();
        D0();
        if (!isEnabled()) {
            editText.setEnabled(false);
        }
        w0(false, true);
    }

    private void setErrorIconVisible(boolean z5) {
        this.f5500t0.setVisibility(z5 ? 0 : 8);
        this.f5469e.setVisibility(z5 ? 8 : 0);
        D0();
        if (I()) {
            return;
        }
        r0();
    }

    private void setHintInternal(CharSequence charSequence) {
        if (TextUtils.equals(charSequence, this.C)) {
            return;
        }
        this.C = charSequence;
        this.H0.e0(charSequence);
        if (this.G0) {
            return;
        }
        T();
    }

    private void setPlaceholderTextEnabled(boolean z5) {
        if (this.f5495r == z5) {
            return;
        }
        if (z5) {
            n0 n0Var = new n0(getContext());
            this.f5497s = n0Var;
            n0Var.setId(u2.e.V);
            b0.n0(this.f5497s, 1);
            setPlaceholderTextAppearance(this.f5501u);
            setPlaceholderTextColor(this.f5499t);
            g();
        } else {
            Z();
            this.f5497s = null;
        }
        this.f5495r = z5;
    }

    private int t(Rect rect, float f6) {
        return P() ? (int) (rect.centerY() - (f6 / 2.0f)) : rect.top + this.f5471f.getCompoundPaddingTop();
    }

    private boolean t0() {
        int iMax;
        if (this.f5471f == null || this.f5471f.getMeasuredHeight() >= (iMax = Math.max(this.f5467d.getMeasuredHeight(), this.f5465c.getMeasuredHeight()))) {
            return false;
        }
        this.f5471f.setMinimumHeight(iMax);
        return true;
    }

    private Rect u(Rect rect) {
        if (this.f5471f == null) {
            throw new IllegalStateException();
        }
        Rect rect2 = this.R;
        float fX = this.H0.x();
        rect2.left = rect.left + this.f5471f.getCompoundPaddingLeft();
        rect2.top = t(rect, fX);
        rect2.right = rect.right - this.f5471f.getCompoundPaddingRight();
        rect2.bottom = s(rect, rect2, fX);
        return rect2;
    }

    private void u0() {
        if (this.J != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.f5463b.getLayoutParams();
            int iV = v();
            if (iV != layoutParams.topMargin) {
                layoutParams.topMargin = iV;
                this.f5463b.requestLayout();
            }
        }
    }

    private int v() {
        float fR;
        if (!this.B) {
            return 0;
        }
        int i6 = this.J;
        if (i6 == 0 || i6 == 1) {
            fR = this.H0.r();
        } else {
            if (i6 != 2) {
                return 0;
            }
            fR = this.H0.r() / 2.0f;
        }
        return (int) fR;
    }

    private boolean w() {
        return this.J == 2 && x();
    }

    private void w0(boolean z5, boolean z6) {
        ColorStateList textColors;
        com.google.android.material.internal.a aVar;
        TextView textView;
        boolean zIsEnabled = isEnabled();
        EditText editText = this.f5471f;
        boolean z7 = (editText == null || TextUtils.isEmpty(editText.getText())) ? false : true;
        EditText editText2 = this.f5471f;
        boolean z8 = editText2 != null && editText2.hasFocus();
        boolean zK = this.f5479j.k();
        ColorStateList colorStateList = this.f5504v0;
        if (colorStateList != null) {
            this.H0.P(colorStateList);
            this.H0.W(this.f5504v0);
        }
        if (!zIsEnabled) {
            ColorStateList colorStateList2 = this.f5504v0;
            int colorForState = colorStateList2 != null ? colorStateList2.getColorForState(new int[]{-16842910}, this.F0) : this.F0;
            this.H0.P(ColorStateList.valueOf(colorForState));
            this.H0.W(ColorStateList.valueOf(colorForState));
        } else if (zK) {
            this.H0.P(this.f5479j.p());
        } else {
            if (this.f5485m && (textView = this.f5487n) != null) {
                aVar = this.H0;
                textColors = textView.getTextColors();
            } else if (z8 && (textColors = this.f5506w0) != null) {
                aVar = this.H0;
            }
            aVar.P(textColors);
        }
        if (z7 || !this.I0 || (isEnabled() && z8)) {
            if (z6 || this.G0) {
                z(z5);
                return;
            }
            return;
        }
        if (z6 || !this.G0) {
            F(z5);
        }
    }

    private boolean x() {
        return this.L > -1 && this.O != 0;
    }

    private void x0() {
        EditText editText;
        if (this.f5497s == null || (editText = this.f5471f) == null) {
            return;
        }
        this.f5497s.setGravity(editText.getGravity());
        this.f5497s.setPadding(this.f5471f.getCompoundPaddingLeft(), this.f5471f.getCompoundPaddingTop(), this.f5471f.getCompoundPaddingRight(), this.f5471f.getCompoundPaddingBottom());
    }

    private void y() {
        if (A()) {
            ((com.google.android.material.textfield.c) this.E).i0();
        }
    }

    private void y0() {
        EditText editText = this.f5471f;
        z0(editText == null ? 0 : editText.getText().length());
    }

    private void z(boolean z5) {
        ValueAnimator valueAnimator = this.K0;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.K0.cancel();
        }
        if (z5 && this.J0) {
            i(1.0f);
        } else {
            this.H0.a0(1.0f);
        }
        this.G0 = false;
        if (A()) {
            T();
        }
        y0();
        B0();
        E0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z0(int i6) {
        if (i6 != 0 || this.G0) {
            J();
        } else {
            i0();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void F0() {
        int currentTextColor;
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.E == null || this.J == 0) {
            return;
        }
        boolean z5 = false;
        boolean z6 = isFocused() || ((editText2 = this.f5471f) != null && editText2.hasFocus());
        boolean z7 = isHovered() || ((editText = this.f5471f) != null && editText.isHovered());
        if (isEnabled()) {
            if (this.f5479j.k()) {
                if (this.A0 == null) {
                    currentTextColor = this.f5479j.o();
                }
                C0(z6, z7);
            } else if (!this.f5485m || (textView = this.f5487n) == null) {
                currentTextColor = z6 ? this.f5512z0 : z7 ? this.f5510y0 : this.f5508x0;
            } else {
                if (this.A0 == null) {
                    currentTextColor = textView.getCurrentTextColor();
                }
                C0(z6, z7);
            }
            if (getErrorIconDrawable() != null && this.f5479j.x() && this.f5479j.k()) {
                z5 = true;
            }
            setErrorIconVisible(z5);
            W();
            Y();
            V();
            if (getEndIconDelegate().d()) {
                j0(this.f5479j.k());
            }
            this.L = (z6 || !isEnabled()) ? this.M : this.N;
            if (this.J == 2) {
                q0();
            }
            if (this.J == 1) {
                this.P = !isEnabled() ? this.C0 : (!z7 || z6) ? z6 ? this.D0 : this.B0 : this.E0;
            }
            j();
        }
        currentTextColor = this.F0;
        this.O = currentTextColor;
        if (getErrorIconDrawable() != null) {
            z5 = true;
        }
        setErrorIconVisible(z5);
        W();
        Y();
        V();
        if (getEndIconDelegate().d()) {
        }
        this.L = (z6 || !isEnabled()) ? this.M : this.N;
        if (this.J == 2) {
        }
        if (this.J == 1) {
        }
        j();
    }

    public boolean K() {
        return this.f5469e.getVisibility() == 0 && this.f5478i0.getVisibility() == 0;
    }

    public boolean M() {
        return this.f5479j.y();
    }

    final boolean N() {
        return this.G0;
    }

    public boolean O() {
        return this.D;
    }

    public boolean Q() {
        return this.U.getVisibility() == 0;
    }

    public void V() {
        X(this.f5478i0, this.f5482k0);
    }

    public void W() {
        X(this.f5500t0, this.f5502u0);
    }

    public void Y() {
        X(this.U, this.V);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i6, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof EditText)) {
            super.addView(view, i6, layoutParams);
            return;
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
        layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
        this.f5463b.addView(view, layoutParams2);
        this.f5463b.setLayoutParams(layoutParams);
        u0();
        setEditText((EditText) view);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i6) {
        EditText editText = this.f5471f;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i6);
            return;
        }
        if (this.f5473g != null) {
            boolean z5 = this.D;
            this.D = false;
            CharSequence hint = editText.getHint();
            this.f5471f.setHint(this.f5473g);
            try {
                super.dispatchProvideAutofillStructure(viewStructure, i6);
                return;
            } finally {
                this.f5471f.setHint(hint);
                this.D = z5;
            }
        }
        viewStructure.setAutofillId(getAutofillId());
        onProvideAutofillStructure(viewStructure, i6);
        onProvideAutofillVirtualStructure(viewStructure, i6);
        viewStructure.setChildCount(this.f5463b.getChildCount());
        for (int i7 = 0; i7 < this.f5463b.getChildCount(); i7++) {
            View childAt = this.f5463b.getChildAt(i7);
            ViewStructure viewStructureNewChild = viewStructure.newChild(i7);
            childAt.dispatchProvideAutofillStructure(viewStructureNewChild, i6);
            if (childAt == this.f5471f) {
                viewStructureNewChild.setHint(getHint());
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.M0 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.M0 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        E(canvas);
        D(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void drawableStateChanged() {
        if (this.L0) {
            return;
        }
        this.L0 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        com.google.android.material.internal.a aVar = this.H0;
        boolean zD0 = aVar != null ? aVar.d0(drawableState) | false : false;
        if (this.f5471f != null) {
            v0(b0.R(this) && isEnabled());
        }
        s0();
        F0();
        if (zD0) {
            invalidate();
        }
        this.L0 = false;
    }

    public void e(f fVar) {
        this.f5472f0.add(fVar);
        if (this.f5471f != null) {
            fVar.a(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    void e0(TextView textView, int i6) {
        boolean z5 = true;
        try {
            v.n(textView, i6);
            if (Build.VERSION.SDK_INT >= 23) {
                if (textView.getTextColors().getDefaultColor() != -65281) {
                    z5 = false;
                }
            }
        } catch (Exception unused) {
        }
        if (z5) {
            v.n(textView, u2.i.f13833a);
            textView.setTextColor(u.c.a(getContext(), u2.b.f13724a));
        }
    }

    public void f(g gVar) {
        this.f5480j0.add(gVar);
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.f5471f;
        return editText != null ? editText.getBaseline() + getPaddingTop() + v() : super.getBaseline();
    }

    h3.g getBoxBackground() {
        int i6 = this.J;
        if (i6 == 1 || i6 == 2) {
            return this.E;
        }
        throw new IllegalStateException();
    }

    public int getBoxBackgroundColor() {
        return this.P;
    }

    public int getBoxBackgroundMode() {
        return this.J;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return this.E.s();
    }

    public float getBoxCornerRadiusBottomStart() {
        return this.E.t();
    }

    public float getBoxCornerRadiusTopEnd() {
        return this.E.E();
    }

    public float getBoxCornerRadiusTopStart() {
        return this.E.D();
    }

    public int getBoxStrokeColor() {
        return this.f5512z0;
    }

    public ColorStateList getBoxStrokeErrorColor() {
        return this.A0;
    }

    public int getBoxStrokeWidth() {
        return this.M;
    }

    public int getBoxStrokeWidthFocused() {
        return this.N;
    }

    public int getCounterMaxLength() {
        return this.f5483l;
    }

    CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.f5481k && this.f5485m && (textView = this.f5487n) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    public ColorStateList getCounterOverflowTextColor() {
        return this.f5503v;
    }

    public ColorStateList getCounterTextColor() {
        return this.f5503v;
    }

    public ColorStateList getDefaultHintTextColor() {
        return this.f5504v0;
    }

    public EditText getEditText() {
        return this.f5471f;
    }

    public CharSequence getEndIconContentDescription() {
        return this.f5478i0.getContentDescription();
    }

    public Drawable getEndIconDrawable() {
        return this.f5478i0.getDrawable();
    }

    public int getEndIconMode() {
        return this.f5474g0;
    }

    CheckableImageButton getEndIconView() {
        return this.f5478i0;
    }

    public CharSequence getError() {
        if (this.f5479j.x()) {
            return this.f5479j.n();
        }
        return null;
    }

    public CharSequence getErrorContentDescription() {
        return this.f5479j.m();
    }

    public int getErrorCurrentTextColors() {
        return this.f5479j.o();
    }

    public Drawable getErrorIconDrawable() {
        return this.f5500t0.getDrawable();
    }

    final int getErrorTextCurrentColor() {
        return this.f5479j.o();
    }

    public CharSequence getHelperText() {
        if (this.f5479j.y()) {
            return this.f5479j.q();
        }
        return null;
    }

    public int getHelperTextCurrentTextColor() {
        return this.f5479j.r();
    }

    public CharSequence getHint() {
        if (this.B) {
            return this.C;
        }
        return null;
    }

    final float getHintCollapsedTextHeight() {
        return this.H0.r();
    }

    final int getHintCurrentCollapsedTextColor() {
        return this.H0.u();
    }

    public ColorStateList getHintTextColor() {
        return this.f5506w0;
    }

    public int getMaxWidth() {
        return this.f5477i;
    }

    public int getMinWidth() {
        return this.f5475h;
    }

    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.f5478i0.getContentDescription();
    }

    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.f5478i0.getDrawable();
    }

    public CharSequence getPlaceholderText() {
        if (this.f5495r) {
            return this.f5493q;
        }
        return null;
    }

    public int getPlaceholderTextAppearance() {
        return this.f5501u;
    }

    public ColorStateList getPlaceholderTextColor() {
        return this.f5499t;
    }

    public CharSequence getPrefixText() {
        return this.f5507x;
    }

    public ColorStateList getPrefixTextColor() {
        return this.f5509y.getTextColors();
    }

    public TextView getPrefixTextView() {
        return this.f5509y;
    }

    public CharSequence getStartIconContentDescription() {
        return this.U.getContentDescription();
    }

    public Drawable getStartIconDrawable() {
        return this.U.getDrawable();
    }

    public CharSequence getSuffixText() {
        return this.f5511z;
    }

    public ColorStateList getSuffixTextColor() {
        return this.A.getTextColors();
    }

    public TextView getSuffixTextView() {
        return this.A;
    }

    public Typeface getTypeface() {
        return this.T;
    }

    void i(float f6) {
        if (this.H0.y() == f6) {
            return;
        }
        if (this.K0 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.K0 = valueAnimator;
            valueAnimator.setInterpolator(v2.a.f14087b);
            this.K0.setDuration(167L);
            this.K0.addUpdateListener(new d());
        }
        this.K0.setFloatValues(this.H0.y(), f6);
        this.K0.start();
    }

    void n0(int i6) {
        boolean z5 = this.f5485m;
        int i7 = this.f5483l;
        if (i7 == -1) {
            this.f5487n.setText(String.valueOf(i6));
            this.f5487n.setContentDescription(null);
            this.f5485m = false;
        } else {
            this.f5485m = i6 > i7;
            o0(getContext(), this.f5487n, i6, this.f5483l, this.f5485m);
            if (z5 != this.f5485m) {
                p0();
            }
            this.f5487n.setText(c0.a.c().j(getContext().getString(u2.h.f13812d, Integer.valueOf(i6), Integer.valueOf(this.f5483l))));
        }
        if (this.f5471f == null || z5 == this.f5485m) {
            return;
        }
        v0(false);
        F0();
        s0();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        super.onLayout(z5, i6, i7, i8, i9);
        EditText editText = this.f5471f;
        if (editText != null) {
            Rect rect = this.Q;
            com.google.android.material.internal.b.a(this, editText, rect);
            l0(rect);
            if (this.B) {
                this.H0.Y(this.f5471f.getTextSize());
                int gravity = this.f5471f.getGravity();
                this.H0.Q((gravity & (-113)) | 48);
                this.H0.X(gravity);
                this.H0.M(r(rect));
                this.H0.U(u(rect));
                this.H0.I();
                if (!A() || this.G0) {
                    return;
                }
                T();
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    protected void onMeasure(int i6, int i7) {
        super.onMeasure(i6, i7);
        boolean zT0 = t0();
        boolean zR0 = r0();
        if (zT0 || zR0) {
            this.f5471f.post(new c());
        }
        x0();
        A0();
        D0();
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof h)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        h hVar = (h) parcelable;
        super.onRestoreInstanceState(hVar.e());
        setError(hVar.f5518c);
        if (hVar.f5519d) {
            this.f5478i0.post(new b());
        }
        setHint(hVar.f5520e);
        setHelperText(hVar.f5521f);
        setPlaceholderText(hVar.f5522g);
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        h hVar = new h(super.onSaveInstanceState());
        if (this.f5479j.k()) {
            hVar.f5518c = getError();
        }
        hVar.f5519d = I() && this.f5478i0.isChecked();
        hVar.f5520e = getHint();
        hVar.f5521f = getHelperText();
        hVar.f5522g = getPlaceholderText();
        return hVar;
    }

    void s0() {
        Drawable background;
        TextView textView;
        int currentTextColor;
        EditText editText = this.f5471f;
        if (editText == null || this.J != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (f1.a(background)) {
            background = background.mutate();
        }
        if (this.f5479j.k()) {
            currentTextColor = this.f5479j.o();
        } else {
            if (!this.f5485m || (textView = this.f5487n) == null) {
                x.b.c(background);
                this.f5471f.refreshDrawableState();
                return;
            }
            currentTextColor = textView.getCurrentTextColor();
        }
        background.setColorFilter(androidx.appcompat.widget.j.e(currentTextColor, PorterDuff.Mode.SRC_IN));
    }

    public void setBoxBackgroundColor(int i6) {
        if (this.P != i6) {
            this.P = i6;
            this.B0 = i6;
            this.D0 = i6;
            this.E0 = i6;
            j();
        }
    }

    public void setBoxBackgroundColorResource(int i6) {
        setBoxBackgroundColor(u.c.a(getContext(), i6));
    }

    public void setBoxBackgroundColorStateList(ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.B0 = defaultColor;
        this.P = defaultColor;
        this.C0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.D0 = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        this.E0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
        j();
    }

    public void setBoxBackgroundMode(int i6) {
        if (i6 == this.J) {
            return;
        }
        this.J = i6;
        if (this.f5471f != null) {
            S();
        }
    }

    public void setBoxStrokeColor(int i6) {
        if (this.f5512z0 != i6) {
            this.f5512z0 = i6;
            F0();
        }
    }

    public void setBoxStrokeColorStateList(ColorStateList colorStateList) {
        int defaultColor;
        if (!colorStateList.isStateful()) {
            if (this.f5512z0 != colorStateList.getDefaultColor()) {
                defaultColor = colorStateList.getDefaultColor();
            }
            F0();
        } else {
            this.f5508x0 = colorStateList.getDefaultColor();
            this.F0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.f5510y0 = colorStateList.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            defaultColor = colorStateList.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
        }
        this.f5512z0 = defaultColor;
        F0();
    }

    public void setBoxStrokeErrorColor(ColorStateList colorStateList) {
        if (this.A0 != colorStateList) {
            this.A0 = colorStateList;
            F0();
        }
    }

    public void setBoxStrokeWidth(int i6) {
        this.M = i6;
        F0();
    }

    public void setBoxStrokeWidthFocused(int i6) {
        this.N = i6;
        F0();
    }

    public void setBoxStrokeWidthFocusedResource(int i6) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i6));
    }

    public void setBoxStrokeWidthResource(int i6) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i6));
    }

    public void setCounterEnabled(boolean z5) {
        if (this.f5481k != z5) {
            if (z5) {
                n0 n0Var = new n0(getContext());
                this.f5487n = n0Var;
                n0Var.setId(u2.e.S);
                Typeface typeface = this.T;
                if (typeface != null) {
                    this.f5487n.setTypeface(typeface);
                }
                this.f5487n.setMaxLines(1);
                this.f5479j.d(this.f5487n, 2);
                e0.g.d((ViewGroup.MarginLayoutParams) this.f5487n.getLayoutParams(), getResources().getDimensionPixelOffset(u2.c.P));
                p0();
                m0();
            } else {
                this.f5479j.z(this.f5487n, 2);
                this.f5487n = null;
            }
            this.f5481k = z5;
        }
    }

    public void setCounterMaxLength(int i6) {
        if (this.f5483l != i6) {
            if (i6 <= 0) {
                i6 = -1;
            }
            this.f5483l = i6;
            if (this.f5481k) {
                m0();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i6) {
        if (this.f5489o != i6) {
            this.f5489o = i6;
            p0();
        }
    }

    public void setCounterOverflowTextColor(ColorStateList colorStateList) {
        if (this.f5505w != colorStateList) {
            this.f5505w = colorStateList;
            p0();
        }
    }

    public void setCounterTextAppearance(int i6) {
        if (this.f5491p != i6) {
            this.f5491p = i6;
            p0();
        }
    }

    public void setCounterTextColor(ColorStateList colorStateList) {
        if (this.f5503v != colorStateList) {
            this.f5503v = colorStateList;
            p0();
        }
    }

    public void setDefaultHintTextColor(ColorStateList colorStateList) {
        this.f5504v0 = colorStateList;
        this.f5506w0 = colorStateList;
        if (this.f5471f != null) {
            v0(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z5) {
        U(this, z5);
        super.setEnabled(z5);
    }

    public void setEndIconActivated(boolean z5) {
        this.f5478i0.setActivated(z5);
    }

    public void setEndIconCheckable(boolean z5) {
        this.f5478i0.setCheckable(z5);
    }

    public void setEndIconContentDescription(int i6) {
        setEndIconContentDescription(i6 != 0 ? getResources().getText(i6) : null);
    }

    public void setEndIconDrawable(int i6) {
        setEndIconDrawable(i6 != 0 ? e.b.d(getContext(), i6) : null);
    }

    public void setEndIconMode(int i6) {
        int i7 = this.f5474g0;
        this.f5474g0 = i6;
        C(i7);
        setEndIconVisible(i6 != 0);
        if (getEndIconDelegate().b(this.J)) {
            getEndIconDelegate().a();
            m();
            return;
        }
        throw new IllegalStateException("The current box background mode " + this.J + " is not supported by the end icon mode " + i6);
    }

    public void setEndIconOnClickListener(View.OnClickListener onClickListener) {
        c0(this.f5478i0, onClickListener, this.f5496r0);
    }

    public void setEndIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f5496r0 = onLongClickListener;
        d0(this.f5478i0, onLongClickListener);
    }

    public void setEndIconTintList(ColorStateList colorStateList) {
        if (this.f5482k0 != colorStateList) {
            this.f5482k0 = colorStateList;
            this.f5484l0 = true;
            m();
        }
    }

    public void setEndIconTintMode(PorterDuff.Mode mode) {
        if (this.f5486m0 != mode) {
            this.f5486m0 = mode;
            this.f5488n0 = true;
            m();
        }
    }

    public void setEndIconVisible(boolean z5) {
        if (K() != z5) {
            this.f5478i0.setVisibility(z5 ? 0 : 8);
            D0();
            r0();
        }
    }

    public void setError(CharSequence charSequence) {
        if (!this.f5479j.x()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            } else {
                setErrorEnabled(true);
            }
        }
        if (TextUtils.isEmpty(charSequence)) {
            this.f5479j.t();
        } else {
            this.f5479j.M(charSequence);
        }
    }

    public void setErrorContentDescription(CharSequence charSequence) {
        this.f5479j.B(charSequence);
    }

    public void setErrorEnabled(boolean z5) {
        this.f5479j.C(z5);
    }

    public void setErrorIconDrawable(int i6) {
        setErrorIconDrawable(i6 != 0 ? e.b.d(getContext(), i6) : null);
        W();
    }

    public void setErrorIconOnClickListener(View.OnClickListener onClickListener) {
        c0(this.f5500t0, onClickListener, this.f5498s0);
    }

    public void setErrorIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f5498s0 = onLongClickListener;
        d0(this.f5500t0, onLongClickListener);
    }

    public void setErrorIconTintList(ColorStateList colorStateList) {
        this.f5502u0 = colorStateList;
        Drawable drawable = this.f5500t0.getDrawable();
        if (drawable != null) {
            drawable = x.b.r(drawable).mutate();
            x.b.o(drawable, colorStateList);
        }
        if (this.f5500t0.getDrawable() != drawable) {
            this.f5500t0.setImageDrawable(drawable);
        }
    }

    public void setErrorIconTintMode(PorterDuff.Mode mode) {
        Drawable drawable = this.f5500t0.getDrawable();
        if (drawable != null) {
            drawable = x.b.r(drawable).mutate();
            x.b.p(drawable, mode);
        }
        if (this.f5500t0.getDrawable() != drawable) {
            this.f5500t0.setImageDrawable(drawable);
        }
    }

    public void setErrorTextAppearance(int i6) {
        this.f5479j.D(i6);
    }

    public void setErrorTextColor(ColorStateList colorStateList) {
        this.f5479j.E(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z5) {
        if (this.I0 != z5) {
            this.I0 = z5;
            v0(false);
        }
    }

    public void setHelperText(CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (M()) {
                setHelperTextEnabled(false);
            }
        } else {
            if (!M()) {
                setHelperTextEnabled(true);
            }
            this.f5479j.N(charSequence);
        }
    }

    public void setHelperTextColor(ColorStateList colorStateList) {
        this.f5479j.H(colorStateList);
    }

    public void setHelperTextEnabled(boolean z5) {
        this.f5479j.G(z5);
    }

    public void setHelperTextTextAppearance(int i6) {
        this.f5479j.F(i6);
    }

    public void setHint(int i6) {
        setHint(i6 != 0 ? getResources().getText(i6) : null);
    }

    public void setHintAnimationEnabled(boolean z5) {
        this.J0 = z5;
    }

    public void setHintEnabled(boolean z5) {
        if (z5 != this.B) {
            this.B = z5;
            if (z5) {
                CharSequence hint = this.f5471f.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.C)) {
                        setHint(hint);
                    }
                    this.f5471f.setHint((CharSequence) null);
                }
                this.D = true;
            } else {
                this.D = false;
                if (!TextUtils.isEmpty(this.C) && TextUtils.isEmpty(this.f5471f.getHint())) {
                    this.f5471f.setHint(this.C);
                }
                setHintInternal(null);
            }
            if (this.f5471f != null) {
                u0();
            }
        }
    }

    public void setHintTextAppearance(int i6) {
        this.H0.N(i6);
        this.f5506w0 = this.H0.q();
        if (this.f5471f != null) {
            v0(false);
            u0();
        }
    }

    public void setHintTextColor(ColorStateList colorStateList) {
        if (this.f5506w0 != colorStateList) {
            if (this.f5504v0 == null) {
                this.H0.P(colorStateList);
            }
            this.f5506w0 = colorStateList;
            if (this.f5471f != null) {
                v0(false);
            }
        }
    }

    public void setMaxWidth(int i6) {
        this.f5477i = i6;
        EditText editText = this.f5471f;
        if (editText == null || i6 == -1) {
            return;
        }
        editText.setMaxWidth(i6);
    }

    public void setMaxWidthResource(int i6) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i6));
    }

    public void setMinWidth(int i6) {
        this.f5475h = i6;
        EditText editText = this.f5471f;
        if (editText == null || i6 == -1) {
            return;
        }
        editText.setMinWidth(i6);
    }

    public void setMinWidthResource(int i6) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i6));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(int i6) {
        setPasswordVisibilityToggleContentDescription(i6 != 0 ? getResources().getText(i6) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(int i6) {
        setPasswordVisibilityToggleDrawable(i6 != 0 ? e.b.d(getContext(), i6) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z5) {
        if (z5 && this.f5474g0 != 1) {
            setEndIconMode(1);
        } else {
            if (z5) {
                return;
            }
            setEndIconMode(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(ColorStateList colorStateList) {
        this.f5482k0 = colorStateList;
        this.f5484l0 = true;
        m();
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(PorterDuff.Mode mode) {
        this.f5486m0 = mode;
        this.f5488n0 = true;
        m();
    }

    public void setPlaceholderText(CharSequence charSequence) {
        if (this.f5495r && TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.f5495r) {
                setPlaceholderTextEnabled(true);
            }
            this.f5493q = charSequence;
        }
        y0();
    }

    public void setPlaceholderTextAppearance(int i6) {
        this.f5501u = i6;
        TextView textView = this.f5497s;
        if (textView != null) {
            v.n(textView, i6);
        }
    }

    public void setPlaceholderTextColor(ColorStateList colorStateList) {
        if (this.f5499t != colorStateList) {
            this.f5499t = colorStateList;
            TextView textView = this.f5497s;
            if (textView == null || colorStateList == null) {
                return;
            }
            textView.setTextColor(colorStateList);
        }
    }

    public void setPrefixText(CharSequence charSequence) {
        this.f5507x = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.f5509y.setText(charSequence);
        B0();
    }

    public void setPrefixTextAppearance(int i6) {
        v.n(this.f5509y, i6);
    }

    public void setPrefixTextColor(ColorStateList colorStateList) {
        this.f5509y.setTextColor(colorStateList);
    }

    public void setStartIconCheckable(boolean z5) {
        this.U.setCheckable(z5);
    }

    public void setStartIconContentDescription(int i6) {
        setStartIconContentDescription(i6 != 0 ? getResources().getText(i6) : null);
    }

    public void setStartIconDrawable(int i6) {
        setStartIconDrawable(i6 != 0 ? e.b.d(getContext(), i6) : null);
    }

    public void setStartIconOnClickListener(View.OnClickListener onClickListener) {
        c0(this.U, onClickListener, this.f5470e0);
    }

    public void setStartIconOnLongClickListener(View.OnLongClickListener onLongClickListener) {
        this.f5470e0 = onLongClickListener;
        d0(this.U, onLongClickListener);
    }

    public void setStartIconTintList(ColorStateList colorStateList) {
        if (this.V != colorStateList) {
            this.V = colorStateList;
            this.W = true;
            o();
        }
    }

    public void setStartIconTintMode(PorterDuff.Mode mode) {
        if (this.f5462a0 != mode) {
            this.f5462a0 = mode;
            this.f5464b0 = true;
            o();
        }
    }

    public void setStartIconVisible(boolean z5) {
        if (Q() != z5) {
            this.U.setVisibility(z5 ? 0 : 8);
            A0();
            r0();
        }
    }

    public void setSuffixText(CharSequence charSequence) {
        this.f5511z = TextUtils.isEmpty(charSequence) ? null : charSequence;
        this.A.setText(charSequence);
        E0();
    }

    public void setSuffixTextAppearance(int i6) {
        v.n(this.A, i6);
    }

    public void setSuffixTextColor(ColorStateList colorStateList) {
        this.A.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(e eVar) {
        EditText editText = this.f5471f;
        if (editText != null) {
            b0.l0(editText, eVar);
        }
    }

    public void setTypeface(Typeface typeface) {
        if (typeface != this.T) {
            this.T = typeface;
            this.H0.g0(typeface);
            this.f5479j.J(typeface);
            TextView textView = this.f5487n;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    void v0(boolean z5) {
        w0(z5, false);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v150 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v47, types: [boolean, int] */
    public TextInputLayout(Context context, AttributeSet attributeSet, int i6) {
        int i7;
        ?? r22;
        int colorForState;
        int i8 = N0;
        super(i3.a.c(context, attributeSet, i6, i8), attributeSet, i6);
        this.f5475h = -1;
        this.f5477i = -1;
        this.f5479j = new com.google.android.material.textfield.f(this);
        this.Q = new Rect();
        this.R = new Rect();
        this.S = new RectF();
        this.f5472f0 = new LinkedHashSet();
        this.f5474g0 = 0;
        SparseArray sparseArray = new SparseArray();
        this.f5476h0 = sparseArray;
        this.f5480j0 = new LinkedHashSet();
        com.google.android.material.internal.a aVar = new com.google.android.material.internal.a(this);
        this.H0 = aVar;
        Context context2 = getContext();
        setOrientation(1);
        setWillNotDraw(false);
        setAddStatesFromChildren(true);
        FrameLayout frameLayout = new FrameLayout(context2);
        this.f5463b = frameLayout;
        frameLayout.setAddStatesFromChildren(true);
        addView(frameLayout);
        LinearLayout linearLayout = new LinearLayout(context2);
        this.f5465c = linearLayout;
        linearLayout.setOrientation(0);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388611));
        frameLayout.addView(linearLayout);
        LinearLayout linearLayout2 = new LinearLayout(context2);
        this.f5467d = linearLayout2;
        linearLayout2.setOrientation(0);
        linearLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1, 8388613));
        frameLayout.addView(linearLayout2);
        FrameLayout frameLayout2 = new FrameLayout(context2);
        this.f5469e = frameLayout2;
        frameLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -1));
        TimeInterpolator timeInterpolator = v2.a.f14086a;
        aVar.f0(timeInterpolator);
        aVar.c0(timeInterpolator);
        aVar.Q(8388659);
        int[] iArr = u2.j.D4;
        int i9 = u2.j.Y4;
        int i10 = u2.j.W4;
        int i11 = u2.j.f13933l5;
        int i12 = u2.j.q5;
        int i13 = u2.j.u5;
        c2 c2VarI = com.google.android.material.internal.j.i(context2, attributeSet, iArr, i6, i8, i9, i10, i11, i12, i13);
        this.B = c2VarI.a(u2.j.t5, true);
        setHint(c2VarI.p(u2.j.I4));
        this.J0 = c2VarI.a(u2.j.s5, true);
        this.I0 = c2VarI.a(u2.j.n5, true);
        int i14 = u2.j.H4;
        if (c2VarI.s(i14)) {
            i7 = -1;
            setMinWidth(c2VarI.f(i14, -1));
        } else {
            i7 = -1;
        }
        int i15 = u2.j.G4;
        if (c2VarI.s(i15)) {
            setMaxWidth(c2VarI.f(i15, i7));
        }
        this.G = h3.k.e(context2, attributeSet, i6, i8).m();
        this.H = context2.getResources().getDimensionPixelOffset(u2.c.M);
        this.K = c2VarI.e(u2.j.L4, 0);
        this.M = c2VarI.f(u2.j.S4, context2.getResources().getDimensionPixelSize(u2.c.N));
        this.N = c2VarI.f(u2.j.T4, context2.getResources().getDimensionPixelSize(u2.c.O));
        this.L = this.M;
        float fD = c2VarI.d(u2.j.P4, -1.0f);
        float fD2 = c2VarI.d(u2.j.O4, -1.0f);
        float fD3 = c2VarI.d(u2.j.M4, -1.0f);
        float fD4 = c2VarI.d(u2.j.N4, -1.0f);
        k.b bVarV = this.G.v();
        if (fD >= 0.0f) {
            bVarV.A(fD);
        }
        if (fD2 >= 0.0f) {
            bVarV.E(fD2);
        }
        if (fD3 >= 0.0f) {
            bVarV.w(fD3);
        }
        if (fD4 >= 0.0f) {
            bVarV.s(fD4);
        }
        this.G = bVarV.m();
        ColorStateList colorStateListB = e3.c.b(context2, c2VarI, u2.j.J4);
        if (colorStateListB != null) {
            int defaultColor = colorStateListB.getDefaultColor();
            this.B0 = defaultColor;
            this.P = defaultColor;
            if (colorStateListB.isStateful()) {
                this.C0 = colorStateListB.getColorForState(new int[]{-16842910}, -1);
                this.D0 = colorStateListB.getColorForState(new int[]{R.attr.state_focused, R.attr.state_enabled}, -1);
                colorForState = colorStateListB.getColorForState(new int[]{R.attr.state_hovered, R.attr.state_enabled}, -1);
            } else {
                this.D0 = this.B0;
                ColorStateList colorStateListC = e.b.c(context2, u2.b.f13726c);
                this.C0 = colorStateListC.getColorForState(new int[]{-16842910}, -1);
                colorForState = colorStateListC.getColorForState(new int[]{R.attr.state_hovered}, -1);
            }
            this.E0 = colorForState;
        } else {
            this.P = 0;
            this.B0 = 0;
            this.C0 = 0;
            this.D0 = 0;
            this.E0 = 0;
        }
        int i16 = u2.j.F4;
        if (c2VarI.s(i16)) {
            ColorStateList colorStateListC2 = c2VarI.c(i16);
            this.f5506w0 = colorStateListC2;
            this.f5504v0 = colorStateListC2;
        }
        int i17 = u2.j.Q4;
        ColorStateList colorStateListB2 = e3.c.b(context2, c2VarI, i17);
        this.f5512z0 = c2VarI.b(i17, 0);
        this.f5508x0 = u.c.a(context2, u2.b.f13727d);
        this.F0 = u.c.a(context2, u2.b.f13728e);
        this.f5510y0 = u.c.a(context2, u2.b.f13729f);
        if (colorStateListB2 != null) {
            setBoxStrokeColorStateList(colorStateListB2);
        }
        int i18 = u2.j.R4;
        if (c2VarI.s(i18)) {
            setBoxStrokeErrorColor(e3.c.b(context2, c2VarI, i18));
        }
        if (c2VarI.n(i13, -1) != -1) {
            r22 = 0;
            setHintTextAppearance(c2VarI.n(i13, 0));
        } else {
            r22 = 0;
        }
        int iN = c2VarI.n(i11, r22);
        CharSequence charSequenceP = c2VarI.p(u2.j.f13898g5);
        boolean zA = c2VarI.a(u2.j.f13905h5, r22);
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int i19 = u2.g.f13792c;
        CheckableImageButton checkableImageButton = (CheckableImageButton) layoutInflaterFrom.inflate(i19, linearLayout2, (boolean) r22);
        this.f5500t0 = checkableImageButton;
        checkableImageButton.setId(u2.e.R);
        checkableImageButton.setVisibility(8);
        if (e3.c.g(context2)) {
            e0.g.d((ViewGroup.MarginLayoutParams) checkableImageButton.getLayoutParams(), r22);
        }
        int i20 = u2.j.f13912i5;
        if (c2VarI.s(i20)) {
            setErrorIconDrawable(c2VarI.g(i20));
        }
        int i21 = u2.j.f13919j5;
        if (c2VarI.s(i21)) {
            setErrorIconTintList(e3.c.b(context2, c2VarI, i21));
        }
        int i22 = u2.j.f13926k5;
        if (c2VarI.s(i22)) {
            setErrorIconTintMode(com.google.android.material.internal.l.e(c2VarI.k(i22, -1), null));
        }
        checkableImageButton.setContentDescription(getResources().getText(u2.h.f13814f));
        b0.u0(checkableImageButton, 2);
        checkableImageButton.setClickable(false);
        checkableImageButton.setPressable(false);
        checkableImageButton.setFocusable(false);
        int iN2 = c2VarI.n(i12, 0);
        boolean zA2 = c2VarI.a(u2.j.p5, false);
        CharSequence charSequenceP2 = c2VarI.p(u2.j.o5);
        int iN3 = c2VarI.n(u2.j.C5, 0);
        CharSequence charSequenceP3 = c2VarI.p(u2.j.B5);
        int iN4 = c2VarI.n(u2.j.F5, 0);
        CharSequence charSequenceP4 = c2VarI.p(u2.j.E5);
        int iN5 = c2VarI.n(u2.j.N5, 0);
        CharSequence charSequenceP5 = c2VarI.p(u2.j.M5);
        boolean zA3 = c2VarI.a(u2.j.U4, false);
        setCounterMaxLength(c2VarI.k(u2.j.V4, -1));
        this.f5491p = c2VarI.n(i9, 0);
        this.f5489o = c2VarI.n(i10, 0);
        CheckableImageButton checkableImageButton2 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(u2.g.f13793d, (ViewGroup) linearLayout, false);
        this.U = checkableImageButton2;
        checkableImageButton2.setVisibility(8);
        if (e3.c.g(context2)) {
            e0.g.c((ViewGroup.MarginLayoutParams) checkableImageButton2.getLayoutParams(), 0);
        }
        setStartIconOnClickListener(null);
        setStartIconOnLongClickListener(null);
        int i23 = u2.j.J5;
        if (c2VarI.s(i23)) {
            setStartIconDrawable(c2VarI.g(i23));
            int i24 = u2.j.I5;
            if (c2VarI.s(i24)) {
                setStartIconContentDescription(c2VarI.p(i24));
            }
            setStartIconCheckable(c2VarI.a(u2.j.H5, true));
        }
        int i25 = u2.j.K5;
        if (c2VarI.s(i25)) {
            setStartIconTintList(e3.c.b(context2, c2VarI, i25));
        }
        int i26 = u2.j.L5;
        if (c2VarI.s(i26)) {
            setStartIconTintMode(com.google.android.material.internal.l.e(c2VarI.k(i26, -1), null));
        }
        setBoxBackgroundMode(c2VarI.k(u2.j.K4, 0));
        CheckableImageButton checkableImageButton3 = (CheckableImageButton) LayoutInflater.from(getContext()).inflate(i19, (ViewGroup) frameLayout2, false);
        this.f5478i0 = checkableImageButton3;
        frameLayout2.addView(checkableImageButton3);
        checkableImageButton3.setVisibility(8);
        if (e3.c.g(context2)) {
            e0.g.d((ViewGroup.MarginLayoutParams) checkableImageButton3.getLayoutParams(), 0);
        }
        sparseArray.append(-1, new com.google.android.material.textfield.b(this));
        sparseArray.append(0, new com.google.android.material.textfield.h(this));
        sparseArray.append(1, new i(this));
        sparseArray.append(2, new com.google.android.material.textfield.a(this));
        sparseArray.append(3, new com.google.android.material.textfield.d(this));
        int i27 = u2.j.f13877d5;
        if (c2VarI.s(i27)) {
            setEndIconMode(c2VarI.k(i27, 0));
            int i28 = u2.j.f13870c5;
            if (c2VarI.s(i28)) {
                setEndIconDrawable(c2VarI.g(i28));
            }
            int i29 = u2.j.f13863b5;
            if (c2VarI.s(i29)) {
                setEndIconContentDescription(c2VarI.p(i29));
            }
            setEndIconCheckable(c2VarI.a(u2.j.f13856a5, true));
        } else {
            int i30 = u2.j.y5;
            if (c2VarI.s(i30)) {
                setEndIconMode(c2VarI.a(i30, false) ? 1 : 0);
                setEndIconDrawable(c2VarI.g(u2.j.x5));
                setEndIconContentDescription(c2VarI.p(u2.j.w5));
                int i31 = u2.j.z5;
                if (c2VarI.s(i31)) {
                    setEndIconTintList(e3.c.b(context2, c2VarI, i31));
                }
                int i32 = u2.j.A5;
                if (c2VarI.s(i32)) {
                    setEndIconTintMode(com.google.android.material.internal.l.e(c2VarI.k(i32, -1), null));
                }
            }
        }
        if (!c2VarI.s(u2.j.y5)) {
            int i33 = u2.j.f13884e5;
            if (c2VarI.s(i33)) {
                setEndIconTintList(e3.c.b(context2, c2VarI, i33));
            }
            int i34 = u2.j.f13891f5;
            if (c2VarI.s(i34)) {
                setEndIconTintMode(com.google.android.material.internal.l.e(c2VarI.k(i34, -1), null));
            }
        }
        n0 n0Var = new n0(context2);
        this.f5509y = n0Var;
        n0Var.setId(u2.e.W);
        n0Var.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        b0.n0(n0Var, 1);
        linearLayout.addView(checkableImageButton2);
        linearLayout.addView(n0Var);
        n0 n0Var2 = new n0(context2);
        this.A = n0Var2;
        n0Var2.setId(u2.e.X);
        n0Var2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2, 80));
        b0.n0(n0Var2, 1);
        linearLayout2.addView(n0Var2);
        linearLayout2.addView(checkableImageButton);
        linearLayout2.addView(frameLayout2);
        setHelperTextEnabled(zA2);
        setHelperText(charSequenceP2);
        setHelperTextTextAppearance(iN2);
        setErrorEnabled(zA);
        setErrorTextAppearance(iN);
        setErrorContentDescription(charSequenceP);
        setCounterTextAppearance(this.f5491p);
        setCounterOverflowTextAppearance(this.f5489o);
        setPlaceholderText(charSequenceP3);
        setPlaceholderTextAppearance(iN3);
        setPrefixText(charSequenceP4);
        setPrefixTextAppearance(iN4);
        setSuffixText(charSequenceP5);
        setSuffixTextAppearance(iN5);
        int i35 = u2.j.m5;
        if (c2VarI.s(i35)) {
            setErrorTextColor(c2VarI.c(i35));
        }
        int i36 = u2.j.r5;
        if (c2VarI.s(i36)) {
            setHelperTextColor(c2VarI.c(i36));
        }
        int i37 = u2.j.v5;
        if (c2VarI.s(i37)) {
            setHintTextColor(c2VarI.c(i37));
        }
        int i38 = u2.j.Z4;
        if (c2VarI.s(i38)) {
            setCounterTextColor(c2VarI.c(i38));
        }
        int i39 = u2.j.X4;
        if (c2VarI.s(i39)) {
            setCounterOverflowTextColor(c2VarI.c(i39));
        }
        int i40 = u2.j.D5;
        if (c2VarI.s(i40)) {
            setPlaceholderTextColor(c2VarI.c(i40));
        }
        int i41 = u2.j.G5;
        if (c2VarI.s(i41)) {
            setPrefixTextColor(c2VarI.c(i41));
        }
        int i42 = u2.j.O5;
        if (c2VarI.s(i42)) {
            setSuffixTextColor(c2VarI.c(i42));
        }
        setCounterEnabled(zA3);
        setEnabled(c2VarI.a(u2.j.E4, true));
        c2VarI.w();
        b0.u0(this, 2);
        if (Build.VERSION.SDK_INT >= 26) {
            b0.v0(this, 1);
        }
    }

    public void setEndIconContentDescription(CharSequence charSequence) {
        if (getEndIconContentDescription() != charSequence) {
            this.f5478i0.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(Drawable drawable) {
        this.f5478i0.setImageDrawable(drawable);
        V();
    }

    public void setErrorIconDrawable(Drawable drawable) {
        this.f5500t0.setImageDrawable(drawable);
        setErrorIconVisible(drawable != null && this.f5479j.x());
    }

    public void setHint(CharSequence charSequence) {
        if (this.B) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(CharSequence charSequence) {
        this.f5478i0.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(Drawable drawable) {
        this.f5478i0.setImageDrawable(drawable);
    }

    public void setStartIconContentDescription(CharSequence charSequence) {
        if (getStartIconContentDescription() != charSequence) {
            this.U.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(Drawable drawable) {
        this.U.setImageDrawable(drawable);
        if (drawable != null) {
            setStartIconVisible(true);
            Y();
        } else {
            setStartIconVisible(false);
            setStartIconOnClickListener(null);
            setStartIconOnLongClickListener(null);
            setStartIconContentDescription((CharSequence) null);
        }
    }
}
