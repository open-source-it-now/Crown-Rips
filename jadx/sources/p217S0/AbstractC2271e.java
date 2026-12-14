package p217S0;

import android.content.Context;
import java.io.File;
import p265W0.C2748c;
import p265W0.InterfaceC2747b;
import p339c1.C4058b;
import p339c1.C4063g;
import p339c1.C4064h;
import p339c1.InterfaceC4061e;
import p339c1.InterfaceC4062f;
import p378f1.C6409g;

/* JADX INFO: renamed from: S0.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2271e {

    /* JADX INFO: renamed from: a */
    public static boolean f7753a = false;

    /* JADX INFO: renamed from: b */
    private static boolean f7754b = false;

    /* JADX INFO: renamed from: c */
    private static boolean f7755c = true;

    /* JADX INFO: renamed from: d */
    private static boolean f7756d = false;

    /* JADX INFO: renamed from: f */
    private static InterfaceC4062f f7758f;

    /* JADX INFO: renamed from: g */
    private static InterfaceC4061e f7759g;

    /* JADX INFO: renamed from: h */
    private static volatile C4064h f7760h;

    /* JADX INFO: renamed from: i */
    private static volatile C4063g f7761i;

    /* JADX INFO: renamed from: j */
    private static ThreadLocal f7762j;

    /* JADX INFO: renamed from: e */
    private static EnumC2264a f7757e = EnumC2264a.AUTOMATIC;

    /* JADX INFO: renamed from: k */
    private static InterfaceC2747b f7763k = new C2748c();

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ File m8847a(Context context) {
        return new File(context.getCacheDir(), "lottie_network_cache");
    }

    /* JADX INFO: renamed from: b */
    public static void m8848b(String str) {
        if (f7754b) {
            m8853g().m27308a(str);
        }
    }

    /* JADX INFO: renamed from: c */
    public static float m8849c(String str) {
        if (f7754b) {
            return m8853g().m27309b(str);
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: d */
    public static EnumC2264a m8850d() {
        return f7757e;
    }

    /* JADX INFO: renamed from: e */
    public static boolean m8851e() {
        return f7756d;
    }

    /* JADX INFO: renamed from: f */
    public static InterfaceC2747b m8852f() {
        return f7763k;
    }

    /* JADX INFO: renamed from: g */
    private static C6409g m8853g() {
        C6409g c6409g = (C6409g) f7762j.get();
        if (c6409g != null) {
            return c6409g;
        }
        C6409g c6409g2 = new C6409g();
        f7762j.set(c6409g2);
        return c6409g2;
    }

    /* JADX INFO: renamed from: h */
    public static boolean m8854h() {
        return f7754b;
    }

    /* JADX INFO: renamed from: i */
    public static C4063g m8855i(Context context) {
        C4063g c4063g;
        if (!f7755c) {
            return null;
        }
        final Context applicationContext = context.getApplicationContext();
        C4063g c4063g2 = f7761i;
        if (c4063g2 != null) {
            return c4063g2;
        }
        synchronized (C4063g.class) {
            try {
                c4063g = f7761i;
                if (c4063g == null) {
                    InterfaceC4061e interfaceC4061e = f7759g;
                    if (interfaceC4061e == null) {
                        interfaceC4061e = new InterfaceC4061e() { // from class: S0.d
                            @Override // p339c1.InterfaceC4061e
                            /* JADX INFO: renamed from: a */
                            public final File mo8846a() {
                                return AbstractC2271e.m8847a(applicationContext);
                            }
                        };
                    }
                    c4063g = new C4063g(interfaceC4061e);
                    f7761i = c4063g;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4063g;
    }

    /* JADX INFO: renamed from: j */
    public static C4064h m8856j(Context context) {
        C4064h c4064h;
        C4064h c4064h2 = f7760h;
        if (c4064h2 != null) {
            return c4064h2;
        }
        synchronized (C4064h.class) {
            try {
                c4064h = f7760h;
                if (c4064h == null) {
                    C4063g c4063gM8855i = m8855i(context);
                    InterfaceC4062f c4058b = f7758f;
                    if (c4058b == null) {
                        c4058b = new C4058b();
                    }
                    c4064h = new C4064h(c4063gM8855i, c4058b);
                    f7760h = c4064h;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c4064h;
    }
}
