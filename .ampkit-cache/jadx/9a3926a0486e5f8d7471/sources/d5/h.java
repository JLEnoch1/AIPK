package d5;

import i5.f0;
import i5.h0;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: classes.dex */
public class h extends OutputStream implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private RandomAccessFile f9415a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f9416b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private File f9417c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f9418d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f9419e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private h0 f9420f;

    public h(File file) {
        this(file, -1L);
    }

    private boolean e(int i6) {
        long j6 = this.f9416b;
        return j6 < 65536 || this.f9419e + ((long) i6) <= j6;
    }

    private boolean f(byte[] bArr) {
        int iB = this.f9420f.b(bArr);
        for (b5.c cVar : b5.c.values()) {
            if (cVar != b5.c.SPLIT_ZIP && cVar.getValue() == iB) {
                return true;
            }
        }
        return false;
    }

    private void j() throws IOException {
        String str;
        String strN = f0.n(this.f9417c.getName());
        String absolutePath = this.f9417c.getAbsolutePath();
        if (this.f9417c.getParent() == null) {
            str = HttpUrl.FRAGMENT_ENCODE_SET;
        } else {
            str = this.f9417c.getParent() + System.getProperty("file.separator");
        }
        String str2 = ".z0" + (this.f9418d + 1);
        if (this.f9418d >= 9) {
            str2 = ".z" + (this.f9418d + 1);
        }
        File file = new File(str + strN + str2);
        this.f9415a.close();
        if (file.exists()) {
            throw new IOException("split file: " + file.getName() + " already exists in the current directory, cannot rename this file");
        }
        if (!this.f9417c.renameTo(file)) {
            throw new IOException("cannot rename newly created split file");
        }
        this.f9417c = new File(absolutePath);
        this.f9415a = new RandomAccessFile(this.f9417c, f5.f.WRITE.getValue());
        this.f9418d++;
    }

    @Override // d5.g
    public int a() {
        return this.f9418d;
    }

    @Override // d5.g
    public long b() {
        return this.f9415a.getFilePointer();
    }

    public boolean c(int i6) throws a5.a {
        if (i6 < 0) {
            throw new a5.a("negative buffersize for checkBufferSizeAndStartNextSplitFile");
        }
        if (e(i6)) {
            return false;
        }
        try {
            j();
            this.f9419e = 0L;
            return true;
        } catch (IOException e6) {
            throw new a5.a(e6);
        }
    }

    @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f9415a.close();
    }

    public long d() {
        return this.f9416b;
    }

    public boolean g() {
        return this.f9416b != -1;
    }

    public void h(long j6) throws IOException {
        this.f9415a.seek(j6);
    }

    public int i(int i6) {
        return this.f9415a.skipBytes(i6);
    }

    @Override // java.io.OutputStream
    public void write(int i6) throws IOException {
        write(new byte[]{(byte) i6});
    }

    public h(File file, long j6) throws a5.a {
        this.f9420f = new h0();
        if (j6 >= 0 && j6 < 65536) {
            throw new a5.a("split length less than minimum allowed split length of 65536 Bytes");
        }
        this.f9415a = new RandomAccessFile(file, f5.f.WRITE.getValue());
        this.f9416b = j6;
        this.f9417c = file;
        this.f9418d = 0;
        this.f9419e = 0L;
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i6, int i7) throws IOException {
        long j6;
        if (i7 <= 0) {
            return;
        }
        long j7 = this.f9416b;
        if (j7 == -1) {
            this.f9415a.write(bArr, i6, i7);
            this.f9419e += (long) i7;
            return;
        }
        long j8 = this.f9419e;
        if (j8 >= j7) {
            j();
            this.f9415a.write(bArr, i6, i7);
            j6 = i7;
        } else {
            long j9 = i7;
            if (j8 + j9 > j7) {
                if (f(bArr)) {
                    j();
                    this.f9415a.write(bArr, i6, i7);
                } else {
                    this.f9415a.write(bArr, i6, (int) (this.f9416b - this.f9419e));
                    j();
                    RandomAccessFile randomAccessFile = this.f9415a;
                    long j10 = this.f9416b;
                    long j11 = this.f9419e;
                    randomAccessFile.write(bArr, i6 + ((int) (j10 - j11)), (int) (j9 - (j10 - j11)));
                    j9 -= this.f9416b - this.f9419e;
                }
                this.f9419e = j9;
                return;
            }
            this.f9415a.write(bArr, i6, i7);
            j6 = this.f9419e + j9;
        }
        this.f9419e = j6;
    }
}
