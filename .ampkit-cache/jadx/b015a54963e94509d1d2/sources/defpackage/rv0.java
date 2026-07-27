package defpackage;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public final class rv0 implements Closeable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final FileOutputStream f26014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final FileLock f26015b;

    private rv0(File file) throws IOException {
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        this.f26014a = fileOutputStream;
        try {
            FileLock fileLockLock = fileOutputStream.getChannel().lock();
            if (fileLockLock == null) {
                fileOutputStream.close();
            }
            this.f26015b = fileLockLock;
        } catch (Throwable th) {
            this.f26014a.close();
            throw th;
        }
    }

    public static rv0 b(File file) throws IOException {
        return new rv0(file);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            FileLock fileLock = this.f26015b;
            if (fileLock != null) {
                fileLock.release();
            }
        } finally {
            this.f26014a.close();
        }
    }
}
