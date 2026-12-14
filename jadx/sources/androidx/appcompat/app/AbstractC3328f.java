package androidx.appcompat.app;

import android.app.Activity;
import android.app.Dialog;
import android.app.LocaleManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import android.util.Log;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.window.OnBackInvokedDispatcher;
import androidx.collection.C3488b;
import androidx.core.app.AbstractC3539c;
import java.lang.ref.WeakReference;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.Executor;
import p096I.C0903h;

/* JADX INFO: renamed from: androidx.appcompat.app.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3328f {

    /* JADX INFO: renamed from: a */
    static c f11796a = new c(new d());

    /* JADX INFO: renamed from: b */
    private static int f11797b = -100;

    /* JADX INFO: renamed from: c */
    private static C0903h f11798c = null;

    /* JADX INFO: renamed from: d */
    private static C0903h f11799d = null;

    /* JADX INFO: renamed from: e */
    private static Boolean f11800e = null;

    /* JADX INFO: renamed from: f */
    private static boolean f11801f = false;

    /* JADX INFO: renamed from: i */
    private static final C3488b f11802i = new C3488b();

    /* JADX INFO: renamed from: n */
    private static final Object f11803n = new Object();

    /* JADX INFO: renamed from: o */
    private static final Object f11804o = new Object();

    /* JADX INFO: renamed from: androidx.appcompat.app.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {
        /* JADX INFO: renamed from: a */
        static LocaleList m12860a(String str) {
            return LocaleList.forLanguageTags(str);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.f$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b {
        /* JADX INFO: renamed from: a */
        static LocaleList m12861a(Object obj) {
            return ((LocaleManager) obj).getApplicationLocales();
        }

        /* JADX INFO: renamed from: b */
        static void m12862b(Object obj, LocaleList localeList) {
            ((LocaleManager) obj).setApplicationLocales(localeList);
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.f$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class c implements Executor {

        /* JADX INFO: renamed from: a */
        private final Object f11805a = new Object();

        /* JADX INFO: renamed from: b */
        final Queue f11806b = new ArrayDeque();

        /* JADX INFO: renamed from: c */
        final Executor f11807c;

        /* JADX INFO: renamed from: d */
        Runnable f11808d;

        c(Executor executor) {
            this.f11807c = executor;
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m12863a(c cVar, Runnable runnable) {
            cVar.getClass();
            try {
                runnable.run();
            } finally {
                cVar.m12864b();
            }
        }

        /* JADX INFO: renamed from: b */
        protected void m12864b() {
            synchronized (this.f11805a) {
                try {
                    Runnable runnable = (Runnable) this.f11806b.poll();
                    this.f11808d = runnable;
                    if (runnable != null) {
                        this.f11807c.execute(runnable);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // java.util.concurrent.Executor
        public void execute(final Runnable runnable) {
            synchronized (this.f11805a) {
                try {
                    this.f11806b.add(new Runnable() { // from class: androidx.appcompat.app.g
                        @Override // java.lang.Runnable
                        public final void run() {
                            AbstractC3328f.c.m12863a(this.f11809a, runnable);
                        }
                    });
                    if (this.f11808d == null) {
                        m12864b();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.appcompat.app.f$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class d implements Executor {
        d() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            new Thread(runnable).start();
        }
    }

    AbstractC3328f() {
    }

    /* JADX INFO: renamed from: F */
    static void m12819F(AbstractC3328f abstractC3328f) {
        synchronized (f11803n) {
            m12820G(abstractC3328f);
        }
    }

    /* JADX INFO: renamed from: G */
    private static void m12820G(AbstractC3328f abstractC3328f) {
        synchronized (f11803n) {
            try {
                Iterator it = f11802i.iterator();
                while (it.hasNext()) {
                    AbstractC3328f abstractC3328f2 = (AbstractC3328f) ((WeakReference) it.next()).get();
                    if (abstractC3328f2 == abstractC3328f || abstractC3328f2 == null) {
                        it.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: L */
    public static void m12821L(int i10) {
        if (i10 != -1 && i10 != 0 && i10 != 1 && i10 != 2 && i10 != 3) {
            Log.d("AppCompatDelegate", "setDefaultNightMode() called with an unknown mode");
        } else if (f11797b != i10) {
            f11797b = i10;
            m12826g();
        }
    }

    /* JADX INFO: renamed from: P */
    static void m12822P(Context context) {
        if (Build.VERSION.SDK_INT >= 33) {
            ComponentName componentName = new ComponentName(context, "androidx.appcompat.app.AppLocalesMetadataHolderService");
            if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                if (m12829m().m3453e()) {
                    String strM14470b = AbstractC3539c.m14470b(context);
                    Object systemService = context.getSystemService("locale");
                    if (systemService != null) {
                        b.m12862b(systemService, a.m12860a(strM14470b));
                    }
                }
                context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
            }
        }
    }

    /* JADX INFO: renamed from: Q */
    static void m12823Q(final Context context) {
        if (m12833w(context)) {
            if (Build.VERSION.SDK_INT >= 33) {
                if (f11801f) {
                    return;
                }
                f11796a.execute(new Runnable() { // from class: androidx.appcompat.app.e
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC3328f.m12824c(context);
                    }
                });
                return;
            }
            synchronized (f11804o) {
                try {
                    C0903h c0903h = f11798c;
                    if (c0903h == null) {
                        if (f11799d == null) {
                            f11799d = C0903h.m3449b(AbstractC3539c.m14470b(context));
                        }
                        if (f11799d.m3453e()) {
                        } else {
                            f11798c = f11799d;
                        }
                    } else if (!c0903h.equals(f11799d)) {
                        C0903h c0903h2 = f11798c;
                        f11799d = c0903h2;
                        AbstractC3539c.m14469a(context, c0903h2.m3455g());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m12824c(Context context) {
        m12822P(context);
        f11801f = true;
    }

    /* JADX INFO: renamed from: d */
    static void m12825d(AbstractC3328f abstractC3328f) {
        synchronized (f11803n) {
            m12820G(abstractC3328f);
            f11802i.add(new WeakReference(abstractC3328f));
        }
    }

    /* JADX INFO: renamed from: g */
    private static void m12826g() {
        synchronized (f11803n) {
            try {
                Iterator it = f11802i.iterator();
                while (it.hasNext()) {
                    AbstractC3328f abstractC3328f = (AbstractC3328f) ((WeakReference) it.next()).get();
                    if (abstractC3328f != null) {
                        abstractC3328f.mo12847f();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: j */
    public static AbstractC3328f m12827j(Activity activity, InterfaceC3326d interfaceC3326d) {
        return new LayoutInflaterFactory2C3330h(activity, interfaceC3326d);
    }

    /* JADX INFO: renamed from: k */
    public static AbstractC3328f m12828k(Dialog dialog, InterfaceC3326d interfaceC3326d) {
        return new LayoutInflaterFactory2C3330h(dialog, interfaceC3326d);
    }

    /* JADX INFO: renamed from: m */
    public static C0903h m12829m() {
        if (Build.VERSION.SDK_INT >= 33) {
            Object objM12831q = m12831q();
            if (objM12831q != null) {
                return C0903h.m3451h(b.m12861a(objM12831q));
            }
        } else {
            C0903h c0903h = f11798c;
            if (c0903h != null) {
                return c0903h;
            }
        }
        return C0903h.m3450d();
    }

    /* JADX INFO: renamed from: o */
    public static int m12830o() {
        return f11797b;
    }

    /* JADX INFO: renamed from: q */
    static Object m12831q() {
        Context contextMo12851n;
        Iterator it = f11802i.iterator();
        while (it.hasNext()) {
            AbstractC3328f abstractC3328f = (AbstractC3328f) ((WeakReference) it.next()).get();
            if (abstractC3328f != null && (contextMo12851n = abstractC3328f.mo12851n()) != null) {
                return contextMo12851n.getSystemService("locale");
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    static C0903h m12832s() {
        return f11798c;
    }

    /* JADX INFO: renamed from: w */
    static boolean m12833w(Context context) {
        if (f11800e == null) {
            try {
                Bundle bundle = AbstractServiceC3340r.m12997a(context).metaData;
                if (bundle != null) {
                    f11800e = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                f11800e = Boolean.FALSE;
            }
        }
        return f11800e.booleanValue();
    }

    /* JADX INFO: renamed from: A */
    public abstract void mo12834A(Bundle bundle);

    /* JADX INFO: renamed from: B */
    public abstract void mo12835B();

    /* JADX INFO: renamed from: C */
    public abstract void mo12836C(Bundle bundle);

    /* JADX INFO: renamed from: D */
    public abstract void mo12837D();

    /* JADX INFO: renamed from: E */
    public abstract void mo12838E();

    /* JADX INFO: renamed from: H */
    public abstract boolean mo12839H(int i10);

    /* JADX INFO: renamed from: I */
    public abstract void mo12840I(int i10);

    /* JADX INFO: renamed from: J */
    public abstract void mo12841J(View view);

    /* JADX INFO: renamed from: K */
    public abstract void mo12842K(View view, ViewGroup.LayoutParams layoutParams);

    /* JADX INFO: renamed from: N */
    public abstract void mo12844N(int i10);

    /* JADX INFO: renamed from: O */
    public abstract void mo12845O(CharSequence charSequence);

    /* JADX INFO: renamed from: e */
    public abstract void mo12846e(View view, ViewGroup.LayoutParams layoutParams);

    /* JADX INFO: renamed from: f */
    public abstract boolean mo12847f();

    /* JADX INFO: renamed from: i */
    public Context mo12849i(Context context) {
        m12848h(context);
        return context;
    }

    /* JADX INFO: renamed from: l */
    public abstract View mo12850l(int i10);

    /* JADX INFO: renamed from: n */
    public abstract Context mo12851n();

    /* JADX INFO: renamed from: p */
    public abstract int mo12852p();

    /* JADX INFO: renamed from: r */
    public abstract MenuInflater mo12853r();

    /* JADX INFO: renamed from: t */
    public abstract AbstractC3323a mo12854t();

    /* JADX INFO: renamed from: u */
    public abstract void mo12855u();

    /* JADX INFO: renamed from: v */
    public abstract void mo12856v();

    /* JADX INFO: renamed from: x */
    public abstract void mo12857x(Configuration configuration);

    /* JADX INFO: renamed from: y */
    public abstract void mo12858y(Bundle bundle);

    /* JADX INFO: renamed from: z */
    public abstract void mo12859z();

    /* JADX INFO: renamed from: M */
    public void mo12843M(OnBackInvokedDispatcher onBackInvokedDispatcher) {
    }

    /* JADX INFO: renamed from: h */
    public void m12848h(Context context) {
    }
}
