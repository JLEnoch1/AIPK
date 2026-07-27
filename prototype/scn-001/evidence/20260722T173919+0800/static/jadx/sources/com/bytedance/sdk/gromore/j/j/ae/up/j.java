package com.bytedance.sdk.gromore.j.j.ae.up;

import android.app.Activity;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import com.bytedance.msdk.cw.r.vl;
import com.bytedance.sdk.gromore.j.j.up.r;
import com.bytedance.sdk.openadsdk.TTRewardVideoAd;
import com.bytedance.sdk.openadsdk.i.cw.xt.az;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.bytedance.sdk.openadsdk.mediation.manager.j.xt.j.m;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class j extends az {
    private com.bytedance.sdk.openadsdk.a.j.xt.j.j cw;
    private vl j;
    private com.bytedance.sdk.openadsdk.a.j.xt.j.j xt;

    public j(vl vlVar) {
        this.j = vlVar;
        m();
    }

    private void m() {
        vl vlVar = this.j;
        if (vlVar == null) {
            return;
        }
        vlVar.j(new com.bytedance.msdk.api.r.j.tl.j() { // from class: com.bytedance.sdk.gromore.j.j.ae.up.j.1
            @Override // com.bytedance.msdk.api.r.j.tl.j
            public void cw() {
                if (j.this.xt != null) {
                    j.this.xt.cw();
                }
            }

            @Override // com.bytedance.msdk.api.r.j.tl.j
            public void i_() {
                if (j.this.xt != null) {
                    j.this.xt.j();
                }
            }

            @Override // com.bytedance.msdk.api.r.j.tl.j
            public void j(com.bytedance.msdk.api.cw.j jVar) {
                j jVar2 = j.this;
                jVar2.j(jVar, jVar2.xt, "CSJMRewardAd normal");
            }

            @Override // com.bytedance.msdk.api.r.j.tl.j
            public void j(com.bytedance.msdk.api.j jVar) {
            }

            @Override // com.bytedance.msdk.api.r.j.tl.j
            public void j_() {
                if (j.this.xt != null) {
                    j.this.xt.xt();
                }
            }

            @Override // com.bytedance.msdk.api.r.j.tl.j
            public void m() {
                if (j.this.xt != null) {
                    j.this.xt.m();
                }
            }

            @Override // com.bytedance.msdk.api.r.j.tl.j
            public void r() {
                if (j.this.xt != null) {
                    j.this.xt.r();
                }
            }

            @Override // com.bytedance.msdk.api.r.j.tl.j
            public void up() {
                if (j.this.xt != null) {
                    j.this.xt.up();
                }
            }
        });
        this.j.xt(new com.bytedance.msdk.api.r.j.tl.j() { // from class: com.bytedance.sdk.gromore.j.j.ae.up.j.2
            @Override // com.bytedance.msdk.api.r.j.tl.j
            public void cw() {
                if (j.this.cw != null) {
                    j.this.cw.cw();
                }
            }

            @Override // com.bytedance.msdk.api.r.j.tl.j
            public void i_() {
                if (j.this.cw != null) {
                    j.this.cw.j();
                }
            }

            @Override // com.bytedance.msdk.api.r.j.tl.j
            public void j(com.bytedance.msdk.api.cw.j jVar) {
                j jVar2 = j.this;
                jVar2.j(jVar, jVar2.cw, "CSJMRewardAd play again");
            }

            @Override // com.bytedance.msdk.api.r.j.tl.j
            public void j(com.bytedance.msdk.api.j jVar) {
            }

            @Override // com.bytedance.msdk.api.r.j.tl.j
            public void j_() {
                if (j.this.cw != null) {
                    j.this.cw.xt();
                }
            }

            @Override // com.bytedance.msdk.api.r.j.tl.j
            public void m() {
                if (j.this.cw != null) {
                    j.this.cw.m();
                }
            }

            @Override // com.bytedance.msdk.api.r.j.tl.j
            public void r() {
                if (j.this.cw != null) {
                    j.this.cw.r();
                }
            }

            @Override // com.bytedance.msdk.api.r.j.tl.j
            public void up() {
                if (j.this.cw != null) {
                    j.this.cw.up();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.az
    public int cw() {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.tl
    public void j(Double d) {
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.tl
    public void j(Double d, String str, String str2) {
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.az
    public long r() {
        return LocationRequestCompat.PASSIVE_INTERVAL;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.az
    public m up() {
        return new com.bytedance.sdk.gromore.j.j.up.j(new xt(this.j));
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.tl
    public void xt(Double d) {
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.az
    public void xt(com.bytedance.sdk.openadsdk.a.j.xt.j.j jVar) {
        this.cw = jVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(com.bytedance.msdk.api.cw.j jVar, com.bytedance.sdk.openadsdk.a.j.xt.j.j jVar2, String str) {
        Bundle bundle;
        String str2;
        r.j(jVar, str);
        if (jVar2 == null || jVar == null) {
            return;
        }
        boolean zJ = jVar.j();
        float fXt = jVar.xt();
        String strCw = jVar.cw();
        Map<String, Object> mapR = jVar.r();
        if (mapR == null) {
            mapR = new HashMap<>();
        }
        Object obj = mapR.get(MediationConstant.KEY_REWARD_TYPE);
        int iIntValue = 0;
        int iIntValue2 = obj instanceof Integer ? ((Integer) obj).intValue() : 0;
        Object obj2 = mapR.get(MediationConstant.KEY_EXTRA_INFO);
        if (obj2 instanceof Bundle) {
            bundle = (Bundle) obj2;
        } else {
            bundle = new Bundle();
        }
        bundle.putString(TTRewardVideoAd.REWARD_EXTRA_KEY_REWARD_NAME, strCw);
        bundle.putFloat(TTRewardVideoAd.REWARD_EXTRA_KEY_REWARD_AMOUNT, fXt);
        Object obj3 = mapR.get(MediationConstant.KEY_IS_GROMORE_SERVER_SIDE_VERIFY);
        if (obj3 instanceof Boolean) {
            bundle.putBoolean(MediationConstant.KEY_IS_GROMORE_SERVER_SIDE_VERIFY, ((Boolean) obj3).booleanValue());
        }
        Object obj4 = mapR.get("transId");
        if (obj4 instanceof String) {
            bundle.putString("transId", (String) obj4);
        }
        Object obj5 = mapR.get(MediationConstant.KEY_REASON);
        if (obj5 instanceof Integer) {
            bundle.putInt(MediationConstant.KEY_REASON, ((Integer) obj5).intValue());
        }
        Object obj6 = mapR.get("gromoreExtra");
        if (obj6 instanceof String) {
            bundle.putString("gromoreExtra", (String) obj6);
        }
        Object obj7 = mapR.get("errorCode");
        if (obj7 instanceof Integer) {
            Integer num = (Integer) obj7;
            iIntValue = num.intValue();
            bundle.putInt("errorCode", num.intValue());
        }
        Object obj8 = mapR.get(MediationConstant.KEY_ERROR_MSG);
        if (obj8 instanceof String) {
            String str3 = (String) obj8;
            bundle.putString(MediationConstant.KEY_ERROR_MSG, str3);
            str2 = str3;
        } else {
            str2 = "";
        }
        Object obj9 = mapR.get(MediationConstant.KEY_ADN_NAME);
        if (obj9 instanceof String) {
            bundle.putString(MediationConstant.KEY_ADN_NAME, (String) obj9);
        }
        Object obj10 = mapR.get(MediationConstant.KEY_ECPM);
        if (obj10 instanceof String) {
            bundle.putString(MediationConstant.KEY_ECPM, (String) obj10);
        }
        jVar2.j(zJ, iIntValue2, bundle);
        if (com.bytedance.msdk.j.cw.xt.j("6.4.0.0")) {
            jVar2.j(zJ, (int) fXt, strCw != null ? strCw : "", iIntValue, str2);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.az
    public Map<String, Object> xt() {
        vl vlVar = this.j;
        if (vlVar != null) {
            return vlVar.w();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.az
    public void j(com.bytedance.sdk.openadsdk.a.j.xt.j.j jVar) {
        this.xt = jVar;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.az
    public void j(com.bytedance.sdk.openadsdk.a.j.xt.j.xt xtVar) {
        vl vlVar = this.j;
        if (vlVar != null) {
            vlVar.j(xtVar);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.az
    public void j(final com.bytedance.sdk.openadsdk.i.cw.j.cw cwVar) {
        vl vlVar = this.j;
        if (vlVar != null) {
            vlVar.j(new com.bytedance.msdk.api.r.j.xt() { // from class: com.bytedance.sdk.gromore.j.j.ae.up.j.3
                @Override // com.bytedance.msdk.api.r.j.xt
                public void j() {
                    com.bytedance.sdk.openadsdk.i.cw.j.cw cwVar2 = cwVar;
                    if (cwVar2 != null) {
                        cwVar2.j();
                    }
                }

                @Override // com.bytedance.msdk.api.r.j.xt
                public void xt() {
                }

                @Override // com.bytedance.msdk.api.r.j.xt
                public void xt(long j, long j2, @Nullable String str, @Nullable String str2) {
                    com.bytedance.sdk.openadsdk.i.cw.j.cw cwVar2 = cwVar;
                    if (cwVar2 != null) {
                        cwVar2.cw(j, j2, str, str2);
                    }
                }

                @Override // com.bytedance.msdk.api.r.j.xt
                public void j(long j, long j2, int i, int i2, @Nullable String str, @Nullable String str2) {
                    com.bytedance.sdk.openadsdk.i.cw.j.cw cwVar2 = cwVar;
                    if (cwVar2 != null) {
                        cwVar2.j(j, j2, str, str2);
                    }
                }

                @Override // com.bytedance.msdk.api.r.j.xt
                public void j(long j, long j2, @Nullable String str, @Nullable String str2) {
                    com.bytedance.sdk.openadsdk.i.cw.j.cw cwVar2 = cwVar;
                    if (cwVar2 != null) {
                        cwVar2.xt(j, j2, str, str2);
                    }
                }

                @Override // com.bytedance.msdk.api.r.j.xt
                public void j(long j, @Nullable String str, @Nullable String str2) {
                    com.bytedance.sdk.openadsdk.i.cw.j.cw cwVar2 = cwVar;
                    if (cwVar2 != null) {
                        cwVar2.j(j, str, str2);
                    }
                }

                @Override // com.bytedance.msdk.api.r.j.xt
                public void j(@Nullable String str, @Nullable String str2) {
                    com.bytedance.sdk.openadsdk.i.cw.j.cw cwVar2 = cwVar;
                    if (cwVar2 != null) {
                        cwVar2.j(str, str2);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.az
    public void j(Activity activity) {
        vl vlVar = this.j;
        if (vlVar != null) {
            vlVar.j(activity);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.az
    public void j(Activity activity, Object obj, String str) {
        vl vlVar = this.j;
        if (vlVar != null) {
            vlVar.j(activity, obj, str);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.az
    public int j() {
        vl vlVar = this.j;
        if (vlVar != null) {
            return vlVar.i();
        }
        return -1;
    }

    @Override // com.bytedance.sdk.openadsdk.i.cw.xt.tl
    public void j(com.bytedance.sdk.openadsdk.i.cw.j.xt xtVar) {
        vl vlVar = this.j;
        if (vlVar != null) {
            vlVar.j(xtVar);
        }
    }
}
