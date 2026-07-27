package defpackage;

import android.util.Base64;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import defpackage.pb2;
import defpackage.q70;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public final class d80<Model, Data> implements pb2<Model, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a<Data> f20044a;

    public interface a<Data> {
        Class<Data> a();

        void close(Data data) throws IOException;

        Data decode(String str) throws IllegalArgumentException;
    }

    private static final class b<Data> implements q70<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final String f20045a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final a<Data> f20046b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Data f20047c;

        b(String str, a<Data> aVar) {
            this.f20045a = str;
            this.f20046b = aVar;
        }

        @Override // defpackage.q70
        @NonNull
        public Class<Data> a() {
            return this.f20046b.a();
        }

        @Override // defpackage.q70
        public void b() {
            try {
                this.f20046b.close(this.f20047c);
            } catch (IOException unused) {
            }
        }

        @Override // defpackage.q70
        public void cancel() {
        }

        /* JADX WARN: Type inference failed for: r2v3, types: [Data, java.lang.Object] */
        @Override // defpackage.q70
        public void d(@NonNull Priority priority, @NonNull q70.a<? super Data> aVar) {
            try {
                Data dataDecode = this.f20046b.decode(this.f20045a);
                this.f20047c = dataDecode;
                aVar.e(dataDecode);
            } catch (IllegalArgumentException e) {
                aVar.c(e);
            }
        }

        @Override // defpackage.q70
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }
    }

    public static final class c<Model> implements qb2<Model, InputStream> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final a<InputStream> f20048a = new a();

        class a implements a<InputStream> {
            a() {
            }

            @Override // d80.a
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // d80.a
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public void close(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // d80.a
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public InputStream decode(String str) {
                if (!str.startsWith("data:image")) {
                    throw new IllegalArgumentException("Not a valid image data URL.");
                }
                int iIndexOf = str.indexOf(44);
                if (iIndexOf == -1) {
                    throw new IllegalArgumentException("Missing comma in data URL.");
                }
                if (str.substring(0, iIndexOf).endsWith(";base64")) {
                    return new ByteArrayInputStream(Base64.decode(str.substring(iIndexOf + 1), 0));
                }
                throw new IllegalArgumentException("Not a base64 image data URL.");
            }
        }

        @Override // defpackage.qb2
        @NonNull
        public pb2<Model, InputStream> c(@NonNull wc2 wc2Var) {
            return new d80(this.f20048a);
        }
    }

    public d80(a<Data> aVar) {
        this.f20044a = aVar;
    }

    @Override // defpackage.pb2
    public boolean a(@NonNull Model model) {
        return model.toString().startsWith("data:image");
    }

    @Override // defpackage.pb2
    public pb2.a<Data> b(@NonNull Model model, int i, int i2, @NonNull po2 po2Var) {
        return new pb2.a<>(new hl2(model), new b(model.toString(), this.f20044a));
    }
}
