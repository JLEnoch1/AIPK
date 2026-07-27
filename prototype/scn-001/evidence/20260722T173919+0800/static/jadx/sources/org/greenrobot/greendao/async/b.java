package org.greenrobot.greendao.async;

import org.greenrobot.greendao.async.AsyncOperation;
import org.greenrobot.greendao.c;

/* JADX INFO: loaded from: classes4.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final c f25028a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f25029b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f25030c;

    public b(c cVar) {
        this.f25028a = cVar;
    }

    private <E> AsyncOperation a(AsyncOperation.OperationType operationType, Class<E> cls, Object obj, int i) {
        AsyncOperation asyncOperation = new AsyncOperation(operationType, this.f25028a.getDao(cls), null, obj, i | this.f25030c);
        this.f25029b.a(asyncOperation);
        return asyncOperation;
    }

    private AsyncOperation b(AsyncOperation.OperationType operationType, Object obj, int i) {
        return a(operationType, obj.getClass(), obj, i);
    }

    public AsyncOperation delete(Object obj) {
        return delete(obj, 0);
    }

    public AsyncOperation insert(Object obj) {
        return insert(obj, 0);
    }

    public AsyncOperation update(Object obj) {
        return update(obj, 0);
    }

    public AsyncOperation delete(Object obj, int i) {
        return b(AsyncOperation.OperationType.Delete, obj, i);
    }

    public AsyncOperation insert(Object obj, int i) {
        return b(AsyncOperation.OperationType.Insert, obj, i);
    }

    public AsyncOperation update(Object obj, int i) {
        return b(AsyncOperation.OperationType.Update, obj, i);
    }
}
