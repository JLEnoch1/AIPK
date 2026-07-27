package com.mob.commons.a;

import com.mob.commons.ab;
import com.mob.tools.MobLog;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public class a extends c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static volatile long f13248c;
    private static volatile HashMap<Long, Long> d;

    public a() {
        super(com.mob.commons.l.a("002fk"), 0L, com.mob.commons.l.a("005fkEgl:fl"), 900L, 0L);
        if (d == null) {
            f13248c = System.currentTimeMillis();
            d = ab.a().f();
        }
    }

    private void m() {
        try {
            HashMap<String, Object> map = new HashMap<>();
            for (Map.Entry<Long, Long> entry : d.entrySet()) {
                if (entry != null) {
                    map.put(com.mob.commons.l.a("008if!fiGgej2hf1k"), entry.getKey());
                    map.put(com.mob.commons.l.a("008!fefiflZfk]fkfmLg"), entry.getValue());
                }
            }
            a("ARSTAMT", map);
            ab.a().a(ab.f, System.currentTimeMillis());
            if (d != null) {
                d.clear();
            }
            ab.a().a((HashMap<Long, Long>) null);
        } catch (Throwable th) {
            MobLog.getInstance().w(th);
        }
    }

    @Override // com.mob.commons.a.c
    protected void a() {
        if (d == null) {
            d = new HashMap<>();
        }
        for (Map.Entry<Long, Long> entry : d.entrySet()) {
            if (entry != null && entry.getKey().longValue() != f13248c) {
                m();
            }
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - f13248c;
        d.put(Long.valueOf(f13248c), Long.valueOf(jCurrentTimeMillis));
        ab.a().a(d);
        long jB = ab.a().b(ab.f, 0L);
        long jL = l() * 1000;
        if (jCurrentTimeMillis < jL || System.currentTimeMillis() - jB <= jL) {
            return;
        }
        m();
    }

    @Override // com.mob.commons.a.c
    protected void b() {
        long jLongValue = ((Long) a(d(), 0L)).longValue();
        if (jLongValue <= 0 || jLongValue >= 604800) {
            return;
        }
        a(jLongValue);
    }
}
