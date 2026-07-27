package com.bytedance.sdk.openadsdk.core.rn;

import android.util.SparseArray;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bykv.vk.openvk.api.proto.PluginValueSet;
import com.bytedance.sdk.openadsdk.i.cw.cw.xt;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static com.bytedance.sdk.openadsdk.i.cw.cw.xt j(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            xt.j jVar = new xt.j();
            jVar.j(jSONObject.optString("mAdId", ""));
            jVar.xt(jSONObject.optString("mCreativeId", ""));
            jVar.cw(jSONObject.optString("mExt", ""));
            jVar.r(jSONObject.optString("mCodeId", ""));
            jVar.g(jSONObject.optString("mUserData"));
            jVar.j(jSONObject.optBoolean("mIsAutoPlay", true));
            int iOptInt = jSONObject.optInt("mImgAcceptedWidth", 640);
            jVar.xt(jSONObject.optInt("mImgAcceptedHeight", MediaPlayer.MEDIA_PLAYER_OPTION_LAST_VIDEO_RENDER_TIME));
            jVar.j(iOptInt);
            double dOptDouble = jSONObject.optDouble("mExpressViewAcceptedWidth", 0.0d);
            double dOptDouble2 = jSONObject.optDouble("mExpressViewAcceptedHeight", 0.0d);
            jVar.xt(Double.valueOf(dOptDouble).floatValue());
            jVar.j(Double.valueOf(dOptDouble2).floatValue());
            jVar.xt(jSONObject.optBoolean("mSupportDeepLink", true));
            jVar.cw(jSONObject.optInt("mAdCount", 1));
            jVar.up(jSONObject.optString("mMediaExtra", ""));
            jVar.m(jSONObject.optString("mUserID", ""));
            jVar.r(jSONObject.optInt("mOrientation", 2));
            jVar.up(jSONObject.optInt("mNativeAdType"));
            jVar.j(uf.qv(jSONObject.optString("mExternalABVid", "")));
            jVar.m(jSONObject.optInt("mAdLoadSeq", 0));
            jVar.ae(jSONObject.optString("mPrimeRit", ""));
            jVar.tl(jSONObject.optString("mBidAdm"));
            jVar.tl(jSONObject.optInt("mRewardAmount", 0));
            jVar.oq(jSONObject.optString("mRewardName", ""));
            return jVar.j();
        } catch (Exception unused) {
            return null;
        }
    }

    public static final xt.j xt(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        return new xt.j(xtVar);
    }

    public static JSONObject j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("mAdId", xtVar.j());
            jSONObject.put("mCreativeId", xtVar.xt());
            jSONObject.put("mExt", xtVar.cw());
            jSONObject.put("mCodeId", str);
            jSONObject.put("mUserData", xtVar.f());
            jSONObject.put("mIsAutoPlay", xtVar.up());
            jSONObject.put("mImgAcceptedWidth", xtVar.m());
            jSONObject.put("mImgAcceptedHeight", xtVar.ae());
            jSONObject.put("mExpressViewAcceptedWidth", xtVar.tl());
            jSONObject.put("mExpressViewAcceptedHeight", xtVar.g());
            jSONObject.put("mSupportDeepLink", xtVar.oq());
            jSONObject.put("mSupportRenderControl", xtVar.qv());
            if (com.bytedance.sdk.openadsdk.core.h.xt >= 5900) {
                jSONObject.put("mSupportIconStyle", xtVar.s());
            }
            jSONObject.put("mAdCount", xtVar.vl());
            jSONObject.put("mMediaExtra", xtVar.jy());
            jSONObject.put("mUserID", xtVar.ws());
            jSONObject.put("mOrientation", xtVar.az());
            jSONObject.put("mNativeAdType", xtVar.av());
            jSONObject.put("mExternalABVid", uf.j(xtVar.i()));
            jSONObject.put("mAdLoadSeq", xtVar.w());
            jSONObject.put("mPrimeRit", xtVar.mi());
            jSONObject.put("mBidAdm", xtVar.tj());
            jSONObject.put("mRewardAmount", xtVar.ch());
            jSONObject.put("mRewardName", xtVar.x());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    public static JSONObject j(com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar) {
        return j(xtVar, xtVar.r());
    }

    public static com.bytedance.sdk.openadsdk.i.cw.cw.xt j(int i, String str, float f, float f2) {
        return j().r(str).ae(i).xt(f2).j(f).j();
    }

    public static com.bytedance.sdk.openadsdk.i.cw.cw.xt j(int i) {
        return j().ae(i).j();
    }

    public static com.bytedance.sdk.openadsdk.i.cw.cw.xt j(int i, PluginValueSet pluginValueSet) {
        com.bytedance.sdk.openadsdk.i.cw.cw.xt xtVar = new com.bytedance.sdk.openadsdk.i.cw.cw.xt(pluginValueSet != null ? pluginValueSet.sparseArray() : new SparseArray<>());
        xt.j jVar = new xt.j(xtVar);
        float fTl = xtVar.tl();
        float fG = xtVar.g();
        if (fTl <= 0.0f) {
            fTl = ed.r(com.bytedance.sdk.openadsdk.core.v.getContext(), xtVar.m());
            fG = ed.r(com.bytedance.sdk.openadsdk.core.v.getContext(), xtVar.ae());
        }
        if (fTl > 0.0f || fG > 0.0f) {
            int iR = (int) (((double) ed.r(com.bytedance.sdk.openadsdk.core.v.getContext(), ed.up(com.bytedance.sdk.openadsdk.core.v.getContext()))) * 1.3d);
            int iR2 = (int) (((double) ed.r(com.bytedance.sdk.openadsdk.core.v.getContext(), ed.r(com.bytedance.sdk.openadsdk.core.v.getContext()))) * 1.3d);
            int iMax = Math.max(iR, iR2);
            int iMin = Math.min(iR, iR2);
            if (fTl > fG) {
                if (iR2 > 0) {
                    float f = iMax;
                    if (fTl > f) {
                        fG = iMin;
                        fTl = f;
                    }
                }
            } else if (iR > 0) {
                float f2 = iMax;
                if (fG > f2) {
                    fTl = iMin;
                    fG = f2;
                }
            }
        }
        jVar.j(fTl).xt(fG);
        return new com.bytedance.sdk.openadsdk.core.tj.cw(xt(jVar.j()).ae(i).j());
    }

    private static final xt.j j() {
        return new xt.j().cw(1).xt(MediaPlayer.MEDIA_PLAYER_OPTION_LAST_VIDEO_RENDER_TIME).j(640).xt(true).m("defaultUser").r(2).j(true);
    }

    public static boolean j(JSONObject jSONObject, String str, boolean z) {
        if (jSONObject.has(str)) {
            return jSONObject.optBoolean(str, z);
        }
        return ((Boolean) com.bytedance.sdk.openadsdk.core.v.xt().j(str, Boolean.valueOf(z))).booleanValue();
    }

    public static long j(JSONObject jSONObject, String str, long j) {
        if (jSONObject.has(str)) {
            return jSONObject.optLong(str, j);
        }
        return ((Long) com.bytedance.sdk.openadsdk.core.v.xt().j(str, Long.valueOf(j))).longValue();
    }

    public static int j(JSONObject jSONObject, String str, int i) {
        if (jSONObject.has(str)) {
            return jSONObject.optInt(str, i);
        }
        return ((Integer) com.bytedance.sdk.openadsdk.core.v.xt().j(str, Integer.valueOf(i))).intValue();
    }
}
