package defpackage;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public class uv extends fo {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f26897b = "com.bumptech.glide.load.resource.bitmap.CenterInside".getBytes(ct1.f19930a);

    @Override // defpackage.ct1
    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f26897b);
    }

    @Override // defpackage.fo
    protected Bitmap c(@NonNull zn znVar, @NonNull Bitmap bitmap, int i, int i2) {
        return c04.c(znVar, bitmap, i, i2);
    }

    @Override // defpackage.ct1
    public boolean equals(Object obj) {
        return obj instanceof uv;
    }

    @Override // defpackage.ct1
    public int hashCode() {
        return -670243078;
    }
}
