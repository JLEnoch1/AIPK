package com.bytedance.sdk.openadsdk.core.xt.j.xt;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.widget.Toast;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.bytedance.sdk.component.utils.a;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.component.utils.xt;
import com.bytedance.sdk.openadsdk.core.jy.m;
import com.bytedance.sdk.openadsdk.core.rn.tj;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.s;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.xp;
import com.bytedance.sdk.openadsdk.core.v;
import com.bytedance.sdk.openadsdk.l.ae;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import com.umeng.commonsdk.framework.UMModuleRegister;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class up {
    private static volatile boolean tl = false;
    private xp ae;
    private final Context cw;
    private Toast j;
    private boolean m;
    private int r;
    private String up;
    private final n xt;

    public interface j {
        void j();

        void xt();
    }

    class xt implements s.cw<JSONObject> {
        private final j j;
        private final Toast r;
        private final xp xt;

        xt(j jVar, xp xpVar, Toast toast) {
            this.j = jVar;
            this.xt = xpVar;
            this.r = toast;
        }

        @Override // com.bytedance.sdk.openadsdk.core.s.cw
        public void j(int i, String str) {
            vl.xt("WechatClickHandler", "getWechatLink failed:" + i + ", " + str);
            this.xt.xt(0);
            Toast toast = this.r;
            if (toast != null) {
                toast.cancel();
            }
            j jVar = this.j;
            if (jVar != null) {
                jVar.xt();
            }
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.bytedance.sdk.openadsdk.core.s.cw
        public void j(JSONObject jSONObject) {
            String strOptString = jSONObject.optString("scheme");
            if (!TextUtils.isEmpty(strOptString)) {
                up.this.j(strOptString, this.xt, this.j);
            } else {
                j(MediaPlayer.MEDIA_PLAYER_OPTION_BASEPLAYER_AUDIO_BUFLEN, " scheme is null!");
            }
        }
    }

    public up(n nVar, Context context) {
        this.xt = nVar;
        this.cw = context;
    }

    public up xt(boolean z) {
        this.m = z;
        return this;
    }

    private int xt(j jVar) {
        xp xpVarAl;
        n nVar = this.xt;
        if (nVar == null || (xpVarAl = nVar.al()) == null) {
            return 0;
        }
        if (xpVarAl.m() != 1 || !r.cw().j()) {
            return 1;
        }
        if (TextUtils.isEmpty(xpVarAl.ae())) {
            return 0;
        }
        j(jVar, xpVarAl);
        return 2;
    }

    public static boolean j() {
        return tl;
    }

    public static void j(boolean z) {
        tl = z;
    }

    public up j(String str) {
        this.up = str;
        return this;
    }

    public up j(int i) {
        this.r = i;
        return this;
    }

    public boolean j(j jVar) {
        int iXt;
        if (this.ae == null) {
            n nVar = this.xt;
            this.ae = nVar != null ? nVar.al() : null;
        }
        xp xpVar = this.ae;
        if (xpVar == null) {
            return false;
        }
        int iXt2 = xpVar.xt();
        if (iXt2 != 1) {
            if (iXt2 != 2 || (iXt = xt(jVar)) == 0) {
                return false;
            }
            if (iXt == 2) {
                return true;
            }
            if (TextUtils.isEmpty(this.ae.j())) {
                return false;
            }
            j(jVar, this.ae, 2000L);
            return true;
        }
        if (this.m && (TextUtils.isEmpty(this.ae.tl()) || xt(jVar) == 2)) {
            return true;
        }
        return false;
    }

    private void xt() {
        ae.j(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.xt.j.xt.up.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (up.this.j != null) {
                        up.this.j.cancel();
                    }
                    up upVar = up.this;
                    upVar.j = a.j(upVar.cw, "即将跳转微信...", 1, 17, 0, 0);
                    up.this.j.show();
                } catch (Throwable th) {
                    vl.cw("toast error:" + th.getMessage());
                }
            }
        });
    }

    private void j(final j jVar, xp xpVar) {
        xt();
        v.j().j(xpVar, this.xt.yb(), this.xt.os(), new xt(jVar, xpVar, this.j) { // from class: com.bytedance.sdk.openadsdk.core.xt.j.xt.up.1
            @Override // com.bytedance.sdk.openadsdk.core.xt.j.xt.up.xt, com.bytedance.sdk.openadsdk.core.s.cw
            public void j(JSONObject jSONObject) {
                String strOptString = jSONObject.optString("userName");
                String strOptString2 = jSONObject.optString(FileAttachment.KEY_PATH);
                if (TextUtils.isEmpty(strOptString)) {
                    j(MediaPlayer.MEDIA_PLAYER_OPTION_BASEPLAYER_AUDIO_BUFLEN, " userName or path is null!");
                    return;
                }
                if (up.this.j != null) {
                    up.this.j.cancel();
                }
                r.cw().j(up.this.xt, strOptString, strOptString2, jVar, up.this.up, up.this.m);
            }
        }, 1, 2000L);
    }

    private void j(j jVar, xp xpVar, long j2) {
        xt();
        v.j().j(xpVar, this.xt.yb(), this.xt.os(), new xt(jVar, xpVar, this.j), 2, j2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(String str, final xp xpVar, final j jVar) {
        Toast toast = this.j;
        if (toast != null) {
            toast.cancel();
        }
        Uri uri = Uri.parse(str);
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        intent.addFlags(268435456);
        final String strJ = tj.xt(this.xt) ? this.up : uf.j(this.r);
        com.bytedance.sdk.component.utils.xt.j(this.cw, intent, new xt.j() { // from class: com.bytedance.sdk.openadsdk.core.xt.j.xt.up.3
            @Override // com.bytedance.sdk.component.utils.xt.j
            public void j() {
                xpVar.xt(1);
                com.bytedance.sdk.openadsdk.core.jy.cw.j(up.this.xt, strJ, "deeplink_success_realtime", (Throwable) null);
                HashMap map = new HashMap();
                map.put("source", "WechatClickProcesser");
                com.bytedance.sdk.openadsdk.core.jy.cw.tl(up.this.xt, strJ, "open_url_app", map);
                m.j().j(up.this.xt, strJ, false);
                j jVar2 = jVar;
                if (jVar2 != null) {
                    jVar2.j();
                }
            }

            @Override // com.bytedance.sdk.component.utils.xt.j
            public void j(Throwable th) {
                xpVar.xt(0);
                j jVar2 = jVar;
                if (jVar2 != null) {
                    jVar2.xt();
                }
            }
        }, TextUtils.equals("main", UMModuleRegister.INNER));
    }
}
