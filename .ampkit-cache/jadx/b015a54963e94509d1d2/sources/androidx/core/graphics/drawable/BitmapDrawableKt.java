package androidx.core.graphics.drawable;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import defpackage.pn1;

/* JADX INFO: loaded from: classes.dex */
public final class BitmapDrawableKt {
    public static final BitmapDrawable toDrawable(Bitmap bitmap, Resources resources) {
        pn1.f(bitmap, "<this>");
        pn1.f(resources, "resources");
        return new BitmapDrawable(resources, bitmap);
    }
}
