package com.bytedance.sdk.openadsdk.core.up.r;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.tj.tl;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes3.dex */
public class up {
    private static final Map<String, AtomicBoolean> cw = new ConcurrentHashMap();
    j j;
    private final com.bytedance.sdk.openadsdk.core.up.r.j xt;

    /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.up.r.up$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] j;

        static {
            int[] iArr = new int[j.cw.values().length];
            j = iArr;
            try {
                iArr[j.cw.KV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                j[j.cw.DB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static class j {
        private final boolean cw;
        private final String j;
        private final xt m;
        private final int r;
        private final cw up;
        private final int xt;

        public enum cw {
            KV,
            DB;

            public static cw j(int i) {
                return i != 1 ? DB : KV;
            }
        }

        /* JADX INFO: renamed from: com.bytedance.sdk.openadsdk.core.up.r.up$j$j, reason: collision with other inner class name */
        public static class C0364j {
            private int xt;
            private String j = "Default";
            private boolean cw = true;
            private int r = 1;
            private cw up = cw.DB;
            private xt m = xt.TimeLast;

            public C0364j j(String str) {
                this.j = str;
                return this;
            }

            public C0364j j(boolean z) {
                this.cw = z;
                return this;
            }

            public C0364j j(cw cwVar) {
                this.up = cwVar;
                return this;
            }

            public C0364j j(xt xtVar) {
                this.m = xtVar;
                return this;
            }

            public C0364j j(int i) {
                this.r = i;
                return this;
            }

            public j j() {
                return new j(this, null);
            }
        }

        public enum xt {
            Random,
            TimeLast,
            CustomPriority;

            public static xt j(int i) {
                return i != 0 ? i != 2 ? TimeLast : CustomPriority : Random;
            }
        }

        /* synthetic */ j(C0364j c0364j, AnonymousClass1 anonymousClass1) {
            this(c0364j);
        }

        public int cw() {
            return this.r;
        }

        public xt r() {
            return this.m;
        }

        public boolean xt() {
            return this.cw;
        }

        private j(C0364j c0364j) {
            this.j = c0364j.j;
            this.xt = c0364j.xt;
            this.cw = c0364j.cw;
            this.up = c0364j.up;
            this.m = c0364j.m;
            this.r = c0364j.r;
        }

        public String j() {
            return this.j;
        }
    }

    public static class xt {
        public String cw;
        public long j;
        public int r = 7012;
        public String up;
        public long xt;

        public xt(String str, long j, long j2, String str2) {
            this.j = j;
            this.xt = j2;
            this.cw = str;
            this.up = str2;
        }

        public boolean j() {
            return (TextUtils.isEmpty(this.cw) || this.j == 0) ? false : true;
        }
    }

    public up(int i) {
        j jVarJ = j(i);
        this.j = jVarJ;
        if (AnonymousClass1.j[jVarJ.up.ordinal()] != 1) {
            this.xt = new com.bytedance.sdk.openadsdk.core.up.r.xt();
        } else {
            this.xt = new cw();
        }
    }

    private AtomicBoolean r(String str) {
        Map<String, AtomicBoolean> map = cw;
        if (!map.containsKey(str)) {
            map.put(str, new AtomicBoolean(false));
        }
        return map.get(str);
    }

    public void cw(String str) {
        try {
            if (r(str).compareAndSet(false, true)) {
                this.xt.xt(str);
            }
        } catch (Throwable unused) {
        }
    }

    public void j(String str, xt xtVar, boolean z, long j2) {
        try {
            this.xt.j(str, xtVar, z, j2, this.j);
        } catch (Throwable unused) {
        }
    }

    public void xt(String str) {
        try {
            this.xt.j(str, this.j);
        } catch (Throwable unused) {
        }
    }

    public xt j(String str, boolean z, long j2) {
        xt xtVarJ;
        try {
            synchronized (r(str)) {
                System.currentTimeMillis();
                xtVarJ = this.xt.j(str, this.j, j2);
                if (xtVarJ != null && xtVarJ.j()) {
                    if (z) {
                        this.xt.j(str, xtVarJ.up, true);
                    }
                    System.currentTimeMillis();
                }
            }
            return xtVarJ;
        } catch (Throwable unused) {
            return null;
        }
    }

    public xt j(String str, List<String> list) {
        xt xtVarJ;
        try {
            synchronized (r(str)) {
                System.currentTimeMillis();
                xtVarJ = this.xt.j(str, this.j, 0L, list);
                if (xtVarJ != null && xtVarJ.j()) {
                    System.currentTimeMillis();
                }
            }
            return xtVarJ;
        } catch (Throwable unused) {
            return null;
        }
    }

    public void j() {
        try {
            this.xt.j(this.j);
        } catch (Throwable unused) {
        }
    }

    public void j(String str) {
        try {
            this.xt.j(str);
        } catch (Throwable unused) {
        }
    }

    public void j(String str, String str2, boolean z) {
        try {
            synchronized (r(str)) {
                this.xt.j(str, str2, z);
            }
        } catch (Throwable unused) {
        }
    }

    public void j(String str, String str2) {
        try {
            synchronized (r(str)) {
                this.xt.j(str, str2);
            }
        } catch (Throwable unused) {
        }
    }

    private j j(int i) {
        tl.j jVarCw;
        String str;
        if (i == 3 || i == 4) {
            jVarCw = tl.cw();
            str = "Splash";
        } else if (i == 7) {
            jVarCw = tl.j();
            str = "Reward";
        } else if (i != 8) {
            jVarCw = null;
            str = null;
        } else {
            jVarCw = tl.xt();
            str = "Full";
        }
        if (jVarCw == null) {
            return new j.C0364j().j();
        }
        return new j.C0364j().j(str).j((i == 3 || i == 4) ? false : true).j(j.cw.j(jVarCw.up())).j(j.xt.j(jVarCw.xt())).j(jVarCw.cw()).j();
    }
}
