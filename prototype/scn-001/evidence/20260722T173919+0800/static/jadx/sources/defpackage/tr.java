package defpackage;

import android.content.Context;
import android.util.Log;
import com.icinfo.fastjson.JSONObject;
import com.icinfo.hxcertcore.config.HXOptionApi;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class tr {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HXOptionApi f26561b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private ur f26562c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f26560a = "CA_Huixin_Manager";
    sb1 d = new sb1();

    class a extends com.google.gson.reflect.a<HashMap<String, Object>> {
        a() {
        }
    }

    public tr(Context context) {
        d(context);
    }

    private HashMap<String, Object> c(Map<String, Object> map) throws Exception {
        Log.d("CA_Huixin_Manager", "convertJsonToHashMap : " + map.getClass().getSimpleName());
        if (!(map instanceof JSONObject)) {
            throw new Exception("json is not a JsonObject");
        }
        StringBuilder sb = new StringBuilder();
        sb.append("convertJsonToHashMap JSONObject : ");
        JSONObject jSONObject = (JSONObject) map;
        sb.append(jSONObject.toJSONString());
        Log.d("CA_Huixin_Manager", sb.toString());
        return (HashMap) this.d.j(jSONObject.toJSONString(), new a().getType());
    }

    private void d(Context context) {
        this.f26561b = new HXOptionApi(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e(Map<String, Object> map) {
        if (this.f26562c != null) {
            try {
                this.f26562c.a(c(map));
            } catch (Exception e) {
                Log.w("CA_Huixin_Manager", e.toString());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(Map<String, Object> map) {
        if (this.f26562c != null) {
            try {
                this.f26562c.b(c(map));
            } catch (Exception e) {
                Log.w("CA_Huixin_Manager", e.toString());
            }
        }
    }

    public void g(ur urVar) {
        this.f26562c = urVar;
    }

    public void h(String str) {
        this.f26561b.certManager(str, new rr(this), new sr(this));
    }

    public void i(String str) {
        this.f26561b.processDataWithCert(str, new sr(this));
    }
}
