package c5;

import f5.f;
import i5.f0;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes.dex */
public class a extends RandomAccessFile {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private long f3384a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private File[] f3385b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RandomAccessFile f3386c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f3387d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3388e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f3389f;

    public a(File file, String str, File[] fileArr) throws IOException {
        super(file, str);
        this.f3387d = new byte[1];
        this.f3388e = 0;
        super.close();
        if (f.WRITE.getValue().equals(str)) {
            throw new IllegalArgumentException("write mode is not allowed for NumberedSplitRandomAccessFile");
        }
        a(fileArr);
        this.f3386c = new RandomAccessFile(file, str);
        this.f3385b = fileArr;
        this.f3384a = file.length();
        this.f3389f = str;
    }

    private void a(File[] fileArr) throws IOException {
        int i6 = 1;
        for (File file : fileArr) {
            String strH = f0.h(file);
            try {
                if (i6 != Integer.parseInt(strH)) {
                    throw new IOException("Split file number " + i6 + " does not exist");
                }
                i6++;
            } catch (NumberFormatException unused) {
                throw new IOException("Split file extension not in expected format. Found: " + strH + " expected of format: .001, .002, etc");
            }
        }
    }

    private void c(int i6) throws IOException {
        if (this.f3388e == i6) {
            return;
        }
        if (i6 > this.f3385b.length - 1) {
            throw new IOException("split counter greater than number of split files");
        }
        RandomAccessFile randomAccessFile = this.f3386c;
        if (randomAccessFile != null) {
            randomAccessFile.close();
        }
        this.f3386c = new RandomAccessFile(this.f3385b[i6], this.f3389f);
        this.f3388e = i6;
    }

    public void b() throws IOException {
        c(this.f3385b.length - 1);
    }

    public void d(long j6) throws IOException {
        this.f3386c.seek(j6);
    }

    @Override // java.io.RandomAccessFile
    public long getFilePointer() {
        return this.f3386c.getFilePointer();
    }

    @Override // java.io.RandomAccessFile
    public long length() {
        return this.f3386c.length();
    }

    @Override // java.io.RandomAccessFile
    public int read() {
        if (read(this.f3387d) == -1) {
            return -1;
        }
        return this.f3387d[0] & 255;
    }

    @Override // java.io.RandomAccessFile
    public void seek(long j6) throws IOException {
        int i6 = (int) (j6 / this.f3384a);
        if (i6 != this.f3388e) {
            c(i6);
        }
        this.f3386c.seek(j6 - (((long) i6) * this.f3384a));
    }

    @Override // java.io.RandomAccessFile, java.io.DataOutput
    public void write(int i6) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.RandomAccessFile
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.RandomAccessFile, java.io.DataOutput
    public void write(byte[] bArr) {
        write(bArr, 0, bArr.length);
    }

    @Override // java.io.RandomAccessFile
    public int read(byte[] bArr, int i6, int i7) throws IOException {
        int i8 = this.f3386c.read(bArr, i6, i7);
        if (i8 != -1) {
            return i8;
        }
        int i9 = this.f3388e;
        if (i9 == this.f3385b.length - 1) {
            return -1;
        }
        c(i9 + 1);
        return read(bArr, i6, i7);
    }

    @Override // java.io.RandomAccessFile, java.io.DataOutput
    public void write(byte[] bArr, int i6, int i7) {
        throw new UnsupportedOperationException();
    }
}
