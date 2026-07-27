package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.a;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public class ha1 implements b04<GifDrawable> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b04<Bitmap> f21795b;

    public ha1(b04<Bitmap> b04Var) {
        this.f21795b = (b04) pz2.d(b04Var);
    }

    @Override // defpackage.b04
    @NonNull
    public g73<GifDrawable> a(@NonNull Context context, @NonNull g73<GifDrawable> g73Var, int i, int i2) {
        GifDrawable gifDrawable = g73Var.get();
        g73<Bitmap> cdo = new Cdo(gifDrawable.e(), a.d(context).g());
        g73<Bitmap> g73VarA = this.f21795b.a(context, cdo, i, i2);
        if (!cdo.equals(g73VarA)) {
            cdo.a();
        }
        gifDrawable.m(this.f21795b, g73VarA.get());
        return g73Var;
    }

    @Override // defpackage.ct1
    public void b(@NonNull MessageDigest messageDigest) {
        this.f21795b.b(messageDigest);
    }

    @Override // defpackage.ct1
    public boolean equals(Object obj) {
        if (obj instanceof ha1) {
            return this.f21795b.equals(((ha1) obj).f21795b);
        }
        return false;
    }

    @Override // defpackage.ct1
    public int hashCode() {
        return this.f21795b.hashCode();
    }
}
