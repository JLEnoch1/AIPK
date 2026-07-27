package com.xiaomi.push;

import com.xiaomi.push.ix;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
public class jh extends ix {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f19682b = 10000;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static int f19683c = 10000;
    private static int d = 10000;
    private static int e = 10485760;
    private static int f = 104857600;

    public static class a extends ix.a {
        public a() {
            super(false, true);
        }

        public a(boolean z, boolean z2, int i) {
            super(z, z2, i);
        }

        @Override // com.xiaomi.push.ix.a, com.xiaomi.push.jd
        public jb a(jl jlVar) {
            jh jhVar = new jh(jlVar, ((ix.a) this).f951a, this.f19669b);
            int i = ((ix.a) this).f19668a;
            if (i != 0) {
                jhVar.b(i);
            }
            return jhVar;
        }
    }

    public jh(jl jlVar, boolean z, boolean z2) {
        super(jlVar, z, z2);
    }

    @Override // com.xiaomi.push.ix, com.xiaomi.push.jb
    /* JADX INFO: renamed from: a */
    public iz mo659a() throws iv {
        byte bA = a();
        int iMo656a = mo656a();
        if (iMo656a <= f19683c) {
            return new iz(bA, iMo656a);
        }
        throw new jc(3, "Thrift list size " + iMo656a + " out of range!");
    }

    @Override // com.xiaomi.push.ix, com.xiaomi.push.jb
    /* JADX INFO: renamed from: a */
    public ja mo660a() throws iv {
        byte bA = a();
        byte bA2 = a();
        int iMo656a = mo656a();
        if (iMo656a <= f19682b) {
            return new ja(bA, bA2, iMo656a);
        }
        throw new jc(3, "Thrift map size " + iMo656a + " out of range!");
    }

    @Override // com.xiaomi.push.ix, com.xiaomi.push.jb
    /* JADX INFO: renamed from: a */
    public jf mo661a() throws iv {
        byte bA = a();
        int iMo656a = mo656a();
        if (iMo656a <= d) {
            return new jf(bA, iMo656a);
        }
        throw new jc(3, "Thrift set size " + iMo656a + " out of range!");
    }

    @Override // com.xiaomi.push.ix, com.xiaomi.push.jb
    /* JADX INFO: renamed from: a */
    public String mo663a() throws iv {
        int iMo656a = mo656a();
        if (iMo656a > e) {
            throw new jc(3, "Thrift string size " + iMo656a + " out of range!");
        }
        if (((jb) this).f19677a.b() < iMo656a) {
            return a(iMo656a);
        }
        try {
            String str = new String(((jb) this).f19677a.mo670a(), ((jb) this).f19677a.a(), iMo656a, "UTF-8");
            ((jb) this).f19677a.a(iMo656a);
            return str;
        } catch (UnsupportedEncodingException unused) {
            throw new iv("JVM DOES NOT SUPPORT UTF-8");
        }
    }

    @Override // com.xiaomi.push.ix, com.xiaomi.push.jb
    /* JADX INFO: renamed from: a */
    public ByteBuffer mo664a() throws iv {
        int iMo656a = mo656a();
        if (iMo656a > f) {
            throw new jc(3, "Thrift binary size " + iMo656a + " out of range!");
        }
        c(iMo656a);
        if (((jb) this).f19677a.b() >= iMo656a) {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(((jb) this).f19677a.mo670a(), ((jb) this).f19677a.a(), iMo656a);
            ((jb) this).f19677a.a(iMo656a);
            return byteBufferWrap;
        }
        byte[] bArr = new byte[iMo656a];
        ((jb) this).f19677a.b(bArr, 0, iMo656a);
        return ByteBuffer.wrap(bArr);
    }
}
