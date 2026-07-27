package defpackage;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.baidu.platform.comapi.map.MapBundleKey;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.netease.nimlib.sdk.msg.attachment.FileAttachment;
import io.flutter.plugin.common.MethodChannel;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class ll1 {
    public static kl1 a(Map<String, Object> map, Context context, MethodChannel.Result result) {
        String str = (String) map.get("type");
        if (str != null && str.equals("file")) {
            try {
                return kl1.b(context, Uri.fromFile(new File((String) map.get(FileAttachment.KEY_PATH))));
            } catch (IOException e) {
                Log.e("ImageError", "Getting Image failed");
                Log.e("ImageError", e.toString());
                result.error("InputImageConverterError", e.toString(), null);
                return null;
            }
        }
        if (str == null || !str.equals("bytes")) {
            result.error("InputImageConverterError", "Invalid Input Image", null);
            return null;
        }
        try {
            Map map2 = (Map) map.get("metadata");
            Object obj = map.get("bytes");
            Objects.requireNonNull(obj);
            Object obj2 = map2.get(MediaFormat.KEY_WIDTH);
            Objects.requireNonNull(obj2);
            int iIntValue = Double.valueOf(obj2.toString()).intValue();
            Object obj3 = map2.get(MediaFormat.KEY_HEIGHT);
            Objects.requireNonNull(obj3);
            int iIntValue2 = Double.valueOf(obj3.toString()).intValue();
            Object obj4 = map2.get(MapBundleKey.MapObjKey.OBJ_SS_ARROW_ROTATION);
            Objects.requireNonNull(obj4);
            int i = Integer.parseInt(obj4.toString());
            Object obj5 = map2.get("image_format");
            Objects.requireNonNull(obj5);
            return kl1.a((byte[]) obj, iIntValue, iIntValue2, i, Integer.parseInt(obj5.toString()));
        } catch (Exception e2) {
            Log.e("ImageError", "Getting Image failed");
            Log.e("ImageError", e2.toString());
            result.error("InputImageConverterError", e2.toString(), null);
            return null;
        }
    }
}
