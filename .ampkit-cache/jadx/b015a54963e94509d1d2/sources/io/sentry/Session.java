package io.sentry;

import defpackage.b90;
import defpackage.kl2;
import defpackage.kq3;
import defpackage.mf1;
import defpackage.pl2;
import defpackage.pr1;
import defpackage.xq1;
import defpackage.y44;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Date;
import java.util.Locale;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
public final class Session implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Date f22357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Date f22358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicInteger f22359c;
    private final String d;
    private final UUID e;
    private Boolean f;
    private State g;
    private Long h;
    private Double i;
    private final String j;
    private String k;
    private final String l;
    private final String m;
    private String n;
    private final Object o;
    private Map<String, Object> p;

    public enum State {
        Ok,
        Exited,
        Crashed,
        Abnormal
    }

    public static final class a implements xq1<Session> {
        private Exception c(String str, mf1 mf1Var) {
            String str2 = "Missing required field \"" + str + "\"";
            IllegalStateException illegalStateException = new IllegalStateException(str2);
            mf1Var.b(SentryLevel.ERROR, str2, illegalStateException);
            return illegalStateException;
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:62:0x00fc  */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0049  */
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Session a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            Long l;
            String strF0;
            kl2Var.beginObject();
            Integer numW = null;
            State stateValueOf = null;
            Date dateE0 = null;
            Date dateE02 = null;
            ConcurrentHashMap concurrentHashMap = null;
            String strF02 = null;
            UUID uuidFromString = null;
            Boolean boolY = null;
            Long lY = null;
            Double dV = null;
            String strF03 = null;
            String strF04 = null;
            String str = null;
            String strF05 = null;
            String strF06 = null;
            while (true) {
                String strF07 = str;
                String str2 = strF04;
                String str3 = strF03;
                Double d = dV;
                if (kl2Var.peek() != JsonToken.NAME) {
                    Long l2 = lY;
                    if (stateValueOf == null) {
                        throw c("status", mf1Var);
                    }
                    if (dateE0 == null) {
                        throw c("started", mf1Var);
                    }
                    if (numW == null) {
                        throw c("errors", mf1Var);
                    }
                    if (strF05 == null) {
                        throw c("release", mf1Var);
                    }
                    Session session = new Session(stateValueOf, dateE0, dateE02, numW.intValue(), strF02, uuidFromString, boolY, l2, d, str3, str2, strF07, strF05, strF06);
                    session.o(concurrentHashMap);
                    kl2Var.endObject();
                    return session;
                }
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                l = lY;
                switch (strNextName) {
                    case "duration":
                        dV = kl2Var.v();
                        str = strF07;
                        strF04 = str2;
                        strF03 = str3;
                        lY = l;
                        break;
                    case "started":
                        dateE0 = kl2Var.E0(mf1Var);
                        str = strF07;
                        strF04 = str2;
                        strF03 = str3;
                        dV = d;
                        lY = l;
                        break;
                    case "errors":
                        numW = kl2Var.W();
                        str = strF07;
                        strF04 = str2;
                        strF03 = str3;
                        dV = d;
                        lY = l;
                        break;
                    case "status":
                        String strC = kq3.c(kl2Var.f0());
                        if (strC != null) {
                            stateValueOf = State.valueOf(strC);
                        }
                        str = strF07;
                        strF04 = str2;
                        strF03 = str3;
                        dV = d;
                        lY = l;
                        break;
                    case "did":
                        strF02 = kl2Var.f0();
                        str = strF07;
                        strF04 = str2;
                        strF03 = str3;
                        dV = d;
                        lY = l;
                        break;
                    case "seq":
                        lY = kl2Var.Y();
                        str = strF07;
                        strF04 = str2;
                        strF03 = str3;
                        dV = d;
                        break;
                    case "sid":
                        try {
                            strF0 = kl2Var.f0();
                            try {
                                uuidFromString = UUID.fromString(strF0);
                            } catch (IllegalArgumentException unused) {
                                mf1Var.c(SentryLevel.ERROR, "%s sid is not valid.", strF0);
                            }
                            break;
                        } catch (IllegalArgumentException unused2) {
                            strF0 = null;
                        }
                        str = strF07;
                        strF04 = str2;
                        strF03 = str3;
                        dV = d;
                        lY = l;
                        break;
                    case "init":
                        boolY = kl2Var.y();
                        str = strF07;
                        strF04 = str2;
                        strF03 = str3;
                        dV = d;
                        lY = l;
                        break;
                    case "timestamp":
                        dateE02 = kl2Var.E0(mf1Var);
                        str = strF07;
                        strF04 = str2;
                        strF03 = str3;
                        dV = d;
                        lY = l;
                        break;
                    case "attrs":
                        kl2Var.beginObject();
                        strF04 = str2;
                        strF03 = str3;
                        while (kl2Var.peek() == JsonToken.NAME) {
                            String strNextName2 = kl2Var.nextName();
                            strNextName2.hashCode();
                            switch (strNextName2) {
                                case "environment":
                                    strF07 = kl2Var.f0();
                                    break;
                                case "release":
                                    strF05 = kl2Var.f0();
                                    break;
                                case "ip_address":
                                    strF03 = kl2Var.f0();
                                    break;
                                case "user_agent":
                                    strF04 = kl2Var.f0();
                                    break;
                                default:
                                    kl2Var.skipValue();
                                    break;
                            }
                        }
                        kl2Var.endObject();
                        str = strF07;
                        dV = d;
                        lY = l;
                        break;
                    case "abnormal_mechanism":
                        strF06 = kl2Var.f0();
                        str = strF07;
                        strF04 = str2;
                        strF03 = str3;
                        dV = d;
                        lY = l;
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        kl2Var.a0(mf1Var, concurrentHashMap, strNextName);
                        str = strF07;
                        strF04 = str2;
                        strF03 = str3;
                        dV = d;
                        lY = l;
                        break;
                }
            }
        }
    }

    public Session(State state, Date date, Date date2, int i, String str, UUID uuid, Boolean bool, Long l, Double d, String str2, String str3, String str4, String str5, String str6) {
        this.o = new Object();
        this.g = state;
        this.f22357a = date;
        this.f22358b = date2;
        this.f22359c = new AtomicInteger(i);
        this.d = str;
        this.e = uuid;
        this.f = bool;
        this.h = l;
        this.i = d;
        this.j = str2;
        this.k = str3;
        this.l = str4;
        this.m = str5;
        this.n = str6;
    }

    private double a(Date date) {
        return Math.abs(date.getTime() - this.f22357a.getTime()) / 1000.0d;
    }

    private long i(Date date) {
        long time = date.getTime();
        return time < 0 ? Math.abs(time) : time;
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Session clone() {
        return new Session(this.g, this.f22357a, this.f22358b, this.f22359c.get(), this.d, this.e, this.f, this.h, this.i, this.j, this.k, this.l, this.m, this.n);
    }

    public void c() {
        d(b90.c());
    }

    public void d(Date date) {
        synchronized (this.o) {
            this.f = null;
            if (this.g == State.Ok) {
                this.g = State.Exited;
            }
            if (date != null) {
                this.f22358b = date;
            } else {
                this.f22358b = b90.c();
            }
            Date date2 = this.f22358b;
            if (date2 != null) {
                this.i = Double.valueOf(a(date2));
                this.h = Long.valueOf(i(this.f22358b));
            }
        }
    }

    public int e() {
        return this.f22359c.get();
    }

    public String f() {
        return this.n;
    }

    public Boolean g() {
        return this.f;
    }

    public String h() {
        return this.m;
    }

    public UUID j() {
        return this.e;
    }

    public Date k() {
        Date date = this.f22357a;
        if (date == null) {
            return null;
        }
        return (Date) date.clone();
    }

    public State l() {
        return this.g;
    }

    public boolean m() {
        return this.g != State.Ok;
    }

    @ApiStatus.Internal
    public void n() {
        this.f = Boolean.TRUE;
    }

    public void o(Map<String, Object> map) {
        this.p = map;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        if (this.e != null) {
            pl2Var.f("sid").h(this.e.toString());
        }
        if (this.d != null) {
            pl2Var.f("did").h(this.d);
        }
        if (this.f != null) {
            pl2Var.f("init").k(this.f);
        }
        pl2Var.f("started").d(mf1Var, this.f22357a);
        pl2Var.f("status").d(mf1Var, this.g.name().toLowerCase(Locale.ROOT));
        if (this.h != null) {
            pl2Var.f("seq").j(this.h);
        }
        pl2Var.f("errors").a(this.f22359c.intValue());
        if (this.i != null) {
            pl2Var.f("duration").j(this.i);
        }
        if (this.f22358b != null) {
            pl2Var.f("timestamp").d(mf1Var, this.f22358b);
        }
        if (this.n != null) {
            pl2Var.f("abnormal_mechanism").d(mf1Var, this.n);
        }
        pl2Var.f("attrs");
        pl2Var.beginObject();
        pl2Var.f("release").d(mf1Var, this.m);
        if (this.l != null) {
            pl2Var.f("environment").d(mf1Var, this.l);
        }
        if (this.j != null) {
            pl2Var.f("ip_address").d(mf1Var, this.j);
        }
        if (this.k != null) {
            pl2Var.f("user_agent").d(mf1Var, this.k);
        }
        pl2Var.endObject();
        Map<String, Object> map = this.p;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.p.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }

    public boolean update(State state, String str, boolean z) {
        return update(state, str, z, null);
    }

    public boolean update(State state, String str, boolean z, String str2) {
        boolean z2;
        boolean z3;
        synchronized (this.o) {
            z2 = true;
            if (state != null) {
                try {
                    this.g = state;
                    z3 = true;
                } catch (Throwable th) {
                    throw th;
                }
            } else {
                z3 = false;
            }
            if (str != null) {
                this.k = str;
                z3 = true;
            }
            if (z) {
                this.f22359c.addAndGet(1);
                z3 = true;
            }
            if (str2 != null) {
                this.n = str2;
            } else {
                z2 = z3;
            }
            if (z2) {
                this.f = null;
                Date dateC = b90.c();
                this.f22358b = dateC;
                if (dateC != null) {
                    this.h = Long.valueOf(i(dateC));
                }
            }
        }
        return z2;
    }

    public Session(String str, y44 y44Var, String str2, String str3) {
        this(State.Ok, b90.c(), b90.c(), 0, str, UUID.randomUUID(), Boolean.TRUE, null, null, y44Var != null ? y44Var.n() : null, null, str2, str3, null);
    }
}
