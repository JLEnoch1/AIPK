package com.bytedance.sdk.openadsdk.core.vl.j;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.sdk.component.adexpress.dynamic.interact.az;
import com.bytedance.sdk.component.adexpress.xt.qv;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.core.qv.cw.cw.m;
import com.bytedance.sdk.openadsdk.core.rn.ed;
import com.bytedance.sdk.openadsdk.core.rn.gq;
import com.bytedance.sdk.openadsdk.core.tj.n;
import com.bytedance.sdk.openadsdk.core.tj.x;
import com.bytedance.sdk.openadsdk.core.xt.cw;
import com.bytedance.sdk.openadsdk.core.xt.r;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class j extends r implements com.bytedance.sdk.component.adexpress.dynamic.up.j, cw {
    private n cw;
    private qv j;
    private View oq;
    private az qv;
    private WeakReference<ViewGroup> r;
    private volatile boolean up;
    private int vl;
    private boolean xt;

    public j(n nVar, WeakReference<ViewGroup> weakReference) {
        super(null);
        this.up = false;
        this.vl = Integer.MIN_VALUE;
        this.cw = nVar;
        this.r = weakReference;
    }

    private void cw(View view) {
        try {
            j(view, ((Integer) view.getTag()).intValue());
        } catch (ArrayIndexOutOfBoundsException e) {
            vl.j(e);
            e.getMessage();
        } catch (Exception e2) {
            vl.r("DynamicClickListener", e2.getMessage());
        }
    }

    private JSONObject r(View view) {
        return new JSONObject();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.up.j
    public void j(qv qvVar) {
        this.j = qvVar;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.up.j
    public void xt(View view) {
        this.ae.j(view);
    }

    private void xt() {
        WeakReference<ViewGroup> weakReference = this.r;
        if (weakReference == null || weakReference.get() == null || !gq.j(this.r.get())) {
            return;
        }
        this.vl = 1;
        cw(this.oq);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.up.j
    public void j(boolean z, az azVar) {
        this.up = true;
        this.xt = z;
        this.qv = azVar;
        WeakReference<ViewGroup> weakReference = this.r;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        gq.j(this.r, this);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.up.j
    public void j(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        this.vl = jSONObject.optInt("convertActionType", Integer.MIN_VALUE);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.up.j
    public void j(View view) {
        this.ae.xt(view);
    }

    @Override // com.bytedance.sdk.openadsdk.core.xt.r
    public void j(View view, com.bytedance.sdk.openadsdk.core.tj.qv qvVar) {
        this.oq = view;
        if (this.up) {
            this.up = false;
        } else {
            cw(view);
        }
    }

    private void j(View view, int i) {
        CharSequence text;
        if (this.j != null) {
            if (this.xt && this.cw != null) {
                m.r = true;
            }
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            View viewM = this.ae.m();
            if (viewM != null) {
                int[] iArrJ = ed.j(viewM);
                if (iArrJ != null) {
                    iArr = iArrJ;
                }
                int[] iArrCw = ed.cw(viewM);
                if (iArrCw != null) {
                    iArr2 = iArrCw;
                }
            }
            JSONObject jSONObject = new JSONObject();
            try {
                if ((view instanceof TextView) && (text = ((TextView) view).getText()) != null && text.toString().contains("下载")) {
                    jSONObject.put("is_compliant_download", true);
                }
                jSONObject.putOpt("convertActionType", Integer.valueOf(this.vl));
            } catch (Throwable unused) {
            }
            this.j.j(view, i, new x.j().r(this.ae.ws()).cw(this.ae.az()).xt(this.ae.av()).j(this.ae.i()).xt(this.ae.vl()).j(this.ae.jy()).j(iArr[0]).xt(iArr[1]).cw(iArr2[0]).r(iArr2[1]).j(r(view)).cw(String.valueOf(i)).xt(String.valueOf(view.getTag(2097610714))).j(String.valueOf(view.getTag(2097610715))).r(String.valueOf(view.getTag(2097610713))).j(this.ae.up()).j(jSONObject).j(this.ae.oq()).j());
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.xt.cw
    public void j() {
        xt();
        this.up = false;
        az azVar = this.qv;
        if (azVar != null) {
            azVar.up();
        }
    }
}
