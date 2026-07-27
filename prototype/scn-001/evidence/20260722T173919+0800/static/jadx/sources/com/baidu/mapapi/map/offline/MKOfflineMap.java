package com.baidu.mapapi.map.offline;

import com.baidu.mapsdkplatform.comapi.map.e;
import com.baidu.mapsdkplatform.comapi.map.j;
import com.baidu.mapsdkplatform.comapi.map.k;
import com.baidu.mapsdkplatform.comapi.map.l;
import com.baidu.mapsdkplatform.comapi.map.m;
import com.baidu.mapsdkplatform.comapi.map.n;
import com.baidu.platform.comapi.logstatistics.SDKLogFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class MKOfflineMap {
    public static final int TYPE_DOWNLOAD_UPDATE = 0;
    public static final int TYPE_NETWORK_ERROR = 2;
    public static final int TYPE_NEW_OFFLINE = 6;
    public static final int TYPE_VER_UPDATE = 4;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private k f4925a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MKOfflineMapListener f4926b;

    class a implements n {
        a() {
        }

        @Override // com.baidu.mapsdkplatform.comapi.map.n
        public void a(int i, int i2) {
            if (i == 4) {
                ArrayList<MKOLUpdateElement> allUpdateInfo = MKOfflineMap.this.getAllUpdateInfo();
                if (allUpdateInfo != null) {
                    for (MKOLUpdateElement mKOLUpdateElement : allUpdateInfo) {
                        if (mKOLUpdateElement.update) {
                            MKOfflineMap.this.f4926b.onGetOfflineMapState(4, mKOLUpdateElement.cityID);
                        }
                    }
                    return;
                }
                return;
            }
            if (i == 6) {
                MKOfflineMap.this.f4926b.onGetOfflineMapState(6, i2);
                return;
            }
            if (i == 8) {
                MKOfflineMap.this.f4926b.onGetOfflineMapState(0, i2 >> 8);
            } else if (i == 10) {
                MKOfflineMap.this.f4926b.onGetOfflineMapState(2, i2);
            } else {
                if (i != 12) {
                    return;
                }
                MKOfflineMap.this.f4925a.a(true, false);
            }
        }
    }

    public void destroy() {
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "OFF", "1", null);
        this.f4925a.f(0);
        this.f4925a.b((n) null);
        this.f4925a.b();
        e.a();
    }

    public ArrayList<MKOLUpdateElement> getAllUpdateInfo() {
        ArrayList<m> arrayListD = this.f4925a.d();
        if (arrayListD == null) {
            return null;
        }
        ArrayList<MKOLUpdateElement> arrayList = new ArrayList<>();
        Iterator<m> it = arrayListD.iterator();
        while (it.hasNext()) {
            arrayList.add(OfflineMapUtil.getUpdatElementFromLocalMapElement(it.next().a()));
        }
        return arrayList;
    }

    public ArrayList<MKOLSearchRecord> getHotCityList() {
        ArrayList<j> arrayListE = this.f4925a.e();
        if (arrayListE == null) {
            return null;
        }
        ArrayList<MKOLSearchRecord> arrayList = new ArrayList<>();
        Iterator<j> it = arrayListE.iterator();
        while (it.hasNext()) {
            arrayList.add(OfflineMapUtil.getSearchRecordFromLocalCityInfo(it.next()));
        }
        return arrayList;
    }

    public ArrayList<MKOLSearchRecord> getOfflineCityList() {
        ArrayList<j> arrayListC = this.f4925a.c();
        if (arrayListC == null) {
            return null;
        }
        ArrayList<MKOLSearchRecord> arrayList = new ArrayList<>();
        Iterator<j> it = arrayListC.iterator();
        while (it.hasNext()) {
            arrayList.add(OfflineMapUtil.getSearchRecordFromLocalCityInfo(it.next()));
        }
        return arrayList;
    }

    public MKOLUpdateElement getUpdateInfo(int i) {
        m mVarB = this.f4925a.b(i);
        if (mVarB == null) {
            return null;
        }
        return OfflineMapUtil.getUpdatElementFromLocalMapElement(mVarB.a());
    }

    @Deprecated
    public int importOfflineData() {
        return importOfflineData(false);
    }

    public boolean init(MKOfflineMapListener mKOfflineMapListener) {
        e.b();
        k kVarF = k.f();
        this.f4925a = kVarF;
        if (kVarF == null) {
            return false;
        }
        kVarF.a(new a());
        this.f4926b = mKOfflineMapListener;
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "OFF", "0", null);
        return true;
    }

    public boolean pause(int i) {
        HashMap map = new HashMap();
        map.put("I", Integer.valueOf(i));
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "OFF", "4", map);
        return this.f4925a.e(i);
    }

    public boolean remove(int i) {
        HashMap map = new HashMap();
        map.put("I", Integer.valueOf(i));
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "OFF", "5", map);
        return this.f4925a.c(i);
    }

    public ArrayList<MKOLSearchRecord> searchCity(String str) {
        ArrayList<j> arrayListA = this.f4925a.a(str);
        if (arrayListA == null) {
            return null;
        }
        ArrayList<MKOLSearchRecord> arrayList = new ArrayList<>();
        Iterator<j> it = arrayListA.iterator();
        while (it.hasNext()) {
            arrayList.add(OfflineMapUtil.getSearchRecordFromLocalCityInfo(it.next()));
        }
        return arrayList;
    }

    public boolean start(int i) {
        int i2;
        HashMap map = new HashMap();
        if (this.f4925a == null) {
            map.put("I", "null");
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "OFF", "2", map);
            return false;
        }
        map.put("I", Integer.valueOf(i));
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "OFF", "2", map);
        if (this.f4925a.d() != null) {
            Iterator<m> it = this.f4925a.d().iterator();
            while (it.hasNext()) {
                l lVar = it.next().f5455a;
                if (lVar.f5452a == i) {
                    if (lVar.j || (i2 = lVar.l) == 2 || i2 == 3 || i2 == 6) {
                        return this.f4925a.d(i);
                    }
                    return false;
                }
            }
        }
        return this.f4925a.a(i);
    }

    public boolean update(int i) {
        HashMap map = new HashMap();
        if (this.f4925a == null) {
            map.put("I", "null");
            SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "OFF", "3", map);
            return false;
        }
        map.put("I", Integer.valueOf(i));
        SDKLogFactory.getLogUsrActStatistics().addLogWithLowLevel("B", "OFF", "3", map);
        if (this.f4925a.d() != null) {
            Iterator<m> it = this.f4925a.d().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                l lVar = it.next().f5455a;
                if (lVar.f5452a == i) {
                    if (lVar.j) {
                        return this.f4925a.g(i);
                    }
                }
            }
        }
        return false;
    }

    @Deprecated
    public int importOfflineData(boolean z) {
        int size;
        int i;
        ArrayList<m> arrayListD = this.f4925a.d();
        if (arrayListD != null) {
            size = arrayListD.size();
            i = size;
        } else {
            size = 0;
            i = 0;
        }
        this.f4925a.a(z, true);
        ArrayList<m> arrayListD2 = this.f4925a.d();
        if (arrayListD2 != null) {
            size = arrayListD2.size();
        }
        return size - i;
    }
}
