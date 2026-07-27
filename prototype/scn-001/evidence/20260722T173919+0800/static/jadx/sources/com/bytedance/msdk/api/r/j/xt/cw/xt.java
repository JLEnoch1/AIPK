package com.bytedance.msdk.api.r.j.xt.cw;

import android.text.TextUtils;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import com.bytedance.sdk.openadsdk.i.r;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    private final String ae;
    private final String cw;
    private final String g;
    private final String j;
    private final String m;
    private final String oq;
    private final String qv;
    private final String r;
    private final String tl;
    private final String up;
    private final String vl;
    private final String xt;

    public xt() {
        this.cw = "";
        this.j = "";
        this.xt = "";
        this.r = "";
        this.up = "";
        this.m = "";
        this.ae = "";
        this.tl = "";
        this.g = "";
        this.oq = "";
        this.qv = "";
        this.vl = "";
    }

    @Nullable
    public String cw() {
        return this.r;
    }

    public SparseArray<Object> j() {
        r rVarJ = r.j();
        rVarJ.j(AVMDLDataLoader.KeyIsLiveGetPlayCacheSec, this.cw);
        rVarJ.j(8534, this.j);
        rVarJ.j(8535, this.xt);
        rVarJ.j(8536, this.r);
        rVarJ.j(8537, this.up);
        rVarJ.j(8538, this.m);
        rVarJ.j(8539, this.ae);
        rVarJ.j(8540, this.tl);
        rVarJ.j(8541, this.g);
        rVarJ.j(8542, this.oq);
        rVarJ.j(8543, this.qv);
        rVarJ.j(8544, this.vl);
        return rVarJ.xt();
    }

    public boolean r() {
        return TextUtils.equals(this.vl, "1");
    }

    public String toString() {
        return "GMCustomInitConfig{mAppId='" + this.j + "', mAppKey='" + this.xt + "', mADNName='" + this.cw + "', mAdnInitClassName='" + this.r + "', mBannerClassName='" + this.up + "', mInterstitialClassName='" + this.m + "', mRewardClassName='" + this.ae + "', mFullVideoClassName='" + this.tl + "', mSplashClassName='" + this.g + "', mDrawClassName='" + this.qv + "', mFeedClassName='" + this.oq + "'}";
    }

    @Nullable
    public String xt() {
        return this.cw;
    }

    public xt(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        this.cw = str;
        this.j = str2;
        this.xt = str3;
        this.r = str4;
        this.up = str5;
        this.m = str6;
        this.ae = str7;
        this.tl = str8;
        this.g = str9;
        this.oq = str10;
        this.qv = str11;
        this.vl = str12;
    }

    @Nullable
    public j j(int i, int i2) {
        switch (i) {
            case 1:
                return new j(this.up, com.bytedance.msdk.api.r.j.xt.j.j.class);
            case 2:
                return new j(this.m, com.bytedance.msdk.api.r.j.xt.ae.j.class);
            case 3:
                return new j(this.g, com.bytedance.msdk.api.r.j.xt.oq.j.class);
            case 4:
            case 6:
            default:
                return null;
            case 5:
                if (i2 == 4) {
                    return new j(this.oq, com.bytedance.msdk.api.r.j.xt.tl.j.class);
                }
                if (i2 == 5) {
                    return new j(this.qv, com.bytedance.msdk.api.r.j.xt.r.j.class);
                }
                if (i2 == 3) {
                    return new j(this.up, com.bytedance.msdk.api.r.j.xt.j.j.class);
                }
                return new j(this.oq, com.bytedance.msdk.api.r.j.xt.tl.j.class);
            case 7:
                if (i2 == 6) {
                    return new j(this.ae, com.bytedance.msdk.api.r.j.xt.g.j.class);
                }
                if (i2 == 7) {
                    return new j(this.tl, com.bytedance.msdk.api.r.j.xt.up.j.class);
                }
                return new j(this.ae, com.bytedance.msdk.api.r.j.xt.g.j.class);
            case 8:
                return new j(this.tl, com.bytedance.msdk.api.r.j.xt.up.j.class);
            case 9:
                break;
            case 10:
                if (i2 == 1) {
                    return new j(this.m, com.bytedance.msdk.api.r.j.xt.ae.j.class);
                }
                if (i2 == 2) {
                    return new j(this.tl, com.bytedance.msdk.api.r.j.xt.up.j.class);
                }
                break;
        }
        return new j(this.qv, com.bytedance.msdk.api.r.j.xt.r.j.class);
    }
}
