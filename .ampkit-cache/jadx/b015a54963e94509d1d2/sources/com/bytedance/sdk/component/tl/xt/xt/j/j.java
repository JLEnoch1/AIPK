package com.bytedance.sdk.component.tl.xt.xt.j;

import com.bytedance.sdk.component.tl.j.r;
import com.bytedance.sdk.component.tl.j.tl;
import com.bytedance.sdk.component.tl.j.up;
import com.bytedance.sdk.component.tl.xt.xt.xt;
import com.bytedance.sdk.component.utils.vl;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private StringBuffer j = new StringBuffer();
    private AtomicLong xt = new AtomicLong(0);
    private AtomicLong cw = new AtomicLong(0);
    private AtomicLong r = new AtomicLong(0);
    private AtomicLong up = new AtomicLong(0);
    private AtomicLong m = new AtomicLong(0);
    private AtomicLong ae = new AtomicLong(0);
    private AtomicLong tl = new AtomicLong(0);
    private AtomicLong g = new AtomicLong(0);
    private AtomicLong oq = new AtomicLong(0);
    private AtomicLong qv = new AtomicLong(0);
    private AtomicLong vl = new AtomicLong(0);
    private AtomicLong jy = new AtomicLong(0);
    private AtomicLong ws = new AtomicLong(0);
    private AtomicLong az = new AtomicLong(0);
    private AtomicLong av = new AtomicLong(0);
    private AtomicLong i = new AtomicLong(0);
    private AtomicLong w = new AtomicLong(0);
    private AtomicLong mi = new AtomicLong(0);
    private AtomicLong kt = new AtomicLong(0);
    private AtomicLong tj = new AtomicLong(0);
    private AtomicLong f = new AtomicLong(0);
    private AtomicLong v = new AtomicLong(0);
    private AtomicLong x = new AtomicLong(0);

    public AtomicLong ae() {
        return this.g;
    }

    public AtomicLong av() {
        return this.tl;
    }

    public AtomicLong az() {
        return this.ae;
    }

    public StringBuffer ch() {
        return this.j;
    }

    public AtomicLong cw() {
        return this.f;
    }

    public AtomicLong f() {
        return this.i;
    }

    public AtomicLong g() {
        return this.cw;
    }

    public AtomicLong i() {
        return this.oq;
    }

    public AtomicLong j() {
        return this.x;
    }

    public AtomicLong jy() {
        return this.r;
    }

    public AtomicLong kt() {
        return this.az;
    }

    public synchronized void m() {
        jy().set(0L);
        tj().set(0L);
        f().set(0L);
        kt().set(0L);
        x().set(0L);
        v().set(0L);
        mi().set(0L);
        w().set(0L);
        av().set(0L);
        vl().set(0L);
        ws().set(0L);
        i().set(0L);
        az().set(0L);
        oq().set(0L);
        tl().set(0L);
        g().set(0L);
        ae().set(0L);
        qv().set(0L);
        r().set(0L);
        cw().set(0L);
        xt().set(0L);
        j().set(0L);
        try {
            if (this.j.length() != 0) {
                this.j.setLength(0);
            }
        } catch (Exception unused) {
        }
    }

    public AtomicLong mi() {
        return this.ws;
    }

    public AtomicLong oq() {
        return this.qv;
    }

    public AtomicLong qv() {
        return this.kt;
    }

    public AtomicLong r() {
        return this.tj;
    }

    public AtomicLong tj() {
        return this.av;
    }

    public AtomicLong tl() {
        return this.up;
    }

    public AtomicLong up() {
        return this.jy;
    }

    public AtomicLong v() {
        return this.w;
    }

    public AtomicLong vl() {
        return this.xt;
    }

    public AtomicLong w() {
        return this.vl;
    }

    public AtomicLong ws() {
        return this.m;
    }

    public AtomicLong x() {
        return this.mi;
    }

    public AtomicLong xt() {
        return this.v;
    }

    public synchronized void j(long j) {
        this.xt.getAndAdd(j);
        this.cw.incrementAndGet();
    }

    public JSONObject j(long j, up upVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            long j2 = g().get();
            long j3 = 1;
            jSONObject.put("create_save_cost_ts_avg", (vl().get() * 1.0f) / (j2 == 0 ? 1L : j2));
            jSONObject.put("save_success_count", j2);
            long j4 = tl().get();
            jSONObject.put("save_upload_cost_ts_avg", (jy().get() * 1.0f) / (j4 == 0 ? 1L : j4));
            jSONObject.put("will_send_count", j4);
            jSONObject.put("sdk_event_index", j);
            jSONObject.put("sdk_send_success_count", this.jy.get());
            jSONObject.put("all_delete_count", ws().get());
            jSONObject.put("success_delete_count", az().get());
            jSONObject.put("invalid_delete_count", av().get());
            jSONObject.put("will_save_count", i().get());
            jSONObject.put("did_send_count", oq().get());
            jSONObject.put("send_success_valid_count", w().get());
            long j5 = ae().get();
            jSONObject.put("send_success_invalid_count", mi().get());
            jSONObject.put("send_fail_count", j5);
            jSONObject.put("before_save_count", qv().get());
            jSONObject.put("success_tm", r().get());
            jSONObject.put("queue_timeout_tm", cw().get());
            jSONObject.put("after_upload_tm", xt().get());
            jSONObject.put("quit_tm", j().get());
            long j6 = tj().get();
            long j7 = f().get();
            jSONObject.put("success_request_cost_ts_avg", (v().get() * 1.0f) / (j6 == 0 ? 1L : j6));
            float f = x().get() * 1.0f;
            if (j7 != 0) {
                j3 = j7;
            }
            jSONObject.put("fail_request_cost_ts_avg", f / j3);
            jSONObject.put("request_count", kt().get());
            jSONObject.put("request_success_count", j6);
            jSONObject.put("request_fail_count", j7);
            jSONObject.put("is_multi_process", upVar.qv());
            jSONObject.put("app_start_time", xt.cw);
            jSONObject.put("app_first_time", xt.r);
            jSONObject.put("fail_code_list", this.j.toString());
            r rVarR = upVar.r();
            if (rVarR != null) {
                jSONObject.put("is_debug", rVarR.j());
                tl tlVarVl = rVarR.vl();
                if (tlVarVl != null) {
                    jSONObject.put("is_plugin", tlVarVl.tl());
                }
            }
        } catch (Exception e) {
            vl.j(e);
        }
        return jSONObject;
    }
}
