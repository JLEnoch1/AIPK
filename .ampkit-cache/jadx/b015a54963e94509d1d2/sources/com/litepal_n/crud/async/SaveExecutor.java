package com.litepal_n.crud.async;

import com.litepal_n.crud.callback.SaveCallback;

/* JADX INFO: loaded from: classes4.dex */
public class SaveExecutor extends AsyncExecutor {
    private SaveCallback cb;

    public SaveCallback getListener() {
        return this.cb;
    }

    public void listen(SaveCallback saveCallback) {
        this.cb = saveCallback;
        execute();
    }
}
