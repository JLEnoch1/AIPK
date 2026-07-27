package com.baidu.mapapi.map;

import android.util.Log;
import com.baidu.mapapi.common.Logger;
import com.icinfo.hxcertcore.hxJSBridge.HXBridgeUtil;
import java.util.HashMap;
import java.util.HashSet;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes.dex */
public final class TileOverlay {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String f4861a = "TileOverlay";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static int f4862b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    BaiduMap f4863c;
    private TileProvider g;
    private HashMap<String, Tile> e = new HashMap<>();
    private HashSet<String> f = new HashSet<>();
    private ExecutorService d = Executors.newFixedThreadPool(1);

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f4864a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f4865b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ int f4866c;
        final /* synthetic */ String d;

        a(int i, int i2, int i3, String str) {
            this.f4864a = i;
            this.f4865b = i2;
            this.f4866c = i3;
            this.d = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            Tile tile = ((FileTileProvider) TileOverlay.this.g).getTile(this.f4864a, this.f4865b, this.f4866c);
            if (tile == null) {
                Log.e(TileOverlay.f4861a, "FileTile pic is null");
            } else if (tile.width == 256 && tile.height == 256) {
                TileOverlay.this.a(this.f4864a + HXBridgeUtil.UNDERLINE_STR + this.f4865b + HXBridgeUtil.UNDERLINE_STR + this.f4866c, tile);
            } else {
                Log.e(TileOverlay.f4861a, "FileTile pic must be 256 * 256");
            }
            TileOverlay.this.f.remove(this.d);
        }
    }

    public TileOverlay(BaiduMap baiduMap, TileProvider tileProvider) {
        this.f4863c = baiduMap;
        this.g = tileProvider;
    }

    private synchronized boolean c(String str) {
        return this.f.contains(str);
    }

    public boolean clearTileCache() {
        BaiduMap baiduMap = this.f4863c;
        if (baiduMap == null) {
            return false;
        }
        return baiduMap.a();
    }

    public void removeTileOverlay() {
        BaiduMap baiduMap = this.f4863c;
        if (baiduMap == null) {
            return;
        }
        baiduMap.a(this);
    }

    private synchronized Tile b(String str) {
        if (!this.e.containsKey(str)) {
            return null;
        }
        Tile tile = this.e.get(str);
        this.e.remove(str);
        return tile;
    }

    void c() {
        this.d.shutdownNow();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(String str, Tile tile) {
        this.e.put(str, tile);
    }

    private synchronized void a(String str) {
        this.f.add(str);
    }

    synchronized void b() {
        Logger.logE(f4861a, "clearTaskSet");
        this.f.clear();
        this.e.clear();
    }

    Tile a(int i, int i2, int i3) {
        String str = i + HXBridgeUtil.UNDERLINE_STR + i2 + HXBridgeUtil.UNDERLINE_STR + i3;
        Tile tileB = b(str);
        if (tileB != null) {
            return tileB;
        }
        BaiduMap baiduMap = this.f4863c;
        if (baiduMap != null && f4862b == 0) {
            WinRound winRound = baiduMap.getMapStatus().f4750c.j;
            f4862b = (((winRound.right - winRound.left) / 256) + 2) * (((winRound.bottom - winRound.top) / 256) + 2);
        }
        if (this.e.size() > f4862b) {
            b();
        }
        if (c(str) || this.d.isShutdown()) {
            return null;
        }
        try {
            a(str);
            this.d.execute(new a(i, i2, i3, str));
            return null;
        } catch (RejectedExecutionException unused) {
            Log.e(f4861a, "ThreadPool excepiton");
            return null;
        } catch (Exception unused2) {
            Log.e(f4861a, "fileDir is not legal");
            return null;
        }
    }
}
