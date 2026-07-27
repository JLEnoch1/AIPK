package com.bytedance.sdk.openadsdk.core.a.j;

import android.os.Message;
import com.bytedance.sdk.component.utils.f;
import com.bytedance.sdk.component.utils.l;
import com.bytedance.sdk.component.utils.tl;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.oq;
import com.bytedance.sdk.openadsdk.core.v;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class xt extends j implements l.j {
    private final l j = new l(tl.j().getLooper(), this);
    private f xt;

    public void j(JSONObject jSONObject, int i) {
        int iJ = j(i);
        if (xt(i)) {
            j(jSONObject, com.bytedance.sdk.openadsdk.core.a.j.j().xt(), iJ);
        } else if (cw(i)) {
            j(jSONObject, com.bytedance.sdk.openadsdk.core.a.j.j().cw(), iJ);
        }
    }

    private void j(JSONObject jSONObject, long j, long j2) {
        if (System.currentTimeMillis() - j > j2) {
            this.xt = j();
            this.j.removeCallbacksAndMessages(null);
            this.j.sendEmptyMessage(1);
        }
    }

    private f j() {
        f fVar = new f(v.getContext(), 1, oq.i().up());
        boolean zJ = fVar.j(0);
        vl.xt("csj_sen", "reg res:".concat(String.valueOf(zJ)));
        if (zJ) {
            return fVar;
        }
        j(0, System.currentTimeMillis(), 0L);
        fVar.xt(0);
        return null;
    }

    @Override // com.bytedance.sdk.component.utils.l.j
    public void j(Message message) {
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                return;
            }
            f fVar = this.xt;
            if (fVar != null) {
                fVar.xt(0);
            }
            j(3, 0L, System.currentTimeMillis());
            return;
        }
        f fVar2 = this.xt;
        if (fVar2 == null) {
            return;
        }
        fVar2.j(new f.cw() { // from class: com.bytedance.sdk.openadsdk.core.a.j.xt.1
            @Override // com.bytedance.sdk.component.utils.f.cw
            public void j() {
                xt.this.j(1, System.currentTimeMillis(), 0L);
                if (xt.this.j != null) {
                    xt.this.j.removeCallbacksAndMessages(null);
                }
                if (xt.this.xt != null) {
                    xt.this.xt.xt(0);
                }
            }
        });
        this.j.sendEmptyMessageDelayed(2, j(v.xt().wf()));
    }
}
