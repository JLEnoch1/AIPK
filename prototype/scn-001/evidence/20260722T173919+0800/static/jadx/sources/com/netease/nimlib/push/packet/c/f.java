package com.netease.nimlib.push.packet.c;

import java.io.UnsupportedEncodingException;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected ByteBuffer f16159a;

    public f(byte[] bArr, int i, int i2) {
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr, i, i2);
        this.f16159a = byteBufferWrap;
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
    }

    public int a() {
        return this.f16159a.limit() - this.f16159a.position();
    }

    public ByteBuffer b() {
        return this.f16159a.duplicate();
    }

    public byte c() {
        try {
            return this.f16159a.get();
        } catch (BufferUnderflowException unused) {
            throw new g();
        }
    }

    public byte[] d() {
        return a(g());
    }

    public String e() {
        return a("utf-8");
    }

    public int f() {
        try {
            return this.f16159a.getInt();
        } catch (BufferUnderflowException unused) {
            throw new g();
        }
    }

    public int g() {
        return d.d(this);
    }

    public long h() {
        try {
            return this.f16159a.getLong();
        } catch (BufferUnderflowException unused) {
            throw new g();
        }
    }

    public String i() {
        try {
            return String.valueOf(this.f16159a.getLong());
        } catch (BufferUnderflowException unused) {
            throw new g();
        }
    }

    public short j() {
        try {
            return this.f16159a.getShort();
        } catch (BufferUnderflowException unused) {
            throw new g();
        }
    }

    public boolean k() {
        return c() > 0;
    }

    public String toString() {
        return this.f16159a.toString();
    }

    public byte[] a(int i) {
        try {
            byte[] bArr = new byte[i];
            this.f16159a.get(bArr);
            return bArr;
        } catch (BufferUnderflowException unused) {
            throw new g();
        }
    }

    public f(byte[] bArr) {
        this(bArr, 0, bArr.length);
    }

    public f(ByteBuffer byteBuffer) {
        this(byteBuffer.array(), byteBuffer.position(), byteBuffer.limit() - byteBuffer.position());
    }

    public String a(String str) {
        try {
            return new String(d(), str);
        } catch (UnsupportedEncodingException unused) {
            throw new g();
        }
    }

    public f() {
        this.f16159a = null;
    }

    public com.netease.nimlib.push.packet.b.b a(com.netease.nimlib.push.packet.b.b bVar) {
        bVar.a(this);
        return bVar;
    }
}
