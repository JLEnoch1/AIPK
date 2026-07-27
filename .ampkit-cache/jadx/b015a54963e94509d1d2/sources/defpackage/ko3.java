package defpackage;

import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import com.google.gson.stream.JsonWriter;
import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

/* JADX INFO: loaded from: classes4.dex */
public final class ko3 extends n14<Date> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o14 f23425b = new a();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DateFormat f23426a = new SimpleDateFormat("MMM d, yyyy");

    class a implements o14 {
        a() {
        }

        @Override // defpackage.o14
        public <T> n14<T> a(sb1 sb1Var, com.google.gson.reflect.a<T> aVar) {
            if (aVar.getRawType() == Date.class) {
                return new ko3();
            }
            return null;
        }
    }

    @Override // defpackage.n14
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public synchronized Date read(JsonReader jsonReader) throws IOException {
        if (jsonReader.peek() == JsonToken.NULL) {
            jsonReader.nextNull();
            return null;
        }
        try {
            return new Date(this.f23426a.parse(jsonReader.nextString()).getTime());
        } catch (ParseException e) {
            throw new JsonSyntaxException(e);
        }
    }

    @Override // defpackage.n14
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public synchronized void write(JsonWriter jsonWriter, Date date) throws IOException {
        jsonWriter.value(date == null ? null : this.f23426a.format((java.util.Date) date));
    }
}
