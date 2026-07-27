package defpackage;

import defpackage.xt1;
import io.sentry.SentryItemType;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.Session;
import io.sentry.clientreport.DiscardReason;
import io.sentry.e1;
import java.io.BufferedInputStream;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;

/* JADX INFO: loaded from: classes5.dex */
abstract class is {
    protected static final Charset e = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected SentryOptions f22843a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final xt1<hg1> f22844b = new xt1<>(new xt1.a() { // from class: gs
        @Override // xt1.a
        public final Object a() {
            return this.f21636a.m();
        }
    });

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final File f22845c;
    private final int d;

    is(SentryOptions sentryOptions, String str, int i) {
        tl2.c(str, "Directory is required.");
        this.f22843a = (SentryOptions) tl2.c(sentryOptions, "SentryOptions is required.");
        this.f22845c = new File(str);
        this.d = i;
    }

    private if3 e(if3 if3Var, e1 e1Var) {
        ArrayList arrayList = new ArrayList();
        Iterator<e1> it = if3Var.c().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        arrayList.add(e1Var);
        return new if3(if3Var.b(), arrayList);
    }

    private Session f(if3 if3Var) {
        for (e1 e1Var : if3Var.c()) {
            if (j(e1Var)) {
                return s(e1Var);
            }
        }
        return null;
    }

    private boolean j(e1 e1Var) {
        if (e1Var == null) {
            return false;
        }
        return e1Var.G().getType().equals(SentryItemType.Session);
    }

    private boolean k(if3 if3Var) {
        return if3Var.c().iterator().hasNext();
    }

    private boolean l(Session session) {
        return session.l().equals(Session.State.Ok) && session.j() != null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ hg1 m() {
        return this.f22843a.getSerializer();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int n(File file, File file2) {
        return Long.compare(file.lastModified(), file2.lastModified());
    }

    private void o(File file, File[] fileArr) {
        Boolean boolG;
        e1 e1VarC;
        Session sessionS;
        if3 if3VarP = p(file);
        if (if3VarP == null || !k(if3VarP)) {
            return;
        }
        this.f22843a.getClientReportRecorder().e(DiscardReason.CACHE_OVERFLOW, if3VarP);
        Session sessionF = f(if3VarP);
        if (sessionF == null || !l(sessionF) || (boolG = sessionF.g()) == null || !boolG.booleanValue()) {
            return;
        }
        for (File file2 : fileArr) {
            if3 if3VarP2 = p(file2);
            if (if3VarP2 != null && k(if3VarP2)) {
                Iterator<e1> it = if3VarP2.c().iterator();
                while (true) {
                    e1VarC = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    e1 next = it.next();
                    if (j(next) && (sessionS = s(next)) != null && l(sessionS)) {
                        Boolean boolG2 = sessionS.g();
                        if (boolG2 != null && boolG2.booleanValue()) {
                            this.f22843a.getLogger().c(SentryLevel.ERROR, "Session %s has 2 times the init flag.", sessionF.j());
                            return;
                        }
                        if (sessionF.j() != null && sessionF.j().equals(sessionS.j())) {
                            sessionS.n();
                            try {
                                e1VarC = e1.C(this.f22844b.a(), sessionS);
                                it.remove();
                                break;
                            } catch (IOException e2) {
                                this.f22843a.getLogger().a(SentryLevel.ERROR, e2, "Failed to create new envelope item for the session %s", sessionF.j());
                            }
                        }
                    }
                }
                if (e1VarC != null) {
                    if3 if3VarE = e(if3VarP2, e1VarC);
                    long jLastModified = file2.lastModified();
                    if (!file2.delete()) {
                        this.f22843a.getLogger().c(SentryLevel.WARNING, "File can't be deleted: %s", file2.getAbsolutePath());
                    }
                    u(if3VarE, file2, jLastModified);
                    return;
                }
            }
        }
    }

    private if3 p(File file) {
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new FileInputStream(file));
            try {
                if3 if3VarD = this.f22844b.a().d(bufferedInputStream);
                bufferedInputStream.close();
                return if3VarD;
            } finally {
            }
        } catch (IOException e2) {
            this.f22843a.getLogger().b(SentryLevel.ERROR, "Failed to deserialize the envelope.", e2);
            return null;
        }
    }

    private Session s(e1 e1Var) {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new ByteArrayInputStream(e1Var.E()), e));
            try {
                Session session = (Session) this.f22844b.a().c(bufferedReader, Session.class);
                bufferedReader.close();
                return session;
            } finally {
            }
        } catch (Throwable th) {
            this.f22843a.getLogger().b(SentryLevel.ERROR, "Failed to deserialize the session.", th);
            return null;
        }
    }

    private void u(if3 if3Var, File file, long j) {
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                this.f22844b.a().a(if3Var, fileOutputStream);
                file.setLastModified(j);
                fileOutputStream.close();
            } finally {
            }
        } catch (Throwable th) {
            this.f22843a.getLogger().b(SentryLevel.ERROR, "Failed to serialize the new envelope to the disk.", th);
        }
    }

    private void v(File[] fileArr) {
        if (fileArr.length > 1) {
            Arrays.sort(fileArr, new Comparator() { // from class: hs
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    return is.n((File) obj, (File) obj2);
                }
            });
        }
    }

    protected boolean i() {
        if (this.f22845c.isDirectory() && this.f22845c.canWrite() && this.f22845c.canRead()) {
            return true;
        }
        this.f22843a.getLogger().c(SentryLevel.ERROR, "The directory for caching files is inaccessible.: %s", this.f22845c.getAbsolutePath());
        return false;
    }

    protected void t(File[] fileArr) {
        int length = fileArr.length;
        if (length >= this.d) {
            this.f22843a.getLogger().c(SentryLevel.WARNING, "Cache folder if full (respecting maxSize). Rotating files", new Object[0]);
            int i = (length - this.d) + 1;
            v(fileArr);
            File[] fileArr2 = (File[]) Arrays.copyOfRange(fileArr, i, length);
            for (int i2 = 0; i2 < i; i2++) {
                File file = fileArr[i2];
                o(file, fileArr2);
                if (!file.delete()) {
                    this.f22843a.getLogger().c(SentryLevel.WARNING, "File can't be deleted: %s", file.getAbsolutePath());
                }
            }
        }
    }
}
