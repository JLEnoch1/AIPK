package defpackage;

import android.location.Address;
import com.umeng.analytics.pro.bt;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public class k5 {
    private static Map<String, Object> a(Address address) {
        HashMap map = new HashMap();
        String strA = j5.a(address.getAddressLine(0));
        map.put("name", address.getFeatureName());
        map.put("street", strA);
        map.put("isoCountryCode", address.getCountryCode());
        map.put(bt.O, address.getCountryName());
        map.put("thoroughfare", address.getThoroughfare());
        map.put("subThoroughfare", address.getSubThoroughfare());
        map.put("postalCode", address.getPostalCode());
        map.put("administrativeArea", address.getAdminArea());
        map.put("subAdministrativeArea", address.getSubAdminArea());
        map.put("locality", address.getLocality());
        map.put("subLocality", address.getSubLocality());
        return map;
    }

    public static List<Map<String, Object>> b(List<Address> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<Address> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a(it.next()));
        }
        return arrayList;
    }

    public static List<Map<String, Object>> c(List<Address> list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator<Address> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(d(it.next()));
        }
        return arrayList;
    }

    private static Map<String, Object> d(Address address) {
        HashMap map = new HashMap();
        map.put("latitude", Double.valueOf(address.getLatitude()));
        map.put("longitude", Double.valueOf(address.getLongitude()));
        map.put("timestamp", Long.valueOf(Calendar.getInstance(TimeZone.getTimeZone("UTC")).getTimeInMillis()));
        return map;
    }
}
