package defpackage;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.Reader;
import java.io.StringWriter;
import java.io.Writer;
import kotlin.sequences.SequencesKt__SequencesKt;

/* JADX INFO: loaded from: classes5.dex */
public final class rv3 {
    public static final long a(Reader reader, Writer writer, int i) throws IOException {
        pn1.f(reader, "<this>");
        pn1.f(writer, "out");
        char[] cArr = new char[i];
        int i2 = reader.read(cArr);
        long j = 0;
        while (i2 >= 0) {
            writer.write(cArr, 0, i2);
            j += (long) i2;
            i2 = reader.read(cArr);
        }
        return j;
    }

    public static /* synthetic */ long b(Reader reader, Writer writer, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 8192;
        }
        return a(reader, writer, i);
    }

    public static final nh3<String> c(BufferedReader bufferedReader) {
        pn1.f(bufferedReader, "<this>");
        return SequencesKt__SequencesKt.d(new uu1(bufferedReader));
    }

    public static final String d(Reader reader) {
        pn1.f(reader, "<this>");
        StringWriter stringWriter = new StringWriter();
        b(reader, stringWriter, 0, 2, null);
        String string = stringWriter.toString();
        pn1.e(string, "buffer.toString()");
        return string;
    }
}
