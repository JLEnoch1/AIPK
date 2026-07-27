package defpackage;

import android.os.ParcelFileDescriptor;
import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import defpackage.pb2;
import defpackage.q70;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
public class qv0<Data> implements pb2<File, Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final d<Data> f25714a;

    public static class a<Data> implements qb2<File, Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d<Data> f25715a;

        public a(d<Data> dVar) {
            this.f25715a = dVar;
        }

        @Override // defpackage.qb2
        @NonNull
        public final pb2<File, Data> c(@NonNull wc2 wc2Var) {
            return new qv0(this.f25715a);
        }
    }

    public static class b extends a<ParcelFileDescriptor> {

        class a implements d<ParcelFileDescriptor> {
            a() {
            }

            @Override // qv0.d
            public Class<ParcelFileDescriptor> a() {
                return ParcelFileDescriptor.class;
            }

            @Override // qv0.d
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void close(ParcelFileDescriptor parcelFileDescriptor) throws IOException {
                parcelFileDescriptor.close();
            }

            @Override // qv0.d
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public ParcelFileDescriptor b(File file) throws FileNotFoundException {
                return ParcelFileDescriptor.open(file, 268435456);
            }
        }

        public b() {
            super(new a());
        }
    }

    private static final class c<Data> implements q70<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final File f25716a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final d<Data> f25717b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Data f25718c;

        c(File file, d<Data> dVar) {
            this.f25716a = file;
            this.f25717b = dVar;
        }

        @Override // defpackage.q70
        @NonNull
        public Class<Data> a() {
            return this.f25717b.a();
        }

        @Override // defpackage.q70
        public void b() {
            Data data = this.f25718c;
            if (data != null) {
                try {
                    this.f25717b.close(data);
                } catch (IOException unused) {
                }
            }
        }

        @Override // defpackage.q70
        public void cancel() {
        }

        /* JADX WARN: Type inference failed for: r3v3, types: [Data, java.lang.Object] */
        @Override // defpackage.q70
        public void d(@NonNull Priority priority, @NonNull q70.a<? super Data> aVar) {
            try {
                Data dataB = this.f25717b.b(this.f25716a);
                this.f25718c = dataB;
                aVar.e(dataB);
            } catch (FileNotFoundException e) {
                if (Log.isLoggable("FileLoader", 3)) {
                    Log.d("FileLoader", "Failed to open file", e);
                }
                aVar.c(e);
            }
        }

        @Override // defpackage.q70
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }
    }

    public interface d<Data> {
        Class<Data> a();

        Data b(File file) throws FileNotFoundException;

        void close(Data data) throws IOException;
    }

    public static class e extends a<InputStream> {

        class a implements d<InputStream> {
            a() {
            }

            @Override // qv0.d
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // qv0.d
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public void close(InputStream inputStream) throws IOException {
                inputStream.close();
            }

            @Override // qv0.d
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public InputStream b(File file) throws FileNotFoundException {
                return new FileInputStream(file);
            }
        }

        public e() {
            super(new a());
        }
    }

    public qv0(d<Data> dVar) {
        this.f25714a = dVar;
    }

    @Override // defpackage.pb2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public pb2.a<Data> b(@NonNull File file, int i, int i2, @NonNull po2 po2Var) {
        return new pb2.a<>(new hl2(file), new c(file, this.f25714a));
    }

    @Override // defpackage.pb2
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull File file) {
        return true;
    }
}
