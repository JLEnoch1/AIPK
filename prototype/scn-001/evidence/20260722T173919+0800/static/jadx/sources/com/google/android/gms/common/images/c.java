package com.google.android.gms.common.images;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.Nullable;
import com.google.android.gms.internal.base.zam;
import defpackage.nf;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f10477a;

    protected abstract void a(@Nullable Drawable drawable, boolean z, boolean z2, boolean z3);

    final void b(Context context, zam zamVar, boolean z) {
        int i = this.f10477a;
        a(i != 0 ? context.getResources().getDrawable(i) : null, z, false, false);
    }

    final void c(Context context, Bitmap bitmap, boolean z) {
        nf.c(bitmap);
        a(new BitmapDrawable(context.getResources(), bitmap), false, false, true);
    }
}
