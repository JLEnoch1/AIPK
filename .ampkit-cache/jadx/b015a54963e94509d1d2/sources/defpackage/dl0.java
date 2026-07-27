package defpackage;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.resource.gif.GifDrawable;

/* JADX INFO: loaded from: classes2.dex */
public final class dl0 implements q73<Drawable, byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zn f20199a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final q73<Bitmap, byte[]> f20200b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final q73<GifDrawable, byte[]> f20201c;

    public dl0(@NonNull zn znVar, @NonNull q73<Bitmap, byte[]> q73Var, @NonNull q73<GifDrawable, byte[]> q73Var2) {
        this.f20199a = znVar;
        this.f20200b = q73Var;
        this.f20201c = q73Var2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    private static g73<GifDrawable> b(@NonNull g73<Drawable> g73Var) {
        return g73Var;
    }

    @Override // defpackage.q73
    @Nullable
    public g73<byte[]> a(@NonNull g73<Drawable> g73Var, @NonNull po2 po2Var) {
        Drawable drawable = g73Var.get();
        if (drawable instanceof BitmapDrawable) {
            return this.f20200b.a(Cdo.d(((BitmapDrawable) drawable).getBitmap(), this.f20199a), po2Var);
        }
        if (drawable instanceof GifDrawable) {
            return this.f20201c.a(b(g73Var), po2Var);
        }
        return null;
    }
}
