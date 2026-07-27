package com.bytedance.sdk.openadsdk.core.i.j;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.baidu.platform.comapi.map.MapBundleKey;
import java.lang.ref.WeakReference;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class up extends com.bytedance.sdk.component.j.up<JSONObject, JSONObject> {
    private WeakReference<com.bytedance.sdk.openadsdk.core.rn> j;

    public up(com.bytedance.sdk.openadsdk.core.rn rnVar) {
        this.j = new WeakReference<>(rnVar);
    }

    public static void j(com.bytedance.sdk.component.j.i iVar, com.bytedance.sdk.openadsdk.core.rn rnVar) {
        iVar.j("changePlaySpeedRatio", (com.bytedance.sdk.component.j.up<?, ?>) new up(rnVar));
    }

    @Override // com.bytedance.sdk.component.j.up
    @Nullable
    public JSONObject j(@NonNull JSONObject jSONObject, @NonNull com.bytedance.sdk.component.j.m mVar) throws Exception {
        WeakReference<com.bytedance.sdk.openadsdk.core.rn> weakReference = this.j;
        if (weakReference != null && weakReference.get() != null) {
            float fOptDouble = (float) jSONObject.optDouble(MapBundleKey.OfflineMapKey.OFFLINE_RATION);
            if (fOptDouble > 0.0f && fOptDouble <= 3.0f) {
                this.j.get().j(fOptDouble);
            }
            return new JSONObject();
        }
        return new JSONObject();
    }
}
