package com.google.protobuf;

import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.AbstractList;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes4.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final Charset f11776a = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Charset f11777b = Charset.forName("ISO-8859-1");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final byte[] f11778c;
    public static final ByteBuffer d;
    public static final com.google.protobuf.i e;

    public interface a extends j<Boolean> {
    }

    public interface b extends j<Double> {
    }

    public interface c {
        int getNumber();
    }

    public interface d<T extends c> {
        T a(int i);
    }

    public interface e {
        boolean a(int i);
    }

    public interface f extends j<Float> {
    }

    public interface g extends j<Integer> {
        void H(int i);

        @Override // com.google.protobuf.x.j
        j<Integer> b(int i);
    }

    public static class h<F, T> extends AbstractList<T> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<F> f11779a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a<F, T> f11780b;

        public interface a<F, T> {
            T convert(F f);
        }

        public h(List<F> list, a<F, T> aVar) {
            this.f11779a = list;
            this.f11780b = aVar;
        }

        @Override // java.util.AbstractList, java.util.List
        public T get(int i) {
            return (T) this.f11780b.convert(this.f11779a.get(i));
        }

        @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
        public int size() {
            return this.f11779a.size();
        }
    }

    public interface i extends j<Long> {
    }

    public interface j<E> extends List<E>, RandomAccess {
        boolean F();

        j<E> b(int i);

        void q();
    }

    static {
        byte[] bArr = new byte[0];
        f11778c = bArr;
        d = ByteBuffer.wrap(bArr);
        e = com.google.protobuf.i.i(bArr);
    }

    static <T> T a(T t) {
        t.getClass();
        return t;
    }

    static <T> T b(T t, String str) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(str);
    }

    public static int c(boolean z) {
        return z ? 1231 : 1237;
    }

    public static int d(byte[] bArr) {
        return e(bArr, 0, bArr.length);
    }

    static int e(byte[] bArr, int i2, int i3) {
        int i4 = i(i3, bArr, i2, i3);
        if (i4 == 0) {
            return 1;
        }
        return i4;
    }

    public static int f(long j2) {
        return (int) (j2 ^ (j2 >>> 32));
    }

    public static boolean g(byte[] bArr) {
        return Utf8.s(bArr);
    }

    static Object h(Object obj, Object obj2) {
        return ((k0) obj).toBuilder().m((k0) obj2).T();
    }

    static int i(int i2, byte[] bArr, int i3, int i4) {
        for (int i5 = i3; i5 < i3 + i4; i5++) {
            i2 = (i2 * 31) + bArr[i5];
        }
        return i2;
    }

    public static String j(byte[] bArr) {
        return new String(bArr, f11776a);
    }
}
