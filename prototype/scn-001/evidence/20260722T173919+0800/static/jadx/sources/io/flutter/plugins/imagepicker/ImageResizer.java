package io.flutter.plugins.imagepicker;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.util.SizeFCompat;
import androidx.exifinterface.media.ExifInterface;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes5.dex */
class ImageResizer {
    private final Context context;
    private final ExifDataCopier exifDataCopier;

    ImageResizer(@NonNull Context context, @NonNull ExifDataCopier exifDataCopier) {
        this.context = context;
        this.exifDataCopier = exifDataCopier;
    }

    private int calculateSampleSize(BitmapFactory.Options options, int i, int i2) {
        int i3 = options.outHeight;
        int i4 = options.outWidth;
        int i5 = 1;
        if (i3 > i2 || i4 > i) {
            int i6 = i3 / 2;
            int i7 = i4 / 2;
            while (i6 / i5 >= i2 && i7 / i5 >= i) {
                i5 *= 2;
            }
        }
        return i5;
    }

    private SizeFCompat calculateTargetSize(@NonNull Double d, @NonNull Double d2, @Nullable Double d3, @Nullable Double d4) {
        boolean z = true;
        boolean z2 = d3 != null;
        boolean z3 = d4 != null;
        double dDoubleValue = d.doubleValue();
        if (z2) {
            dDoubleValue = Math.min(dDoubleValue, d3.doubleValue());
        }
        Double dValueOf = Double.valueOf(dDoubleValue);
        double dDoubleValue2 = d2.doubleValue();
        if (z3) {
            dDoubleValue2 = Math.min(dDoubleValue2, d4.doubleValue());
        }
        Double dValueOf2 = Double.valueOf(dDoubleValue2);
        boolean z4 = z2 && d3.doubleValue() < d.doubleValue();
        boolean z5 = z3 && d4.doubleValue() < d2.doubleValue();
        if (!z4 && !z5) {
            z = false;
        }
        if (z) {
            double dDoubleValue3 = (dValueOf2.doubleValue() / d2.doubleValue()) * d.doubleValue();
            double dDoubleValue4 = (dValueOf.doubleValue() / d.doubleValue()) * d2.doubleValue();
            if (dValueOf.doubleValue() < dValueOf2.doubleValue()) {
                if (z2) {
                    dValueOf2 = Double.valueOf(dDoubleValue4);
                } else {
                    dValueOf = Double.valueOf(dDoubleValue3);
                }
            } else if (dValueOf2.doubleValue() < dValueOf.doubleValue()) {
                if (z3) {
                    dValueOf = Double.valueOf(dDoubleValue3);
                } else {
                    dValueOf2 = Double.valueOf(dDoubleValue4);
                }
            } else if (d.doubleValue() < d2.doubleValue()) {
                dValueOf = Double.valueOf(dDoubleValue3);
            } else if (d2.doubleValue() < d.doubleValue()) {
                dValueOf2 = Double.valueOf(dDoubleValue4);
            }
        }
        return new SizeFCompat(dValueOf.floatValue(), dValueOf2.floatValue());
    }

    private void copyExif(String str, String str2) throws Throwable {
        try {
            this.exifDataCopier.copyExif(new ExifInterface(str), new ExifInterface(str2));
        } catch (Exception e) {
            Log.e("ImageResizer", "Error preserving Exif data on selected image: " + e);
        }
    }

    private File createFile(File file, String str) {
        File file2 = new File(file, str);
        if (!file2.getParentFile().exists()) {
            file2.getParentFile().mkdirs();
        }
        return file2;
    }

    private File createImageOnExternalDirectory(String str, Bitmap bitmap, int i) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        boolean zHasAlpha = bitmap.hasAlpha();
        if (zHasAlpha) {
            Log.d("ImageResizer", "image_picker: compressing is not supported for type PNG. Returning the image with original quality");
        }
        bitmap.compress(zHasAlpha ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG, i, byteArrayOutputStream);
        File fileCreateFile = createFile(this.context.getCacheDir(), str);
        FileOutputStream fileOutputStreamCreateOutputStream = createOutputStream(fileCreateFile);
        fileOutputStreamCreateOutputStream.write(byteArrayOutputStream.toByteArray());
        fileOutputStreamCreateOutputStream.close();
        return fileCreateFile;
    }

    private FileOutputStream createOutputStream(File file) throws IOException {
        return new FileOutputStream(file);
    }

    private Bitmap createScaledBitmap(Bitmap bitmap, int i, int i2, boolean z) {
        return Bitmap.createScaledBitmap(bitmap, i, i2, z);
    }

    private Bitmap decodeFile(String str, @Nullable BitmapFactory.Options options) {
        return BitmapFactory.decodeFile(str, options);
    }

    private SizeFCompat readFileDimensions(String str) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        decodeFile(str, options);
        return new SizeFCompat(options.outWidth, options.outHeight);
    }

    private File resizedImage(Bitmap bitmap, Double d, Double d2, int i, String str) throws IOException {
        return createImageOnExternalDirectory("/scaled_" + str, createScaledBitmap(bitmap, d.intValue(), d2.intValue(), false), i);
    }

    String resizeImageIfNeeded(String str, @Nullable Double d, @Nullable Double d2, int i) throws Throwable {
        SizeFCompat fileDimensions = readFileDimensions(str);
        if (fileDimensions.getWidth() == -1.0f || fileDimensions.getHeight() == -1.0f) {
            return str;
        }
        if (!((d == null && d2 == null && i >= 100) ? false : true)) {
            return str;
        }
        try {
            String[] strArrSplit = str.split(HXBridgeUtil.SPLIT_MARK);
            String str2 = strArrSplit[strArrSplit.length - 1];
            SizeFCompat sizeFCompatCalculateTargetSize = calculateTargetSize(Double.valueOf(fileDimensions.getWidth()), Double.valueOf(fileDimensions.getHeight()), d, d2);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inSampleSize = calculateSampleSize(options, (int) sizeFCompatCalculateTargetSize.getWidth(), (int) sizeFCompatCalculateTargetSize.getHeight());
            Bitmap bitmapDecodeFile = decodeFile(str, options);
            if (bitmapDecodeFile == null) {
                return str;
            }
            File fileResizedImage = resizedImage(bitmapDecodeFile, Double.valueOf(sizeFCompatCalculateTargetSize.getWidth()), Double.valueOf(sizeFCompatCalculateTargetSize.getHeight()), i, str2);
            copyExif(str, fileResizedImage.getPath());
            return fileResizedImage.getPath();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
