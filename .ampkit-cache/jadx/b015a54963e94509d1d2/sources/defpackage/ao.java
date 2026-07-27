package defpackage;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public class ao implements zn {
    @Override // defpackage.zn
    public void a(int i) {
    }

    @Override // defpackage.zn
    public void b() {
    }

    @Override // defpackage.zn
    public void c(Bitmap bitmap) {
        bitmap.recycle();
    }

    @Override // defpackage.zn
    @NonNull
    public Bitmap d(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // defpackage.zn
    @NonNull
    public Bitmap e(int i, int i2, Bitmap.Config config) {
        return d(i, i2, config);
    }
}
