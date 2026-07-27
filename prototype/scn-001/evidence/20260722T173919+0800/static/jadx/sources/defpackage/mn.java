package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public class mn implements q73<Bitmap, BitmapDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f24274a;

    public mn(@NonNull Resources resources) {
        this.f24274a = (Resources) pz2.d(resources);
    }

    @Override // defpackage.q73
    @Nullable
    public g73<BitmapDrawable> a(@NonNull g73<Bitmap> g73Var, @NonNull po2 po2Var) {
        return wt1.d(this.f24274a, g73Var);
    }
}
