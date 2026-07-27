package com.facebook.cache.disk;

import com.facebook.cache.common.CacheErrorLogger;
import com.facebook.cache.disk.b;
import com.facebook.common.file.FileUtils;
import defpackage.er3;
import defpackage.kz2;
import defpackage.su0;
import defpackage.xl;
import defpackage.zv0;
import java.io.File;
import java.io.IOException;
import java.util.Collection;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public class d implements b {
    private static final Class<?> f = d.class;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f9012a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final er3<File> f9013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f9014c;
    private final CacheErrorLogger d;
    volatile a e = new a(null, null);

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public final b f9015a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public final File f9016b;

        a(@Nullable File file, @Nullable b bVar) {
            this.f9015a = bVar;
            this.f9016b = file;
        }
    }

    public d(int i, er3<File> er3Var, String str, CacheErrorLogger cacheErrorLogger) {
        this.f9012a = i;
        this.d = cacheErrorLogger;
        this.f9013b = er3Var;
        this.f9014c = str;
    }

    private void f() throws IOException {
        File file = new File(this.f9013b.get(), this.f9014c);
        e(file);
        this.e = new a(file, new DefaultDiskStorage(file, this.f9012a, this.d));
    }

    private boolean i() {
        File file;
        a aVar = this.e;
        return aVar.f9015a == null || (file = aVar.f9016b) == null || !file.exists();
    }

    @Override // com.facebook.cache.disk.b
    public void a() {
        try {
            h().a();
        } catch (IOException e) {
            su0.e(f, "purgeUnexpectedResources", e);
        }
    }

    @Override // com.facebook.cache.disk.b
    public long b(b.a aVar) throws IOException {
        return h().b(aVar);
    }

    @Override // com.facebook.cache.disk.b
    public xl c(String str, Object obj) throws IOException {
        return h().c(str, obj);
    }

    @Override // com.facebook.cache.disk.b
    public Collection<b.a> d() throws IOException {
        return h().d();
    }

    void e(File file) throws IOException {
        try {
            FileUtils.a(file);
            su0.a(f, "Created cache directory %s", file.getAbsolutePath());
        } catch (FileUtils.CreateDirectoryException e) {
            this.d.a(CacheErrorLogger.CacheErrorCategory.WRITE_CREATE_DIR, f, "createRootDirectoryIfNecessary", e);
            throw e;
        }
    }

    void g() {
        if (this.e.f9015a == null || this.e.f9016b == null) {
            return;
        }
        zv0.b(this.e.f9016b);
    }

    synchronized b h() throws IOException {
        if (i()) {
            g();
            f();
        }
        return (b) kz2.g(this.e.f9015a);
    }

    @Override // com.facebook.cache.disk.b
    public b.InterfaceC0406b insert(String str, Object obj) throws IOException {
        return h().insert(str, obj);
    }

    @Override // com.facebook.cache.disk.b
    public boolean isExternal() {
        try {
            return h().isExternal();
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // com.facebook.cache.disk.b
    public long remove(String str) throws IOException {
        return h().remove(str);
    }
}
