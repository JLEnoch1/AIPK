package com.google.android.datatransport.cct.internal;

import androidx.annotation.Nullable;
import com.google.android.datatransport.cct.internal.j;
import java.util.Arrays;

/* JADX INFO: loaded from: classes3.dex */
final class f extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f9233a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Integer f9234b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f9235c;
    private final byte[] d;
    private final String e;
    private final long f;
    private final NetworkConnectionInfo g;

    static final class b extends j.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Long f9236a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f9237b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Long f9238c;
        private byte[] d;
        private String e;
        private Long f;
        private NetworkConnectionInfo g;

        b() {
        }

        @Override // com.google.android.datatransport.cct.internal.j.a
        public j a() {
            String str = "";
            if (this.f9236a == null) {
                str = " eventTimeMs";
            }
            if (this.f9238c == null) {
                str = str + " eventUptimeMs";
            }
            if (this.f == null) {
                str = str + " timezoneOffsetSeconds";
            }
            if (str.isEmpty()) {
                return new f(this.f9236a.longValue(), this.f9237b, this.f9238c.longValue(), this.d, this.e, this.f.longValue(), this.g);
            }
            throw new IllegalStateException("Missing required properties:" + str);
        }

        @Override // com.google.android.datatransport.cct.internal.j.a
        public j.a b(@Nullable Integer num) {
            this.f9237b = num;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.j.a
        public j.a c(long j) {
            this.f9236a = Long.valueOf(j);
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.j.a
        public j.a d(long j) {
            this.f9238c = Long.valueOf(j);
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.j.a
        public j.a e(@Nullable NetworkConnectionInfo networkConnectionInfo) {
            this.g = networkConnectionInfo;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.j.a
        j.a f(@Nullable byte[] bArr) {
            this.d = bArr;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.j.a
        j.a g(@Nullable String str) {
            this.e = str;
            return this;
        }

        @Override // com.google.android.datatransport.cct.internal.j.a
        public j.a h(long j) {
            this.f = Long.valueOf(j);
            return this;
        }
    }

    @Override // com.google.android.datatransport.cct.internal.j
    @Nullable
    public Integer b() {
        return this.f9234b;
    }

    @Override // com.google.android.datatransport.cct.internal.j
    public long c() {
        return this.f9233a;
    }

    @Override // com.google.android.datatransport.cct.internal.j
    public long d() {
        return this.f9235c;
    }

    @Override // com.google.android.datatransport.cct.internal.j
    @Nullable
    public NetworkConnectionInfo e() {
        return this.g;
    }

    public boolean equals(Object obj) {
        Integer num;
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (this.f9233a == jVar.c() && ((num = this.f9234b) != null ? num.equals(jVar.b()) : jVar.b() == null) && this.f9235c == jVar.d()) {
            if (Arrays.equals(this.d, jVar instanceof f ? ((f) jVar).d : jVar.f()) && ((str = this.e) != null ? str.equals(jVar.g()) : jVar.g() == null) && this.f == jVar.h()) {
                NetworkConnectionInfo networkConnectionInfo = this.g;
                if (networkConnectionInfo == null) {
                    if (jVar.e() == null) {
                        return true;
                    }
                } else if (networkConnectionInfo.equals(jVar.e())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.google.android.datatransport.cct.internal.j
    @Nullable
    public byte[] f() {
        return this.d;
    }

    @Override // com.google.android.datatransport.cct.internal.j
    @Nullable
    public String g() {
        return this.e;
    }

    @Override // com.google.android.datatransport.cct.internal.j
    public long h() {
        return this.f;
    }

    public int hashCode() {
        long j = this.f9233a;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        Integer num = this.f9234b;
        int iHashCode = num == null ? 0 : num.hashCode();
        long j2 = this.f9235c;
        int iHashCode2 = (((((i ^ iHashCode) * 1000003) ^ ((int) (j2 ^ (j2 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.d)) * 1000003;
        String str = this.e;
        int iHashCode3 = str == null ? 0 : str.hashCode();
        long j3 = this.f;
        int i2 = (((iHashCode2 ^ iHashCode3) * 1000003) ^ ((int) ((j3 >>> 32) ^ j3))) * 1000003;
        NetworkConnectionInfo networkConnectionInfo = this.g;
        return i2 ^ (networkConnectionInfo != null ? networkConnectionInfo.hashCode() : 0);
    }

    public String toString() {
        return "LogEvent{eventTimeMs=" + this.f9233a + ", eventCode=" + this.f9234b + ", eventUptimeMs=" + this.f9235c + ", sourceExtension=" + Arrays.toString(this.d) + ", sourceExtensionJsonProto3=" + this.e + ", timezoneOffsetSeconds=" + this.f + ", networkConnectionInfo=" + this.g + "}";
    }

    private f(long j, @Nullable Integer num, long j2, @Nullable byte[] bArr, @Nullable String str, long j3, @Nullable NetworkConnectionInfo networkConnectionInfo) {
        this.f9233a = j;
        this.f9234b = num;
        this.f9235c = j2;
        this.d = bArr;
        this.e = str;
        this.f = j3;
        this.g = networkConnectionInfo;
    }
}
