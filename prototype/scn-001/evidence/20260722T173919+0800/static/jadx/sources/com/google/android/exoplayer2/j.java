package com.google.android.exoplayer2;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.j;
import defpackage.p54;

/* JADX INFO: loaded from: classes3.dex */
public final class j implements g {
    public static final j d = new j(0, 0, 0);
    private static final String e = p54.t0(0);
    private static final String f = p54.t0(1);
    private static final String g = p54.t0(2);
    public static final g.a<j> h = new g.a() { // from class: yh0
        @Override // com.google.android.exoplayer2.g.a
        public final g a(Bundle bundle) {
            return j.b(bundle);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f9476a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f9477b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f9478c;

    public j(int i, int i2, int i3) {
        this.f9476a = i;
        this.f9477b = i2;
        this.f9478c = i3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ j b(Bundle bundle) {
        return new j(bundle.getInt(e, 0), bundle.getInt(f, 0), bundle.getInt(g, 0));
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f9476a == jVar.f9476a && this.f9477b == jVar.f9477b && this.f9478c == jVar.f9478c;
    }

    public int hashCode() {
        return ((((527 + this.f9476a) * 31) + this.f9477b) * 31) + this.f9478c;
    }

    @Override // com.google.android.exoplayer2.g
    public Bundle toBundle() {
        Bundle bundle = new Bundle();
        bundle.putInt(e, this.f9476a);
        bundle.putInt(f, this.f9477b);
        bundle.putInt(g, this.f9478c);
        return bundle;
    }
}
