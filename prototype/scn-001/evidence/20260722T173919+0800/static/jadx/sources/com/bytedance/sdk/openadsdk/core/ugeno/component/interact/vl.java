package com.bytedance.sdk.openadsdk.core.ugeno.component.interact;

import android.content.Context;
import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class vl extends com.bytedance.adsdk.ugeno.xt.cw<InteractWebView> {
    private String j;
    private Map<String, Object> ll;

    public vl(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    /* JADX INFO: renamed from: ae, reason: merged with bridge method [inline-methods] */
    public InteractWebView j() {
        InteractWebView interactWebView = new InteractWebView(this.xt);
        this.up = interactWebView;
        return interactWebView;
    }

    public void tl() {
        if (TextUtils.isEmpty(this.j)) {
            this.j = "https://cdn-tos-cn.bytedance.net/obj/archi/ad/play-comp/playable-component-sdk/dev/index.ecommerce.html";
        }
        ((InteractWebView) this.up).loadUrl(this.j);
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public void xt() {
        super.xt();
        Map<String, Object> mapXt = this.g.xt();
        this.ll = mapXt;
        ((InteractWebView) this.up).setUGenExtraMap(mapXt);
        ((InteractWebView) this.up).setUGenContext(this.g);
        ((InteractWebView) this.up).m();
        ((InteractWebView) this.up).ae();
        JSONObject jSONObjectOq = oq();
        if (jSONObjectOq != null) {
            com.bytedance.sdk.component.widget.xt.j jVar = new com.bytedance.sdk.component.widget.xt.j();
            jVar.j(jSONObjectOq.optInt("meta_hashcode", 0));
            ((InteractWebView) this.up).setMaterialMeta(jVar);
        }
        tl();
    }

    @Override // com.bytedance.adsdk.ugeno.xt.cw
    public void j(String str, String str2) {
        super.j(str, str2);
        str.hashCode();
        if (str.equals(MapBundleKey.MapObjKey.OBJ_SRC)) {
            if (TextUtils.isEmpty(this.j) || !this.j.startsWith("http")) {
                this.j = "https://cdn-tos-cn.bytedance.net/obj/archi/ad/play-comp/playable-component-sdk/dev/index.ecommerce.html";
            } else {
                this.j = str2;
            }
        }
    }
}
