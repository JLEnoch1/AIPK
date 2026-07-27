package com.bytedance.embedapplog;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import com.bytedance.embedapplog.ll;
import com.bytedance.embedapplog.tk;
import com.bytedance.embedapplog.up;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
final class wi {
    static final String j;
    private static String oq;
    private static long qv;
    private static final List<up> r;
    private static boolean vl;
    private static final String xt;
    private final gr ae;
    private final ReentrantLock cw = new ReentrantLock();
    private final AtomicBoolean g = new AtomicBoolean(false);
    private Map<String, String> jy;
    private final boolean m;
    private final Context tl;
    private final tk up;
    private Long ws;

    static {
        String str = wi.class.getSimpleName() + "#";
        xt = str;
        j = str;
        r = new ArrayList();
    }

    wi(Context context) {
        this.tl = context.getApplicationContext();
        tk tkVarJ = fx.j(context);
        this.up = tkVarJ;
        if (tkVarJ != null) {
            this.m = tkVarJ.j(context);
        } else {
            this.m = false;
        }
        this.ae = new gr(context);
    }

    private static Object[] cw() {
        Object[] array;
        List<up> list = r;
        synchronized (list) {
            array = list.size() > 0 ? list.toArray() : null;
        }
        return array;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void r() {
        int iIntValue;
        try {
            this.cw.lock();
            na naVarJ = this.ae.j();
            long jLongValue = -1;
            boolean z = false;
            if (naVarJ != null) {
                oq = naVarJ.j;
                Boolean bool = naVarJ.cw;
                vl = bool != null && bool.booleanValue();
                Long l = naVarJ.ae;
                qv = l == null ? -1L : l.longValue();
                this.jy = naVarJ.j();
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Pair<String, Boolean> pairJ = j(this.tl);
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            na naVar = null;
            String string = null;
            if (pairJ.first != null) {
                if (naVarJ != null) {
                    string = naVarJ.xt;
                    iIntValue = naVarJ.m.intValue() + 1;
                } else {
                    iIntValue = -1;
                }
                if (TextUtils.isEmpty(string)) {
                    string = UUID.randomUUID().toString();
                }
                String str = string;
                if (iIntValue <= 0) {
                    iIntValue = 1;
                }
                na naVar2 = new na((String) pairJ.first, str, (Boolean) pairJ.second, Long.valueOf(jElapsedRealtime2), Long.valueOf(System.currentTimeMillis()), Integer.valueOf(iIntValue), this.ws);
                this.ae.j(naVar2);
                naVar = naVar2;
            }
            if (naVar != null) {
                oq = naVar.j;
                Boolean bool2 = naVar.cw;
                if (bool2 != null && bool2.booleanValue()) {
                    z = true;
                }
                vl = z;
                Long l2 = naVar.ae;
                if (l2 != null) {
                    jLongValue = l2.longValue();
                }
                qv = jLongValue;
                this.jy = naVar.j();
            }
        } finally {
            this.cw.unlock();
            j(new up.j(oq, vl, qv), cw());
        }
    }

    public void xt() {
        if (this.g.compareAndSet(false, true)) {
            j(new Runnable() { // from class: com.bytedance.embedapplog.wi.1
                @Override // java.lang.Runnable
                public void run() {
                    wi.this.r();
                }
            });
        }
    }

    @Nullable
    @WorkerThread
    public Map<String, String> j(long j2) {
        if (!this.m) {
            return null;
        }
        if (!j.xt) {
            na naVarJ = this.ae.j();
            if (naVarJ != null) {
                return naVarJ.j();
            }
            return null;
        }
        xt();
        if (this.jy == null) {
            SystemClock.elapsedRealtime();
            try {
                if (this.cw.tryLock(j2, TimeUnit.MILLISECONDS)) {
                    this.cw.unlock();
                }
            } catch (InterruptedException e) {
                uc.j(e);
                return this.jy;
            }
        }
        return this.jy;
    }

    @AnyThread
    static void j(@Nullable up upVar) {
        List<up> list = r;
        synchronized (list) {
            list.add(upVar);
        }
        String str = oq;
        if (str != null) {
            j(new up.j(str, vl, qv), new Object[]{upVar});
        }
    }

    public tk j() {
        return this.up;
    }

    private static void j(@Nullable up.j jVar, Object[] objArr) {
        if (jVar == null || objArr == null) {
            return;
        }
        for (Object obj : objArr) {
            ((up) obj).j(jVar);
        }
    }

    static void j(JSONObject jSONObject, String str, Object obj) {
        if (TextUtils.isEmpty(str) || obj == null) {
            return;
        }
        try {
            jSONObject.put(str, obj);
        } catch (JSONException e) {
            uc.j(e);
        }
    }

    static <K, V> void j(Map<K, V> map, K k, V v) {
        if (k == null || v == null) {
            return;
        }
        map.put(k, v);
    }

    @NonNull
    @WorkerThread
    private Pair<String, Boolean> j(Context context) {
        String str;
        Boolean boolValueOf;
        tk.j jVarXt;
        tk tkVar = this.up;
        if (tkVar == null || (jVarXt = tkVar.xt(context)) == null) {
            str = null;
            boolValueOf = null;
        } else {
            str = jVarXt.xt;
            boolValueOf = Boolean.valueOf(jVarXt.cw);
            if (jVarXt instanceof ll.j) {
                this.ws = Long.valueOf(((ll.j) jVarXt).j);
            }
        }
        return new Pair<>(str, boolValueOf);
    }

    private static void j(Runnable runnable) {
        qo.j(j + "-query", runnable);
    }
}
