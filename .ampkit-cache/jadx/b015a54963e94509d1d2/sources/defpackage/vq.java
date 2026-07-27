package defpackage;

import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import defpackage.pb2;
import defpackage.q70;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class vq<Data> implements pb2<byte[], Data> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final b<Data> f27183a;

    public static class a implements qb2<byte[], ByteBuffer> {

        /* JADX INFO: renamed from: vq$a$a, reason: collision with other inner class name */
        class C0722a implements b<ByteBuffer> {
            C0722a() {
            }

            @Override // vq.b
            public Class<ByteBuffer> a() {
                return ByteBuffer.class;
            }

            @Override // vq.b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public ByteBuffer b(byte[] bArr) {
                return ByteBuffer.wrap(bArr);
            }
        }

        @Override // defpackage.qb2
        @NonNull
        public pb2<byte[], ByteBuffer> c(@NonNull wc2 wc2Var) {
            return new vq(new C0722a());
        }
    }

    public interface b<Data> {
        Class<Data> a();

        Data b(byte[] bArr);
    }

    private static class c<Data> implements q70<Data> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final byte[] f27185a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final b<Data> f27186b;

        c(byte[] bArr, b<Data> bVar) {
            this.f27185a = bArr;
            this.f27186b = bVar;
        }

        @Override // defpackage.q70
        @NonNull
        public Class<Data> a() {
            return this.f27186b.a();
        }

        @Override // defpackage.q70
        public void b() {
        }

        @Override // defpackage.q70
        public void cancel() {
        }

        @Override // defpackage.q70
        public void d(@NonNull Priority priority, @NonNull q70.a<? super Data> aVar) {
            aVar.e(this.f27186b.b(this.f27185a));
        }

        @Override // defpackage.q70
        @NonNull
        public DataSource getDataSource() {
            return DataSource.LOCAL;
        }
    }

    public static class d implements qb2<byte[], InputStream> {

        class a implements b<InputStream> {
            a() {
            }

            @Override // vq.b
            public Class<InputStream> a() {
                return InputStream.class;
            }

            @Override // vq.b
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public InputStream b(byte[] bArr) {
                return new ByteArrayInputStream(bArr);
            }
        }

        @Override // defpackage.qb2
        @NonNull
        public pb2<byte[], InputStream> c(@NonNull wc2 wc2Var) {
            return new vq(new a());
        }
    }

    public vq(b<Data> bVar) {
        this.f27183a = bVar;
    }

    @Override // defpackage.pb2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public pb2.a<Data> b(@NonNull byte[] bArr, int i, int i2, @NonNull po2 po2Var) {
        return new pb2.a<>(new hl2(bArr), new c(bArr, this.f27183a));
    }

    @Override // defpackage.pb2
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull byte[] bArr) {
        return true;
    }
}
