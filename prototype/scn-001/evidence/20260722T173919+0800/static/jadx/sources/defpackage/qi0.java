package defpackage;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.EncodeStrategy;

/* JADX INFO: loaded from: classes2.dex */
public abstract class qi0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final qi0 f25579a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final qi0 f25580b = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final qi0 f25581c = new c();
    public static final qi0 d = new d();
    public static final qi0 e = new e();

    class a extends qi0 {
        a() {
        }

        @Override // defpackage.qi0
        public boolean a() {
            return true;
        }

        @Override // defpackage.qi0
        public boolean b() {
            return true;
        }

        @Override // defpackage.qi0
        public boolean c(DataSource dataSource) {
            return dataSource == DataSource.REMOTE;
        }

        @Override // defpackage.qi0
        public boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return (dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }
    }

    class b extends qi0 {
        b() {
        }

        @Override // defpackage.qi0
        public boolean a() {
            return false;
        }

        @Override // defpackage.qi0
        public boolean b() {
            return false;
        }

        @Override // defpackage.qi0
        public boolean c(DataSource dataSource) {
            return false;
        }

        @Override // defpackage.qi0
        public boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }
    }

    class c extends qi0 {
        c() {
        }

        @Override // defpackage.qi0
        public boolean a() {
            return true;
        }

        @Override // defpackage.qi0
        public boolean b() {
            return false;
        }

        @Override // defpackage.qi0
        public boolean c(DataSource dataSource) {
            return (dataSource == DataSource.DATA_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }

        @Override // defpackage.qi0
        public boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return false;
        }
    }

    class d extends qi0 {
        d() {
        }

        @Override // defpackage.qi0
        public boolean a() {
            return false;
        }

        @Override // defpackage.qi0
        public boolean b() {
            return true;
        }

        @Override // defpackage.qi0
        public boolean c(DataSource dataSource) {
            return false;
        }

        @Override // defpackage.qi0
        public boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return (dataSource == DataSource.RESOURCE_DISK_CACHE || dataSource == DataSource.MEMORY_CACHE) ? false : true;
        }
    }

    class e extends qi0 {
        e() {
        }

        @Override // defpackage.qi0
        public boolean a() {
            return true;
        }

        @Override // defpackage.qi0
        public boolean b() {
            return true;
        }

        @Override // defpackage.qi0
        public boolean c(DataSource dataSource) {
            return dataSource == DataSource.REMOTE;
        }

        @Override // defpackage.qi0
        public boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy) {
            return ((z && dataSource == DataSource.DATA_DISK_CACHE) || dataSource == DataSource.LOCAL) && encodeStrategy == EncodeStrategy.TRANSFORMED;
        }
    }

    public abstract boolean a();

    public abstract boolean b();

    public abstract boolean c(DataSource dataSource);

    public abstract boolean d(boolean z, DataSource dataSource, EncodeStrategy encodeStrategy);
}
