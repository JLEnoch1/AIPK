package xyz.adscope.common.network;

import anet.channel.request.Request;
import java.util.Locale;

/* JADX INFO: loaded from: classes6.dex */
public enum RequestMethod {
    GET("GET"),
    POST("POST"),
    PUT("PUT"),
    DELETE("DELETE"),
    HEAD(Request.Method.HEAD),
    PATCH("PATCH"),
    OPTIONS(Request.Method.OPTION),
    TRACE("TRACE");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f28074a;

    /* JADX INFO: renamed from: xyz.adscope.common.network.RequestMethod$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f28075a;

        static {
            int[] iArr = new int[RequestMethod.values().length];
            f28075a = iArr;
            try {
                iArr[RequestMethod.POST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28075a[RequestMethod.PUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f28075a[RequestMethod.PATCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f28075a[RequestMethod.DELETE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    RequestMethod(String str) {
        this.f28074a = str;
    }

    public static RequestMethod reverse(String str) {
        String upperCase = str.toUpperCase(Locale.ENGLISH);
        upperCase.hashCode();
        switch (upperCase) {
            case "OPTIONS":
                return OPTIONS;
            case "GET":
                return GET;
            case "PUT":
                return PUT;
            case "HEAD":
                return HEAD;
            case "POST":
                return POST;
            case "PATCH":
                return PATCH;
            case "TRACE":
                return TRACE;
            case "DELETE":
                return DELETE;
            default:
                return GET;
        }
    }

    public boolean allowBody() {
        int i = AnonymousClass1.f28075a[ordinal()];
        return i == 1 || i == 2 || i == 3 || i == 4;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f28074a;
    }
}
