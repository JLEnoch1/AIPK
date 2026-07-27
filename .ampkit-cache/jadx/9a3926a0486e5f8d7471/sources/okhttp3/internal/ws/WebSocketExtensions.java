package okhttp3.internal.ws;

import kotlin.jvm.internal.g;
import kotlin.jvm.internal.l;
import kotlin.text.v;
import kotlin.text.w;
import kotlin.text.x;
import okhttp3.Headers;
import okhttp3.internal.Util;

/* JADX INFO: loaded from: classes.dex */
public final class WebSocketExtensions {
    public static final Companion Companion = new Companion(null);
    private static final String HEADER_WEB_SOCKET_EXTENSION = "Sec-WebSocket-Extensions";
    public final Integer clientMaxWindowBits;
    public final boolean clientNoContextTakeover;
    public final boolean perMessageDeflate;
    public final Integer serverMaxWindowBits;
    public final boolean serverNoContextTakeover;
    public final boolean unknownValues;

    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final WebSocketExtensions parse(Headers headers) {
            l.d(headers, "responseHeaders");
            int size = headers.size();
            int i6 = 0;
            boolean z5 = false;
            Integer numF = null;
            boolean z6 = false;
            Integer numF2 = null;
            boolean z7 = false;
            boolean z8 = false;
            while (i6 < size) {
                int i7 = i6 + 1;
                if (w.l(headers.name(i6), WebSocketExtensions.HEADER_WEB_SOCKET_EXTENSION, true)) {
                    String strValue = headers.value(i6);
                    int i8 = 0;
                    while (i8 < strValue.length()) {
                        int iDelimiterOffset$default = Util.delimiterOffset$default(strValue, ',', i8, 0, 4, (Object) null);
                        int iDelimiterOffset = Util.delimiterOffset(strValue, ';', i8, iDelimiterOffset$default);
                        String strTrimSubstring = Util.trimSubstring(strValue, i8, iDelimiterOffset);
                        int i9 = iDelimiterOffset + 1;
                        if (w.l(strTrimSubstring, "permessage-deflate", true)) {
                            if (z5) {
                                z8 = true;
                            }
                            i8 = i9;
                            while (i8 < iDelimiterOffset$default) {
                                int iDelimiterOffset2 = Util.delimiterOffset(strValue, ';', i8, iDelimiterOffset$default);
                                int iDelimiterOffset3 = Util.delimiterOffset(strValue, '=', i8, iDelimiterOffset2);
                                String strTrimSubstring2 = Util.trimSubstring(strValue, i8, iDelimiterOffset3);
                                String strE0 = iDelimiterOffset3 < iDelimiterOffset2 ? x.e0(Util.trimSubstring(strValue, iDelimiterOffset3 + 1, iDelimiterOffset2), "\"") : null;
                                i8 = iDelimiterOffset2 + 1;
                                if (w.l(strTrimSubstring2, "client_max_window_bits", true)) {
                                    if (numF != null) {
                                        z8 = true;
                                    }
                                    numF = strE0 == null ? null : v.f(strE0);
                                    if (numF == null) {
                                        z8 = true;
                                    }
                                } else if (w.l(strTrimSubstring2, "client_no_context_takeover", true)) {
                                    if (z6) {
                                        z8 = true;
                                    }
                                    if (strE0 != null) {
                                        z8 = true;
                                    }
                                    z6 = true;
                                } else if (w.l(strTrimSubstring2, "server_max_window_bits", true)) {
                                    if (numF2 != null) {
                                        z8 = true;
                                    }
                                    numF2 = strE0 == null ? null : v.f(strE0);
                                    if (numF2 == null) {
                                        z8 = true;
                                    }
                                } else if (w.l(strTrimSubstring2, "server_no_context_takeover", true)) {
                                    if (z7) {
                                        z8 = true;
                                    }
                                    if (strE0 != null) {
                                        z8 = true;
                                    }
                                    z7 = true;
                                } else {
                                    z8 = true;
                                }
                            }
                            z5 = true;
                        } else {
                            i8 = i9;
                            z8 = true;
                        }
                    }
                }
                i6 = i7;
            }
            return new WebSocketExtensions(z5, numF, z6, numF2, z7, z8);
        }
    }

    public WebSocketExtensions() {
        this(false, null, false, null, false, false, 63, null);
    }

    public static /* synthetic */ WebSocketExtensions copy$default(WebSocketExtensions webSocketExtensions, boolean z5, Integer num, boolean z6, Integer num2, boolean z7, boolean z8, int i6, Object obj) {
        if ((i6 & 1) != 0) {
            z5 = webSocketExtensions.perMessageDeflate;
        }
        if ((i6 & 2) != 0) {
            num = webSocketExtensions.clientMaxWindowBits;
        }
        Integer num3 = num;
        if ((i6 & 4) != 0) {
            z6 = webSocketExtensions.clientNoContextTakeover;
        }
        boolean z9 = z6;
        if ((i6 & 8) != 0) {
            num2 = webSocketExtensions.serverMaxWindowBits;
        }
        Integer num4 = num2;
        if ((i6 & 16) != 0) {
            z7 = webSocketExtensions.serverNoContextTakeover;
        }
        boolean z10 = z7;
        if ((i6 & 32) != 0) {
            z8 = webSocketExtensions.unknownValues;
        }
        return webSocketExtensions.copy(z5, num3, z9, num4, z10, z8);
    }

    public final boolean component1() {
        return this.perMessageDeflate;
    }

    public final Integer component2() {
        return this.clientMaxWindowBits;
    }

    public final boolean component3() {
        return this.clientNoContextTakeover;
    }

    public final Integer component4() {
        return this.serverMaxWindowBits;
    }

    public final boolean component5() {
        return this.serverNoContextTakeover;
    }

    public final boolean component6() {
        return this.unknownValues;
    }

    public final WebSocketExtensions copy(boolean z5, Integer num, boolean z6, Integer num2, boolean z7, boolean z8) {
        return new WebSocketExtensions(z5, num, z6, num2, z7, z8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WebSocketExtensions)) {
            return false;
        }
        WebSocketExtensions webSocketExtensions = (WebSocketExtensions) obj;
        return this.perMessageDeflate == webSocketExtensions.perMessageDeflate && l.a(this.clientMaxWindowBits, webSocketExtensions.clientMaxWindowBits) && this.clientNoContextTakeover == webSocketExtensions.clientNoContextTakeover && l.a(this.serverMaxWindowBits, webSocketExtensions.serverMaxWindowBits) && this.serverNoContextTakeover == webSocketExtensions.serverNoContextTakeover && this.unknownValues == webSocketExtensions.unknownValues;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v13 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v4, types: [int] */
    /* JADX WARN: Type inference failed for: r2v7, types: [int] */
    /* JADX WARN: Type inference failed for: r2v9 */
    public int hashCode() {
        boolean z5 = this.perMessageDeflate;
        ?? r02 = z5;
        if (z5) {
            r02 = 1;
        }
        int i6 = r02 * 31;
        Integer num = this.clientMaxWindowBits;
        int iHashCode = (i6 + (num == null ? 0 : num.hashCode())) * 31;
        boolean z6 = this.clientNoContextTakeover;
        ?? r22 = z6;
        if (z6) {
            r22 = 1;
        }
        int i7 = (iHashCode + r22) * 31;
        Integer num2 = this.serverMaxWindowBits;
        int iHashCode2 = (i7 + (num2 != null ? num2.hashCode() : 0)) * 31;
        boolean z7 = this.serverNoContextTakeover;
        ?? r23 = z7;
        if (z7) {
            r23 = 1;
        }
        int i8 = (iHashCode2 + r23) * 31;
        boolean z8 = this.unknownValues;
        return i8 + (z8 ? 1 : z8);
    }

    public final boolean noContextTakeover(boolean z5) {
        return z5 ? this.clientNoContextTakeover : this.serverNoContextTakeover;
    }

    public String toString() {
        return "WebSocketExtensions(perMessageDeflate=" + this.perMessageDeflate + ", clientMaxWindowBits=" + this.clientMaxWindowBits + ", clientNoContextTakeover=" + this.clientNoContextTakeover + ", serverMaxWindowBits=" + this.serverMaxWindowBits + ", serverNoContextTakeover=" + this.serverNoContextTakeover + ", unknownValues=" + this.unknownValues + ')';
    }

    public WebSocketExtensions(boolean z5, Integer num, boolean z6, Integer num2, boolean z7, boolean z8) {
        this.perMessageDeflate = z5;
        this.clientMaxWindowBits = num;
        this.clientNoContextTakeover = z6;
        this.serverMaxWindowBits = num2;
        this.serverNoContextTakeover = z7;
        this.unknownValues = z8;
    }

    public /* synthetic */ WebSocketExtensions(boolean z5, Integer num, boolean z6, Integer num2, boolean z7, boolean z8, int i6, g gVar) {
        this((i6 & 1) != 0 ? false : z5, (i6 & 2) != 0 ? null : num, (i6 & 4) != 0 ? false : z6, (i6 & 8) == 0 ? num2 : null, (i6 & 16) != 0 ? false : z7, (i6 & 32) != 0 ? false : z8);
    }
}
