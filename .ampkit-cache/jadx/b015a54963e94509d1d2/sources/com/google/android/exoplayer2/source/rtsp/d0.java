package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import defpackage.p54;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class d0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ImmutableMap<String, String> f9888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ImmutableList<com.google.android.exoplayer2.source.rtsp.a> f9889b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f9890c;
    public final String d;
    public final String e;
    public final int f;

    @Nullable
    public final Uri g;

    @Nullable
    public final String h;

    @Nullable
    public final String i;

    @Nullable
    public final String j;

    @Nullable
    public final String k;

    @Nullable
    public final String l;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final HashMap<String, String> f9891a = new HashMap<>();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ImmutableList.a<com.google.android.exoplayer2.source.rtsp.a> f9892b = new ImmutableList.a<>();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f9893c = -1;

        @Nullable
        private String d;

        @Nullable
        private String e;

        @Nullable
        private String f;

        @Nullable
        private Uri g;

        @Nullable
        private String h;

        @Nullable
        private String i;

        @Nullable
        private String j;

        @Nullable
        private String k;

        @Nullable
        private String l;

        public b m(String str, String str2) {
            this.f9891a.put(str, str2);
            return this;
        }

        public b n(com.google.android.exoplayer2.source.rtsp.a aVar) {
            this.f9892b.a(aVar);
            return this;
        }

        public d0 o() {
            if (this.d == null || this.e == null || this.f == null) {
                throw new IllegalStateException("One of more mandatory SDP fields are not set.");
            }
            return new d0(this);
        }

        public b p(int i) {
            this.f9893c = i;
            return this;
        }

        public b q(String str) {
            this.h = str;
            return this;
        }

        public b r(String str) {
            this.k = str;
            return this;
        }

        public b s(String str) {
            this.i = str;
            return this;
        }

        public b t(String str) {
            this.e = str;
            return this;
        }

        public b u(String str) {
            this.l = str;
            return this;
        }

        public b v(String str) {
            this.j = str;
            return this;
        }

        public b w(String str) {
            this.d = str;
            return this;
        }

        public b x(String str) {
            this.f = str;
            return this;
        }

        public b y(Uri uri) {
            this.g = uri;
            return this;
        }
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d0.class != obj.getClass()) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return this.f == d0Var.f && this.f9888a.equals(d0Var.f9888a) && this.f9889b.equals(d0Var.f9889b) && this.d.equals(d0Var.d) && this.f9890c.equals(d0Var.f9890c) && this.e.equals(d0Var.e) && p54.c(this.l, d0Var.l) && p54.c(this.g, d0Var.g) && p54.c(this.j, d0Var.j) && p54.c(this.k, d0Var.k) && p54.c(this.h, d0Var.h) && p54.c(this.i, d0Var.i);
    }

    public int hashCode() {
        int iHashCode = (((((((((((217 + this.f9888a.hashCode()) * 31) + this.f9889b.hashCode()) * 31) + this.d.hashCode()) * 31) + this.f9890c.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f) * 31;
        String str = this.l;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Uri uri = this.g;
        int iHashCode3 = (iHashCode2 + (uri == null ? 0 : uri.hashCode())) * 31;
        String str2 = this.j;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.k;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.h;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.i;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    private d0(b bVar) {
        this.f9888a = ImmutableMap.copyOf((Map) bVar.f9891a);
        this.f9889b = bVar.f9892b.l();
        this.f9890c = (String) p54.j(bVar.d);
        this.d = (String) p54.j(bVar.e);
        this.e = (String) p54.j(bVar.f);
        this.g = bVar.g;
        this.h = bVar.h;
        this.f = bVar.f9893c;
        this.i = bVar.i;
        this.j = bVar.k;
        this.k = bVar.l;
        this.l = bVar.j;
    }
}
