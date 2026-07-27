package org.android.agoo.control;

import com.taobao.accs.ACCSManager;
import com.taobao.accs.IACCSManager;
import com.taobao.accs.base.TaoBaseService;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.AdapterUtilityImpl;
import com.taobao.accs.utl.UTMini;
import java.util.HashMap;
import org.android.agoo.common.AgooConstants;
import org.android.agoo.common.Config;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
class m implements Runnable {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    final /* synthetic */ String f24954a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f24955b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    final /* synthetic */ String f24956c;
    final /* synthetic */ String d;
    final /* synthetic */ boolean e;
    final /* synthetic */ NotifManager f;

    m(NotifManager notifManager, String str, String str2, String str3, String str4, boolean z) {
        this.f = notifManager;
        this.f24954a = str;
        this.f24955b = str2;
        this.f24956c = str3;
        this.d = str4;
        this.e = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            HashMap map = new HashMap();
            String str = this.f24954a;
            if (str != null) {
                map.put("sdkVer", str);
            }
            map.put("thirdTokenType", this.f24955b);
            map.put("token", this.f24956c);
            map.put("appkey", Config.b(NotifManager.mContext));
            map.put("utdid", AdapterUtilityImpl.getDeviceId(NotifManager.mContext));
            String str2 = this.d;
            if (str2 != null) {
                map.put("vendorSdkVersion", str2);
            }
            ALog.d("NotifManager", "report,utdid=" + AdapterUtilityImpl.getDeviceId(NotifManager.mContext) + ",regId=" + this.f24956c + ",type=" + this.f24955b + " sdkVer=" + this.f24954a + " thirdVer=" + this.d, new Object[0]);
            ACCSManager.AccsRequest accsRequest = new ACCSManager.AccsRequest(null, "agooTokenReport", new JSONObject(map).toString().getBytes("UTF-8"), null, null, null, null);
            IACCSManager accsInstance = ACCSManager.getAccsInstance(NotifManager.mContext, Config.b(NotifManager.mContext), Config.d(NotifManager.mContext));
            String strSendData = this.e ? accsInstance.sendData(NotifManager.mContext, accsRequest) : accsInstance.sendPushResponse(NotifManager.mContext, accsRequest, new TaoBaseService.ExtraInfo());
            if (ALog.isPrintLog(ALog.Level.D)) {
                ALog.i("NotifManager", "reportThirdPushToken,dataId=" + strSendData + ",regId=" + this.f24956c + ",type=" + this.f24955b, new Object[0]);
            }
        } catch (Throwable th) {
            UTMini.getInstance().commitEvent(AgooConstants.AGOO_EVENT_ID, "reportThirdPushToken", AdapterUtilityImpl.getDeviceId(NotifManager.mContext), th.toString());
            if (ALog.isPrintLog(ALog.Level.E)) {
                ALog.e("NotifManager", "[report] is error", th, new Object[0]);
            }
        }
    }
}
