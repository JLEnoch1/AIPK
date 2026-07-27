package com.bytedance.sdk.component.j;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public enum v {
    PUBLIC,
    PROTECTED,
    PRIVATE;

    static v j(String str) {
        if (TextUtils.isEmpty(str)) {
            return PUBLIC;
        }
        String lowerCase = str.toLowerCase();
        return TextUtils.equals("protected", lowerCase) ? PROTECTED : TextUtils.equals("private", lowerCase) ? PRIVATE : PUBLIC;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this == PRIVATE ? "private" : this == PROTECTED ? "protected" : "public";
    }
}
