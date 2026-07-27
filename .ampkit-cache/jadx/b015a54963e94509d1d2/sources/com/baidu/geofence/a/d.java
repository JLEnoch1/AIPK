package com.baidu.geofence.a;

import android.text.TextUtils;
import com.baidu.location.Jni;
import com.baidu.location.b.w;
import com.baidu.location.h.g;
import com.baidu.location.h.i;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class d extends g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f3807a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<String> f3808b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f3809c = false;
    private boolean d = false;
    private ArrayList<StringBuilder> e;
    private a f;

    public interface a {
        void clear();
    }

    public d() {
        this.dB = new HashMap();
        this.f3807a = 0;
    }

    public void a(a aVar) {
        this.f = aVar;
    }

    public void a(ArrayList<StringBuilder> arrayList) {
        this.e = arrayList;
    }

    @Override // com.baidu.location.h.g
    public void a(boolean z) {
        String str;
        this.d = false;
        if (z && (str = this.dA) != null) {
            try {
                new JSONObject(str);
                a aVar = this.f;
                if (aVar != null) {
                    aVar.clear();
                }
                this.d = true;
            } catch (Exception unused) {
            }
        }
        boolean z2 = this.d;
        if (!z2) {
            this.f3807a++;
        }
        if (z2) {
            this.f3807a = 0;
        }
        this.f3808b.clear();
        this.f3809c = false;
    }

    public boolean a(String[] strArr) {
        if (!this.f3809c && this.f3807a < 10) {
            if (strArr != null) {
                for (String str : strArr) {
                    if (this.f3808b == null) {
                        this.f3808b = new ArrayList();
                    }
                    this.f3808b.add(str);
                }
            }
            List<String> list = this.f3808b;
            if (list != null && list.size() > 0) {
                this.f3809c = true;
                ExecutorService executorServiceC = w.a().c();
                if (executorServiceC != null) {
                    a(executorServiceC, i.d());
                } else {
                    e(i.d());
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.baidu.location.h.g
    public void b() {
        Map<String, Object> map;
        String str;
        String string;
        this.dB.clear();
        this.dB.put("qt", "cltrw");
        this.dy = i.d();
        for (int i = 0; i < this.f3808b.size(); i++) {
            ArrayList<StringBuilder> arrayList = this.e;
            if (arrayList == null || arrayList.isEmpty() || TextUtils.isEmpty(this.e.get(i).toString())) {
                map = this.dB;
                StringBuilder sb = new StringBuilder();
                sb.append("cltr[");
                sb.append(i);
                sb.append("]");
                string = sb.toString();
                str = this.f3808b.get(i);
                map.put(string, str);
            } else {
                map = this.dB;
                string = "cltr[" + i + "]";
                str = this.f3808b.get(i) + "&" + Jni.encode(this.e.get(i).toString());
                map.put(string, str);
            }
        }
        this.dB.put("info", Jni.encode(com.baidu.location.h.b.a().e() + "&isgeofence=1"));
        this.dB.put("trtm", String.format(Locale.CHINA, "%d", Long.valueOf(System.currentTimeMillis())));
        this.f3808b.clear();
    }
}
