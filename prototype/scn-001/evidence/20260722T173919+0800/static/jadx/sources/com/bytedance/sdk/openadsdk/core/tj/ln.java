package com.bytedance.sdk.openadsdk.core.tj;

import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.umeng.analytics.pro.cj;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ln {
    private com.bykv.vk.openvk.component.video.api.cw.j cw;
    private com.bykv.vk.openvk.component.video.api.cw.cw j;
    private com.bykv.vk.openvk.component.video.api.cw.cw xt;

    public ln() {
    }

    public static String ae(n nVar) {
        ln lnVarW = w(nVar);
        return lnVarW == null ? "" : com.bytedance.sdk.openadsdk.core.video.cw.j.j(nVar) ? com.bykv.vk.openvk.component.video.api.m.xt.j(ed.ae(nVar)) : com.bytedance.sdk.openadsdk.l.oq.j(nVar) ? av(nVar).xt() : lnVarW.j.az();
    }

    public static com.bykv.vk.openvk.component.video.api.cw.j av(n nVar) {
        ln lnVarW = w(nVar);
        if (lnVarW == null) {
            return null;
        }
        return lnVarW.cw;
    }

    public static com.bykv.vk.openvk.component.video.api.cw.cw az(n nVar) {
        ln lnVarW = w(nVar);
        if (lnVarW == null) {
            return null;
        }
        return lnVarW.xt;
    }

    public static int cw(n nVar) {
        com.bykv.vk.openvk.component.video.api.cw.cw cwVar;
        ln lnVarW = w(nVar);
        if (lnVarW == null || (cwVar = lnVarW.j) == null) {
            return 0;
        }
        return cwVar.xt();
    }

    public static int g(n nVar) {
        if (w(nVar) == null) {
            return TTAdConstant.VIDEO_INFO_CODE;
        }
        if (TextUtils.isEmpty(j(nVar))) {
            return 414;
        }
        if (TextUtils.isEmpty(xt(nVar))) {
            return TTAdConstant.VIDEO_COVER_URL_CODE;
        }
        return 200;
    }

    public static com.bykv.vk.openvk.component.video.api.cw.r i(n nVar) {
        ln lnVarZs;
        com.bykv.vk.openvk.component.video.api.cw.r rVarJ = j(4, nVar);
        rVarJ.j(true);
        if (nVar != null && (lnVarZs = nVar.zs()) != null) {
            com.bykv.vk.openvk.component.video.api.cw.cw cwVarCh = rVarJ.ch();
            com.bykv.vk.openvk.component.video.api.cw.j jVar = lnVarZs.cw;
            if (jVar != null && cwVarCh != null) {
                cwVarCh.cw(jVar.up());
                cwVarCh.up(0);
                cwVarCh.r(0);
                cwVarCh.up(lnVarZs.cw.xt());
                cwVarCh.j(lnVarZs.cw.cw());
                cwVarCh.xt(lnVarZs.cw.r());
                cwVarCh.j(lnVarZs.cw.m() * ((double) (lnVarZs.cw.ae() + 1)));
            }
        }
        return rVarJ;
    }

    public static com.bykv.vk.openvk.component.video.api.cw.cw jy(n nVar) {
        return j(nVar, 0);
    }

    public static double m(n nVar) {
        ln lnVarW = w(nVar);
        if (lnVarW == null) {
            return 0.0d;
        }
        if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(nVar)) {
            int iXt = ed.xt(nVar);
            com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVarRr = nVar.rr();
            if (xtVarRr != null && xtVarRr.kt() == 9) {
                iXt *= 2;
            }
            return iXt;
        }
        if (com.bytedance.sdk.openadsdk.l.oq.j(nVar)) {
            return ((int) av(nVar).m()) * (av(nVar).ae() + 1);
        }
        com.bykv.vk.openvk.component.video.api.cw.cw cwVar = lnVarW.j;
        if (cwVar == null) {
            return 0.0d;
        }
        return cwVar.m();
    }

    public static boolean oq(n nVar) {
        com.bykv.vk.openvk.component.video.api.cw.cw cwVar;
        ln lnVarW = w(nVar);
        return (lnVarW == null || (cwVar = lnVarW.j) == null || cwVar.j() != 1) ? false : true;
    }

    public static boolean qv(n nVar) {
        ln lnVarW = w(nVar);
        return (lnVarW == null || lnVarW.cw == null) ? false : true;
    }

    public static int r(n nVar) {
        com.bykv.vk.openvk.component.video.api.cw.cw cwVar;
        ln lnVarW = w(nVar);
        if (lnVarW == null || (cwVar = lnVarW.j) == null) {
            return 0;
        }
        return cwVar.cw();
    }

    public static String tl(n nVar) {
        com.bykv.vk.openvk.component.video.api.cw.cw cwVar;
        ln lnVarW = w(nVar);
        return (lnVarW == null || (cwVar = lnVarW.j) == null) ? "" : cwVar.jy();
    }

    public static int[] up(n nVar) {
        com.bykv.vk.openvk.component.video.api.cw.cw cwVarAz;
        if (nVar == null) {
            return null;
        }
        if (nVar.ve() == 166 && ed.j(nVar)) {
            return new int[]{ed.vl(nVar), ed.jy(nVar)};
        }
        if (nVar.ly() == 1 && nVar.qg() == 1 && (cwVarAz = az(nVar)) != null) {
            return cwVarAz.oq();
        }
        com.bykv.vk.openvk.component.video.api.cw.cw cwVarWs = ws(nVar);
        if (cwVarWs != null) {
            return cwVarWs.oq();
        }
        return null;
    }

    public static boolean vl(n nVar) {
        ln lnVarW = w(nVar);
        if (lnVarW == null) {
            return false;
        }
        return lnVarW.j.f();
    }

    private static ln w(n nVar) {
        if (nVar == null) {
            return null;
        }
        return nVar.zs();
    }

    public static com.bykv.vk.openvk.component.video.api.cw.cw ws(n nVar) {
        ln lnVarW = w(nVar);
        if (lnVarW == null) {
            return null;
        }
        com.bykv.vk.openvk.component.video.api.cw.cw cwVar = lnVarW.j;
        if (cwVar != null) {
            return cwVar;
        }
        if (com.bytedance.sdk.openadsdk.l.oq.j(nVar) && hh.xt(nVar) == 3) {
            return cwVar;
        }
        if (!com.bytedance.sdk.openadsdk.l.oq.j(nVar)) {
            return lnVarW.j;
        }
        com.bykv.vk.openvk.component.video.api.cw.cw cwVar2 = new com.bykv.vk.openvk.component.video.api.cw.cw();
        if (com.bytedance.sdk.openadsdk.l.oq.j(nVar)) {
            cwVar2.cw(lnVarW.cw.up());
            cwVar2.up(0);
            cwVar2.r(0);
            cwVar2.up(lnVarW.cw.xt());
            cwVar2.j(lnVarW.cw.cw());
            cwVar2.j(lnVarW.cw.m() * ((double) (lnVarW.cw.ae() + 1)));
        }
        lnVarW.j = cwVar2;
        return cwVar2;
    }

    public static String xt(n nVar) {
        ln lnVarW = w(nVar);
        if (lnVarW == null) {
            return "";
        }
        if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(nVar)) {
            return ed.tl(nVar);
        }
        com.bykv.vk.openvk.component.video.api.cw.cw cwVar = lnVarW.j;
        return cwVar == null ? "" : cwVar.qv();
    }

    public void j(JSONObject jSONObject) {
        try {
            com.bykv.vk.openvk.component.video.api.cw.cw cwVar = this.j;
            if (cwVar != null) {
                jSONObject.put("video", cwVar.mi());
            }
        } catch (JSONException e) {
            com.bytedance.sdk.component.utils.vl.j(e);
        }
        try {
            com.bykv.vk.openvk.component.video.api.cw.cw cwVar2 = this.xt;
            if (cwVar2 != null) {
                jSONObject.put("h265_video", cwVar2.mi());
            }
        } catch (JSONException e2) {
            com.bytedance.sdk.component.utils.vl.j(e2);
        }
        try {
            com.bykv.vk.openvk.component.video.api.cw.j jVar = this.cw;
            if (jVar != null) {
                jSONObject.put(MediaFormat.KEY_AUDIO, jVar.j());
            }
        } catch (JSONException e3) {
            com.bytedance.sdk.component.utils.vl.j(e3);
        }
    }

    public ln(JSONObject jSONObject) {
        String str;
        String str2;
        String str3;
        String str4;
        ln lnVar;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("video");
        if (jSONObjectOptJSONObject != null) {
            com.bykv.vk.openvk.component.video.api.cw.cw cwVar = new com.bykv.vk.openvk.component.video.api.cw.cw();
            cwVar.xt(jSONObjectOptJSONObject.optInt("cover_height"));
            cwVar.cw(jSONObjectOptJSONObject.optInt("cover_width"));
            cwVar.j(jSONObjectOptJSONObject.optString("resolution"));
            str2 = "resolution";
            str3 = "cover_width";
            cwVar.j(jSONObjectOptJSONObject.optLong("size"));
            cwVar.j(jSONObjectOptJSONObject.optDouble("video_duration"));
            cwVar.xt(jSONObjectOptJSONObject.optString("cover_url"));
            cwVar.cw(jSONObjectOptJSONObject.optString("video_url"));
            cwVar.r(jSONObjectOptJSONObject.optString("endcard"));
            cwVar.up(jSONObjectOptJSONObject.optString("file_hash"));
            str = "file_hash";
            cwVar.j((float) jSONObjectOptJSONObject.optDouble("play_speed_ratio", -1.0d));
            cwVar.j(jSONObjectOptJSONObject.optInt("fallback_endcard_judge", 0));
            cwVar.r(jSONObjectOptJSONObject.optInt("video_preload_size", 307200));
            cwVar.up(jSONObjectOptJSONObject.optInt("reward_video_cached_type", 0));
            cwVar.m(jSONObjectOptJSONObject.optInt("execute_cached_type", 0));
            cwVar.xt(jSONObjectOptJSONObject.optDouble(cj.r, -1.0d));
            lnVar = this;
            str4 = "size";
            lnVar.j = cwVar;
        } else {
            str = "file_hash";
            str2 = "resolution";
            str3 = "cover_width";
            str4 = "size";
            lnVar = this;
        }
        String str5 = str;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("h265_video");
        if (jSONObjectOptJSONObject2 != null) {
            com.bykv.vk.openvk.component.video.api.cw.cw cwVar2 = new com.bykv.vk.openvk.component.video.api.cw.cw();
            cwVar2.xt(jSONObjectOptJSONObject2.optInt("cover_height"));
            cwVar2.cw(jSONObjectOptJSONObject2.optInt(str3));
            cwVar2.j(jSONObjectOptJSONObject2.optString(str2));
            cwVar2.j(jSONObjectOptJSONObject2.optLong(str4));
            cwVar2.j(jSONObjectOptJSONObject2.optDouble("video_duration"));
            cwVar2.xt(jSONObjectOptJSONObject2.optString("cover_url"));
            cwVar2.cw(jSONObjectOptJSONObject2.optString("video_url"));
            cwVar2.r(jSONObjectOptJSONObject2.optString("endcard"));
            cwVar2.up(jSONObjectOptJSONObject2.optString(str5));
            cwVar2.j((float) jSONObjectOptJSONObject2.optDouble("play_speed_ratio", -1.0d));
            cwVar2.j(jSONObjectOptJSONObject2.optInt("fallback_endcard_judge", 0));
            cwVar2.r(jSONObjectOptJSONObject2.optInt("video_preload_size", 307200));
            cwVar2.up(jSONObjectOptJSONObject2.optInt("reward_video_cached_type", 0));
            cwVar2.m(jSONObjectOptJSONObject2.optInt("execute_cached_type", 0));
            cwVar2.xt(jSONObjectOptJSONObject2.optDouble(cj.r, -1.0d));
            lnVar.xt = cwVar2;
        }
        JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject(MediaFormat.KEY_AUDIO);
        if (jSONObjectOptJSONObject3 != null) {
            com.bykv.vk.openvk.component.video.api.cw.j jVar = new com.bykv.vk.openvk.component.video.api.cw.j();
            jVar.xt(jSONObjectOptJSONObject3.optString("audio_url"));
            jVar.j(jSONObjectOptJSONObject3.optInt("reward_audio_cached_type", Integer.MIN_VALUE));
            jVar.xt(jSONObjectOptJSONObject3.optLong("audio_preload_size", -2147483648L));
            jVar.j(jSONObjectOptJSONObject3.optLong(str4, -2147483648L));
            jVar.j(jSONObjectOptJSONObject3.optString(str5));
            jVar.xt(jSONObjectOptJSONObject3.optDouble("audio_duration", -2.147483648E9d));
            jVar.j(jSONObjectOptJSONObject3.optDouble(cj.r, -1.0d));
            jVar.xt(jSONObjectOptJSONObject3.optInt("repeat_count", 0));
            lnVar.cw = jVar;
        }
    }

    public void j(com.bykv.vk.openvk.component.video.api.cw.cw cwVar) {
        this.j = cwVar;
    }

    public static String j(n nVar) {
        ln lnVarW = w(nVar);
        if (lnVarW == null) {
            return "";
        }
        if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(nVar)) {
            return ed.ae(nVar);
        }
        if (com.bytedance.sdk.openadsdk.l.oq.j(nVar)) {
            return av(nVar).up();
        }
        com.bykv.vk.openvk.component.video.api.cw.cw cwVar = lnVarW.j;
        return cwVar == null ? "" : cwVar.vl();
    }

    public static com.bykv.vk.openvk.component.video.api.cw.cw j(n nVar, int i) {
        ln lnVarW = w(nVar);
        if (lnVarW == null) {
            return null;
        }
        com.bykv.vk.openvk.component.video.api.cw.cw cwVar = new com.bykv.vk.openvk.component.video.api.cw.cw();
        com.bykv.vk.openvk.component.video.api.cw.cw cwVar2 = lnVarW.j;
        if (cwVar2 != null) {
            cwVar.xt(cwVar2.xt());
            cwVar.cw(lnVarW.j.cw());
            cwVar.j(lnVarW.j.g());
            cwVar.j(lnVarW.j.up());
            cwVar.j(lnVarW.j.m());
            cwVar.xt(lnVarW.j.qv());
            cwVar.cw(lnVarW.j.vl());
            cwVar.r(lnVarW.j.jy());
            cwVar.up(lnVarW.j.az());
            cwVar.j(lnVarW.j.j());
            cwVar.r(lnVarW.j.av());
            cwVar.up(lnVarW.j.i());
            cwVar.m(lnVarW.j.w());
            cwVar.j(lnVarW.j.tl());
            cwVar.xt(lnVarW.j.ae());
        }
        if (com.bytedance.sdk.openadsdk.core.video.cw.j.j(nVar)) {
            cwVar.xt(ed.tl(nVar));
            cwVar.cw(ed.ae(nVar));
            cwVar.up(com.bykv.vk.openvk.component.video.api.m.xt.j(ed.ae(nVar)));
            cwVar.j(-1L);
            cwVar.j(ed.xt(nVar));
            cwVar.r(0);
            cwVar.up(1);
        }
        if (com.bytedance.sdk.openadsdk.l.oq.j(nVar)) {
            cwVar.cw(lnVarW.cw.up());
            cwVar.up(0);
            cwVar.r(0);
            cwVar.up(lnVarW.cw.xt());
            cwVar.j(lnVarW.cw.cw());
            cwVar.xt(lnVarW.cw.r());
            cwVar.j(lnVarW.cw.m() * ((double) (lnVarW.cw.ae() + 1)));
        }
        return cwVar;
    }

    public static com.bykv.vk.openvk.component.video.api.cw.r j(int i, n nVar, int i2) {
        String strJ;
        if (nVar.ly() == 1 && !com.bytedance.sdk.openadsdk.core.h.r()) {
            nVar.b(0);
        }
        if (com.bytedance.sdk.openadsdk.l.oq.j(nVar)) {
            nVar.b(0);
        }
        if (i == 1) {
            strJ = com.bytedance.sdk.openadsdk.l.g.j(nVar.ly()).j();
        } else if (i == 2) {
            strJ = com.bytedance.sdk.openadsdk.l.g.j(nVar.ly()).xt();
        } else if (i != 3) {
            strJ = i != 4 ? "" : com.bytedance.sdk.openadsdk.l.g.j(nVar.ly()).r();
        } else {
            strJ = com.bytedance.sdk.openadsdk.l.g.j(nVar.ly()).cw();
        }
        com.bykv.vk.openvk.component.video.api.cw.r rVar = new com.bykv.vk.openvk.component.video.api.cw.r(strJ, j(nVar, i2), az(nVar), nVar.ly(), nVar.qg());
        rVar.j(nVar.tz());
        return rVar;
    }

    public static com.bykv.vk.openvk.component.video.api.cw.r j(int i, n nVar) {
        return j(i, nVar, 0);
    }
}
