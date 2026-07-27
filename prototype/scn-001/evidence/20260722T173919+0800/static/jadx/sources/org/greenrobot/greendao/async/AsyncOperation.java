package org.greenrobot.greendao.async;

import defpackage.m80;

/* JADX INFO: loaded from: classes4.dex */
public class AsyncOperation {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final OperationType f25021a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final org.greenrobot.greendao.a<Object, Object> f25022b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final m80 f25023c;
    final Object d;
    final int e;
    volatile long f;
    volatile long g;
    private volatile boolean h;
    volatile Throwable i;
    final Exception j;
    volatile Object k;
    volatile int l;
    int m;

    public enum OperationType {
        Insert,
        InsertInTxIterable,
        InsertInTxArray,
        InsertOrReplace,
        InsertOrReplaceInTxIterable,
        InsertOrReplaceInTxArray,
        Update,
        UpdateInTxIterable,
        UpdateInTxArray,
        Delete,
        DeleteInTxIterable,
        DeleteInTxArray,
        DeleteByKey,
        DeleteAll,
        TransactionRunnable,
        TransactionCallable,
        QueryList,
        QueryUnique,
        Load,
        LoadAll,
        Count,
        Refresh
    }

    AsyncOperation(OperationType operationType, org.greenrobot.greendao.a<?, ?> aVar, m80 m80Var, Object obj, int i) {
        this.f25021a = operationType;
        this.e = i;
        this.f25022b = aVar;
        this.f25023c = m80Var;
        this.d = obj;
        this.j = (i & 4) != 0 ? new Exception("AsyncOperation was created here") : null;
    }

    m80 a() {
        m80 m80Var = this.f25023c;
        return m80Var != null ? m80Var : this.f25022b.getDatabase();
    }

    public boolean b() {
        return this.i != null;
    }

    public boolean c() {
        return (this.e & 1) != 0;
    }

    boolean d(AsyncOperation asyncOperation) {
        return asyncOperation != null && c() && asyncOperation.c() && a() == asyncOperation.a();
    }

    void e() {
        this.f = 0L;
        this.g = 0L;
        this.h = false;
        this.i = null;
        this.k = null;
        this.l = 0;
    }

    synchronized void f() {
        this.h = true;
        notifyAll();
    }

    public OperationType getType() {
        return this.f25021a;
    }
}
