package com.bytedance.adsdk.ugeno.up.xt;

import android.text.TextUtils;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.bytedance.adsdk.ugeno.up.m;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class up extends j {
    public up(com.bytedance.adsdk.ugeno.xt.cw cwVar, String str, m.j jVar) {
        super(cwVar, str, jVar);
    }

    @Override // com.bytedance.adsdk.ugeno.up.xt.j
    public void j() {
        Map<String, String> map = this.m;
        if (map == null || map.size() <= 0) {
            return;
        }
        String str = this.m.get("id");
        if (TextUtils.isEmpty(str)) {
            j(this.cw);
            return;
        }
        com.bytedance.adsdk.ugeno.xt.cw cwVar = this.cw;
        com.bytedance.adsdk.ugeno.xt.cw cwVarXt = cwVar.xt(cwVar);
        if (cwVarXt == null) {
            return;
        }
        j(cwVarXt.r(str));
    }

    private void j(com.bytedance.adsdk.ugeno.xt.cw cwVar) {
        if (cwVar == null) {
            return;
        }
        for (String str : this.m.keySet()) {
            if (!TextUtils.isEmpty(str) && !TextUtils.equals(str, "id")) {
                cwVar.j(str, this.m.get(str));
            }
        }
        cwVar.j(this.m.containsKey(MediaFormat.KEY_WIDTH), this.m.containsKey(MediaFormat.KEY_HEIGHT));
        cwVar.xt();
    }
}
