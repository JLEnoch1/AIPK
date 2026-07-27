package com.bytedance.sdk.openadsdk.core.qv.j;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.downloadnew.core.ITTHttpCallback;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ae {
    private static void callback(com.bytedance.sdk.component.g.xt xtVar, ITTHttpCallback iTTHttpCallback) {
        if (xtVar != null && xtVar.tl()) {
            if (iTTHttpCallback != null) {
                iTTHttpCallback.onResponse(xtVar.r());
            }
        } else {
            boolean zIsEmpty = true ^ TextUtils.isEmpty(xtVar != null && xtVar.xt() != null ? xtVar.xt() : null);
            if (iTTHttpCallback != null) {
                iTTHttpCallback.onError(new Exception(zIsEmpty ? xtVar.xt() : xtVar != null ? String.valueOf(xtVar.j()) : ""));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v3, types: [com.bytedance.sdk.component.g.xt.cw] */
    /* JADX WARN: Type inference failed for: r3v4, types: [com.bytedance.sdk.component.g.xt.r] */
    /* JADX WARN: Type inference failed for: r3v8, types: [com.bytedance.sdk.component.g.xt.up] */
    /* JADX WARN: Type inference failed for: r3v9 */
    public static void execute(int i, String str, Map<String, Object> map, ITTHttpCallback iTTHttpCallback) {
        ?? Cw;
        if (i == 0) {
            Cw = com.bytedance.sdk.openadsdk.core.v.up.j().xt().cw();
            if (map != null) {
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    Cw.j(entry.getKey(), entry.getValue().toString());
                }
            }
        } else if (i != 1) {
            Cw = 0;
        } else {
            Cw = com.bytedance.sdk.openadsdk.core.v.up.j().xt().xt();
            HashMap map2 = new HashMap();
            for (Map.Entry<String, Object> entry2 : map.entrySet()) {
                map2.put(entry2.getKey(), entry2.getValue().toString());
            }
            Cw.j(map2);
        }
        if (Cw != 0) {
            Cw.j(str);
            callback(Cw.j(), iTTHttpCallback);
        }
    }

    public static void postBody(String str, byte[] bArr, String str2, int i, ITTHttpCallback iTTHttpCallback) {
        if (bArr == null) {
            if (iTTHttpCallback != null) {
                iTTHttpCallback.onError(new Exception("request data is null"));
            }
        } else {
            com.bytedance.sdk.component.g.xt.up upVarXt = com.bytedance.sdk.openadsdk.core.v.up.j().xt().xt();
            upVarXt.j(str);
            upVarXt.j(str2, bArr);
            callback(upVarXt.j(), iTTHttpCallback);
        }
    }
}
