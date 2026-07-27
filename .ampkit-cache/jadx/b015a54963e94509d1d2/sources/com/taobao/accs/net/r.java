package com.taobao.accs.net;

import anet.channel.NoAvailStrategyException;
import anet.channel.Session;
import anet.channel.SessionCenter;
import anet.channel.entity.ConnType;
import com.alibaba.sdk.android.error.ErrorCode;
import com.taobao.accs.AccsErrorCode;
import com.taobao.accs.AccsState;
import com.taobao.accs.utl.UtilityImpl;
import java.net.ConnectException;
import java.security.InvalidParameterException;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
class r implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ j f18016a;

    r(j jVar) {
        this.f18016a = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ErrorCode errorCodeBuild = AccsErrorCode.SUCCESS;
        try {
            SessionCenter sessionCenter = SessionCenter.getInstance(this.f18016a.i.getAppKey());
            j jVar = this.f18016a;
            boolean z = false;
            jVar.a(sessionCenter, jVar.i.getInappHost(), false);
            Session throwsException = null;
            try {
                try {
                    throwsException = sessionCenter.getThrowsException(this.f18016a.b((String) null), ConnType.TypeLevel.SPDY, 60000L);
                } catch (NoAvailStrategyException e) {
                    errorCodeBuild = AccsErrorCode.NETWORK_INAPP_NO_STRATEGY.copy().detail(e.getMessage()).build();
                } catch (Throwable th) {
                    errorCodeBuild = UtilityImpl.g(this.f18016a.d) ? AccsErrorCode.NETWORK_INAPP_EXCEPTION.copy().detail(AccsErrorCode.getAllDetails(AccsErrorCode.getExceptionInfo(th))).build() : AccsErrorCode.NO_NETWORK.copy().detail(AccsErrorCode.getExceptionInfo(th)).build();
                }
            } catch (ConnectException e2) {
                errorCodeBuild = AccsErrorCode.NETWORK_INAPP_CONNECT_FAIL.copy().detail(AccsErrorCode.getAllDetails(e2.getMessage())).build();
            } catch (InvalidParameterException e3) {
                errorCodeBuild = AccsErrorCode.NETWORK_INAPP_ARGS_INVALID.copy().detail(e3.getMessage()).build();
            } catch (TimeoutException e4) {
                errorCodeBuild = AccsErrorCode.NETWORK_INAPP_TIMEOUT.copy().detail(AccsErrorCode.getAllDetails(e4.getMessage())).build();
            }
            if (throwsException != null) {
                z = true;
                throwsException.ping(true);
            } else if (errorCodeBuild.getCodeInt() != AccsErrorCode.SUCCESS.getCodeInt()) {
                this.f18016a.t.e(errorCodeBuild.toString());
                AccsState.getInstance().b(this.f18016a.m, AccsState.RECENT_ERRORS, Integer.valueOf(errorCodeBuild.getCodeInt()));
            } else {
                this.f18016a.t.e("reconnect fail");
                AccsState.getInstance().b(this.f18016a.m, AccsState.RECENT_ERRORS, "reconnect session null");
            }
            if (z) {
                return;
            }
            this.f18016a.r();
        } finally {
        }
    }
}
