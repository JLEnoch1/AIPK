package com.google.common.cache;

import defpackage.dr3;
import java.util.concurrent.atomic.AtomicLong;

/* JADX INFO: loaded from: classes2.dex */
final class LongAddables {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final dr3<c> f11089a;

    private static final class PureJavaLongAddable extends AtomicLong implements c {
        private PureJavaLongAddable() {
        }

        @Override // com.google.common.cache.c
        public void add(long j) {
            getAndAdd(j);
        }

        @Override // com.google.common.cache.c
        public void increment() {
            getAndIncrement();
        }

        @Override // com.google.common.cache.c
        public long sum() {
            return get();
        }

        /* synthetic */ PureJavaLongAddable(a aVar) {
            this();
        }
    }

    class a implements dr3<c> {
        a() {
        }

        @Override // defpackage.dr3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c get() {
            return new LongAdder();
        }
    }

    class b implements dr3<c> {
        b() {
        }

        @Override // defpackage.dr3
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public c get() {
            return new PureJavaLongAddable(null);
        }
    }

    static {
        dr3<c> bVar;
        try {
            new LongAdder();
            bVar = new a();
        } catch (Throwable unused) {
            bVar = new b();
        }
        f11089a = bVar;
    }

    public static c a() {
        return f11089a.get();
    }
}
