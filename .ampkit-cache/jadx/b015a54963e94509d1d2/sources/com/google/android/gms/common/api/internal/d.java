package com.google.android.gms.common.api.internal;

import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import defpackage.mz2;
import defpackage.pc1;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public final class d<L> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Executor f10367a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private volatile Object f10368b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @Nullable
    private volatile a f10369c;

    public static final class a<L> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Object f10370a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f10371b;

        a(L l, String str) {
            this.f10370a = l;
            this.f10371b = str;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f10370a == aVar.f10370a && this.f10371b.equals(aVar.f10371b);
        }

        public int hashCode() {
            return (System.identityHashCode(this.f10370a) * 31) + this.f10371b.hashCode();
        }
    }

    public interface b<L> {
        void a(@NonNull L l);

        void b();
    }

    d(@NonNull Looper looper, @NonNull L l, @NonNull String str) {
        this.f10367a = new pc1(looper);
        this.f10368b = mz2.l(l, "Listener must not be null");
        this.f10369c = new a(l, mz2.e(str));
    }

    public void a() {
        this.f10368b = null;
        this.f10369c = null;
    }

    @Nullable
    public a<L> b() {
        return this.f10369c;
    }

    public void c(@NonNull final b<? super L> bVar) {
        mz2.l(bVar, "Notifier must not be null");
        this.f10367a.execute(new Runnable() { // from class: com.google.android.gms.common.api.internal.x
            @Override // java.lang.Runnable
            public final void run() {
                this.f10434a.d(bVar);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    final void d(b bVar) {
        Object obj = this.f10368b;
        if (obj == null) {
            bVar.b();
            return;
        }
        try {
            bVar.a(obj);
        } catch (RuntimeException e) {
            bVar.b();
            throw e;
        }
    }

    d(@NonNull Executor executor, @NonNull L l, @NonNull String str) {
        this.f10367a = (Executor) mz2.l(executor, "Executor must not be null");
        this.f10368b = mz2.l(l, "Listener must not be null");
        this.f10369c = new a(l, mz2.e(str));
    }
}
