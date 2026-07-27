package com.google.android.exoplayer2;

import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.IntRange;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.z0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import defpackage.mf;
import defpackage.p54;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class z0 implements com.google.android.exoplayer2.g {
    public static final z0 i = new c().a();
    private static final String j = p54.t0(0);
    private static final String k = p54.t0(1);
    private static final String l = p54.t0(2);
    private static final String m = p54.t0(3);
    private static final String n = p54.t0(4);
    public static final g.a<z0> o = new g.a() { // from class: j32
        @Override // com.google.android.exoplayer2.g.a
        public final g a(Bundle bundle) {
            return z0.c(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f10271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    public final h f10272b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    @Deprecated
    public final i f10273c;
    public final g d;
    public final a1 e;
    public final d f;

    @Deprecated
    public final e g;
    public final j h;

    public static final class b {
    }

    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private String f10274a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private Uri f10275b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private String f10276c;
        private d.a d;
        private f.a e;
        private List<StreamKey> f;

        @Nullable
        private String g;
        private ImmutableList<l> h;

        @Nullable
        private Object i;

        @Nullable
        private a1 j;
        private g.a k;
        private j l;

        public z0 a() {
            i iVar;
            mf.g(this.e.f10287b == null || this.e.f10286a != null);
            Uri uri = this.f10275b;
            if (uri != null) {
                iVar = new i(uri, this.f10276c, this.e.f10286a != null ? this.e.i() : null, null, this.f, this.g, this.h, this.i);
            } else {
                iVar = null;
            }
            String str = this.f10274a;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            e eVarG = this.d.g();
            g gVarF = this.k.f();
            a1 a1Var = this.j;
            if (a1Var == null) {
                a1Var = a1.I;
            }
            return new z0(str2, eVarG, iVar, gVarF, a1Var, this.l);
        }

        @CanIgnoreReturnValue
        public c b(@Nullable String str) {
            this.g = str;
            return this;
        }

        @CanIgnoreReturnValue
        public c c(g gVar) {
            this.k = gVar.b();
            return this;
        }

        @CanIgnoreReturnValue
        public c d(String str) {
            this.f10274a = (String) mf.e(str);
            return this;
        }

        @CanIgnoreReturnValue
        public c e(List<l> list) {
            this.h = ImmutableList.copyOf((Collection) list);
            return this;
        }

        @CanIgnoreReturnValue
        public c f(@Nullable Object obj) {
            this.i = obj;
            return this;
        }

        @CanIgnoreReturnValue
        public c g(@Nullable Uri uri) {
            this.f10275b = uri;
            return this;
        }

        @CanIgnoreReturnValue
        public c h(@Nullable String str) {
            return g(str == null ? null : Uri.parse(str));
        }

        public c() {
            this.d = new d.a();
            this.e = new f.a();
            this.f = Collections.emptyList();
            this.h = ImmutableList.of();
            this.k = new g.a();
            this.l = j.d;
        }

        private c(z0 z0Var) {
            f.a aVar;
            this();
            this.d = z0Var.f.b();
            this.f10274a = z0Var.f10271a;
            this.j = z0Var.e;
            this.k = z0Var.d.b();
            this.l = z0Var.h;
            h hVar = z0Var.f10272b;
            if (hVar != null) {
                this.g = hVar.e;
                this.f10276c = hVar.f10296b;
                this.f10275b = hVar.f10295a;
                this.f = hVar.d;
                this.h = hVar.f;
                this.i = hVar.h;
                f fVar = hVar.f10297c;
                if (fVar != null) {
                    aVar = fVar.b();
                } else {
                    aVar = new f.a();
                }
                this.e = aVar;
            }
        }
    }

    public static class d implements com.google.android.exoplayer2.g {
        public static final d f = new a().f();
        private static final String g = p54.t0(0);
        private static final String h = p54.t0(1);
        private static final String i = p54.t0(2);
        private static final String j = p54.t0(3);
        private static final String k = p54.t0(4);
        public static final g.a<e> l = new g.a() { // from class: k32
            @Override // com.google.android.exoplayer2.g.a
            public final g a(Bundle bundle) {
                return z0.d.c(bundle);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @IntRange(from = 0)
        public final long f10277a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f10278b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final boolean f10279c;
        public final boolean d;
        public final boolean e;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private long f10280a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f10281b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private boolean f10282c;
            private boolean d;
            private boolean e;

            public d f() {
                return g();
            }

            @Deprecated
            public e g() {
                return new e(this);
            }

            @CanIgnoreReturnValue
            public a h(long j) {
                mf.a(j == Long.MIN_VALUE || j >= 0);
                this.f10281b = j;
                return this;
            }

            @CanIgnoreReturnValue
            public a i(boolean z) {
                this.d = z;
                return this;
            }

            @CanIgnoreReturnValue
            public a j(boolean z) {
                this.f10282c = z;
                return this;
            }

            @CanIgnoreReturnValue
            public a k(@IntRange(from = 0) long j) {
                mf.a(j >= 0);
                this.f10280a = j;
                return this;
            }

            @CanIgnoreReturnValue
            public a l(boolean z) {
                this.e = z;
                return this;
            }

            public a() {
                this.f10281b = Long.MIN_VALUE;
            }

            private a(d dVar) {
                this.f10280a = dVar.f10277a;
                this.f10281b = dVar.f10278b;
                this.f10282c = dVar.f10279c;
                this.d = dVar.d;
                this.e = dVar.e;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ e c(Bundle bundle) {
            a aVar = new a();
            String str = g;
            d dVar = f;
            return aVar.k(bundle.getLong(str, dVar.f10277a)).h(bundle.getLong(h, dVar.f10278b)).j(bundle.getBoolean(i, dVar.f10279c)).i(bundle.getBoolean(j, dVar.d)).l(bundle.getBoolean(k, dVar.e)).g();
        }

        public a b() {
            return new a();
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return this.f10277a == dVar.f10277a && this.f10278b == dVar.f10278b && this.f10279c == dVar.f10279c && this.d == dVar.d && this.e == dVar.e;
        }

        public int hashCode() {
            long j2 = this.f10277a;
            int i2 = ((int) (j2 ^ (j2 >>> 32))) * 31;
            long j3 = this.f10278b;
            return ((((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.f10279c ? 1 : 0)) * 31) + (this.d ? 1 : 0)) * 31) + (this.e ? 1 : 0);
        }

        @Override // com.google.android.exoplayer2.g
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            long j2 = this.f10277a;
            d dVar = f;
            if (j2 != dVar.f10277a) {
                bundle.putLong(g, j2);
            }
            long j3 = this.f10278b;
            if (j3 != dVar.f10278b) {
                bundle.putLong(h, j3);
            }
            boolean z = this.f10279c;
            if (z != dVar.f10279c) {
                bundle.putBoolean(i, z);
            }
            boolean z2 = this.d;
            if (z2 != dVar.d) {
                bundle.putBoolean(j, z2);
            }
            boolean z3 = this.e;
            if (z3 != dVar.e) {
                bundle.putBoolean(k, z3);
            }
            return bundle;
        }

        private d(a aVar) {
            this.f10277a = aVar.f10280a;
            this.f10278b = aVar.f10281b;
            this.f10279c = aVar.f10282c;
            this.d = aVar.d;
            this.e = aVar.e;
        }
    }

    @Deprecated
    public static final class e extends d {
        public static final e m = new d.a().g();

        private e(d.a aVar) {
            super(aVar);
        }
    }

    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final UUID f10283a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Deprecated
        public final UUID f10284b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final Uri f10285c;

        @Deprecated
        public final ImmutableMap<String, String> d;
        public final ImmutableMap<String, String> e;
        public final boolean f;
        public final boolean g;
        public final boolean h;

        @Deprecated
        public final ImmutableList<Integer> i;
        public final ImmutableList<Integer> j;

        @Nullable
        private final byte[] k;

        public a b() {
            return new a();
        }

        @Nullable
        public byte[] c() {
            byte[] bArr = this.k;
            if (bArr != null) {
                return Arrays.copyOf(bArr, bArr.length);
            }
            return null;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return this.f10283a.equals(fVar.f10283a) && p54.c(this.f10285c, fVar.f10285c) && p54.c(this.e, fVar.e) && this.f == fVar.f && this.h == fVar.h && this.g == fVar.g && this.j.equals(fVar.j) && Arrays.equals(this.k, fVar.k);
        }

        public int hashCode() {
            int iHashCode = this.f10283a.hashCode() * 31;
            Uri uri = this.f10285c;
            return ((((((((((((iHashCode + (uri != null ? uri.hashCode() : 0)) * 31) + this.e.hashCode()) * 31) + (this.f ? 1 : 0)) * 31) + (this.h ? 1 : 0)) * 31) + (this.g ? 1 : 0)) * 31) + this.j.hashCode()) * 31) + Arrays.hashCode(this.k);
        }

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @Nullable
            private UUID f10286a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @Nullable
            private Uri f10287b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private ImmutableMap<String, String> f10288c;
            private boolean d;
            private boolean e;
            private boolean f;
            private ImmutableList<Integer> g;

            @Nullable
            private byte[] h;

            public f i() {
                return new f(this);
            }

            @Deprecated
            private a() {
                this.f10288c = ImmutableMap.of();
                this.g = ImmutableList.of();
            }

            private a(f fVar) {
                this.f10286a = fVar.f10283a;
                this.f10287b = fVar.f10285c;
                this.f10288c = fVar.e;
                this.d = fVar.f;
                this.e = fVar.g;
                this.f = fVar.h;
                this.g = fVar.j;
                this.h = fVar.k;
            }
        }

        private f(a aVar) {
            mf.g((aVar.f && aVar.f10287b == null) ? false : true);
            UUID uuid = (UUID) mf.e(aVar.f10286a);
            this.f10283a = uuid;
            this.f10284b = uuid;
            this.f10285c = aVar.f10287b;
            this.d = aVar.f10288c;
            this.e = aVar.f10288c;
            this.f = aVar.d;
            this.h = aVar.f;
            this.g = aVar.e;
            this.i = aVar.g;
            this.j = aVar.g;
            this.k = aVar.h != null ? Arrays.copyOf(aVar.h, aVar.h.length) : null;
        }
    }

    public static final class g implements com.google.android.exoplayer2.g {
        public static final g f = new a().f();
        private static final String g = p54.t0(0);
        private static final String h = p54.t0(1);
        private static final String i = p54.t0(2);
        private static final String j = p54.t0(3);
        private static final String k = p54.t0(4);
        public static final g.a<g> l = new g.a() { // from class: l32
            @Override // com.google.android.exoplayer2.g.a
            public final g a(Bundle bundle) {
                return z0.g.c(bundle);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f10289a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f10290b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long f10291c;
        public final float d;
        public final float e;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private long f10292a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private long f10293b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private long f10294c;
            private float d;
            private float e;

            public g f() {
                return new g(this);
            }

            @CanIgnoreReturnValue
            public a g(long j) {
                this.f10294c = j;
                return this;
            }

            @CanIgnoreReturnValue
            public a h(float f) {
                this.e = f;
                return this;
            }

            @CanIgnoreReturnValue
            public a i(long j) {
                this.f10293b = j;
                return this;
            }

            @CanIgnoreReturnValue
            public a j(float f) {
                this.d = f;
                return this;
            }

            @CanIgnoreReturnValue
            public a k(long j) {
                this.f10292a = j;
                return this;
            }

            public a() {
                this.f10292a = -9223372036854775807L;
                this.f10293b = -9223372036854775807L;
                this.f10294c = -9223372036854775807L;
                this.d = -3.4028235E38f;
                this.e = -3.4028235E38f;
            }

            private a(g gVar) {
                this.f10292a = gVar.f10289a;
                this.f10293b = gVar.f10290b;
                this.f10294c = gVar.f10291c;
                this.d = gVar.d;
                this.e = gVar.e;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ g c(Bundle bundle) {
            String str = g;
            g gVar = f;
            return new g(bundle.getLong(str, gVar.f10289a), bundle.getLong(h, gVar.f10290b), bundle.getLong(i, gVar.f10291c), bundle.getFloat(j, gVar.d), bundle.getFloat(k, gVar.e));
        }

        public a b() {
            return new a();
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return this.f10289a == gVar.f10289a && this.f10290b == gVar.f10290b && this.f10291c == gVar.f10291c && this.d == gVar.d && this.e == gVar.e;
        }

        public int hashCode() {
            long j2 = this.f10289a;
            long j3 = this.f10290b;
            int i2 = ((((int) (j2 ^ (j2 >>> 32))) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
            long j4 = this.f10291c;
            int i3 = (i2 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
            float f2 = this.d;
            int iFloatToIntBits = (i3 + (f2 != 0.0f ? Float.floatToIntBits(f2) : 0)) * 31;
            float f3 = this.e;
            return iFloatToIntBits + (f3 != 0.0f ? Float.floatToIntBits(f3) : 0);
        }

        @Override // com.google.android.exoplayer2.g
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            long j2 = this.f10289a;
            g gVar = f;
            if (j2 != gVar.f10289a) {
                bundle.putLong(g, j2);
            }
            long j3 = this.f10290b;
            if (j3 != gVar.f10290b) {
                bundle.putLong(h, j3);
            }
            long j4 = this.f10291c;
            if (j4 != gVar.f10291c) {
                bundle.putLong(i, j4);
            }
            float f2 = this.d;
            if (f2 != gVar.d) {
                bundle.putFloat(j, f2);
            }
            float f3 = this.e;
            if (f3 != gVar.e) {
                bundle.putFloat(k, f3);
            }
            return bundle;
        }

        private g(a aVar) {
            this(aVar.f10292a, aVar.f10293b, aVar.f10294c, aVar.d, aVar.e);
        }

        @Deprecated
        public g(long j2, long j3, long j4, float f2, float f3) {
            this.f10289a = j2;
            this.f10290b = j3;
            this.f10291c = j4;
            this.d = f2;
            this.e = f3;
        }
    }

    public static class h {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f10295a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f10296b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final f f10297c;
        public final List<StreamKey> d;

        @Nullable
        public final String e;
        public final ImmutableList<l> f;

        @Deprecated
        public final List<k> g;

        @Nullable
        public final Object h;

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return this.f10295a.equals(hVar.f10295a) && p54.c(this.f10296b, hVar.f10296b) && p54.c(this.f10297c, hVar.f10297c) && p54.c(null, null) && this.d.equals(hVar.d) && p54.c(this.e, hVar.e) && this.f.equals(hVar.f) && p54.c(this.h, hVar.h);
        }

        public int hashCode() {
            int iHashCode = this.f10295a.hashCode() * 31;
            String str = this.f10296b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            f fVar = this.f10297c;
            int iHashCode3 = (((((iHashCode2 + (fVar == null ? 0 : fVar.hashCode())) * 31) + 0) * 31) + this.d.hashCode()) * 31;
            String str2 = this.e;
            int iHashCode4 = (((iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.f.hashCode()) * 31;
            Object obj = this.h;
            return iHashCode4 + (obj != null ? obj.hashCode() : 0);
        }

        private h(Uri uri, @Nullable String str, @Nullable f fVar, @Nullable b bVar, List<StreamKey> list, @Nullable String str2, ImmutableList<l> immutableList, @Nullable Object obj) {
            this.f10295a = uri;
            this.f10296b = str;
            this.f10297c = fVar;
            this.d = list;
            this.e = str2;
            this.f = immutableList;
            ImmutableList.a aVarBuilder = ImmutableList.builder();
            for (int i = 0; i < immutableList.size(); i++) {
                aVarBuilder.a(immutableList.get(i).a().i());
            }
            this.g = aVarBuilder.l();
            this.h = obj;
        }
    }

    @Deprecated
    public static final class i extends h {
        private i(Uri uri, @Nullable String str, @Nullable f fVar, @Nullable b bVar, List<StreamKey> list, @Nullable String str2, ImmutableList<l> immutableList, @Nullable Object obj) {
            super(uri, str, fVar, bVar, list, str2, immutableList, obj);
        }
    }

    public static final class j implements com.google.android.exoplayer2.g {
        public static final j d = new a().d();
        private static final String e = p54.t0(0);
        private static final String f = p54.t0(1);
        private static final String g = p54.t0(2);
        public static final g.a<j> h = new g.a() { // from class: m32
            @Override // com.google.android.exoplayer2.g.a
            public final g a(Bundle bundle) {
                return z0.j.b(bundle);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final Uri f10298a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f10299b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final Bundle f10300c;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @Nullable
            private Uri f10301a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @Nullable
            private String f10302b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @Nullable
            private Bundle f10303c;

            public j d() {
                return new j(this);
            }

            @CanIgnoreReturnValue
            public a e(@Nullable Bundle bundle) {
                this.f10303c = bundle;
                return this;
            }

            @CanIgnoreReturnValue
            public a f(@Nullable Uri uri) {
                this.f10301a = uri;
                return this;
            }

            @CanIgnoreReturnValue
            public a g(@Nullable String str) {
                this.f10302b = str;
                return this;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ j b(Bundle bundle) {
            return new a().f((Uri) bundle.getParcelable(e)).g(bundle.getString(f)).e(bundle.getBundle(g)).d();
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return p54.c(this.f10298a, jVar.f10298a) && p54.c(this.f10299b, jVar.f10299b);
        }

        public int hashCode() {
            Uri uri = this.f10298a;
            int iHashCode = (uri == null ? 0 : uri.hashCode()) * 31;
            String str = this.f10299b;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // com.google.android.exoplayer2.g
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            Uri uri = this.f10298a;
            if (uri != null) {
                bundle.putParcelable(e, uri);
            }
            String str = this.f10299b;
            if (str != null) {
                bundle.putString(f, str);
            }
            Bundle bundle2 = this.f10300c;
            if (bundle2 != null) {
                bundle.putBundle(g, bundle2);
            }
            return bundle;
        }

        private j(a aVar) {
            this.f10298a = aVar.f10301a;
            this.f10299b = aVar.f10302b;
            this.f10300c = aVar.f10303c;
        }
    }

    @Deprecated
    public static final class k extends l {
        private k(l.a aVar) {
            super(aVar);
        }
    }

    public static class l {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final Uri f10304a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final String f10305b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public final String f10306c;
        public final int d;
        public final int e;

        @Nullable
        public final String f;

        @Nullable
        public final String g;

        public static final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private Uri f10307a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @Nullable
            private String f10308b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @Nullable
            private String f10309c;
            private int d;
            private int e;

            @Nullable
            private String f;

            @Nullable
            private String g;

            /* JADX INFO: Access modifiers changed from: private */
            public k i() {
                return new k(this);
            }

            private a(l lVar) {
                this.f10307a = lVar.f10304a;
                this.f10308b = lVar.f10305b;
                this.f10309c = lVar.f10306c;
                this.d = lVar.d;
                this.e = lVar.e;
                this.f = lVar.f;
                this.g = lVar.g;
            }
        }

        public a a() {
            return new a();
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            return this.f10304a.equals(lVar.f10304a) && p54.c(this.f10305b, lVar.f10305b) && p54.c(this.f10306c, lVar.f10306c) && this.d == lVar.d && this.e == lVar.e && p54.c(this.f, lVar.f) && p54.c(this.g, lVar.g);
        }

        public int hashCode() {
            int iHashCode = this.f10304a.hashCode() * 31;
            String str = this.f10305b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.f10306c;
            int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.d) * 31) + this.e) * 31;
            String str3 = this.f;
            int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.g;
            return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
        }

        private l(a aVar) {
            this.f10304a = aVar.f10307a;
            this.f10305b = aVar.f10308b;
            this.f10306c = aVar.f10309c;
            this.d = aVar.d;
            this.e = aVar.e;
            this.f = aVar.f;
            this.g = aVar.g;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static z0 c(Bundle bundle) {
        String str = (String) mf.e(bundle.getString(j, ""));
        Bundle bundle2 = bundle.getBundle(k);
        g gVar = bundle2 == null ? g.f : (g) g.l.a(bundle2);
        Bundle bundle3 = bundle.getBundle(l);
        a1 a1Var = bundle3 == null ? a1.I : (a1) a1.C0.a(bundle3);
        Bundle bundle4 = bundle.getBundle(m);
        e eVar = bundle4 == null ? e.m : (e) d.l.a(bundle4);
        Bundle bundle5 = bundle.getBundle(n);
        return new z0(str, eVar, null, gVar, a1Var, bundle5 == null ? j.d : (j) j.h.a(bundle5));
    }

    public static z0 d(Uri uri) {
        return new c().g(uri).a();
    }

    public static z0 e(String str) {
        return new c().h(str).a();
    }

    public c b() {
        return new c();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        return p54.c(this.f10271a, z0Var.f10271a) && this.f.equals(z0Var.f) && p54.c(this.f10272b, z0Var.f10272b) && p54.c(this.d, z0Var.d) && p54.c(this.e, z0Var.e) && p54.c(this.h, z0Var.h);
    }

    public int hashCode() {
        int iHashCode = this.f10271a.hashCode() * 31;
        h hVar = this.f10272b;
        return ((((((((iHashCode + (hVar != null ? hVar.hashCode() : 0)) * 31) + this.d.hashCode()) * 31) + this.f.hashCode()) * 31) + this.e.hashCode()) * 31) + this.h.hashCode();
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        if (!this.f10271a.equals("")) {
            bundle.putString(j, this.f10271a);
        }
        if (!this.d.equals(g.f)) {
            bundle.putBundle(k, this.d.toBundle());
        }
        if (!this.e.equals(a1.I)) {
            bundle.putBundle(l, this.e.toBundle());
        }
        if (!this.f.equals(d.f)) {
            bundle.putBundle(m, this.f.toBundle());
        }
        if (!this.h.equals(j.d)) {
            bundle.putBundle(n, this.h.toBundle());
        }
        return bundle;
    }

    private z0(String str, e eVar, @Nullable i iVar, g gVar, a1 a1Var, j jVar) {
        this.f10271a = str;
        this.f10272b = iVar;
        this.f10273c = iVar;
        this.d = gVar;
        this.e = a1Var;
        this.f = eVar;
        this.g = eVar;
        this.h = jVar;
    }
}
