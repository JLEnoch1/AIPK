package freemarker.ext.servlet;

import defpackage.iq3;
import javax.servlet.http.HttpServlet;

/* JADX INFO: loaded from: classes5.dex */
public class FreemarkerServlet extends HttpServlet {

    private static class ConflictingInitParamsException extends Exception {
        ConflictingInitParamsException(String str, String str2) {
            super("Conflicting servlet init-params: " + iq3.G(str) + " and " + iq3.G(str2) + ". Only use " + iq3.G(str) + ".");
        }
    }

    private static class MalformedWebXmlException extends Exception {
        MalformedWebXmlException(String str) {
            super(str);
        }
    }

    private enum OverrideResponseContentType {
        ALWAYS("always"),
        NEVER("never"),
        WHEN_TEMPLATE_HAS_MIME_TYPE("whenTemplateHasMimeType");

        private final String initParamValue;

        OverrideResponseContentType(String str) {
            this.initParamValue = str;
        }

        public String getInitParamValue() {
            return this.initParamValue;
        }
    }

    private enum OverrideResponseLocale {
        ALWAYS("always"),
        NEVER("never");

        private final String initParamValue;

        OverrideResponseLocale(String str) {
            this.initParamValue = str;
        }

        public String getInitParamValue() {
            return this.initParamValue;
        }
    }

    private enum ResponseCharacterEncoding {
        LEGACY("legacy"),
        FROM_TEMPLATE("fromTemplate"),
        DO_NOT_SET("doNotSet"),
        FORCE_CHARSET("force ${charsetName}");

        private final String initParamValue;

        ResponseCharacterEncoding(String str) {
            this.initParamValue = str;
        }

        public String getInitParamValue() {
            return this.initParamValue;
        }
    }

    private static class InitParamValueException extends Exception {
        InitParamValueException(String str, String str2, Throwable th) {
            super("Failed to set the " + iq3.G(str) + " servlet init-param to " + iq3.G(str2) + "; see cause exception.", th);
        }

        public InitParamValueException(String str, String str2, String str3) {
            super("Failed to set the " + iq3.G(str) + " servlet init-param to " + iq3.G(str2) + ": " + str3);
        }
    }
}
