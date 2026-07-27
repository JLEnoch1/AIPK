package io.sentry.protocol;

import com.baidu.idl.face.platform.common.ConstantHelper;
import defpackage.kl2;
import defpackage.mf1;
import defpackage.od1;
import defpackage.pl2;
import defpackage.pr1;
import defpackage.tl2;
import defpackage.xq1;
import io.sentry.p1;
import io.sentry.protocol.Device;
import io.sentry.protocol.a;
import io.sentry.protocol.b;
import io.sentry.protocol.d;
import io.sentry.protocol.e;
import io.sentry.protocol.f;
import io.sentry.protocol.h;
import io.sentry.vendor.gson.stream.JsonToken;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes5.dex */
public final class Contexts extends ConcurrentHashMap<String, Object> implements pr1 {
    public static final String REPLAY_ID = "replay_id";
    private static final long serialVersionUID = 252445813254943011L;
    private final Object responseLock = new Object();

    public static final class a implements xq1<Contexts> {
        @Override // defpackage.xq1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public Contexts a(kl2 kl2Var, mf1 mf1Var) throws Exception {
            String strNextName;
            Contexts contexts = new Contexts();
            kl2Var.beginObject();
            while (kl2Var.peek() == JsonToken.NAME) {
                strNextName = kl2Var.nextName();
                strNextName.hashCode();
                switch (strNextName) {
                    case "device":
                        contexts.setDevice(new Device.a().a(kl2Var, mf1Var));
                        break;
                    case "response":
                        contexts.setResponse(new f.a().a(kl2Var, mf1Var));
                        break;
                    case "os":
                        contexts.setOperatingSystem(new e.a().a(kl2Var, mf1Var));
                        break;
                    case "app":
                        contexts.setApp(new a.C0694a().a(kl2Var, mf1Var));
                        break;
                    case "gpu":
                        contexts.setGpu(new d.a().a(kl2Var, mf1Var));
                        break;
                    case "trace":
                        contexts.setTrace(new p1.a().a(kl2Var, mf1Var));
                        break;
                    case "browser":
                        contexts.setBrowser(new b.a().a(kl2Var, mf1Var));
                        break;
                    case "runtime":
                        contexts.setRuntime(new h.a().a(kl2Var, mf1Var));
                        break;
                    default:
                        Object objX0 = kl2Var.x0();
                        if (objX0 == null) {
                            break;
                        } else {
                            contexts.put(strNextName, objX0);
                            break;
                        }
                        break;
                }
            }
            kl2Var.endObject();
            return contexts;
        }
    }

    public Contexts() {
    }

    private <T> T toContextType(String str, Class<T> cls) {
        Object obj = get(str);
        if (cls.isInstance(obj)) {
            return cls.cast(obj);
        }
        return null;
    }

    public io.sentry.protocol.a getApp() {
        return (io.sentry.protocol.a) toContextType("app", io.sentry.protocol.a.class);
    }

    public b getBrowser() {
        return (b) toContextType("browser", b.class);
    }

    public Device getDevice() {
        return (Device) toContextType(ConstantHelper.LOG_DE, Device.class);
    }

    public d getGpu() {
        return (d) toContextType("gpu", d.class);
    }

    public e getOperatingSystem() {
        return (e) toContextType("os", e.class);
    }

    public f getResponse() {
        return (f) toContextType("response", f.class);
    }

    public h getRuntime() {
        return (h) toContextType("runtime", h.class);
    }

    public p1 getTrace() {
        return (p1) toContextType(AgooConstants.MESSAGE_TRACE, p1.class);
    }

    @Override // defpackage.pr1
    public void serialize(pl2 pl2Var, mf1 mf1Var) throws IOException {
        pl2Var.beginObject();
        ArrayList<String> list = Collections.list(keys());
        Collections.sort(list);
        for (String str : list) {
            Object obj = get(str);
            if (obj != null) {
                pl2Var.f(str).d(mf1Var, obj);
            }
        }
        pl2Var.endObject();
    }

    public void setApp(io.sentry.protocol.a aVar) {
        put("app", aVar);
    }

    public void setBrowser(b bVar) {
        put("browser", bVar);
    }

    public void setDevice(Device device) {
        put(ConstantHelper.LOG_DE, device);
    }

    public void setGpu(d dVar) {
        put("gpu", dVar);
    }

    public void setOperatingSystem(e eVar) {
        put("os", eVar);
    }

    public void setResponse(f fVar) {
        synchronized (this.responseLock) {
            put("response", fVar);
        }
    }

    public void setRuntime(h hVar) {
        put("runtime", hVar);
    }

    public void setTrace(p1 p1Var) {
        tl2.c(p1Var, "traceContext is required");
        put(AgooConstants.MESSAGE_TRACE, p1Var);
    }

    public void withResponse(od1.a<f> aVar) {
        synchronized (this.responseLock) {
            f response = getResponse();
            if (response != null) {
                aVar.accept(response);
            } else {
                f fVar = new f();
                setResponse(fVar);
                aVar.accept(fVar);
            }
        }
    }

    public Contexts(Contexts contexts) {
        for (Map.Entry<String, Object> entry : contexts.entrySet()) {
            if (entry != null) {
                Object value = entry.getValue();
                if ("app".equals(entry.getKey()) && (value instanceof io.sentry.protocol.a)) {
                    setApp(new io.sentry.protocol.a((io.sentry.protocol.a) value));
                } else if ("browser".equals(entry.getKey()) && (value instanceof b)) {
                    setBrowser(new b((b) value));
                } else if (ConstantHelper.LOG_DE.equals(entry.getKey()) && (value instanceof Device)) {
                    setDevice(new Device((Device) value));
                } else if ("os".equals(entry.getKey()) && (value instanceof e)) {
                    setOperatingSystem(new e((e) value));
                } else if ("runtime".equals(entry.getKey()) && (value instanceof h)) {
                    setRuntime(new h((h) value));
                } else if ("gpu".equals(entry.getKey()) && (value instanceof d)) {
                    setGpu(new d((d) value));
                } else if (AgooConstants.MESSAGE_TRACE.equals(entry.getKey()) && (value instanceof p1)) {
                    setTrace(new p1((p1) value));
                } else if ("response".equals(entry.getKey()) && (value instanceof f)) {
                    setResponse(new f((f) value));
                } else {
                    put(entry.getKey(), value);
                }
            }
        }
    }
}
