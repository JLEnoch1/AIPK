package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes5.dex */
public final class be3 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f2085c;
    private static final AtomicReference<xd3>[] d;
    public static final be3 e = new be3();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int f2083a = 65536;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final xd3 f2084b = new xd3(new byte[0], 0, 0, false, false);

    static {
        int iHighestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f2085c = iHighestOneBit;
        AtomicReference<xd3>[] atomicReferenceArr = new AtomicReference[iHighestOneBit];
        for (int i = 0; i < iHighestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference<>();
        }
        d = atomicReferenceArr;
    }

    private be3() {
    }

    private final AtomicReference<xd3> a() {
        Thread threadCurrentThread = Thread.currentThread();
        pn1.e(threadCurrentThread, "Thread.currentThread()");
        return d[(int) (threadCurrentThread.getId() & (((long) f2085c) - 1))];
    }

    public static final void b(xd3 xd3Var) {
        AtomicReference<xd3> atomicReferenceA;
        xd3 xd3Var2;
        pn1.f(xd3Var, "segment");
        if (!(xd3Var.f == null && xd3Var.g == null)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (xd3Var.d || (xd3Var2 = (atomicReferenceA = e.a()).get()) == f2084b) {
            return;
        }
        int i = xd3Var2 != null ? xd3Var2.f27734c : 0;
        if (i >= f2083a) {
            return;
        }
        xd3Var.f = xd3Var2;
        xd3Var.f27733b = 0;
        xd3Var.f27734c = i + 8192;
        if (j03.a(atomicReferenceA, xd3Var2, xd3Var)) {
            return;
        }
        xd3Var.f = null;
    }

    public static final xd3 c() {
        AtomicReference<xd3> atomicReferenceA = e.a();
        xd3 xd3Var = f2084b;
        xd3 andSet = atomicReferenceA.getAndSet(xd3Var);
        if (andSet == xd3Var) {
            return new xd3();
        }
        if (andSet == null) {
            atomicReferenceA.set(null);
            return new xd3();
        }
        atomicReferenceA.set(andSet.f);
        andSet.f = null;
        andSet.f27734c = 0;
        return andSet;
    }
}
