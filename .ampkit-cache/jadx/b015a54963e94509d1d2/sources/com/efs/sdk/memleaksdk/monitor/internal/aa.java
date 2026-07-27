package com.efs.sdk.memleaksdk.monitor.internal;

import com.taobao.accs.common.Constants;
import com.vivo.push.PushClientConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class aa {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public c f8348a = new c();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List<b> f8349b = new ArrayList();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public List<a> f8350c = new ArrayList();

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f8351a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f8352b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f8353c;

        public JSONObject a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(PushClientConstants.TAG_CLASS_NAME, this.f8351a);
                jSONObject.put("instanceCount", this.f8352b);
                jSONObject.put("leakInstanceCount", this.f8353c);
            } catch (Exception unused) {
            }
            return jSONObject;
        }
    }

    public static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Integer f8354a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f8355b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public String f8356c;
        public String d;
        public String e;
        public String f;
        public List<a> g = new ArrayList();

        public static class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public String f8357a;
        }

        public JSONObject a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("instanceCount", this.f8354a);
                jSONObject.put("leakReason", this.f8355b);
                jSONObject.put("retainedSize", this.f);
                jSONObject.put("gcRoot", this.f8356c);
                jSONObject.put(PushClientConstants.TAG_CLASS_NAME, this.d);
                jSONObject.put(com.umeng.ccg.a.A, this.e);
                JSONArray jSONArray = new JSONArray();
                for (int size = this.g.size() - 1; size > -1; size--) {
                    jSONArray.put(this.g.get(size).f8357a);
                }
                jSONObject.put("referenceChain", jSONArray);
            } catch (Exception unused) {
            }
            return jSONObject;
        }
    }

    public static class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public String f8358a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f8359b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public List<String> f8360c = new ArrayList();
        public List<String> d = new ArrayList();
        public String e;
        public String f;
        public String g;
        public String h;
        public String i;
        public String j;
        public String k;
        public String l;
        public String m;
        public String n;
        public String o;
        public String p;

        public JSONObject a() {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("threadCount", this.f8358a);
                jSONObject.put("fdCount", this.f8359b);
                JSONArray jSONArray = new JSONArray();
                Iterator<String> it = this.f8360c.iterator();
                while (it.hasNext()) {
                    jSONArray.put(it.next());
                }
                jSONObject.put("threadList", jSONArray);
                JSONArray jSONArray2 = new JSONArray();
                Iterator<String> it2 = this.d.iterator();
                while (it2.hasNext()) {
                    jSONArray2.put(it2.next());
                }
                jSONObject.put("fdList", jSONArray2);
                jSONObject.put("sdkInt", this.e);
                jSONObject.put("manufacture", this.f);
                jSONObject.put("buildModel", this.g);
                jSONObject.put("appVersion", this.h);
                jSONObject.put("currentPage", this.i);
                jSONObject.put("usageSeconds", this.j);
                jSONObject.put("nowTime", this.k);
                jSONObject.put("dumpReason", this.l);
                jSONObject.put("analysisReason", this.m);
                jSONObject.put(Constants.KEY_SDK_VERSION, this.n);
                jSONObject.put("filterInstanceTime", this.o);
                jSONObject.put("findGCPathTime", this.p);
            } catch (Exception unused) {
            }
            return jSONObject;
        }
    }

    public boolean a() {
        return !this.f8349b.isEmpty();
    }

    public JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("runningInfo", this.f8348a.a());
            JSONArray jSONArray = new JSONArray();
            Iterator<b> it = this.f8349b.iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().a());
            }
            jSONObject.put("gcPaths", jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            Iterator<a> it2 = this.f8350c.iterator();
            while (it2.hasNext()) {
                jSONArray2.put(it2.next().a());
            }
            jSONObject.put("classInfos", jSONArray2);
        } catch (Exception unused) {
        }
        return jSONObject;
    }
}
