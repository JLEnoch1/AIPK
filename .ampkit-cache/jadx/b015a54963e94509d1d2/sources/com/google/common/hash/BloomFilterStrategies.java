package com.google.common.hash;

import androidx.core.location.LocationRequestCompat;
import com.google.common.hash.BloomFilter;
import com.google.common.math.LongMath;
import com.google.common.primitives.Ints;
import com.google.common.primitives.Longs;
import defpackage.nz2;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLongArray;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes2.dex */
enum BloomFilterStrategies implements BloomFilter.Strategy {
    MURMUR128_MITZ_32 { // from class: com.google.common.hash.BloomFilterStrategies.1
        @Override // com.google.common.hash.BloomFilter.Strategy
        public <T> boolean mightContain(T t, Funnel<? super T> funnel, int i, a aVar) {
            long jB = aVar.b();
            long jAsLong = Hashing.a().hashObject(t, funnel).asLong();
            int i2 = (int) jAsLong;
            int i3 = (int) (jAsLong >>> 32);
            for (int i4 = 1; i4 <= i; i4++) {
                int i5 = (i4 * i3) + i2;
                if (i5 < 0) {
                    i5 = ~i5;
                }
                if (!aVar.d(((long) i5) % jB)) {
                    return false;
                }
            }
            return true;
        }

        @Override // com.google.common.hash.BloomFilter.Strategy
        public <T> boolean put(T t, Funnel<? super T> funnel, int i, a aVar) {
            long jB = aVar.b();
            long jAsLong = Hashing.a().hashObject(t, funnel).asLong();
            int i2 = (int) jAsLong;
            int i3 = (int) (jAsLong >>> 32);
            boolean zF = false;
            for (int i4 = 1; i4 <= i; i4++) {
                int i5 = (i4 * i3) + i2;
                if (i5 < 0) {
                    i5 = ~i5;
                }
                zF |= aVar.f(((long) i5) % jB);
            }
            return zF;
        }
    },
    MURMUR128_MITZ_64 { // from class: com.google.common.hash.BloomFilterStrategies.2
        private long lowerEight(byte[] bArr) {
            return Longs.d(bArr[7], bArr[6], bArr[5], bArr[4], bArr[3], bArr[2], bArr[1], bArr[0]);
        }

        private long upperEight(byte[] bArr) {
            return Longs.d(bArr[15], bArr[14], bArr[13], bArr[12], bArr[11], bArr[10], bArr[9], bArr[8]);
        }

        @Override // com.google.common.hash.BloomFilter.Strategy
        public <T> boolean mightContain(T t, Funnel<? super T> funnel, int i, a aVar) {
            long jB = aVar.b();
            byte[] bytesInternal = Hashing.a().hashObject(t, funnel).getBytesInternal();
            long jLowerEight = lowerEight(bytesInternal);
            long jUpperEight = upperEight(bytesInternal);
            for (int i2 = 0; i2 < i; i2++) {
                if (!aVar.d((LocationRequestCompat.PASSIVE_INTERVAL & jLowerEight) % jB)) {
                    return false;
                }
                jLowerEight += jUpperEight;
            }
            return true;
        }

        @Override // com.google.common.hash.BloomFilter.Strategy
        public <T> boolean put(T t, Funnel<? super T> funnel, int i, a aVar) {
            long jB = aVar.b();
            byte[] bytesInternal = Hashing.a().hashObject(t, funnel).getBytesInternal();
            long jLowerEight = lowerEight(bytesInternal);
            long jUpperEight = upperEight(bytesInternal);
            boolean zF = false;
            for (int i2 = 0; i2 < i; i2++) {
                zF |= aVar.f((LocationRequestCompat.PASSIVE_INTERVAL & jLowerEight) % jB);
                jLowerEight += jUpperEight;
            }
            return zF;
        }
    };

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicLongArray f11444a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final h f11445b;

        a(long j) {
            nz2.e(j > 0, "data length is zero!");
            this.f11444a = new AtomicLongArray(Ints.d(LongMath.a(j, 64L, RoundingMode.CEILING)));
            this.f11445b = LongAddables.a();
        }

        public static long[] g(AtomicLongArray atomicLongArray) {
            int length = atomicLongArray.length();
            long[] jArr = new long[length];
            for (int i = 0; i < length; i++) {
                jArr[i] = atomicLongArray.get(i);
            }
            return jArr;
        }

        long a() {
            return this.f11445b.sum();
        }

        long b() {
            return ((long) this.f11444a.length()) * 64;
        }

        a c() {
            return new a(g(this.f11444a));
        }

        boolean d(long j) {
            return ((1 << ((int) j)) & this.f11444a.get((int) (j >>> 6))) != 0;
        }

        void e(a aVar) {
            long j;
            long j2;
            boolean z;
            nz2.g(this.f11444a.length() == aVar.f11444a.length(), "BitArrays must be of equal length (%s != %s)", this.f11444a.length(), aVar.f11444a.length());
            for (int i = 0; i < this.f11444a.length(); i++) {
                long j3 = aVar.f11444a.get(i);
                while (true) {
                    j = this.f11444a.get(i);
                    j2 = j | j3;
                    if (j != j2) {
                        if (this.f11444a.compareAndSet(i, j, j2)) {
                            z = true;
                            break;
                        }
                    } else {
                        z = false;
                        break;
                    }
                }
                if (z) {
                    this.f11445b.add(Long.bitCount(j2) - Long.bitCount(j));
                }
            }
        }

        public boolean equals(@CheckForNull Object obj) {
            if (obj instanceof a) {
                return Arrays.equals(g(this.f11444a), g(((a) obj).f11444a));
            }
            return false;
        }

        boolean f(long j) {
            long j2;
            long j3;
            if (d(j)) {
                return false;
            }
            int i = (int) (j >>> 6);
            long j4 = 1 << ((int) j);
            do {
                j2 = this.f11444a.get(i);
                j3 = j2 | j4;
                if (j2 == j3) {
                    return false;
                }
            } while (!this.f11444a.compareAndSet(i, j2, j3));
            this.f11445b.increment();
            return true;
        }

        public int hashCode() {
            return Arrays.hashCode(g(this.f11444a));
        }

        a(long[] jArr) {
            nz2.e(jArr.length > 0, "data length is zero!");
            this.f11444a = new AtomicLongArray(jArr);
            this.f11445b = LongAddables.a();
            long jBitCount = 0;
            for (long j : jArr) {
                jBitCount += (long) Long.bitCount(j);
            }
            this.f11445b.add(jBitCount);
        }
    }
}
