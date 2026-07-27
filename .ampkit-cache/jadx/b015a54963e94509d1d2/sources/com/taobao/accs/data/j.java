package com.taobao.accs.data;

import android.content.Intent;
import android.text.TextUtils;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.common.Constants;
import com.taobao.accs.utl.ALog;

/* JADX INFO: loaded from: classes5.dex */
class j implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Intent f17945a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ MsgDistributeService f17946b;

    j(MsgDistributeService msgDistributeService, Intent intent) {
        this.f17946b = msgDistributeService;
        this.f17945a = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        ALog.i("MsgDistributeService", "onStartCommand send message", new Object[0]);
        ACCSManager.AccsRequest accsRequest = (ACCSManager.AccsRequest) this.f17945a.getSerializableExtra(Constants.KEY_SEND_REQDATA);
        String stringExtra = this.f17945a.getStringExtra(Constants.KEY_PACKAGE_NAME);
        String stringExtra2 = this.f17945a.getStringExtra(Constants.KEY_APP_KEY);
        String stringExtra3 = this.f17945a.getStringExtra(Constants.KEY_CONFIG_TAG);
        if (TextUtils.isEmpty(stringExtra3)) {
            stringExtra3 = stringExtra2;
        }
        ACCSManager.getAccsInstance(this.f17946b.getApplicationContext(), stringExtra2, stringExtra3).sendRequest(this.f17946b.getApplicationContext(), accsRequest, stringExtra, true);
    }
}
