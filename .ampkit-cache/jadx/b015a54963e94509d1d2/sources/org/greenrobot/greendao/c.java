package org.greenrobot.greendao;

import defpackage.d33;
import defpackage.ha3;
import defpackage.m80;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import rx.schedulers.Schedulers;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    private final m80 db;
    private final Map<Class<?>, a<?, ?>> entityToDao = new HashMap();
    private volatile ha3 rxTxIo;
    private volatile ha3 rxTxPlain;

    public c(m80 m80Var) {
        this.db = m80Var;
    }

    public <V> V callInTx(Callable<V> callable) throws Exception {
        this.db.a();
        try {
            V vCall = callable.call();
            this.db.c();
            return vCall;
        } finally {
            this.db.e();
        }
    }

    public <V> V callInTxNoException(Callable<V> callable) {
        this.db.a();
        try {
            try {
                V vCall = callable.call();
                this.db.c();
                return vCall;
            } catch (Exception e) {
                throw new DaoException("Callable failed", e);
            }
        } finally {
            this.db.e();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void delete(T t) {
        getDao(t.getClass()).delete(t);
    }

    public <T> void deleteAll(Class<T> cls) {
        getDao(cls).deleteAll();
    }

    public Collection<a<?, ?>> getAllDaos() {
        return Collections.unmodifiableCollection(this.entityToDao.values());
    }

    public a<?, ?> getDao(Class<? extends Object> cls) {
        a<?, ?> aVar = this.entityToDao.get(cls);
        if (aVar != null) {
            return aVar;
        }
        throw new DaoException("No DAO registered for " + cls);
    }

    public m80 getDatabase() {
        return this.db;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> long insert(T t) {
        return getDao(t.getClass()).insert(t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> long insertOrReplace(T t) {
        return getDao(t.getClass()).insertOrReplace(t);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T, K> T load(Class<T> cls, K k) {
        return (T) getDao(cls).load(k);
    }

    public <T, K> List<T> loadAll(Class<T> cls) {
        return (List<T>) getDao(cls).loadAll();
    }

    public <T> d33<T> queryBuilder(Class<T> cls) {
        return (d33<T>) getDao(cls).queryBuilder();
    }

    public <T, K> List<T> queryRaw(Class<T> cls, String str, String... strArr) {
        return (List<T>) getDao(cls).queryRaw(str, strArr);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void refresh(T t) {
        getDao(t.getClass()).refresh(t);
    }

    protected <T> void registerDao(Class<T> cls, a<T, ?> aVar) {
        this.entityToDao.put(cls, aVar);
    }

    public void runInTx(Runnable runnable) {
        this.db.a();
        try {
            runnable.run();
            this.db.c();
        } finally {
            this.db.e();
        }
    }

    public ha3 rxTx() {
        if (this.rxTxIo == null) {
            this.rxTxIo = new ha3(this, Schedulers.io());
        }
        return this.rxTxIo;
    }

    public ha3 rxTxPlain() {
        if (this.rxTxPlain == null) {
            this.rxTxPlain = new ha3(this);
        }
        return this.rxTxPlain;
    }

    public org.greenrobot.greendao.async.b startAsyncSession() {
        return new org.greenrobot.greendao.async.b(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public <T> void update(T t) {
        getDao(t.getClass()).update(t);
    }
}
