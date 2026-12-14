package p259V6;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.view.View;
import androidx.appcompat.app.AbstractActivityC3325c;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.uimanager.C4837b0;
import expo.modules.kotlin.services.AppDirectoriesService;
import expo.modules.kotlin.services.C6292a;
import expo.modules.kotlin.services.FilePermissionService;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import p007A6.C0030b;
import p031C6.C0326c;
import p043D6.InterfaceC0444a;
import p055E6.InterfaceC0527a;
import p067F6.C0621d;
import p190P9.AbstractC1958P;
import p190P9.AbstractC1972W0;
import p190P9.C1954N;
import p190P9.C1995f0;
import p190P9.InterfaceC1956O;
import p202Q9.AbstractC2099g;
import p202Q9.AbstractC2100h;
import p223S6.InterfaceC2308a;
import p283X6.C2829a;
import p283X6.C2844p;
import p320a7.C3227b;
import p320a7.C3229d;
import p345c7.C4084g;
import p345c7.C4085h;
import p345c7.C4087j;
import p345c7.EnumC4082e;
import p345c7.InterfaceC4079b;
import p357d7.C6027h;
import p357d7.C6028i;
import p398g8.C6689a;
import p408h7.AbstractC6740c;
import p434j7.InterfaceC7777b;
import p462l8.AbstractC8202g;
import p472m7.C8275a;
import p472m7.C8277c;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: V6.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2676d implements InterfaceC7777b {

    /* JADX INFO: renamed from: a */
    private final C0030b f9462a;

    /* JADX INFO: renamed from: b */
    private final C8275a f9463b;

    /* JADX INFO: renamed from: c */
    private final Lazy f9464c;

    /* JADX INFO: renamed from: d */
    private final C2694v f9465d;

    /* JADX INFO: renamed from: e */
    private boolean f9466e;

    /* JADX INFO: renamed from: f */
    private final AbstractC2099g f9467f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC1956O f9468g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC1956O f9469h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC1956O f9470i;

    /* JADX INFO: renamed from: j */
    private final C2689q f9471j;

    /* JADX INFO: renamed from: k */
    private final C6292a f9472k;

    /* JADX INFO: renamed from: l */
    private WeakReference f9473l;

    /* JADX INFO: renamed from: m */
    private final C2829a f9474m;

    /* JADX INFO: renamed from: n */
    private final C2844p f9475n;

    /* JADX INFO: renamed from: o */
    private final Lazy f9476o;

    /* JADX INFO: renamed from: p */
    private final Lazy f9477p;

    public C2676d(InterfaceC2690r modulesProvider, C0030b legacyModuleRegistry, final WeakReference reactContextHolder) throws IllegalAccessException, InstantiationException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(modulesProvider, "modulesProvider");
        Intrinsics.checkNotNullParameter(legacyModuleRegistry, "legacyModuleRegistry");
        Intrinsics.checkNotNullParameter(reactContextHolder, "reactContextHolder");
        this.f9462a = legacyModuleRegistry;
        this.f9463b = new C8275a(this, reactContextHolder);
        this.f9464c = AbstractC8202g.m35228a(new Function0() { // from class: V6.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C2676d.m10337R(this.f9458a, reactContextHolder);
            }
        });
        C2694v c2694v = new C2694v(this);
        this.f9465d = c2694v;
        HandlerThread handlerThread = new HandlerThread("expo.modules.AsyncFunctionQueue");
        handlerThread.start();
        AbstractC2099g abstractC2099gM8118c = AbstractC2100h.m8118c(new Handler(handlerThread.getLooper()), null, 1, null);
        this.f9467f = abstractC2099gM8118c;
        this.f9468g = AbstractC1958P.m7654a(C1995f0.m7739b().plus(AbstractC1972W0.m7680b(null, 1, null)).plus(new C1954N("expo.modules.BackgroundCoroutineScope")));
        this.f9469h = AbstractC1958P.m7654a(abstractC2099gM8118c.plus(AbstractC1972W0.m7680b(null, 1, null)).plus(new C1954N("expo.modules.AsyncFunctionQueue")));
        this.f9470i = AbstractC1958P.m7654a(C1995f0.m7740c().plus(AbstractC1972W0.m7680b(null, 1, null)).plus(new C1954N("expo.modules.MainQueue")));
        C2689q c2689q = new C2689q(AbstractC2697y.m10453a(this));
        this.f9471j = c2689q;
        C6292a c6292a = new C6292a(AbstractC2697y.m10453a(this));
        this.f9472k = c6292a;
        C2829a c2829a = new C2829a(this);
        this.f9474m = c2829a;
        this.f9475n = new C2844p(c2829a);
        Object obj = reactContextHolder.get();
        if (obj == null) {
            throw new IllegalArgumentException("The app context should be created with valid react context.");
        }
        ReactApplicationContext reactApplicationContext = (ReactApplicationContext) obj;
        legacyModuleRegistry.m119g(this);
        reactApplicationContext.addLifecycleEventListener(c2694v);
        reactApplicationContext.addActivityEventListener(c2694v);
        c6292a.m26936c(FilePermissionService.class);
        c6292a.m26936c(AppDirectoriesService.class);
        c6292a.m26937d(modulesProvider.getServices());
        c2689q.m10436y(new C3229d(), null);
        c2689q.m10436y(new C3227b(), null);
        c2689q.m10435x(modulesProvider);
        m10336P();
        AbstractC2678f.m10379a().m2550d("✅ AppContext was initialized");
        this.f9476o = AbstractC8202g.m35228a(new Function0() { // from class: V6.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C2676d.m10343h(this.f9460a);
            }
        });
        this.f9477p = AbstractC8202g.m35228a(new Function0() { // from class: V6.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C2676d.m10335G(this.f9461a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final C0621d m10335G(C2676d c2676d) {
        Object next;
        Iterator it = c2676d.f9471j.m10428m().values().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!(((C2688p) next).m10412g() instanceof C3227b));
        C2688p c2688p = (C2688p) next;
        AbstractC6740c abstractC6740cM10412g = c2688p != null ? c2688p.m10412g() : null;
        if (!(abstractC6740cM10412g instanceof C3227b)) {
            abstractC6740cM10412g = null;
        }
        C3227b c3227b = (C3227b) abstractC6740cM10412g;
        if (c3227b != null) {
            return c3227b.getLogger();
        }
        return null;
    }

    /* JADX INFO: renamed from: P */
    private final void m10336P() throws IllegalAccessException, InstantiationException, InvocationTargetException {
        try {
            Object objNewInstance = C6689a.class.getConstructor(null).newInstance(null);
            Intrinsics.m34620e(objNewInstance, "null cannot be cast to non-null type expo.modules.kotlin.ModulesProvider");
            this.f9471j.m10435x((InterfaceC2690r) objNewInstance);
        } catch (ClassNotFoundException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R */
    public static final C8277c m10337R(C2676d c2676d, WeakReference weakReference) {
        return new C8277c(c2676d, weakReference);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final C3227b m10343h(C2676d c2676d) {
        Object next;
        AbstractC6740c abstractC6740cM10412g;
        Iterator it = c2676d.f9471j.m10428m().values().iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            abstractC6740cM10412g = ((C2688p) next).m10412g();
        } while (!(abstractC6740cM10412g != null ? abstractC6740cM10412g instanceof C3227b : true));
        C2688p c2688p = (C2688p) next;
        AbstractC6740c abstractC6740cM10412g2 = c2688p != null ? c2688p.m10412g() : null;
        return (C3227b) (abstractC6740cM10412g2 instanceof C3227b ? abstractC6740cM10412g2 : null);
    }

    /* JADX INFO: renamed from: n */
    private final AppDirectoriesService m10344n() {
        Object obj = m10347C().m26935a().get(AppDirectoriesService.class);
        if (!(obj instanceof AppDirectoriesService)) {
            obj = null;
        }
        AppDirectoriesService appDirectoriesService = (AppDirectoriesService) obj;
        if (appDirectoriesService != null) {
            return appDirectoriesService;
        }
        throw new IllegalStateException("AppDirectoriesService is not registered in the ServicesRegistry.");
    }

    /* JADX INFO: renamed from: A */
    public final C2689q m10345A() {
        return this.f9471j;
    }

    /* JADX INFO: renamed from: B */
    public final C8275a m10346B() {
        return this.f9463b;
    }

    /* JADX INFO: renamed from: C */
    public final C6292a m10347C() {
        return this.f9472k;
    }

    /* JADX INFO: renamed from: D */
    public final Activity m10348D() throws C6028i {
        Activity currentActivity;
        InterfaceC0444a interfaceC0444aM10365l = m10365l();
        if (interfaceC0444aM10365l == null || (currentActivity = interfaceC0444aM10365l.mo1711a()) == null) {
            Context contextM10378z = m10378z();
            ReactApplicationContext reactApplicationContext = contextM10378z instanceof ReactApplicationContext ? (ReactApplicationContext) contextM10378z : null;
            currentActivity = reactApplicationContext != null ? reactApplicationContext.getCurrentActivity() : null;
        }
        if (currentActivity != null) {
            return currentActivity;
        }
        throw new C6028i();
    }

    /* JADX INFO: renamed from: E */
    public final C8277c m10349E() {
        return (C8277c) this.f9464c.getValue();
    }

    /* JADX INFO: renamed from: F */
    public final void m10350F() {
        m10346B().m35378l();
    }

    /* JADX INFO: renamed from: H */
    public final void m10351H(Activity activity, int i10, int i11, Intent intent) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f9474m.m11070f(i10, i11, intent);
        this.f9471j.m10433t(EnumC4082e.ON_ACTIVITY_RESULT, activity, new C4087j(i10, i11, intent));
    }

    /* JADX INFO: renamed from: I */
    public final void m10352I() {
        AbstractC9476a.m40298b("[ExpoModulesCore] AppContext.onCreate");
        try {
            m10345A().m10434u();
            Unit unit = Unit.f30640a;
        } finally {
            AbstractC9476a.m40300d();
        }
    }

    /* JADX INFO: renamed from: J */
    public final void m10353J() {
        AbstractC9476a.m40298b("[ExpoModulesCore] AppContext.onDestroy");
        try {
            ReactApplicationContext reactApplicationContextM35376j = m10346B().m35376j();
            if (reactApplicationContextM35376j != null) {
                reactApplicationContextM35376j.removeLifecycleEventListener(this.f9465d);
                reactApplicationContextM35376j.removeActivityEventListener(this.f9465d);
            }
            C2689q c2689qM10345A = m10345A();
            c2689qM10345A.m10431r(EnumC4082e.MODULE_DESTROY);
            c2689qM10345A.m10424f();
            AbstractC1958P.m7656c(m10375w(), new C0326c(null, 1, null));
            AbstractC1958P.m7656c(m10374v(), new C0326c(null, 1, null));
            AbstractC1958P.m7656c(m10367o(), new C0326c(null, 1, null));
            m10346B().m35372f();
            if (this.f9464c.mo34228d()) {
                m10349E().m35381f();
            }
            AbstractC2678f.m10379a().m2550d("✅ AppContext was destroyed");
            Unit unit = Unit.f30640a;
        } finally {
            AbstractC9476a.m40300d();
        }
    }

    /* JADX INFO: renamed from: K */
    public final void m10354K() {
        Activity activityMo10360a = mo10360a();
        if (activityMo10360a != null) {
            if (!(activityMo10360a instanceof AbstractActivityC3325c)) {
                Activity activityMo10360a2 = mo10360a();
                throw new IllegalStateException(("Current Activity is of incorrect class, expected AppCompatActivity, received " + (activityMo10360a2 != null ? activityMo10360a2.getLocalClassName() : null)).toString());
            }
            this.f9474m.m11071g((AbstractActivityC3325c) activityMo10360a);
        }
        this.f9471j.m10431r(EnumC4082e.ACTIVITY_DESTROYS);
        this.f9466e = true;
    }

    /* JADX INFO: renamed from: L */
    public final void m10355L() {
        this.f9471j.m10431r(EnumC4082e.ACTIVITY_ENTERS_BACKGROUND);
    }

    /* JADX INFO: renamed from: M */
    public final void m10356M() {
        Activity activityMo10360a = mo10360a();
        if (activityMo10360a == null) {
            return;
        }
        if (activityMo10360a instanceof AbstractActivityC3325c) {
            if (this.f9466e) {
                this.f9466e = false;
                this.f9471j.m10437z();
            }
            this.f9474m.m11072h((AbstractActivityC3325c) activityMo10360a);
            this.f9471j.m10431r(EnumC4082e.ACTIVITY_ENTERS_FOREGROUND);
            return;
        }
        Activity activityMo10360a2 = mo10360a();
        throw new IllegalStateException(("Current Activity is of incorrect class, expected AppCompatActivity, received " + (activityMo10360a2 != null ? activityMo10360a2.getLocalClassName() : null)).toString());
    }

    /* JADX INFO: renamed from: N */
    public final void m10357N(Intent intent) {
        this.f9471j.m10432s(EnumC4082e.ON_NEW_INTENT, intent);
    }

    /* JADX INFO: renamed from: O */
    public final void m10358O() {
        this.f9471j.m10431r(EnumC4082e.ON_USER_LEAVES_ACTIVITY);
    }

    /* JADX INFO: renamed from: Q */
    public final void m10359Q(WeakReference weakReference) {
        this.f9473l = weakReference;
    }

    @Override // p434j7.InterfaceC7777b
    /* JADX INFO: renamed from: a */
    public Activity mo10360a() {
        Activity activityMo1711a;
        InterfaceC0444a interfaceC0444aM10365l = m10365l();
        if (interfaceC0444aM10365l != null && (activityMo1711a = interfaceC0444aM10365l.mo1711a()) != null) {
            return activityMo1711a;
        }
        Context contextM10378z = m10378z();
        ReactApplicationContext reactApplicationContext = contextM10378z instanceof ReactApplicationContext ? (ReactApplicationContext) contextM10378z : null;
        if (reactApplicationContext != null) {
            return reactApplicationContext.getCurrentActivity();
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    public final void m10361g() throws C6027h {
        C2696x c2696x = C2696x.f9511a;
        if (Thread.currentThread() == Looper.getMainLooper().getThread()) {
            return;
        }
        String name = Thread.currentThread().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        String name2 = Looper.getMainLooper().getThread().getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        throw new C6027h(name, name2);
    }

    /* JADX INFO: renamed from: i */
    public final InterfaceC4079b m10362i(AbstractC6740c module) {
        Object objM114b;
        Intrinsics.checkNotNullParameter(module, "module");
        try {
            objM114b = m10372t().m114b(InterfaceC0527a.class);
        } catch (Exception unused) {
            objM114b = null;
        }
        InterfaceC0527a interfaceC0527a = (InterfaceC0527a) objM114b;
        if (interfaceC0527a == null) {
            return null;
        }
        C2688p c2688pM10425i = this.f9471j.m10425i(module);
        if (c2688pM10425i != null) {
            return new C4085h(c2688pM10425i, interfaceC0527a, m10346B().m35377k());
        }
        String strS0 = CollectionsKt.m34297s0(this.f9471j.m10428m().keySet(), ", ", null, null, 0, null, null, 62, null);
        throw new IllegalArgumentException(("Cannot create an event emitter for module " + module.getClass() + " that isn't present in the module registry. Available modules: [" + strS0 + "].").toString());
    }

    /* JADX INFO: renamed from: j */
    public final void m10363j(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        ReactApplicationContext reactApplicationContextM35376j = m10346B().m35376j();
        if (reactApplicationContextM35376j != null) {
            reactApplicationContextM35376j.runOnJSQueueThread(runnable);
        }
    }

    /* JADX INFO: renamed from: k */
    public final View m10364k(int i10) {
        ReactApplicationContext reactApplicationContextM35376j = m10346B().m35376j();
        if (reactApplicationContextM35376j == null) {
            return null;
        }
        UIManager uIManagerM21115h = C4837b0.m21115h(reactApplicationContextM35376j, i10);
        View viewResolveView = uIManagerM21115h != null ? uIManagerM21115h.resolveView(i10) : null;
        if (viewResolveView != null) {
            return viewResolveView;
        }
        return null;
    }

    /* JADX INFO: renamed from: l */
    public final InterfaceC0444a m10365l() {
        Object objM114b;
        try {
            objM114b = m10372t().m114b(InterfaceC0444a.class);
        } catch (Exception unused) {
            objM114b = null;
        }
        return (InterfaceC0444a) objM114b;
    }

    /* JADX INFO: renamed from: m */
    public final C2844p m10366m() {
        return this.f9475n;
    }

    /* JADX INFO: renamed from: o */
    public final InterfaceC1956O m10367o() {
        return this.f9468g;
    }

    /* JADX INFO: renamed from: p */
    public final File m10368p() {
        return m10344n().m26926a();
    }

    /* JADX INFO: renamed from: q */
    public final InterfaceC4079b m10369q() {
        Object objM114b;
        try {
            objM114b = m10372t().m114b(InterfaceC0527a.class);
        } catch (Exception unused) {
            objM114b = null;
        }
        InterfaceC0527a interfaceC0527a = (InterfaceC0527a) objM114b;
        if (interfaceC0527a == null) {
            return null;
        }
        return new C4084g(interfaceC0527a, m10346B().m35377k());
    }

    /* JADX INFO: renamed from: r */
    public final C3227b m10370r() {
        return (C3227b) this.f9476o.getValue();
    }

    /* JADX INFO: renamed from: s */
    public final FilePermissionService m10371s() {
        Object obj = m10347C().m26935a().get(FilePermissionService.class);
        if (!(obj instanceof FilePermissionService)) {
            obj = null;
        }
        FilePermissionService filePermissionService = (FilePermissionService) obj;
        if (filePermissionService != null) {
            return filePermissionService;
        }
        throw new IllegalStateException("FilePermissionService is not registered in the ServicesRegistry.");
    }

    /* JADX INFO: renamed from: t */
    public final C0030b m10372t() {
        return this.f9462a;
    }

    /* JADX INFO: renamed from: u */
    public final WeakReference m10373u() {
        return this.f9473l;
    }

    /* JADX INFO: renamed from: v */
    public final InterfaceC1956O m10374v() {
        return this.f9470i;
    }

    /* JADX INFO: renamed from: w */
    public final InterfaceC1956O m10375w() {
        return this.f9469h;
    }

    /* JADX INFO: renamed from: x */
    public final InterfaceC2308a m10376x() {
        Object objM114b;
        try {
            objM114b = m10372t().m114b(InterfaceC2308a.class);
        } catch (Exception unused) {
            objM114b = null;
        }
        return (InterfaceC2308a) objM114b;
    }

    /* JADX INFO: renamed from: y */
    public final File m10377y() {
        return m10344n().m26927c();
    }

    /* JADX INFO: renamed from: z */
    public final Context m10378z() {
        return m10346B().m35376j();
    }
}
