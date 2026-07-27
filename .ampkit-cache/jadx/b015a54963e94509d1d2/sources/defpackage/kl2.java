package defpackage;

import io.sentry.vendor.gson.stream.JsonToken;
import java.io.Closeable;
import java.io.IOException;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes5.dex */
public interface kl2 extends Closeable {
    TimeZone B0(mf1 mf1Var) throws IOException;

    Date E0(mf1 mf1Var) throws IOException;

    Integer W() throws IOException;

    <T> T X(mf1 mf1Var, xq1<T> xq1Var) throws Exception;

    Long Y() throws IOException;

    void a0(mf1 mf1Var, Map<String, Object> map, String str);

    void beginObject() throws IOException;

    float e0() throws IOException;

    void endObject() throws IOException;

    String f0() throws IOException;

    <T> List<T> j0(mf1 mf1Var, xq1<T> xq1Var) throws IOException;

    double nextDouble() throws IOException;

    int nextInt() throws IOException;

    long nextLong() throws IOException;

    String nextName() throws IOException;

    String nextString() throws IOException;

    JsonToken peek() throws IOException;

    <T> Map<String, List<T>> r0(mf1 mf1Var, xq1<T> xq1Var) throws IOException;

    Float s0() throws IOException;

    void setLenient(boolean z);

    void skipValue() throws IOException;

    Double v() throws IOException;

    <T> Map<String, T> w0(mf1 mf1Var, xq1<T> xq1Var) throws IOException;

    Object x0() throws IOException;

    Boolean y() throws IOException;
}
