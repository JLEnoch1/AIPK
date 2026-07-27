package com.efs.sdk.memleaksdk.monitor.internal;

import defpackage.ky4;
import defpackage.lr4;

/* JADX INFO: loaded from: classes3.dex */
public abstract class cb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final d f8675a = new d(0);

    public static final class a extends cb {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f8676b;

        public a(boolean z) {
            super((byte) 0);
            this.f8676b = z;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof a) && this.f8676b == ((a) obj).f8676b;
            }
            return true;
        }

        public int hashCode() {
            boolean z = this.f8676b;
            if (z) {
                return 1;
            }
            return z ? 1 : 0;
        }

        public String toString() {
            return "BooleanHolder(value=" + this.f8676b + ")";
        }
    }

    public static final class b extends cb {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte f8677b;

        public b(byte b2) {
            super((byte) 0);
            this.f8677b = b2;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof b) && this.f8677b == ((b) obj).f8677b;
            }
            return true;
        }

        public int hashCode() {
            return this.f8677b;
        }

        public String toString() {
            return "ByteHolder(value=" + ((int) this.f8677b) + ")";
        }
    }

    public static final class c extends cb {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final char f8678b;

        public c(char c2) {
            super((byte) 0);
            this.f8678b = c2;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof c) && this.f8678b == ((c) obj).f8678b;
            }
            return true;
        }

        public int hashCode() {
            return this.f8678b;
        }

        public String toString() {
            return "CharHolder(value=" + this.f8678b + ")";
        }
    }

    public static final class d {
        private d() {
        }

        public /* synthetic */ d(byte b2) {
            this();
        }
    }

    public static final class e extends cb {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final double f8679b;

        public e(double d) {
            super((byte) 0);
            this.f8679b = d;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof e) && Double.compare(this.f8679b, ((e) obj).f8679b) == 0;
            }
            return true;
        }

        public int hashCode() {
            return ky4.a(this.f8679b);
        }

        public String toString() {
            return "DoubleHolder(value=" + this.f8679b + ")";
        }
    }

    public static final class f extends cb {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final float f8680b;

        public f(float f) {
            super((byte) 0);
            this.f8680b = f;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof f) && Float.compare(this.f8680b, ((f) obj).f8680b) == 0;
            }
            return true;
        }

        public int hashCode() {
            return Float.floatToIntBits(this.f8680b);
        }

        public String toString() {
            return "FloatHolder(value=" + this.f8680b + ")";
        }
    }

    public static final class g extends cb {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f8681b;

        public g(int i) {
            super((byte) 0);
            this.f8681b = i;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof g) && this.f8681b == ((g) obj).f8681b;
            }
            return true;
        }

        public int hashCode() {
            return this.f8681b;
        }

        public String toString() {
            return "IntHolder(value=" + this.f8681b + ")";
        }
    }

    public static final class h extends cb {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final long f8682b;

        public h(long j) {
            super((byte) 0);
            this.f8682b = j;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof h) && this.f8682b == ((h) obj).f8682b;
            }
            return true;
        }

        public int hashCode() {
            return lr4.a(this.f8682b);
        }

        public String toString() {
            return "LongHolder(value=" + this.f8682b + ")";
        }
    }

    public static final class i extends cb {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f8683b;

        public i(long j) {
            super((byte) 0);
            this.f8683b = j;
        }

        public final boolean a() {
            return this.f8683b == 0;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof i) && this.f8683b == ((i) obj).f8683b;
            }
            return true;
        }

        public int hashCode() {
            return lr4.a(this.f8683b);
        }

        public String toString() {
            return "ReferenceHolder(value=" + this.f8683b + ")";
        }
    }

    public static final class j extends cb {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final short f8684b;

        public j(short s) {
            super((byte) 0);
            this.f8684b = s;
        }

        public boolean equals(Object obj) {
            if (this != obj) {
                return (obj instanceof j) && this.f8684b == ((j) obj).f8684b;
            }
            return true;
        }

        public int hashCode() {
            return this.f8684b;
        }

        public String toString() {
            return "ShortHolder(value=" + ((int) this.f8684b) + ")";
        }
    }

    private cb() {
    }

    public /* synthetic */ cb(byte b2) {
        this();
    }
}
