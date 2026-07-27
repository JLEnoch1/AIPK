package ms.bz.bd.c.Pgl;

import android.text.TextUtils;
import com.volcengine.mobsecBiz.metasec.listener.PglITokenObserver;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class pblu {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected String f24374a = "";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected String f24375b = "";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected String f24376c = "";
    protected String d = "";
    protected String e = "";
    protected String f = "";
    protected String g = "";
    protected String h = "";
    protected String i = "";
    protected String j = null;
    protected int k = -1;
    protected int l = -1;
    protected int m = 99999;
    protected Map<String, String> n = new HashMap();
    protected HashMap o = new HashMap();
    protected HashSet p = new HashSet();

    public interface pblb {
    }

    public static abstract class pgla<T extends pblb> extends pblu implements pblb {
        public pgla(String str, String str2, String str3, int i) {
            this.g = str;
            this.h = str2;
            this.i = str3;
            this.m = i;
            if (TextUtils.isEmpty(str) || "0".equals(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
                throw new IllegalArgumentException("sdkID or license must be set.");
            }
        }

        protected final pgla b() {
            this.k = 1;
            return this;
        }

        public T c(String str, String str2) {
            this.o.put(str, str2);
            return this;
        }

        public T d(PglITokenObserver pglITokenObserver) {
            if (pglITokenObserver != null) {
                this.p.add(pglITokenObserver);
            }
            return this;
        }

        public T e(int i) {
            this.k = i;
            return this;
        }

        public T f(String str) {
            this.f24376c = str;
            return this;
        }

        public T g(String str) {
            if (!str.equals("timeout") && !str.equals("error")) {
                if (!str.isEmpty()) {
                    this.o.put("kOA1", "1");
                }
                return this;
            }
            this.o.put("kOA1", "1");
            str = null;
            this.j = str;
            return this;
        }
    }

    protected pblu() {
    }

    static String a(Object obj) {
        return (obj == null || !(obj instanceof String)) ? "" : ((String) obj).trim();
    }
}
