package p073G0;

import android.content.BroadcastReceiver;
import android.content.Context;
import androidx.work.AbstractC3953m;
import androidx.work.AbstractC3960t;
import androidx.work.AbstractC3964x;
import androidx.work.C3923b;
import androidx.work.C3958r;
import androidx.work.EnumC3927f;
import androidx.work.EnumC3928g;
import androidx.work.InterfaceC3956p;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.ForceStopRunnable;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import p085H0.C0850b;
import p097I0.C0913c;
import p169O0.AbstractRunnableC1763a;
import p169O0.C1770h;
import p169O0.RunnableC1773k;
import p169O0.RunnableC1774l;
import p181P0.C1895b;
import p181P0.InterfaceC1894a;

/* JADX INFO: renamed from: G0.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0769i extends AbstractC3964x {

    /* JADX INFO: renamed from: j */
    private static final String f2481j = AbstractC3953m.m17986f("WorkManagerImpl");

    /* JADX INFO: renamed from: k */
    private static C0769i f2482k = null;

    /* JADX INFO: renamed from: l */
    private static C0769i f2483l = null;

    /* JADX INFO: renamed from: m */
    private static final Object f2484m = new Object();

    /* JADX INFO: renamed from: a */
    private Context f2485a;

    /* JADX INFO: renamed from: b */
    private C3923b f2486b;

    /* JADX INFO: renamed from: c */
    private WorkDatabase f2487c;

    /* JADX INFO: renamed from: d */
    private InterfaceC1894a f2488d;

    /* JADX INFO: renamed from: e */
    private List f2489e;

    /* JADX INFO: renamed from: f */
    private C0764d f2490f;

    /* JADX INFO: renamed from: g */
    private C1770h f2491g;

    /* JADX INFO: renamed from: h */
    private boolean f2492h;

    /* JADX INFO: renamed from: i */
    private BroadcastReceiver.PendingResult f2493i;

    public C0769i(Context context, C3923b c3923b, InterfaceC1894a interfaceC1894a) {
        this(context, c3923b, interfaceC1894a, context.getResources().getBoolean(AbstractC3960t.f16250a));
    }

    /* JADX INFO: renamed from: h */
    public static void m3040h(Context context, C3923b c3923b) {
        synchronized (f2484m) {
            try {
                C0769i c0769i = f2482k;
                if (c0769i != null && f2483l != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (c0769i == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (f2483l == null) {
                        f2483l = new C0769i(applicationContext, c3923b, new C1895b(c3923b.m17806l()));
                    }
                    f2482k = f2483l;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public static C0769i m3041n() {
        synchronized (f2484m) {
            try {
                C0769i c0769i = f2482k;
                if (c0769i != null) {
                    return c0769i;
                }
                return f2483l;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: o */
    public static C0769i m3042o(Context context) {
        C0769i c0769iM3041n;
        synchronized (f2484m) {
            try {
                c0769iM3041n = m3041n();
                if (c0769iM3041n == null) {
                    context.getApplicationContext();
                    throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c0769iM3041n;
    }

    /* JADX INFO: renamed from: u */
    private void m3043u(Context context, C3923b c3923b, InterfaceC1894a interfaceC1894a, WorkDatabase workDatabase, List list, C0764d c0764d) {
        Context applicationContext = context.getApplicationContext();
        this.f2485a = applicationContext;
        this.f2486b = c3923b;
        this.f2488d = interfaceC1894a;
        this.f2487c = workDatabase;
        this.f2489e = list;
        this.f2490f = c0764d;
        this.f2491g = new C1770h(workDatabase);
        this.f2492h = false;
        if (applicationContext.isDeviceProtectedStorage()) {
            throw new IllegalStateException("Cannot initialize WorkManager in direct boot mode");
        }
        this.f2488d.mo7360b(new ForceStopRunnable(applicationContext, this));
    }

    /* JADX INFO: renamed from: A */
    public void m3044A(String str) {
        this.f2488d.mo7360b(new RunnableC1774l(this, str, true));
    }

    /* JADX INFO: renamed from: B */
    public void m3045B(String str) {
        this.f2488d.mo7360b(new RunnableC1774l(this, str, false));
    }

    @Override // androidx.work.AbstractC3964x
    /* JADX INFO: renamed from: a */
    public InterfaceC3956p mo3046a(String str) {
        AbstractRunnableC1763a abstractRunnableC1763aM6978c = AbstractRunnableC1763a.m6978c(str, this, true);
        this.f2488d.mo7360b(abstractRunnableC1763aM6978c);
        return abstractRunnableC1763aM6978c.m6981d();
    }

    @Override // androidx.work.AbstractC3964x
    /* JADX INFO: renamed from: c */
    public InterfaceC3956p mo3047c(List list) {
        if (list.isEmpty()) {
            throw new IllegalArgumentException("enqueue needs at least one WorkRequest.");
        }
        return new C0767g(this, list).m3024a();
    }

    @Override // androidx.work.AbstractC3964x
    /* JADX INFO: renamed from: d */
    public InterfaceC3956p mo3048d(String str, EnumC3927f enumC3927f, C3958r c3958r) {
        return m3052k(str, enumC3927f, c3958r).m3024a();
    }

    @Override // androidx.work.AbstractC3964x
    /* JADX INFO: renamed from: f */
    public InterfaceC3956p mo3049f(String str, EnumC3928g enumC3928g, List list) {
        return new C0767g(this, str, enumC3928g, list).m3024a();
    }

    /* JADX INFO: renamed from: i */
    public InterfaceC3956p m3050i(UUID uuid) {
        AbstractRunnableC1763a abstractRunnableC1763aM6977b = AbstractRunnableC1763a.m6977b(uuid, this);
        this.f2488d.mo7360b(abstractRunnableC1763aM6977b);
        return abstractRunnableC1763aM6977b.m6981d();
    }

    /* JADX INFO: renamed from: j */
    public List m3051j(Context context, C3923b c3923b, InterfaceC1894a interfaceC1894a) {
        return Arrays.asList(AbstractC0766f.m3020a(context, this), new C0850b(context, c3923b, interfaceC1894a, this));
    }

    /* JADX INFO: renamed from: k */
    public C0767g m3052k(String str, EnumC3927f enumC3927f, C3958r c3958r) {
        return new C0767g(this, str, enumC3927f == EnumC3927f.KEEP ? EnumC3928g.KEEP : EnumC3928g.REPLACE, Collections.singletonList(c3958r));
    }

    /* JADX INFO: renamed from: l */
    public Context m3053l() {
        return this.f2485a;
    }

    /* JADX INFO: renamed from: m */
    public C3923b m3054m() {
        return this.f2486b;
    }

    /* JADX INFO: renamed from: p */
    public C1770h m3055p() {
        return this.f2491g;
    }

    /* JADX INFO: renamed from: q */
    public C0764d m3056q() {
        return this.f2490f;
    }

    /* JADX INFO: renamed from: r */
    public List m3057r() {
        return this.f2489e;
    }

    /* JADX INFO: renamed from: s */
    public WorkDatabase m3058s() {
        return this.f2487c;
    }

    /* JADX INFO: renamed from: t */
    public InterfaceC1894a m3059t() {
        return this.f2488d;
    }

    /* JADX INFO: renamed from: v */
    public void m3060v() {
        synchronized (f2484m) {
            try {
                this.f2492h = true;
                BroadcastReceiver.PendingResult pendingResult = this.f2493i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.f2493i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: w */
    public void m3061w() {
        C0913c.m3471b(m3053l());
        m3058s().mo17861M().mo6532s();
        AbstractC0766f.m3021b(m3054m(), m3058s(), m3057r());
    }

    /* JADX INFO: renamed from: x */
    public void m3062x(BroadcastReceiver.PendingResult pendingResult) {
        synchronized (f2484m) {
            try {
                this.f2493i = pendingResult;
                if (this.f2492h) {
                    pendingResult.finish();
                    this.f2493i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: y */
    public void m3063y(String str) {
        m3064z(str, null);
    }

    /* JADX INFO: renamed from: z */
    public void m3064z(String str, WorkerParameters.C3921a c3921a) {
        this.f2488d.mo7360b(new RunnableC1773k(this, str, c3921a));
    }

    public C0769i(Context context, C3923b c3923b, InterfaceC1894a interfaceC1894a, boolean z10) {
        this(context, c3923b, interfaceC1894a, WorkDatabase.m17852D(context.getApplicationContext(), interfaceC1894a.getBackgroundExecutor(), z10));
    }

    public C0769i(Context context, C3923b c3923b, InterfaceC1894a interfaceC1894a, WorkDatabase workDatabase) {
        Context applicationContext = context.getApplicationContext();
        AbstractC3953m.m17985e(new AbstractC3953m.a(c3923b.m17804j()));
        List listM3051j = m3051j(applicationContext, c3923b, interfaceC1894a);
        m3043u(context, c3923b, interfaceC1894a, workDatabase, listM3051j, new C0764d(context, c3923b, interfaceC1894a, workDatabase, listM3051j));
    }
}
