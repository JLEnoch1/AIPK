package com.bytedance.sdk.openadsdk.core.tj;

import android.text.TextUtils;
import java.util.HashMap;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes3.dex */
public class m {
    private String ae;
    private String cw;
    private JSONArray g;
    private String j;
    private JSONArray jy;
    private String m;
    private String oq;
    private String qv;
    private String r;
    private String tl;
    private String up;
    private float vl;
    private HashMap<String, String> ws = new HashMap<>();
    private String xt;

    public String ae() {
        return this.cw;
    }

    public float cw() {
        return this.vl;
    }

    public String g() {
        return this.m;
    }

    public void j(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.ws.put(str, str2);
    }

    public String jy() {
        return this.oq;
    }

    public String m() {
        return this.xt;
    }

    public String oq() {
        return this.ae;
    }

    public String qv() {
        return this.tl;
    }

    public JSONArray r() {
        return this.jy;
    }

    public String tl() {
        return this.r;
    }

    public String up() {
        return this.j;
    }

    public JSONArray vl() {
        return this.g;
    }

    public String ws() {
        return this.qv;
    }

    public String xt() {
        return this.up;
    }

    public void ae(String str) {
        this.ae = str;
    }

    public void cw(String str) {
        this.xt = str;
    }

    public void g(String str) {
        this.oq = str;
    }

    public void m(String str) {
        this.m = str;
    }

    public void oq(String str) {
        this.qv = str;
    }

    public void r(String str) {
        this.cw = str;
    }

    public void tl(String str) {
        this.tl = str;
    }

    public void up(String str) {
        this.r = str;
    }

    public void xt(String str) {
        this.j = str;
    }

    public HashMap<String, String> j() {
        return this.ws;
    }

    public void xt(JSONArray jSONArray) {
        this.g = jSONArray;
    }

    public void j(String str) {
        this.up = str;
    }

    public void j(float f) {
        this.vl = f;
    }

    public void j(JSONArray jSONArray) {
        this.jy = jSONArray;
    }
}
