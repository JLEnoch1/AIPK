package com.bytedance.msdk.core.admanager.reward;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import com.baidu.location.LocationConst;
import com.bytedance.component.sdk.annotation.DungeonFlag;
import com.bytedance.msdk.j.up.m;
import com.bytedance.msdk.tl.l;
import com.bytedance.msdk.tl.rn;
import com.bytedance.msdk.tl.ws;
import com.bytedance.msdk.tl.x;
import com.bytedance.msdk.xt.cw;
import com.bytedance.sdk.component.g.xt.r;
import com.bytedance.sdk.component.g.xt.up;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.api.plugin.PluginConstants;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.netease.nimlib.sdk.SDKOptions;
import com.umeng.analytics.pro.by;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;
import xyz.adscope.common.v2.persistent.db.IBaseDBOperator;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private com.bytedance.msdk.api.cw.j ae;
    private String av;
    private long az;
    private int cw;
    private xt i;
    private com.bytedance.msdk.api.j.xt jy;
    private cw ws;
    private int xt;
    private boolean r = false;
    private boolean up = false;
    private long m = -1;
    private boolean tl = false;
    private boolean g = false;
    private boolean oq = true;
    private int qv = -1;
    private String vl = "";
    AtomicInteger j = new AtomicInteger(1);

    /* JADX INFO: renamed from: com.bytedance.msdk.core.admanager.reward.j$3, reason: invalid class name */
    class AnonymousClass3 implements Runnable {
        AnonymousClass3() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (j.this.r) {
                com.bytedance.msdk.j.up.cw.j("GROMORE_SS_REWARD_VERIFY", "--==-- verify回调进来，已经destroy, 直接return");
                return;
            }
            j.this.tl = true;
            if (j.this.ae != null) {
                if (j.this.i == null || j.this.g) {
                    return;
                }
                com.bytedance.msdk.j.up.cw.j("GROMORE_SS_REWARD_VERIFY", "--==-- verify回调进来，已经有结果，直接给开发者回调");
                j.this.g = true;
                j.this.i.j(j.this.ae);
                return;
            }
            if (j.this.m == -1) {
                com.bytedance.msdk.j.up.cw.j("GROMORE_SS_REWARD_VERIFY", "--==-- verify回调进来，先进来发起请求");
                j.this.m = SystemClock.elapsedRealtime();
                if (j.this.oq) {
                    j.this.ae();
                } else {
                    com.bytedance.msdk.j.up.cw.j("GROMORE_SS_REWARD_VERIFY", "--==-- verify回调进来准备请求，但是不能重试");
                }
            } else if (SystemClock.elapsedRealtime() - j.this.m > 2000) {
                com.bytedance.msdk.j.up.cw.j("GROMORE_SS_REWARD_VERIFY", "--==-- verify回调进来，后进来但大于2s，发起请求");
                if (j.this.oq) {
                    j.this.ae();
                } else {
                    com.bytedance.msdk.j.up.cw.j("GROMORE_SS_REWARD_VERIFY", "--==-- verify回调进来准备请求，但是不能重试");
                }
            }
            m.j(new Runnable() { // from class: com.bytedance.msdk.core.admanager.reward.j.3.1
                @Override // java.lang.Runnable
                public void run() {
                    if (j.this.r) {
                        com.bytedance.msdk.j.up.cw.j("GROMORE_SS_REWARD_VERIFY", "--==-- verify回调兜底进来，已经destroy了, 直接return");
                        return;
                    }
                    if (j.this.i == null || j.this.g) {
                        return;
                    }
                    com.bytedance.msdk.j.up.cw.j("GROMORE_SS_REWARD_VERIFY", "--==-- verify回调兜底进来，给开发者verify回调");
                    j.this.g = true;
                    com.bytedance.msdk.api.cw.j jVar = new com.bytedance.msdk.api.cw.j() { // from class: com.bytedance.msdk.core.admanager.reward.j.3.1.1
                        @Override // com.bytedance.msdk.api.cw.j
                        public String cw() {
                            return j.this.jy != null ? j.this.jy.p() : "";
                        }

                        @Override // com.bytedance.msdk.api.cw.j
                        public boolean j() {
                            return false;
                        }

                        @Override // com.bytedance.msdk.api.cw.j
                        @DungeonFlag
                        public Map<String, Object> r() {
                            HashMap map = new HashMap();
                            map.put(MediationConstant.KEY_IS_GROMORE_SERVER_SIDE_VERIFY, Boolean.TRUE);
                            map.put("transId", j.this.av);
                            map.put(MediationConstant.KEY_REASON, 0);
                            map.put("gromoreExtra", (j.this.jy == null || j.this.jy.c() == null) ? "" : j.this.jy.c().get("gromoreExtra"));
                            map.put("errorCode", Integer.valueOf(j.this.qv));
                            map.put(MediationConstant.KEY_ERROR_MSG, j.this.vl);
                            com.bytedance.msdk.api.cw cwVarJ = ws.j(j.this.jy, j.this.ws, true);
                            map.put(MediationConstant.KEY_ADN_NAME, cwVarJ != null ? cwVarJ.vl() : "");
                            map.put(MediationConstant.KEY_ECPM, cwVarJ != null ? cwVarJ.jy() : "");
                            return map;
                        }

                        @Override // com.bytedance.msdk.api.cw.j
                        public float xt() {
                            if (j.this.jy != null) {
                                return j.this.jy.h();
                            }
                            return 0.0f;
                        }
                    };
                    xt xtVar = j.this.i;
                    if (j.this.ae != null) {
                        jVar = j.this.ae;
                    }
                    xtVar.j(jVar);
                }
            }, SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL);
        }
    }

    /* JADX INFO: renamed from: com.bytedance.msdk.core.admanager.reward.j$j, reason: collision with other inner class name */
    private class RunnableC0228j implements Runnable {
        private final int xt;

        RunnableC0228j(int i) {
            this.xt = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (j.this.ae != null || j.this.g || !j.this.oq || j.this.r || j.this.up) {
                return;
            }
            com.bytedance.msdk.j.up.cw.j("GROMORE_SS_REWARD_VERIFY", "--==-- ServerSide reward verify 进行第" + this.xt + "次重试请求");
            j.this.ae();
        }
    }

    public interface xt {
        void j(com.bytedance.msdk.api.cw.j jVar);
    }

    public j(String str) {
        com.bytedance.msdk.core.oq.xt xtVarJ;
        com.bytedance.msdk.core.ws.cw cwVarXt = com.bytedance.msdk.core.xt.xt();
        if (cwVarXt != null && (xtVarJ = cwVarXt.j(str, 7, 101)) != null) {
            this.xt = xtVarJ.n();
            this.cw = xtVarJ.nd();
        }
        if (this.xt < 0) {
            this.xt = by.f18323b;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @DungeonFlag
    public void ae() {
        up upVarXt = com.bytedance.msdk.r.xt.j().xt().xt();
        upVarXt.j(com.bytedance.msdk.core.cw.r());
        final long jCurrentTimeMillis = System.currentTimeMillis();
        String strTl = com.bytedance.msdk.core.j.qv().tl();
        if (!TextUtils.isEmpty(strTl)) {
            upVarXt.xt("X-Tt-Env", strTl);
            upVarXt.xt("x-use-ppe", "1");
        }
        upVarXt.xt("User-Agent", com.bytedance.msdk.xt.xt.j);
        final boolean z = !com.bytedance.msdk.core.xt.xt().cw();
        if (z) {
            upVarXt.xt("x-pglcypher", "4");
            upVarXt.j("application/octet-stream", rn.xt(j(true)));
        } else {
            upVarXt.cw(j(false));
        }
        upVarXt.j(new com.bytedance.sdk.component.g.j.j() { // from class: com.bytedance.msdk.core.admanager.reward.j.7
            @Override // com.bytedance.sdk.component.g.j.j
            public void j(r rVar, final com.bytedance.sdk.component.g.xt xtVar) {
                m.j(new Runnable() { // from class: com.bytedance.msdk.core.admanager.reward.j.7.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AnonymousClass7 anonymousClass7 = AnonymousClass7.this;
                        j.this.j(xtVar, z, jCurrentTimeMillis);
                    }
                });
            }

            @Override // com.bytedance.sdk.component.g.j.j
            public void j(r rVar, final IOException iOException) {
                m.j(new Runnable() { // from class: com.bytedance.msdk.core.admanager.reward.j.7.2
                    @Override // java.lang.Runnable
                    public void run() {
                        com.bytedance.msdk.j.up.cw.j("GROMORE_SS_REWARD_VERIFY", "--==-- ServerSide verify http error: " + iOException.toString());
                        j.this.j(-2, "request error" + iOException.getMessage(), z);
                    }
                });
            }
        });
    }

    private void m() {
        com.bytedance.msdk.j.up.cw.j("GROMORE_SS_REWARD_VERIFY", "--==-- showListen回调进来，开始计时");
        m.j(new Runnable() { // from class: com.bytedance.msdk.core.admanager.reward.j.6
            @Override // java.lang.Runnable
            public void run() {
                if (j.this.m != -1 || j.this.r || j.this.up) {
                    com.bytedance.msdk.j.up.cw.j("GROMORE_SS_REWARD_VERIFY", "--==-- showListen计时到时间，已经destroy，或者skip，或者比complete/verify回调还晚，直接return");
                    return;
                }
                com.bytedance.msdk.j.up.cw.j("GROMORE_SS_REWARD_VERIFY", "--==-- showListen计时到时间，发起请求");
                j.this.ae();
                m.j(j.this.new RunnableC0228j(1), SDKOptions.MIN_MSG_TYPING_EVENT_INTERVAL);
                m.j(j.this.new RunnableC0228j(2), 6000L);
                m.j(j.this.new RunnableC0228j(3), 9000L);
            }
        }, this.xt);
    }

    public void up() {
        m.j(new Runnable() { // from class: com.bytedance.msdk.core.admanager.reward.j.4
            @Override // java.lang.Runnable
            public void run() {
                if (j.this.r) {
                    com.bytedance.msdk.j.up.cw.j("GROMORE_SS_REWARD_VERIFY", "--==-- complete回调进来，已经destroy, 直接return");
                    return;
                }
                if (j.this.ae != null || j.this.g) {
                    StringBuilder sb = new StringBuilder("--==-- complete回调进来，已经有响应(");
                    sb.append(j.this.ae != null);
                    sb.append(")或已经给出开发者回调(");
                    sb.append(j.this.g);
                    sb.append("), 直接return");
                    com.bytedance.msdk.j.up.cw.j("GROMORE_SS_REWARD_VERIFY", sb.toString());
                    return;
                }
                if (j.this.m == -1) {
                    com.bytedance.msdk.j.up.cw.j("GROMORE_SS_REWARD_VERIFY", "--==-- complete回调进来，先进来发起请求");
                    j.this.m = SystemClock.elapsedRealtime();
                    if (j.this.oq) {
                        j.this.ae();
                        return;
                    } else {
                        com.bytedance.msdk.j.up.cw.j("GROMORE_SS_REWARD_VERIFY", "--==-- complete回调进来准备请求，但是不能重试");
                        return;
                    }
                }
                if (SystemClock.elapsedRealtime() - j.this.m > 2000) {
                    com.bytedance.msdk.j.up.cw.j("GROMORE_SS_REWARD_VERIFY", "--==-- complete回调进来，后进来但大于2s，发起请求");
                    if (j.this.oq) {
                        j.this.ae();
                    } else {
                        com.bytedance.msdk.j.up.cw.j("GROMORE_SS_REWARD_VERIFY", "--==-- complete回调进来准备请求，但是不能重试");
                    }
                }
            }
        });
    }

    public void cw() {
        m.j(new Runnable() { // from class: com.bytedance.msdk.core.admanager.reward.j.2
            @Override // java.lang.Runnable
            public void run() {
                j.this.r = true;
            }
        });
    }

    public void r() {
        m.j(new AnonymousClass3());
    }

    public void xt() {
        m.j(new Runnable() { // from class: com.bytedance.msdk.core.admanager.reward.j.1
            @Override // java.lang.Runnable
            public void run() {
                j.this.up = true;
            }
        });
    }

    public boolean j() {
        boolean z = this.cw == 1;
        com.bytedance.msdk.j.up.cw.j("GROMORE_SS_REWARD_VERIFY", "--==-- 判断是否开启了M服务端激励验证： ".concat(String.valueOf(z)));
        return z;
    }

    public void j(com.bytedance.msdk.api.j.xt xtVar, cw cwVar) {
        this.az = System.currentTimeMillis();
        this.jy = xtVar;
        this.ws = cwVar;
        m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    @DungeonFlag
    public void j(com.bytedance.sdk.component.g.xt xtVar, boolean z, long j) {
        JSONObject jSONObject;
        if (this.r) {
            return;
        }
        if (xtVar == null) {
            com.bytedance.msdk.j.up.cw.j("GROMORE_SS_REWARD_VERIFY", "--==-- ServerSide verify netResponse is null");
            j(-1, "response is null", z);
            return;
        }
        int iJ = xtVar.j();
        if (rn.j(xtVar)) {
            String strJ = rn.j(xtVar.oq());
            if (!TextUtils.isEmpty(strJ)) {
                try {
                    this.qv = AccessibilityNodeInfoCompat.EXTRA_DATA_TEXT_CHARACTER_LOCATION_ARG_MAX_LENGTH;
                    j(new JSONObject(strJ), z, j);
                    return;
                } catch (Throwable th) {
                    vl.j(th);
                    this.qv = 1;
                    j(-1, th.getMessage(), z);
                    return;
                }
            }
            com.bytedance.msdk.j.up.cw.j("GROMORE_SS_REWARD_VERIFY", "--==-- ServerSide verify data v4 is null");
            j(iJ, "data is empty", z);
            return;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(xtVar.r());
            int iOptInt = jSONObject2.optInt("cypher", -1);
            String strOptString = jSONObject2.optString("message");
            this.qv = jSONObject2.optInt("code");
            this.vl = jSONObject2.optString(IBaseDBOperator.ORDER_BY_DESC);
            int i = this.qv;
            if (i == 50001) {
                this.oq = true;
                com.bytedance.msdk.j.up.cw.j("GROMORE_SS_REWARD_VERIFY", "--==-- ServerSide verify code: 50001，请求媒体服务端失败，需要重试");
                j(this.qv, this.vl, z);
                return;
            }
            if (i != 0 && i != 20000) {
                this.oq = false;
                com.bytedance.msdk.j.up.cw.j("GROMORE_SS_REWARD_VERIFY", "--==-- ServerSide verify code: " + this.qv + ", msg: " + this.vl + "，不能再重试");
                j(this.qv, this.vl, z);
                return;
            }
            if (iOptInt >= 0 && !TextUtils.isEmpty(strOptString)) {
                JSONObject jSONObject3 = null;
                if (iOptInt == 2) {
                    String strJ2 = rn.j(strOptString);
                    if (!TextUtils.isEmpty(strJ2)) {
                        jSONObject = new JSONObject(strJ2);
                        jSONObject3 = jSONObject;
                    }
                } else if (iOptInt == 1) {
                    String strXt = com.bytedance.msdk.tl.j.xt(strOptString, com.bytedance.msdk.tl.xt.j());
                    if (!TextUtils.isEmpty(strXt)) {
                        jSONObject = new JSONObject(strXt);
                        jSONObject3 = jSONObject;
                    }
                } else if (iOptInt == 0) {
                    jSONObject3 = new JSONObject(strOptString);
                }
                j(jSONObject3, z, j);
                return;
            }
            com.bytedance.msdk.j.up.cw.j("GROMORE_SS_REWARD_VERIFY", "--==-- ServerSide verify cypher error or message is null");
            j(iJ, "message is null", z);
        } catch (Throwable th2) {
            j(-1, th2.getMessage(), z);
        }
    }

    @DungeonFlag
    private void j(JSONObject jSONObject, boolean z, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis() - j;
        if (jSONObject != null) {
            com.bytedance.msdk.j.up.cw.j("GROMORE_SS_REWARD_VERIFY", "--==-- data: " + jSONObject.toString());
            final boolean zOptBoolean = jSONObject.optBoolean("is_verify");
            final int iOptInt = jSONObject.optInt(MediationConstant.KEY_REASON);
            final String strOptString = jSONObject.optString(MediationConstant.REWARD_NAME);
            final int iOptInt2 = jSONObject.optInt(MediationConstant.REWARD_AMOUNT);
            this.ae = new com.bytedance.msdk.api.cw.j() { // from class: com.bytedance.msdk.core.admanager.reward.j.5
                @Override // com.bytedance.msdk.api.cw.j
                public String cw() {
                    return strOptString;
                }

                @Override // com.bytedance.msdk.api.cw.j
                public boolean j() {
                    return zOptBoolean;
                }

                @Override // com.bytedance.msdk.api.cw.j
                @DungeonFlag
                public Map<String, Object> r() {
                    HashMap map = new HashMap();
                    map.put(MediationConstant.KEY_IS_GROMORE_SERVER_SIDE_VERIFY, Boolean.TRUE);
                    map.put("transId", j.this.av);
                    map.put(MediationConstant.KEY_REASON, Integer.valueOf(iOptInt));
                    map.put("gromoreExtra", (j.this.jy == null || j.this.jy.c() == null) ? "" : j.this.jy.c().get("gromoreExtra"));
                    map.put("errorCode", Integer.valueOf(j.this.qv));
                    map.put(MediationConstant.KEY_ERROR_MSG, j.this.vl);
                    com.bytedance.msdk.api.cw cwVarJ = ws.j(j.this.jy, j.this.ws, true);
                    map.put(MediationConstant.KEY_ADN_NAME, cwVarJ != null ? cwVarJ.vl() : "");
                    map.put(MediationConstant.KEY_ECPM, cwVarJ != null ? cwVarJ.jy() : "");
                    return map;
                }

                @Override // com.bytedance.msdk.api.cw.j
                public float xt() {
                    return iOptInt2;
                }
            };
            if (this.tl && this.i != null && !this.g) {
                com.bytedance.msdk.j.up.cw.j("GROMORE_SS_REWARD_VERIFY", "--==-- verify接口请求回来，给开发者verify回调");
                this.g = true;
                this.i.j(this.ae);
            }
            j(z, jCurrentTimeMillis);
            return;
        }
        com.bytedance.msdk.j.up.cw.j("GROMORE_SS_REWARD_VERIFY", "--==-- ServerSide verify data is null");
        j(-1, "data is null", z);
    }

    private void j(boolean z, long j) {
        l.j(z ? "v4Enc_reward" : "v2Enc_reward", true, j, "");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i, String str, boolean z) {
        l.j(z ? "v4Enc_reward" : "v2Enc_reward", false, 0L, "code = " + i + "，msg = " + str);
    }

    @DungeonFlag
    private String j(boolean z) {
        String string;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("sdk_version", com.bytedance.msdk.xt.xt.xt());
            jSONObject.put(PluginConstants.KEY_PLUGIN_VERSION, com.bytedance.msdk.xt.xt.r());
            jSONObject.put("user_agent", com.bytedance.msdk.xt.xt.j);
            jSONObject.put("try_value", this.j.getAndIncrement());
            jSONObject.put("network", x.up());
            jSONObject.put("play_start_ts", this.az);
            jSONObject.put("play_end_ts", System.currentTimeMillis());
            com.bytedance.msdk.api.j.xt xtVar = this.jy;
            jSONObject.put("user_id", xtVar != null ? xtVar.gq() : "");
            if (TextUtils.isEmpty(this.av)) {
                string = UUID.randomUUID().toString();
                this.av = string;
            } else {
                string = this.av;
            }
            jSONObject.put("trans_id", string);
            com.bytedance.msdk.api.j.xt xtVar2 = this.jy;
            jSONObject.put(LocationConst.HDYawConst.KEY_HD_YAW_LINK_ID, xtVar2 != null ? xtVar2.j() : "");
            com.bytedance.msdk.api.j.xt xtVar3 = this.jy;
            jSONObject.put(MediationConstant.KEY_GM_PRIME_RIT, xtVar3 != null ? xtVar3.v() : "");
            cw cwVar = this.ws;
            jSONObject.put("adn_rit", cwVar != null ? cwVar.qa() : "");
            com.bytedance.msdk.api.j.xt xtVar4 = this.jy;
            jSONObject.put(MediationConstant.REWARD_NAME, xtVar4 != null ? xtVar4.p() : "");
            com.bytedance.msdk.api.j.xt xtVar5 = this.jy;
            jSONObject.put(MediationConstant.REWARD_AMOUNT, xtVar5 != null ? xtVar5.h() : 0);
            com.bytedance.msdk.api.j.xt xtVar6 = this.jy;
            jSONObject.put("media_extra", (xtVar6 == null || xtVar6.c() == null) ? "" : this.jy.c().get("gromoreExtra"));
            com.bytedance.msdk.api.j.xt xtVar7 = this.jy;
            if (xtVar7 != null && xtVar7.x() != null) {
                jSONObject.put("scenario_id", this.jy.x());
            }
            com.bytedance.msdk.api.cw cwVarJ = ws.j(this.jy, this.ws, true);
            jSONObject.put(MediationConstant.EXTRA_ADN_NAME, cwVarJ != null ? cwVarJ.vl() : "");
            jSONObject.put(MediationConstant.KEY_ECPM, cwVarJ != null ? cwVarJ.jy() : "");
        } catch (JSONException e) {
            vl.j(e);
        }
        if (z) {
            return jSONObject.toString();
        }
        return rn.j(jSONObject).toString();
    }

    public void j(xt xtVar) {
        this.i = xtVar;
    }
}
