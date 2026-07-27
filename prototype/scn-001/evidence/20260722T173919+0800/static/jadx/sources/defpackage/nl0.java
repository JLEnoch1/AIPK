package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import com.bumptech.glide.a;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public class nl0 implements b04<Drawable> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b04<Bitmap> f24595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final boolean f24596c;

    public nl0(b04<Bitmap> b04Var, boolean z) {
        this.f24595b = b04Var;
        this.f24596c = z;
    }

    private g73<Drawable> d(Context context, g73<Bitmap> g73Var) {
        return wt1.d(context.getResources(), g73Var);
    }

    @Override // defpackage.b04
    @NonNull
    public g73<Drawable> a(@NonNull Context context, @NonNull g73<Drawable> g73Var, int i, int i2) {
        zn znVarG = a.d(context).g();
        Drawable drawable = g73Var.get();
        g73<Bitmap> g73VarA = ml0.a(znVarG, drawable, i, i2);
        if (g73VarA != null) {
            g73<Bitmap> g73VarA2 = this.f24595b.a(context, g73VarA, i, i2);
            if (!g73VarA2.equals(g73VarA)) {
                return d(context, g73VarA2);
            }
            g73VarA2.a();
            return g73Var;
        }
        if (!this.f24596c) {
            return g73Var;
        }
        throw new IllegalArgumentException("Unable to convert " + drawable + " to a Bitmap");
    }

    @Override // defpackage.ct1
    public void b(@NonNull MessageDigest messageDigest) {
        this.f24595b.b(messageDigest);
    }

    public b04<BitmapDrawable> c() {
        return this;
    }

    @Override // defpackage.ct1
    public boolean equals(Object obj) {
        if (obj instanceof nl0) {
            return this.f24595b.equals(((nl0) obj).f24595b);
        }
        return false;
    }

    @Override // defpackage.ct1
    public int hashCode() {
        return this.f24595b.hashCode();
    }
}
