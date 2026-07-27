package com.bytedance.sdk.openadsdk.core.nativeexpress;

import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.theme.ThemeStatusBroadcastReceiver;
import com.bytedance.sdk.openadsdk.core.activity.base.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.ln;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView;
import org.json.JSONException;

/* JADX INFO: loaded from: classes3.dex */
public abstract class BackupView extends FrameLayout implements com.bytedance.sdk.component.adexpress.theme.j {
    protected int ae;
    protected com.bytedance.sdk.openadsdk.core.dislike.ui.j cw;
    protected boolean g;
    protected Context j;
    private NativeVideoTsView jy;
    protected int m;
    protected boolean oq;
    protected String qv;
    protected Dialog r;
    protected int tl;
    protected String up;
    public com.bytedance.sdk.openadsdk.core.multipro.xt.j vl;
    protected n xt;

    public BackupView(Context context) {
        super(context);
        this.up = "embeded_ad";
        this.g = true;
        this.oq = true;
        this.vl = new com.bytedance.sdk.openadsdk.core.multipro.xt.j();
        j();
    }

    private boolean cw() {
        com.bykv.vk.openvk.component.video.api.cw.cw cwVarWs;
        n nVar = this.xt;
        return (nVar == null || nVar.wf() == 1 || (cwVarWs = ln.ws(this.xt)) == null || TextUtils.isEmpty(cwVarWs.vl())) ? false : true;
    }

    private void j() {
        setTag("tt_express_backup_fl_tag_26");
    }

    private boolean r() {
        return TextUtils.equals(this.up, "splash_ad") || TextUtils.equals(this.up, "cache_splash_ad");
    }

    private boolean xt() {
        if (r()) {
            return cw();
        }
        n nVar = this.xt;
        return nVar != null && n.xt(nVar);
    }

    public void b_(int i) {
    }

    protected String getDescription() {
        return !TextUtils.isEmpty(this.xt.hw()) ? this.xt.hw() : !TextUtils.isEmpty(this.xt.zk()) ? this.xt.zk() : "";
    }

    public n getMeta() {
        return this.xt;
    }

    protected String getNameOrSource() {
        n nVar = this.xt;
        return nVar == null ? "" : (nVar.by() == null || TextUtils.isEmpty(this.xt.by().cw())) ? !TextUtils.isEmpty(this.xt.rs()) ? this.xt.rs() : "" : this.xt.by().cw();
    }

    public float getRealHeight() {
        return ed.r(this.j, this.ae);
    }

    public float getRealWidth() {
        return ed.r(this.j, this.m);
    }

    @Override // android.view.View
    public Object getTag() {
        return "tt_express_backup_fl_tag_26";
    }

    protected String getTitle() {
        return (this.xt.by() == null || TextUtils.isEmpty(this.xt.by().cw())) ? !TextUtils.isEmpty(this.xt.rs()) ? this.xt.rs() : !TextUtils.isEmpty(this.xt.hw()) ? this.xt.hw() : "" : this.xt.by().cw();
    }

    public com.bytedance.sdk.openadsdk.core.multipro.xt.j getVideoModel() {
        return this.vl;
    }

    protected abstract void j(View view, int i, com.bytedance.sdk.openadsdk.core.tj.x xVar);

    public void setDislikeInner(com.bytedance.sdk.openadsdk.i.cw.xt.ae aeVar) {
        if (aeVar instanceof com.bytedance.sdk.openadsdk.core.dislike.ui.j) {
            this.cw = (com.bytedance.sdk.openadsdk.core.dislike.ui.j) aeVar;
        }
    }

    public void setDislikeOuter(Dialog dialog) {
        this.r = dialog;
    }

    @Override // android.view.View
    public void setTag(Object obj) {
        super.setTag("tt_express_backup_fl_tag_26");
    }

    public void setThemeChangeReceiver(ThemeStatusBroadcastReceiver themeStatusBroadcastReceiver) {
        if (themeStatusBroadcastReceiver == null) {
            return;
        }
        themeStatusBroadcastReceiver.j(this);
    }

    public void up() {
        Dialog dialog = this.r;
        if (dialog != null) {
            dialog.show();
            return;
        }
        com.bytedance.sdk.openadsdk.core.dislike.ui.j jVar = this.cw;
        if (jVar != null) {
            jVar.j();
        } else {
            TTDelegateActivity.j(getContext(), this.xt);
        }
    }

    protected void j(View view, boolean z) {
        final com.bytedance.sdk.openadsdk.core.xt.xt xtVar;
        if (view == null) {
            return;
        }
        if (z) {
            Context context = this.j;
            n nVar = this.xt;
            String str = this.up;
            xtVar = new com.bytedance.sdk.openadsdk.core.xt.j(context, nVar, str, uf.xt(str));
        } else {
            Context context2 = this.j;
            n nVar2 = this.xt;
            String str2 = this.up;
            xtVar = new com.bytedance.sdk.openadsdk.core.xt.xt(context2, nVar2, str2, uf.xt(str2));
        }
        view.setOnTouchListener(xtVar);
        view.setOnClickListener(xtVar);
        cw cwVar = new cw() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView.1
            @Override // com.bytedance.sdk.openadsdk.core.nativeexpress.cw
            public void j(View view2, int i, com.bytedance.sdk.openadsdk.core.tj.x xVar) {
                try {
                    xVar.j().put("click_extra_map", ((com.bytedance.sdk.openadsdk.core.xt.j.cw.j) xtVar.j(com.bytedance.sdk.openadsdk.core.xt.j.cw.j.class)).up());
                } catch (JSONException unused) {
                }
                BackupView.this.j(view2, i, xVar);
            }
        };
        com.bytedance.sdk.openadsdk.core.xt.j.xt.j jVar = (com.bytedance.sdk.openadsdk.core.xt.j.xt.j) xtVar.j(com.bytedance.sdk.openadsdk.core.xt.j.xt.j.class);
        if (jVar != null) {
            jVar.j(cwVar);
            jVar.j(z ? 2 : 1);
        }
    }

    protected void xt(int i) {
        this.oq = com.bytedance.sdk.openadsdk.core.v.xt().r(this.tl);
        int iAe = com.bytedance.sdk.openadsdk.core.v.xt().ae(i);
        if (3 == iAe) {
            this.g = false;
            return;
        }
        if (1 != iAe || !com.bytedance.sdk.component.utils.ws.r(this.j)) {
            if (2 == iAe) {
                if (com.bytedance.sdk.component.utils.ws.up(this.j) || com.bytedance.sdk.component.utils.ws.r(this.j) || com.bytedance.sdk.component.utils.ws.m(this.j)) {
                    this.g = true;
                    return;
                }
                return;
            }
            if (5 != iAe) {
                return;
            }
            if (!com.bytedance.sdk.component.utils.ws.r(this.j) && !com.bytedance.sdk.component.utils.ws.m(this.j)) {
                return;
            }
        }
        this.g = true;
    }

    protected View j(final NativeExpressView nativeExpressView) {
        NativeVideoTsView nativeVideoTsView;
        NativeVideoTsView nativeVideoTsView2 = this.jy;
        if (nativeVideoTsView2 != null) {
            return nativeVideoTsView2;
        }
        if (this.xt != null && this.j != null) {
            if (xt()) {
                try {
                    NativeVideoTsView nativeVideoTsViewJ = j(this.j, this.xt, this.up, true, false);
                    this.jy = nativeVideoTsViewJ;
                    nativeVideoTsViewJ.setAdCreativeClickListener(new NativeVideoTsView.j() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView.2
                        @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.j
                        public void j(View view, int i) {
                            j expressInteractionListener = nativeExpressView.getExpressInteractionListener();
                            if (expressInteractionListener == null) {
                                return;
                            }
                            expressInteractionListener.j(view, i);
                        }
                    });
                    this.jy.setVideoCacheUrl(this.qv);
                    this.jy.setControllerStatusCallBack(new NativeVideoTsView.r() { // from class: com.bytedance.sdk.openadsdk.core.nativeexpress.BackupView.3
                        @Override // com.bytedance.sdk.openadsdk.core.video.nativevideo.NativeVideoTsView.r
                        public void j(boolean z, long j, long j2, long j3, boolean z2, boolean z3) {
                            com.bytedance.sdk.openadsdk.core.multipro.xt.j jVar = BackupView.this.vl;
                            jVar.j = z;
                            jVar.up = j;
                            jVar.m = j2;
                            jVar.ae = j3;
                            jVar.r = z2;
                            jVar.tl = z3;
                        }
                    });
                    this.jy.setIsAutoPlay(this.g);
                    this.jy.setIsQuiet(this.oq);
                } catch (Throwable unused) {
                    this.jy = null;
                }
            }
            if (xt() && (nativeVideoTsView = this.jy) != null && nativeVideoTsView.j(0L, true, false)) {
                return this.jy;
            }
        }
        return null;
    }

    protected NativeVideoTsView j(Context context, n nVar, String str, boolean z, boolean z2) {
        return new NativeVideoTsView(context, nVar, str, z, z2);
    }

    protected void j(View view) {
        if (ln.ws(this.xt) == null || view == null) {
            return;
        }
        j(view, this.xt.k() == 1 && this.g);
    }
}
