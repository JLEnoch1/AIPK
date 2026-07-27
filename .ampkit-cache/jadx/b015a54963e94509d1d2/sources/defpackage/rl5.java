package defpackage;

import android.content.pm.PackageInfo;
import com.ss.android.socialbase.downloader.ae.cw;
import com.ss.android.socialbase.downloader.r.ws;
import com.ss.android.socialbase.downloader.up.j;

/* JADX INFO: loaded from: classes5.dex */
public class rl5 implements ws {
    @Override // com.ss.android.socialbase.downloader.r.ws
    public void j(cw cwVar) throws j {
        PackageInfo packageInfoL = wy4.l(ij5.getContext(), cwVar, cwVar.qv(), cwVar.tl());
        if (packageInfoL != null) {
            cwVar.tl(packageInfoL.versionCode);
        }
    }

    @Override // com.ss.android.socialbase.downloader.r.ws
    public boolean xt(cw cwVar) {
        return cwVar != null && ui5.y() && cwVar.ij() == null;
    }
}
