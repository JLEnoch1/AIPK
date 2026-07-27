package com.litepal_n.crud.async;

import com.litepal_n.crud.callback.FindCallback;

/* JADX INFO: loaded from: classes4.dex */
public class FindExecutor<T> extends AsyncExecutor {
    private FindCallback<T> cb;

    public FindCallback<T> getListener() {
        return this.cb;
    }

    public void listen(FindCallback<T> findCallback) {
        this.cb = findCallback;
        execute();
    }
}
