package com.huawei.hms.hatool;

import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: loaded from: classes4.dex */
public class l0 implements m0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f12363a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public String f12364b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f12365c;
    public List<q> d;

    public l0(List<q> list, String str, String str2, String str3) {
        this.f12363a = str;
        this.f12364b = str2;
        this.f12365c = str3;
        this.d = list;
    }

    public final void a() {
        g0.a(b.f(), "backup_event", s0.a(this.f12363a, this.f12365c, this.f12364b));
    }

    @Override // java.lang.Runnable
    public void run() {
        List<q> list = this.d;
        if (list == null || list.size() == 0) {
            y.d("hmsSdk", "failed events is empty");
            return;
        }
        if (p0.a(b.f(), "cached_v2_1", b.h() * 1048576)) {
            y.e("hmsSdk", "The cacheFile is full,Can not writing data! reqID:" + this.f12364b);
            return;
        }
        String strA = s0.a(this.f12363a, this.f12365c);
        List<q> list2 = w.b(b.f(), "cached_v2_1", strA).get(strA);
        if (list2 != null && list2.size() != 0) {
            this.d.addAll(list2);
        }
        JSONArray jSONArray = new JSONArray();
        Iterator<q> it = this.d.iterator();
        while (it.hasNext()) {
            try {
                jSONArray.put(it.next().d());
            } catch (JSONException unused) {
                y.e("hmsSdk", "event to json error");
            }
        }
        String string = jSONArray.toString();
        if (string.length() > b.e() * 1048576) {
            y.e("hmsSdk", "this failed data is too long,can not writing it");
            this.d = null;
            return;
        }
        y.d("hmsSdk", "data send failed, write to cache file...reqID:" + this.f12364b);
        g0.b(b.f(), "cached_v2_1", strA, string);
        a();
    }
}
