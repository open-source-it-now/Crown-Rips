package p246U5;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.Log;
import com.optimove.android.main.sdk_configs.ConfigsFetcher;
import com.optimove.android.main.sdk_configs.configs.Configs;
import com.optimove.android.optimobile.Optimobile;
import com.optimove.android.optimobile.PushActionHandlerInterface;
import com.optimove.android.optistream.C5885a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import p258V5.C2670o;
import p282X5.C2822a;
import p282X5.C2824c;
import p282X5.C2825d;
import p282X5.C2827f;
import p282X5.C2828g;
import p294Y5.C2981b;
import p294Y5.C2982c;
import p319a6.AbstractC3224a;
import p319a6.C3225b;
import p333b6.C3996d;
import p333b6.C3997e;
import p333b6.C3998f;
import p356d6.AbstractC6019c;
import p356d6.C6017a;
import p356d6.C6018b;
import p369e6.C6168a;
import p383f6.AbstractC6483d;
import p383f6.C6484e;
import p383f6.EnumC6480a;
import p383f6.InterfaceC6482c;
import p407h6.C6737b;

/* JADX INFO: renamed from: U5.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2506e {

    /* JADX INFO: renamed from: k */
    private static C2506e f8820k;

    /* JADX INFO: renamed from: l */
    private static C2507f f8821l;

    /* JADX INFO: renamed from: a */
    private final Context f8822a;

    /* JADX INFO: renamed from: b */
    private final SharedPreferences f8823b;

    /* JADX INFO: renamed from: c */
    private C2827f f8824c;

    /* JADX INFO: renamed from: d */
    private final C2828g f8825d;

    /* JADX INFO: renamed from: e */
    private final SharedPreferences f8826e;

    /* JADX INFO: renamed from: f */
    private final C2824c f8827f;

    /* JADX INFO: renamed from: g */
    private final C2982c f8828g;

    /* JADX INFO: renamed from: h */
    private final C6017a f8829h;

    /* JADX INFO: renamed from: i */
    private final AtomicBoolean f8830i;

    /* JADX INFO: renamed from: j */
    private final C2825d f8831j;

    /* JADX INFO: renamed from: U5.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        UNKNOWN,
        IMMEDIATE,
        NEAR,
        FAR
    }

    private C2506e(Context context, C2507f c2507f) {
        this.f8822a = context;
        C2828g c2828gM11057g = C2828g.m11057g(context);
        this.f8825d = c2828gM11057g;
        if (!c2507f.m9724L()) {
            this.f8823b = null;
            this.f8826e = null;
            this.f8827f = null;
            this.f8828g = null;
            this.f8829h = null;
            this.f8830i = null;
            this.f8831j = null;
            return;
        }
        this.f8823b = context.getSharedPreferences("com.optimove.sdk.core", 0);
        this.f8829h = new C6017a(context);
        this.f8824c = null;
        this.f8826e = context.getSharedPreferences("com.optimove.sdk.local_init", 0);
        C2825d c2825d = new C2825d();
        this.f8831j = c2825d;
        C2824c c2824c = new C2824c(C2822a.m11029a().mo11041d(c2828gM11057g).mo11038a(C6168a.m26454d()).mo11043f(100).mo11040c(new C5885a(context)).mo11042e(c2825d).mo11039b(context).build());
        this.f8827f = c2824c;
        this.f8828g = new C2982c(c2824c, c2828gM11057g, context.getPackageName());
        this.f8830i = new AtomicBoolean(false);
    }

    /* JADX INFO: renamed from: A */
    private void m9646A(C2827f c2827f) {
        this.f8824c = c2827f;
        this.f8823b.edit().putInt("tenantId", c2827f.m11054b()).putString("token", c2827f.m11055c()).putString("configName", c2827f.m11053a()).apply();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public void m9647B(Configs configs) {
        if (this.f8830i.compareAndSet(false, true)) {
            m9648G(configs);
        } else {
            AbstractC6483d.m27583b("Configuration file was already set, no need to set again", new Object[0]);
        }
    }

    /* JADX INFO: renamed from: G */
    private void m9648G(Configs configs) {
        m9658l(configs);
        if (configs.m25068b().m25075b()) {
            int iM27579b = AbstractC6483d.m27588g().m27579b();
            EnumC6480a enumC6480a = EnumC6480a.ERROR;
            if (iM27579b > enumC6480a.m27579b()) {
                AbstractC6483d.m27591j(enumC6480a);
            }
        }
        AbstractC6483d.m27583b("Updating the configurations for tenant ID %d", Integer.valueOf(this.f8824c.m11054b()));
        this.f8827f.m11047d(configs);
        m9664z();
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m9652d(Application application) {
        AbstractC6483d.m27583b("Optimove.initialize() is starting", new Object[0]);
        C2506e c2506e = f8820k;
        c2506e.f8831j.m11049b(c2506e.f8828g);
        C2506e c2506e2 = f8820k;
        c2506e2.f8831j.m11048a(c2506e2.f8828g);
        application.registerActivityLifecycleCallbacks(f8820k.f8831j);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public void m9653e() {
        ConfigsFetcher.m25043i().mo25055a(C6168a.m26454d()).mo25058d(this.f8824c.m11055c()).mo25059e(this.f8824c.m11053a()).mo25057c(this.f8826e).mo25060f(new C6018b()).mo25056b(this.f8822a).build().m25054l(new ConfigsFetcher.ConfigsListener() { // from class: U5.c
            @Override // com.optimove.android.main.sdk_configs.ConfigsFetcher.ConfigsListener
            /* JADX INFO: renamed from: a */
            public final void mo9644a(Configs configs) {
                this.f8819a.m9647B(configs);
            }
        }, new ConfigsFetcher.ConfigsErrorListener() { // from class: U5.d
            @Override // com.optimove.android.main.sdk_configs.ConfigsFetcher.ConfigsErrorListener
            /* JADX INFO: renamed from: a */
            public final void mo9645a(String str) {
                AbstractC6483d.m27585d("Failed to get configuration file due to - %s", str);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    private static void m9654f(Application application, C2507f c2507f) {
        C2827f c2827f = new C2827f(c2507f.m9715B(), c2507f.m9734s());
        C2827f c2827fM9662x = f8820k.m9662x();
        if (c2827fM9662x != null) {
            c2827f.m11056d(c2827fM9662x.m11054b());
            f8820k.m9646A(c2827f);
        } else {
            f8820k.f8824c = c2827f;
        }
        m9663y(new Runnable() { // from class: U5.b
            @Override // java.lang.Runnable
            public final void run() {
                C2506e.f8820k.m9653e();
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public static C2507f m9655g() {
        return f8821l;
    }

    /* JADX INFO: renamed from: h */
    public static C2506e m9656h() {
        C2506e c2506e = f8820k;
        if (c2506e != null) {
            return c2506e;
        }
        throw new IllegalStateException("Optimove.initialize() must be called");
    }

    /* JADX INFO: renamed from: k */
    public static void m9657k(final Application application, C2507f c2507f) {
        f8821l = c2507f;
        m9659m(application.getApplicationContext(), c2507f);
        if (c2507f.m9723K()) {
            Optimobile.initialize(application, c2507f, f8820k.f8825d.m11060c(), f8820k.f8825d.m11062e());
        }
        if (c2507f.m9724L()) {
            if (c2507f.m9735t() != null) {
                AbstractC6483d.m27592k(c2507f.m9735t());
            }
            AbstractC6483d.m27589h(application);
            m9663y(new Runnable() { // from class: U5.a
                @Override // java.lang.Runnable
                public final void run() {
                    C2506e.m9652d(application);
                }
            });
            if (!c2507f.m9730i0()) {
                m9654f(application, c2507f);
            }
        }
        if (c2507f.m9726N()) {
            if (c2507f.m9724L()) {
                C6737b.m29561a();
            } else {
                Log.e("OptimovePC", "Preference center requires optimove credentials");
            }
        }
        if (c2507f.m9722J()) {
            if (c2507f.m9724L()) {
                C2670o.m10316m();
            } else {
                Log.e("OptimoveEM", "Embedded messaging requires optimove credentials");
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private void m9658l(Configs configs) {
        for (InterfaceC6482c interfaceC6482c : AbstractC6483d.m27587f()) {
            if (interfaceC6482c instanceof C6484e) {
                ((C6484e) interfaceC6482c).m27596e(configs.m25068b().m25074a());
            }
        }
        this.f8824c.m11056d(configs.m25071e());
        m9646A(this.f8824c);
    }

    /* JADX INFO: renamed from: m */
    private static synchronized void m9659m(Context context, C2507f c2507f) {
        if (f8820k != null) {
            return;
        }
        f8820k = new C2506e(context, c2507f);
    }

    /* JADX INFO: renamed from: n */
    private C3996d m9660n(String str) {
        if (AbstractC6019c.m25610g(str)) {
            return new C3996d(str);
        }
        String strTrim = str.trim();
        if (this.f8825d.m11058a() != null && this.f8825d.m11058a().equals(strTrim)) {
            AbstractC6483d.m27593l("The provided email %s, was already set", str);
            return null;
        }
        if (AbstractC6019c.m25612i(strTrim)) {
            this.f8825d.m11064h(strTrim);
        }
        return new C3996d(strTrim);
    }

    /* JADX INFO: renamed from: o */
    private C3998f m9661o(String str) {
        String strM11060c = this.f8825d.m11060c();
        if (AbstractC6019c.m25610g(str)) {
            return new C3998f(strM11060c, null, this.f8825d.m11063f());
        }
        if (str.length() > 200) {
            return new C3998f(strM11060c, str, this.f8825d.m11063f());
        }
        String strTrim = str.trim();
        if (this.f8825d.m11062e() != null && this.f8825d.m11062e().equals(strTrim)) {
            AbstractC6483d.m27593l("The provided user ID %s, was already set", str);
            return null;
        }
        String strSubstring = AbstractC6019c.m25604a(strTrim).substring(0, 16);
        this.f8825d.m11065i(strTrim);
        this.f8825d.m11066j(strSubstring);
        return new C3998f(strM11060c, strTrim, strSubstring);
    }

    /* JADX INFO: renamed from: x */
    private C2827f m9662x() {
        int i10 = this.f8823b.getInt("tenantId", -1);
        String string = this.f8823b.getString("token", null);
        String string2 = this.f8823b.getString("configName", null);
        if (i10 == -1 || string == null || string2 == null) {
            return null;
        }
        return new C2827f(i10, string, string2);
    }

    /* JADX INFO: renamed from: y */
    private static void m9663y(Runnable runnable) {
        if (AbstractC6019c.m25611h()) {
            runnable.run();
        } else {
            AbstractC6483d.m27583b("Optimove.initialize() was called from a worker thread, moving call to main thread", new Object[0]);
            AbstractC6019c.m25613j(runnable);
        }
    }

    /* JADX INFO: renamed from: z */
    private void m9664z() {
        C2981b.m11507b().mo11516a(this.f8822a.getPackageName()).mo11517b(this.f8829h).mo11518c(this.f8824c).mo11519d(this.f8827f).mo11520e(this.f8822a).build().m11510c();
    }

    /* JADX INFO: renamed from: C */
    public void m9665C(PushActionHandlerInterface pushActionHandlerInterface) {
        Optimobile.setPushActionHandler(pushActionHandlerInterface);
    }

    /* JADX INFO: renamed from: D */
    public void m9666D(String str) {
        C3996d c3996dM9660n = m9660n(str);
        if (c3996dM9660n != null) {
            this.f8827f.m11046c().mo12242a(Collections.singletonList(c3996dM9660n));
        }
    }

    /* JADX INFO: renamed from: E */
    public void m9667E(String str) {
        C3998f c3998fM9661o;
        if (f8821l.m9723K()) {
            Optimobile.associateUserWithInstall(this.f8822a, str);
        }
        if (!f8821l.m9724L() || (c3998fM9661o = m9661o(str)) == null) {
            return;
        }
        this.f8827f.m11046c().mo12242a(Collections.singletonList(c3998fM9661o));
    }

    /* JADX INFO: renamed from: F */
    public void m9668F() {
        if (f8821l.m9723K()) {
            Optimobile.clearUserAssociation(this.f8822a);
        }
        if (f8821l.m9724L()) {
            this.f8825d.m11065i(null);
            C2828g c2828g = this.f8825d;
            c2828g.m11066j(c2828g.m11060c());
        }
    }

    /* JADX INFO: renamed from: i */
    public C2828g m9669i() {
        return this.f8825d;
    }

    /* JADX INFO: renamed from: j */
    public String m9670j() {
        return this.f8825d.m11063f();
    }

    /* JADX INFO: renamed from: p */
    public void m9671p() {
        Optimobile.pushRequestDeviceToken(this.f8822a);
    }

    /* JADX INFO: renamed from: q */
    public void m9672q(int i10) {
        Optimobile.pushTrackOpen(this.f8822a, i10);
    }

    /* JADX INFO: renamed from: r */
    public void m9673r() {
        Optimobile.pushUnregister(this.f8822a);
    }

    /* JADX INFO: renamed from: s */
    public void m9674s(String str, String str2) {
        if (f8821l.m9723K()) {
            Optimobile.associateUserWithInstall(this.f8822a, str);
        }
        if (f8821l.m9724L()) {
            C3998f c3998fM9661o = m9661o(str);
            C3996d c3996dM9660n = m9660n(str2);
            ArrayList arrayList = new ArrayList();
            if (c3998fM9661o != null) {
                arrayList.add(c3998fM9661o);
            }
            if (c3996dM9660n != null) {
                arrayList.add(c3996dM9660n);
            }
            if (arrayList.isEmpty()) {
                return;
            }
            this.f8827f.m11046c().mo12242a(arrayList);
        }
    }

    /* JADX INFO: renamed from: t */
    public void m9675t(AbstractC3224a abstractC3224a) {
        this.f8827f.m11046c().mo12242a(Collections.singletonList(abstractC3224a));
    }

    /* JADX INFO: renamed from: u */
    public void m9676u(String str) {
        m9675t(new C3225b(str, null));
    }

    /* JADX INFO: renamed from: v */
    public void m9677v(String str, Map map) {
        m9675t(new C3225b(str, map));
    }

    /* JADX INFO: renamed from: w */
    public void m9678w(String str, String str2) {
        this.f8827f.m11046c().mo12242a(Collections.singletonList(new C3997e(str, str2)));
    }
}
