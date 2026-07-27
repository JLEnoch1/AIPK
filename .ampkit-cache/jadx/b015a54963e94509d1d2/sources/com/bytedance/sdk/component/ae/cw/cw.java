package com.bytedance.sdk.component.ae.cw;

import android.content.SharedPreferences;
import com.bytedance.sdk.component.oq.oq;
import com.bytedance.sdk.component.r.j.xt;
import com.bytedance.sdk.openadsdk.ats.AutoService;
import com.litepal_n.parser.LitePalParser;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class cw implements com.bytedance.sdk.component.r.j.xt {
    private static ThreadPoolExecutor j = null;
    private static int xt = 3;
    private final File cw;
    private long g;
    private long qv;
    private final File r;
    private volatile boolean tl;
    private final com.bytedance.sdk.component.ae.xt vl;
    private final boolean ws;
    private final Object up = new Object();
    private final Map<String, Object> m = new ConcurrentHashMap();
    private Map<String, Object> ae = new HashMap();
    private final List<Runnable> oq = new ArrayList();
    private AtomicBoolean jy = new AtomicBoolean(false);

    public final class j implements SharedPreferences.Editor {
        public j() {
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            cw.this.xt();
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor clear() {
            try {
                cw.cw(cw.this);
                cw.this.ae.clear();
            } catch (Exception unused) {
            }
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            return true;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putBoolean(String str, boolean z) {
            cw.this.j(str, Boolean.valueOf(z));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putFloat(String str, float f) {
            cw.this.j(str, Float.valueOf(f));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putInt(String str, int i) {
            cw.this.j(str, Integer.valueOf(i));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putLong(String str, long j) {
            cw.this.j(str, Long.valueOf(j));
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putString(String str, String str2) {
            cw.this.j(str, str2);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor putStringSet(String str, Set<String> set) {
            cw.this.j(str, set);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public SharedPreferences.Editor remove(String str) {
            cw.this.j(str);
            return this;
        }
    }

    public cw(File file, com.bytedance.sdk.component.ae.j jVar, com.bytedance.sdk.component.ae.xt xtVar, boolean z) {
        this.tl = false;
        this.ws = z;
        File file2 = new File(file.getParent(), file.getName() + ".prop");
        if (file2.exists() && file2.length() > 0) {
            jVar = new com.bytedance.sdk.component.ae.cw.j(null);
            file = file2;
        }
        this.cw = file;
        this.r = new File(file.getPath() + ".bak");
        this.tl = false;
        jVar = jVar == null ? new com.bytedance.sdk.component.ae.cw.j(null) : jVar;
        if (xtVar == null) {
            this.vl = new com.bytedance.sdk.component.ae.cw.j(null);
        } else {
            this.vl = xtVar;
        }
        j(jVar);
    }

    static /* synthetic */ long cw(cw cwVar) {
        long j2 = cwVar.g;
        cwVar.g = 1 + j2;
        return j2;
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        boolean zContainsKey;
        if (str == null) {
            str = "";
        }
        synchronized (this.up) {
            r();
            zContainsKey = this.m.containsKey(str);
        }
        return zContainsKey;
    }

    @Override // android.content.SharedPreferences
    public Map<String, ?> getAll() {
        Map<String, ?> mapM;
        if (!this.ws) {
            return m();
        }
        synchronized (this.up) {
            r();
            mapM = m();
        }
        return mapM;
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z) {
        boolean zCw;
        if (str == null) {
            str = "";
        }
        if (!this.ws) {
            return cw(str, z);
        }
        synchronized (this.up) {
            r();
            zCw = cw(str, z);
        }
        return zCw;
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f) {
        float fCw;
        if (str == null) {
            str = "";
        }
        if (!this.ws) {
            return cw(str, f);
        }
        synchronized (this.up) {
            r();
            fCw = cw(str, f);
        }
        return fCw;
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i) {
        int iCw;
        if (str == null) {
            str = "";
        }
        if (!this.ws) {
            return cw(str, i);
        }
        synchronized (this.up) {
            r();
            iCw = cw(str, i);
        }
        return iCw;
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j2) {
        long jCw;
        if (str == null) {
            str = "";
        }
        if (!this.ws) {
            return cw(str, j2);
        }
        synchronized (this.up) {
            r();
            jCw = cw(str, j2);
        }
        return jCw;
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        String strCw;
        if (str == null) {
            str = "";
        }
        if (!this.ws) {
            return cw(str, str2);
        }
        synchronized (this.up) {
            r();
            strCw = cw(str, str2);
        }
        return strCw;
    }

    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        Set<String> setCw;
        if (str == null) {
            str = "";
        }
        if (!this.ws) {
            return cw(str, set);
        }
        synchronized (this.up) {
            r();
            setCw = cw(str, set);
        }
        return setCw;
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, Object> ae() {
        HashMap map;
        synchronized ("SharedPreferencesImpl") {
            map = new HashMap(this.ae);
            this.ae = new HashMap();
        }
        HashMap map2 = new HashMap(this.m);
        if (map.isEmpty() && map2.isEmpty()) {
            return map2;
        }
        int i = 0;
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            Object obj = map2.get(str);
            if (value == null) {
                if (obj != null) {
                    map2.remove(str);
                    i++;
                }
            } else if (!value.equals(obj)) {
                map2.put(str, value);
                i++;
            }
        }
        if (i > 0) {
            return map2;
        }
        return null;
    }

    private String cw(String str, String str2) {
        try {
            Object obj = this.ae.get(str);
            if (obj == null) {
                obj = this.m.get(str);
            }
            return obj != null ? String.valueOf(obj) : str2;
        } catch (Exception e) {
            j("getValue error key =".concat(String.valueOf(str)), (Throwable) e);
            return str2;
        }
    }

    private Map<String, ?> m() {
        HashMap map = new HashMap(this.m);
        map.putAll(this.ae);
        return map;
    }

    private void r() {
        while (!this.tl) {
            try {
                this.up.wait();
            } catch (InterruptedException unused) {
            }
        }
    }

    private static ThreadPoolExecutor up() {
        ThreadPoolExecutor threadPoolExecutor = j;
        if (threadPoolExecutor != null) {
            return threadPoolExecutor;
        }
        synchronized (cw.class) {
            ThreadPoolExecutor threadPoolExecutor2 = j;
            if (threadPoolExecutor2 != null) {
                return threadPoolExecutor2;
            }
            int i = xt;
            com.bytedance.sdk.component.oq.r.r rVar = new com.bytedance.sdk.component.oq.r.r(i, i, 1000L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new oq("SharedPreferencesImpl"));
            j = rVar;
            return rVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void xt(com.bytedance.sdk.component.ae.j jVar) {
        Map<String, Object> mapJ;
        synchronized (this.up) {
            if (this.tl) {
                return;
            }
            if (this.r.exists()) {
                this.cw.delete();
                this.r.renameTo(this.cw);
            }
            try {
                mapJ = jVar.j(this.cw);
            } catch (Throwable th) {
                j("loadFromDisk error", th);
                mapJ = null;
            }
            synchronized (this.up) {
                this.tl = true;
                if (mapJ != null) {
                    try {
                        for (Map.Entry<String, Object> entry : mapJ.entrySet()) {
                            Object value = entry.getValue();
                            if (value != null) {
                                String key = entry.getKey();
                                if (key == null) {
                                    key = "";
                                }
                                this.m.put(key, value);
                            }
                        }
                    } finally {
                        this.up.notifyAll();
                    }
                }
            }
            synchronized (this.oq) {
                Iterator<Runnable> it = this.oq.iterator();
                while (it.hasNext()) {
                    it.next().run();
                }
                this.oq.clear();
            }
        }
    }

    private void j(final com.bytedance.sdk.component.ae.j jVar) {
        synchronized (this.up) {
            this.tl = false;
        }
        up().execute(new Runnable() { // from class: com.bytedance.sdk.component.ae.cw.cw.1
            @Override // java.lang.Runnable
            public void run() {
                cw.this.xt(jVar);
            }
        });
    }

    private Set<String> cw(String str, Set<String> set) {
        try {
            Set<String> set2 = (Set) this.ae.get(str);
            if (set2 == null) {
                set2 = (Set) this.m.get(str);
            }
            return set2 != null ? set2 : set;
        } catch (Exception e) {
            j("getValue error key =".concat(String.valueOf(str)), (Throwable) e);
            return set;
        }
    }

    private int cw(String str, int i) {
        try {
            Object obj = this.ae.get(str);
            if (obj == null) {
                obj = this.m.get(str);
            }
            if (obj instanceof Integer) {
                return ((Integer) obj).intValue();
            }
            if (obj instanceof Float) {
                return ((Float) obj).intValue();
            }
            return obj != null ? ((Integer) obj).intValue() : i;
        } catch (Exception e) {
            j("getValue error key =".concat(String.valueOf(str)), (Throwable) e);
            return i;
        }
    }

    private void j(Runnable runnable) {
        synchronized (this.oq) {
            if (this.tl) {
                runnable.run();
            } else {
                this.oq.add(runnable);
            }
        }
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public void j(final xt.j<Map<String, ?>> jVar) {
        if (this.tl) {
            jVar.j(this.m);
        } else {
            j(new Runnable() { // from class: com.bytedance.sdk.component.ae.cw.cw.4
                @Override // java.lang.Runnable
                public void run() {
                    jVar.j(cw.this.m);
                }
            });
        }
    }

    private long cw(String str, long j2) {
        try {
            Long l = (Long) this.ae.get(str);
            if (l == null) {
                l = (Long) this.m.get(str);
            }
            return l != null ? l.longValue() : j2;
        } catch (Exception e) {
            j("getValue error key =".concat(String.valueOf(str)), (Throwable) e);
            return j2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public <T> void j(String str, T t) {
        if (str == null) {
            str = "";
        }
        synchronized ("SharedPreferencesImpl") {
            this.ae.put(str, t);
            this.g++;
        }
    }

    private float cw(String str, float f) {
        try {
            Object obj = this.ae.get(str);
            if (obj == null) {
                obj = this.m.get(str);
            }
            if (obj instanceof Integer) {
                return ((Integer) obj).floatValue();
            }
            if (obj instanceof Float) {
                return ((Float) obj).floatValue();
            }
            return obj != null ? ((Float) obj).floatValue() : f;
        } catch (Exception e) {
            j("getValue error key =".concat(String.valueOf(str)), (Throwable) e);
            return f;
        }
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public void j(String str, int i) {
        j(str, Integer.valueOf(i));
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public void j(String str, long j2) {
        j(str, Long.valueOf(j2));
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public void j(String str, float f) {
        j(str, Float.valueOf(f));
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public void j(String str, boolean z) {
        j(str, Boolean.valueOf(z));
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public void j(String str, String str2) {
        j(str, str2);
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public int xt(String str, int i) {
        return getInt(str, i);
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public void j(String str, Set<String> set) {
        j(str, set);
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public long xt(String str, long j2) {
        return getLong(str, j2);
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public void j(String str) {
        synchronized ("SharedPreferencesImpl") {
            this.ae.put(str, null);
            this.g++;
        }
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public float xt(String str, float f) {
        return getFloat(str, f);
    }

    private boolean cw(String str, boolean z) {
        try {
            Boolean bool = (Boolean) this.ae.get(str);
            if (bool == null) {
                bool = (Boolean) this.m.get(str);
            }
            return bool != null ? bool.booleanValue() : z;
        } catch (Exception e) {
            j("getValue error key =".concat(String.valueOf(str)), (Throwable) e);
            return z;
        }
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public boolean xt(String str, boolean z) {
        return getBoolean(str, z);
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public String xt(String str, String str2) {
        return getString(str, str2);
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public Set<String> xt(String str, Set<String> set) {
        return getStringSet(str, set);
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public void j() {
        if (this.tl) {
            this.m.clear();
            synchronized ("SharedPreferencesImpl") {
                this.ae.clear();
                this.g++;
            }
            return;
        }
        j(new Runnable() { // from class: com.bytedance.sdk.component.ae.cw.cw.5
            @Override // java.lang.Runnable
            public void run() {
                cw.this.m.clear();
                synchronized ("SharedPreferencesImpl") {
                    cw.this.ae.clear();
                    cw.cw(cw.this);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.component.r.j.xt
    public void xt() {
        if (!this.tl) {
            if (this.jy.compareAndSet(false, true)) {
                j(new Runnable() { // from class: com.bytedance.sdk.component.ae.cw.cw.2
                    @Override // java.lang.Runnable
                    public void run() {
                        cw.this.jy.set(false);
                        cw.this.xt();
                    }
                });
            }
        } else if (this.qv != this.g && this.jy.compareAndSet(false, true)) {
            up().execute(new Runnable() { // from class: com.bytedance.sdk.component.ae.cw.cw.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        Map<String, Object> mapAe = cw.this.ae();
                        if (mapAe != null) {
                            cw.this.vl.j(mapAe, cw.this.cw);
                        }
                        cw.this.jy.set(false);
                    } catch (Exception e) {
                        cw.this.j("apply write error", (Throwable) e);
                    }
                }
            });
        }
    }

    @Override // android.content.SharedPreferences
    /* JADX INFO: renamed from: cw, reason: merged with bridge method [inline-methods] */
    public j edit() {
        synchronized (this.up) {
            r();
        }
        return new j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(String str, Throwable th) {
        com.bytedance.sdk.component.r.cw cwVar = (com.bytedance.sdk.component.r.cw) AutoService.j(com.bytedance.sdk.component.r.cw.class);
        if (cwVar != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("file", this.cw.getAbsolutePath());
                jSONObject.put("msg", str);
                jSONObject.put(LitePalParser.ATTR_CLASS, "SharedPreferencesImpl");
            } catch (JSONException unused) {
            }
            cwVar.j("kv", jSONObject, th);
        }
    }
}
