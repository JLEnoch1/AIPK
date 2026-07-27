package com.baidu.mapapi.search.poi;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.huawei.hms.support.hianalytics.HiAnalyticsConstant;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class PoiFilter implements Parcelable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f5038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f5039c;
    private String d;
    private String e;
    private String f;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Map<SortName, String> f5037a = new HashMap();
    public static final Parcelable.Creator<PoiFilter> CREATOR = new a();

    public static final class Builder {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f5040a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f5041b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f5042c;
        private String d;
        private String e;

        public Builder() {
            PoiFilter.f5037a.put(SortName.HotelSortName.DEFAULT, "default");
            PoiFilter.f5037a.put(SortName.HotelSortName.HOTEL_LEVEL, MapBundleKey.MapObjKey.OBJ_LEVEL);
            PoiFilter.f5037a.put(SortName.HotelSortName.HOTEL_PRICE, "price");
            PoiFilter.f5037a.put(SortName.HotelSortName.HOTEL_DISTANCE, "distance");
            PoiFilter.f5037a.put(SortName.HotelSortName.HOTEL_HEALTH_SCORE, "health_score");
            PoiFilter.f5037a.put(SortName.HotelSortName.HOTEL_TOTAL_SCORE, "total_score");
            PoiFilter.f5037a.put(SortName.CaterSortName.DEFAULT, "default");
            PoiFilter.f5037a.put(SortName.CaterSortName.CATER_DISTANCE, "distance");
            PoiFilter.f5037a.put(SortName.CaterSortName.CATER_PRICE, "price");
            PoiFilter.f5037a.put(SortName.CaterSortName.CATER_OVERALL_RATING, "overall_rating");
            PoiFilter.f5037a.put(SortName.CaterSortName.CATER_SERVICE_RATING, "service_rating");
            PoiFilter.f5037a.put(SortName.CaterSortName.CATER_TASTE_RATING, "taste_rating");
            PoiFilter.f5037a.put(SortName.LifeSortName.DEFAULT, "default");
            PoiFilter.f5037a.put(SortName.LifeSortName.PRICE, "price");
            PoiFilter.f5037a.put(SortName.LifeSortName.LIFE_COMMENT_RATING, "comment_num");
            PoiFilter.f5037a.put(SortName.LifeSortName.LIFE_OVERALL_RATING, "overall_rating");
            PoiFilter.f5037a.put(SortName.LifeSortName.DISTANCE, "distance");
        }

        public PoiFilter build() {
            return new PoiFilter(this.f5040a, this.f5041b, this.f5042c, this.e, this.d);
        }

        public Builder industryType(IndustryType industryType) {
            int i = b.f5047a[industryType.ordinal()];
            if (i == 1) {
                this.f5040a = "hotel";
            } else if (i == 2) {
                this.f5040a = "cater";
            } else if (i != 3) {
                this.f5040a = "";
            } else {
                this.f5040a = "life";
            }
            return this;
        }

        public Builder isDiscount(boolean z) {
            if (z) {
                this.e = "1";
            } else {
                this.e = "0";
            }
            return this;
        }

        public Builder isGroupon(boolean z) {
            if (z) {
                this.d = "1";
            } else {
                this.d = "0";
            }
            return this;
        }

        public Builder sortName(SortName sortName) {
            if (sortName != null) {
                this.f5041b = (String) PoiFilter.f5037a.get(sortName);
            }
            return this;
        }

        public Builder sortRule(int i) {
            this.f5042c = i + "";
            return this;
        }
    }

    public enum IndustryType {
        HOTEL,
        CATER,
        LIFE
    }

    public interface SortName {

        public enum CaterSortName implements SortName {
            DEFAULT,
            CATER_PRICE,
            CATER_DISTANCE,
            CATER_TASTE_RATING,
            CATER_OVERALL_RATING,
            CATER_SERVICE_RATING
        }

        public enum HotelSortName implements SortName {
            DEFAULT,
            HOTEL_PRICE,
            HOTEL_DISTANCE,
            HOTEL_TOTAL_SCORE,
            HOTEL_LEVEL,
            HOTEL_HEALTH_SCORE
        }

        public enum LifeSortName implements SortName {
            DEFAULT,
            PRICE,
            DISTANCE,
            LIFE_OVERALL_RATING,
            LIFE_COMMENT_RATING
        }
    }

    static class a implements Parcelable.Creator<PoiFilter> {
        a() {
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PoiFilter createFromParcel(Parcel parcel) {
            return new PoiFilter(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PoiFilter[] newArray(int i) {
            return new PoiFilter[i];
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f5047a;

        static {
            int[] iArr = new int[IndustryType.values().length];
            f5047a = iArr;
            try {
                iArr[IndustryType.HOTEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5047a[IndustryType.CATER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5047a[IndustryType.LIFE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    PoiFilter(String str, String str2, String str3, String str4, String str5) {
        this.f5038b = str;
        this.f5039c = str2;
        this.d = str3;
        this.f = str4;
        this.e = str5;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(this.f5038b)) {
            sb.append("industry_type:");
            sb.append(this.f5038b);
            sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        }
        if (!TextUtils.isEmpty(this.f5039c)) {
            sb.append("sort_name:");
            sb.append(this.f5039c);
            sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        }
        if (!TextUtils.isEmpty(this.d)) {
            sb.append("sort_rule:");
            sb.append(this.d);
            sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        }
        if (!TextUtils.isEmpty(this.f)) {
            sb.append("discount:");
            sb.append(this.f);
            sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        }
        if (!TextUtils.isEmpty(this.e)) {
            sb.append("groupon:");
            sb.append(this.e);
            sb.append(HiAnalyticsConstant.REPORT_VAL_SEPARATOR);
        }
        if (!TextUtils.isEmpty(sb.toString())) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.f5038b);
        parcel.writeString(this.f5039c);
        parcel.writeString(this.d);
        parcel.writeString(this.f);
        parcel.writeString(this.e);
    }

    protected PoiFilter(Parcel parcel) {
        this.f5038b = "";
        this.f5039c = "";
        this.d = "";
        this.e = "";
        this.f = "";
        this.f5038b = parcel.readString();
        this.f5039c = parcel.readString();
        this.d = parcel.readString();
        this.f = parcel.readString();
        this.e = parcel.readString();
    }
}
