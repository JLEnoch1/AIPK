package com.umeng.analytics.pro;

import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class cm implements cs {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f18370a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<cn> f18371b;

    public cm(String str, ArrayList<cn> arrayList) {
        this.f18370a = null;
        new ArrayList();
        this.f18370a = str;
        this.f18371b = arrayList;
    }

    public String a() {
        return this.f18370a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1 */
    /* JADX WARN: Type inference failed for: r0v2 */
    /* JADX WARN: Type inference failed for: r1v0, types: [org.json.JSONObject] */
    /* JADX WARN: Type inference failed for: r1v2, types: [int] */
    @Override // com.umeng.analytics.pro.cs
    public JSONObject b() {
        ?? size;
        ?? r0 = 0;
        try {
            size = this.f18371b.size();
        } catch (Throwable unused) {
        }
        try {
            if (size == 0) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("actionName", this.f18370a);
                jSONObject.put("delay", 0L);
                return jSONObject;
            }
            for (int i = 0; i < size; i++) {
                if (this.f18371b.get(i).b()) {
                    return null;
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("actionName", this.f18370a);
            jSONObject2.put("delay", 0L);
            return jSONObject2;
        } catch (Throwable unused2) {
            r0 = size;
            return r0;
        }
    }
}
