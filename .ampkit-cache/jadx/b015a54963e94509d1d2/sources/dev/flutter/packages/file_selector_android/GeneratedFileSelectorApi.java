package dev.flutter.packages.file_selector_android;

import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.flutter.plugin.common.StandardMessageCodec;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class GeneratedFileSelectorApi {

    public static class FlutterError extends RuntimeException {
        public final String code;
        public final Object details;

        public FlutterError(@NonNull String str, @Nullable String str2, @Nullable Object obj) {
            super(str2);
            this.code = str;
            this.details = obj;
        }
    }

    public static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        private String f20128a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        private String f20129b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        private String f20130c;

        @NonNull
        private Long d;

        @NonNull
        private byte[] e;

        /* JADX INFO: renamed from: dev.flutter.packages.file_selector_android.GeneratedFileSelectorApi$a$a, reason: collision with other inner class name */
        public static final class C0666a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            @Nullable
            private String f20131a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @Nullable
            private String f20132b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            @Nullable
            private String f20133c;

            @Nullable
            private Long d;

            @Nullable
            private byte[] e;

            @NonNull
            public a a() {
                a aVar = new a();
                aVar.e(this.f20131a);
                aVar.c(this.f20132b);
                aVar.d(this.f20133c);
                aVar.f(this.d);
                aVar.b(this.e);
                return aVar;
            }

            @NonNull
            public C0666a b(@NonNull byte[] bArr) {
                this.e = bArr;
                return this;
            }

            @NonNull
            public C0666a c(@Nullable String str) {
                this.f20132b = str;
                return this;
            }

            @NonNull
            public C0666a d(@Nullable String str) {
                this.f20133c = str;
                return this;
            }

            @NonNull
            public C0666a e(@NonNull String str) {
                this.f20131a = str;
                return this;
            }

            @NonNull
            public C0666a f(@NonNull Long l) {
                this.d = l;
                return this;
            }
        }

        a() {
        }

        @NonNull
        static a a(@NonNull ArrayList<Object> arrayList) {
            Long lValueOf;
            a aVar = new a();
            aVar.e((String) arrayList.get(0));
            aVar.c((String) arrayList.get(1));
            aVar.d((String) arrayList.get(2));
            Object obj = arrayList.get(3);
            if (obj == null) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(obj instanceof Integer ? ((Integer) obj).intValue() : ((Long) obj).longValue());
            }
            aVar.f(lValueOf);
            aVar.b((byte[]) arrayList.get(4));
            return aVar;
        }

        public void b(@NonNull byte[] bArr) {
            if (bArr == null) {
                throw new IllegalStateException("Nonnull field \"bytes\" is null.");
            }
            this.e = bArr;
        }

        public void c(@Nullable String str) {
            this.f20129b = str;
        }

        public void d(@Nullable String str) {
            this.f20130c = str;
        }

        public void e(@NonNull String str) {
            if (str == null) {
                throw new IllegalStateException("Nonnull field \"path\" is null.");
            }
            this.f20128a = str;
        }

        public void f(@NonNull Long l) {
            if (l == null) {
                throw new IllegalStateException("Nonnull field \"size\" is null.");
            }
            this.d = l;
        }

        @NonNull
        ArrayList<Object> g() {
            ArrayList<Object> arrayList = new ArrayList<>(5);
            arrayList.add(this.f20128a);
            arrayList.add(this.f20129b);
            arrayList.add(this.f20130c);
            arrayList.add(this.d);
            arrayList.add(this.e);
            return arrayList;
        }
    }

    public interface b {
        void a(@Nullable String str, @NonNull d dVar, @NonNull e<List<a>> eVar);

        void b(@Nullable String str, @NonNull e<String> eVar);

        void c(@Nullable String str, @NonNull d dVar, @NonNull e<a> eVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    static class c extends StandardMessageCodec {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final c f20134a = new c();

        private c() {
        }

        @Override // io.flutter.plugin.common.StandardMessageCodec
        protected Object readValueOfType(byte b2, @NonNull ByteBuffer byteBuffer) {
            return b2 != -128 ? b2 != -127 ? super.readValueOfType(b2, byteBuffer) : d.a((ArrayList) readValue(byteBuffer)) : a.a((ArrayList) readValue(byteBuffer));
        }

        @Override // io.flutter.plugin.common.StandardMessageCodec
        protected void writeValue(@NonNull ByteArrayOutputStream byteArrayOutputStream, Object obj) {
            if (obj instanceof a) {
                byteArrayOutputStream.write(128);
                writeValue(byteArrayOutputStream, ((a) obj).g());
            } else if (!(obj instanceof d)) {
                super.writeValue(byteArrayOutputStream, obj);
            } else {
                byteArrayOutputStream.write(129);
                writeValue(byteArrayOutputStream, ((d) obj).f());
            }
        }
    }

    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @NonNull
        private List<String> f20135a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @NonNull
        private List<String> f20136b;

        d() {
        }

        @NonNull
        static d a(@NonNull ArrayList<Object> arrayList) {
            d dVar = new d();
            dVar.e((List) arrayList.get(0));
            dVar.d((List) arrayList.get(1));
            return dVar;
        }

        @NonNull
        public List<String> b() {
            return this.f20136b;
        }

        @NonNull
        public List<String> c() {
            return this.f20135a;
        }

        public void d(@NonNull List<String> list) {
            if (list == null) {
                throw new IllegalStateException("Nonnull field \"extensions\" is null.");
            }
            this.f20136b = list;
        }

        public void e(@NonNull List<String> list) {
            if (list == null) {
                throw new IllegalStateException("Nonnull field \"mimeTypes\" is null.");
            }
            this.f20135a = list;
        }

        @NonNull
        ArrayList<Object> f() {
            ArrayList<Object> arrayList = new ArrayList<>(2);
            arrayList.add(this.f20135a);
            arrayList.add(this.f20136b);
            return arrayList;
        }
    }

    public interface e<T> {
        void error(@NonNull Throwable th);

        void success(T t);
    }

    @NonNull
    protected static ArrayList<Object> a(@NonNull Throwable th) {
        ArrayList<Object> arrayList = new ArrayList<>(3);
        if (th instanceof FlutterError) {
            FlutterError flutterError = (FlutterError) th;
            arrayList.add(flutterError.code);
            arrayList.add(flutterError.getMessage());
            arrayList.add(flutterError.details);
        } else {
            arrayList.add(th.toString());
            arrayList.add(th.getClass().getSimpleName());
            arrayList.add("Cause: " + th.getCause() + ", Stacktrace: " + Log.getStackTraceString(th));
        }
        return arrayList;
    }
}
