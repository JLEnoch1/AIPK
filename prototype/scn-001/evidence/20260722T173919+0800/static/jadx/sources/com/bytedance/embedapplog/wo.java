package com.bytedance.embedapplog;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import androidx.annotation.AnyThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public final class wo {
    private static wf<wi> j = new wf<wi>() { // from class: com.bytedance.embedapplog.wo.1
        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.bytedance.embedapplog.wf
        /* JADX INFO: renamed from: cw, reason: merged with bridge method [inline-methods] */
        public wi j(Object... objArr) {
            return new wi((Context) objArr[0]);
        }
    };

    @AnyThread
    public static void j(@NonNull Context context) {
        j.xt(context).xt();
    }

    @WorkerThread
    public static String j(SharedPreferences sharedPreferences) {
        SystemClock.elapsedRealtime();
        return ik.j(sharedPreferences);
    }

    @Nullable
    @WorkerThread
    public static Map<String, String> j(@NonNull Context context, @NonNull SharedPreferences sharedPreferences) {
        SystemClock.elapsedRealtime();
        wi wiVarXt = j.xt(context);
        return wiVarXt.j(wiVarXt.j() instanceof qe ? 200 : 100);
    }

    @Nullable
    @AnyThread
    public static String j(@Nullable JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optString("id", null);
        }
        return null;
    }

    @AnyThread
    public static void j(@Nullable up upVar) {
        wi.j(upVar);
    }
}
