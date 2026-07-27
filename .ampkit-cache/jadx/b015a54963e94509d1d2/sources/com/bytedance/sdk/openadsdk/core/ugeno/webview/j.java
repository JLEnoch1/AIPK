package com.bytedance.sdk.openadsdk.core.ugeno.webview;

import android.content.Context;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bytedance.adsdk.ugeno.xt.cw;

/* JADX INFO: loaded from: classes3.dex */
public class j extends cw<PageWebView> {
    private String j;

    public j(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    /* JADX INFO: renamed from: ae, reason: merged with bridge method [inline-methods] */
    public PageWebView j() {
        return new PageWebView(this.xt);
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public void xt() {
        super.xt();
        ((PageWebView) this.up).setMeta(com.bytedance.sdk.openadsdk.core.j.j(oq()));
        ((PageWebView) this.up).xt(oq());
        ((PageWebView) this.up).setUGenContext(this.g);
        ((PageWebView) this.up).j();
        ((PageWebView) this.up).j(this.j);
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public void j(String str, String str2) {
        super.j(str, str2);
        str.hashCode();
        if (str.equals(MapBundleKey.MapObjKey.OBJ_SRC)) {
            this.j = str2;
        }
    }
}
