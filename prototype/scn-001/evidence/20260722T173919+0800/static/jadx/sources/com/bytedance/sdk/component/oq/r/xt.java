package com.bytedance.sdk.component.oq.r;

import android.os.AsyncTask;
import com.bytedance.sdk.component.oq.oq;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public abstract class xt<Params, Progress, Result> extends AsyncTask<Params, Progress, Result> {
    public static Executor j = new r(0, 20, 3, TimeUnit.MILLISECONDS, new SynchronousQueue(), new oq("PAsyncTask"));

    public AsyncTask<Params, Progress, Result> j(Params... paramsArr) {
        return executeOnExecutor(j, paramsArr);
    }
}
