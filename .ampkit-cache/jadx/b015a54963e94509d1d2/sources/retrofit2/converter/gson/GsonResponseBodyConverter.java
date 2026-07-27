package retrofit2.converter.gson;

import com.google.gson.JsonIOException;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonToken;
import defpackage.n14;
import defpackage.sb1;
import java.io.IOException;
import okhttp3.ResponseBody;
import retrofit2.Converter;

/* JADX INFO: loaded from: classes4.dex */
final class GsonResponseBodyConverter<T> implements Converter<ResponseBody, T> {
    private final n14<T> adapter;
    private final sb1 gson;

    GsonResponseBodyConverter(sb1 sb1Var, n14<T> n14Var) {
        this.gson = sb1Var;
        this.adapter = n14Var;
    }

    @Override // retrofit2.Converter
    public T convert(ResponseBody responseBody) throws IOException {
        JsonReader jsonReaderO = this.gson.o(responseBody.charStream());
        try {
            T t = this.adapter.read(jsonReaderO);
            if (jsonReaderO.peek() == JsonToken.END_DOCUMENT) {
                return t;
            }
            throw new JsonIOException("JSON document was not fully consumed.");
        } finally {
            responseBody.close();
        }
    }
}
