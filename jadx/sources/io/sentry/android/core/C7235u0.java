package io.sentry.android.core;

import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Environment;
import android.os.LocaleList;
import android.os.StatFs;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import com.google.firebase.analytics.FirebaseAnalytics;
import io.sentry.AbstractC7487l;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.InterfaceC6975M;
import io.sentry.InterfaceC7411e0;
import io.sentry.android.core.internal.util.AbstractC7190o;
import io.sentry.android.core.internal.util.C7188m;
import io.sentry.android.core.internal.util.C7196u;
import io.sentry.protocol.C7552e;
import io.sentry.protocol.C7561n;
import io.sentry.util.C7678a;
import io.sentry.util.runtime.InterfaceC7697a;
import java.io.File;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* JADX INFO: renamed from: io.sentry.android.core.u0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7235u0 {

    /* JADX INFO: renamed from: i */
    private static volatile C7235u0 f28423i;

    /* JADX INFO: renamed from: j */
    private static final C7678a f28424j = new C7678a();

    /* JADX INFO: renamed from: a */
    private final Context f28425a;

    /* JADX INFO: renamed from: b */
    private final SentryAndroidOptions f28426b;

    /* JADX INFO: renamed from: c */
    private final C7133e0 f28427c;

    /* JADX INFO: renamed from: d */
    private final Boolean f28428d;

    /* JADX INFO: renamed from: e */
    private final AbstractC7205k0.a f28429e;

    /* JADX INFO: renamed from: f */
    private final AbstractC7205k0.b f28430f;

    /* JADX INFO: renamed from: g */
    private final C7561n f28431g;

    /* JADX INFO: renamed from: h */
    private final Long f28432h;

    /* JADX INFO: renamed from: io.sentry.android.core.u0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f28433a;

        static {
            int[] iArr = new int[InterfaceC6975M.a.values().length];
            f28433a = iArr;
            try {
                iArr[InterfaceC6975M.a.DISCONNECTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28433a[InterfaceC6975M.a.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C7235u0(Context context, SentryAndroidOptions sentryAndroidOptions) {
        this.f28425a = context;
        this.f28426b = sentryAndroidOptions;
        C7133e0 c7133e0 = new C7133e0(sentryAndroidOptions.getLogger());
        this.f28427c = c7133e0;
        C7188m.m31317a().m31319c();
        this.f28431g = m31464w();
        this.f28428d = c7133e0.m31142f();
        this.f28429e = AbstractC7205k0.m31363v(context, sentryAndroidOptions.getLogger(), c7133e0);
        this.f28430f = AbstractC7205k0.m31364w(context, c7133e0);
        ActivityManager.MemoryInfo memoryInfoM31355n = AbstractC7205k0.m31355n(context, sentryAndroidOptions.getLogger());
        if (memoryInfoM31355n != null) {
            this.f28432h = Long.valueOf(memoryInfoM31355n.totalMem);
        } else {
            this.f28432h = null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m31448b(C7235u0 c7235u0, C7552e c7552e, boolean z10) {
        StatFs statFsM31455j;
        c7235u0.getClass();
        File dataDirectory = Environment.getDataDirectory();
        if (dataDirectory != null) {
            StatFs statFs = new StatFs(dataDirectory.getPath());
            c7552e.m32789o0(c7235u0.m31460r(statFs));
            c7552e.m32772X(c7235u0.m31462u(statFs));
        }
        if (!z10 || (statFsM31455j = c7235u0.m31455j(c7235u0.f28425a.getExternalFilesDir(null))) == null) {
            return;
        }
        c7552e.m32769U(c7235u0.m31459q(statFsM31455j));
        c7552e.m32768T(c7235u0.m31461t(statFsM31455j));
    }

    /* JADX INFO: renamed from: d */
    private Intent m31449d() {
        return AbstractC7205k0.m31362u(this.f28425a, this.f28427c, null, new IntentFilter("android.intent.action.BATTERY_CHANGED"), null);
    }

    /* JADX INFO: renamed from: e */
    public static Float m31450e(Intent intent, C7725w3 c7725w3) {
        try {
            int intExtra = intent.getIntExtra(FirebaseAnalytics.Param.LEVEL, -1);
            int intExtra2 = intent.getIntExtra("scale", -1);
            if (intExtra != -1 && intExtra2 != -1) {
                return Float.valueOf((intExtra / intExtra2) * 100.0f);
            }
            return null;
        } catch (Throwable th) {
            c7725w3.getLogger().mo30529b(EnumC7422f3.ERROR, "Error getting device battery level.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: f */
    private Float m31451f(Intent intent) {
        try {
            int intExtra = intent.getIntExtra("temperature", -1);
            if (intExtra != -1) {
                return Float.valueOf(intExtra / 10.0f);
            }
            return null;
        } catch (Throwable th) {
            this.f28426b.getLogger().mo30529b(EnumC7422f3.ERROR, "Error getting battery temperature.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    private Date m31452g() {
        try {
            return AbstractC7487l.m32408e(System.currentTimeMillis() - SystemClock.elapsedRealtime());
        } catch (IllegalArgumentException e10) {
            this.f28426b.getLogger().mo30528a(EnumC7422f3.ERROR, e10, "Error getting the device's boot time.", new Object[0]);
            return null;
        }
    }

    /* JADX INFO: renamed from: h */
    private String m31453h() {
        try {
            return (String) this.f28426b.getRuntimeManager().mo31306b(new InterfaceC7697a.a() { // from class: io.sentry.android.core.s0
                @Override // io.sentry.util.runtime.InterfaceC7697a.a
                public final Object run() {
                    return AbstractC7246z0.m31489a(this.f28415a.f28425a);
                }
            });
        } catch (Throwable th) {
            this.f28426b.getLogger().mo30529b(EnumC7422f3.ERROR, "Error getting installationId.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: i */
    private File m31454i(File file) {
        File[] externalFilesDirs = this.f28425a.getExternalFilesDirs(null);
        if (externalFilesDirs != null) {
            String absolutePath = file != null ? file.getAbsolutePath() : null;
            for (File file2 : externalFilesDirs) {
                if (file2 != null && (absolutePath == null || absolutePath.isEmpty() || !file2.getAbsolutePath().contains(absolutePath))) {
                    return file2;
                }
            }
        } else {
            this.f28426b.getLogger().mo30530c(EnumC7422f3.INFO, "Not possible to read getExternalFilesDirs", new Object[0]);
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    private StatFs m31455j(File file) {
        try {
            File fileM31454i = m31454i(file);
            if (fileM31454i != null) {
                return new StatFs(fileM31454i.getPath());
            }
            return null;
        } catch (Throwable unused) {
            this.f28426b.getLogger().mo30530c(EnumC7422f3.INFO, "Not possible to read external files directory", new Object[0]);
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public static C7235u0 m31456k(Context context, SentryAndroidOptions sentryAndroidOptions) {
        if (f28423i == null) {
            InterfaceC7411e0 interfaceC7411e0M33360a = f28424j.m33360a();
            try {
                if (f28423i == null) {
                    f28423i = new C7235u0(AbstractC7205k0.m31348g(context), sentryAndroidOptions);
                }
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                }
            } catch (Throwable th) {
                if (interfaceC7411e0M33360a != null) {
                    try {
                        interfaceC7411e0M33360a.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        return f28423i;
    }

    /* JADX INFO: renamed from: m */
    private C7552e.b m31457m() {
        C7552e.b bVarM31321a;
        Throwable th;
        try {
            bVarM31321a = AbstractC7190o.m31321a(this.f28425a.getResources().getConfiguration().orientation);
            if (bVarM31321a != null) {
                return bVarM31321a;
            }
            try {
                this.f28426b.getLogger().mo30530c(EnumC7422f3.INFO, "No device orientation available (ORIENTATION_SQUARE|ORIENTATION_UNDEFINED)", new Object[0]);
                return null;
            } catch (Throwable th2) {
                th = th2;
                this.f28426b.getLogger().mo30529b(EnumC7422f3.ERROR, "Error getting device orientation.", th);
                return bVarM31321a;
            }
        } catch (Throwable th3) {
            bVarM31321a = null;
            th = th3;
        }
    }

    /* JADX INFO: renamed from: p */
    private TimeZone m31458p() {
        if (this.f28427c.m31140d() >= 24) {
            LocaleList locales = this.f28425a.getResources().getConfiguration().getLocales();
            if (!locales.isEmpty()) {
                return Calendar.getInstance(locales.get(0)).getTimeZone();
            }
        }
        return Calendar.getInstance().getTimeZone();
    }

    /* JADX INFO: renamed from: q */
    private Long m31459q(StatFs statFs) {
        try {
            return Long.valueOf(statFs.getBlockCountLong() * statFs.getBlockSizeLong());
        } catch (Throwable th) {
            this.f28426b.getLogger().mo30529b(EnumC7422f3.ERROR, "Error getting total external storage amount.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: r */
    private Long m31460r(StatFs statFs) {
        try {
            return Long.valueOf(statFs.getBlockCountLong() * statFs.getBlockSizeLong());
        } catch (Throwable th) {
            this.f28426b.getLogger().mo30529b(EnumC7422f3.ERROR, "Error getting total internal storage amount.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: t */
    private Long m31461t(StatFs statFs) {
        try {
            return Long.valueOf(statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong());
        } catch (Throwable th) {
            this.f28426b.getLogger().mo30529b(EnumC7422f3.ERROR, "Error getting unused external storage amount.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: u */
    private Long m31462u(StatFs statFs) {
        try {
            return Long.valueOf(statFs.getAvailableBlocksLong() * statFs.getBlockSizeLong());
        } catch (Throwable th) {
            this.f28426b.getLogger().mo30529b(EnumC7422f3.ERROR, "Error getting unused internal storage amount.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: v */
    public static Boolean m31463v(Intent intent, C7725w3 c7725w3) {
        try {
            int intExtra = intent.getIntExtra("plugged", -1);
            boolean z10 = true;
            if (intExtra != 1 && intExtra != 2) {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        } catch (Throwable th) {
            c7725w3.getLogger().mo30529b(EnumC7422f3.ERROR, "Error getting device charging state.", th);
            return null;
        }
    }

    /* JADX INFO: renamed from: w */
    private C7561n m31464w() {
        C7561n c7561n = new C7561n();
        c7561n.m32867j("Android");
        c7561n.m32870m(Build.VERSION.RELEASE);
        c7561n.m32865h(Build.DISPLAY);
        String strM31354m = AbstractC7205k0.m31354m(this.f28426b.getLogger());
        if (strM31354m != null) {
            c7561n.m32866i(strM31354m);
        }
        if (this.f28426b.isEnableRootCheck()) {
            c7561n.m32868k(Boolean.valueOf(new C7196u(this.f28425a, this.f28427c, this.f28426b.getLogger()).m31333e()));
        }
        return c7561n;
    }

    /* JADX INFO: renamed from: x */
    private void m31465x(final C7552e c7552e, boolean z10, final boolean z11) {
        Boolean bool;
        Intent intentM31449d = m31449d();
        if (intentM31449d != null) {
            c7552e.m32761M(m31450e(intentM31449d, this.f28426b));
            c7552e.m32765Q(m31463v(intentM31449d, this.f28426b));
            c7552e.m32762N(m31451f(intentM31449d));
        }
        int i10 = a.f28433a[this.f28426b.getConnectionStatusProvider().mo30469O0().ordinal()];
        if (i10 != 1) {
            bool = i10 != 2 ? null : Boolean.TRUE;
        } else {
            bool = Boolean.FALSE;
        }
        c7552e.m32780f0(bool);
        ActivityManager.MemoryInfo memoryInfoM31355n = AbstractC7205k0.m31355n(this.f28425a, this.f28426b.getLogger());
        if (memoryInfoM31355n != null && z10) {
            c7552e.m32771W(Long.valueOf(memoryInfoM31355n.availMem));
            c7552e.m32775a0(Boolean.valueOf(memoryInfoM31355n.lowMemory));
        }
        this.f28426b.getRuntimeManager().mo31305a(new Runnable() { // from class: io.sentry.android.core.t0
            @Override // java.lang.Runnable
            public final void run() {
                C7235u0.m31448b(this.f28417a, c7552e, z11);
            }
        });
        if (c7552e.m32757I() == null) {
            c7552e.m32767S(this.f28426b.getConnectionStatusProvider().mo30470T());
        }
    }

    /* JADX INFO: renamed from: c */
    public C7552e m31466c(boolean z10, boolean z11) {
        C7552e c7552e = new C7552e();
        c7552e.m32776b0(Build.MANUFACTURER);
        c7552e.m32764P(Build.BRAND);
        c7552e.m32770V(AbstractC7205k0.m31353l(this.f28426b.getLogger()));
        c7552e.m32778d0(Build.MODEL);
        c7552e.m32779e0(Build.ID);
        c7552e.m32760L(AbstractC7205k0.m31351j());
        if (this.f28427c.m31140d() >= 31) {
            c7552e.m32766R(Build.SOC_MANUFACTURER + " " + Build.SOC_MODEL);
        }
        c7552e.m32781g0(m31457m());
        Boolean bool = this.f28428d;
        if (bool != null) {
            c7552e.m32788n0(bool);
        }
        DisplayMetrics displayMetricsM31352k = AbstractC7205k0.m31352k(this.f28425a, this.f28426b.getLogger());
        if (displayMetricsM31352k != null) {
            c7552e.m32787m0(Integer.valueOf(displayMetricsM31352k.widthPixels));
            c7552e.m32786l0(Integer.valueOf(displayMetricsM31352k.heightPixels));
            c7552e.m32784j0(Float.valueOf(displayMetricsM31352k.density));
            c7552e.m32785k0(Integer.valueOf(displayMetricsM31352k.densityDpi));
        }
        c7552e.m32763O(m31452g());
        c7552e.m32790p0(m31458p());
        if (c7552e.m32758J() == null) {
            c7552e.m32773Y(m31453h());
        }
        Locale locale = Locale.getDefault();
        if (c7552e.m32759K() == null) {
            c7552e.m32774Z(locale.toString());
        }
        List listM31319c = C7188m.m31317a().m31319c();
        if (!listM31319c.isEmpty()) {
            c7552e.m32783i0(Double.valueOf(((Integer) Collections.max(listM31319c)).doubleValue()));
            c7552e.m32782h0(Integer.valueOf(listM31319c.size()));
        }
        c7552e.m32777c0(this.f28432h);
        if (z10 && this.f28426b.isCollectAdditionalContext()) {
            m31465x(c7552e, z11, this.f28426b.isCollectExternalStorageContext());
        }
        return c7552e;
    }

    /* JADX INFO: renamed from: l */
    public C7561n m31467l() {
        return this.f28431g;
    }

    /* JADX INFO: renamed from: n */
    public AbstractC7205k0.a m31468n() {
        return this.f28429e;
    }

    /* JADX INFO: renamed from: o */
    public AbstractC7205k0.b m31469o() {
        return this.f28430f;
    }

    /* JADX INFO: renamed from: s */
    public Long m31470s() {
        return this.f28432h;
    }
}
