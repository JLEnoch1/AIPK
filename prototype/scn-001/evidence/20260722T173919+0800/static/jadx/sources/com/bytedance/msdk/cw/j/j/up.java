package com.bytedance.msdk.cw.j.j;

import android.app.Activity;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/* JADX INFO: loaded from: classes2.dex */
public class up extends tl {
    public up(com.bytedance.msdk.cw.cw.xt.j.j.xt xtVar, Function<SparseArray<Object>, Object> function) {
        super(xtVar, function);
        if (function != null) {
            function.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8127).j(Void.class).j(8034, this).xt());
            fz();
        }
    }

    private void fz() {
        PluginValueSet pluginValueSetXt = com.bytedance.sdk.openadsdk.i.cw.xt(((cw) this).oq);
        if (pluginValueSetXt != null) {
            Map<String, Object> map = (Map) pluginValueSetXt.objectValue(AVMDLDataLoader.KeyIsLiveCacheThresholdHttpToP2p, Map.class);
            String strStringValue = pluginValueSetXt.stringValue(8045);
            String strStringValue2 = pluginValueSetXt.stringValue(8046);
            String strStringValue3 = pluginValueSetXt.stringValue(8048);
            String strStringValue4 = pluginValueSetXt.stringValue(8049);
            String strStringValue5 = pluginValueSetXt.stringValue(8050);
            int iIntValue = pluginValueSetXt.intValue(8051);
            int iIntValue2 = pluginValueSetXt.intValue(8052);
            List<String> list = (List) pluginValueSetXt.objectValue(8053, List.class);
            String strStringValue6 = pluginValueSetXt.stringValue(8054);
            double dDoubleValue = pluginValueSetXt.doubleValue(8016);
            boolean zBooleanValue = pluginValueSetXt.booleanValue(8033);
            int iIntValue3 = pluginValueSetXt.intValue(8060);
            String strStringValue7 = pluginValueSetXt.stringValue(8061);
            double dDoubleValue2 = pluginValueSetXt.doubleValue(8082);
            int iIntValue4 = pluginValueSetXt.intValue(8420);
            int iIntValue5 = pluginValueSetXt.intValue(8421);
            int iIntValue6 = pluginValueSetXt.intValue(8059);
            Function function = (Function) pluginValueSetXt.objectValue(8315, Function.class);
            if (dDoubleValue > 0.0d) {
                j(dDoubleValue);
            }
            cw(map);
            la(strStringValue);
            gq(strStringValue2);
            a(strStringValue3);
            l(strStringValue5);
            w(iIntValue2);
            mi(iIntValue);
            p(strStringValue7);
            h(strStringValue6);
            tj(iIntValue4);
            f(iIntValue5);
            r(dDoubleValue2);
            j(list);
            rn(strStringValue4);
            ae(zBooleanValue);
            qv(iIntValue3);
            vl(iIntValue6);
            if (function != null) {
                com.bytedance.msdk.j.r.j.j.j jVar = new com.bytedance.msdk.j.r.j.j.j(function);
                f(jVar.cw());
                v(jVar.r());
                xt(jVar.up());
                x(jVar.m());
                ch(jVar.tl());
                s(jVar.g());
                up(jVar.ae());
            }
        }
    }

    @Override // com.bytedance.msdk.xt.cw
    public String ae() {
        if (((cw) this).oq == null) {
            return super.ae();
        }
        Object objApply = ((cw) this).oq.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8228).j(String.class).xt());
        if (objApply instanceof String) {
            return objApply.toString();
        }
        return null;
    }

    @Override // com.bytedance.msdk.xt.cw, com.bytedance.sdk.openadsdk.core.wq.r
    public <T> T applyFunction(int i, PluginValueSet pluginValueSet, Class<T> cls) {
        if (i == 8134) {
            int iIntValue = pluginValueSet.intValue(8014);
            String strStringValue = pluginValueSet.stringValue(8015);
            View view = (View) pluginValueSet.objectValue(8042, View.class);
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom feed ad : callNativeRenderFail code:" + iIntValue + " msg:" + strStringValue + " view" + view);
            j(view, strStringValue, iIntValue);
        } else if (i == 8133) {
            float fFloatValue = pluginValueSet.floatValue(8040);
            float fFloatValue2 = pluginValueSet.floatValue(8041);
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom feed ad : callNativeRenderSuccess width:" + fFloatValue + " height:" + fFloatValue2);
            j(fFloatValue, fFloatValue2);
        } else if (i == 8130) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom feed ad : callNativeAdClick");
            m121if();
        } else if (i == 8113) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom feed ad : callNativeAdShow");
            os();
        } else if (i == 8145) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom feed ad : callNativeVideoStart");
            to();
        } else if (i == 8146) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom feed ad : callNativeVideoPause");
            ej();
        } else if (i == 8150) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom feed ad : callNativeVideoResume");
            so();
        } else if (i == 8118) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom feed ad : callNativeVideoCompleted");
            ot();
        } else if (i == 8117) {
            int iIntValue2 = pluginValueSet.intValue(8014);
            String strStringValue2 = pluginValueSet.stringValue(8015);
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom feed ad : callNativeVideoError code:" + iIntValue2 + " msg:" + strStringValue2);
            j(new com.bytedance.msdk.api.r.j.xt.j(iIntValue2, strStringValue2));
        } else if (i == 8154) {
            long jLongValue = pluginValueSet.longValue(8072);
            long jLongValue2 = pluginValueSet.longValue(8073);
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom feed ad : callNativeVideoError current:" + jLongValue + " duration:" + jLongValue2);
            j(jLongValue, jLongValue2);
        } else if (i == 8152) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom feed ad : callNativeOnIdle");
            fk();
        } else if (i == 8187) {
            long jLongValue3 = pluginValueSet.longValue(8062);
            long jLongValue4 = pluginValueSet.longValue(8063);
            pluginValueSet.intValue(8064);
            pluginValueSet.intValue(8065);
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom feed ad : callNativeOnDownloadActive totalBytes:" + jLongValue3 + " curlBytes:" + jLongValue4);
            j(jLongValue3, jLongValue4, "", "");
        } else if (i == 8158) {
            long jLongValue5 = pluginValueSet.longValue(8062);
            long jLongValue6 = pluginValueSet.longValue(8063);
            String strStringValue3 = pluginValueSet.stringValue(8066);
            String strStringValue4 = pluginValueSet.stringValue(8056);
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom feed ad : callNativeOnDownloadPaused totalBytes:" + jLongValue5 + " curlBytes:" + jLongValue6 + " fileName:" + strStringValue3 + " appName:" + strStringValue4);
            xt(jLongValue5, jLongValue6, strStringValue3, strStringValue4);
        } else if (i == 8157) {
            long jLongValue7 = pluginValueSet.longValue(8062);
            long jLongValue8 = pluginValueSet.longValue(8063);
            String strStringValue5 = pluginValueSet.stringValue(8066);
            String strStringValue6 = pluginValueSet.stringValue(8056);
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom feed ad : callNativeOnDownloadFailed totalBytes:" + jLongValue7 + " curlBytes:" + jLongValue8 + " fileName:" + strStringValue5 + " appName:" + strStringValue6);
            cw(jLongValue7, jLongValue8, strStringValue5, strStringValue6);
        } else if (i == 8155) {
            long jLongValue9 = pluginValueSet.longValue(8062);
            String strStringValue7 = pluginValueSet.stringValue(8066);
            String strStringValue8 = pluginValueSet.stringValue(8056);
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom feed ad : callNativeOnDownloadFinished totalBytes:" + jLongValue9 + " fileName:" + strStringValue7 + " appName:" + strStringValue8);
            j(jLongValue9, strStringValue7, strStringValue8);
        } else if (i == 8156) {
            String strStringValue9 = pluginValueSet.stringValue(8066);
            String strStringValue10 = pluginValueSet.stringValue(8056);
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom feed ad : callNativeOnDownloadFinished  fileName:" + strStringValue9 + " appName:" + strStringValue10);
            j(strStringValue9, strStringValue10);
        } else if (i == 8185) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom feed ad : callNativeDislikeShow");
            ve();
        } else if (i == 8184) {
            com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom feed ad : callNativeDislikeCancel");
            xj();
        } else if (i != 6085) {
            if (i == 8110) {
                boolean zOy = oy();
                com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom feed ad : isClientBiddingAd :".concat(String.valueOf(zOy)));
                return (T) Boolean.valueOf(zOy);
            }
            if (i == 8136) {
                boolean zQo = qo();
                com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom feed ad : isServerBiddingAd :".concat(String.valueOf(zQo)));
                return (T) Boolean.valueOf(zQo);
            }
            if (i == 8160) {
                boolean zUf = uf();
                com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom feed ad : isUseCustomVideo :".concat(String.valueOf(zUf)));
                return (T) Boolean.valueOf(zUf);
            }
            if (i == 8226) {
                int iXw = xw();
                com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom feed ad : getBiddingType :".concat(String.valueOf(iXw)));
                return (T) Integer.valueOf(iXw);
            }
            if (i == 8132) {
                int iIntValue3 = pluginValueSet.intValue(8038);
                String strStringValue11 = pluginValueSet.stringValue(8039);
                com.bytedance.msdk.j.up.cw.xt(MediationConstant.TAG, "Adn custom feed ad : callNativeDislikeSelected postion:" + iIntValue3 + " value:" + strStringValue11);
                j(iIntValue3, strStringValue11);
            }
        }
        return (T) com.bytedance.msdk.core.av.j.j(cls);
    }

    @Override // com.bytedance.msdk.cw.j.j.cw, com.bytedance.msdk.xt.cw
    public void av() {
        if (((cw) this).oq != null) {
            ((cw) this).oq.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8149).j(Void.class).xt());
        }
    }

    public void cw(long j, long j2, String str, String str2) {
        if (ws() != null) {
            ws().xt(j, j2, str, str2);
        }
    }

    public void ej() {
        if (jy() != null) {
            jy().cw();
        }
    }

    public void fk() {
        if (ws() != null) {
            ws().j();
        }
    }

    @Override // com.bytedance.msdk.xt.cw
    public View g() {
        if (((cw) this).oq == null) {
            return super.g();
        }
        Object objApply = ((cw) this).oq.apply(com.bytedance.sdk.openadsdk.i.r.j().j(6081).j(View.class).xt());
        if (objApply instanceof View) {
            return (View) objApply;
        }
        return null;
    }

    @Override // com.bytedance.msdk.cw.j.j.cw, com.bytedance.msdk.xt.cw
    public void i() {
        if (((cw) this).oq != null) {
            ((cw) this).oq.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8148).j(Void.class).xt());
        }
    }

    /* JADX INFO: renamed from: if, reason: not valid java name */
    public void m121if() {
        j(new j() { // from class: com.bytedance.msdk.cw.j.j.up.2
            @Override // com.bytedance.msdk.cw.j.j.j
            public void j() {
                if (up.this.vl() != null) {
                    up.this.vl().j(null);
                }
            }
        });
    }

    @Override // com.bytedance.msdk.xt.cw
    public com.bytedance.sdk.openadsdk.i.cw.xt.ae j(Activity activity) {
        if (((cw) this).oq == null) {
            return null;
        }
        Object objApply = ((cw) this).oq.apply(com.bytedance.sdk.openadsdk.i.r.j().j(6072).j(Function.class).j(20033, activity).xt());
        if (!(objApply instanceof Function)) {
            return null;
        }
        final com.bytedance.sdk.openadsdk.mediation.xt.xt.m mVar = new com.bytedance.sdk.openadsdk.mediation.xt.xt.m((Function) objApply);
        return new com.bytedance.sdk.openadsdk.i.cw.xt.ae() { // from class: com.bytedance.msdk.cw.j.j.up.1
            @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ae
            public boolean cw() {
                return false;
            }

            @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ae
            public void j() {
                mVar.j();
            }

            @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ae
            public void j(String str) {
            }

            @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ae
            public void xt() {
            }

            @Override // com.bytedance.sdk.openadsdk.i.cw.xt.ae
            public void j(com.bytedance.sdk.openadsdk.kt.j.xt.j.j jVar) {
                mVar.j(new com.bytedance.msdk.j.r.j.j.xt(jVar));
            }
        };
    }

    @Override // com.bytedance.msdk.xt.cw
    public boolean kt() {
        if (((cw) this).oq == null) {
            return super.kt();
        }
        Object objApply = ((cw) this).oq.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8135).j(Boolean.class).xt());
        return (objApply instanceof Boolean) && ((Boolean) objApply).booleanValue();
    }

    @Override // com.bytedance.msdk.cw.j.j.cw, com.bytedance.msdk.xt.cw
    public Integer m() {
        if (((cw) this).oq != null) {
            Integer numJ = com.bytedance.sdk.openadsdk.core.wq.j.j.j(((cw) this).oq.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8121).j(Object.class).j(20068, 1).xt()));
            if (numJ != null) {
                return numJ;
            }
        }
        return 1;
    }

    @Override // com.bytedance.msdk.xt.cw
    public View oq() {
        if (((cw) this).oq == null) {
            return super.oq();
        }
        Object objApply = ((cw) this).oq.apply(com.bytedance.sdk.openadsdk.i.r.j().j(6164).j(View.class).xt());
        if (objApply instanceof View) {
            return (View) objApply;
        }
        return null;
    }

    public void os() {
        xt(new j() { // from class: com.bytedance.msdk.cw.j.j.up.3
            @Override // com.bytedance.msdk.cw.j.j.j
            public void j() {
                if (up.this.vl() != null) {
                    up.this.vl().j();
                }
            }
        });
    }

    public void ot() {
        if (jy() != null) {
            jy().up();
        }
    }

    public void so() {
        if (jy() != null) {
            jy().r();
        }
    }

    @Override // com.bytedance.msdk.xt.cw
    public com.bytedance.msdk.api.r.j.ae.up tl() {
        if (((cw) this).oq != null) {
            Object objApply = ((cw) this).oq.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8320).j(Function.class).xt());
            if (objApply instanceof Function) {
                return com.bytedance.msdk.core.j.j.j((Function) objApply);
            }
        }
        return super.tl();
    }

    public void to() {
        if (jy() != null) {
            jy().xt();
        }
    }

    public void ve() {
        if (mi() != null) {
            mi().j();
        }
    }

    @Override // com.bytedance.msdk.cw.j.j.cw, com.bytedance.msdk.xt.cw
    public void w() {
        if (((cw) this).oq != null) {
            ((cw) this).oq.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8109).j(Void.class).xt());
        }
    }

    public void xj() {
        if (mi() != null) {
            mi().xt();
        }
    }

    public void xt(long j, long j2, String str, String str2) {
        if (ws() != null) {
            ws().j(j, j2, str, str2);
        }
    }

    @Override // com.bytedance.msdk.cw.j.j.cw
    public void j(boolean z, double d, int i, Map<String, Object> map) {
        super.j(z, d, i, map);
        if (((cw) this).oq != null) {
            ((cw) this).oq.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8225).j(Void.class).j(8406, Boolean.valueOf(z)).j(8407, Double.valueOf(d)).j(8408, Integer.valueOf(i)).j(8075, map).xt());
        }
    }

    @Override // com.bytedance.msdk.cw.j.j.tl
    public void j(@NonNull Activity activity, @NonNull ViewGroup viewGroup, List<View> list, List<View> list2, List<View> list3, com.bytedance.msdk.api.r.j.ae.oq oqVar) {
        if (((cw) this).oq != null) {
            ((cw) this).oq.apply(com.bytedance.sdk.openadsdk.i.r.j().j(8159).j(Void.class).j(20033, activity).j(8067, viewGroup).j(8068, list).j(8069, list2).j(8070, list3).j(8071, com.bytedance.msdk.api.r.j.ae.oq.j(oqVar)).xt());
        }
    }

    public void j(View view, String str, int i) {
        if (vl() instanceof com.bytedance.msdk.api.r.j.ae.m) {
            try {
                ((com.bytedance.msdk.api.r.j.ae.m) vl()).j(view, str, i);
            } catch (Exception e) {
                vl.j(e);
            }
        }
    }

    public void j(float f, float f2) {
        if (vl() instanceof com.bytedance.msdk.api.r.j.ae.m) {
            try {
                ((com.bytedance.msdk.api.r.j.ae.m) vl()).j(f, f2);
            } catch (Exception e) {
                vl.j(e);
            }
        }
    }

    public void j(com.bytedance.msdk.api.r.j.xt.j jVar) {
        if (jy() != null) {
            jy().j(new com.bytedance.msdk.api.j(49012, com.bytedance.msdk.api.j.j(49012), jVar == null ? -1 : jVar.j(), jVar == null ? "" : jVar.xt()));
        }
    }

    public void j(long j, long j2) {
        if (jy() != null) {
            jy().j(j, j2);
        }
    }

    public void j(long j, long j2, String str, String str2) {
        if (ws() != null) {
            ws().j(j, j2, -1, 1, str, str2);
        }
    }

    public void j(long j, String str, String str2) {
        if (ws() != null) {
            ws().j(j, str, str2);
        }
    }

    public void j(String str, String str2) {
        if (ws() != null) {
            ws().j(str, str2);
        }
    }

    public void j(int i, String str) {
        com.bytedance.msdk.cw.cw.xt.j.j.xt xtVar = ((cw) this).g;
        if (xtVar != null) {
            xtVar.j(this, str);
        }
        if (mi() != null) {
            mi().j(i, str, false);
        }
    }
}
