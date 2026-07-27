package com.efs.sdk.memleaksdk.monitor.internal;

import defpackage.pn1;

/* JADX INFO: loaded from: classes3.dex */
public abstract class cm {

    public static final class a extends cm {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f8712a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f8713b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f8714c;
        private final long d;
        private final long e;

        public a(long j, long j2, int i, long j3, int i2) {
            super((byte) 0);
            this.d = j;
            this.f8712a = j2;
            this.f8713b = i;
            this.e = j3;
            this.f8714c = i2;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.cm
        public long a() {
            return this.d;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.cm
        public long b() {
            return this.e;
        }
    }

    public static final class b extends cm {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f8715a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f8716b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f8717c;

        public b(long j, long j2, long j3) {
            super((byte) 0);
            this.f8716b = j;
            this.f8715a = j2;
            this.f8717c = j3;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.cm
        public long a() {
            return this.f8716b;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.cm
        public long b() {
            return this.f8717c;
        }
    }

    public static final class c extends cm {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f8718a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f8719b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f8720c;

        public c(long j, long j2, long j3) {
            super((byte) 0);
            this.f8719b = j;
            this.f8718a = j2;
            this.f8720c = j3;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.cm
        public long a() {
            return this.f8719b;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.cm
        public long b() {
            return this.f8720c;
        }
    }

    public static final class d extends cm {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte f8721a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f8722b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f8723c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(long j, br brVar, long j2) {
            super((byte) 0);
            pn1.f(brVar, "primitiveType");
            this.f8722b = j;
            this.f8723c = j2;
            this.f8721a = (byte) brVar.ordinal();
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.cm
        public long a() {
            return this.f8722b;
        }

        @Override // com.efs.sdk.memleaksdk.monitor.internal.cm
        public long b() {
            return this.f8723c;
        }

        public final br c() {
            return br.values()[this.f8721a];
        }
    }

    private cm() {
    }

    public /* synthetic */ cm(byte b2) {
        this();
    }

    public abstract long a();

    public abstract long b();
}
