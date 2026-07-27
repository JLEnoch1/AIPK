package com.bytedance.sdk.component.qv.up.j.j;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes2.dex */
public class cw implements com.bytedance.sdk.component.qv.up.j.j {
    @Override // com.bytedance.sdk.component.qv.up.j.j
    public Object j(Class cls, String str) {
        if (TextUtils.isEmpty(str)) {
            return ' ';
        }
        return Character.valueOf(str.charAt(0));
    }
}
