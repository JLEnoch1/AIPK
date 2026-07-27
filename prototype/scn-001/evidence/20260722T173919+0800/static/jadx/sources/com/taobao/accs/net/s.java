package com.taobao.accs.net;

import android.text.TextUtils;
import anet.channel.IAuth;
import anet.channel.RequestCb;
import anet.channel.bytes.ByteArray;
import anet.channel.statist.RequestStatistic;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import com.taobao.accs.AccsState;
import com.taobao.accs.net.j;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.UtilityImpl;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
class s implements RequestCb {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ IAuth.AuthCallback f18017a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ j.a f18018b;

    s(j.a aVar, IAuth.AuthCallback authCallback) {
        this.f18018b = aVar;
        this.f18017a = authCallback;
    }

    @Override // anet.channel.RequestCb
    public void onDataReceive(ByteArray byteArray, boolean z) {
    }

    @Override // anet.channel.RequestCb
    public void onFinish(int i, String str, RequestStatistic requestStatistic) {
        if (i < 0) {
            this.f18018b.e.e("auth onFinish", HiAnalyticsConstant.HaKey.BI_KEY_RESULT, Integer.valueOf(i));
            this.f18017a.onAuthFail(i, "onFinish auth fail");
        }
    }

    @Override // anet.channel.RequestCb
    public void onResponseCode(int i, Map<String, List<String>> map) {
        Map<String, String> mapA = UtilityImpl.a(map);
        this.f18018b.e.d(BaseMonitor.ALARM_POINT_AUTH, "header", mapA);
        String str = mapA.get("x-at");
        if (!TextUtils.isEmpty(str)) {
            this.f18018b.d.k = str;
        }
        if (i == 200) {
            this.f18018b.e.i(BaseMonitor.ALARM_POINT_AUTH, "httpStatusCode", Integer.valueOf(i));
            this.f18017a.onAuthSuccess();
            if (this.f18018b.d instanceof j) {
                ((j) this.f18018b.d).q();
                return;
            }
            return;
        }
        String str2 = mapA.get("s-accs-retcode");
        this.f18018b.e.e(BaseMonitor.ALARM_POINT_AUTH, "httpStatusCode", Integer.valueOf(i));
        AccsState.getInstance().b(AccsState.RECENT_ERRORS, "auth fail " + str2);
        this.f18017a.onAuthFail(i, "auth fail");
    }
}
