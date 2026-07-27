package com.bykv.vk.openvk.component.video.j.xt.up;

import android.text.TextUtils;
import com.bytedance.sdk.component.xt.j.av;
import com.bytedance.sdk.component.xt.j.vl;
import com.bytedance.sdk.component.xt.j.ws;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class r implements xt {
    private vl j;

    public r() {
        this.j = null;
        this.j = com.bykv.vk.openvk.component.video.api.cw.cw();
    }

    @Override // com.bykv.vk.openvk.component.video.j.xt.up.xt
    public j j(up upVar) throws IOException {
        ws.j jVar = new ws.j();
        try {
            Map<String, String> map = upVar.up;
            if (map != null) {
                for (Map.Entry<String, String> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (!TextUtils.isEmpty(key)) {
                        String value = entry.getValue();
                        if (value == null) {
                            value = "";
                        }
                        jVar.xt(key, value);
                    }
                }
            }
            av avVarJ = this.j.j(jVar.j(upVar.xt).j().xt()).j();
            com.bykv.vk.openvk.component.video.api.m.cw.j("NetworkSoureVolleyImpl", "response code = ", Integer.valueOf(avVarJ.cw()));
            return new m(avVarJ, upVar);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
            return null;
        }
    }
}
