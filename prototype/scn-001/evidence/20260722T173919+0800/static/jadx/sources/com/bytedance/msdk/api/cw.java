package com.bytedance.msdk.api;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    private int ae;
    private String av;
    private String az;
    private String cw;
    private String g;
    private final Map<String, String> i = new HashMap();
    private int j;
    private String jy;
    private String m;
    private String oq;
    private String qv;
    private String r;
    private String tl;
    private String up;
    private String vl;
    private String ws;
    private String xt;

    @Nullable
    public String ae() {
        return this.az;
    }

    @Nullable
    public String av() {
        return this.tl;
    }

    public int az() {
        return this.ae;
    }

    @Nullable
    public String cw() {
        return this.qv;
    }

    @Nullable
    public String g() {
        return this.xt;
    }

    @Nullable
    public String i() {
        return this.g;
    }

    public void j(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return;
        }
        this.i.clear();
        this.i.putAll(map);
    }

    @Nullable
    public String jy() {
        return this.m;
    }

    @Nullable
    public String m() {
        return this.ws;
    }

    @Nullable
    public String oq() {
        return this.cw;
    }

    @Nullable
    public String qv() {
        return this.r;
    }

    @Nullable
    public String r() {
        return this.vl;
    }

    @Nullable
    public String tl() {
        return this.av;
    }

    public String toString() {
        return "{mSdkNum='" + this.j + "', mSlotId='" + this.r + "', mLevelTag='" + this.up + "', mEcpm=" + this.m + ", mReqBiddingType=" + this.ae + "', mRequestId=" + this.g + ", mSubRitType=" + this.qv + '}';
    }

    @Nullable
    public String up() {
        return this.jy;
    }

    @Nullable
    public String vl() {
        return TextUtils.isEmpty(this.cw) ? this.xt : this.cw;
    }

    @Nullable
    public String ws() {
        return this.up;
    }

    @Nullable
    public String xt() {
        return this.oq;
    }

    public void ae(String str) {
        this.av = str;
    }

    public void cw(String str) {
        this.vl = str;
    }

    public void g(String str) {
        this.cw = str;
    }

    public void jy(String str) {
        this.tl = str;
    }

    public void m(String str) {
        this.az = str;
    }

    public void oq(String str) {
        this.r = str;
    }

    public void qv(String str) {
        this.m = str;
    }

    public void r(String str) {
        this.jy = str;
    }

    public void tl(String str) {
        this.xt = str;
    }

    public void up(String str) {
        this.ws = str;
    }

    public void vl(String str) {
        this.up = str;
    }

    public void ws(String str) {
        this.g = str;
    }

    public void xt(String str) {
        this.qv = str;
    }

    public void xt(int i) {
        this.ae = i;
    }

    public Map<String, String> j() {
        return this.i;
    }

    public void j(String str) {
        this.oq = str;
    }

    public void j(int i) {
        this.j = i;
    }
}
