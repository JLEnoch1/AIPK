package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.IInterface;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.c;
import defpackage.j20;
import defpackage.jm2;
import defpackage.mx;
import defpackage.mz2;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes3.dex */
public abstract class c<T extends IInterface> extends b<T> implements a.f {
    private final mx F;
    private final Set G;

    @Nullable
    private final Account H;

    @Deprecated
    protected c(@NonNull Context context, @NonNull Looper looper, int i, @NonNull mx mxVar, @NonNull c.a aVar, @NonNull c.b bVar) {
        this(context, looper, i, mxVar, (j20) aVar, (jm2) bVar);
    }

    private final Set e0(@NonNull Set set) {
        Set<Scope> setD0 = d0(set);
        Iterator<Scope> it = setD0.iterator();
        while (it.hasNext()) {
            if (!set.contains(it.next())) {
                throw new IllegalStateException("Expanding scopes is not permitted, use implied scopes instead");
            }
        }
        return setD0;
    }

    @NonNull
    protected Set<Scope> d0(@NonNull Set<Scope> set) {
        return set;
    }

    @Override // com.google.android.gms.common.api.a.f
    @NonNull
    public Set<Scope> h() {
        return f() ? this.G : Collections.emptySet();
    }

    @Override // com.google.android.gms.common.internal.b
    @Nullable
    public final Account q() {
        return this.H;
    }

    @Override // com.google.android.gms.common.internal.b
    @Nullable
    protected Executor s() {
        return null;
    }

    @Override // com.google.android.gms.common.internal.b
    @NonNull
    protected final Set<Scope> x() {
        return this.G;
    }

    protected c(@NonNull Context context, @NonNull Looper looper, int i, @NonNull mx mxVar, @NonNull j20 j20Var, @NonNull jm2 jm2Var) {
        this(context, looper, d.b(context), com.google.android.gms.common.a.m(), i, mxVar, (j20) mz2.k(j20Var), (jm2) mz2.k(jm2Var));
    }

    @VisibleForTesting
    protected c(@NonNull Context context, @NonNull Looper looper, @NonNull d dVar, @NonNull com.google.android.gms.common.a aVar, int i, @NonNull mx mxVar, @Nullable j20 j20Var, @Nullable jm2 jm2Var) {
        super(context, looper, dVar, aVar, i, j20Var == null ? null : new f(j20Var), jm2Var == null ? null : new g(jm2Var), mxVar.h());
        this.F = mxVar;
        this.H = mxVar.a();
        this.G = e0(mxVar.c());
    }
}
