package com.mob.tools;

import com.mob.commons.z;
import com.mob.tools.proguard.PublicMemberKeeper;
import com.mob.tools.utils.i;
import java.util.ArrayList;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class MDP implements PublicMemberKeeper {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Object f13725a = new Object();

    public static Object get(String str, ArrayList<Object> arrayList) {
        return get(str, arrayList, false, 0);
    }

    private static Object a(String str, BlockingQueue blockingQueue) throws InterruptedException {
        return blockingQueue.poll(("gia".equals(str) || "gal".equals(str) || "gsl".equals(str) || "giafce".equals(str)) ? 30000 : "glctn".equals(str) ? 60000 : 3000, TimeUnit.MILLISECONDS);
    }

    public static Object get(String str, ArrayList<Object> arrayList, int i) {
        return get(str, arrayList, false, i);
    }

    public static Object get(String str, ArrayList<Object> arrayList, boolean z) {
        return get(str, arrayList, z, 0);
    }

    public static Object get(final String str, final ArrayList<Object> arrayList, boolean z, int i) {
        Object objPoll;
        if (z) {
            return com.mob.tools.c.a.a(str, arrayList);
        }
        final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        z.e.execute(new i() { // from class: com.mob.tools.MDP.1
            @Override // com.mob.tools.utils.i
            public void a() {
                Object objA = com.mob.tools.c.a.a(str, arrayList);
                if (objA == null) {
                    objA = MDP.f13725a;
                }
                linkedBlockingQueue.offer(objA);
            }
        });
        try {
            if (i <= 0) {
                objPoll = a(str, linkedBlockingQueue);
            } else {
                objPoll = linkedBlockingQueue.poll(i, TimeUnit.MILLISECONDS);
            }
            if (objPoll == f13725a) {
                return null;
            }
            return objPoll;
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
            return null;
        }
    }
}
