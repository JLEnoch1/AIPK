package com.google.android.material.datepicker;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes.dex */
final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final b f5308a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b f5309b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final b f5310c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    final b f5311d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final b f5312e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    final b f5313f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    final b f5314g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    final Paint f5315h;

    c(Context context) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(e3.b.c(context, u2.a.f13717t, MaterialCalendar.class.getCanonicalName()), u2.j.f13949o2);
        this.f5308a = b.a(context, typedArrayObtainStyledAttributes.getResourceId(u2.j.f13967r2, 0));
        this.f5314g = b.a(context, typedArrayObtainStyledAttributes.getResourceId(u2.j.f13955p2, 0));
        this.f5309b = b.a(context, typedArrayObtainStyledAttributes.getResourceId(u2.j.f13961q2, 0));
        this.f5310c = b.a(context, typedArrayObtainStyledAttributes.getResourceId(u2.j.f13973s2, 0));
        ColorStateList colorStateListA = e3.c.a(context, typedArrayObtainStyledAttributes, u2.j.f13979t2);
        this.f5311d = b.a(context, typedArrayObtainStyledAttributes.getResourceId(u2.j.f13991v2, 0));
        this.f5312e = b.a(context, typedArrayObtainStyledAttributes.getResourceId(u2.j.f13985u2, 0));
        this.f5313f = b.a(context, typedArrayObtainStyledAttributes.getResourceId(u2.j.f13997w2, 0));
        Paint paint = new Paint();
        this.f5315h = paint;
        paint.setColor(colorStateListA.getDefaultColor());
        typedArrayObtainStyledAttributes.recycle();
    }
}
