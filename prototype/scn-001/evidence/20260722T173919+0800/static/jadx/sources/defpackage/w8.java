package defpackage;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresApi;
import com.bumptech.glide.load.ImageHeaderParser;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@RequiresApi(28)
public final class w8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<ImageHeaderParser> f27319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ef f27320b;

    private static final class a implements g73<Drawable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final AnimatedImageDrawable f27321a;

        a(AnimatedImageDrawable animatedImageDrawable) {
            this.f27321a = animatedImageDrawable;
        }

        @Override // defpackage.g73
        public void a() {
            this.f27321a.stop();
            this.f27321a.clearAnimationCallbacks();
        }

        @Override // defpackage.g73
        @NonNull
        public Class<Drawable> b() {
            return Drawable.class;
        }

        @Override // defpackage.g73
        @NonNull
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public AnimatedImageDrawable get() {
            return this.f27321a;
        }

        @Override // defpackage.g73
        public int getSize() {
            return this.f27321a.getIntrinsicWidth() * this.f27321a.getIntrinsicHeight() * o54.i(Bitmap.Config.ARGB_8888) * 2;
        }
    }

    private static final class b implements j73<ByteBuffer, Drawable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final w8 f27322a;

        b(w8 w8Var) {
            this.f27322a = w8Var;
        }

        @Override // defpackage.j73
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public g73<Drawable> b(@NonNull ByteBuffer byteBuffer, int i, int i2, @NonNull po2 po2Var) throws IOException {
            return this.f27322a.b(ImageDecoder.createSource(byteBuffer), i, i2, po2Var);
        }

        @Override // defpackage.j73
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(@NonNull ByteBuffer byteBuffer, @NonNull po2 po2Var) throws IOException {
            return this.f27322a.d(byteBuffer);
        }
    }

    private static final class c implements j73<InputStream, Drawable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final w8 f27323a;

        c(w8 w8Var) {
            this.f27323a = w8Var;
        }

        @Override // defpackage.j73
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public g73<Drawable> b(@NonNull InputStream inputStream, int i, int i2, @NonNull po2 po2Var) throws IOException {
            return this.f27323a.b(ImageDecoder.createSource(er.b(inputStream)), i, i2, po2Var);
        }

        @Override // defpackage.j73
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean a(@NonNull InputStream inputStream, @NonNull po2 po2Var) throws IOException {
            return this.f27323a.c(inputStream);
        }
    }

    private w8(List<ImageHeaderParser> list, ef efVar) {
        this.f27319a = list;
        this.f27320b = efVar;
    }

    public static j73<ByteBuffer, Drawable> a(List<ImageHeaderParser> list, ef efVar) {
        return new b(new w8(list, efVar));
    }

    private boolean e(ImageHeaderParser.ImageType imageType) {
        return imageType == ImageHeaderParser.ImageType.ANIMATED_WEBP || (Build.VERSION.SDK_INT >= 31 && imageType == ImageHeaderParser.ImageType.ANIMATED_AVIF);
    }

    public static j73<InputStream, Drawable> f(List<ImageHeaderParser> list, ef efVar) {
        return new c(new w8(list, efVar));
    }

    g73<Drawable> b(@NonNull ImageDecoder.Source source, int i, int i2, @NonNull po2 po2Var) throws IOException {
        Drawable drawableDecodeDrawable = ImageDecoder.decodeDrawable(source, new ag0(i, i2, po2Var));
        if (drawableDecodeDrawable instanceof AnimatedImageDrawable) {
            return new a((AnimatedImageDrawable) drawableDecodeDrawable);
        }
        throw new IOException("Received unexpected drawable type for animated image, failing: " + drawableDecodeDrawable);
    }

    boolean c(InputStream inputStream) throws IOException {
        return e(com.bumptech.glide.load.a.getType(this.f27319a, inputStream, this.f27320b));
    }

    boolean d(ByteBuffer byteBuffer) throws IOException {
        return e(com.bumptech.glide.load.a.getType(this.f27319a, byteBuffer));
    }
}
