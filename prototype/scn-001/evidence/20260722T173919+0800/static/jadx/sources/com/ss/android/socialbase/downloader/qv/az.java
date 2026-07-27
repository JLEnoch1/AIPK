package com.ss.android.socialbase.downloader.qv;

import androidx.annotation.NonNull;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public class az {
    public static long j(@NonNull List<g> list) {
        int size = list.size();
        long jUp = 0;
        for (int i = 0; i < size; i++) {
            g gVar = list.get(i);
            if (gVar.cw() > jUp) {
                break;
            }
            if (gVar.up() > jUp) {
                jUp = gVar.up();
            }
        }
        return jUp;
    }

    public static long xt(@NonNull List<g> list) {
        long jCw;
        long jR;
        long j = 0;
        loop0: while (true) {
            jCw = -1;
            jR = -1;
            for (g gVar : list) {
                if (jCw == -1) {
                    if (gVar.j() > 0) {
                        jCw = gVar.cw();
                        jR = gVar.r();
                    }
                } else if (gVar.cw() > jR) {
                    j += jR - jCw;
                    if (gVar.j() > 0) {
                        jCw = gVar.cw();
                        jR = gVar.r();
                    }
                } else if (gVar.r() > jR) {
                    jR = gVar.r();
                }
            }
        }
        return (jCw < 0 || jR <= jCw) ? j : j + (jR - jCw);
    }
}
