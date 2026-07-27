package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.ExecuteResult;
import com.huawei.hmf.tasks.OnCompleteListener;
import com.huawei.hmf.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes4.dex */
public final class d<TResult> implements ExecuteResult<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Executor f12040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private OnCompleteListener<TResult> f12041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Object f12042c = new Object();

    d(Executor executor, OnCompleteListener<TResult> onCompleteListener) {
        this.f12041b = onCompleteListener;
        this.f12040a = executor;
    }

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void cancel() {
        synchronized (this.f12042c) {
            this.f12041b = null;
        }
    }

    @Override // com.huawei.hmf.tasks.ExecuteResult
    public final void onComplete(final Task<TResult> task) {
        this.f12040a.execute(new Runnable() { // from class: com.huawei.hmf.tasks.a.d.1
            @Override // java.lang.Runnable
            public final void run() {
                synchronized (d.this.f12042c) {
                    if (d.this.f12041b != null) {
                        d.this.f12041b.onComplete(task);
                    }
                }
            }
        });
    }
}
