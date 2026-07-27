package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes3.dex */
public final class ug {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f26783a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f26784b;

    private static final class a extends OutputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final FileOutputStream f26785a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f26786b = false;

        public a(File file) throws FileNotFoundException {
            this.f26785a = new FileOutputStream(file);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f26786b) {
                return;
            }
            this.f26786b = true;
            flush();
            try {
                this.f26785a.getFD().sync();
            } catch (IOException e) {
                yy1.j("AtomicFile", "Failed to sync file descriptor:", e);
            }
            this.f26785a.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.f26785a.flush();
        }

        @Override // java.io.OutputStream
        public void write(int i) throws IOException {
            this.f26785a.write(i);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.f26785a.write(bArr);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) throws IOException {
            this.f26785a.write(bArr, i, i2);
        }
    }

    public ug(File file) {
        this.f26783a = file;
        this.f26784b = new File(file.getPath() + ".bak");
    }

    private void d() {
        if (this.f26784b.exists()) {
            this.f26783a.delete();
            this.f26784b.renameTo(this.f26783a);
        }
    }

    public void a(OutputStream outputStream) throws IOException {
        outputStream.close();
        this.f26784b.delete();
    }

    public boolean b() {
        return this.f26783a.exists() || this.f26784b.exists();
    }

    public InputStream c() throws FileNotFoundException {
        d();
        return new FileInputStream(this.f26783a);
    }

    public void delete() {
        this.f26783a.delete();
        this.f26784b.delete();
    }

    public OutputStream e() throws IOException {
        if (this.f26783a.exists()) {
            if (this.f26784b.exists()) {
                this.f26783a.delete();
            } else if (!this.f26783a.renameTo(this.f26784b)) {
                yy1.i("AtomicFile", "Couldn't rename file " + this.f26783a + " to backup file " + this.f26784b);
            }
        }
        try {
            return new a(this.f26783a);
        } catch (FileNotFoundException e) {
            File parentFile = this.f26783a.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                throw new IOException("Couldn't create " + this.f26783a, e);
            }
            try {
                return new a(this.f26783a);
            } catch (FileNotFoundException e2) {
                throw new IOException("Couldn't create " + this.f26783a, e2);
            }
        }
    }
}
