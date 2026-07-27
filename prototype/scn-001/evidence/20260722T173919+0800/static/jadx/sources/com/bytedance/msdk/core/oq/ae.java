package com.bytedance.msdk.core.oq;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class ae {
    private List<tl> ae;
    private String cw;
    private double g;
    private String j;
    private List<m> m;
    private int oq;
    private double qv;
    private tl r;
    private JSONObject tl;
    private j up;
    private String xt;

    public static class j {
        private String j;
        private List<oq> xt = new ArrayList();

        public void j(String str) {
            this.j = str;
        }

        public void j(List<oq> list) {
            this.xt = list;
        }
    }

    public JSONObject ae() {
        return this.tl;
    }

    public double cw() {
        return this.qv;
    }

    public List<oq> g() {
        j jVar = this.up;
        if (jVar == null) {
            return null;
        }
        return jVar.xt;
    }

    public double j() {
        return this.g;
    }

    public String m() {
        return this.cw;
    }

    public List<tl> r() {
        return this.ae;
    }

    public boolean tl() {
        j jVar = this.up;
        return (jVar == null || TextUtils.isEmpty(jVar.j)) ? false : true;
    }

    public List<m> up() {
        return this.m;
    }

    public int xt() {
        return this.oq;
    }

    public void cw(String str) {
        this.j = str;
    }

    public void j(String str) {
        try {
            this.g = Double.valueOf(str).doubleValue();
        } catch (Throwable unused) {
        }
    }

    public void r(String str) {
        this.xt = str;
    }

    public void up(String str) {
        this.cw = str;
    }

    public void xt(String str) {
        try {
            this.qv = Double.valueOf(str).doubleValue();
        } catch (Throwable unused) {
        }
    }

    public void j(int i) {
        this.oq = i;
    }

    public void xt(List<m> list) {
        this.m = list;
    }

    public void j(List<tl> list) {
        this.ae = list;
    }

    public void j(tl tlVar) {
        this.r = tlVar;
    }

    public void j(j jVar) {
        this.up = jVar;
    }

    public void j(JSONObject jSONObject) {
        this.tl = jSONObject;
    }
}
