package okhttp3.internal.http;

import java.net.ProtocolException;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.text.w;
import okhttp3.HttpUrl;
import okhttp3.Protocol;
import okhttp3.Response;

/* JADX INFO: loaded from: classes.dex */
public final class StatusLine {
    public static final Companion Companion = new Companion(null);
    public static final int HTTP_CONTINUE = 100;
    public static final int HTTP_MISDIRECTED_REQUEST = 421;
    public static final int HTTP_PERM_REDIRECT = 308;
    public static final int HTTP_TEMP_REDIRECT = 307;
    public final int code;
    public final String message;
    public final Protocol protocol;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final StatusLine get(Response response) {
            l.d(response, "response");
            return new StatusLine(response.protocol(), response.code(), response.message());
        }

        public final StatusLine parse(String str) throws ProtocolException {
            Protocol protocol;
            int i6;
            String strSubstring;
            l.d(str, "statusLine");
            if (w.y(str, "HTTP/1.", false, 2, null)) {
                i6 = 9;
                if (str.length() < 9 || str.charAt(8) != ' ') {
                    throw new ProtocolException(l.i("Unexpected status line: ", str));
                }
                int iCharAt = str.charAt(7) - '0';
                if (iCharAt == 0) {
                    protocol = Protocol.HTTP_1_0;
                } else {
                    if (iCharAt != 1) {
                        throw new ProtocolException(l.i("Unexpected status line: ", str));
                    }
                    protocol = Protocol.HTTP_1_1;
                }
            } else {
                if (!w.y(str, "ICY ", false, 2, null)) {
                    throw new ProtocolException(l.i("Unexpected status line: ", str));
                }
                protocol = Protocol.HTTP_1_0;
                i6 = 4;
            }
            int i7 = i6 + 3;
            if (str.length() < i7) {
                throw new ProtocolException(l.i("Unexpected status line: ", str));
            }
            try {
                String strSubstring2 = str.substring(i6, i7);
                l.c(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                int i8 = Integer.parseInt(strSubstring2);
                if (str.length() <= i7) {
                    strSubstring = HttpUrl.FRAGMENT_ENCODE_SET;
                } else {
                    if (str.charAt(i7) != ' ') {
                        throw new ProtocolException(l.i("Unexpected status line: ", str));
                    }
                    strSubstring = str.substring(i6 + 4);
                    l.c(strSubstring, "this as java.lang.String).substring(startIndex)");
                }
                return new StatusLine(protocol, i8, strSubstring);
            } catch (NumberFormatException unused) {
                throw new ProtocolException(l.i("Unexpected status line: ", str));
            }
        }
    }

    public StatusLine(Protocol protocol, int i6, String str) {
        l.d(protocol, "protocol");
        l.d(str, "message");
        this.protocol = protocol;
        this.code = i6;
        this.message = str;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.protocol == Protocol.HTTP_1_0 ? "HTTP/1.0" : "HTTP/1.1");
        sb.append(' ');
        sb.append(this.code);
        sb.append(' ');
        sb.append(this.message);
        String string = sb.toString();
        l.c(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }
}
