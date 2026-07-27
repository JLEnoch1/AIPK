package com.bytedance.sdk.openadsdk.core.rn;

import android.text.TextUtils;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class up {

    static class j implements Comparable<j> {
        private long j;
        private String xt;

        public j(String str, long j) {
            this.xt = str;
            this.j = j;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public int compareTo(j jVar) {
            if (jVar == null) {
                return 1;
            }
            long j = this.j;
            long j2 = jVar.j;
            if (j > j2) {
                return 1;
            }
            return j == j2 ? 0 : -1;
        }
    }

    private static void delete(int i, int i2, com.bytedance.sdk.component.r.j.xt xtVar, int i3) {
        if (xtVar == null) {
            return;
        }
        try {
            Map<String, ?> all = xtVar.getAll();
            if (all != null && all.size() != 0) {
                int size = all.size();
                if (j(i)) {
                    if (size > 1) {
                        xtVar.j();
                        return;
                    }
                    return;
                }
                if (i3 >= i2) {
                    xtVar.j();
                    return;
                }
                int i4 = size + i3;
                if (i4 > i2) {
                    PriorityQueue priorityQueue = new PriorityQueue();
                    for (Map.Entry<String, ?> entry : all.entrySet()) {
                        String str = (String) entry.getValue();
                        JSONObject jSONObject = (str == null || !str.contains("pre_fetch_time")) ? str != null ? new JSONObject(com.bytedance.sdk.component.utils.j.cw(str)) : null : new JSONObject(str);
                        if (jSONObject != null) {
                            priorityQueue.add(new j(entry.getKey(), jSONObject.optLong("pre_fetch_time")));
                        }
                    }
                    int size2 = priorityQueue.size();
                    int i5 = i4 - i2;
                    if (size2 == 0 || size2 < i5) {
                        xtVar.j();
                        return;
                    }
                    for (int i6 = 0; i6 < i5; i6++) {
                        j jVar = (j) priorityQueue.poll();
                        if (jVar != null) {
                            xtVar.j(jVar.xt);
                        }
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void j(com.bytedance.sdk.openadsdk.core.tj.j jVar, int i, int i2) {
        if (jVar == null || jVar.xt() == null || i2 <= 0) {
            return;
        }
        List<com.bytedance.sdk.openadsdk.core.tj.n> listXt = jVar.xt();
        int size = listXt.size();
        try {
            com.bytedance.sdk.component.r.j.xt xtVarJ = h.j(i + "_prefetch");
            delete(i, i2, xtVarJ, size);
            for (com.bytedance.sdk.openadsdk.core.tj.n nVar : listXt) {
                String strWq = nVar.wq();
                String strXt = com.bytedance.sdk.component.utils.j.xt(nVar.tv().toString());
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("pre_fetch_time", System.currentTimeMillis());
                jSONObject.put("message", strXt);
                xtVarJ.j(strWq, jSONObject.toString());
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.vl.j(th);
        }
    }

    private static boolean j(int i) {
        return i == 3 || i == 7 || i == 8;
    }

    public static com.bytedance.sdk.openadsdk.core.tj.n j(String str, int i) {
        if (com.bytedance.sdk.openadsdk.core.v.xt().h() <= 0) {
            return null;
        }
        com.bytedance.sdk.component.r.j.xt xtVarJ = h.j(i + "_prefetch");
        String strXt = xtVarJ.xt(str, (String) null);
        if (!TextUtils.isEmpty(strXt)) {
            try {
                if (strXt.contains("pre_fetch_time")) {
                    strXt = new JSONObject(strXt).optString("message");
                }
                com.bytedance.sdk.openadsdk.core.tj.n nVarJ = com.bytedance.sdk.openadsdk.core.j.j(new JSONObject(com.bytedance.sdk.component.utils.j.cw(strXt)));
                xtVarJ.j(str);
                return nVarJ;
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
