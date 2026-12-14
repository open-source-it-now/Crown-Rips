package androidx.fragment.app;

import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.activity.InterfaceC3305q;
import androidx.activity.OnBackPressedDispatcher;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.InterfaceC3315d;
import androidx.core.app.AbstractC3537a;
import androidx.core.app.AbstractC3556t;
import androidx.core.app.InterfaceC3551o;
import androidx.core.app.InterfaceC3552p;
import androidx.lifecycle.AbstractC3745f;
import androidx.lifecycle.C3727I;
import androidx.lifecycle.C3754o;
import androidx.lifecycle.InterfaceC3728J;
import androidx.loader.app.AbstractC3766a;
import androidx.savedstate.C3874a;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import p144M.InterfaceC1450a;
import p156N.InterfaceC1662u;
import p156N.InterfaceC1672z;
import p349d.InterfaceC5960b;
import p552t0.InterfaceC9022d;
import p627z.InterfaceC9473d;
import p627z.InterfaceC9474e;

/* JADX INFO: renamed from: androidx.fragment.app.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractActivityC3701j extends ComponentActivity implements AbstractC3537a.e {
    static final String LIFECYCLE_TAG = "android:support:lifecycle";
    boolean mCreated;
    boolean mResumed;
    final C3704m mFragments = C3704m.m15965b(new a());
    final C3754o mFragmentLifecycleRegistry = new C3754o(this);
    boolean mStopped = true;

    /* JADX INFO: renamed from: androidx.fragment.app.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC3706o implements InterfaceC9473d, InterfaceC9474e, InterfaceC3551o, InterfaceC3552p, InterfaceC3728J, InterfaceC3305q, InterfaceC3315d, InterfaceC9022d, InterfaceC3663A, InterfaceC1662u {
        public a() {
            super(AbstractActivityC3701j.this);
        }

        @Override // androidx.fragment.app.InterfaceC3663A
        /* JADX INFO: renamed from: a */
        public void mo15753a(AbstractC3714w abstractC3714w, Fragment fragment) {
            AbstractActivityC3701j.this.onAttachFragment(fragment);
        }

        @Override // p156N.InterfaceC1662u
        public void addMenuProvider(InterfaceC1672z interfaceC1672z) {
            AbstractActivityC3701j.this.addMenuProvider(interfaceC1672z);
        }

        @Override // p627z.InterfaceC9473d
        public void addOnConfigurationChangedListener(InterfaceC1450a interfaceC1450a) {
            AbstractActivityC3701j.this.addOnConfigurationChangedListener(interfaceC1450a);
        }

        @Override // androidx.core.app.InterfaceC3551o
        public void addOnMultiWindowModeChangedListener(InterfaceC1450a interfaceC1450a) {
            AbstractActivityC3701j.this.addOnMultiWindowModeChangedListener(interfaceC1450a);
        }

        @Override // androidx.core.app.InterfaceC3552p
        public void addOnPictureInPictureModeChangedListener(InterfaceC1450a interfaceC1450a) {
            AbstractActivityC3701j.this.addOnPictureInPictureModeChangedListener(interfaceC1450a);
        }

        @Override // p627z.InterfaceC9474e
        public void addOnTrimMemoryListener(InterfaceC1450a interfaceC1450a) {
            AbstractActivityC3701j.this.addOnTrimMemoryListener(interfaceC1450a);
        }

        @Override // androidx.fragment.app.AbstractC3703l
        /* JADX INFO: renamed from: c */
        public View mo15833c(int i10) {
            return AbstractActivityC3701j.this.findViewById(i10);
        }

        @Override // androidx.fragment.app.AbstractC3703l
        /* JADX INFO: renamed from: d */
        public boolean mo15834d() {
            Window window = AbstractActivityC3701j.this.getWindow();
            return (window == null || window.peekDecorView() == null) ? false : true;
        }

        @Override // androidx.activity.result.InterfaceC3315d
        public ActivityResultRegistry getActivityResultRegistry() {
            return AbstractActivityC3701j.this.getActivityResultRegistry();
        }

        @Override // androidx.lifecycle.InterfaceC3752m
        public AbstractC3745f getLifecycle() {
            return AbstractActivityC3701j.this.mFragmentLifecycleRegistry;
        }

        @Override // androidx.activity.InterfaceC3305q
        public OnBackPressedDispatcher getOnBackPressedDispatcher() {
            return AbstractActivityC3701j.this.getOnBackPressedDispatcher();
        }

        @Override // p552t0.InterfaceC9022d
        public C3874a getSavedStateRegistry() {
            return AbstractActivityC3701j.this.getSavedStateRegistry();
        }

        @Override // androidx.lifecycle.InterfaceC3728J
        public C3727I getViewModelStore() {
            return AbstractActivityC3701j.this.getViewModelStore();
        }

        @Override // androidx.fragment.app.AbstractC3706o
        /* JADX INFO: renamed from: h */
        public void mo15953h(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            AbstractActivityC3701j.this.dump(str, fileDescriptor, printWriter, strArr);
        }

        @Override // androidx.fragment.app.AbstractC3706o
        /* JADX INFO: renamed from: j */
        public LayoutInflater mo15955j() {
            return AbstractActivityC3701j.this.getLayoutInflater().cloneInContext(AbstractActivityC3701j.this);
        }

        @Override // androidx.fragment.app.AbstractC3706o
        /* JADX INFO: renamed from: l */
        public boolean mo15956l(String str) {
            return AbstractC3537a.m14458y(AbstractActivityC3701j.this, str);
        }

        @Override // androidx.fragment.app.AbstractC3706o
        /* JADX INFO: renamed from: o */
        public void mo15957o() {
            m15958p();
        }

        /* JADX INFO: renamed from: p */
        public void m15958p() {
            AbstractActivityC3701j.this.invalidateMenu();
        }

        @Override // androidx.fragment.app.AbstractC3706o
        /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
        public AbstractActivityC3701j mo15954i() {
            return AbstractActivityC3701j.this;
        }

        @Override // p156N.InterfaceC1662u
        public void removeMenuProvider(InterfaceC1672z interfaceC1672z) {
            AbstractActivityC3701j.this.removeMenuProvider(interfaceC1672z);
        }

        @Override // p627z.InterfaceC9473d
        public void removeOnConfigurationChangedListener(InterfaceC1450a interfaceC1450a) {
            AbstractActivityC3701j.this.removeOnConfigurationChangedListener(interfaceC1450a);
        }

        @Override // androidx.core.app.InterfaceC3551o
        public void removeOnMultiWindowModeChangedListener(InterfaceC1450a interfaceC1450a) {
            AbstractActivityC3701j.this.removeOnMultiWindowModeChangedListener(interfaceC1450a);
        }

        @Override // androidx.core.app.InterfaceC3552p
        public void removeOnPictureInPictureModeChangedListener(InterfaceC1450a interfaceC1450a) {
            AbstractActivityC3701j.this.removeOnPictureInPictureModeChangedListener(interfaceC1450a);
        }

        @Override // p627z.InterfaceC9474e
        public void removeOnTrimMemoryListener(InterfaceC1450a interfaceC1450a) {
            AbstractActivityC3701j.this.removeOnTrimMemoryListener(interfaceC1450a);
        }
    }

    public AbstractActivityC3701j() {
        m15951p();
    }

    /* JADX INFO: renamed from: n */
    public static /* synthetic */ Bundle m15949n(AbstractActivityC3701j abstractActivityC3701j) {
        abstractActivityC3701j.markFragmentsCreated();
        abstractActivityC3701j.mFragmentLifecycleRegistry.m16284i(AbstractC3745f.a.ON_STOP);
        return new Bundle();
    }

    /* JADX INFO: renamed from: p */
    private void m15951p() {
        getSavedStateRegistry().m17454h(LIFECYCLE_TAG, new C3874a.c() { // from class: androidx.fragment.app.f
            @Override // androidx.savedstate.C3874a.c
            /* JADX INFO: renamed from: a */
            public final Bundle mo12689a() {
                return AbstractActivityC3701j.m15949n(this.f14728a);
            }
        });
        addOnConfigurationChangedListener(new InterfaceC1450a() { // from class: androidx.fragment.app.g
            @Override // p144M.InterfaceC1450a
            public final void accept(Object obj) {
                this.f14729a.mFragments.m15977m();
            }
        });
        addOnNewIntentListener(new InterfaceC1450a() { // from class: androidx.fragment.app.h
            @Override // p144M.InterfaceC1450a
            public final void accept(Object obj) {
                this.f14730a.mFragments.m15977m();
            }
        });
        addOnContextAvailableListener(new InterfaceC5960b() { // from class: androidx.fragment.app.i
            @Override // p349d.InterfaceC5960b
            /* JADX INFO: renamed from: a */
            public final void mo12690a(Context context) {
                this.f14731a.mFragments.m15966a(null);
            }
        });
    }

    /* JADX INFO: renamed from: q */
    private static boolean m15952q(AbstractC3714w abstractC3714w, AbstractC3745f.b bVar) {
        boolean zM15952q = false;
        for (Fragment fragment : abstractC3714w.m16117u0()) {
            if (fragment != null) {
                if (fragment.getHost() != null) {
                    zM15952q |= m15952q(fragment.getChildFragmentManager(), bVar);
                }
                C3687I c3687i = fragment.mViewLifecycleOwner;
                if (c3687i != null && c3687i.getLifecycle().mo16259b().m16270b(AbstractC3745f.b.STARTED)) {
                    fragment.mViewLifecycleOwner.m15873f(bVar);
                    zM15952q = true;
                }
                if (fragment.mLifecycleRegistry.mo16259b().m16270b(AbstractC3745f.b.STARTED)) {
                    fragment.mLifecycleRegistry.m16285n(bVar);
                    zM15952q = true;
                }
            }
        }
        return zM15952q;
    }

    final View dispatchFragmentsOnCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        return this.mFragments.m15978n(view, str, context, attributeSet);
    }

    @Override // android.app.Activity
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        if (shouldDumpInternalState(strArr)) {
            printWriter.print(str);
            printWriter.print("Local FragmentActivity ");
            printWriter.print(Integer.toHexString(System.identityHashCode(this)));
            printWriter.println(" State:");
            String str2 = str + "  ";
            printWriter.print(str2);
            printWriter.print("mCreated=");
            printWriter.print(this.mCreated);
            printWriter.print(" mResumed=");
            printWriter.print(this.mResumed);
            printWriter.print(" mStopped=");
            printWriter.print(this.mStopped);
            if (getApplication() != null) {
                AbstractC3766a.m16317b(this).mo16318a(str2, fileDescriptor, printWriter, strArr);
            }
            this.mFragments.m15976l().m16082X(str, fileDescriptor, printWriter, strArr);
        }
    }

    public AbstractC3714w getSupportFragmentManager() {
        return this.mFragments.m15976l();
    }

    @Deprecated
    public AbstractC3766a getSupportLoaderManager() {
        return AbstractC3766a.m16317b(this);
    }

    void markFragmentsCreated() {
        while (m15952q(getSupportFragmentManager(), AbstractC3745f.b.CREATED)) {
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i10, int i11, Intent intent) {
        this.mFragments.m15977m();
        super.onActivityResult(i10, i11, intent);
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.AbstractActivityC3542f, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mFragmentLifecycleRegistry.m16284i(AbstractC3745f.a.ON_CREATE);
        this.mFragments.m15969e();
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory2
    public View onCreateView(View view, String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(view, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(view, str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.mFragments.m15970f();
        this.mFragmentLifecycleRegistry.m16284i(AbstractC3745f.a.ON_DESTROY);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i10, MenuItem menuItem) {
        if (super.onMenuItemSelected(i10, menuItem)) {
            return true;
        }
        if (i10 == 6) {
            return this.mFragments.m15968d(menuItem);
        }
        return false;
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        this.mResumed = false;
        this.mFragments.m15971g();
        this.mFragmentLifecycleRegistry.m16284i(AbstractC3745f.a.ON_PAUSE);
    }

    @Override // android.app.Activity
    protected void onPostResume() {
        super.onPostResume();
        onResumeFragments();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        this.mFragments.m15977m();
        super.onRequestPermissionsResult(i10, strArr, iArr);
    }

    @Override // android.app.Activity
    protected void onResume() {
        this.mFragments.m15977m();
        super.onResume();
        this.mResumed = true;
        this.mFragments.m15975k();
    }

    protected void onResumeFragments() {
        this.mFragmentLifecycleRegistry.m16284i(AbstractC3745f.a.ON_RESUME);
        this.mFragments.m15972h();
    }

    @Override // android.app.Activity
    protected void onStart() {
        this.mFragments.m15977m();
        super.onStart();
        this.mStopped = false;
        if (!this.mCreated) {
            this.mCreated = true;
            this.mFragments.m15967c();
        }
        this.mFragments.m15975k();
        this.mFragmentLifecycleRegistry.m16284i(AbstractC3745f.a.ON_START);
        this.mFragments.m15973i();
    }

    @Override // android.app.Activity
    public void onStateNotSaved() {
        this.mFragments.m15977m();
    }

    @Override // android.app.Activity
    protected void onStop() {
        super.onStop();
        this.mStopped = true;
        markFragmentsCreated();
        this.mFragments.m15974j();
        this.mFragmentLifecycleRegistry.m16284i(AbstractC3745f.a.ON_STOP);
    }

    public void setEnterSharedElementCallback(AbstractC3556t abstractC3556t) {
        AbstractC3537a.m14456w(this, abstractC3556t);
    }

    public void setExitSharedElementCallback(AbstractC3556t abstractC3556t) {
        AbstractC3537a.m14457x(this, abstractC3556t);
    }

    public void startActivityFromFragment(Fragment fragment, Intent intent, int i10) {
        startActivityFromFragment(fragment, intent, i10, (Bundle) null);
    }

    @Deprecated
    public void startIntentSenderFromFragment(Fragment fragment, IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) throws IntentSender.SendIntentException {
        if (i10 == -1) {
            AbstractC3537a.m14449A(this, intentSender, i10, intent, i11, i12, i13, bundle);
        } else {
            fragment.startIntentSenderForResult(intentSender, i10, intent, i11, i12, i13, bundle);
        }
    }

    public void supportFinishAfterTransition() {
        AbstractC3537a.m14452s(this);
    }

    @Deprecated
    public void supportInvalidateOptionsMenu() {
        invalidateMenu();
    }

    public void supportPostponeEnterTransition() {
        AbstractC3537a.m14453t(this);
    }

    public void supportStartPostponedEnterTransition() {
        AbstractC3537a.m14450B(this);
    }

    public void startActivityFromFragment(Fragment fragment, Intent intent, int i10, Bundle bundle) {
        if (i10 == -1) {
            AbstractC3537a.m14459z(this, intent, -1, bundle);
        } else {
            fragment.startActivityForResult(intent, i10, bundle);
        }
    }

    @Override // android.app.Activity, android.view.LayoutInflater.Factory
    public View onCreateView(String str, Context context, AttributeSet attributeSet) {
        View viewDispatchFragmentsOnCreateView = dispatchFragmentsOnCreateView(null, str, context, attributeSet);
        return viewDispatchFragmentsOnCreateView == null ? super.onCreateView(str, context, attributeSet) : viewDispatchFragmentsOnCreateView;
    }

    @Deprecated
    public void onAttachFragment(Fragment fragment) {
    }

    @Override // androidx.core.app.AbstractC3537a.e
    @Deprecated
    public final void validateRequestPermissionsRequestCode(int i10) {
    }
}
