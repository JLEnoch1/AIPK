package defpackage;

import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.downloader.jy.j;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class nh5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static volatile nh5 f24571a;

    private nh5() {
    }

    public static nh5 a() {
        if (f24571a == null) {
            synchronized (ag5.class) {
                if (f24571a == null) {
                    f24571a = new nh5();
                }
            }
        }
        return f24571a;
    }

    public void b(int i, int i2, ml5 ml5Var) {
        if (ml5Var == null) {
            return;
        }
        j jVarJ = j.j(ml5Var.mi());
        if (jVarJ.j("report_api_hijack", 0) == 0) {
            return;
        }
        int i3 = i2 - i;
        if (i <= 0 || i3 <= jVarJ.j("check_api_hijack_version_code_diff", 500)) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("version_code_diff", i3);
            jSONObject.put("installed_version_code", i2);
            jSONObject.put("hijack_type", 1);
        } catch (JSONException e) {
            vl.j(e);
        }
        u95.a().x("api_hijack", jSONObject, ml5Var);
    }
}
