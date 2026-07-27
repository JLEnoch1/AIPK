package io.sentry;

import defpackage.kl2;
import defpackage.mf1;
import defpackage.oy3;
import defpackage.pl2;
import defpackage.pr1;
import defpackage.xq1;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.jetbrains.annotations.ApiStatus;
import org.jetbrains.annotations.VisibleForTesting;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class k0 implements pr1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    boolean f22683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Double f22684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    boolean f22685c;
    Double d;
    String e;
    boolean f;
    int g;
    private Map<String, Object> h;

    public static final class a implements xq1<k0> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public k0 a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            kl2Var.beginObject();
            k0 k0Var = new k0();
            ConcurrentHashMap concurrentHashMap = null;
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "trace_sampled":
                        Boolean boolY = kl2Var.y();
                        if (boolY == null) {
                            break;
                        } else {
                            k0Var.f22685c = boolY.booleanValue();
                            break;
                        }
                        break;
                    case "profiling_traces_dir_path":
                        String strF0 = kl2Var.f0();
                        if (strF0 == null) {
                            break;
                        } else {
                            k0Var.e = strF0;
                            break;
                        }
                        break;
                    case "is_profiling_enabled":
                        Boolean boolY2 = kl2Var.y();
                        if (boolY2 == null) {
                            break;
                        } else {
                            k0Var.f = boolY2.booleanValue();
                            break;
                        }
                        break;
                    case "profile_sampled":
                        Boolean boolY3 = kl2Var.y();
                        if (boolY3 == null) {
                            break;
                        } else {
                            k0Var.f22683a = boolY3.booleanValue();
                            break;
                        }
                        break;
                    case "profiling_traces_hz":
                        Integer numW = kl2Var.W();
                        if (numW == null) {
                            break;
                        } else {
                            k0Var.g = numW.intValue();
                            break;
                        }
                        break;
                    case "trace_sample_rate":
                        Double dV = kl2Var.v();
                        if (dV == null) {
                            break;
                        } else {
                            k0Var.d = dV;
                            break;
                        }
                        break;
                    case "profile_sample_rate":
                        Double dV2 = kl2Var.v();
                        if (dV2 == null) {
                            break;
                        } else {
                            k0Var.f22684b = dV2;
                            break;
                        }
                        break;
                    default:
                        if (concurrentHashMap == null) {
                            concurrentHashMap = new ConcurrentHashMap();
                        }
                        kl2Var.a0(mf1Var, concurrentHashMap, strNextName);
                        break;
                }
            }
            k0Var.h(concurrentHashMap);
            kl2Var.endObject();
            return k0Var;
        }
    }

    @VisibleForTesting
    public k0() {
        this.f22685c = false;
        this.d = null;
        this.f22683a = false;
        this.f22684b = null;
        this.e = null;
        this.f = false;
        this.g = 0;
    }

    public Double a() {
        return this.f22684b;
    }

    public String b() {
        return this.e;
    }

    public int c() {
        return this.g;
    }

    public Double d() {
        return this.d;
    }

    public boolean e() {
        return this.f22683a;
    }

    public boolean f() {
        return this.f;
    }

    public boolean g() {
        return this.f22685c;
    }

    public void h(Map<String, Object> map) {
        this.h = map;
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        pl2Var.f("profile_sampled").d(mf1Var, Boolean.valueOf(this.f22683a));
        pl2Var.f("profile_sample_rate").d(mf1Var, this.f22684b);
        pl2Var.f("trace_sampled").d(mf1Var, Boolean.valueOf(this.f22685c));
        pl2Var.f("trace_sample_rate").d(mf1Var, this.d);
        pl2Var.f("profiling_traces_dir_path").d(mf1Var, this.e);
        pl2Var.f("is_profiling_enabled").d(mf1Var, Boolean.valueOf(this.f));
        pl2Var.f("profiling_traces_hz").d(mf1Var, Integer.valueOf(this.g));
        Map<String, Object> map = this.h;
        if (map != null) {
            for (String str : map.keySet()) {
                Object obj = this.h.get(str);
                pl2Var.f(str);
                pl2Var.d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }

    k0(SentryOptions sentryOptions, oy3 oy3Var) {
        this.f22685c = oy3Var.d().booleanValue();
        this.d = oy3Var.c();
        this.f22683a = oy3Var.b().booleanValue();
        this.f22684b = oy3Var.a();
        this.e = sentryOptions.getProfilingTracesDirPath();
        this.f = sentryOptions.isProfilingEnabled();
        this.g = sentryOptions.getProfilingTracesHz();
    }
}
