package com.bytedance.sdk.openadsdk.core.ugeno.component.interact;

import android.view.View;
import android.view.ViewGroup;
import com.baidu.mapapi.SDKInitializer;
import com.bytedance.sdk.openadsdk.core.rn.rn;
import com.bytedance.sdk.openadsdk.core.tj.a;
import com.bytedance.sdk.openadsdk.core.tj.n;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class m extends xt {
    private final ae ae;
    private final com.bytedance.sdk.openadsdk.core.f.xt m;
    private PlayableFeedWebView up;

    public m(n nVar, boolean z, j jVar, cw cwVar) {
        super(nVar, jVar, cwVar);
        this.ae = new ae() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.component.interact.m.1
            @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.interact.ae
            public void cw() {
                m.this.up.tl();
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.interact.ae
            public void j() {
                if (m.this.up != null) {
                    m.this.up.m();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.interact.ae
            public void r() {
                if (a.j() && m.this.m != null) {
                    m.this.m.j(m.this.j);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.interact.ae
            public void xt() {
                if (m.this.up != null) {
                    m.this.up.ae();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.interact.ae
            public void j(boolean z2) {
                if (m.this.up != null) {
                    m.this.up.j(z2);
                }
            }
        };
        this.m = new com.bytedance.sdk.openadsdk.core.f.xt(nVar);
        this.r = z;
    }

    public boolean cw() {
        return a.xt(this.j);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.interact.xt
    protected int j() {
        return 0;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.interact.xt
    public boolean j(int i, int i2) {
        return true;
    }

    public void r() {
        PlayableFeedWebView playableFeedWebView = this.up;
        if (playableFeedWebView != null) {
            playableFeedWebView.destroy();
        }
    }

    public void j(final ViewGroup viewGroup, final View view, final boolean z) {
        if (viewGroup == null) {
            HashMap map = new HashMap();
            map.put("render_type", Integer.valueOf(j()));
            map.put(SDKInitializer.SDK_BROADTCAST_INTENT_EXTRA_INFO_KEY_ERROR_CODE, 100);
            this.cw.j(false, (Map<String, Object>) map);
            return;
        }
        this.cw.j(j());
        PlayableFeedWebView playableFeedWebView = new PlayableFeedWebView(this.m, viewGroup);
        this.up = playableFeedWebView;
        this.m.j(playableFeedWebView);
        this.up.setMaterialMeta(rn.j(this.j));
        this.up.setEasyPlayableListener(this.xt);
        viewGroup.post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ugeno.component.interact.m.2
            @Override // java.lang.Runnable
            public void run() {
                m mVar = m.this;
                mVar.j(viewGroup, view, mVar.up, z, false, null, null);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.ugeno.component.interact.xt
    public ae xt() {
        return this.ae;
    }

    public void j(com.bytedance.sdk.openadsdk.ch.j.xt.j.xt xtVar) {
        this.m.j(xtVar);
    }
}
