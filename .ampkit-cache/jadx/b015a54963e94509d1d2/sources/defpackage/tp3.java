package defpackage;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.ImageHeaderParser;
import com.bumptech.glide.load.a;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class tp3 implements j73<InputStream, GifDrawable> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<ImageHeaderParser> f26550a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j73<ByteBuffer, GifDrawable> f26551b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ef f26552c;

    public tp3(List<ImageHeaderParser> list, j73<ByteBuffer, GifDrawable> j73Var, ef efVar) {
        this.f26550a = list;
        this.f26551b = j73Var;
        this.f26552c = efVar;
    }

    private static byte[] e(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(16384);
        try {
            byte[] bArr = new byte[16384];
            while (true) {
                int i = inputStream.read(bArr);
                if (i == -1) {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
                byteArrayOutputStream.write(bArr, 0, i);
            }
        } catch (IOException e) {
            if (!Log.isLoggable("StreamGifDecoder", 5)) {
                return null;
            }
            Log.w("StreamGifDecoder", "Error reading data from stream", e);
            return null;
        }
    }

    @Override // defpackage.j73
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public g73<GifDrawable> b(@NonNull InputStream inputStream, int i, int i2, @NonNull po2 po2Var) throws IOException {
        byte[] bArrE = e(inputStream);
        if (bArrE == null) {
            return null;
        }
        return this.f26551b.b(ByteBuffer.wrap(bArrE), i, i2, po2Var);
    }

    @Override // defpackage.j73
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull InputStream inputStream, @NonNull po2 po2Var) throws IOException {
        return !((Boolean) po2Var.c(ma1.f24142b)).booleanValue() && a.getType(this.f26550a, inputStream, this.f26552c) == ImageHeaderParser.ImageType.GIF;
    }
}
