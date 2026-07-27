package com.taobao.accs.internal;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.text.TextUtils;
import anet.channel.SessionCenter;
import com.alibaba.sdk.android.error.ErrorCode;
import com.alibaba.sdk.android.logger.ILog;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.taobao.accs.ACCSClient;
import com.taobao.accs.ACCSManager;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.AccsErrorCode;
import com.taobao.accs.AccsState;
import com.taobao.accs.IACCSManager;
import com.taobao.accs.IAppReceiver;
import com.taobao.accs.ILoginInfo;
import com.taobao.accs.base.AccsAbstractDataListener;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.client.GlobalClientInfo;
import com.taobao.accs.common.Constants;
import com.taobao.accs.common.ThreadPoolExecutorFactory;
import com.taobao.accs.data.Message;
import com.taobao.accs.data.g;
import com.taobao.accs.net.j;
import com.taobao.accs.ut.monitor.NetPerformanceMonitor;
import com.taobao.accs.utl.AccsLogger;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.accs.utl.AppMonitorAdapter;
import com.taobao.accs.utl.BaseMonitor;
import com.taobao.accs.utl.UtilityImpl;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes5.dex */
public class ACCSManagerImpl implements IACCSManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public com.taobao.accs.net.b f17949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f17950b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f17951c = false;
    private final String d;
    private final ILog e;

    public ACCSManagerImpl(Context context, String str) {
        Context applicationContext = context.getApplicationContext();
        GlobalClientInfo.f17913a = applicationContext;
        this.f17949a = new j(applicationContext, 1, str);
        this.d = str;
        this.e = AccsLogger.getLogger("ACCSMgrImpl_" + this.f17949a.m);
        ThreadPoolExecutorFactory.getScheduledExecutor().schedule(new a(this, str, context), 64L, TimeUnit.MILLISECONDS);
    }

    @Override // com.taobao.accs.IACCSManager
    public void bindApp(Context context, String str, String str2, IAppReceiver iAppReceiver) {
        bindApp(context, str, "accs", str2, iAppReceiver);
    }

    @Override // com.taobao.accs.IACCSManager
    public void bindService(Context context, String str) {
        this.e.i("bindService", Constants.KEY_SERVICE_ID, str);
        if (a(context)) {
            a(context, 5, str, (String) null);
            return;
        }
        Intent intentA = a(context, 5);
        String strI = this.f17949a.i();
        if (TextUtils.isEmpty(strI)) {
            this.e.e("appKey null");
            return;
        }
        intentA.putExtra(Constants.KEY_APP_KEY, strI);
        intentA.putExtra(Constants.KEY_SERVICE_ID, str);
        if (AdapterUtilityImpl.isTargetProcess(context)) {
            Message messageB = Message.b(this.f17949a, intentA);
            if (messageB.e() != null) {
                messageB.e().setDataId(messageB.q);
                messageB.e().setMsgType(3);
                NetPerformanceMonitor netPerformanceMonitorE = messageB.e();
                URL url = messageB.f;
                netPerformanceMonitorE.setHost(url != null ? url.toString() : "");
            }
            a(context, messageB, 5, false);
        } else {
            this.e.w("bindService not target process, ignored");
        }
        this.f17949a.b(context.getApplicationContext());
    }

    @Override // com.taobao.accs.IACCSManager
    public void bindUser(Context context, String str) {
        bindUser(context, str, false);
    }

    @Override // com.taobao.accs.IACCSManager
    public boolean cancel(Context context, String str) {
        return this.f17949a.a(str);
    }

    @Override // com.taobao.accs.IACCSManager
    public void cleanLocalBindInfo() {
        this.f17949a.j().a();
    }

    @Override // com.taobao.accs.IACCSManager
    public void clearLoginInfo(Context context) {
        GlobalClientInfo.getInstance(context).clearLoginInfoImpl();
    }

    @Override // com.taobao.accs.IACCSManager
    public void disconnect() {
        this.f17949a.n();
    }

    @Override // com.taobao.accs.IACCSManager
    public void forceDisableService(Context context) {
    }

    @Override // com.taobao.accs.IACCSManager
    public void forceEnableService(Context context) {
    }

    @Override // com.taobao.accs.IACCSManager
    public Map<String, Boolean> forceReConnectChannel() throws Exception {
        SessionCenter.getInstance(this.f17949a.i.getAppKey()).forceRecreateAccsSession();
        return getChannelState();
    }

    @Override // com.taobao.accs.IACCSManager
    public Map<String, Boolean> getChannelState() throws Exception {
        String strB = this.f17949a.b((String) null);
        HashMap map = new HashMap();
        map.put(strB, Boolean.FALSE);
        if (SessionCenter.getInstance(this.f17949a.i.getAppKey()).getThrowsException(strB, 60000L) != null) {
            map.put(strB, Boolean.TRUE);
        }
        this.e.i("getChannelState", map);
        return map;
    }

    @Override // com.taobao.accs.IACCSManager
    public int getLastConnectErrorCode() {
        return this.f17949a.m();
    }

    @Override // com.taobao.accs.IACCSManager
    public String getUserUnit() {
        return null;
    }

    @Override // com.taobao.accs.IACCSManager
    public boolean isChannelError(int i) {
        return AccsErrorCode.isChannelError(i);
    }

    @Override // com.taobao.accs.IACCSManager
    public boolean isConnected() {
        return this.f17949a.l();
    }

    @Override // com.taobao.accs.IACCSManager
    public boolean isNetworkReachable(Context context) {
        return UtilityImpl.g(context);
    }

    @Override // com.taobao.accs.IACCSManager
    public void reconnect() {
        this.f17949a.o();
    }

    @Override // com.taobao.accs.IACCSManager
    public void registerDataListener(Context context, String str, AccsAbstractDataListener accsAbstractDataListener) {
        GlobalClientInfo.getInstance(context).registerListener(str, accsAbstractDataListener);
    }

    @Override // com.taobao.accs.IACCSManager
    public void registerService(Context context, String str, String str2) {
        GlobalClientInfo.getInstance(context).registerService(str, str2);
    }

    @Override // com.taobao.accs.IACCSManager
    public void reset() {
        this.f17949a.p();
        try {
            SharedPreferences.Editor editorEdit = GlobalClientInfo.f17913a.getSharedPreferences(Constants.SP_FILE_NAME, 0).edit();
            editorEdit.clear();
            editorEdit.apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
        com.taobao.accs.client.a.a().b(this.d);
        this.f17951c = false;
    }

    @Override // com.taobao.accs.IACCSManager
    public void sendBusinessAck(String str, String str2, String str3, short s, String str4, Map<Integer, String> map) {
        this.f17949a.a();
        this.f17949a.b(Message.a(this.f17949a, str, str2, str3, true, s, str4, map), true);
    }

    @Override // com.taobao.accs.IACCSManager
    public String sendData(Context context, String str, String str2, byte[] bArr, String str3) {
        return sendData(context, str, str2, bArr, str3, null);
    }

    @Override // com.taobao.accs.IACCSManager
    public String sendPushResponse(Context context, ACCSManager.AccsRequest accsRequest, TaoBaseService.ExtraInfo extraInfo) {
        try {
            if (context == null || accsRequest == null) {
                this.e.e("sendPushResponse input null", context, accsRequest, MediationConstant.KEY_EXTRA_INFO, extraInfo);
                AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, "", "1", "sendPushResponse null");
                return null;
            }
            AppMonitorAdapter.commitAlarmSuccess("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, "push response total");
            if (TextUtils.isEmpty(this.f17949a.i())) {
                AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, accsRequest.serviceId, "1", "sendPushResponse appkey null");
                this.e.e("sendPushResponse appkey null", "dataid", accsRequest.dataId);
                return null;
            }
            if (TextUtils.isEmpty(accsRequest.dataId)) {
                synchronized (ACCSManagerImpl.class) {
                    this.f17950b++;
                    accsRequest.dataId = this.f17950b + "";
                }
            }
            if (extraInfo == null) {
                extraInfo = new TaoBaseService.ExtraInfo();
            }
            accsRequest.host = null;
            String packageName = context.getPackageName();
            extraInfo.fromPackage = packageName;
            this.e.i("sendPushResponse", Constants.KEY_HOST, extraInfo.fromHost, "pkg", packageName, Constants.KEY_DATA_ID, accsRequest.dataId);
            if (context.getPackageName().equals(extraInfo.fromPackage) && AdapterUtilityImpl.isTargetProcess(context)) {
                sendRequest(context, accsRequest, context.getPackageName(), true);
            }
        } catch (Throwable th) {
            AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, accsRequest.serviceId, "1", "push response " + th.toString());
            this.e.e("sendPushResponse", Constants.KEY_DATA_ID, accsRequest.dataId, th);
        }
        return null;
    }

    @Override // com.taobao.accs.IACCSManager
    public String sendRequest(Context context, String str, String str2, byte[] bArr, String str3, String str4) {
        return sendRequest(context, str, str2, bArr, str3, str4, null);
    }

    @Override // com.taobao.accs.IACCSManager
    public void setLoginInfo(Context context, ILoginInfo iLoginInfo) {
        GlobalClientInfo.getInstance(context).setLoginInfoImpl(this.f17949a.m, iLoginInfo);
    }

    @Override // com.taobao.accs.IACCSManager
    @Deprecated
    public void setMode(Context context, int i) {
        ACCSClient.setEnvironment(context, i);
    }

    @Override // com.taobao.accs.IACCSManager
    public void setProxy(Context context, String str, int i) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(Constants.SP_FILE_NAME, 0).edit();
        if (!TextUtils.isEmpty(str)) {
            editorEdit.putString(Constants.KEY_PROXY_HOST, str);
        }
        editorEdit.putInt(Constants.KEY_PROXY_PORT, i);
        editorEdit.apply();
    }

    @Override // com.taobao.accs.IACCSManager
    public void startInAppConnection(Context context, String str, String str2, IAppReceiver iAppReceiver) {
        startInAppConnection(context, str, null, str2, iAppReceiver);
    }

    @Override // com.taobao.accs.IACCSManager
    public void unRegisterDataListener(Context context, String str) {
        GlobalClientInfo.getInstance(context).unregisterListener(str);
    }

    @Override // com.taobao.accs.IACCSManager
    public void unRegisterService(Context context, String str) {
        GlobalClientInfo.getInstance(context).unRegisterService(str);
    }

    @Override // com.taobao.accs.IACCSManager
    public void unbindApp(Context context) {
        this.e.i("unbindApp");
        this.f17951c = false;
        if (a(context)) {
            a(context, 2, (String) null, (String) null);
            return;
        }
        Intent intentA = a(context, 2);
        if (AdapterUtilityImpl.isTargetProcess(context)) {
            a(context, Message.a(this.f17949a, intentA), 2, false);
        }
    }

    @Override // com.taobao.accs.IACCSManager
    public void unbindService(Context context, String str) {
        this.e.i("unbindService", Constants.KEY_SERVICE_ID, str);
        if (a(context)) {
            a(context, 6, str, (String) null);
            return;
        }
        Intent intentA = a(context, 6);
        String strI = this.f17949a.i();
        if (TextUtils.isEmpty(strI)) {
            this.e.e("appKey null");
            return;
        }
        intentA.putExtra(Constants.KEY_APP_KEY, strI);
        intentA.putExtra(Constants.KEY_SERVICE_ID, str);
        if (AdapterUtilityImpl.isTargetProcess(context)) {
            a(context, Message.c(this.f17949a, intentA), 6, false);
        } else {
            this.e.w("unbindService not target process, ignored");
        }
    }

    @Override // com.taobao.accs.IACCSManager
    public void unbindUser(Context context) {
        this.e.i("unBindUse");
        if (a(context)) {
            a(context, 4, (String) null, (String) null);
            return;
        }
        Intent intentA = a(context, 4);
        String strI = this.f17949a.i();
        if (TextUtils.isEmpty(strI)) {
            this.e.e("appKey null");
            return;
        }
        intentA.putExtra(Constants.KEY_APP_KEY, strI);
        if (AdapterUtilityImpl.isTargetProcess(context)) {
            a(context, Message.e(this.f17949a, intentA), 4, false);
        } else {
            this.e.w("unBindUser not target process, ignored");
        }
    }

    @Override // com.taobao.accs.IACCSManager
    public void updateConfig(AccsClientConfig accsClientConfig) {
        com.taobao.accs.net.b bVar = this.f17949a;
        if (bVar instanceof j) {
            ((j) bVar).a(accsClientConfig);
        }
    }

    @Override // com.taobao.accs.IACCSManager
    public void bindApp(Context context, String str, String str2, String str3, IAppReceiver iAppReceiver) {
        if (context == null) {
            return;
        }
        this.f17951c = true;
        this.e.d("bindApp", Constants.KEY_APP_KEY, str);
        Message messageA = Message.a(context.getPackageName(), 1);
        if (this.f17949a.k() && TextUtils.isEmpty(this.f17949a.i.getAppSecret())) {
            this.e.w("isSecurityOff and null secret");
            this.f17949a.a(messageA, AccsErrorCode.APPSECRET_NULL);
            return;
        }
        if (TextUtils.isEmpty(str)) {
            this.e.w("appKey is null");
            this.f17949a.a(messageA, AccsErrorCode.APPKEY_NULL);
            return;
        }
        com.taobao.accs.net.b bVar = this.f17949a;
        bVar.f17983a = str3;
        bVar.f17984b = str;
        bVar.i.getAppSecret();
        UtilityImpl.e(context, str);
        if (iAppReceiver != null) {
            com.taobao.accs.client.a.a().a(this.d, com.taobao.accs.utl.c.a(iAppReceiver));
        }
        a(context, str, str3);
    }

    @Override // com.taobao.accs.IACCSManager
    public void bindUser(Context context, String str, boolean z) {
        try {
            this.e.i("bindUser", "userId", str, "force", Boolean.valueOf(z));
            if (a(context)) {
                a(context, 3, (String) null, (String) null);
                return;
            }
            Intent intentA = a(context, 3);
            String strI = this.f17949a.i();
            if (TextUtils.isEmpty(strI)) {
                this.e.e("appkey null");
                return;
            }
            if (UtilityImpl.c(context) || z) {
                this.e.d("force bind user");
                intentA.putExtra(Constants.KEY_FOUCE_BIND, true);
                z = true;
            }
            intentA.putExtra(Constants.KEY_APP_KEY, strI);
            intentA.putExtra(Constants.KEY_USER_ID, str);
            if (AdapterUtilityImpl.isTargetProcess(context)) {
                Message messageD = Message.d(this.f17949a, intentA);
                if (messageD.e() != null) {
                    messageD.e().setDataId(messageD.q);
                    messageD.e().setMsgType(2);
                    NetPerformanceMonitor netPerformanceMonitorE = messageD.e();
                    URL url = messageD.f;
                    netPerformanceMonitorE.setHost(url != null ? url.toString() : "");
                }
                a(context, messageD, 3, z);
            } else {
                this.e.w("bindUser not target process, ignored");
            }
            this.f17949a.b(context.getApplicationContext());
        } catch (Throwable th) {
            this.e.e("bindUser", th);
        }
    }

    @Override // com.taobao.accs.IACCSManager
    public String sendData(Context context, String str, String str2, byte[] bArr, String str3, String str4) {
        return sendData(context, str, str2, bArr, str3, str4, null);
    }

    @Override // com.taobao.accs.IACCSManager
    public String sendRequest(Context context, String str, String str2, byte[] bArr, String str3, String str4, URL url) {
        return sendRequest(context, new ACCSManager.AccsRequest(str, str2, bArr, str3, str4, url, null));
    }

    @Override // com.taobao.accs.IACCSManager
    public void startInAppConnection(Context context, String str, String str2, String str3, IAppReceiver iAppReceiver) {
        if (iAppReceiver != null) {
            com.taobao.accs.client.a.a().a(this.d, com.taobao.accs.utl.c.a(iAppReceiver));
        }
        if (!AdapterUtilityImpl.isTargetProcess(context)) {
            this.e.w("inapp only init in target process!");
            return;
        }
        this.e.i("startInAppConnection", str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (!TextUtils.equals(this.f17949a.i(), str)) {
            com.taobao.accs.net.b bVar = this.f17949a;
            bVar.f17983a = str3;
            bVar.f17984b = str;
            bVar.i.getAppSecret();
            UtilityImpl.e(context, str);
        }
        this.f17949a.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(Context context, String str, String str2) {
        Intent intentA = a(context, 1);
        try {
            String str3 = GlobalClientInfo.getInstance(context).getPackageInfo().versionName;
            boolean z = UtilityImpl.c(context) || UtilityImpl.utdidChanged(Constants.SP_FILE_NAME, context);
            if (z) {
                this.e.d("force bindApp");
                intentA.putExtra(Constants.KEY_FOUCE_BIND, true);
            }
            intentA.putExtra(Constants.KEY_APP_KEY, str);
            intentA.putExtra(Constants.KEY_TTID, str2);
            intentA.putExtra("appVersion", str3);
            intentA.putExtra("app_sercet", this.f17949a.i.getAppSecret());
            if (AdapterUtilityImpl.isTargetProcess(context)) {
                Message messageA = Message.a(this.f17949a, context, intentA);
                if (messageA.e() != null) {
                    messageA.e().setDataId(messageA.q);
                    messageA.e().setMsgType(1);
                    NetPerformanceMonitor netPerformanceMonitorE = messageA.e();
                    URL url = messageA.f;
                    netPerformanceMonitorE.setHost(url != null ? url.toString() : "");
                }
                a(context, messageA, 1, z);
            } else {
                this.e.w("bindApp only allow in target process");
            }
            this.f17949a.b(context.getApplicationContext());
        } catch (Throwable th) {
            this.e.e("bindApp exception", th);
        }
    }

    @Override // com.taobao.accs.IACCSManager
    public String sendData(Context context, String str, String str2, byte[] bArr, String str3, String str4, URL url) {
        return sendData(context, new ACCSManager.AccsRequest(str, str2, bArr, str3, str4, url, null));
    }

    @Override // com.taobao.accs.IACCSManager
    public String sendRequest(Context context, ACCSManager.AccsRequest accsRequest, String str, boolean z) {
        try {
            if (accsRequest == null) {
                this.e.e("sendRequest request null");
                AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, null, "1", "request null");
                return null;
            }
            if (!AdapterUtilityImpl.isTargetProcess(context)) {
                this.e.e("sendRequest not in target process");
                return null;
            }
            if (TextUtils.isEmpty(accsRequest.dataId)) {
                synchronized (ACCSManagerImpl.class) {
                    this.f17950b++;
                    accsRequest.dataId = this.f17950b + "";
                }
            }
            if (TextUtils.isEmpty(this.f17949a.i())) {
                AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, accsRequest.serviceId, "1", "request appkey null");
                this.e.e("sendRequest appkey null", Constants.KEY_DATA_ID, accsRequest.dataId);
                return null;
            }
            this.f17949a.a();
            if (str == null) {
                str = context.getPackageName();
            }
            Message messageA = Message.a(this.f17949a, context, str, Constants.TARGET_SERVICE_PRE, accsRequest, z);
            if (messageA.e() != null) {
                messageA.e().onSend();
            }
            this.f17949a.b(messageA, true);
        } catch (Throwable th) {
            if (accsRequest != null) {
                AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, accsRequest.serviceId, "1", "request " + th.toString());
                this.e.e("sendRequest", Constants.KEY_DATA_ID, accsRequest.dataId, th);
            }
        }
        return accsRequest.dataId;
    }

    @Override // com.taobao.accs.IACCSManager
    public String sendData(Context context, ACCSManager.AccsRequest accsRequest) {
        try {
            if (!AdapterUtilityImpl.isTargetProcess(context)) {
                this.e.e("sendData not in target process");
                return null;
            }
            if (accsRequest == null) {
                AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, "", "1", "data null");
                this.e.e("sendData dataInfo null");
                return null;
            }
            if (TextUtils.isEmpty(accsRequest.dataId)) {
                synchronized (ACCSManagerImpl.class) {
                    this.f17950b++;
                    accsRequest.dataId = this.f17950b + "";
                }
            }
            if (TextUtils.isEmpty(this.f17949a.i())) {
                AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, accsRequest.serviceId, "1", "data appkey null");
                this.e.e("sendData appkey null", Constants.KEY_DATA_ID, accsRequest.dataId);
                return null;
            }
            this.f17949a.a();
            Message messageA = Message.a(this.f17949a, context, context.getPackageName(), accsRequest);
            if (messageA.e() != null) {
                messageA.e().onSend();
            }
            this.f17949a.b(messageA, true);
        } catch (Throwable th) {
            AppMonitorAdapter.commitAlarmFail("accs", BaseMonitor.ALARM_POINT_REQ_ERROR, accsRequest.serviceId, "1", "data " + th.toString());
            this.e.e("sendData", Constants.KEY_DATA_ID, accsRequest.dataId, th);
        }
        return accsRequest.dataId;
    }

    private void a(Context context, Message message, int i, boolean z) {
        boolean z2;
        this.f17949a.a();
        if (message == null) {
            this.e.e("message is null");
            this.f17949a.a(Message.a(context.getPackageName(), i), AccsErrorCode.PARAMETER_ERROR);
            return;
        }
        if (i != 1) {
            if (i == 2 && this.f17949a.j().e(message.f())) {
                this.e.i("unbind app, already unbind");
                this.f17949a.a(message, AccsErrorCode.SUCCESS);
                z2 = false;
            }
            z2 = true;
        } else {
            String strF = message.f();
            if (this.f17949a.j().d(strF) && !z) {
                this.e.i("bind app from cache");
                AccsState.getInstance().a(this.d, AccsState.BIND_APP_FROM_CACHE, Boolean.TRUE);
                this.f17949a.a(message, AccsErrorCode.SUCCESS);
            } else if (!this.f17949a.j().f(strF) || z) {
                this.f17949a.j().c(strF);
                z2 = true;
            }
            z2 = false;
        }
        if (z2) {
            this.e.i("sendControlMessage", "command", Integer.valueOf(i));
            this.f17949a.b(message, true);
        }
    }

    @Override // com.taobao.accs.IACCSManager
    public String sendRequest(Context context, ACCSManager.AccsRequest accsRequest) {
        return sendRequest(context, accsRequest, null, true);
    }

    private boolean a(Context context) {
        com.taobao.accs.net.b bVar = this.f17949a;
        return bVar == null || !bVar.j().d(context.getPackageName());
    }

    private Intent a(Context context, int i) {
        Intent intent = new Intent();
        intent.setAction(Constants.ACTION_COMMAND);
        intent.setClassName(context.getPackageName(), AdapterUtilityImpl.channelService);
        intent.putExtra(Constants.KEY_PACKAGE_NAME, context.getPackageName());
        intent.putExtra("command", i);
        intent.putExtra(Constants.KEY_APP_KEY, this.f17949a.f17984b);
        intent.putExtra(Constants.KEY_CONFIG_TAG, this.d);
        return intent;
    }

    private void a(Context context, int i, String str, String str2) {
        ErrorCode errorCode;
        Intent intent = new Intent(Constants.ACTION_RECEIVE);
        intent.setPackage(context.getPackageName());
        intent.putExtra("command", i);
        intent.putExtra(Constants.KEY_SERVICE_ID, str);
        intent.putExtra(Constants.KEY_DATA_ID, str2);
        intent.putExtra(Constants.KEY_APP_KEY, this.f17949a.f17984b);
        intent.putExtra(Constants.KEY_CONFIG_TAG, this.d);
        if (i == 2) {
            errorCode = AccsErrorCode.SUCCESS;
        } else {
            errorCode = AccsErrorCode.APP_NOT_BIND;
        }
        intent.putExtra(Constants.KEY_ERROR_OBJ, errorCode);
        g.a(context, intent);
    }
}
