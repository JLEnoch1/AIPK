package com.facebook.cache.disk;

import android.os.Environment;
import com.facebook.cache.common.CacheErrorLogger;
import com.facebook.cache.disk.b;
import com.facebook.common.file.FileUtils;
import defpackage.aw0;
import defpackage.hv0;
import defpackage.k50;
import defpackage.kz2;
import defpackage.rx;
import defpackage.ug4;
import defpackage.wr3;
import defpackage.xl;
import defpackage.zv0;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;
import xyz.adscope.common.v2.CommonConstants;

/* JADX INFO: loaded from: classes3.dex */
public class DefaultDiskStorage implements com.facebook.cache.disk.b {
    private static final Class<?> f = DefaultDiskStorage.class;
    static final long g = TimeUnit.MINUTES.toMillis(30);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final File f8986a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f8987b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final File f8988c;
    private final CacheErrorLogger d;
    private final rx e;

    private static class IncompleteFileException extends IOException {
        public final long actual;
        public final long expected;

        public IncompleteFileException(long j, long j2) {
            super("File was not written completely. Expected: " + j + ", found: " + j2);
            this.expected = j;
            this.actual = j2;
        }
    }

    private class b implements aw0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<b.a> f8989a;

        private b() {
            this.f8989a = new ArrayList();
        }

        @Override // defpackage.aw0
        public void a(File file) {
        }

        @Override // defpackage.aw0
        public void b(File file) {
            d dVarQ = DefaultDiskStorage.this.q(file);
            if (dVarQ == null || dVarQ.f8994a != ".cnt") {
                return;
            }
            this.f8989a.add(new c(dVarQ.f8995b, file));
        }

        @Override // defpackage.aw0
        public void c(File file) {
        }

        public List<b.a> d() {
            return Collections.unmodifiableList(this.f8989a);
        }
    }

    static class c implements b.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f8991a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final hv0 f8992b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private long f8993c;
        private long d;

        public hv0 a() {
            return this.f8992b;
        }

        @Override // com.facebook.cache.disk.b.a
        public String getId() {
            return this.f8991a;
        }

        @Override // com.facebook.cache.disk.b.a
        public long getSize() {
            if (this.f8993c < 0) {
                this.f8993c = this.f8992b.size();
            }
            return this.f8993c;
        }

        @Override // com.facebook.cache.disk.b.a
        public long getTimestamp() {
            if (this.d < 0) {
                this.d = this.f8992b.c().lastModified();
            }
            return this.d;
        }

        private c(String str, File file) {
            kz2.g(file);
            this.f8991a = (String) kz2.g(str);
            this.f8992b = hv0.b(file);
            this.f8993c = -1L;
            this.d = -1L;
        }
    }

    private static class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f8994a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String f8995b;

        @Nullable
        public static d b(File file) {
            String strO;
            String name = file.getName();
            int iLastIndexOf = name.lastIndexOf(46);
            if (iLastIndexOf <= 0 || (strO = DefaultDiskStorage.o(name.substring(iLastIndexOf))) == null) {
                return null;
            }
            String strSubstring = name.substring(0, iLastIndexOf);
            if (strO.equals(".tmp")) {
                int iLastIndexOf2 = strSubstring.lastIndexOf(46);
                if (iLastIndexOf2 <= 0) {
                    return null;
                }
                strSubstring = strSubstring.substring(0, iLastIndexOf2);
            }
            return new d(strO, strSubstring);
        }

        public File a(File file) throws IOException {
            return File.createTempFile(this.f8995b + ".", ".tmp", file);
        }

        public String c(String str) {
            return str + File.separator + this.f8995b + this.f8994a;
        }

        public String toString() {
            return this.f8994a + "(" + this.f8995b + ")";
        }

        private d(String str, String str2) {
            this.f8994a = str;
            this.f8995b = str2;
        }
    }

    class e implements b.InterfaceC0406b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f8996a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final File f8997b;

        public e(String str, File file) {
            this.f8996a = str;
            this.f8997b = file;
        }

        @Override // com.facebook.cache.disk.b.InterfaceC0406b
        public xl a(Object obj) throws IOException {
            File fileM = DefaultDiskStorage.this.m(this.f8996a);
            try {
                FileUtils.b(this.f8997b, fileM);
                if (fileM.exists()) {
                    fileM.setLastModified(DefaultDiskStorage.this.e.now());
                }
                return hv0.b(fileM);
            } catch (FileUtils.RenameException e) {
                Throwable cause = e.getCause();
                DefaultDiskStorage.this.d.a(cause != null ? !(cause instanceof FileUtils.ParentDirNotFoundException) ? cause instanceof FileNotFoundException ? CacheErrorLogger.CacheErrorCategory.WRITE_RENAME_FILE_TEMPFILE_NOT_FOUND : CacheErrorLogger.CacheErrorCategory.WRITE_RENAME_FILE_OTHER : CacheErrorLogger.CacheErrorCategory.WRITE_RENAME_FILE_TEMPFILE_PARENT_NOT_FOUND : CacheErrorLogger.CacheErrorCategory.WRITE_RENAME_FILE_OTHER, DefaultDiskStorage.f, "commit", e);
                throw e;
            }
        }

        @Override // com.facebook.cache.disk.b.InterfaceC0406b
        public void b(ug4 ug4Var, Object obj) throws IOException {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(this.f8997b);
                try {
                    k50 k50Var = new k50(fileOutputStream);
                    ug4Var.a(k50Var);
                    k50Var.flush();
                    long jH = k50Var.h();
                    fileOutputStream.close();
                    if (this.f8997b.length() != jH) {
                        throw new IncompleteFileException(jH, this.f8997b.length());
                    }
                } catch (Throwable th) {
                    fileOutputStream.close();
                    throw th;
                }
            } catch (FileNotFoundException e) {
                DefaultDiskStorage.this.d.a(CacheErrorLogger.CacheErrorCategory.WRITE_UPDATE_FILE_NOT_FOUND, DefaultDiskStorage.f, "updateResource", e);
                throw e;
            }
        }

        @Override // com.facebook.cache.disk.b.InterfaceC0406b
        public boolean cleanUp() {
            return !this.f8997b.exists() || this.f8997b.delete();
        }
    }

    private class f implements aw0 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private boolean f8999a;

        private f() {
        }

        private boolean d(File file) {
            d dVarQ = DefaultDiskStorage.this.q(file);
            if (dVarQ == null) {
                return false;
            }
            String str = dVarQ.f8994a;
            if (str == ".tmp") {
                return e(file);
            }
            kz2.i(str == ".cnt");
            return true;
        }

        private boolean e(File file) {
            return file.lastModified() > DefaultDiskStorage.this.e.now() - DefaultDiskStorage.g;
        }

        @Override // defpackage.aw0
        public void a(File file) {
            if (!DefaultDiskStorage.this.f8986a.equals(file) && !this.f8999a) {
                file.delete();
            }
            if (this.f8999a && file.equals(DefaultDiskStorage.this.f8988c)) {
                this.f8999a = false;
            }
        }

        @Override // defpackage.aw0
        public void b(File file) {
            if (this.f8999a && d(file)) {
                return;
            }
            file.delete();
        }

        @Override // defpackage.aw0
        public void c(File file) {
            if (this.f8999a || !file.equals(DefaultDiskStorage.this.f8988c)) {
                return;
            }
            this.f8999a = true;
        }
    }

    public DefaultDiskStorage(File file, int i, CacheErrorLogger cacheErrorLogger) {
        kz2.g(file);
        this.f8986a = file;
        this.f8987b = u(file, cacheErrorLogger);
        this.f8988c = new File(file, t(i));
        this.d = cacheErrorLogger;
        w();
        this.e = wr3.a();
    }

    private long l(File file) {
        if (!file.exists()) {
            return 0L;
        }
        long length = file.length();
        if (file.delete()) {
            return length;
        }
        return -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public static String o(String str) {
        if (".cnt".equals(str)) {
            return ".cnt";
        }
        if (".tmp".equals(str)) {
            return ".tmp";
        }
        return null;
    }

    private String p(String str) {
        d dVar = new d(".cnt", str);
        return dVar.c(s(dVar.f8995b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public d q(File file) {
        d dVarB = d.b(file);
        if (dVarB != null && r(dVarB.f8995b).equals(file.getParentFile())) {
            return dVarB;
        }
        return null;
    }

    private boolean query(String str, boolean z) {
        File fileM = m(str);
        boolean zExists = fileM.exists();
        if (z && zExists) {
            fileM.setLastModified(this.e.now());
        }
        return zExists;
    }

    private File r(String str) {
        return new File(s(str));
    }

    private String s(String str) {
        return this.f8988c + File.separator + String.valueOf(Math.abs(str.hashCode() % 100));
    }

    static String t(int i) {
        return String.format(null, "%s.ols%d.%d", CommonConstants.COMMON_PACKAGE_VERSION, 100, Integer.valueOf(i));
    }

    private static boolean u(File file, CacheErrorLogger cacheErrorLogger) {
        String canonicalPath;
        try {
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            if (externalStorageDirectory == null) {
                return false;
            }
            String string = externalStorageDirectory.toString();
            try {
                canonicalPath = file.getCanonicalPath();
            } catch (IOException e2) {
                e = e2;
                canonicalPath = null;
            }
            try {
                return canonicalPath.contains(string);
            } catch (IOException e3) {
                e = e3;
                cacheErrorLogger.a(CacheErrorLogger.CacheErrorCategory.OTHER, f, "failed to read folder to check if external: " + canonicalPath, e);
                return false;
            }
        } catch (Exception e4) {
            cacheErrorLogger.a(CacheErrorLogger.CacheErrorCategory.OTHER, f, "failed to get the external storage directory!", e4);
            return false;
        }
    }

    private void v(File file, String str) throws IOException {
        try {
            FileUtils.a(file);
        } catch (FileUtils.CreateDirectoryException e2) {
            this.d.a(CacheErrorLogger.CacheErrorCategory.WRITE_CREATE_DIR, f, str, e2);
            throw e2;
        }
    }

    private void w() {
        boolean z = true;
        if (this.f8986a.exists()) {
            if (this.f8988c.exists()) {
                z = false;
            } else {
                zv0.b(this.f8986a);
            }
        }
        if (z) {
            try {
                FileUtils.a(this.f8988c);
            } catch (FileUtils.CreateDirectoryException unused) {
                this.d.a(CacheErrorLogger.CacheErrorCategory.WRITE_CREATE_DIR, f, "version directory could not be created: " + this.f8988c, null);
            }
        }
    }

    @Override // com.facebook.cache.disk.b
    public void a() {
        zv0.c(this.f8986a, new f());
    }

    @Override // com.facebook.cache.disk.b
    public long b(b.a aVar) {
        return l(((c) aVar).a().c());
    }

    @Override // com.facebook.cache.disk.b
    public xl c(String str, Object obj) {
        File fileM = m(str);
        if (!fileM.exists()) {
            return null;
        }
        fileM.setLastModified(this.e.now());
        return hv0.b(fileM);
    }

    @Override // com.facebook.cache.disk.b
    public b.InterfaceC0406b insert(String str, Object obj) throws IOException {
        d dVar = new d(".tmp", str);
        File fileR = r(dVar.f8995b);
        if (!fileR.exists()) {
            v(fileR, "insert");
        }
        try {
            return new e(str, dVar.a(fileR));
        } catch (IOException e2) {
            this.d.a(CacheErrorLogger.CacheErrorCategory.WRITE_CREATE_TEMPFILE, f, "insert", e2);
            throw e2;
        }
    }

    @Override // com.facebook.cache.disk.b
    public boolean isExternal() {
        return this.f8987b;
    }

    File m(String str) {
        return new File(p(str));
    }

    @Override // com.facebook.cache.disk.b
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public List<b.a> d() throws IOException {
        b bVar = new b();
        zv0.c(this.f8988c, bVar);
        return bVar.d();
    }

    @Override // com.facebook.cache.disk.b
    public long remove(String str) {
        return l(m(str));
    }
}
