package com.netease.nimlib.push.net.lbs;

import android.os.Handler;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.netease.nim.highavailable.HighAvailableLBSCallback;
import com.netease.nim.highavailable.HighAvailableLBSLinkAddressCb;
import com.netease.nim.highavailable.HighAvailableLBSService;
import com.netease.nim.highavailable.HighAvailableNetworkCommunicator;
import com.netease.nim.highavailable.HighAvailableObject;
import com.netease.nim.highavailable.NativeHighAvailableGetLbsResponseCallback;
import com.netease.nim.highavailable.enums.HAvailableAuthState;
import com.netease.nimlib.k;
import com.netease.nimlib.n.j;
import com.netease.nimlib.n.l;
import com.netease.nimlib.n.q;
import com.netease.nimlib.o.p;
import com.netease.nimlib.push.g;
import com.netease.nimlib.push.h;
import com.netease.nimlib.push.net.d;
import com.netease.nimlib.sdk.StatusCode;
import com.netease.nimlib.sdk.util.NIMUtil;
import defpackage.aw4;
import defpackage.cv4;
import defpackage.gw4;
import defpackage.kw4;
import defpackage.mw4;
import defpackage.ow4;
import java.util.concurrent.Semaphore;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class c {
    private static final c h = new c();
    private static Semaphore j = new Semaphore(1);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private d f16024a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HighAvailableObject f16025b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HighAvailableLBSService f16026c;
    private d d;
    private String e;
    private volatile HighAvailableLBSService.HighAvailableLinkAddress f;
    private Handler g = com.netease.nimlib.c.b.a.c().a("lbs_handler");
    private NativeHighAvailableGetLbsResponseCallback i;

    private c() {
        String[] strArrF = f(o());
        String[] strArrA = a(f(n()));
        this.f16024a = new d("IM_LINK", strArrF, strArrA, 1);
        com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", "load cached LBS link address, links count=" + strArrF.length + ", def links count=" + strArrA.length);
        String[] strArrQ = q();
        this.d = new d("NOS_DL", strArrQ, null, 5);
        com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", "load cached nosdl address, links count=" + strArrQ.length);
    }

    private synchronized boolean m() {
        if (!com.netease.nimlib.c.n() && NIMUtil.isMainProcess(com.netease.nimlib.c.b())) {
            com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", "isInit, wrong process");
            return false;
        }
        com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", "isInit lbsService = " + this.f16026c);
        return this.f16026c != null;
    }

    private String n() {
        return g.e();
    }

    private String o() {
        return g.d();
    }

    private String p() {
        return g.c();
    }

    private String[] q() {
        return f(p());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void r() {
        b(this.f16026c.getLBSResponse(false));
    }

    public HighAvailableLBSService.HighAvailableLinkAddress c() {
        return this.f;
    }

    public String d() {
        return this.e;
    }

    public synchronized void e() {
        com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", "changeNosDL (sync)");
        if (h.k().e()) {
            com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", "change nosdl, current ServerData=" + this.d + ", move to next");
            if (!this.d.a()) {
                com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", "nosdl has used up!!!");
                f();
            }
        } else {
            com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", "cancel change nosdl, as APP is on background");
        }
    }

    public synchronized void f() {
        com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", "reset all, should fetch LBS... (sync)");
        g();
    }

    public void g() {
        b(new gw4(this));
    }

    public void h() {
        com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", "update LBS");
        b(new aw4(this));
    }

    public String[] i() {
        String[] strArrF = f(o());
        String[] strArrA = a(f(n()));
        String[] strArr = new String[strArrF.length + strArrA.length];
        for (int i = 0; i < strArrF.length; i++) {
            strArr[i] = strArrF[i];
        }
        for (int i2 = 0; i2 < strArrA.length; i2++) {
            strArr[strArrF.length + i2] = strArrA[i2];
        }
        return strArr;
    }

    public synchronized void j() {
        com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", "onNetworkAvailable (sync)");
        if (!m()) {
            com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", "onNetworkAvailable but not init");
            return;
        }
        HighAvailableNetworkCommunicator.ConnectionType connectionType = HighAvailableNetworkCommunicator.ConnectionType.CONNECTION_UNKNOWN;
        if (p.f(com.netease.nimlib.c.b())) {
            connectionType = HighAvailableNetworkCommunicator.ConnectionType.CONNECTION_WIFI;
        } else if (p.e(com.netease.nimlib.c.b())) {
            connectionType = HighAvailableNetworkCommunicator.ConnectionType.CONNECTION_XG;
        }
        this.f16025b.getHighAvailableNetworkCommunicator().notifyConnectionTypeChanged(connectionType);
    }

    public synchronized void k() {
        com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", "onNetworkUnavailable (sync)");
        if (m()) {
            this.f16025b.getHighAvailableNetworkCommunicator().notifyConnectionTypeChanged(HighAvailableNetworkCommunicator.ConnectionType.CONNECTION_NONE);
        } else {
            com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", "onNetworkUnavailable but not init");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(final com.netease.nimlib.c.a<Boolean> aVar) {
        com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", "start initPri");
        try {
            j.acquire();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        if (com.netease.nimlib.h.b.a().c() && this.f16026c != null) {
            com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", "initPri already init");
            j.release();
            if (aVar != null) {
                aVar.onCallback(Boolean.TRUE);
                return;
            }
            return;
        }
        if (HighAvailableObject.isLoadLibSuccess()) {
            com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", "start initLBSService");
            com.netease.nimlib.h.b.a().a(new HighAvailableLBSCallback() { // from class: com.netease.nimlib.push.net.lbs.c.3
                @Override // com.netease.nim.highavailable.HighAvailableLBSCallback
                public String getAccid() {
                    return TextUtils.isEmpty(com.netease.nimlib.d.f()) ? "" : com.netease.nimlib.d.f();
                }

                @Override // com.netease.nim.highavailable.HighAvailableLBSCallback
                public HAvailableAuthState getAuthState() {
                    StatusCode statusCodeC = k.c();
                    return (statusCodeC == StatusCode.LOGINED || statusCodeC == StatusCode.SYNCING) ? HAvailableAuthState.kAuthState_Logged : (statusCodeC == StatusCode.CONNECTING || statusCodeC == StatusCode.LOGINING || statusCodeC == StatusCode.NEED_CHANGE_LBS || statusCodeC == StatusCode.NEED_RECONNECT) ? HAvailableAuthState.kAuthState_Logging : HAvailableAuthState.kAuthState_UnLogin;
                }

                @Override // com.netease.nim.highavailable.HighAvailableLBSCallback
                public void onInitCallback(boolean z) {
                    com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", "onInitCallback: result = " + z);
                    c.this.f16025b = com.netease.nimlib.h.b.a().b();
                    c.this.f16026c = com.netease.nimlib.h.b.a().d();
                    c.j.release();
                    com.netease.nimlib.c.a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.onCallback(Boolean.valueOf(z));
                    }
                }

                @Override // com.netease.nim.highavailable.HighAvailableLBSCallback
                public void onRequestError(int i, String str, String str2, String str3, long j2, long j3) {
                    com.netease.nimlib.log.b.G("reportError: code = " + i + ", url = " + str + ", head = " + str2 + ", body = " + str3);
                    l.a().a(j.a().a(i, str, str3, d.b.MAIN));
                }

                @Override // com.netease.nim.highavailable.HighAvailableLBSCallback
                public void onSingleRequestTrackerReport(String str) {
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    try {
                        if (com.netease.nimlib.j.b()) {
                            q.a().b(new JSONObject(str));
                        } else {
                            JSONObject jSONObject = new JSONObject();
                            JSONObject jSONObject2 = new JSONObject(str);
                            jSONObject.put("eventKey", "nim_sdk_lbs_records");
                            jSONObject.put(NotificationCompat.CATEGORY_EVENT, jSONObject2);
                            com.netease.nimlib.ipc.e.b(jSONObject.toString());
                        }
                    } catch (Throwable th) {
                        com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", "onSingleRequestTrackerReport error", th);
                    }
                }

                @Override // com.netease.nim.highavailable.HighAvailableLBSCallback
                public void onUpdate(int i, String str) {
                    if (c.this.i != null) {
                        c.this.i.onGetLbsResponse(i, str);
                    }
                }
            });
            return;
        }
        com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", "initPri load lib failed");
        j.release();
        if (aVar != null) {
            aVar.onCallback(Boolean.FALSE);
        }
    }

    private void d(String str) {
        g.b(str);
    }

    public synchronized String b() {
        com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", "getNosdlAddress (sync)");
        return this.d.b();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        a(false);
    }

    private String[] f(String str) {
        JSONArray jSONArrayB;
        if (TextUtils.isEmpty(str) || (jSONArrayB = com.netease.nimlib.o.l.b(str)) == null) {
            return new String[0];
        }
        String[] strArr = new String[jSONArrayB.length()];
        for (int i = 0; i < jSONArrayB.length(); i++) {
            strArr[i] = com.netease.nimlib.o.l.b(jSONArrayB, i);
        }
        return strArr;
    }

    public static c a() {
        return h;
    }

    public void b(boolean z) {
        com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", "updateLBSEx");
        b(new cv4(this, z));
    }

    public void a(com.netease.nimlib.c.a<b> aVar) {
        com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", "getLinkAddress (sync)");
        j.a().a(d.b.MAIN);
        b(new mw4(this, aVar));
    }

    private void b(final com.netease.nimlib.c.a<Boolean> aVar) {
        com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", "start init");
        if (com.netease.nimlib.h.b.a().c() && this.f16026c != null) {
            com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", "already init");
            if (aVar != null) {
                aVar.onCallback(Boolean.TRUE);
                return;
            }
            return;
        }
        if (!HighAvailableObject.isLoadLibSuccess()) {
            com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", "init load lib failed");
            if (aVar != null) {
                aVar.onCallback(Boolean.FALSE);
                return;
            }
            return;
        }
        this.g.post(new Runnable() { // from class: com.netease.nimlib.push.net.lbs.c.2
            @Override // java.lang.Runnable
            public void run() {
                c.this.c((com.netease.nimlib.c.a<Boolean>) aVar);
            }
        });
    }

    private void e(String str) {
        g.a(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(com.netease.nimlib.c.a aVar, Boolean bool) {
        a(bool, (com.netease.nimlib.c.a<b>) aVar);
    }

    private void a(Boolean bool, final com.netease.nimlib.c.a<b> aVar) {
        if (bool != null && bool.booleanValue()) {
            a(com.netease.nimlib.c.d());
            a(false);
            final IPVersion iPVersionD = a.d();
            final IPVersion iPVersionE = a.e();
            this.f16026c.getLinkAddress(iPVersionE.toAddressFamily(), new HighAvailableLBSLinkAddressCb() { // from class: com.netease.nimlib.push.net.lbs.c.1
                @Override // com.netease.nim.highavailable.HighAvailableLBSLinkAddressCb
                public void onGetLinkAddressCallBack(HighAvailableLBSService.HighAvailableLinkAddress highAvailableLinkAddress) {
                    com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", "get link address: " + highAvailableLinkAddress);
                    c.this.f = highAvailableLinkAddress;
                    if (iPVersionD == IPVersion.IPV6_FIRST && iPVersionE == IPVersion.IPV6 && !com.netease.nimlib.net.a.c.b.a(highAvailableLinkAddress.getIp())) {
                        highAvailableLinkAddress.setIp(com.netease.nimlib.net.a.c.b.b(highAvailableLinkAddress.getIp()));
                    }
                    com.netease.nimlib.c.a aVar2 = aVar;
                    if (aVar2 != null) {
                        aVar2.onCallback(new b(c.this.f.getSn(), c.this.f.getIp(), c.this.f.getPort()));
                    }
                }
            });
            return;
        }
        if (this.f != null) {
            if (aVar != null) {
                aVar.onCallback(new b(this.f.getSn(), this.f.getIp(), this.f.getPort()));
                return;
            }
            return;
        }
        IPVersion iPVersionE2 = a.e();
        IPVersion iPVersion = IPVersion.IPV6;
        String strG = iPVersionE2 == iPVersion ? com.netease.nimlib.d.g.g() : com.netease.nimlib.d.g.e();
        if (aVar != null) {
            b bVar = new b(strG);
            this.f = new HighAvailableLBSService.HighAvailableLinkAddress(bVar.f16021a, bVar.f16022b, bVar.f16023c, (iPVersionE2 == iPVersion ? HighAvailableLBSService.AddressFamily.kIPV6 : HighAvailableLBSService.AddressFamily.kIPV4).ordinal());
            aVar.onCallback(bVar);
        }
    }

    private void c(String str) {
        g.c(str);
    }

    private void b(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str).getJSONObject("common");
                if (jSONObject == null) {
                    return;
                }
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("nosdls");
                String str2 = "";
                e(jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.toString() : "");
                this.d.a(a(jSONArrayOptJSONArray));
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("link");
                d(jSONArrayOptJSONArray2 != null ? jSONArrayOptJSONArray2.toString() : "");
                this.f16024a.a(a(jSONArrayOptJSONArray2));
                JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("link.default");
                c(jSONArrayOptJSONArray3 != null ? jSONArrayOptJSONArray3.toString() : "");
                this.f16024a.b(a(a(jSONArrayOptJSONArray3)));
                String[] strArrA = a(jSONObject.optJSONArray("turns"));
                if (strArrA != null && strArrA.length > 0) {
                    for (int i = 0; i < strArrA.length; i++) {
                        str2 = str2 + strArrA[i];
                        if (i != strArrA.length - 1) {
                            str2 = str2 + ";";
                        }
                    }
                    this.e = str2;
                    e.a().a(str2);
                }
                com.netease.nimlib.d.c.f().a(jSONObject.optJSONObject("c.aos"));
                com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", "update server address from LBS, links count=" + this.f16024a.d() + ", def links count=" + this.f16024a.c() + ", nosdl count=" + this.d.d());
                StringBuilder sb = new StringBuilder();
                sb.append("parse LBS json, origin content:");
                sb.append(str);
                com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", sb.toString());
                return;
            } catch (Exception e) {
                e.printStackTrace();
                com.netease.nimlib.log.c.b.a.f("MainLinkLbsPush", "parse LBS json error " + e.getMessage() + " origin content:" + str);
                return;
            }
        }
        com.netease.nimlib.log.c.b.a.f("MainLinkLbsPush", "get server address from LBS failed, get null");
    }

    public synchronized void a(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("fetch LBS ");
        sb.append(z ? "right now" : "in background (sync)");
        com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", sb.toString());
        if (m()) {
            if (z) {
                b(this.f16026c.getLBSResponse(false));
            } else {
                this.g.post(new Runnable() { // from class: nv4
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f24664a.r();
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        this.f16026c.update(a.a().toAddressFamily());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(boolean z, Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        this.f16026c.updateEx(a.e().toAddressFamily(), z);
    }

    public void a(NativeHighAvailableGetLbsResponseCallback nativeHighAvailableGetLbsResponseCallback) {
        com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", "reg update response");
        b(new kw4(this, nativeHighAvailableGetLbsResponseCallback));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(NativeHighAvailableGetLbsResponseCallback nativeHighAvailableGetLbsResponseCallback, Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        this.i = nativeHighAvailableGetLbsResponseCallback;
    }

    private String[] a(String[] strArr) {
        return (strArr == null || strArr.length == 0) ? new String[]{com.netease.nimlib.d.g.e()} : strArr;
    }

    private String[] a(JSONArray jSONArray) {
        if (jSONArray == null) {
            return null;
        }
        String[] strArr = new String[jSONArray.length()];
        for (int i = 0; i < jSONArray.length(); i++) {
            strArr[i] = jSONArray.optString(i);
        }
        return strArr;
    }

    public synchronized void a(b bVar) {
        com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", String.format("onConnected (sync) %s", bVar));
        if (bVar == null) {
            return;
        }
        b(new ow4(this, bVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(b bVar, Boolean bool) {
        if (bool == null || !bool.booleanValue()) {
            return;
        }
        this.f16026c.notifyAddressSucceed(bVar.f16021a);
    }

    public synchronized void a(String str) {
        com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", "updateAppKey (sync): " + str);
        if (TextUtils.isEmpty(str)) {
            com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", "updateAppKey but appKey is empty");
        } else if (!m()) {
            com.netease.nimlib.log.c.b.a.d("MainLinkLbsPush", "updateAppKey but not init");
        } else {
            this.f16025b.updateAppKey(str);
        }
    }
}
