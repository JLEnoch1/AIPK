package defpackage;

import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
public final class rx3 extends n14<Time> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o14 f26024b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DateFormat f26025a = new SimpleDateFormat("hh:mm:ss a");

    class a implements o14 {
        a() {
        }

        @Override // defpackage.o14
        public <T> n14<T> a(sb1 sb1Var, com.google.gson.reflect.a<T> aVar) {
            if (aVar.getRawType() == Time.class) {
                return new rx3();
            }
            return null;
        }
    }

    @Override // defpackage.n14
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public synchronized Time read(JsonReader jsonReader) throws IOException {
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        try {
            return new Time(this.f26025a.parse(jsonReader.nextString()).getTime());
        } catch (ParseException e) {
            throw new JsonSyntaxException(e);
        }
    }

    @Override // defpackage.n14
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public synchronized void write(JsonWriter jsonWriter, Time time) throws IOException {
        jsonWriter.value(time == null ? null : this.f26025a.format((Date) time));
    }
}
