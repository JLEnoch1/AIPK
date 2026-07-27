package com.bytedance.sdk.component.g.cw;

import com.bykv.vk.component.ttvideo.mediakit.medialoader.AVMDLDataLoader;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public class cw {
    public boolean j = false;
    public boolean xt = true;
    public Map<String, Integer> cw = null;
    public Map<String, String> r = null;
    public int up = 10;
    public int m = 1;
    public int ae = 1;
    public int tl = 10;
    public int g = 1;
    public int oq = 1;
    public int qv = AVMDLDataLoader.KeyIsMaxIpCountEachDomain;
    public int vl = 120;
    public String jy = null;
    public int ws = 0;
    public long az = 0;

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(" localEnable: ");
        sb.append(this.j);
        sb.append(" probeEnable: ");
        sb.append(this.xt);
        sb.append(" hostFilter: ");
        Map<String, Integer> map = this.cw;
        sb.append(map != null ? map.size() : 0);
        sb.append(" hostMap: ");
        Map<String, String> map2 = this.r;
        sb.append(map2 != null ? map2.size() : 0);
        sb.append(" reqTo: ");
        sb.append(this.up);
        sb.append("#");
        sb.append(this.m);
        sb.append("#");
        sb.append(this.ae);
        sb.append(" reqErr: ");
        sb.append(this.tl);
        sb.append("#");
        sb.append(this.g);
        sb.append("#");
        sb.append(this.oq);
        sb.append(" updateInterval: ");
        sb.append(this.qv);
        sb.append(" updateRandom: ");
        sb.append(this.vl);
        sb.append(" httpBlack: ");
        sb.append(this.jy);
        return sb.toString();
    }
}
