package androidx.fragment.app;

import android.animation.Animator;
import android.app.Activity;
import android.app.Application;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.activity.result.AbstractC3314c;
import androidx.activity.result.ActivityResultRegistry;
import androidx.activity.result.InterfaceC3313b;
import androidx.activity.result.InterfaceC3315d;
import androidx.core.app.AbstractC3538b;
import androidx.core.app.AbstractC3556t;
import androidx.lifecycle.AbstractC3729K;
import androidx.lifecycle.AbstractC3730L;
import androidx.lifecycle.AbstractC3745f;
import androidx.lifecycle.AbstractC3765z;
import androidx.lifecycle.C3720C;
import androidx.lifecycle.C3725G;
import androidx.lifecycle.C3727I;
import androidx.lifecycle.C3754o;
import androidx.lifecycle.C3758s;
import androidx.lifecycle.InterfaceC3728J;
import androidx.lifecycle.InterfaceC3744e;
import androidx.lifecycle.InterfaceC3748i;
import androidx.lifecycle.InterfaceC3752m;
import androidx.lifecycle.LiveData;
import androidx.loader.app.AbstractC3766a;
import androidx.savedstate.C3874a;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import p156N.AbstractC1660t;
import p362e.AbstractC6087a;
import p390g0.C6631c;
import p440k0.AbstractC7814a;
import p440k0.C7817d;
import p476n.InterfaceC8317a;
import p552t0.AbstractC9023e;
import p552t0.C9021c;
import p552t0.InterfaceC9022d;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class Fragment implements ComponentCallbacks, View.OnCreateContextMenuListener, InterfaceC3752m, InterfaceC3728J, InterfaceC3744e, InterfaceC9022d {
    static final int ACTIVITY_CREATED = 4;
    static final int ATTACHED = 0;
    static final int AWAITING_ENTER_EFFECTS = 6;
    static final int AWAITING_EXIT_EFFECTS = 3;
    static final int CREATED = 1;
    static final int INITIALIZING = -1;
    static final int RESUMED = 7;
    static final int STARTED = 5;
    static final Object USE_DEFAULT_TRANSITION = new Object();
    static final int VIEW_CREATED = 2;
    boolean mAdded;
    C3679j mAnimationInfo;
    Bundle mArguments;
    int mBackStackNesting;
    boolean mBeingSaved;
    private boolean mCalled;
    ViewGroup mContainer;
    int mContainerId;
    private int mContentLayoutId;
    C3725G.b mDefaultFactory;
    boolean mDeferStart;
    boolean mDetached;
    int mFragmentId;
    AbstractC3714w mFragmentManager;
    boolean mFromLayout;
    boolean mHasMenu;
    boolean mHidden;
    boolean mHiddenChanged;
    AbstractC3706o mHost;
    boolean mInLayout;
    boolean mIsCreated;
    LayoutInflater mLayoutInflater;
    C3754o mLifecycleRegistry;
    Fragment mParentFragment;
    boolean mPerformedCreateView;
    Handler mPostponedHandler;
    public String mPreviousWho;
    boolean mRemoving;
    boolean mRestored;
    boolean mRetainInstance;
    boolean mRetainInstanceChangedWhileDetached;
    Bundle mSavedFragmentState;
    C9021c mSavedStateRegistryController;
    Boolean mSavedUserVisibleHint;
    Bundle mSavedViewRegistryState;
    SparseArray<Parcelable> mSavedViewState;
    String mTag;
    Fragment mTarget;
    int mTargetRequestCode;
    View mView;
    C3687I mViewLifecycleOwner;
    int mState = -1;
    String mWho = UUID.randomUUID().toString();
    String mTargetWho = null;
    private Boolean mIsPrimaryNavigationFragment = null;
    AbstractC3714w mChildFragmentManager = new C3715x();
    boolean mMenuVisible = true;
    boolean mUserVisibleHint = true;
    Runnable mPostponedDurationRunnable = new RunnableC3671b();
    AbstractC3745f.b mMaxState = AbstractC3745f.b.RESUMED;
    C3758s mViewLifecycleOwnerLiveData = new C3758s();
    private final AtomicInteger mNextLocalRequestCode = new AtomicInteger();
    private final ArrayList<AbstractC3682m> mOnPreAttachedListeners = new ArrayList<>();
    private final AbstractC3682m mSavedStateAttachListener = new C3672c();

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C3670a extends AbstractC3314c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AtomicReference f14552a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractC6087a f14553b;

        C3670a(AtomicReference atomicReference, AbstractC6087a abstractC6087a) {
            this.f14552a = atomicReference;
            this.f14553b = abstractC6087a;
        }

        @Override // androidx.activity.result.AbstractC3314c
        /* JADX INFO: renamed from: a */
        public AbstractC6087a mo12722a() {
            return this.f14553b;
        }

        @Override // androidx.activity.result.AbstractC3314c
        /* JADX INFO: renamed from: c */
        public void mo12723c(Object obj, AbstractC3538b abstractC3538b) {
            AbstractC3314c abstractC3314c = (AbstractC3314c) this.f14552a.get();
            if (abstractC3314c == null) {
                throw new IllegalStateException("Operation cannot be started before fragment is in created state");
            }
            abstractC3314c.mo12723c(obj, abstractC3538b);
        }

        @Override // androidx.activity.result.AbstractC3314c
        /* JADX INFO: renamed from: d */
        public void mo12724d() {
            AbstractC3314c abstractC3314c = (AbstractC3314c) this.f14552a.getAndSet(null);
            if (abstractC3314c != null) {
                abstractC3314c.mo12724d();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class RunnableC3671b implements Runnable {
        RunnableC3671b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.startPostponedEnterTransition();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C3672c extends AbstractC3682m {
        C3672c() {
            super(null);
        }

        @Override // androidx.fragment.app.Fragment.AbstractC3682m
        /* JADX INFO: renamed from: a */
        void mo15832a() {
            Fragment.this.mSavedStateRegistryController.m38665c();
            AbstractC3765z.m16313c(Fragment.this);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class RunnableC3673d implements Runnable {
        RunnableC3673d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Fragment.this.callStartTransitionListener(false);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class RunnableC3674e implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC3689K f14558a;

        RunnableC3674e(AbstractC3689K abstractC3689K) {
            this.f14558a = abstractC3689K;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f14558a.m15886g();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C3675f extends AbstractC3703l {
        C3675f() {
        }

        @Override // androidx.fragment.app.AbstractC3703l
        /* JADX INFO: renamed from: c */
        public View mo15833c(int i10) {
            View view = Fragment.this.mView;
            if (view != null) {
                return view.findViewById(i10);
            }
            throw new IllegalStateException("Fragment " + Fragment.this + " does not have a view");
        }

        @Override // androidx.fragment.app.AbstractC3703l
        /* JADX INFO: renamed from: d */
        public boolean mo15834d() {
            return Fragment.this.mView != null;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C3676g implements InterfaceC8317a {
        C3676g() {
        }

        @Override // p476n.InterfaceC8317a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ActivityResultRegistry apply(Void r10) {
            Fragment fragment = Fragment.this;
            Object obj = fragment.mHost;
            return obj instanceof InterfaceC3315d ? ((InterfaceC3315d) obj).getActivityResultRegistry() : fragment.requireActivity().getActivityResultRegistry();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C3677h implements InterfaceC8317a {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ActivityResultRegistry f14562a;

        C3677h(ActivityResultRegistry activityResultRegistry) {
            this.f14562a = activityResultRegistry;
        }

        @Override // p476n.InterfaceC8317a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public ActivityResultRegistry apply(Void r10) {
            return this.f14562a;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C3678i extends AbstractC3682m {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC8317a f14564a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AtomicReference f14565b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AbstractC6087a f14566c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ InterfaceC3313b f14567d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C3678i(InterfaceC8317a interfaceC8317a, AtomicReference atomicReference, AbstractC6087a abstractC6087a, InterfaceC3313b interfaceC3313b) {
            super(null);
            this.f14564a = interfaceC8317a;
            this.f14565b = atomicReference;
            this.f14566c = abstractC6087a;
            this.f14567d = interfaceC3313b;
        }

        @Override // androidx.fragment.app.Fragment.AbstractC3682m
        /* JADX INFO: renamed from: a */
        void mo15832a() {
            String strGenerateActivityResultKey = Fragment.this.generateActivityResultKey();
            this.f14565b.set(((ActivityResultRegistry) this.f14564a.apply(null)).m12719i(strGenerateActivityResultKey, Fragment.this, this.f14566c, this.f14567d));
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class C3679j {

        /* JADX INFO: renamed from: a */
        View f14569a;

        /* JADX INFO: renamed from: b */
        boolean f14570b;

        /* JADX INFO: renamed from: c */
        int f14571c;

        /* JADX INFO: renamed from: d */
        int f14572d;

        /* JADX INFO: renamed from: e */
        int f14573e;

        /* JADX INFO: renamed from: f */
        int f14574f;

        /* JADX INFO: renamed from: g */
        int f14575g;

        /* JADX INFO: renamed from: h */
        ArrayList f14576h;

        /* JADX INFO: renamed from: i */
        ArrayList f14577i;

        /* JADX INFO: renamed from: j */
        Object f14578j = null;

        /* JADX INFO: renamed from: k */
        Object f14579k;

        /* JADX INFO: renamed from: l */
        Object f14580l;

        /* JADX INFO: renamed from: m */
        Object f14581m;

        /* JADX INFO: renamed from: n */
        Object f14582n;

        /* JADX INFO: renamed from: o */
        Object f14583o;

        /* JADX INFO: renamed from: p */
        Boolean f14584p;

        /* JADX INFO: renamed from: q */
        Boolean f14585q;

        /* JADX INFO: renamed from: r */
        float f14586r;

        /* JADX INFO: renamed from: s */
        View f14587s;

        /* JADX INFO: renamed from: t */
        boolean f14588t;

        C3679j() {
            Object obj = Fragment.USE_DEFAULT_TRANSITION;
            this.f14579k = obj;
            this.f14580l = null;
            this.f14581m = obj;
            this.f14582n = null;
            this.f14583o = obj;
            this.f14586r = 1.0f;
            this.f14587s = null;
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class C3680k {
        /* JADX INFO: renamed from: a */
        static void m15837a(View view) {
            view.cancelPendingInputEvents();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class C3681l extends RuntimeException {
        public C3681l(String str, Exception exc) {
            super(str, exc);
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$m */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static abstract class AbstractC3682m {
        private AbstractC3682m() {
        }

        /* JADX INFO: renamed from: a */
        abstract void mo15832a();

        /* synthetic */ AbstractC3682m(RunnableC3671b runnableC3671b) {
            this();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.Fragment$n */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class C3683n implements Parcelable {
        public static final Parcelable.Creator<C3683n> CREATOR = new a();

        /* JADX INFO: renamed from: a */
        final Bundle f14589a;

        /* JADX INFO: renamed from: androidx.fragment.app.Fragment$n$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C3683n createFromParcel(Parcel parcel) {
                return new C3683n(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C3683n createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C3683n(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public C3683n[] newArray(int i10) {
                return new C3683n[i10];
            }
        }

        C3683n(Parcel parcel, ClassLoader classLoader) {
            Bundle bundle = parcel.readBundle();
            this.f14589a = bundle;
            if (classLoader == null || bundle == null) {
                return;
            }
            bundle.setClassLoader(classLoader);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            parcel.writeBundle(this.f14589a);
        }
    }

    public Fragment() {
        m15828d();
    }

    /* JADX INFO: renamed from: a */
    private C3679j m15825a() {
        if (this.mAnimationInfo == null) {
            this.mAnimationInfo = new C3679j();
        }
        return this.mAnimationInfo;
    }

    /* JADX INFO: renamed from: b */
    private int m15826b() {
        AbstractC3745f.b bVar = this.mMaxState;
        return (bVar == AbstractC3745f.b.INITIALIZED || this.mParentFragment == null) ? bVar.ordinal() : Math.min(bVar.ordinal(), this.mParentFragment.m15826b());
    }

    /* JADX INFO: renamed from: c */
    private Fragment m15827c(boolean z10) {
        String str;
        if (z10) {
            C6631c.m29033j(this);
        }
        Fragment fragment = this.mTarget;
        if (fragment != null) {
            return fragment;
        }
        AbstractC3714w abstractC3714w = this.mFragmentManager;
        if (abstractC3714w == null || (str = this.mTargetWho) == null) {
            return null;
        }
        return abstractC3714w.m16094g0(str);
    }

    /* JADX INFO: renamed from: d */
    private void m15828d() {
        this.mLifecycleRegistry = new C3754o(this);
        this.mSavedStateRegistryController = C9021c.m38663a(this);
        this.mDefaultFactory = null;
        if (this.mOnPreAttachedListeners.contains(this.mSavedStateAttachListener)) {
            return;
        }
        m15830f(this.mSavedStateAttachListener);
    }

    /* JADX INFO: renamed from: e */
    private AbstractC3314c m15829e(AbstractC6087a abstractC6087a, InterfaceC8317a interfaceC8317a, InterfaceC3313b interfaceC3313b) {
        if (this.mState <= 1) {
            AtomicReference atomicReference = new AtomicReference();
            m15830f(new C3678i(interfaceC8317a, atomicReference, abstractC6087a, interfaceC3313b));
            return new C3670a(atomicReference, abstractC6087a);
        }
        throw new IllegalStateException("Fragment " + this + " is attempting to registerForActivityResult after being created. Fragments must call registerForActivityResult() before they are created (i.e. initialization, onAttach(), or onCreate()).");
    }

    /* JADX INFO: renamed from: f */
    private void m15830f(AbstractC3682m abstractC3682m) {
        if (this.mState >= 0) {
            abstractC3682m.mo15832a();
        } else {
            this.mOnPreAttachedListeners.add(abstractC3682m);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m15831g() {
        if (AbstractC3714w.m16005I0(3)) {
            Log.d("FragmentManager", "moveto RESTORE_VIEW_STATE: " + this);
        }
        if (this.mView != null) {
            restoreViewState(this.mSavedFragmentState);
        }
        this.mSavedFragmentState = null;
    }

    @Deprecated
    public static Fragment instantiate(Context context, String str) {
        return instantiate(context, str, null);
    }

    void callStartTransitionListener(boolean z10) {
        ViewGroup viewGroup;
        AbstractC3714w abstractC3714w;
        C3679j c3679j = this.mAnimationInfo;
        if (c3679j != null) {
            c3679j.f14588t = false;
        }
        if (this.mView == null || (viewGroup = this.mContainer) == null || (abstractC3714w = this.mFragmentManager) == null) {
            return;
        }
        AbstractC3689K abstractC3689KM15878n = AbstractC3689K.m15878n(viewGroup, abstractC3714w);
        abstractC3689KM15878n.m15891p();
        if (z10) {
            this.mHost.m15985g().post(new RunnableC3674e(abstractC3689KM15878n));
        } else {
            abstractC3689KM15878n.m15886g();
        }
        Handler handler = this.mPostponedHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mPostponedDurationRunnable);
            this.mPostponedHandler = null;
        }
    }

    AbstractC3703l createFragmentContainer() {
        return new C3675f();
    }

    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        printWriter.print(str);
        printWriter.print("mFragmentId=#");
        printWriter.print(Integer.toHexString(this.mFragmentId));
        printWriter.print(" mContainerId=#");
        printWriter.print(Integer.toHexString(this.mContainerId));
        printWriter.print(" mTag=");
        printWriter.println(this.mTag);
        printWriter.print(str);
        printWriter.print("mState=");
        printWriter.print(this.mState);
        printWriter.print(" mWho=");
        printWriter.print(this.mWho);
        printWriter.print(" mBackStackNesting=");
        printWriter.println(this.mBackStackNesting);
        printWriter.print(str);
        printWriter.print("mAdded=");
        printWriter.print(this.mAdded);
        printWriter.print(" mRemoving=");
        printWriter.print(this.mRemoving);
        printWriter.print(" mFromLayout=");
        printWriter.print(this.mFromLayout);
        printWriter.print(" mInLayout=");
        printWriter.println(this.mInLayout);
        printWriter.print(str);
        printWriter.print("mHidden=");
        printWriter.print(this.mHidden);
        printWriter.print(" mDetached=");
        printWriter.print(this.mDetached);
        printWriter.print(" mMenuVisible=");
        printWriter.print(this.mMenuVisible);
        printWriter.print(" mHasMenu=");
        printWriter.println(this.mHasMenu);
        printWriter.print(str);
        printWriter.print("mRetainInstance=");
        printWriter.print(this.mRetainInstance);
        printWriter.print(" mUserVisibleHint=");
        printWriter.println(this.mUserVisibleHint);
        if (this.mFragmentManager != null) {
            printWriter.print(str);
            printWriter.print("mFragmentManager=");
            printWriter.println(this.mFragmentManager);
        }
        if (this.mHost != null) {
            printWriter.print(str);
            printWriter.print("mHost=");
            printWriter.println(this.mHost);
        }
        if (this.mParentFragment != null) {
            printWriter.print(str);
            printWriter.print("mParentFragment=");
            printWriter.println(this.mParentFragment);
        }
        if (this.mArguments != null) {
            printWriter.print(str);
            printWriter.print("mArguments=");
            printWriter.println(this.mArguments);
        }
        if (this.mSavedFragmentState != null) {
            printWriter.print(str);
            printWriter.print("mSavedFragmentState=");
            printWriter.println(this.mSavedFragmentState);
        }
        if (this.mSavedViewState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewState=");
            printWriter.println(this.mSavedViewState);
        }
        if (this.mSavedViewRegistryState != null) {
            printWriter.print(str);
            printWriter.print("mSavedViewRegistryState=");
            printWriter.println(this.mSavedViewRegistryState);
        }
        Fragment fragmentM15827c = m15827c(false);
        if (fragmentM15827c != null) {
            printWriter.print(str);
            printWriter.print("mTarget=");
            printWriter.print(fragmentM15827c);
            printWriter.print(" mTargetRequestCode=");
            printWriter.println(this.mTargetRequestCode);
        }
        printWriter.print(str);
        printWriter.print("mPopDirection=");
        printWriter.println(getPopDirection());
        if (getEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getEnterAnim=");
            printWriter.println(getEnterAnim());
        }
        if (getExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getExitAnim=");
            printWriter.println(getExitAnim());
        }
        if (getPopEnterAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopEnterAnim=");
            printWriter.println(getPopEnterAnim());
        }
        if (getPopExitAnim() != 0) {
            printWriter.print(str);
            printWriter.print("getPopExitAnim=");
            printWriter.println(getPopExitAnim());
        }
        if (this.mContainer != null) {
            printWriter.print(str);
            printWriter.print("mContainer=");
            printWriter.println(this.mContainer);
        }
        if (this.mView != null) {
            printWriter.print(str);
            printWriter.print("mView=");
            printWriter.println(this.mView);
        }
        if (getAnimatingAway() != null) {
            printWriter.print(str);
            printWriter.print("mAnimatingAway=");
            printWriter.println(getAnimatingAway());
        }
        if (getContext() != null) {
            AbstractC3766a.m16317b(this).mo16318a(str, fileDescriptor, printWriter, strArr);
        }
        printWriter.print(str);
        printWriter.println("Child " + this.mChildFragmentManager + ":");
        this.mChildFragmentManager.m16082X(str + "  ", fileDescriptor, printWriter, strArr);
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    Fragment findFragmentByWho(String str) {
        return str.equals(this.mWho) ? this : this.mChildFragmentManager.m16102k0(str);
    }

    String generateActivityResultKey() {
        return "fragment_" + this.mWho + "_rq#" + this.mNextLocalRequestCode.getAndIncrement();
    }

    public final AbstractActivityC3701j getActivity() {
        AbstractC3706o abstractC3706o = this.mHost;
        if (abstractC3706o == null) {
            return null;
        }
        return (AbstractActivityC3701j) abstractC3706o.m15983e();
    }

    public boolean getAllowEnterTransitionOverlap() {
        Boolean bool;
        C3679j c3679j = this.mAnimationInfo;
        if (c3679j == null || (bool = c3679j.f14585q) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public boolean getAllowReturnTransitionOverlap() {
        Boolean bool;
        C3679j c3679j = this.mAnimationInfo;
        if (c3679j == null || (bool = c3679j.f14584p) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    View getAnimatingAway() {
        C3679j c3679j = this.mAnimationInfo;
        if (c3679j == null) {
            return null;
        }
        return c3679j.f14569a;
    }

    public final Bundle getArguments() {
        return this.mArguments;
    }

    public final AbstractC3714w getChildFragmentManager() {
        if (this.mHost != null) {
            return this.mChildFragmentManager;
        }
        throw new IllegalStateException("Fragment " + this + " has not been attached yet.");
    }

    public Context getContext() {
        AbstractC3706o abstractC3706o = this.mHost;
        if (abstractC3706o == null) {
            return null;
        }
        return abstractC3706o.m15984f();
    }

    @Override // androidx.lifecycle.InterfaceC3744e
    public AbstractC7814a getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = requireContext().getApplicationContext();
        while (true) {
            if (!(applicationContext instanceof ContextWrapper)) {
                application = null;
                break;
            }
            if (applicationContext instanceof Application) {
                application = (Application) applicationContext;
                break;
            }
            applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
        }
        if (application == null && AbstractC3714w.m16005I0(3)) {
            Log.d("FragmentManager", "Could not find Application instance from Context " + requireContext().getApplicationContext() + ", you will not be able to use AndroidViewModel with the default ViewModelProvider.Factory");
        }
        C7817d c7817d = new C7817d();
        if (application != null) {
            c7817d.m33957c(C3725G.a.f14867h, application);
        }
        c7817d.m33957c(AbstractC3765z.f14967a, this);
        c7817d.m33957c(AbstractC3765z.f14968b, this);
        if (getArguments() != null) {
            c7817d.m33957c(AbstractC3765z.f14969c, getArguments());
        }
        return c7817d;
    }

    @Override // androidx.lifecycle.InterfaceC3744e
    public C3725G.b getDefaultViewModelProviderFactory() {
        Application application;
        if (this.mFragmentManager == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (this.mDefaultFactory == null) {
            Context applicationContext = requireContext().getApplicationContext();
            while (true) {
                if (!(applicationContext instanceof ContextWrapper)) {
                    application = null;
                    break;
                }
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            }
            if (application == null && AbstractC3714w.m16005I0(3)) {
                Log.d("FragmentManager", "Could not find Application instance from Context " + requireContext().getApplicationContext() + ", you will need CreationExtras to use AndroidViewModel with the default ViewModelProvider.Factory");
            }
            this.mDefaultFactory = new C3720C(application, this, getArguments());
        }
        return this.mDefaultFactory;
    }

    int getEnterAnim() {
        C3679j c3679j = this.mAnimationInfo;
        if (c3679j == null) {
            return 0;
        }
        return c3679j.f14571c;
    }

    public Object getEnterTransition() {
        C3679j c3679j = this.mAnimationInfo;
        if (c3679j == null) {
            return null;
        }
        return c3679j.f14578j;
    }

    AbstractC3556t getEnterTransitionCallback() {
        C3679j c3679j = this.mAnimationInfo;
        if (c3679j == null) {
            return null;
        }
        c3679j.getClass();
        return null;
    }

    int getExitAnim() {
        C3679j c3679j = this.mAnimationInfo;
        if (c3679j == null) {
            return 0;
        }
        return c3679j.f14572d;
    }

    public Object getExitTransition() {
        C3679j c3679j = this.mAnimationInfo;
        if (c3679j == null) {
            return null;
        }
        return c3679j.f14580l;
    }

    AbstractC3556t getExitTransitionCallback() {
        C3679j c3679j = this.mAnimationInfo;
        if (c3679j == null) {
            return null;
        }
        c3679j.getClass();
        return null;
    }

    View getFocusedView() {
        C3679j c3679j = this.mAnimationInfo;
        if (c3679j == null) {
            return null;
        }
        return c3679j.f14587s;
    }

    @Deprecated
    public final AbstractC3714w getFragmentManager() {
        return this.mFragmentManager;
    }

    public final Object getHost() {
        AbstractC3706o abstractC3706o = this.mHost;
        if (abstractC3706o == null) {
            return null;
        }
        return abstractC3706o.mo15954i();
    }

    public final int getId() {
        return this.mFragmentId;
    }

    public final LayoutInflater getLayoutInflater() {
        LayoutInflater layoutInflater = this.mLayoutInflater;
        return layoutInflater == null ? performGetLayoutInflater(null) : layoutInflater;
    }

    @Override // androidx.lifecycle.InterfaceC3752m
    public AbstractC3745f getLifecycle() {
        return this.mLifecycleRegistry;
    }

    @Deprecated
    public AbstractC3766a getLoaderManager() {
        return AbstractC3766a.m16317b(this);
    }

    int getNextTransition() {
        C3679j c3679j = this.mAnimationInfo;
        if (c3679j == null) {
            return 0;
        }
        return c3679j.f14575g;
    }

    public final Fragment getParentFragment() {
        return this.mParentFragment;
    }

    public final AbstractC3714w getParentFragmentManager() {
        AbstractC3714w abstractC3714w = this.mFragmentManager;
        if (abstractC3714w != null) {
            return abstractC3714w;
        }
        throw new IllegalStateException("Fragment " + this + " not associated with a fragment manager.");
    }

    boolean getPopDirection() {
        C3679j c3679j = this.mAnimationInfo;
        if (c3679j == null) {
            return false;
        }
        return c3679j.f14570b;
    }

    int getPopEnterAnim() {
        C3679j c3679j = this.mAnimationInfo;
        if (c3679j == null) {
            return 0;
        }
        return c3679j.f14573e;
    }

    int getPopExitAnim() {
        C3679j c3679j = this.mAnimationInfo;
        if (c3679j == null) {
            return 0;
        }
        return c3679j.f14574f;
    }

    float getPostOnViewCreatedAlpha() {
        C3679j c3679j = this.mAnimationInfo;
        if (c3679j == null) {
            return 1.0f;
        }
        return c3679j.f14586r;
    }

    public Object getReenterTransition() {
        C3679j c3679j = this.mAnimationInfo;
        if (c3679j == null) {
            return null;
        }
        Object obj = c3679j.f14581m;
        return obj == USE_DEFAULT_TRANSITION ? getExitTransition() : obj;
    }

    public final Resources getResources() {
        return requireContext().getResources();
    }

    @Deprecated
    public final boolean getRetainInstance() {
        C6631c.m29031h(this);
        return this.mRetainInstance;
    }

    public Object getReturnTransition() {
        C3679j c3679j = this.mAnimationInfo;
        if (c3679j == null) {
            return null;
        }
        Object obj = c3679j.f14579k;
        return obj == USE_DEFAULT_TRANSITION ? getEnterTransition() : obj;
    }

    @Override // p552t0.InterfaceC9022d
    public final C3874a getSavedStateRegistry() {
        return this.mSavedStateRegistryController.m38664b();
    }

    public Object getSharedElementEnterTransition() {
        C3679j c3679j = this.mAnimationInfo;
        if (c3679j == null) {
            return null;
        }
        return c3679j.f14582n;
    }

    public Object getSharedElementReturnTransition() {
        C3679j c3679j = this.mAnimationInfo;
        if (c3679j == null) {
            return null;
        }
        Object obj = c3679j.f14583o;
        return obj == USE_DEFAULT_TRANSITION ? getSharedElementEnterTransition() : obj;
    }

    ArrayList<String> getSharedElementSourceNames() {
        ArrayList<String> arrayList;
        C3679j c3679j = this.mAnimationInfo;
        return (c3679j == null || (arrayList = c3679j.f14576h) == null) ? new ArrayList<>() : arrayList;
    }

    ArrayList<String> getSharedElementTargetNames() {
        ArrayList<String> arrayList;
        C3679j c3679j = this.mAnimationInfo;
        return (c3679j == null || (arrayList = c3679j.f14577i) == null) ? new ArrayList<>() : arrayList;
    }

    public final String getString(int i10) {
        return getResources().getString(i10);
    }

    public final String getTag() {
        return this.mTag;
    }

    @Deprecated
    public final Fragment getTargetFragment() {
        return m15827c(true);
    }

    @Deprecated
    public final int getTargetRequestCode() {
        C6631c.m29032i(this);
        return this.mTargetRequestCode;
    }

    public final CharSequence getText(int i10) {
        return getResources().getText(i10);
    }

    @Deprecated
    public boolean getUserVisibleHint() {
        return this.mUserVisibleHint;
    }

    public View getView() {
        return this.mView;
    }

    public InterfaceC3752m getViewLifecycleOwner() {
        C3687I c3687i = this.mViewLifecycleOwner;
        if (c3687i != null) {
            return c3687i;
        }
        throw new IllegalStateException("Can't access the Fragment View's LifecycleOwner when getView() is null i.e., before onCreateView() or after onDestroyView()");
    }

    public LiveData getViewLifecycleOwnerLiveData() {
        return this.mViewLifecycleOwnerLiveData;
    }

    @Override // androidx.lifecycle.InterfaceC3728J
    public C3727I getViewModelStore() {
        if (this.mFragmentManager == null) {
            throw new IllegalStateException("Can't access ViewModels from detached fragment");
        }
        if (m15826b() != AbstractC3745f.b.INITIALIZED.ordinal()) {
            return this.mFragmentManager.m16049D0(this);
        }
        throw new IllegalStateException("Calling getViewModelStore() before a Fragment reaches onCreate() when using setMaxLifecycle(INITIALIZED) is not supported");
    }

    public final boolean hasOptionsMenu() {
        return this.mHasMenu;
    }

    public final int hashCode() {
        return super.hashCode();
    }

    void initState() {
        m15828d();
        this.mPreviousWho = this.mWho;
        this.mWho = UUID.randomUUID().toString();
        this.mAdded = false;
        this.mRemoving = false;
        this.mFromLayout = false;
        this.mInLayout = false;
        this.mRestored = false;
        this.mBackStackNesting = 0;
        this.mFragmentManager = null;
        this.mChildFragmentManager = new C3715x();
        this.mHost = null;
        this.mFragmentId = 0;
        this.mContainerId = 0;
        this.mTag = null;
        this.mHidden = false;
        this.mDetached = false;
    }

    public final boolean isAdded() {
        return this.mHost != null && this.mAdded;
    }

    public final boolean isDetached() {
        return this.mDetached;
    }

    public final boolean isHidden() {
        if (this.mHidden) {
            return true;
        }
        AbstractC3714w abstractC3714w = this.mFragmentManager;
        return abstractC3714w != null && abstractC3714w.m16062L0(this.mParentFragment);
    }

    final boolean isInBackStack() {
        return this.mBackStackNesting > 0;
    }

    public final boolean isInLayout() {
        return this.mInLayout;
    }

    public final boolean isMenuVisible() {
        if (!this.mMenuVisible) {
            return false;
        }
        AbstractC3714w abstractC3714w = this.mFragmentManager;
        return abstractC3714w == null || abstractC3714w.m16063M0(this.mParentFragment);
    }

    boolean isPostponed() {
        C3679j c3679j = this.mAnimationInfo;
        if (c3679j == null) {
            return false;
        }
        return c3679j.f14588t;
    }

    public final boolean isRemoving() {
        return this.mRemoving;
    }

    public final boolean isResumed() {
        return this.mState >= 7;
    }

    public final boolean isStateSaved() {
        AbstractC3714w abstractC3714w = this.mFragmentManager;
        if (abstractC3714w == null) {
            return false;
        }
        return abstractC3714w.m16069P0();
    }

    public final boolean isVisible() {
        View view;
        return (!isAdded() || isHidden() || (view = this.mView) == null || view.getWindowToken() == null || this.mView.getVisibility() != 0) ? false : true;
    }

    void noteStateNotSaved() {
        this.mChildFragmentManager.m16078U0();
    }

    @Deprecated
    public void onActivityCreated(Bundle bundle) {
        this.mCalled = true;
    }

    @Deprecated
    public void onActivityResult(int i10, int i11, Intent intent) {
        if (AbstractC3714w.m16005I0(2)) {
            Log.v("FragmentManager", "Fragment " + this + " received the following in onActivityResult(): requestCode: " + i10 + " resultCode: " + i11 + " data: " + intent);
        }
    }

    public void onAttach(Context context) {
        this.mCalled = true;
        AbstractC3706o abstractC3706o = this.mHost;
        Activity activityM15983e = abstractC3706o == null ? null : abstractC3706o.m15983e();
        if (activityM15983e != null) {
            this.mCalled = false;
            onAttach(activityM15983e);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        this.mCalled = true;
    }

    public boolean onContextItemSelected(MenuItem menuItem) {
        return false;
    }

    public void onCreate(Bundle bundle) {
        this.mCalled = true;
        restoreChildFragmentState(bundle);
        if (this.mChildFragmentManager.m16067O0(1)) {
            return;
        }
        this.mChildFragmentManager.m16047C();
    }

    public Animation onCreateAnimation(int i10, boolean z10, int i11) {
        return null;
    }

    public Animator onCreateAnimator(int i10, boolean z10, int i11) {
        return null;
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        requireActivity().onCreateContextMenu(contextMenu, view, contextMenuInfo);
    }

    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        int i10 = this.mContentLayoutId;
        if (i10 != 0) {
            return layoutInflater.inflate(i10, viewGroup, false);
        }
        return null;
    }

    public void onDestroy() {
        this.mCalled = true;
    }

    public void onDestroyView() {
        this.mCalled = true;
    }

    public void onDetach() {
        this.mCalled = true;
    }

    public LayoutInflater onGetLayoutInflater(Bundle bundle) {
        return getLayoutInflater(bundle);
    }

    public void onInflate(Context context, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
        AbstractC3706o abstractC3706o = this.mHost;
        Activity activityM15983e = abstractC3706o == null ? null : abstractC3706o.m15983e();
        if (activityM15983e != null) {
            this.mCalled = false;
            onInflate(activityM15983e, attributeSet, bundle);
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        this.mCalled = true;
    }

    @Deprecated
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return false;
    }

    public void onPause() {
        this.mCalled = true;
    }

    public void onResume() {
        this.mCalled = true;
    }

    public void onStart() {
        this.mCalled = true;
    }

    public void onStop() {
        this.mCalled = true;
    }

    public void onViewStateRestored(Bundle bundle) {
        this.mCalled = true;
    }

    void performActivityCreated(Bundle bundle) {
        this.mChildFragmentManager.m16078U0();
        this.mState = 3;
        this.mCalled = false;
        onActivityCreated(bundle);
        if (this.mCalled) {
            m15831g();
            this.mChildFragmentManager.m16123y();
        } else {
            throw new C3691M("Fragment " + this + " did not call through to super.onActivityCreated()");
        }
    }

    void performAttach() {
        Iterator<AbstractC3682m> it = this.mOnPreAttachedListeners.iterator();
        while (it.hasNext()) {
            it.next().mo15832a();
        }
        this.mOnPreAttachedListeners.clear();
        this.mChildFragmentManager.m16108n(this.mHost, createFragmentContainer(), this);
        this.mState = 0;
        this.mCalled = false;
        onAttach(this.mHost.m15984f());
        if (this.mCalled) {
            this.mFragmentManager.m16058I(this);
            this.mChildFragmentManager.m16125z();
        } else {
            throw new C3691M("Fragment " + this + " did not call through to super.onAttach()");
        }
    }

    void performConfigurationChanged(Configuration configuration) {
        onConfigurationChanged(configuration);
    }

    boolean performContextItemSelected(MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (onContextItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.m16045B(menuItem);
    }

    void performCreate(Bundle bundle) {
        this.mChildFragmentManager.m16078U0();
        this.mState = 1;
        this.mCalled = false;
        this.mLifecycleRegistry.mo16258a(new InterfaceC3748i() { // from class: androidx.fragment.app.Fragment.6
            @Override // androidx.lifecycle.InterfaceC3748i
            /* JADX INFO: renamed from: a */
            public void mo6378a(InterfaceC3752m interfaceC3752m, AbstractC3745f.a aVar) {
                View view;
                if (aVar != AbstractC3745f.a.ON_STOP || (view = Fragment.this.mView) == null) {
                    return;
                }
                C3680k.m15837a(view);
            }
        });
        this.mSavedStateRegistryController.m38666d(bundle);
        onCreate(bundle);
        this.mIsCreated = true;
        if (this.mCalled) {
            this.mLifecycleRegistry.m16284i(AbstractC3745f.a.ON_CREATE);
            return;
        }
        throw new C3691M("Fragment " + this + " did not call through to super.onCreate()");
    }

    boolean performCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        boolean z10 = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onCreateOptionsMenu(menu, menuInflater);
            z10 = true;
        }
        return this.mChildFragmentManager.m16048D(menu, menuInflater) | z10;
    }

    void performCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        this.mChildFragmentManager.m16078U0();
        this.mPerformedCreateView = true;
        this.mViewLifecycleOwner = new C3687I(this, getViewModelStore());
        View viewOnCreateView = onCreateView(layoutInflater, viewGroup, bundle);
        this.mView = viewOnCreateView;
        if (viewOnCreateView == null) {
            if (this.mViewLifecycleOwner.m15870c()) {
                throw new IllegalStateException("Called getViewLifecycleOwner() but onCreateView() returned null");
            }
            this.mViewLifecycleOwner = null;
        } else {
            this.mViewLifecycleOwner.m15869b();
            AbstractC3729K.m16204a(this.mView, this.mViewLifecycleOwner);
            AbstractC3730L.m16205a(this.mView, this.mViewLifecycleOwner);
            AbstractC9023e.m38669a(this.mView, this.mViewLifecycleOwner);
            this.mViewLifecycleOwnerLiveData.mo16224n(this.mViewLifecycleOwner);
        }
    }

    void performDestroy() {
        this.mChildFragmentManager.m16050E();
        this.mLifecycleRegistry.m16284i(AbstractC3745f.a.ON_DESTROY);
        this.mState = 0;
        this.mCalled = false;
        this.mIsCreated = false;
        onDestroy();
        if (this.mCalled) {
            return;
        }
        throw new C3691M("Fragment " + this + " did not call through to super.onDestroy()");
    }

    void performDestroyView() {
        this.mChildFragmentManager.m16052F();
        if (this.mView != null && this.mViewLifecycleOwner.getLifecycle().mo16259b().m16270b(AbstractC3745f.b.CREATED)) {
            this.mViewLifecycleOwner.m15868a(AbstractC3745f.a.ON_DESTROY);
        }
        this.mState = 1;
        this.mCalled = false;
        onDestroyView();
        if (this.mCalled) {
            AbstractC3766a.m16317b(this).mo16320d();
            this.mPerformedCreateView = false;
        } else {
            throw new C3691M("Fragment " + this + " did not call through to super.onDestroyView()");
        }
    }

    void performDetach() {
        this.mState = -1;
        this.mCalled = false;
        onDetach();
        this.mLayoutInflater = null;
        if (this.mCalled) {
            if (this.mChildFragmentManager.m16057H0()) {
                return;
            }
            this.mChildFragmentManager.m16050E();
            this.mChildFragmentManager = new C3715x();
            return;
        }
        throw new C3691M("Fragment " + this + " did not call through to super.onDetach()");
    }

    LayoutInflater performGetLayoutInflater(Bundle bundle) {
        LayoutInflater layoutInflaterOnGetLayoutInflater = onGetLayoutInflater(bundle);
        this.mLayoutInflater = layoutInflaterOnGetLayoutInflater;
        return layoutInflaterOnGetLayoutInflater;
    }

    void performLowMemory() {
        onLowMemory();
    }

    void performMultiWindowModeChanged(boolean z10) {
        onMultiWindowModeChanged(z10);
    }

    boolean performOptionsItemSelected(MenuItem menuItem) {
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible && onOptionsItemSelected(menuItem)) {
            return true;
        }
        return this.mChildFragmentManager.m16060K(menuItem);
    }

    void performOptionsMenuClosed(Menu menu) {
        if (this.mHidden) {
            return;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onOptionsMenuClosed(menu);
        }
        this.mChildFragmentManager.m16061L(menu);
    }

    void performPause() {
        this.mChildFragmentManager.m16064N();
        if (this.mView != null) {
            this.mViewLifecycleOwner.m15868a(AbstractC3745f.a.ON_PAUSE);
        }
        this.mLifecycleRegistry.m16284i(AbstractC3745f.a.ON_PAUSE);
        this.mState = 6;
        this.mCalled = false;
        onPause();
        if (this.mCalled) {
            return;
        }
        throw new C3691M("Fragment " + this + " did not call through to super.onPause()");
    }

    void performPictureInPictureModeChanged(boolean z10) {
        onPictureInPictureModeChanged(z10);
    }

    boolean performPrepareOptionsMenu(Menu menu) {
        boolean z10 = false;
        if (this.mHidden) {
            return false;
        }
        if (this.mHasMenu && this.mMenuVisible) {
            onPrepareOptionsMenu(menu);
            z10 = true;
        }
        return this.mChildFragmentManager.m16068P(menu) | z10;
    }

    void performPrimaryNavigationFragmentChanged() {
        boolean zM16065N0 = this.mFragmentManager.m16065N0(this);
        Boolean bool = this.mIsPrimaryNavigationFragment;
        if (bool == null || bool.booleanValue() != zM16065N0) {
            this.mIsPrimaryNavigationFragment = Boolean.valueOf(zM16065N0);
            onPrimaryNavigationFragmentChanged(zM16065N0);
            this.mChildFragmentManager.m16070Q();
        }
    }

    void performResume() {
        this.mChildFragmentManager.m16078U0();
        this.mChildFragmentManager.m16087b0(true);
        this.mState = 7;
        this.mCalled = false;
        onResume();
        if (!this.mCalled) {
            throw new C3691M("Fragment " + this + " did not call through to super.onResume()");
        }
        C3754o c3754o = this.mLifecycleRegistry;
        AbstractC3745f.a aVar = AbstractC3745f.a.ON_RESUME;
        c3754o.m16284i(aVar);
        if (this.mView != null) {
            this.mViewLifecycleOwner.m15868a(aVar);
        }
        this.mChildFragmentManager.m16072R();
    }

    void performSaveInstanceState(Bundle bundle) {
        onSaveInstanceState(bundle);
        this.mSavedStateRegistryController.m38667e(bundle);
        Bundle bundleM16100j1 = this.mChildFragmentManager.m16100j1();
        if (bundleM16100j1 != null) {
            bundle.putParcelable("android:support:fragments", bundleM16100j1);
        }
    }

    void performStart() {
        this.mChildFragmentManager.m16078U0();
        this.mChildFragmentManager.m16087b0(true);
        this.mState = 5;
        this.mCalled = false;
        onStart();
        if (!this.mCalled) {
            throw new C3691M("Fragment " + this + " did not call through to super.onStart()");
        }
        C3754o c3754o = this.mLifecycleRegistry;
        AbstractC3745f.a aVar = AbstractC3745f.a.ON_START;
        c3754o.m16284i(aVar);
        if (this.mView != null) {
            this.mViewLifecycleOwner.m15868a(aVar);
        }
        this.mChildFragmentManager.m16074S();
    }

    void performStop() {
        this.mChildFragmentManager.m16077U();
        if (this.mView != null) {
            this.mViewLifecycleOwner.m15868a(AbstractC3745f.a.ON_STOP);
        }
        this.mLifecycleRegistry.m16284i(AbstractC3745f.a.ON_STOP);
        this.mState = 4;
        this.mCalled = false;
        onStop();
        if (this.mCalled) {
            return;
        }
        throw new C3691M("Fragment " + this + " did not call through to super.onStop()");
    }

    void performViewCreated() {
        onViewCreated(this.mView, this.mSavedFragmentState);
        this.mChildFragmentManager.m16079V();
    }

    public void postponeEnterTransition() {
        m15825a().f14588t = true;
    }

    public final <I, O> AbstractC3314c registerForActivityResult(AbstractC6087a abstractC6087a, InterfaceC3313b interfaceC3313b) {
        return m15829e(abstractC6087a, new C3676g(), interfaceC3313b);
    }

    public void registerForContextMenu(View view) {
        view.setOnCreateContextMenuListener(this);
    }

    @Deprecated
    public final void requestPermissions(String[] strArr, int i10) {
        if (this.mHost != null) {
            getParentFragmentManager().m16071Q0(this, strArr, i10);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    public final AbstractActivityC3701j requireActivity() {
        AbstractActivityC3701j activity = getActivity();
        if (activity != null) {
            return activity;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to an activity.");
    }

    public final Bundle requireArguments() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments;
        }
        throw new IllegalStateException("Fragment " + this + " does not have any arguments.");
    }

    public final Context requireContext() {
        Context context = getContext();
        if (context != null) {
            return context;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a context.");
    }

    @Deprecated
    public final AbstractC3714w requireFragmentManager() {
        return getParentFragmentManager();
    }

    public final Object requireHost() {
        Object host = getHost();
        if (host != null) {
            return host;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to a host.");
    }

    public final Fragment requireParentFragment() {
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            return parentFragment;
        }
        if (getContext() == null) {
            throw new IllegalStateException("Fragment " + this + " is not attached to any Fragment or host");
        }
        throw new IllegalStateException("Fragment " + this + " is not a child Fragment, it is directly attached to " + getContext());
    }

    public final View requireView() {
        View view = getView();
        if (view != null) {
            return view;
        }
        throw new IllegalStateException("Fragment " + this + " did not return a View from onCreateView() or this was called before onCreateView().");
    }

    void restoreChildFragmentState(Bundle bundle) {
        Parcelable parcelable;
        if (bundle == null || (parcelable = bundle.getParcelable("android:support:fragments")) == null) {
            return;
        }
        this.mChildFragmentManager.m16095h1(parcelable);
        this.mChildFragmentManager.m16047C();
    }

    final void restoreViewState(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = this.mSavedViewState;
        if (sparseArray != null) {
            this.mView.restoreHierarchyState(sparseArray);
            this.mSavedViewState = null;
        }
        if (this.mView != null) {
            this.mViewLifecycleOwner.m15871d(this.mSavedViewRegistryState);
            this.mSavedViewRegistryState = null;
        }
        this.mCalled = false;
        onViewStateRestored(bundle);
        if (this.mCalled) {
            if (this.mView != null) {
                this.mViewLifecycleOwner.m15868a(AbstractC3745f.a.ON_CREATE);
            }
        } else {
            throw new C3691M("Fragment " + this + " did not call through to super.onViewStateRestored()");
        }
    }

    public void setAllowEnterTransitionOverlap(boolean z10) {
        m15825a().f14585q = Boolean.valueOf(z10);
    }

    public void setAllowReturnTransitionOverlap(boolean z10) {
        m15825a().f14584p = Boolean.valueOf(z10);
    }

    void setAnimations(int i10, int i11, int i12, int i13) {
        if (this.mAnimationInfo == null && i10 == 0 && i11 == 0 && i12 == 0 && i13 == 0) {
            return;
        }
        m15825a().f14571c = i10;
        m15825a().f14572d = i11;
        m15825a().f14573e = i12;
        m15825a().f14574f = i13;
    }

    public void setArguments(Bundle bundle) {
        if (this.mFragmentManager != null && isStateSaved()) {
            throw new IllegalStateException("Fragment already added and state has been saved");
        }
        this.mArguments = bundle;
    }

    public void setEnterSharedElementCallback(AbstractC3556t abstractC3556t) {
        m15825a().getClass();
    }

    public void setEnterTransition(Object obj) {
        m15825a().f14578j = obj;
    }

    public void setExitSharedElementCallback(AbstractC3556t abstractC3556t) {
        m15825a().getClass();
    }

    public void setExitTransition(Object obj) {
        m15825a().f14580l = obj;
    }

    void setFocusedView(View view) {
        m15825a().f14587s = view;
    }

    @Deprecated
    public void setHasOptionsMenu(boolean z10) {
        if (this.mHasMenu != z10) {
            this.mHasMenu = z10;
            if (!isAdded() || isHidden()) {
                return;
            }
            this.mHost.mo15957o();
        }
    }

    public void setInitialSavedState(C3683n c3683n) {
        Bundle bundle;
        if (this.mFragmentManager != null) {
            throw new IllegalStateException("Fragment already added");
        }
        if (c3683n == null || (bundle = c3683n.f14589a) == null) {
            bundle = null;
        }
        this.mSavedFragmentState = bundle;
    }

    public void setMenuVisibility(boolean z10) {
        if (this.mMenuVisible != z10) {
            this.mMenuVisible = z10;
            if (this.mHasMenu && isAdded() && !isHidden()) {
                this.mHost.mo15957o();
            }
        }
    }

    void setNextTransition(int i10) {
        if (this.mAnimationInfo == null && i10 == 0) {
            return;
        }
        m15825a();
        this.mAnimationInfo.f14575g = i10;
    }

    void setPopDirection(boolean z10) {
        if (this.mAnimationInfo == null) {
            return;
        }
        m15825a().f14570b = z10;
    }

    void setPostOnViewCreatedAlpha(float f10) {
        m15825a().f14586r = f10;
    }

    public void setReenterTransition(Object obj) {
        m15825a().f14581m = obj;
    }

    @Deprecated
    public void setRetainInstance(boolean z10) {
        C6631c.m29034k(this);
        this.mRetainInstance = z10;
        AbstractC3714w abstractC3714w = this.mFragmentManager;
        if (abstractC3714w == null) {
            this.mRetainInstanceChangedWhileDetached = true;
        } else if (z10) {
            abstractC3714w.m16104l(this);
        } else {
            abstractC3714w.m16093f1(this);
        }
    }

    public void setReturnTransition(Object obj) {
        m15825a().f14579k = obj;
    }

    public void setSharedElementEnterTransition(Object obj) {
        m15825a().f14582n = obj;
    }

    void setSharedElementNames(ArrayList<String> arrayList, ArrayList<String> arrayList2) {
        m15825a();
        C3679j c3679j = this.mAnimationInfo;
        c3679j.f14576h = arrayList;
        c3679j.f14577i = arrayList2;
    }

    public void setSharedElementReturnTransition(Object obj) {
        m15825a().f14583o = obj;
    }

    @Deprecated
    public void setTargetFragment(Fragment fragment, int i10) {
        if (fragment != null) {
            C6631c.m29035l(this, fragment, i10);
        }
        AbstractC3714w abstractC3714w = this.mFragmentManager;
        AbstractC3714w abstractC3714w2 = fragment != null ? fragment.mFragmentManager : null;
        if (abstractC3714w != null && abstractC3714w2 != null && abstractC3714w != abstractC3714w2) {
            throw new IllegalArgumentException("Fragment " + fragment + " must share the same FragmentManager to be set as a target fragment");
        }
        for (Fragment fragmentM15827c = fragment; fragmentM15827c != null; fragmentM15827c = fragmentM15827c.m15827c(false)) {
            if (fragmentM15827c.equals(this)) {
                throw new IllegalArgumentException("Setting " + fragment + " as the target of " + this + " would create a target cycle");
            }
        }
        if (fragment == null) {
            this.mTargetWho = null;
            this.mTarget = null;
        } else if (this.mFragmentManager == null || fragment.mFragmentManager == null) {
            this.mTargetWho = null;
            this.mTarget = fragment;
        } else {
            this.mTargetWho = fragment.mWho;
            this.mTarget = null;
        }
        this.mTargetRequestCode = i10;
    }

    @Deprecated
    public void setUserVisibleHint(boolean z10) {
        C6631c.m29036m(this, z10);
        if (!this.mUserVisibleHint && z10 && this.mState < 5 && this.mFragmentManager != null && isAdded() && this.mIsCreated) {
            AbstractC3714w abstractC3714w = this.mFragmentManager;
            abstractC3714w.m16081W0(abstractC3714w.m16119w(this));
        }
        this.mUserVisibleHint = z10;
        this.mDeferStart = this.mState < 5 && !z10;
        if (this.mSavedFragmentState != null) {
            this.mSavedUserVisibleHint = Boolean.valueOf(z10);
        }
    }

    public boolean shouldShowRequestPermissionRationale(String str) {
        AbstractC3706o abstractC3706o = this.mHost;
        if (abstractC3706o != null) {
            return abstractC3706o.mo15956l(str);
        }
        return false;
    }

    public void startActivity(Intent intent) {
        startActivity(intent, null);
    }

    @Deprecated
    public void startActivityForResult(Intent intent, int i10) {
        startActivityForResult(intent, i10, null);
    }

    @Deprecated
    public void startIntentSenderForResult(IntentSender intentSender, int i10, Intent intent, int i11, int i12, int i13, Bundle bundle) {
        Bundle bundle2;
        if (this.mHost == null) {
            throw new IllegalStateException("Fragment " + this + " not attached to Activity");
        }
        if (AbstractC3714w.m16005I0(2)) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("Fragment ");
            sb2.append(this);
            sb2.append(" received the following in startIntentSenderForResult() requestCode: ");
            sb2.append(i10);
            sb2.append(" IntentSender: ");
            sb2.append(intentSender);
            sb2.append(" fillInIntent: ");
            sb2.append(intent);
            sb2.append(" options: ");
            bundle2 = bundle;
            sb2.append(bundle2);
            Log.v("FragmentManager", sb2.toString());
        } else {
            bundle2 = bundle;
        }
        getParentFragmentManager().m16075S0(this, intentSender, i10, intent, i11, i12, i13, bundle2);
    }

    public void startPostponedEnterTransition() {
        if (this.mAnimationInfo == null || !m15825a().f14588t) {
            return;
        }
        if (this.mHost == null) {
            m15825a().f14588t = false;
        } else if (Looper.myLooper() != this.mHost.m15985g().getLooper()) {
            this.mHost.m15985g().postAtFrontOfQueue(new RunnableC3673d());
        } else {
            callStartTransitionListener(true);
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append(getClass().getSimpleName());
        sb2.append("{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append("}");
        sb2.append(" (");
        sb2.append(this.mWho);
        if (this.mFragmentId != 0) {
            sb2.append(" id=0x");
            sb2.append(Integer.toHexString(this.mFragmentId));
        }
        if (this.mTag != null) {
            sb2.append(" tag=");
            sb2.append(this.mTag);
        }
        sb2.append(")");
        return sb2.toString();
    }

    public void unregisterForContextMenu(View view) {
        view.setOnCreateContextMenuListener(null);
    }

    @Deprecated
    public static Fragment instantiate(Context context, String str, Bundle bundle) {
        try {
            Fragment fragment = (Fragment) AbstractC3705n.m15981d(context.getClassLoader(), str).getConstructor(null).newInstance(null);
            if (bundle == null) {
                return fragment;
            }
            bundle.setClassLoader(fragment.getClass().getClassLoader());
            fragment.setArguments(bundle);
            return fragment;
        } catch (IllegalAccessException e10) {
            throw new C3681l("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e10);
        } catch (InstantiationException e11) {
            throw new C3681l("Unable to instantiate fragment " + str + ": make sure class name exists, is public, and has an empty constructor that is public", e11);
        } catch (NoSuchMethodException e12) {
            throw new C3681l("Unable to instantiate fragment " + str + ": could not find Fragment constructor", e12);
        } catch (InvocationTargetException e13) {
            throw new C3681l("Unable to instantiate fragment " + str + ": calling Fragment constructor caused an exception", e13);
        }
    }

    public final String getString(int i10, Object... objArr) {
        return getResources().getString(i10, objArr);
    }

    public final void postponeEnterTransition(long j10, TimeUnit timeUnit) {
        m15825a().f14588t = true;
        Handler handler = this.mPostponedHandler;
        if (handler != null) {
            handler.removeCallbacks(this.mPostponedDurationRunnable);
        }
        AbstractC3714w abstractC3714w = this.mFragmentManager;
        if (abstractC3714w != null) {
            this.mPostponedHandler = abstractC3714w.m16118v0().m15985g();
        } else {
            this.mPostponedHandler = new Handler(Looper.getMainLooper());
        }
        this.mPostponedHandler.removeCallbacks(this.mPostponedDurationRunnable);
        this.mPostponedHandler.postDelayed(this.mPostponedDurationRunnable, timeUnit.toMillis(j10));
    }

    public final <I, O> AbstractC3314c registerForActivityResult(AbstractC6087a abstractC6087a, ActivityResultRegistry activityResultRegistry, InterfaceC3313b interfaceC3313b) {
        return m15829e(abstractC6087a, new C3677h(activityResultRegistry), interfaceC3313b);
    }

    public void startActivity(Intent intent, Bundle bundle) {
        AbstractC3706o abstractC3706o = this.mHost;
        if (abstractC3706o != null) {
            abstractC3706o.m15987m(this, intent, -1, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    @Deprecated
    public void startActivityForResult(Intent intent, int i10, Bundle bundle) {
        if (this.mHost != null) {
            getParentFragmentManager().m16073R0(this, intent, i10, bundle);
            return;
        }
        throw new IllegalStateException("Fragment " + this + " not attached to Activity");
    }

    @Deprecated
    public LayoutInflater getLayoutInflater(Bundle bundle) {
        AbstractC3706o abstractC3706o = this.mHost;
        if (abstractC3706o != null) {
            LayoutInflater layoutInflaterMo15955j = abstractC3706o.mo15955j();
            AbstractC1660t.m6375a(layoutInflaterMo15955j, this.mChildFragmentManager.m16120w0());
            return layoutInflaterMo15955j;
        }
        throw new IllegalStateException("onGetLayoutInflater() cannot be executed until the Fragment is attached to the FragmentManager.");
    }

    @Deprecated
    public void onAttach(Activity activity) {
        this.mCalled = true;
    }

    @Deprecated
    public void onInflate(Activity activity, AttributeSet attributeSet, Bundle bundle) {
        this.mCalled = true;
    }

    @Deprecated
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
    }

    public void onViewCreated(View view, Bundle bundle) {
    }

    @Deprecated
    public void onAttachFragment(Fragment fragment) {
    }

    public void onHiddenChanged(boolean z10) {
    }

    public void onMultiWindowModeChanged(boolean z10) {
    }

    @Deprecated
    public void onOptionsMenuClosed(Menu menu) {
    }

    public void onPictureInPictureModeChanged(boolean z10) {
    }

    @Deprecated
    public void onPrepareOptionsMenu(Menu menu) {
    }

    public void onPrimaryNavigationFragmentChanged(boolean z10) {
    }

    public void onSaveInstanceState(Bundle bundle) {
    }

    @Deprecated
    public void onDestroyOptionsMenu() {
    }

    @Deprecated
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
    }
}
