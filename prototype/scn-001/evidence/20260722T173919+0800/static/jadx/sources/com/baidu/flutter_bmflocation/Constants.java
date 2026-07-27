package com.baidu.flutter_bmflocation;

/* JADX INFO: loaded from: classes.dex */
public class Constants {
    public static final String ERROR_KEY = "errorCode";
    public static final String RESULT_KEY = "result";

    public static class MethodChannelName {
        public static final String GEOFENCE_CHANNEL = "flutter_bmfgeofence";
        public static final String LOCATION_CHANNEL = "flutter_bmflocation";
    }

    public static class MethodID {
        public static final String LOCATION_CIRCLEGEOFENCE = "flutter_bmfgeofence/circleGeofence";
        public static final String LOCATION_GEOFENCECALLBACK = "flutter_bmfgeofence/geofenceCallback";
        public static final String LOCATION_GETALLGEOFENCEID = "flutter_bmfgeofence/getAllGeofenceId";
        public static final String LOCATION_MONITORGEOFENCE = "flutter_bmfgeofence/monitorGeofence";
        public static final String LOCATION_NERWORKSTATE = "flutter_bmflocation/networkState";
        public static final String LOCATION_POLYGONGEOFENCE = "flutter_bmfgeofence/polygonGeofence";
        public static final String LOCATION_REMOVEGEOFENCE = "flutter_bmfgeofence/removeAllGeofence";
        public static final String LOCATION_SERIESLOC = "flutter_bmflocation/seriesLocation";
        public static final String LOCATION_SETAGREEPRIVACY = "flutter_bmflocation/setAgreePrivacy";
        public static final String LOCATION_SETOPTIONS = "flutter_bmflocation/setOptions";
        public static final String LOCATION_STARTHEADING = "flutter_bmflocation/startUpdatingHeading";
        public static final String LOCATION_STOPHEADING = "flutter_bmflocation/stopUpdatingHeading";
        public static final String LOCATION_STOPLOC = "flutter_bmflocation/stopLocation";
    }
}
