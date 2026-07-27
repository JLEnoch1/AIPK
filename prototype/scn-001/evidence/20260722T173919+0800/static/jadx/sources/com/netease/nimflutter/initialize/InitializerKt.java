package com.netease.nimflutter.initialize;

import com.netease.nimflutter.FLTConvertKt;
import com.netease.nimlib.sdk.NosTokenSceneConfig;
import com.netease.nimlib.sdk.SDKOptions;
import com.netease.nimlib.sdk.mixpush.MixPushConfig;
import com.taobao.accs.common.Constants;
import defpackage.e31;
import defpackage.pn1;
import defpackage.t43;
import defpackage.ws1;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.z;
import kotlin.jvm.internal.PropertyReference0Impl;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
public final class InitializerKt {
    static final /* synthetic */ ws1<Object>[] $$delegatedProperties = {t43.g(new PropertyReference0Impl(InitializerKt.class, "nosSceneConfig", "<v#0>", 1)), t43.g(new PropertyReference0Impl(InitializerKt.class, "serverConfig", "<v#1>", 1)), t43.g(new PropertyReference0Impl(InitializerKt.class, "extras", "<v#2>", 1)), t43.g(new PropertyReference0Impl(InitializerKt.class, "mixPushConfig", "<v#3>", 1)), t43.g(new PropertyReference0Impl(InitializerKt.class, "notificationConfig", "<v#4>", 1))};

    public static final SDKOptions configureWithMap(SDKOptions sDKOptions, Map<String, ?> map) {
        pn1.f(sDKOptions, "<this>");
        pn1.f(map, "configurations");
        Map mapB = z.b(map, new e31<String, Object>() { // from class: com.netease.nimflutter.initialize.InitializerKt$configureWithMap$1$args$1
            @Override // defpackage.e31
            public final Object invoke(String str) {
                pn1.f(str, "it");
                return null;
            }
        });
        Object obj = map.get(Constants.KEY_APP_KEY);
        pn1.d(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        sDKOptions.appKey = str;
        pn1.e(str, Constants.KEY_APP_KEY);
        if (!(str.length() > 0)) {
            throw new IllegalArgumentException("AppKey cannot be empty!".toString());
        }
        Object obj2 = map.get("useAssetServerAddressConfig");
        if (obj2 == null) {
            obj2 = Boolean.FALSE;
        }
        pn1.d(obj2, "null cannot be cast to non-null type kotlin.Boolean");
        sDKOptions.useAssetServerAddressConfig = ((Boolean) obj2).booleanValue();
        sDKOptions.sdkStorageRootPath = (String) map.get("sdkRootDir");
        Object obj3 = map.get("cdnTrackInterval");
        if (obj3 == null) {
            obj3 = 3000;
        }
        pn1.d(obj3, "null cannot be cast to non-null type kotlin.Number");
        sDKOptions.cdnRequestDataInterval = ((Number) obj3).intValue();
        sDKOptions.loginCustomTag = (String) map.get("loginCustomTag");
        Object obj4 = map.get("enableDatabaseBackup");
        if (obj4 == null) {
            obj4 = Boolean.FALSE;
        }
        pn1.d(obj4, "null cannot be cast to non-null type kotlin.Boolean");
        sDKOptions.enableDatabaseBackup = ((Boolean) obj4).booleanValue();
        Object obj5 = map.get("shouldSyncUnreadCount");
        if (obj5 == null) {
            obj5 = Boolean.FALSE;
        }
        pn1.d(obj5, "null cannot be cast to non-null type kotlin.Boolean");
        sDKOptions.sessionReadAck = ((Boolean) obj5).booleanValue();
        Object obj6 = map.get("shouldConsiderRevokedMessageUnreadCount");
        if (obj6 == null) {
            obj6 = Boolean.FALSE;
        }
        pn1.d(obj6, "null cannot be cast to non-null type kotlin.Boolean");
        sDKOptions.shouldConsiderRevokedMessageUnreadCount = ((Boolean) obj6).booleanValue();
        Object obj7 = map.get("enableTeamMessageReadReceipt");
        if (obj7 == null) {
            obj7 = Boolean.FALSE;
        }
        pn1.d(obj7, "null cannot be cast to non-null type kotlin.Boolean");
        sDKOptions.enableTeamMsgAck = ((Boolean) obj7).booleanValue();
        Object obj8 = map.get("shouldTeamNotificationMessageMarkUnread");
        if (obj8 == null) {
            obj8 = Boolean.FALSE;
        }
        pn1.d(obj8, "null cannot be cast to non-null type kotlin.Boolean");
        sDKOptions.teamNotificationMessageMarkUnread = ((Boolean) obj8).booleanValue();
        Object obj9 = map.get("enableAnimatedImageThumbnail");
        if (obj9 == null) {
            obj9 = Boolean.FALSE;
        }
        pn1.d(obj9, "null cannot be cast to non-null type kotlin.Boolean");
        sDKOptions.animatedImageThumbnailEnabled = ((Boolean) obj9).booleanValue();
        Object obj10 = map.get("enablePreloadMessageAttachment");
        if (obj10 == null) {
            obj10 = Boolean.TRUE;
        }
        pn1.d(obj10, "null cannot be cast to non-null type kotlin.Boolean");
        sDKOptions.preloadAttach = ((Boolean) obj10).booleanValue();
        Object obj11 = map.get("shouldSyncStickTopSessionInfos");
        if (obj11 == null) {
            obj11 = Boolean.FALSE;
        }
        pn1.d(obj11, "null cannot be cast to non-null type kotlin.Boolean");
        sDKOptions.notifyStickTopSession = ((Boolean) obj11).booleanValue();
        Object obj12 = map.get("enableReportLogAutomatically");
        if (obj12 == null) {
            obj12 = Boolean.FALSE;
        }
        pn1.d(obj12, "null cannot be cast to non-null type kotlin.Boolean");
        sDKOptions.reportImLog = ((Boolean) obj12).booleanValue();
        if (configureWithMap$lambda$29$lambda$12(mapB) != null) {
            NosTokenSceneConfig nosTokenSceneConfig = new NosTokenSceneConfig();
            Map<String, Number> mapConfigureWithMap$lambda$29$lambda$12 = configureWithMap$lambda$29$lambda$12(mapB);
            pn1.c(mapConfigureWithMap$lambda$29$lambda$12);
            for (Map.Entry<String, Number> entry : mapConfigureWithMap$lambda$29$lambda$12.entrySet()) {
                nosTokenSceneConfig.appendCustomScene(entry.getKey(), entry.getValue().intValue());
            }
            sDKOptions.mNosTokenSceneConfig = nosTokenSceneConfig;
        }
        if (configureWithMap$lambda$29$lambda$15(mapB) != null) {
            sDKOptions.serverConfig = FLTConvertKt.convertToNIMServerAddresses(configureWithMap$lambda$29$lambda$15(mapB));
        }
        Map<String, Object> mapConfigureWithMap$lambda$29$lambda$16 = configureWithMap$lambda$29$lambda$16(mapB);
        sDKOptions.flutterSdkVersion = (String) (mapConfigureWithMap$lambda$29$lambda$16 != null ? mapConfigureWithMap$lambda$29$lambda$16.get("versionName") : null);
        Object obj13 = map.get("improveSDKProcessPriority");
        if (obj13 == null) {
            obj13 = Boolean.TRUE;
        }
        pn1.d(obj13, "null cannot be cast to non-null type kotlin.Boolean");
        sDKOptions.improveSDKProcessPriority = ((Boolean) obj13).booleanValue();
        Object obj14 = map.get("preLoadServers");
        if (obj14 == null) {
            obj14 = Boolean.TRUE;
        }
        pn1.d(obj14, "null cannot be cast to non-null type kotlin.Boolean");
        sDKOptions.preLoadServers = ((Boolean) obj14).booleanValue();
        Object obj15 = map.get("reducedIM");
        if (obj15 == null) {
            obj15 = Boolean.FALSE;
        }
        pn1.d(obj15, "null cannot be cast to non-null type kotlin.Boolean");
        sDKOptions.reducedIM = ((Boolean) obj15).booleanValue();
        Object obj16 = map.get("enableFcs");
        if (obj16 == null) {
            obj16 = Boolean.TRUE;
        }
        pn1.d(obj16, "null cannot be cast to non-null type kotlin.Boolean");
        sDKOptions.enableFcs = ((Boolean) obj16).booleanValue();
        Object obj17 = map.get("checkManifestConfig");
        if (obj17 == null) {
            obj17 = Boolean.FALSE;
        }
        pn1.d(obj17, "null cannot be cast to non-null type kotlin.Boolean");
        sDKOptions.checkManifestConfig = ((Boolean) obj17).booleanValue();
        Object obj18 = map.get("disableAwake");
        if (obj18 == null) {
            obj18 = Boolean.FALSE;
        }
        pn1.d(obj18, "null cannot be cast to non-null type kotlin.Boolean");
        sDKOptions.disableAwake = ((Boolean) obj18).booleanValue();
        Object obj19 = map.get("fetchServerTimeInterval");
        if (obj19 == null) {
            obj19 = 1000;
        }
        pn1.d(obj19, "null cannot be cast to non-null type kotlin.Number");
        sDKOptions.fetchServerTimeInterval = ((Number) obj19).longValue();
        sDKOptions.customPushContentType = (String) map.get("customPushContentType");
        sDKOptions.databaseEncryptKey = (String) map.get("databaseEncryptKey");
        Object obj20 = map.get("thumbnailSize");
        if (obj20 == null) {
            obj20 = 350;
        }
        pn1.d(obj20, "null cannot be cast to non-null type kotlin.Number");
        sDKOptions.thumbnailSize = ((Number) obj20).intValue();
        Object obj21 = map.get("enabledQChatMessageCache");
        if (obj21 == null) {
            obj21 = Boolean.FALSE;
        }
        pn1.d(obj21, "null cannot be cast to non-null type kotlin.Boolean");
        sDKOptions.enabledQChatMessageCache = ((Boolean) obj21).booleanValue();
        if (configureWithMap$lambda$29$lambda$26(mapB) != null) {
            Map<String, ?> mapConfigureWithMap$lambda$29$lambda$26 = configureWithMap$lambda$29$lambda$26(mapB);
            pn1.c(mapConfigureWithMap$lambda$29$lambda$26);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, ?> entry2 : mapConfigureWithMap$lambda$29$lambda$26.entrySet()) {
                if (entry2.getValue() != null) {
                    linkedHashMap.put(entry2.getKey(), entry2.getValue());
                }
            }
            sDKOptions.mixPushConfig = MixPushConfig.fromJson(new JSONObject(linkedHashMap));
        }
        if (configureWithMap$lambda$29$lambda$28(mapB) != null) {
            sDKOptions.statusBarNotificationConfig = FLTConvertKt.convertToStatusBarNotificationConfig(configureWithMap$lambda$29$lambda$28(mapB));
        }
        sDKOptions.enableLoseConnection = true;
        return sDKOptions;
    }

    private static final Map<String, Number> configureWithMap$lambda$29$lambda$12(Map<String, ? extends Object> map) {
        return (Map) z.a(map, $$delegatedProperties[0].getName());
    }

    private static final Map<String, ?> configureWithMap$lambda$29$lambda$15(Map<String, ? extends Object> map) {
        return (Map) z.a(map, $$delegatedProperties[1].getName());
    }

    private static final Map<String, Object> configureWithMap$lambda$29$lambda$16(Map<String, ? extends Object> map) {
        return (Map) z.a(map, $$delegatedProperties[2].getName());
    }

    private static final Map<String, ?> configureWithMap$lambda$29$lambda$26(Map<String, ? extends Object> map) {
        return (Map) z.a(map, $$delegatedProperties[3].getName());
    }

    private static final Map<String, Object> configureWithMap$lambda$29$lambda$28(Map<String, ? extends Object> map) {
        return (Map) z.a(map, $$delegatedProperties[4].getName());
    }
}
