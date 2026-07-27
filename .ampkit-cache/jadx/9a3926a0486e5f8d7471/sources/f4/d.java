package f4;

import android.app.Dialog;
import android.media.AudioManager;
import android.provider.Settings;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.secret.prettyhezi.R;
import com.secret.prettyhezi.Video.DDnZkFhT;
import java.util.Formatter;
import java.util.Locale;

/* JADX INFO: loaded from: classes.dex */
public class d implements View.OnTouchListener {
    protected ImageView A;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f10104b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected float f10105c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected float f10106d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected boolean f10107e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    protected boolean f10108f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    protected boolean f10109g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    protected long f10110h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    protected int f10111i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    protected float f10112j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected long f10113k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected AudioManager f10114l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    int f10115m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    int f10116n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    DDnZkFhT f10117o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    protected Dialog f10118p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    protected ProgressBar f10119q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    protected TextView f10120r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    protected Dialog f10121s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    protected ProgressBar f10122t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected TextView f10123u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    protected TextView f10124v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    protected ImageView f10125w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    protected Dialog f10126x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    protected ProgressBar f10127y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    protected TextView f10128z;

    public d(DDnZkFhT dDnZkFhT) {
        this.f10117o = dDnZkFhT;
        this.f10115m = dDnZkFhT.f7893x.getWidth();
        this.f10116n = dDnZkFhT.f7893x.getHeight();
        this.f10114l = (AudioManager) dDnZkFhT.getSystemService("audio");
    }

    public static String h(long j6) {
        if (j6 <= 0 || j6 >= 86400000) {
            return "00:00";
        }
        long j7 = j6 / 1000;
        int i6 = (int) (j7 % 60);
        int i7 = (int) ((j7 / 60) % 60);
        int i8 = (int) (j7 / 3600);
        Formatter formatter = new Formatter(new StringBuilder(), Locale.getDefault());
        return (i8 > 0 ? formatter.format("%d:%02d:%02d", Integer.valueOf(i8), Integer.valueOf(i7), Integer.valueOf(i6)) : formatter.format("%02d:%02d", Integer.valueOf(i7), Integer.valueOf(i6))).toString();
    }

    public Dialog a(View view) {
        Dialog dialog = new Dialog(this.f10117o, R.style.style_dialog_progress);
        dialog.setContentView(view);
        Window window = dialog.getWindow();
        window.addFlags(8);
        window.addFlags(32);
        window.addFlags(16);
        window.setLayout(-2, -2);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.gravity = 17;
        window.setAttributes(attributes);
        return dialog;
    }

    public void b() {
        Dialog dialog = this.f10118p;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public void c() {
        Dialog dialog = this.f10121s;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public void d() {
        Dialog dialog = this.f10126x;
        if (dialog != null) {
            dialog.dismiss();
        }
    }

    public void e(int i6) {
        if (this.f10118p == null) {
            View viewInflate = LayoutInflater.from(this.f10117o).inflate(R.layout.jz_dialog_brightness, (ViewGroup) null);
            this.f10120r = (TextView) viewInflate.findViewById(R.id.tv_brightness);
            this.f10119q = (ProgressBar) viewInflate.findViewById(R.id.brightness_progressbar);
            this.f10118p = a(viewInflate);
        }
        if (!this.f10118p.isShowing()) {
            this.f10118p.show();
        }
        if (i6 > 100) {
            i6 = 100;
        } else if (i6 < 0) {
            i6 = 0;
        }
        this.f10120r.setText(i6 + "%");
        this.f10119q.setProgress(i6);
    }

    public void f(float f6, String str, long j6, String str2, long j7) {
        ImageView imageView;
        int i6;
        if (this.f10121s == null) {
            View viewInflate = LayoutInflater.from(this.f10117o).inflate(R.layout.jz_dialog_progress, (ViewGroup) null);
            this.f10122t = (ProgressBar) viewInflate.findViewById(R.id.duration_progressbar);
            this.f10123u = (TextView) viewInflate.findViewById(R.id.tv_current);
            this.f10124v = (TextView) viewInflate.findViewById(R.id.tv_duration);
            this.f10125w = (ImageView) viewInflate.findViewById(R.id.duration_image_tip);
            this.f10121s = a(viewInflate);
        }
        if (!this.f10121s.isShowing()) {
            this.f10121s.show();
        }
        this.f10123u.setText(str);
        this.f10124v.setText(" / " + str2);
        this.f10122t.setProgress(j7 <= 0 ? 0 : (int) ((j6 * 100) / j7));
        if (f6 > 0.0f) {
            imageView = this.f10125w;
            i6 = R.drawable.forward_icon;
        } else {
            imageView = this.f10125w;
            i6 = R.drawable.backward_icon;
        }
        imageView.setBackgroundResource(i6);
    }

    public void g(float f6, int i6) {
        if (this.f10126x == null) {
            View viewInflate = LayoutInflater.from(this.f10117o).inflate(R.layout.jz_dialog_volume, (ViewGroup) null);
            this.A = (ImageView) viewInflate.findViewById(R.id.volume_image_tip);
            this.f10128z = (TextView) viewInflate.findViewById(R.id.tv_volume);
            this.f10127y = (ProgressBar) viewInflate.findViewById(R.id.volume_progressbar);
            this.f10126x = a(viewInflate);
        }
        if (!this.f10126x.isShowing()) {
            this.f10126x.show();
        }
        this.A.setBackgroundResource(i6 <= 0 ? R.drawable.close_volume : R.drawable.add_volume);
        if (i6 > 100) {
            i6 = 100;
        } else if (i6 < 0) {
            i6 = 0;
        }
        this.f10128z.setText(i6 + "%");
        this.f10127y.setProgress(i6);
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        if (this.f10117o.w1()) {
            return true;
        }
        float x5 = motionEvent.getX();
        float y5 = motionEvent.getY();
        if (view.getId() == R.id.surface_container) {
            int action = motionEvent.getAction();
            if (action == 0) {
                Log.i("VideoTouch", "onTouch surfaceContainer actionDown [" + hashCode() + "] ");
                this.f10104b = true;
                this.f10105c = x5;
                this.f10106d = y5;
                this.f10107e = false;
                this.f10108f = false;
                this.f10109g = false;
            } else if (action == 1) {
                Log.i("VideoTouch", "onTouch surfaceContainer actionUp [" + hashCode() + "] ");
                this.f10104b = false;
                c();
                d();
                b();
                if (this.f10108f) {
                    this.f10117o.u1(this.f10113k);
                    long jG1 = this.f10117o.g1();
                    long j6 = this.f10113k * 100;
                    if (jG1 == 0) {
                        jG1 = 1;
                    }
                    int i6 = (int) (j6 / jG1);
                    this.f10117o.M.setProgress(i6);
                    this.f10117o.J.setProgress(i6);
                } else if (!this.f10109g && !this.f10107e) {
                    DDnZkFhT dDnZkFhT = this.f10117o;
                    if (dDnZkFhT.f7879l0 == 1) {
                        dDnZkFhT.q1();
                    }
                }
                this.f10117o.f7883p0 = false;
            } else if (action == 2) {
                Log.i("VideoTouch", "onTouch surfaceContainer actionMove [" + hashCode() + "] ");
                float f6 = x5 - this.f10105c;
                float f7 = y5 - this.f10106d;
                float fAbs = Math.abs(f6);
                float fAbs2 = Math.abs(f7);
                if (!this.f10108f && !this.f10107e && !this.f10109g && (fAbs > 80.0f || fAbs2 > 80.0f)) {
                    DDnZkFhT dDnZkFhT2 = this.f10117o;
                    dDnZkFhT2.f7883p0 = true;
                    if (fAbs >= 80.0f) {
                        if (dDnZkFhT2.f7879l0 == 1) {
                            this.f10108f = true;
                            this.f10110h = dDnZkFhT2.f1();
                        }
                    } else if (this.f10105c < this.f10115m * 0.5f) {
                        this.f10109g = true;
                        float f8 = dDnZkFhT2.getWindow().getAttributes().screenBrightness;
                        if (f8 < 0.0f) {
                            try {
                                this.f10112j = Settings.System.getInt(this.f10117o.getContentResolver(), "screen_brightness");
                                Log.i("VideoTouch", "current system brightness: " + this.f10112j);
                            } catch (Settings.SettingNotFoundException e6) {
                                e6.printStackTrace();
                            }
                        } else {
                            this.f10112j = f8 * 255.0f;
                            Log.i("VideoTouch", "current activity brightness: " + this.f10112j);
                        }
                    } else {
                        this.f10107e = true;
                        this.f10111i = this.f10114l.getStreamVolume(3);
                    }
                }
                if (this.f10108f) {
                    long jG12 = this.f10117o.g1();
                    long j7 = (int) (this.f10110h + ((jG12 * f6) / this.f10115m));
                    this.f10113k = j7;
                    if (j7 > jG12) {
                        this.f10113k = jG12;
                    }
                    f(f6, h(this.f10113k), this.f10113k, h(jG12), jG12);
                }
                if (this.f10107e) {
                    f7 = -f7;
                    this.f10114l.setStreamVolume(3, this.f10111i + ((int) (((this.f10114l.getStreamMaxVolume(3) * f7) * 3.0f) / this.f10116n)), 0);
                    g(-f7, (int) (((this.f10111i * 100) / r0) + (((f7 * 3.0f) * 100.0f) / this.f10116n)));
                }
                if (this.f10109g) {
                    float f9 = -f7;
                    WindowManager.LayoutParams attributes = this.f10117o.getWindow().getAttributes();
                    float f10 = this.f10112j;
                    float f11 = (int) (((f9 * 255.0f) * 3.0f) / this.f10116n);
                    if ((f10 + f11) / 255.0f >= 1.0f) {
                        attributes.screenBrightness = 1.0f;
                    } else if ((f10 + f11) / 255.0f <= 0.0f) {
                        attributes.screenBrightness = 0.01f;
                    } else {
                        attributes.screenBrightness = (f10 + f11) / 255.0f;
                    }
                    this.f10117o.getWindow().setAttributes(attributes);
                    e((int) (((this.f10112j * 100.0f) / 255.0f) + (((f9 * 3.0f) * 100.0f) / this.f10116n)));
                }
            }
        }
        return true;
    }
}
