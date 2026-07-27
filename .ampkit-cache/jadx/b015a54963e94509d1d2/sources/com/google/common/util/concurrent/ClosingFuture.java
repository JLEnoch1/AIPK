package com.google.common.util.concurrent;

import com.baidu.location.LocationConst;
import com.google.errorprone.annotations.DoNotMock;
import com.google.j2objc.annotations.RetainedWith;
import defpackage.gv1;
import defpackage.j03;
import defpackage.nz2;
import java.io.Closeable;
import java.io.IOException;
import java.util.IdentityHashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;

/* JADX INFO: loaded from: classes4.dex */
@DoNotMock("Use ClosingFuture.from(Futures.immediate*Future)")
public final class ClosingFuture<V> {
    private static final Logger d = Logger.getLogger(ClosingFuture.class.getName());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AtomicReference<State> f11551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final CloseableList f11552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.common.util.concurrent.e<V> f11553c;

    enum State {
        OPEN,
        SUBSUMED,
        WILL_CLOSE,
        CLOSING,
        CLOSED,
        WILL_CREATE_VALUE_AND_CLOSER
    }

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Closeable f11554a;

        a(Closeable closeable) {
            this.f11554a = closeable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f11554a.close();
            } catch (IOException | RuntimeException e) {
                ClosingFuture.d.log(Level.WARNING, "thrown by close()", e);
            }
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f11555a;

        static {
            int[] iArr = new int[State.values().length];
            f11555a = iArr;
            try {
                iArr[State.SUBSUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f11555a[State.WILL_CREATE_VALUE_AND_CLOSER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f11555a[State.WILL_CLOSE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f11555a[State.CLOSING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f11555a[State.CLOSED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f11555a[State.OPEN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ClosingFuture closingFuture = ClosingFuture.this;
            State state = State.WILL_CLOSE;
            State state2 = State.CLOSING;
            closingFuture.h(state, state2);
            ClosingFuture.this.i();
            ClosingFuture.this.h(state2, State.CLOSED);
        }
    }

    public interface d<T, U> {
        ClosingFuture<U> a(f fVar, T t) throws Exception;
    }

    public interface e<T, U> {
        U a(f fVar, T t) throws Exception;
    }

    public static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @RetainedWith
        private final CloseableList f11557a;

        f(CloseableList closeableList) {
            this.f11557a = closeableList;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g(CloseableList closeableList) {
        h(State.OPEN, State.SUBSUMED);
        closeableList.add(this.f11552b, l.a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(State state, State state2) {
        nz2.A(k(state, state2), "Expected state to be %s, but it was %s", state, state2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        d.log(Level.FINER, "closing {0}", this);
        this.f11552b.close();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void j(@CheckForNull Closeable closeable, Executor executor) {
        if (closeable == null) {
            return;
        }
        try {
            executor.execute(new a(closeable));
        } catch (RejectedExecutionException e2) {
            Logger logger = d;
            Level level = Level.WARNING;
            if (logger.isLoggable(level)) {
                logger.log(level, String.format("while submitting close to %s; will close inline", executor), (Throwable) e2);
            }
            j(closeable, l.a());
        }
    }

    private boolean k(State state, State state2) {
        return j03.a(this.f11551a, state, state2);
    }

    protected void finalize() {
        if (this.f11551a.get().equals(State.OPEN)) {
            d.log(Level.SEVERE, "Uh oh! An open ClosingFuture has leaked and will close: {0}", this);
            l();
        }
    }

    public com.google.common.util.concurrent.e<V> l() {
        if (!k(State.OPEN, State.WILL_CLOSE)) {
            switch (b.f11555a[this.f11551a.get().ordinal()]) {
                case 1:
                    throw new IllegalStateException("Cannot call finishToFuture() after deriving another step");
                case 2:
                    throw new IllegalStateException("Cannot call finishToFuture() after calling finishToValueAndCloser()");
                case 3:
                case 4:
                case 5:
                    throw new IllegalStateException("Cannot call finishToFuture() twice");
                case 6:
                    throw new AssertionError();
            }
        }
        d.log(Level.FINER, "will close {0}", this);
        this.f11553c.addListener(new c(), l.a());
        return this.f11553c;
    }

    public String toString() {
        return com.google.common.base.d.b(this).d(LocationConst.HDYawConst.KEY_HD_YAW_STATE, this.f11551a.get()).j(this.f11553c).toString();
    }

    private static final class CloseableList extends IdentityHashMap<Closeable, Executor> implements Closeable {
        private volatile boolean closed;
        private final f closer;

        @CheckForNull
        private volatile CountDownLatch whenClosed;

        private CloseableList() {
            this.closer = new f(this);
        }

        void add(@CheckForNull Closeable closeable, Executor executor) {
            nz2.p(executor);
            if (closeable == null) {
                return;
            }
            synchronized (this) {
                if (this.closed) {
                    ClosingFuture.j(closeable, executor);
                } else {
                    put(closeable, executor);
                }
            }
        }

        <V, U> com.google.common.util.concurrent.e<U> applyAsyncClosingFunction(d<V, U> dVar, V v) throws Exception {
            CloseableList closeableList = new CloseableList();
            try {
                ClosingFuture<U> closingFutureA = dVar.a(closeableList.closer, v);
                closingFutureA.g(closeableList);
                return ((ClosingFuture) closingFutureA).f11553c;
            } finally {
                add(closeableList, l.a());
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        <V, U> gv1<U> applyClosingFunction(e<? super V, U> eVar, V v) throws Exception {
            CloseableList closeableList = new CloseableList();
            try {
                return com.google.common.util.concurrent.f.c(eVar.a(closeableList.closer, v));
            } finally {
                add(closeableList, l.a());
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.closed) {
                return;
            }
            synchronized (this) {
                if (this.closed) {
                    return;
                }
                this.closed = true;
                for (Map.Entry<Closeable, Executor> entry : entrySet()) {
                    ClosingFuture.j(entry.getKey(), entry.getValue());
                }
                clear();
                if (this.whenClosed != null) {
                    this.whenClosed.countDown();
                }
            }
        }

        CountDownLatch whenClosedCountDown() {
            if (this.closed) {
                return new CountDownLatch(0);
            }
            synchronized (this) {
                if (this.closed) {
                    return new CountDownLatch(0);
                }
                nz2.v(this.whenClosed == null);
                CountDownLatch countDownLatch = new CountDownLatch(1);
                this.whenClosed = countDownLatch;
                return countDownLatch;
            }
        }

        /* synthetic */ CloseableList(com.google.common.util.concurrent.c cVar) {
            this();
        }
    }
}
