package defpackage;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import com.huawei.hms.push.constant.RemoteMessageConst;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class of5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f24815a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f24816b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f24817c;
    private final boolean d;
    private final long e;
    private final String f;
    private final long g;
    private final JSONObject h;
    private final JSONObject i;
    private final List<String> j;
    private final int k;
    private final Object l;
    private final String m;
    private final boolean n;
    private final String o;
    private final JSONObject p;

    public static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f24818a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f24819b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f24820c;
        private long e;
        private String f;
        private long g;
        private JSONObject h;
        private JSONObject i;
        private Map<String, Object> j;
        private List<String> k;
        private int l;
        private Object m;
        private String n;
        private String p;
        private JSONObject q;
        private boolean d = false;
        private boolean o = false;

        public a A(long j) {
            this.g = j;
            return this;
        }

        public a B(String str) {
            this.f24820c = str;
            return this;
        }

        public a C(JSONObject jSONObject) {
            this.i = jSONObject;
            return this;
        }

        public a D(boolean z) {
            this.d = z;
            return this;
        }

        public a e(String str) {
            this.f = str;
            return this;
        }

        public a h(int i) {
            this.l = i;
            return this;
        }

        public a i(long j) {
            this.e = j;
            return this;
        }

        public a j(Object obj) {
            this.m = obj;
            return this;
        }

        public a k(String str) {
            this.f24819b = str;
            return this;
        }

        public a l(List<String> list) {
            this.k = list;
            return this;
        }

        public a m(JSONObject jSONObject) {
            this.h = jSONObject;
            return this;
        }

        public a n(boolean z) {
            this.o = z;
            return this;
        }

        public of5 o() {
            if (TextUtils.isEmpty(this.f24818a)) {
                this.f24818a = "umeng";
            }
            JSONObject jSONObject = new JSONObject();
            if (this.h == null) {
                this.h = new JSONObject();
            }
            try {
                Map<String, Object> map = this.j;
                if (map != null && !map.isEmpty()) {
                    for (Map.Entry<String, Object> entry : this.j.entrySet()) {
                        if (!this.h.has(entry.getKey())) {
                            this.h.putOpt(entry.getKey(), entry.getValue());
                        }
                    }
                }
                if (this.o) {
                    this.p = this.f24820c;
                    JSONObject jSONObject2 = new JSONObject();
                    this.q = jSONObject2;
                    if (this.d) {
                        jSONObject2.put("ad_extra_data", this.h.toString());
                    } else {
                        Iterator<String> itKeys = this.h.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            this.q.put(next, this.h.get(next));
                        }
                    }
                    this.q.put("category", this.f24818a);
                    this.q.put(RemoteMessageConst.Notification.TAG, this.f24819b);
                    this.q.put("value", this.e);
                    this.q.put("ext_value", this.g);
                    if (!TextUtils.isEmpty(this.n)) {
                        this.q.put("refer", this.n);
                    }
                    JSONObject jSONObject3 = this.i;
                    if (jSONObject3 != null) {
                        this.q = cl5.e(jSONObject3, this.q);
                    }
                    if (this.d) {
                        if (!this.q.has(MediationConstant.EXTRA_LOG_EXTRA) && !TextUtils.isEmpty(this.f)) {
                            this.q.put(MediationConstant.EXTRA_LOG_EXTRA, this.f);
                        }
                        this.q.put("is_ad_event", "1");
                    }
                }
                if (this.d) {
                    jSONObject.put("ad_extra_data", this.h.toString());
                    if (!jSONObject.has(MediationConstant.EXTRA_LOG_EXTRA) && !TextUtils.isEmpty(this.f)) {
                        jSONObject.put(MediationConstant.EXTRA_LOG_EXTRA, this.f);
                    }
                    jSONObject.put("is_ad_event", "1");
                } else {
                    jSONObject.put("extra", this.h);
                }
                if (!TextUtils.isEmpty(this.n)) {
                    jSONObject.putOpt("refer", this.n);
                }
                JSONObject jSONObject4 = this.i;
                if (jSONObject4 != null) {
                    jSONObject = cl5.e(jSONObject4, jSONObject);
                }
                this.h = jSONObject;
            } catch (Exception e) {
                ij5.w().j(e, "DownloadEventModel build");
            }
            return new of5(this);
        }

        public a t(String str) {
            this.n = str;
            return this;
        }
    }

    of5(a aVar) {
        this.f24815a = aVar.f24818a;
        this.f24816b = aVar.f24819b;
        this.f24817c = aVar.f24820c;
        this.d = aVar.d;
        this.e = aVar.e;
        this.f = aVar.f;
        this.g = aVar.g;
        this.h = aVar.h;
        this.i = aVar.i;
        this.j = aVar.k;
        this.k = aVar.l;
        this.l = aVar.m;
        this.n = aVar.o;
        this.o = aVar.p;
        this.p = aVar.q;
        this.m = aVar.n;
    }

    public long a() {
        return this.g;
    }

    public JSONObject b() {
        return this.p;
    }

    public String c() {
        return this.f24817c;
    }

    public JSONObject d() {
        return this.i;
    }

    public String e() {
        return this.f24815a;
    }

    public boolean f() {
        return this.n;
    }

    public String g() {
        return this.f;
    }

    public List<String> h() {
        return this.j;
    }

    public int i() {
        return this.k;
    }

    public boolean j() {
        return this.d;
    }

    public JSONObject k() {
        return this.h;
    }

    public long l() {
        return this.e;
    }

    public Object m() {
        return this.l;
    }

    public String n() {
        return this.o;
    }

    public String o() {
        return this.f24816b;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("category: ");
        sb.append(this.f24815a);
        sb.append("\ttag: ");
        sb.append(this.f24816b);
        sb.append("\tlabel: ");
        sb.append(this.f24817c);
        sb.append("\nisAd: ");
        sb.append(this.d);
        sb.append("\tadId: ");
        sb.append(this.e);
        sb.append("\tlogExtra: ");
        sb.append(this.f);
        sb.append("\textValue: ");
        sb.append(this.g);
        sb.append("\nextJson: ");
        sb.append(this.h);
        sb.append("\nparamsJson: ");
        sb.append(this.i);
        sb.append("\nclickTrackUrl: ");
        List<String> list = this.j;
        sb.append(list != null ? list.toString() : "");
        sb.append("\teventSource: ");
        sb.append(this.k);
        sb.append("\textraObject: ");
        Object obj = this.l;
        sb.append(obj != null ? obj.toString() : "");
        sb.append("\nisV3: ");
        sb.append(this.n);
        sb.append("\tV3EventName: ");
        sb.append(this.o);
        sb.append("\tV3EventParams: ");
        JSONObject jSONObject = this.p;
        sb.append(jSONObject != null ? jSONObject.toString() : "");
        return sb.toString();
    }
}
