package com.google.android.exoplayer2;

import android.os.Bundle;
import com.google.android.exoplayer2.b2;
import com.google.android.exoplayer2.g;
import defpackage.p54;

/* JADX INFO: loaded from: classes3.dex */
public abstract class b2 implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    static final String f9342a = p54.t0(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final g.a<b2> f9343b = new g.a() { // from class: d43
        @Override // com.google.android.exoplayer2.g.a
        public final g a(Bundle bundle) {
            return b2.b(bundle);
        }
    };

    b2() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static b2 b(Bundle bundle) {
        int i = bundle.getInt(f9342a, -1);
        if (i == 0) {
            return (b2) x0.g.a(bundle);
        }
        if (i == 1) {
            return (b2) u1.e.a(bundle);
        }
        if (i == 2) {
            return (b2) d2.g.a(bundle);
        }
        if (i == 3) {
            return (b2) g2.g.a(bundle);
        }
        throw new IllegalArgumentException("Unknown RatingType: " + i);
    }
}
