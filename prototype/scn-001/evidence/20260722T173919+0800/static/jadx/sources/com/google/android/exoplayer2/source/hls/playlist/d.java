package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.b0;
import defpackage.sd1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class d extends sd1 {
    public final int d;
    public final long e;
    public final boolean f;
    public final boolean g;
    public final long h;
    public final boolean i;
    public final int j;
    public final long k;
    public final int l;
    public final long m;
    public final long n;
    public final boolean o;
    public final boolean p;

    @Nullable
    public final DrmInitData q;
    public final List<C0431d> r;
    public final List<b> s;
    public final Map<Uri, c> t;
    public final long u;
    public final f v;

    public static final class b extends e {
        public final boolean l;
        public final boolean m;

        public b(String str, @Nullable C0431d c0431d, long j, int i, long j2, @Nullable DrmInitData drmInitData, @Nullable String str2, @Nullable String str3, long j3, long j4, boolean z, boolean z2, boolean z3) {
            super(str, c0431d, j, i, j2, drmInitData, str2, str3, j3, j4, z);
            this.l = z2;
            this.m = z3;
        }

        public b c(long j, int i) {
            return new b(this.f9820a, this.f9821b, this.f9822c, i, j, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m);
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f9817a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f9818b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f9819c;

        public c(Uri uri, long j, int i) {
            this.f9817a = uri;
            this.f9818b = j;
            this.f9819c = i;
        }
    }

    public static class e implements Comparable<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f9820a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final C0431d f9821b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f9822c;
        public final int d;
        public final long e;

        @Nullable
        public final DrmInitData f;

        @Nullable
        public final String g;

        @Nullable
        public final String h;
        public final long i;
        public final long j;
        public final boolean k;

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(Long l) {
            if (this.e > l.longValue()) {
                return 1;
            }
            return this.e < l.longValue() ? -1 : 0;
        }

        private e(String str, @Nullable C0431d c0431d, long j, int i, long j2, @Nullable DrmInitData drmInitData, @Nullable String str2, @Nullable String str3, long j3, long j4, boolean z) {
            this.f9820a = str;
            this.f9821b = c0431d;
            this.f9822c = j;
            this.d = i;
            this.e = j2;
            this.f = drmInitData;
            this.g = str2;
            this.h = str3;
            this.i = j3;
            this.j = j4;
            this.k = z;
        }
    }

    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f9823a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final boolean f9824b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f9825c;
        public final long d;
        public final boolean e;

        public f(long j, boolean z, long j2, long j3, boolean z2) {
            this.f9823a = j;
            this.f9824b = z;
            this.f9825c = j2;
            this.d = j3;
            this.e = z2;
        }
    }

    public d(int i, String str, List<String> list, long j, boolean z, long j2, boolean z2, int i2, long j3, int i3, long j4, long j5, boolean z3, boolean z4, boolean z5, @Nullable DrmInitData drmInitData, List<C0431d> list2, List<b> list3, f fVar, Map<Uri, c> map) {
        super(str, list, z3);
        this.d = i;
        this.h = j2;
        this.g = z;
        this.i = z2;
        this.j = i2;
        this.k = j3;
        this.l = i3;
        this.m = j4;
        this.n = j5;
        this.o = z4;
        this.p = z5;
        this.q = drmInitData;
        this.r = ImmutableList.copyOf((Collection) list2);
        this.s = ImmutableList.copyOf((Collection) list3);
        this.t = ImmutableMap.copyOf((Map) map);
        if (!list3.isEmpty()) {
            b bVar = (b) b0.g(list3);
            this.u = bVar.e + bVar.f9822c;
        } else if (list2.isEmpty()) {
            this.u = 0L;
        } else {
            C0431d c0431d = (C0431d) b0.g(list2);
            this.u = c0431d.e + c0431d.f9822c;
        }
        this.e = j != -9223372036854775807L ? j >= 0 ? Math.min(this.u, j) : Math.max(0L, this.u + j) : -9223372036854775807L;
        this.f = j >= 0;
        this.v = fVar;
    }

    @Override // defpackage.yw0
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public d a(List<StreamKey> list) {
        return this;
    }

    public d c(long j, int i) {
        return new d(this.d, this.f26154a, this.f26155b, this.e, this.g, j, true, i, this.k, this.l, this.m, this.n, this.f26156c, this.o, this.p, this.q, this.r, this.s, this.v, this.t);
    }

    public d d() {
        return this.o ? this : new d(this.d, this.f26154a, this.f26155b, this.e, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.f26156c, true, this.p, this.q, this.r, this.s, this.v, this.t);
    }

    public long e() {
        return this.h + this.u;
    }

    public boolean f(@Nullable d dVar) {
        if (dVar == null) {
            return true;
        }
        long j = this.k;
        long j2 = dVar.k;
        if (j > j2) {
            return true;
        }
        if (j < j2) {
            return false;
        }
        int size = this.r.size() - dVar.r.size();
        if (size != 0) {
            return size > 0;
        }
        int size2 = this.s.size();
        int size3 = dVar.s.size();
        if (size2 <= size3) {
            return size2 == size3 && this.o && !dVar.o;
        }
        return true;
    }

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.hls.playlist.d$d, reason: collision with other inner class name */
    public static final class C0431d extends e {
        public final String l;
        public final List<b> m;

        public C0431d(String str, long j, long j2, @Nullable String str2, @Nullable String str3) {
            this(str, null, "", 0L, -1, -9223372036854775807L, null, str2, str3, j, j2, false, ImmutableList.of());
        }

        public C0431d c(long j, int i) {
            ArrayList arrayList = new ArrayList();
            long j2 = j;
            for (int i2 = 0; i2 < this.m.size(); i2++) {
                b bVar = this.m.get(i2);
                arrayList.add(bVar.c(j2, i));
                j2 += bVar.f9822c;
            }
            return new C0431d(this.f9820a, this.f9821b, this.l, this.f9822c, i, j, this.f, this.g, this.h, this.i, this.j, this.k, arrayList);
        }

        public C0431d(String str, @Nullable C0431d c0431d, String str2, long j, int i, long j2, @Nullable DrmInitData drmInitData, @Nullable String str3, @Nullable String str4, long j3, long j4, boolean z, List<b> list) {
            super(str, c0431d, j, i, j2, drmInitData, str3, str4, j3, j4, z);
            this.l = str2;
            this.m = ImmutableList.copyOf((Collection) list);
        }
    }
}
