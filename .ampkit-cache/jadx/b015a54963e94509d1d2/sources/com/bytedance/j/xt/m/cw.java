package com.bytedance.j.xt.m;

import android.content.Context;
import android.os.Handler;
import com.bytedance.j.xt.tl.oq;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class cw {
    private List<j> j;

    private cw(Handler handler, Context context) {
        ArrayList arrayList = new ArrayList(3);
        this.j = arrayList;
        arrayList.add(new xt(handler, 0L, 15000L));
    }

    public static cw j(Handler handler, Context context) {
        return new cw(handler, context);
    }

    public void j() {
        oq.j("[ScheduleTaskManager] execute, task size=" + this.j.size());
        Iterator<j> it = this.j.iterator();
        while (it.hasNext()) {
            try {
                it.next().j();
            } catch (Throwable unused) {
            }
        }
    }
}
