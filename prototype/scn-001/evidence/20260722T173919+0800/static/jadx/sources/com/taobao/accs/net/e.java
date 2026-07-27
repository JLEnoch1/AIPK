package com.taobao.accs.net;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.client.AdapterGlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.dispatch.IntentDispatch;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.accs.utl.UtilityImpl;

/* JADX INFO: loaded from: classes5.dex */
class e implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Context f17990a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ b f17991b;

    e(b bVar, Context context) {
        this.f17991b = bVar;
        this.f17990a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (UtilityImpl.l(this.f17990a)) {
            ALog.d(this.f17991b.d(), "startChannelService", new Object[0]);
            Intent intent = new Intent(Constants.ACTION_START_SERVICE);
            intent.putExtra(Constants.KEY_APP_KEY, this.f17991b.i());
            intent.putExtra(Constants.KEY_TTID, this.f17991b.f17983a);
            intent.putExtra(Constants.KEY_PACKAGE_NAME, this.f17990a.getPackageName());
            intent.putExtra("app_sercet", this.f17991b.i.getAppSecret());
            intent.putExtra(Constants.KEY_MODE, AccsClientConfig.mEnv);
            intent.putExtra(Constants.KEY_CONFIG_TAG, this.f17991b.m);
            String packageName = this.f17990a.getPackageName();
            String str = AdapterUtilityImpl.channelService;
            intent.setClassName(packageName, str);
            IntentDispatch.dispatchIntent(this.f17990a, intent, str);
            Intent intent2 = new Intent();
            intent2.setAction("org.agoo.android.intent.action.REPORT");
            intent2.setPackage(this.f17990a.getPackageName());
            String agooCustomServiceName = AdapterGlobalClientInfo.getAgooCustomServiceName(this.f17990a);
            if (TextUtils.isEmpty(agooCustomServiceName)) {
                return;
            }
            intent2.setClassName(this.f17990a.getPackageName(), agooCustomServiceName);
            IntentDispatch.dispatchIntent(this.f17990a, intent2, agooCustomServiceName);
        }
    }
}
