package com.mob.commons;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.mob.MobSDK;
import com.mob.tools.MobLog;
import com.mob.tools.utils.DH;
import com.mob.tools.utils.HashonHelper;
import com.mob.tools.utils.ResHelper;
import com.umeng.analytics.pro.bd;
import com.umeng.analytics.pro.bt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes4.dex */
public class j {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static j f13451b = new j();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private volatile boolean f13453c = false;
    private volatile long d = 0;
    private final ConcurrentHashMap<String, Object> e = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<String, Object> f = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicBoolean f13452a = new AtomicBoolean(false);

    private j() {
    }

    private boolean d() {
        final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        DH.requester(MobSDK.getContext()).getCarrier().request(new DH.DHResponder() { // from class: com.mob.commons.j.2
            @Override // com.mob.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                String carrier = dHResponse.getCarrier();
                if (!TextUtils.isEmpty(carrier) && !TextUtils.equals("-1", carrier)) {
                    linkedBlockingQueue.offer(Boolean.valueOf(!carrier.startsWith("460")));
                }
                linkedBlockingQueue.offer(Boolean.valueOf(!j.this.a(MobSDK.getContext())));
            }
        });
        try {
            Boolean bool = (Boolean) linkedBlockingQueue.poll(120L, TimeUnit.MILLISECONDS);
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public boolean b() {
        return a(false);
    }

    public ConcurrentHashMap<String, Object> c() {
        return this.e;
    }

    private synchronized boolean b(boolean z) {
        long jLongValue;
        String str;
        try {
            if (z) {
                HashMap mapFromJson = HashonHelper.fromJson(ab.a().d());
                if (mapFromJson.isEmpty()) {
                    mapFromJson = HashonHelper.fromJson(ab.a().c());
                }
                jLongValue = ((Long) ResHelper.forceCast(mapFromJson.get(s.a("004fcfGei")), 5L)).longValue() * 1000;
                str = (String) ResHelper.forceCast(mapFromJson.get(s.a("002cMdc")), s.a("006^hehehfhfhfhf"));
            } else {
                jLongValue = ((Long) b.a(s.a("004fcfTei"), 5L)).longValue() * 1000;
                str = (String) b.a(s.a("002c+dc"), s.a("006<hehehfhfhfhf"));
            }
            if (this.d != 0 && System.currentTimeMillis() - this.d <= jLongValue) {
                return this.f13453c;
            }
            boolean zA = a(str);
            if (this.d == 0 || zA != this.f13453c) {
                c(zA);
            }
            this.d = System.currentTimeMillis();
            this.f13453c = zA;
            return zA;
        } catch (Throwable th) {
            MobLog.getInstance().e(th);
            return true;
        }
    }

    private void c(boolean z) {
        HashMap map = new HashMap();
        map.put(s.a("005cgfdZdj"), Integer.valueOf(!z ? 1 : 0));
        map.put(s.a("0021dg4c"), ResHelper.forceCast(this.e.get(s.a("0021dg4c")), 0));
        map.put(s.a("002Edgdc"), ResHelper.forceCast(this.e.get(s.a("002Edgdc")), 0));
        map.put(s.a("002)ddJj"), ResHelper.forceCast(this.e.get(s.a("002)ddJj")), 0));
        map.put(s.a("002NfgRj"), ResHelper.forceCast(this.e.get(s.a("002NfgRj")), 0));
        map.put(s.a("002Cdj>i"), ResHelper.forceCast(this.e.get(s.a("002Cdj>i")), 0));
        map.put(s.a("002*ei'j"), ResHelper.forceCast(this.e.get(s.a("002*ei'j")), 0));
        long jCurrentTimeMillis = System.currentTimeMillis();
        HashMap<String, Object> map2 = new HashMap<>();
        map2.put(s.a("004i@ecSjf"), "ECMT");
        map2.put(s.a("004%dc did"), map);
        map2.put(s.a("008=dcEdifi didf?f"), Long.valueOf(jCurrentTimeMillis));
        c.a().a(jCurrentTimeMillis, map2);
    }

    public static j a() {
        return f13451b;
    }

    public synchronized boolean a(boolean z) {
        return !b(z);
    }

    private boolean a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return true;
            }
            char[] charArray = str.toCharArray();
            HashMap map = new HashMap();
            boolean zA = false;
            for (int i = 0; i < charArray.length; i++) {
                char c2 = charArray[i];
                if (c2 == '1') {
                    zA |= a(i);
                } else if (c2 != '0') {
                    List arrayList = (List) map.get(Character.valueOf(c2));
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(Integer.valueOf(i));
                    map.put(Character.valueOf(charArray[i]), arrayList);
                }
            }
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                Iterator it2 = ((List) ((Map.Entry) it.next()).getValue()).iterator();
                boolean zA2 = true;
                while (it2.hasNext()) {
                    zA2 &= a(((Integer) it2.next()).intValue());
                }
                zA |= zA2;
            }
            return zA;
        } catch (Throwable th) {
            MobLog.getInstance().e(th);
            return true;
        }
    }

    private boolean b(String str) {
        String strD = v.d();
        if (TextUtils.isEmpty(strD) || strD.length() < str.length()) {
            return false;
        }
        String[] strArrSplit = strD.split("");
        char[] charArray = str.toCharArray();
        ArrayList arrayList = new ArrayList();
        boolean zEquals = false;
        for (int i = 0; i < charArray.length; i++) {
            char c2 = charArray[i];
            if (c2 == '1') {
                zEquals |= TextUtils.equals(strArrSplit[i], "1");
            } else if (c2 == '2') {
                arrayList.add(Integer.valueOf(i));
            }
        }
        if (arrayList.size() <= 0) {
            return zEquals;
        }
        Iterator it = arrayList.iterator();
        boolean zEquals2 = true;
        while (it.hasNext()) {
            zEquals2 &= TextUtils.equals(strArrSplit[((Integer) it.next()).intValue()], "1");
        }
        return zEquals | zEquals2;
    }

    private boolean a(final int i) {
        final boolean[] zArr = {true};
        DH.RequestBuilder requestBuilderRequester = DH.requester(MobSDK.getContext());
        if (i == 0) {
            requestBuilderRequester.checkUA();
        } else if (i == 1) {
            requestBuilderRequester.usbEnable();
        } else if (i == 2) {
            requestBuilderRequester.vpn();
        } else if (i == 3) {
            requestBuilderRequester.isMwpy();
        } else if (i == 4) {
            requestBuilderRequester.isRooted();
        } else if (i == 5) {
            requestBuilderRequester.cx();
        }
        requestBuilderRequester.request(new DH.DHResponder() { // from class: com.mob.commons.j.1
            @Override // com.mob.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                int i2 = i;
                if (i2 == 0) {
                    zArr[0] = dHResponse.checkUA();
                    j.this.e.put(s.a("002^dgQc"), Integer.valueOf(zArr[0] ? 1 : 0));
                    return;
                }
                if (i2 == 1) {
                    zArr[0] = dHResponse.usbEnable();
                    j.this.e.put(s.a("002Xdgdc"), Integer.valueOf(zArr[0] ? 1 : 0));
                    return;
                }
                if (i2 == 2) {
                    zArr[0] = dHResponse.vpn();
                    j.this.e.put(s.a("002:ddHj"), Integer.valueOf(zArr[0] ? 1 : 0));
                    return;
                }
                if (i2 == 3) {
                    zArr[0] = dHResponse.isMwpy();
                    j.this.e.put(s.a("0027fg*j"), Integer.valueOf(zArr[0] ? 1 : 0));
                } else if (i2 == 4) {
                    zArr[0] = dHResponse.isRooted();
                    j.this.e.put(s.a("002!dj^i"), Integer.valueOf(zArr[0] ? 1 : 0));
                } else {
                    if (i2 != 5) {
                        return;
                    }
                    zArr[0] = dHResponse.cx();
                    j.this.e.put(s.a("002Eei8j"), Integer.valueOf(zArr[0] ? 1 : 0));
                }
            }
        });
        return zArr[0];
    }

    public boolean a(HashMap<String, Object> map) {
        try {
            List<String> list = (List) ResHelper.forceCast(map.get("j"), null);
            if (list != null && list.size() > 0) {
                boolean zA = false;
                for (String str : list) {
                    if (str.contains(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                        boolean zA2 = true;
                        for (String str2 : str.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                            zA2 &= a(str2, map);
                        }
                        zA |= zA2;
                    } else {
                        zA |= a(str, map);
                    }
                }
                this.e.put(s.a("0063ej;jBdhdj(f5fi"), Boolean.valueOf(zA ? false : true));
                return !zA;
            }
        } catch (Throwable th) {
            MobLog.getInstance().e(th);
        }
        this.e.put(s.a("006Qej*jKdhdj)f:fi"), Boolean.TRUE);
        return true;
    }

    private boolean b(final ArrayList<Boolean> arrayList, final List<String> list) {
        DH.RequestBuilder requestBuilderRequester = DH.requester(MobSDK.getContext());
        if (list == null || list.size() == 0) {
            return false;
        }
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            requestBuilderRequester.isPackageInstalled(it.next());
        }
        final boolean[] zArr = {false};
        requestBuilderRequester.request(new DH.DHResponder() { // from class: com.mob.commons.j.4
            @Override // com.mob.tools.utils.DH.DHResponder
            public void onResponse(DH.DHResponse dHResponse) {
                for (int i = 0; i < list.size(); i++) {
                    boolean zIsPackageInstalled = dHResponse.isPackageInstalled(i);
                    arrayList.add(Boolean.valueOf(zIsPackageInstalled));
                    boolean[] zArr2 = zArr;
                    boolean z = zIsPackageInstalled | zArr2[0];
                    zArr2[0] = z;
                    if (z) {
                        return;
                    }
                }
            }
        });
        return zArr[0];
    }

    private boolean a(String str, HashMap<String, Object> map) {
        boolean z;
        if (TextUtils.equals(str, bt.at)) {
            z = ((Integer) ResHelper.forceCast(map.get(bt.at), 0)).intValue() == 1 && d();
            this.f.put(bt.at, Boolean.valueOf(z));
            return z;
        }
        if (TextUtils.equals(str, "p")) {
            List<String> list = (List) ResHelper.forceCast(map.get("p"), null);
            ArrayList<Boolean> arrayList = new ArrayList<>();
            boolean zB = b(arrayList, list);
            this.f.put("p", arrayList);
            return zB;
        }
        if (TextUtils.equals(str, "fp")) {
            List<String> list2 = (List) ResHelper.forceCast(map.get("fp"), null);
            ArrayList<Boolean> arrayList2 = new ArrayList<>();
            boolean zB2 = b(arrayList2, list2);
            this.f.put("fp", arrayList2);
            return zB2;
        }
        if (TextUtils.equals(str, "s")) {
            boolean zA = a(new ArrayList<>(), (List<String>) ResHelper.forceCast(map.get("s"), null));
            this.f.put("s", Boolean.valueOf(zA));
            return zA;
        }
        if (TextUtils.equals(str, "fs")) {
            boolean zA2 = a(new ArrayList<>(), (List<String>) ResHelper.forceCast(map.get("fs"), null));
            this.f.put("fs", Boolean.valueOf(zA2));
            return zA2;
        }
        if (TextUtils.equals(str, "d")) {
            z = ((Integer) ResHelper.forceCast(map.get("d"), 0)).intValue() == 1 && com.mob.tools.b.c.a(MobSDK.getContext()).d().aw();
            this.f.put("d", Boolean.valueOf(z));
            return z;
        }
        if (!TextUtils.equals(str, bd.t)) {
            return false;
        }
        boolean zB3 = b((String) ResHelper.forceCast(map.get(bd.t), ""));
        this.f.put(bd.t, Boolean.valueOf(zB3));
        return zB3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(Context context) {
        Locale locale = context.getResources().getConfiguration().locale;
        return locale.getLanguage().startsWith("zh") && TextUtils.equals(locale.getCountry(), "CN");
    }

    private boolean a(ArrayList<Boolean> arrayList, final List<String> list) {
        final LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        if (list != null && list.size() > 0) {
            DH.RequestBuilder requestBuilderRequester = DH.requester(MobSDK.getContext());
            for (int i = 0; i < list.size(); i++) {
                requestBuilderRequester.queryIntentServices(new Intent(list.get(i)), 0);
            }
            requestBuilderRequester.request(new DH.DHResponder() { // from class: com.mob.commons.j.3
                @Override // com.mob.tools.utils.DH.DHResponder
                public void onResponse(DH.DHResponse dHResponse) {
                    for (int i2 = 0; i2 < list.size(); i2++) {
                        List<ResolveInfo> listQueryIntentServices = dHResponse.queryIntentServices(i2);
                        if (listQueryIntentServices != null && listQueryIntentServices.size() > 0) {
                            linkedBlockingQueue.offer(Boolean.TRUE);
                        }
                    }
                    linkedBlockingQueue.offer(Boolean.FALSE);
                }
            });
        }
        try {
            Boolean bool = (Boolean) linkedBlockingQueue.poll(150L, TimeUnit.MILLISECONDS);
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public void a(HashMap<String, Object> map, HashMap<String, Object> map2, HashMap<String, Object> map3) {
        try {
            Object obj = this.e.get(s.a("006fNdfdhdjTf5fi"));
            Boolean bool = Boolean.FALSE;
            boolean zBooleanValue = ((Boolean) ResHelper.forceCast(obj, bool)).booleanValue();
            boolean zBooleanValue2 = ((Boolean) ResHelper.forceCast(this.e.get(s.a("006Fej-j,dhdjUfSfi")), bool)).booleanValue();
            HashMap map4 = new HashMap(4);
            map4.put(s.a("003ZdjYf[fi"), Boolean.valueOf(zBooleanValue));
            map4.put(s.a("003>djdidc"), ResHelper.forceCast(map.get(s.a("003>djdidc")), null));
            if (!zBooleanValue && map2 != null) {
                map4.put(s.a("003Wfididc"), ResHelper.forceCast(map2.get(s.a("003Wfididc")), null));
            } else {
                map4.put(s.a("003:fididc"), ResHelper.forceCast(map.get(s.a("003:fididc")), null));
            }
            this.e.put(s.a("006f)dfdhdj2f7fi"), HashonHelper.fromHashMap(map4));
            if (zBooleanValue) {
                HashMap map5 = new HashMap(4);
                map5.put(s.a("0031dj'f2fi"), Boolean.valueOf(zBooleanValue2));
                map5.put(s.a("003Zdjdidc"), ResHelper.forceCast(map.get(s.a("003Zdjdidc")), null));
                if (!zBooleanValue2 && map3 != null) {
                    map5.put(s.a("0030fididc"), ResHelper.forceCast(map3.get(s.a("0030fididc")), null));
                } else {
                    map5.put(s.a("0038fididc"), ResHelper.forceCast(map.get(s.a("0038fididc")), null));
                }
                map5.putAll(this.f);
                this.e.put(s.a("006[ejHjXdhdj;f$fi"), HashonHelper.fromHashMap(map5));
            }
        } catch (Throwable th) {
            MobLog.getInstance().d(th);
        }
    }
}
