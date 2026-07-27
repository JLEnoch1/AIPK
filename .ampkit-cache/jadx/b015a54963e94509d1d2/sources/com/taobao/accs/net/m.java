package com.taobao.accs.net;

import anet.channel.GlobalAppRuntimeInfo;
import anet.channel.NoAvailStrategyException;
import anet.channel.Session;
import anet.channel.SessionCenter;
import anet.channel.entity.ConnType;
import com.alibaba.sdk.android.error.ErrorCode;
import com.alibaba.sdk.android.logger.ILog;
import com.taobao.accs.AccsErrorCode;
import com.taobao.accs.AccsState;
import com.taobao.accs.common.Constants;
import com.taobao.accs.data.Message;
import com.taobao.accs.ut.monitor.TrafficsMonitor;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.UtilityImpl;
import java.net.ConnectException;
import java.security.InvalidParameterException;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes5.dex */
class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ Message f18004a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ j f18005b;

    m(j jVar, Message message) {
        this.f18005b = jVar;
        this.f18004a = message;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x011e A[Catch: all -> 0x0329, TryCatch #2 {all -> 0x0329, blocks: (B:8:0x002e, B:10:0x0051, B:12:0x0057, B:14:0x0063, B:32:0x011e, B:36:0x0165, B:38:0x018c, B:40:0x0198, B:41:0x01a5, B:43:0x01b4, B:45:0x01c6, B:47:0x01cc, B:48:0x01d9, B:50:0x01f7, B:51:0x0200, B:44:0x01be, B:35:0x0164, B:52:0x023e, B:55:0x024c, B:56:0x026d, B:18:0x0090, B:20:0x009a, B:21:0x00b1, B:23:0x00c5, B:25:0x00d9, B:27:0x00f1, B:29:0x0109, B:58:0x0287, B:15:0x007c), top: B:85:0x002e, inners: #4, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x023e A[Catch: all -> 0x0329, TRY_LEAVE, TryCatch #2 {all -> 0x0329, blocks: (B:8:0x002e, B:10:0x0051, B:12:0x0057, B:14:0x0063, B:32:0x011e, B:36:0x0165, B:38:0x018c, B:40:0x0198, B:41:0x01a5, B:43:0x01b4, B:45:0x01c6, B:47:0x01cc, B:48:0x01d9, B:50:0x01f7, B:51:0x0200, B:44:0x01be, B:35:0x0164, B:52:0x023e, B:55:0x024c, B:56:0x026d, B:18:0x0090, B:20:0x009a, B:21:0x00b1, B:23:0x00c5, B:25:0x00d9, B:27:0x00f1, B:29:0x0109, B:58:0x0287, B:15:0x007c), top: B:85:0x002e, inners: #4, #5, #6, #7 }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02a5  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void run() {
        boolean z;
        Session throwsException;
        Message message = this.f18004a;
        if (message != null) {
            if (message.e() != null) {
                this.f18004a.e().onTakeFromQueue();
            }
            ErrorCode errorCodeBuild = AccsErrorCode.SUCCESS;
            int iA = this.f18004a.a();
            try {
                this.f18005b.t.d("sendMessage start", Constants.KEY_DATA_ID, this.f18004a.q, "type", Message.c.b(iA));
                if (iA == 1) {
                    Message message2 = this.f18004a;
                    if (message2.f == null) {
                        this.f18005b.e.a(message2, AccsErrorCode.MESSAGE_HOST_NULL);
                    } else {
                        SessionCenter sessionCenter = SessionCenter.getInstance(this.f18005b.i.getAppKey());
                        this.f18005b.a(sessionCenter, this.f18004a.f.getHost(), false);
                        try {
                            try {
                                try {
                                    try {
                                        throwsException = sessionCenter.getThrowsException(this.f18004a.f.toString(), ConnType.TypeLevel.SPDY, 60000L);
                                    } catch (TimeoutException e) {
                                        errorCodeBuild = AccsErrorCode.NETWORK_INAPP_TIMEOUT.copy().detail(AccsErrorCode.getAllDetails(e.getMessage())).build();
                                        throwsException = null;
                                        if (throwsException != null) {
                                        }
                                    }
                                } catch (NoAvailStrategyException e2) {
                                    errorCodeBuild = AccsErrorCode.NETWORK_INAPP_NO_STRATEGY.copy().detail(e2.getMessage()).build();
                                    throwsException = null;
                                    if (throwsException != null) {
                                    }
                                }
                            } catch (Throwable th) {
                                errorCodeBuild = UtilityImpl.g(this.f18005b.d) ? AccsErrorCode.NETWORK_INAPP_EXCEPTION.copy().detail(AccsErrorCode.getAllDetails(AccsErrorCode.getExceptionInfo(th))).build() : AccsErrorCode.NO_NETWORK.copy().detail(AccsErrorCode.getExceptionInfo(th)).build();
                                throwsException = null;
                                if (throwsException != null) {
                                }
                            }
                        } catch (ConnectException e3) {
                            errorCodeBuild = AccsErrorCode.NETWORK_INAPP_CONNECT_FAIL.copy().detail(AccsErrorCode.getAllDetails(e3.getMessage())).build();
                            throwsException = null;
                            if (throwsException != null) {
                            }
                        } catch (InvalidParameterException e4) {
                            errorCodeBuild = AccsErrorCode.NETWORK_INAPP_ARGS_INVALID.copy().detail(e4.getMessage()).build();
                            throwsException = null;
                            if (throwsException != null) {
                            }
                        }
                        if (throwsException != null) {
                            if (errorCodeBuild.getCodeInt() != AccsErrorCode.SUCCESS.getCodeInt()) {
                                this.f18005b.t.e(errorCodeBuild.toString());
                                AccsState.getInstance().b(this.f18005b.m, AccsState.RECENT_ERRORS, Integer.valueOf(errorCodeBuild.getCodeInt()));
                            } else {
                                this.f18005b.t.e("sendMessage session is null");
                                AccsState.getInstance().b(this.f18005b.m, AccsState.RECENT_ERRORS, "send session null");
                            }
                            z = false;
                            if (!z) {
                                if (errorCodeBuild.getCodeInt() == AccsErrorCode.SUCCESS.getCodeInt()) {
                                    errorCodeBuild = AccsErrorCode.INAPP_CON_DISCONNECTED.copy().detail(AccsErrorCode.getAllDetails(null)).build();
                                }
                                if (iA == 1) {
                                    if (this.f18004a.g() || !this.f18005b.a(this.f18004a, 2000)) {
                                        this.f18005b.e.a(this.f18004a, errorCodeBuild);
                                    }
                                    Message message3 = this.f18004a;
                                    if (message3.R == 1 && message3.e() != null) {
                                        AppMonitorAdapter.commitCount("accs", BaseMonitor.COUNT_POINT_RESEND, "total_accs", 0.0d);
                                    }
                                } else {
                                    this.f18005b.e.a(this.f18004a, errorCodeBuild);
                                }
                            }
                            this.f18005b.t.i("sendMessage end", Constants.KEY_DATA_ID, this.f18004a.b(), "status", Boolean.valueOf(z));
                        }
                        Message message4 = this.f18004a;
                        j jVar = this.f18005b;
                        byte[] bArrA = message4.a(jVar.d, jVar.f17985c);
                        ILog iLog = this.f18005b.t;
                        Object[] objArr = new Object[11];
                        objArr[0] = "sendMessage";
                        objArr[1] = Constants.KEY_DATA_ID;
                        objArr[2] = this.f18004a.b();
                        objArr[3] = "command";
                        Message message5 = this.f18004a;
                        objArr[4] = message5.t;
                        objArr[5] = Constants.KEY_HOST;
                        objArr[6] = message5.f;
                        objArr[7] = "len";
                        objArr[8] = Integer.valueOf(bArrA == null ? 0 : bArrA.length);
                        objArr[9] = "utdid";
                        objArr[10] = this.f18005b.j;
                        iLog.i(objArr);
                        this.f18004a.a(System.currentTimeMillis());
                        if (bArrA.length <= 16384 || this.f18004a.t.intValue() == 102) {
                            this.f18005b.e.a(this.f18004a);
                            Message message6 = this.f18004a;
                            int iA2 = message6.f17924c ? -message6.d().a() : message6.d().a();
                            if (this.f18004a.f17924c) {
                                this.f18005b.l.put(Integer.valueOf(iA2), this.f18004a);
                            }
                            AccsState.getInstance().a(this.f18005b.m, AccsState.LAST_MSG_SEND_TIME, Integer.valueOf(iA2));
                            throwsException.sendCustomFrame(iA2, bArrA, 200);
                            if (this.f18004a.e() != null) {
                                this.f18004a.e().onSendData();
                            }
                            this.f18005b.a(this.f18004a.b(), this.f18005b.i.isQuickReconnect(), this.f18004a.S);
                            this.f18005b.e.a(new TrafficsMonitor.a(this.f18004a.H, GlobalAppRuntimeInfo.isAppBackground(), this.f18004a.f.toString(), bArrA.length));
                        } else {
                            this.f18005b.e.a(this.f18004a, AccsErrorCode.MESSAGE_TOO_LARGE);
                        }
                    }
                } else {
                    this.f18005b.t.w("sendMessage skip", "type", Message.c.b(iA));
                }
                z = true;
                if (!z) {
                }
                this.f18005b.t.i("sendMessage end", Constants.KEY_DATA_ID, this.f18004a.b(), "status", Boolean.valueOf(z));
            } catch (Throwable th2) {
                try {
                    AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, this.f18004a.H, "", this.f18005b.f17985c + th2.toString());
                    this.f18005b.t.e("sendMessage", th2);
                    this.f18005b.t.i("sendMessage end", Constants.KEY_DATA_ID, this.f18004a.b(), "status", true);
                } catch (Throwable th3) {
                    this.f18005b.t.i("sendMessage end", Constants.KEY_DATA_ID, this.f18004a.b(), "status", true);
                    throw th3;
                }
            }
        }
    }
}
