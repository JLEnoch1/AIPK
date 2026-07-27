package com.baidu.location;

import android.location.Location;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.baidu.location.Address;
import com.baidu.location.h.i;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public final class BDLocation implements Parcelable {
    public static final String BDLOCATION_BD09LL_TO_GCJ02 = "bd09ll2gcj";
    public static final String BDLOCATION_BD09_TO_GCJ02 = "bd092gcj";
    public static final String BDLOCATION_COOR_TYPE_BD09LL = "bd09";
    public static final String BDLOCATION_COOR_TYPE_BD09MC = "bd09mc";
    public static final String BDLOCATION_COOR_TYPE_GCJ02 = "gcj02";
    public static final String BDLOCATION_COOR_TYPE_GCJ03 = "gcj03";
    public static final String BDLOCATION_COOR_TYPE_WGS84 = "wgs84";
    public static final String BDLOCATION_GCJ02_TO_BD09 = "bd09";
    public static final String BDLOCATION_GCJ02_TO_BD09LL = "bd09ll";
    public static final String BDLOCATION_GNSS_PROVIDER_FROM_BAIDU_BEIDOU = "bd_beidou";
    public static final String BDLOCATION_GNSS_PROVIDER_FROM_SYSTEM = "system";
    public static final String BDLOCATION_WGS84_TO_GCJ02 = "gps2gcj";
    public static final Parcelable.Creator<BDLocation> CREATOR = new Parcelable.Creator<BDLocation>() { // from class: com.baidu.location.BDLocation.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BDLocation createFromParcel(Parcel parcel) {
            return new BDLocation(parcel);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public BDLocation[] newArray(int i) {
            return new BDLocation[i];
        }
    };
    public static final int GNSS_ACCURACY_BAD = 3;
    public static final int GNSS_ACCURACY_GOOD = 1;
    public static final int GNSS_ACCURACY_MID = 2;
    public static final int GNSS_ACCURACY_UNKNOWN = 0;
    public static final int GPS_ACCURACY_BAD = 3;
    public static final int GPS_ACCURACY_GOOD = 1;
    public static final int GPS_ACCURACY_MID = 2;
    public static final int GPS_ACCURACY_UNKNOWN = 0;
    public static final int GPS_RECTIFY_INDOOR = 1;
    public static final int GPS_RECTIFY_NONE = 0;
    public static final int GPS_RECTIFY_OUTDOOR = 2;
    public static final int INDOOR_LOCATION_NEARBY_SURPPORT_TRUE = 2;
    public static final int INDOOR_LOCATION_SOURCE_BLUETOOTH = 4;
    public static final int INDOOR_LOCATION_SOURCE_MAGNETIC = 2;
    public static final int INDOOR_LOCATION_SOURCE_SMALLCELLSTATION = 8;
    public static final int INDOOR_LOCATION_SOURCE_UNKNOWN = 0;
    public static final int INDOOR_LOCATION_SOURCE_WIFI = 1;
    public static final int INDOOR_LOCATION_SURPPORT_FALSE = 0;
    public static final int INDOOR_LOCATION_SURPPORT_TRUE = 1;
    public static final int INDOOR_NETWORK_STATE_HIGH = 2;
    public static final int INDOOR_NETWORK_STATE_LOW = 0;
    public static final int INDOOR_NETWORK_STATE_MIDDLE = 1;
    public static final int LOCATION_WHERE_IN_CN = 1;
    public static final int LOCATION_WHERE_OUT_CN = 0;
    public static final int LOCATION_WHERE_UNKNOW = 2;
    public static final int MOCK_GNSS_PROBABILITY_HIGH = 3;
    public static final int MOCK_GNSS_PROBABILITY_LOW = 1;
    public static final int MOCK_GNSS_PROBABILITY_MIDDLE = 2;
    public static final int MOCK_GNSS_PROBABILITY_UNKNOW = -1;
    public static final int MOCK_GNSS_PROBABILITY_ZERO = 0;
    public static final int MOCK_GPS_PROBABILITY_HIGH = 3;
    public static final int MOCK_GPS_PROBABILITY_LOW = 1;
    public static final int MOCK_GPS_PROBABILITY_MIDDLE = 2;
    public static final int MOCK_GPS_PROBABILITY_UNKNOW = -1;
    public static final int MOCK_GPS_PROBABILITY_ZERO = 0;
    public static final int OPERATORS_TYPE_MOBILE = 1;
    public static final int OPERATORS_TYPE_TELECOMU = 3;
    public static final int OPERATORS_TYPE_UNICOM = 2;
    public static final int OPERATORS_TYPE_UNKONW = 0;
    public static final int TYPE_BMS_HD_LOCATION = 602;
    public static final int TYPE_CLOSE_LOCATION_SERVICE_SWITCH_FAIL = 69;
    public static final int TYPE_HD_LOCATION = 601;
    public static final int TYPE_LANE_HD_LOCATION = 603;
    public static final int TYPE_NO_PERMISSION_AND_CLOSE_SWITCH_FAIL = 71;
    public static final int TYPE_NO_PERMISSION_LOCATION_FAIL = 70;
    public static final int TypeCacheLocation = 65;
    public static final int TypeCoarseLocation = 160;
    public static final int TypeCriteriaException = 62;
    public static final int TypeGnssLocation = 61;
    public static final int TypeGpsLocation = 61;
    public static final int TypeNetWorkException = 63;
    public static final int TypeNetWorkLocation = 161;
    public static final int TypeNone = 0;
    public static final int TypeOffLineLocation = 66;
    public static final int TypeOffLineLocationFail = 67;
    public static final int TypeOffLineLocationNetworkFail = 68;
    public static final int TypeServerCheckKeyError = 505;
    public static final int TypeServerDecryptError = 162;
    public static final int TypeServerError = 167;
    public static final int USER_INDDOR_TRUE = 1;
    public static final int USER_INDOOR_FALSE = 0;
    public static final int USER_INDOOR_UNKNOW = -1;
    private String A;
    private String B;
    private double C;
    private boolean D;
    private int E;
    private int F;
    private String G;
    private int H;
    private String I;
    private int J;
    private int K;
    private int L;
    private int M;
    private String N;
    private String O;
    private String P;
    private int Q;
    private List<Poi> R;
    private String S;
    private String T;
    private String U;
    private Bundle V;
    private int W;
    private int X;
    private long Y;
    private String Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f4012a;
    private String aa;
    private double ab;
    private double ac;
    private boolean ad;
    private PoiRegion ae;
    private float af;
    private double ag;
    private int ah;
    private int ai;
    private BDLocation aj;
    private Bundle ak;
    private String al;
    private long am;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f4013b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private double f4014c;
    private double d;
    private boolean e;
    private double f;
    private boolean g;
    private float h;
    private boolean i;
    private float j;
    private String k;
    private float l;
    private int m;
    private float n;
    private boolean o;
    private int p;
    private float q;
    private String r;
    private boolean s;
    private String t;
    private String u;
    private String v;
    private String w;
    private boolean x;
    private Address y;
    private String z;

    public BDLocation() {
        this.f4012a = 0;
        this.f4013b = null;
        this.f4014c = Double.MIN_VALUE;
        this.d = Double.MIN_VALUE;
        this.e = false;
        this.f = Double.MIN_VALUE;
        this.g = false;
        this.h = 0.0f;
        this.i = false;
        this.j = 0.0f;
        this.l = 0.0f;
        this.m = -1;
        this.n = 0.0f;
        this.o = false;
        this.p = -1;
        this.q = -1.0f;
        this.r = null;
        this.s = false;
        this.t = null;
        this.u = null;
        this.v = null;
        this.w = null;
        this.x = false;
        this.y = new Address.Builder().build();
        this.z = null;
        this.A = null;
        this.B = null;
        this.D = false;
        this.E = 0;
        this.F = 1;
        this.G = null;
        this.I = "";
        this.J = -1;
        this.K = 0;
        this.L = 2;
        this.M = 0;
        this.N = null;
        this.O = null;
        this.P = null;
        this.Q = -1;
        this.R = null;
        this.S = null;
        this.T = null;
        this.U = null;
        this.V = new Bundle();
        this.W = 0;
        this.X = 0;
        this.Y = 0L;
        this.Z = null;
        this.aa = null;
        this.ab = Double.MIN_VALUE;
        this.ac = Double.MIN_VALUE;
        this.ad = false;
        this.ae = null;
        this.af = -1.0f;
        this.ag = -1.0d;
        this.ah = 0;
        this.ai = -1;
        this.ak = null;
        this.al = null;
        this.am = -1L;
    }

    private BDLocation(Parcel parcel) {
        this.f4012a = 0;
        this.f4013b = null;
        this.f4014c = Double.MIN_VALUE;
        this.d = Double.MIN_VALUE;
        this.e = false;
        this.f = Double.MIN_VALUE;
        this.g = false;
        this.h = 0.0f;
        this.i = false;
        this.j = 0.0f;
        this.l = 0.0f;
        this.m = -1;
        this.n = 0.0f;
        this.o = false;
        this.p = -1;
        this.q = -1.0f;
        this.r = null;
        this.s = false;
        this.t = null;
        this.u = null;
        this.v = null;
        this.w = null;
        this.x = false;
        this.y = new Address.Builder().build();
        this.z = null;
        this.A = null;
        this.B = null;
        this.D = false;
        this.E = 0;
        this.F = 1;
        this.G = null;
        this.I = "";
        this.J = -1;
        this.K = 0;
        this.L = 2;
        this.M = 0;
        this.N = null;
        this.O = null;
        this.P = null;
        this.Q = -1;
        this.R = null;
        this.S = null;
        this.T = null;
        this.U = null;
        this.V = new Bundle();
        this.W = 0;
        this.X = 0;
        this.Y = 0L;
        this.Z = null;
        this.aa = null;
        this.ab = Double.MIN_VALUE;
        this.ac = Double.MIN_VALUE;
        this.ad = false;
        this.ae = null;
        this.af = -1.0f;
        this.ag = -1.0d;
        this.ah = 0;
        this.ai = -1;
        this.ak = null;
        this.al = null;
        this.am = -1L;
        this.f4012a = parcel.readInt();
        this.f4013b = parcel.readString();
        this.am = parcel.readLong();
        this.f4014c = parcel.readDouble();
        this.d = parcel.readDouble();
        this.f = parcel.readDouble();
        this.h = parcel.readFloat();
        this.j = parcel.readFloat();
        this.k = parcel.readString();
        this.l = parcel.readFloat();
        this.m = parcel.readInt();
        this.n = parcel.readFloat();
        this.p = parcel.readInt();
        this.q = parcel.readFloat();
        this.z = parcel.readString();
        this.E = parcel.readInt();
        this.A = parcel.readString();
        this.B = parcel.readString();
        this.C = parcel.readDouble();
        this.G = parcel.readString();
        String string = parcel.readString();
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        parcel.readString();
        String string7 = parcel.readString();
        String string8 = parcel.readString();
        String string9 = parcel.readString();
        this.y = new Address.Builder().country(string7).countryCode(string8).province(string).city(string2).cityCode(string6).district(string3).street(string4).streetNumber(string5).adcode(string9).town(parcel.readString()).build();
        boolean[] zArr = new boolean[8];
        this.H = parcel.readInt();
        this.I = parcel.readString();
        this.u = parcel.readString();
        this.v = parcel.readString();
        this.w = parcel.readString();
        this.F = parcel.readInt();
        this.S = parcel.readString();
        this.J = parcel.readInt();
        this.K = parcel.readInt();
        this.L = parcel.readInt();
        this.M = parcel.readInt();
        this.N = parcel.readString();
        this.O = parcel.readString();
        this.P = parcel.readString();
        this.Q = parcel.readInt();
        this.W = parcel.readInt();
        this.T = parcel.readString();
        this.X = parcel.readInt();
        this.U = parcel.readString();
        this.Z = parcel.readString();
        this.aa = parcel.readString();
        this.Y = parcel.readLong();
        this.ab = parcel.readDouble();
        this.ac = parcel.readDouble();
        this.af = parcel.readFloat();
        this.ag = parcel.readDouble();
        this.ah = parcel.readInt();
        this.ai = parcel.readInt();
        this.r = parcel.readString();
        this.al = parcel.readString();
        try {
            this.aj = (BDLocation) parcel.readParcelable(BDLocation.class.getClassLoader());
        } catch (Exception e) {
            this.aj = null;
            e.printStackTrace();
        }
        try {
            parcel.readBooleanArray(zArr);
            this.e = zArr[0];
            this.g = zArr[1];
            this.i = zArr[2];
            this.o = zArr[3];
            this.s = zArr[4];
            this.x = zArr[5];
            this.D = zArr[6];
            this.ad = zArr[7];
        } catch (Exception unused) {
        }
        ArrayList arrayList = new ArrayList();
        try {
            parcel.readList(arrayList, Poi.class.getClassLoader());
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (arrayList.size() == 0) {
            this.R = null;
        } else {
            this.R = arrayList;
        }
        try {
            this.V = parcel.readBundle();
        } catch (Exception e3) {
            e3.printStackTrace();
            this.V = new Bundle();
        }
        try {
            this.ak = parcel.readBundle();
        } catch (Exception e4) {
            e4.printStackTrace();
            this.ak = new Bundle();
        }
        try {
            this.ae = (PoiRegion) parcel.readParcelable(PoiRegion.class.getClassLoader());
        } catch (Exception e5) {
            this.ae = null;
            e5.printStackTrace();
        }
    }

    public BDLocation(BDLocation bDLocation) {
        this.f4012a = 0;
        ArrayList arrayList = null;
        this.f4013b = null;
        this.f4014c = Double.MIN_VALUE;
        this.d = Double.MIN_VALUE;
        this.e = false;
        this.f = Double.MIN_VALUE;
        this.g = false;
        this.h = 0.0f;
        this.i = false;
        this.j = 0.0f;
        this.l = 0.0f;
        this.m = -1;
        this.n = 0.0f;
        this.o = false;
        this.p = -1;
        this.q = -1.0f;
        this.r = null;
        this.s = false;
        this.t = null;
        this.u = null;
        this.v = null;
        this.w = null;
        this.x = false;
        this.y = new Address.Builder().build();
        this.z = null;
        this.A = null;
        this.B = null;
        this.D = false;
        this.E = 0;
        this.F = 1;
        this.G = null;
        this.I = "";
        this.J = -1;
        this.K = 0;
        this.L = 2;
        this.M = 0;
        this.N = null;
        this.O = null;
        this.P = null;
        this.Q = -1;
        this.R = null;
        this.S = null;
        this.T = null;
        this.U = null;
        this.V = new Bundle();
        this.W = 0;
        this.X = 0;
        this.Y = 0L;
        this.Z = null;
        this.aa = null;
        this.ab = Double.MIN_VALUE;
        this.ac = Double.MIN_VALUE;
        this.ad = false;
        this.ae = null;
        this.af = -1.0f;
        this.ag = -1.0d;
        this.ah = 0;
        this.ai = -1;
        this.ak = null;
        this.al = null;
        this.am = -1L;
        this.f4012a = bDLocation.f4012a;
        this.f4013b = bDLocation.f4013b;
        this.am = bDLocation.am;
        this.f4014c = bDLocation.f4014c;
        this.d = bDLocation.d;
        this.e = bDLocation.e;
        this.f = bDLocation.f;
        this.g = bDLocation.g;
        this.h = bDLocation.h;
        this.i = bDLocation.i;
        this.j = bDLocation.j;
        this.k = bDLocation.k;
        this.l = bDLocation.l;
        this.m = bDLocation.m;
        this.n = bDLocation.n;
        this.o = bDLocation.o;
        this.p = bDLocation.p;
        this.q = bDLocation.q;
        this.r = bDLocation.r;
        this.s = bDLocation.s;
        this.t = bDLocation.t;
        this.x = bDLocation.x;
        this.y = new Address.Builder().country(bDLocation.y.country).countryCode(bDLocation.y.countryCode).province(bDLocation.y.province).city(bDLocation.y.city).cityCode(bDLocation.y.cityCode).district(bDLocation.y.district).street(bDLocation.y.street).streetNumber(bDLocation.y.streetNumber).adcode(bDLocation.y.adcode).town(bDLocation.y.town).build();
        this.z = bDLocation.z;
        this.A = bDLocation.A;
        this.B = bDLocation.B;
        this.C = bDLocation.C;
        this.F = bDLocation.F;
        this.E = bDLocation.E;
        this.D = bDLocation.D;
        this.G = bDLocation.G;
        this.H = bDLocation.H;
        this.I = bDLocation.I;
        this.u = bDLocation.u;
        this.v = bDLocation.v;
        this.w = bDLocation.w;
        this.J = bDLocation.J;
        this.K = bDLocation.K;
        this.L = bDLocation.K;
        this.M = bDLocation.M;
        this.N = bDLocation.N;
        this.O = bDLocation.O;
        this.P = bDLocation.P;
        this.Q = bDLocation.Q;
        this.W = bDLocation.W;
        this.U = bDLocation.U;
        this.Z = bDLocation.Z;
        this.aa = bDLocation.aa;
        this.ab = bDLocation.ab;
        this.ac = bDLocation.ac;
        this.Y = bDLocation.Y;
        this.ag = bDLocation.ag;
        this.ah = bDLocation.ah;
        this.ai = bDLocation.ai;
        this.aj = bDLocation.aj;
        this.T = bDLocation.T;
        if (bDLocation.R != null) {
            arrayList = new ArrayList();
            for (int i = 0; i < bDLocation.R.size(); i++) {
                Poi poi = bDLocation.R.get(i);
                arrayList.add(new Poi(poi.getId(), poi.getName(), poi.getRank(), poi.getTags(), poi.getAddr()));
            }
        }
        this.R = arrayList;
        this.S = bDLocation.S;
        this.V = bDLocation.V;
        this.X = bDLocation.X;
        this.ad = bDLocation.ad;
        this.ae = bDLocation.ae;
        this.af = bDLocation.af;
        this.ak = bDLocation.ak;
        this.al = bDLocation.al;
    }

    /* JADX WARN: Removed duplicated region for block: B:217:0x048b A[Catch: Exception -> 0x077a, Error -> 0x077e, TryCatch #11 {Error -> 0x077e, blocks: (B:7:0x00b7, B:8:0x00b9, B:11:0x00ee, B:13:0x0146, B:14:0x014f, B:16:0x0157, B:17:0x0160, B:19:0x0166, B:20:0x0172, B:21:0x0176, B:24:0x017d, B:25:0x0182, B:28:0x018c, B:30:0x01bb, B:31:0x01c2, B:33:0x01c8, B:34:0x01d3, B:36:0x01d9, B:37:0x01e0, B:39:0x01e6, B:40:0x01f1, B:43:0x01fb, B:45:0x0209, B:47:0x0215, B:48:0x0218, B:50:0x021f, B:52:0x0227, B:53:0x0239, B:55:0x023f, B:57:0x025d, B:59:0x0268, B:61:0x026e, B:63:0x0277, B:64:0x0284, B:65:0x0286, B:67:0x028e, B:69:0x029a, B:70:0x029c, B:72:0x02a4, B:74:0x02b2, B:76:0x02ba, B:78:0x02c2, B:80:0x02ca, B:82:0x02d2, B:84:0x02da, B:85:0x02e1, B:87:0x02e9, B:89:0x02f5, B:91:0x02fa, B:94:0x0302, B:98:0x030d, B:100:0x0315, B:102:0x031d, B:104:0x0325, B:106:0x032d, B:108:0x0335, B:110:0x033d, B:112:0x0345, B:114:0x034d, B:116:0x0355, B:118:0x0361, B:120:0x0369, B:122:0x0374, B:124:0x037c, B:126:0x0387, B:128:0x038f, B:130:0x039a, B:132:0x03a2, B:134:0x03aa, B:136:0x03b2, B:217:0x048b, B:220:0x04d4, B:222:0x04dc, B:224:0x04ea, B:225:0x04ed, B:227:0x04f5, B:229:0x0501, B:230:0x050c, B:232:0x0514, B:234:0x0522, B:235:0x0525, B:237:0x052d, B:239:0x053b, B:240:0x053e, B:242:0x0546, B:244:0x0554, B:245:0x0557, B:247:0x055f, B:248:0x0567, B:250:0x056f, B:252:0x057b, B:253:0x057f, B:256:0x0588, B:257:0x0592, B:259:0x059a, B:261:0x05a8, B:263:0x05b8, B:266:0x05c0, B:267:0x05c3, B:269:0x05cb, B:270:0x05dc, B:272:0x05e4, B:273:0x05ec, B:275:0x05f4, B:276:0x05fc, B:278:0x0604, B:279:0x060d, B:281:0x0615, B:283:0x0625, B:285:0x062f, B:287:0x0633, B:289:0x0641, B:291:0x0649, B:293:0x0655, B:294:0x0659, B:295:0x065e, B:300:0x0668, B:302:0x0670, B:304:0x067e, B:306:0x0684, B:307:0x0690, B:308:0x0694, B:311:0x069b, B:313:0x06a6, B:314:0x06ae, B:316:0x06b6, B:331:0x06ec, B:332:0x06ef, B:341:0x0725, B:303:0x067a, B:299:0x0665, B:140:0x03da, B:142:0x03e5, B:146:0x03ee, B:152:0x03fb, B:160:0x0408, B:168:0x0415, B:176:0x0421, B:184:0x0430, B:192:0x0440, B:200:0x0452, B:214:0x0474, B:219:0x04c7, B:349:0x0739, B:350:0x073e), top: B:385:0x00b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x04c4  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x04dc A[Catch: Exception -> 0x077a, Error -> 0x077e, TryCatch #11 {Error -> 0x077e, blocks: (B:7:0x00b7, B:8:0x00b9, B:11:0x00ee, B:13:0x0146, B:14:0x014f, B:16:0x0157, B:17:0x0160, B:19:0x0166, B:20:0x0172, B:21:0x0176, B:24:0x017d, B:25:0x0182, B:28:0x018c, B:30:0x01bb, B:31:0x01c2, B:33:0x01c8, B:34:0x01d3, B:36:0x01d9, B:37:0x01e0, B:39:0x01e6, B:40:0x01f1, B:43:0x01fb, B:45:0x0209, B:47:0x0215, B:48:0x0218, B:50:0x021f, B:52:0x0227, B:53:0x0239, B:55:0x023f, B:57:0x025d, B:59:0x0268, B:61:0x026e, B:63:0x0277, B:64:0x0284, B:65:0x0286, B:67:0x028e, B:69:0x029a, B:70:0x029c, B:72:0x02a4, B:74:0x02b2, B:76:0x02ba, B:78:0x02c2, B:80:0x02ca, B:82:0x02d2, B:84:0x02da, B:85:0x02e1, B:87:0x02e9, B:89:0x02f5, B:91:0x02fa, B:94:0x0302, B:98:0x030d, B:100:0x0315, B:102:0x031d, B:104:0x0325, B:106:0x032d, B:108:0x0335, B:110:0x033d, B:112:0x0345, B:114:0x034d, B:116:0x0355, B:118:0x0361, B:120:0x0369, B:122:0x0374, B:124:0x037c, B:126:0x0387, B:128:0x038f, B:130:0x039a, B:132:0x03a2, B:134:0x03aa, B:136:0x03b2, B:217:0x048b, B:220:0x04d4, B:222:0x04dc, B:224:0x04ea, B:225:0x04ed, B:227:0x04f5, B:229:0x0501, B:230:0x050c, B:232:0x0514, B:234:0x0522, B:235:0x0525, B:237:0x052d, B:239:0x053b, B:240:0x053e, B:242:0x0546, B:244:0x0554, B:245:0x0557, B:247:0x055f, B:248:0x0567, B:250:0x056f, B:252:0x057b, B:253:0x057f, B:256:0x0588, B:257:0x0592, B:259:0x059a, B:261:0x05a8, B:263:0x05b8, B:266:0x05c0, B:267:0x05c3, B:269:0x05cb, B:270:0x05dc, B:272:0x05e4, B:273:0x05ec, B:275:0x05f4, B:276:0x05fc, B:278:0x0604, B:279:0x060d, B:281:0x0615, B:283:0x0625, B:285:0x062f, B:287:0x0633, B:289:0x0641, B:291:0x0649, B:293:0x0655, B:294:0x0659, B:295:0x065e, B:300:0x0668, B:302:0x0670, B:304:0x067e, B:306:0x0684, B:307:0x0690, B:308:0x0694, B:311:0x069b, B:313:0x06a6, B:314:0x06ae, B:316:0x06b6, B:331:0x06ec, B:332:0x06ef, B:341:0x0725, B:303:0x067a, B:299:0x0665, B:140:0x03da, B:142:0x03e5, B:146:0x03ee, B:152:0x03fb, B:160:0x0408, B:168:0x0415, B:176:0x0421, B:184:0x0430, B:192:0x0440, B:200:0x0452, B:214:0x0474, B:219:0x04c7, B:349:0x0739, B:350:0x073e), top: B:385:0x00b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x04f5 A[Catch: Exception -> 0x077a, Error -> 0x077e, TryCatch #11 {Error -> 0x077e, blocks: (B:7:0x00b7, B:8:0x00b9, B:11:0x00ee, B:13:0x0146, B:14:0x014f, B:16:0x0157, B:17:0x0160, B:19:0x0166, B:20:0x0172, B:21:0x0176, B:24:0x017d, B:25:0x0182, B:28:0x018c, B:30:0x01bb, B:31:0x01c2, B:33:0x01c8, B:34:0x01d3, B:36:0x01d9, B:37:0x01e0, B:39:0x01e6, B:40:0x01f1, B:43:0x01fb, B:45:0x0209, B:47:0x0215, B:48:0x0218, B:50:0x021f, B:52:0x0227, B:53:0x0239, B:55:0x023f, B:57:0x025d, B:59:0x0268, B:61:0x026e, B:63:0x0277, B:64:0x0284, B:65:0x0286, B:67:0x028e, B:69:0x029a, B:70:0x029c, B:72:0x02a4, B:74:0x02b2, B:76:0x02ba, B:78:0x02c2, B:80:0x02ca, B:82:0x02d2, B:84:0x02da, B:85:0x02e1, B:87:0x02e9, B:89:0x02f5, B:91:0x02fa, B:94:0x0302, B:98:0x030d, B:100:0x0315, B:102:0x031d, B:104:0x0325, B:106:0x032d, B:108:0x0335, B:110:0x033d, B:112:0x0345, B:114:0x034d, B:116:0x0355, B:118:0x0361, B:120:0x0369, B:122:0x0374, B:124:0x037c, B:126:0x0387, B:128:0x038f, B:130:0x039a, B:132:0x03a2, B:134:0x03aa, B:136:0x03b2, B:217:0x048b, B:220:0x04d4, B:222:0x04dc, B:224:0x04ea, B:225:0x04ed, B:227:0x04f5, B:229:0x0501, B:230:0x050c, B:232:0x0514, B:234:0x0522, B:235:0x0525, B:237:0x052d, B:239:0x053b, B:240:0x053e, B:242:0x0546, B:244:0x0554, B:245:0x0557, B:247:0x055f, B:248:0x0567, B:250:0x056f, B:252:0x057b, B:253:0x057f, B:256:0x0588, B:257:0x0592, B:259:0x059a, B:261:0x05a8, B:263:0x05b8, B:266:0x05c0, B:267:0x05c3, B:269:0x05cb, B:270:0x05dc, B:272:0x05e4, B:273:0x05ec, B:275:0x05f4, B:276:0x05fc, B:278:0x0604, B:279:0x060d, B:281:0x0615, B:283:0x0625, B:285:0x062f, B:287:0x0633, B:289:0x0641, B:291:0x0649, B:293:0x0655, B:294:0x0659, B:295:0x065e, B:300:0x0668, B:302:0x0670, B:304:0x067e, B:306:0x0684, B:307:0x0690, B:308:0x0694, B:311:0x069b, B:313:0x06a6, B:314:0x06ae, B:316:0x06b6, B:331:0x06ec, B:332:0x06ef, B:341:0x0725, B:303:0x067a, B:299:0x0665, B:140:0x03da, B:142:0x03e5, B:146:0x03ee, B:152:0x03fb, B:160:0x0408, B:168:0x0415, B:176:0x0421, B:184:0x0430, B:192:0x0440, B:200:0x0452, B:214:0x0474, B:219:0x04c7, B:349:0x0739, B:350:0x073e), top: B:385:0x00b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:232:0x0514 A[Catch: Exception -> 0x077a, Error -> 0x077e, TryCatch #11 {Error -> 0x077e, blocks: (B:7:0x00b7, B:8:0x00b9, B:11:0x00ee, B:13:0x0146, B:14:0x014f, B:16:0x0157, B:17:0x0160, B:19:0x0166, B:20:0x0172, B:21:0x0176, B:24:0x017d, B:25:0x0182, B:28:0x018c, B:30:0x01bb, B:31:0x01c2, B:33:0x01c8, B:34:0x01d3, B:36:0x01d9, B:37:0x01e0, B:39:0x01e6, B:40:0x01f1, B:43:0x01fb, B:45:0x0209, B:47:0x0215, B:48:0x0218, B:50:0x021f, B:52:0x0227, B:53:0x0239, B:55:0x023f, B:57:0x025d, B:59:0x0268, B:61:0x026e, B:63:0x0277, B:64:0x0284, B:65:0x0286, B:67:0x028e, B:69:0x029a, B:70:0x029c, B:72:0x02a4, B:74:0x02b2, B:76:0x02ba, B:78:0x02c2, B:80:0x02ca, B:82:0x02d2, B:84:0x02da, B:85:0x02e1, B:87:0x02e9, B:89:0x02f5, B:91:0x02fa, B:94:0x0302, B:98:0x030d, B:100:0x0315, B:102:0x031d, B:104:0x0325, B:106:0x032d, B:108:0x0335, B:110:0x033d, B:112:0x0345, B:114:0x034d, B:116:0x0355, B:118:0x0361, B:120:0x0369, B:122:0x0374, B:124:0x037c, B:126:0x0387, B:128:0x038f, B:130:0x039a, B:132:0x03a2, B:134:0x03aa, B:136:0x03b2, B:217:0x048b, B:220:0x04d4, B:222:0x04dc, B:224:0x04ea, B:225:0x04ed, B:227:0x04f5, B:229:0x0501, B:230:0x050c, B:232:0x0514, B:234:0x0522, B:235:0x0525, B:237:0x052d, B:239:0x053b, B:240:0x053e, B:242:0x0546, B:244:0x0554, B:245:0x0557, B:247:0x055f, B:248:0x0567, B:250:0x056f, B:252:0x057b, B:253:0x057f, B:256:0x0588, B:257:0x0592, B:259:0x059a, B:261:0x05a8, B:263:0x05b8, B:266:0x05c0, B:267:0x05c3, B:269:0x05cb, B:270:0x05dc, B:272:0x05e4, B:273:0x05ec, B:275:0x05f4, B:276:0x05fc, B:278:0x0604, B:279:0x060d, B:281:0x0615, B:283:0x0625, B:285:0x062f, B:287:0x0633, B:289:0x0641, B:291:0x0649, B:293:0x0655, B:294:0x0659, B:295:0x065e, B:300:0x0668, B:302:0x0670, B:304:0x067e, B:306:0x0684, B:307:0x0690, B:308:0x0694, B:311:0x069b, B:313:0x06a6, B:314:0x06ae, B:316:0x06b6, B:331:0x06ec, B:332:0x06ef, B:341:0x0725, B:303:0x067a, B:299:0x0665, B:140:0x03da, B:142:0x03e5, B:146:0x03ee, B:152:0x03fb, B:160:0x0408, B:168:0x0415, B:176:0x0421, B:184:0x0430, B:192:0x0440, B:200:0x0452, B:214:0x0474, B:219:0x04c7, B:349:0x0739, B:350:0x073e), top: B:385:0x00b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:237:0x052d A[Catch: Exception -> 0x077a, Error -> 0x077e, TryCatch #11 {Error -> 0x077e, blocks: (B:7:0x00b7, B:8:0x00b9, B:11:0x00ee, B:13:0x0146, B:14:0x014f, B:16:0x0157, B:17:0x0160, B:19:0x0166, B:20:0x0172, B:21:0x0176, B:24:0x017d, B:25:0x0182, B:28:0x018c, B:30:0x01bb, B:31:0x01c2, B:33:0x01c8, B:34:0x01d3, B:36:0x01d9, B:37:0x01e0, B:39:0x01e6, B:40:0x01f1, B:43:0x01fb, B:45:0x0209, B:47:0x0215, B:48:0x0218, B:50:0x021f, B:52:0x0227, B:53:0x0239, B:55:0x023f, B:57:0x025d, B:59:0x0268, B:61:0x026e, B:63:0x0277, B:64:0x0284, B:65:0x0286, B:67:0x028e, B:69:0x029a, B:70:0x029c, B:72:0x02a4, B:74:0x02b2, B:76:0x02ba, B:78:0x02c2, B:80:0x02ca, B:82:0x02d2, B:84:0x02da, B:85:0x02e1, B:87:0x02e9, B:89:0x02f5, B:91:0x02fa, B:94:0x0302, B:98:0x030d, B:100:0x0315, B:102:0x031d, B:104:0x0325, B:106:0x032d, B:108:0x0335, B:110:0x033d, B:112:0x0345, B:114:0x034d, B:116:0x0355, B:118:0x0361, B:120:0x0369, B:122:0x0374, B:124:0x037c, B:126:0x0387, B:128:0x038f, B:130:0x039a, B:132:0x03a2, B:134:0x03aa, B:136:0x03b2, B:217:0x048b, B:220:0x04d4, B:222:0x04dc, B:224:0x04ea, B:225:0x04ed, B:227:0x04f5, B:229:0x0501, B:230:0x050c, B:232:0x0514, B:234:0x0522, B:235:0x0525, B:237:0x052d, B:239:0x053b, B:240:0x053e, B:242:0x0546, B:244:0x0554, B:245:0x0557, B:247:0x055f, B:248:0x0567, B:250:0x056f, B:252:0x057b, B:253:0x057f, B:256:0x0588, B:257:0x0592, B:259:0x059a, B:261:0x05a8, B:263:0x05b8, B:266:0x05c0, B:267:0x05c3, B:269:0x05cb, B:270:0x05dc, B:272:0x05e4, B:273:0x05ec, B:275:0x05f4, B:276:0x05fc, B:278:0x0604, B:279:0x060d, B:281:0x0615, B:283:0x0625, B:285:0x062f, B:287:0x0633, B:289:0x0641, B:291:0x0649, B:293:0x0655, B:294:0x0659, B:295:0x065e, B:300:0x0668, B:302:0x0670, B:304:0x067e, B:306:0x0684, B:307:0x0690, B:308:0x0694, B:311:0x069b, B:313:0x06a6, B:314:0x06ae, B:316:0x06b6, B:331:0x06ec, B:332:0x06ef, B:341:0x0725, B:303:0x067a, B:299:0x0665, B:140:0x03da, B:142:0x03e5, B:146:0x03ee, B:152:0x03fb, B:160:0x0408, B:168:0x0415, B:176:0x0421, B:184:0x0430, B:192:0x0440, B:200:0x0452, B:214:0x0474, B:219:0x04c7, B:349:0x0739, B:350:0x073e), top: B:385:0x00b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0546 A[Catch: Exception -> 0x077a, Error -> 0x077e, TryCatch #11 {Error -> 0x077e, blocks: (B:7:0x00b7, B:8:0x00b9, B:11:0x00ee, B:13:0x0146, B:14:0x014f, B:16:0x0157, B:17:0x0160, B:19:0x0166, B:20:0x0172, B:21:0x0176, B:24:0x017d, B:25:0x0182, B:28:0x018c, B:30:0x01bb, B:31:0x01c2, B:33:0x01c8, B:34:0x01d3, B:36:0x01d9, B:37:0x01e0, B:39:0x01e6, B:40:0x01f1, B:43:0x01fb, B:45:0x0209, B:47:0x0215, B:48:0x0218, B:50:0x021f, B:52:0x0227, B:53:0x0239, B:55:0x023f, B:57:0x025d, B:59:0x0268, B:61:0x026e, B:63:0x0277, B:64:0x0284, B:65:0x0286, B:67:0x028e, B:69:0x029a, B:70:0x029c, B:72:0x02a4, B:74:0x02b2, B:76:0x02ba, B:78:0x02c2, B:80:0x02ca, B:82:0x02d2, B:84:0x02da, B:85:0x02e1, B:87:0x02e9, B:89:0x02f5, B:91:0x02fa, B:94:0x0302, B:98:0x030d, B:100:0x0315, B:102:0x031d, B:104:0x0325, B:106:0x032d, B:108:0x0335, B:110:0x033d, B:112:0x0345, B:114:0x034d, B:116:0x0355, B:118:0x0361, B:120:0x0369, B:122:0x0374, B:124:0x037c, B:126:0x0387, B:128:0x038f, B:130:0x039a, B:132:0x03a2, B:134:0x03aa, B:136:0x03b2, B:217:0x048b, B:220:0x04d4, B:222:0x04dc, B:224:0x04ea, B:225:0x04ed, B:227:0x04f5, B:229:0x0501, B:230:0x050c, B:232:0x0514, B:234:0x0522, B:235:0x0525, B:237:0x052d, B:239:0x053b, B:240:0x053e, B:242:0x0546, B:244:0x0554, B:245:0x0557, B:247:0x055f, B:248:0x0567, B:250:0x056f, B:252:0x057b, B:253:0x057f, B:256:0x0588, B:257:0x0592, B:259:0x059a, B:261:0x05a8, B:263:0x05b8, B:266:0x05c0, B:267:0x05c3, B:269:0x05cb, B:270:0x05dc, B:272:0x05e4, B:273:0x05ec, B:275:0x05f4, B:276:0x05fc, B:278:0x0604, B:279:0x060d, B:281:0x0615, B:283:0x0625, B:285:0x062f, B:287:0x0633, B:289:0x0641, B:291:0x0649, B:293:0x0655, B:294:0x0659, B:295:0x065e, B:300:0x0668, B:302:0x0670, B:304:0x067e, B:306:0x0684, B:307:0x0690, B:308:0x0694, B:311:0x069b, B:313:0x06a6, B:314:0x06ae, B:316:0x06b6, B:331:0x06ec, B:332:0x06ef, B:341:0x0725, B:303:0x067a, B:299:0x0665, B:140:0x03da, B:142:0x03e5, B:146:0x03ee, B:152:0x03fb, B:160:0x0408, B:168:0x0415, B:176:0x0421, B:184:0x0430, B:192:0x0440, B:200:0x0452, B:214:0x0474, B:219:0x04c7, B:349:0x0739, B:350:0x073e), top: B:385:0x00b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:247:0x055f A[Catch: Exception -> 0x077a, Error -> 0x077e, TryCatch #11 {Error -> 0x077e, blocks: (B:7:0x00b7, B:8:0x00b9, B:11:0x00ee, B:13:0x0146, B:14:0x014f, B:16:0x0157, B:17:0x0160, B:19:0x0166, B:20:0x0172, B:21:0x0176, B:24:0x017d, B:25:0x0182, B:28:0x018c, B:30:0x01bb, B:31:0x01c2, B:33:0x01c8, B:34:0x01d3, B:36:0x01d9, B:37:0x01e0, B:39:0x01e6, B:40:0x01f1, B:43:0x01fb, B:45:0x0209, B:47:0x0215, B:48:0x0218, B:50:0x021f, B:52:0x0227, B:53:0x0239, B:55:0x023f, B:57:0x025d, B:59:0x0268, B:61:0x026e, B:63:0x0277, B:64:0x0284, B:65:0x0286, B:67:0x028e, B:69:0x029a, B:70:0x029c, B:72:0x02a4, B:74:0x02b2, B:76:0x02ba, B:78:0x02c2, B:80:0x02ca, B:82:0x02d2, B:84:0x02da, B:85:0x02e1, B:87:0x02e9, B:89:0x02f5, B:91:0x02fa, B:94:0x0302, B:98:0x030d, B:100:0x0315, B:102:0x031d, B:104:0x0325, B:106:0x032d, B:108:0x0335, B:110:0x033d, B:112:0x0345, B:114:0x034d, B:116:0x0355, B:118:0x0361, B:120:0x0369, B:122:0x0374, B:124:0x037c, B:126:0x0387, B:128:0x038f, B:130:0x039a, B:132:0x03a2, B:134:0x03aa, B:136:0x03b2, B:217:0x048b, B:220:0x04d4, B:222:0x04dc, B:224:0x04ea, B:225:0x04ed, B:227:0x04f5, B:229:0x0501, B:230:0x050c, B:232:0x0514, B:234:0x0522, B:235:0x0525, B:237:0x052d, B:239:0x053b, B:240:0x053e, B:242:0x0546, B:244:0x0554, B:245:0x0557, B:247:0x055f, B:248:0x0567, B:250:0x056f, B:252:0x057b, B:253:0x057f, B:256:0x0588, B:257:0x0592, B:259:0x059a, B:261:0x05a8, B:263:0x05b8, B:266:0x05c0, B:267:0x05c3, B:269:0x05cb, B:270:0x05dc, B:272:0x05e4, B:273:0x05ec, B:275:0x05f4, B:276:0x05fc, B:278:0x0604, B:279:0x060d, B:281:0x0615, B:283:0x0625, B:285:0x062f, B:287:0x0633, B:289:0x0641, B:291:0x0649, B:293:0x0655, B:294:0x0659, B:295:0x065e, B:300:0x0668, B:302:0x0670, B:304:0x067e, B:306:0x0684, B:307:0x0690, B:308:0x0694, B:311:0x069b, B:313:0x06a6, B:314:0x06ae, B:316:0x06b6, B:331:0x06ec, B:332:0x06ef, B:341:0x0725, B:303:0x067a, B:299:0x0665, B:140:0x03da, B:142:0x03e5, B:146:0x03ee, B:152:0x03fb, B:160:0x0408, B:168:0x0415, B:176:0x0421, B:184:0x0430, B:192:0x0440, B:200:0x0452, B:214:0x0474, B:219:0x04c7, B:349:0x0739, B:350:0x073e), top: B:385:0x00b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:250:0x056f A[Catch: Exception -> 0x077a, Error -> 0x077e, TryCatch #11 {Error -> 0x077e, blocks: (B:7:0x00b7, B:8:0x00b9, B:11:0x00ee, B:13:0x0146, B:14:0x014f, B:16:0x0157, B:17:0x0160, B:19:0x0166, B:20:0x0172, B:21:0x0176, B:24:0x017d, B:25:0x0182, B:28:0x018c, B:30:0x01bb, B:31:0x01c2, B:33:0x01c8, B:34:0x01d3, B:36:0x01d9, B:37:0x01e0, B:39:0x01e6, B:40:0x01f1, B:43:0x01fb, B:45:0x0209, B:47:0x0215, B:48:0x0218, B:50:0x021f, B:52:0x0227, B:53:0x0239, B:55:0x023f, B:57:0x025d, B:59:0x0268, B:61:0x026e, B:63:0x0277, B:64:0x0284, B:65:0x0286, B:67:0x028e, B:69:0x029a, B:70:0x029c, B:72:0x02a4, B:74:0x02b2, B:76:0x02ba, B:78:0x02c2, B:80:0x02ca, B:82:0x02d2, B:84:0x02da, B:85:0x02e1, B:87:0x02e9, B:89:0x02f5, B:91:0x02fa, B:94:0x0302, B:98:0x030d, B:100:0x0315, B:102:0x031d, B:104:0x0325, B:106:0x032d, B:108:0x0335, B:110:0x033d, B:112:0x0345, B:114:0x034d, B:116:0x0355, B:118:0x0361, B:120:0x0369, B:122:0x0374, B:124:0x037c, B:126:0x0387, B:128:0x038f, B:130:0x039a, B:132:0x03a2, B:134:0x03aa, B:136:0x03b2, B:217:0x048b, B:220:0x04d4, B:222:0x04dc, B:224:0x04ea, B:225:0x04ed, B:227:0x04f5, B:229:0x0501, B:230:0x050c, B:232:0x0514, B:234:0x0522, B:235:0x0525, B:237:0x052d, B:239:0x053b, B:240:0x053e, B:242:0x0546, B:244:0x0554, B:245:0x0557, B:247:0x055f, B:248:0x0567, B:250:0x056f, B:252:0x057b, B:253:0x057f, B:256:0x0588, B:257:0x0592, B:259:0x059a, B:261:0x05a8, B:263:0x05b8, B:266:0x05c0, B:267:0x05c3, B:269:0x05cb, B:270:0x05dc, B:272:0x05e4, B:273:0x05ec, B:275:0x05f4, B:276:0x05fc, B:278:0x0604, B:279:0x060d, B:281:0x0615, B:283:0x0625, B:285:0x062f, B:287:0x0633, B:289:0x0641, B:291:0x0649, B:293:0x0655, B:294:0x0659, B:295:0x065e, B:300:0x0668, B:302:0x0670, B:304:0x067e, B:306:0x0684, B:307:0x0690, B:308:0x0694, B:311:0x069b, B:313:0x06a6, B:314:0x06ae, B:316:0x06b6, B:331:0x06ec, B:332:0x06ef, B:341:0x0725, B:303:0x067a, B:299:0x0665, B:140:0x03da, B:142:0x03e5, B:146:0x03ee, B:152:0x03fb, B:160:0x0408, B:168:0x0415, B:176:0x0421, B:184:0x0430, B:192:0x0440, B:200:0x0452, B:214:0x0474, B:219:0x04c7, B:349:0x0739, B:350:0x073e), top: B:385:0x00b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0670 A[Catch: Exception -> 0x077a, Error -> 0x077e, TryCatch #11 {Error -> 0x077e, blocks: (B:7:0x00b7, B:8:0x00b9, B:11:0x00ee, B:13:0x0146, B:14:0x014f, B:16:0x0157, B:17:0x0160, B:19:0x0166, B:20:0x0172, B:21:0x0176, B:24:0x017d, B:25:0x0182, B:28:0x018c, B:30:0x01bb, B:31:0x01c2, B:33:0x01c8, B:34:0x01d3, B:36:0x01d9, B:37:0x01e0, B:39:0x01e6, B:40:0x01f1, B:43:0x01fb, B:45:0x0209, B:47:0x0215, B:48:0x0218, B:50:0x021f, B:52:0x0227, B:53:0x0239, B:55:0x023f, B:57:0x025d, B:59:0x0268, B:61:0x026e, B:63:0x0277, B:64:0x0284, B:65:0x0286, B:67:0x028e, B:69:0x029a, B:70:0x029c, B:72:0x02a4, B:74:0x02b2, B:76:0x02ba, B:78:0x02c2, B:80:0x02ca, B:82:0x02d2, B:84:0x02da, B:85:0x02e1, B:87:0x02e9, B:89:0x02f5, B:91:0x02fa, B:94:0x0302, B:98:0x030d, B:100:0x0315, B:102:0x031d, B:104:0x0325, B:106:0x032d, B:108:0x0335, B:110:0x033d, B:112:0x0345, B:114:0x034d, B:116:0x0355, B:118:0x0361, B:120:0x0369, B:122:0x0374, B:124:0x037c, B:126:0x0387, B:128:0x038f, B:130:0x039a, B:132:0x03a2, B:134:0x03aa, B:136:0x03b2, B:217:0x048b, B:220:0x04d4, B:222:0x04dc, B:224:0x04ea, B:225:0x04ed, B:227:0x04f5, B:229:0x0501, B:230:0x050c, B:232:0x0514, B:234:0x0522, B:235:0x0525, B:237:0x052d, B:239:0x053b, B:240:0x053e, B:242:0x0546, B:244:0x0554, B:245:0x0557, B:247:0x055f, B:248:0x0567, B:250:0x056f, B:252:0x057b, B:253:0x057f, B:256:0x0588, B:257:0x0592, B:259:0x059a, B:261:0x05a8, B:263:0x05b8, B:266:0x05c0, B:267:0x05c3, B:269:0x05cb, B:270:0x05dc, B:272:0x05e4, B:273:0x05ec, B:275:0x05f4, B:276:0x05fc, B:278:0x0604, B:279:0x060d, B:281:0x0615, B:283:0x0625, B:285:0x062f, B:287:0x0633, B:289:0x0641, B:291:0x0649, B:293:0x0655, B:294:0x0659, B:295:0x065e, B:300:0x0668, B:302:0x0670, B:304:0x067e, B:306:0x0684, B:307:0x0690, B:308:0x0694, B:311:0x069b, B:313:0x06a6, B:314:0x06ae, B:316:0x06b6, B:331:0x06ec, B:332:0x06ef, B:341:0x0725, B:303:0x067a, B:299:0x0665, B:140:0x03da, B:142:0x03e5, B:146:0x03ee, B:152:0x03fb, B:160:0x0408, B:168:0x0415, B:176:0x0421, B:184:0x0430, B:192:0x0440, B:200:0x0452, B:214:0x0474, B:219:0x04c7, B:349:0x0739, B:350:0x073e), top: B:385:0x00b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:303:0x067a A[Catch: Exception -> 0x077a, Error -> 0x077e, TRY_LEAVE, TryCatch #11 {Error -> 0x077e, blocks: (B:7:0x00b7, B:8:0x00b9, B:11:0x00ee, B:13:0x0146, B:14:0x014f, B:16:0x0157, B:17:0x0160, B:19:0x0166, B:20:0x0172, B:21:0x0176, B:24:0x017d, B:25:0x0182, B:28:0x018c, B:30:0x01bb, B:31:0x01c2, B:33:0x01c8, B:34:0x01d3, B:36:0x01d9, B:37:0x01e0, B:39:0x01e6, B:40:0x01f1, B:43:0x01fb, B:45:0x0209, B:47:0x0215, B:48:0x0218, B:50:0x021f, B:52:0x0227, B:53:0x0239, B:55:0x023f, B:57:0x025d, B:59:0x0268, B:61:0x026e, B:63:0x0277, B:64:0x0284, B:65:0x0286, B:67:0x028e, B:69:0x029a, B:70:0x029c, B:72:0x02a4, B:74:0x02b2, B:76:0x02ba, B:78:0x02c2, B:80:0x02ca, B:82:0x02d2, B:84:0x02da, B:85:0x02e1, B:87:0x02e9, B:89:0x02f5, B:91:0x02fa, B:94:0x0302, B:98:0x030d, B:100:0x0315, B:102:0x031d, B:104:0x0325, B:106:0x032d, B:108:0x0335, B:110:0x033d, B:112:0x0345, B:114:0x034d, B:116:0x0355, B:118:0x0361, B:120:0x0369, B:122:0x0374, B:124:0x037c, B:126:0x0387, B:128:0x038f, B:130:0x039a, B:132:0x03a2, B:134:0x03aa, B:136:0x03b2, B:217:0x048b, B:220:0x04d4, B:222:0x04dc, B:224:0x04ea, B:225:0x04ed, B:227:0x04f5, B:229:0x0501, B:230:0x050c, B:232:0x0514, B:234:0x0522, B:235:0x0525, B:237:0x052d, B:239:0x053b, B:240:0x053e, B:242:0x0546, B:244:0x0554, B:245:0x0557, B:247:0x055f, B:248:0x0567, B:250:0x056f, B:252:0x057b, B:253:0x057f, B:256:0x0588, B:257:0x0592, B:259:0x059a, B:261:0x05a8, B:263:0x05b8, B:266:0x05c0, B:267:0x05c3, B:269:0x05cb, B:270:0x05dc, B:272:0x05e4, B:273:0x05ec, B:275:0x05f4, B:276:0x05fc, B:278:0x0604, B:279:0x060d, B:281:0x0615, B:283:0x0625, B:285:0x062f, B:287:0x0633, B:289:0x0641, B:291:0x0649, B:293:0x0655, B:294:0x0659, B:295:0x065e, B:300:0x0668, B:302:0x0670, B:304:0x067e, B:306:0x0684, B:307:0x0690, B:308:0x0694, B:311:0x069b, B:313:0x06a6, B:314:0x06ae, B:316:0x06b6, B:331:0x06ec, B:332:0x06ef, B:341:0x0725, B:303:0x067a, B:299:0x0665, B:140:0x03da, B:142:0x03e5, B:146:0x03ee, B:152:0x03fb, B:160:0x0408, B:168:0x0415, B:176:0x0421, B:184:0x0430, B:192:0x0440, B:200:0x0452, B:214:0x0474, B:219:0x04c7, B:349:0x0739, B:350:0x073e), top: B:385:0x00b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0684 A[Catch: Exception -> 0x0694, Error -> 0x077e, TryCatch #7 {Exception -> 0x0694, blocks: (B:304:0x067e, B:306:0x0684, B:307:0x0690), top: B:378:0x067e }] */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0690 A[Catch: Exception -> 0x0694, Error -> 0x077e, TRY_LEAVE, TryCatch #7 {Exception -> 0x0694, blocks: (B:304:0x067e, B:306:0x0684, B:307:0x0690), top: B:378:0x067e }] */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0698  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x06a6 A[Catch: Exception -> 0x077a, Error -> 0x077e, TryCatch #11 {Error -> 0x077e, blocks: (B:7:0x00b7, B:8:0x00b9, B:11:0x00ee, B:13:0x0146, B:14:0x014f, B:16:0x0157, B:17:0x0160, B:19:0x0166, B:20:0x0172, B:21:0x0176, B:24:0x017d, B:25:0x0182, B:28:0x018c, B:30:0x01bb, B:31:0x01c2, B:33:0x01c8, B:34:0x01d3, B:36:0x01d9, B:37:0x01e0, B:39:0x01e6, B:40:0x01f1, B:43:0x01fb, B:45:0x0209, B:47:0x0215, B:48:0x0218, B:50:0x021f, B:52:0x0227, B:53:0x0239, B:55:0x023f, B:57:0x025d, B:59:0x0268, B:61:0x026e, B:63:0x0277, B:64:0x0284, B:65:0x0286, B:67:0x028e, B:69:0x029a, B:70:0x029c, B:72:0x02a4, B:74:0x02b2, B:76:0x02ba, B:78:0x02c2, B:80:0x02ca, B:82:0x02d2, B:84:0x02da, B:85:0x02e1, B:87:0x02e9, B:89:0x02f5, B:91:0x02fa, B:94:0x0302, B:98:0x030d, B:100:0x0315, B:102:0x031d, B:104:0x0325, B:106:0x032d, B:108:0x0335, B:110:0x033d, B:112:0x0345, B:114:0x034d, B:116:0x0355, B:118:0x0361, B:120:0x0369, B:122:0x0374, B:124:0x037c, B:126:0x0387, B:128:0x038f, B:130:0x039a, B:132:0x03a2, B:134:0x03aa, B:136:0x03b2, B:217:0x048b, B:220:0x04d4, B:222:0x04dc, B:224:0x04ea, B:225:0x04ed, B:227:0x04f5, B:229:0x0501, B:230:0x050c, B:232:0x0514, B:234:0x0522, B:235:0x0525, B:237:0x052d, B:239:0x053b, B:240:0x053e, B:242:0x0546, B:244:0x0554, B:245:0x0557, B:247:0x055f, B:248:0x0567, B:250:0x056f, B:252:0x057b, B:253:0x057f, B:256:0x0588, B:257:0x0592, B:259:0x059a, B:261:0x05a8, B:263:0x05b8, B:266:0x05c0, B:267:0x05c3, B:269:0x05cb, B:270:0x05dc, B:272:0x05e4, B:273:0x05ec, B:275:0x05f4, B:276:0x05fc, B:278:0x0604, B:279:0x060d, B:281:0x0615, B:283:0x0625, B:285:0x062f, B:287:0x0633, B:289:0x0641, B:291:0x0649, B:293:0x0655, B:294:0x0659, B:295:0x065e, B:300:0x0668, B:302:0x0670, B:304:0x067e, B:306:0x0684, B:307:0x0690, B:308:0x0694, B:311:0x069b, B:313:0x06a6, B:314:0x06ae, B:316:0x06b6, B:331:0x06ec, B:332:0x06ef, B:341:0x0725, B:303:0x067a, B:299:0x0665, B:140:0x03da, B:142:0x03e5, B:146:0x03ee, B:152:0x03fb, B:160:0x0408, B:168:0x0415, B:176:0x0421, B:184:0x0430, B:192:0x0440, B:200:0x0452, B:214:0x0474, B:219:0x04c7, B:349:0x0739, B:350:0x073e), top: B:385:0x00b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:316:0x06b6 A[Catch: Exception -> 0x077a, Error -> 0x077e, TRY_LEAVE, TryCatch #11 {Error -> 0x077e, blocks: (B:7:0x00b7, B:8:0x00b9, B:11:0x00ee, B:13:0x0146, B:14:0x014f, B:16:0x0157, B:17:0x0160, B:19:0x0166, B:20:0x0172, B:21:0x0176, B:24:0x017d, B:25:0x0182, B:28:0x018c, B:30:0x01bb, B:31:0x01c2, B:33:0x01c8, B:34:0x01d3, B:36:0x01d9, B:37:0x01e0, B:39:0x01e6, B:40:0x01f1, B:43:0x01fb, B:45:0x0209, B:47:0x0215, B:48:0x0218, B:50:0x021f, B:52:0x0227, B:53:0x0239, B:55:0x023f, B:57:0x025d, B:59:0x0268, B:61:0x026e, B:63:0x0277, B:64:0x0284, B:65:0x0286, B:67:0x028e, B:69:0x029a, B:70:0x029c, B:72:0x02a4, B:74:0x02b2, B:76:0x02ba, B:78:0x02c2, B:80:0x02ca, B:82:0x02d2, B:84:0x02da, B:85:0x02e1, B:87:0x02e9, B:89:0x02f5, B:91:0x02fa, B:94:0x0302, B:98:0x030d, B:100:0x0315, B:102:0x031d, B:104:0x0325, B:106:0x032d, B:108:0x0335, B:110:0x033d, B:112:0x0345, B:114:0x034d, B:116:0x0355, B:118:0x0361, B:120:0x0369, B:122:0x0374, B:124:0x037c, B:126:0x0387, B:128:0x038f, B:130:0x039a, B:132:0x03a2, B:134:0x03aa, B:136:0x03b2, B:217:0x048b, B:220:0x04d4, B:222:0x04dc, B:224:0x04ea, B:225:0x04ed, B:227:0x04f5, B:229:0x0501, B:230:0x050c, B:232:0x0514, B:234:0x0522, B:235:0x0525, B:237:0x052d, B:239:0x053b, B:240:0x053e, B:242:0x0546, B:244:0x0554, B:245:0x0557, B:247:0x055f, B:248:0x0567, B:250:0x056f, B:252:0x057b, B:253:0x057f, B:256:0x0588, B:257:0x0592, B:259:0x059a, B:261:0x05a8, B:263:0x05b8, B:266:0x05c0, B:267:0x05c3, B:269:0x05cb, B:270:0x05dc, B:272:0x05e4, B:273:0x05ec, B:275:0x05f4, B:276:0x05fc, B:278:0x0604, B:279:0x060d, B:281:0x0615, B:283:0x0625, B:285:0x062f, B:287:0x0633, B:289:0x0641, B:291:0x0649, B:293:0x0655, B:294:0x0659, B:295:0x065e, B:300:0x0668, B:302:0x0670, B:304:0x067e, B:306:0x0684, B:307:0x0690, B:308:0x0694, B:311:0x069b, B:313:0x06a6, B:314:0x06ae, B:316:0x06b6, B:331:0x06ec, B:332:0x06ef, B:341:0x0725, B:303:0x067a, B:299:0x0665, B:140:0x03da, B:142:0x03e5, B:146:0x03ee, B:152:0x03fb, B:160:0x0408, B:168:0x0415, B:176:0x0421, B:184:0x0430, B:192:0x0440, B:200:0x0452, B:214:0x0474, B:219:0x04c7, B:349:0x0739, B:350:0x073e), top: B:385:0x00b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:327:0x06e7 A[Catch: all -> 0x06ea, TRY_LEAVE, TryCatch #3 {all -> 0x06ea, blocks: (B:319:0x06c0, B:321:0x06c6, B:323:0x06cc, B:325:0x06d0, B:327:0x06e7), top: B:371:0x06c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:365:0x06f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:396:0x059a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:409:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0227 A[Catch: Exception -> 0x077a, Error -> 0x077e, TryCatch #11 {Error -> 0x077e, blocks: (B:7:0x00b7, B:8:0x00b9, B:11:0x00ee, B:13:0x0146, B:14:0x014f, B:16:0x0157, B:17:0x0160, B:19:0x0166, B:20:0x0172, B:21:0x0176, B:24:0x017d, B:25:0x0182, B:28:0x018c, B:30:0x01bb, B:31:0x01c2, B:33:0x01c8, B:34:0x01d3, B:36:0x01d9, B:37:0x01e0, B:39:0x01e6, B:40:0x01f1, B:43:0x01fb, B:45:0x0209, B:47:0x0215, B:48:0x0218, B:50:0x021f, B:52:0x0227, B:53:0x0239, B:55:0x023f, B:57:0x025d, B:59:0x0268, B:61:0x026e, B:63:0x0277, B:64:0x0284, B:65:0x0286, B:67:0x028e, B:69:0x029a, B:70:0x029c, B:72:0x02a4, B:74:0x02b2, B:76:0x02ba, B:78:0x02c2, B:80:0x02ca, B:82:0x02d2, B:84:0x02da, B:85:0x02e1, B:87:0x02e9, B:89:0x02f5, B:91:0x02fa, B:94:0x0302, B:98:0x030d, B:100:0x0315, B:102:0x031d, B:104:0x0325, B:106:0x032d, B:108:0x0335, B:110:0x033d, B:112:0x0345, B:114:0x034d, B:116:0x0355, B:118:0x0361, B:120:0x0369, B:122:0x0374, B:124:0x037c, B:126:0x0387, B:128:0x038f, B:130:0x039a, B:132:0x03a2, B:134:0x03aa, B:136:0x03b2, B:217:0x048b, B:220:0x04d4, B:222:0x04dc, B:224:0x04ea, B:225:0x04ed, B:227:0x04f5, B:229:0x0501, B:230:0x050c, B:232:0x0514, B:234:0x0522, B:235:0x0525, B:237:0x052d, B:239:0x053b, B:240:0x053e, B:242:0x0546, B:244:0x0554, B:245:0x0557, B:247:0x055f, B:248:0x0567, B:250:0x056f, B:252:0x057b, B:253:0x057f, B:256:0x0588, B:257:0x0592, B:259:0x059a, B:261:0x05a8, B:263:0x05b8, B:266:0x05c0, B:267:0x05c3, B:269:0x05cb, B:270:0x05dc, B:272:0x05e4, B:273:0x05ec, B:275:0x05f4, B:276:0x05fc, B:278:0x0604, B:279:0x060d, B:281:0x0615, B:283:0x0625, B:285:0x062f, B:287:0x0633, B:289:0x0641, B:291:0x0649, B:293:0x0655, B:294:0x0659, B:295:0x065e, B:300:0x0668, B:302:0x0670, B:304:0x067e, B:306:0x0684, B:307:0x0690, B:308:0x0694, B:311:0x069b, B:313:0x06a6, B:314:0x06ae, B:316:0x06b6, B:331:0x06ec, B:332:0x06ef, B:341:0x0725, B:303:0x067a, B:299:0x0665, B:140:0x03da, B:142:0x03e5, B:146:0x03ee, B:152:0x03fb, B:160:0x0408, B:168:0x0415, B:176:0x0421, B:184:0x0430, B:192:0x0440, B:200:0x0452, B:214:0x0474, B:219:0x04c7, B:349:0x0739, B:350:0x073e), top: B:385:0x00b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x028e A[Catch: Exception -> 0x077a, Error -> 0x077e, TryCatch #11 {Error -> 0x077e, blocks: (B:7:0x00b7, B:8:0x00b9, B:11:0x00ee, B:13:0x0146, B:14:0x014f, B:16:0x0157, B:17:0x0160, B:19:0x0166, B:20:0x0172, B:21:0x0176, B:24:0x017d, B:25:0x0182, B:28:0x018c, B:30:0x01bb, B:31:0x01c2, B:33:0x01c8, B:34:0x01d3, B:36:0x01d9, B:37:0x01e0, B:39:0x01e6, B:40:0x01f1, B:43:0x01fb, B:45:0x0209, B:47:0x0215, B:48:0x0218, B:50:0x021f, B:52:0x0227, B:53:0x0239, B:55:0x023f, B:57:0x025d, B:59:0x0268, B:61:0x026e, B:63:0x0277, B:64:0x0284, B:65:0x0286, B:67:0x028e, B:69:0x029a, B:70:0x029c, B:72:0x02a4, B:74:0x02b2, B:76:0x02ba, B:78:0x02c2, B:80:0x02ca, B:82:0x02d2, B:84:0x02da, B:85:0x02e1, B:87:0x02e9, B:89:0x02f5, B:91:0x02fa, B:94:0x0302, B:98:0x030d, B:100:0x0315, B:102:0x031d, B:104:0x0325, B:106:0x032d, B:108:0x0335, B:110:0x033d, B:112:0x0345, B:114:0x034d, B:116:0x0355, B:118:0x0361, B:120:0x0369, B:122:0x0374, B:124:0x037c, B:126:0x0387, B:128:0x038f, B:130:0x039a, B:132:0x03a2, B:134:0x03aa, B:136:0x03b2, B:217:0x048b, B:220:0x04d4, B:222:0x04dc, B:224:0x04ea, B:225:0x04ed, B:227:0x04f5, B:229:0x0501, B:230:0x050c, B:232:0x0514, B:234:0x0522, B:235:0x0525, B:237:0x052d, B:239:0x053b, B:240:0x053e, B:242:0x0546, B:244:0x0554, B:245:0x0557, B:247:0x055f, B:248:0x0567, B:250:0x056f, B:252:0x057b, B:253:0x057f, B:256:0x0588, B:257:0x0592, B:259:0x059a, B:261:0x05a8, B:263:0x05b8, B:266:0x05c0, B:267:0x05c3, B:269:0x05cb, B:270:0x05dc, B:272:0x05e4, B:273:0x05ec, B:275:0x05f4, B:276:0x05fc, B:278:0x0604, B:279:0x060d, B:281:0x0615, B:283:0x0625, B:285:0x062f, B:287:0x0633, B:289:0x0641, B:291:0x0649, B:293:0x0655, B:294:0x0659, B:295:0x065e, B:300:0x0668, B:302:0x0670, B:304:0x067e, B:306:0x0684, B:307:0x0690, B:308:0x0694, B:311:0x069b, B:313:0x06a6, B:314:0x06ae, B:316:0x06b6, B:331:0x06ec, B:332:0x06ef, B:341:0x0725, B:303:0x067a, B:299:0x0665, B:140:0x03da, B:142:0x03e5, B:146:0x03ee, B:152:0x03fb, B:160:0x0408, B:168:0x0415, B:176:0x0421, B:184:0x0430, B:192:0x0440, B:200:0x0452, B:214:0x0474, B:219:0x04c7, B:349:0x0739, B:350:0x073e), top: B:385:0x00b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x02a4 A[Catch: Exception -> 0x077a, Error -> 0x077e, TryCatch #11 {Error -> 0x077e, blocks: (B:7:0x00b7, B:8:0x00b9, B:11:0x00ee, B:13:0x0146, B:14:0x014f, B:16:0x0157, B:17:0x0160, B:19:0x0166, B:20:0x0172, B:21:0x0176, B:24:0x017d, B:25:0x0182, B:28:0x018c, B:30:0x01bb, B:31:0x01c2, B:33:0x01c8, B:34:0x01d3, B:36:0x01d9, B:37:0x01e0, B:39:0x01e6, B:40:0x01f1, B:43:0x01fb, B:45:0x0209, B:47:0x0215, B:48:0x0218, B:50:0x021f, B:52:0x0227, B:53:0x0239, B:55:0x023f, B:57:0x025d, B:59:0x0268, B:61:0x026e, B:63:0x0277, B:64:0x0284, B:65:0x0286, B:67:0x028e, B:69:0x029a, B:70:0x029c, B:72:0x02a4, B:74:0x02b2, B:76:0x02ba, B:78:0x02c2, B:80:0x02ca, B:82:0x02d2, B:84:0x02da, B:85:0x02e1, B:87:0x02e9, B:89:0x02f5, B:91:0x02fa, B:94:0x0302, B:98:0x030d, B:100:0x0315, B:102:0x031d, B:104:0x0325, B:106:0x032d, B:108:0x0335, B:110:0x033d, B:112:0x0345, B:114:0x034d, B:116:0x0355, B:118:0x0361, B:120:0x0369, B:122:0x0374, B:124:0x037c, B:126:0x0387, B:128:0x038f, B:130:0x039a, B:132:0x03a2, B:134:0x03aa, B:136:0x03b2, B:217:0x048b, B:220:0x04d4, B:222:0x04dc, B:224:0x04ea, B:225:0x04ed, B:227:0x04f5, B:229:0x0501, B:230:0x050c, B:232:0x0514, B:234:0x0522, B:235:0x0525, B:237:0x052d, B:239:0x053b, B:240:0x053e, B:242:0x0546, B:244:0x0554, B:245:0x0557, B:247:0x055f, B:248:0x0567, B:250:0x056f, B:252:0x057b, B:253:0x057f, B:256:0x0588, B:257:0x0592, B:259:0x059a, B:261:0x05a8, B:263:0x05b8, B:266:0x05c0, B:267:0x05c3, B:269:0x05cb, B:270:0x05dc, B:272:0x05e4, B:273:0x05ec, B:275:0x05f4, B:276:0x05fc, B:278:0x0604, B:279:0x060d, B:281:0x0615, B:283:0x0625, B:285:0x062f, B:287:0x0633, B:289:0x0641, B:291:0x0649, B:293:0x0655, B:294:0x0659, B:295:0x065e, B:300:0x0668, B:302:0x0670, B:304:0x067e, B:306:0x0684, B:307:0x0690, B:308:0x0694, B:311:0x069b, B:313:0x06a6, B:314:0x06ae, B:316:0x06b6, B:331:0x06ec, B:332:0x06ef, B:341:0x0725, B:303:0x067a, B:299:0x0665, B:140:0x03da, B:142:0x03e5, B:146:0x03ee, B:152:0x03fb, B:160:0x0408, B:168:0x0415, B:176:0x0421, B:184:0x0430, B:192:0x0440, B:200:0x0452, B:214:0x0474, B:219:0x04c7, B:349:0x0739, B:350:0x073e), top: B:385:0x00b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02e9 A[Catch: Exception -> 0x077a, Error -> 0x077e, TryCatch #11 {Error -> 0x077e, blocks: (B:7:0x00b7, B:8:0x00b9, B:11:0x00ee, B:13:0x0146, B:14:0x014f, B:16:0x0157, B:17:0x0160, B:19:0x0166, B:20:0x0172, B:21:0x0176, B:24:0x017d, B:25:0x0182, B:28:0x018c, B:30:0x01bb, B:31:0x01c2, B:33:0x01c8, B:34:0x01d3, B:36:0x01d9, B:37:0x01e0, B:39:0x01e6, B:40:0x01f1, B:43:0x01fb, B:45:0x0209, B:47:0x0215, B:48:0x0218, B:50:0x021f, B:52:0x0227, B:53:0x0239, B:55:0x023f, B:57:0x025d, B:59:0x0268, B:61:0x026e, B:63:0x0277, B:64:0x0284, B:65:0x0286, B:67:0x028e, B:69:0x029a, B:70:0x029c, B:72:0x02a4, B:74:0x02b2, B:76:0x02ba, B:78:0x02c2, B:80:0x02ca, B:82:0x02d2, B:84:0x02da, B:85:0x02e1, B:87:0x02e9, B:89:0x02f5, B:91:0x02fa, B:94:0x0302, B:98:0x030d, B:100:0x0315, B:102:0x031d, B:104:0x0325, B:106:0x032d, B:108:0x0335, B:110:0x033d, B:112:0x0345, B:114:0x034d, B:116:0x0355, B:118:0x0361, B:120:0x0369, B:122:0x0374, B:124:0x037c, B:126:0x0387, B:128:0x038f, B:130:0x039a, B:132:0x03a2, B:134:0x03aa, B:136:0x03b2, B:217:0x048b, B:220:0x04d4, B:222:0x04dc, B:224:0x04ea, B:225:0x04ed, B:227:0x04f5, B:229:0x0501, B:230:0x050c, B:232:0x0514, B:234:0x0522, B:235:0x0525, B:237:0x052d, B:239:0x053b, B:240:0x053e, B:242:0x0546, B:244:0x0554, B:245:0x0557, B:247:0x055f, B:248:0x0567, B:250:0x056f, B:252:0x057b, B:253:0x057f, B:256:0x0588, B:257:0x0592, B:259:0x059a, B:261:0x05a8, B:263:0x05b8, B:266:0x05c0, B:267:0x05c3, B:269:0x05cb, B:270:0x05dc, B:272:0x05e4, B:273:0x05ec, B:275:0x05f4, B:276:0x05fc, B:278:0x0604, B:279:0x060d, B:281:0x0615, B:283:0x0625, B:285:0x062f, B:287:0x0633, B:289:0x0641, B:291:0x0649, B:293:0x0655, B:294:0x0659, B:295:0x065e, B:300:0x0668, B:302:0x0670, B:304:0x067e, B:306:0x0684, B:307:0x0690, B:308:0x0694, B:311:0x069b, B:313:0x06a6, B:314:0x06ae, B:316:0x06b6, B:331:0x06ec, B:332:0x06ef, B:341:0x0725, B:303:0x067a, B:299:0x0665, B:140:0x03da, B:142:0x03e5, B:146:0x03ee, B:152:0x03fb, B:160:0x0408, B:168:0x0415, B:176:0x0421, B:184:0x0430, B:192:0x0440, B:200:0x0452, B:214:0x0474, B:219:0x04c7, B:349:0x0739, B:350:0x073e), top: B:385:0x00b7 }] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v42 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public BDLocation(java.lang.String r26) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 1936
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.BDLocation.<init>(java.lang.String):void");
    }

    private void a(Boolean bool) {
        this.x = bool.booleanValue();
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public double getAcc() {
        return this.C;
    }

    public String getAdCode() {
        return this.y.adcode;
    }

    public String getAddrStr() {
        return this.y.address;
    }

    public Address getAddress() {
        return this.y;
    }

    public double getAltitude() {
        return this.f;
    }

    public String getBuildingID() {
        return this.A;
    }

    public String getBuildingName() {
        return this.B;
    }

    public String getCity() {
        return this.y.city;
    }

    public String getCityCode() {
        return this.y.cityCode;
    }

    public String getCoorType() {
        return this.r;
    }

    public String getCountry() {
        return this.y.country;
    }

    public String getCountryCode() {
        return this.y.countryCode;
    }

    public long getDelayTime() {
        return this.Y;
    }

    @Deprecated
    public float getDerect() {
        return this.q;
    }

    public float getDirection() {
        return this.q;
    }

    public double getDisToRealLocation() {
        return this.ag;
    }

    public String getDistrict() {
        return this.y.district;
    }

    public Bundle getExtraInfo() {
        return this.ak;
    }

    public Location getExtraLocation(String str) {
        Bundle bundle = this.V;
        if (bundle == null) {
            return null;
        }
        Parcelable parcelable = bundle.getParcelable(str);
        if (parcelable instanceof Location) {
            return (Location) parcelable;
        }
        return null;
    }

    public String getFloor() {
        return this.z;
    }

    public double[] getFusionLocInfo(String str) {
        return this.V.getDoubleArray(str);
    }

    public int getGnssAccuracyStatus() {
        return this.W;
    }

    public float getGnssBiasProb() {
        return this.af;
    }

    public int getGnssCheckStatus() {
        return this.X;
    }

    public String getGnssProvider() {
        return this.al;
    }

    @Deprecated
    public int getGpsAccuracyStatus() {
        return this.W;
    }

    @Deprecated
    public float getGpsBiasProb() {
        return this.af;
    }

    @Deprecated
    public int getGpsCheckStatus() {
        return this.X;
    }

    public int getInOutStatus() {
        return this.Q;
    }

    public int getIndoorLocationSource() {
        return this.M;
    }

    public int getIndoorLocationSurpport() {
        return this.K;
    }

    public String getIndoorLocationSurpportBuidlingID() {
        return this.O;
    }

    public String getIndoorLocationSurpportBuidlingName() {
        return this.N;
    }

    public int getIndoorNetworkState() {
        return this.L;
    }

    public String getIndoorSurpportPolygon() {
        return this.P;
    }

    public double getLatitude() {
        return this.f4014c;
    }

    public int getLocType() {
        return this.f4012a;
    }

    public String getLocTypeDescription() {
        return this.S;
    }

    public String getLocationDescribe() {
        return this.u;
    }

    public String getLocationID() {
        return this.T;
    }

    public int getLocationWhere() {
        return this.F;
    }

    public double getLongitude() {
        return this.d;
    }

    public int getMockGnssProbability() {
        return this.ai;
    }

    public int getMockGnssStrategy() {
        return this.ah;
    }

    @Deprecated
    public int getMockGpsProbability() {
        return this.ai;
    }

    @Deprecated
    public int getMockGpsStrategy() {
        return this.ah;
    }

    public String getNetworkLocationType() {
        return this.G;
    }

    public double getNrlLat() {
        return this.ab;
    }

    public double getNrlLon() {
        return this.ac;
    }

    public String getNrlResult() {
        return this.Z;
    }

    public int getOperators() {
        return this.H;
    }

    public List<Poi> getPoiList() {
        return this.R;
    }

    public PoiRegion getPoiRegion() {
        return this.ae;
    }

    public String getProvince() {
        return this.y.province;
    }

    public float getRadius() {
        return this.j;
    }

    public BDLocation getReallLocation() {
        if (getMockGpsStrategy() > 0) {
            return this.aj;
        }
        return null;
    }

    public String getRetFields(String str) {
        return this.V.getString(str);
    }

    public String getRoadLocString() {
        return this.U;
    }

    public int getSatelliteNumber() {
        this.o = true;
        return this.p;
    }

    @Deprecated
    public String getSemaAptag() {
        return this.u;
    }

    public float getSpeed() {
        return this.h;
    }

    public String getStreet() {
        return this.y.street;
    }

    public String getStreetNumber() {
        return this.y.streetNumber;
    }

    public String getTime() {
        return this.f4013b;
    }

    public long getTimeStamp() {
        return this.am;
    }

    public String getTown() {
        return this.y.town;
    }

    public String getTraffic() {
        return this.k;
    }

    public float getTrafficConfidence() {
        return this.l;
    }

    public float getTrafficSkipProb() {
        return this.n;
    }

    public int getUserIndoorState() {
        return this.J;
    }

    public String getVdrJsonString() {
        Bundle bundle = this.V;
        if (bundle == null || !bundle.containsKey("vdr")) {
            return null;
        }
        return this.V.getString("vdr");
    }

    public String getViaductResult() {
        return this.aa;
    }

    public boolean hasAddr() {
        return this.s;
    }

    public boolean hasAltitude() {
        return this.e;
    }

    public boolean hasRadius() {
        return this.i;
    }

    public boolean hasSateNumber() {
        return this.o;
    }

    public boolean hasSpeed() {
        return this.g;
    }

    public boolean isCellChangeFlag() {
        return this.x;
    }

    public boolean isInIndoorPark() {
        return this.ad;
    }

    public boolean isIndoorLocMode() {
        return this.D;
    }

    public boolean isNrlAvailable() {
        return (this.ac == Double.MIN_VALUE || this.ab == Double.MIN_VALUE) ? false : true;
    }

    public int isParkAvailable() {
        return this.E;
    }

    public int isTrafficStation() {
        return this.m;
    }

    public void setAcc(double d) {
        this.C = d;
    }

    public void setAddr(Address address) {
        if (address != null) {
            this.y = address;
            this.s = true;
        }
    }

    public void setAddrStr(String str) {
        this.t = str;
        this.s = str != null;
    }

    public void setAltitude(double d) {
        if (d < 9999.0d) {
            this.f = d;
            this.e = true;
        }
    }

    public void setBuildingID(String str) {
        this.A = str;
    }

    public void setBuildingName(String str) {
        this.B = str;
    }

    public void setCoorType(String str) {
        this.r = str;
    }

    public void setDelayTime(long j) {
        this.Y = j;
    }

    public void setDirection(float f) {
        this.q = f;
    }

    public void setDisToRealLocation(double d) {
        this.ag = d;
    }

    public void setExtraLocation(String str, Location location) {
        if (this.V == null) {
            this.V = new Bundle();
        }
        this.V.putParcelable(str, location);
    }

    public void setExtrainfo(Bundle bundle) {
        this.ak = bundle == null ? null : new Bundle(bundle);
    }

    public void setFloor(String str) {
        this.z = str;
    }

    public void setFusionLocInfo(String str, double[] dArr) {
        if (this.V == null) {
            this.V = new Bundle();
        }
        this.V.putDoubleArray(str, dArr);
    }

    public void setGnssAccuracyStatus(int i) {
        this.W = i;
    }

    public void setGnssBiasProb(float f) {
        this.af = f;
    }

    public void setGnssCheckStatus(int i) {
        this.X = i;
    }

    public void setGnssProvider(String str) {
        this.al = str;
    }

    @Deprecated
    public void setGpsAccuracyStatus(int i) {
        this.W = i;
    }

    @Deprecated
    public void setGpsBiasProb(float f) {
        this.af = f;
    }

    @Deprecated
    public void setGpsCheckStatus(int i) {
        this.X = i;
    }

    public void setInOutStatus(int i) {
        this.Q = i;
    }

    public void setIndoorLocMode(boolean z) {
        this.D = z;
    }

    public void setIndoorLocationSource(int i) {
        this.M = i;
    }

    public void setIndoorLocationSurpport(int i) {
        this.K = i;
    }

    public void setIndoorNetworkState(int i) {
        this.L = i;
    }

    public void setIndoorSurpportPolygon(String str) {
        this.P = str;
    }

    public void setIsInIndoorPark(boolean z) {
        this.ad = z;
    }

    public void setIsTrafficStation(int i) {
        this.m = i;
    }

    public void setLatitude(double d) {
        this.f4014c = d;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setLocType(int r2) {
        /*
            r1 = this;
            r1.f4012a = r2
            r0 = 66
            if (r2 == r0) goto L4e
            r0 = 67
            if (r2 == r0) goto L4b
            r0 = 167(0xa7, float:2.34E-43)
            if (r2 == r0) goto L48
            r0 = 505(0x1f9, float:7.08E-43)
            if (r2 == r0) goto L45
            switch(r2) {
                case 61: goto L36;
                case 62: goto L30;
                case 63: goto L4b;
                default: goto L15;
            }
        L15:
            switch(r2) {
                case 69: goto L2d;
                case 70: goto L2a;
                case 71: goto L27;
                default: goto L18;
            }
        L18:
            switch(r2) {
                case 160: goto L24;
                case 161: goto L21;
                case 162: goto L1e;
                default: goto L1b;
            }
        L1b:
            java.lang.String r2 = "UnKnown!"
            goto L32
        L1e:
            java.lang.String r2 = "NetWork location failed because baidu location service can not decrypt the request query, please check the so file !"
            goto L32
        L21:
            java.lang.String r2 = "NetWork location successful!"
            goto L32
        L24:
            java.lang.String r2 = "Coarse location successful"
            goto L32
        L27:
            java.lang.String r2 = "Location failed because the location service switch is not on and the location permission is not enabled"
            goto L32
        L2a:
            java.lang.String r2 = "Location failed because the location permission is not enabled"
            goto L32
        L2d:
            java.lang.String r2 = "Location failed because the location service switch is not on"
            goto L32
        L30:
            java.lang.String r2 = "Location failed beacuse we can not get any loc information!"
        L32:
            r1.setLocTypeDescription(r2)
            goto L51
        L36:
            java.lang.String r2 = "GPS location successful!"
            r1.setLocTypeDescription(r2)
            r2 = 0
            r1.setUserIndoorState(r2)
            java.lang.String r2 = "system"
            r1.setGnssProvider(r2)
            goto L51
        L45:
            java.lang.String r2 = "NetWork location failed because baidu location service check the key is unlegal, please check the key in AndroidManifest.xml !"
            goto L32
        L48:
            java.lang.String r2 = "NetWork location failed because baidu location service can not caculate the location!"
            goto L32
        L4b:
            java.lang.String r2 = "Offline location failed, please check the net (wifi/cell)!"
            goto L32
        L4e:
            java.lang.String r2 = "Offline location successful!"
            goto L32
        L51:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.baidu.location.BDLocation.setLocType(int):void");
    }

    public void setLocTypeDescription(String str) {
        this.S = str;
    }

    public void setLocationDescribe(String str) {
        this.u = str;
    }

    public void setLocationID(String str) {
        this.T = str;
    }

    public void setLocationWhere(int i) {
        this.F = i;
    }

    public void setLongitude(double d) {
        this.d = d;
    }

    public void setMockGnssProbability(int i) {
        this.ai = i;
    }

    public void setMockGnssStrategy(int i) {
        this.ah = i;
    }

    @Deprecated
    public void setMockGpsProbability(int i) {
        this.ai = i;
    }

    @Deprecated
    public void setMockGpsStrategy(int i) {
        this.ah = i;
    }

    public void setNetworkLocationType(String str) {
        this.G = str;
    }

    public void setNrlData(String str) {
        this.Z = str;
    }

    public void setOperators(int i) {
        this.H = i;
    }

    public void setParkAvailable(int i) {
        this.E = i;
    }

    public void setPoiList(List<Poi> list) {
        this.R = list;
    }

    public void setPoiRegion(PoiRegion poiRegion) {
        this.ae = poiRegion;
    }

    public void setRadius(float f) {
        this.j = f;
        this.i = true;
    }

    public void setReallLocation(BDLocation bDLocation) {
        if (getMockGpsStrategy() > 0) {
            this.aj = bDLocation;
        }
    }

    public void setRetFields(String str, String str2) {
        if (this.V == null) {
            this.V = new Bundle();
        }
        this.V.putString(str, str2);
    }

    public void setRoadLocString(float f, float f2, String str, String str2) {
        String str3;
        String str4 = ((double) f) > 0.001d ? String.format("%.2f", Float.valueOf(f)) : "";
        String str5 = ((double) f2) > 0.001d ? String.format("%.2f", Float.valueOf(f2)) : "";
        String str6 = this.Z;
        if (str6 != null) {
            Locale locale = Locale.US;
            str3 = String.format(locale, "%s|%s,%s", str6, str4, str5);
            String str7 = this.aa;
            if (str7 != null) {
                str3 = String.format(locale, "%s|%s", str3, str7);
            }
        } else {
            str3 = null;
        }
        if (str == null) {
            str = str3;
        } else if (str3 != null) {
            str = String.format(Locale.US, "%s|%s", str3, str);
        }
        if (str2 == null) {
            str2 = str;
        } else if (str != null) {
            str2 = String.format(Locale.US, "%s|%s", str, str2);
        }
        this.U = str2;
    }

    public void setSatelliteNumber(int i) {
        this.p = i;
    }

    public void setSpeed(float f) {
        this.h = f;
        this.g = true;
    }

    public void setTime(String str) {
        this.f4013b = str;
        setLocationID(i.a(str));
    }

    public void setTimeStamp(long j) {
        this.am = j;
    }

    public void setTraffic(String str) {
        this.k = str;
    }

    public void setTrafficConfidence(float f) {
        this.l = f;
    }

    public void setTrafficSkipProb(float f) {
        this.n = f;
    }

    public void setUserIndoorState(int i) {
        this.J = i;
    }

    public void setVdrJsonValue(String str) {
        if (this.V == null) {
            this.V = new Bundle();
        }
        this.V.putString("vdr", str);
    }

    public void setViaductData(String str) {
        this.aa = str;
    }

    public String toString() {
        return "&loctype=" + getLocType() + "&lat=" + getLatitude() + "&lon=" + getLongitude() + "&radius=" + getRadius() + "&biasprob=" + getGpsBiasProb() + "&altitude=" + getAltitude() + "&speed=" + getSpeed() + "&time=" + getTimeStamp() + "&extrainfo=" + getExtraInfo();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.f4012a);
        parcel.writeString(this.f4013b);
        parcel.writeLong(this.am);
        parcel.writeDouble(this.f4014c);
        parcel.writeDouble(this.d);
        parcel.writeDouble(this.f);
        parcel.writeFloat(this.h);
        parcel.writeFloat(this.j);
        parcel.writeString(this.k);
        parcel.writeFloat(this.l);
        parcel.writeInt(this.m);
        parcel.writeFloat(this.n);
        parcel.writeInt(this.p);
        parcel.writeFloat(this.q);
        parcel.writeString(this.z);
        parcel.writeInt(this.E);
        parcel.writeString(this.A);
        parcel.writeString(this.B);
        parcel.writeDouble(this.C);
        parcel.writeString(this.G);
        parcel.writeString(this.y.province);
        parcel.writeString(this.y.city);
        parcel.writeString(this.y.district);
        parcel.writeString(this.y.street);
        parcel.writeString(this.y.streetNumber);
        parcel.writeString(this.y.cityCode);
        parcel.writeString(this.y.address);
        parcel.writeString(this.y.country);
        parcel.writeString(this.y.countryCode);
        parcel.writeString(this.y.adcode);
        parcel.writeString(this.y.town);
        parcel.writeInt(this.H);
        parcel.writeString(this.I);
        parcel.writeString(this.u);
        parcel.writeString(this.v);
        parcel.writeString(this.w);
        parcel.writeInt(this.F);
        parcel.writeString(this.S);
        parcel.writeInt(this.J);
        parcel.writeInt(this.K);
        parcel.writeInt(this.L);
        parcel.writeInt(this.M);
        parcel.writeString(this.N);
        parcel.writeString(this.O);
        parcel.writeString(this.P);
        parcel.writeInt(this.Q);
        parcel.writeInt(this.W);
        parcel.writeString(this.T);
        parcel.writeInt(this.X);
        parcel.writeString(this.U);
        parcel.writeString(this.Z);
        parcel.writeString(this.aa);
        parcel.writeLong(this.Y);
        parcel.writeDouble(this.ab);
        parcel.writeDouble(this.ac);
        parcel.writeFloat(this.af);
        parcel.writeDouble(this.ag);
        parcel.writeInt(this.ah);
        parcel.writeInt(this.ai);
        parcel.writeString(this.r);
        parcel.writeString(this.al);
        parcel.writeParcelable(this.aj, i);
        parcel.writeBooleanArray(new boolean[]{this.e, this.g, this.i, this.o, this.s, this.x, this.D, this.ad});
        parcel.writeList(this.R);
        parcel.writeBundle(this.V);
        parcel.writeBundle(this.ak);
        parcel.writeParcelable(this.ae, i);
    }
}
