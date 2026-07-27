package defpackage;

import anetwork.channel.util.RequestConstant;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;

/* JADX INFO: loaded from: classes5.dex */
public class yv0 implements wt3 {
    private static final boolean e;
    private static final boolean f;
    private static final rz1 g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final File f28515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f28516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f28517c;
    private oc2 d;

    class a implements PrivilegedExceptionAction<Object[]> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ File f28518a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f28519b;

        a(File file, boolean z) {
            this.f28518a = file;
            this.f28519b = z;
        }

        @Override // java.security.PrivilegedExceptionAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Object[] run() throws IOException {
            if (!this.f28518a.exists()) {
                throw new FileNotFoundException(this.f28518a + " does not exist.");
            }
            if (!this.f28518a.isDirectory()) {
                throw new IOException(this.f28518a + " is not a directory.");
            }
            Object[] objArr = new Object[2];
            if (this.f28519b) {
                objArr[0] = this.f28518a;
                objArr[1] = null;
            } else {
                File canonicalFile = this.f28518a.getCanonicalFile();
                objArr[0] = canonicalFile;
                String path = canonicalFile.getPath();
                if (!path.endsWith(File.separator)) {
                    path = path + File.separatorChar;
                }
                objArr[1] = path;
            }
            return objArr;
        }
    }

    class b implements PrivilegedExceptionAction<File> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f28521a;

        b(String str) {
            this.f28521a = str;
        }

        @Override // java.security.PrivilegedExceptionAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public File run() throws IOException {
            File file = new File(yv0.this.f28515a, yv0.f ? this.f28521a : this.f28521a.replace('/', File.separatorChar));
            if (!file.isFile()) {
                return null;
            }
            if (yv0.this.f28516b != null) {
                String canonicalPath = file.getCanonicalPath();
                if (!canonicalPath.startsWith(yv0.this.f28516b)) {
                    throw new SecurityException(file.getAbsolutePath() + " resolves to " + canonicalPath + " which  doesn't start with " + yv0.this.f28516b);
                }
            }
            if (!yv0.this.f28517c || yv0.this.k(file)) {
                return file;
            }
            return null;
        }
    }

    class c implements PrivilegedAction<Long> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f28523a;

        c(Object obj) {
            this.f28523a = obj;
        }

        @Override // java.security.PrivilegedAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Long run() {
            return Long.valueOf(((File) this.f28523a).lastModified());
        }
    }

    class d implements PrivilegedExceptionAction<Reader> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Object f28525a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f28526b;

        d(Object obj, String str) {
            this.f28525a = obj;
            this.f28526b = str;
        }

        @Override // java.security.PrivilegedExceptionAction
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Reader run() throws IOException {
            if (this.f28525a instanceof File) {
                return new InputStreamReader(new FileInputStream((File) this.f28525a), this.f28526b);
            }
            throw new IllegalArgumentException("templateSource wasn't a File, but a: " + this.f28525a.getClass().getName());
        }
    }

    static {
        boolean zY;
        try {
            zY = iq3.y(rd3.c("org.freemarker.emulateCaseSensitiveFileSystem", RequestConstant.FALSE));
        } catch (Exception unused) {
            zY = false;
        }
        e = zY;
        f = File.separatorChar == '/';
        g = rz1.j("freemarker.cache");
    }

    @Deprecated
    public yv0() throws IOException {
        this(new File(rd3.b("user.dir")));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean k(File file) throws IOException {
        String path = file.getPath();
        synchronized (this.d) {
            if (this.d.get(path) != null) {
                return true;
            }
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                if (!this.f28515a.equals(parentFile) && !k(parentFile)) {
                    return false;
                }
                String[] list = parentFile.list();
                if (list != null) {
                    String name = file.getName();
                    boolean z = false;
                    for (int i = 0; !z && i < list.length; i++) {
                        if (name.equals(list[i])) {
                            z = true;
                        }
                    }
                    if (!z) {
                        for (String str : list) {
                            if (name.equalsIgnoreCase(str)) {
                                rz1 rz1Var = g;
                                if (rz1Var.p()) {
                                    rz1Var.c("Emulating file-not-found because of letter case differences to the real file, for: " + path);
                                }
                                return false;
                            }
                        }
                    }
                }
            }
            synchronized (this.d) {
                this.d.put(path, Boolean.TRUE);
            }
            return true;
        }
    }

    @Override // defpackage.wt3
    public Object a(String str) throws IOException {
        try {
            return AccessController.doPrivileged(new b(str));
        } catch (PrivilegedActionException e2) {
            throw ((IOException) e2.getException());
        }
    }

    @Override // defpackage.wt3
    public Reader b(Object obj, String str) throws IOException {
        try {
            return (Reader) AccessController.doPrivileged(new d(obj, str));
        } catch (PrivilegedActionException e2) {
            throw ((IOException) e2.getException());
        }
    }

    @Override // defpackage.wt3
    public long c(Object obj) {
        return ((Long) AccessController.doPrivileged(new c(obj))).longValue();
    }

    @Override // defpackage.wt3
    public void d(Object obj) {
    }

    protected boolean j() {
        return e;
    }

    public void l(boolean z) {
        if (!z) {
            this.d = null;
        } else if (this.d == null) {
            this.d = new oc2(50, 1000);
        }
        this.f28517c = z;
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(xt3.a(this));
        sb.append("(baseDir=\"");
        sb.append(this.f28515a);
        sb.append("\"");
        if (this.f28516b != null) {
            str = ", canonicalBasePath=\"" + this.f28516b + "\"";
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(this.f28517c ? ", emulateCaseSensitiveFileSystem=true" : "");
        sb.append(")");
        return sb.toString();
    }

    public yv0(File file) throws IOException {
        this(file, false);
    }

    public yv0(File file, boolean z) throws IOException {
        try {
            Object[] objArr = (Object[]) AccessController.doPrivileged(new a(file, z));
            this.f28515a = (File) objArr[0];
            this.f28516b = (String) objArr[1];
            l(j());
        } catch (PrivilegedActionException e2) {
            throw ((IOException) e2.getException());
        }
    }
}
