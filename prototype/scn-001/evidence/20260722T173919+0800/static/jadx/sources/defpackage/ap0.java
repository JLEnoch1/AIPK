package defpackage;

import io.sentry.SentryItemType;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.Session;
import io.sentry.UncaughtExceptionHandlerIntegration;
import io.sentry.e1;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.jetbrains.annotations.ApiStatus;

/* JADX INFO: loaded from: classes5.dex */
@ApiStatus.Internal
public class ap0 extends is implements ef1 {
    private final CountDownLatch f;
    private final Map<if3, String> g;

    public ap0(SentryOptions sentryOptions, String str, int i) {
        super(sentryOptions, str, i);
        this.g = new WeakHashMap();
        this.f = new CountDownLatch(1);
    }

    public static File B(String str) {
        return new File(str, "session.json");
    }

    private synchronized File C(if3 if3Var) {
        String str;
        if (this.g.containsKey(if3Var)) {
            str = this.g.get(if3Var);
        } else {
            String str2 = UUID.randomUUID() + ".envelope";
            this.g.put(if3Var, str2);
            str = str2;
        }
        return new File(this.f22845c.getAbsolutePath(), str);
    }

    public static File G(String str) {
        return new File(str, "previous_session.json");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean I(File file, String str) {
        return str.endsWith(".envelope");
    }

    private void K(jd1 jd1Var) {
        Date dateD;
        Object objG = od1.g(jd1Var);
        if (objG instanceof o) {
            File fileG = G(this.f22845c.getAbsolutePath());
            if (!fileG.exists()) {
                this.f22843a.getLogger().c(SentryLevel.DEBUG, "No previous session file to end.", new Object[0]);
                return;
            }
            mf1 logger = this.f22843a.getLogger();
            SentryLevel sentryLevel = SentryLevel.WARNING;
            logger.c(sentryLevel, "Previous session is not ended, we'd need to end it.", new Object[0]);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(fileG), is.e));
                try {
                    Session session = (Session) this.f22844b.a().c(bufferedReader, Session.class);
                    if (session != null) {
                        o oVar = (o) objG;
                        Long lE = oVar.e();
                        if (lE != null) {
                            dateD = b90.d(lE.longValue());
                            Date dateK = session.k();
                            if (dateK == null || dateD.before(dateK)) {
                                this.f22843a.getLogger().c(sentryLevel, "Abnormal exit happened before previous session start, not ending the session.", new Object[0]);
                                bufferedReader.close();
                                return;
                            }
                        } else {
                            dateD = null;
                        }
                        session.update(Session.State.Abnormal, null, true, oVar.h());
                        session.d(dateD);
                        P(fileG, session);
                    }
                    bufferedReader.close();
                } finally {
                }
            } catch (Throwable th) {
                this.f22843a.getLogger().b(SentryLevel.ERROR, "Error processing previous session.", th);
            }
        }
    }

    private void L(File file, if3 if3Var) {
        Iterable<e1> iterableC = if3Var.c();
        if (!iterableC.iterator().hasNext()) {
            this.f22843a.getLogger().c(SentryLevel.INFO, "Current envelope %s is empty", file.getAbsolutePath());
            return;
        }
        e1 next = iterableC.iterator().next();
        if (!SentryItemType.Session.equals(next.G().getType())) {
            this.f22843a.getLogger().c(SentryLevel.INFO, "Current envelope has a different envelope type %s", next.G().getType());
            return;
        }
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(next.E()), is.e));
            try {
                Session session = (Session) this.f22844b.a().c(bufferedReader, Session.class);
                if (session == null) {
                    this.f22843a.getLogger().c(SentryLevel.ERROR, "Item of type %s returned null by the parser.", next.G().getType());
                } else {
                    P(file, session);
                }
                bufferedReader.close();
            } finally {
            }
        } catch (Throwable th) {
            this.f22843a.getLogger().b(SentryLevel.ERROR, "Item failed to process.", th);
        }
    }

    private void N() {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(this.f22843a.getCacheDirPath(), "last_crash"));
            try {
                fileOutputStream.write(b90.g(b90.c()).getBytes(is.e));
                fileOutputStream.flush();
                fileOutputStream.close();
            } finally {
            }
        } catch (Throwable th) {
            this.f22843a.getLogger().b(SentryLevel.ERROR, "Error writing the crash marker file to the disk", th);
        }
    }

    private void O(File file, if3 if3Var) {
        if (file.exists()) {
            this.f22843a.getLogger().c(SentryLevel.DEBUG, "Overwriting envelope to offline storage: %s", file.getAbsolutePath());
            if (!file.delete()) {
                this.f22843a.getLogger().c(SentryLevel.ERROR, "Failed to delete: %s", file.getAbsolutePath());
            }
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                this.f22844b.a().a(if3Var, fileOutputStream);
                fileOutputStream.close();
            } finally {
            }
        } catch (Throwable th) {
            this.f22843a.getLogger().a(SentryLevel.ERROR, th, "Error writing Envelope %s to offline storage", file.getAbsolutePath());
        }
    }

    private void P(File file, Session session) {
        if (file.exists()) {
            this.f22843a.getLogger().c(SentryLevel.DEBUG, "Overwriting session to offline storage: %s", session.j());
            if (!file.delete()) {
                this.f22843a.getLogger().c(SentryLevel.ERROR, "Failed to delete: %s", file.getAbsolutePath());
            }
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(fileOutputStream, is.e));
                try {
                    this.f22844b.a().b(session, bufferedWriter);
                    bufferedWriter.close();
                    fileOutputStream.close();
                } finally {
                }
            } finally {
            }
        } catch (Throwable th) {
            this.f22843a.getLogger().a(SentryLevel.ERROR, th, "Error writing Session to offline storage: %s", session.j());
        }
    }

    private File[] y() {
        File[] fileArrListFiles;
        return (!i() || (fileArrListFiles = this.f22845c.listFiles(new FilenameFilter() { // from class: zo0
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str) {
                return ap0.I(file, str);
            }
        })) == null) ? new File[0] : fileArrListFiles;
    }

    public static ef1 z(SentryOptions sentryOptions) {
        String cacheDirPath = sentryOptions.getCacheDirPath();
        int maxCacheItems = sentryOptions.getMaxCacheItems();
        if (cacheDirPath != null) {
            return new ap0(sentryOptions, cacheDirPath, maxCacheItems);
        }
        sentryOptions.getLogger().c(SentryLevel.WARNING, "cacheDirPath is null, returning NoOpEnvelopeCache", new Object[0]);
        return ve2.a();
    }

    public void A() {
        this.f.countDown();
    }

    public boolean M() {
        try {
            return this.f.await(this.f22843a.getSessionFlushTimeoutMillis(), TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            this.f22843a.getLogger().c(SentryLevel.DEBUG, "Timed out waiting for previous session to flush.", new Object[0]);
            return false;
        }
    }

    @Override // defpackage.ef1
    public void h(if3 if3Var) {
        tl2.c(if3Var, "Envelope is required.");
        File fileC = C(if3Var);
        if (!fileC.exists()) {
            this.f22843a.getLogger().c(SentryLevel.DEBUG, "Envelope was not cached: %s", fileC.getAbsolutePath());
            return;
        }
        this.f22843a.getLogger().c(SentryLevel.DEBUG, "Discarding envelope from cache: %s", fileC.getAbsolutePath());
        if (fileC.delete()) {
            return;
        }
        this.f22843a.getLogger().c(SentryLevel.ERROR, "Failed to delete envelope: %s", fileC.getAbsolutePath());
    }

    @Override // java.lang.Iterable
    public Iterator<if3> iterator() {
        File[] fileArrY = y();
        ArrayList arrayList = new ArrayList(fileArrY.length);
        for (File file : fileArrY) {
            try {
                BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
                try {
                    arrayList.add(this.f22844b.a().d(bufferedInputStream));
                    bufferedInputStream.close();
                } catch (Throwable th) {
                    try {
                        bufferedInputStream.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            } catch (FileNotFoundException unused) {
                this.f22843a.getLogger().c(SentryLevel.DEBUG, "Envelope file '%s' disappeared while converting all cached files to envelopes.", file.getAbsolutePath());
            } catch (IOException e) {
                this.f22843a.getLogger().b(SentryLevel.ERROR, String.format("Error while reading cached envelope from file %s", file.getAbsolutePath()), e);
            }
        }
        return arrayList.iterator();
    }

    @Override // defpackage.ef1
    public void r(if3 if3Var, jd1 jd1Var) {
        tl2.c(if3Var, "Envelope is required.");
        t(y());
        File fileB = B(this.f22845c.getAbsolutePath());
        File fileG = G(this.f22845c.getAbsolutePath());
        if (od1.h(jd1Var, yh3.class) && !fileB.delete()) {
            this.f22843a.getLogger().c(SentryLevel.WARNING, "Current envelope doesn't exist.", new Object[0]);
        }
        if (od1.h(jd1Var, o.class)) {
            K(jd1Var);
        }
        if (od1.h(jd1Var, ai3.class)) {
            if (fileB.exists()) {
                this.f22843a.getLogger().c(SentryLevel.WARNING, "Current session is not ended, we'd need to end it.", new Object[0]);
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(fileB), is.e));
                    try {
                        Session session = (Session) this.f22844b.a().c(bufferedReader, Session.class);
                        if (session != null) {
                            P(fileG, session);
                        }
                        bufferedReader.close();
                    } finally {
                    }
                } catch (Throwable th) {
                    this.f22843a.getLogger().b(SentryLevel.ERROR, "Error processing session.", th);
                }
            }
            L(fileB, if3Var);
            boolean zExists = new File(this.f22843a.getCacheDirPath(), ".sentry-native/last_crash").exists();
            if (!zExists) {
                File file = new File(this.f22843a.getCacheDirPath(), "last_crash");
                if (file.exists()) {
                    this.f22843a.getLogger().c(SentryLevel.INFO, "Crash marker file exists, crashedLastRun will return true.", new Object[0]);
                    if (!file.delete()) {
                        this.f22843a.getLogger().c(SentryLevel.ERROR, "Failed to delete the crash marker file. %s.", file.getAbsolutePath());
                    }
                    zExists = true;
                }
            }
            ff3.a().b(zExists);
            A();
        }
        File fileC = C(if3Var);
        if (fileC.exists()) {
            this.f22843a.getLogger().c(SentryLevel.WARNING, "Not adding Envelope to offline storage because it already exists: %s", fileC.getAbsolutePath());
            return;
        }
        this.f22843a.getLogger().c(SentryLevel.DEBUG, "Adding Envelope to offline storage: %s", fileC.getAbsolutePath());
        O(fileC, if3Var);
        if (od1.h(jd1Var, UncaughtExceptionHandlerIntegration.a.class)) {
            N();
        }
    }
}
