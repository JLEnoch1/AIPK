package defpackage;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import androidx.heifwriter.HeifWriter;
import com.bytedance.android.live.base.api.push.model.PushUIConfig;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.umeng.analytics.pro.f;
import java.io.File;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class fd1 implements v11 {
    private final void c(String str, int i, int i2, int i3, int i4, int i5, String str2) throws Exception {
        Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(str, f(i5));
        pn1.e(bitmapDecodeFile, "bitmap");
        e(bitmapDecodeFile, i, i2, i4, str2, i3);
    }

    private final void d(byte[] bArr, int i, int i2, int i3, int i4, int i5, String str) throws Exception {
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, f(i5));
        pn1.e(bitmapDecodeByteArray, "bitmap");
        e(bitmapDecodeByteArray, i, i2, i4, str, i3);
    }

    private final void e(Bitmap bitmap, int i, int i2, int i3, String str, int i4) throws Exception {
        float width = bitmap.getWidth();
        float height = bitmap.getHeight();
        cz1.a("src width = " + width);
        cz1.a("src height = " + height);
        float fA = fn.a(bitmap, i, i2);
        cz1.a("scale = " + fA);
        float f = width / fA;
        float f2 = height / fA;
        cz1.a("dst width = " + f);
        cz1.a("dst height = " + f2);
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, (int) f, (int) f2, true);
        pn1.e(bitmapCreateScaledBitmap, "createScaledBitmap(\n    …           true\n        )");
        Bitmap bitmapF = fn.f(bitmapCreateScaledBitmap, i3);
        HeifWriter heifWriterBuild = new HeifWriter.Builder(str, bitmapF.getWidth(), bitmapF.getHeight(), 2).setQuality(i4).setMaxImages(1).build();
        heifWriterBuild.start();
        heifWriterBuild.addBitmap(bitmapF);
        heifWriterBuild.stop(PushUIConfig.dismissTime);
        heifWriterBuild.close();
    }

    private final BitmapFactory.Options f(int i) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = false;
        options.inPreferredConfig = Bitmap.Config.RGB_565;
        options.inSampleSize = i;
        if (Build.VERSION.SDK_INT < 23) {
            options.inDither = true;
        }
        return options;
    }

    @Override // defpackage.v11
    public void a(Context context, byte[] bArr, OutputStream outputStream, int i, int i2, int i3, int i4, boolean z, int i5) throws Exception {
        pn1.f(context, f.X);
        pn1.f(bArr, "byteArray");
        pn1.f(outputStream, "outputStream");
        File fileA = yx3.f28549a.a(context);
        String absolutePath = fileA.getAbsolutePath();
        pn1.e(absolutePath, "tmpFile.absolutePath");
        d(bArr, i, i2, i3, i4, i5, absolutePath);
        outputStream.write(sw0.a(fileA));
    }

    @Override // defpackage.v11
    public void b(Context context, String str, OutputStream outputStream, int i, int i2, int i3, int i4, boolean z, int i5, int i6) throws Exception {
        pn1.f(context, f.X);
        pn1.f(str, FileAttachment.KEY_PATH);
        pn1.f(outputStream, "outputStream");
        File fileA = yx3.f28549a.a(context);
        String absolutePath = fileA.getAbsolutePath();
        pn1.e(absolutePath, "tmpFile.absolutePath");
        c(str, i, i2, i3, i4, i5, absolutePath);
        outputStream.write(sw0.a(fileA));
    }

    @Override // defpackage.v11
    public int getType() {
        return 2;
    }
}
