package defpackage;

import android.content.ContentResolver;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.media.Image;
import android.net.Uri;
import android.provider.MediaStore;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.exifinterface.media.ExifInterface;
import com.google.mlkit.common.MlKitException;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes4.dex */
public class gk1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final xa1 f21593a = new xa1("MLKitImageUtils", "");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final gk1 f21594b = new gk1();

    private gk1() {
    }

    @NonNull
    public static gk1 b() {
        return f21594b;
    }

    @NonNull
    public wf1 a(@NonNull kl1 kl1Var) throws MlKitException {
        int iF = kl1Var.f();
        if (iF == -1) {
            return ml2.e((Bitmap) mz2.k(kl1Var.c()));
        }
        if (iF != 17) {
            if (iF == 35) {
                return ml2.e(kl1Var.h());
            }
            if (iF != 842094169) {
                throw new MlKitException("Unsupported image format: " + kl1Var.f(), 3);
            }
        }
        return ml2.e((ByteBuffer) mz2.k(kl1Var.d()));
    }

    public int c(@NonNull kl1 kl1Var) {
        if (kl1Var.f() == -1) {
            return ((Bitmap) mz2.k(kl1Var.c())).getAllocationByteCount();
        }
        if (kl1Var.f() == 17 || kl1Var.f() == 842094169) {
            return ((ByteBuffer) mz2.k(kl1Var.d())).limit();
        }
        if (kl1Var.f() != 35) {
            return 0;
        }
        return (((Image.Plane[]) mz2.k(kl1Var.i()))[0].getBuffer().limit() * 3) / 2;
    }

    @Nullable
    public Matrix d(int i, int i2, int i3) {
        if (i3 == 0) {
            return null;
        }
        Matrix matrix = new Matrix();
        matrix.postTranslate((-i) / 2.0f, (-i2) / 2.0f);
        matrix.postRotate(i3 * 90);
        int i4 = i3 % 2;
        int i5 = i4 != 0 ? i2 : i;
        if (i4 == 0) {
            i = i2;
        }
        matrix.postTranslate(i5 / 2.0f, i / 2.0f);
        return matrix;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0067 A[Catch: FileNotFoundException -> 0x00ca, TryCatch #5 {FileNotFoundException -> 0x00ca, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0018, B:33:0x006d, B:34:0x0082, B:45:0x00b3, B:47:0x00bd, B:36:0x0087, B:37:0x008b, B:38:0x0092, B:39:0x0096, B:40:0x009d, B:41:0x00a1, B:43:0x00a8, B:32:0x0067, B:29:0x0055, B:49:0x00c2, B:50:0x00c9), top: B:65:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0087 A[Catch: FileNotFoundException -> 0x00ca, TryCatch #5 {FileNotFoundException -> 0x00ca, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0018, B:33:0x006d, B:34:0x0082, B:45:0x00b3, B:47:0x00bd, B:36:0x0087, B:37:0x008b, B:38:0x0092, B:39:0x0096, B:40:0x009d, B:41:0x00a1, B:43:0x00a8, B:32:0x0067, B:29:0x0055, B:49:0x00c2, B:50:0x00c9), top: B:65:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008b A[Catch: FileNotFoundException -> 0x00ca, TryCatch #5 {FileNotFoundException -> 0x00ca, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0018, B:33:0x006d, B:34:0x0082, B:45:0x00b3, B:47:0x00bd, B:36:0x0087, B:37:0x008b, B:38:0x0092, B:39:0x0096, B:40:0x009d, B:41:0x00a1, B:43:0x00a8, B:32:0x0067, B:29:0x0055, B:49:0x00c2, B:50:0x00c9), top: B:65:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0092 A[Catch: FileNotFoundException -> 0x00ca, TryCatch #5 {FileNotFoundException -> 0x00ca, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0018, B:33:0x006d, B:34:0x0082, B:45:0x00b3, B:47:0x00bd, B:36:0x0087, B:37:0x008b, B:38:0x0092, B:39:0x0096, B:40:0x009d, B:41:0x00a1, B:43:0x00a8, B:32:0x0067, B:29:0x0055, B:49:0x00c2, B:50:0x00c9), top: B:65:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0096 A[Catch: FileNotFoundException -> 0x00ca, TryCatch #5 {FileNotFoundException -> 0x00ca, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0018, B:33:0x006d, B:34:0x0082, B:45:0x00b3, B:47:0x00bd, B:36:0x0087, B:37:0x008b, B:38:0x0092, B:39:0x0096, B:40:0x009d, B:41:0x00a1, B:43:0x00a8, B:32:0x0067, B:29:0x0055, B:49:0x00c2, B:50:0x00c9), top: B:65:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009d A[Catch: FileNotFoundException -> 0x00ca, TryCatch #5 {FileNotFoundException -> 0x00ca, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0018, B:33:0x006d, B:34:0x0082, B:45:0x00b3, B:47:0x00bd, B:36:0x0087, B:37:0x008b, B:38:0x0092, B:39:0x0096, B:40:0x009d, B:41:0x00a1, B:43:0x00a8, B:32:0x0067, B:29:0x0055, B:49:0x00c2, B:50:0x00c9), top: B:65:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a1 A[Catch: FileNotFoundException -> 0x00ca, TryCatch #5 {FileNotFoundException -> 0x00ca, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0018, B:33:0x006d, B:34:0x0082, B:45:0x00b3, B:47:0x00bd, B:36:0x0087, B:37:0x008b, B:38:0x0092, B:39:0x0096, B:40:0x009d, B:41:0x00a1, B:43:0x00a8, B:32:0x0067, B:29:0x0055, B:49:0x00c2, B:50:0x00c9), top: B:65:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00a8 A[Catch: FileNotFoundException -> 0x00ca, TryCatch #5 {FileNotFoundException -> 0x00ca, blocks: (B:3:0x0004, B:5:0x000a, B:7:0x0018, B:33:0x006d, B:34:0x0082, B:45:0x00b3, B:47:0x00bd, B:36:0x0087, B:37:0x008b, B:38:0x0092, B:39:0x0096, B:40:0x009d, B:41:0x00a1, B:43:0x00a8, B:32:0x0067, B:29:0x0055, B:49:0x00c2, B:50:0x00c9), top: B:65:0x0004 }] */
    @NonNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Bitmap e(@NonNull ContentResolver contentResolver, @NonNull Uri uri) throws IOException {
        ExifInterface exifInterface;
        Matrix matrix;
        Bitmap bitmapCreateBitmap;
        try {
            Bitmap bitmap = MediaStore.Images.Media.getBitmap(contentResolver, uri);
            if (bitmap == null) {
                throw new IOException("The image Uri could not be resolved.");
            }
            int attributeInt = 0;
            if ("content".equals(uri.getScheme()) || "file".equals(uri.getScheme())) {
                try {
                    InputStream inputStreamOpenInputStream = contentResolver.openInputStream(uri);
                    if (inputStreamOpenInputStream != null) {
                        try {
                            exifInterface = new ExifInterface(inputStreamOpenInputStream);
                        } catch (Throwable th) {
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (Throwable th2) {
                                try {
                                    Throwable.class.getDeclaredMethod("addSuppressed", Throwable.class).invoke(th, th2);
                                } catch (Exception unused) {
                                }
                            }
                            throw th;
                        }
                    } else {
                        exifInterface = null;
                    }
                    if (inputStreamOpenInputStream != null) {
                        try {
                            inputStreamOpenInputStream.close();
                        } catch (IOException e) {
                            e = e;
                            f21593a.d("MLKitImageUtils", "failed to open file to read rotation meta data: ".concat(String.valueOf(uri)), e);
                        }
                    }
                } catch (IOException e2) {
                    e = e2;
                    exifInterface = null;
                    f21593a.d("MLKitImageUtils", "failed to open file to read rotation meta data: ".concat(String.valueOf(uri)), e);
                    if (exifInterface == null) {
                    }
                    Matrix matrix2 = new Matrix();
                    int width = bitmap.getWidth();
                    int height = bitmap.getHeight();
                    switch (attributeInt) {
                    }
                    return matrix == null ? bitmap : bitmap;
                }
                if (exifInterface == null) {
                    attributeInt = exifInterface.getAttributeInt(ExifInterface.TAG_ORIENTATION, 1);
                }
            }
            Matrix matrix22 = new Matrix();
            int width2 = bitmap.getWidth();
            int height2 = bitmap.getHeight();
            switch (attributeInt) {
                case 2:
                    matrix22 = new Matrix();
                    matrix22.postScale(-1.0f, 1.0f);
                    matrix = matrix22;
                    break;
                case 3:
                    matrix22.postRotate(180.0f);
                    matrix = matrix22;
                    break;
                case 4:
                    matrix22.postScale(1.0f, -1.0f);
                    matrix = matrix22;
                    break;
                case 5:
                    matrix22.postRotate(90.0f);
                    matrix22.postScale(-1.0f, 1.0f);
                    matrix = matrix22;
                    break;
                case 6:
                    matrix22.postRotate(90.0f);
                    matrix = matrix22;
                    break;
                case 7:
                    matrix22.postRotate(-90.0f);
                    matrix22.postScale(-1.0f, 1.0f);
                    matrix = matrix22;
                    break;
                case 8:
                    matrix22.postRotate(-90.0f);
                    matrix = matrix22;
                    break;
                default:
                    matrix = null;
                    break;
            }
            if (matrix == null && bitmap != (bitmapCreateBitmap = Bitmap.createBitmap(bitmap, 0, 0, width2, height2, matrix, true))) {
                bitmap.recycle();
                return bitmapCreateBitmap;
            }
        } catch (FileNotFoundException e3) {
            f21593a.d("MLKitImageUtils", "Could not open file: ".concat(String.valueOf(uri)), e3);
            throw e3;
        }
    }
}
