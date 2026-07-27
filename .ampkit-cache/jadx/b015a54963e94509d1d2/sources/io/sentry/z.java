package io.sentry;

import defpackage.ap0;
import defpackage.b90;
import defpackage.ef1;
import defpackage.hg1;
import defpackage.if3;
import defpackage.lf1;
import io.sentry.Session;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.Date;

/* JADX INFO: loaded from: classes5.dex */
final class z implements Runnable {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final Charset f22808c = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SentryOptions f22809a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final lf1 f22810b;

    z(SentryOptions sentryOptions, lf1 lf1Var) {
        this.f22809a = sentryOptions;
        this.f22810b = lf1Var;
    }

    private Date a(File file) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file), f22808c));
            try {
                String line = bufferedReader.readLine();
                this.f22809a.getLogger().c(SentryLevel.DEBUG, "Crash marker file has %s timestamp.", line);
                Date dateE = b90.e(line);
                bufferedReader.close();
                return dateE;
            } finally {
            }
        } catch (IOException e) {
            this.f22809a.getLogger().b(SentryLevel.ERROR, "Error reading the crash marker file.", e);
            return null;
        } catch (IllegalArgumentException e2) {
            this.f22809a.getLogger().a(SentryLevel.ERROR, e2, "Error converting the crash timestamp.", new Object[0]);
            return null;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        String cacheDirPath = this.f22809a.getCacheDirPath();
        if (cacheDirPath == null) {
            this.f22809a.getLogger().c(SentryLevel.INFO, "Cache dir is not set, not finalizing the previous session.", new Object[0]);
            return;
        }
        if (!this.f22809a.isEnableAutoSessionTracking()) {
            this.f22809a.getLogger().c(SentryLevel.DEBUG, "Session tracking is disabled, bailing from previous session finalizer.", new Object[0]);
            return;
        }
        ef1 envelopeDiskCache = this.f22809a.getEnvelopeDiskCache();
        if ((envelopeDiskCache instanceof ap0) && !((ap0) envelopeDiskCache).M()) {
            this.f22809a.getLogger().c(SentryLevel.WARNING, "Timed out waiting to flush previous session to its own file in session finalizer.", new Object[0]);
            return;
        }
        File fileG = ap0.G(cacheDirPath);
        hg1 serializer = this.f22809a.getSerializer();
        if (fileG.exists()) {
            this.f22809a.getLogger().c(SentryLevel.WARNING, "Current session is not ended, we'd need to end it.", new Object[0]);
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(fileG), f22808c));
                try {
                    Session session = (Session) serializer.c(bufferedReader, Session.class);
                    if (session == null) {
                        this.f22809a.getLogger().c(SentryLevel.ERROR, "Stream from path %s resulted in a null envelope.", fileG.getAbsolutePath());
                    } else {
                        File file = new File(this.f22809a.getCacheDirPath(), ".sentry-native/last_crash");
                        Date date = null;
                        if (file.exists()) {
                            this.f22809a.getLogger().c(SentryLevel.INFO, "Crash marker file exists, last Session is gonna be Crashed.", new Object[0]);
                            Date dateA = a(file);
                            if (!file.delete()) {
                                this.f22809a.getLogger().c(SentryLevel.ERROR, "Failed to delete the crash marker file. %s.", file.getAbsolutePath());
                            }
                            session.update(Session.State.Crashed, null, true);
                            date = dateA;
                        }
                        if (session.f() == null) {
                            session.d(date);
                        }
                        this.f22810b.D(if3.a(serializer, session, this.f22809a.getSdkVersion()));
                    }
                    bufferedReader.close();
                } finally {
                }
            } catch (Throwable th) {
                this.f22809a.getLogger().b(SentryLevel.ERROR, "Error processing previous session.", th);
            }
            if (fileG.delete()) {
                return;
            }
            this.f22809a.getLogger().c(SentryLevel.WARNING, "Failed to delete the previous session file.", new Object[0]);
        }
    }
}
