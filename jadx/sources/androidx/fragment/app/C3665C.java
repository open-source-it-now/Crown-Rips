package androidx.fragment.app;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.AbstractC3745f;
import androidx.lifecycle.InterfaceC3728J;
import p156N.AbstractC1618W;
import p377f0.AbstractC6401b;
import p390g0.C6631c;

/* JADX INFO: renamed from: androidx.fragment.app.C */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3665C {

    /* JADX INFO: renamed from: a */
    private final C3708q f14509a;

    /* JADX INFO: renamed from: b */
    private final C3666D f14510b;

    /* JADX INFO: renamed from: c */
    private final Fragment f14511c;

    /* JADX INFO: renamed from: d */
    private boolean f14512d = false;

    /* JADX INFO: renamed from: e */
    private int f14513e = -1;

    /* JADX INFO: renamed from: androidx.fragment.app.C$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f14516a;

        static {
            int[] iArr = new int[AbstractC3745f.b.values().length];
            f14516a = iArr;
            try {
                iArr[AbstractC3745f.b.RESUMED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14516a[AbstractC3745f.b.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14516a[AbstractC3745f.b.CREATED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f14516a[AbstractC3745f.b.INITIALIZED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    C3665C(C3708q c3708q, C3666D c3666d, Fragment fragment) {
        this.f14509a = c3708q;
        this.f14510b = c3666d;
        this.f14511c = fragment;
    }

    /* JADX INFO: renamed from: l */
    private boolean m15757l(View view) {
        if (view == this.f14511c.mView) {
            return true;
        }
        for (ViewParent parent = view.getParent(); parent != null; parent = parent.getParent()) {
            if (parent == this.f14511c.mView) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: q */
    private Bundle m15758q() {
        Bundle bundle = new Bundle();
        this.f14511c.performSaveInstanceState(bundle);
        this.f14509a.m15998j(this.f14511c, bundle, false);
        if (bundle.isEmpty()) {
            bundle = null;
        }
        if (this.f14511c.mView != null) {
            m15775s();
        }
        if (this.f14511c.mSavedViewState != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putSparseParcelableArray("android:view_state", this.f14511c.mSavedViewState);
        }
        if (this.f14511c.mSavedViewRegistryState != null) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBundle("android:view_registry_state", this.f14511c.mSavedViewRegistryState);
        }
        if (!this.f14511c.mUserVisibleHint) {
            if (bundle == null) {
                bundle = new Bundle();
            }
            bundle.putBoolean("android:user_visible_hint", this.f14511c.mUserVisibleHint);
        }
        return bundle;
    }

    /* JADX INFO: renamed from: a */
    void m15759a() {
        if (AbstractC3714w.m16005I0(3)) {
            Log.d("FragmentManager", "moveto ACTIVITY_CREATED: " + this.f14511c);
        }
        Fragment fragment = this.f14511c;
        fragment.performActivityCreated(fragment.mSavedFragmentState);
        C3708q c3708q = this.f14509a;
        Fragment fragment2 = this.f14511c;
        c3708q.m15989a(fragment2, fragment2.mSavedFragmentState, false);
    }

    /* JADX INFO: renamed from: b */
    void m15760b() {
        int iM15790j = this.f14510b.m15790j(this.f14511c);
        Fragment fragment = this.f14511c;
        fragment.mContainer.addView(fragment.mView, iM15790j);
    }

    /* JADX INFO: renamed from: c */
    void m15761c() {
        if (AbstractC3714w.m16005I0(3)) {
            Log.d("FragmentManager", "moveto ATTACHED: " + this.f14511c);
        }
        Fragment fragment = this.f14511c;
        Fragment fragment2 = fragment.mTarget;
        C3665C c3665cM15794n = null;
        if (fragment2 != null) {
            C3665C c3665cM15794n2 = this.f14510b.m15794n(fragment2.mWho);
            if (c3665cM15794n2 == null) {
                throw new IllegalStateException("Fragment " + this.f14511c + " declared target fragment " + this.f14511c.mTarget + " that does not belong to this FragmentManager!");
            }
            Fragment fragment3 = this.f14511c;
            fragment3.mTargetWho = fragment3.mTarget.mWho;
            fragment3.mTarget = null;
            c3665cM15794n = c3665cM15794n2;
        } else {
            String str = fragment.mTargetWho;
            if (str != null && (c3665cM15794n = this.f14510b.m15794n(str)) == null) {
                throw new IllegalStateException("Fragment " + this.f14511c + " declared target fragment " + this.f14511c.mTargetWho + " that does not belong to this FragmentManager!");
            }
        }
        if (c3665cM15794n != null) {
            c3665cM15794n.m15770m();
        }
        Fragment fragment4 = this.f14511c;
        fragment4.mHost = fragment4.mFragmentManager.m16118v0();
        Fragment fragment5 = this.f14511c;
        fragment5.mParentFragment = fragment5.mFragmentManager.m16124y0();
        this.f14509a.m15995g(this.f14511c, false);
        this.f14511c.performAttach();
        this.f14509a.m15990b(this.f14511c, false);
    }

    /* JADX INFO: renamed from: d */
    int m15762d() {
        Fragment fragment = this.f14511c;
        if (fragment.mFragmentManager == null) {
            return fragment.mState;
        }
        int iMin = this.f14513e;
        int i10 = b.f14516a[fragment.mMaxState.ordinal()];
        if (i10 != 1) {
            if (i10 == 2) {
                iMin = Math.min(iMin, 5);
            } else if (i10 != 3) {
                iMin = i10 != 4 ? Math.min(iMin, -1) : Math.min(iMin, 0);
            } else {
                iMin = Math.min(iMin, 1);
            }
        }
        Fragment fragment2 = this.f14511c;
        if (fragment2.mFromLayout) {
            if (fragment2.mInLayout) {
                iMin = Math.max(this.f14513e, 2);
                View view = this.f14511c.mView;
                if (view != null && view.getParent() == null) {
                    iMin = Math.min(iMin, 2);
                }
            } else {
                iMin = this.f14513e < 4 ? Math.min(iMin, fragment2.mState) : Math.min(iMin, 1);
            }
        }
        if (!this.f14511c.mAdded) {
            iMin = Math.min(iMin, 1);
        }
        Fragment fragment3 = this.f14511c;
        ViewGroup viewGroup = fragment3.mContainer;
        AbstractC3689K.e.b bVarM15889l = viewGroup != null ? AbstractC3689K.m15878n(viewGroup, fragment3.getParentFragmentManager()).m15889l(this) : null;
        if (bVarM15889l == AbstractC3689K.e.b.ADDING) {
            iMin = Math.min(iMin, 6);
        } else if (bVarM15889l == AbstractC3689K.e.b.REMOVING) {
            iMin = Math.max(iMin, 3);
        } else {
            Fragment fragment4 = this.f14511c;
            if (fragment4.mRemoving) {
                iMin = fragment4.isInBackStack() ? Math.min(iMin, 1) : Math.min(iMin, -1);
            }
        }
        Fragment fragment5 = this.f14511c;
        if (fragment5.mDeferStart && fragment5.mState < 5) {
            iMin = Math.min(iMin, 4);
        }
        if (AbstractC3714w.m16005I0(2)) {
            Log.v("FragmentManager", "computeExpectedState() of " + iMin + " for " + this.f14511c);
        }
        return iMin;
    }

    /* JADX INFO: renamed from: e */
    void m15763e() {
        if (AbstractC3714w.m16005I0(3)) {
            Log.d("FragmentManager", "moveto CREATED: " + this.f14511c);
        }
        Fragment fragment = this.f14511c;
        if (fragment.mIsCreated) {
            fragment.restoreChildFragmentState(fragment.mSavedFragmentState);
            this.f14511c.mState = 1;
            return;
        }
        this.f14509a.m15996h(fragment, fragment.mSavedFragmentState, false);
        Fragment fragment2 = this.f14511c;
        fragment2.performCreate(fragment2.mSavedFragmentState);
        C3708q c3708q = this.f14509a;
        Fragment fragment3 = this.f14511c;
        c3708q.m15991c(fragment3, fragment3.mSavedFragmentState, false);
    }

    /* JADX INFO: renamed from: f */
    void m15764f() {
        String resourceName;
        if (this.f14511c.mFromLayout) {
            return;
        }
        if (AbstractC3714w.m16005I0(3)) {
            Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f14511c);
        }
        Fragment fragment = this.f14511c;
        LayoutInflater layoutInflaterPerformGetLayoutInflater = fragment.performGetLayoutInflater(fragment.mSavedFragmentState);
        Fragment fragment2 = this.f14511c;
        ViewGroup viewGroup = fragment2.mContainer;
        if (viewGroup == null) {
            int i10 = fragment2.mContainerId;
            if (i10 == 0) {
                viewGroup = null;
            } else {
                if (i10 == -1) {
                    throw new IllegalArgumentException("Cannot create fragment " + this.f14511c + " for a container view with no id");
                }
                viewGroup = (ViewGroup) fragment2.mFragmentManager.m16115r0().mo15833c(this.f14511c.mContainerId);
                if (viewGroup == null) {
                    Fragment fragment3 = this.f14511c;
                    if (!fragment3.mRestored) {
                        try {
                            resourceName = fragment3.getResources().getResourceName(this.f14511c.mContainerId);
                        } catch (Resources.NotFoundException unused) {
                            resourceName = "unknown";
                        }
                        throw new IllegalArgumentException("No view found for id 0x" + Integer.toHexString(this.f14511c.mContainerId) + " (" + resourceName + ") for fragment " + this.f14511c);
                    }
                } else if (!(viewGroup instanceof FragmentContainerView)) {
                    C6631c.m29037n(this.f14511c, viewGroup);
                }
            }
        }
        Fragment fragment4 = this.f14511c;
        fragment4.mContainer = viewGroup;
        fragment4.performCreateView(layoutInflaterPerformGetLayoutInflater, viewGroup, fragment4.mSavedFragmentState);
        View view = this.f14511c.mView;
        if (view != null) {
            view.setSaveFromParentEnabled(false);
            Fragment fragment5 = this.f14511c;
            fragment5.mView.setTag(AbstractC6401b.f24666a, fragment5);
            if (viewGroup != null) {
                m15760b();
            }
            Fragment fragment6 = this.f14511c;
            if (fragment6.mHidden) {
                fragment6.mView.setVisibility(8);
            }
            if (AbstractC1618W.m6074N(this.f14511c.mView)) {
                AbstractC1618W.m6098f0(this.f14511c.mView);
            } else {
                View view2 = this.f14511c.mView;
                view2.addOnAttachStateChangeListener(new a(view2));
            }
            this.f14511c.performViewCreated();
            C3708q c3708q = this.f14509a;
            Fragment fragment7 = this.f14511c;
            c3708q.m16001m(fragment7, fragment7.mView, fragment7.mSavedFragmentState, false);
            int visibility = this.f14511c.mView.getVisibility();
            this.f14511c.setPostOnViewCreatedAlpha(this.f14511c.mView.getAlpha());
            Fragment fragment8 = this.f14511c;
            if (fragment8.mContainer != null && visibility == 0) {
                View viewFindFocus = fragment8.mView.findFocus();
                if (viewFindFocus != null) {
                    this.f14511c.setFocusedView(viewFindFocus);
                    if (AbstractC3714w.m16005I0(2)) {
                        Log.v("FragmentManager", "requestFocus: Saved focused view " + viewFindFocus + " for Fragment " + this.f14511c);
                    }
                }
                this.f14511c.mView.setAlpha(0.0f);
            }
        }
        this.f14511c.mState = 2;
    }

    /* JADX INFO: renamed from: g */
    void m15765g() {
        Fragment fragmentM15786f;
        if (AbstractC3714w.m16005I0(3)) {
            Log.d("FragmentManager", "movefrom CREATED: " + this.f14511c);
        }
        Fragment fragment = this.f14511c;
        boolean zIsChangingConfigurations = true;
        boolean z10 = fragment.mRemoving && !fragment.isInBackStack();
        if (z10) {
            Fragment fragment2 = this.f14511c;
            if (!fragment2.mBeingSaved) {
                this.f14510b.m15780B(fragment2.mWho, null);
            }
        }
        if (!z10 && !this.f14510b.m15796p().m16165r(this.f14511c)) {
            String str = this.f14511c.mTargetWho;
            if (str != null && (fragmentM15786f = this.f14510b.m15786f(str)) != null && fragmentM15786f.mRetainInstance) {
                this.f14511c.mTarget = fragmentM15786f;
            }
            this.f14511c.mState = 0;
            return;
        }
        AbstractC3706o abstractC3706o = this.f14511c.mHost;
        if (abstractC3706o instanceof InterfaceC3728J) {
            zIsChangingConfigurations = this.f14510b.m15796p().m16162o();
        } else if (abstractC3706o.m15984f() instanceof Activity) {
            zIsChangingConfigurations = true ^ ((Activity) abstractC3706o.m15984f()).isChangingConfigurations();
        }
        if ((z10 && !this.f14511c.mBeingSaved) || zIsChangingConfigurations) {
            this.f14510b.m15796p().m16156g(this.f14511c);
        }
        this.f14511c.performDestroy();
        this.f14509a.m15992d(this.f14511c, false);
        for (C3665C c3665c : this.f14510b.m15791k()) {
            if (c3665c != null) {
                Fragment fragmentM15769k = c3665c.m15769k();
                if (this.f14511c.mWho.equals(fragmentM15769k.mTargetWho)) {
                    fragmentM15769k.mTarget = this.f14511c;
                    fragmentM15769k.mTargetWho = null;
                }
            }
        }
        Fragment fragment3 = this.f14511c;
        String str2 = fragment3.mTargetWho;
        if (str2 != null) {
            fragment3.mTarget = this.f14510b.m15786f(str2);
        }
        this.f14510b.m15799s(this);
    }

    /* JADX INFO: renamed from: h */
    void m15766h() {
        View view;
        if (AbstractC3714w.m16005I0(3)) {
            Log.d("FragmentManager", "movefrom CREATE_VIEW: " + this.f14511c);
        }
        Fragment fragment = this.f14511c;
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && (view = fragment.mView) != null) {
            viewGroup.removeView(view);
        }
        this.f14511c.performDestroyView();
        this.f14509a.m16002n(this.f14511c, false);
        Fragment fragment2 = this.f14511c;
        fragment2.mContainer = null;
        fragment2.mView = null;
        fragment2.mViewLifecycleOwner = null;
        fragment2.mViewLifecycleOwnerLiveData.mo16224n(null);
        this.f14511c.mInLayout = false;
    }

    /* JADX INFO: renamed from: i */
    void m15767i() {
        if (AbstractC3714w.m16005I0(3)) {
            Log.d("FragmentManager", "movefrom ATTACHED: " + this.f14511c);
        }
        this.f14511c.performDetach();
        this.f14509a.m15993e(this.f14511c, false);
        Fragment fragment = this.f14511c;
        fragment.mState = -1;
        fragment.mHost = null;
        fragment.mParentFragment = null;
        fragment.mFragmentManager = null;
        if ((!fragment.mRemoving || fragment.isInBackStack()) && !this.f14510b.m15796p().m16165r(this.f14511c)) {
            return;
        }
        if (AbstractC3714w.m16005I0(3)) {
            Log.d("FragmentManager", "initState called for fragment: " + this.f14511c);
        }
        this.f14511c.initState();
    }

    /* JADX INFO: renamed from: j */
    void m15768j() {
        Fragment fragment = this.f14511c;
        if (fragment.mFromLayout && fragment.mInLayout && !fragment.mPerformedCreateView) {
            if (AbstractC3714w.m16005I0(3)) {
                Log.d("FragmentManager", "moveto CREATE_VIEW: " + this.f14511c);
            }
            Fragment fragment2 = this.f14511c;
            fragment2.performCreateView(fragment2.performGetLayoutInflater(fragment2.mSavedFragmentState), null, this.f14511c.mSavedFragmentState);
            View view = this.f14511c.mView;
            if (view != null) {
                view.setSaveFromParentEnabled(false);
                Fragment fragment3 = this.f14511c;
                fragment3.mView.setTag(AbstractC6401b.f24666a, fragment3);
                Fragment fragment4 = this.f14511c;
                if (fragment4.mHidden) {
                    fragment4.mView.setVisibility(8);
                }
                this.f14511c.performViewCreated();
                C3708q c3708q = this.f14509a;
                Fragment fragment5 = this.f14511c;
                c3708q.m16001m(fragment5, fragment5.mView, fragment5.mSavedFragmentState, false);
                this.f14511c.mState = 2;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    Fragment m15769k() {
        return this.f14511c;
    }

    /* JADX INFO: renamed from: m */
    void m15770m() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        if (this.f14512d) {
            if (AbstractC3714w.m16005I0(2)) {
                Log.v("FragmentManager", "Ignoring re-entrant call to moveToExpectedState() for " + m15769k());
                return;
            }
            return;
        }
        try {
            this.f14512d = true;
            boolean z10 = false;
            while (true) {
                int iM15762d = m15762d();
                Fragment fragment = this.f14511c;
                int i10 = fragment.mState;
                if (iM15762d == i10) {
                    if (!z10 && i10 == -1 && fragment.mRemoving && !fragment.isInBackStack() && !this.f14511c.mBeingSaved) {
                        if (AbstractC3714w.m16005I0(3)) {
                            Log.d("FragmentManager", "Cleaning up state of never attached fragment: " + this.f14511c);
                        }
                        this.f14510b.m15796p().m16156g(this.f14511c);
                        this.f14510b.m15799s(this);
                        if (AbstractC3714w.m16005I0(3)) {
                            Log.d("FragmentManager", "initState called for fragment: " + this.f14511c);
                        }
                        this.f14511c.initState();
                    }
                    Fragment fragment2 = this.f14511c;
                    if (fragment2.mHiddenChanged) {
                        if (fragment2.mView != null && (viewGroup = fragment2.mContainer) != null) {
                            AbstractC3689K abstractC3689KM15878n = AbstractC3689K.m15878n(viewGroup, fragment2.getParentFragmentManager());
                            if (this.f14511c.mHidden) {
                                abstractC3689KM15878n.m15882c(this);
                            } else {
                                abstractC3689KM15878n.m15884e(this);
                            }
                        }
                        Fragment fragment3 = this.f14511c;
                        AbstractC3714w abstractC3714w = fragment3.mFragmentManager;
                        if (abstractC3714w != null) {
                            abstractC3714w.m16055G0(fragment3);
                        }
                        Fragment fragment4 = this.f14511c;
                        fragment4.mHiddenChanged = false;
                        fragment4.onHiddenChanged(fragment4.mHidden);
                        this.f14511c.mChildFragmentManager.m16059J();
                    }
                    return;
                }
                if (iM15762d <= i10) {
                    switch (i10 - 1) {
                        case -1:
                            m15767i();
                            break;
                        case 0:
                            if (fragment.mBeingSaved && this.f14510b.m15797q(fragment.mWho) == null) {
                                m15774r();
                            }
                            m15765g();
                            break;
                        case 1:
                            m15766h();
                            this.f14511c.mState = 1;
                            break;
                        case 2:
                            fragment.mInLayout = false;
                            fragment.mState = 2;
                            break;
                        case 3:
                            if (AbstractC3714w.m16005I0(3)) {
                                Log.d("FragmentManager", "movefrom ACTIVITY_CREATED: " + this.f14511c);
                            }
                            Fragment fragment5 = this.f14511c;
                            if (fragment5.mBeingSaved) {
                                m15774r();
                            } else if (fragment5.mView != null && fragment5.mSavedViewState == null) {
                                m15775s();
                            }
                            Fragment fragment6 = this.f14511c;
                            if (fragment6.mView != null && (viewGroup2 = fragment6.mContainer) != null) {
                                AbstractC3689K.m15878n(viewGroup2, fragment6.getParentFragmentManager()).m15883d(this);
                            }
                            this.f14511c.mState = 3;
                            break;
                        case 4:
                            m15778v();
                            break;
                        case 5:
                            fragment.mState = 5;
                            break;
                        case 6:
                            m15771n();
                            break;
                    }
                } else {
                    switch (i10 + 1) {
                        case 0:
                            m15761c();
                            break;
                        case 1:
                            m15763e();
                            break;
                        case 2:
                            m15768j();
                            m15764f();
                            break;
                        case 3:
                            m15759a();
                            break;
                        case 4:
                            if (fragment.mView != null && (viewGroup3 = fragment.mContainer) != null) {
                                AbstractC3689K.m15878n(viewGroup3, fragment.getParentFragmentManager()).m15881b(AbstractC3689K.e.c.m15905b(this.f14511c.mView.getVisibility()), this);
                            }
                            this.f14511c.mState = 4;
                            break;
                        case 5:
                            m15777u();
                            break;
                        case 6:
                            fragment.mState = 6;
                            break;
                        case 7:
                            m15773p();
                            break;
                    }
                }
                z10 = true;
            }
        } finally {
            this.f14512d = false;
        }
    }

    /* JADX INFO: renamed from: n */
    void m15771n() {
        if (AbstractC3714w.m16005I0(3)) {
            Log.d("FragmentManager", "movefrom RESUMED: " + this.f14511c);
        }
        this.f14511c.performPause();
        this.f14509a.m15994f(this.f14511c, false);
    }

    /* JADX INFO: renamed from: o */
    void m15772o(ClassLoader classLoader) {
        Bundle bundle = this.f14511c.mSavedFragmentState;
        if (bundle == null) {
            return;
        }
        bundle.setClassLoader(classLoader);
        Fragment fragment = this.f14511c;
        fragment.mSavedViewState = fragment.mSavedFragmentState.getSparseParcelableArray("android:view_state");
        Fragment fragment2 = this.f14511c;
        fragment2.mSavedViewRegistryState = fragment2.mSavedFragmentState.getBundle("android:view_registry_state");
        Fragment fragment3 = this.f14511c;
        fragment3.mTargetWho = fragment3.mSavedFragmentState.getString("android:target_state");
        Fragment fragment4 = this.f14511c;
        if (fragment4.mTargetWho != null) {
            fragment4.mTargetRequestCode = fragment4.mSavedFragmentState.getInt("android:target_req_state", 0);
        }
        Fragment fragment5 = this.f14511c;
        Boolean bool = fragment5.mSavedUserVisibleHint;
        if (bool != null) {
            fragment5.mUserVisibleHint = bool.booleanValue();
            this.f14511c.mSavedUserVisibleHint = null;
        } else {
            fragment5.mUserVisibleHint = fragment5.mSavedFragmentState.getBoolean("android:user_visible_hint", true);
        }
        Fragment fragment6 = this.f14511c;
        if (fragment6.mUserVisibleHint) {
            return;
        }
        fragment6.mDeferStart = true;
    }

    /* JADX INFO: renamed from: p */
    void m15773p() {
        if (AbstractC3714w.m16005I0(3)) {
            Log.d("FragmentManager", "moveto RESUMED: " + this.f14511c);
        }
        View focusedView = this.f14511c.getFocusedView();
        if (focusedView != null && m15757l(focusedView)) {
            boolean zRequestFocus = focusedView.requestFocus();
            if (AbstractC3714w.m16005I0(2)) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("requestFocus: Restoring focused view ");
                sb2.append(focusedView);
                sb2.append(" ");
                sb2.append(zRequestFocus ? "succeeded" : "failed");
                sb2.append(" on Fragment ");
                sb2.append(this.f14511c);
                sb2.append(" resulting in focused view ");
                sb2.append(this.f14511c.mView.findFocus());
                Log.v("FragmentManager", sb2.toString());
            }
        }
        this.f14511c.setFocusedView(null);
        this.f14511c.performResume();
        this.f14509a.m15997i(this.f14511c, false);
        Fragment fragment = this.f14511c;
        fragment.mSavedFragmentState = null;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
    }

    /* JADX INFO: renamed from: r */
    void m15774r() {
        C3664B c3664b = new C3664B(this.f14511c);
        Fragment fragment = this.f14511c;
        if (fragment.mState <= -1 || c3664b.f14508s != null) {
            c3664b.f14508s = fragment.mSavedFragmentState;
        } else {
            Bundle bundleM15758q = m15758q();
            c3664b.f14508s = bundleM15758q;
            if (this.f14511c.mTargetWho != null) {
                if (bundleM15758q == null) {
                    c3664b.f14508s = new Bundle();
                }
                c3664b.f14508s.putString("android:target_state", this.f14511c.mTargetWho);
                int i10 = this.f14511c.mTargetRequestCode;
                if (i10 != 0) {
                    c3664b.f14508s.putInt("android:target_req_state", i10);
                }
            }
        }
        this.f14510b.m15780B(this.f14511c.mWho, c3664b);
    }

    /* JADX INFO: renamed from: s */
    void m15775s() {
        if (this.f14511c.mView == null) {
            return;
        }
        if (AbstractC3714w.m16005I0(2)) {
            Log.v("FragmentManager", "Saving view state for fragment " + this.f14511c + " with view " + this.f14511c.mView);
        }
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        this.f14511c.mView.saveHierarchyState(sparseArray);
        if (sparseArray.size() > 0) {
            this.f14511c.mSavedViewState = sparseArray;
        }
        Bundle bundle = new Bundle();
        this.f14511c.mViewLifecycleOwner.m15872e(bundle);
        if (bundle.isEmpty()) {
            return;
        }
        this.f14511c.mSavedViewRegistryState = bundle;
    }

    /* JADX INFO: renamed from: t */
    void m15776t(int i10) {
        this.f14513e = i10;
    }

    /* JADX INFO: renamed from: u */
    void m15777u() {
        if (AbstractC3714w.m16005I0(3)) {
            Log.d("FragmentManager", "moveto STARTED: " + this.f14511c);
        }
        this.f14511c.performStart();
        this.f14509a.m15999k(this.f14511c, false);
    }

    /* JADX INFO: renamed from: v */
    void m15778v() {
        if (AbstractC3714w.m16005I0(3)) {
            Log.d("FragmentManager", "movefrom STARTED: " + this.f14511c);
        }
        this.f14511c.performStop();
        this.f14509a.m16000l(this.f14511c, false);
    }

    C3665C(C3708q c3708q, C3666D c3666d, ClassLoader classLoader, AbstractC3705n abstractC3705n, C3664B c3664b) {
        this.f14509a = c3708q;
        this.f14510b = c3666d;
        Fragment fragmentM15754a = c3664b.m15754a(abstractC3705n, classLoader);
        this.f14511c = fragmentM15754a;
        if (AbstractC3714w.m16005I0(2)) {
            Log.v("FragmentManager", "Instantiated fragment " + fragmentM15754a);
        }
    }

    C3665C(C3708q c3708q, C3666D c3666d, Fragment fragment, C3664B c3664b) {
        this.f14509a = c3708q;
        this.f14510b = c3666d;
        this.f14511c = fragment;
        fragment.mSavedViewState = null;
        fragment.mSavedViewRegistryState = null;
        fragment.mBackStackNesting = 0;
        fragment.mInLayout = false;
        fragment.mAdded = false;
        Fragment fragment2 = fragment.mTarget;
        fragment.mTargetWho = fragment2 != null ? fragment2.mWho : null;
        fragment.mTarget = null;
        Bundle bundle = c3664b.f14508s;
        if (bundle != null) {
            fragment.mSavedFragmentState = bundle;
        } else {
            fragment.mSavedFragmentState = new Bundle();
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.C$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ View f14514a;

        a(View view) {
            this.f14514a = view;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            this.f14514a.removeOnAttachStateChangeListener(this);
            AbstractC1618W.m6098f0(this.f14514a);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }
    }
}
