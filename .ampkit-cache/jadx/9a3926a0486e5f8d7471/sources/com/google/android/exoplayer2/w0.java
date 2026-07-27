package com.google.android.exoplayer2;

import android.net.Uri;
import com.google.android.exoplayer2.x0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* JADX INFO: loaded from: classes.dex */
public final class w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4829a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final e f4830b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final x0 f4831c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final c f4832d;

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f4833a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Uri f4834b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f4835c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f4836d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private long f4837e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private boolean f4838f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private boolean f4839g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private boolean f4840h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private Uri f4841i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private Map f4842j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private UUID f4843k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f4844l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private boolean f4845m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        private boolean f4846n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private List f4847o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        private byte[] f4848p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        private List f4849q;

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        private String f4850r;

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private List f4851s;

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private Uri f4852t;

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        private Object f4853u;

        /* JADX INFO: renamed from: v, reason: collision with root package name */
        private x0 f4854v;

        public b() {
            this.f4837e = Long.MIN_VALUE;
            this.f4847o = Collections.emptyList();
            this.f4842j = Collections.emptyMap();
            this.f4849q = Collections.emptyList();
            this.f4851s = Collections.emptyList();
        }

        public w0 a() {
            e eVar;
            com.google.android.exoplayer2.util.a.g(this.f4841i == null || this.f4843k != null);
            Uri uri = this.f4834b;
            if (uri != null) {
                String str = this.f4835c;
                UUID uuid = this.f4843k;
                e eVar2 = new e(uri, str, uuid != null ? new d(uuid, this.f4841i, this.f4842j, this.f4844l, this.f4846n, this.f4845m, this.f4847o, this.f4848p) : null, this.f4849q, this.f4850r, this.f4851s, this.f4852t, this.f4853u);
                String string = this.f4833a;
                if (string == null) {
                    string = this.f4834b.toString();
                }
                this.f4833a = string;
                eVar = eVar2;
            } else {
                eVar = null;
            }
            String str2 = (String) com.google.android.exoplayer2.util.a.e(this.f4833a);
            c cVar = new c(this.f4836d, this.f4837e, this.f4838f, this.f4839g, this.f4840h);
            x0 x0VarA = this.f4854v;
            if (x0VarA == null) {
                x0VarA = new x0.b().a();
            }
            return new w0(str2, cVar, eVar, x0VarA);
        }

        public b b(String str) {
            this.f4850r = str;
            return this;
        }

        public b c(String str) {
            this.f4833a = str;
            return this;
        }

        public b d(String str) {
            this.f4835c = str;
            return this;
        }

        public b e(List list) {
            this.f4849q = (list == null || list.isEmpty()) ? Collections.emptyList() : Collections.unmodifiableList(new ArrayList(list));
            return this;
        }

        public b f(Object obj) {
            this.f4853u = obj;
            return this;
        }

        public b g(Uri uri) {
            this.f4834b = uri;
            return this;
        }

        private b(w0 w0Var) {
            this();
            c cVar = w0Var.f4832d;
            this.f4837e = cVar.f4856b;
            this.f4838f = cVar.f4857c;
            this.f4839g = cVar.f4858d;
            this.f4836d = cVar.f4855a;
            this.f4840h = cVar.f4859e;
            this.f4833a = w0Var.f4829a;
            this.f4854v = w0Var.f4831c;
            e eVar = w0Var.f4830b;
            if (eVar != null) {
                this.f4852t = eVar.f4874g;
                this.f4850r = eVar.f4872e;
                this.f4835c = eVar.f4869b;
                this.f4834b = eVar.f4868a;
                this.f4849q = eVar.f4871d;
                this.f4851s = eVar.f4873f;
                this.f4853u = eVar.f4875h;
                d dVar = eVar.f4870c;
                if (dVar != null) {
                    this.f4841i = dVar.f4861b;
                    this.f4842j = dVar.f4862c;
                    this.f4844l = dVar.f4863d;
                    this.f4846n = dVar.f4865f;
                    this.f4845m = dVar.f4864e;
                    this.f4847o = dVar.f4866g;
                    this.f4843k = dVar.f4860a;
                    this.f4848p = dVar.a();
                }
            }
        }
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f4855a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f4856b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f4857c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f4858d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f4859e;

        private c(long j6, long j7, boolean z5, boolean z6, boolean z7) {
            this.f4855a = j6;
            this.f4856b = j7;
            this.f4857c = z5;
            this.f4858d = z6;
            this.f4859e = z7;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f4855a == cVar.f4855a && this.f4856b == cVar.f4856b && this.f4857c == cVar.f4857c && this.f4858d == cVar.f4858d && this.f4859e == cVar.f4859e;
        }

        public int hashCode() {
            return (((((((Long.valueOf(this.f4855a).hashCode() * 31) + Long.valueOf(this.f4856b).hashCode()) * 31) + (this.f4857c ? 1 : 0)) * 31) + (this.f4858d ? 1 : 0)) * 31) + (this.f4859e ? 1 : 0);
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final UUID f4860a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final Uri f4861b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final Map f4862c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f4863d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f4864e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final boolean f4865f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final List f4866g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private final byte[] f4867h;

        private d(UUID uuid, Uri uri, Map map, boolean z5, boolean z6, boolean z7, List list, byte[] bArr) {
            this.f4860a = uuid;
            this.f4861b = uri;
            this.f4862c = map;
            this.f4863d = z5;
            this.f4865f = z6;
            this.f4864e = z7;
            this.f4866g = list;
            this.f4867h = bArr != null ? Arrays.copyOf(bArr, bArr.length) : null;
        }

        public byte[] a() {
            byte[] bArr = this.f4867h;
            if (bArr != null) {
                return Arrays.copyOf(bArr, bArr.length);
            }
            return null;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f4860a.equals(dVar.f4860a) && com.google.android.exoplayer2.util.s0.c(this.f4861b, dVar.f4861b) && com.google.android.exoplayer2.util.s0.c(this.f4862c, dVar.f4862c) && this.f4863d == dVar.f4863d && this.f4865f == dVar.f4865f && this.f4864e == dVar.f4864e && this.f4866g.equals(dVar.f4866g) && Arrays.equals(this.f4867h, dVar.f4867h);
        }

        public int hashCode() {
            int iHashCode = this.f4860a.hashCode() * 31;
            Uri uri = this.f4861b;
            return ((((((((((((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31) + this.f4862c.hashCode()) * 31) + (this.f4863d ? 1 : 0)) * 31) + (this.f4865f ? 1 : 0)) * 31) + (this.f4864e ? 1 : 0)) * 31) + this.f4866g.hashCode()) * 31) + Arrays.hashCode(this.f4867h);
        }
    }

    public static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f4868a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f4869b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d f4870c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final List f4871d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final String f4872e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final List f4873f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final Uri f4874g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final Object f4875h;

        private e(Uri uri, String str, d dVar, List list, String str2, List list2, Uri uri2, Object obj) {
            this.f4868a = uri;
            this.f4869b = str;
            this.f4870c = dVar;
            this.f4871d = list;
            this.f4872e = str2;
            this.f4873f = list2;
            this.f4874g = uri2;
            this.f4875h = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return this.f4868a.equals(eVar.f4868a) && com.google.android.exoplayer2.util.s0.c(this.f4869b, eVar.f4869b) && com.google.android.exoplayer2.util.s0.c(this.f4870c, eVar.f4870c) && this.f4871d.equals(eVar.f4871d) && com.google.android.exoplayer2.util.s0.c(this.f4872e, eVar.f4872e) && this.f4873f.equals(eVar.f4873f) && com.google.android.exoplayer2.util.s0.c(this.f4874g, eVar.f4874g) && com.google.android.exoplayer2.util.s0.c(this.f4875h, eVar.f4875h);
        }

        public int hashCode() {
            int iHashCode = this.f4868a.hashCode() * 31;
            String str = this.f4869b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            d dVar = this.f4870c;
            int iHashCode3 = (((iHashCode2 + (dVar == null ? 0 : dVar.hashCode())) * 31) + this.f4871d.hashCode()) * 31;
            String str2 = this.f4872e;
            int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f4873f.hashCode()) * 31;
            Uri uri = this.f4874g;
            int iHashCode5 = (iHashCode4 + (uri == null ? 0 : uri.hashCode())) * 31;
            Object obj = this.f4875h;
            return iHashCode5 + (obj != null ? obj.hashCode() : 0);
        }
    }

    public static final class f {
    }

    private w0(String str, c cVar, e eVar, x0 x0Var) {
        this.f4829a = str;
        this.f4830b = eVar;
        this.f4831c = x0Var;
        this.f4832d = cVar;
    }

    public b a() {
        return new b();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w0)) {
            return false;
        }
        w0 w0Var = (w0) obj;
        return com.google.android.exoplayer2.util.s0.c(this.f4829a, w0Var.f4829a) && this.f4832d.equals(w0Var.f4832d) && com.google.android.exoplayer2.util.s0.c(this.f4830b, w0Var.f4830b) && com.google.android.exoplayer2.util.s0.c(this.f4831c, w0Var.f4831c);
    }

    public int hashCode() {
        int iHashCode = this.f4829a.hashCode() * 31;
        e eVar = this.f4830b;
        return ((((iHashCode + (eVar != null ? eVar.hashCode() : 0)) * 31) + this.f4832d.hashCode()) * 31) + this.f4831c.hashCode();
    }
}
