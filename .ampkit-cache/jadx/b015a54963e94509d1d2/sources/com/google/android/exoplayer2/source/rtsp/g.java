package com.google.android.exoplayer2.source.rtsp;

import androidx.annotation.GuardedBy;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.rtsp.g;
import defpackage.y93;
import java.util.Comparator;
import java.util.TreeSet;

/* JADX INFO: loaded from: classes3.dex */
final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @GuardedBy("this")
    private final TreeSet<a> f9900a = new TreeSet<>(new Comparator() { // from class: com.google.android.exoplayer2.source.rtsp.f
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return g.d((g.a) obj, (g.a) obj2);
        }
    });

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @GuardedBy("this")
    private int f9901b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @GuardedBy("this")
    private int f9902c;

    @GuardedBy("this")
    private boolean d;

    /* JADX INFO: Access modifiers changed from: private */
    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final y93 f9903a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f9904b;

        public a(y93 y93Var, long j) {
            this.f9903a = y93Var;
            this.f9904b = j;
        }
    }

    public g() {
        g();
    }

    private synchronized void b(a aVar) {
        this.f9901b = aVar.f9903a.g;
        this.f9900a.add(aVar);
    }

    private static int c(int i, int i2) {
        int iMin;
        int i3 = i - i2;
        return (Math.abs(i3) <= 1000 || (iMin = (Math.min(i, i2) - Math.max(i, i2)) + 65535) >= 1000) ? i3 : i < i2 ? iMin : -iMin;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int d(a aVar, a aVar2) {
        return c(aVar.f9903a.g, aVar2.f9903a.g);
    }

    public synchronized boolean e(y93 y93Var, long j) {
        if (this.f9900a.size() >= 5000) {
            throw new IllegalStateException("Queue size limit of 5000 reached.");
        }
        int i = y93Var.g;
        if (!this.d) {
            g();
            this.f9902c = y93.c(i);
            this.d = true;
            b(new a(y93Var, j));
            return true;
        }
        if (Math.abs(c(i, y93.b(this.f9901b))) < 1000) {
            if (c(i, this.f9902c) <= 0) {
                return false;
            }
            b(new a(y93Var, j));
            return true;
        }
        this.f9902c = y93.c(i);
        this.f9900a.clear();
        b(new a(y93Var, j));
        return true;
    }

    @Nullable
    public synchronized y93 f(long j) {
        if (this.f9900a.isEmpty()) {
            return null;
        }
        a aVarFirst = this.f9900a.first();
        int i = aVarFirst.f9903a.g;
        if (i != y93.b(this.f9902c) && j < aVarFirst.f9904b) {
            return null;
        }
        this.f9900a.pollFirst();
        this.f9902c = i;
        return aVarFirst.f9903a;
    }

    public synchronized void g() {
        this.f9900a.clear();
        this.d = false;
        this.f9902c = -1;
        this.f9901b = -1;
    }
}
