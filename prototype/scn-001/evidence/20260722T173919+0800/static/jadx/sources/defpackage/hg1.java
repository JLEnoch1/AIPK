package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.Reader;
import java.io.Writer;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public interface hg1 {
    void a(if3 if3Var, OutputStream outputStream) throws Exception;

    <T> void b(T t, Writer writer) throws IOException;

    <T> T c(Reader reader, Class<T> cls);

    if3 d(InputStream inputStream);

    String e(Map<String, Object> map) throws Exception;

    <T, R> T f(Reader reader, Class<T> cls, xq1<R> xq1Var);
}
