package defpackage;

import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class a21 implements os0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final os0 f1155a;

    public a21(os0 os0Var) {
        this.f1155a = os0Var;
    }

    @Override // defpackage.os0
    public boolean c(byte[] bArr, int i, int i2, boolean z) throws IOException {
        return this.f1155a.c(bArr, i, i2, z);
    }

    @Override // defpackage.os0
    public void e() {
        this.f1155a.e();
    }

    @Override // defpackage.os0
    public boolean f(byte[] bArr, int i, int i2, boolean z) throws IOException {
        return this.f1155a.f(bArr, i, i2, z);
    }

    @Override // defpackage.os0
    public long getLength() {
        return this.f1155a.getLength();
    }

    @Override // defpackage.os0
    public long getPosition() {
        return this.f1155a.getPosition();
    }

    @Override // defpackage.os0
    public long i() {
        return this.f1155a.i();
    }

    @Override // defpackage.os0
    public void k(int i) throws IOException {
        this.f1155a.k(i);
    }

    @Override // defpackage.os0
    public int l(byte[] bArr, int i, int i2) throws IOException {
        return this.f1155a.l(bArr, i, i2);
    }

    @Override // defpackage.os0
    public void m(int i) throws IOException {
        this.f1155a.m(i);
    }

    @Override // defpackage.os0
    public boolean n(int i, boolean z) throws IOException {
        return this.f1155a.n(i, z);
    }

    @Override // defpackage.os0
    public void o(byte[] bArr, int i, int i2) throws IOException {
        this.f1155a.o(bArr, i, i2);
    }

    @Override // defpackage.os0, defpackage.t70
    public int read(byte[] bArr, int i, int i2) throws IOException {
        return this.f1155a.read(bArr, i, i2);
    }

    @Override // defpackage.os0
    public void readFully(byte[] bArr, int i, int i2) throws IOException {
        this.f1155a.readFully(bArr, i, i2);
    }

    @Override // defpackage.os0
    public int skip(int i) throws IOException {
        return this.f1155a.skip(i);
    }
}
