package anetwork.channel.cache;

import anet.channel.util.ALog;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: loaded from: classes.dex */
public class CacheManager {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static List<a> f1794a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final ReentrantReadWriteLock f1795b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final ReentrantReadWriteLock.ReadLock f1796c;
    private static final ReentrantReadWriteLock.WriteLock d;

    private static class a implements Comparable<a> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final Cache f1797a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final CachePrediction f1798b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f1799c;

        a(Cache cache, CachePrediction cachePrediction, int i) {
            this.f1797a = cache;
            this.f1798b = cachePrediction;
            this.f1799c = i;
        }

        @Override // java.lang.Comparable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(a aVar) {
            return this.f1799c - aVar.f1799c;
        }
    }

    static {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        f1795b = reentrantReadWriteLock;
        f1796c = reentrantReadWriteLock.readLock();
        d = reentrantReadWriteLock.writeLock();
    }

    public static void addCache(Cache cache, CachePrediction cachePrediction, int i) {
        try {
            if (cache == null) {
                throw new IllegalArgumentException("cache is null");
            }
            if (cachePrediction == null) {
                throw new IllegalArgumentException("prediction is null");
            }
            ReentrantReadWriteLock.WriteLock writeLock = d;
            writeLock.lock();
            f1794a.add(new a(cache, cachePrediction, i));
            Collections.sort(f1794a);
            writeLock.unlock();
        } catch (Throwable th) {
            d.unlock();
            throw th;
        }
    }

    public static void clearAllCache() {
        ALog.w("anet.CacheManager", "clearAllCache", null, new Object[0]);
        Iterator<a> it = f1794a.iterator();
        while (it.hasNext()) {
            try {
                it.next().f1797a.clear();
            } catch (Exception unused) {
            }
        }
    }

    public static Cache getCache(String str, Map<String, String> map) {
        try {
            f1796c.lock();
            for (a aVar : f1794a) {
                if (aVar.f1798b.handleCache(str, map)) {
                    return aVar.f1797a;
                }
            }
            f1796c.unlock();
            return null;
        } finally {
            f1796c.unlock();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x001b, code lost:
    
        r0.remove();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void removeCache(Cache cache) {
        try {
            d.lock();
            ListIterator<a> listIterator = f1794a.listIterator();
            while (true) {
                if (!listIterator.hasNext()) {
                    break;
                } else if (listIterator.next().f1797a == cache) {
                    break;
                }
            }
        } finally {
            d.unlock();
        }
    }
}
