package defpackage;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;

/* JADX INFO: loaded from: classes.dex */
public class ra5 implements fl5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final RandomAccessFile f25856a;

    public ra5(File file) throws FileNotFoundException {
        this.f25856a = new RandomAccessFile(file, "r");
    }

    @Override // defpackage.fl5
    public long j() throws IOException {
        return this.f25856a.length();
    }

    @Override // defpackage.fl5
    public void xt() throws IOException {
        this.f25856a.close();
    }

    @Override // defpackage.fl5
    public int j(byte[] bArr, int i, int i2) throws IOException {
        return this.f25856a.read(bArr, i, i2);
    }

    @Override // defpackage.fl5
    public void j(long j, long j2) throws IOException {
        this.f25856a.seek(j);
    }
}
