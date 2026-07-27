package com.taobao.agoo;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.sdk.android.error.ErrorCode;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.AccsErrorCode;
import com.taobao.accs.IACCSManager;
import com.taobao.accs.IAgooAppReceiver;
import com.taobao.accs.utl.ALog;
import org.android.agoo.common.Config;

/* JADX INFO: loaded from: classes5.dex */
class c extends IAgooAppReceiver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ IRegister f18093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Context f18094b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ IACCSManager f18095c;
    final /* synthetic */ String d;
    final /* synthetic */ String e;

    c(IRegister iRegister, Context context, IACCSManager iACCSManager, String str, String str2) {
        this.f18093a = iRegister;
        this.f18094b = context;
        this.f18095c = iACCSManager;
        this.d = str;
        this.e = str2;
    }

    @Override // com.taobao.accs.IAgooAppReceiver
    public String getAppkey() {
        return this.d;
    }

    @Override // com.taobao.accs.IAppReceiverV2
    public void onBindApp(int i, String str, String str2) {
        if (i == AccsErrorCode.SUCCESS.getCodeInt()) {
            onBindApp(i, str2);
        } else if (this.f18093a != null) {
            ErrorCode errorCodeBuild = a.a(i, str).detail("bindApp").build();
            this.f18093a.onFailure(errorCodeBuild.getCode(), errorCodeBuild.getMsg());
        }
    }

    @Override // com.taobao.accs.IAppReceiverV2, com.taobao.accs.IAppReceiverV1
    public void onBindApp(int i, String str) {
        try {
            ALog.i("TaobaoRegister", "onBindApp", "errorCode", Integer.valueOf(i));
            if (i == AccsErrorCode.SUCCESS.getCodeInt()) {
                if (TaobaoRegister.mRequestListener == null) {
                    com.taobao.agoo.a.b unused = TaobaoRegister.mRequestListener = new com.taobao.agoo.a.b(this.f18094b);
                }
                this.f18095c.registerDataListener(this.f18094b, "AgooDeviceCmd", TaobaoRegister.mRequestListener);
                if (com.taobao.agoo.a.b.f18091b.b(this.f18094b.getPackageName()) && Config.getDeviceToken(this.f18094b) != null) {
                    ALog.i("TaobaoRegister", "agoo aready Registered return ", new Object[0]);
                    IRegister iRegister = this.f18093a;
                    if (iRegister != null) {
                        iRegister.onSuccess(Config.getDeviceToken(this.f18094b));
                        return;
                    }
                    return;
                }
                byte[] bArrA = com.taobao.agoo.a.a.c.a(this.f18094b, this.d, this.e);
                if (bArrA == null) {
                    IRegister iRegister2 = this.f18093a;
                    if (iRegister2 != null) {
                        ErrorCode errorCode = a.REGISTER_DATA_ERROR;
                        iRegister2.onFailure(errorCode.getCode(), errorCode.getMsg());
                        return;
                    }
                    return;
                }
                String strSendRequest = this.f18095c.sendRequest(this.f18094b, new ACCSManager.AccsRequest(null, "AgooDeviceCmd", bArrA, null));
                if (TextUtils.isEmpty(strSendRequest)) {
                    IRegister iRegister3 = this.f18093a;
                    if (iRegister3 != null) {
                        ErrorCode errorCode2 = a.ACCS_CHECK_ERROR;
                        iRegister3.onFailure(errorCode2.getCode(), errorCode2.getMsg());
                        return;
                    }
                    return;
                }
                if (this.f18093a != null) {
                    TaobaoRegister.mRequestListener.f18092a.put(strSendRequest, this.f18093a);
                    return;
                }
                return;
            }
            if (this.f18093a != null) {
                ErrorCode errorCodeBuild = a.a(i, "no error msg").detail("bindApp").build();
                this.f18093a.onFailure(errorCodeBuild.getCode(), errorCodeBuild.getMsg());
            }
        } catch (Throwable th) {
            ALog.e("TaobaoRegister", "register onBindApp", th, new Object[0]);
        }
    }
}
