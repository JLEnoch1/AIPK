package com.bytedance.sdk.openadsdk.oq.j;

import com.bytedance.sdk.component.j.i;
import com.bytedance.sdk.component.j.r;
import com.bytedance.sdk.openadsdk.core.rn;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class xt extends com.bytedance.sdk.component.j.r<JSONObject, JSONObject> {
    private static WeakReference<j> j;
    private WeakReference<rn> xt;

    public interface j {
        void j();

        void j(int i);
    }

    @Override // com.bytedance.sdk.component.j.r
    protected void r() {
    }

    private xt(rn rnVar) {
        this.xt = new WeakReference<>(rnVar);
    }

    public static void j(i iVar, final rn rnVar) {
        iVar.j("onClickBrowseCloseCallback", new r.xt() { // from class: com.bytedance.sdk.openadsdk.oq.j.xt.1
            @Override // com.bytedance.sdk.component.j.r.xt
            public com.bytedance.sdk.component.j.r j() {
                return new xt(rnVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bytedance.sdk.component.j.r
    public void j(JSONObject jSONObject, com.bytedance.sdk.component.j.m mVar) throws Exception {
        WeakReference<j> weakReference = j;
        j jVar = weakReference != null ? weakReference.get() : null;
        if (this.xt == null || jSONObject == null) {
            if (jVar != null) {
                jVar.j();
                return;
            }
            return;
        }
        int iOptInt = jSONObject.optInt("remainTime", Integer.MIN_VALUE);
        if (iOptInt == Integer.MIN_VALUE) {
            if (jVar != null) {
                jVar.j();
            }
        } else if (jVar != null) {
            jVar.j(iOptInt);
        }
    }

    public static void j(j jVar) {
        j = new WeakReference<>(jVar);
    }
}
