package com.bykv.vk.component.ttvideo.mediakit.net;

import com.bykv.vk.component.ttvideo.mediakit.net.AVMDLNetClient;
import com.bytedance.sdk.component.xt.j.av;
import com.bytedance.sdk.component.xt.j.az;
import com.bytedance.sdk.component.xt.j.cw;
import com.bytedance.sdk.component.xt.j.i;
import com.bytedance.sdk.component.xt.j.oq;
import com.bytedance.sdk.component.xt.j.vl;
import com.bytedance.sdk.component.xt.j.ws;
import com.bytedance.sdk.component.xt.j.xt;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class AVMDLHTTPNetwork extends AVMDLNetClient {
    private static final int HTTP_TIME_OUT = 10;
    public static final oq JSON = oq.j("application/json");
    private static vl mClient;
    private xt mCall;

    @Override // com.bykv.vk.component.ttvideo.mediakit.net.AVMDLNetClient
    public void cancel() {
        xt xtVar = this.mCall;
        if (xtVar == null || xtVar.cw()) {
            return;
        }
        this.mCall.xt();
    }

    @Override // com.bykv.vk.component.ttvideo.mediakit.net.AVMDLNetClient
    public void startTask(String str, Map<String, String> map, final AVMDLNetClient.CompletionListener completionListener) {
        synchronized (AVMDLHTTPNetwork.class) {
            if (mClient == null) {
                vl.j jVarXt = new vl().xt();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                mClient = jVarXt.j(10L, timeUnit).cw(10L, timeUnit).xt(10L, timeUnit).j();
            }
        }
        ws.j jVarJ = new ws.j().j(str);
        if (map != null) {
            for (String str2 : map.keySet()) {
                jVarJ.j(str2, map.get(str2));
            }
        }
        xt xtVarJ = mClient.j(jVarJ.xt());
        this.mCall = xtVarJ;
        xtVarJ.j(new cw() { // from class: com.bykv.vk.component.ttvideo.mediakit.net.AVMDLHTTPNetwork.1
            @Override // com.bytedance.sdk.component.xt.j.cw
            public void onFailure(xt xtVar, IOException iOException) {
                completionListener.onCompletion(null, new Error(0, null, null, iOException.toString()));
            }

            @Override // com.bytedance.sdk.component.xt.j.cw
            public void onResponse(xt xtVar, av avVar) throws Throwable {
                i iVarM;
                Throwable th;
                JSONObject jSONObject;
                try {
                    iVarM = avVar.m();
                    try {
                        try {
                            jSONObject = new JSONObject(iVarM.xt());
                            e = null;
                        } catch (Throwable th2) {
                            th = th2;
                            if (iVarM != null) {
                                try {
                                    iVarM.close();
                                } catch (Exception unused) {
                                }
                            }
                            throw th;
                        }
                    } catch (Exception e) {
                        e = e;
                        com.bytedance.sdk.component.utils.vl.j(e);
                        jSONObject = null;
                    }
                    if (e == null && !avVar.r()) {
                        e = new Exception("http fail");
                        avVar.cw();
                    }
                    if (iVarM != null) {
                        try {
                            iVarM.close();
                        } catch (Exception unused2) {
                        }
                    }
                    if (e == null) {
                        completionListener.onCompletion(jSONObject, null);
                    } else {
                        completionListener.onCompletion(jSONObject, new Error(0, null, null, e.toString()));
                    }
                } catch (Throwable th3) {
                    iVarM = null;
                    th = th3;
                }
            }
        });
    }

    @Override // com.bykv.vk.component.ttvideo.mediakit.net.AVMDLNetClient
    public void startTask(String str, Map<String, String> map, JSONObject jSONObject, int i, final AVMDLNetClient.CompletionListener completionListener) {
        synchronized (AVMDLHTTPNetwork.class) {
            if (mClient == null) {
                vl.j jVarXt = new vl().xt();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                mClient = jVarXt.j(10L, timeUnit).cw(10L, timeUnit).xt(10L, timeUnit).j();
            }
        }
        ws.j jVarJ = new ws.j().j(str);
        if (map != null && map.size() > 0) {
            for (String str2 : map.keySet()) {
                jVarJ.xt(str2, map.get(str2));
            }
        }
        if (i == 1) {
            jVarJ.j(az.j(JSON, String.valueOf(jSONObject)));
        }
        xt xtVarJ = mClient.j(jVarJ.xt());
        this.mCall = xtVarJ;
        xtVarJ.j(new cw() { // from class: com.bykv.vk.component.ttvideo.mediakit.net.AVMDLHTTPNetwork.2
            @Override // com.bytedance.sdk.component.xt.j.cw
            public void onFailure(xt xtVar, IOException iOException) {
                completionListener.onCompletion(null, new Error(0, null, null, iOException.toString()));
            }

            @Override // com.bytedance.sdk.component.xt.j.cw
            public void onResponse(xt xtVar, av avVar) throws Throwable {
                i iVarM;
                Throwable th;
                String string;
                JSONObject jSONObject2;
                try {
                    iVarM = avVar.m();
                    try {
                        try {
                            jSONObject2 = new JSONObject(iVarM.xt());
                            string = null;
                        } catch (Throwable th2) {
                            th = th2;
                            if (iVarM != null) {
                                try {
                                    iVarM.close();
                                } catch (Exception unused) {
                                }
                            }
                            throw th;
                        }
                    } catch (Exception e) {
                        string = e.toString();
                        com.bytedance.sdk.component.utils.vl.j(e);
                        jSONObject2 = null;
                    }
                    if (!avVar.r()) {
                        string = avVar.up();
                        avVar.cw();
                    }
                    if (iVarM != null) {
                        try {
                            iVarM.close();
                        } catch (Exception unused2) {
                        }
                    }
                    if (string == null) {
                        completionListener.onCompletion(jSONObject2, null);
                    } else {
                        completionListener.onCompletion(jSONObject2, new Error(0, null, null, string));
                    }
                } catch (Throwable th3) {
                    iVarM = null;
                    th = th3;
                }
            }
        });
    }
}
