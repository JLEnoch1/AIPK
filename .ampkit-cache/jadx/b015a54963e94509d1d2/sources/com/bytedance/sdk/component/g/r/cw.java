package com.bytedance.sdk.component.g.r;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    private j j;
    private xt xt;

    /* JADX INFO: renamed from: com.bytedance.sdk.component.g.r.cw$cw, reason: collision with other inner class name */
    private static class C0287cw {
        private static final cw j = new cw();
    }

    public enum j {
        DEBUG,
        INFO,
        ERROR,
        OFF
    }

    public interface xt {
        void j(String str, String str2);
    }

    public static void j(j jVar) {
        synchronized (cw.class) {
            C0287cw.j.j = jVar;
        }
    }

    public static void xt(String str, String str2) {
        if (C0287cw.j.j.compareTo(j.DEBUG) <= 0) {
            cw unused = C0287cw.j;
        }
    }

    private cw() {
        this.j = j.OFF;
        this.xt = new com.bytedance.sdk.component.g.r.xt();
    }

    public static void j(String str, String str2) {
        if (C0287cw.j.j.compareTo(j.ERROR) <= 0) {
            C0287cw.j.xt.j(str, str2);
        }
    }
}
