package com.mob.commons.a;

import android.text.TextUtils;
import com.mob.commons.ab;
import com.mob.commons.v;
import com.mob.tools.MobLog;
import com.mob.tools.utils.Data;
import com.mob.tools.utils.k;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes4.dex */
public class o extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile long f13298c;
    private volatile AtomicInteger d;

    public o() {
        super(com.mob.commons.l.a("002?hi(i"), 0L, com.mob.commons.l.a("004.hiNiThkfl"), 300L, c.a(com.mob.commons.l.a("002?hi(i"), (Long) 0L));
        this.f13298c = 0L;
        this.d = new AtomicInteger(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        this.f13298c = System.currentTimeMillis();
        v.a(new com.mob.tools.utils.e<ArrayList<HashMap<String, Object>>>() { // from class: com.mob.commons.a.o.2
            @Override // com.mob.tools.utils.e
            public void a(ArrayList<HashMap<String, Object>> arrayList) {
                if (arrayList != null) {
                    try {
                        if (arrayList.isEmpty()) {
                            return;
                        }
                        ArrayList arrayList2 = new ArrayList();
                        Iterator<HashMap<String, Object>> it = arrayList.iterator();
                        while (it.hasNext()) {
                            Object obj = it.next().get(com.mob.commons.l.a("005Xhlgngngghn"));
                            if (obj != null) {
                                arrayList2.add(String.valueOf(obj));
                            }
                        }
                        Collections.sort(arrayList2);
                        String strMD5 = Data.MD5(TextUtils.join("", arrayList2));
                        ab abVarA = ab.a();
                        String str = ab.j;
                        String strB = abVarA.b(str, (String) null);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        ab abVarA2 = ab.a();
                        String str2 = ab.k;
                        long jB = abVarA2.b(str2, 0L);
                        long jIntValue = ((Integer) o.this.a(com.mob.commons.l.a("005-hi=iTgl*fl"), 7200)).intValue() * 1000;
                        if (strB == null || !strB.equals(strMD5) || jCurrentTimeMillis - jIntValue >= jB) {
                            o.this.a(0L, "WLMT", (Object) arrayList, true);
                            ab.a().a(str, strMD5);
                            ab.a().a(str2, jCurrentTimeMillis);
                        }
                    } catch (Throwable th) {
                        MobLog.getInstance().w(th);
                    }
                }
            }
        });
    }

    @Override // com.mob.commons.a.c
    protected void a() {
        Object obj = this.f13252b;
        if (obj != null && (obj instanceof Boolean) && ((Boolean) obj).booleanValue()) {
            this.d.set(0);
        }
        m();
    }

    @Override // com.mob.commons.a.c
    protected void c() {
        com.mob.tools.utils.k.a().a(getClass().getName(), new k.a() { // from class: com.mob.commons.a.o.1
            @Override // com.mob.tools.utils.k.a
            public void a() {
                if (o.this.e()) {
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis() - o.this.f13298c;
                        long jIntValue = ((Integer) com.mob.commons.b.a("wsct", 300)).intValue() * 1000;
                        if (jCurrentTimeMillis >= jIntValue) {
                            o.this.m();
                        } else if (o.this.d.get() == 0) {
                            o.this.d.getAndSet(1);
                            o oVar = new o();
                            oVar.a(Boolean.TRUE).a(true);
                            d.a().a(oVar, (jIntValue - jCurrentTimeMillis) / 1000, 0);
                        }
                    } catch (Throwable th) {
                        MobLog.getInstance().d(th);
                    }
                }
            }
        });
    }
}
