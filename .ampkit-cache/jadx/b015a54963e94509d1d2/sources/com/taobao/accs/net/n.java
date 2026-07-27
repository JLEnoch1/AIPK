package com.taobao.accs.net;

import com.taobao.accs.AccsErrorCode;
import com.taobao.accs.data.Message;

/* JADX INFO: loaded from: classes5.dex */
class n implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f18006a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f18007b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ boolean f18008c;
    final /* synthetic */ j d;

    n(j jVar, String str, long j, boolean z) {
        this.d = jVar;
        this.f18006a = str;
        this.f18007b = j;
        this.f18008c = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        Message messageA = this.d.e.a(this.f18006a);
        if (messageA != null) {
            this.d.e.a(messageA, AccsErrorCode.REQ_TIME_OUT.copy().msg("发送超过" + this.f18007b + "未收到回执").detail(AccsErrorCode.getAllDetails(null)).build());
            this.d.a(this.f18006a, this.f18008c, "receive data time out");
            this.d.t.e(this.f18006a + "-> receive data time out!");
        }
    }
}
