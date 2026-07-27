package defpackage;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.Reader;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public class vf2 implements qu3 {

    class a extends Writer {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ StringBuilder f27080a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Writer f27081b;

        a(StringBuilder sb, Writer writer) {
            this.f27080a = sb;
            this.f27081b = writer;
        }

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            StringReader stringReader = new StringReader(this.f27080a.toString());
            StringWriter stringWriter = new StringWriter();
            vf2.this.b(stringReader, stringWriter);
            this.f27081b.write(stringWriter.toString());
        }

        @Override // java.io.Writer, java.io.Flushable
        public void flush() throws IOException {
            this.f27081b.flush();
        }

        @Override // java.io.Writer
        public void write(char[] cArr, int i, int i2) {
            this.f27080a.append(cArr, i, i2);
        }
    }

    @Override // defpackage.qu3
    public Writer a(Writer writer, Map map) {
        return new a(new StringBuilder(), writer);
    }

    public void b(Reader reader, Writer writer) throws IOException {
        BufferedReader bufferedReader = reader instanceof BufferedReader ? (BufferedReader) reader : new BufferedReader(reader);
        PrintWriter printWriter = writer instanceof PrintWriter ? (PrintWriter) writer : new PrintWriter(writer);
        String line = bufferedReader.readLine();
        if (line != null && line.length() > 0) {
            printWriter.println(line);
        }
        while (true) {
            String line2 = bufferedReader.readLine();
            if (line2 == null) {
                return;
            } else {
                printWriter.println(line2);
            }
        }
    }
}
