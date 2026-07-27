package defpackage;

import com.bykv.vk.component.ttvideo.player.MediaPlayer;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.a3;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0;
import com.google.android.gms.internal.mlkit_vision_barcode_bundled.zzdf;

/* JADX INFO: loaded from: classes3.dex */
public final class q86 extends x0 implements s26 {
    private static final q86 zzb;
    private int zzd;
    private l16 zzj;
    private a3 zzl;
    private String zze = "";
    private zzdf zzf = zzdf.zzb;
    private int zzg = 10;
    private float zzh = 0.5f;
    private float zzi = 0.05f;
    private int zzk = 1;
    private int zzm = MediaPlayer.MEDIA_PLAYER_OPTION_LAST_VIDEO_RENDER_TIME;
    private int zzn = 4;
    private int zzo = 2;

    static {
        q86 q86Var = new q86();
        zzb = q86Var;
        x0.z(q86.class, q86Var);
    }

    private q86() {
    }

    public static j66 G() {
        return (j66) zzb.k();
    }

    static /* synthetic */ void I(q86 q86Var, l16 l16Var) {
        l16Var.getClass();
        q86Var.zzj = l16Var;
        q86Var.zzd |= 32;
    }

    static /* synthetic */ void J(q86 q86Var, zzdf zzdfVar) {
        zzdfVar.getClass();
        q86Var.zzd |= 2;
        q86Var.zzf = zzdfVar;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_barcode_bundled.x0
    protected final Object F(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 0) {
            return (byte) 1;
        }
        if (i2 == 2) {
            return x0.w(zzb, "\u0004\u000b\u0000\u0001\u0001\f\u000b\u0000\u0000\u0000\u0001ဈ\u0000\u0002ည\u0001\u0003ဋ\u0002\u0004ခ\u0003\u0005ခ\u0004\u0006ဉ\u0005\bင\u0006\tဉ\u0007\nင\b\u000bင\t\fင\n", new Object[]{"zzd", "zze", "zzf", "zzg", "zzh", "zzi", "zzj", "zzk", "zzl", "zzm", "zzn", "zzo"});
        }
        if (i2 == 3) {
            return new q86();
        }
        x36 x36Var = null;
        if (i2 == 4) {
            return new j66(x36Var);
        }
        if (i2 != 5) {
            return null;
        }
        return zzb;
    }
}
