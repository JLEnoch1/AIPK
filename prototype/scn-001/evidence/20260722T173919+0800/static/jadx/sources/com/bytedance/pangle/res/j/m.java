package com.bytedance.pangle.res.j;

import java.io.DataInput;
import java.io.IOException;

/* JADX INFO: loaded from: classes2.dex */
public abstract class m implements DataInput {
    public final g j;

    public m(g gVar) {
        this.j = gVar;
    }

    @Override // java.io.DataInput
    public boolean readBoolean() throws IOException {
        return this.j.readBoolean();
    }

    @Override // java.io.DataInput
    public byte readByte() throws IOException {
        return this.j.readByte();
    }

    @Override // java.io.DataInput
    public char readChar() throws IOException {
        return this.j.readChar();
    }

    @Override // java.io.DataInput
    public double readDouble() throws IOException {
        return this.j.readDouble();
    }

    @Override // java.io.DataInput
    public float readFloat() throws IOException {
        return this.j.readFloat();
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr, int i, int i2) throws IOException {
        this.j.readFully(bArr, i, i2);
    }

    @Override // java.io.DataInput
    public int readInt() throws IOException {
        return this.j.readInt();
    }

    @Override // java.io.DataInput
    public String readLine() throws IOException {
        return this.j.readLine();
    }

    @Override // java.io.DataInput
    public long readLong() throws IOException {
        return this.j.readLong();
    }

    @Override // java.io.DataInput
    public short readShort() throws IOException {
        return this.j.readShort();
    }

    @Override // java.io.DataInput
    public String readUTF() throws IOException {
        return this.j.readUTF();
    }

    @Override // java.io.DataInput
    public int readUnsignedByte() throws IOException {
        return this.j.readUnsignedByte();
    }

    @Override // java.io.DataInput
    public int readUnsignedShort() throws IOException {
        return this.j.readUnsignedShort();
    }

    @Override // java.io.DataInput
    public int skipBytes(int i) throws IOException {
        return this.j.skipBytes(i);
    }

    @Override // java.io.DataInput
    public void readFully(byte[] bArr) throws IOException {
        this.j.readFully(bArr);
    }
}
