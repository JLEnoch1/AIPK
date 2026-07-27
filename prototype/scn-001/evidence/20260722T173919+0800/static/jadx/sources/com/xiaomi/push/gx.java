package com.xiaomi.push;

import android.content.Context;
import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.xiaomi.push.bi;
import com.xiaomi.push.jh;
import com.xiaomi.push.service.XMPushService;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes5.dex */
public class gx {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f19551a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f604a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private gw f606a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f607a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f608a = false;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private bi f605a = bi.a();

    static class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final gx f19552a = new gx();
    }

    private ex a(bi.a aVar) {
        if (aVar.f296a == 0) {
            Object obj = aVar.f297a;
            if (obj instanceof ex) {
                return (ex) obj;
            }
            return null;
        }
        ex exVarM503a = m503a();
        exVarM503a.a(ew.CHANNEL_STATS_COUNTER.a());
        exVarM503a.c(aVar.f296a);
        exVarM503a.c(aVar.f298a);
        return exVarM503a;
    }

    private ey a(int i) {
        ArrayList arrayList = new ArrayList();
        ey eyVar = new ey(this.f607a, arrayList);
        if (!bg.e(this.f606a.f601a)) {
            eyVar.a(i.m(this.f606a.f601a));
        }
        jj jjVar = new jj(i);
        jb jbVarA = new jh.a().a(jjVar);
        try {
            eyVar.b(jbVarA);
        } catch (iv unused) {
        }
        LinkedList<bi.a> linkedListM258a = this.f605a.m258a();
        while (linkedListM258a.size() > 0) {
            try {
                ex exVarA = a(linkedListM258a.getLast());
                if (exVarA != null) {
                    exVarA.b(jbVarA);
                }
                if (jjVar.a_() > i) {
                    break;
                }
                if (exVarA != null) {
                    arrayList.add(exVarA);
                }
                linkedListM258a.removeLast();
            } catch (iv | NoSuchElementException unused2) {
            }
        }
        return eyVar;
    }

    public static gw a() {
        gw gwVar;
        gx gxVar = a.f19552a;
        synchronized (gxVar) {
            gwVar = gxVar.f606a;
        }
        return gwVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static gx m501a() {
        return a.f19552a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private void m502a() {
        if (!this.f608a || System.currentTimeMillis() - this.f604a <= this.f19551a) {
            return;
        }
        this.f608a = false;
        this.f604a = 0L;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    synchronized ex m503a() {
        ex exVar;
        exVar = new ex();
        exVar.a(bg.m251a((Context) this.f606a.f601a));
        exVar.f487a = (byte) 0;
        exVar.f491b = 1;
        exVar.d((int) (System.currentTimeMillis() / 1000));
        return exVar;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    synchronized ey m504a() {
        ey eyVarA;
        if (b()) {
            eyVarA = a(!bg.e(this.f606a.f601a) ? MediaPlayer.MEDIA_PLAYER_OPTION_SET_FORCE_RENDER_MS_GAPS : 750);
        } else {
            eyVarA = null;
        }
        return eyVarA;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m505a(int i) {
        if (i > 0) {
            int i2 = i * 1000;
            if (i2 > 604800000) {
                i2 = 604800000;
            }
            if (this.f19551a == i2 && this.f608a) {
                return;
            }
            this.f608a = true;
            this.f604a = System.currentTimeMillis();
            this.f19551a = i2;
            com.xiaomi.channel.commonutils.logger.b.c("enable dot duration = " + i2 + " start = " + this.f604a);
        }
    }

    synchronized void a(ex exVar) {
        this.f605a.a(exVar);
    }

    public synchronized void a(XMPushService xMPushService) {
        this.f606a = new gw(xMPushService);
        this.f607a = "";
        com.xiaomi.push.service.bi.a().a(new gy(this));
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m506a() {
        return this.f608a;
    }

    boolean b() {
        m502a();
        return this.f608a && this.f605a.m257a() > 0;
    }
}
