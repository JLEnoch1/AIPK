package defpackage;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.utils.vl;
import com.ss.android.socialbase.downloader.ae.cw;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class lc5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private volatile boolean f23878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentHashMap<Long, dz4> f23879b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final ConcurrentHashMap<Long, al5> f23880c;
    private final ConcurrentHashMap<Long, w95> d;
    private final ConcurrentHashMap<Long, ml5> e;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (lc5.this.f23878a) {
                return;
            }
            synchronized (lc5.class) {
                if (!lc5.this.f23878a) {
                    lc5.this.e.putAll(a65.c().g());
                    lc5.this.f23878a = true;
                }
            }
        }
    }

    private static class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static lc5 f23882a = new lc5(null);
    }

    /* synthetic */ lc5(a aVar) {
        this();
    }

    public static lc5 e() {
        return b.f23882a;
    }

    public w95 a(long j) {
        return this.d.get(Long.valueOf(j));
    }

    public ConcurrentHashMap<Long, ml5> b() {
        return this.e;
    }

    public dz4 c(long j) {
        return this.f23879b.get(Long.valueOf(j));
    }

    @NonNull
    public Map<Long, ml5> d(String str, String str2) {
        HashMap map = new HashMap();
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            for (ml5 ml5Var : this.e.values()) {
                if (ml5Var != null && TextUtils.equals(ml5Var.j(), str)) {
                    ml5Var.Y0(str2);
                    map.put(Long.valueOf(ml5Var.xt()), ml5Var);
                }
            }
        }
        return map;
    }

    public ml5 f(int i) {
        for (ml5 ml5Var : this.e.values()) {
            if (ml5Var != null && ml5Var.mi() == i) {
                return ml5Var;
            }
        }
        return null;
    }

    public ml5 g(cw cwVar) {
        if (cwVar == null) {
            return null;
        }
        for (ml5 ml5Var : this.e.values()) {
            if (ml5Var != null && ml5Var.mi() == cwVar.ae()) {
                return ml5Var;
            }
        }
        if (!TextUtils.isEmpty(cwVar.h())) {
            try {
                long j = wa5.j(new JSONObject(cwVar.h()), "extra");
                if (j != 0) {
                    for (ml5 ml5Var2 : this.e.values()) {
                        if (ml5Var2 != null && ml5Var2.xt() == j) {
                            return ml5Var2;
                        }
                    }
                    cz4.a().c("getNativeModelByInfo");
                }
            } catch (Exception e) {
                vl.j(e);
            }
        }
        for (ml5 ml5Var3 : this.e.values()) {
            if (ml5Var3 != null && TextUtils.equals(ml5Var3.j(), cwVar.oq())) {
                return ml5Var3;
            }
        }
        return null;
    }

    public ml5 h(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (ml5 ml5Var : this.e.values()) {
            if (ml5Var != null && str.equals(ml5Var.up())) {
                return ml5Var;
            }
        }
        return null;
    }

    public void i(long j, w95 w95Var) {
        if (w95Var != null) {
            this.d.put(Long.valueOf(j), w95Var);
        }
    }

    public void j(long j, al5 al5Var) {
        if (al5Var != null) {
            this.f23880c.put(Long.valueOf(j), al5Var);
        }
    }

    public void k(dz4 dz4Var) {
        if (dz4Var != null) {
            this.f23879b.put(Long.valueOf(dz4Var.r()), dz4Var);
            if (dz4Var.l() != null) {
                dz4Var.l().c(dz4Var.r());
                dz4Var.l().e(dz4Var.s());
            }
        }
    }

    public synchronized void l(List<Long> list) {
        ArrayList arrayList = new ArrayList();
        Iterator<Long> it = list.iterator();
        while (it.hasNext()) {
            long jLongValue = it.next().longValue();
            arrayList.add(String.valueOf(jLongValue));
            this.e.remove(Long.valueOf(jLongValue));
        }
        a65.c().e(arrayList);
    }

    public synchronized void m(ml5 ml5Var) {
        if (ml5Var == null) {
            return;
        }
        this.e.put(Long.valueOf(ml5Var.xt()), ml5Var);
        a65.c().f(ml5Var);
    }

    public void p(long j) {
        this.f23879b.remove(Long.valueOf(j));
        this.f23880c.remove(Long.valueOf(j));
        this.d.remove(Long.valueOf(j));
    }

    public ml5 q(long j) {
        return this.e.get(Long.valueOf(j));
    }

    @NonNull
    public ti5 r(long j) {
        ti5 ti5Var = new ti5();
        ti5Var.f26509a = j;
        ti5Var.f26510b = c(j);
        al5 al5VarT = t(j);
        ti5Var.f26511c = al5VarT;
        if (al5VarT == null) {
            ti5Var.f26511c = new br4();
        }
        w95 w95VarA = a(j);
        ti5Var.d = w95VarA;
        if (w95VarA == null) {
            ti5Var.d = new ed5();
        }
        return ti5Var;
    }

    public al5 t(long j) {
        return this.f23880c.get(Long.valueOf(j));
    }

    public ml5 u(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (ml5 ml5Var : this.e.values()) {
            if (ml5Var != null && str.equals(ml5Var.j())) {
                return ml5Var;
            }
        }
        return null;
    }

    public void v() {
        mc5.c().f(new a(), true);
    }

    public void w(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return;
        }
        for (dz4 dz4Var : this.f23879b.values()) {
            if ((dz4Var instanceof jz4) && TextUtils.equals(dz4Var.j(), str)) {
                ((jz4) dz4Var).z(str2);
            }
        }
    }

    private lc5() {
        this.f23878a = false;
        this.f23879b = new ConcurrentHashMap<>();
        this.f23880c = new ConcurrentHashMap<>();
        this.d = new ConcurrentHashMap<>();
        this.e = new ConcurrentHashMap<>();
    }
}
