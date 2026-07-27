package com.bytedance.sdk.component.oq.xt;

import com.bytedance.sdk.component.oq.xt.cw;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes2.dex */
public class r<T extends cw> {
    private int j;
    private BlockingQueue<T> xt = new LinkedBlockingQueue();

    private r(int i) {
        this.j = i;
    }

    public static r j(int i) {
        return new r(i);
    }

    public T j() {
        return this.xt.poll();
    }

    public boolean j(T t) {
        if (t == null) {
            return false;
        }
        t.j();
        if (this.xt.size() >= this.j) {
            return false;
        }
        return this.xt.offer(t);
    }
}
