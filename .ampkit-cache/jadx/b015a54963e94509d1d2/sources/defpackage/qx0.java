package defpackage;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: loaded from: classes2.dex */
public class qx0 extends fo {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final byte[] f25737b = "com.bumptech.glide.load.resource.bitmap.FitCenter".getBytes(ct1.f19930a);

    @Override // defpackage.ct1
    public void b(@NonNull MessageDigest messageDigest) {
        messageDigest.update(f25737b);
    }

    @Override // defpackage.fo
    protected Bitmap c(@NonNull zn znVar, @NonNull Bitmap bitmap, int i, int i2) {
        return c04.e(znVar, bitmap, i, i2);
    }

    @Override // defpackage.ct1
    public boolean equals(Object obj) {
        return obj instanceof qx0;
    }

    @Override // defpackage.ct1
    public int hashCode() {
        return 1572326941;
    }
}
