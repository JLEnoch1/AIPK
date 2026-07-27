package defpackage;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public class sv extends fo {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f26317b = "com.bumptech.glide.load.resource.bitmap.CenterCrop".getBytes(ct1.f19930a);

    @Override // defpackage.ct1
    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f26317b);
    }

    @Override // defpackage.fo
    protected Bitmap c(@NonNull zn znVar, @NonNull Bitmap bitmap, int i, int i2) {
        return c04.b(znVar, bitmap, i, i2);
    }

    @Override // defpackage.ct1
    public boolean equals(Object obj) {
        return obj instanceof sv;
    }

    @Override // defpackage.ct1
    public int hashCode() {
        return -599754482;
    }
}
