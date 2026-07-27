package defpackage;

import defpackage.gg3;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.x;
import java.util.Comparator;
import java.util.Date;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public class mn3 implements zf1, gg3.b {
    private static final long h = TimeUnit.SECONDS.toNanos(1);
    private static final ug3 i = new ug3(new Date(0), 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f24278a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final gg3 f24280c;
    private volatile String d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f24279b = new Object();
    private final SortedSet<ig1> e = new TreeSet(new Comparator() { // from class: ln3
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return mn3.j((ig1) obj, (ig1) obj2);
        }
    });
    private final ConcurrentSkipListSet<a> f = new ConcurrentSkipListSet<>();
    private long g = 16666666;

    private static class a implements Comparable<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f24281a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f24282b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final long f24283c;
        private final long d;
        private final boolean e;
        private final boolean f;
        private final long g;

        a(long j) {
            this(j, j, 0L, 0L, false, false, 0L);
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            return Long.compare(this.f24282b, aVar.f24282b);
        }

        a(long j, long j2, long j3, long j4, boolean z, boolean z2, long j5) {
            this.f24281a = j;
            this.f24282b = j2;
            this.f24283c = j3;
            this.d = j4;
            this.e = z;
            this.f = z2;
            this.g = j5;
        }
    }

    public mn3(SentryAndroidOptions sentryAndroidOptions, gg3 gg3Var) {
        this.f24280c = gg3Var;
        this.f24278a = sentryAndroidOptions.isEnablePerformanceV2() && sentryAndroidOptions.isEnableFramesTracking();
    }

    private static int g(bg3 bg3Var, long j, long j2, long j3) {
        long jMax = Math.max(0L, j2 - j3);
        if (!gg3.h(jMax, j)) {
            return 0;
        }
        bg3Var.a(jMax, Math.max(0L, jMax - j), true, gg3.g(jMax));
        return 1;
    }

    private void h(ig1 ig1Var) {
        synchronized (this.f24279b) {
            if (this.e.remove(ig1Var)) {
                gf3 gf3VarO = ig1Var.o();
                if (gf3VarO == null) {
                    return;
                }
                long jK = k(ig1Var.p());
                long jK2 = k(gf3VarO);
                long j = jK2 - jK;
                long j2 = 0;
                if (j <= 0) {
                    return;
                }
                bg3 bg3Var = new bg3();
                long j3 = this.g;
                if (!this.f.isEmpty()) {
                    for (a aVar : this.f.tailSet(new a(jK))) {
                        if (aVar.f24281a > jK2) {
                            break;
                        }
                        if (aVar.f24281a >= jK && aVar.f24282b <= jK2) {
                            bg3Var.a(aVar.f24283c, aVar.d, aVar.e, aVar.f);
                        } else if ((jK > aVar.f24281a && jK < aVar.f24282b) || (jK2 > aVar.f24281a && jK2 < aVar.f24282b)) {
                            long jMin = Math.min(aVar.d - Math.max(j2, Math.max(j2, jK - aVar.f24281a) - aVar.g), j);
                            long jMin2 = Math.min(jK2, aVar.f24282b) - Math.max(jK, aVar.f24281a);
                            bg3Var.a(jMin2, jMin, gg3.h(jMin2, aVar.g), gg3.g(jMin2));
                        }
                        j3 = aVar.g;
                        j2 = 0;
                    }
                }
                long j4 = j3;
                int iF = bg3Var.f();
                long jF = this.f24280c.f();
                if (jF != -1) {
                    iF = iF + g(bg3Var, j4, jK2, jF) + i(bg3Var, j4, j);
                }
                double dE = (bg3Var.e() + bg3Var.c()) / 1.0E9d;
                ig1Var.i("frames.total", Integer.valueOf(iF));
                ig1Var.i("frames.slow", Integer.valueOf(bg3Var.d()));
                ig1Var.i("frames.frozen", Integer.valueOf(bg3Var.b()));
                ig1Var.i("frames.delay", Double.valueOf(dE));
                if (ig1Var instanceof lg1) {
                    ig1Var.e("frames_total", Integer.valueOf(iF));
                    ig1Var.e("frames_slow", Integer.valueOf(bg3Var.d()));
                    ig1Var.e("frames_frozen", Integer.valueOf(bg3Var.b()));
                    ig1Var.e("frames_delay", Double.valueOf(dE));
                }
            }
        }
    }

    private static int i(bg3 bg3Var, long j, long j2) {
        long jG = j2 - bg3Var.g();
        if (jG > 0) {
            return (int) Math.ceil(jG / j);
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int j(ig1 ig1Var, ig1 ig1Var2) {
        int iCompareTo = ig1Var.p().compareTo(ig1Var2.p());
        return iCompareTo != 0 ? iCompareTo : ig1Var.n().h().toString().compareTo(ig1Var2.n().h().toString());
    }

    private static long k(gf3 gf3Var) {
        if (gf3Var instanceof ug3) {
            return gf3Var.c(i);
        }
        return System.nanoTime() - (b90.h(System.currentTimeMillis()) - gf3Var.g());
    }

    @Override // defpackage.zf1
    public void a(ig1 ig1Var) {
        if (!this.f24278a || (ig1Var instanceof gf2) || (ig1Var instanceof x)) {
            return;
        }
        synchronized (this.f24279b) {
            this.e.add(ig1Var);
            if (this.d == null) {
                this.d = this.f24280c.m(this);
            }
        }
    }

    @Override // defpackage.zf1
    public void b(ig1 ig1Var) {
        if (!this.f24278a || (ig1Var instanceof gf2) || (ig1Var instanceof x)) {
            return;
        }
        synchronized (this.f24279b) {
            if (this.e.contains(ig1Var)) {
                h(ig1Var);
                synchronized (this.f24279b) {
                    if (this.e.isEmpty()) {
                        clear();
                    } else {
                        this.f.headSet(new a(k(this.e.first().p()))).clear();
                    }
                }
            }
        }
    }

    @Override // defpackage.zf1
    public void clear() {
        synchronized (this.f24279b) {
            if (this.d != null) {
                this.f24280c.n(this.d);
                this.d = null;
            }
            this.f.clear();
            this.e.clear();
        }
    }

    @Override // gg3.b
    public void e(long j, long j2, long j3, long j4, boolean z, boolean z2, float f) {
        if (this.f.size() > 3600) {
            return;
        }
        long j5 = (long) (h / ((double) f));
        this.g = j5;
        if (z || z2) {
            this.f.add(new a(j, j2, j3, j4, z, z2, j5));
        }
    }
}
