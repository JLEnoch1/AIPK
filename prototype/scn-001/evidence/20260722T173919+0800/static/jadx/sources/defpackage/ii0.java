package defpackage;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import defpackage.pb2;
import defpackage.q70;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class ii0<DataT> implements pb2<Integer, DataT> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f22239a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e<DataT> f22240b;

    private static final class a implements qb2<Integer, AssetFileDescriptor>, e<AssetFileDescriptor> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f22241a;

        a(Context context) {
            this.f22241a = context;
        }

        @Override // ii0.e
        public Class<AssetFileDescriptor> a() {
            return AssetFileDescriptor.class;
        }

        @Override // defpackage.qb2
        @NonNull
        public pb2<Integer, AssetFileDescriptor> c(@NonNull wc2 wc2Var) {
            return new ii0(this.f22241a, this);
        }

        @Override // ii0.e
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void close(AssetFileDescriptor assetFileDescriptor) throws IOException {
            assetFileDescriptor.close();
        }

        @Override // ii0.e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public AssetFileDescriptor b(@Nullable Resources.Theme theme, Resources resources, int i) {
            return resources.openRawResourceFd(i);
        }
    }

    private static final class b implements qb2<Integer, Drawable>, e<Drawable> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f22242a;

        b(Context context) {
            this.f22242a = context;
        }

        @Override // ii0.e
        public Class<Drawable> a() {
            return Drawable.class;
        }

        @Override // defpackage.qb2
        @NonNull
        public pb2<Integer, Drawable> c(@NonNull wc2 wc2Var) {
            return new ii0(this.f22242a, this);
        }

        @Override // ii0.e
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void close(Drawable drawable) throws IOException {
        }

        @Override // ii0.e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public Drawable b(@Nullable Resources.Theme theme, Resources resources, int i) {
            return gl0.a(this.f22242a, i, theme);
        }
    }

    private static final class c implements qb2<Integer, InputStream>, e<InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Context f22243a;

        c(Context context) {
            this.f22243a = context;
        }

        @Override // ii0.e
        public Class<InputStream> a() {
            return InputStream.class;
        }

        @Override // defpackage.qb2
        @NonNull
        public pb2<Integer, InputStream> c(@NonNull wc2 wc2Var) {
            return new ii0(this.f22243a, this);
        }

        @Override // ii0.e
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public void close(InputStream inputStream) throws IOException {
            inputStream.close();
        }

        @Override // ii0.e
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public InputStream b(@Nullable Resources.Theme theme, Resources resources, int i) {
            return resources.openRawResource(i);
        }
    }

    private static final class d<DataT> implements q70<DataT> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        private final Resources.Theme f22244a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Resources f22245b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final e<DataT> f22246c;
        private final int d;

        @Nullable
        private DataT e;

        d(@Nullable Resources.Theme theme, Resources resources, e<DataT> eVar, int i) {
            this.f22244a = theme;
            this.f22245b = resources;
            this.f22246c = eVar;
            this.d = i;
        }

        @Override // defpackage.q70
        @NonNull
        public Class<DataT> a() {
            return this.f22246c.a();
        }

        @Override // defpackage.q70
        public void b() {
            DataT datat = this.e;
            if (datat != null) {
                try {
                    this.f22246c.close(datat);
                } catch (IOException unused) {
                }
            }
        }

        @Override // defpackage.q70
        public void cancel() {
        }

        /* JADX WARN: Type inference failed for: r4v3, types: [DataT, java.lang.Object] */
        @Override // defpackage.q70
        public void d(@NonNull Priority priority, @NonNull q70.a<? super DataT> aVar) {
            try {
                DataT datatB = this.f22246c.b(this.f22244a, this.f22245b, this.d);
                this.e = datatB;
                aVar.e(datatB);
            } catch (Resources.NotFoundException e) {
                aVar.c(e);
            }
        }

        @Override // defpackage.q70
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }
    }

    private interface e<DataT> {
        Class<DataT> a();

        DataT b(@Nullable Resources.Theme theme, Resources resources, int i);

        void close(DataT datat) throws IOException;
    }

    ii0(Context context, e<DataT> eVar) {
        this.f22239a = context.getApplicationContext();
        this.f22240b = eVar;
    }

    public static qb2<Integer, AssetFileDescriptor> c(Context context) {
        return new a(context);
    }

    public static qb2<Integer, Drawable> e(Context context) {
        return new b(context);
    }

    public static qb2<Integer, InputStream> g(Context context) {
        return new c(context);
    }

    @Override // defpackage.pb2
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public pb2.a<DataT> b(@NonNull Integer num, int i, int i2, @NonNull po2 po2Var) {
        Resources.Theme theme = (Resources.Theme) po2Var.c(l73.f23837b);
        return new pb2.a<>(new hl2(num), new d(theme, theme != null ? theme.getResources() : this.f22239a.getResources(), this.f22240b, num.intValue()));
    }

    @Override // defpackage.pb2
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull Integer num) {
        return true;
    }
}
