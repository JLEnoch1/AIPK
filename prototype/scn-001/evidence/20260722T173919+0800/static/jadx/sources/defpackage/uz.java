package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.umeng.analytics.pro.f;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class uz implements v11 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f26944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f26945b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Bitmap.CompressFormat f26946c;

    public uz(int i) {
        this.f26944a = i;
        int type = getType();
        this.f26945b = type != 1 ? type != 3 ? "jpeg" : "webp" : "png";
        int type2 = getType();
        this.f26946c = type2 != 1 ? type2 != 3 ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.WEBP : Bitmap.CompressFormat.PNG;
    }

    private final byte[] c(byte[] bArr, int i, int i2, int i3, int i4, int i5) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = false;
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        options.inSampleSize = i5;
        if (Build.VERSION.SDK_INT < 23) {
            options.inDither = true;
        }
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        float width = bitmapDecodeByteArray.getWidth();
        float height = bitmapDecodeByteArray.getHeight();
        cz1.a("src width = " + width);
        cz1.a("src height = " + height);
        pn1.e(bitmapDecodeByteArray, "bitmap");
        float fA = fn.a(bitmapDecodeByteArray, i, i2);
        cz1.a("scale = " + fA);
        float f = width / fA;
        float f2 = height / fA;
        cz1.a("dst width = " + f);
        cz1.a("dst height = " + f2);
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapDecodeByteArray, (int) f, (int) f2, true);
        pn1.e(bitmapCreateScaledBitmap, "createScaledBitmap(\n    …           true\n        )");
        fn.f(bitmapCreateScaledBitmap, i4).compress(this.f26946c, i3, byteArrayOutputStream);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        pn1.e(byteArray, "outputStream.toByteArray()");
        return byteArray;
    }

    @Override // defpackage.v11
    public void a(Context context, byte[] bArr, OutputStream outputStream, int i, int i2, int i3, int i4, boolean z, int i5) throws IOException {
        pn1.f(context, f.X);
        pn1.f(bArr, "byteArray");
        pn1.f(outputStream, "outputStream");
        byte[] bArrC = c(bArr, i, i2, i3, i4, i5);
        if (!z || this.f26946c != Bitmap.CompressFormat.JPEG) {
            outputStream.write(bArrC);
            return;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(bArrC);
        outputStream.write(new kr0(bArr).c(context, byteArrayOutputStream).toByteArray());
    }

    @Override // defpackage.v11
    public void b(Context context, String str, OutputStream outputStream, int i, int i2, int i3, int i4, boolean z, int i5, int i6) throws IOException {
        pn1.f(context, f.X);
        pn1.f(str, FileAttachment.KEY_PATH);
        pn1.f(outputStream, "outputStream");
        if (i6 <= 0) {
            return;
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = false;
            options.inPreferredConfig = Bitmap.Config.RGB_565;
            options.inSampleSize = i5;
            if (Build.VERSION.SDK_INT < 23) {
                options.inDither = true;
            }
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, options);
            pn1.e(bitmapDecodeFile, "bitmap");
            byte[] bArrC = fn.c(bitmapDecodeFile, i, i2, i3, i4, getType());
            if (z) {
                try {
                    if (this.f26946c == Bitmap.CompressFormat.JPEG) {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        byteArrayOutputStream.write(bArrC);
                        outputStream.write(new kr0(str).c(context, byteArrayOutputStream).toByteArray());
                    }
                } catch (OutOfMemoryError unused) {
                    System.gc();
                    b(context, str, outputStream, i, i2, i3, i4, z, i5 * 2, i6 - 1);
                    return;
                }
            }
            outputStream.write(bArrC);
        } catch (OutOfMemoryError unused2) {
        }
    }

    @Override // defpackage.v11
    public int getType() {
        return this.f26944a;
    }
}
