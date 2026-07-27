package o3;

import com.google.gson.l;
import com.google.gson.p;
import com.google.gson.q;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes.dex */
final class a extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final q f12693b = new C0202a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DateFormat f12694a;

    /* JADX INFO: renamed from: o3.a$a, reason: collision with other inner class name */
    class C0202a implements q {
        C0202a() {
        }

        @Override // com.google.gson.q
        public p a(com.google.gson.d dVar, p3.a aVar) {
            C0202a c0202a = null;
            if (aVar.c() == Date.class) {
                return new a(c0202a);
            }
            return null;
        }
    }

    private a() {
        this.f12694a = new SimpleDateFormat("MMM d, yyyy");
    }

    @Override // com.google.gson.p
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public synchronized Date b(JsonReader jsonReader) {
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        try {
            return new Date(this.f12694a.parse(jsonReader.nextString()).getTime());
        } catch (ParseException e6) {
            throw new l(e6);
        }
    }

    @Override // com.google.gson.p
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public synchronized void d(JsonWriter jsonWriter, Date date) {
        jsonWriter.value(date == null ? null : this.f12694a.format((java.util.Date) date));
    }

    /* synthetic */ a(C0202a c0202a) {
        this();
    }
}
