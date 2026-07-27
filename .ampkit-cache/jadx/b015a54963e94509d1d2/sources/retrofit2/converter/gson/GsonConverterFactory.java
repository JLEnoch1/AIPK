package retrofit2.converter.gson;

import com.google.gson.reflect.a;
import defpackage.sb1;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Converter;
import retrofit2.Retrofit;

/* JADX INFO: loaded from: classes4.dex */
public final class GsonConverterFactory extends Converter.Factory {
    private final sb1 gson;

    private GsonConverterFactory(sb1 sb1Var) {
        this.gson = sb1Var;
    }

    public static GsonConverterFactory create() {
        return create(new sb1());
    }

    @Override // retrofit2.Converter.Factory
    public Converter<?, RequestBody> requestBodyConverter(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, Retrofit retrofit) {
        return new GsonRequestBodyConverter(this.gson, this.gson.k(a.get(type)));
    }

    @Override // retrofit2.Converter.Factory
    public Converter<ResponseBody, ?> responseBodyConverter(Type type, Annotation[] annotationArr, Retrofit retrofit) {
        return new GsonResponseBodyConverter(this.gson, this.gson.k(a.get(type)));
    }

    public static GsonConverterFactory create(sb1 sb1Var) {
        if (sb1Var != null) {
            return new GsonConverterFactory(sb1Var);
        }
        throw new NullPointerException("gson == null");
    }
}
