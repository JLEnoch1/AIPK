package defpackage;

import android.graphics.Bitmap;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.EncodeStrategy;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes2.dex */
public class nn implements m73<Bitmap> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final rn2<Integer> f24606b = rn2.f("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionQuality", 90);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final rn2<Bitmap.CompressFormat> f24607c = rn2.e("com.bumptech.glide.load.resource.bitmap.BitmapEncoder.CompressionFormat");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final ef f24608a;

    public nn(@NonNull ef efVar) {
        this.f24608a = efVar;
    }

    private Bitmap.CompressFormat d(Bitmap bitmap, po2 po2Var) {
        Bitmap.CompressFormat compressFormat = (Bitmap.CompressFormat) po2Var.c(f24607c);
        return compressFormat != null ? compressFormat : bitmap.hasAlpha() ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG;
    }

    @Override // defpackage.m73
    @NonNull
    public EncodeStrategy b(@NonNull po2 po2Var) {
        return EncodeStrategy.TRANSFORMED;
    }

    @Override // defpackage.no0
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull g73<Bitmap> g73Var, @NonNull File file, @NonNull po2 po2Var) {
        boolean z;
        FileOutputStream fileOutputStream;
        Bitmap bitmap = g73Var.get();
        Bitmap.CompressFormat compressFormatD = d(bitmap, po2Var);
        sa1.d("encode: [%dx%d] %s", Integer.valueOf(bitmap.getWidth()), Integer.valueOf(bitmap.getHeight()), compressFormatD);
        try {
            long jB = nz1.b();
            int iIntValue = ((Integer) po2Var.c(f24606b)).intValue();
            OutputStream fqVar = null;
            try {
                try {
                    fileOutputStream = new FileOutputStream(file);
                } catch (IOException e) {
                    e = e;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                fqVar = this.f24608a != null ? new fq(fileOutputStream, this.f24608a) : fileOutputStream;
                bitmap.compress(compressFormatD, iIntValue, fqVar);
                fqVar.close();
                try {
                    fqVar.close();
                } catch (IOException unused) {
                }
                z = true;
            } catch (IOException e2) {
                e = e2;
                fqVar = fileOutputStream;
                if (Log.isLoggable("BitmapEncoder", 3)) {
                    Log.d("BitmapEncoder", "Failed to encode Bitmap", e);
                }
                if (fqVar != null) {
                    try {
                        fqVar.close();
                    } catch (IOException unused2) {
                    }
                }
                z = false;
            } catch (Throwable th2) {
                th = th2;
                fqVar = fileOutputStream;
                if (fqVar != null) {
                    try {
                        fqVar.close();
                    } catch (IOException unused3) {
                    }
                }
                throw th;
            }
            if (Log.isLoggable("BitmapEncoder", 2)) {
                Log.v("BitmapEncoder", "Compressed with type: " + compressFormatD + " of size " + o54.h(bitmap) + " in " + nz1.a(jB) + ", options format: " + po2Var.c(f24607c) + ", hasAlpha: " + bitmap.hasAlpha());
            }
            return z;
        } finally {
            sa1.e();
        }
    }
}
