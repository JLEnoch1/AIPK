package com.bytedance.j.xt.ae;

import android.content.Context;
import com.bytedance.j.xt.tl;
import com.bytedance.j.xt.tl.g;
import com.bytedance.j.xt.up.ae;

/* JADX INFO: loaded from: classes2.dex */
public final class r implements Runnable {
    private Context j;

    private r(Context context) {
        this.j = context;
    }

    public static void j(Context context, int i) {
        try {
            if (!tl.j().r().equals(context.getPackageName())) {
                return;
            }
        } catch (Exception unused) {
        }
        ae.xt().postDelayed(new r(context), i);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            new com.bytedance.j.xt.up.cw(this.j).j(g.xt(this.j));
        } finally {
            try {
            } finally {
            }
        }
    }

    public static void j(Context context) {
        j(context, 0);
    }
}
