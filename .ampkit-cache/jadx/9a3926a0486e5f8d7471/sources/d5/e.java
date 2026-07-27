package d5;

import java.io.IOException;
import java.util.zip.Deflater;

/* JADX INFO: loaded from: classes.dex */
class e extends c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private byte[] f9413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected Deflater f9414c;

    public e(b bVar, f5.c cVar, int i6) {
        super(bVar);
        this.f9414c = new Deflater(cVar.getLevel(), true);
        this.f9413b = new byte[i6];
    }

    private void c() throws IOException {
        Deflater deflater = this.f9414c;
        byte[] bArr = this.f9413b;
        int iDeflate = deflater.deflate(bArr, 0, bArr.length);
        if (iDeflate > 0) {
            super.write(this.f9413b, 0, iDeflate);
        }
    }

    @Override // d5.c
    public void a() throws IOException {
        if (!this.f9414c.finished()) {
            this.f9414c.finish();
            while (!this.f9414c.finished()) {
                c();
            }
        }
        this.f9414c.end();
        super.a();
    }

    @Override // d5.c, java.io.OutputStream
    public void write(int i6) throws IOException {
        write(new byte[]{(byte) i6}, 0, 1);
    }

    @Override // d5.c, java.io.OutputStream
    public void write(byte[] bArr) throws IOException {
        write(bArr, 0, bArr.length);
    }

    @Override // d5.c, java.io.OutputStream
    public void write(byte[] bArr, int i6, int i7) throws IOException {
        this.f9414c.setInput(bArr, i6, i7);
        while (!this.f9414c.needsInput()) {
            c();
        }
    }
}
