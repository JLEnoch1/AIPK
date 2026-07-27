package com.sun.jna.win32;

import com.sun.jna.Library;
import java.util.HashMap;

/* JADX INFO: loaded from: classes5.dex */
final class W32APIOptions$1 extends HashMap<String, Object> {
    private static final long serialVersionUID = 1;

    W32APIOptions$1() {
        put(Library.OPTION_TYPE_MAPPER, b.UNICODE);
        put(Library.OPTION_FUNCTION_MAPPER, a.UNICODE);
    }
}
