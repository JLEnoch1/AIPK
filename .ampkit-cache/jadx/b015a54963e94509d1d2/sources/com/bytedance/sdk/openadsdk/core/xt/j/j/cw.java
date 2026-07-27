package com.bytedance.sdk.openadsdk.core.xt.j.j;

import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.bytedance.sdk.component.utils.ws;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.ae;
import com.bytedance.sdk.openadsdk.core.x;
import com.bytedance.sdk.openadsdk.core.xt.j.j.j;
import com.umeng.analytics.pro.f;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class cw extends j {
    private ae ae;
    private int m;
    private boolean tl;

    private boolean g() {
        if (this.j == null || oq() || !n.xt(this.j)) {
            return false;
        }
        if (this.m == 0) {
            this.m = uf.tl(this.j);
        }
        up();
        ae();
        m();
        if (this.m == 5 && qv() && ae() && !up() && !m()) {
            return false;
        }
        int i = this.m;
        return i == 1 || i == 2 || i == 5;
    }

    private boolean oq() {
        return this.tl;
    }

    private boolean qv() {
        n nVar = this.j;
        return nVar != null && nVar.k() == 1 && n.xt(this.j);
    }

    private boolean tl() {
        return g() && xt(this.r) && !this.up.xt();
    }

    private boolean xt(View view) {
        if (view == null) {
            return false;
        }
        if ((view instanceof NativeVideoTsView) || view.getId() == 2114387961 || view.getId() == 2114387670 || view.getId() == 2114387957 || view.getId() == 2114387770 || view.getId() == 2114387692 || view.getId() == 2114387632) {
            return true;
        }
        if (!(view instanceof ViewGroup)) {
            return false;
        }
        int i = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i >= viewGroup.getChildCount()) {
                return false;
            }
            if (xt(viewGroup.getChildAt(i))) {
                return true;
            }
            i++;
        }
    }

    protected boolean ae() {
        n nVar = this.j;
        if (nVar == null) {
            return true;
        }
        int iAe = v.xt().ae(uf.g(nVar));
        if (iAe == 1) {
            return ws.r(this.xt);
        }
        if (iAe == 2) {
            return ws.up(this.xt) || ws.r(this.xt) || ws.m(this.xt);
        }
        if (iAe != 3) {
            return iAe != 5 || ws.r(this.xt) || ws.m(this.xt);
        }
        return false;
    }

    public boolean m() {
        ae aeVar = this.ae;
        if (aeVar == null) {
            return false;
        }
        return aeVar.xt();
    }

    public boolean up() {
        ae aeVar = this.ae;
        if (aeVar == null) {
            return false;
        }
        return aeVar.j();
    }

    @Override // com.bytedance.sdk.openadsdk.core.xt.j.j.j, com.bytedance.sdk.openadsdk.core.xt.j.j
    public int j(Map<String, Object> map, com.bytedance.sdk.openadsdk.core.xt.j.cw cwVar) {
        boolean z;
        xt(this.j.jl());
        cw();
        final j.InterfaceC0376j interfaceC0376jJ = this.up.j();
        com.bytedance.sdk.openadsdk.l.ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.xt.j.j.cw.1
            @Override // java.lang.Runnable
            public void run() {
                j.InterfaceC0376j interfaceC0376j = interfaceC0376jJ;
                if (interfaceC0376j != null) {
                    interfaceC0376j.j(((com.bytedance.sdk.openadsdk.core.xt.j.j) cw.this).r, cw.this.up.cw());
                }
            }
        });
        Map<String, Object> mapTl = this.up.tl();
        String strTj = this.cw.tj();
        if (TextUtils.isEmpty(strTj)) {
            strTj = "clickEvent";
        }
        String str = strTj;
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        mapTl.put("click_from_uchain", 1);
        mapTl.put("event_type", str);
        uf.a();
        HashMap map2 = new HashMap();
        map2.put("material_meta", this.j);
        map2.put("click_chain", cwVar);
        map2.put("dpa_tag", this.cw.kt());
        map2.put(f.X, this.xt);
        map2.put("event_tag", this.up.g());
        map2.put("source", Integer.valueOf(this.up.ae()));
        map2.put("view", this.r);
        View view = this.r;
        if (view instanceof TextView) {
            CharSequence text = ((TextView) view).getText();
            z = text != null && (text.toString().contains("下载") || text.toString().contains("安装"));
            if (this.r instanceof Button) {
                z = true;
            }
        } else {
            z = false;
        }
        map2.put("is_click_button", Boolean.valueOf(z || this.cw.j()));
        map2.put("handle_chain_data", map);
        com.bytedance.sdk.openadsdk.core.qv.xt.cw cwVarM = this.up.m();
        if (cwVarM != null) {
            map2.put("download_adapter", cwVarM);
            map2.put("is_market_covert", Boolean.valueOf(cwVarM.cw()));
            map2.putAll(cwVarM.up());
        }
        Map<String, Object> mapJ = com.bytedance.sdk.component.qv.up.j.j().j(this.j.hashCode() + this.j.ej());
        this.ae = (ae) x.j(this.j.hm(), ae.class);
        Object objRemove = mapJ.remove("is_express_ad");
        if (objRemove instanceof Boolean) {
            this.tl = ((Boolean) objRemove).booleanValue();
        }
        map2.put("is_video_lp", Boolean.valueOf(tl()));
        map2.putAll(mapJ);
        Boolean bool = Boolean.FALSE;
        map2.put("convert_from_downloader", bool);
        map2.put("convert_from_landing_page", Boolean.valueOf(this.up.xt()));
        map2.put("pip_controller", this.up.vl());
        com.bytedance.sdk.openadsdk.core.g.j.j.xt.j jVar = new com.bytedance.sdk.openadsdk.core.g.j.j.xt.j(this.j, this.xt, this.up.g(), this.up.ae());
        jVar.j(!tl() && this.up.r());
        jVar.xt(this.up.oq());
        map2.put("is_open_web_page", bool);
        jVar.xt(map2);
        map2.put("activity_type", Integer.valueOf(uf.j(jVar.j())));
        map2.put("is_feed_register_direct_download", Boolean.valueOf(this.cw.j()));
        com.bytedance.sdk.openadsdk.core.g.j.r.j.j(this.j, mapTl, str, map2, this.up.g(), new HashMap());
        r();
        return 0;
    }
}
