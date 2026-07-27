package defpackage;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes2.dex */
public final class wt1 implements g73<BitmapDrawable>, zk1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Resources f27551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g73<Bitmap> f27552b;

    private wt1(@NonNull Resources resources, @NonNull g73<Bitmap> g73Var) {
        this.f27551a = (Resources) pz2.d(resources);
        this.f27552b = (g73) pz2.d(g73Var);
    }

    @Nullable
    public static g73<BitmapDrawable> d(@NonNull Resources resources, @Nullable g73<Bitmap> g73Var) {
        if (g73Var == null) {
            return null;
        }
        return new wt1(resources, g73Var);
    }

    @Override // defpackage.g73
    public void a() {
        this.f27552b.a();
    }

    @Override // defpackage.g73
    @NonNull
    public Class<BitmapDrawable> b() {
        return BitmapDrawable.class;
    }

    @Override // defpackage.g73
    @NonNull
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public BitmapDrawable get() {
        return new BitmapDrawable(this.f27551a, this.f27552b.get());
    }

    @Override // defpackage.g73
    public int getSize() {
        return this.f27552b.getSize();
    }

    @Override // defpackage.zk1
    public void initialize() {
        g73<Bitmap> g73Var = this.f27552b;
        if (g73Var instanceof zk1) {
            ((zk1) g73Var).initialize();
        }
    }
}
