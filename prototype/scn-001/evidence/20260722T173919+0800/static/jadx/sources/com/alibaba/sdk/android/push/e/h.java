package com.alibaba.sdk.android.push.e;

import android.content.Context;
import android.util.Log;
import com.alibaba.sdk.android.ams.common.logger.AmsLogger;
import com.alibaba.sdk.android.error.ErrorCode;
import com.alibaba.sdk.android.push.CommonCallback;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public class h extends com.alibaba.sdk.android.push.common.util.a.c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final AmsLogger f3595c = AmsLogger.getLogger("MPS:VipRequestTask");
    private final CommonCallback d;

    public h(Context context, String str, CommonCallback commonCallback) {
        super(context, str);
        this.d = commonCallback;
    }

    private void a(int i, com.alibaba.sdk.android.push.common.util.a.b bVar, CommonCallback commonCallback) {
        ErrorCode errorCodeBuild;
        String code;
        if (commonCallback == null) {
            return;
        }
        f3595c.d("requestType: " + i + ", errorCode:" + bVar.f3515c + ", httpcode: " + bVar.f3514b + ", content:" + bVar.f3513a);
        if (!bVar.f3515c.getCode().equals(com.alibaba.sdk.android.push.common.global.c.f3508a.getCode())) {
            commonCallback.onFailed(bVar.f3515c.getCode(), bVar.f3515c.getMsg());
            return;
        }
        try {
            commonCallback.onSuccess(i.a(i, bVar.f3514b, bVar.f3513a));
        } catch (com.alibaba.sdk.android.push.a.f e) {
            f3595c.e("Vip call failed", e);
            code = e.a().getCode();
            errorCodeBuild = e.a();
            commonCallback.onFailed(code, errorCodeBuild.getMsg());
        } catch (Throwable th) {
            f3595c.e("Vip call failed.", th);
            errorCodeBuild = com.alibaba.sdk.android.push.common.global.c.k.copy().msg(th.getMessage()).detail(Log.getStackTraceString(th)).build();
            code = errorCodeBuild.getCode();
            commonCallback.onFailed(code, errorCodeBuild.getMsg());
        }
    }

    @Override // com.alibaba.sdk.android.push.common.util.a.c
    protected Map<String, String> a(Context context, Map<String, String> map) {
        return com.alibaba.sdk.android.ams.common.util.c.a(map);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.alibaba.sdk.android.push.common.util.a.c, android.os.AsyncTask
    /* JADX INFO: renamed from: a */
    public void onPostExecute(com.alibaba.sdk.android.push.common.util.a.b bVar) {
        super.onPostExecute(bVar);
        a(a(), bVar, this.d);
    }
}
