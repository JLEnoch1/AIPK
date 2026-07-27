package io.sentry;

import defpackage.aa4;
import defpackage.bh3;
import defpackage.da4;
import defpackage.dh3;
import defpackage.eh3;
import defpackage.fh3;
import defpackage.hg1;
import defpackage.hh3;
import defpackage.hr1;
import defpackage.if3;
import defpackage.jr1;
import defpackage.jx;
import defpackage.ld3;
import defpackage.lh3;
import defpackage.m63;
import defpackage.mf1;
import defpackage.o13;
import defpackage.p13;
import defpackage.p91;
import defpackage.qf3;
import defpackage.tl2;
import defpackage.xq1;
import defpackage.y12;
import defpackage.y44;
import defpackage.y72;
import defpackage.ya2;
import defpackage.z12;
import io.sentry.SentryItemType;
import io.sentry.SentryLevel;
import io.sentry.SentryReplayEvent;
import io.sentry.Session;
import io.sentry.SpanStatus;
import io.sentry.a0;
import io.sentry.b0;
import io.sentry.c;
import io.sentry.c0;
import io.sentry.f1;
import io.sentry.g1;
import io.sentry.h1;
import io.sentry.k0;
import io.sentry.p0;
import io.sentry.p1;
import io.sentry.protocol.Contexts;
import io.sentry.protocol.DebugImage;
import io.sentry.protocol.Device;
import io.sentry.protocol.a;
import io.sentry.protocol.b;
import io.sentry.protocol.c;
import io.sentry.protocol.d;
import io.sentry.protocol.e;
import io.sentry.protocol.g;
import io.sentry.protocol.h;
import io.sentry.r1;
import io.sentry.rrweb.RRWebEventType;
import io.sentry.rrweb.RRWebInteractionEvent;
import io.sentry.rrweb.a;
import io.sentry.rrweb.c;
import io.sentry.rrweb.d;
import io.sentry.rrweb.f;
import io.sentry.rrweb.g;
import io.sentry.w1;
import java.io.BufferedOutputStream;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class p implements hg1 {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Charset f22722c = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SentryOptions f22723a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, xq1<?>> f22724b;

    public p(SentryOptions sentryOptions) {
        this.f22723a = sentryOptions;
        HashMap map = new HashMap();
        this.f22724b = map;
        map.put(io.sentry.protocol.a.class, new a.C0694a());
        map.put(c.class, new c.a());
        map.put(io.sentry.protocol.b.class, new b.a());
        map.put(Contexts.class, new Contexts.a());
        map.put(DebugImage.class, new DebugImage.a());
        map.put(io.sentry.protocol.c.class, new c.a());
        map.put(Device.class, new Device.a());
        map.put(Device.DeviceOrientation.class, new Device.DeviceOrientation.a());
        map.put(io.sentry.protocol.d.class, new d.a());
        map.put(y12.class, new y12.a());
        map.put(z12.class, new z12.a());
        map.put(y72.class, new y72.a());
        map.put(ya2.class, new ya2.a());
        map.put(io.sentry.protocol.e.class, new e.a());
        map.put(a0.class, new a0.b());
        map.put(b0.class, new b0.a());
        map.put(o13.class, new o13.a());
        map.put(p13.class, new p13.a());
        map.put(m63.class, new m63.a());
        map.put(c0.class, new c0.b());
        map.put(io.sentry.rrweb.a.class, new a.C0695a());
        map.put(RRWebEventType.class, new RRWebEventType.a());
        map.put(RRWebInteractionEvent.class, new RRWebInteractionEvent.a());
        map.put(io.sentry.rrweb.c.class, new c.a());
        map.put(io.sentry.rrweb.d.class, new d.a());
        map.put(io.sentry.rrweb.f.class, new f.a());
        map.put(io.sentry.rrweb.g.class, new g.a());
        map.put(io.sentry.protocol.g.class, new g.a());
        map.put(ld3.class, new ld3.a());
        map.put(p0.class, new p0.a());
        map.put(f1.class, new f1.a());
        map.put(g1.class, new g1.a());
        map.put(qf3.class, new qf3.a());
        map.put(SentryItemType.class, new SentryItemType.a());
        map.put(SentryLevel.class, new SentryLevel.a());
        map.put(h1.class, new h1.a());
        map.put(bh3.class, new bh3.a());
        map.put(io.sentry.protocol.h.class, new h.a());
        map.put(SentryReplayEvent.class, new SentryReplayEvent.a());
        map.put(dh3.class, new dh3.a());
        map.put(eh3.class, new eh3.a());
        map.put(fh3.class, new fh3.a());
        map.put(k0.class, new k0.a());
        map.put(hh3.class, new hh3.a());
        map.put(lh3.class, new lh3.a());
        map.put(Session.class, new Session.a());
        map.put(p1.class, new p1.a());
        map.put(r1.class, new r1.a());
        map.put(SpanStatus.class, new SpanStatus.a());
        map.put(y44.class, new y44.a());
        map.put(p91.class, new p91.a());
        map.put(w1.class, new w1.a());
        map.put(jx.class, new jx.a());
        map.put(da4.class, new da4.a());
        map.put(aa4.class, new aa4.a());
    }

    private <T> boolean g(Class<T> cls) {
        return cls.isArray() || Collection.class.isAssignableFrom(cls) || String.class.isAssignableFrom(cls) || Map.class.isAssignableFrom(cls);
    }

    private String h(Object obj, boolean z) throws IOException {
        StringWriter stringWriter = new StringWriter();
        jr1 jr1Var = new jr1(stringWriter, this.f22723a.getMaxDepth());
        if (z) {
            jr1Var.s("\t");
        }
        jr1Var.d(this.f22723a.getLogger(), obj);
        return stringWriter.toString();
    }

    @Override // defpackage.hg1
    public void a(if3 if3Var, OutputStream outputStream) throws Exception {
        tl2.c(if3Var, "The SentryEnvelope object is required.");
        tl2.c(outputStream, "The Stream object is required.");
        BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(new BufferedOutputStream(outputStream), f22722c));
        try {
            if3Var.b().serialize(new jr1(bufferedWriter, this.f22723a.getMaxDepth()), this.f22723a.getLogger());
            bufferedWriter.write("\n");
            for (e1 e1Var : if3Var.c()) {
                try {
                    byte[] bArrE = e1Var.E();
                    e1Var.G().serialize(new jr1(bufferedWriter, this.f22723a.getMaxDepth()), this.f22723a.getLogger());
                    bufferedWriter.write("\n");
                    bufferedWriter.flush();
                    outputStream.write(bArrE);
                    bufferedWriter.write("\n");
                } catch (Exception e) {
                    this.f22723a.getLogger().b(SentryLevel.ERROR, "Failed to create envelope item. Dropping it.", e);
                }
            }
        } finally {
            bufferedWriter.flush();
        }
    }

    @Override // defpackage.hg1
    public <T> void b(T t, Writer writer) throws IOException {
        tl2.c(t, "The entity is required.");
        tl2.c(writer, "The Writer object is required.");
        mf1 logger = this.f22723a.getLogger();
        SentryLevel sentryLevel = SentryLevel.DEBUG;
        if (logger.d(sentryLevel)) {
            this.f22723a.getLogger().c(sentryLevel, "Serializing object: %s", h(t, this.f22723a.isEnablePrettySerializationOutput()));
        }
        new jr1(writer, this.f22723a.getMaxDepth()).d(this.f22723a.getLogger(), t);
        writer.flush();
    }

    @Override // defpackage.hg1
    public <T> T c(Reader reader, Class<T> cls) {
        try {
            hr1 hr1Var = new hr1(reader);
            try {
                xq1<?> xq1Var = this.f22724b.get(cls);
                if (xq1Var != null) {
                    T tCast = cls.cast(xq1Var.a(hr1Var, this.f22723a.getLogger()));
                    hr1Var.close();
                    return tCast;
                }
                if (!g(cls)) {
                    hr1Var.close();
                    return null;
                }
                T t = (T) hr1Var.x0();
                hr1Var.close();
                return t;
            } finally {
            }
        } catch (Exception e) {
            this.f22723a.getLogger().b(SentryLevel.ERROR, "Error when deserializing", e);
            return null;
        }
    }

    @Override // defpackage.hg1
    public if3 d(InputStream inputStream) {
        tl2.c(inputStream, "The InputStream object is required.");
        try {
            return this.f22723a.getEnvelopeReader().a(inputStream);
        } catch (IOException e) {
            this.f22723a.getLogger().b(SentryLevel.ERROR, "Error deserializing envelope.", e);
            return null;
        }
    }

    @Override // defpackage.hg1
    public String e(Map<String, Object> map) throws Exception {
        return h(map, false);
    }

    @Override // defpackage.hg1
    public <T, R> T f(Reader reader, Class<T> cls, xq1<R> xq1Var) {
        try {
            hr1 hr1Var = new hr1(reader);
            try {
                if (!Collection.class.isAssignableFrom(cls)) {
                    T t = (T) hr1Var.x0();
                    hr1Var.close();
                    return t;
                }
                if (xq1Var == null) {
                    T t2 = (T) hr1Var.x0();
                    hr1Var.close();
                    return t2;
                }
                T t3 = (T) hr1Var.j0(this.f22723a.getLogger(), xq1Var);
                hr1Var.close();
                return t3;
            } finally {
            }
        } catch (Throwable th) {
            this.f22723a.getLogger().b(SentryLevel.ERROR, "Error when deserializing", th);
            return null;
        }
    }
}
