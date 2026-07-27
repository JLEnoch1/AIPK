package freemarker.core;

import freemarker.template.TemplateException;
import java.io.PrintStream;
import java.io.PrintWriter;

/* JADX INFO: loaded from: classes5.dex */
public class StopException extends TemplateException {
    StopException(Environment environment) {
        super(environment);
    }

    @Override // freemarker.template.TemplateException, java.lang.Throwable
    public void printStackTrace(PrintWriter printWriter) {
        synchronized (printWriter) {
            String message = getMessage();
            printWriter.print("Encountered stop instruction");
            if (message == null || message.equals("")) {
                printWriter.println();
            } else {
                printWriter.println("\nCause given: " + message);
            }
            super.printStackTrace(printWriter);
        }
    }

    StopException(Environment environment, String str) {
        super(str, environment);
    }

    @Override // freemarker.template.TemplateException, java.lang.Throwable
    public void printStackTrace(PrintStream printStream) {
        synchronized (printStream) {
            String message = getMessage();
            printStream.print("Encountered stop instruction");
            if (message != null && !message.equals("")) {
                printStream.println("\nCause given: " + message);
            } else {
                printStream.println();
            }
            super.printStackTrace(printStream);
        }
    }
}
