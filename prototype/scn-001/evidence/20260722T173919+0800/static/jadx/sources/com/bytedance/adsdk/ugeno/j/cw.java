package com.bytedance.adsdk.ugeno.j;

import java.util.Map;
import java.util.TreeMap;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    private String ae;
    private int cw;
    private int g = 1;
    private Map<String, TreeMap<Float, String>> j;
    private j m;
    private JSONObject oq;
    private String r;
    private String tl;
    private long up;
    private long xt;

    public static class j {
        public String j;
        public String xt;
    }

    public j ae() {
        return this.m;
    }

    public long cw() {
        return this.xt;
    }

    public String g() {
        return this.tl;
    }

    public JSONObject j() {
        return this.oq;
    }

    public long m() {
        return this.up;
    }

    public int oq() {
        return this.g;
    }

    public int r() {
        return this.cw;
    }

    public String tl() {
        return this.ae;
    }

    public String toString() {
        return "AnimationModel{mKeyFramesMap=" + this.j + ", mDuration=" + this.xt + ", mPlayCount=" + this.cw + ", mPlayDirection=" + this.r + ", mDelay=" + this.up + ", mName=" + this.tl + ", mPlayState=" + this.g + ", mTransformOrigin='" + this.m + "', mTimingFunction='" + this.ae + "'}";
    }

    public String up() {
        return this.r;
    }

    public Map<String, TreeMap<Float, String>> xt() {
        return this.j;
    }

    public void cw(String str) {
        this.tl = str;
    }

    public void j(JSONObject jSONObject) {
        this.oq = jSONObject;
    }

    public void xt(long j2) {
        this.up = j2;
    }

    public void j(Map<String, TreeMap<Float, String>> map) {
        this.j = map;
    }

    public void xt(String str) {
        this.ae = str;
    }

    public void j(long j2) {
        this.xt = j2;
    }

    public void xt(int i) {
        this.g = i;
    }

    public void j(int i) {
        this.cw = i;
    }

    public void j(String str) {
        this.r = str;
    }

    public void j(j jVar) {
        this.m = jVar;
    }
}
