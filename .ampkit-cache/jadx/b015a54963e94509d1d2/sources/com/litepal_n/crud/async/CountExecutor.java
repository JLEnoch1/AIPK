package com.litepal_n.crud.async;

import com.litepal_n.crud.callback.CountCallback;

/* JADX INFO: loaded from: classes4.dex */
public class CountExecutor extends AsyncExecutor {
    private CountCallback cb;

    public CountCallback getListener() {
        return this.cb;
    }

    public void listen(CountCallback countCallback) {
        this.cb = countCallback;
        execute();
    }
}
