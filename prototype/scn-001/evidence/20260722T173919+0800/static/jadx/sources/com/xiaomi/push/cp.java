package com.xiaomi.push;

import android.text.TextUtils;
import com.taobao.accs.common.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
class cp {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f19351a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final ArrayList<co> f338a = new ArrayList<>();

    public cp() {
    }

    public cp(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the host is empty");
        }
        this.f19351a = str;
    }

    public synchronized co a() {
        for (int size = this.f338a.size() - 1; size >= 0; size--) {
            co coVar = this.f338a.get(size);
            if (coVar.m301a()) {
                cs.a().m311a(coVar.a());
                return coVar;
            }
        }
        return null;
    }

    public synchronized cp a(JSONObject jSONObject) {
        this.f19351a = jSONObject.getString(Constants.KEY_HOST);
        JSONArray jSONArray = jSONObject.getJSONArray("fbs");
        for (int i = 0; i < jSONArray.length(); i++) {
            this.f338a.add(new co(this.f19351a).a(jSONArray.getJSONObject(i)));
        }
        return this;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m302a() {
        return this.f19351a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public ArrayList<co> m303a() {
        return this.f338a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized JSONObject m304a() {
        JSONObject jSONObject;
        jSONObject = new JSONObject();
        jSONObject.put(Constants.KEY_HOST, this.f19351a);
        JSONArray jSONArray = new JSONArray();
        Iterator<co> it = this.f338a.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().m299a());
        }
        jSONObject.put("fbs", jSONArray);
        return jSONObject;
    }

    public synchronized void a(co coVar) {
        int i = 0;
        while (true) {
            if (i >= this.f338a.size()) {
                break;
            }
            if (this.f338a.get(i).a(coVar)) {
                this.f338a.set(i, coVar);
                break;
            }
            i++;
        }
        if (i >= this.f338a.size()) {
            this.f338a.add(coVar);
        }
    }

    public synchronized void a(boolean z) {
        ArrayList<co> arrayList;
        for (int size = this.f338a.size() - 1; size >= 0; size--) {
            co coVar = this.f338a.get(size);
            if (z) {
                if (coVar.c()) {
                    arrayList = this.f338a;
                    arrayList.remove(size);
                }
            } else if (!coVar.b()) {
                arrayList = this.f338a;
                arrayList.remove(size);
            }
        }
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f19351a);
        sb.append("\n");
        Iterator<co> it = this.f338a.iterator();
        while (it.hasNext()) {
            sb.append(it.next());
        }
        return sb.toString();
    }
}
