package androidx.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.result.AbstractC3314c;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.C3316e;
import androidx.activity.result.InterfaceC3313b;
import androidx.activity.result.InterfaceC3315d;
import androidx.core.app.AbstractActivityC3542f;
import androidx.core.app.AbstractC3537a;
import androidx.core.app.AbstractC3538b;
import androidx.core.app.C3543g;
import androidx.core.app.C3554r;
import androidx.core.app.InterfaceC3551o;
import androidx.core.app.InterfaceC3552p;
import androidx.lifecycle.AbstractC3729K;
import androidx.lifecycle.AbstractC3730L;
import androidx.lifecycle.AbstractC3745f;
import androidx.lifecycle.AbstractC3765z;
import androidx.lifecycle.C3720C;
import androidx.lifecycle.C3725G;
import androidx.lifecycle.C3727I;
import androidx.lifecycle.C3754o;
import androidx.lifecycle.FragmentC3762w;
import androidx.lifecycle.InterfaceC3728J;
import androidx.lifecycle.InterfaceC3744e;
import androidx.lifecycle.InterfaceC3748i;
import androidx.lifecycle.InterfaceC3752m;
import androidx.savedstate.C3874a;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import p144M.InterfaceC1450a;
import p156N.C1668x;
import p156N.InterfaceC1662u;
import p156N.InterfaceC1672z;
import p349d.C5959a;
import p349d.InterfaceC5960b;
import p362e.AbstractC6087a;
import p440k0.AbstractC7814a;
import p440k0.C7817d;
import p552t0.AbstractC9023e;
import p552t0.C9021c;
import p552t0.InterfaceC9022d;
import p627z.InterfaceC9473d;
import p627z.InterfaceC9474e;
import p628z0.AbstractC9476a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ComponentActivity extends AbstractActivityC3542f implements InterfaceC3752m, InterfaceC3728J, InterfaceC3744e, InterfaceC9022d, InterfaceC3305q, InterfaceC3315d, InterfaceC9473d, InterfaceC9474e, InterfaceC3551o, InterfaceC3552p, InterfaceC1662u, InterfaceC3302n {
    private static final String ACTIVITY_RESULT_TAG = "android:support:activity-result";
    private final ActivityResultRegistry mActivityResultRegistry;
    private int mContentLayoutId;
    private C3725G.b mDefaultFactory;
    private boolean mDispatchingOnMultiWindowModeChanged;
    private boolean mDispatchingOnPictureInPictureModeChanged;
    final C3301m mFullyDrawnReporter;
    private final AtomicInteger mNextLocalRequestCode;
    private OnBackPressedDispatcher mOnBackPressedDispatcher;
    private final CopyOnWriteArrayList<InterfaceC1450a> mOnConfigurationChangedListeners;
    private final CopyOnWriteArrayList<InterfaceC1450a> mOnMultiWindowModeChangedListeners;
    private final CopyOnWriteArrayList<InterfaceC1450a> mOnNewIntentListeners;
    private final CopyOnWriteArrayList<InterfaceC1450a> mOnPictureInPictureModeChangedListeners;
    private final CopyOnWriteArrayList<InterfaceC1450a> mOnTrimMemoryListeners;
    final InterfaceExecutorC3277f mReportFullyDrawnExecutor;
    final C9021c mSavedStateRegistryController;
    private C3727I mViewModelStore;
    final C5959a mContextAwareHelper = new C5959a();
    private final C1668x mMenuHostHelper = new C1668x(new Runnable() { // from class: androidx.activity.d
        @Override // java.lang.Runnable
        public final void run() {
            this.f11629a.invalidateMenu();
        }
    });
    private final C3754o mLifecycleRegistry = new C3754o(this);

    /* JADX INFO: renamed from: androidx.activity.ComponentActivity$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C3272a extends ActivityResultRegistry {

        /* JADX INFO: renamed from: androidx.activity.ComponentActivity$a$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ int f11580a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ AbstractC6087a.a f11581b;

            a(int i10, AbstractC6087a.a aVar) {
                this.f11580a = i10;
                this.f11581b = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                C3272a.this.m12716c(this.f11580a, this.f11581b.m25816a());
            }
        }

        /* JADX INFO: renamed from: androidx.activity.ComponentActivity$a$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class b implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ int f11583a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ IntentSender.SendIntentException f11584b;

            b(int i10, IntentSender.SendIntentException sendIntentException) {
                this.f11583a = i10;
                this.f11584b = sendIntentException;
            }

            @Override // java.lang.Runnable
            public void run() {
                C3272a.this.m12715b(this.f11583a, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", this.f11584b));
            }
        }

        C3272a() {
        }

        @Override // androidx.activity.result.ActivityResultRegistry
        /* JADX INFO: renamed from: f */
        public void mo12648f(int i10, AbstractC6087a abstractC6087a, Object obj, AbstractC3538b abstractC3538b) {
            Bundle bundleExtra;
            int i11;
            ComponentActivity componentActivity = ComponentActivity.this;
            AbstractC6087a.a aVarMo25815b = abstractC6087a.mo25815b(componentActivity, obj);
            if (aVarMo25815b != null) {
                new Handler(Looper.getMainLooper()).post(new a(i10, aVarMo25815b));
                return;
            }
            Intent intentMo16130a = abstractC6087a.mo16130a(componentActivity, obj);
            if (intentMo16130a.getExtras() != null && intentMo16130a.getExtras().getClassLoader() == null) {
                intentMo16130a.setExtrasClassLoader(componentActivity.getClassLoader());
            }
            if (intentMo16130a.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
                bundleExtra = intentMo16130a.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                intentMo16130a.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            } else {
                bundleExtra = null;
            }
            Bundle bundle = bundleExtra;
            if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentMo16130a.getAction())) {
                String[] stringArrayExtra = intentMo16130a.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                if (stringArrayExtra == null) {
                    stringArrayExtra = new String[0];
                }
                AbstractC3537a.m14455v(componentActivity, stringArrayExtra, i10);
                return;
            }
            if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentMo16130a.getAction())) {
                AbstractC3537a.m14459z(componentActivity, intentMo16130a, i10, bundle);
                return;
            }
            C3316e c3316e = (C3316e) intentMo16130a.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                i11 = i10;
                try {
                    AbstractC3537a.m14449A(componentActivity, c3316e.m12736d(), i11, c3316e.m12733a(), c3316e.m12734b(), c3316e.m12735c(), 0, bundle);
                } catch (IntentSender.SendIntentException e10) {
                    e = e10;
                    new Handler(Looper.getMainLooper()).post(new b(i11, e));
                }
            } catch (IntentSender.SendIntentException e11) {
                e = e11;
                i11 = i10;
            }
        }
    }

    /* JADX INFO: renamed from: androidx.activity.ComponentActivity$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class RunnableC3273b implements Runnable {
        RunnableC3273b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ComponentActivity.super.onBackPressed();
            } catch (IllegalStateException e10) {
                if (!TextUtils.equals(e10.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                    throw e10;
                }
            } catch (NullPointerException e11) {
                if (!TextUtils.equals(e11.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                    throw e11;
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.activity.ComponentActivity$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class C3274c {
        /* JADX INFO: renamed from: a */
        static void m12649a(View view) {
            view.cancelPendingInputEvents();
        }
    }

    /* JADX INFO: renamed from: androidx.activity.ComponentActivity$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class C3275d {
        /* JADX INFO: renamed from: a */
        static OnBackInvokedDispatcher m12650a(Activity activity) {
            return activity.getOnBackInvokedDispatcher();
        }
    }

    /* JADX INFO: renamed from: androidx.activity.ComponentActivity$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C3276e {

        /* JADX INFO: renamed from: a */
        Object f11587a;

        /* JADX INFO: renamed from: b */
        C3727I f11588b;

        C3276e() {
        }
    }

    /* JADX INFO: renamed from: androidx.activity.ComponentActivity$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private interface InterfaceExecutorC3277f extends Executor {
        /* JADX INFO: renamed from: c */
        void mo12651c();

        /* JADX INFO: renamed from: j */
        void mo12652j(View view);
    }

    /* JADX INFO: renamed from: androidx.activity.ComponentActivity$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class ViewTreeObserverOnDrawListenerC3278g implements InterfaceExecutorC3277f, ViewTreeObserver.OnDrawListener, Runnable {

        /* JADX INFO: renamed from: b */
        Runnable f11590b;

        /* JADX INFO: renamed from: a */
        final long f11589a = SystemClock.uptimeMillis() + 10000;

        /* JADX INFO: renamed from: c */
        boolean f11591c = false;

        ViewTreeObserverOnDrawListenerC3278g() {
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m12653a(ViewTreeObserverOnDrawListenerC3278g viewTreeObserverOnDrawListenerC3278g) {
            Runnable runnable = viewTreeObserverOnDrawListenerC3278g.f11590b;
            if (runnable != null) {
                runnable.run();
                viewTreeObserverOnDrawListenerC3278g.f11590b = null;
            }
        }

        @Override // androidx.activity.ComponentActivity.InterfaceExecutorC3277f
        /* JADX INFO: renamed from: c */
        public void mo12651c() {
            ComponentActivity.this.getWindow().getDecorView().removeCallbacks(this);
            ComponentActivity.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            this.f11590b = runnable;
            View decorView = ComponentActivity.this.getWindow().getDecorView();
            if (!this.f11591c) {
                decorView.postOnAnimation(new Runnable() { // from class: androidx.activity.h
                    @Override // java.lang.Runnable
                    public final void run() {
                        ComponentActivity.ViewTreeObserverOnDrawListenerC3278g.m12653a(this.f11633a);
                    }
                });
            } else if (Looper.myLooper() == Looper.getMainLooper()) {
                decorView.invalidate();
            } else {
                decorView.postInvalidate();
            }
        }

        @Override // androidx.activity.ComponentActivity.InterfaceExecutorC3277f
        /* JADX INFO: renamed from: j */
        public void mo12652j(View view) {
            if (this.f11591c) {
                return;
            }
            this.f11591c = true;
            view.getViewTreeObserver().addOnDrawListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            Runnable runnable = this.f11590b;
            if (runnable == null) {
                if (SystemClock.uptimeMillis() > this.f11589a) {
                    this.f11591c = false;
                    ComponentActivity.this.getWindow().getDecorView().post(this);
                    return;
                }
                return;
            }
            runnable.run();
            this.f11590b = null;
            if (ComponentActivity.this.mFullyDrawnReporter.m12699c()) {
                this.f11591c = false;
                ComponentActivity.this.getWindow().getDecorView().post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentActivity.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }
    }

    public ComponentActivity() {
        C9021c c9021cM38663a = C9021c.m38663a(this);
        this.mSavedStateRegistryController = c9021cM38663a;
        this.mOnBackPressedDispatcher = null;
        InterfaceExecutorC3277f interfaceExecutorC3277fM12647k = m12647k();
        this.mReportFullyDrawnExecutor = interfaceExecutorC3277fM12647k;
        this.mFullyDrawnReporter = new C3301m(interfaceExecutorC3277fM12647k, new Function0() { // from class: androidx.activity.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ComponentActivity.m12646j(this.f11630a);
            }
        });
        this.mNextLocalRequestCode = new AtomicInteger();
        this.mActivityResultRegistry = new C3272a();
        this.mOnConfigurationChangedListeners = new CopyOnWriteArrayList<>();
        this.mOnTrimMemoryListeners = new CopyOnWriteArrayList<>();
        this.mOnNewIntentListeners = new CopyOnWriteArrayList<>();
        this.mOnMultiWindowModeChangedListeners = new CopyOnWriteArrayList<>();
        this.mOnPictureInPictureModeChangedListeners = new CopyOnWriteArrayList<>();
        this.mDispatchingOnMultiWindowModeChanged = false;
        this.mDispatchingOnPictureInPictureModeChanged = false;
        if (getLifecycle() == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        getLifecycle().mo16258a(new InterfaceC3748i() { // from class: androidx.activity.ComponentActivity.2
            @Override // androidx.lifecycle.InterfaceC3748i
            /* JADX INFO: renamed from: a */
            public void mo6378a(InterfaceC3752m interfaceC3752m, AbstractC3745f.a aVar) {
                if (aVar == AbstractC3745f.a.ON_STOP) {
                    Window window = ComponentActivity.this.getWindow();
                    View viewPeekDecorView = window != null ? window.peekDecorView() : null;
                    if (viewPeekDecorView != null) {
                        C3274c.m12649a(viewPeekDecorView);
                    }
                }
            }
        });
        getLifecycle().mo16258a(new InterfaceC3748i() { // from class: androidx.activity.ComponentActivity.3
            @Override // androidx.lifecycle.InterfaceC3748i
            /* JADX INFO: renamed from: a */
            public void mo6378a(InterfaceC3752m interfaceC3752m, AbstractC3745f.a aVar) {
                if (aVar == AbstractC3745f.a.ON_DESTROY) {
                    ComponentActivity.this.mContextAwareHelper.m25406b();
                    if (!ComponentActivity.this.isChangingConfigurations()) {
                        ComponentActivity.this.getViewModelStore().m16200a();
                    }
                    ComponentActivity.this.mReportFullyDrawnExecutor.mo12651c();
                }
            }
        });
        getLifecycle().mo16258a(new InterfaceC3748i() { // from class: androidx.activity.ComponentActivity.4
            @Override // androidx.lifecycle.InterfaceC3748i
            /* JADX INFO: renamed from: a */
            public void mo6378a(InterfaceC3752m interfaceC3752m, AbstractC3745f.a aVar) {
                ComponentActivity.this.ensureViewModelStore();
                ComponentActivity.this.getLifecycle().mo16261d(this);
            }
        });
        c9021cM38663a.m38665c();
        AbstractC3765z.m16313c(this);
        getSavedStateRegistry().m17454h(ACTIVITY_RESULT_TAG, new C3874a.c() { // from class: androidx.activity.f
            @Override // androidx.savedstate.C3874a.c
            /* JADX INFO: renamed from: a */
            public final Bundle mo12689a() {
                return ComponentActivity.m12645i(this.f11631a);
            }
        });
        addOnContextAvailableListener(new InterfaceC5960b() { // from class: androidx.activity.g
            @Override // p349d.InterfaceC5960b
            /* JADX INFO: renamed from: a */
            public final void mo12690a(Context context) {
                ComponentActivity.m12644h(this.f11632a, context);
            }
        });
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m12644h(ComponentActivity componentActivity, Context context) {
        Bundle bundleM17449b = componentActivity.getSavedStateRegistry().m17449b(ACTIVITY_RESULT_TAG);
        if (bundleM17449b != null) {
            componentActivity.mActivityResultRegistry.m12717g(bundleM17449b);
        }
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ Bundle m12645i(ComponentActivity componentActivity) {
        componentActivity.getClass();
        Bundle bundle = new Bundle();
        componentActivity.mActivityResultRegistry.m12718h(bundle);
        return bundle;
    }

    /* JADX INFO: renamed from: j */
    public static /* synthetic */ Unit m12646j(ComponentActivity componentActivity) {
        componentActivity.reportFullyDrawn();
        return null;
    }

    /* JADX INFO: renamed from: k */
    private InterfaceExecutorC3277f m12647k() {
        return new ViewTreeObserverOnDrawListenerC3278g();
    }

    @Override // android.app.Activity
    public void addContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        this.mReportFullyDrawnExecutor.mo12652j(getWindow().getDecorView());
        super.addContentView(view, layoutParams);
    }

    @Override // p156N.InterfaceC1662u
    public void addMenuProvider(InterfaceC1672z interfaceC1672z) {
        this.mMenuHostHelper.m6383c(interfaceC1672z);
    }

    @Override // p627z.InterfaceC9473d
    public final void addOnConfigurationChangedListener(InterfaceC1450a interfaceC1450a) {
        this.mOnConfigurationChangedListeners.add(interfaceC1450a);
    }

    public final void addOnContextAvailableListener(InterfaceC5960b interfaceC5960b) {
        this.mContextAwareHelper.m25405a(interfaceC5960b);
    }

    @Override // androidx.core.app.InterfaceC3551o
    public final void addOnMultiWindowModeChangedListener(InterfaceC1450a interfaceC1450a) {
        this.mOnMultiWindowModeChangedListeners.add(interfaceC1450a);
    }

    public final void addOnNewIntentListener(InterfaceC1450a interfaceC1450a) {
        this.mOnNewIntentListeners.add(interfaceC1450a);
    }

    @Override // androidx.core.app.InterfaceC3552p
    public final void addOnPictureInPictureModeChangedListener(InterfaceC1450a interfaceC1450a) {
        this.mOnPictureInPictureModeChangedListeners.add(interfaceC1450a);
    }

    @Override // p627z.InterfaceC9474e
    public final void addOnTrimMemoryListener(InterfaceC1450a interfaceC1450a) {
        this.mOnTrimMemoryListeners.add(interfaceC1450a);
    }

    void ensureViewModelStore() {
        if (this.mViewModelStore == null) {
            C3276e c3276e = (C3276e) getLastNonConfigurationInstance();
            if (c3276e != null) {
                this.mViewModelStore = c3276e.f11588b;
            }
            if (this.mViewModelStore == null) {
                this.mViewModelStore = new C3727I();
            }
        }
    }

    @Override // androidx.activity.result.InterfaceC3315d
    public final ActivityResultRegistry getActivityResultRegistry() {
        return this.mActivityResultRegistry;
    }

    @Override // androidx.lifecycle.InterfaceC3744e
    public AbstractC7814a getDefaultViewModelCreationExtras() {
        C7817d c7817d = new C7817d();
        if (getApplication() != null) {
            c7817d.m33957c(C3725G.a.f14867h, getApplication());
        }
        c7817d.m33957c(AbstractC3765z.f14967a, this);
        c7817d.m33957c(AbstractC3765z.f14968b, this);
        if (getIntent() != null && getIntent().getExtras() != null) {
            c7817d.m33957c(AbstractC3765z.f14969c, getIntent().getExtras());
        }
        return c7817d;
    }

    @Override // androidx.lifecycle.InterfaceC3744e
    public C3725G.b getDefaultViewModelProviderFactory() {
        if (this.mDefaultFactory == null) {
            this.mDefaultFactory = new C3720C(getApplication(), this, getIntent() != null ? getIntent().getExtras() : null);
        }
        return this.mDefaultFactory;
    }

    public C3301m getFullyDrawnReporter() {
        return this.mFullyDrawnReporter;
    }

    @Deprecated
    public Object getLastCustomNonConfigurationInstance() {
        C3276e c3276e = (C3276e) getLastNonConfigurationInstance();
        if (c3276e != null) {
            return c3276e.f11587a;
        }
        return null;
    }

    @Override // androidx.lifecycle.InterfaceC3752m
    public AbstractC3745f getLifecycle() {
        return this.mLifecycleRegistry;
    }

    @Override // androidx.activity.InterfaceC3305q
    public final OnBackPressedDispatcher getOnBackPressedDispatcher() {
        if (this.mOnBackPressedDispatcher == null) {
            this.mOnBackPressedDispatcher = new OnBackPressedDispatcher(new RunnableC3273b());
            getLifecycle().mo16258a(new InterfaceC3748i() { // from class: androidx.activity.ComponentActivity.6
                @Override // androidx.lifecycle.InterfaceC3748i
                /* JADX INFO: renamed from: a */
                public void mo6378a(InterfaceC3752m interfaceC3752m, AbstractC3745f.a aVar) {
                    if (aVar != AbstractC3745f.a.ON_CREATE || Build.VERSION.SDK_INT < 33) {
                        return;
                    }
                    ComponentActivity.this.mOnBackPressedDispatcher.m12670n(C3275d.m12650a((ComponentActivity) interfaceC3752m));
                }
            });
        }
        return this.mOnBackPressedDispatcher;
    }

    @Override // p552t0.InterfaceC9022d
    public final C3874a getSavedStateRegistry() {
        return this.mSavedStateRegistryController.m38664b();
    }

    @Override // androidx.lifecycle.InterfaceC3728J
    public C3727I getViewModelStore() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        ensureViewModelStore();
        return this.mViewModelStore;
    }

    public void initializeViewTreeOwners() {
        AbstractC3729K.m16204a(getWindow().getDecorView(), this);
        AbstractC3730L.m16205a(getWindow().getDecorView(), this);
        AbstractC9023e.m38669a(getWindow().getDecorView(), this);
        AbstractC3318t.m12743a(getWindow().getDecorView(), this);
        AbstractC3317s.m12742a(getWindow().getDecorView(), this);
    }

    public void invalidateMenu() {
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i10, int i11, Intent intent) {
        if (this.mActivityResultRegistry.m12715b(i10, i11, intent)) {
            return;
        }
        super.onActivityResult(i10, i11, intent);
    }

    @Override // android.app.Activity
    @Deprecated
    public void onBackPressed() {
        getOnBackPressedDispatcher().m12669k();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        Iterator<InterfaceC1450a> it = this.mOnConfigurationChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(configuration);
        }
    }

    @Override // androidx.core.app.AbstractActivityC3542f, android.app.Activity
    protected void onCreate(Bundle bundle) {
        this.mSavedStateRegistryController.m38666d(bundle);
        this.mContextAwareHelper.m25407c(this);
        super.onCreate(bundle);
        FragmentC3762w.m16300e(this);
        int i10 = this.mContentLayoutId;
        if (i10 != 0) {
            setContentView(i10);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i10, Menu menu) {
        if (i10 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i10, menu);
        this.mMenuHostHelper.m6386f(menu, getMenuInflater());
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i10, MenuItem menuItem) {
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        if (i10 == 0) {
            return this.mMenuHostHelper.m6388h(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z10) {
        if (this.mDispatchingOnMultiWindowModeChanged) {
            return;
        }
        Iterator<InterfaceC1450a> it = this.mOnMultiWindowModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(new C3543g(z10));
        }
    }

    @Override // android.app.Activity
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Iterator<InterfaceC1450a> it = this.mOnNewIntentListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i10, Menu menu) {
        this.mMenuHostHelper.m6387g(menu);
        super.onPanelClosed(i10, menu);
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z10) {
        if (this.mDispatchingOnPictureInPictureModeChanged) {
            return;
        }
        Iterator<InterfaceC1450a> it = this.mOnPictureInPictureModeChangedListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(new C3554r(z10));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i10, View view, Menu menu) {
        if (i10 != 0) {
            return true;
        }
        super.onPreparePanel(i10, view, menu);
        this.mMenuHostHelper.m6389i(menu);
        return true;
    }

    @Override // android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        if (this.mActivityResultRegistry.m12715b(i10, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", strArr).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", iArr))) {
            return;
        }
        super.onRequestPermissionsResult(i10, strArr, iArr);
    }

    @Deprecated
    public Object onRetainCustomNonConfigurationInstance() {
        return null;
    }

    @Override // android.app.Activity
    public final Object onRetainNonConfigurationInstance() {
        C3276e c3276e;
        Object objOnRetainCustomNonConfigurationInstance = onRetainCustomNonConfigurationInstance();
        C3727I c3727i = this.mViewModelStore;
        if (c3727i == null && (c3276e = (C3276e) getLastNonConfigurationInstance()) != null) {
            c3727i = c3276e.f11588b;
        }
        if (c3727i == null && objOnRetainCustomNonConfigurationInstance == null) {
            return null;
        }
        C3276e c3276e2 = new C3276e();
        c3276e2.f11587a = objOnRetainCustomNonConfigurationInstance;
        c3276e2.f11588b = c3727i;
        return c3276e2;
    }

    @Override // androidx.core.app.AbstractActivityC3542f, android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        AbstractC3745f lifecycle = getLifecycle();
        if (lifecycle instanceof C3754o) {
            ((C3754o) lifecycle).m16285n(AbstractC3745f.b.CREATED);
        }
        super.onSaveInstanceState(bundle);
        this.mSavedStateRegistryController.m38667e(bundle);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    public void onTrimMemory(int i10) {
        super.onTrimMemory(i10);
        Iterator<InterfaceC1450a> it = this.mOnTrimMemoryListeners.iterator();
        while (it.hasNext()) {
            it.next().accept(Integer.valueOf(i10));
        }
    }

    public Context peekAvailableContext() {
        return this.mContextAwareHelper.m25408d();
    }

    public final <I, O> AbstractC3314c registerForActivityResult(AbstractC6087a abstractC6087a, ActivityResultRegistry activityResultRegistry, InterfaceC3313b interfaceC3313b) {
        return activityResultRegistry.m12719i("activity_rq#" + this.mNextLocalRequestCode.getAndIncrement(), this, abstractC6087a, interfaceC3313b);
    }

    @Override // p156N.InterfaceC1662u
    public void removeMenuProvider(InterfaceC1672z interfaceC1672z) {
        this.mMenuHostHelper.m6390j(interfaceC1672z);
    }

    @Override // p627z.InterfaceC9473d
    public final void removeOnConfigurationChangedListener(InterfaceC1450a interfaceC1450a) {
        this.mOnConfigurationChangedListeners.remove(interfaceC1450a);
    }

    public final void removeOnContextAvailableListener(InterfaceC5960b interfaceC5960b) {
        this.mContextAwareHelper.m25409e(interfaceC5960b);
    }

    @Override // androidx.core.app.InterfaceC3551o
    public final void removeOnMultiWindowModeChangedListener(InterfaceC1450a interfaceC1450a) {
        this.mOnMultiWindowModeChangedListeners.remove(interfaceC1450a);
    }

    public final void removeOnNewIntentListener(InterfaceC1450a interfaceC1450a) {
        this.mOnNewIntentListeners.remove(interfaceC1450a);
    }

    @Override // androidx.core.app.InterfaceC3552p
    public final void removeOnPictureInPictureModeChangedListener(InterfaceC1450a interfaceC1450a) {
        this.mOnPictureInPictureModeChangedListeners.remove(interfaceC1450a);
    }

    @Override // p627z.InterfaceC9474e
    public final void removeOnTrimMemoryListener(InterfaceC1450a interfaceC1450a) {
        this.mOnTrimMemoryListeners.remove(interfaceC1450a);
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (AbstractC9476a.m40301e()) {
                AbstractC9476a.m40298b("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            this.mFullyDrawnReporter.m12698b();
        } finally {
            AbstractC9476a.m40300d();
        }
    }

    @Override // android.app.Activity
    public void setContentView(int i10) {
        initializeViewTreeOwners();
        this.mReportFullyDrawnExecutor.mo12652j(getWindow().getDecorView());
        super.setContentView(i10);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startActivityForResult(Intent intent, int i10) {
        super.startActivityForResult(intent, i10);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startIntentSenderForResult(IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13);
    }

    public void addMenuProvider(InterfaceC1672z interfaceC1672z, InterfaceC3752m interfaceC3752m) {
        this.mMenuHostHelper.m6384d(interfaceC1672z, interfaceC3752m);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startActivityForResult(Intent intent, int i10, Bundle bundle) {
        super.startActivityForResult(intent, i10, bundle);
    }

    @Override // android.app.Activity
    @Deprecated
    public void startIntentSenderForResult(IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) throws IntentSender.SendIntentException {
        super.startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13, bundle);
    }

    public void addMenuProvider(InterfaceC1672z interfaceC1672z, InterfaceC3752m interfaceC3752m, AbstractC3745f.b bVar) {
        this.mMenuHostHelper.m6385e(interfaceC1672z, interfaceC3752m, bVar);
    }

    @Override // android.app.Activity
    public void onMultiWindowModeChanged(boolean z10, Configuration configuration) {
        this.mDispatchingOnMultiWindowModeChanged = true;
        try {
            super.onMultiWindowModeChanged(z10, configuration);
            this.mDispatchingOnMultiWindowModeChanged = false;
            Iterator<InterfaceC1450a> it = this.mOnMultiWindowModeChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().accept(new C3543g(z10, configuration));
            }
        } catch (Throwable th) {
            this.mDispatchingOnMultiWindowModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void onPictureInPictureModeChanged(boolean z10, Configuration configuration) {
        this.mDispatchingOnPictureInPictureModeChanged = true;
        try {
            super.onPictureInPictureModeChanged(z10, configuration);
            this.mDispatchingOnPictureInPictureModeChanged = false;
            Iterator<InterfaceC1450a> it = this.mOnPictureInPictureModeChangedListeners.iterator();
            while (it.hasNext()) {
                it.next().accept(new C3554r(z10, configuration));
            }
        } catch (Throwable th) {
            this.mDispatchingOnPictureInPictureModeChanged = false;
            throw th;
        }
    }

    public final <I, O> AbstractC3314c registerForActivityResult(AbstractC6087a abstractC6087a, InterfaceC3313b interfaceC3313b) {
        return registerForActivityResult(abstractC6087a, this.mActivityResultRegistry, interfaceC3313b);
    }

    @Override // android.app.Activity
    public void setContentView(View view) {
        initializeViewTreeOwners();
        this.mReportFullyDrawnExecutor.mo12652j(getWindow().getDecorView());
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        this.mReportFullyDrawnExecutor.mo12652j(getWindow().getDecorView());
        super.setContentView(view, layoutParams);
    }
}
