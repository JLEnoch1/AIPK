package defpackage;

import org.android.agoo.common.AgooConstants;

/* JADX INFO: loaded from: classes3.dex */
public class ej1 {
    public static int a(String str) {
        str.hashCode();
        switch (str) {
            case "BitmapMemoryCacheGetProducer":
            case "BitmapMemoryCacheProducer":
                return 5;
            case "LocalResourceFetchProducer":
            case "LocalFileFetchProducer":
            case "LocalAssetFetchProducer":
            case "DataFetchProducer":
            case "LocalContentUriThumbnailFetchProducer":
            case "LocalContentUriFetchProducer":
                return 6;
            case "EncodedMemoryCacheProducer":
                return 4;
            case "NetworkFetchProducer":
                return 2;
            case "DiskCacheProducer":
                return 3;
            default:
                return 1;
        }
    }

    public static String b(int i) {
        return i != 2 ? i != 3 ? i != 4 ? i != 5 ? i != 6 ? "unknown" : AgooConstants.MESSAGE_LOCAL : "memory_bitmap" : "memory_encoded" : "disk" : "network";
    }
}
