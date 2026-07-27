package com.baidu.location.e;

import android.database.Cursor;
import android.database.MatrixCursor;
import anetwork.channel.util.RequestConstant;
import com.baidu.location.Address;
import com.baidu.location.BDLocation;
import com.baidu.location.Poi;
import com.baidu.location.f.k;
import com.baidu.location.h.i;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final String[] f4255a = {"CoorType", "Time", "LocType", "Longitude", "Latitude", "Radius", "NetworkLocationType", "Country", "CountryCode", "Province", "City", "CityCode", "District", "Street", "StreetNumber", "PoiList", "LocationDescription"};

    static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final String f4256a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final String f4257b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final boolean f4258c;
        final boolean d;
        final boolean e;
        final int f;
        final BDLocation g;
        final boolean h;
        final LinkedHashMap<String, Integer> i;

        public a(String[] strArr) {
            boolean z;
            String str;
            String[] strArr2;
            int iIntValue = 8;
            if (strArr == null) {
                this.f4256a = null;
                this.f4257b = null;
                this.i = null;
                this.f4258c = false;
                this.d = false;
                this.e = false;
                this.g = null;
                this.h = false;
                this.f = 8;
                return;
            }
            LinkedHashMap<String, Integer> linkedHashMap = new LinkedHashMap<>();
            String str2 = null;
            String strSubstring = null;
            BDLocation bDLocation = null;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            boolean z5 = false;
            for (int i = 0; i < strArr.length; i += 2) {
                try {
                    if (strArr[i].equals("-loc")) {
                        str2 = strArr[i + 1];
                        try {
                            String[] strArrSplit = str2.split("&");
                            int i2 = 0;
                            while (i2 < strArrSplit.length) {
                                try {
                                    String str3 = str2;
                                    try {
                                        if (strArrSplit[i2].startsWith("cl=")) {
                                            try {
                                                strArr2 = strArrSplit;
                                                strSubstring = strArrSplit[i2].substring(3);
                                            } catch (Exception unused) {
                                                str2 = str3;
                                                str = str2;
                                                z = false;
                                                this.f4256a = str;
                                                this.f4257b = strSubstring;
                                                this.i = linkedHashMap;
                                                this.f4258c = z;
                                                this.d = z3;
                                                this.e = z4;
                                                this.f = iIntValue;
                                                this.g = bDLocation;
                                                this.h = z5;
                                            }
                                        } else {
                                            if (strArrSplit[i2].startsWith("wf=")) {
                                                String[] strArrSplit2 = strArrSplit[i2].substring(3).split("\\|");
                                                strArr2 = strArrSplit;
                                                int i3 = 0;
                                                while (i3 < strArrSplit2.length) {
                                                    String[] strArrSplit3 = strArrSplit2[i3].split(";");
                                                    String[] strArr3 = strArrSplit2;
                                                    String str4 = strSubstring;
                                                    if (strArrSplit3.length >= 2) {
                                                        try {
                                                            linkedHashMap.put(strArrSplit3[0], Integer.valueOf(strArrSplit3[1]));
                                                        } catch (Exception unused2) {
                                                            str2 = str3;
                                                            strSubstring = str4;
                                                            str = str2;
                                                            z = false;
                                                            this.f4256a = str;
                                                            this.f4257b = strSubstring;
                                                            this.i = linkedHashMap;
                                                            this.f4258c = z;
                                                            this.d = z3;
                                                            this.e = z4;
                                                            this.f = iIntValue;
                                                            this.g = bDLocation;
                                                            this.h = z5;
                                                        }
                                                    }
                                                    i3++;
                                                    strArrSplit2 = strArr3;
                                                    strSubstring = str4;
                                                }
                                            } else {
                                                strArr2 = strArrSplit;
                                            }
                                            strSubstring = strSubstring;
                                        }
                                        i2++;
                                        str2 = str3;
                                        strArrSplit = strArr2;
                                    } catch (Exception unused3) {
                                    }
                                } catch (Exception unused4) {
                                }
                            }
                        } catch (Exception unused5) {
                        }
                    } else {
                        if (strArr[i].equals("-com")) {
                            String[] strArrSplit4 = strArr[i + 1].split(";");
                            if (strArrSplit4.length > 0) {
                                BDLocation bDLocation2 = new BDLocation();
                                try {
                                    bDLocation2.setLatitude(Double.valueOf(strArrSplit4[0]).doubleValue());
                                    bDLocation2.setLongitude(Double.valueOf(strArrSplit4[1]).doubleValue());
                                    bDLocation2.setLocType(Integer.valueOf(strArrSplit4[2]).intValue());
                                    bDLocation2.setNetworkLocationType(strArrSplit4[3]);
                                    bDLocation = bDLocation2;
                                } catch (Exception unused6) {
                                    bDLocation = bDLocation2;
                                    str = str2;
                                    z = false;
                                    this.f4256a = str;
                                    this.f4257b = strSubstring;
                                    this.i = linkedHashMap;
                                    this.f4258c = z;
                                    this.d = z3;
                                    this.e = z4;
                                    this.f = iIntValue;
                                    this.g = bDLocation;
                                    this.h = z5;
                                }
                            } else {
                                continue;
                            }
                        } else if (strArr[i].equals("-log")) {
                            if (strArr[i + 1].equals(RequestConstant.TRUE)) {
                                z2 = true;
                            }
                        } else if (strArr[i].equals("-rgc")) {
                            if (strArr[i + 1].equals(RequestConstant.TRUE)) {
                                z4 = true;
                            }
                        } else if (strArr[i].equals("-poi")) {
                            if (strArr[i + 1].equals(RequestConstant.TRUE)) {
                                z3 = true;
                            }
                        } else if (strArr[i].equals("-minap")) {
                            try {
                                iIntValue = Integer.valueOf(strArr[i + 1]).intValue();
                            } catch (Exception unused7) {
                            }
                        } else if (strArr[i].equals("-des") && strArr[i + 1].equals(RequestConstant.TRUE)) {
                            z5 = true;
                        }
                    }
                } catch (Exception unused8) {
                }
                this.f4256a = str;
                this.f4257b = strSubstring;
                this.i = linkedHashMap;
                this.f4258c = z;
                this.d = z3;
                this.e = z4;
                this.f = iIntValue;
                this.g = bDLocation;
                this.h = z5;
            }
            str = !z2 ? null : str2;
            z = true;
            this.f4256a = str;
            this.f4257b = strSubstring;
            this.i = linkedHashMap;
            this.f4258c = z;
            this.d = z3;
            this.e = z4;
            this.f = iIntValue;
            this.g = bDLocation;
            this.h = z5;
        }
    }

    static Cursor a(BDLocation bDLocation) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(new Date(System.currentTimeMillis()));
        String[] strArr = f4255a;
        MatrixCursor matrixCursor = new MatrixCursor(strArr);
        Object[] objArr = new Object[strArr.length];
        objArr[matrixCursor.getColumnIndex("CoorType")] = "gcj02";
        objArr[matrixCursor.getColumnIndex("Time")] = str9;
        objArr[matrixCursor.getColumnIndex("LocType")] = Integer.valueOf(bDLocation.getLocType());
        objArr[matrixCursor.getColumnIndex("Longitude")] = Double.valueOf(bDLocation.getLongitude());
        objArr[matrixCursor.getColumnIndex("Latitude")] = Double.valueOf(bDLocation.getLatitude());
        objArr[matrixCursor.getColumnIndex("Radius")] = Float.valueOf(bDLocation.getRadius());
        objArr[matrixCursor.getColumnIndex("NetworkLocationType")] = bDLocation.getNetworkLocationType();
        Address address = bDLocation.getAddress();
        if (address != null) {
            str2 = address.country;
            str3 = address.countryCode;
            str4 = address.province;
            str5 = address.city;
            str6 = address.cityCode;
            str7 = address.district;
            str8 = address.street;
            str = address.streetNumber;
        } else {
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
            str7 = null;
            str8 = null;
        }
        objArr[matrixCursor.getColumnIndex("Country")] = str2;
        objArr[matrixCursor.getColumnIndex("CountryCode")] = str3;
        objArr[matrixCursor.getColumnIndex("Province")] = str4;
        objArr[matrixCursor.getColumnIndex("City")] = str5;
        objArr[matrixCursor.getColumnIndex("CityCode")] = str6;
        objArr[matrixCursor.getColumnIndex("District")] = str7;
        objArr[matrixCursor.getColumnIndex("Street")] = str8;
        objArr[matrixCursor.getColumnIndex("StreetNumber")] = str;
        List<Poi> poiList = bDLocation.getPoiList();
        if (poiList == null) {
            objArr[matrixCursor.getColumnIndex("PoiList")] = null;
        } else {
            StringBuffer stringBuffer = new StringBuffer();
            for (int i = 0; i < poiList.size(); i++) {
                Poi poi = poiList.get(i);
                stringBuffer.append(poi.getId());
                stringBuffer.append(";");
                stringBuffer.append(poi.getName());
                stringBuffer.append(";");
                stringBuffer.append(poi.getRank());
                stringBuffer.append(";|");
            }
            objArr[matrixCursor.getColumnIndex("PoiList")] = stringBuffer.toString();
        }
        objArr[matrixCursor.getColumnIndex("LocationDescription")] = bDLocation.getLocationDescribe();
        matrixCursor.addRow(objArr);
        return matrixCursor;
    }

    /* JADX WARN: Removed duplicated region for block: B:88:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    static BDLocation a(Cursor cursor) {
        BDLocation bDLocation = new BDLocation();
        if (cursor == null || cursor.getCount() <= 0 || !cursor.moveToFirst()) {
            bDLocation.setLocType(67);
        } else {
            int i = cursor.getColumnIndex("LocType") != -1 ? cursor.getInt(cursor.getColumnIndex("LocType")) : 0;
            double d = cursor.getColumnIndex("Latitude") != -1 ? cursor.getDouble(cursor.getColumnIndex("Latitude")) : 0.0d;
            double d2 = cursor.getColumnIndex("Longitude") != -1 ? cursor.getDouble(cursor.getColumnIndex("Longitude")) : 0.0d;
            String string = cursor.getColumnIndex("CoorType") != -1 ? cursor.getString(cursor.getColumnIndex("CoorType")) : null;
            String string2 = cursor.getColumnIndex("NetworkLocationType") != -1 ? cursor.getString(cursor.getColumnIndex("NetworkLocationType")) : null;
            float f = cursor.getColumnIndex("Radius") != -1 ? cursor.getFloat(cursor.getColumnIndex("Radius")) : 0.0f;
            String string3 = cursor.getColumnIndex("Time") != -1 ? cursor.getString(cursor.getColumnIndex("Time")) : null;
            String string4 = cursor.getColumnIndex("Country") != -1 ? cursor.getString(cursor.getColumnIndex("Country")) : null;
            String string5 = cursor.getColumnIndex("CountryCode") != -1 ? cursor.getString(cursor.getColumnIndex("CountryCode")) : null;
            String string6 = cursor.getColumnIndex("Province") != -1 ? cursor.getString(cursor.getColumnIndex("Province")) : null;
            String str = string2;
            String string7 = cursor.getColumnIndex("City") != -1 ? cursor.getString(cursor.getColumnIndex("City")) : null;
            double d3 = d2;
            String string8 = cursor.getColumnIndex("CityCode") != -1 ? cursor.getString(cursor.getColumnIndex("CityCode")) : null;
            double d4 = d;
            Address addressBuild = new Address.Builder().country(string4).countryCode(string5).province(string6).city(string7).cityCode(string8).district(cursor.getColumnIndex("District") != -1 ? cursor.getString(cursor.getColumnIndex("District")) : null).street(cursor.getColumnIndex("Street") != -1 ? cursor.getString(cursor.getColumnIndex("Street")) : null).streetNumber(cursor.getColumnIndex("StreetNumber") != -1 ? cursor.getString(cursor.getColumnIndex("StreetNumber")) : null).build();
            if (cursor.getColumnIndex("PoiList") != -1) {
                ArrayList arrayList = new ArrayList();
                String string9 = cursor.getString(cursor.getColumnIndex("PoiList"));
                if (string9 != null) {
                    try {
                        for (String str2 : string9.split("\\|")) {
                            String[] strArrSplit = str2.split(";");
                            if (strArrSplit.length >= 3) {
                                arrayList.add(new Poi(strArrSplit[0], strArrSplit[1], Double.valueOf(strArrSplit[2]).doubleValue(), "", ""));
                            }
                        }
                    } catch (Exception unused) {
                        if (arrayList.size() == 0) {
                        }
                    } finally {
                        arrayList.size();
                    }
                    if (arrayList.size() == 0) {
                        arrayList = null;
                    }
                    String string10 = cursor.getColumnIndex("LocationDescription") == -1 ? cursor.getString(cursor.getColumnIndex("LocationDescription")) : null;
                    bDLocation.setTime(string3);
                    bDLocation.setRadius(f);
                    bDLocation.setLocType(i);
                    bDLocation.setCoorType(string);
                    bDLocation.setLatitude(d4);
                    bDLocation.setLongitude(d3);
                    bDLocation.setNetworkLocationType(str);
                    bDLocation.setAddr(addressBuild);
                    bDLocation.setPoiList(arrayList);
                    bDLocation.setLocationDescribe(string10);
                } else {
                    if (arrayList.size() == 0) {
                    }
                    if (cursor.getColumnIndex("LocationDescription") == -1) {
                    }
                    bDLocation.setTime(string3);
                    bDLocation.setRadius(f);
                    bDLocation.setLocType(i);
                    bDLocation.setCoorType(string);
                    bDLocation.setLatitude(d4);
                    bDLocation.setLongitude(d3);
                    bDLocation.setNetworkLocationType(str);
                    bDLocation.setAddr(addressBuild);
                    bDLocation.setPoiList(arrayList);
                    bDLocation.setLocationDescribe(string10);
                }
            }
        }
        return bDLocation;
    }

    static String a(BDLocation bDLocation, int i) {
        if (bDLocation == null || bDLocation.getLocType() == 67) {
            return String.format(Locale.CHINA, "&ofl=%s|%d", "1", Integer.valueOf(i));
        }
        String str = String.format(Locale.CHINA, "&ofl=%s|%d|%f|%f|%d", "1", Integer.valueOf(i), Double.valueOf(bDLocation.getLongitude()), Double.valueOf(bDLocation.getLatitude()), Integer.valueOf((int) bDLocation.getRadius()));
        if (bDLocation.getAddress() != null) {
            str = str + "&ofaddr=" + bDLocation.getAddress().address;
        }
        if (bDLocation.getPoiList() != null && bDLocation.getPoiList().size() > 0) {
            Poi poi = bDLocation.getPoiList().get(0);
            str = str + String.format(Locale.US, "&ofpoi=%s|%s", poi.getId(), poi.getName());
        }
        if (com.baidu.location.h.b.e == null) {
            return str;
        }
        return str + String.format(Locale.US, "&pack=%s&sdk=%.3f", com.baidu.location.h.b.e, Float.valueOf(9.521f));
    }

    static String a(BDLocation bDLocation, BDLocation bDLocation2, a aVar) {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(bDLocation2 == null ? "&ofcl=0" : String.format(Locale.US, "&ofcl=1|%f|%f|%d", Double.valueOf(bDLocation2.getLongitude()), Double.valueOf(bDLocation2.getLatitude()), Integer.valueOf((int) bDLocation2.getRadius())));
        stringBuffer.append(bDLocation == null ? "&ofwf=0" : String.format(Locale.US, "&ofwf=1|%f|%f|%d", Double.valueOf(bDLocation.getLongitude()), Double.valueOf(bDLocation.getLatitude()), Integer.valueOf((int) bDLocation.getRadius())));
        stringBuffer.append((aVar == null || !aVar.e) ? "&rgcn=0" : "&rgcn=1");
        stringBuffer.append((aVar == null || !aVar.d) ? "&poin=0" : "&poin=1");
        stringBuffer.append((aVar == null || !aVar.h) ? "&desc=0" : "&desc=1");
        if (aVar != null) {
            stringBuffer.append(String.format(Locale.US, "&aps=%d", Integer.valueOf(aVar.f)));
        }
        return stringBuffer.toString();
    }

    static String[] a(com.baidu.location.f.a aVar, k kVar, BDLocation bDLocation, String str, boolean z, int i) {
        ArrayList arrayList = new ArrayList();
        StringBuffer stringBuffer = new StringBuffer();
        if (aVar != null) {
            stringBuffer.append(com.baidu.location.f.f.a().b(aVar));
        }
        if (kVar != null) {
            stringBuffer.append(com.baidu.location.f.f.a().a(30, false, kVar, i.ay));
        }
        if (stringBuffer.length() > 0) {
            if (str != null) {
                stringBuffer.append(str);
            }
            arrayList.add("-loc");
            arrayList.add(stringBuffer.toString());
        }
        if (bDLocation != null) {
            String str2 = String.format(Locale.US, "%f;%f;%d;%s", Double.valueOf(bDLocation.getLatitude()), Double.valueOf(bDLocation.getLongitude()), Integer.valueOf(bDLocation.getLocType()), bDLocation.getNetworkLocationType());
            arrayList.add("-com");
            arrayList.add(str2);
        }
        if (z) {
            arrayList.add("-log");
            arrayList.add(RequestConstant.TRUE);
        }
        if (i.e.equals("all")) {
            arrayList.add("-rgc");
            arrayList.add(RequestConstant.TRUE);
        }
        if (i.i) {
            arrayList.add("-poi");
            arrayList.add(RequestConstant.TRUE);
        }
        if (i.g) {
            arrayList.add("-des");
            arrayList.add(RequestConstant.TRUE);
        }
        arrayList.add("-minap");
        arrayList.add(Integer.toString(i));
        String[] strArr = new String[arrayList.size()];
        arrayList.toArray(strArr);
        return strArr;
    }
}
