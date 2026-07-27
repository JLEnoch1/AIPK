package com.mob.mcl.c;

import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class e implements Serializable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f13594a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f13595b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f13596c;
    public String d;

    public e(int i) {
        this(i, null);
    }

    static e b(ByteBuffer byteBuffer) {
        int i;
        e eVarC = c(byteBuffer);
        if (eVarC != null && (i = eVarC.f13594a) > 0) {
            if (i > byteBuffer.remaining()) {
                return null;
            }
            byte[] bArr = new byte[eVarC.f13594a];
            byteBuffer.get(bArr);
            eVarC.d = new String(bArr);
        }
        return eVarC;
    }

    static e c(ByteBuffer byteBuffer) {
        if (byteBuffer.get() != 1) {
            return null;
        }
        int i = byteBuffer.getInt();
        int i2 = byteBuffer.getInt();
        if (i2 > 9999) {
            return null;
        }
        return new e(i, i2, byteBuffer.getLong(), null);
    }

    public byte[] a() {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(b());
        byteBufferAllocate.put((byte) 1);
        byteBufferAllocate.putInt(this.f13594a);
        byteBufferAllocate.putInt(this.f13595b);
        byteBufferAllocate.putLong(this.f13596c);
        String str = this.d;
        if (str != null) {
            byteBufferAllocate.put(str.getBytes(Charset.forName("UTF-8")));
        }
        return byteBufferAllocate.array();
    }

    public e(int i, String str) {
        this(str != null ? str.length() : 0, i, 0L, str);
    }

    e(int i, int i2, long j, String str) {
        this.f13594a = i;
        this.f13595b = i2;
        this.f13596c = j;
        this.d = str;
    }

    public int b() {
        return this.f13594a + 17;
    }

    public static List<e> a(ByteBuffer byteBuffer) {
        e eVarB;
        ArrayList arrayList = new ArrayList();
        while (byteBuffer.remaining() >= 17 && (eVarB = b(byteBuffer)) != null) {
            arrayList.add(eVarB);
        }
        return arrayList;
    }
}
