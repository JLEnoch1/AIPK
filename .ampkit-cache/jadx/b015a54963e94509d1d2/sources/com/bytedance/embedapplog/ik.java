package com.bytedance.embedapplog;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
final class ik {
    private static wf<String> j = new wf<String>() { // from class: com.bytedance.embedapplog.ik.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.bytedance.embedapplog.wf
        /* JADX INFO: renamed from: cw, reason: merged with bridge method [inline-methods] */
        public String j(Object... objArr) {
            SharedPreferences sharedPreferences = (SharedPreferences) objArr[0];
            String string = sharedPreferences.getString("cdid", "");
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
            String string2 = UUID.randomUUID().toString();
            sharedPreferences.edit().putString("cdid", string2).apply();
            return string2;
        }
    };

    static String j(SharedPreferences sharedPreferences) {
        return j.xt(sharedPreferences);
    }
}
