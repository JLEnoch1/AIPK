package xyz.adscope.common.v2.location;

/* JADX INFO: loaded from: classes6.dex */
public interface ILocation {

    public enum CoordinateType {
        WGS_84("WGS84"),
        GCJ_02("GCJ02"),
        BD_09("BD09");

        private final String type;

        CoordinateType(String str) {
            this.type = str;
        }

        public String getType() {
            return this.type;
        }
    }

    CoordinateType getCoordinateType();

    double getLatitude();

    long getLocationTimestamp();

    double getLongitude();
}
