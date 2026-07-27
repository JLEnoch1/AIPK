package defpackage;

import android.graphics.Bitmap;

/* JADX INFO: loaded from: classes3.dex */
public class ml3 implements p73<Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static ml3 f24266a;

    private ml3() {
    }

    public static ml3 a() {
        if (f24266a == null) {
            f24266a = new ml3();
        }
        return f24266a;
    }

    @Override // defpackage.p73
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void release(Bitmap bitmap) {
        bitmap.recycle();
    }
}
