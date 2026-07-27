package com.secret.prettyhezi.Video;

import android.content.Intent;
import android.os.Bundle;
import com.secret.prettyhezi.MainApplication;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Yclh4J3zF;

/* JADX INFO: loaded from: classes.dex */
public class RgO4o3I0L extends DDnZkFhT {
    public static void A1(Yclh4J3zF yclh4J3zF, String str, int i6, long j6, long j7) {
        if (DDnZkFhT.d1(yclh4J3zF, str, i6, j6) && !str.startsWith(MainApplication.f6868r.getFilesDir().getAbsolutePath())) {
            yclh4J3zF.z(yclh4J3zF.t0(R.string.DownloadingHint));
            return;
        }
        Intent intent = new Intent();
        intent.setClass(yclh4J3zF, RgO4o3I0L.class);
        Bundle bundle = new Bundle();
        bundle.putString("url", str);
        bundle.putLong("id", j6);
        bundle.putInt("type", i6);
        bundle.putLong("pos", j7);
        intent.putExtras(bundle);
        yclh4J3zF.startActivity(intent);
    }
}
