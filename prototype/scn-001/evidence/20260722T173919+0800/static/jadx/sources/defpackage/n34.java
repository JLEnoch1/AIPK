package defpackage;

import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import defpackage.pb2;
import defpackage.q70;

/* JADX INFO: loaded from: classes2.dex */
public class n34<Model> implements pb2<Model, Model> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final n34<?> f24475a = new n34<>();

    public static class a<Model> implements qb2<Model, Model> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final a<?> f24476a = new a<>();

        @Deprecated
        public a() {
        }

        public static <T> a<T> a() {
            return (a<T>) f24476a;
        }

        @Override // defpackage.qb2
        @NonNull
        public pb2<Model, Model> c(wc2 wc2Var) {
            return n34.c();
        }
    }

    private static class b<Model> implements q70<Model> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Model f24477a;

        b(Model model) {
            this.f24477a = model;
        }

        @Override // defpackage.q70
        @NonNull
        public Class<Model> a() {
            return (Class<Model>) this.f24477a.getClass();
        }

        @Override // defpackage.q70
        public void b() {
        }

        @Override // defpackage.q70
        public void cancel() {
        }

        @Override // defpackage.q70
        public void d(@NonNull Priority priority, @NonNull q70.a<? super Model> aVar) {
            aVar.e(this.f24477a);
        }

        @Override // defpackage.q70
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }
    }

    @Deprecated
    public n34() {
    }

    public static <T> n34<T> c() {
        return (n34<T>) f24475a;
    }

    @Override // defpackage.pb2
    public boolean a(@NonNull Model model) {
        return true;
    }

    @Override // defpackage.pb2
    public pb2.a<Model> b(@NonNull Model model, int i, int i2, @NonNull po2 po2Var) {
        return new pb2.a<>(new hl2(model), new b(model));
    }
}
