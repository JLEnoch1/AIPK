package defpackage;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.io.ByteArrayOutputStream;

/* JADX INFO: loaded from: classes2.dex */
public class tm implements q73<Bitmap, byte[]> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Bitmap.CompressFormat f26534a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f26535b;

    public tm() {
        this(Bitmap.CompressFormat.JPEG, 100);
    }

    @Override // defpackage.q73
    @Nullable
    public g73<byte[]> a(@NonNull g73<Bitmap> g73Var, @NonNull po2 po2Var) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        g73Var.get().compress(this.f26534a, this.f26535b, byteArrayOutputStream);
        g73Var.a();
        return new mr(byteArrayOutputStream.toByteArray());
    }

    public tm(@NonNull Bitmap.CompressFormat compressFormat, int i) {
        this.f26534a = compressFormat;
        this.f26535b = i;
    }
}
