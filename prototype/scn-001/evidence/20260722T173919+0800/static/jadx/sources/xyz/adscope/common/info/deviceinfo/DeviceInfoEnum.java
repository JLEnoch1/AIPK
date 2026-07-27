package xyz.adscope.common.info.deviceinfo;

import xyz.adscope.common.v2.dev.DeviceInfoConstants;

/* JADX INFO: loaded from: classes6.dex */
public class DeviceInfoEnum {

    enum CARRIER_TYPE {
        CARRIER_CMCC(DeviceInfoConstants.CarrierType.CARRIER_CMCC),
        CARRIER_CUCC(DeviceInfoConstants.CarrierType.CARRIER_CUCC),
        CARRIER_CTCC(DeviceInfoConstants.CarrierType.CARRIER_CTCC),
        CARRIER_UNKNOWN(DeviceInfoConstants.CarrierType.CARRIER_UNKNOWN);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f28002a;

        CARRIER_TYPE(String str) {
            this.f28002a = str;
        }

        public String getValue() {
            return this.f28002a;
        }
    }

    enum CONNECT_TYPE {
        CONNECT_TYPE_UNKNOWN(0, "unknown"),
        CONNECT_TYPE_WIFI(1, "wifi"),
        CONNECT_TYPE_2G(2, "2G"),
        CONNECT_TYPE_3G(3, "3G"),
        CONNECT_TYPE_4G(4, "4G"),
        CONNECT_TYPE_5G(5, "5G");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f28004a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f28005b;

        CONNECT_TYPE(int i, String str) {
            this.f28004a = i;
            this.f28005b = str;
        }

        public int getCode() {
            return this.f28004a;
        }

        public String getValue() {
            return this.f28005b;
        }
    }

    public enum DEVICE_COUNTRY_TYPE {
        COUNTRY_OTHER_TYPE(0, "OTHER"),
        COUNTRY_CHINA_TYPE(1, "CN");


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f28007a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f28008b;

        DEVICE_COUNTRY_TYPE(int i, String str) {
            this.f28007a = i;
            this.f28008b = str;
        }

        public int getCode() {
            return this.f28007a;
        }

        public String getCountry() {
            return this.f28008b;
        }
    }

    enum DEVICE_TYPE {
        TYPE_PHONE(100),
        TYPE_TABLET(101);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f28010a;

        DEVICE_TYPE(int i) {
            this.f28010a = i;
        }

        public int getCode() {
            return this.f28010a;
        }
    }

    enum OS_TYPE {
        CONNECT_TYPE_UNKNOWN(0),
        OS_ANDROID(2),
        OS_IOS_TV(3),
        OS_IOS(13),
        OS_PS4(22);


        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f28012a;

        OS_TYPE(int i) {
            this.f28012a = i;
        }

        public int getCode() {
            return this.f28012a;
        }
    }
}
