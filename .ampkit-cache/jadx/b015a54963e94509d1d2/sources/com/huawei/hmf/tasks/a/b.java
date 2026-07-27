package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.ExecuteResult;
import com.huawei.hmf.tasks.OnCanceledListener;
import com.huawei.hmf.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class b<TResult> implements ExecuteResult<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private OnCanceledListener f12033a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Executor f12034b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f12035c = new Object();

    b(Executor executor, OnCanceledListener onCanceledListener) {
        this.f12033a = onCanceledListener;
        this.f12034b = executor;
    }

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void cancel() {
        synchronized (this.f12035c) {
            this.f12033a = null;
        }
    }

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void onComplete(Task<TResult> task) {
        if (task.isCanceled()) {
            this.f12034b.execute(new Runnable() { // from class: com.huawei.hmf.tasks.a.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    synchronized (b.this.f12035c) {
                        if (b.this.f12033a != null) {
                            b.this.f12033a.onCanceled();
                        }
                    }
                }
            });
        }
    }
}
