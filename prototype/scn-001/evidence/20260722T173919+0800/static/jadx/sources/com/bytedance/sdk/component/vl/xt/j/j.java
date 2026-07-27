package com.bytedance.sdk.component.vl.xt.j;

import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.DataLoaderHelper;
import com.bykv.vk.component.ttvideo.TTVideoEngine;
import com.bykv.vk.openvk.component.video.api.cw.r;
import com.bykv.vk.openvk.component.video.api.j.xt;
import java.io.File;

/* JADX INFO: loaded from: classes2.dex */
public class j implements xt {
    private long j;
    private String xt = "tt_video_reward_full";
    private String cw = "tt_video_brand";
    private String r = "tt_video_splash";
    private String up = "tt_video_default";
    private String m = null;
    private String ae = null;
    private String tl = null;
    private String g = null;
    private String oq = null;
    private String qv = null;

    @Override // com.bykv.vk.openvk.component.video.api.j.xt
    public String cw() {
        if (this.g == null) {
            this.g = this.qv + File.separator + this.r;
            File file = new File(this.g);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.g;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j.xt
    public void j(String str) {
        if (!TextUtils.isEmpty(this.qv) && !this.qv.equals(str)) {
            this.m = null;
            this.ae = null;
            this.tl = null;
            this.g = null;
            this.oq = null;
        }
        this.qv = str;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j.xt
    public String r() {
        if (this.oq == null) {
            this.oq = this.qv + File.separator + this.up;
            File file = new File(this.oq);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.oq;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j.xt
    public void up() {
    }

    @Override // com.bykv.vk.openvk.component.video.api.j.xt
    public String xt() {
        if (this.tl == null) {
            this.tl = this.qv + File.separator + this.cw;
            File file = new File(this.tl);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.tl;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j.xt
    public long xt(r rVar) {
        return this.j;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j.xt
    public String j() {
        if (this.ae == null) {
            this.ae = this.qv + File.separator + this.xt;
            File file = new File(this.ae);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.ae;
    }

    @Override // com.bykv.vk.openvk.component.video.api.j.xt
    public boolean j(r rVar) {
        DataLoaderHelper.DataLoaderCacheInfo cacheInfoByFilePath = TTVideoEngine.getCacheInfoByFilePath(rVar.i(), rVar.up());
        if (cacheInfoByFilePath != null) {
            boolean zJy = rVar.jy();
            this.j = cacheInfoByFilePath.mCacheSizeFromZero;
            int iXt = rVar.xt() > 0 ? rVar.xt() : rVar.m();
            if (zJy) {
                iXt = (int) rVar.vl();
            }
            if (cacheInfoByFilePath.mCacheSizeFromZero >= iXt) {
                return true;
            }
        }
        return false;
    }
}
