package defpackage;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.resource.bitmap.a;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class xq implements j73<ByteBuffer, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f27837a;

    public xq(a aVar) {
        this.f27837a = aVar;
    }

    @Override // defpackage.j73
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public g73<Bitmap> b(@NonNull ByteBuffer byteBuffer, int i, int i2, @NonNull po2 po2Var) throws IOException {
        return this.f27837a.g(byteBuffer, i, i2, po2Var);
    }

    @Override // defpackage.j73
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull ByteBuffer byteBuffer, @NonNull po2 po2Var) {
        return this.f27837a.q(byteBuffer);
    }
}
