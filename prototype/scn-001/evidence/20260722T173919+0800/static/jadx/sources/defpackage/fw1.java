package defpackage;

import android.content.Context;
import android.net.Uri;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.core.location.LocationRequestCompat;
import com.bykv.vk.component.ttvideo.player.MediaFormat;
import com.huawei.hms.framework.common.ContainerUtils;
import com.luck.picture.lib.config.PictureSelectionConfig;
import com.luck.picture.lib.entity.LocalMediaFolder;
import com.umeng.analytics.pro.bx;
import java.io.File;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
@Deprecated
public final class fw1 {
    private static final String d = "fw1";
    private static final Uri e = MediaStore.Files.getContentUri("external");
    private static final String[] f = {bx.d, "_data", "mime_type", MediaFormat.KEY_WIDTH, MediaFormat.KEY_HEIGHT, "duration", "_size", "bucket_display_name", "_display_name", "bucket_id"};
    private static final String[] g = {String.valueOf(1), String.valueOf(3)};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f21383a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f21384b = md3.a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private PictureSelectionConfig f21385c = PictureSelectionConfig.c();

    public fw1(Context context) {
        this.f21383a = context.getApplicationContext();
    }

    private String b(long j, long j2) {
        int i = this.f21385c.v;
        long jMin = i == 0 ? LocationRequestCompat.PASSIVE_INTERVAL : i;
        if (j != 0) {
            jMin = Math.min(jMin, j);
        }
        Locale locale = Locale.CHINA;
        Object[] objArr = new Object[3];
        objArr[0] = Long.valueOf(Math.max(j2, this.f21385c.w));
        objArr[1] = Math.max(j2, (long) this.f21385c.w) == 0 ? "" : ContainerUtils.KEY_VALUE_DELIMITER;
        objArr[2] = Long.valueOf(jMin);
        return String.format(locale, "%d <%s duration and duration <= %d", objArr);
    }

    private LocalMediaFolder c(String str, String str2, List<LocalMediaFolder> list) {
        if (!this.f21385c.g1) {
            for (LocalMediaFolder localMediaFolder : list) {
                String strH = localMediaFolder.h();
                if (!TextUtils.isEmpty(strH) && strH.equals(str2)) {
                    return localMediaFolder;
                }
            }
            LocalMediaFolder localMediaFolder2 = new LocalMediaFolder();
            localMediaFolder2.x(str2);
            localMediaFolder2.u(str);
            list.add(localMediaFolder2);
            return localMediaFolder2;
        }
        File parentFile = new File(str).getParentFile();
        for (LocalMediaFolder localMediaFolder3 : list) {
            String strH2 = localMediaFolder3.h();
            if (!TextUtils.isEmpty(strH2) && parentFile != null && strH2.equals(parentFile.getName())) {
                return localMediaFolder3;
            }
        }
        LocalMediaFolder localMediaFolder4 = new LocalMediaFolder();
        localMediaFolder4.x(parentFile != null ? parentFile.getName() : "");
        localMediaFolder4.u(str);
        list.add(localMediaFolder4);
        return localMediaFolder4;
    }

    private String d(long j) {
        return e.buildUpon().appendPath(h64.e(Long.valueOf(j))).build().toString();
    }

    private String e() {
        PictureSelectionConfig pictureSelectionConfig = this.f21385c;
        int i = pictureSelectionConfig.f13110a;
        if (i == 0) {
            return g(b(0L, 0L), this.f21385c.Q);
        }
        if (i == 1) {
            if (TextUtils.isEmpty(pictureSelectionConfig.i)) {
                return this.f21385c.Q ? "media_type=? AND _size>0" : "media_type=? AND _size>0 AND mime_type!='image/gif'";
            }
            return "media_type=? AND _size>0 AND mime_type='" + this.f21385c.i + "'";
        }
        if (i == 2) {
            if (TextUtils.isEmpty(pictureSelectionConfig.i)) {
                return h();
            }
            return "media_type=? AND _size>0 AND mime_type='" + this.f21385c.i + "'";
        }
        if (i != 3) {
            return null;
        }
        if (TextUtils.isEmpty(pictureSelectionConfig.i)) {
            return i(b(0L, 500L));
        }
        return "media_type=? AND _size>0 AND mime_type='" + this.f21385c.i + "'";
    }

    private String[] f() {
        int i = this.f21385c.f13110a;
        if (i == 0) {
            return g;
        }
        if (i == 1) {
            return j(1);
        }
        if (i == 2) {
            return j(3);
        }
        if (i != 3) {
            return null;
        }
        return j(2);
    }

    private static String g(String str, boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("(media_type=?");
        sb.append(z ? "" : " AND mime_type!='image/gif'");
        sb.append(" OR ");
        sb.append("media_type=? AND ");
        sb.append(str);
        sb.append(") AND ");
        sb.append("_size");
        sb.append(">0");
        return sb.toString();
    }

    private static String h() {
        return "media_type=? AND _size>0";
    }

    private static String i(String str) {
        return "media_type=? AND _size>0 AND " + str;
    }

    private static String[] j(int i) {
        return new String[]{String.valueOf(i)};
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int k(LocalMediaFolder localMediaFolder, LocalMediaFolder localMediaFolder2) {
        if (localMediaFolder.d() == null || localMediaFolder2.d() == null) {
            return 0;
        }
        return Integer.compare(localMediaFolder2.f(), localMediaFolder.f());
    }

    private void m(List<LocalMediaFolder> list) {
        Collections.sort(list, new Comparator() { // from class: ew1
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return fw1.k((LocalMediaFolder) obj, (LocalMediaFolder) obj2);
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01b8 A[EDGE_INSN: B:100:0x01b8->B:65:0x01b8 BREAK  A[LOOP:0: B:7:0x0080->B:73:0x0204], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0151 A[Catch: all -> 0x0221, Exception -> 0x0223, TryCatch #1 {Exception -> 0x0223, blocks: (B:4:0x001d, B:6:0x0032, B:7:0x0080, B:9:0x0092, B:11:0x0099, B:13:0x00a3, B:14:0x00a7, B:16:0x00b5, B:18:0x00bb, B:20:0x00c4, B:22:0x00ca, B:63:0x01b2, B:65:0x01b8, B:67:0x01be, B:69:0x01dc, B:71:0x01ed, B:70:0x01e5, B:26:0x00d2, B:28:0x00d8, B:33:0x00f2, B:35:0x00f8, B:38:0x0103, B:40:0x0131, B:43:0x013b, B:45:0x0141, B:47:0x014b, B:50:0x0151, B:52:0x0155, B:62:0x016b, B:19:0x00c0), top: B:98:0x001d, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0204 A[LOOP:0: B:7:0x0080->B:73:0x0204, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<com.luck.picture.lib.entity.LocalMediaFolder> l() {
        /*
            Method dump skipped, instruction units count: 611
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fw1.l():java.util.List");
    }
}
