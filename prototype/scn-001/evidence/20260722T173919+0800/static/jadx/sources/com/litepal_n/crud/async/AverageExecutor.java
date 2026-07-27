package com.litepal_n.crud.async;

import com.litepal_n.crud.callback.AverageCallback;

/* JADX INFO: loaded from: classes4.dex */
public class AverageExecutor extends AsyncExecutor {
    private AverageCallback cb;

    public AverageCallback getListener() {
        return this.cb;
    }

    public void listen(AverageCallback averageCallback) {
        this.cb = averageCallback;
        execute();
    }
}
