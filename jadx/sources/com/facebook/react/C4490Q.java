package com.facebook.react;

import android.content.Context;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import android.widget.FrameLayout;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.CatalystInstance;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.facebook.react.config.ReactFeatureFlags;
import com.facebook.react.modules.appregistry.AppRegistry;
import com.facebook.react.modules.deviceinfo.DeviceInfoModule;
import com.facebook.react.uimanager.C4812K;
import com.facebook.react.uimanager.C4824U;
import com.facebook.react.uimanager.C4837b0;
import com.facebook.react.uimanager.C4840d;
import com.facebook.react.uimanager.C4842e;
import com.facebook.react.uimanager.C4866q;
import com.facebook.react.uimanager.C4868r;
import com.facebook.react.uimanager.C4870s;
import com.facebook.react.uimanager.C4872t;
import com.facebook.react.uimanager.C4878z;
import com.facebook.react.uimanager.InterfaceC4811J;
import com.facebook.react.uimanager.InterfaceC4821T;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.concurrent.atomic.AtomicInteger;
import p024C.C0226e;
import p110J1.AbstractC1026a;
import p124K3.C1212b;
import p156N.AbstractC1618W;
import p156N.C1669x0;
import p353d3.AbstractC6007a;
import p593w4.C9295a;

/* JADX INFO: renamed from: com.facebook.react.Q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4490Q extends FrameLayout implements InterfaceC4821T, InterfaceC4811J {

    /* JADX INFO: renamed from: a */
    private C4480G f18256a;

    /* JADX INFO: renamed from: b */
    private String f18257b;

    /* JADX INFO: renamed from: c */
    private Bundle f18258c;

    /* JADX INFO: renamed from: d */
    private a f18259d;

    /* JADX INFO: renamed from: e */
    private int f18260e;

    /* JADX INFO: renamed from: f */
    private boolean f18261f;

    /* JADX INFO: renamed from: i */
    private boolean f18262i;

    /* JADX INFO: renamed from: n */
    private C4872t f18263n;

    /* JADX INFO: renamed from: o */
    private C4870s f18264o;

    /* JADX INFO: renamed from: p */
    private C4868r f18265p;

    /* JADX INFO: renamed from: q */
    private final C4798t f18266q;

    /* JADX INFO: renamed from: r */
    private boolean f18267r;

    /* JADX INFO: renamed from: s */
    private int f18268s;

    /* JADX INFO: renamed from: t */
    private int f18269t;

    /* JADX INFO: renamed from: u */
    private int f18270u;

    /* JADX INFO: renamed from: v */
    private int f18271v;

    /* JADX INFO: renamed from: w */
    private int f18272w;

    /* JADX INFO: renamed from: x */
    private int f18273x;

    /* JADX INFO: renamed from: y */
    private final AtomicInteger f18274y;

    /* JADX INFO: renamed from: com.facebook.react.Q$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class a implements ViewTreeObserver.OnGlobalLayoutListener {

        /* JADX INFO: renamed from: a */
        private final Rect f18275a;

        /* JADX INFO: renamed from: b */
        private boolean f18276b = false;

        /* JADX INFO: renamed from: c */
        private int f18277c = 0;

        /* JADX INFO: renamed from: d */
        private int f18278d = 0;

        a() {
            C4842e.m21125g(C4490Q.this.getContext().getApplicationContext());
            this.f18275a = new Rect();
        }

        /* JADX INFO: renamed from: a */
        private void m20104a() {
            m20109f();
        }

        /* JADX INFO: renamed from: b */
        private void m20105b() {
            int rotation = ((WindowManager) C4490Q.this.getContext().getSystemService("window")).getDefaultDisplay().getRotation();
            if (this.f18278d == rotation) {
                return;
            }
            this.f18278d = rotation;
            C4842e.m21124f(C4490Q.this.getContext().getApplicationContext());
            m20108e(rotation);
        }

        /* JADX INFO: renamed from: c */
        private void m20106c() {
            C4490Q.this.getRootView().getWindowVisibleDisplayFrame(this.f18275a);
            C1669x0 c1669x0M6064D = AbstractC1618W.m6064D(C4490Q.this.getRootView());
            if (c1669x0M6064D == null) {
                return;
            }
            boolean zM6409p = c1669x0M6064D.m6409p(C1669x0.o.m6457c());
            C0226e c0226eM6400f = c1669x0M6064D.m6400f(C1669x0.o.m6462h());
            if (!zM6409p) {
                if (this.f18276b) {
                    this.f18276b = false;
                    this.f18277c = 0;
                    C4490Q.this.m20100s("keyboardDidHide", m20107d(C4878z.m21279g(this.f18275a.bottom + c0226eM6400f.f889d), 0.0d, C4878z.m21279g(this.f18275a.width()), 0.0d));
                    return;
                }
                return;
            }
            int i10 = c1669x0M6064D.m6400f(C1669x0.o.m6457c()).f889d - c0226eM6400f.f889d;
            if (this.f18276b && i10 == this.f18277c) {
                return;
            }
            this.f18276b = true;
            this.f18277c = i10;
            ViewGroup.LayoutParams layoutParams = C4490Q.this.getRootView().getLayoutParams();
            AbstractC6007a.m25535a(layoutParams instanceof WindowManager.LayoutParams);
            C4490Q.this.m20100s("keyboardDidShow", m20107d(C4878z.m21279g(((WindowManager.LayoutParams) layoutParams).softInputMode == 48 ? this.f18275a.bottom - i10 : this.f18275a.bottom), C4878z.m21279g(this.f18275a.left), C4878z.m21279g(this.f18275a.width()), C4878z.m21279g(i10)));
        }

        /* JADX INFO: renamed from: d */
        private WritableMap m20107d(double d10, double d11, double d12, double d13) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            WritableMap writableMapCreateMap2 = Arguments.createMap();
            writableMapCreateMap2.putDouble("height", d13);
            writableMapCreateMap2.putDouble("screenX", d11);
            writableMapCreateMap2.putDouble("width", d12);
            writableMapCreateMap2.putDouble("screenY", d10);
            writableMapCreateMap.putMap("endCoordinates", writableMapCreateMap2);
            writableMapCreateMap.putString("easing", "keyboard");
            writableMapCreateMap.putDouble("duration", 0.0d);
            return writableMapCreateMap;
        }

        /* JADX INFO: renamed from: e */
        private void m20108e(int i10) {
            String str;
            double d10;
            boolean z10 = false;
            if (i10 != 0) {
                if (i10 == 1) {
                    str = "landscape-primary";
                    d10 = -90.0d;
                } else if (i10 == 2) {
                    str = "portrait-secondary";
                    d10 = 180.0d;
                } else {
                    if (i10 != 3) {
                        return;
                    }
                    str = "landscape-secondary";
                    d10 = 90.0d;
                }
                z10 = true;
            } else {
                str = "portrait-primary";
                d10 = 0.0d;
            }
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString(AppMeasurementSdk.ConditionalUserProperty.NAME, str);
            writableMapCreateMap.putDouble("rotationDegrees", d10);
            writableMapCreateMap.putBoolean("isLandscape", z10);
            C4490Q.this.m20100s("namedOrientationDidChange", writableMapCreateMap);
        }

        /* JADX INFO: renamed from: f */
        private void m20109f() {
            DeviceInfoModule deviceInfoModule;
            ReactContext currentReactContext = C4490Q.this.getCurrentReactContext();
            if (currentReactContext == null || (deviceInfoModule = (DeviceInfoModule) currentReactContext.getNativeModule(DeviceInfoModule.class)) == null) {
                return;
            }
            deviceInfoModule.emitUpdateDimensionsEvent();
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
            if (C4490Q.this.mo11498i() && C4490Q.this.mo11500o()) {
                m20106c();
                m20105b();
                m20104a();
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.Q$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
    }

    public C4490Q(Context context) {
        super(context);
        this.f18260e = 0;
        this.f18266q = new C4798t();
        this.f18267r = false;
        this.f18268s = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f18269t = View.MeasureSpec.makeMeasureSpec(0, 0);
        this.f18270u = 0;
        this.f18271v = 0;
        this.f18272w = Integer.MIN_VALUE;
        this.f18273x = Integer.MIN_VALUE;
        this.f18274y = new AtomicInteger(0);
        m20090k();
    }

    /* JADX INFO: renamed from: c */
    private void m20089c() {
        C9295a.m39818b(0L, "attachToReactInstanceManager");
        ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_ATTACH_TO_REACT_INSTANCE_MANAGER_START);
        if (getId() != -1) {
            ReactSoftExceptionLogger.logSoftException("ReactRootView", new C4866q("Trying to attach a ReactRootView with an explicit id already set to [" + getId() + "]. React Native uses the id field to track react tags and will overwrite this field. If that is fine, explicitly overwrite the id field to View.NO_ID."));
        }
        try {
            if (!this.f18261f) {
                this.f18261f = true;
                ((C4480G) AbstractC6007a.m25537c(this.f18256a)).m20040q(this);
                getViewTreeObserver().addOnGlobalLayoutListener(getCustomGlobalLayoutListener());
            }
        } finally {
            ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_ATTACH_TO_REACT_INSTANCE_MANAGER_END);
            C9295a.m39822f(0L);
        }
    }

    private a getCustomGlobalLayoutListener() {
        if (this.f18259d == null) {
            this.f18259d = new a();
        }
        return this.f18259d;
    }

    /* JADX INFO: renamed from: k */
    private void m20090k() {
        setRootViewTag(C4812K.m20995a());
        setClipChildren(false);
        if (C1212b.m4556o()) {
            C4842e.m21124f(getContext().getApplicationContext());
        }
    }

    /* JADX INFO: renamed from: l */
    private boolean m20091l() {
        if (!mo11498i() || !mo11500o()) {
            AbstractC1026a.m3944F("ReactRootView", "Unable to dispatch touch to JS as the catalyst instance has not been attached");
            return false;
        }
        if (this.f18263n == null) {
            AbstractC1026a.m3944F("ReactRootView", "Unable to dispatch touch to JS before the dispatcher is available");
            return false;
        }
        if (!ReactFeatureFlags.dispatchPointerEvents || this.f18264o != null) {
            return true;
        }
        AbstractC1026a.m3944F("ReactRootView", "Unable to dispatch pointer events to JS before the dispatcher is available");
        return false;
    }

    /* JADX INFO: renamed from: m */
    private boolean m20092m() {
        return true;
    }

    /* JADX INFO: renamed from: n */
    private boolean m20093n() {
        int i10 = this.f18260e;
        return (i10 == 0 || i10 == -1) ? false : true;
    }

    /* JADX INFO: renamed from: q */
    private void m20094q() {
        getViewTreeObserver().removeOnGlobalLayoutListener(getCustomGlobalLayoutListener());
    }

    /* JADX INFO: renamed from: t */
    private void m20095t() {
        DisplayMetrics displayMetrics = getContext().getResources().getDisplayMetrics();
        this.f18268s = View.MeasureSpec.makeMeasureSpec(displayMetrics.widthPixels, Integer.MIN_VALUE);
        this.f18269t = View.MeasureSpec.makeMeasureSpec(displayMetrics.heightPixels, Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: x */
    private void m20096x(boolean z10, int i10, int i11) {
        UIManager uIManagerM21114g;
        int i12;
        int i13;
        ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_START);
        if (!mo11499j()) {
            ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_END);
            AbstractC1026a.m3944F("ReactRootView", "Unable to update root layout specs for uninitialized ReactInstanceManager");
            return;
        }
        boolean zM20092m = m20092m();
        if (zM20092m && !m20093n()) {
            ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_END);
            AbstractC1026a.m3959j("ReactRootView", "Unable to update root layout specs for ReactRootView: no rootViewTag set yet");
            return;
        }
        ReactContext currentReactContext = getCurrentReactContext();
        if (currentReactContext != null && (uIManagerM21114g = C4837b0.m21114g(currentReactContext, 2)) != null) {
            if (zM20092m) {
                Point pointM21053b = C4824U.m21053b(this);
                int i14 = pointM21053b.x;
                i13 = pointM21053b.y;
                i12 = i14;
            } else {
                i12 = 0;
                i13 = 0;
            }
            if (z10 || i12 != this.f18272w || i13 != this.f18273x) {
                uIManagerM21114g.updateRootLayoutSpecs(getRootViewTag(), i10, i11, i12, i13);
            }
            this.f18272w = i12;
            this.f18273x = i13;
        }
        ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_UPDATE_LAYOUT_SPECS_END);
    }

    /* JADX INFO: renamed from: a */
    public void mo11492a(View view, MotionEvent motionEvent) {
        ReactContext currentReactContext;
        EventDispatcher eventDispatcherM21109b;
        C4870s c4870s;
        if (!m20091l() || (currentReactContext = getCurrentReactContext()) == null || (eventDispatcherM21109b = C4837b0.m21109b(currentReactContext)) == null) {
            return;
        }
        this.f18263n.m21239f(motionEvent, eventDispatcherM21109b, currentReactContext);
        if (view == null || (c4870s = this.f18264o) == null) {
            return;
        }
        c4870s.m21232p(view, motionEvent, eventDispatcherM21109b);
    }

    @Override // com.facebook.react.uimanager.InterfaceC4811J
    /* JADX INFO: renamed from: b */
    public void mo20097b(int i10) {
        if (i10 != 101) {
            return;
        }
        m20098p();
    }

    /* JADX INFO: renamed from: d */
    protected void mo11493d(KeyEvent keyEvent) {
        if (C1212b.m4559r()) {
            if (!mo11498i() || !mo11500o()) {
                AbstractC1026a.m3944F("ReactRootView", "Unable to dispatch key event to JS as the catalyst instance has not been attached");
                return;
            }
            if (this.f18265p == null) {
                AbstractC1026a.m3944F("ReactRootView", "Unable to dispatch key event to JS before the dispatcher is available");
                return;
            }
            ReactContext currentReactContext = getCurrentReactContext();
            if (currentReactContext != null) {
                EventDispatcher eventDispatcherM21109b = C4837b0.m21109b(currentReactContext);
                int iM21112e = C4837b0.m21112e(currentReactContext);
                if (eventDispatcherM21109b != null) {
                    this.f18265p.m21211b(keyEvent, eventDispatcherM21109b, iM21112e);
                }
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        try {
            super.dispatchDraw(canvas);
        } catch (StackOverflowError e10) {
            mo11497h(e10);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!mo11498i() || !mo11500o()) {
            AbstractC1026a.m3944F("ReactRootView", "Unable to handle key event as the catalyst instance has not been attached");
            return super.dispatchKeyEvent(keyEvent);
        }
        ReactContext currentReactContext = getCurrentReactContext();
        if (currentReactContext == null) {
            return super.dispatchKeyEvent(keyEvent);
        }
        this.f18266q.m20945d(keyEvent, currentReactContext);
        mo11493d(keyEvent);
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View view, long j10) {
        Canvas canvas2;
        BlendMode blendMode;
        if (C4840d.m21119a(this)) {
            blendMode = (BlendMode) view.getTag(AbstractC4683k.f18810v);
            if (blendMode != null) {
                Paint paint = new Paint();
                paint.setBlendMode(blendMode);
                canvas2 = canvas;
                canvas2.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), paint);
            } else {
                canvas2 = canvas;
            }
        } else {
            canvas2 = canvas;
            blendMode = null;
        }
        boolean zDrawChild = super.drawChild(canvas2, view, j10);
        if (blendMode != null) {
            canvas2.restore();
        }
        return zDrawChild;
    }

    /* JADX INFO: renamed from: e */
    public void mo11494e(View view, MotionEvent motionEvent) {
        EventDispatcher eventDispatcherM21109b;
        if (m20091l() && (eventDispatcherM21109b = C4837b0.m21109b(getCurrentReactContext())) != null) {
            this.f18263n.m21238e(motionEvent, eventDispatcherM21109b);
            C4870s c4870s = this.f18264o;
            if (c4870s != null) {
                c4870s.m21231o();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    protected void mo11495f(MotionEvent motionEvent, boolean z10) {
        if (!mo11498i() || !mo11500o()) {
            AbstractC1026a.m3944F("ReactRootView", "Unable to dispatch touch to JS as the catalyst instance has not been attached");
            return;
        }
        if (this.f18264o == null) {
            if (ReactFeatureFlags.dispatchPointerEvents) {
                AbstractC1026a.m3944F("ReactRootView", "Unable to dispatch pointer events to JS before the dispatcher is available");
            }
        } else {
            EventDispatcher eventDispatcherM21109b = C4837b0.m21109b(getCurrentReactContext());
            if (eventDispatcherM21109b != null) {
                this.f18264o.m21230k(motionEvent, eventDispatcherM21109b, z10);
            }
        }
    }

    protected void finalize() throws Throwable {
        super.finalize();
        AbstractC6007a.m25536b(!this.f18261f, "The application this ReactRootView was rendering was not unmounted before the ReactRootView was garbage collected. This usually means that your application is leaking large amounts of memory. To solve this, make sure to call ReactRootView#unmountReactApplication in the onDestroy() of your hosting Activity or in the onDestroyView() of your hosting Fragment.");
    }

    /* JADX INFO: renamed from: g */
    protected void mo11496g(MotionEvent motionEvent) {
        if (!mo11498i() || !mo11500o()) {
            AbstractC1026a.m3944F("ReactRootView", "Unable to dispatch touch to JS as the catalyst instance has not been attached");
            return;
        }
        if (this.f18263n == null) {
            AbstractC1026a.m3944F("ReactRootView", "Unable to dispatch touch to JS before the dispatcher is available");
            return;
        }
        EventDispatcher eventDispatcherM21109b = C4837b0.m21109b(getCurrentReactContext());
        if (eventDispatcherM21109b != null) {
            this.f18263n.m21237c(motionEvent, eventDispatcherM21109b, getCurrentReactContext());
        }
    }

    @Override // com.facebook.react.uimanager.InterfaceC4811J
    public Bundle getAppProperties() {
        return this.f18258c;
    }

    public ReactContext getCurrentReactContext() {
        C4480G c4480g = this.f18256a;
        if (c4480g == null) {
            return null;
        }
        return c4480g.m20043z();
    }

    @Override // com.facebook.react.uimanager.InterfaceC4811J
    public int getHeightMeasureSpec() {
        return this.f18269t;
    }

    public String getJSModuleName() {
        return (String) AbstractC6007a.m25537c(this.f18257b);
    }

    public C4480G getReactInstanceManager() {
        return this.f18256a;
    }

    @Override // com.facebook.react.uimanager.InterfaceC4811J
    public int getRootViewTag() {
        return this.f18260e;
    }

    @Override // com.facebook.react.uimanager.InterfaceC4811J
    public AtomicInteger getState() {
        return this.f18274y;
    }

    @Override // com.facebook.react.uimanager.InterfaceC4811J
    public String getSurfaceID() {
        Bundle appProperties = getAppProperties();
        if (appProperties != null) {
            return appProperties.getString("surfaceID");
        }
        return null;
    }

    public int getUIManagerType() {
        return 2;
    }

    @Override // com.facebook.react.uimanager.InterfaceC4811J
    public int getWidthMeasureSpec() {
        return this.f18268s;
    }

    /* JADX INFO: renamed from: h */
    public void mo11497h(Throwable th) {
        if (!mo11498i()) {
            throw new RuntimeException(th);
        }
        getCurrentReactContext().handleException(new C4866q(th.getMessage(), this, th));
    }

    /* JADX INFO: renamed from: i */
    public boolean mo11498i() {
        C4480G c4480g = this.f18256a;
        return (c4480g == null || c4480g.m20043z() == null) ? false : true;
    }

    /* JADX INFO: renamed from: j */
    public boolean mo11499j() {
        return this.f18256a != null;
    }

    /* JADX INFO: renamed from: o */
    public boolean mo11500o() {
        return this.f18261f;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (mo11500o()) {
            m20094q();
            getViewTreeObserver().addOnGlobalLayoutListener(getCustomGlobalLayoutListener());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (mo11500o()) {
            m20094q();
        }
    }

    @Override // android.view.View
    protected void onFocusChanged(boolean z10, int i10, Rect rect) {
        if (!mo11498i() || !mo11500o()) {
            AbstractC1026a.m3944F("ReactRootView", "Unable to handle focus changed event as the catalyst instance has not been attached");
            super.onFocusChanged(z10, i10, rect);
            return;
        }
        ReactContext currentReactContext = getCurrentReactContext();
        if (currentReactContext != null) {
            this.f18266q.m20944a(currentReactContext);
            if (this.f18265p != null && C1212b.m4559r()) {
                if (z10) {
                    View focusedChild = getFocusedChild();
                    if (focusedChild != null) {
                        this.f18265p.m21212c(focusedChild.getId());
                    }
                } else {
                    this.f18265p.m21210a();
                }
            }
        }
        super.onFocusChanged(z10, i10, rect);
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) {
        mo11495f(motionEvent, false);
        return super.onHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptHoverEvent(MotionEvent motionEvent) {
        mo11495f(motionEvent, true);
        return super.onInterceptHoverEvent(motionEvent);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (m20101u(motionEvent)) {
            mo11496g(motionEvent);
        }
        mo11495f(motionEvent, true);
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        if (this.f18267r && m20092m()) {
            m20096x(false, this.f18268s, this.f18269t);
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    protected void onMeasure(int i10, int i11) {
        int iMax;
        int iMax2;
        C9295a.m39818b(0L, "ReactRootView.onMeasure");
        ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_ON_MEASURE_START);
        try {
            boolean z10 = (i10 == this.f18268s && i11 == this.f18269t) ? false : true;
            this.f18268s = i10;
            this.f18269t = i11;
            int mode = View.MeasureSpec.getMode(i10);
            if (mode == Integer.MIN_VALUE || mode == 0) {
                iMax = 0;
                for (int i12 = 0; i12 < getChildCount(); i12++) {
                    View childAt = getChildAt(i12);
                    iMax = Math.max(iMax, childAt.getLeft() + childAt.getMeasuredWidth() + childAt.getPaddingLeft() + childAt.getPaddingRight());
                }
            } else {
                iMax = View.MeasureSpec.getSize(i10);
            }
            int mode2 = View.MeasureSpec.getMode(i11);
            if (mode2 == Integer.MIN_VALUE || mode2 == 0) {
                iMax2 = 0;
                for (int i13 = 0; i13 < getChildCount(); i13++) {
                    View childAt2 = getChildAt(i13);
                    iMax2 = Math.max(iMax2, childAt2.getTop() + childAt2.getMeasuredHeight() + childAt2.getPaddingTop() + childAt2.getPaddingBottom());
                }
            } else {
                iMax2 = View.MeasureSpec.getSize(i11);
            }
            setMeasuredDimension(iMax, iMax2);
            this.f18267r = true;
            if (mo11499j() && !mo11500o()) {
                m20089c();
            } else if (z10 || this.f18270u != iMax || this.f18271v != iMax2) {
                m20096x(true, this.f18268s, this.f18269t);
            }
            this.f18270u = iMax;
            this.f18271v = iMax2;
        } finally {
            ReactMarker.logMarker(ReactMarkerConstants.ROOT_VIEW_ON_MEASURE_END);
            C9295a.m39822f(0L);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (m20101u(motionEvent)) {
            mo11496g(motionEvent);
        }
        mo11495f(motionEvent, false);
        super.onTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View view) {
        super.onViewAdded(view);
        if (this.f18262i) {
            this.f18262i = false;
            ReactMarker.logMarker(ReactMarkerConstants.CONTENT_APPEARED, getJSModuleName(), this.f18260e);
        }
    }

    /* JADX INFO: renamed from: p */
    public void m20098p() {
        this.f18263n = new C4872t(this);
        if (ReactFeatureFlags.dispatchPointerEvents) {
            this.f18264o = new C4870s(this);
        }
        if (C1212b.m4559r()) {
            this.f18265p = new C4868r();
        }
    }

    /* JADX INFO: renamed from: r */
    public void m20099r() {
        C9295a.m39818b(0L, "ReactRootView.runApplication");
        try {
            if (mo11499j() && mo11500o()) {
                ReactContext currentReactContext = getCurrentReactContext();
                if (currentReactContext == null) {
                    return;
                }
                CatalystInstance catalystInstance = currentReactContext.getCatalystInstance();
                String jSModuleName = getJSModuleName();
                if (this.f18267r) {
                    m20096x(true, this.f18268s, this.f18269t);
                }
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.putDouble("rootTag", getRootViewTag());
                Bundle appProperties = getAppProperties();
                if (appProperties != null) {
                    writableNativeMap.putMap("initialProps", Arguments.fromBundle(appProperties));
                }
                this.f18262i = true;
                ((AppRegistry) catalystInstance.getJSModule(AppRegistry.class)).runApplication(jSModuleName, writableNativeMap);
            }
        } finally {
            C9295a.m39822f(0L);
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!mo11498i() || !mo11500o()) {
            AbstractC1026a.m3944F("ReactRootView", "Unable to handle child focus changed event as the catalyst instance has not been attached");
            super.requestChildFocus(view, view2);
            return;
        }
        ReactContext currentReactContext = getCurrentReactContext();
        if (currentReactContext != null) {
            this.f18266q.m20946e(view2, currentReactContext);
            if (this.f18265p != null && C1212b.m4559r()) {
                this.f18265p.m21212c(view2.getId());
            }
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(z10);
        }
    }

    /* JADX INFO: renamed from: s */
    void m20100s(String str, WritableMap writableMap) {
        if (mo11499j()) {
            getCurrentReactContext().emitDeviceEvent(str, writableMap);
        }
    }

    public void setAppProperties(Bundle bundle) {
        UiThreadUtil.assertOnUiThread();
        this.f18258c = bundle;
        if (m20093n()) {
            m20099r();
        }
    }

    @Override // com.facebook.react.uimanager.InterfaceC4811J
    public void setRootViewTag(int i10) {
        this.f18260e = i10;
    }

    @Override // com.facebook.react.uimanager.InterfaceC4811J
    public void setShouldLogContentAppeared(boolean z10) {
        this.f18262i = z10;
    }

    /* JADX INFO: renamed from: u */
    public boolean m20101u(MotionEvent motionEvent) {
        return true;
    }

    /* JADX INFO: renamed from: v */
    public void m20102v(C4480G c4480g, String str, Bundle bundle) {
        C9295a.m39818b(0L, "startReactApplication");
        try {
            UiThreadUtil.assertOnUiThread();
            AbstractC6007a.m25536b(this.f18256a == null, "This root view has already been attached to a catalyst instance manager");
            this.f18256a = c4480g;
            this.f18257b = str;
            this.f18258c = bundle;
            c4480g.m20041w();
            if (C1212b.m4552k()) {
                if (!this.f18267r) {
                    m20095t();
                }
                m20089c();
            }
        } finally {
            C9295a.m39822f(0L);
        }
    }

    /* JADX INFO: renamed from: w */
    public void m20103w() {
        UiThreadUtil.assertOnUiThread();
        C4480G c4480g = this.f18256a;
        if (c4480g != null && this.f18261f) {
            c4480g.m20042x(this);
            this.f18261f = false;
        }
        this.f18256a = null;
        this.f18262i = false;
    }

    public void setEventListener(b bVar) {
    }

    @Deprecated
    public void setIsFabric(boolean z10) {
    }

    @Override // com.facebook.react.uimanager.InterfaceC4811J
    public ViewGroup getRootViewGroup() {
        return this;
    }
}
