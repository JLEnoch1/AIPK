package com.netease.nimlib.push.packet.c;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.nio.BufferOverflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ByteBuffer f16157a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f16158b = 1048576;

    public b() {
        ByteBuffer byteBufferA = a.a(1024);
        this.f16157a = byteBufferA;
        byteBufferA.order(ByteOrder.LITTLE_ENDIAN);
    }

    public int a() {
        return this.f16157a.position();
    }

    public ByteBuffer b() {
        ByteBuffer byteBufferDuplicate = this.f16157a.duplicate();
        byteBufferDuplicate.flip();
        return byteBufferDuplicate;
    }

    public void c(int i) throws BufferOverflowException {
        if (this.f16157a.remaining() >= i) {
            return;
        }
        int iCapacity = (this.f16157a.capacity() + i) - this.f16157a.remaining();
        if (iCapacity > this.f16158b) {
            throw new BufferOverflowException();
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(Math.min(Math.max(iCapacity, this.f16157a.capacity() * 2), this.f16158b));
        byteBufferAllocate.order(this.f16157a.order());
        this.f16157a.flip();
        byteBufferAllocate.put(this.f16157a);
        this.f16157a = byteBufferAllocate;
    }

    public String toString() {
        return this.f16157a.toString() + " Size " + a();
    }

    public b a(byte[] bArr) {
        try {
            c(bArr.length);
            this.f16157a.put(bArr);
            return this;
        } catch (BufferOverflowException unused) {
            throw new c();
        }
    }

    public b b(int i) {
        return a(d.a(i));
    }

    public b a(byte b2) {
        try {
            c(1);
            this.f16157a.put(b2);
            return this;
        } catch (BufferOverflowException unused) {
            throw new c();
        }
    }

    public b b(String str) {
        try {
            a(Long.valueOf(str).longValue());
            return this;
        } catch (Exception unused) {
            throw new c();
        }
    }

    public b a(String str) {
        try {
            return b(TextUtils.isEmpty(str) ? null : str.getBytes("utf-8"));
        } catch (UnsupportedEncodingException unused) {
            throw new c();
        }
    }

    public b b(byte[] bArr) {
        try {
            if (bArr == null) {
                return b(0);
            }
            if (bArr.length <= 2147483645) {
                c(d.b(bArr.length) + bArr.length);
                this.f16157a.put(d.a(bArr.length));
                this.f16157a.put(bArr);
                return this;
            }
            throw new c();
        } catch (BufferOverflowException unused) {
            throw new c();
        }
    }

    public b a(int i) {
        try {
            c(4);
            this.f16157a.putInt(i);
            return this;
        } catch (BufferOverflowException unused) {
            throw new c();
        }
    }

    public b a(boolean z) {
        int i = 1;
        try {
            c(1);
            ByteBuffer byteBuffer = this.f16157a;
            if (!z) {
                i = 0;
            }
            byteBuffer.put((byte) i);
            return this;
        } catch (BufferOverflowException unused) {
            throw new c();
        }
    }

    public b a(long j) {
        try {
            c(8);
            this.f16157a.putLong(j);
            return this;
        } catch (BufferOverflowException unused) {
            throw new c();
        }
    }

    public b a(short s) {
        try {
            c(2);
            this.f16157a.putShort(s);
            return this;
        } catch (BufferOverflowException unused) {
            throw new c();
        }
    }

    public b a(com.netease.nimlib.push.packet.b.b bVar) {
        bVar.a(this);
        return this;
    }

    public b a(ByteBuffer byteBuffer) {
        try {
            c(byteBuffer.remaining());
            this.f16157a.put(byteBuffer);
            return this;
        } catch (BufferOverflowException unused) {
            throw new c();
        }
    }
}
