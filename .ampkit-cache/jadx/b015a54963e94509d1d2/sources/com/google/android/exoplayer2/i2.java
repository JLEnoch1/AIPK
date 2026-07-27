package com.google.android.exoplayer2;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.i2;
import com.google.common.collect.ImmutableList;
import com.google.common.primitives.Booleans;
import defpackage.mf;
import defpackage.p54;
import defpackage.pq;
import defpackage.xy3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class i2 implements g {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final i2 f9470b = new i2(ImmutableList.of());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f9471c = p54.t0(0);
    public static final g.a<i2> d = new g.a() { // from class: mz3
        @Override // com.google.android.exoplayer2.g.a
        public final g a(Bundle bundle) {
            return i2.d(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final ImmutableList<a> f9472a;

    public static final class a implements g {
        private static final String f = p54.t0(0);
        private static final String g = p54.t0(1);
        private static final String h = p54.t0(3);
        private static final String i = p54.t0(4);
        public static final g.a<a> j = new g.a() { // from class: nz3
            @Override // com.google.android.exoplayer2.g.a
            public final g a(Bundle bundle) {
                return i2.a.e(bundle);
            }
        };

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f9473a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final xy3 f9474b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final boolean f9475c;
        private final int[] d;
        private final boolean[] e;

        public a(xy3 xy3Var, boolean z, int[] iArr, boolean[] zArr) {
            int i2 = xy3Var.f27904a;
            this.f9473a = i2;
            boolean z2 = false;
            mf.a(i2 == iArr.length && i2 == zArr.length);
            this.f9474b = xy3Var;
            if (z && i2 > 1) {
                z2 = true;
            }
            this.f9475c = z2;
            this.d = (int[]) iArr.clone();
            this.e = (boolean[]) zArr.clone();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ a e(Bundle bundle) {
            xy3 xy3Var = (xy3) xy3.h.a((Bundle) mf.e(bundle.getBundle(f)));
            return new a(xy3Var, bundle.getBoolean(i, false), (int[]) com.google.common.base.d.a(bundle.getIntArray(g), new int[xy3Var.f27904a]), (boolean[]) com.google.common.base.d.a(bundle.getBooleanArray(h), new boolean[xy3Var.f27904a]));
        }

        public v0 b(int i2) {
            return this.f9474b.c(i2);
        }

        public boolean c() {
            return Booleans.d(this.e, true);
        }

        public boolean d(int i2) {
            return this.e[i2];
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f9475c == aVar.f9475c && this.f9474b.equals(aVar.f9474b) && Arrays.equals(this.d, aVar.d) && Arrays.equals(this.e, aVar.e);
        }

        public int getType() {
            return this.f9474b.f27906c;
        }

        public int hashCode() {
            return (((((this.f9474b.hashCode() * 31) + (this.f9475c ? 1 : 0)) * 31) + Arrays.hashCode(this.d)) * 31) + Arrays.hashCode(this.e);
        }

        @Override // com.google.android.exoplayer2.g
        public Bundle toBundle() {
            Bundle bundle = new Bundle();
            bundle.putBundle(f, this.f9474b.toBundle());
            bundle.putIntArray(g, this.d);
            bundle.putBooleanArray(h, this.e);
            bundle.putBoolean(i, this.f9475c);
            return bundle;
        }
    }

    public i2(List<a> list) {
        this.f9472a = ImmutableList.copyOf((Collection) list);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ i2 d(Bundle bundle) {
        ArrayList parcelableArrayList = bundle.getParcelableArrayList(f9471c);
        return new i2(parcelableArrayList == null ? ImmutableList.of() : pq.b(a.j, parcelableArrayList));
    }

    public ImmutableList<a> b() {
        return this.f9472a;
    }

    public boolean c(int i) {
        for (int i2 = 0; i2 < this.f9472a.size(); i2++) {
            a aVar = this.f9472a.get(i2);
            if (aVar.c() && aVar.getType() == i) {
                return true;
            }
        }
        return false;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || i2.class != obj.getClass()) {
            return false;
        }
        return this.f9472a.equals(((i2) obj).f9472a);
    }

    public int hashCode() {
        return this.f9472a.hashCode();
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList(f9471c, pq.d(this.f9472a));
        return bundle;
    }
}
