package com.google.android.exoplayer2.util;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f4712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final File f4713b;

    private static final class a extends OutputStream {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final FileOutputStream f4714a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f4715b = false;

        public a(File file) {
            this.f4714a = new FileOutputStream(file);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            if (this.f4715b) {
                return;
            }
            this.f4715b = true;
            flush();
            try {
                this.f4714a.getFD().sync();
            } catch (IOException e6) {
                n.i("AtomicFile", "Failed to sync file descriptor:", e6);
            }
            this.f4714a.close();
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() throws IOException {
            this.f4714a.flush();
        }

        @Override // java.io.OutputStream
        public void write(int i6) throws IOException {
            this.f4714a.write(i6);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) throws IOException {
            this.f4714a.write(bArr);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i6, int i7) throws IOException {
            this.f4714a.write(bArr, i6, i7);
        }
    }

    public b(File file) {
        this.f4712a = file;
        this.f4713b = new File(String.valueOf(file.getPath()).concat(".bak"));
    }

    private void e() {
        if (this.f4713b.exists()) {
            this.f4712a.delete();
            this.f4713b.renameTo(this.f4712a);
        }
    }

    public void a() {
        this.f4712a.delete();
        this.f4713b.delete();
    }

    public void b(OutputStream outputStream) throws IOException {
        outputStream.close();
        this.f4713b.delete();
    }

    public boolean c() {
        return this.f4712a.exists() || this.f4713b.exists();
    }

    public InputStream d() {
        e();
        return new FileInputStream(this.f4712a);
    }

    public OutputStream f() throws IOException {
        if (this.f4712a.exists()) {
            if (this.f4713b.exists()) {
                this.f4712a.delete();
            } else if (!this.f4712a.renameTo(this.f4713b)) {
                String strValueOf = String.valueOf(this.f4712a);
                String strValueOf2 = String.valueOf(this.f4713b);
                StringBuilder sb = new StringBuilder(strValueOf.length() + 37 + strValueOf2.length());
                sb.append("Couldn't rename file ");
                sb.append(strValueOf);
                sb.append(" to backup file ");
                sb.append(strValueOf2);
                n.h("AtomicFile", sb.toString());
            }
        }
        try {
            return new a(this.f4712a);
        } catch (FileNotFoundException e6) {
            File parentFile = this.f4712a.getParentFile();
            if (parentFile == null || !parentFile.mkdirs()) {
                String strValueOf3 = String.valueOf(this.f4712a);
                StringBuilder sb2 = new StringBuilder(strValueOf3.length() + 16);
                sb2.append("Couldn't create ");
                sb2.append(strValueOf3);
                throw new IOException(sb2.toString(), e6);
            }
            try {
                return new a(this.f4712a);
            } catch (FileNotFoundException e7) {
                String strValueOf4 = String.valueOf(this.f4712a);
                StringBuilder sb3 = new StringBuilder(strValueOf4.length() + 16);
                sb3.append("Couldn't create ");
                sb3.append(strValueOf4);
                throw new IOException(sb3.toString(), e7);
            }
        }
    }
}
