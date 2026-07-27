package defpackage;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes5.dex */
public final class wy1<E> {
    private volatile /* synthetic */ Object _next = null;
    private volatile /* synthetic */ long _state = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f27585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f27586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f27587c;
    private /* synthetic */ AtomicReferenceArray d;
    public static final a e = new a(null);
    public static final sr3 h = new sr3("REMOVE_FROZEN");
    private static final /* synthetic */ AtomicReferenceFieldUpdater f = AtomicReferenceFieldUpdater.newUpdater(wy1.class, Object.class, "_next");
    private static final /* synthetic */ AtomicLongFieldUpdater g = AtomicLongFieldUpdater.newUpdater(wy1.class, "_state");

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        public final int a(long j) {
            return (j & 2305843009213693952L) != 0 ? 2 : 1;
        }

        public final long b(long j, int i) {
            return d(j, 1073741823L) | (((long) i) << 0);
        }

        public final long c(long j, int i) {
            return d(j, 1152921503533105152L) | (((long) i) << 30);
        }

        public final long d(long j, long j2) {
            return j & (~j2);
        }
    }

    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f27588a;

        public b(int i) {
            this.f27588a = i;
        }
    }

    public wy1(int i, boolean z) {
        this.f27585a = i;
        this.f27586b = z;
        int i2 = i - 1;
        this.f27587c = i2;
        this.d = new AtomicReferenceArray(i);
        if (!(i2 <= 1073741823)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!((i & i2) == 0)) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final wy1<E> b(long j) {
        wy1<E> wy1Var = new wy1<>(this.f27585a * 2, this.f27586b);
        int i = (int) ((1073741823 & j) >> 0);
        int i2 = (int) ((1152921503533105152L & j) >> 30);
        while (true) {
            int i3 = this.f27587c;
            if ((i & i3) == (i2 & i3)) {
                wy1Var._state = e.d(j, 1152921504606846976L);
                return wy1Var;
            }
            Object bVar = this.d.get(i3 & i);
            if (bVar == null) {
                bVar = new b(i);
            }
            wy1Var.d.set(wy1Var.f27587c & i, bVar);
            i++;
        }
    }

    private final wy1<E> c(long j) {
        while (true) {
            wy1<E> wy1Var = (wy1) this._next;
            if (wy1Var != null) {
                return wy1Var;
            }
            i0.a(f, this, null, b(j));
        }
    }

    private final wy1<E> e(int i, E e2) {
        Object obj = this.d.get(this.f27587c & i);
        if (!(obj instanceof b) || ((b) obj).f27588a != i) {
            return null;
        }
        this.d.set(i & this.f27587c, e2);
        return this;
    }

    private final long h() {
        long j;
        long j2;
        do {
            j = this._state;
            if ((j & 1152921504606846976L) != 0) {
                return j;
            }
            j2 = j | 1152921504606846976L;
        } while (!g.compareAndSet(this, j, j2));
        return j2;
    }

    private final wy1<E> k(int i, int i2) {
        long j;
        int i3;
        do {
            j = this._state;
            i3 = (int) ((1073741823 & j) >> 0);
            if ((1152921504606846976L & j) != 0) {
                return i();
            }
        } while (!g.compareAndSet(this, j, e.b(j, i2)));
        this.d.set(i3 & this.f27587c, null);
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004c, code lost:
    
        return 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(E e2) {
        while (true) {
            long j = this._state;
            if ((3458764513820540928L & j) != 0) {
                return e.a(j);
            }
            int i = (int) ((1073741823 & j) >> 0);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            int i3 = this.f27587c;
            if (((i2 + 2) & i3) == (i & i3)) {
                return 1;
            }
            if (!this.f27586b && this.d.get(i2 & i3) != null) {
                int i4 = this.f27585a;
                if (i4 < 1024 || ((i2 - i) & 1073741823) > (i4 >> 1)) {
                    break;
                }
            } else if (g.compareAndSet(this, j, e.c(j, (i2 + 1) & 1073741823))) {
                this.d.set(i2 & i3, e2);
                wy1<E> wy1VarE = this;
                while ((wy1VarE._state & 1152921504606846976L) != 0 && (wy1VarE = wy1VarE.i().e(i2, e2)) != null) {
                }
                return 0;
            }
        }
    }

    public final boolean d() {
        long j;
        do {
            j = this._state;
            if ((j & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j) != 0) {
                return false;
            }
        } while (!g.compareAndSet(this, j, j | 2305843009213693952L));
        return true;
    }

    public final int f() {
        long j = this._state;
        return 1073741823 & (((int) ((j & 1152921503533105152L) >> 30)) - ((int) ((1073741823 & j) >> 0)));
    }

    public final boolean g() {
        long j = this._state;
        return ((int) ((1073741823 & j) >> 0)) == ((int) ((j & 1152921503533105152L) >> 30));
    }

    public final wy1<E> i() {
        return c(h());
    }

    public final Object j() {
        while (true) {
            long j = this._state;
            if ((1152921504606846976L & j) != 0) {
                return h;
            }
            int i = (int) ((1073741823 & j) >> 0);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            int i3 = this.f27587c;
            if ((i2 & i3) == (i & i3)) {
                return null;
            }
            Object obj = this.d.get(i3 & i);
            if (obj == null) {
                if (this.f27586b) {
                    return null;
                }
            } else {
                if (obj instanceof b) {
                    return null;
                }
                int i4 = (i + 1) & 1073741823;
                if (g.compareAndSet(this, j, e.b(j, i4))) {
                    this.d.set(this.f27587c & i, null);
                    return obj;
                }
                if (this.f27586b) {
                    wy1<E> wy1VarK = this;
                    do {
                        wy1VarK = wy1VarK.k(i, i4);
                    } while (wy1VarK != null);
                    return obj;
                }
            }
        }
    }
}
