package com.bytedance.sdk.component.tl.xt;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.tl.j.ae;
import com.bytedance.sdk.component.tl.j.g;
import com.bytedance.sdk.component.tl.j.m;
import com.bytedance.sdk.component.tl.j.r;
import com.bytedance.sdk.component.tl.j.up;
import com.bytedance.sdk.component.utils.i;
import com.bytedance.sdk.component.utils.vl;
import com.umeng.analytics.pro.cj;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class xt implements ae {
    private static volatile com.bytedance.sdk.component.tl.j.j.j r;
    private g cw;
    private up j;
    private Context xt;

    public xt(com.bytedance.sdk.component.tl.j.j jVar) {
        j(jVar);
    }

    private boolean ae() {
        return Thread.currentThread() == Looper.getMainLooper().getThread();
    }

    public static com.bytedance.sdk.component.tl.j.j.j m() {
        if (r == null) {
            synchronized (xt.class) {
                if (r == null) {
                    r = new com.bytedance.sdk.component.tl.xt.up.j();
                }
            }
        }
        return r;
    }

    @Override // com.bytedance.sdk.component.tl.j.ae
    public up cw() {
        up upVar = this.j;
        if (upVar == null) {
            return null;
        }
        return upVar;
    }

    @Override // com.bytedance.sdk.component.tl.j.ae
    public g r() {
        return this.cw;
    }

    @Override // com.bytedance.sdk.component.tl.j.ae
    public r up() {
        up upVar = this.j;
        if (upVar == null) {
            return null;
        }
        return upVar.r();
    }

    public void xt(up upVar) {
        this.j = upVar;
        this.xt = upVar.getContext();
        this.cw = new com.bytedance.sdk.component.tl.xt.xt.xt(this.j);
    }

    public xt() {
    }

    private void xt(final com.bytedance.sdk.component.tl.j.xt xtVar) {
        up upVar = this.j;
        if (upVar != null && this.cw != null) {
            final r rVarR = upVar.r();
            if (xtVar == null || rVarR == null || this.j.getContext() == null || rVarR.tl() == null) {
                return;
            }
            if (this.j.qv()) {
                if (j(this.j.getContext(), rVarR)) {
                    this.cw.j(xtVar);
                    return;
                }
                ae();
                if (ae()) {
                    rVarR.tl().execute(new com.bytedance.sdk.component.tl.xt.up.xt("dispatchEvent") { // from class: com.bytedance.sdk.component.tl.xt.xt.2
                        @Override // java.lang.Runnable
                        public void run() {
                            xt.this.j(xtVar, rVarR.oq());
                        }
                    });
                    return;
                } else {
                    j(xtVar, rVarR.oq());
                    return;
                }
            }
            this.cw.j(xtVar);
            return;
        }
        vl.r("log_error", "dispatch event configManager is null");
    }

    public void j(up upVar) {
        xt(upVar);
    }

    @Override // com.bytedance.sdk.component.tl.j.ae
    public void j(m mVar) {
        up upVar = this.j;
        if (upVar != null) {
            if (mVar == null) {
                mVar = com.bytedance.sdk.component.tl.xt.j.j.j.xt.j;
            }
            upVar.j(mVar);
        }
    }

    @Override // com.bytedance.sdk.component.tl.j.ae
    public void j(boolean z) {
        up upVar = this.j;
        if (upVar != null) {
            upVar.j(z);
        }
    }

    private boolean j(Context context, r rVar) {
        if (context == null || rVar == null) {
            return false;
        }
        if (rVar.oq() == 1) {
            return rVar.jy();
        }
        try {
            return i.j(context);
        } catch (Throwable th) {
            vl.j(th);
            return true;
        }
    }

    @Override // com.bytedance.sdk.component.tl.j.ae
    public void j() {
        final r rVarR;
        up upVar = this.j;
        if (upVar == null || (rVarR = upVar.r()) == null || this.j.getContext() == null || rVarR.tl() == null) {
            return;
        }
        if (this.j.qv()) {
            if (j(this.j.getContext(), rVarR)) {
                g gVar = this.cw;
                if (gVar != null) {
                    gVar.j();
                    return;
                }
                return;
            }
            if (ae()) {
                rVarR.tl().execute(new com.bytedance.sdk.component.tl.xt.up.xt(cj.r) { // from class: com.bytedance.sdk.component.tl.xt.xt.1
                    @Override // java.lang.Runnable
                    public void run() {
                        up unused = xt.this.j;
                        xt.this.j(rVarR.oq());
                    }
                });
                return;
            } else {
                j(rVarR.oq());
                return;
            }
        }
        g gVar2 = this.cw;
        if (gVar2 != null) {
            gVar2.j();
        }
    }

    @Override // com.bytedance.sdk.component.tl.j.ae
    public void xt() {
        g gVar = this.cw;
        if (gVar != null) {
            gVar.xt();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(int i) {
        if (i == 0 || i == 2) {
            com.bytedance.sdk.component.tl.xt.xt.xt.j.j(this.j);
        } else if (i == 1) {
            com.bytedance.sdk.component.tl.xt.xt.xt.xt.xt(this.j);
        }
    }

    @Override // com.bytedance.sdk.component.tl.j.ae
    public void j(com.bytedance.sdk.component.tl.j.xt xtVar) {
        xt(xtVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(com.bytedance.sdk.component.tl.j.xt xtVar, int i) {
        if (i == 0 || i == 2) {
            com.bytedance.sdk.component.tl.xt.xt.xt.j.j(xtVar, this.j);
        } else if (i == 1) {
            com.bytedance.sdk.component.tl.xt.xt.xt.xt.j(xtVar, this.j);
        }
    }

    @Override // com.bytedance.sdk.component.tl.j.ae
    public void j(final String str, final List<String> list, final boolean z, Map<String, String> map, final JSONObject jSONObject) {
        up upVar = this.j;
        if (upVar == null) {
            vl.r("log_error", "track configManager is null");
            return;
        }
        final r rVarR = upVar.r();
        if (rVarR == null || this.j.getContext() == null || rVarR.tl() == null || !rVarR.m()) {
            return;
        }
        if (rVarR.oq() == 1) {
            if (list == null || list.isEmpty()) {
                return;
            }
        } else if (rVarR.oq() == 0 && (TextUtils.isEmpty(str) || list == null || list.isEmpty())) {
            return;
        }
        if (this.j.qv() && !j(this.j.getContext(), rVarR)) {
            if (ae()) {
                rVarR.tl().execute(new com.bytedance.sdk.component.tl.xt.up.xt("trackFailed") { // from class: com.bytedance.sdk.component.tl.xt.xt.3
                    @Override // java.lang.Runnable
                    public void run() {
                        xt.this.j(str, (List<String>) list, z, rVarR.oq(), jSONObject);
                    }
                });
                return;
            } else {
                j(str, list, z, rVarR.oq(), jSONObject);
                return;
            }
        }
        com.bytedance.sdk.component.tl.xt.m.j.j(this.j).j(str, list, z, map, jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(String str, List<String> list, boolean z, int i, JSONObject jSONObject) {
        if (i == 0) {
            com.bytedance.sdk.component.tl.xt.xt.xt.j.j(str, list, z, this.j, jSONObject);
        } else if (i == 1) {
            com.bytedance.sdk.component.tl.xt.xt.xt.xt.j(str, list, z, this.j);
        }
    }

    @Override // com.bytedance.sdk.component.tl.j.ae
    public void j(final String str) {
        up upVar = this.j;
        if (upVar == null) {
            com.bytedance.sdk.component.tl.xt.cw.cw.cw("log_error", "trackFailedUrls configManager is null", upVar);
            return;
        }
        final r rVarR = upVar.r();
        if (rVarR == null || this.j.getContext() == null || rVarR.tl() == null || !rVarR.m()) {
            return;
        }
        if (rVarR.oq() == 0 && TextUtils.isEmpty(str)) {
            return;
        }
        if (this.j.qv() && !j(this.j.getContext(), rVarR)) {
            if (ae()) {
                rVarR.tl().execute(new com.bytedance.sdk.component.tl.xt.up.xt("trackFailed") { // from class: com.bytedance.sdk.component.tl.xt.xt.4
                    @Override // java.lang.Runnable
                    public void run() {
                        xt.this.j(str, rVarR.oq());
                    }
                });
                return;
            } else {
                j(str, rVarR.oq());
                return;
            }
        }
        com.bytedance.sdk.component.tl.xt.m.j.j(this.j).j(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(String str, int i) {
        if (i == 0) {
            com.bytedance.sdk.component.tl.xt.xt.xt.j.j(str, this.j);
        } else if (i == 1) {
            com.bytedance.sdk.component.tl.xt.xt.xt.xt.j(str, this.j);
        }
    }
}
