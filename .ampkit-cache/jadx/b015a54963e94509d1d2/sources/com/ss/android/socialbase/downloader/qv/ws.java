package com.ss.android.socialbase.downloader.qv;

import androidx.annotation.NonNull;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes5.dex */
public class ws {
    private final JSONObject j;
    private int xt;

    private ws(JSONObject jSONObject) {
        this.j = jSONObject;
    }

    private int av() {
        return this.j.optInt("url_balance", 2);
    }

    public long ae() {
        long jOptInt = ((long) this.j.optInt("segment_min_kb", 512)) * 1024;
        if (jOptInt < 65536) {
            return 65536L;
        }
        return jOptInt;
    }

    public float az() {
        return Math.min(Math.max(0.0f, (float) this.j.optDouble("poor_speed_ratio", 0.0d)), 1.0f);
    }

    public boolean cw() {
        return av() == 1;
    }

    public long g() {
        long jOptInt = ((long) this.j.optInt("segment_max_kb", 0)) * 1048576;
        if (jOptInt < ae()) {
            return -1L;
        }
        return jOptInt;
    }

    public void j(int i) {
        this.xt = xt(i);
    }

    public float jy() {
        return (float) this.j.optDouble("main_ratio", 0.0d);
    }

    public boolean m() {
        return this.j.optInt("segment_mode", 1) == 0;
    }

    public long oq() {
        long jOptInt = this.j.optInt("connect_timeout", -1);
        if (jOptInt >= 2000) {
            return jOptInt;
        }
        return -1L;
    }

    public long qv() {
        long jOptInt = this.j.optInt("read_timeout", -1);
        if (jOptInt >= 4000) {
            return jOptInt;
        }
        return -1L;
    }

    public int r() {
        return this.j.optInt("buffer_count", 512);
    }

    public long tl() {
        long jOptInt = ((long) this.j.optInt("segment_min_init_mb", 10)) * 1048576;
        if (jOptInt < 5242880) {
            return 5242880L;
        }
        return jOptInt;
    }

    public int up() {
        return this.j.optInt("buffer_size", 8192);
    }

    public int vl() {
        return this.j.optInt("ip_strategy", 0);
    }

    public int ws() {
        return this.j.optInt("ratio_segment", 0);
    }

    public boolean xt() {
        return av() > 0;
    }

    private int xt(int i) {
        int iOptInt = this.j.optInt("thread_count", 4);
        if (iOptInt > 16) {
            iOptInt = 16;
        }
        if (iOptInt > 0) {
            return av() == 1 ? Math.min(iOptInt, i) : iOptInt;
        }
        if (av() > 0) {
            return i;
        }
        return 1;
    }

    public int j() {
        return this.xt;
    }

    @NonNull
    public static ws j(@NonNull JSONObject jSONObject) {
        return new ws(jSONObject);
    }
}
