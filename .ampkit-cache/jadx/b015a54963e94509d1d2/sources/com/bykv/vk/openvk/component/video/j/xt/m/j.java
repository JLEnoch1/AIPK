package com.bykv.vk.openvk.component.video.j.xt.m;

import android.text.TextUtils;
import com.bykv.vk.openvk.component.video.api.m.cw;
import com.bykv.vk.openvk.component.video.j.xt.m;
import com.bykv.vk.openvk.component.video.j.xt.r;
import com.bykv.vk.openvk.component.video.j.xt.up;
import com.bytedance.sdk.component.utils.vl;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    public static final boolean j = cw.xt();
    private C0189j cw;
    private HashMap<String, Boolean> xt;

    private static class xt {
        private static final j j = new j();
    }

    private static com.bykv.vk.openvk.component.video.j.xt.j.cw cw() {
        com.bykv.vk.openvk.component.video.j.xt.j.cw cwVar;
        File file = new File(com.bytedance.sdk.openadsdk.api.plugin.xt.xt(com.bykv.vk.openvk.component.video.api.cw.getContext()), "proxy_cache");
        if (!file.exists()) {
            file.mkdirs();
        }
        com.bykv.vk.openvk.component.video.j.xt.j.cw cwVar2 = null;
        try {
            cwVar = new com.bykv.vk.openvk.component.video.j.xt.j.cw(file);
        } catch (IOException e) {
            e = e;
        }
        try {
            cwVar.j(104857600L);
            return cwVar;
        } catch (IOException e2) {
            e = e2;
            cwVar2 = cwVar;
            vl.j(e);
            return cwVar2;
        }
    }

    public static j j() {
        return xt.j;
    }

    public boolean xt() {
        if (this.cw != null) {
            return true;
        }
        com.bykv.vk.openvk.component.video.j.xt.j.cw cwVarCw = cw();
        if (cwVarCw == null) {
            return false;
        }
        up.j(true);
        up.xt(true);
        up.j(1);
        m.j().r();
        try {
            C0189j c0189j = new C0189j();
            this.cw = c0189j;
            c0189j.setName("csj_video_cache_preloader");
            this.cw.start();
            up.j(cwVarCw, com.bykv.vk.openvk.component.video.api.cw.getContext());
            r.cw();
            r.cw().j(10485759);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    private j() {
        this.xt = new HashMap<>();
        xt();
    }

    public boolean j(com.bykv.vk.openvk.component.video.api.cw.r rVar) {
        if (!xt()) {
            return false;
        }
        this.cw.j(rVar);
        return true;
    }

    /* JADX INFO: renamed from: com.bykv.vk.openvk.component.video.j.xt.m.j$j, reason: collision with other inner class name */
    class C0189j extends com.bytedance.sdk.component.oq.r.cw {
        private boolean cw;
        private final Queue<C0190j> r;
        private Queue<C0190j> up;
        private Queue<C0190j> xt;

        /* JADX INFO: renamed from: com.bykv.vk.openvk.component.video.j.xt.m.j$j$j, reason: collision with other inner class name */
        private class C0190j {
            public String[] cw;
            public int j;
            public com.bykv.vk.openvk.component.video.api.cw.r m;
            public int r;
            public String up;
            public String xt;

            public C0190j() {
            }
        }

        public C0189j() {
            super("VideoCachePreloader$PreLoadThread");
            this.r = new ArrayBlockingQueue(10);
            this.xt = new LinkedBlockingQueue();
            this.cw = true;
            this.up = new LinkedBlockingQueue();
        }

        private void cw(C0190j c0190j) {
            if (c0190j == null) {
                return;
            }
            this.xt.offer(c0190j);
            notify();
        }

        private C0190j j(int i, com.bykv.vk.openvk.component.video.api.cw.r rVar) {
            this.r.size();
            C0190j c0190jPoll = this.r.poll();
            if (c0190jPoll == null) {
                c0190jPoll = new C0190j();
            }
            c0190jPoll.j = i;
            c0190jPoll.m = rVar;
            return c0190jPoll;
        }

        private synchronized void xt(C0190j c0190j) {
            this.up.add(c0190j);
            notify();
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            while (this.cw) {
                synchronized (this) {
                    if (!this.up.isEmpty()) {
                        j();
                    }
                    while (!this.xt.isEmpty()) {
                        C0190j c0190jPoll = this.xt.poll();
                        if (c0190jPoll != null) {
                            int i = c0190jPoll.j;
                            if (i == 0) {
                                String[] strArr = c0190jPoll.cw;
                                if (strArr != null && strArr.length > 0) {
                                    ArrayList arrayList = new ArrayList();
                                    for (String str : c0190jPoll.cw) {
                                        if (com.bykv.vk.openvk.component.video.j.cw.j.j(str)) {
                                            arrayList.add(str);
                                        }
                                    }
                                    r.cw().j(false, !TextUtils.isEmpty(c0190jPoll.up), c0190jPoll.r, c0190jPoll.xt, (String[]) arrayList.toArray(new String[arrayList.size()]));
                                }
                            } else if (i == 1) {
                                r.cw().j(c0190jPoll.xt);
                            } else if (i == 2) {
                                r.cw().r();
                            } else if (i == 3) {
                                r.cw().r();
                                if (up.xt() != null) {
                                    up.xt().j();
                                }
                                if (up.j() != null) {
                                    up.j().j();
                                }
                            } else if (i == 4) {
                                r.cw().r();
                                this.cw = false;
                            }
                            j(c0190jPoll);
                        }
                    }
                    try {
                        wait();
                    } catch (InterruptedException e) {
                        vl.j(e);
                    }
                }
            }
        }

        private void j(C0190j c0190j) {
            c0190j.cw = null;
            c0190j.xt = null;
            c0190j.j = -1;
            c0190j.m = null;
            this.r.offer(c0190j);
        }

        private void j() {
            while (true) {
                C0190j c0190jPoll = this.up.poll();
                if (c0190jPoll == null) {
                    return;
                }
                c0190jPoll.xt = c0190jPoll.m.av();
                c0190jPoll.cw = new String[]{c0190jPoll.m.av()};
                int iXt = c0190jPoll.m.xt();
                if (iXt <= 0) {
                    iXt = c0190jPoll.m.m();
                }
                c0190jPoll.r = iXt;
                c0190jPoll.up = c0190jPoll.m.i();
                if (!TextUtils.isEmpty(c0190jPoll.m.i())) {
                    c0190jPoll.xt = c0190jPoll.m.i();
                }
                c0190jPoll.m = null;
                cw(c0190jPoll);
            }
        }

        public void j(com.bykv.vk.openvk.component.video.api.cw.r rVar) {
            xt(j(0, rVar));
        }
    }

    public String xt(com.bykv.vk.openvk.component.video.api.cw.r rVar) {
        if (rVar == null) {
            return null;
        }
        boolean z = !TextUtils.isEmpty(rVar.i());
        return m.j().j(false, z, z ? rVar.i() : rVar.av(), rVar.av());
    }
}
