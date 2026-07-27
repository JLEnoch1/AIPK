package com.litepal_n.crud.async;

import com.litepal_n.crud.callback.UpdateOrDeleteCallback;

/* JADX INFO: loaded from: classes4.dex */
public class UpdateOrDeleteExecutor extends AsyncExecutor {
    private UpdateOrDeleteCallback cb;

    public UpdateOrDeleteCallback getListener() {
        return this.cb;
    }

    public void listen(UpdateOrDeleteCallback updateOrDeleteCallback) {
        this.cb = updateOrDeleteCallback;
        execute();
    }
}
