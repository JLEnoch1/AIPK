package kotlinx.coroutines.debug.internal;

import defpackage.e31;
import defpackage.g50;
import defpackage.k34;
import defpackage.o40;
import defpackage.p83;
import defpackage.s14;
import defpackage.wp1;
import java.text.SimpleDateFormat;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Result;
import kotlin.coroutines.CoroutineContext;

/* JADX INFO: loaded from: classes5.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final b f23548a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final SimpleDateFormat f23549b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ConcurrentWeakMap<a<?>, Boolean> f23550c;
    private static final /* synthetic */ c d;
    private static final /* synthetic */ AtomicLongFieldUpdater e;
    private static final ReentrantReadWriteLock f;
    private static boolean g;
    private static boolean h;
    private static final e31<Boolean, k34> i;
    private static volatile int installations;
    private static final ConcurrentWeakMap<g50, DebugCoroutineInfoImpl> j;

    /* JADX INFO: Access modifiers changed from: private */
    static final class a<T> implements o40<T>, g50 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final o40<T> f23551a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final DebugCoroutineInfoImpl f23552b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final g50 f23553c;

        @Override // defpackage.g50
        public g50 getCallerFrame() {
            g50 g50Var = this.f23553c;
            if (g50Var != null) {
                return g50Var.getCallerFrame();
            }
            return null;
        }

        @Override // defpackage.o40
        public CoroutineContext getContext() {
            return this.f23551a.getContext();
        }

        @Override // defpackage.g50
        public StackTraceElement getStackTraceElement() {
            g50 g50Var = this.f23553c;
            if (g50Var != null) {
                return g50Var.getStackTraceElement();
            }
            return null;
        }

        @Override // defpackage.o40
        public void resumeWith(Object obj) {
            b.f23548a.f(this);
            this.f23551a.resumeWith(obj);
        }

        public String toString() {
            return this.f23551a.toString();
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [kotlinx.coroutines.debug.internal.c] */
    static {
        b bVar = new b();
        f23548a = bVar;
        f23549b = new SimpleDateFormat("yyyy/MM/dd HH:mm:ss");
        f23550c = new ConcurrentWeakMap<>(false, 1, null);
        final long j2 = 0;
        d = new Object(j2) { // from class: kotlinx.coroutines.debug.internal.c
            volatile long sequenceNumber;

            {
                this.sequenceNumber = j2;
            }
        };
        f = new ReentrantReadWriteLock();
        g = true;
        h = true;
        i = bVar.d();
        j = new ConcurrentWeakMap<>(true);
        e = AtomicLongFieldUpdater.newUpdater(c.class, "sequenceNumber");
    }

    private b() {
    }

    private final e31<Boolean, k34> d() {
        Object objM788constructorimpl;
        Object objNewInstance;
        try {
            Result.a aVar = Result.Companion;
            objNewInstance = Class.forName("kotlinx.coroutines.debug.internal.ByteBuddyDynamicAttach").getConstructors()[0].newInstance(new Object[0]);
        } catch (Throwable th) {
            Result.a aVar2 = Result.Companion;
            objM788constructorimpl = Result.m788constructorimpl(p83.a(th));
        }
        if (objNewInstance == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Function1<kotlin.Boolean, kotlin.Unit>");
        }
        objM788constructorimpl = Result.m788constructorimpl((e31) s14.d(objNewInstance, 1));
        if (Result.m794isFailureimpl(objM788constructorimpl)) {
            objM788constructorimpl = null;
        }
        return (e31) objM788constructorimpl;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean e(a<?> aVar) {
        wp1 wp1Var;
        CoroutineContext context = aVar.f23552b.getContext();
        if (context == null || (wp1Var = (wp1) context.get(wp1.e0)) == null || !wp1Var.isCompleted()) {
            return false;
        }
        f23550c.remove(aVar);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void f(a<?> aVar) {
        g50 g50VarG;
        f23550c.remove(aVar);
        g50 g50VarE = aVar.f23552b.e();
        if (g50VarE == null || (g50VarG = g(g50VarE)) == null) {
            return;
        }
        j.remove(g50VarG);
    }

    private final g50 g(g50 g50Var) {
        do {
            g50Var = g50Var.getCallerFrame();
            if (g50Var == null) {
                return null;
            }
        } while (g50Var.getStackTraceElement() == null);
        return g50Var;
    }
}
