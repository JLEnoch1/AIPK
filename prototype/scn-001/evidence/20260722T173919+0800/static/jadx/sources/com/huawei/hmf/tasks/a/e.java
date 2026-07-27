package com.huawei.hmf.tasks.a;

import com.huawei.hmf.tasks.OnCanceledListener;
import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.OnSuccessListener;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes4.dex */
final class e<TResult> implements OnCanceledListener, OnFailureListener, OnSuccessListener<TResult> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Object f12045a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f12046b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i<Void> f12047c;
    private int d;
    private Exception e;
    private boolean f;

    e(int i, i<Void> iVar) {
        this.f12046b = i;
        this.f12047c = iVar;
    }

    private void a() {
        if (this.d >= this.f12046b) {
            if (this.e != null) {
                this.f12047c.a(new ExecutionException("a task failed", this.e));
            } else if (this.f) {
                this.f12047c.a();
            } else {
                this.f12047c.a((Void) null);
            }
        }
    }

    @Override // com.huawei.hmf.tasks.OnCanceledListener
    public final void onCanceled() {
        synchronized (this.f12045a) {
            this.d++;
            this.f = true;
            a();
        }
    }

    @Override // com.huawei.hmf.tasks.OnFailureListener
    public final void onFailure(Exception exc) {
        synchronized (this.f12045a) {
            this.d++;
            this.e = exc;
            a();
        }
    }

    @Override // com.huawei.hmf.tasks.OnSuccessListener
    public final void onSuccess(TResult tresult) {
        synchronized (this.f12045a) {
            this.d++;
            a();
        }
    }
}
