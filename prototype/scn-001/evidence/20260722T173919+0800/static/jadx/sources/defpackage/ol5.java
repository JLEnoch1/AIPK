package defpackage;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.vl;
import com.bytedance.sdk.openadsdk.ats.cw;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
class ol5 {
    ol5() {
    }

    @NonNull
    CopyOnWriteArrayList<p95> a(String str, String str2) {
        CopyOnWriteArrayList<p95> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        try {
            String string = cw.j(ij5.getContext(), str, 0).getString(str2, "");
            if (!TextUtils.isEmpty(string)) {
                JSONObject jSONObject = new JSONObject(string);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    p95 p95VarA = p95.a(jSONObject.optJSONObject(itKeys.next()));
                    if (p95VarA != null) {
                        copyOnWriteArrayList.add(p95VarA);
                    }
                }
            }
        } catch (Exception e) {
            vl.j(e);
        }
        return copyOnWriteArrayList;
    }

    void b(String str, String str2, CopyOnWriteArrayList<p95> copyOnWriteArrayList) {
        if (copyOnWriteArrayList == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            for (p95 p95Var : copyOnWriteArrayList) {
                if (p95Var != null) {
                    jSONObject.put(String.valueOf(p95Var.f25173b), p95Var.b());
                }
            }
        } catch (Exception e) {
            vl.j(e);
        }
        cw.j(ij5.getContext(), str, 0).edit().putString(str2, jSONObject.toString()).apply();
    }

    void c(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        cw.j(ij5.getContext(), str, 0).edit().putString(str2, "").apply();
    }
}
