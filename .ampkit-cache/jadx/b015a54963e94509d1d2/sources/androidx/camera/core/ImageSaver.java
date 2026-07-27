package androidx.camera.core;

import android.content.ContentValues;
import android.net.Uri;
import android.os.Build;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.camera.core.ImageCapture;
import androidx.camera.core.impl.utils.Exif;
import androidx.camera.core.internal.utils.ImageUtil;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes.dex */
final class ImageSaver implements Runnable {
    private static final int COPY_BUFFER_SIZE = 1024;
    private static final int NOT_PENDING = 0;
    private static final int PENDING = 1;
    private static final String TAG = "ImageSaver";
    private static final String TEMP_FILE_PREFIX = "CameraX";
    private static final String TEMP_FILE_SUFFIX = ".tmp";
    final OnImageSavedCallback mCallback;
    private final Executor mExecutor;
    private final ImageProxy mImage;
    private final int mOrientation;

    @NonNull
    private final ImageCapture.OutputFileOptions mOutputFileOptions;

    /* JADX INFO: renamed from: androidx.camera.core.ImageSaver$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$androidx$camera$core$internal$utils$ImageUtil$CodecFailedException$FailureType;

        static {
            int[] iArr = new int[ImageUtil.CodecFailedException.FailureType.values().length];
            $SwitchMap$androidx$camera$core$internal$utils$ImageUtil$CodecFailedException$FailureType = iArr;
            try {
                iArr[ImageUtil.CodecFailedException.FailureType.ENCODE_FAILED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$androidx$camera$core$internal$utils$ImageUtil$CodecFailedException$FailureType[ImageUtil.CodecFailedException.FailureType.DECODE_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$androidx$camera$core$internal$utils$ImageUtil$CodecFailedException$FailureType[ImageUtil.CodecFailedException.FailureType.UNKNOWN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public interface OnImageSavedCallback {
        void onError(SaveError saveError, String str, @Nullable Throwable th);

        void onImageSaved(@NonNull ImageCapture.OutputFileResults outputFileResults);
    }

    public enum SaveError {
        FILE_IO_FAILED,
        ENCODE_FAILED,
        CROP_FAILED,
        UNKNOWN
    }

    ImageSaver(ImageProxy imageProxy, @NonNull ImageCapture.OutputFileOptions outputFileOptions, int i, Executor executor, OnImageSavedCallback onImageSavedCallback) {
        this.mImage = imageProxy;
        this.mOutputFileOptions = outputFileOptions;
        this.mOrientation = i;
        this.mCallback = onImageSavedCallback;
        this.mExecutor = executor;
    }

    private void copyTempFileToOutputStream(@NonNull File file, @NonNull OutputStream outputStream) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i = fileInputStream.read(bArr);
                if (i <= 0) {
                    fileInputStream.close();
                    return;
                }
                outputStream.write(bArr, 0, i);
            }
        } catch (Throwable th) {
            try {
                fileInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private boolean copyTempFileToUri(@NonNull File file, @NonNull Uri uri) throws IOException {
        OutputStream outputStreamOpenOutputStream = this.mOutputFileOptions.getContentResolver().openOutputStream(uri);
        if (outputStreamOpenOutputStream == null) {
            if (outputStreamOpenOutputStream == null) {
                return false;
            }
            outputStreamOpenOutputStream.close();
            return false;
        }
        try {
            copyTempFileToOutputStream(file, outputStreamOpenOutputStream);
            outputStreamOpenOutputStream.close();
            return true;
        } catch (Throwable th) {
            try {
                outputStreamOpenOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private boolean isSaveToFile() {
        return this.mOutputFileOptions.getFile() != null;
    }

    private boolean isSaveToMediaStore() {
        return (this.mOutputFileOptions.getSaveCollection() == null || this.mOutputFileOptions.getContentResolver() == null || this.mOutputFileOptions.getContentValues() == null) ? false : true;
    }

    private boolean isSaveToOutputStream() {
        return this.mOutputFileOptions.getOutputStream() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$postError$1(SaveError saveError, String str, Throwable th) {
        this.mCallback.onError(saveError, str, th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$postSuccess$0(Uri uri) {
        this.mCallback.onImageSaved(new ImageCapture.OutputFileResults(uri));
    }

    private void postError(final SaveError saveError, final String str, @Nullable final Throwable th) {
        try {
            this.mExecutor.execute(new Runnable() { // from class: androidx.camera.core.q
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1369a.lambda$postError$1(saveError, str, th);
                }
            });
        } catch (RejectedExecutionException unused) {
            Logger.e(TAG, "Application executor rejected executing OnImageSavedCallback.onError callback. Skipping.");
        }
    }

    private void postSuccess(@Nullable final Uri uri) {
        try {
            this.mExecutor.execute(new Runnable() { // from class: androidx.camera.core.p
                @Override // java.lang.Runnable
                public final void run() {
                    this.f1367a.lambda$postSuccess$0(uri);
                }
            });
        } catch (RejectedExecutionException unused) {
            Logger.e(TAG, "Application executor rejected executing OnImageSavedCallback.onImageSaved callback. Skipping.");
        }
    }

    private void setContentValuePending(@NonNull ContentValues contentValues, int i) {
        if (Build.VERSION.SDK_INT >= 29) {
            contentValues.put("is_pending", Integer.valueOf(i));
        }
    }

    private void setUriNotPending(@NonNull Uri uri) {
        if (Build.VERSION.SDK_INT >= 29) {
            ContentValues contentValues = new ContentValues();
            setContentValuePending(contentValues, 0);
            this.mOutputFileOptions.getContentResolver().update(uri, contentValues, null, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x011a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0104 A[DONT_GENERATE, PHI: r2 r5 r6 r7
      0x0104: PHI (r2v8 java.lang.Throwable) = (r2v19 java.lang.Throwable), (r2v20 java.lang.Throwable), (r2v17 java.lang.Throwable) binds: [B:92:0x0163, B:83:0x0153, B:47:0x0102] A[DONT_GENERATE, DONT_INLINE]
      0x0104: PHI (r5v5 android.net.Uri) = (r5v0 android.net.Uri), (r5v1 android.net.Uri), (r5v17 android.net.Uri) binds: [B:92:0x0163, B:83:0x0153, B:47:0x0102] A[DONT_GENERATE, DONT_INLINE]
      0x0104: PHI (r6v3 androidx.camera.core.ImageSaver$SaveError) = 
      (r6v0 androidx.camera.core.ImageSaver$SaveError)
      (r6v1 androidx.camera.core.ImageSaver$SaveError)
      (r6v11 androidx.camera.core.ImageSaver$SaveError)
     binds: [B:92:0x0163, B:83:0x0153, B:47:0x0102] A[DONT_GENERATE, DONT_INLINE]
      0x0104: PHI (r7v3 java.lang.String) = (r7v0 java.lang.String), (r7v1 java.lang.String), (r7v8 java.lang.String) binds: [B:92:0x0163, B:83:0x0153, B:47:0x0102] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0149 A[Catch: all -> 0x0129, TRY_LEAVE, TryCatch #3 {all -> 0x0129, blocks: (B:7:0x0017, B:45:0x00fb, B:75:0x012e, B:79:0x013f, B:80:0x0144, B:81:0x0149, B:90:0x015b, B:64:0x0122, B:63:0x011f), top: B:108:0x0017 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x016c  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        Uri uriInsert;
        ImageUtil.CodecFailedException e;
        SaveError saveError;
        String str;
        int i;
        SaveError saveError2;
        String str2;
        Throwable th;
        try {
            File file = isSaveToFile() ? this.mOutputFileOptions.getFile() : File.createTempFile(TEMP_FILE_PREFIX, TEMP_FILE_SUFFIX);
            Uri uri = null;
            Throwable th2 = null;
            Throwable th3 = null;
            uri = null;
            try {
                try {
                    try {
                        ImageProxy imageProxy = this.mImage;
                        try {
                            FileOutputStream fileOutputStream = new FileOutputStream(file);
                            try {
                                fileOutputStream.write(ImageUtil.imageToJpegByteArray(this.mImage));
                                Exif exifCreateFromFile = Exif.createFromFile(file);
                                exifCreateFromFile.attachTimestamp();
                                if (this.mImage.getFormat() == 256) {
                                    ByteBuffer buffer = this.mImage.getPlanes()[0].getBuffer();
                                    buffer.rewind();
                                    byte[] bArr = new byte[buffer.capacity()];
                                    buffer.get(bArr);
                                    exifCreateFromFile.setOrientation(Exif.createFromInputStream(new ByteArrayInputStream(bArr)).getOrientation());
                                } else {
                                    exifCreateFromFile.rotate(this.mOrientation);
                                }
                                ImageCapture.Metadata metadata = this.mOutputFileOptions.getMetadata();
                                if (metadata.isReversedHorizontal()) {
                                    exifCreateFromFile.flipHorizontally();
                                }
                                if (metadata.isReversedVertical()) {
                                    exifCreateFromFile.flipVertically();
                                }
                                if (metadata.getLocation() != null) {
                                    exifCreateFromFile.attachLocation(this.mOutputFileOptions.getMetadata().getLocation());
                                }
                                exifCreateFromFile.save();
                                if (isSaveToMediaStore()) {
                                    ContentValues contentValues = this.mOutputFileOptions.getContentValues() != null ? new ContentValues(this.mOutputFileOptions.getContentValues()) : new ContentValues();
                                    setContentValuePending(contentValues, 1);
                                    uriInsert = this.mOutputFileOptions.getContentResolver().insert(this.mOutputFileOptions.getSaveCollection(), contentValues);
                                    try {
                                        if (uriInsert == null) {
                                            saveError = SaveError.FILE_IO_FAILED;
                                            str = "Failed to insert URI.";
                                        } else {
                                            if (copyTempFileToUri(file, uriInsert)) {
                                                saveError = null;
                                                str = null;
                                            } else {
                                                saveError = SaveError.FILE_IO_FAILED;
                                                str = "Failed to save to URI.";
                                            }
                                            setUriNotPending(uriInsert);
                                        }
                                    } catch (Throwable th4) {
                                        th = th4;
                                        uri = uriInsert;
                                        try {
                                            fileOutputStream.close();
                                        } catch (Throwable th5) {
                                            th.addSuppressed(th5);
                                        }
                                        throw th;
                                    }
                                } else {
                                    if (isSaveToOutputStream()) {
                                        copyTempFileToOutputStream(file, this.mOutputFileOptions.getOutputStream());
                                    }
                                    uriInsert = null;
                                    saveError = null;
                                    str = null;
                                }
                                try {
                                    fileOutputStream.close();
                                    if (imageProxy != null) {
                                        imageProxy.close();
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    if (imageProxy != null) {
                                        try {
                                            imageProxy.close();
                                        } catch (Throwable th7) {
                                            th.addSuppressed(th7);
                                        }
                                    }
                                    throw th;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            if (imageProxy != null) {
                            }
                            throw th;
                        }
                    } finally {
                        if (!isSaveToFile()) {
                            file.delete();
                        }
                    }
                } catch (ImageUtil.CodecFailedException e2) {
                    e = e2;
                    i = AnonymousClass1.$SwitchMap$androidx$camera$core$internal$utils$ImageUtil$CodecFailedException$FailureType[e.getFailureType().ordinal()];
                    if (i != 1) {
                        saveError2 = SaveError.ENCODE_FAILED;
                        str2 = "Failed to encode mImage";
                    } else if (i != 2) {
                        saveError2 = SaveError.UNKNOWN;
                        str2 = "Failed to transcode mImage";
                    } else {
                        saveError2 = SaveError.CROP_FAILED;
                        str2 = "Failed to crop mImage";
                    }
                    saveError = saveError2;
                    str = str2;
                    th3 = e;
                    th2 = e;
                    if (!isSaveToFile()) {
                    }
                    if (saveError != null) {
                    }
                } catch (IOException e3) {
                    e = e3;
                    Throwable th10 = e;
                    saveError = SaveError.FILE_IO_FAILED;
                    str = "Failed to write or close the file";
                    th3 = th10;
                    th2 = th10;
                    if (!isSaveToFile()) {
                    }
                    if (saveError != null) {
                    }
                } catch (IllegalArgumentException e4) {
                    e = e4;
                    Throwable th102 = e;
                    saveError = SaveError.FILE_IO_FAILED;
                    str = "Failed to write or close the file";
                    th3 = th102;
                    th2 = th102;
                    if (!isSaveToFile()) {
                    }
                    if (saveError != null) {
                    }
                }
            } catch (ImageUtil.CodecFailedException e5) {
                uriInsert = null;
                e = e5;
                i = AnonymousClass1.$SwitchMap$androidx$camera$core$internal$utils$ImageUtil$CodecFailedException$FailureType[e.getFailureType().ordinal()];
                if (i != 1) {
                }
                saveError = saveError2;
                str = str2;
                th3 = e;
                th2 = e;
                if (!isSaveToFile()) {
                }
                if (saveError != null) {
                }
            } catch (IOException e6) {
                e = e6;
                uriInsert = null;
                Throwable th1022 = e;
                saveError = SaveError.FILE_IO_FAILED;
                str = "Failed to write or close the file";
                th3 = th1022;
                th2 = th1022;
                if (!isSaveToFile()) {
                }
                if (saveError != null) {
                }
            } catch (IllegalArgumentException e7) {
                e = e7;
                uriInsert = null;
                Throwable th10222 = e;
                saveError = SaveError.FILE_IO_FAILED;
                str = "Failed to write or close the file";
                th3 = th10222;
                th2 = th10222;
                if (!isSaveToFile()) {
                }
                if (saveError != null) {
                }
            }
            if (saveError != null) {
                postError(saveError, str, th2);
            } else {
                postSuccess(uriInsert);
            }
        } catch (IOException e8) {
            postError(SaveError.FILE_IO_FAILED, "Failed to create temp file", e8);
        }
    }
}
