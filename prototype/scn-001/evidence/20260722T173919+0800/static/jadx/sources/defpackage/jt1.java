package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class jt1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final boolean f23160a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f23161b;

    public jt1(boolean z, int i) {
        this.f23160a = z;
        this.f23161b = i;
    }

    public final String a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isKeyboardOpen", this.f23160a);
        jSONObject.put("keyboardHeight", this.f23161b);
        String string = jSONObject.toString();
        pn1.e(string, "JSONObject().apply {\n   … height)\n    }.toString()");
        return string;
    }
}
