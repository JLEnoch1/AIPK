package retrofit2.converter.gson;

import com.google.gson.stream.JsonWriter;
import defpackage.n14;
import defpackage.sb1;
import defpackage.xp;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes4.dex */
final class GsonRequestBodyConverter<T> implements Converter<T, RequestBody> {
    private static final MediaType MEDIA_TYPE = MediaType.get("application/json; charset=UTF-8");
    private static final Charset UTF_8 = Charset.forName("UTF-8");
    private final n14<T> adapter;
    private final sb1 gson;

    GsonRequestBodyConverter(sb1 sb1Var, n14<T> n14Var) {
        this.gson = sb1Var;
        this.adapter = n14Var;
    }

    @Override // retrofit2.Converter
    public RequestBody convert(T t) throws IOException {
        xp xpVar = new xp();
        JsonWriter jsonWriterP = this.gson.p(new OutputStreamWriter(xpVar.P(), UTF_8));
        this.adapter.write(jsonWriterP, t);
        jsonWriterP.close();
        return RequestBody.create(MEDIA_TYPE, xpVar.l0());
    }
}
