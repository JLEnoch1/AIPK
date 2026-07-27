package com.xiaomi.push;

import com.taobao.accs.common.Constants;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
class cx implements Comparable<cx> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f19360a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f352a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    String f353a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final LinkedList<cn> f354a;

    public cx() {
        this(null, 0);
    }

    public cx(String str) {
        this(str, 0);
    }

    public cx(String str, int i) {
        this.f354a = new LinkedList<>();
        this.f352a = 0L;
        this.f353a = str;
        this.f19360a = i;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(cx cxVar) {
        if (cxVar == null) {
            return 1;
        }
        return cxVar.f19360a - this.f19360a;
    }

    public synchronized cx a(JSONObject jSONObject) {
        this.f352a = jSONObject.getLong("tt");
        this.f19360a = jSONObject.getInt("wt");
        this.f353a = jSONObject.getString(Constants.KEY_HOST);
        JSONArray jSONArray = jSONObject.getJSONArray("ah");
        for (int i = 0; i < jSONArray.length(); i++) {
            this.f354a.add(new cn().a(jSONArray.getJSONObject(i)));
        }
        return this;
    }

    public synchronized JSONObject a() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        jSONObject.put("tt", this.f352a);
        jSONObject.put("wt", this.f19360a);
        jSONObject.put(Constants.KEY_HOST, this.f353a);
        JSONArray jSONArray = new JSONArray();
        Iterator<cn> it = this.f354a.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().m297a());
        }
        jSONObject.put("ah", jSONArray);
        return jSONObject;
    }

    protected synchronized void a(cn cnVar) {
        if (cnVar != null) {
            this.f354a.add(cnVar);
            int iA = cnVar.a();
            if (iA > 0) {
                this.f19360a += cnVar.a();
            } else {
                int i = 0;
                for (int size = this.f354a.size() - 1; size >= 0 && this.f354a.get(size).a() < 0; size--) {
                    i++;
                }
                this.f19360a += iA * i;
            }
            if (this.f354a.size() > 30) {
                this.f19360a -= this.f354a.remove().a();
            }
        }
    }

    public String toString() {
        return this.f353a + com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR + this.f19360a;
    }
}
