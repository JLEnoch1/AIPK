package defpackage;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(api = 28)
public final class on implements j73<ImageDecoder.Source, Bitmap> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zn f24878a = new ao();

    @Override // defpackage.j73
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public g73<Bitmap> b(@NonNull ImageDecoder.Source source, int i, int i2, @NonNull po2 po2Var) throws IOException {
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new ag0(i, i2, po2Var));
        if (Log.isLoggable("BitmapImageDecoder", 2)) {
            Log.v("BitmapImageDecoder", "Decoded [" + bitmapDecodeBitmap.getWidth() + "x" + bitmapDecodeBitmap.getHeight() + "] for [" + i + "x" + i2 + "]");
        }
        return new Cdo(bitmapDecodeBitmap, this.f24878a);
    }

    @Override // defpackage.j73
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull ImageDecoder.Source source, @NonNull po2 po2Var) throws IOException {
        return true;
    }
}
