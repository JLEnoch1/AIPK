package com.google.common.hash;

import com.google.errorprone.annotations.Immutable;
import defpackage.wc1;
import defpackage.z34;
import defpackage.zc1;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
@Immutable
final class Murmur3_128HashFunction extends b implements Serializable {
    private static final long serialVersionUID = 0;
    private final int seed;
    static final wc1 MURMUR3_128 = new Murmur3_128HashFunction(0);
    static final wc1 GOOD_FAST_HASH_128 = new Murmur3_128HashFunction(Hashing.f11448a);

    private static final class a extends d {
        private long d;
        private long e;
        private int f;

        a(int i) {
            super(16);
            long j = i;
            this.d = j;
            this.e = j;
            this.f = 0;
        }

        private void p(long j, long j2) {
            long jR = r(j) ^ this.d;
            this.d = jR;
            long jRotateLeft = Long.rotateLeft(jR, 27);
            long j3 = this.e;
            this.d = ((jRotateLeft + j3) * 5) + 1390208809;
            long jS = s(j2) ^ j3;
            this.e = jS;
            this.e = ((Long.rotateLeft(jS, 31) + this.d) * 5) + 944331445;
        }

        private static long q(long j) {
            long j2 = (j ^ (j >>> 33)) * (-49064778989728563L);
            long j3 = (j2 ^ (j2 >>> 33)) * (-4265267296055464877L);
            return j3 ^ (j3 >>> 33);
        }

        private static long r(long j) {
            return Long.rotateLeft(j * (-8663945395140668459L), 31) * 5545529020109919103L;
        }

        private static long s(long j) {
            return Long.rotateLeft(j * 5545529020109919103L, 33) * (-8663945395140668459L);
        }

        @Override // com.google.common.hash.d
        protected HashCode j() {
            long j = this.d;
            int i = this.f;
            long j2 = j ^ ((long) i);
            long j3 = this.e ^ ((long) i);
            long j4 = j2 + j3;
            this.d = j4;
            this.e = j3 + j4;
            this.d = q(j4);
            long jQ = q(this.e);
            long j5 = this.d + jQ;
            this.d = j5;
            this.e = jQ + j5;
            return HashCode.fromBytesNoCopy(ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(this.d).putLong(this.e).array());
        }

        @Override // com.google.common.hash.d
        protected void m(ByteBuffer byteBuffer) {
            p(byteBuffer.getLong(), byteBuffer.getLong());
            this.f += 16;
        }

        @Override // com.google.common.hash.d
        protected void n(ByteBuffer byteBuffer) {
            long jC;
            long jC2;
            long jC3;
            long jC4;
            long jC5;
            long jC6;
            long jC7;
            long jC8;
            long jC9;
            long jC10;
            long jC11;
            long jC12;
            long jC13;
            long jC14;
            this.f += byteBuffer.remaining();
            long j = 0;
            switch (byteBuffer.remaining()) {
                case 1:
                    jC = 0;
                    jC7 = ((long) z34.c(byteBuffer.get(0))) ^ jC;
                    this.d ^= r(jC7);
                    this.e ^= s(j);
                    return;
                case 2:
                    jC2 = 0;
                    jC = jC2 ^ (((long) z34.c(byteBuffer.get(1))) << 8);
                    jC7 = ((long) z34.c(byteBuffer.get(0))) ^ jC;
                    this.d ^= r(jC7);
                    this.e ^= s(j);
                    return;
                case 3:
                    jC3 = 0;
                    jC2 = jC3 ^ (((long) z34.c(byteBuffer.get(2))) << 16);
                    jC = jC2 ^ (((long) z34.c(byteBuffer.get(1))) << 8);
                    jC7 = ((long) z34.c(byteBuffer.get(0))) ^ jC;
                    this.d ^= r(jC7);
                    this.e ^= s(j);
                    return;
                case 4:
                    jC4 = 0;
                    jC3 = jC4 ^ (((long) z34.c(byteBuffer.get(3))) << 24);
                    jC2 = jC3 ^ (((long) z34.c(byteBuffer.get(2))) << 16);
                    jC = jC2 ^ (((long) z34.c(byteBuffer.get(1))) << 8);
                    jC7 = ((long) z34.c(byteBuffer.get(0))) ^ jC;
                    this.d ^= r(jC7);
                    this.e ^= s(j);
                    return;
                case 5:
                    jC5 = 0;
                    jC4 = jC5 ^ (((long) z34.c(byteBuffer.get(4))) << 32);
                    jC3 = jC4 ^ (((long) z34.c(byteBuffer.get(3))) << 24);
                    jC2 = jC3 ^ (((long) z34.c(byteBuffer.get(2))) << 16);
                    jC = jC2 ^ (((long) z34.c(byteBuffer.get(1))) << 8);
                    jC7 = ((long) z34.c(byteBuffer.get(0))) ^ jC;
                    this.d ^= r(jC7);
                    this.e ^= s(j);
                    return;
                case 6:
                    jC6 = 0;
                    jC5 = jC6 ^ (((long) z34.c(byteBuffer.get(5))) << 40);
                    jC4 = jC5 ^ (((long) z34.c(byteBuffer.get(4))) << 32);
                    jC3 = jC4 ^ (((long) z34.c(byteBuffer.get(3))) << 24);
                    jC2 = jC3 ^ (((long) z34.c(byteBuffer.get(2))) << 16);
                    jC = jC2 ^ (((long) z34.c(byteBuffer.get(1))) << 8);
                    jC7 = ((long) z34.c(byteBuffer.get(0))) ^ jC;
                    this.d ^= r(jC7);
                    this.e ^= s(j);
                    return;
                case 7:
                    jC6 = (((long) z34.c(byteBuffer.get(6))) << 48) ^ 0;
                    jC5 = jC6 ^ (((long) z34.c(byteBuffer.get(5))) << 40);
                    jC4 = jC5 ^ (((long) z34.c(byteBuffer.get(4))) << 32);
                    jC3 = jC4 ^ (((long) z34.c(byteBuffer.get(3))) << 24);
                    jC2 = jC3 ^ (((long) z34.c(byteBuffer.get(2))) << 16);
                    jC = jC2 ^ (((long) z34.c(byteBuffer.get(1))) << 8);
                    jC7 = ((long) z34.c(byteBuffer.get(0))) ^ jC;
                    this.d ^= r(jC7);
                    this.e ^= s(j);
                    return;
                case 8:
                    jC8 = 0;
                    jC7 = byteBuffer.getLong() ^ 0;
                    j = jC8;
                    this.d ^= r(jC7);
                    this.e ^= s(j);
                    return;
                case 9:
                    jC9 = 0;
                    jC8 = jC9 ^ ((long) z34.c(byteBuffer.get(8)));
                    jC7 = byteBuffer.getLong() ^ 0;
                    j = jC8;
                    this.d ^= r(jC7);
                    this.e ^= s(j);
                    return;
                case 10:
                    jC10 = 0;
                    jC9 = jC10 ^ (((long) z34.c(byteBuffer.get(9))) << 8);
                    jC8 = jC9 ^ ((long) z34.c(byteBuffer.get(8)));
                    jC7 = byteBuffer.getLong() ^ 0;
                    j = jC8;
                    this.d ^= r(jC7);
                    this.e ^= s(j);
                    return;
                case 11:
                    jC11 = 0;
                    jC10 = jC11 ^ (((long) z34.c(byteBuffer.get(10))) << 16);
                    jC9 = jC10 ^ (((long) z34.c(byteBuffer.get(9))) << 8);
                    jC8 = jC9 ^ ((long) z34.c(byteBuffer.get(8)));
                    jC7 = byteBuffer.getLong() ^ 0;
                    j = jC8;
                    this.d ^= r(jC7);
                    this.e ^= s(j);
                    return;
                case 12:
                    jC12 = 0;
                    jC11 = jC12 ^ (((long) z34.c(byteBuffer.get(11))) << 24);
                    jC10 = jC11 ^ (((long) z34.c(byteBuffer.get(10))) << 16);
                    jC9 = jC10 ^ (((long) z34.c(byteBuffer.get(9))) << 8);
                    jC8 = jC9 ^ ((long) z34.c(byteBuffer.get(8)));
                    jC7 = byteBuffer.getLong() ^ 0;
                    j = jC8;
                    this.d ^= r(jC7);
                    this.e ^= s(j);
                    return;
                case 13:
                    jC13 = 0;
                    jC12 = jC13 ^ (((long) z34.c(byteBuffer.get(12))) << 32);
                    jC11 = jC12 ^ (((long) z34.c(byteBuffer.get(11))) << 24);
                    jC10 = jC11 ^ (((long) z34.c(byteBuffer.get(10))) << 16);
                    jC9 = jC10 ^ (((long) z34.c(byteBuffer.get(9))) << 8);
                    jC8 = jC9 ^ ((long) z34.c(byteBuffer.get(8)));
                    jC7 = byteBuffer.getLong() ^ 0;
                    j = jC8;
                    this.d ^= r(jC7);
                    this.e ^= s(j);
                    return;
                case 14:
                    jC14 = 0;
                    jC13 = jC14 ^ (((long) z34.c(byteBuffer.get(13))) << 40);
                    jC12 = jC13 ^ (((long) z34.c(byteBuffer.get(12))) << 32);
                    jC11 = jC12 ^ (((long) z34.c(byteBuffer.get(11))) << 24);
                    jC10 = jC11 ^ (((long) z34.c(byteBuffer.get(10))) << 16);
                    jC9 = jC10 ^ (((long) z34.c(byteBuffer.get(9))) << 8);
                    jC8 = jC9 ^ ((long) z34.c(byteBuffer.get(8)));
                    jC7 = byteBuffer.getLong() ^ 0;
                    j = jC8;
                    this.d ^= r(jC7);
                    this.e ^= s(j);
                    return;
                case 15:
                    jC14 = (((long) z34.c(byteBuffer.get(14))) << 48) ^ 0;
                    jC13 = jC14 ^ (((long) z34.c(byteBuffer.get(13))) << 40);
                    jC12 = jC13 ^ (((long) z34.c(byteBuffer.get(12))) << 32);
                    jC11 = jC12 ^ (((long) z34.c(byteBuffer.get(11))) << 24);
                    jC10 = jC11 ^ (((long) z34.c(byteBuffer.get(10))) << 16);
                    jC9 = jC10 ^ (((long) z34.c(byteBuffer.get(9))) << 8);
                    jC8 = jC9 ^ ((long) z34.c(byteBuffer.get(8)));
                    jC7 = byteBuffer.getLong() ^ 0;
                    j = jC8;
                    this.d ^= r(jC7);
                    this.e ^= s(j);
                    return;
                default:
                    throw new AssertionError("Should never get here.");
            }
        }
    }

    Murmur3_128HashFunction(int i) {
        this.seed = i;
    }

    public int bits() {
        return 128;
    }

    public boolean equals(@CheckForNull Object obj) {
        return (obj instanceof Murmur3_128HashFunction) && this.seed == ((Murmur3_128HashFunction) obj).seed;
    }

    public int hashCode() {
        return Murmur3_128HashFunction.class.hashCode() ^ this.seed;
    }

    @Override // defpackage.wc1
    public zc1 newHasher() {
        return new a(this.seed);
    }

    public String toString() {
        int i = this.seed;
        StringBuilder sb = new StringBuilder(32);
        sb.append("Hashing.murmur3_128(");
        sb.append(i);
        sb.append(")");
        return sb.toString();
    }
}
