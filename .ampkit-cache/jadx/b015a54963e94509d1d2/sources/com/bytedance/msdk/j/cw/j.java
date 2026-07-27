package com.bytedance.msdk.j.cw;

import android.content.Context;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.msdk.api.r.ws;
import com.bytedance.msdk.j.up.ae;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.i.cw.cw.xt;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class j implements com.bytedance.msdk.j.j.r {
    private cw j;

    private void g() {
        xt.xt(xt.j(xt.j(), "personal_ads_type", this.j.ae() ? "0" : "1"));
    }

    private void tl() {
        g();
    }

    @Override // com.bytedance.msdk.j.j.r
    public void ae() {
    }

    @Override // com.bytedance.msdk.j.j.r
    public String cw() {
        return com.bytedance.sdk.gromore.init.j.r();
    }

    @Override // com.bytedance.msdk.j.j.r
    public int j(com.bytedance.msdk.api.r.cw cwVar) {
        return 0;
    }

    @Override // com.bytedance.msdk.j.j.r
    public String j() {
        return xt() + ".0";
    }

    @Override // com.bytedance.msdk.j.j.r
    public int m() {
        return 0;
    }

    @Override // com.bytedance.msdk.j.j.r
    public void r() {
    }

    @Override // com.bytedance.msdk.j.j.r
    public long up() {
        return 0L;
    }

    @Override // com.bytedance.msdk.j.j.r
    public String xt() {
        return com.bytedance.sdk.gromore.init.j.cw();
    }

    @Override // com.bytedance.msdk.j.j.r
    public Map<String, Object> xt(Context context, Map<String, Object> map) {
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006d  */
    @Override // com.bytedance.msdk.j.j.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String j(Context context, Map<String, Object> map) {
        if (!com.bytedance.sdk.gromore.init.j.up()) {
            return "";
        }
        if (map != null) {
            Object obj = map.get(com.bytedance.msdk.j.j.j.j);
            Object obj2 = map.get(com.bytedance.msdk.j.j.j.r);
            String str = obj2 instanceof String ? (String) obj2 : null;
            Object obj3 = map.get(com.bytedance.msdk.j.j.j.m);
            String str2 = obj3 instanceof String ? (String) obj3 : null;
            Object obj4 = map.get(com.bytedance.msdk.j.j.j.cw);
            int iIntValue = obj4 instanceof Integer ? ((Integer) obj4).intValue() : 0;
            if (obj instanceof com.bytedance.msdk.api.j.xt) {
                com.bytedance.msdk.api.j.xt xtVar = (com.bytedance.msdk.api.j.xt) obj;
                int iF = xtVar.f();
                if (iF == 10) {
                    if (iIntValue == 1) {
                        iF = 2;
                    } else if (iIntValue == 2) {
                        iF = 8;
                    }
                } else if (iF == 1) {
                    if (iIntValue == 3) {
                        iF = 1;
                    } else if (iIntValue == 4) {
                        iF = 5;
                    }
                } else if (iF == 7) {
                    if (iIntValue == 6) {
                        iF = 7;
                    } else if (iIntValue == 7) {
                    }
                } else if (iF == 5) {
                    if (iIntValue != 4) {
                        if (iIntValue == 5) {
                            iF = 9;
                        } else if (iIntValue == 3) {
                        }
                    }
                }
                xt.j jVarJ = xt.j(xtVar, xtVar.v(), str, str2, null, true);
                jVarJ.ae(iF).r(xtVar.rn()).m(xtVar.gq()).up(xtVar.la());
                Integer num = (Integer) map.get(com.bytedance.msdk.j.j.j.xt);
                int iIntValue2 = num == null ? 0 : num.intValue();
                if (iF == 3 || iF == 7 || iF == 8) {
                    if (xtVar.ws() <= 0.0f || xtVar.az() <= 0.0f) {
                        jVarJ.j(ae.j(context, 1080.0f)).xt(ae.j(context, 1920.0f));
                    } else {
                        jVarJ.j(xtVar.ws()).xt(xtVar.az());
                    }
                    if (xtVar.ch() <= 0 || xtVar.s() <= 0) {
                        jVarJ.j(1080).xt(1920);
                    } else {
                        jVarJ.j(xtVar.ch()).xt(xtVar.s());
                    }
                } else if (iF == 1 || iF == 2) {
                    if (xtVar.ws() > 0.0f && xtVar.az() <= 0.0f) {
                        jVarJ.j(xtVar.ws()).xt(0.0f);
                    } else if (xtVar.ws() <= 0.0f || xtVar.az() <= 0.0f) {
                        jVarJ.j(ae.j(context, 1080.0f)).xt(ae.j(context, 600.0f));
                    } else {
                        jVarJ.j(xtVar.ws()).xt(xtVar.az());
                    }
                    if (xtVar.ch() <= 0 || xtVar.s() <= 0) {
                        jVarJ.j(640).xt(MediaPlayer.MEDIA_PLAYER_OPTION_NEED_CHECK_DROP_AUDIO);
                    } else {
                        jVarJ.j(xtVar.ch()).xt(xtVar.s());
                    }
                } else if (iF == 5 || iF == 9) {
                    jVarJ.cw(xtVar.a());
                    if (xtVar.ws() > 0.0f && xtVar.az() <= 0.0f) {
                        jVarJ.j(xtVar.ws()).xt(0.0f);
                    } else if (xtVar.ws() <= 0.0f || xtVar.az() <= 0.0f) {
                        jVarJ.j(ae.j(context, 1080.0f)).xt(ae.j(context, 750.0f));
                    } else {
                        jVarJ.j(xtVar.ws()).xt(xtVar.az());
                    }
                    if (xtVar.s() <= 0 || xtVar.ch() <= 0) {
                        jVarJ.j(640).xt(MediaPlayer.MEDIA_PLAYER_OPTION_NEED_CHECK_DROP_AUDIO);
                    } else {
                        jVarJ.j(xtVar.ch()).xt(xtVar.s());
                    }
                } else {
                    jVarJ.j(MediaPlayer.MEDIA_PLAYER_OPTION_NEED_CHECK_DROP_AUDIO).xt(640);
                    jVarJ.j(340.0f).xt(640.0f);
                }
                if (iIntValue2 != 0 && iIntValue2 == 1 && iF == 5) {
                    jVarJ.up(iF);
                }
                if (iF == 1 || iF == 2) {
                    jVarJ.up(iF);
                }
                return v.j().j(jVarJ.j(), false, -1);
            }
        }
        return null;
    }

    @Override // com.bytedance.msdk.j.j.r
    public void j(Map<String, Object> map) {
        if (map == null) {
            return;
        }
        Object obj = map.get(com.bytedance.msdk.j.j.j.up);
        int iIntValue = obj instanceof Integer ? ((Integer) obj).intValue() : 0;
        if (iIntValue == 0 || iIntValue == 1) {
            com.bytedance.sdk.gromore.init.j.j(iIntValue);
        }
    }

    @Override // com.bytedance.msdk.j.j.r
    public void j(ws wsVar, SparseArray<Object> sparseArray) {
        this.j.xt(sparseArray);
        tl();
    }

    @Override // com.bytedance.msdk.j.j.xt
    public void j(@NonNull Context context, @NonNull Map<String, Object> map, @NonNull com.bytedance.msdk.j.j.cw cwVar) {
        this.j = com.bytedance.msdk.core.j.qv().xt();
        g();
        cwVar.j();
    }
}
