package com.google.android.material.button;

import android.R;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.Button;
import android.widget.Checkable;
import android.widget.CompoundButton;
import androidx.appcompat.widget.f;
import androidx.core.widget.v;
import com.google.android.material.internal.j;
import com.google.android.material.internal.l;
import e0.b0;
import h3.h;
import h3.k;
import h3.n;
import java.util.Iterator;
import java.util.LinkedHashSet;
import u2.i;

/* JADX INFO: loaded from: classes.dex */
public class MaterialButton extends f implements Checkable, n {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final int[] f5117q = {R.attr.state_checkable};

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private static final int[] f5118r = {R.attr.state_checked};

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final int f5119s = i.f13840h;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.google.android.material.button.a f5120d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final LinkedHashSet f5121e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f5122f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private PorterDuff.Mode f5123g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private ColorStateList f5124h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Drawable f5125i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f5126j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f5127k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f5128l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private int f5129m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private boolean f5130n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f5131o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f5132p;

    public interface a {
        void a(MaterialButton materialButton, boolean z5);
    }

    interface b {
        void a(MaterialButton materialButton, boolean z5);
    }

    static class c extends h0.a {
        public static final Parcelable.Creator<c> CREATOR = new a();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        boolean f5133c;

        static class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public c createFromParcel(Parcel parcel) {
                return new c(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public c createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new c(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public c[] newArray(int i6) {
                return new c[i6];
            }
        }

        public c(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            if (classLoader == null) {
                getClass().getClassLoader();
            }
            f(parcel);
        }

        private void f(Parcel parcel) {
            this.f5133c = parcel.readInt() == 1;
        }

        @Override // h0.a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i6) {
            super.writeToParcel(parcel, i6);
            parcel.writeInt(this.f5133c ? 1 : 0);
        }

        public c(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public MaterialButton(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, u2.a.f13715r);
    }

    private boolean c() {
        int i6 = this.f5132p;
        return i6 == 3 || i6 == 4;
    }

    private boolean d() {
        int i6 = this.f5132p;
        return i6 == 1 || i6 == 2;
    }

    private boolean e() {
        int i6 = this.f5132p;
        return i6 == 16 || i6 == 32;
    }

    private boolean f() {
        return b0.B(this) == 1;
    }

    private boolean g() {
        com.google.android.material.button.a aVar = this.f5120d;
        return (aVar == null || aVar.o()) ? false : true;
    }

    private String getA11yClassName() {
        return (b() ? CompoundButton.class : Button.class).getName();
    }

    private int getTextHeight() {
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        Rect rect = new Rect();
        paint.getTextBounds(string, 0, string.length(), rect);
        return Math.min(rect.height(), getLayout().getHeight());
    }

    private int getTextWidth() {
        TextPaint paint = getPaint();
        String string = getText().toString();
        if (getTransformationMethod() != null) {
            string = getTransformationMethod().getTransformation(string, this).toString();
        }
        return Math.min((int) paint.measureText(string), getLayout().getEllipsizedWidth());
    }

    private void i() {
        if (d()) {
            v.i(this, this.f5125i, null, null, null);
        } else if (c()) {
            v.i(this, null, null, this.f5125i, null);
        } else if (e()) {
            v.i(this, null, this.f5125i, null, null);
        }
    }

    private void j(boolean z5) {
        Drawable drawable = this.f5125i;
        if (drawable != null) {
            Drawable drawableMutate = x.b.r(drawable).mutate();
            this.f5125i = drawableMutate;
            x.b.o(drawableMutate, this.f5124h);
            PorterDuff.Mode mode = this.f5123g;
            if (mode != null) {
                x.b.p(this.f5125i, mode);
            }
            int intrinsicWidth = this.f5126j;
            if (intrinsicWidth == 0) {
                intrinsicWidth = this.f5125i.getIntrinsicWidth();
            }
            int intrinsicHeight = this.f5126j;
            if (intrinsicHeight == 0) {
                intrinsicHeight = this.f5125i.getIntrinsicHeight();
            }
            Drawable drawable2 = this.f5125i;
            int i6 = this.f5127k;
            int i7 = this.f5128l;
            drawable2.setBounds(i6, i7, intrinsicWidth + i6, intrinsicHeight + i7);
        }
        if (z5) {
            i();
            return;
        }
        Drawable[] drawableArrA = v.a(this);
        boolean z6 = false;
        Drawable drawable3 = drawableArrA[0];
        Drawable drawable4 = drawableArrA[1];
        Drawable drawable5 = drawableArrA[2];
        if ((d() && drawable3 != this.f5125i) || ((c() && drawable5 != this.f5125i) || (e() && drawable4 != this.f5125i))) {
            z6 = true;
        }
        if (z6) {
            i();
        }
    }

    private void k(int i6, int i7) {
        if (this.f5125i == null || getLayout() == null) {
            return;
        }
        if (!d() && !c()) {
            if (e()) {
                this.f5127k = 0;
                if (this.f5132p == 16) {
                    this.f5128l = 0;
                    j(false);
                    return;
                }
                int intrinsicHeight = this.f5126j;
                if (intrinsicHeight == 0) {
                    intrinsicHeight = this.f5125i.getIntrinsicHeight();
                }
                int textHeight = (((((i7 - getTextHeight()) - getPaddingTop()) - intrinsicHeight) - this.f5129m) - getPaddingBottom()) / 2;
                if (this.f5128l != textHeight) {
                    this.f5128l = textHeight;
                    j(false);
                }
                return;
            }
            return;
        }
        this.f5128l = 0;
        int i8 = this.f5132p;
        if (i8 == 1 || i8 == 3) {
            this.f5127k = 0;
            j(false);
            return;
        }
        int intrinsicWidth = this.f5126j;
        if (intrinsicWidth == 0) {
            intrinsicWidth = this.f5125i.getIntrinsicWidth();
        }
        int textWidth = (((((i6 - getTextWidth()) - b0.F(this)) - intrinsicWidth) - this.f5129m) - b0.G(this)) / 2;
        if (f() != (this.f5132p == 4)) {
            textWidth = -textWidth;
        }
        if (this.f5127k != textWidth) {
            this.f5127k = textWidth;
            j(false);
        }
    }

    public void a(a aVar) {
        this.f5121e.add(aVar);
    }

    public boolean b() {
        com.google.android.material.button.a aVar = this.f5120d;
        return aVar != null && aVar.p();
    }

    @Override // android.view.View
    public ColorStateList getBackgroundTintList() {
        return getSupportBackgroundTintList();
    }

    @Override // android.view.View
    public PorterDuff.Mode getBackgroundTintMode() {
        return getSupportBackgroundTintMode();
    }

    public int getCornerRadius() {
        if (g()) {
            return this.f5120d.b();
        }
        return 0;
    }

    public Drawable getIcon() {
        return this.f5125i;
    }

    public int getIconGravity() {
        return this.f5132p;
    }

    public int getIconPadding() {
        return this.f5129m;
    }

    public int getIconSize() {
        return this.f5126j;
    }

    public ColorStateList getIconTint() {
        return this.f5124h;
    }

    public PorterDuff.Mode getIconTintMode() {
        return this.f5123g;
    }

    public int getInsetBottom() {
        return this.f5120d.c();
    }

    public int getInsetTop() {
        return this.f5120d.d();
    }

    public ColorStateList getRippleColor() {
        if (g()) {
            return this.f5120d.h();
        }
        return null;
    }

    public k getShapeAppearanceModel() {
        if (g()) {
            return this.f5120d.i();
        }
        throw new IllegalStateException("Attempted to get ShapeAppearanceModel from a MaterialButton which has an overwritten background.");
    }

    public ColorStateList getStrokeColor() {
        if (g()) {
            return this.f5120d.j();
        }
        return null;
    }

    public int getStrokeWidth() {
        if (g()) {
            return this.f5120d.k();
        }
        return 0;
    }

    @Override // androidx.appcompat.widget.f
    public ColorStateList getSupportBackgroundTintList() {
        return g() ? this.f5120d.l() : super.getSupportBackgroundTintList();
    }

    @Override // androidx.appcompat.widget.f
    public PorterDuff.Mode getSupportBackgroundTintMode() {
        return g() ? this.f5120d.m() : super.getSupportBackgroundTintMode();
    }

    public void h(a aVar) {
        this.f5121e.remove(aVar);
    }

    @Override // android.widget.Checkable
    public boolean isChecked() {
        return this.f5130n;
    }

    @Override // android.widget.TextView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (g()) {
            h.f(this, this.f5120d.f());
        }
    }

    @Override // android.widget.TextView, android.view.View
    protected int[] onCreateDrawableState(int i6) {
        int[] iArrOnCreateDrawableState = super.onCreateDrawableState(i6 + 2);
        if (b()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f5117q);
        }
        if (isChecked()) {
            View.mergeDrawableStates(iArrOnCreateDrawableState, f5118r);
        }
        return iArrOnCreateDrawableState;
    }

    @Override // androidx.appcompat.widget.f, android.view.View
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        accessibilityEvent.setClassName(getA11yClassName());
        accessibilityEvent.setChecked(isChecked());
    }

    @Override // androidx.appcompat.widget.f, android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName(getA11yClassName());
        accessibilityNodeInfo.setCheckable(b());
        accessibilityNodeInfo.setChecked(isChecked());
        accessibilityNodeInfo.setClickable(isClickable());
    }

    @Override // androidx.appcompat.widget.f, android.widget.TextView, android.view.View
    protected void onLayout(boolean z5, int i6, int i7, int i8, int i9) {
        com.google.android.material.button.a aVar;
        super.onLayout(z5, i6, i7, i8, i9);
        if (Build.VERSION.SDK_INT != 21 || (aVar = this.f5120d) == null) {
            return;
        }
        aVar.H(i9 - i7, i8 - i6);
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof c)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        c cVar = (c) parcelable;
        super.onRestoreInstanceState(cVar.e());
        setChecked(cVar.f5133c);
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        c cVar = new c(super.onSaveInstanceState());
        cVar.f5133c = this.f5130n;
        return cVar;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i6, int i7, int i8, int i9) {
        super.onSizeChanged(i6, i7, i8, i9);
        k(i6, i7);
    }

    @Override // androidx.appcompat.widget.f, android.widget.TextView
    protected void onTextChanged(CharSequence charSequence, int i6, int i7, int i8) {
        super.onTextChanged(charSequence, i6, i7, i8);
        k(getMeasuredWidth(), getMeasuredHeight());
    }

    @Override // android.view.View
    public boolean performClick() {
        toggle();
        return super.performClick();
    }

    @Override // android.view.View
    public void setBackground(Drawable drawable) {
        setBackgroundDrawable(drawable);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i6) {
        if (g()) {
            this.f5120d.r(i6);
        } else {
            super.setBackgroundColor(i6);
        }
    }

    @Override // androidx.appcompat.widget.f, android.view.View
    public void setBackgroundDrawable(Drawable drawable) {
        if (g()) {
            if (drawable == getBackground()) {
                getBackground().setState(drawable.getState());
                return;
            } else {
                Log.w("MaterialButton", "MaterialButton manages its own background to control elevation, shape, color and states. Consider using backgroundTint, shapeAppearance and other attributes where available. A custom background will ignore these attributes and you should consider handling interaction states such as pressed, focused and disabled");
                this.f5120d.s();
            }
        }
        super.setBackgroundDrawable(drawable);
    }

    @Override // androidx.appcompat.widget.f, android.view.View
    public void setBackgroundResource(int i6) {
        setBackgroundDrawable(i6 != 0 ? e.b.d(getContext(), i6) : null);
    }

    @Override // android.view.View
    public void setBackgroundTintList(ColorStateList colorStateList) {
        setSupportBackgroundTintList(colorStateList);
    }

    @Override // android.view.View
    public void setBackgroundTintMode(PorterDuff.Mode mode) {
        setSupportBackgroundTintMode(mode);
    }

    public void setCheckable(boolean z5) {
        if (g()) {
            this.f5120d.t(z5);
        }
    }

    @Override // android.widget.Checkable
    public void setChecked(boolean z5) {
        if (b() && isEnabled() && this.f5130n != z5) {
            this.f5130n = z5;
            refreshDrawableState();
            if (this.f5131o) {
                return;
            }
            this.f5131o = true;
            Iterator it = this.f5121e.iterator();
            while (it.hasNext()) {
                ((a) it.next()).a(this, this.f5130n);
            }
            this.f5131o = false;
        }
    }

    public void setCornerRadius(int i6) {
        if (g()) {
            this.f5120d.u(i6);
        }
    }

    public void setCornerRadiusResource(int i6) {
        if (g()) {
            setCornerRadius(getResources().getDimensionPixelSize(i6));
        }
    }

    @Override // android.view.View
    public void setElevation(float f6) {
        super.setElevation(f6);
        if (g()) {
            this.f5120d.f().T(f6);
        }
    }

    public void setIcon(Drawable drawable) {
        if (this.f5125i != drawable) {
            this.f5125i = drawable;
            j(true);
            k(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconGravity(int i6) {
        if (this.f5132p != i6) {
            this.f5132p = i6;
            k(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    public void setIconPadding(int i6) {
        if (this.f5129m != i6) {
            this.f5129m = i6;
            setCompoundDrawablePadding(i6);
        }
    }

    public void setIconResource(int i6) {
        setIcon(i6 != 0 ? e.b.d(getContext(), i6) : null);
    }

    public void setIconSize(int i6) {
        if (i6 < 0) {
            throw new IllegalArgumentException("iconSize cannot be less than 0");
        }
        if (this.f5126j != i6) {
            this.f5126j = i6;
            j(true);
        }
    }

    public void setIconTint(ColorStateList colorStateList) {
        if (this.f5124h != colorStateList) {
            this.f5124h = colorStateList;
            j(false);
        }
    }

    public void setIconTintMode(PorterDuff.Mode mode) {
        if (this.f5123g != mode) {
            this.f5123g = mode;
            j(false);
        }
    }

    public void setIconTintResource(int i6) {
        setIconTint(e.b.c(getContext(), i6));
    }

    public void setInsetBottom(int i6) {
        this.f5120d.v(i6);
    }

    public void setInsetTop(int i6) {
        this.f5120d.w(i6);
    }

    void setInternalBackground(Drawable drawable) {
        super.setBackgroundDrawable(drawable);
    }

    void setOnPressedChangeListenerInternal(b bVar) {
        this.f5122f = bVar;
    }

    @Override // android.view.View
    public void setPressed(boolean z5) {
        b bVar = this.f5122f;
        if (bVar != null) {
            bVar.a(this, z5);
        }
        super.setPressed(z5);
    }

    public void setRippleColor(ColorStateList colorStateList) {
        if (g()) {
            this.f5120d.x(colorStateList);
        }
    }

    public void setRippleColorResource(int i6) {
        if (g()) {
            setRippleColor(e.b.c(getContext(), i6));
        }
    }

    @Override // h3.n
    public void setShapeAppearanceModel(k kVar) {
        if (!g()) {
            throw new IllegalStateException("Attempted to set ShapeAppearanceModel on a MaterialButton which has an overwritten background.");
        }
        this.f5120d.y(kVar);
    }

    void setShouldDrawSurfaceColorStroke(boolean z5) {
        if (g()) {
            this.f5120d.z(z5);
        }
    }

    public void setStrokeColor(ColorStateList colorStateList) {
        if (g()) {
            this.f5120d.A(colorStateList);
        }
    }

    public void setStrokeColorResource(int i6) {
        if (g()) {
            setStrokeColor(e.b.c(getContext(), i6));
        }
    }

    public void setStrokeWidth(int i6) {
        if (g()) {
            this.f5120d.B(i6);
        }
    }

    public void setStrokeWidthResource(int i6) {
        if (g()) {
            setStrokeWidth(getResources().getDimensionPixelSize(i6));
        }
    }

    @Override // androidx.appcompat.widget.f
    public void setSupportBackgroundTintList(ColorStateList colorStateList) {
        if (g()) {
            this.f5120d.C(colorStateList);
        } else {
            super.setSupportBackgroundTintList(colorStateList);
        }
    }

    @Override // androidx.appcompat.widget.f
    public void setSupportBackgroundTintMode(PorterDuff.Mode mode) {
        if (g()) {
            this.f5120d.D(mode);
        } else {
            super.setSupportBackgroundTintMode(mode);
        }
    }

    @Override // android.widget.Checkable
    public void toggle() {
        setChecked(!this.f5130n);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButton(Context context, AttributeSet attributeSet, int i6) {
        int i7 = f5119s;
        super(i3.a.c(context, attributeSet, i6, i7), attributeSet, i6);
        this.f5121e = new LinkedHashSet();
        this.f5130n = false;
        this.f5131o = false;
        Context context2 = getContext();
        TypedArray typedArrayH = j.h(context2, attributeSet, u2.j.Q1, i6, i7, new int[0]);
        this.f5129m = typedArrayH.getDimensionPixelSize(u2.j.f13874d2, 0);
        this.f5123g = l.e(typedArrayH.getInt(u2.j.f13895g2, -1), PorterDuff.Mode.SRC_IN);
        this.f5124h = e3.c.a(getContext(), typedArrayH, u2.j.f13888f2);
        this.f5125i = e3.c.d(getContext(), typedArrayH, u2.j.f13860b2);
        this.f5132p = typedArrayH.getInteger(u2.j.f13867c2, 1);
        this.f5126j = typedArrayH.getDimensionPixelSize(u2.j.f13881e2, 0);
        com.google.android.material.button.a aVar = new com.google.android.material.button.a(this, k.e(context2, attributeSet, i6, i7).m());
        this.f5120d = aVar;
        aVar.q(typedArrayH);
        typedArrayH.recycle();
        setCompoundDrawablePadding(this.f5129m);
        j(this.f5125i != null);
    }
}
