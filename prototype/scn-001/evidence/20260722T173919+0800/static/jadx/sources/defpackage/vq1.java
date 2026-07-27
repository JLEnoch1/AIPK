package defpackage;

import androidx.annotation.NonNull;
import com.google.firebase.encoders.EncodingException;
import java.io.IOException;
import java.io.StringWriter;
import java.io.Writer;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes4.dex */
public final class vq1 implements oo0<vq1> {
    private static final fl2<Object> e = sq1.b();
    private static final f64<String> f = tq1.b();
    private static final f64<Boolean> g = uq1.b();
    private static final b h = new b(null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Map<Class<?>, fl2<?>> f27188a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, f64<?>> f27189b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private fl2<Object> f27190c = e;
    private boolean d = false;

    class a implements o70 {
        a() {
        }

        @Override // defpackage.o70
        public void a(@NonNull Object obj, @NonNull Writer writer) throws IOException {
            wr1 wr1Var = new wr1(writer, vq1.this.f27188a, vq1.this.f27189b, vq1.this.f27190c, vq1.this.d);
            wr1Var.e(obj, false);
            wr1Var.l();
        }

        @Override // defpackage.o70
        public String b(@NonNull Object obj) {
            StringWriter stringWriter = new StringWriter();
            try {
                a(obj, stringWriter);
            } catch (IOException unused) {
            }
            return stringWriter.toString();
        }
    }

    private static final class b implements f64<Date> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private static final DateFormat f27192a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            f27192a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        private b() {
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // defpackage.f64
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(@NonNull Date date, @NonNull g64 g64Var) throws IOException {
            g64Var.add(f27192a.format(date));
        }
    }

    public vq1() {
        m(String.class, f);
        m(Boolean.class, g);
        m(Date.class, h);
    }

    static /* synthetic */ void i(Object obj, gl2 gl2Var) throws IOException {
        throw new EncodingException("Couldn't find encoder for type " + obj.getClass().getCanonicalName());
    }

    @NonNull
    public o70 f() {
        return new a();
    }

    @NonNull
    public vq1 g(@NonNull h20 h20Var) {
        h20Var.a(this);
        return this;
    }

    @NonNull
    public vq1 h(boolean z) {
        this.d = z;
        return this;
    }

    @Override // defpackage.oo0
    @NonNull
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public <T> vq1 a(@NonNull Class<T> cls, @NonNull fl2<? super T> fl2Var) {
        this.f27188a.put(cls, fl2Var);
        this.f27189b.remove(cls);
        return this;
    }

    @NonNull
    public <T> vq1 m(@NonNull Class<T> cls, @NonNull f64<? super T> f64Var) {
        this.f27189b.put(cls, f64Var);
        this.f27188a.remove(cls);
        return this;
    }
}
