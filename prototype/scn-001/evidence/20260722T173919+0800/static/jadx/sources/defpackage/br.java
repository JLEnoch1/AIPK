package defpackage;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import defpackage.pb2;
import defpackage.q70;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes2.dex */
public class br implements pb2<File, ByteBuffer> {

    private static final class a implements q70<ByteBuffer> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final File f2215a;

        a(File file) {
            this.f2215a = file;
        }

        @Override // defpackage.q70
        @NonNull
        public Class<ByteBuffer> a() {
            return ByteBuffer.class;
        }

        @Override // defpackage.q70
        public void b() {
        }

        @Override // defpackage.q70
        public void cancel() {
        }

        @Override // defpackage.q70
        public void d(@NonNull Priority priority, @NonNull q70.a<? super ByteBuffer> aVar) {
            try {
                aVar.e(er.a(this.f2215a));
            } catch (IOException e) {
                if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                    Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e);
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

    public static class b implements qb2<File, ByteBuffer> {
        @Override // defpackage.qb2
        @NonNull
        public pb2<File, ByteBuffer> c(@NonNull wc2 wc2Var) {
            return new br();
        }
    }

    @Override // defpackage.pb2
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public pb2.a<ByteBuffer> b(@NonNull File file, int i, int i2, @NonNull po2 po2Var) {
        return new pb2.a<>(new hl2(file), new a(file));
    }

    @Override // defpackage.pb2
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(@NonNull File file) {
        return true;
    }
}
