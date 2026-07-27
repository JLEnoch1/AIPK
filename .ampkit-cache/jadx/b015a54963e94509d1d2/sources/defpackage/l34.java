package defpackage;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes2.dex */
public final class l34 implements j73<Bitmap, Bitmap> {

    private static final class a implements g73<Bitmap> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Bitmap f23798a;

        a(@NonNull Bitmap bitmap) {
            this.f23798a = bitmap;
        }

        @Override // defpackage.g73
        public void a() {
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
            return this.f23798a;
        }

        @Override // defpackage.g73
        public int getSize() {
            return o54.h(this.f23798a);
        }
    }

    @Override // defpackage.j73
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public g73<Bitmap> b(@NonNull Bitmap bitmap, int i, int i2, @NonNull po2 po2Var) {
        return new a(bitmap);
    }

    @Override // defpackage.j73
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull Bitmap bitmap, @NonNull po2 po2Var) {
        return true;
    }
}
