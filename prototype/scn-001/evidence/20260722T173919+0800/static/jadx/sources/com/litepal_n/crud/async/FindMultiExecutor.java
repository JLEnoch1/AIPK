package com.litepal_n.crud.async;

import com.litepal_n.crud.callback.FindMultiCallback;

/* JADX INFO: loaded from: classes4.dex */
public class FindMultiExecutor<T> extends AsyncExecutor {
    private FindMultiCallback<T> cb;

    public FindMultiCallback<T> getListener() {
        return this.cb;
    }

    public void listen(FindMultiCallback<T> findMultiCallback) {
        this.cb = findMultiCallback;
        execute();
    }
}
