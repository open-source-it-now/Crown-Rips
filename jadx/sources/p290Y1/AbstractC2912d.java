package p290Y1;

import android.content.Context;
import java.lang.reflect.InvocationTargetException;
import p110J1.AbstractC1026a;
import p147M2.AbstractC1516z;
import p147M2.C1510t;
import p147M2.C1511u;
import p147M2.C1515y;
import p291Y2.C2918b;
import p429j2.AbstractC7753e;
import p556t4.AbstractC9044a;
import p556t4.C9046c;

/* JADX INFO: renamed from: Y1.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2912d {

    /* JADX INFO: renamed from: a */
    private static final Class f10437a = AbstractC2912d.class;

    /* JADX INFO: renamed from: b */
    private static C2915g f10438b = null;

    /* JADX INFO: renamed from: c */
    private static volatile boolean f10439c = false;

    /* JADX INFO: renamed from: a */
    public static C1510t m11388a() {
        return m11389b().m5749j();
    }

    /* JADX INFO: renamed from: b */
    public static C1515y m11389b() {
        return C1515y.m5738l();
    }

    /* JADX INFO: renamed from: c */
    public static void m11390c(Context context, C1511u c1511u, C2910b c2910b) {
        m11391d(context, c1511u, c2910b, true);
    }

    /* JADX INFO: renamed from: d */
    public static void m11391d(Context context, C1511u c1511u, C2910b c2910b, boolean z10) {
        if (C2918b.m11442d()) {
            C2918b.m11439a("Fresco#initialize");
        }
        if (f10439c) {
            AbstractC1026a.m3940B(f10437a, "Fresco has already been initialized! `Fresco.initialize(...)` should only be called 1 single time to avoid memory leaks!");
        } else {
            f10439c = true;
        }
        AbstractC1516z.m5755b(z10);
        if (!AbstractC9044a.m38765c()) {
            if (C2918b.m11442d()) {
                C2918b.m11439a("Fresco.initialize->SoLoader.init");
            }
            try {
                Class.forName("com.facebook.imagepipeline.nativecode.NativeCodeInitializer").getMethod("init", Context.class).invoke(null, context);
            } catch (IllegalAccessException unused) {
                AbstractC9044a.m38764b(new C9046c());
            } catch (InvocationTargetException unused2) {
                AbstractC9044a.m38764b(new C9046c());
            } catch (ClassNotFoundException unused3) {
                AbstractC9044a.m38764b(new C9046c());
            } catch (NoSuchMethodException unused4) {
                AbstractC9044a.m38764b(new C9046c());
            } finally {
                if (C2918b.m11442d()) {
                    C2918b.m11440b();
                }
            }
        }
        Context applicationContext = context.getApplicationContext();
        if (c1511u == null) {
            C1515y.m5742t(applicationContext);
        } else {
            C1515y.m5741s(c1511u);
        }
        m11392e(applicationContext, c2910b);
        if (C2918b.m11442d()) {
            C2918b.m11440b();
        }
    }

    /* JADX INFO: renamed from: e */
    private static void m11392e(Context context, C2910b c2910b) {
        if (C2918b.m11442d()) {
            C2918b.m11439a("Fresco.initializeDrawee");
        }
        C2915g c2915g = new C2915g(context, c2910b);
        f10438b = c2915g;
        AbstractC7753e.m33774g(c2915g);
        if (C2918b.m11442d()) {
            C2918b.m11440b();
        }
    }

    /* JADX INFO: renamed from: f */
    public static C2914f m11393f() {
        return f10438b.get();
    }
}
