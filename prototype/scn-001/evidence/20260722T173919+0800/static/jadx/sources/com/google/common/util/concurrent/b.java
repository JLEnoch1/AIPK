package com.google.common.util.concurrent;

import com.google.common.util.concurrent.AbstractFuture;
import com.google.j2objc.annotations.ReflectionSupport;
import com.umeng.analytics.pro.bt;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes4.dex */
@ReflectionSupport(ReflectionSupport.Level.FULL)
abstract class b<OutputT> extends AbstractFuture.i<OutputT> {
    private static final AbstractC0470b j;
    private static final Logger k = Logger.getLogger(b.class.getName());

    @CheckForNull
    private volatile Set<Throwable> h;
    private volatile int i;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.b$b, reason: collision with other inner class name */
    private static abstract class AbstractC0470b {
        private AbstractC0470b() {
        }
    }

    private static final class c extends AbstractC0470b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final AtomicReferenceFieldUpdater<b<?>, Set<Throwable>> f11568a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final AtomicIntegerFieldUpdater<b<?>> f11569b;

        c(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicIntegerFieldUpdater atomicIntegerFieldUpdater) {
            super();
            this.f11568a = atomicReferenceFieldUpdater;
            this.f11569b = atomicIntegerFieldUpdater;
        }
    }

    private static final class d extends AbstractC0470b {
        private d() {
            super();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static {
        AbstractC0470b dVar;
        Throwable th = null;
        Object[] objArr = 0;
        try {
            dVar = new c(AtomicReferenceFieldUpdater.newUpdater(b.class, Set.class, "h"), AtomicIntegerFieldUpdater.newUpdater(b.class, bt.aA));
        } catch (Throwable th2) {
            dVar = new d();
            th = th2;
        }
        j = dVar;
        if (th != null) {
            k.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
    }
}
