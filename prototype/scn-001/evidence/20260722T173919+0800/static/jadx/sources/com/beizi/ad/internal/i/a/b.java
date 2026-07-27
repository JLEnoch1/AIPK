package com.beizi.ad.internal.i.a;

import com.beizi.ad.internal.i.m;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes2.dex */
public class b implements com.beizi.ad.internal.i.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public File f6670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f6671b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private RandomAccessFile f6672c;

    public b(File file, a aVar) throws m {
        File file2;
        try {
            if (aVar == null) {
                throw new NullPointerException();
            }
            this.f6671b = aVar;
            d.a(file.getParentFile());
            boolean zExists = file.exists();
            if (zExists) {
                file2 = file;
            } else {
                file2 = new File(file.getParentFile(), file.getName() + ".download");
            }
            this.f6670a = file2;
            this.f6672c = new RandomAccessFile(this.f6670a, zExists ? "r" : "rw");
        } catch (IOException e) {
            throw new m("Error using file " + file + " as disc cache", e);
        }
    }

    @Override // com.beizi.ad.internal.i.a
    public synchronized int a() throws m {
        try {
        } catch (IOException e) {
            throw new m("Error reading length of file " + this.f6670a, e);
        }
        return (int) this.f6672c.length();
    }

    @Override // com.beizi.ad.internal.i.a
    public synchronized void b() throws m {
        try {
            this.f6672c.close();
            this.f6671b.a(this.f6670a);
        } catch (IOException e) {
            throw new m("Error closing file " + this.f6670a, e);
        }
    }

    @Override // com.beizi.ad.internal.i.a
    public synchronized void c() throws m {
        if (d()) {
            return;
        }
        b();
        File file = new File(this.f6670a.getParentFile(), this.f6670a.getName().substring(0, this.f6670a.getName().length() - 9));
        if (!this.f6670a.renameTo(file)) {
            throw new m("Error renaming file " + this.f6670a + " to " + file + " for completion!");
        }
        this.f6670a = file;
        try {
            this.f6672c = new RandomAccessFile(this.f6670a, "r");
        } catch (IOException e) {
            throw new m("Error opening " + this.f6670a + " as disc cache", e);
        }
    }

    @Override // com.beizi.ad.internal.i.a
    public synchronized boolean d() {
        return !a(this.f6670a);
    }

    @Override // com.beizi.ad.internal.i.a
    public synchronized int a(byte[] bArr, long j, int i) throws m {
        try {
            this.f6672c.seek(j);
        } catch (IOException e) {
            throw new m(String.format("Error reading %d bytes with offset %d failFrom file[%d bytes] to buffer[%d bytes]", Integer.valueOf(i), Long.valueOf(j), Integer.valueOf(a()), Integer.valueOf(bArr.length)), e);
        }
        return this.f6672c.read(bArr, 0, i);
    }

    @Override // com.beizi.ad.internal.i.a
    public synchronized void a(byte[] bArr, int i) throws m {
        try {
            if (!d()) {
                this.f6672c.seek(a());
                this.f6672c.write(bArr, 0, i);
            } else {
                throw new m("Error append cache: cache file " + this.f6670a + " is completed!");
            }
        } catch (IOException e) {
            throw new m(String.format("Error writing %d bytes to %s failFrom buffer with size %d", Integer.valueOf(i), this.f6672c, Integer.valueOf(bArr.length)), e);
        }
    }

    private boolean a(File file) {
        return file.getName().endsWith(".download");
    }
}
