package androidx.core.graphics;

import android.annotation.SuppressLint;
import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.Drawable;
import androidx.annotation.RequiresApi;
import com.umeng.ccg.a;
import defpackage.k34;
import defpackage.pn1;
import defpackage.t31;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"ClassVerificationFailure"})
public final class ImageDecoderKt {
    @RequiresApi(28)
    public static final Bitmap decodeBitmap(ImageDecoder.Source source, final t31<? super ImageDecoder, ? super ImageDecoder.ImageInfo, ? super ImageDecoder.Source, k34> t31Var) throws IOException {
        pn1.f(source, "<this>");
        pn1.f(t31Var, a.z);
        Bitmap bitmapDecodeBitmap = ImageDecoder.decodeBitmap(source, new ImageDecoder.OnHeaderDecodedListener() { // from class: androidx.core.graphics.ImageDecoderKt.decodeBitmap.1
            @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
            public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source2) {
                pn1.f(imageDecoder, "decoder");
                pn1.f(imageInfo, "info");
                pn1.f(source2, "source");
                t31Var.invoke(imageDecoder, imageInfo, source2);
            }
        });
        pn1.e(bitmapDecodeBitmap, "crossinline action: Imag…ction(info, source)\n    }");
        return bitmapDecodeBitmap;
    }

    @RequiresApi(28)
    public static final Drawable decodeDrawable(ImageDecoder.Source source, final t31<? super ImageDecoder, ? super ImageDecoder.ImageInfo, ? super ImageDecoder.Source, k34> t31Var) throws IOException {
        pn1.f(source, "<this>");
        pn1.f(t31Var, a.z);
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new ImageDecoder.OnHeaderDecodedListener() { // from class: androidx.core.graphics.ImageDecoderKt.decodeDrawable.1
            @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
            public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source2) {
                pn1.f(imageDecoder, "decoder");
                pn1.f(imageInfo, "info");
                pn1.f(source2, "source");
                t31Var.invoke(imageDecoder, imageInfo, source2);
            }
        });
        pn1.e(drawableDecodeDrawable, "crossinline action: Imag…ction(info, source)\n    }");
        return drawableDecodeDrawable;
    }
}
