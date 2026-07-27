package com.bytedance.sdk.component.oq;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes2.dex */
public class ae extends m {
    public static j xt;
    public static final int j = Runtime.getRuntime().availableProcessors();
    public static boolean cw = true;
    public static int r = 120;

    public static void cw(g gVar) {
        xt().execute(gVar);
    }

    public static void j(g gVar) {
        gVar.setPriority(10);
        qv.xt.oq().execute(gVar);
    }

    public static void r(g gVar) {
        qv.xt.jy().execute(gVar);
    }

    public static boolean up() {
        return cw;
    }

    public static void xt(g gVar) {
        j().execute(gVar);
    }

    public static ExecutorService cw() {
        return j();
    }

    public static ScheduledExecutorService r() {
        return qv.xt.vl();
    }

    public static void up(g gVar) {
        qv.xt.oq().execute(gVar);
    }

    public static ThreadPoolExecutor xt() {
        return qv.xt.g();
    }

    public static ExecutorService j() {
        return qv.xt.jy();
    }

    public static void xt(g gVar, int i) {
        gVar.setPriority(i);
        qv.xt.jy().execute(gVar);
    }

    public static void j(g gVar, int i) {
        gVar.setPriority(i);
        qv.xt.jy().execute(gVar);
    }

    public static void j(boolean z) {
        cw = z;
    }

    public static void j(j jVar) {
        xt = jVar;
    }

    public static void j(int i) {
        r = i;
    }
}
