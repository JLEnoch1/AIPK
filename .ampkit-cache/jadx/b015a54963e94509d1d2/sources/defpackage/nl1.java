package defpackage;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(api = 28)
public final class nl1 implements j73<InputStream, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final on f24597a = new on();

    @Override // defpackage.j73
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public g73<Bitmap> b(@NonNull InputStream inputStream, int i, int i2, @NonNull po2 po2Var) throws IOException {
        return this.f24597a.b(ImageDecoder.createSource(er.b(inputStream)), i, i2, po2Var);
    }

    @Override // defpackage.j73
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull InputStream inputStream, @NonNull po2 po2Var) throws IOException {
        return true;
    }
}
