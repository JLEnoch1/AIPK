package com.huawei.hms.push.task;

import android.content.Context;
import android.content.Intent;
import com.huawei.hms.aaid.constant.ErrorEnum;
import com.huawei.hms.push.utils.PushBiUtil;
import com.huawei.hms.support.api.entity.push.PushNaming;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes4.dex */
public class IntentCallable implements Callable<Void> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Context f12484a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Intent f12485b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f12486c;

    public IntentCallable(Context context, Intent intent, String str) {
        this.f12484a = context;
        this.f12485b = intent;
        this.f12486c = str;
    }

    @Override // java.util.concurrent.Callable
    public Void call() throws Exception {
        this.f12484a.sendBroadcast(this.f12485b);
        PushBiUtil.reportExit(this.f12484a, PushNaming.SET_NOTIFY_FLAG, this.f12486c, ErrorEnum.SUCCESS);
        return null;
    }
}
