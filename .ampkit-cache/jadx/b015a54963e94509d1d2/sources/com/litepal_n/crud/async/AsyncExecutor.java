package com.litepal_n.crud.async;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AsyncExecutor {
    private Runnable pendingTask;

    public void execute() {
        if (this.pendingTask != null) {
            new Thread(this.pendingTask).start();
        }
    }

    public void submit(Runnable runnable) {
        this.pendingTask = runnable;
    }
}
