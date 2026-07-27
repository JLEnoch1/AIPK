package io.sentry.android.replay;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import androidx.compose.runtime.internal.StabilityInferred;
import com.huawei.hms.framework.common.ContainerUtils;
import defpackage.a02;
import defpackage.b00;
import defpackage.b90;
import defpackage.c31;
import defpackage.ce0;
import defpackage.e31;
import defpackage.ed2;
import defpackage.g63;
import defpackage.hw;
import defpackage.j91;
import defpackage.k14;
import defpackage.k34;
import defpackage.mg3;
import defpackage.mw0;
import defpackage.nh3;
import defpackage.pn1;
import defpackage.pt1;
import defpackage.rv3;
import defpackage.sw0;
import defpackage.ut1;
import defpackage.uw0;
import defpackage.wx;
import defpackage.z33;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SentryReplayEvent;
import io.sentry.android.replay.ReplayCache;
import io.sentry.android.replay.video.SimpleVideoEncoder;
import io.sentry.c0;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.b;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.s;
import kotlin.collections.t;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.o;
import kotlin.text.p;

/* JADX INFO: loaded from: classes5.dex */
@StabilityInferred(parameters = 0)
public final class ReplayCache implements Closeable {
    public static final a j = new a(null);
    public static final int k = 8;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SentryOptions f22533a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final mg3 f22534b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AtomicBoolean f22535c;
    private final Object d;
    private SimpleVideoEncoder e;
    private final ut1 f;
    private final List<g63> g;
    private final LinkedHashMap<String, String> h;
    private final ut1 i;

    public static final class a {

        /* JADX INFO: renamed from: io.sentry.android.replay.ReplayCache$a$a, reason: collision with other inner class name */
        public static final class C0690a<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return b00.a(Long.valueOf(((g63) t).c()), Long.valueOf(((g63) t2).c()));
            }
        }

        public static final class b<T> implements Comparator {
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                return b00.a(Long.valueOf(((io.sentry.rrweb.b) t).e()), Long.valueOf(((io.sentry.rrweb.b) t2).e()));
            }
        }

        private a() {
        }

        public /* synthetic */ a(ce0 ce0Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final boolean b(ReplayCache replayCache, File file, String str) {
            pn1.f(replayCache, "$cache");
            pn1.e(str, "name");
            if (p.n(str, ".jpg", false, 2, null)) {
                File file2 = new File(file, str);
                Long lK = o.k(uw0.f(file2));
                if (lK != null) {
                    ReplayCache.m(replayCache, file2, lK.longValue(), null, 4, null);
                }
            }
            return false;
        }

        /* JADX WARN: Removed duplicated region for block: B:91:0x0211  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final pt1 c(SentryOptions sentryOptions, mg3 mg3Var, e31<? super mg3, ReplayCache> e31Var) throws IOException {
            Date dateD;
            SentryReplayEvent.ReplayType replayTypeValueOf;
            final ReplayCache replayCache;
            List listJ;
            String str = "";
            pn1.f(sentryOptions, "options");
            pn1.f(mg3Var, "replayId");
            File fileD = d(sentryOptions, mg3Var);
            File file = new File(fileD, ".ongoing_segment");
            if (!file.exists()) {
                sentryOptions.getLogger().c(SentryLevel.DEBUG, "No ongoing segment found for replay: %s", mg3Var);
                mw0.a(fileD);
                return null;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Reader inputStreamReader = new InputStreamReader(new FileInputStream(file), hw.f22010b);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                Iterator<String> it = rv3.c(bufferedReader).iterator();
                while (it.hasNext()) {
                    List listI0 = StringsKt__StringsKt.i0(it.next(), new String[]{ContainerUtils.KEY_VALUE_DELIMITER}, false, 2, 2, null);
                    Pair pairA = k14.a((String) listI0.get(0), (String) listI0.get(1));
                    linkedHashMap.put(pairA.getFirst(), pairA.getSecond());
                }
                wx.a(bufferedReader, null);
                String str2 = (String) linkedHashMap.get("config.height");
                Integer numI = str2 != null ? o.i(str2) : null;
                String str3 = (String) linkedHashMap.get("config.width");
                Integer numI2 = str3 != null ? o.i(str3) : null;
                String str4 = (String) linkedHashMap.get("config.frame-rate");
                Integer numI3 = str4 != null ? o.i(str4) : null;
                String str5 = (String) linkedHashMap.get("config.bit-rate");
                Integer numI4 = str5 != null ? o.i(str5) : null;
                String str6 = (String) linkedHashMap.get("segment.id");
                Integer numI5 = str6 != null ? o.i(str6) : null;
                try {
                    String str7 = (String) linkedHashMap.get("segment.timestamp");
                    if (str7 == null) {
                        str7 = "";
                    }
                    dateD = b90.e(str7);
                } catch (Throwable unused) {
                    dateD = null;
                }
                try {
                    String str8 = (String) linkedHashMap.get("replay.type");
                    if (str8 != null) {
                        str = str8;
                    }
                    replayTypeValueOf = SentryReplayEvent.ReplayType.valueOf(str);
                } catch (Throwable unused2) {
                    replayTypeValueOf = null;
                }
                if (numI == null || numI2 == null || numI3 == null || numI4 == null || numI5 == null || numI5.intValue() == -1 || dateD == null || replayTypeValueOf == null) {
                    sentryOptions.getLogger().c(SentryLevel.DEBUG, "Incorrect segment values found for replay: %s, deleting the replay", mg3Var);
                    mw0.a(fileD);
                    return null;
                }
                io.sentry.android.replay.a aVar = new io.sentry.android.replay.a(numI2.intValue(), numI.intValue(), 1.0f, 1.0f, numI3.intValue(), numI4.intValue());
                if (e31Var == null || (replayCache = e31Var.invoke(mg3Var)) == null) {
                    replayCache = new ReplayCache(sentryOptions, mg3Var);
                }
                File fileH = replayCache.H();
                if (fileH != null) {
                    fileH.listFiles(new FilenameFilter() { // from class: e63
                        @Override // java.io.FilenameFilter
                        public final boolean accept(File file2, String str9) {
                            return ReplayCache.a.b(replayCache, file2, str9);
                        }
                    });
                }
                if (replayCache.E().isEmpty()) {
                    sentryOptions.getLogger().c(SentryLevel.DEBUG, "No frames found for replay: %s, deleting the replay", mg3Var);
                    mw0.a(fileD);
                    return null;
                }
                List<g63> listE = replayCache.E();
                if (listE.size() > 1) {
                    s.v(listE, new C0690a());
                }
                SentryReplayEvent.ReplayType replayType = SentryReplayEvent.ReplayType.SESSION;
                int iIntValue = replayTypeValueOf == replayType ? numI5.intValue() : 0;
                if (replayTypeValueOf != replayType) {
                    dateD = b90.d(((g63) CollectionsKt___CollectionsKt.M(replayCache.E())).c());
                    pn1.e(dateD, "{\n                // in ….timestamp)\n            }");
                }
                Date date = dateD;
                long jC = (((g63) CollectionsKt___CollectionsKt.W(replayCache.E())).c() - date.getTime()) + ((long) (1000 / numI3.intValue()));
                String str9 = (String) linkedHashMap.get("replay.recording");
                if (str9 == null) {
                    listJ = kotlin.collections.o.j();
                } else {
                    c0 c0Var = (c0) sentryOptions.getSerializer().c(new StringReader(str9), c0.class);
                    if ((c0Var != null ? c0Var.a() : null) != null) {
                        List<? extends io.sentry.rrweb.b> listA = c0Var.a();
                        pn1.c(listA);
                        listJ = new LinkedList(listA);
                    } else {
                        listJ = null;
                    }
                    if (listJ == null) {
                    }
                }
                return new pt1(aVar, replayCache, date, iIntValue, jC, replayTypeValueOf, (String) linkedHashMap.get("replay.screen-at-start"), CollectionsKt___CollectionsKt.f0(listJ, new b()));
            } finally {
            }
        }

        public final File d(SentryOptions sentryOptions, mg3 mg3Var) {
            pn1.f(sentryOptions, "options");
            pn1.f(mg3Var, "replayId");
            String cacheDirPath = sentryOptions.getCacheDirPath();
            if (cacheDirPath == null || cacheDirPath.length() == 0) {
                sentryOptions.getLogger().c(SentryLevel.WARNING, "SentryOptions.cacheDirPath is not set, session replay is no-op", new Object[0]);
                return null;
            }
            String cacheDirPath2 = sentryOptions.getCacheDirPath();
            pn1.c(cacheDirPath2);
            File file = new File(cacheDirPath2, "replay_" + mg3Var);
            file.mkdirs();
            return file;
        }
    }

    public ReplayCache(SentryOptions sentryOptions, mg3 mg3Var) {
        pn1.f(sentryOptions, "options");
        pn1.f(mg3Var, "replayId");
        this.f22533a = sentryOptions;
        this.f22534b = mg3Var;
        this.f22535c = new AtomicBoolean(false);
        this.d = new Object();
        this.f = b.a(new c31<File>() { // from class: io.sentry.android.replay.ReplayCache$replayCacheDir$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.c31
            public final File invoke() {
                return ReplayCache.j.d(this.this$0.f22533a, this.this$0.f22534b);
            }
        });
        this.g = new ArrayList();
        this.h = new LinkedHashMap<>();
        this.i = b.a(new c31<File>() { // from class: io.sentry.android.replay.ReplayCache$ongoingSegmentFile$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // defpackage.c31
            public final File invoke() throws IOException {
                if (this.this$0.H() == null) {
                    return null;
                }
                File file = new File(this.this$0.H(), ".ongoing_segment");
                if (!file.exists()) {
                    file.createNewFile();
                }
                return file;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void A(File file) {
        try {
            if (file.delete()) {
                return;
            }
            this.f22533a.getLogger().c(SentryLevel.ERROR, "Failed to delete replay frame: %s", file.getAbsolutePath());
        } catch (Throwable th) {
            this.f22533a.getLogger().a(SentryLevel.ERROR, th, "Failed to delete replay frame: %s", file.getAbsolutePath());
        }
    }

    private final boolean D(g63 g63Var) {
        if (g63Var == null) {
            return false;
        }
        try {
            Bitmap bitmapDecodeFile = BitmapFactory.decodeFile(g63Var.b().getAbsolutePath());
            synchronized (this.d) {
                SimpleVideoEncoder simpleVideoEncoder = this.e;
                if (simpleVideoEncoder != null) {
                    pn1.e(bitmapDecodeFile, "bitmap");
                    simpleVideoEncoder.b(bitmapDecodeFile);
                    k34 k34Var = k34.f23233a;
                }
            }
            bitmapDecodeFile.recycle();
            return true;
        } catch (Throwable th) {
            this.f22533a.getLogger().b(SentryLevel.WARNING, "Unable to decode bitmap and encode it into a video, skipping frame", th);
            return false;
        }
    }

    public static /* synthetic */ void m(ReplayCache replayCache, File file, long j2, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            str = null;
        }
        replayCache.h(file, j2, str);
    }

    public static /* synthetic */ j91 w(ReplayCache replayCache, long j2, long j3, int i, int i2, int i3, int i4, int i5, File file, int i6, Object obj) {
        File file2;
        if ((i6 & 128) != 0) {
            file2 = new File(replayCache.H(), i + ".mp4");
        } else {
            file2 = file;
        }
        return replayCache.r(j2, j3, i, i2, i3, i4, i5, file2);
    }

    public final List<g63> E() {
        return this.g;
    }

    public final File F() {
        return (File) this.i.getValue();
    }

    public final File H() {
        return (File) this.f.getValue();
    }

    public final synchronized void I(String str, String str2) {
        File fileF;
        File fileF2;
        pn1.f(str, "key");
        if (this.f22535c.get()) {
            return;
        }
        File fileF3 = F();
        if (!(fileF3 != null && fileF3.exists()) && (fileF2 = F()) != null) {
            fileF2.createNewFile();
        }
        if (this.h.isEmpty() && (fileF = F()) != null) {
            Reader inputStreamReader = new InputStreamReader(new FileInputStream(fileF), hw.f22010b);
            BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
            try {
                nh3<String> nh3VarC = rv3.c(bufferedReader);
                LinkedHashMap<String, String> linkedHashMap = this.h;
                Iterator<String> it = nh3VarC.iterator();
                while (it.hasNext()) {
                    List listI0 = StringsKt__StringsKt.i0(it.next(), new String[]{ContainerUtils.KEY_VALUE_DELIMITER}, false, 2, 2, null);
                    Pair pairA = k14.a((String) listI0.get(0), (String) listI0.get(1));
                    linkedHashMap.put((String) pairA.getFirst(), (String) pairA.getSecond());
                }
                wx.a(bufferedReader, null);
            } finally {
            }
        }
        if (str2 == null) {
            this.h.remove(str);
        } else {
            this.h.put(str, str2);
        }
        File fileF4 = F();
        if (fileF4 != null) {
            Set<Map.Entry<String, String>> setEntrySet = this.h.entrySet();
            pn1.e(setEntrySet, "ongoingSegment.entries");
            sw0.d(fileF4, CollectionsKt___CollectionsKt.U(setEntrySet, "\n", null, null, 0, null, new e31<Map.Entry<String, String>, CharSequence>() { // from class: io.sentry.android.replay.ReplayCache$persistSegmentValues$2
                @Override // defpackage.e31
                public final CharSequence invoke(Map.Entry<String, String> entry) {
                    pn1.f(entry, "<name for destructuring parameter 0>");
                    return entry.getKey() + '=' + entry.getValue();
                }
            }, 30, null), null, 2, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String J(final long j2) {
        final Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        t.B(this.g, new e31<g63, Boolean>() { // from class: io.sentry.android.replay.ReplayCache$rotate$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Type inference failed for: r6v2, types: [T, java.lang.String] */
            @Override // defpackage.e31
            public final Boolean invoke(g63 g63Var) {
                pn1.f(g63Var, "it");
                if (g63Var.c() < j2) {
                    this.A(g63Var.b());
                    return Boolean.TRUE;
                }
                Ref$ObjectRef<String> ref$ObjectRef2 = ref$ObjectRef;
                if (ref$ObjectRef2.element == null) {
                    ref$ObjectRef2.element = g63Var.a();
                }
                return Boolean.FALSE;
            }
        });
        return (String) ref$ObjectRef.element;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        synchronized (this.d) {
            SimpleVideoEncoder simpleVideoEncoder = this.e;
            if (simpleVideoEncoder != null) {
                simpleVideoEncoder.i();
            }
            this.e = null;
            k34 k34Var = k34.f23233a;
        }
        this.f22535c.set(true);
    }

    public final void h(File file, long j2, String str) {
        pn1.f(file, "screenshot");
        this.g.add(new g63(file, j2, str));
    }

    public final void q(Bitmap bitmap, long j2, String str) throws IOException {
        pn1.f(bitmap, "bitmap");
        if (H() == null || bitmap.isRecycled()) {
            return;
        }
        File fileH = H();
        if (fileH != null) {
            fileH.mkdirs();
        }
        File file = new File(H(), j2 + ".jpg");
        file.createNewFile();
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            bitmap.compress(Bitmap.CompressFormat.JPEG, this.f22533a.getSessionReplay().h().screenshotQuality, fileOutputStream);
            fileOutputStream.flush();
            k34 k34Var = k34.f23233a;
            wx.a(fileOutputStream, null);
            h(file, j2, str);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                wx.a(fileOutputStream, th);
                throw th2;
            }
        }
    }

    public final j91 r(long j2, long j3, int i, int i2, int i3, int i4, int i5, File file) throws Throwable {
        Object obj;
        int i6;
        SimpleVideoEncoder simpleVideoEncoder;
        long jC;
        pn1.f(file, "videoFile");
        if (file.exists() && file.length() > 0) {
            file.delete();
        }
        if (this.g.isEmpty()) {
            this.f22533a.getLogger().c(SentryLevel.DEBUG, "No captured frames, skipping generating a video segment", new Object[0]);
            return null;
        }
        Object obj2 = this.d;
        synchronized (obj2) {
            try {
                obj = obj2;
                try {
                    SimpleVideoEncoder simpleVideoEncoder2 = new SimpleVideoEncoder(this.f22533a, new ed2(file, i3, i2, i4, i5, null, 32, null), null, 4, null);
                    simpleVideoEncoder2.j();
                    this.e = simpleVideoEncoder2;
                    long j4 = ((long) 1000) / ((long) i4);
                    g63 g63Var = (g63) CollectionsKt___CollectionsKt.M(this.g);
                    long j5 = j3 + j2;
                    a02 a02VarH = z33.h(z33.j(j3, j5), j4);
                    long jA = a02VarH.a();
                    long jC2 = a02VarH.c();
                    long jE = a02VarH.e();
                    if ((jE <= 0 || jA > jC2) && (jE >= 0 || jC2 > jA)) {
                        i6 = 0;
                    } else {
                        int i7 = 0;
                        while (true) {
                            Iterator<g63> it = this.g.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                g63 next = it.next();
                                long j6 = jA + j4;
                                long jC3 = next.c();
                                if (jA <= jC3 && jC3 <= j6) {
                                    g63Var = next;
                                    break;
                                }
                                if (next.c() > j6) {
                                    break;
                                }
                            }
                            if (D(g63Var)) {
                                i7++;
                            } else if (g63Var != null) {
                                A(g63Var.b());
                                this.g.remove(g63Var);
                                g63Var = null;
                            }
                            if (jA == jC2) {
                                break;
                            }
                            jA += jE;
                        }
                        i6 = i7;
                    }
                    if (i6 == 0) {
                        this.f22533a.getLogger().c(SentryLevel.DEBUG, "Generated a video with no frames, not capturing a replay segment", new Object[0]);
                        A(file);
                        return null;
                    }
                    synchronized (this.d) {
                        SimpleVideoEncoder simpleVideoEncoder3 = this.e;
                        if (simpleVideoEncoder3 != null) {
                            simpleVideoEncoder3.i();
                        }
                        SimpleVideoEncoder simpleVideoEncoder4 = this.e;
                        if (simpleVideoEncoder4 != null) {
                            jC = simpleVideoEncoder4.c();
                            simpleVideoEncoder = null;
                        } else {
                            simpleVideoEncoder = null;
                            jC = 0;
                        }
                        this.e = simpleVideoEncoder;
                        k34 k34Var = k34.f23233a;
                    }
                    J(j5);
                    return new j91(file, i6, jC);
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                obj = obj2;
            }
        }
    }
}
