package io.sentry;

import defpackage.hg1;
import defpackage.jx;
import defpackage.lh3;
import defpackage.lo0;
import defpackage.mf1;
import defpackage.mw0;
import defpackage.nk;
import defpackage.rr1;
import defpackage.tl2;
import io.sentry.e1;
import io.sentry.exception.SentryEnvelopeException;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public final class e1 {
    private static final Charset d = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final f1 f22643a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Callable<byte[]> f22644b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private byte[] f22645c;

    /* JADX INFO: Access modifiers changed from: private */
    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private byte[] f22646a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Callable<byte[]> f22647b;

        public a(Callable<byte[]> callable) {
            this.f22647b = callable;
        }

        private static byte[] b(byte[] bArr) {
            return bArr != null ? bArr : new byte[0];
        }

        public byte[] a() throws Exception {
            Callable<byte[]> callable;
            if (this.f22646a == null && (callable = this.f22647b) != null) {
                this.f22646a = callable.call();
            }
            return b(this.f22646a);
        }
    }

    e1(f1 f1Var, byte[] bArr) {
        this.f22643a = (f1) tl2.c(f1Var, "SentryEnvelopeItemHeader is required.");
        this.f22645c = bArr;
        this.f22644b = null;
    }

    public static e1 A(final a0 a0Var, final long j, final hg1 hg1Var) throws SentryEnvelopeException {
        final File fileC = a0Var.C();
        final a aVar = new a(new Callable() { // from class: mf3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return e1.U(fileC, j, a0Var, hg1Var);
            }
        });
        return new e1(new f1(SentryItemType.Profile, new Callable() { // from class: io.sentry.w0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return e1.V(aVar);
            }
        }, "application-json", fileC.getName()), (Callable<byte[]>) new Callable() { // from class: io.sentry.y0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return aVar.a();
            }
        });
    }

    public static e1 B(final hg1 hg1Var, final mf1 mf1Var, final SentryReplayEvent sentryReplayEvent, final c0 c0Var, final boolean z) {
        final File fileH0 = sentryReplayEvent.h0();
        final a aVar = new a(new Callable() { // from class: nf3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return e1.X(hg1Var, sentryReplayEvent, c0Var, fileH0, mf1Var, z);
            }
        });
        return new e1(new f1(SentryItemType.ReplayVideo, new Callable() { // from class: io.sentry.a1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return e1.Y(aVar);
            }
        }, null, null), (Callable<byte[]>) new Callable() { // from class: io.sentry.b1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return aVar.a();
            }
        });
    }

    public static e1 C(final hg1 hg1Var, final Session session) throws IOException {
        tl2.c(hg1Var, "ISerializer is required.");
        tl2.c(session, "Session is required.");
        final a aVar = new a(new Callable() { // from class: jf3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return e1.a0(hg1Var, session);
            }
        });
        return new e1(new f1(SentryItemType.Session, new Callable() { // from class: io.sentry.x0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return e1.b0(aVar);
            }
        }, "application/json", null), (Callable<byte[]>) new Callable() { // from class: io.sentry.z0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return aVar.a();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ byte[] I(io.sentry.a aVar, long j, hg1 hg1Var, mf1 mf1Var) throws Exception {
        if (aVar.e() != null) {
            byte[] bArrE = aVar.e();
            v(bArrE.length, j, aVar.g());
            return bArrE;
        }
        if (aVar.i() != null) {
            byte[] bArrB = rr1.b(hg1Var, mf1Var, aVar.i());
            if (bArrB != null) {
                v(bArrB.length, j, aVar.g());
                return bArrB;
            }
        } else if (aVar.h() != null) {
            return mw0.b(aVar.h(), j);
        }
        throw new SentryEnvelopeException(String.format("Couldn't attach the attachment %s.\nPlease check that either bytes, serializable or a path is set.", aVar.g()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer J(a aVar) throws Exception {
        return Integer.valueOf(aVar.a().length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ byte[] L(hg1 hg1Var, jx jxVar) throws Exception {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, d));
            try {
                hg1Var.b(jxVar, bufferedWriter);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                bufferedWriter.close();
                byteArrayOutputStream.close();
                return byteArray;
            } finally {
            }
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer M(a aVar) throws Exception {
        return Integer.valueOf(aVar.a().length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ byte[] O(hg1 hg1Var, l0 l0Var) throws Exception {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, d));
            try {
                hg1Var.b(l0Var, bufferedWriter);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                bufferedWriter.close();
                byteArrayOutputStream.close();
                return byteArray;
            } finally {
            }
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer P(a aVar) throws Exception {
        return Integer.valueOf(aVar.a().length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer S(a aVar) throws Exception {
        return Integer.valueOf(aVar.a().length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ byte[] U(File file, long j, a0 a0Var, hg1 hg1Var) throws Exception {
        if (!file.exists()) {
            throw new SentryEnvelopeException(String.format("Dropping profiling trace data, because the file '%s' doesn't exists", file.getName()));
        }
        String strC = nk.c(mw0.b(file.getPath(), j), 3);
        if (strC.isEmpty()) {
            throw new SentryEnvelopeException("Profiling trace file is empty");
        }
        a0Var.G(strC);
        a0Var.F();
        try {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, d));
                    try {
                        hg1Var.b(a0Var, bufferedWriter);
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        bufferedWriter.close();
                        byteArrayOutputStream.close();
                        return byteArray;
                    } finally {
                    }
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (IOException e) {
                throw new SentryEnvelopeException(String.format("Failed to serialize profiling trace data\n%s", e.getMessage()));
            }
        } finally {
            file.delete();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer V(a aVar) throws Exception {
        return Integer.valueOf(aVar.a().length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ byte[] X(hg1 hg1Var, SentryReplayEvent sentryReplayEvent, c0 c0Var, File file, mf1 mf1Var, boolean z) throws Exception {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, d));
                try {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    hg1Var.b(sentryReplayEvent, bufferedWriter);
                    linkedHashMap.put(SentryItemType.ReplayEvent.getItemType(), byteArrayOutputStream.toByteArray());
                    byteArrayOutputStream.reset();
                    if (c0Var != null) {
                        hg1Var.b(c0Var, bufferedWriter);
                        linkedHashMap.put(SentryItemType.ReplayRecording.getItemType(), byteArrayOutputStream.toByteArray());
                        byteArrayOutputStream.reset();
                    }
                    if (file != null && file.exists()) {
                        byte[] bArrB = mw0.b(file.getPath(), 10485760L);
                        if (bArrB.length > 0) {
                            linkedHashMap.put(SentryItemType.ReplayVideo.getItemType(), bArrB);
                        }
                    }
                    byte[] bArrD0 = d0(linkedHashMap);
                    bufferedWriter.close();
                    byteArrayOutputStream.close();
                    return bArrD0;
                } finally {
                }
            } finally {
            }
        } catch (Throwable th) {
            try {
                mf1Var.b(SentryLevel.ERROR, "Could not serialize replay recording", th);
                if (file == null) {
                    return null;
                }
                if (z) {
                    mw0.a(file.getParentFile());
                    return null;
                }
                file.delete();
                return null;
            } finally {
                if (file != null) {
                    if (z) {
                        mw0.a(file.getParentFile());
                    } else {
                        file.delete();
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer Y(a aVar) throws Exception {
        return Integer.valueOf(aVar.a().length);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ byte[] a0(hg1 hg1Var, Session session) throws Exception {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(byteArrayOutputStream, d));
            try {
                hg1Var.b(session, bufferedWriter);
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                bufferedWriter.close();
                byteArrayOutputStream.close();
                return byteArray;
            } finally {
            }
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Integer b0(a aVar) throws Exception {
        return Integer.valueOf(aVar.a().length);
    }

    private static byte[] d0(Map<String, byte[]> map) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            byteArrayOutputStream.write((byte) (map.size() | 128));
            for (Map.Entry<String, byte[]> entry : map.entrySet()) {
                byte[] bytes = entry.getKey().getBytes(d);
                int length = bytes.length;
                byteArrayOutputStream.write(-39);
                byteArrayOutputStream.write((byte) length);
                byteArrayOutputStream.write(bytes);
                byte[] value = entry.getValue();
                int length2 = value.length;
                byteArrayOutputStream.write(-58);
                byteArrayOutputStream.write(ByteBuffer.allocate(4).order(ByteOrder.BIG_ENDIAN).putInt(length2).array());
                byteArrayOutputStream.write(value);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    private static void v(long j, long j2, String str) throws SentryEnvelopeException {
        if (j > j2) {
            throw new SentryEnvelopeException(String.format("Dropping attachment with filename '%s', because the size of the passed bytes with %d bytes is bigger than the maximum allowed attachment size of %d bytes.", str, Long.valueOf(j), Long.valueOf(j2)));
        }
    }

    public static e1 w(final hg1 hg1Var, final mf1 mf1Var, final io.sentry.a aVar, final long j) {
        final a aVar2 = new a(new Callable() { // from class: kf3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return e1.I(aVar, j, hg1Var, mf1Var);
            }
        });
        return new e1(new f1(SentryItemType.Attachment, (Callable<Integer>) new Callable() { // from class: io.sentry.s0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return e1.J(aVar2);
            }
        }, aVar.f(), aVar.g(), aVar.d()), (Callable<byte[]>) new Callable() { // from class: io.sentry.t0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return aVar2.a();
            }
        });
    }

    public static e1 x(final hg1 hg1Var, final jx jxVar) throws IOException {
        tl2.c(hg1Var, "ISerializer is required.");
        tl2.c(jxVar, "ClientReport is required.");
        final a aVar = new a(new Callable() { // from class: lf3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return e1.L(hg1Var, jxVar);
            }
        });
        return new e1(new f1(SentryItemType.resolve(jxVar), new Callable() { // from class: io.sentry.u0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return e1.M(aVar);
            }
        }, "application/json", null), (Callable<byte[]>) new Callable() { // from class: io.sentry.v0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return aVar.a();
            }
        });
    }

    public static e1 y(final hg1 hg1Var, final l0 l0Var) {
        tl2.c(hg1Var, "ISerializer is required.");
        tl2.c(l0Var, "SentryEvent is required.");
        final a aVar = new a(new Callable() { // from class: pf3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return e1.O(hg1Var, l0Var);
            }
        });
        return new e1(new f1(SentryItemType.resolve(l0Var), new Callable() { // from class: io.sentry.q0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return e1.P(aVar);
            }
        }, "application/json", null), (Callable<byte[]>) new Callable() { // from class: io.sentry.r0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return aVar.a();
            }
        });
    }

    public static e1 z(final lo0 lo0Var) {
        final a aVar = new a(new Callable() { // from class: of3
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return lo0Var.a();
            }
        });
        return new e1(new f1(SentryItemType.Statsd, new Callable() { // from class: io.sentry.c1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return e1.S(aVar);
            }
        }, "application/octet-stream", null), (Callable<byte[]>) new Callable() { // from class: io.sentry.d1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return aVar.a();
            }
        });
    }

    public jx D(hg1 hg1Var) throws Exception {
        f1 f1Var = this.f22643a;
        if (f1Var == null || f1Var.getType() != SentryItemType.ClientReport) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(E()), d));
        try {
            jx jxVar = (jx) hg1Var.c(bufferedReader, jx.class);
            bufferedReader.close();
            return jxVar;
        } catch (Throwable th) {
            try {
                bufferedReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public byte[] E() throws Exception {
        Callable<byte[]> callable;
        if (this.f22645c == null && (callable = this.f22644b) != null) {
            this.f22645c = callable.call();
        }
        return this.f22645c;
    }

    public g1 F(hg1 hg1Var) throws Exception {
        f1 f1Var = this.f22643a;
        if (f1Var == null || f1Var.getType() != SentryItemType.Event) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(E()), d));
        try {
            g1 g1Var = (g1) hg1Var.c(bufferedReader, g1.class);
            bufferedReader.close();
            return g1Var;
        } catch (Throwable th) {
            try {
                bufferedReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public f1 G() {
        return this.f22643a;
    }

    public lh3 H(hg1 hg1Var) throws Exception {
        f1 f1Var = this.f22643a;
        if (f1Var == null || f1Var.getType() != SentryItemType.Transaction) {
            return null;
        }
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(E()), d));
        try {
            lh3 lh3Var = (lh3) hg1Var.c(bufferedReader, lh3.class);
            bufferedReader.close();
            return lh3Var;
        } catch (Throwable th) {
            try {
                bufferedReader.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    e1(f1 f1Var, Callable<byte[]> callable) {
        this.f22643a = (f1) tl2.c(f1Var, "SentryEnvelopeItemHeader is required.");
        this.f22644b = (Callable) tl2.c(callable, "DataFactory is required.");
        this.f22645c = null;
    }
}
