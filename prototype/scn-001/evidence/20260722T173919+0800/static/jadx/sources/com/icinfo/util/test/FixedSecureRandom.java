package com.icinfo.util.test;

import defpackage.eu4;
import java.math.BigInteger;
import java.security.Provider;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes4.dex */
public class FixedSecureRandom extends SecureRandom {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static BigInteger f12993b = new BigInteger("01020304ffffffff0506070811111111", 16);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static BigInteger f12994c = new BigInteger("1111111105060708ffffffff01020304", 16);
    public static BigInteger d = new BigInteger("3020104ffffffff05060708111111", 16);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f12995a;

    public static class DummyProvider extends Provider {
        public DummyProvider() {
            super("BCFIPS_FIXED_RNG", 1.0d, "BCFIPS Fixed Secure Random Provider");
        }
    }

    public static class RandomChecker extends SecureRandom {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public byte[] f12996a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f12997b;

        public RandomChecker() {
            super(null, new DummyProvider());
            this.f12996a = eu4.a("01020304ffffffff0506070811111111");
            this.f12997b = 0;
        }

        @Override // java.security.SecureRandom, java.util.Random
        public void nextBytes(byte[] bArr) {
            System.arraycopy(this.f12996a, this.f12997b, bArr, 0, bArr.length);
            this.f12997b += bArr.length;
        }
    }

    static {
        BigInteger bigInteger = new BigInteger(128, new RandomChecker());
        BigInteger bigInteger2 = new BigInteger(120, new RandomChecker());
        bigInteger.equals(f12994c);
        bigInteger.equals(f12993b);
        bigInteger2.equals(d);
    }

    public final int a() {
        this.f12995a++;
        throw null;
    }

    @Override // java.security.SecureRandom
    public byte[] generateSeed(int i) {
        byte[] bArr = new byte[i];
        nextBytes(bArr);
        return bArr;
    }

    @Override // java.security.SecureRandom, java.util.Random
    public void nextBytes(byte[] bArr) {
        System.arraycopy(null, this.f12995a, bArr, 0, bArr.length);
        this.f12995a += bArr.length;
    }

    @Override // java.util.Random
    public int nextInt() {
        a();
        throw null;
    }

    @Override // java.util.Random
    public long nextLong() {
        a();
        throw null;
    }
}
