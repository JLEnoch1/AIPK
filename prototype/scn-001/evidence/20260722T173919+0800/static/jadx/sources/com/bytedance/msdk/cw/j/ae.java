package com.bytedance.msdk.cw.j;

import android.app.Activity;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.msdk.api.r.j.ae.oq;
import com.bytedance.sdk.component.utils.kt;
import com.bytedance.sdk.openadsdk.i.cw.xt.vl;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class ae extends r {
    private com.bytedance.sdk.openadsdk.kt.j.xt.j.j qv;
    private com.bytedance.msdk.cw.cw.xt.j.cw vl;

    public ae(com.bytedance.msdk.cw.m.xt.j jVar, com.bytedance.msdk.cw.cw.xt.j.cw cwVar) {
        super(jVar);
        this.vl = cwVar;
    }

    private void xt(@NonNull Activity activity, @NonNull ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, oq oqVar, List<View> list4) {
        if (((r) this).g != null) {
            ((r) this).g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8159).j(Void.class).j(20033, activity).j(8067, viewGroup).j(8068, list).j(8069, list2).j(8070, list3).j(8071, oq.j(oqVar)).j(8053, list4).xt());
        }
    }

    @Override // com.bytedance.msdk.xt.cw
    public String ae() {
        if (((r) this).g == null) {
            return super.ae();
        }
        Object objApply = ((r) this).g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8163).j(String.class).xt());
        return objApply instanceof String ? objApply.toString() : "";
    }

    @Override // com.bytedance.msdk.xt.cw
    public void cw() {
        if (((r) this).g != null) {
            ((r) this).g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(6093).j(Void.class).xt());
        }
    }

    @Override // com.bytedance.msdk.xt.cw
    public int el() {
        if (((r) this).g == null) {
            return super.el();
        }
        Object objApply = ((r) this).g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8161).j(Integer.class).xt());
        if (objApply instanceof Integer) {
            return ((Integer) objApply).intValue();
        }
        return 0;
    }

    @Override // com.bytedance.msdk.xt.cw
    public View g() {
        if (((r) this).g == null) {
            return super.g();
        }
        Object objApply = ((r) this).g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(6081).j(View.class).xt());
        if (objApply instanceof View) {
            return (View) objApply;
        }
        return null;
    }

    @Override // com.bytedance.msdk.xt.cw
    public int hu() {
        if (((r) this).g == null) {
            return super.el();
        }
        Object objApply = ((r) this).g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8162).j(Integer.class).xt());
        if (objApply instanceof Integer) {
            return ((Integer) objApply).intValue();
        }
        return 0;
    }

    @Override // com.bytedance.msdk.xt.cw
    public double hw() {
        if (((r) this).g == null) {
            return super.hw();
        }
        Object objApply = ((r) this).g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8268).j(Double.class).xt());
        if (objApply instanceof Double) {
            return ((Double) objApply).doubleValue();
        }
        return 0.0d;
    }

    @Override // com.bytedance.msdk.cw.j.r
    public <T> T j(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        com.bytedance.msdk.api.r.j.cw.j jVar;
        com.bytedance.msdk.api.r.j.cw.j jVar2;
        if (i == 8130) {
            if (om() == 5) {
                if (rh() == 5) {
                    com.bytedance.msdk.api.r.j.cw.j jVar3 = this.m;
                    if (jVar3 != null) {
                        jVar3.j(null);
                    }
                } else {
                    com.bytedance.msdk.api.r.j.ae.xt xtVar = this.j;
                    if (xtVar != null) {
                        xtVar.j(null);
                    }
                }
            } else if (om() == 9 && (jVar2 = this.m) != null) {
                jVar2.j(null);
            }
        } else if (i == 8113) {
            if (om() == 5) {
                if (rh() == 5) {
                    com.bytedance.msdk.api.r.j.cw.j jVar4 = this.m;
                    if (jVar4 != null) {
                        jVar4.j();
                    }
                } else {
                    com.bytedance.msdk.api.r.j.ae.xt xtVar2 = this.j;
                    if (xtVar2 != null) {
                        xtVar2.j();
                    }
                }
            } else if (om() == 9 && (jVar = this.m) != null) {
                jVar.j();
            }
        } else if (i == 8131) {
            if (this.vl != null) {
                this.vl.j(this, pluginValueSet.stringValue(8036));
            }
        } else if (i == 8132) {
            com.bytedance.msdk.cw.m.xt.j jVar5 = ((r) this).oq;
            if (jVar5 != null) {
                com.bytedance.msdk.core.xt.j.j(jVar5.xt());
            }
            if (this.qv != null) {
                this.qv.j(pluginValueSet.intValue(8038), pluginValueSet.stringValue(8039), false);
            }
        } else if (i == 8133) {
            float fFloatValue = pluginValueSet.floatValue(8040);
            float fFloatValue2 = pluginValueSet.floatValue(8041);
            if (om() == 5) {
                if (rh() == 5) {
                    com.bytedance.msdk.api.r.j.cw.j jVar6 = this.m;
                    if (jVar6 instanceof com.bytedance.msdk.api.r.j.cw.r) {
                        ((com.bytedance.msdk.api.r.j.cw.r) jVar6).j(fFloatValue, fFloatValue2);
                    }
                } else {
                    com.bytedance.msdk.api.r.j.ae.xt xtVar3 = this.j;
                    if (xtVar3 instanceof com.bytedance.msdk.api.r.j.ae.m) {
                        ((com.bytedance.msdk.api.r.j.ae.m) xtVar3).j(fFloatValue, fFloatValue2);
                    }
                }
            } else if (om() == 9) {
                com.bytedance.msdk.api.r.j.cw.j jVar7 = this.m;
                if (jVar7 instanceof com.bytedance.msdk.api.r.j.cw.r) {
                    ((com.bytedance.msdk.api.r.j.cw.r) jVar7).j(fFloatValue, fFloatValue2);
                }
            }
        } else if (i == 8134) {
            int iIntValue = pluginValueSet.intValue(8014);
            String strStringValue = pluginValueSet.stringValue(8015);
            View view = (View) pluginValueSet.objectValue(8042, View.class);
            if (om() == 5) {
                if (rh() == 5) {
                    com.bytedance.msdk.api.r.j.cw.j jVar8 = this.m;
                    if (jVar8 instanceof com.bytedance.msdk.api.r.j.cw.r) {
                        ((com.bytedance.msdk.api.r.j.cw.r) jVar8).j(view, strStringValue, iIntValue);
                    }
                } else {
                    com.bytedance.msdk.api.r.j.ae.xt xtVar4 = this.j;
                    if (xtVar4 instanceof com.bytedance.msdk.api.r.j.ae.m) {
                        ((com.bytedance.msdk.api.r.j.ae.m) xtVar4).j(view, strStringValue, iIntValue);
                    }
                }
            } else if (om() == 9) {
                com.bytedance.msdk.api.r.j.cw.j jVar9 = this.m;
                if (jVar9 instanceof com.bytedance.msdk.api.r.j.cw.r) {
                    ((com.bytedance.msdk.api.r.j.cw.r) jVar9).j(view, strStringValue, iIntValue);
                }
            }
        } else if (i == 8140) {
            String strStringValue2 = pluginValueSet.stringValue(8045);
            String strStringValue3 = pluginValueSet.stringValue(8046);
            int iIntValue2 = pluginValueSet.intValue(8047);
            String strStringValue4 = pluginValueSet.stringValue(8048);
            String strStringValue5 = pluginValueSet.stringValue(8049);
            String strStringValue6 = pluginValueSet.stringValue(8050);
            int iIntValue3 = pluginValueSet.intValue(8051);
            int iIntValue4 = pluginValueSet.intValue(8052);
            List<String> list = (List) pluginValueSet.objectValue(8053, List.class);
            String strStringValue7 = pluginValueSet.stringValue(8054);
            boolean zBooleanValue = pluginValueSet.booleanValue(8055);
            String strStringValue8 = pluginValueSet.stringValue(8056);
            String strStringValue9 = pluginValueSet.stringValue(8057);
            Object objObjectValue = pluginValueSet.objectValue(8036, Object.class);
            String strStringValue10 = pluginValueSet.stringValue(8058);
            double dDoubleValue = pluginValueSet.doubleValue(8016);
            boolean zBooleanValue2 = pluginValueSet.booleanValue(8033);
            int iIntValue5 = pluginValueSet.intValue(8060);
            String strStringValue11 = pluginValueSet.stringValue(8061);
            String strStringValue12 = pluginValueSet.stringValue(8061);
            long jLongValue = pluginValueSet.longValue(8078);
            String strStringValue13 = pluginValueSet.stringValue(8079);
            Map<String, String> map = (Map) pluginValueSet.objectValue(8427, Map.class);
            String strStringValue14 = pluginValueSet.stringValue(8080);
            String strStringValue15 = pluginValueSet.stringValue(8081);
            double dDoubleValue2 = pluginValueSet.doubleValue(8082);
            int iIntValue6 = pluginValueSet.intValue(8059);
            String strStringValue16 = pluginValueSet.stringValue(8551);
            String strStringValue17 = pluginValueSet.stringValue(8559);
            int iIntValue7 = pluginValueSet.intValue(8553);
            la(strStringValue2);
            gq(strStringValue3);
            kt(iIntValue2);
            a(strStringValue4);
            rn(strStringValue5);
            l(strStringValue6);
            mi(iIntValue3);
            w(iIntValue4);
            j(list);
            h(strStringValue7);
            tl(zBooleanValue);
            f(strStringValue8);
            v(strStringValue9);
            if (TextUtils.equals(ff(), MediationConstant.ADN_BAIDU)) {
                j(MediationConstant.BAIDU_DISLIKE_INFO, objObjectValue);
            }
            ws(strStringValue10);
            j(dDoubleValue);
            ae(zBooleanValue2);
            qv(iIntValue5);
            p(strStringValue11);
            tj(strStringValue12);
            xt(jLongValue);
            x(strStringValue13);
            up(map);
            ch(strStringValue14);
            s(strStringValue15);
            r(dDoubleValue2);
            vl(iIntValue6);
            vl(strStringValue16);
            oq(strStringValue17);
            xt(iIntValue7);
        } else {
            if (i == 8143) {
                return (T) Double.valueOf(t());
            }
            if (i == 8145) {
                com.bytedance.msdk.api.r.j.ae.tl tlVar = this.xt;
                if (tlVar != null) {
                    tlVar.xt();
                }
            } else if (i == 8146) {
                com.bytedance.msdk.api.r.j.ae.tl tlVar2 = this.xt;
                if (tlVar2 != null) {
                    tlVar2.cw();
                }
            } else if (i == 8118) {
                com.bytedance.msdk.api.r.j.ae.tl tlVar3 = this.xt;
                if (tlVar3 != null) {
                    tlVar3.up();
                }
            } else if (i == 8117) {
                int iIntValue8 = pluginValueSet.intValue(8014);
                String strStringValue18 = pluginValueSet.stringValue(8015);
                com.bytedance.msdk.api.r.j.ae.tl tlVar4 = this.xt;
                if (tlVar4 != null) {
                    tlVar4.j(new com.bytedance.msdk.api.j(iIntValue8, strStringValue18));
                }
            } else if (i == 8150) {
                com.bytedance.msdk.api.r.j.ae.tl tlVar5 = this.xt;
                if (tlVar5 != null) {
                    tlVar5.r();
                }
            } else if (i == 1025) {
                if (this.xt != null) {
                    this.xt.j(pluginValueSet.longValue(8072), pluginValueSet.longValue(8073));
                }
            } else if (i == 8152) {
                com.bytedance.msdk.api.r.j.xt xtVar5 = this.cw;
                if (xtVar5 != null) {
                    xtVar5.j();
                }
            } else if (i == 8153) {
                com.bytedance.msdk.api.r.j.xt xtVar6 = this.cw;
                if (xtVar6 != null) {
                    xtVar6.xt();
                }
            } else if (i == 8187) {
                if (this.cw != null) {
                    this.cw.j(pluginValueSet.longValue(8062), pluginValueSet.longValue(8063), pluginValueSet.intValue(8064), pluginValueSet.intValue(8065), "", "");
                }
            } else if (i == 8155) {
                if (this.cw != null) {
                    this.cw.j(pluginValueSet.longValue(8062), pluginValueSet.stringValue(8066), pluginValueSet.stringValue(8056));
                }
            } else if (i == 8156) {
                if (this.cw != null) {
                    this.cw.j(pluginValueSet.stringValue(8066), pluginValueSet.stringValue(8056));
                }
            } else if (i == 8157) {
                if (this.cw != null) {
                    this.cw.xt(pluginValueSet.longValue(8062), pluginValueSet.longValue(8063), pluginValueSet.stringValue(8066), pluginValueSet.stringValue(8056));
                }
            } else if (i == 8158) {
                if (this.cw != null) {
                    this.cw.j(pluginValueSet.longValue(8062), pluginValueSet.longValue(8063), pluginValueSet.stringValue(8066), pluginValueSet.stringValue(8056));
                }
            } else {
                if (i == 8160) {
                    return (T) Boolean.valueOf(uf());
                }
                if (i == 6069) {
                    return (T) Integer.valueOf(st());
                }
                if (i == 8185) {
                    com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar10 = this.qv;
                    if (jVar10 != null) {
                        jVar10.j();
                    }
                } else if (i == 8184) {
                    com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar11 = this.qv;
                    if (jVar11 != null) {
                        jVar11.xt();
                    }
                } else {
                    if (i == 8196) {
                        return (T) Boolean.valueOf(aq());
                    }
                    if (i == 8197) {
                        com.bytedance.msdk.api.r.j.r rVar = this.r;
                        if (rVar != null) {
                            rVar.j();
                        }
                    } else if (i == 8227) {
                        if (pluginValueSet != null) {
                            r((Map<String, Object>) pluginValueSet.objectValue(8075, Map.class));
                        }
                    } else if (i == 6107 && this.up != null) {
                        this.up.j(pluginValueSet.intValue(20055));
                    }
                }
            }
        }
        return (T) com.bytedance.msdk.core.av.j.j(cls);
    }

    @Override // com.bytedance.msdk.xt.cw
    public Bitmap ja() {
        if (TextUtils.equals(zz(), MediationConstant.ADN_GDT) && com.bytedance.msdk.core.j.j.up.j(MediationConstant.ADN_GDT)) {
            return kt.r(com.bytedance.msdk.core.xt.getContext(), "tt_adapter_gdt_logo");
        }
        if (TextUtils.equals(zz(), MediationConstant.ADN_KS) && com.bytedance.msdk.core.j.j.up.j(MediationConstant.ADN_KS)) {
            return kt.r(com.bytedance.msdk.core.xt.getContext(), "tt_adapter_ks_logo");
        }
        if (TextUtils.equals(zz(), MediationConstant.ADN_BAIDU) && com.bytedance.msdk.core.j.j.up.j(MediationConstant.ADN_BAIDU)) {
            return kt.r(com.bytedance.msdk.core.xt.getContext(), "tt_adapter_baidu_logo");
        }
        if (((r) this).g == null) {
            return super.ja();
        }
        Object objApply = ((r) this).g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8267).j(Bitmap.class).xt());
        if (objApply instanceof Bitmap) {
            return (Bitmap) objApply;
        }
        return null;
    }

    @Override // com.bytedance.msdk.xt.cw
    public boolean kt() {
        try {
            if (((r) this).g != null) {
                Object objApply = ((r) this).g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8135).j(Boolean.class).xt());
                if (objApply instanceof Boolean) {
                    return ((Boolean) objApply).booleanValue();
                }
                return false;
            }
        } catch (Exception unused) {
        }
        return super.kt();
    }

    @Override // com.bytedance.msdk.xt.cw
    public Integer m() {
        return com.bytedance.msdk.core.j.j.up.j(zz(), ((r) this).g);
    }

    @Override // com.bytedance.msdk.xt.cw
    public String o() {
        if (((r) this).g == null) {
            return super.o();
        }
        Object objApply = ((r) this).g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8147).j(String.class).xt());
        if (objApply instanceof String) {
            return objApply.toString();
        }
        return null;
    }

    @Override // com.bytedance.msdk.xt.cw
    public View oq() {
        if (((r) this).g == null) {
            return super.oq();
        }
        Object objApply = ((r) this).g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(6164).j(View.class).xt());
        if (objApply instanceof View) {
            return (View) objApply;
        }
        return null;
    }

    @Override // com.bytedance.msdk.xt.cw
    public void qv() {
        super.qv();
        if (((r) this).g != null) {
            ((r) this).g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(6083).j(Void.class).xt());
        }
    }

    @Override // com.bytedance.msdk.xt.cw
    public int r() {
        if (((r) this).g == null) {
            return super.r();
        }
        Object objApply = ((r) this).g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8193).j(Integer.class).xt());
        if (objApply instanceof Integer) {
            return ((Integer) objApply).intValue();
        }
        return 0;
    }

    @Override // com.bytedance.msdk.xt.cw
    public com.bytedance.msdk.api.r.j.ae.up tl() {
        if (((r) this).g == null) {
            return null;
        }
        Object objApply = ((r) this).g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8320).j(Function.class).xt());
        if (objApply instanceof Function) {
            return com.bytedance.msdk.core.j.j.j((Function) objApply);
        }
        return null;
    }

    @Override // com.bytedance.msdk.xt.cw
    public vl zk() {
        if (((r) this).g != null) {
            Object objApply = ((r) this).g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8269).j(Map.class).xt());
            if (objApply instanceof Map) {
                Map map = (Map) objApply;
                Object obj = map.get("imgUrl");
                final Object obj2 = map.get(MediaFormat.KEY_WIDTH);
                final Object obj3 = map.get(MediaFormat.KEY_HEIGHT);
                final Object obj4 = map.get("valid");
                final Object obj5 = map.get("duration");
                if (obj instanceof String) {
                    final String str = (String) obj;
                    if (!TextUtils.isEmpty(str)) {
                        return new vl() { // from class: com.bytedance.msdk.cw.j.ae.1
                            @Override // com.bytedance.sdk.openadsdk.i.cw.xt.vl
                            public String cw() {
                                return str;
                            }

                            @Override // com.bytedance.sdk.openadsdk.i.cw.xt.vl
                            public int j() {
                                Object obj6 = obj3;
                                if (obj6 instanceof Integer) {
                                    return ((Integer) obj6).intValue();
                                }
                                return 0;
                            }

                            @Override // com.bytedance.sdk.openadsdk.i.cw.xt.vl
                            public double r() {
                                Object obj6 = obj5;
                                if (obj6 instanceof Double) {
                                    return ((Double) obj6).doubleValue();
                                }
                                return 0.0d;
                            }

                            @Override // com.bytedance.sdk.openadsdk.i.cw.xt.vl
                            public boolean up() {
                                Object obj6 = obj4;
                                return (obj6 instanceof Boolean) && ((Boolean) obj6).booleanValue();
                            }

                            @Override // com.bytedance.sdk.openadsdk.i.cw.xt.vl
                            public int xt() {
                                Object obj6 = obj2;
                                if (obj6 instanceof Integer) {
                                    return ((Integer) obj6).intValue();
                                }
                                return 0;
                            }
                        };
                    }
                }
            }
        }
        return super.zk();
    }

    @Override // com.bytedance.msdk.xt.cw
    public void xt() {
        if (((r) this).g != null) {
            ((r) this).g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8192).j(Void.class).xt());
        }
    }

    @Override // com.bytedance.msdk.xt.cw
    public void j(Activity activity, com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar) {
        this.qv = jVar;
        if (((r) this).g != null) {
            ((r) this).g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(6085).j(Void.class).j(20033, activity).xt());
        }
    }

    @Override // com.bytedance.msdk.xt.cw
    public void j(@NonNull Activity activity, @NonNull ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, oq oqVar, List<View> list4) {
        super.j(activity, viewGroup, list, list2, list3, oqVar, list4);
        xt(activity, viewGroup, list, list2, list3, oqVar, list4);
    }

    @Override // com.bytedance.msdk.xt.cw
    public void j() {
        if (((r) this).g != null) {
            ((r) this).g.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8191).j(Void.class).xt());
        }
    }
}
