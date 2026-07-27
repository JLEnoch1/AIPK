package com.bykv.vk.openvk.component.video.api.cw;

import android.os.Build;
import android.text.TextUtils;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class r implements Serializable {
    private int ae;
    private long av;
    private String az;
    private boolean i;
    public String j;
    private int jy;
    private int kt;
    private String m;
    private int mi;
    private String qv;
    private cw r;
    private cw up;
    private int vl;
    private boolean w;
    private List<String> ws;
    public int xt;
    private int tl = 204800;
    private int g = 0;
    private int oq = 0;
    public final HashMap<String, Object> cw = new HashMap<>();
    private int tj = 10000;
    private int f = 10000;
    private int v = 10000;
    private int x = 0;
    private JSONObject ch = new JSONObject();

    public r(String str, cw cwVar, cw cwVar2, int i, int i2) {
        this.mi = 0;
        this.kt = 0;
        this.m = str;
        this.r = cwVar;
        this.up = cwVar2;
        this.mi = i;
        this.kt = i2;
    }

    public boolean ae() {
        return this.w;
    }

    public String av() {
        if (ws()) {
            return this.up.vl();
        }
        cw cwVar = this.r;
        if (cwVar != null) {
            return cwVar.vl();
        }
        return null;
    }

    public float az() {
        if (ws()) {
            return this.up.tl();
        }
        cw cwVar = this.r;
        if (cwVar != null) {
            return cwVar.tl();
        }
        return -1.0f;
    }

    public cw ch() {
        if (ws()) {
            return this.up;
        }
        cw cwVar = this.r;
        if (cwVar != null) {
            return cwVar;
        }
        return null;
    }

    public int cw() {
        return this.ch.optInt("pitaya_code", 0);
    }

    public int f() {
        return this.x;
    }

    public int g() {
        return this.jy;
    }

    public String i() {
        if (ws()) {
            return this.up.az();
        }
        cw cwVar = this.r;
        if (cwVar != null) {
            return cwVar.az();
        }
        return null;
    }

    public JSONObject j() {
        return this.ch;
    }

    public boolean jy() {
        if (ws()) {
            return this.up.v();
        }
        cw cwVar = this.r;
        if (cwVar != null) {
            return cwVar.v();
        }
        return true;
    }

    public int kt() {
        return this.f;
    }

    public int m() {
        if (ws()) {
            return this.up.av();
        }
        cw cwVar = this.r;
        if (cwVar != null) {
            return cwVar.av();
        }
        return 0;
    }

    public int mi() {
        return this.tj;
    }

    public long oq() {
        return this.av;
    }

    public boolean qv() {
        return this.i;
    }

    public String r() {
        return this.ch.optString("pitaya_msg");
    }

    public int tj() {
        return this.v;
    }

    public int tl() {
        return this.vl;
    }

    public String up() {
        return this.m;
    }

    public cw v() {
        return this.r;
    }

    public long vl() {
        if (ws()) {
            return this.up.up();
        }
        cw cwVar = this.r;
        if (cwVar != null) {
            return cwVar.up();
        }
        return 0L;
    }

    public int w() {
        return this.mi;
    }

    public boolean ws() {
        cw cwVar;
        if (this.kt == 1 && (cwVar = this.up) != null && !TextUtils.isEmpty(cwVar.vl())) {
            if (com.bykv.vk.openvk.component.video.api.cw.up() == 2) {
                if (Build.VERSION.SDK_INT >= 26) {
                    return true;
                }
            } else if (this.mi == 1) {
                return true;
            }
        }
        return false;
    }

    public cw x() {
        return this.up;
    }

    public int xt() {
        return this.ch.optInt("pitaya_cache_size", 0);
    }

    public void ae(int i) {
        this.f = i;
    }

    public void cw(int i) {
        this.jy = i;
    }

    public void g(int i) {
        this.x = i;
    }

    public void j(String str) {
        this.m = str;
    }

    public void r(String str) {
        this.j = str;
    }

    public void tl(int i) {
        this.v = i;
    }

    public void up(int i) {
        this.mi = i;
    }

    public void xt(String str) {
        this.qv = str;
    }

    public void cw(String str) {
        this.az = str;
    }

    public void j(int i) {
        this.ae = i;
    }

    public void r(int i) {
        this.xt = i;
    }

    public synchronized Object up(String str) {
        return this.cw.get(str);
    }

    public void xt(int i) {
        this.vl = i;
    }

    public void j(boolean z) {
        this.w = z;
    }

    public void xt(boolean z) {
        this.i = z;
    }

    public void j(List<String> list) {
        this.ws = list;
    }

    public void m(int i) {
        this.tj = i;
    }

    public void j(long j) {
        this.av = j;
    }

    public synchronized void j(String str, Object obj) {
        this.cw.put(str, obj);
    }
}
