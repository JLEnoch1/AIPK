package org.android.agoo.control;

import com.taobao.accs.client.AdapterGlobalClientInfo;

/* JADX INFO: loaded from: classes5.dex */
class k implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ BaseIntentService f24951a;

    k(BaseIntentService baseIntentService) {
        this.f24951a = baseIntentService;
    }

    @Override // java.lang.Runnable
    public void run() {
        AdapterGlobalClientInfo.mStartServiceTimes.incrementAndGet();
        BaseIntentService baseIntentService = this.f24951a;
        baseIntentService.agooFactory = AgooFactory.getInstance(baseIntentService.getApplicationContext());
        BaseIntentService baseIntentService2 = this.f24951a;
        baseIntentService2.notifyManager = baseIntentService2.agooFactory.getNotifyManager();
        BaseIntentService baseIntentService3 = this.f24951a;
        baseIntentService3.messageService = baseIntentService3.agooFactory.getMessageService();
    }
}
