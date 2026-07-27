package o3;

import com.google.gson.l;
import com.google.gson.p;
import com.google.gson.q;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes.dex */
final class b extends p {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final q f12695b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DateFormat f12696a;

    class a implements q {
        a() {
        }

        @Override // com.google.gson.q
        public p a(com.google.gson.d dVar, p3.a aVar) {
            a aVar2 = null;
            if (aVar.c() == Time.class) {
                return new b(aVar2);
            }
            return null;
        }
    }

    private b() {
        this.f12696a = new SimpleDateFormat("hh:mm:ss a");
    }

    @Override // com.google.gson.p
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public synchronized Time b(JsonReader jsonReader) {
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        try {
            return new Time(this.f12696a.parse(jsonReader.nextString()).getTime());
        } catch (ParseException e6) {
            throw new l(e6);
        }
    }

    @Override // com.google.gson.p
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public synchronized void d(JsonWriter jsonWriter, Time time) {
        jsonWriter.value(time == null ? null : this.f12696a.format((Date) time));
    }

    /* synthetic */ b(a aVar) {
        this();
    }
}
