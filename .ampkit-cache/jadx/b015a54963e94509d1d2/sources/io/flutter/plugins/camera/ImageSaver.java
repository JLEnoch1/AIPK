package io.flutter.plugins.camera;

import android.media.Image;
import androidx.annotation.NonNull;
import androidx.annotation.VisibleForTesting;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class ImageSaver implements Runnable {
    private final Callback callback;
    private final File file;
    private final Image image;

    public interface Callback {
        void onComplete(@NonNull String str);

        void onError(@NonNull String str, @NonNull String str2);
    }

    static class FileOutputStreamFactory {
        FileOutputStreamFactory() {
        }

        @VisibleForTesting
        public static FileOutputStream create(File file) throws FileNotFoundException {
            return new FileOutputStream(file);
        }
    }

    ImageSaver(@NonNull Image image, @NonNull File file, @NonNull Callback callback) {
        this.image = image;
        this.file = file;
        this.callback = callback;
    }

    @Override // java.lang.Runnable
    public void run() {
        ByteBuffer buffer = this.image.getPlanes()[0].getBuffer();
        byte[] bArr = new byte[buffer.remaining()];
        buffer.get(bArr);
        FileOutputStream fileOutputStreamCreate = null;
        try {
            try {
                try {
                    fileOutputStreamCreate = FileOutputStreamFactory.create(this.file);
                    fileOutputStreamCreate.write(bArr);
                    this.callback.onComplete(this.file.getAbsolutePath());
                    this.image.close();
                    fileOutputStreamCreate.close();
                } catch (IOException unused) {
                    this.callback.onError("IOError", "Failed saving image");
                    this.image.close();
                    if (fileOutputStreamCreate == null) {
                    } else {
                        fileOutputStreamCreate.close();
                    }
                }
            } catch (Throwable th) {
                this.image.close();
                if (fileOutputStreamCreate != null) {
                    try {
                        fileOutputStreamCreate.close();
                    } catch (IOException e) {
                        this.callback.onError("cameraAccess", e.getMessage());
                    }
                }
                throw th;
            }
        } catch (IOException e2) {
            this.callback.onError("cameraAccess", e2.getMessage());
        }
    }
}
