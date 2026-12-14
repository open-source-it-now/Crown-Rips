package com.facebook.react;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.Window;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.views.view.WindowUtilKt;
import java.util.Objects;
import p100I3.InterfaceC0934a;
import p124K3.C1219i;
import p208R3.InterfaceC2153g;
import p353d3.AbstractC6007a;
import p593w4.C9295a;

/* JADX INFO: renamed from: com.facebook.react.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4797s {

    /* JADX INFO: renamed from: a */
    private final Activity f19109a;

    /* JADX INFO: renamed from: b */
    private final String f19110b;

    /* JADX INFO: renamed from: c */
    private InterfaceC2153g f19111c;

    /* JADX INFO: renamed from: d */
    private Callback f19112d;

    /* JADX INFO: renamed from: e */
    private C5015w f19113e;

    /* JADX INFO: renamed from: com.facebook.react.s$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends C5015w {
        a(Activity activity, AbstractC4485L abstractC4485L, String str, Bundle bundle, boolean z10) {
            super(activity, abstractC4485L, str, bundle, z10);
        }

        @Override // com.facebook.react.C5015w
        /* JADX INFO: renamed from: b */
        protected C4490Q mo20939b() {
            C4490Q c4490qCreateRootView = C4797s.this.createRootView();
            return c4490qCreateRootView == null ? super.mo20939b() : c4490qCreateRootView;
        }
    }

    @Deprecated
    public C4797s(Activity activity, String str) {
        this.f19109a = activity;
        this.f19110b = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public /* synthetic */ void m20937c() {
        C4797s c4797s;
        Window window;
        String mainComponentName = getMainComponentName();
        Bundle bundleComposeLaunchOptions = composeLaunchOptions();
        Activity activity = this.f19109a;
        if (activity != null && (window = activity.getWindow()) != null) {
            WindowUtilKt.updateEdgeToEdgeFeatureFlag(this.f19109a);
            if (isWideColorGamutEnabled()) {
                window.setColorMode(1);
            }
        }
        if (C1219i.m4569a()) {
            this.f19113e = new C5015w(getPlainActivity(), getReactHost(), mainComponentName, bundleComposeLaunchOptions);
            c4797s = this;
        } else {
            c4797s = this;
            c4797s.f19113e = c4797s.new a(getPlainActivity(), getReactNativeHost(), mainComponentName, bundleComposeLaunchOptions, isFabricEnabled());
        }
        if (mainComponentName != null) {
            c4797s.loadApp(mainComponentName);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public /* synthetic */ void m20938d(int i10, String[] strArr, int[] iArr, Object[] objArr) {
        InterfaceC2153g interfaceC2153g = this.f19111c;
        if (interfaceC2153g == null || !interfaceC2153g.onRequestPermissionsResult(i10, strArr, iArr)) {
            return;
        }
        this.f19111c = null;
    }

    protected Bundle composeLaunchOptions() {
        return getLaunchOptions();
    }

    protected C4490Q createRootView() {
        return null;
    }

    protected Context getContext() {
        return (Context) AbstractC6007a.m25537c(this.f19109a);
    }

    public ReactContext getCurrentReactContext() {
        C5015w c5015w = this.f19113e;
        Objects.requireNonNull(c5015w);
        return c5015w.m21976c();
    }

    protected Bundle getLaunchOptions() {
        return null;
    }

    public String getMainComponentName() {
        return this.f19110b;
    }

    protected Activity getPlainActivity() {
        return (Activity) getContext();
    }

    protected AbstractActivityC4776p getReactActivity() {
        return (AbstractActivityC4776p) getContext();
    }

    protected C5015w getReactDelegate() {
        return this.f19113e;
    }

    public InterfaceC5016x getReactHost() {
        return ((InterfaceC4799u) getPlainActivity().getApplication()).mo18935a();
    }

    @Deprecated
    public C4480G getReactInstanceManager() {
        C5015w c5015w = this.f19113e;
        Objects.requireNonNull(c5015w);
        return c5015w.m21977e();
    }

    @Deprecated
    protected AbstractC4485L getReactNativeHost() {
        return ((InterfaceC4799u) getPlainActivity().getApplication()).m20947b();
    }

    protected boolean isFabricEnabled() {
        return C1219i.m4570b();
    }

    protected boolean isWideColorGamutEnabled() {
        return false;
    }

    protected void loadApp(String str) {
        C5015w c5015w = this.f19113e;
        Objects.requireNonNull(c5015w);
        Objects.requireNonNull(str);
        c5015w.m21979g(str);
        getPlainActivity().setContentView(this.f19113e.m21978f());
    }

    public void onActivityResult(int i10, int i11, Intent intent) {
        C5015w c5015w = this.f19113e;
        Objects.requireNonNull(c5015w);
        c5015w.m21980h(i10, i11, intent, true);
    }

    public boolean onBackPressed() {
        C5015w c5015w = this.f19113e;
        Objects.requireNonNull(c5015w);
        return c5015w.m21981i();
    }

    public void onConfigurationChanged(Configuration configuration) {
        C5015w c5015w = this.f19113e;
        Objects.requireNonNull(c5015w);
        c5015w.m21982j(configuration);
    }

    public void onCreate(Bundle bundle) {
        C9295a.m39825i(0L, "ReactActivityDelegate.onCreate::init", new Runnable() { // from class: com.facebook.react.q
            @Override // java.lang.Runnable
            public final void run() {
                this.f19032a.m20937c();
            }
        });
    }

    public void onDestroy() {
        C5015w c5015w = this.f19113e;
        Objects.requireNonNull(c5015w);
        c5015w.m21983k();
    }

    public boolean onKeyDown(int i10, KeyEvent keyEvent) {
        C5015w c5015w = this.f19113e;
        Objects.requireNonNull(c5015w);
        return c5015w.m21986n(i10, keyEvent);
    }

    public boolean onKeyLongPress(int i10, KeyEvent keyEvent) {
        C5015w c5015w = this.f19113e;
        Objects.requireNonNull(c5015w);
        return c5015w.m21987o(i10);
    }

    public boolean onKeyUp(int i10, KeyEvent keyEvent) {
        C5015w c5015w = this.f19113e;
        Objects.requireNonNull(c5015w);
        return c5015w.m21994w(i10, keyEvent);
    }

    public boolean onNewIntent(Intent intent) {
        C5015w c5015w = this.f19113e;
        Objects.requireNonNull(c5015w);
        Objects.requireNonNull(intent);
        return c5015w.m21988p(intent);
    }

    public void onPause() {
        C5015w c5015w = this.f19113e;
        Objects.requireNonNull(c5015w);
        c5015w.m21984l();
    }

    public void onRequestPermissionsResult(final int i10, final String[] strArr, final int[] iArr) {
        LifecycleState lifecycleStateM20023C;
        Callback callback = new Callback() { // from class: com.facebook.react.r
            @Override // com.facebook.react.bridge.Callback
            public final void invoke(Object[] objArr) {
                this.f19033a.m20938d(i10, strArr, iArr, objArr);
            }
        };
        if (isFabricEnabled()) {
            InterfaceC5016x reactHost = getReactHost();
            lifecycleStateM20023C = reactHost != null ? reactHost.mo20872i() : LifecycleState.BEFORE_CREATE;
        } else {
            AbstractC4485L reactNativeHost = getReactNativeHost();
            lifecycleStateM20023C = !reactNativeHost.m20077g() ? LifecycleState.BEFORE_CREATE : reactNativeHost.m20073c().m20023C();
        }
        if (lifecycleStateM20023C == LifecycleState.RESUMED) {
            callback.invoke(new Object[0]);
        } else {
            this.f19112d = callback;
        }
    }

    public void onResume() {
        C5015w c5015w = this.f19113e;
        Objects.requireNonNull(c5015w);
        c5015w.m21985m();
        Callback callback = this.f19112d;
        if (callback != null) {
            callback.invoke(new Object[0]);
            this.f19112d = null;
        }
    }

    public void onUserLeaveHint() {
        C5015w c5015w = this.f19113e;
        Objects.requireNonNull(c5015w);
        c5015w.m21989q();
    }

    public void onWindowFocusChanged(boolean z10) {
        C5015w c5015w = this.f19113e;
        Objects.requireNonNull(c5015w);
        c5015w.m21990r(z10);
    }

    public void requestPermissions(String[] strArr, int i10, InterfaceC2153g interfaceC2153g) {
        this.f19111c = interfaceC2153g;
        getPlainActivity().requestPermissions(strArr, i10);
    }

    public void setReactRootView(C4490Q c4490q) {
        C5015w c5015w = this.f19113e;
        Objects.requireNonNull(c5015w);
        c5015w.m21992u(c4490q);
    }

    public void setReactSurface(InterfaceC0934a interfaceC0934a) {
        C5015w c5015w = this.f19113e;
        Objects.requireNonNull(c5015w);
        c5015w.m21993v(interfaceC0934a);
    }

    public C4797s(AbstractActivityC4776p abstractActivityC4776p, String str) {
        this.f19109a = abstractActivityC4776p;
        this.f19110b = str;
    }
}
