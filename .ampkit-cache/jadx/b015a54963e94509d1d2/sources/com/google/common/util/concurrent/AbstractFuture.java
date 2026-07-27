package com.google.common.util.concurrent;

import anetwork.channel.util.RequestConstant;
import com.google.errorprone.annotations.CanIgnoreReturnValue;
import com.google.errorprone.annotations.ForOverride;
import com.google.j2objc.annotations.ReflectionSupport;
import com.umeng.analytics.pro.bt;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.gv1;
import defpackage.i0;
import defpackage.jn1;
import defpackage.kn1;
import defpackage.nz2;
import defpackage.w;
import defpackage.yw3;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;
import sun.misc.Unsafe;

/* JADX INFO: loaded from: classes4.dex */
@ReflectionSupport(ReflectionSupport.Level.FULL)
public abstract class AbstractFuture<V> extends jn1 implements gv1<V> {
    private static final boolean d;
    private static final Logger e;
    private static final b f;
    private static final Object g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @CheckForNull
    private volatile Object f11529a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @CheckForNull
    private volatile d f11530b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @CheckForNull
    private volatile k f11531c;

    private static final class Failure {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final Failure f11532b = new Failure(new Throwable("Failure occurred while trying to finish a future.") { // from class: com.google.common.util.concurrent.AbstractFuture.Failure.1
            @Override // java.lang.Throwable
            public synchronized Throwable fillInStackTrace() {
                return this;
            }
        });

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Throwable f11533a;

        Failure(Throwable th) {
            this.f11533a = (Throwable) nz2.p(th);
        }
    }

    private static abstract class b {
        private b() {
        }

        abstract boolean a(AbstractFuture<?> abstractFuture, @CheckForNull d dVar, d dVar2);

        abstract boolean b(AbstractFuture<?> abstractFuture, @CheckForNull Object obj, Object obj2);

        abstract boolean c(AbstractFuture<?> abstractFuture, @CheckForNull k kVar, @CheckForNull k kVar2);

        abstract void d(k kVar, @CheckForNull k kVar2);

        abstract void e(k kVar, Thread thread);
    }

    private static final class c {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @CheckForNull
        static final c f11534c;

        @CheckForNull
        static final c d;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final boolean f11535a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @CheckForNull
        final Throwable f11536b;

        static {
            if (AbstractFuture.d) {
                d = null;
                f11534c = null;
            } else {
                d = new c(false, null);
                f11534c = new c(true, null);
            }
        }

        c(boolean z, @CheckForNull Throwable th) {
            this.f11535a = z;
            this.f11536b = th;
        }
    }

    private static final class e extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<k, Thread> f11540a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<k, k> f11541b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<AbstractFuture, k> f11542c;
        final AtomicReferenceFieldUpdater<AbstractFuture, d> d;
        final AtomicReferenceFieldUpdater<AbstractFuture, Object> e;

        e(AtomicReferenceFieldUpdater<k, Thread> atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater<k, k> atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater<AbstractFuture, k> atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater<AbstractFuture, d> atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater<AbstractFuture, Object> atomicReferenceFieldUpdater5) {
            super();
            this.f11540a = atomicReferenceFieldUpdater;
            this.f11541b = atomicReferenceFieldUpdater2;
            this.f11542c = atomicReferenceFieldUpdater3;
            this.d = atomicReferenceFieldUpdater4;
            this.e = atomicReferenceFieldUpdater5;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean a(AbstractFuture<?> abstractFuture, @CheckForNull d dVar, d dVar2) {
            return i0.a(this.d, abstractFuture, dVar, dVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean b(AbstractFuture<?> abstractFuture, @CheckForNull Object obj, Object obj2) {
            return i0.a(this.e, abstractFuture, obj, obj2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean c(AbstractFuture<?> abstractFuture, @CheckForNull k kVar, @CheckForNull k kVar2) {
            return i0.a(this.f11542c, abstractFuture, kVar, kVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        void d(k kVar, @CheckForNull k kVar2) {
            this.f11541b.lazySet(kVar, kVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        void e(k kVar, Thread thread) {
            this.f11540a.lazySet(kVar, thread);
        }
    }

    private static final class f<V> implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AbstractFuture<V> f11543a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final gv1<? extends V> f11544b;

        f(AbstractFuture<V> abstractFuture, gv1<? extends V> gv1Var) {
            this.f11543a = abstractFuture;
            this.f11544b = gv1Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (((AbstractFuture) this.f11543a).f11529a != this) {
                return;
            }
            if (AbstractFuture.f.b(this.f11543a, this, AbstractFuture.v(this.f11544b))) {
                AbstractFuture.s(this.f11543a);
            }
        }
    }

    private static final class g extends b {
        private g() {
            super();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean a(AbstractFuture<?> abstractFuture, @CheckForNull d dVar, d dVar2) {
            synchronized (abstractFuture) {
                if (((AbstractFuture) abstractFuture).f11530b != dVar) {
                    return false;
                }
                ((AbstractFuture) abstractFuture).f11530b = dVar2;
                return true;
            }
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean b(AbstractFuture<?> abstractFuture, @CheckForNull Object obj, Object obj2) {
            synchronized (abstractFuture) {
                if (((AbstractFuture) abstractFuture).f11529a != obj) {
                    return false;
                }
                ((AbstractFuture) abstractFuture).f11529a = obj2;
                return true;
            }
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean c(AbstractFuture<?> abstractFuture, @CheckForNull k kVar, @CheckForNull k kVar2) {
            synchronized (abstractFuture) {
                if (((AbstractFuture) abstractFuture).f11531c != kVar) {
                    return false;
                }
                ((AbstractFuture) abstractFuture).f11531c = kVar2;
                return true;
            }
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        void d(k kVar, @CheckForNull k kVar2) {
            kVar.f11550b = kVar2;
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        void e(k kVar, Thread thread) {
            kVar.f11549a = thread;
        }
    }

    interface h<V> extends gv1<V> {
    }

    static abstract class i<V> extends AbstractFuture<V> implements h<V> {
        i() {
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, defpackage.gv1
        public final void addListener(Runnable runnable, Executor executor) {
            super.addListener(runnable, executor);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        @CanIgnoreReturnValue
        public final boolean cancel(boolean z) {
            return super.cancel(z);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        @CanIgnoreReturnValue
        public final V get() throws ExecutionException, InterruptedException {
            return (V) super.get();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final boolean isCancelled() {
            return super.isCancelled();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        public final boolean isDone() {
            return super.isDone();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture, java.util.concurrent.Future
        @CanIgnoreReturnValue
        public final V get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
            return (V) super.get(j, timeUnit);
        }
    }

    private static final class j extends b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final Unsafe f11545a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final long f11546b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final long f11547c;
        static final long d;
        static final long e;
        static final long f;

        class a implements PrivilegedExceptionAction<Unsafe> {
            a() {
            }

            @Override // java.security.PrivilegedExceptionAction
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Unsafe run() throws Exception {
                for (Field field : Unsafe.class.getDeclaredFields()) {
                    field.setAccessible(true);
                    Object obj = field.get(null);
                    if (Unsafe.class.isInstance(obj)) {
                        return (Unsafe) Unsafe.class.cast(obj);
                    }
                }
                throw new NoSuchFieldError("the Unsafe");
            }
        }

        static {
            Unsafe unsafe;
            try {
                try {
                    unsafe = Unsafe.getUnsafe();
                } catch (PrivilegedActionException e2) {
                    throw new RuntimeException("Could not initialize intrinsics", e2.getCause());
                }
            } catch (SecurityException unused) {
                unsafe = (Unsafe) AccessController.doPrivileged(new a());
            }
            try {
                f11547c = unsafe.objectFieldOffset(AbstractFuture.class.getDeclaredField(bt.aD));
                f11546b = unsafe.objectFieldOffset(AbstractFuture.class.getDeclaredField("b"));
                d = unsafe.objectFieldOffset(AbstractFuture.class.getDeclaredField(bt.at));
                e = unsafe.objectFieldOffset(k.class.getDeclaredField(bt.at));
                f = unsafe.objectFieldOffset(k.class.getDeclaredField("b"));
                f11545a = unsafe;
            } catch (Exception e3) {
                yw3.e(e3);
                throw new RuntimeException(e3);
            }
        }

        private j() {
            super();
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean a(AbstractFuture<?> abstractFuture, @CheckForNull d dVar, d dVar2) {
            return w.a(f11545a, abstractFuture, f11546b, dVar, dVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean b(AbstractFuture<?> abstractFuture, @CheckForNull Object obj, Object obj2) {
            return w.a(f11545a, abstractFuture, d, obj, obj2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        boolean c(AbstractFuture<?> abstractFuture, @CheckForNull k kVar, @CheckForNull k kVar2) {
            return w.a(f11545a, abstractFuture, f11547c, kVar, kVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        void d(k kVar, @CheckForNull k kVar2) {
            f11545a.putObject(kVar, f, kVar2);
        }

        @Override // com.google.common.util.concurrent.AbstractFuture.b
        void e(k kVar, Thread thread) {
            f11545a.putObject(kVar, e, thread);
        }
    }

    private static final class k {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        static final k f11548c = new k(false);

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @CheckForNull
        volatile Thread f11549a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @CheckForNull
        volatile k f11550b;

        k() {
            AbstractFuture.f.e(this, Thread.currentThread());
        }

        k(boolean z) {
        }

        void a(@CheckForNull k kVar) {
            AbstractFuture.f.d(this, kVar);
        }

        void b() {
            Thread thread = this.f11549a;
            if (thread != null) {
                this.f11549a = null;
                LockSupport.unpark(thread);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v5, types: [java.util.logging.Logger] */
    /* JADX WARN: Type inference failed for: r2v2, types: [com.google.common.util.concurrent.AbstractFuture$a] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r2v5 */
    static {
        boolean z;
        b gVar;
        try {
            z = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", RequestConstant.FALSE));
        } catch (SecurityException unused) {
            z = false;
        }
        d = z;
        e = Logger.getLogger(AbstractFuture.class.getName());
        ?? r2 = 0;
        r2 = 0;
        try {
            gVar = new j();
            th = null;
        } catch (Throwable th) {
            th = th;
            try {
                gVar = new e(AtomicReferenceFieldUpdater.newUpdater(k.class, Thread.class, bt.at), AtomicReferenceFieldUpdater.newUpdater(k.class, k.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, k.class, bt.aD), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, d.class, "b"), AtomicReferenceFieldUpdater.newUpdater(AbstractFuture.class, Object.class, bt.at));
            } catch (Throwable th2) {
                gVar = new g();
                r2 = th2;
            }
        }
        f = gVar;
        if (r2 != 0) {
            ?? r0 = e;
            Level level = Level.SEVERE;
            r0.log(level, "UnsafeAtomicHelper is broken!", th);
            r0.log(level, "SafeAtomicHelper is broken!", r2);
        }
        g = new Object();
    }

    protected AbstractFuture() {
    }

    private void A() {
        k kVar;
        do {
            kVar = this.f11531c;
        } while (!f.c(this, kVar, k.f11548c));
        while (kVar != null) {
            kVar.b();
            kVar = kVar.f11550b;
        }
    }

    private void B(k kVar) {
        kVar.f11549a = null;
        while (true) {
            k kVar2 = this.f11531c;
            if (kVar2 == k.f11548c) {
                return;
            }
            k kVar3 = null;
            while (kVar2 != null) {
                k kVar4 = kVar2.f11550b;
                if (kVar2.f11549a != null) {
                    kVar3 = kVar2;
                } else if (kVar3 != null) {
                    kVar3.f11550b = kVar4;
                    if (kVar3.f11549a == null) {
                        break;
                    }
                } else if (!f.c(this, kVar2, kVar4)) {
                    break;
                }
                kVar2 = kVar4;
            }
            return;
        }
    }

    private void l(StringBuilder sb) {
        try {
            Object objW = w(this);
            sb.append("SUCCESS, result=[");
            o(sb, objW);
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e2) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e2.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e3) {
            sb.append("FAILURE, cause=[");
            sb.append(e3.getCause());
            sb.append("]");
        }
    }

    private void m(StringBuilder sb) {
        String string;
        int length = sb.length();
        sb.append("PENDING");
        Object obj = this.f11529a;
        if (obj instanceof f) {
            sb.append(", setFuture=[");
            p(sb, ((f) obj).f11544b);
            sb.append("]");
        } else {
            try {
                string = com.google.common.base.j.a(z());
            } catch (RuntimeException | StackOverflowError e2) {
                String strValueOf = String.valueOf(e2.getClass());
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 38);
                sb2.append("Exception thrown from implementation: ");
                sb2.append(strValueOf);
                string = sb2.toString();
            }
            if (string != null) {
                sb.append(", info=[");
                sb.append(string);
                sb.append("]");
            }
        }
        if (isDone()) {
            sb.delete(length, sb.length());
            l(sb);
        }
    }

    private void o(StringBuilder sb, @CheckForNull Object obj) {
        if (obj == null) {
            sb.append("null");
        } else {
            if (obj == this) {
                sb.append("this future");
                return;
            }
            sb.append(obj.getClass().getName());
            sb.append("@");
            sb.append(Integer.toHexString(System.identityHashCode(obj)));
        }
    }

    private void p(StringBuilder sb, @CheckForNull Object obj) {
        try {
            if (obj == this) {
                sb.append("this future");
            } else {
                sb.append(obj);
            }
        } catch (RuntimeException | StackOverflowError e2) {
            sb.append("Exception thrown from implementation: ");
            sb.append(e2.getClass());
        }
    }

    private static CancellationException q(String str, @CheckForNull Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }

    @CheckForNull
    private d r(@CheckForNull d dVar) {
        d dVar2;
        do {
            dVar2 = this.f11530b;
        } while (!f.a(this, dVar2, d.d));
        d dVar3 = dVar;
        d dVar4 = dVar2;
        while (dVar4 != null) {
            d dVar5 = dVar4.f11539c;
            dVar4.f11539c = dVar3;
            dVar3 = dVar4;
            dVar4 = dVar5;
        }
        return dVar3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static void s(AbstractFuture<?> abstractFuture) {
        d dVar = null;
        while (true) {
            abstractFuture.A();
            abstractFuture.n();
            d dVarR = abstractFuture.r(dVar);
            while (dVarR != null) {
                dVar = dVarR.f11539c;
                Runnable runnable = dVarR.f11537a;
                Objects.requireNonNull(runnable);
                Runnable runnable2 = runnable;
                if (runnable2 instanceof f) {
                    f fVar = (f) runnable2;
                    abstractFuture = fVar.f11543a;
                    if (((AbstractFuture) abstractFuture).f11529a == fVar) {
                        if (f.b(abstractFuture, fVar, v(fVar.f11544b))) {
                            break;
                        }
                    } else {
                        continue;
                    }
                } else {
                    Executor executor = dVarR.f11538b;
                    Objects.requireNonNull(executor);
                    t(runnable2, executor);
                }
                dVarR = dVar;
            }
            return;
        }
    }

    private static void t(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e2) {
            Logger logger = e;
            Level level = Level.SEVERE;
            String strValueOf = String.valueOf(runnable);
            String strValueOf2 = String.valueOf(executor);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 57 + strValueOf2.length());
            sb.append("RuntimeException while executing runnable ");
            sb.append(strValueOf);
            sb.append(" with executor ");
            sb.append(strValueOf2);
            logger.log(level, sb.toString(), (Throwable) e2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private V u(Object obj) throws ExecutionException {
        if (obj instanceof c) {
            throw q("Task was cancelled.", ((c) obj).f11536b);
        }
        if (obj instanceof Failure) {
            throw new ExecutionException(((Failure) obj).f11533a);
        }
        return obj == g ? (V) m.b() : obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public static Object v(gv1<?> gv1Var) {
        Throwable thA;
        if (gv1Var instanceof h) {
            Object cVar = ((AbstractFuture) gv1Var).f11529a;
            if (cVar instanceof c) {
                c cVar2 = (c) cVar;
                if (cVar2.f11535a) {
                    cVar = cVar2.f11536b != null ? new c(false, cVar2.f11536b) : c.d;
                }
            }
            Objects.requireNonNull(cVar);
            return cVar;
        }
        if ((gv1Var instanceof jn1) && (thA = kn1.a((jn1) gv1Var)) != null) {
            return new Failure(thA);
        }
        boolean zIsCancelled = gv1Var.isCancelled();
        if ((!d) && zIsCancelled) {
            c cVar3 = c.d;
            Objects.requireNonNull(cVar3);
            return cVar3;
        }
        try {
            Object objW = w(gv1Var);
            if (!zIsCancelled) {
                return objW == null ? g : objW;
            }
            String strValueOf = String.valueOf(gv1Var);
            StringBuilder sb = new StringBuilder(strValueOf.length() + 84);
            sb.append("get() did not throw CancellationException, despite reporting isCancelled() == true: ");
            sb.append(strValueOf);
            return new c(false, new IllegalArgumentException(sb.toString()));
        } catch (CancellationException e2) {
            if (zIsCancelled) {
                return new c(false, e2);
            }
            String strValueOf2 = String.valueOf(gv1Var);
            StringBuilder sb2 = new StringBuilder(strValueOf2.length() + 77);
            sb2.append("get() threw CancellationException, despite reporting isCancelled() == false: ");
            sb2.append(strValueOf2);
            return new Failure(new IllegalArgumentException(sb2.toString(), e2));
        } catch (ExecutionException e3) {
            if (!zIsCancelled) {
                return new Failure(e3.getCause());
            }
            String strValueOf3 = String.valueOf(gv1Var);
            StringBuilder sb3 = new StringBuilder(strValueOf3.length() + 84);
            sb3.append("get() did not throw CancellationException, despite reporting isCancelled() == true: ");
            sb3.append(strValueOf3);
            return new c(false, new IllegalArgumentException(sb3.toString(), e3));
        } catch (Throwable th) {
            return new Failure(th);
        }
    }

    private static <V> V w(Future<V> future) throws ExecutionException {
        V v;
        boolean z = false;
        while (true) {
            try {
                v = future.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return v;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @CanIgnoreReturnValue
    protected boolean C(V v) {
        if (v == null) {
            v = (V) g;
        }
        if (!f.b(this, null, v)) {
            return false;
        }
        s(this);
        return true;
    }

    @CanIgnoreReturnValue
    protected boolean D(Throwable th) {
        if (!f.b(this, null, new Failure((Throwable) nz2.p(th)))) {
            return false;
        }
        s(this);
        return true;
    }

    @CanIgnoreReturnValue
    protected boolean E(gv1<? extends V> gv1Var) {
        Failure failure;
        nz2.p(gv1Var);
        Object obj = this.f11529a;
        if (obj == null) {
            if (gv1Var.isDone()) {
                if (!f.b(this, null, v(gv1Var))) {
                    return false;
                }
                s(this);
                return true;
            }
            f fVar = new f(this, gv1Var);
            if (f.b(this, null, fVar)) {
                try {
                    gv1Var.addListener(fVar, DirectExecutor.INSTANCE);
                } catch (Throwable th) {
                    try {
                        failure = new Failure(th);
                    } catch (Throwable unused) {
                        failure = Failure.f11532b;
                    }
                    f.b(this, fVar, failure);
                }
                return true;
            }
            obj = this.f11529a;
        }
        if (obj instanceof c) {
            gv1Var.cancel(((c) obj).f11535a);
        }
        return false;
    }

    protected final boolean F() {
        Object obj = this.f11529a;
        return (obj instanceof c) && ((c) obj).f11535a;
    }

    @Override // defpackage.jn1
    @CheckForNull
    protected final Throwable a() {
        if (!(this instanceof h)) {
            return null;
        }
        Object obj = this.f11529a;
        if (obj instanceof Failure) {
            return ((Failure) obj).f11533a;
        }
        return null;
    }

    @Override // defpackage.gv1
    public void addListener(Runnable runnable, Executor executor) {
        d dVar;
        nz2.q(runnable, "Runnable was null.");
        nz2.q(executor, "Executor was null.");
        if (!isDone() && (dVar = this.f11530b) != d.d) {
            d dVar2 = new d(runnable, executor);
            do {
                dVar2.f11539c = dVar;
                if (f.a(this, dVar, dVar2)) {
                    return;
                } else {
                    dVar = this.f11530b;
                }
            } while (dVar != d.d);
        }
        t(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    @CanIgnoreReturnValue
    public boolean cancel(boolean z) {
        c cVar;
        Object obj = this.f11529a;
        if (!(obj == null) && !(obj instanceof f)) {
            return false;
        }
        if (d) {
            cVar = new c(z, new CancellationException("Future.cancel() was called."));
        } else {
            cVar = z ? c.f11534c : c.d;
            Objects.requireNonNull(cVar);
        }
        boolean z2 = false;
        AbstractFuture<V> abstractFuture = this;
        while (true) {
            if (f.b(abstractFuture, obj, cVar)) {
                if (z) {
                    abstractFuture.x();
                }
                s(abstractFuture);
                if (!(obj instanceof f)) {
                    return true;
                }
                gv1<? extends V> gv1Var = ((f) obj).f11544b;
                if (!(gv1Var instanceof h)) {
                    gv1Var.cancel(z);
                    return true;
                }
                abstractFuture = (AbstractFuture) gv1Var;
                obj = abstractFuture.f11529a;
                if (!(obj == null) && !(obj instanceof f)) {
                    return true;
                }
                z2 = true;
            } else {
                obj = abstractFuture.f11529a;
                if (!(obj instanceof f)) {
                    return z2;
                }
            }
        }
    }

    @Override // java.util.concurrent.Future
    @CanIgnoreReturnValue
    public V get(long j2, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        long nanos = timeUnit.toNanos(j2);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.f11529a;
        if ((obj != null) && (!(obj instanceof f))) {
            return u(obj);
        }
        long jNanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            k kVar = this.f11531c;
            if (kVar != k.f11548c) {
                k kVar2 = new k();
                do {
                    kVar2.a(kVar);
                    if (f.c(this, kVar, kVar2)) {
                        do {
                            n.a(this, nanos);
                            if (Thread.interrupted()) {
                                B(kVar2);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.f11529a;
                            if ((obj2 != null) && (!(obj2 instanceof f))) {
                                return u(obj2);
                            }
                            nanos = jNanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        B(kVar2);
                    } else {
                        kVar = this.f11531c;
                    }
                } while (kVar != k.f11548c);
            }
            Object obj3 = this.f11529a;
            Objects.requireNonNull(obj3);
            return u(obj3);
        }
        while (nanos > 0) {
            Object obj4 = this.f11529a;
            if ((obj4 != null) && (!(obj4 instanceof f))) {
                return u(obj4);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = jNanoTime - System.nanoTime();
        }
        String string = toString();
        String string2 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = string2.toLowerCase(locale);
        String lowerCase2 = timeUnit.toString().toLowerCase(locale);
        StringBuilder sb = new StringBuilder(String.valueOf(lowerCase2).length() + 28);
        sb.append("Waited ");
        sb.append(j2);
        sb.append(" ");
        sb.append(lowerCase2);
        String string3 = sb.toString();
        if (nanos + 1000 < 0) {
            String strConcat = String.valueOf(string3).concat(" (plus ");
            long j3 = -nanos;
            long jConvert = timeUnit.convert(j3, TimeUnit.NANOSECONDS);
            long nanos2 = j3 - timeUnit.toNanos(jConvert);
            boolean z = jConvert == 0 || nanos2 > 1000;
            if (jConvert > 0) {
                String strValueOf = String.valueOf(strConcat);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 21 + String.valueOf(lowerCase).length());
                sb2.append(strValueOf);
                sb2.append(jConvert);
                sb2.append(" ");
                sb2.append(lowerCase);
                String string4 = sb2.toString();
                if (z) {
                    string4 = String.valueOf(string4).concat(Constants.ACCEPT_TIME_SEPARATOR_SP);
                }
                strConcat = String.valueOf(string4).concat(" ");
            }
            if (z) {
                String strValueOf2 = String.valueOf(strConcat);
                StringBuilder sb3 = new StringBuilder(strValueOf2.length() + 33);
                sb3.append(strValueOf2);
                sb3.append(nanos2);
                sb3.append(" nanoseconds ");
                strConcat = sb3.toString();
            }
            string3 = String.valueOf(strConcat).concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(String.valueOf(string3).concat(" but future completed as timeout expired"));
        }
        StringBuilder sb4 = new StringBuilder(String.valueOf(string3).length() + 5 + String.valueOf(string).length());
        sb4.append(string3);
        sb4.append(" for ");
        sb4.append(string);
        throw new TimeoutException(sb4.toString());
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f11529a instanceof c;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return (!(r0 instanceof f)) & (this.f11529a != null);
    }

    @ForOverride
    protected void n() {
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (getClass().getName().startsWith("com.google.common.util.concurrent.")) {
            sb.append(getClass().getSimpleName());
        } else {
            sb.append(getClass().getName());
        }
        sb.append('@');
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("[status=");
        if (isCancelled()) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            l(sb);
        } else {
            m(sb);
        }
        sb.append("]");
        return sb.toString();
    }

    protected void x() {
    }

    final void y(@CheckForNull Future<?> future) {
        if ((future != null) && isCancelled()) {
            future.cancel(F());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @CheckForNull
    protected String z() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        long delay = ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS);
        StringBuilder sb = new StringBuilder(41);
        sb.append("remaining delay=[");
        sb.append(delay);
        sb.append(" ms]");
        return sb.toString();
    }

    private static final class d {
        static final d d = new d();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @CheckForNull
        final Runnable f11537a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @CheckForNull
        final Executor f11538b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @CheckForNull
        d f11539c;

        d(Runnable runnable, Executor executor) {
            this.f11537a = runnable;
            this.f11538b = executor;
        }

        d() {
            this.f11537a = null;
            this.f11538b = null;
        }
    }

    @Override // java.util.concurrent.Future
    @CanIgnoreReturnValue
    public V get() throws ExecutionException, InterruptedException {
        Object obj;
        if (!Thread.interrupted()) {
            Object obj2 = this.f11529a;
            if ((obj2 != null) & (!(obj2 instanceof f))) {
                return u(obj2);
            }
            k kVar = this.f11531c;
            if (kVar != k.f11548c) {
                k kVar2 = new k();
                do {
                    kVar2.a(kVar);
                    if (f.c(this, kVar, kVar2)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.f11529a;
                            } else {
                                B(kVar2);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof f))));
                        return u(obj);
                    }
                    kVar = this.f11531c;
                } while (kVar != k.f11548c);
            }
            Object obj3 = this.f11529a;
            Objects.requireNonNull(obj3);
            return u(obj3);
        }
        throw new InterruptedException();
    }
}
