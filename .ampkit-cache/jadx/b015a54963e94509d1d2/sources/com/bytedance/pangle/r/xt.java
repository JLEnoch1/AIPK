package com.bytedance.pangle.r;

import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.api.m;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class xt {
    public static String ae = "7z_unzip_finish";
    public static String cw = "download_finish";
    public static String g = "load_finish";
    public static String j = "request_finish";
    public static String m = "7z_unzip_start";
    public static String oq = "rm_entry_finish";
    private static volatile xt qv = null;
    public static String r = "install_start";
    public static String tl = "load_start";
    public static String up = "install_finish";
    public static String xt = "download_start";
    private final List<com.bytedance.pangle.r.j> vl = new ArrayList();

    public static class j {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static int f8086a = 32007;
        public static int ae = 12002;
        public static int av = 22002;
        public static int az = 22001;
        public static int ch = 32005;
        public static int cw = -1;
        public static int f = 32002;
        public static int g = 12004;
        public static int gq = 42000;
        public static int h = 40000;
        public static int i = 22999;
        public static int j = 1;
        public static int jy = 21002;
        public static int kt = 32000;
        public static int l = 32008;
        public static int la = 41000;
        public static int m = 12001;
        public static int mi = 31000;
        public static int oq = 20000;
        public static int p = 32999;
        public static int qv = 21000;
        public static int r = -2;
        public static int rn = 50000;
        public static int s = 32006;
        public static int tj = 32001;
        public static int tl = 12003;
        public static int up = 12000;
        public static int v = 32003;
        public static int vl = 21001;
        public static int w = 30000;
        public static int wq = 50004;
        public static int ws = 22000;
        public static int x = 32004;
        public static int xt = 2;
    }

    private xt() {
    }

    public static xt j() {
        if (qv == null) {
            synchronized (xt.class) {
                qv = new xt();
            }
        }
        return qv;
    }

    public void j(@NonNull com.bytedance.pangle.r.j jVar) {
        synchronized (this.vl) {
            this.vl.add(jVar);
        }
    }

    public void j(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        synchronized (this.vl) {
            Iterator<com.bytedance.pangle.r.j> it = this.vl.iterator();
            while (it.hasNext()) {
                try {
                    it.next().j(str, jSONObject, jSONObject2, jSONObject3);
                } catch (Throwable th) {
                    m.j(th);
                }
            }
        }
    }
}
