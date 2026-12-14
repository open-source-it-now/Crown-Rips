package com.facebook.react.views.modal;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.Window;
import android.view.WindowInsets;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import androidx.activity.AbstractC3303o;
import androidx.activity.DialogC3299k;
import com.facebook.react.AbstractC4683k;
import com.facebook.react.AbstractC4775o;
import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.config.ReactFeatureFlags;
import com.facebook.react.uimanager.C4831X;
import com.facebook.react.uimanager.C4870s;
import com.facebook.react.uimanager.C4872t;
import com.facebook.react.uimanager.C4878z;
import com.facebook.react.uimanager.InterfaceC4821T;
import com.facebook.react.uimanager.InterfaceC4830W;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.views.view.C5007f;
import com.facebook.react.views.view.WindowUtilKt;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2Connection;
import p110J1.AbstractC1026a;
import p156N.C1604K0;
import p156N.C1669x0;
import p458l4.C8161a;
import p605x3.C9327a;

/* JADX INFO: renamed from: com.facebook.react.views.modal.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4902d extends ViewGroup implements LifecycleEventListener {

    /* JADX INFO: renamed from: q */
    private static final a f19460q = new a(null);

    /* JADX INFO: renamed from: a */
    private DialogC3299k f19461a;

    /* JADX INFO: renamed from: b */
    private boolean f19462b;

    /* JADX INFO: renamed from: c */
    private DialogInterface.OnShowListener f19463c;

    /* JADX INFO: renamed from: d */
    private c f19464d;

    /* JADX INFO: renamed from: e */
    private boolean f19465e;

    /* JADX INFO: renamed from: f */
    private boolean f19466f;

    /* JADX INFO: renamed from: i */
    private String f19467i;

    /* JADX INFO: renamed from: n */
    private boolean f19468n;

    /* JADX INFO: renamed from: o */
    private final b f19469o;

    /* JADX INFO: renamed from: p */
    private boolean f19470p;

    /* JADX INFO: renamed from: com.facebook.react.views.modal.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.modal.d$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface c {
        /* JADX INFO: renamed from: a */
        void mo21337a(DialogInterface dialogInterface);
    }

    /* JADX INFO: renamed from: com.facebook.react.views.modal.d$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d implements DialogInterface.OnKeyListener {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Function0 f19478a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C4902d f19479b;

        d(Function0 function0, C4902d c4902d) {
            this.f19478a = function0;
            this.f19479b = c4902d;
        }

        @Override // android.content.DialogInterface.OnKeyListener
        public boolean onKey(DialogInterface dialog, int i10, KeyEvent event) {
            Intrinsics.checkNotNullParameter(dialog, "dialog");
            Intrinsics.checkNotNullParameter(event, "event");
            if (event.getAction() != 1) {
                return false;
            }
            if (i10 == 4 || i10 == 111) {
                this.f19478a.invoke();
                return true;
            }
            Context context = this.f19479b.getContext();
            Intrinsics.m34620e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
            Activity currentActivity = ((ReactContext) context).getCurrentActivity();
            if (currentActivity != null) {
                return currentActivity.onKeyUp(i10, event);
            }
            return false;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.modal.d$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e extends AbstractC3303o {

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Function0 f19480d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(Function0 function0) {
            super(true);
            this.f19480d = function0;
        }

        @Override // androidx.activity.AbstractC3303o
        /* JADX INFO: renamed from: d */
        public void mo12703d() {
            this.f19480d.invoke();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4902d(C4831X context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f19469o = new b(context);
    }

    /* JADX INFO: renamed from: b */
    private final void m21339b() {
        UiThreadUtil.assertOnUiThread();
        DialogC3299k dialogC3299k = this.f19461a;
        if (dialogC3299k != null) {
            if (dialogC3299k.isShowing()) {
                Window window = dialogC3299k.getWindow();
                if (window != null) {
                    Context context = getContext();
                    Intrinsics.m34620e(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
                    ((C4831X) context).onExtraWindowDestroy(window);
                }
                Activity activity = (Activity) C8161a.m35170a(dialogC3299k.getContext(), Activity.class);
                if (activity == null || !activity.isFinishing()) {
                    dialogC3299k.dismiss();
                }
            }
            this.f19461a = null;
            this.f19470p = true;
            ViewParent parent = this.f19469o.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeViewAt(0);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private final boolean m21340c(Activity activity) {
        return (activity == null || (activity.getWindow().getAttributes().flags & 8192) == 0) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Unit m21341f(C4902d c4902d, DialogC3299k dialogC3299k) {
        c cVar = c4902d.f19464d;
        if (cVar == null) {
            throw new IllegalStateException("onRequestClose callback must be set if back key is expected to close the modal");
        }
        cVar.mo21337a(dialogC3299k);
        return Unit.f30640a;
    }

    /* JADX INFO: renamed from: g */
    private final void m21342g(C1669x0 c1669x0, C1604K0 c1604k0, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            if (c1669x0.m6409p(iIntValue)) {
                if (c1604k0 != null) {
                    c1604k0.m6016g(iIntValue);
                }
            } else if (c1604k0 != null) {
                c1604k0.m6010a(iIntValue);
            }
        }
    }

    private final View getContentView() {
        FrameLayout frameLayout = new FrameLayout(getContext());
        frameLayout.addView(this.f19469o);
        if (!getStatusBarTranslucent()) {
            frameLayout.setFitsSystemWindows(true);
        }
        return frameLayout;
    }

    private final Activity getCurrentActivity() {
        Context context = getContext();
        Intrinsics.m34620e(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        return ((C4831X) context).getCurrentActivity();
    }

    /* JADX INFO: renamed from: h */
    static /* synthetic */ void m21343h(C4902d c4902d, C1669x0 c1669x0, C1604K0 c1604k0, List list, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            list = CollectionsKt.m34530p(Integer.valueOf(C1669x0.o.m6461g()), Integer.valueOf(C1669x0.o.m6460f()));
        }
        c4902d.m21342g(c1669x0, c1604k0, list);
    }

    /* JADX INFO: renamed from: i */
    private final void m21344i() {
        DialogC3299k dialogC3299k = this.f19461a;
        if (dialogC3299k == null) {
            throw new IllegalStateException("dialog must exist when we call updateProperties");
        }
        Window window = dialogC3299k.getWindow();
        if (window == null) {
            throw new IllegalStateException("dialog must have window when we call updateProperties");
        }
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null || currentActivity.isFinishing() || currentActivity.isDestroyed()) {
            return;
        }
        try {
            Window window2 = currentActivity.getWindow();
            if (window2 != null) {
                if ((window2.getAttributes().flags & UserVerificationMethods.USER_VERIFY_ALL) != 0) {
                    window.addFlags(UserVerificationMethods.USER_VERIFY_ALL);
                } else {
                    window.clearFlags(UserVerificationMethods.USER_VERIFY_ALL);
                }
            }
            if (getNavigationBarTranslucent()) {
                WindowUtilKt.enableEdgeToEdge(window);
            } else {
                WindowUtilKt.disableEdgeToEdge(window);
                WindowUtilKt.setStatusBarTranslucency(window, getStatusBarTranslucent());
            }
            if (this.f19462b) {
                window.clearFlags(2);
            } else {
                window.setDimAmount(0.5f);
                window.setFlags(2, 2);
            }
        } catch (IllegalArgumentException e10) {
            AbstractC1026a.m3961l("ReactModalHost", "ReactModalHostView: error while setting window flags: ", e10.getMessage());
        }
    }

    /* JADX INFO: renamed from: j */
    private final void m21345j() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        DialogC3299k dialogC3299k = this.f19461a;
        if (dialogC3299k == null) {
            throw new IllegalStateException("dialog must exist when we call updateProperties");
        }
        Window window = dialogC3299k.getWindow();
        if (window == null) {
            throw new IllegalStateException("dialog must have window when we call updateProperties");
        }
        Window window2 = currentActivity.getWindow();
        if (Build.VERSION.SDK_INT <= 30) {
            window.getDecorView().setSystemUiVisibility(window2.getDecorView().getSystemUiVisibility());
            return;
        }
        C1604K0 c1604k0 = new C1604K0(window2, window2.getDecorView());
        C1604K0 c1604k1 = new C1604K0(window, window.getDecorView());
        if (WindowUtilKt.isEdgeToEdgeFeatureFlagOn()) {
            c1604k0.m6015f(2);
            c1604k1.m6015f(2);
        }
        c1604k1.m6014e(c1604k0.m6012c());
        WindowInsets rootWindowInsets = window2.getDecorView().getRootWindowInsets();
        if (rootWindowInsets != null) {
            C1669x0 c1669x0M6393w = C1669x0.m6393w(rootWindowInsets);
            Intrinsics.checkNotNullExpressionValue(c1669x0M6393w, "toWindowInsetsCompat(...)");
            m21343h(this, c1669x0M6393w, c1604k1, null, 4, null);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addChildrenForAccessibility(ArrayList outChildren) {
        Intrinsics.checkNotNullParameter(outChildren, "outChildren");
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i10) {
        UiThreadUtil.assertOnUiThread();
        this.f19469o.addView(view, i10);
    }

    /* JADX INFO: renamed from: d */
    public final void m21346d() {
        Context context = getContext();
        Intrinsics.m34620e(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        ((C4831X) context).removeLifecycleEventListener(this);
        m21339b();
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideStructure(ViewStructure structure) {
        Intrinsics.checkNotNullParameter(structure, "structure");
        this.f19469o.dispatchProvideStructure(structure);
    }

    /* JADX INFO: renamed from: e */
    public final void m21347e() {
        int i10;
        UiThreadUtil.assertOnUiThread();
        if (this.f19470p) {
            m21339b();
        } else if (this.f19461a != null) {
            m21344i();
            return;
        }
        this.f19470p = false;
        String str = this.f19467i;
        if (Intrinsics.m34617b(str, "fade")) {
            i10 = AbstractC4775o.f19027e;
        } else {
            i10 = Intrinsics.m34617b(str, "slide") ? AbstractC4775o.f19028f : AbstractC4775o.f19026d;
        }
        Activity currentActivity = getCurrentActivity();
        Context context = currentActivity != null ? currentActivity : getContext();
        Intrinsics.m34619d(context);
        final DialogC3299k dialogC3299k = new DialogC3299k(context, i10);
        this.f19461a = dialogC3299k;
        Window window = dialogC3299k.getWindow();
        if (window == null) {
            throw new IllegalArgumentException("Required value was null.");
        }
        window.setFlags(8, 8);
        dialogC3299k.setContentView(getContentView());
        m21344i();
        dialogC3299k.setOnShowListener(this.f19463c);
        Function0 function0 = new Function0() { // from class: com.facebook.react.views.modal.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C4902d.m21341f(this.f19458a, dialogC3299k);
            }
        };
        dialogC3299k.getOnBackPressedDispatcher().m12667h(dialogC3299k, new e(function0));
        dialogC3299k.setOnKeyListener(new d(function0, this));
        window.setSoftInputMode(16);
        if (this.f19468n) {
            window.addFlags(Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE);
        }
        if (m21340c(currentActivity)) {
            window.setFlags(8192, 8192);
        }
        if (currentActivity == null || currentActivity.isFinishing()) {
            return;
        }
        dialogC3299k.show();
        m21345j();
        window.clearFlags(8);
        Context context2 = getContext();
        Intrinsics.m34620e(context2, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        ((C4831X) context2).onExtraWindowCreate(window);
    }

    public final String getAnimationType() {
        return this.f19467i;
    }

    @Override // android.view.ViewGroup
    public View getChildAt(int i10) {
        return this.f19469o.getChildAt(i10);
    }

    @Override // android.view.ViewGroup
    public int getChildCount() {
        return this.f19469o.getChildCount();
    }

    public final DialogC3299k getDialog() {
        return this.f19461a;
    }

    public final EventDispatcher getEventDispatcher() {
        return this.f19469o.getEventDispatcher$ReactAndroid_release();
    }

    public final boolean getHardwareAccelerated() {
        return this.f19468n;
    }

    public final boolean getNavigationBarTranslucent() {
        return this.f19466f || WindowUtilKt.isEdgeToEdgeFeatureFlagOn();
    }

    public final c getOnRequestCloseListener() {
        return this.f19464d;
    }

    public final DialogInterface.OnShowListener getOnShowListener() {
        return this.f19463c;
    }

    public final InterfaceC4830W getStateWrapper() {
        return this.f19469o.getStateWrapper$ReactAndroid_release();
    }

    public final boolean getStatusBarTranslucent() {
        return this.f19465e || WindowUtilKt.isEdgeToEdgeFeatureFlagOn();
    }

    public final boolean getTransparent() {
        return this.f19462b;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        Context context = getContext();
        Intrinsics.m34620e(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
        ((C4831X) context).addLifecycleEventListener(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m21346d();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        m21346d();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        m21347e();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        UiThreadUtil.assertOnUiThread();
        if (view != null) {
            this.f19469o.removeView(view);
        }
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i10) {
        UiThreadUtil.assertOnUiThread();
        this.f19469o.removeView(getChildAt(i10));
    }

    public final void setAnimationType(String str) {
        this.f19467i = str;
        this.f19470p = true;
    }

    public final void setDialogRootViewGroupTestId(String str) {
        this.f19469o.setTag(AbstractC4683k.f18813y, str);
    }

    public final void setEventDispatcher(EventDispatcher eventDispatcher) {
        this.f19469o.setEventDispatcher$ReactAndroid_release(eventDispatcher);
    }

    public final void setHardwareAccelerated(boolean z10) {
        this.f19468n = z10;
        this.f19470p = true;
    }

    @Override // android.view.View
    public void setId(int i10) {
        super.setId(i10);
        this.f19469o.setId(i10);
    }

    public final void setNavigationBarTranslucent(boolean z10) {
        this.f19466f = z10;
        this.f19470p = this.f19470p || !WindowUtilKt.isEdgeToEdgeFeatureFlagOn();
    }

    public final void setOnRequestCloseListener(c cVar) {
        this.f19464d = cVar;
    }

    public final void setOnShowListener(DialogInterface.OnShowListener onShowListener) {
        this.f19463c = onShowListener;
    }

    public final void setStateWrapper(InterfaceC4830W interfaceC4830W) {
        this.f19469o.setStateWrapper$ReactAndroid_release(interfaceC4830W);
    }

    public final void setStatusBarTranslucent(boolean z10) {
        this.f19465e = z10;
        this.f19470p = this.f19470p || !WindowUtilKt.isEdgeToEdgeFeatureFlagOn();
    }

    public final void setTransparent(boolean z10) {
        this.f19462b = z10;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }

    /* JADX INFO: renamed from: com.facebook.react.views.modal.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends C5007f implements InterfaceC4821T {

        /* JADX INFO: renamed from: D */
        private InterfaceC4830W f19471D;

        /* JADX INFO: renamed from: E */
        private EventDispatcher f19472E;

        /* JADX INFO: renamed from: F */
        private int f19473F;

        /* JADX INFO: renamed from: G */
        private int f19474G;

        /* JADX INFO: renamed from: H */
        private final C4872t f19475H;

        /* JADX INFO: renamed from: I */
        private C4870s f19476I;

        /* JADX INFO: renamed from: com.facebook.react.views.modal.d$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a extends GuardedRunnable {
            a(C4831X c4831x) {
                super(c4831x);
            }

            @Override // com.facebook.react.bridge.GuardedRunnable
            public void runGuarded() {
                UIManagerModule uIManagerModule = (UIManagerModule) b.this.getReactContext().m21061b().getNativeModule(UIManagerModule.class);
                if (uIManagerModule != null) {
                    uIManagerModule.updateNodeSize(b.this.getId(), b.this.f19473F, b.this.f19474G);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.f19475H = new C4872t(this);
            if (ReactFeatureFlags.dispatchPointerEvents) {
                this.f19476I = new C4870s(this);
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final C4831X getReactContext() {
            Context context = getContext();
            Intrinsics.m34620e(context, "null cannot be cast to non-null type com.facebook.react.uimanager.ThemedReactContext");
            return (C4831X) context;
        }

        /* JADX INFO: renamed from: P */
        public final void m21351P(int i10, int i11) {
            C4878z c4878z = C4878z.f19384a;
            float fM21289e = c4878z.m21289e(i10);
            float fM21289e2 = c4878z.m21289e(i11);
            InterfaceC4830W interfaceC4830W = this.f19471D;
            if (interfaceC4830W == null) {
                if (C9327a.f34966f) {
                    return;
                }
                getReactContext().runOnNativeModulesQueueThread(new a(getReactContext()));
            } else {
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.putDouble("screenWidth", fM21289e);
                writableNativeMap.putDouble("screenHeight", fM21289e2);
                interfaceC4830W.updateState(writableNativeMap);
            }
        }

        @Override // com.facebook.react.uimanager.InterfaceC4821T
        /* JADX INFO: renamed from: a */
        public void mo11492a(View view, MotionEvent ev) {
            Intrinsics.checkNotNullParameter(ev, "ev");
            EventDispatcher eventDispatcher = this.f19472E;
            if (eventDispatcher != null) {
                this.f19475H.m21239f(ev, eventDispatcher, getReactContext());
                C4870s c4870s = this.f19476I;
                if (c4870s != null) {
                    c4870s.m21232p(view, ev, eventDispatcher);
                }
            }
        }

        @Override // com.facebook.react.uimanager.InterfaceC4821T
        /* JADX INFO: renamed from: e */
        public void mo11494e(View childView, MotionEvent ev) {
            Intrinsics.checkNotNullParameter(childView, "childView");
            Intrinsics.checkNotNullParameter(ev, "ev");
            EventDispatcher eventDispatcher = this.f19472E;
            if (eventDispatcher != null) {
                this.f19475H.m21238e(ev, eventDispatcher);
            }
            C4870s c4870s = this.f19476I;
            if (c4870s != null) {
                c4870s.m21231o();
            }
        }

        public final EventDispatcher getEventDispatcher$ReactAndroid_release() {
            return this.f19472E;
        }

        public final InterfaceC4830W getStateWrapper$ReactAndroid_release() {
            return this.f19471D;
        }

        @Override // com.facebook.react.views.view.C5007f, android.view.View
        public boolean onHoverEvent(MotionEvent event) {
            C4870s c4870s;
            Intrinsics.checkNotNullParameter(event, "event");
            EventDispatcher eventDispatcher = this.f19472E;
            if (eventDispatcher != null && (c4870s = this.f19476I) != null) {
                c4870s.m21230k(event, eventDispatcher, false);
            }
            return super.onHoverEvent(event);
        }

        @Override // android.view.View
        public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo info) {
            Intrinsics.checkNotNullParameter(info, "info");
            super.onInitializeAccessibilityNodeInfo(info);
            String str = (String) getTag(AbstractC4683k.f18813y);
            if (str != null) {
                info.setViewIdResourceName(str);
            }
        }

        @Override // android.view.ViewGroup
        public boolean onInterceptHoverEvent(MotionEvent event) {
            C4870s c4870s;
            Intrinsics.checkNotNullParameter(event, "event");
            EventDispatcher eventDispatcher = this.f19472E;
            if (eventDispatcher != null && (c4870s = this.f19476I) != null) {
                c4870s.m21230k(event, eventDispatcher, true);
            }
            return super.onInterceptHoverEvent(event);
        }

        @Override // com.facebook.react.views.view.C5007f, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            EventDispatcher eventDispatcher = this.f19472E;
            if (eventDispatcher != null) {
                this.f19475H.m21237c(event, eventDispatcher, getReactContext());
                C4870s c4870s = this.f19476I;
                if (c4870s != null) {
                    c4870s.m21230k(event, eventDispatcher, true);
                }
            }
            return super.onInterceptTouchEvent(event);
        }

        @Override // com.facebook.react.views.view.C5007f, android.view.View
        protected void onSizeChanged(int i10, int i11, int i12, int i13) {
            super.onSizeChanged(i10, i11, i12, i13);
            this.f19473F = i10;
            this.f19474G = i11;
            m21351P(i10, i11);
        }

        @Override // com.facebook.react.views.view.C5007f, android.view.View
        public boolean onTouchEvent(MotionEvent event) {
            Intrinsics.checkNotNullParameter(event, "event");
            EventDispatcher eventDispatcher = this.f19472E;
            if (eventDispatcher != null) {
                this.f19475H.m21237c(event, eventDispatcher, getReactContext());
                C4870s c4870s = this.f19476I;
                if (c4870s != null) {
                    c4870s.m21230k(event, eventDispatcher, false);
                }
            }
            super.onTouchEvent(event);
            return true;
        }

        public final void setEventDispatcher$ReactAndroid_release(EventDispatcher eventDispatcher) {
            this.f19472E = eventDispatcher;
        }

        public final void setStateWrapper$ReactAndroid_release(InterfaceC4830W interfaceC4830W) {
            this.f19471D = interfaceC4830W;
        }

        @Override // android.view.ViewGroup, android.view.ViewParent
        public void requestDisallowInterceptTouchEvent(boolean z10) {
        }
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
    }
}
