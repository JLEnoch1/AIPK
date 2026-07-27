package com.bytedance.sdk.openadsdk.core.video.j;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.SurfaceHolder;
import com.bykv.vk.openvk.component.video.api.cw.r;
import com.bykv.vk.openvk.component.video.api.r.cw;
import com.bykv.vk.openvk.component.video.api.renderview.SSRenderTextureView;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.tl;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.kt.ws;
import com.bytedance.sdk.openadsdk.core.multipro.xt.j;
import com.bytedance.sdk.openadsdk.core.rn.uf;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.q;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.m;
import com.bytedance.sdk.openadsdk.core.video.nativevideo.xt;
import com.bytedance.sdk.openadsdk.l.g;
import com.bytedance.sdk.openadsdk.l.oq;
import com.bytedance.sdk.openadsdk.m.cw.i;
import com.bytedance.sdk.openadsdk.upie.video.lottie.UpieVideoView;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class j implements cw, l.j, j.InterfaceC0343j, xt {
    protected long av;
    private long ch;
    protected SurfaceTexture cw;
    protected r f;
    protected WeakReference<Context> g;
    protected n m;
    protected List<Runnable> qv;
    protected com.bykv.vk.openvk.component.video.api.j r;
    private long s;
    protected m up;
    protected InterfaceC0368j v;
    protected SurfaceHolder xt;
    protected final l j = new l(Looper.getMainLooper(), this);
    protected long ae = 0;
    protected long tl = 0;
    protected boolean oq = false;
    protected boolean vl = true;
    protected long jy = 0;
    protected boolean ws = false;
    protected boolean az = false;
    protected boolean i = false;
    protected volatile boolean w = false;
    protected boolean mi = false;
    protected boolean kt = false;
    public com.bytedance.sdk.openadsdk.m.xt.j tj = new com.bytedance.sdk.openadsdk.m.xt.j();
    protected Runnable x = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.j.j.1
        @Override // java.lang.Runnable
        public void run() {
            vl.j("BaseController", "resumeVideo: run ", Boolean.valueOf(j.this.oq));
            j.this.ed();
        }
    };

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.video.j.j$j, reason: collision with other inner class name */
    public interface InterfaceC0368j {
        void j(long j, long j2);
    }

    private long up(long j) {
        long jQv = qv();
        return rn() ? j(jQv, j) : jQv;
    }

    private boolean v() {
        m mVar = this.up;
        if (mVar == null) {
            return false;
        }
        com.bykv.vk.openvk.component.video.api.renderview.xt xtVarI = mVar.i();
        return (xtVarI instanceof SSRenderTextureView) || (xtVarI instanceof UpieVideoView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void x() {
        Iterator it = new ArrayList(this.qv).iterator();
        while (it.hasNext()) {
            ((Runnable) it.next()).run();
        }
        this.qv.clear();
    }

    public boolean a() {
        return true;
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public boolean av() {
        return this.az;
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public m w() {
        return this.up;
    }

    protected long cw(r rVar) {
        com.bykv.vk.openvk.component.video.api.cw.cw cwVarCh;
        if (rVar == null || (cwVarCh = rVar.ch()) == null) {
            return 0L;
        }
        int iTz = this.m.tz();
        n nVar = this.m;
        if (nVar != null) {
            int iTl = uf.tl(nVar);
            if (!xt(iTz)) {
                return 0L;
            }
            if ((iTl != 7 && iTl != 8) || q.j(this.m)) {
                return 0L;
            }
        }
        double dAe = cwVarCh.ae();
        if (dAe < 0.0d || dAe >= cwVarCh.m()) {
            return 0L;
        }
        long jXt = g.j(rVar.w()).xt(rVar);
        int iAv = cwVarCh.av();
        if (!(iAv > 0 && jXt >= ((long) iAv))) {
            return 0L;
        }
        long j = (long) (dAe * 1000.0d);
        this.ch = j;
        return j;
    }

    protected void ed() {
        this.j.postAtFrontOfQueue(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.j.j.3
            @Override // java.lang.Runnable
            public void run() {
                j jVar = j.this;
                if (jVar.r != null) {
                    vl.j("BaseController", "resumeVideo: execResumePlay", Boolean.valueOf(jVar.oq));
                    j.this.r.xt();
                }
            }
        });
    }

    protected void g(boolean z) {
        this.kt = z;
    }

    protected int gq() {
        int i = q.j(this.m) ? 3 : 0;
        if (rn()) {
            return 3;
        }
        return i;
    }

    public boolean gx() {
        return this.vl;
    }

    public boolean h() {
        if ((!this.up.jy() || !this.oq) && !oq.j(this.m) && !com.bytedance.sdk.openadsdk.up.j.xt(this.m)) {
            j("not exec pending");
            return false;
        }
        tl(false);
        uf();
        return true;
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public com.bykv.vk.openvk.component.video.api.j i() {
        return this.r;
    }

    @Override // com.bytedance.sdk.component.utils.l.j
    public void j(Message message) {
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public boolean kt() {
        return this.mi;
    }

    protected boolean l() {
        WeakReference<Context> weakReference = this.g;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    @Override // com.bytedance.sdk.openadsdk.core.multipro.xt.j.InterfaceC0343j
    public com.bytedance.sdk.openadsdk.core.multipro.xt.j la() {
        com.bytedance.sdk.openadsdk.core.multipro.xt.j jVar = new com.bytedance.sdk.openadsdk.core.multipro.xt.j();
        jVar.ae = this.ae;
        jVar.j = kt();
        jVar.tl = mi();
        jVar.r = tj();
        return jVar;
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public boolean mi() {
        return this.i;
    }

    protected void n() {
        i.j jVar = new i.j();
        long jWs = ws();
        jVar.j(up(jWs));
        jVar.cw(jWs);
        jVar.xt(vl());
        jVar.m(jy());
        r rVarXt = com.bytedance.sdk.openadsdk.m.xt.r.xt(this.up);
        if (rVarXt != null) {
            rVarXt.j("EXTRA_PLAY_ACTION", ol());
        }
        com.bytedance.sdk.openadsdk.m.xt.r.r(this.up, jVar);
    }

    protected void nd() {
        i.j jVar = new i.j();
        long jWs = ws();
        jVar.j(up(jWs));
        jVar.cw(jWs);
        jVar.xt(vl());
        r rVarXt = com.bytedance.sdk.openadsdk.m.xt.r.xt(this.up);
        if (rVarXt != null) {
            rVarXt.j("EXTRA_PLAY_ACTION", ol());
        }
        xt(w(), jVar);
    }

    protected Map<String, Object> ol() {
        return null;
    }

    protected void oq(boolean z) {
        i.j jVar = new i.j();
        jVar.xt(true);
        jVar.cw(z);
        r rVarXt = com.bytedance.sdk.openadsdk.m.xt.r.xt(this.up);
        if (rVarXt != null) {
            rVarXt.j("EXTRA_PLAY_START", ol());
        }
        cw(this.up, jVar);
    }

    @Override // com.bytedance.sdk.openadsdk.core.multipro.xt.j.InterfaceC0343j
    public boolean p() {
        return false;
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public long qv() {
        return this.ae;
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void r(long j) {
        this.av = j;
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public boolean r() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void rh() {
        if (this.f == null) {
            return;
        }
        this.tj.cw(1);
        this.f.j("EXTRA_PLAY_START", ol());
        com.bytedance.sdk.openadsdk.m.xt.r.j(this.m, (com.bykv.vk.openvk.component.video.api.xt.j) this.up, this.f, true);
    }

    public boolean rn() {
        return this.ch > 0;
    }

    protected void s() {
        if (this.r == null) {
            return;
        }
        if (v()) {
            SurfaceTexture surfaceTexture = this.cw;
            if (surfaceTexture == null || surfaceTexture == this.r.tl()) {
                return;
            }
            this.r.j(this.cw);
            return;
        }
        SurfaceHolder surfaceHolder = this.xt;
        if (surfaceHolder == null || surfaceHolder == this.r.ae()) {
            return;
        }
        this.r.j(this.xt);
    }

    public void tl(boolean z) {
        this.w = z;
    }

    protected void uf() {
        vl.j("BaseController", "execPendingActions: before ");
        List<Runnable> list = this.qv;
        if (list == null || list.isEmpty() || this.w) {
            return;
        }
        vl.j("BaseController", "execPendingActions:  exec");
        tl.xt().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.video.j.j.2
            @Override // java.lang.Runnable
            public void run() {
                j.this.x();
            }
        });
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public boolean up() {
        return false;
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public long vl() {
        if (i() == null) {
            return 0L;
        }
        return i().av();
    }

    public long wq() {
        return this.ch;
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public long ws() {
        com.bykv.vk.openvk.component.video.api.j jVar = this.r;
        if (jVar == null) {
            return 0L;
        }
        return jVar.w();
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void xt(long j) {
        this.ae = j;
        long j2 = this.tl;
        if (j2 > j) {
            j = j2;
        }
        this.tl = j;
    }

    public boolean xt(int i) {
        return i == 6 || i == 8 || i == 9;
    }

    protected void j(Runnable runnable) {
        if (runnable == null || this.m == null) {
            return;
        }
        if ((this.up.jy() && this.oq) || oq.j(this.m) || com.bytedance.sdk.openadsdk.up.j.xt(this.m)) {
            runnable.run();
        } else {
            xt(runnable);
        }
    }

    public void r(int i) {
        com.bykv.vk.openvk.component.video.api.j jVar = this.r;
        if (jVar != null) {
            jVar.xt(i);
        }
    }

    protected void xt(Runnable runnable) {
        if (this.qv == null) {
            this.qv = new ArrayList();
        }
        this.qv.add(runnable);
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.j
    public void xt(com.bykv.vk.openvk.component.video.api.r.xt xtVar, SurfaceHolder surfaceHolder) {
        this.oq = false;
        this.xt = null;
        com.bykv.vk.openvk.component.video.api.j jVar = this.r;
        if (jVar != null) {
            jVar.xt(false);
        }
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.j
    public void j(com.bykv.vk.openvk.component.video.api.r.xt xtVar, SurfaceHolder surfaceHolder) {
        this.oq = true;
        this.xt = surfaceHolder;
        com.bykv.vk.openvk.component.video.api.j jVar = this.r;
        if (jVar == null) {
            return;
        }
        if (jVar != null) {
            jVar.j(surfaceHolder);
        }
        vl.j("BaseController", "surfaceCreated: ");
        uf();
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.j
    public void xt(com.bykv.vk.openvk.component.video.api.r.xt xtVar, SurfaceTexture surfaceTexture) {
        this.oq = false;
        vl.j("BaseController", "surfaceTextureDestroyed: ");
        com.bykv.vk.openvk.component.video.api.j jVar = this.r;
        if (jVar != null) {
            jVar.xt(false);
        }
        this.cw = null;
        uf();
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void cw(long j) {
        this.jy = j;
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void cw(boolean z) {
        this.mi = z;
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.j
    public void j(com.bykv.vk.openvk.component.video.api.r.xt xtVar, SurfaceTexture surfaceTexture) {
        this.oq = true;
        this.cw = surfaceTexture;
        com.bykv.vk.openvk.component.video.api.j jVar = this.r;
        if (jVar != null) {
            jVar.j(surfaceTexture);
            this.r.xt(this.oq);
        }
        vl.j("BaseController", "surfaceTextureCreated: ");
        uf();
    }

    public void cw(int i) {
        if (this.tj.r(1)) {
            if (!this.vl) {
                i *= 10;
            }
            j(-900001, i, "only play start", (JSONArray) null);
        }
        JSONArray jSONArray = new JSONArray();
        if (this.tj.j(1)) {
            return;
        }
        String strXt = uf.xt(this.m);
        JSONObject jSONObjectJ = j(4, strXt);
        if (jSONObjectJ != null) {
            jSONArray.put(jSONObjectJ);
        }
        JSONObject jSONObjectJ2 = j(2, strXt);
        if (jSONObjectJ2 != null) {
            jSONArray.put(jSONObjectJ2);
        }
        JSONObject jSONObjectJ3 = j(8, strXt);
        if (jSONObjectJ3 != null) {
            jSONArray.put(jSONObjectJ3);
        }
        JSONObject jSONObjectJ4 = j(32, strXt);
        if (jSONObjectJ4 != null) {
            jSONArray.put(jSONObjectJ4);
        }
        JSONObject jSONObjectJ5 = j(64, strXt);
        if (jSONObjectJ5 != null) {
            jSONArray.put(jSONObjectJ5);
        }
        JSONObject jSONObjectJ6 = j(128, strXt);
        if (jSONObjectJ6 != null) {
            jSONArray.put(jSONObjectJ6);
        }
        j(-900002, -701, "lack play start", jSONArray);
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void xt(boolean z) {
        this.i = z;
        com.bykv.vk.openvk.component.video.api.j jVar = this.r;
        if (jVar != null) {
            jVar.j(z);
        }
    }

    public void xt(com.bykv.vk.openvk.component.video.api.xt.j jVar, i.j jVar2) {
        this.tj.cw(8);
        com.bytedance.sdk.openadsdk.m.xt.r.xt(w(), jVar2);
    }

    @Override // com.bykv.vk.openvk.component.video.api.r.cw
    public void j(boolean z) {
        this.vl = z;
        m mVar = this.up;
        if (mVar != null) {
            mVar.r(z);
        }
    }

    public long j(long j, long j2) {
        long jWq = wq();
        if (!cw() && (j == jWq || j - jWq < 0 || j == 0)) {
            return 0L;
        }
        n nVar = this.m;
        if (nVar == null) {
            return j;
        }
        if (nVar.to() == 2 && j2 > 60000) {
            if (this.ws) {
                long j3 = j2 - 60000;
                long j4 = this.s;
                if (j - j4 >= j3) {
                    return j4;
                }
            }
            j2 = 60000;
        }
        long j5 = j - jWq;
        long j6 = j5 + (j2 * ((long) (j5 > 0 ? 0 : 1)));
        this.s = j6;
        return j6;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void j(String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("error", str);
        } catch (JSONException unused) {
        }
        ws.j().j("video", jSONObject, (Throwable) null);
    }

    protected void cw(Map<String, Object> map) {
        i.j jVar = new i.j();
        long jWs = ws();
        jVar.j(up(jWs));
        jVar.cw(jWs);
        jVar.xt(vl());
        r rVarXt = com.bytedance.sdk.openadsdk.m.xt.r.xt(this.up);
        if (rVarXt != null) {
            rVarXt.j("EXTRA_PLAY_ACTION", ol());
        }
        if (map != null) {
            jVar.j(map);
        }
        j(this.up, jVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void j(int i, int i2, String str, JSONArray jSONArray) {
        if (this.g == null) {
            return;
        }
        i.j jVar = new i.j();
        jVar.xt(vl());
        long jWs = ws();
        jVar.cw(jWs);
        jVar.j(up(jWs));
        jVar.j(i);
        jVar.xt(i2);
        jVar.j(jSONArray);
        if (this.tj.j(256)) {
            return;
        }
        this.tj.cw(256);
        com.bytedance.sdk.openadsdk.m.xt.r.j(w(), jVar, str, !this.tj.j(2) ? 1 : 0, this.tj.j(128));
    }

    protected void cw(com.bykv.vk.openvk.component.video.api.xt.j jVar, i.j jVar2) {
        this.tj.cw(2);
        com.bytedance.sdk.openadsdk.m.xt.r.j(jVar, jVar2);
    }

    private JSONObject j(int i, String str) {
        String str2;
        try {
            if (this.tj.j(128)) {
                str2 = "endcard_skip";
            } else if (this.tj.j(8)) {
                str2 = "feed_continue";
            } else if (this.tj.j(4)) {
                str2 = "feed_pause";
            } else if (this.tj.j(2)) {
                str2 = "feed_play";
            } else if (this.tj.j(64)) {
                str2 = "feed_over";
            } else {
                str2 = this.tj.j(32) ? "feed_break" : null;
            }
            if (!TextUtils.isEmpty(str2)) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt(RemoteMessageConst.Notification.TAG, str);
                jSONObject.putOpt("label", str2);
                jSONObject.putOpt("time", this.tj.xt(i));
                return jSONObject;
            }
        } catch (Exception unused) {
        }
        return null;
    }

    protected void j(com.bykv.vk.openvk.component.video.api.xt.j jVar, i.j jVar2) {
        this.tj.cw(4);
        com.bytedance.sdk.openadsdk.m.xt.r.j(this.up, jVar2, !this.tj.j(2) ? 1 : 0);
    }

    public void j(InterfaceC0368j interfaceC0368j) {
        this.v = interfaceC0368j;
    }
}
