package com.netease.nimlib.net.a.b.c;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.netease.nimlib.o.l;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f15730a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f15731b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f15732c;
    private int d;
    private String e;
    private long f;
    private String g;
    private String h;

    public static ArrayList<d> g(String str) {
        ArrayList<d> arrayList = new ArrayList<>();
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONArray jSONArrayB = l.b(str);
                for (int i = 0; i < jSONArrayB.length(); i++) {
                    d dVarA = a(jSONArrayB.getJSONObject(i));
                    if (dVarA != null) {
                        arrayList.add(dVarA);
                    }
                }
            } catch (Exception unused) {
            }
        }
        return arrayList;
    }

    public static d h(String str) {
        return a(l.a(str));
    }

    public void a(String str) {
        this.e = str;
    }

    public String b() {
        return this.f15731b;
    }

    public String c() {
        return this.f15732c;
    }

    public String d() {
        return this.f15730a;
    }

    public String e() {
        return this.g;
    }

    public String f() {
        return this.h;
    }

    public long a() {
        return this.f;
    }

    public void b(String str) {
        this.f15731b = str;
    }

    public void c(String str) {
        this.f15732c = str;
    }

    public void d(String str) {
        this.f15730a = str;
    }

    public void e(String str) {
        this.g = str;
    }

    public void f(String str) {
        this.h = str;
    }

    @Nullable
    private static JSONObject b(d dVar) {
        if (dVar == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        l.a(jSONObject, "bucket", dVar.f15732c);
        l.a(jSONObject, "token", dVar.f15731b);
        l.a(jSONObject, MapBundleKey.MapObjKey.OBJ_SL_OBJ, dVar.f15730a);
        l.a(jSONObject, FileAttachment.KEY_EXPIRE, dVar.d);
        l.a(jSONObject, com.umeng.ccg.a.j, dVar.e);
        l.a(jSONObject, "file_expire", dVar.f);
        if (!TextUtils.isEmpty(dVar.g)) {
            l.a(jSONObject, "short_url", dVar.g);
        }
        l.a(jSONObject, "app_key", dVar.f());
        return jSONObject;
    }

    public void a(long j) {
        this.f = j;
    }

    public void a(int i) {
        this.d = i;
    }

    public static String a(List<d> list) {
        JSONArray jSONArray = new JSONArray();
        Iterator<d> it = list.iterator();
        while (it.hasNext()) {
            JSONObject jSONObjectB = b(it.next());
            if (jSONObjectB != null) {
                jSONArray.put(jSONObjectB);
            }
        }
        return jSONArray.toString();
    }

    @Nullable
    public static String a(d dVar) {
        JSONObject jSONObjectB = b(dVar);
        if (jSONObjectB == null) {
            return null;
        }
        return jSONObjectB.toString();
    }

    private static d a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        d dVar = new d();
        dVar.f15732c = l.e(jSONObject, "bucket");
        dVar.f15731b = l.e(jSONObject, "token");
        dVar.f15730a = l.e(jSONObject, MapBundleKey.MapObjKey.OBJ_SL_OBJ);
        dVar.d = l.a(jSONObject, FileAttachment.KEY_EXPIRE);
        dVar.e = l.e(jSONObject, com.umeng.ccg.a.j);
        dVar.f = l.b(jSONObject, "file_expire");
        dVar.g = l.e(jSONObject, "short_url");
        dVar.h = l.e(jSONObject, "app_key");
        return dVar;
    }
}
