package com.bykv.vk.openvk.component.video.j.xt.up;

import com.bykv.vk.openvk.component.video.j.xt.g;
import com.bytedance.sdk.component.xt.j.av;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class m extends j {
    private av cw;

    public m(av avVar, up upVar) {
        com.bytedance.sdk.component.xt.j.m mVarAe;
        this.cw = avVar;
        this.j = new ArrayList();
        if (avVar != null && (mVarAe = avVar.ae()) != null) {
            for (int i = 0; i < mVarAe.j(); i++) {
                this.j.add(new g.xt(mVarAe.j(i), mVarAe.xt(i)));
            }
        }
        this.xt = upVar;
    }

    @Override // com.bykv.vk.openvk.component.video.j.xt.up.j
    public List<g.xt> cw() {
        return this.j;
    }

    @Override // com.bykv.vk.openvk.component.video.j.xt.up.j
    public int j() {
        return this.cw.cw();
    }

    @Override // com.bykv.vk.openvk.component.video.j.xt.up.j
    public String m() {
        return j(this.cw.cw());
    }

    @Override // com.bykv.vk.openvk.component.video.j.xt.up.j
    public InputStream r() {
        return this.cw.m().cw();
    }

    @Override // com.bykv.vk.openvk.component.video.j.xt.up.j
    public String up() {
        av avVar = this.cw;
        return (avVar == null || avVar.tl() == null) ? "http/1.1" : this.cw.tl().toString();
    }

    @Override // com.bykv.vk.openvk.component.video.j.xt.up.j
    public boolean xt() {
        return this.cw.cw() >= 200 && this.cw.cw() < 300;
    }

    @Override // com.bykv.vk.openvk.component.video.j.xt.up.j
    public String j(String str, String str2) {
        return j(str) != null ? j(str).xt : str2;
    }
}
