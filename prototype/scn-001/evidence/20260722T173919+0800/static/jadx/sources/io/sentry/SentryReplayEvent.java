package io.sentry;

import defpackage.b90;
import defpackage.kl2;
import defpackage.mf1;
import defpackage.mg3;
import defpackage.pl2;
import defpackage.pr1;
import defpackage.tl2;
import defpackage.xq1;
import io.sentry.l0;
import io.sentry.protocol.Contexts;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class SentryReplayEvent extends l0 implements pr1 {
    private File p;
    private int t;
    private Date v;
    private Map<String, Object> z;
    private mg3 s = new mg3();
    private String q = "replay_event";
    private ReplayType r = ReplayType.SESSION;
    private List<String> x = new ArrayList();
    private List<String> y = new ArrayList();
    private List<String> w = new ArrayList();
    private Date u = b90.c();

    public enum ReplayType implements pr1 {
        SESSION,
        BUFFER;

        public static final class a implements xq1<ReplayType> {
            @Override // defpackage.xq1
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public ReplayType a(kl2 kl2Var, mf1 mf1Var) throws Exception {
                return ReplayType.valueOf(kl2Var.nextString().toUpperCase(Locale.ROOT));
            }
        }

        @Override // defpackage.pr1
        public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
            pl2Var.h(name().toLowerCase(Locale.ROOT));
        }
    }

    public static final class a implements xq1<SentryReplayEvent> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public SentryReplayEvent a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            l0.a aVar = new l0.a();
            SentryReplayEvent sentryReplayEvent = new SentryReplayEvent();
            kl2Var.beginObject();
            String strF0 = null;
            ReplayType replayType = null;
            Integer numW = null;
            Date dateE0 = null;
            HashMap map = null;
            mg3 mg3Var = null;
            Date dateE02 = null;
            List<String> list = null;
            List<String> list2 = null;
            List<String> list3 = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "replay_id":
                        mg3Var = (mg3) kl2Var.X(mf1Var, new mg3.a());
                        break;
                    case "replay_start_timestamp":
                        dateE02 = kl2Var.E0(mf1Var);
                        break;
                    case "type":
                        strF0 = kl2Var.f0();
                        break;
                    case "urls":
                        list = (List) kl2Var.x0();
                        break;
                    case "timestamp":
                        dateE0 = kl2Var.E0(mf1Var);
                        break;
                    case "error_ids":
                        list2 = (List) kl2Var.x0();
                        break;
                    case "trace_ids":
                        list3 = (List) kl2Var.x0();
                        break;
                    case "replay_type":
                        replayType = (ReplayType) kl2Var.X(mf1Var, new ReplayType.a());
                        break;
                    case "segment_id":
                        numW = kl2Var.W();
                        break;
                    default:
                        if (!aVar.a(sentryReplayEvent, strNextName, kl2Var, mf1Var)) {
                            if (map == null) {
                                map = new HashMap();
                            }
                            kl2Var.a0(mf1Var, map, strNextName);
                            break;
                        } else {
                            break;
                        }
                        break;
                }
            }
            kl2Var.endObject();
            if (strF0 != null) {
                sentryReplayEvent.p0(strF0);
            }
            if (replayType != null) {
                sentryReplayEvent.l0(replayType);
            }
            if (numW != null) {
                sentryReplayEvent.m0(numW.intValue());
            }
            if (dateE0 != null) {
                sentryReplayEvent.n0(dateE0);
            }
            sentryReplayEvent.j0(mg3Var);
            sentryReplayEvent.k0(dateE02);
            sentryReplayEvent.r0(list);
            sentryReplayEvent.i0(list2);
            sentryReplayEvent.o0(list3);
            sentryReplayEvent.q0(map);
            return sentryReplayEvent;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || SentryReplayEvent.class != obj.getClass()) {
            return false;
        }
        SentryReplayEvent sentryReplayEvent = (SentryReplayEvent) obj;
        return this.t == sentryReplayEvent.t && tl2.a(this.q, sentryReplayEvent.q) && this.r == sentryReplayEvent.r && tl2.a(this.s, sentryReplayEvent.s) && tl2.a(this.w, sentryReplayEvent.w) && tl2.a(this.x, sentryReplayEvent.x) && tl2.a(this.y, sentryReplayEvent.y);
    }

    public Date g0() {
        return this.u;
    }

    public String getType() {
        return this.q;
    }

    public File h0() {
        return this.p;
    }

    public int hashCode() {
        return tl2.b(this.q, this.r, this.s, Integer.valueOf(this.t), this.w, this.x, this.y);
    }

    public void i0(List<String> list) {
        this.x = list;
    }

    public void j0(mg3 mg3Var) {
        this.s = mg3Var;
    }

    public void k0(Date date) {
        this.v = date;
    }

    public void l0(ReplayType replayType) {
        this.r = replayType;
    }

    public void m0(int i) {
        this.t = i;
    }

    public void n0(Date date) {
        this.u = date;
    }

    public void o0(List<String> list) {
        this.y = list;
    }

    public void p0(String str) {
        this.q = str;
    }

    public void q0(Map<String, Object> map) {
        this.z = map;
    }

    public void r0(List<String> list) {
        this.w = list;
    }

    public void s0(File file) {
        this.p = file;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        pl2Var.f("type").h(this.q);
        pl2Var.f("replay_type").d(mf1Var, this.r);
        pl2Var.f("segment_id").a(this.t);
        pl2Var.f("timestamp").d(mf1Var, this.u);
        if (this.s != null) {
            pl2Var.f(Contexts.REPLAY_ID).d(mf1Var, this.s);
        }
        if (this.v != null) {
            pl2Var.f("replay_start_timestamp").d(mf1Var, this.v);
        }
        if (this.w != null) {
            pl2Var.f("urls").d(mf1Var, this.w);
        }
        if (this.x != null) {
            pl2Var.f("error_ids").d(mf1Var, this.x);
        }
        if (this.y != null) {
            pl2Var.f("trace_ids").d(mf1Var, this.y);
        }
        new l0.b().a(this, pl2Var, mf1Var);
        Map<String, Object> map = this.z;
        if (map != null) {
            for (String str : map.keySet()) {
                pl2Var.f(str).d(mf1Var, this.z.get(str));
            }
        }
        pl2Var.endObject();
    }
}
