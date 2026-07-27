package com.bytedance.msdk.cw.cw.xt.j.xt;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import com.bytedance.sdk.openadsdk.core.gq;
import com.bytedance.sdk.openadsdk.i.cw.cw.xt;
import com.bytedance.sdk.openadsdk.i.cw.xt.az;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class qv extends xt {
    private com.bytedance.msdk.cw.m.xt.xt cw;
    private com.bytedance.msdk.api.j.xt xt;

    class j extends com.bytedance.msdk.xt.cw {
        com.bytedance.sdk.openadsdk.tj.j.xt.j.ae g = new AnonymousClass1(null);
        private Map<String, Object> jy;
        private az qv;
        private boolean vl;

        j(Map<String, Object> map) {
            this.jy = map;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: if, reason: not valid java name */
        public com.bytedance.msdk.api.r.j.tl.j m118if() {
            return (com.bytedance.msdk.api.r.j.tl.j) this.tl;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public com.bytedance.msdk.api.r.j.tl.j os() {
            return (com.bytedance.msdk.api.r.j.tl.j) this.ae;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean to() {
            return !"0.0".equals(qv.this.j(MediationConstant.ADN_PANGLE)) && "4.4.0.0".compareTo(qv.this.j(MediationConstant.ADN_PANGLE)) > 0;
        }

        @Override // com.bytedance.msdk.xt.cw
        public long ig() {
            az azVar = this.qv;
            if (azVar != null) {
                return com.bytedance.msdk.j.cw.xt.j(azVar.xt());
            }
            return 0L;
        }

        @Override // com.bytedance.msdk.xt.cw
        public boolean lx() {
            return true;
        }

        @Override // com.bytedance.msdk.xt.cw
        public boolean nd() {
            return this.vl;
        }

        @Override // com.bytedance.msdk.xt.cw
        public String o() {
            az azVar = this.qv;
            return azVar != null ? com.bytedance.msdk.j.cw.xt.cw(azVar.xt()) : "";
        }

        @Override // com.bytedance.msdk.xt.cw
        public long yb() {
            az azVar = this.qv;
            if (azVar != null) {
                return com.bytedance.msdk.j.cw.xt.xt(azVar.xt());
            }
            return 0L;
        }

        /* JADX INFO: renamed from: com.bytedance.msdk.cw.cw.xt.j.xt.qv$j$1, reason: invalid class name */
        class AnonymousClass1 extends com.bytedance.sdk.openadsdk.tj.j.xt.j.ae {
            AnonymousClass1(Function function) {
                super(function);
            }

            @Override // com.bytedance.sdk.openadsdk.tj.j.xt.j.ae
            public void j(int i, String str) {
                com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "pangle_reward_onError code:" + i + "  message:" + str);
                qv.this.j(new com.bytedance.msdk.api.j(i, str));
            }

            @Override // com.bytedance.sdk.openadsdk.tj.j.xt.j.ae
            public void xt(az azVar) {
                com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "pangle_reward_onRewardVideoCached 2");
                j jVar = j.this;
                qv.this.j(jVar, (com.bytedance.msdk.api.j) null);
            }

            @Override // com.bytedance.sdk.openadsdk.tj.j.xt.j.ae
            public void j(az azVar) {
                com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "pangle_reward_onRewardVideoAdLoad");
                if (azVar != null) {
                    j.this.qv = azVar;
                    j.this.ae(true);
                    j jVar = j.this;
                    jVar.vl(jVar.qv.j());
                    Map<String, Object> mapXt = j.this.qv.xt();
                    com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "PangleRewardLoader WaterfallPangleRewardLoader extraInfo :".concat(String.valueOf(mapXt)));
                    if (qv.this.cw.j() && mapXt != null) {
                        double dJ = com.bytedance.msdk.j.cw.xt.j(mapXt.get("price"));
                        com.bytedance.msdk.j.up.cw.j("TTMediationSDK_ECMP", com.bytedance.msdk.j.up.up.xt(qv.this.cw.xt(), qv.this.cw.vl()) + "pangle reward 返回的 cpm价格：" + dJ);
                        j jVar2 = j.this;
                        if (dJ <= 0.0d) {
                            dJ = 0.0d;
                        }
                        jVar2.j(dJ);
                    }
                    if (mapXt != null) {
                        j.this.r(mapXt);
                        Object obj = mapXt.get("materialMetaIsFromPreload");
                        if (obj instanceof Boolean) {
                            j.this.vl = ((Boolean) obj).booleanValue();
                            com.bytedance.msdk.j.up.cw.j(MediationConstant.TAG, "pangle 激励 返回的adnPreload：" + j.this.vl);
                        }
                    }
                    Function function = null;
                    j.this.qv.j(new com.bytedance.sdk.openadsdk.i.cw.j.cw(function) { // from class: com.bytedance.msdk.cw.cw.xt.j.xt.qv.j.1.1
                        @Override // com.bytedance.sdk.openadsdk.i.cw.j.cw
                        public void cw(long j, long j2, String str, String str2) {
                            if (((com.bytedance.msdk.xt.cw) j.this).cw != null) {
                                ((com.bytedance.msdk.xt.cw) j.this).cw.xt(j, j2, str, str2);
                            }
                        }

                        @Override // com.bytedance.sdk.openadsdk.i.cw.j.cw
                        public void j() {
                            if (((com.bytedance.msdk.xt.cw) j.this).cw != null) {
                                ((com.bytedance.msdk.xt.cw) j.this).cw.j();
                            }
                        }

                        @Override // com.bytedance.sdk.openadsdk.i.cw.j.cw
                        public void xt(long j, long j2, String str, String str2) {
                            if (((com.bytedance.msdk.xt.cw) j.this).cw != null) {
                                ((com.bytedance.msdk.xt.cw) j.this).cw.j(j, j2, str, str2);
                            }
                        }

                        @Override // com.bytedance.sdk.openadsdk.i.cw.j.cw
                        public void j(long j, long j2, String str, String str2) {
                            if (((com.bytedance.msdk.xt.cw) j.this).cw != null) {
                                ((com.bytedance.msdk.xt.cw) j.this).cw.j(j, j2, (int) (j != 0 ? j2 / j : 0L), -1, str, str2);
                            }
                        }

                        @Override // com.bytedance.sdk.openadsdk.i.cw.j.cw
                        public void j(long j, String str, String str2) {
                            if (((com.bytedance.msdk.xt.cw) j.this).cw != null) {
                                ((com.bytedance.msdk.xt.cw) j.this).cw.j(j, str, str2);
                            }
                        }

                        @Override // com.bytedance.sdk.openadsdk.i.cw.j.cw
                        public void j(String str, String str2) {
                            if (((com.bytedance.msdk.xt.cw) j.this).cw != null) {
                                ((com.bytedance.msdk.xt.cw) j.this).cw.j(str, str2);
                            }
                        }
                    });
                    j.this.qv.xt(new com.bytedance.sdk.openadsdk.a.j.xt.j.j(function) { // from class: com.bytedance.msdk.cw.cw.xt.j.xt.qv.j.1.2
                        @Override // com.bytedance.sdk.openadsdk.a.j.xt.j.j
                        public void cw() {
                            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "pangle_reward:onAdClose-----------2");
                            if (((com.bytedance.msdk.xt.cw) j.this).tl instanceof com.bytedance.msdk.api.r.j.tl.j) {
                                j.this.m118if().cw();
                            }
                        }

                        @Override // com.bytedance.sdk.openadsdk.a.j.xt.j.j
                        public void j() {
                            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "pangle_reward:onAdShow-----------2");
                            if (((com.bytedance.msdk.xt.cw) j.this).tl instanceof com.bytedance.msdk.api.r.j.tl.j) {
                                j.this.m118if().i_();
                            }
                        }

                        @Override // com.bytedance.sdk.openadsdk.a.j.xt.j.j
                        public void m() {
                            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "pangle_reward:onSkippedVideo-------------2");
                            if (((com.bytedance.msdk.xt.cw) j.this).tl instanceof com.bytedance.msdk.api.r.j.tl.j) {
                                j.this.m118if().m();
                            }
                        }

                        @Override // com.bytedance.sdk.openadsdk.a.j.xt.j.j
                        public void r() {
                            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "pangle_reward:onVideoComplete----------2");
                            if (((com.bytedance.msdk.xt.cw) j.this).tl instanceof com.bytedance.msdk.api.r.j.tl.j) {
                                j.this.m118if().r();
                            }
                        }

                        @Override // com.bytedance.sdk.openadsdk.a.j.xt.j.j
                        public void up() {
                            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "pangle_reward:onVideoError-----------2");
                            if (((com.bytedance.msdk.xt.cw) j.this).tl instanceof com.bytedance.msdk.api.r.j.tl.j) {
                                j.this.m118if().up();
                            }
                        }

                        @Override // com.bytedance.sdk.openadsdk.a.j.xt.j.j
                        public void xt() {
                            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "pangle_reward:onAdVideoBarClick---------2");
                            if (((com.bytedance.msdk.xt.cw) j.this).tl instanceof com.bytedance.msdk.api.r.j.tl.j) {
                                j.this.m118if().j_();
                            }
                        }

                        @Override // com.bytedance.sdk.openadsdk.a.j.xt.j.j
                        @Deprecated
                        public void j(final boolean z, final int i, final String str, final int i2, final String str2) {
                            if (j.this.to()) {
                                com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "pangle_reward:onRewardVerify-------------2");
                                if (((com.bytedance.msdk.xt.cw) j.this).tl instanceof com.bytedance.msdk.api.r.j.tl.j) {
                                    j.this.m118if().j(new com.bytedance.msdk.api.cw.j() { // from class: com.bytedance.msdk.cw.cw.xt.j.xt.qv.j.1.2.1
                                        @Override // com.bytedance.msdk.api.cw.j
                                        public String cw() {
                                            return !TextUtils.isEmpty(str) ? str : qv.this.xt != null ? qv.this.xt.p() : "";
                                        }

                                        @Override // com.bytedance.msdk.api.cw.j
                                        public boolean j() {
                                            return z;
                                        }

                                        @Override // com.bytedance.msdk.api.cw.j
                                        public Map<String, Object> r() {
                                            HashMap map = new HashMap();
                                            map.put("errorCode", Integer.valueOf(i2));
                                            map.put(MediationConstant.KEY_ERROR_MSG, str2);
                                            return map;
                                        }

                                        @Override // com.bytedance.msdk.api.cw.j
                                        public float xt() {
                                            int i3 = i;
                                            if (i3 >= 0) {
                                                return i3;
                                            }
                                            if (qv.this.xt != null) {
                                                return qv.this.xt.h();
                                            }
                                            return 0.0f;
                                        }
                                    });
                                }
                            }
                        }

                        @Override // com.bytedance.sdk.openadsdk.a.j.xt.j.j
                        public void j(final boolean z, final int i, final Bundle bundle) {
                            if (j.this.to()) {
                                return;
                            }
                            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "pangle_reward:onRewardArrived-------------2");
                            if (((com.bytedance.msdk.xt.cw) j.this).tl instanceof com.bytedance.msdk.api.r.j.tl.j) {
                                j.this.m118if().j(new com.bytedance.msdk.api.cw.j() { // from class: com.bytedance.msdk.cw.cw.xt.j.xt.qv.j.1.2.2
                                    @Override // com.bytedance.msdk.api.cw.j
                                    public String cw() {
                                        Bundle bundle2 = bundle;
                                        String string = bundle2 != null ? bundle2.getString(TTRewardVideoAd.REWARD_EXTRA_KEY_REWARD_NAME) : "";
                                        return !TextUtils.isEmpty(string) ? string : qv.this.xt != null ? qv.this.xt.p() : "";
                                    }

                                    @Override // com.bytedance.msdk.api.cw.j
                                    public boolean j() {
                                        return z;
                                    }

                                    @Override // com.bytedance.msdk.api.cw.j
                                    public Map<String, Object> r() {
                                        HashMap map = new HashMap();
                                        map.put(MediationConstant.KEY_EXTRA_INFO, bundle);
                                        map.put(MediationConstant.KEY_REWARD_TYPE, Integer.valueOf(i));
                                        return map;
                                    }

                                    @Override // com.bytedance.msdk.api.cw.j
                                    public float xt() {
                                        float f = bundle != null ? r0.getInt(TTRewardVideoAd.REWARD_EXTRA_KEY_REWARD_AMOUNT) : 0.0f;
                                        if (f >= 0.0f) {
                                            return f;
                                        }
                                        if (qv.this.xt != null) {
                                            return qv.this.xt.h();
                                        }
                                        return 0.0f;
                                    }
                                });
                            }
                        }
                    });
                    j.this.qv.j(new com.bytedance.sdk.openadsdk.a.j.xt.j.j(function) { // from class: com.bytedance.msdk.cw.cw.xt.j.xt.qv.j.1.3
                        @Override // com.bytedance.sdk.openadsdk.a.j.xt.j.j
                        public void cw() {
                            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "pangle_reward:onAdClose");
                            if (((com.bytedance.msdk.xt.cw) j.this).ae instanceof com.bytedance.msdk.api.r.j.tl.j) {
                                j.this.os().cw();
                            }
                        }

                        @Override // com.bytedance.sdk.openadsdk.a.j.xt.j.j
                        public void j() {
                            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "pangle_reward:onAdShow");
                            if (((com.bytedance.msdk.xt.cw) j.this).ae instanceof com.bytedance.msdk.api.r.j.tl.j) {
                                j.this.os().i_();
                            }
                        }

                        @Override // com.bytedance.sdk.openadsdk.a.j.xt.j.j
                        public void m() {
                            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "pangle_reward:onSkippedVideo");
                            if (((com.bytedance.msdk.xt.cw) j.this).ae instanceof com.bytedance.msdk.api.r.j.tl.j) {
                                j.this.os().m();
                            }
                        }

                        @Override // com.bytedance.sdk.openadsdk.a.j.xt.j.j
                        public void r() {
                            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "pangle_reward:onVideoComplete");
                            if (((com.bytedance.msdk.xt.cw) j.this).ae instanceof com.bytedance.msdk.api.r.j.tl.j) {
                                j.this.os().r();
                            }
                        }

                        @Override // com.bytedance.sdk.openadsdk.a.j.xt.j.j
                        public void up() {
                            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "pangle_reward:onVideoError");
                            if (((com.bytedance.msdk.xt.cw) j.this).ae instanceof com.bytedance.msdk.api.r.j.tl.j) {
                                j.this.os().up();
                            }
                        }

                        @Override // com.bytedance.sdk.openadsdk.a.j.xt.j.j
                        public void xt() {
                            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "pangle_reward:onAdVideoBarClick");
                            if (((com.bytedance.msdk.xt.cw) j.this).ae instanceof com.bytedance.msdk.api.r.j.tl.j) {
                                j.this.os().j_();
                            }
                        }

                        @Override // com.bytedance.sdk.openadsdk.a.j.xt.j.j
                        @Deprecated
                        public void j(final boolean z, final int i, final String str, final int i2, final String str2) {
                            if (j.this.to()) {
                                com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "pangle_reward:onRewardVerify-------------2");
                                if (((com.bytedance.msdk.xt.cw) j.this).ae instanceof com.bytedance.msdk.api.r.j.tl.j) {
                                    j.this.os().j(new com.bytedance.msdk.api.cw.j() { // from class: com.bytedance.msdk.cw.cw.xt.j.xt.qv.j.1.3.1
                                        @Override // com.bytedance.msdk.api.cw.j
                                        public String cw() {
                                            return !TextUtils.isEmpty(str) ? str : qv.this.xt != null ? qv.this.xt.p() : "";
                                        }

                                        @Override // com.bytedance.msdk.api.cw.j
                                        public boolean j() {
                                            return z;
                                        }

                                        @Override // com.bytedance.msdk.api.cw.j
                                        public Map<String, Object> r() {
                                            HashMap map = new HashMap();
                                            map.put("errorCode", Integer.valueOf(i2));
                                            map.put(MediationConstant.KEY_ERROR_MSG, str2);
                                            return map;
                                        }

                                        @Override // com.bytedance.msdk.api.cw.j
                                        public float xt() {
                                            int i3 = i;
                                            if (i3 >= 0) {
                                                return i3;
                                            }
                                            if (qv.this.xt != null) {
                                                return qv.this.xt.h();
                                            }
                                            return 0.0f;
                                        }
                                    });
                                }
                            }
                        }

                        @Override // com.bytedance.sdk.openadsdk.a.j.xt.j.j
                        public void j(final boolean z, final int i, final Bundle bundle) {
                            if (j.this.to()) {
                                return;
                            }
                            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "pangle_reward:onRewardArrived-------------2");
                            if (((com.bytedance.msdk.xt.cw) j.this).ae instanceof com.bytedance.msdk.api.r.j.tl.j) {
                                j.this.os().j(new com.bytedance.msdk.api.cw.j() { // from class: com.bytedance.msdk.cw.cw.xt.j.xt.qv.j.1.3.2
                                    @Override // com.bytedance.msdk.api.cw.j
                                    public String cw() {
                                        Bundle bundle2 = bundle;
                                        String string = bundle2 != null ? bundle2.getString(TTRewardVideoAd.REWARD_EXTRA_KEY_REWARD_NAME) : "";
                                        return !TextUtils.isEmpty(string) ? string : qv.this.xt != null ? qv.this.xt.p() : "";
                                    }

                                    @Override // com.bytedance.msdk.api.cw.j
                                    public boolean j() {
                                        return z;
                                    }

                                    @Override // com.bytedance.msdk.api.cw.j
                                    public Map<String, Object> r() {
                                        HashMap map = new HashMap();
                                        map.put(MediationConstant.KEY_EXTRA_INFO, bundle);
                                        map.put(MediationConstant.KEY_REWARD_TYPE, Integer.valueOf(i));
                                        return map;
                                    }

                                    @Override // com.bytedance.msdk.api.cw.j
                                    public float xt() {
                                        float f = bundle != null ? r0.getInt(TTRewardVideoAd.REWARD_EXTRA_KEY_REWARD_AMOUNT) : 0.0f;
                                        if (f >= 0.0f) {
                                            return f;
                                        }
                                        if (qv.this.xt != null) {
                                            return qv.this.xt.h();
                                        }
                                        return 0.0f;
                                    }
                                });
                            }
                        }
                    });
                    j jVar3 = j.this;
                    qv.this.j(jVar3);
                    return;
                }
                qv.this.j(new com.bytedance.msdk.api.j("请求成功，但无广告可用"));
            }

            @Override // com.bytedance.sdk.openadsdk.tj.j.xt.j.ae
            public void j() {
                com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "pangle_reward_onRewardVideoCached");
            }
        }

        @Override // com.bytedance.msdk.xt.cw
        public Integer m() {
            az azVar = this.qv;
            return (azVar == null || azVar.r() <= System.currentTimeMillis()) ? 3 : 2;
        }

        @Override // com.bytedance.msdk.xt.cw
        public Map<String, Object> p() {
            az azVar = this.qv;
            if (azVar != null) {
                cw(azVar.xt());
            }
            return super.p();
        }

        @Override // com.bytedance.msdk.xt.cw
        public boolean up() {
            return this.qv == null;
        }

        @Override // com.bytedance.msdk.xt.cw
        public void w() {
            az azVar = this.qv;
            if (azVar != null) {
                azVar.j((com.bytedance.sdk.openadsdk.i.cw.j.cw) null);
                this.qv.j((com.bytedance.sdk.openadsdk.a.j.xt.j.j) null);
                this.qv.j((com.bytedance.sdk.openadsdk.i.cw.j.xt) null);
                this.qv = null;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public void j(Context context) {
            String str;
            gq gqVarJ = qv.this.j(context);
            if (gqVarJ == null) {
                return;
            }
            Map<String, Object> mapC = qv.this.xt.c();
            if (mapC != null) {
                Object obj = mapC.get(MediationConstant.ADN_PANGLE);
                if (obj instanceof String) {
                    str = (String) obj;
                    if (TextUtils.isEmpty(str)) {
                        str = "";
                    }
                }
            }
            xt.j jVarJ = com.bytedance.msdk.j.cw.xt.j(qv.this.xt, qv.this.cw.vl(), qv.this.cw.av(), qv.this.cw.i(), qv.this.cw.ch(), false);
            jVarJ.m(qv.this.xt.gq()).up(str).oq(qv.this.xt.p()).tl(qv.this.xt.h()).j(1080).xt(1920).r(qv.this.xt.rn());
            gqVarJ.j(jVarJ.j(), this.g);
        }

        @Override // com.bytedance.msdk.xt.cw
        public void j(Activity activity, Object obj, String str) {
            az azVar = this.qv;
            if (azVar != null) {
                if (obj != null) {
                    azVar.j(activity, obj, str);
                } else {
                    azVar.j(activity);
                }
            }
        }

        @Override // com.bytedance.msdk.xt.cw
        public void j(Object obj) {
            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "PangleRewardLoader WaterfallPangleRewardLoader setRewardAdPlayAgainController rewardAdPlayAgainController:" + obj + "  mTTRewardVideoAd: " + this.qv);
            az azVar = this.qv;
            if (azVar == null || !(obj instanceof com.bytedance.sdk.openadsdk.a.j.xt.j.xt)) {
                return;
            }
            azVar.j((com.bytedance.sdk.openadsdk.a.j.xt.j.xt) obj);
        }

        @Override // com.bytedance.msdk.xt.cw
        public void j(com.bytedance.sdk.openadsdk.i.cw.j.xt xtVar) {
            com.bytedance.msdk.j.up.cw.r(MediationConstant.TAG, "PangleRewardLoader WaterfallPangleRewardLoader setAdInteractionListener pluginTTAdInteractionListener:" + xtVar + "  mTTRewardVideoAd: " + this.qv);
            az azVar = this.qv;
            if (azVar != null) {
                azVar.j(xtVar);
            }
        }
    }

    public qv(com.bytedance.msdk.cw.j.xt xtVar) {
        super(xtVar);
    }

    public void cw() {
        j(new com.bytedance.msdk.api.j("load ad fail adSlot is null"));
    }

    @Override // com.bytedance.msdk.cw.cw.xt.j.xt
    public void xt(Context context, com.bytedance.msdk.cw.m.xt.xt xtVar, com.bytedance.msdk.api.j.xt xtVar2, Map<String, Object> map) {
        this.xt = xtVar2;
        this.cw = xtVar;
        if (xtVar2 == null) {
            cw();
        } else {
            new j(map).j(context != null ? context.getApplicationContext() : com.bytedance.msdk.core.xt.getContext());
        }
    }
}
