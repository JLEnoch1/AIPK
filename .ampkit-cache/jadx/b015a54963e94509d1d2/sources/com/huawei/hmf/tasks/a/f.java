package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.ExecuteResult;
import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class f<TResult> implements ExecuteResult<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OnFailureListener f12048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Executor f12049b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f12050c = new Object();

    f(Executor executor, OnFailureListener onFailureListener) {
        this.f12048a = onFailureListener;
        this.f12049b = executor;
    }

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void cancel() {
        synchronized (this.f12050c) {
            this.f12048a = null;
        }
    }

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void onComplete(final Task<TResult> task) {
        if (task.isSuccessful() || task.isCanceled()) {
            return;
        }
        this.f12049b.execute(new Runnable() { // from class: com.huawei.hmf.tasks.a.f.1
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (f.this.f12050c) {
                    if (f.this.f12048a != null) {
                        f.this.f12048a.onFailure(task.getException());
                    }
                }
            }
        });
    }
}
