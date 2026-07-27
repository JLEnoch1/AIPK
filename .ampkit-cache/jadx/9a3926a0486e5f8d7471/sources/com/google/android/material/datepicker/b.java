package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.RippleDrawable;
import android.widget.TextView;
import e0.b0;

/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Rect f5302a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ColorStateList f5303b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ColorStateList f5304c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ColorStateList f5305d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f5306e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final h3.k f5307f;

    private b(ColorStateList colorStateList, ColorStateList colorStateList2, ColorStateList colorStateList3, int i6, h3.k kVar, Rect rect) {
        d0.i.b(rect.left);
        d0.i.b(rect.top);
        d0.i.b(rect.right);
        d0.i.b(rect.bottom);
        this.f5302a = rect;
        this.f5303b = colorStateList2;
        this.f5304c = colorStateList;
        this.f5305d = colorStateList3;
        this.f5306e = i6;
        this.f5307f = kVar;
    }

    static b a(Context context, int i6) {
        d0.i.a(i6 != 0, "Cannot create a CalendarItemStyle with a styleResId of 0");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i6, u2.j.f14003x2);
        Rect rect = new Rect(typedArrayObtainStyledAttributes.getDimensionPixelOffset(u2.j.f14009y2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(u2.j.A2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(u2.j.f14015z2, 0), typedArrayObtainStyledAttributes.getDimensionPixelOffset(u2.j.B2, 0));
        ColorStateList colorStateListA = e3.c.a(context, typedArrayObtainStyledAttributes, u2.j.C2);
        ColorStateList colorStateListA2 = e3.c.a(context, typedArrayObtainStyledAttributes, u2.j.H2);
        ColorStateList colorStateListA3 = e3.c.a(context, typedArrayObtainStyledAttributes, u2.j.F2);
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(u2.j.G2, 0);
        h3.k kVarM = h3.k.b(context, typedArrayObtainStyledAttributes.getResourceId(u2.j.D2, 0), typedArrayObtainStyledAttributes.getResourceId(u2.j.E2, 0)).m();
        typedArrayObtainStyledAttributes.recycle();
        return new b(colorStateListA, colorStateListA2, colorStateListA3, dimensionPixelSize, kVarM, rect);
    }

    void b(TextView textView) {
        h3.g gVar = new h3.g();
        h3.g gVar2 = new h3.g();
        gVar.setShapeAppearanceModel(this.f5307f);
        gVar2.setShapeAppearanceModel(this.f5307f);
        gVar.U(this.f5304c);
        gVar.Z(this.f5306e, this.f5305d);
        textView.setTextColor(this.f5303b);
        RippleDrawable rippleDrawable = new RippleDrawable(this.f5303b.withAlpha(30), gVar, gVar2);
        Rect rect = this.f5302a;
        b0.o0(textView, new InsetDrawable((Drawable) rippleDrawable, rect.left, rect.top, rect.right, rect.bottom));
    }
}
