package com.bytedance.msdk.cw.m.j;

import android.text.TextUtils;
import com.bytedance.msdk.core.oq.oq;
import com.bytedance.msdk.cw.tl.m;
import com.bytedance.msdk.j.up.cw;
import com.bytedance.msdk.tl.p;
import com.bytedance.sdk.openadsdk.mediation.MediationConstant;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes2.dex */
public class j {
    private List<Integer> qv;
    private AtomicInteger cw = new AtomicInteger(-1);
    private AtomicBoolean r = new AtomicBoolean();
    public final Map<Integer, Boolean> j = new HashMap();
    public final Map<Integer, Boolean> xt = new HashMap();
    private final Map<Integer, AtomicInteger> up = new HashMap();
    private final AtomicInteger m = new AtomicInteger();
    private final AtomicInteger ae = new AtomicInteger();
    private final AtomicInteger tl = new AtomicInteger();
    private final List<String> g = new CopyOnWriteArrayList();
    private final AtomicInteger oq = new AtomicInteger(-1000);

    public synchronized boolean ae() {
        AtomicInteger atomicInteger = this.up.get(0);
        if (atomicInteger != null) {
            if (atomicInteger.get() != 0) {
                return false;
            }
        }
        return true;
    }

    public synchronized boolean cw() {
        return xt() > 0;
    }

    public synchronized boolean g() {
        return this.ae.get() == 0;
    }

    public List<Integer> j() {
        return this.qv;
    }

    public synchronized boolean m() {
        AtomicInteger atomicInteger = this.up.get(-100);
        if (atomicInteger != null) {
            if (atomicInteger.get() != 0) {
                return false;
            }
        }
        return true;
    }

    public synchronized boolean oq() {
        return this.tl.get() == 0;
    }

    public synchronized int qv() {
        return this.oq.get();
    }

    public synchronized void r(int i) {
        this.xt.put(Integer.valueOf(i), Boolean.TRUE);
    }

    public synchronized boolean tl() {
        return this.m.get() == 0;
    }

    public synchronized boolean up(int i) {
        Boolean bool = this.xt.get(Integer.valueOf(i));
        if (bool != null) {
            if (bool.booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public synchronized void vl() {
        this.cw.set(-1);
        this.r.set(false);
        this.j.clear();
        this.xt.clear();
        this.up.clear();
        this.m.set(0);
        this.g.clear();
        this.oq.set(-1000);
    }

    public synchronized int xt() {
        return this.cw.get();
    }

    public synchronized boolean cw(int i) {
        Boolean bool = this.j.get(Integer.valueOf(i));
        if (bool != null) {
            if (bool.booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public synchronized void g(int i) {
        this.tl.set(i);
    }

    public void j(List<Integer> list) {
        this.qv = list;
    }

    public synchronized void tl(int i) {
        this.ae.set(i);
    }

    public synchronized void xt(int i) {
        if (this.oq.get() < i) {
            this.oq.set(i);
        }
        this.j.put(Integer.valueOf(i), Boolean.TRUE);
    }

    public synchronized void j(int i) {
        this.cw.set(i);
    }

    public synchronized void r() {
        this.r.set(true);
    }

    public synchronized void ae(int i) {
        this.m.set(i);
    }

    public synchronized void j(int i, int i2) {
        this.up.put(Integer.valueOf(i), new AtomicInteger(i2));
    }

    public synchronized int m(int i) {
        AtomicInteger atomicInteger = this.up.get(Integer.valueOf(i));
        if (atomicInteger == null) {
            return 0;
        }
        return atomicInteger.get();
    }

    public synchronized boolean up() {
        return this.r.get();
    }

    public synchronized void j(int i, String str) {
        AtomicInteger atomicInteger = this.up.get(Integer.valueOf(i));
        if (atomicInteger != null && atomicInteger.get() != 0) {
            atomicInteger.decrementAndGet();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.g.add(str);
        if (i < -100 && this.ae.get() != 0) {
            this.ae.decrementAndGet();
        }
        if (i > 0 && this.tl.get() != 0) {
            this.tl.decrementAndGet();
        }
        if (this.m.get() != 0) {
            this.m.decrementAndGet();
        } else {
            cw.r(MediationConstant.TAG, "decrementTotalWaterFall--waterfall数量减少一个 ---不用再减了不然就变成-1了");
        }
    }

    public synchronized void j(List<oq> list, List<oq> list2, List<oq> list3) {
        int size;
        if (list != null) {
            if (list.size() != 0) {
                List<oq> listXt = m.xt(list);
                int i = 0;
                if (p.j(listXt)) {
                    size = 0;
                } else {
                    size = listXt.size();
                    for (oq oqVar : listXt) {
                        Iterator<String> it = this.g.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                String next = it.next();
                                if (!TextUtils.isEmpty(next) && oqVar != null && next.equals(oqVar.w())) {
                                    size--;
                                    break;
                                }
                            }
                        }
                    }
                }
                if (size < 0) {
                    size = 0;
                }
                this.tl.set(size);
                int size2 = list.size();
                if (list2 != null) {
                    size2 += list2.size();
                }
                if (list3 != null) {
                    size2 += list3.size();
                }
                for (oq oqVar2 : list) {
                    Iterator<String> it2 = this.g.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            String next2 = it2.next();
                            if (!TextUtils.isEmpty(next2) && oqVar2 != null && next2.equals(oqVar2.w())) {
                                size2--;
                                break;
                            }
                        }
                    }
                }
                if (!p.j(list2)) {
                    for (oq oqVar3 : list2) {
                        Iterator<String> it3 = this.g.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                String next3 = it3.next();
                                if (!TextUtils.isEmpty(next3) && oqVar3 != null && next3.equals(oqVar3.w())) {
                                    size2--;
                                    break;
                                }
                            }
                        }
                    }
                }
                if (!p.j(list3)) {
                    for (oq oqVar4 : list3) {
                        Iterator<String> it4 = this.g.iterator();
                        while (true) {
                            if (it4.hasNext()) {
                                String next4 = it4.next();
                                if (!TextUtils.isEmpty(next4) && oqVar4 != null && next4.equals(oqVar4.w())) {
                                    size2--;
                                    break;
                                }
                            }
                        }
                    }
                }
                if (size2 >= 0) {
                    i = size2;
                }
                this.m.set(i);
            }
        }
    }
}
