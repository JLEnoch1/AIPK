package com.bytedance.pangle.activity;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Keep;
import com.bytedance.pangle.Zeus;
import java.lang.ref.WeakReference;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class IntentUtils {
    static HashMap<Long, WeakReference<Bundle>> j = new HashMap<>();

    public static void j(Intent intent, String str) {
        long longExtra = intent.getLongExtra("pangle_use_memory", 0L);
        if (Zeus.getPlugin(str).mUseMemoryForActivityIntent && longExtra == 0) {
            longExtra = System.currentTimeMillis();
        }
        if (longExtra != 0) {
            Bundle extras = intent.getExtras();
            intent.replaceExtras((Bundle) null);
            j(longExtra, extras);
            intent.putExtra("pangle_use_memory", longExtra);
        }
    }

    @Keep
    public static void setUseMemory(Intent intent) {
        intent.putExtra("pangle_use_memory", System.currentTimeMillis());
    }

    private static void j(long j2, Bundle bundle) {
        j.put(Long.valueOf(j2), new WeakReference<>(bundle));
    }

    public static void j(Intent intent) {
        Bundle bundleJ;
        long longExtra = intent.getLongExtra("pangle_use_memory", 0L);
        if (longExtra == 0 || (bundleJ = j(longExtra)) == null) {
            return;
        }
        intent.putExtras(bundleJ);
    }

    private static Bundle j(long j2) {
        WeakReference<Bundle> weakReferenceRemove = j.remove(Long.valueOf(j2));
        if (weakReferenceRemove != null) {
            return weakReferenceRemove.get();
        }
        return null;
    }
}
