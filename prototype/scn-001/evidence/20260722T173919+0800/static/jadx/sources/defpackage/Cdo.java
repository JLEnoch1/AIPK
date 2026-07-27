package defpackage;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* JADX INFO: renamed from: do, reason: invalid class name */
/* JADX INFO: loaded from: classes2.dex */
public class Cdo implements g73<Bitmap>, zk1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap f20220a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zn f20221b;

    public Cdo(@NonNull Bitmap bitmap, @NonNull zn znVar) {
        this.f20220a = (Bitmap) pz2.e(bitmap, "Bitmap must not be null");
        this.f20221b = (zn) pz2.e(znVar, "BitmapPool must not be null");
    }

    @Nullable
    public static Cdo d(@Nullable Bitmap bitmap, @NonNull zn znVar) {
        if (bitmap == null) {
            return null;
        }
        return new Cdo(bitmap, znVar);
    }

    @Override // defpackage.g73
    public void a() {
        this.f20221b.c(this.f20220a);
    }

    @Override // defpackage.g73
    @NonNull
    public Class<Bitmap> b() {
        return Bitmap.class;
    }

    @Override // defpackage.g73
    @NonNull
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Bitmap get() {
        return this.f20220a;
    }

    @Override // defpackage.g73
    public int getSize() {
        return o54.h(this.f20220a);
    }

    @Override // defpackage.zk1
    public void initialize() {
        this.f20220a.prepareToDraw();
    }
}
