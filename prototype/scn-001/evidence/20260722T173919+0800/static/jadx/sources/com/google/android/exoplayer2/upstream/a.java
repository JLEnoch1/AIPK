package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import anet.channel.request.Request;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.mf;
import defpackage.zr0;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Uri f10131a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f10132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f10133c;

    @Nullable
    public final byte[] d;
    public final Map<String, String> e;

    @Deprecated
    public final long f;
    public final long g;
    public final long h;

    @Nullable
    public final String i;
    public final int j;

    @Nullable
    public final Object k;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private Uri f10134a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f10135b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f10136c;

        @Nullable
        private byte[] d;
        private Map<String, String> e;
        private long f;
        private long g;

        @Nullable
        private String h;
        private int i;

        @Nullable
        private Object j;

        public a a() {
            mf.j(this.f10134a, "The uri must be set.");
            return new a(this.f10134a, this.f10135b, this.f10136c, this.d, this.e, this.f, this.g, this.h, this.i, this.j);
        }

        @CanIgnoreReturnValue
        public b b(int i) {
            this.i = i;
            return this;
        }

        @CanIgnoreReturnValue
        public b c(@Nullable byte[] bArr) {
            this.d = bArr;
            return this;
        }

        @CanIgnoreReturnValue
        public b d(int i) {
            this.f10136c = i;
            return this;
        }

        @CanIgnoreReturnValue
        public b e(Map<String, String> map) {
            this.e = map;
            return this;
        }

        @CanIgnoreReturnValue
        public b f(@Nullable String str) {
            this.h = str;
            return this;
        }

        @CanIgnoreReturnValue
        public b g(long j) {
            this.g = j;
            return this;
        }

        @CanIgnoreReturnValue
        public b h(long j) {
            this.f = j;
            return this;
        }

        @CanIgnoreReturnValue
        public b i(Uri uri) {
            this.f10134a = uri;
            return this;
        }

        @CanIgnoreReturnValue
        public b j(String str) {
            this.f10134a = Uri.parse(str);
            return this;
        }

        @CanIgnoreReturnValue
        public b k(long j) {
            this.f10135b = j;
            return this;
        }

        public b() {
            this.f10136c = 1;
            this.e = Collections.emptyMap();
            this.g = -1L;
        }

        private b(a aVar) {
            this.f10134a = aVar.f10131a;
            this.f10135b = aVar.f10132b;
            this.f10136c = aVar.f10133c;
            this.d = aVar.d;
            this.e = aVar.e;
            this.f = aVar.g;
            this.g = aVar.h;
            this.h = aVar.i;
            this.i = aVar.j;
            this.j = aVar.k;
        }
    }

    static {
        zr0.a("goog.exo.datasource");
    }

    public static String c(int i) {
        if (i == 1) {
            return "GET";
        }
        if (i == 2) {
            return "POST";
        }
        if (i == 3) {
            return Request.Method.HEAD;
        }
        throw new IllegalStateException();
    }

    public b a() {
        return new b();
    }

    public final String b() {
        return c(this.f10133c);
    }

    public boolean d(int i) {
        return (this.j & i) == i;
    }

    public a e(long j) {
        long j2 = this.h;
        return f(j, j2 != -1 ? j2 - j : -1L);
    }

    public a f(long j, long j2) {
        return (j == 0 && this.h == j2) ? this : new a(this.f10131a, this.f10132b, this.f10133c, this.d, this.e, this.g + j, j2, this.i, this.j, this.k);
    }

    public String toString() {
        return "DataSpec[" + b() + " " + this.f10131a + ", " + this.g + ", " + this.h + ", " + this.i + ", " + this.j + "]";
    }

    public a(Uri uri) {
        this(uri, 0L, -1L);
    }

    public a(Uri uri, long j, long j2) {
        this(uri, 0L, 1, null, Collections.emptyMap(), j, j2, null, 0, null);
    }

    private a(Uri uri, long j, int i, @Nullable byte[] bArr, Map<String, String> map, long j2, long j3, @Nullable String str, int i2, @Nullable Object obj) {
        byte[] bArr2 = bArr;
        long j4 = j + j2;
        boolean z = true;
        mf.a(j4 >= 0);
        mf.a(j2 >= 0);
        if (j3 <= 0 && j3 != -1) {
            z = false;
        }
        mf.a(z);
        this.f10131a = uri;
        this.f10132b = j;
        this.f10133c = i;
        this.d = (bArr2 == null || bArr2.length == 0) ? null : bArr2;
        this.e = Collections.unmodifiableMap(new HashMap(map));
        this.g = j2;
        this.f = j4;
        this.h = j3;
        this.i = str;
        this.j = i2;
        this.k = obj;
    }
}
