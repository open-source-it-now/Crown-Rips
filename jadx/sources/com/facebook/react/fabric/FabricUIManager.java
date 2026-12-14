package com.facebook.react.fabric;

import android.content.Context;
import android.graphics.Point;
import android.os.SystemClock;
import android.view.View;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.GuardedRunnable;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.NativeArray;
import com.facebook.react.bridge.NativeMap;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.fabric.events.EventEmitterWrapper;
import com.facebook.react.fabric.events.FabricEventEmitter;
import com.facebook.react.fabric.mounting.mountitems.MountItem;
import com.facebook.react.internal.interop.InteropEventEmitter;
import com.facebook.react.modules.core.C4713b;
import com.facebook.react.modules.i18nmanager.C4734a;
import com.facebook.react.uimanager.AbstractChoreographerFrameCallbackC4860n;
import com.facebook.react.uimanager.C4812K;
import com.facebook.react.uimanager.C4824U;
import com.facebook.react.uimanager.C4831X;
import com.facebook.react.uimanager.C4837b0;
import com.facebook.react.uimanager.C4842e;
import com.facebook.react.uimanager.C4847g0;
import com.facebook.react.uimanager.C4866q;
import com.facebook.react.uimanager.C4878z;
import com.facebook.react.uimanager.ComponentCallbacks2C4861n0;
import com.facebook.react.uimanager.InterfaceC4811J;
import com.facebook.react.uimanager.InterfaceC4830W;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.facebook.react.uimanager.events.RCTEventEmitter;
import com.facebook.react.views.text.C4969o;
import com.facebook.react.views.text.InterfaceC4963i;
import com.facebook.react.views.text.PreparedLayout;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import p040D3.C0438a;
import p052E3.InterfaceC0516a;
import p052E3.InterfaceC0517b;
import p064F3.C0608g;
import p064F3.C0609h;
import p064F3.C0614m;
import p064F3.InterfaceC0602a;
import p076G3.AbstractC0786c;
import p076G3.C0791h;
import p076G3.C0793j;
import p076G3.C0795l;
import p076G3.InterfaceC0784a;
import p110J1.AbstractC1026a;
import p124K3.C1212b;
import p124K3.C1219i;
import p353d3.AbstractC6007a;
import p381f4.C6462j;
import p381f4.InterfaceC6453a;
import p381f4.InterfaceC6474v;
import p605x3.C9327a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class FabricUIManager implements UIManager, LifecycleEventListener, InterfaceC0517b, InterfaceC6474v {
    private static final C4660b.b FABRIC_PERF_LOGGER = new C4660b.b() { // from class: com.facebook.react.fabric.d
        @Override // com.facebook.react.fabric.C4660b.b
        /* JADX INFO: renamed from: a */
        public final void mo20499a(C4660b.c cVar) {
            FabricUIManager.m20470a(cVar);
        }
    };
    public static final boolean IS_DEVELOPMENT_ENVIRONMENT = false;
    public static final String TAG = "FabricUIManager";
    private final InterfaceC6453a mBatchEventDispatchedListener;
    private FabricUIManagerBinding mBinding;
    public C4660b mDevToolsReactPerfLogger;
    private final C4654e mDispatchUIFrameCallback;
    private final C6462j mEventDispatcher;
    private C0438a mInteropUIBlockListener;
    private final C0608g mMountItemDispatcher;
    private final C0609h.b mMountItemExecutor;
    private final C0609h mMountingManager;
    private final ReactApplicationContext mReactApplicationContext;
    private final ComponentCallbacks2C4861n0 mViewManagerRegistry;
    private C4674n mViewTransitionSnapshotManager;
    private final List<UIManagerListener> mListeners = new CopyOnWriteArrayList();
    private boolean mMountNotificationScheduled = false;
    private List<Integer> mSurfaceIdsWithPendingMountNotification = new ArrayList();
    private final Set<C4669i> mSynchronousEvents = new HashSet();
    private final ConcurrentLinkedQueue<Integer> mPendingReactRevisionMerges = new ConcurrentLinkedQueue<>();
    private volatile boolean mDestroyed = false;
    private boolean mDriveCxxAnimations = false;
    private long mDispatchViewUpdatesTime = 0;
    private long mCommitStartTime = 0;
    private long mLayoutTime = 0;
    private long mFinishTransactionTime = 0;
    private long mFinishTransactionCPPTime = 0;
    private int mCurrentSynchronousCommitNumber = 10000;

    /* JADX INFO: renamed from: com.facebook.react.fabric.FabricUIManager$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C4650a implements C0609h.b {
        C4650a() {
        }

        @Override // p064F3.C0609h.b
        /* JADX INFO: renamed from: a */
        public void mo2446a(Queue queue) {
            FabricUIManager.this.mMountItemDispatcher.m2414j(queue);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.fabric.FabricUIManager$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C4651b extends GuardedRunnable {
        C4651b(ReactContext reactContext) {
            super(reactContext);
        }

        @Override // com.facebook.react.bridge.GuardedRunnable
        public void runGuarded() {
            FabricUIManager.this.mMountItemDispatcher.m2418x();
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.fabric.FabricUIManager$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C4652c implements MountItem {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ int f18702a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ int f18703b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f18704c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ boolean f18705d;

        C4652c(int i10, int i11, int i12, boolean z10) {
            this.f18702a = i10;
            this.f18703b = i11;
            this.f18704c = i12;
            this.f18705d = z10;
        }

        @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
        public void execute(C0609h c0609h) {
            C0614m c0614mM2431e = c0609h.m2431e(this.f18702a);
            if (c0614mM2431e != null) {
                c0614mM2431e.m2477P(this.f18703b, this.f18704c, this.f18705d);
                return;
            }
            AbstractC1026a.m3959j(FabricUIManager.TAG, "setJSResponder skipped, surface no longer available [" + this.f18702a + "]");
        }

        @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
        public int getSurfaceId() {
            return this.f18702a;
        }

        public String toString() {
            return String.format("SET_JS_RESPONDER [%d] [surface:%d]", Integer.valueOf(this.f18703b), Integer.valueOf(this.f18702a));
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.fabric.FabricUIManager$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C4653d implements MountItem {
        C4653d() {
        }

        @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
        public void execute(C0609h c0609h) {
            c0609h.m2428b();
        }

        @Override // com.facebook.react.fabric.mounting.mountitems.MountItem
        public int getSurfaceId() {
            return -1;
        }

        public String toString() {
            return "CLEAR_JS_RESPONDER";
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.fabric.FabricUIManager$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class C4654e extends AbstractChoreographerFrameCallbackC4860n {

        /* JADX INFO: renamed from: b */
        private volatile boolean f18708b;

        /* JADX INFO: renamed from: c */
        private boolean f18709c;

        /* JADX INFO: renamed from: d */
        private boolean f18710d;

        /* JADX INFO: renamed from: d */
        private void m20482d() {
            if (this.f18710d || !this.f18709c) {
                return;
            }
            this.f18710d = true;
            C4713b.m20629h().m20634k(C4713b.a.DISPATCH_UI, this);
        }

        @Override // com.facebook.react.uimanager.AbstractChoreographerFrameCallbackC4860n
        /* JADX INFO: renamed from: a */
        public void mo20123a(long j10) {
            FabricUIManagerBinding fabricUIManagerBinding;
            this.f18710d = false;
            if (!this.f18708b) {
                AbstractC1026a.m3944F(FabricUIManager.TAG, "Not flushing pending UI operations: exception was previously thrown");
                return;
            }
            if (FabricUIManager.this.mDestroyed) {
                AbstractC1026a.m3944F(FabricUIManager.TAG, "Not flushing pending UI operations: FabricUIManager is destroyed");
                return;
            }
            if (C1212b.m4553l() && (fabricUIManagerBinding = FabricUIManager.this.mBinding) != null) {
                while (true) {
                    Integer num = (Integer) FabricUIManager.this.mPendingReactRevisionMerges.poll();
                    if (num == null) {
                        break;
                    } else {
                        fabricUIManagerBinding.mergeReactRevision(num.intValue());
                    }
                }
            }
            if ((FabricUIManager.this.mDriveCxxAnimations || C1212b.m4544c()) && FabricUIManager.this.mBinding != null) {
                FabricUIManager.this.mBinding.driveCxxAnimations();
            }
            if (!C1212b.m4547f() && FabricUIManager.this.mBinding != null) {
                FabricUIManager.this.mBinding.drainPreallocateViewsQueue();
            }
            try {
                try {
                    FabricUIManager.this.mMountItemDispatcher.m2415o(j10);
                    FabricUIManager.this.mMountItemDispatcher.m2418x();
                    m20482d();
                    FabricUIManager.this.mSynchronousEvents.clear();
                } catch (Exception e10) {
                    AbstractC1026a.m3960k(FabricUIManager.TAG, "Exception thrown when executing UIFrameGuarded", e10);
                    this.f18708b = false;
                    throw e10;
                }
            } catch (Throwable th) {
                m20482d();
                throw th;
            }
        }

        /* JADX INFO: renamed from: b */
        void m20483b() {
            C4713b.m20629h().m20635n(C4713b.a.DISPATCH_UI, this);
            this.f18709c = false;
            this.f18710d = false;
        }

        /* JADX INFO: renamed from: c */
        void m20484c() {
            this.f18709c = true;
            m20482d();
        }

        private C4654e(ReactContext reactContext) {
            super(reactContext);
            this.f18708b = true;
            this.f18709c = false;
            this.f18710d = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.facebook.react.fabric.FabricUIManager$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C4655f implements C0608g.b {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public /* synthetic */ void m20486e() {
            FabricUIManager.this.mMountNotificationScheduled = false;
            List list = FabricUIManager.this.mSurfaceIdsWithPendingMountNotification;
            FabricUIManager.this.mSurfaceIdsWithPendingMountNotification = new ArrayList();
            FabricUIManagerBinding fabricUIManagerBinding = FabricUIManager.this.mBinding;
            if (fabricUIManagerBinding == null || FabricUIManager.this.mDestroyed) {
                return;
            }
            Iterator it = list.iterator();
            while (it.hasNext()) {
                fabricUIManagerBinding.reportMount(((Integer) it.next()).intValue());
            }
        }

        @Override // p064F3.C0608g.b
        /* JADX INFO: renamed from: a */
        public void mo2423a(List list) {
            Iterator it = FabricUIManager.this.mListeners.iterator();
            while (it.hasNext()) {
                ((UIManagerListener) it.next()).willMountItems(FabricUIManager.this);
            }
        }

        @Override // p064F3.C0608g.b
        /* JADX INFO: renamed from: b */
        public void mo2424b() {
            Iterator it = FabricUIManager.this.mListeners.iterator();
            while (it.hasNext()) {
                ((UIManagerListener) it.next()).didDispatchMountItems(FabricUIManager.this);
            }
        }

        @Override // p064F3.C0608g.b
        /* JADX INFO: renamed from: c */
        public void mo2425c(List list) {
            Iterator it = FabricUIManager.this.mListeners.iterator();
            while (it.hasNext()) {
                ((UIManagerListener) it.next()).didMountItems(FabricUIManager.this);
            }
            if (list == null || list.isEmpty()) {
                return;
            }
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                MountItem mountItem = (MountItem) it2.next();
                if (mountItem != null && mountItem.getSurfaceId() != -1 && !FabricUIManager.this.mSurfaceIdsWithPendingMountNotification.contains(Integer.valueOf(mountItem.getSurfaceId()))) {
                    FabricUIManager.this.mSurfaceIdsWithPendingMountNotification.add(Integer.valueOf(mountItem.getSurfaceId()));
                }
            }
            if (FabricUIManager.this.mMountNotificationScheduled || FabricUIManager.this.mSurfaceIdsWithPendingMountNotification.isEmpty()) {
                return;
            }
            FabricUIManager.this.mMountNotificationScheduled = true;
            UiThreadUtil.getUiThreadHandler().postAtFrontOfQueue(new Runnable() { // from class: com.facebook.react.fabric.e
                @Override // java.lang.Runnable
                public final void run() {
                    this.f18728a.m20486e();
                }
            });
        }

        private C4655f() {
        }
    }

    static {
        C4661c.m20519a();
    }

    public FabricUIManager(ReactApplicationContext reactApplicationContext, ComponentCallbacks2C4861n0 componentCallbacks2C4861n0, InterfaceC6453a interfaceC6453a) {
        C4650a c4650a = new C4650a();
        this.mMountItemExecutor = c4650a;
        this.mDispatchUIFrameCallback = new C4654e(reactApplicationContext);
        this.mReactApplicationContext = reactApplicationContext;
        C0609h c0609h = new C0609h(componentCallbacks2C4861n0, c4650a);
        this.mMountingManager = c0609h;
        this.mMountItemDispatcher = new C0608g(c0609h, new C4655f());
        this.mEventDispatcher = new C6462j(reactApplicationContext, new FabricEventEmitter(this));
        this.mBatchEventDispatchedListener = interfaceC6453a;
        reactApplicationContext.addLifecycleEventListener(this);
        this.mViewManagerRegistry = componentCallbacks2C4861n0;
        reactApplicationContext.registerComponentCallbacks(componentCallbacks2C4861n0);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m20470a(C4660b.c cVar) {
        long jM20505e = cVar.m20505e();
        long jM20514n = cVar.m20514n();
        long jM20509i = cVar.m20509i();
        long jM20517r = cVar.m20517r();
        long jM20502b = cVar.m20502b();
        C4668h c4668h = C4660b.f18715d;
        c4668h.m20520a(jM20505e);
        C4668h c4668h2 = C4660b.f18716e;
        c4668h2.m20520a(jM20514n);
        C4668h c4668h3 = C4660b.f18717f;
        c4668h3.m20520a(jM20509i);
        C4668h c4668h4 = C4660b.f18718g;
        c4668h4.m20520a(jM20517r);
        C4668h c4668h5 = C4660b.f18719h;
        c4668h5.m20520a(jM20502b);
        AbstractC1026a.m3968s(TAG, "Statistics of Fabric commit #%d:\n - Total commit time: %d ms. Avg: %.2f. Median: %.2f ms. Max: %d ms.\n - Layout time: %d ms. Avg: %.2f. Median: %.2f ms. Max: %d ms.\n - Diffing time: %d ms. Avg: %.2f. Median: %.2f ms. Max: %d ms.\n - FinishTransaction (Diffing + JNI serialization): %d ms. Avg: %.2f. Median: %.2f ms. Max: %d ms.\n - Mounting: %d ms. Avg: %.2f. Median: %.2f ms. Max: %d ms.\n", Long.valueOf(cVar.m20507g()), Long.valueOf(jM20505e), Double.valueOf(c4668h.m20521b()), Double.valueOf(c4668h.m20523d()), Long.valueOf(c4668h.m20522c()), Long.valueOf(jM20514n), Double.valueOf(c4668h2.m20521b()), Double.valueOf(c4668h2.m20523d()), Long.valueOf(c4668h2.m20522c()), Long.valueOf(jM20509i), Double.valueOf(c4668h3.m20521b()), Double.valueOf(c4668h3.m20523d()), Long.valueOf(c4668h3.m20522c()), Long.valueOf(jM20517r), Double.valueOf(c4668h4.m20521b()), Double.valueOf(c4668h4.m20523d()), Long.valueOf(c4668h4.m20522c()), Long.valueOf(jM20502b), Double.valueOf(c4668h5.m20521b()), Double.valueOf(c4668h5.m20523d()), Long.valueOf(c4668h5.m20522c()));
    }

    private void captureViewSnapshot(int i10, int i11) {
        getViewTransitionSnapshotManager().m20535g(i10, i11);
    }

    private void clearPendingSnapshots() {
        getViewTransitionSnapshotManager().m20536i();
    }

    private MountItem createIntBufferBatchMountItem(int i10, int[] iArr, Object[] objArr, int i11) {
        if (iArr == null) {
            iArr = new int[0];
        }
        if (objArr == null) {
            objArr = new Object[0];
        }
        return C0791h.m3141d(i10, iArr, objArr, i11);
    }

    private void destroyUnmountedView(int i10, int i11) {
        this.mMountItemDispatcher.m2411f(C0791h.m3138a(i10, i11));
    }

    private long getEncodedScreenSizeWithoutVerticalInsets(int i10) {
        C4831X c4831xM2495s = this.mMountingManager.m2432f(i10, "getEncodedScreenSizeWithoutVerticalInsets").m2495s();
        if (c4831xM2495s != null) {
            return C4842e.m21121b(c4831xM2495s.getCurrentActivity());
        }
        AbstractC1026a.m3946H(TAG, "Couldn't get context from SurfaceMountingManager for surfaceId %d", Integer.valueOf(i10));
        return 0L;
    }

    private C0438a getInteropUIBlockListener() {
        if (this.mInteropUIBlockListener == null) {
            C0438a c0438a = new C0438a();
            this.mInteropUIBlockListener = c0438a;
            addUIManagerEventListener(c0438a);
        }
        return this.mInteropUIBlockListener;
    }

    private synchronized C4674n getViewTransitionSnapshotManager() {
        try {
            if (this.mViewTransitionSnapshotManager == null) {
                this.mViewTransitionSnapshotManager = new C4674n(this, this.mMountingManager);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.mViewTransitionSnapshotManager;
    }

    private boolean isOnMainThread() {
        return UiThreadUtil.isOnUiThread();
    }

    private NativeArray measureLines(ReadableMapBuffer readableMapBuffer, ReadableMapBuffer readableMapBuffer2, float f10, float f11) {
        NativeModule nativeModuleM21192g = this.mViewManagerRegistry.m21192g("RCTText");
        return (NativeArray) C4969o.m21812w(this.mReactApplicationContext.getAssets(), readableMapBuffer, readableMapBuffer2, C4878z.m21281i(f10), C4878z.m21281i(f11), nativeModuleM21192g instanceof InterfaceC4963i ? (InterfaceC4963i) nativeModuleM21192g : null);
    }

    private void preallocateView(int i10, int i11, String str, Object obj, Object obj2, boolean z10) {
        this.mMountItemDispatcher.m2412g(C0791h.m3142e(i10, i11, str, (ReadableMap) obj, (InterfaceC4830W) obj2, z10));
    }

    private void scheduleMountItem(MountItem mountItem, int i10, long j10, long j11, long j12, long j13, long j14, long j15, long j16, int i11) {
        boolean z10;
        long jUptimeMillis = SystemClock.uptimeMillis();
        boolean z11 = mountItem instanceof InterfaceC0784a;
        if (z11) {
            InterfaceC0784a interfaceC0784a = (InterfaceC0784a) mountItem;
            AbstractC6007a.m25538d(interfaceC0784a, "BatchMountItem is null");
            z10 = !interfaceC0784a.mo3130a();
        } else {
            z10 = mountItem != null;
        }
        Iterator<UIManagerListener> it = this.mListeners.iterator();
        while (it.hasNext()) {
            it.next().didScheduleMountItems(this);
            z10 = z10;
        }
        boolean z12 = z10;
        if (z11) {
            this.mCommitStartTime = j10;
            this.mLayoutTime = j14 - j13;
            this.mFinishTransactionCPPTime = j16 - j15;
            this.mFinishTransactionTime = jUptimeMillis - j15;
            this.mDispatchViewUpdatesTime = SystemClock.uptimeMillis();
        }
        if (z12) {
            AbstractC6007a.m25538d(mountItem, "MountItem is null");
            this.mMountItemDispatcher.m2411f(mountItem);
            if (UiThreadUtil.isOnUiThread()) {
                new C4651b(this.mReactApplicationContext).run();
            }
        }
        if (z11) {
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_COMMIT_START, null, i10, j10);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_FINISH_TRANSACTION_START, null, i10, j15);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_FINISH_TRANSACTION_END, null, i10, j16);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_DIFF_START, null, i10, j11);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_DIFF_END, null, i10, j12);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_LAYOUT_START, null, i10, j13);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_LAYOUT_END, null, i10, j14);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_LAYOUT_AFFECTED_NODES, null, i10, j14, i11);
            ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_COMMIT_END, null, i10);
        }
    }

    private void scheduleReactRevisionMerge(int i10) {
        if (!UiThreadUtil.isOnUiThread()) {
            this.mPendingReactRevisionMerges.add(Integer.valueOf(i10));
            return;
        }
        FabricUIManagerBinding fabricUIManagerBinding = this.mBinding;
        if (fabricUIManagerBinding != null) {
            fabricUIManagerBinding.mergeReactRevision(i10);
        }
    }

    private void setViewSnapshot(int i10, int i11, int i12) {
        getViewTransitionSnapshotManager().m20537m(i10, i11);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public <T extends View> int addRootView(T t10, WritableMap writableMap) {
        String str = TAG;
        ReactSoftExceptionLogger.logSoftException(str, new C4866q("Do not call addRootView in Fabric; it is unsupported. Call startSurface instead."));
        InterfaceC4811J interfaceC4811J = (InterfaceC4811J) t10;
        int rootViewTag = interfaceC4811J.getRootViewTag();
        this.mMountingManager.m2441p(rootViewTag, new C4831X(this.mReactApplicationContext, t10.getContext(), interfaceC4811J.getSurfaceID(), rootViewTag), t10);
        String jSModuleName = interfaceC4811J.getJSModuleName();
        if (C1212b.m4554m()) {
            AbstractC1026a.m3953d(str, "Starting surface for module: %s and reactTag: %d", jSModuleName, Integer.valueOf(rootViewTag));
        }
        AbstractC6007a.m25538d(this.mBinding, "Binding in FabricUIManager is null");
        this.mBinding.startSurface(rootViewTag, jSModuleName, (NativeMap) writableMap);
        return rootViewTag;
    }

    public void addUIBlock(InterfaceC0516a interfaceC0516a) {
        if (C1219i.m4571c()) {
            getInteropUIBlockListener().m1699a(interfaceC0516a);
        }
    }

    @Override // com.facebook.react.bridge.UIManager
    public void addUIManagerEventListener(UIManagerListener uIManagerListener) {
        this.mListeners.add(uIManagerListener);
    }

    public void attachRootView(SurfaceHandlerBinding surfaceHandlerBinding, View view) {
        this.mMountingManager.m2427a(surfaceHandlerBinding.m20489d(), view, new C4831X(this.mReactApplicationContext, view.getContext(), surfaceHandlerBinding.m20488a(), surfaceHandlerBinding.m20489d()));
        surfaceHandlerBinding.m20492g(true);
    }

    public void clearJSResponder() {
        this.mMountItemDispatcher.m2411f(new C4653d());
    }

    AbstractC0786c createDispatchCommandMountItemForInterop(int i10, int i11, String str, ReadableArray readableArray) {
        try {
            return C0791h.m3139b(i10, i11, Integer.parseInt(str), readableArray);
        } catch (NumberFormatException unused) {
            return C0791h.m3140c(i10, i11, str, readableArray);
        }
    }

    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public void dispatchCommand(int i10, int i11, ReadableArray readableArray) {
        throw new UnsupportedOperationException("dispatchCommand called without surfaceId - Fabric dispatchCommand must be called through Fabric JSI API");
    }

    public void experimental_prefetchResources(int i10, String str, ReadableMapBuffer readableMapBuffer) {
        this.mMountItemDispatcher.m2411f(new C0793j(i10, str, readableMapBuffer));
    }

    public Integer findNextFocusableElement(int i10, int i11, int i12) {
        FabricUIManagerBinding fabricUIManagerBinding = this.mBinding;
        if (fabricUIManagerBinding == null) {
            return null;
        }
        int i13 = 1;
        if (i12 == 1) {
            i13 = 5;
        } else if (i12 == 2) {
            i13 = 4;
        } else if (i12 == 17) {
            i13 = 3;
        } else if (i12 != 33) {
            if (i12 == 66) {
                i13 = 2;
            } else {
                if (i12 != 130) {
                    return null;
                }
                i13 = 0;
            }
        }
        int iFindNextFocusableElement = fabricUIManagerBinding.findNextFocusableElement(i10, i11, i13);
        if (iFindNextFocusableElement == -1) {
            return null;
        }
        return Integer.valueOf(iFindNextFocusableElement);
    }

    public int getColor(int i10, String[] strArr) {
        C4831X c4831xM2495s = this.mMountingManager.m2432f(i10, "getColor").m2495s();
        if (c4831xM2495s == null) {
            return 0;
        }
        for (String str : strArr) {
            Integer numResolveResourcePath = ColorPropConverter.resolveResourcePath(c4831xM2495s, str);
            if (numResolveResourcePath != null) {
                return numResolveResourcePath.intValue();
            }
        }
        return 0;
    }

    @Override // com.facebook.react.bridge.UIManager
    public EventDispatcher getEventDispatcher() {
        return this.mEventDispatcher;
    }

    @Override // com.facebook.react.bridge.PerformanceCounter
    public Map<String, Long> getPerformanceCounters() {
        HashMap map = new HashMap();
        map.put("CommitStartTime", Long.valueOf(this.mCommitStartTime));
        map.put("LayoutTime", Long.valueOf(this.mLayoutTime));
        map.put("DispatchViewUpdatesTime", Long.valueOf(this.mDispatchViewUpdatesTime));
        map.put("RunStartTime", Long.valueOf(this.mMountItemDispatcher.m2417w()));
        map.put("BatchedExecutionTime", Long.valueOf(this.mMountItemDispatcher.m2416v()));
        map.put("FinishFabricTransactionTime", Long.valueOf(this.mFinishTransactionTime));
        map.put("FinishFabricTransactionCPPTime", Long.valueOf(this.mFinishTransactionCPPTime));
        return map;
    }

    public int[] getRelativeAncestorList(int i10, int i11) {
        FabricUIManagerBinding fabricUIManagerBinding = this.mBinding;
        if (fabricUIManagerBinding != null) {
            return fabricUIManagerBinding.getRelativeAncestorList(i10, i11);
        }
        return null;
    }

    public boolean getThemeData(int i10, float[] fArr) {
        C0614m c0614mM2431e = this.mMountingManager.m2431e(i10);
        C4831X c4831xM2495s = c0614mM2431e != null ? c0614mM2431e.m2495s() : null;
        if (c4831xM2495s == null) {
            AbstractC1026a.m3946H(TAG, "Couldn't get context for surfaceId %d in getThemeData", Integer.valueOf(i10));
            return false;
        }
        float[] fArrM21108a = C4837b0.m21108a(c4831xM2495s);
        fArr[0] = fArrM21108a[0];
        fArr[1] = fArrM21108a[1];
        fArr[2] = fArrM21108a[2];
        fArr[3] = fArrM21108a[3];
        return true;
    }

    @Override // com.facebook.react.bridge.UIManager
    public void initialize() {
        this.mEventDispatcher.m27490h(this.mBatchEventDispatchedListener);
        if (C1212b.m4554m()) {
            C4660b c4660b = new C4660b();
            this.mDevToolsReactPerfLogger = c4660b;
            c4660b.m20495a(FABRIC_PERF_LOGGER);
            ReactMarker.addFabricListener(this.mDevToolsReactPerfLogger);
        }
        if (C1219i.m4571c()) {
            this.mReactApplicationContext.internal_registerInteropModule(RCTEventEmitter.class, new InteropEventEmitter(this.mReactApplicationContext));
        }
    }

    @Override // com.facebook.react.bridge.UIManager
    public void invalidate() {
        String str = TAG;
        AbstractC1026a.m3965p(str, "FabricUIManager.invalidate");
        C4660b c4660b = this.mDevToolsReactPerfLogger;
        if (c4660b != null) {
            c4660b.m20496c(FABRIC_PERF_LOGGER);
            ReactMarker.removeFabricListener(this.mDevToolsReactPerfLogger);
        }
        if (this.mDestroyed) {
            ReactSoftExceptionLogger.logSoftException(str, new IllegalStateException("Cannot double-destroy FabricUIManager"));
            return;
        }
        this.mDestroyed = true;
        this.mEventDispatcher.m27493n(this.mBatchEventDispatchedListener);
        this.mEventDispatcher.m27492l();
        this.mReactApplicationContext.unregisterComponentCallbacks(this.mViewManagerRegistry);
        this.mViewManagerRegistry.m21194j();
        this.mReactApplicationContext.removeLifecycleEventListener(this);
        onHostPause();
        FabricUIManagerBinding fabricUIManagerBinding = this.mBinding;
        if (fabricUIManagerBinding != null) {
            fabricUIManagerBinding.unregister();
        }
        this.mBinding = null;
        C4847g0.m21142b();
    }

    @Override // com.facebook.react.bridge.UIManager
    public void markActiveTouchForTag(int i10, int i11) {
        C0614m c0614mM2431e = this.mMountingManager.m2431e(i10);
        if (c0614mM2431e != null) {
            c0614mM2431e.m2469B(i11);
        }
    }

    public long measure(int i10, String str, ReadableMap readableMap, ReadableMap readableMap2, ReadableMap readableMap3, float f10, float f11, float f12, float f13) {
        ReactContext reactContextM2495s;
        if (i10 > 0) {
            C0614m c0614mM2432f = this.mMountingManager.m2432f(i10, "measure");
            if (c0614mM2432f.m2468A()) {
                return 0L;
            }
            reactContextM2495s = c0614mM2432f.m2495s();
            AbstractC6007a.m25538d(reactContextM2495s, "Context in SurfaceMountingManager is null. surfaceId: " + i10);
        } else {
            reactContextM2495s = this.mReactApplicationContext;
        }
        return this.mMountingManager.m2437l(reactContextM2495s, str, readableMap, readableMap2, readableMap3, InterfaceC0602a.m2390d(f10, f11), InterfaceC0602a.m2389c(f10, f11), InterfaceC0602a.m2390d(f12, f13), InterfaceC0602a.m2389c(f12, f13), null);
    }

    public float[] measurePreparedLayout(PreparedLayout preparedLayout, float f10, float f11, float f12, float f13) {
        return C4969o.m21813x(preparedLayout, InterfaceC0602a.m2390d(f10, f11), InterfaceC0602a.m2389c(f10, f11), InterfaceC0602a.m2390d(f12, f13), InterfaceC0602a.m2389c(f12, f13));
    }

    public long measureText(ReadableMapBuffer readableMapBuffer, ReadableMapBuffer readableMapBuffer2, float f10, float f11, float f12, float f13, float[] fArr) {
        NativeModule nativeModuleM21192g = this.mViewManagerRegistry.m21192g("RCTText");
        return C4969o.m21814y(this.mReactApplicationContext.getAssets(), readableMapBuffer, readableMapBuffer2, InterfaceC0602a.m2390d(f10, f11), InterfaceC0602a.m2389c(f10, f11), InterfaceC0602a.m2390d(f12, f13), InterfaceC0602a.m2389c(f12, f13), nativeModuleM21192g instanceof InterfaceC4963i ? (InterfaceC4963i) nativeModuleM21192g : null, fArr);
    }

    public void onAllAnimationsComplete() {
        this.mDriveCxxAnimations = false;
    }

    public void onAnimationStarted() {
        this.mDriveCxxAnimations = true;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        this.mDispatchUIFrameCallback.m20483b();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        this.mDispatchUIFrameCallback.m20484c();
    }

    public void onRequestEventBeat() {
        this.mEventDispatcher.m27491j();
    }

    public PreparedLayout prepareTextLayout(ReadableMapBuffer readableMapBuffer, ReadableMapBuffer readableMapBuffer2, float f10, float f11, float f12, float f13) {
        NativeModule nativeModuleM21192g = this.mViewManagerRegistry.m21192g("RCTText");
        return C4969o.m21804l(this.mReactApplicationContext.getAssets(), readableMapBuffer, readableMapBuffer2, InterfaceC0602a.m2390d(f10, f11), InterfaceC0602a.m2389c(f10, f11), InterfaceC0602a.m2390d(f12, f13), InterfaceC0602a.m2389c(f12, f13), nativeModuleM21192g instanceof InterfaceC4963i ? (InterfaceC4963i) nativeModuleM21192g : null);
    }

    public void prependUIBlock(InterfaceC0516a interfaceC0516a) {
        if (C1219i.m4571c()) {
            getInteropUIBlockListener().m1700b(interfaceC0516a);
        }
    }

    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public void receiveEvent(int i10, String str, WritableMap writableMap) {
        receiveEvent(-1, i10, str, false, writableMap, 2);
    }

    @Override // com.facebook.react.bridge.UIManager
    public void removeUIManagerEventListener(UIManagerListener uIManagerListener) {
        this.mListeners.remove(uIManagerListener);
    }

    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public String resolveCustomDirectEventName(String str) {
        if (str == null) {
            return null;
        }
        if (!str.startsWith("top")) {
            return str;
        }
        return "on" + str.substring(3);
    }

    @Override // com.facebook.react.bridge.UIManager
    public View resolveView(int i10) {
        UiThreadUtil.assertOnUiThread();
        C0614m c0614mM2433g = this.mMountingManager.m2433g(i10);
        if (c0614mM2433g == null || c0614mM2433g.m2468A()) {
            return null;
        }
        return c0614mM2433g.m2498w(i10);
    }

    public PreparedLayout reusePreparedLayoutWithNewReactTags(PreparedLayout preparedLayout, int[] iArr) {
        return new PreparedLayout(preparedLayout.getLayout(), preparedLayout.getMaximumNumberOfLines(), preparedLayout.getVerticalOffset(), iArr, preparedLayout.getTextBreakStrategy(), preparedLayout.getJustificationMode());
    }

    @Override // com.facebook.react.bridge.UIManager
    public void sendAccessibilityEvent(int i10, int i11) {
        this.mMountItemDispatcher.m2411f(C0791h.m3143f(-1, i10, i11));
    }

    public void sendAccessibilityEventFromJS(int i10, int i11, String str) {
        int i12;
        if ("focus".equals(str)) {
            i12 = 8;
        } else if ("windowStateChange".equals(str)) {
            i12 = 32;
        } else if ("click".equals(str)) {
            i12 = 1;
        } else {
            if (!"viewHoverEnter".equals(str)) {
                throw new IllegalArgumentException("sendAccessibilityEventFromJS: invalid eventType " + str);
            }
            i12 = 128;
        }
        this.mMountItemDispatcher.m2411f(C0791h.m3143f(i10, i11, i12));
    }

    void setBinding(FabricUIManagerBinding fabricUIManagerBinding) {
        this.mBinding = fabricUIManagerBinding;
    }

    public void setJSResponder(int i10, int i11, int i12, boolean z10) {
        this.mMountItemDispatcher.m2411f(new C4652c(i10, i11, i12, z10));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.facebook.react.bridge.UIManager
    public <T extends View> int startSurface(T t10, String str, WritableMap writableMap, int i10, int i11) {
        int rootViewTag = ((InterfaceC4811J) t10).getRootViewTag();
        Context context = t10.getContext();
        C4831X c4831x = new C4831X(this.mReactApplicationContext, context, str, rootViewTag);
        if (C1212b.m4554m()) {
            AbstractC1026a.m3953d(TAG, "Starting surface for module: %s and reactTag: %d", str, Integer.valueOf(rootViewTag));
        }
        this.mMountingManager.m2441p(rootViewTag, c4831x, t10);
        Point pointM21053b = UiThreadUtil.isOnUiThread() ? C4824U.m21053b(t10) : new Point(0, 0);
        AbstractC6007a.m25538d(this.mBinding, "Binding in FabricUIManager is null");
        this.mBinding.startSurfaceWithConstraints(rootViewTag, str, (NativeMap) writableMap, InterfaceC0602a.m2387a(i10), InterfaceC0602a.m2388b(i10), InterfaceC0602a.m2387a(i11), InterfaceC0602a.m2388b(i11), pointM21053b.x, pointM21053b.y, C4734a.m20681f().m20690i(context), C4734a.m20681f().m20688d(context));
        return rootViewTag;
    }

    public void stopSurface(SurfaceHandlerBinding surfaceHandlerBinding) {
        if (!surfaceHandlerBinding.m20490e()) {
            ReactSoftExceptionLogger.logSoftException(TAG, new IllegalStateException("Trying to stop surface that hasn't started yet"));
            return;
        }
        this.mMountingManager.m2442q(surfaceHandlerBinding.m20489d());
        AbstractC6007a.m25538d(this.mBinding, "Binding in FabricUIManager is null");
        this.mBinding.stopSurfaceWithSurfaceHandler(surfaceHandlerBinding);
    }

    @Override // com.facebook.react.bridge.UIManager
    public void sweepActiveTouchForTag(int i10, int i11) {
        C0614m c0614mM2431e = this.mMountingManager.m2431e(i10);
        if (c0614mM2431e != null) {
            c0614mM2431e.m2480T(i11);
        }
    }

    @Override // com.facebook.react.bridge.UIManager
    public void synchronouslyUpdateViewOnUIThread(int i10, ReadableMap readableMap) {
        UiThreadUtil.assertOnUiThread();
        int i11 = this.mCurrentSynchronousCommitNumber;
        this.mCurrentSynchronousCommitNumber = i11 + 1;
        C0795l c0795l = new C0795l(i10, readableMap);
        if (!this.mMountingManager.m2435j(i10)) {
            this.mMountItemDispatcher.m2411f(c0795l);
            return;
        }
        ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_UPDATE_UI_MAIN_THREAD_START, null, i11);
        if (C1212b.m4554m()) {
            AbstractC1026a.m3953d(TAG, "SynchronouslyUpdateViewOnUIThread for tag %d: %s", Integer.valueOf(i10), IS_DEVELOPMENT_ENVIRONMENT ? readableMap.toHashMap().toString() : "<hidden>");
        }
        c0795l.execute(this.mMountingManager);
        ReactMarker.logFabricMarker(ReactMarkerConstants.FABRIC_UPDATE_UI_MAIN_THREAD_END, null, i11);
    }

    @Override // com.facebook.react.bridge.UIManager
    public void updateRootLayoutSpecs(int i10, int i11, int i12, int i13, int i14) {
        boolean z10;
        boolean zM20688d;
        if (C1212b.m4554m()) {
            AbstractC1026a.m3952c(TAG, "Updating Root Layout Specs for [%d]", Integer.valueOf(i10));
        }
        C0614m c0614mM2431e = this.mMountingManager.m2431e(i10);
        if (c0614mM2431e == null) {
            ReactSoftExceptionLogger.logSoftException(TAG, new C4866q("Cannot updateRootLayoutSpecs on surfaceId that does not exist: " + i10));
            return;
        }
        C4831X c4831xM2495s = c0614mM2431e.m2495s();
        if (c4831xM2495s != null) {
            boolean zM20690i = C4734a.m20681f().m20690i(c4831xM2495s);
            zM20688d = C4734a.m20681f().m20688d(c4831xM2495s);
            z10 = zM20690i;
        } else {
            z10 = false;
            zM20688d = false;
        }
        AbstractC6007a.m25538d(this.mBinding, "Binding in FabricUIManager is null");
        this.mBinding.setConstraints(i10, InterfaceC0602a.m2387a(i11), InterfaceC0602a.m2388b(i11), InterfaceC0602a.m2387a(i12), InterfaceC0602a.m2388b(i12), i13, i14, z10, zM20688d);
    }

    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public void dispatchCommand(int i10, String str, ReadableArray readableArray) {
        throw new UnsupportedOperationException("dispatchCommand called without surfaceId - Fabric dispatchCommand must be called through Fabric JSI API");
    }

    @Override // com.facebook.react.bridge.UIManager
    @Deprecated
    public void receiveEvent(int i10, int i11, String str, WritableMap writableMap) {
        receiveEvent(i10, i11, str, false, writableMap, 2);
    }

    @Deprecated
    public void dispatchCommand(int i10, int i11, int i12, ReadableArray readableArray) {
        this.mMountItemDispatcher.m2413h(C0791h.m3139b(i10, i11, i12, readableArray));
    }

    @Deprecated
    public void receiveEvent(int i10, int i11, String str, boolean z10, WritableMap writableMap, int i12) {
        receiveEvent(i10, i11, str, z10, writableMap, i12, false, SystemClock.uptimeMillis());
    }

    @Deprecated
    public void receiveEvent(int i10, int i11, String str, boolean z10, WritableMap writableMap, int i12, boolean z11) {
        receiveEvent(i10, i11, str, z10, writableMap, i12, z11, SystemClock.uptimeMillis());
    }

    public void dispatchCommand(int i10, int i11, String str, ReadableArray readableArray) {
        if (C1219i.m4571c()) {
            this.mMountItemDispatcher.m2413h(createDispatchCommandMountItemForInterop(i10, i11, str, readableArray));
        } else {
            this.mMountItemDispatcher.m2413h(C0791h.m3140c(i10, i11, str, readableArray));
        }
    }

    @Override // com.facebook.react.bridge.UIManager
    public void stopSurface(int i10) {
        this.mMountingManager.m2442q(i10);
        AbstractC6007a.m25538d(this.mBinding, "Binding in FabricUIManager is null");
        this.mBinding.stopSurface(i10);
    }

    @Override // p381f4.InterfaceC6474v
    public void receiveEvent(int i10, int i11, String str, boolean z10, WritableMap writableMap, int i12, boolean z11, long j10) {
        if (C9327a.f34962b && i10 == -1) {
            AbstractC1026a.m3953d(TAG, "Emitted event without surfaceId: [%d] %s", Integer.valueOf(i11), str);
        }
        if (this.mDestroyed) {
            AbstractC1026a.m3959j(TAG, "Attempted to receiveEvent after destruction");
            return;
        }
        EventEmitterWrapper eventEmitterWrapperM2430d = this.mMountingManager.m2430d(i10, i11);
        if (eventEmitterWrapperM2430d == null) {
            if (this.mMountingManager.m2435j(i11)) {
                this.mMountingManager.m2429c(i10, i11, str, z10, writableMap, i12, j10);
                return;
            }
            AbstractC1026a.m3965p(TAG, "Unable to invoke event: " + str + " for reactTag: " + i11);
            return;
        }
        if (z11) {
            UiThreadUtil.assertOnUiThread();
            if (this.mSynchronousEvents.add(new C4669i(i10, i11, str))) {
                eventEmitterWrapperM2430d.dispatchEventSynchronously(str, writableMap, j10);
                return;
            }
            return;
        }
        if (z10) {
            eventEmitterWrapperM2430d.dispatchUnique(str, writableMap, j10);
        } else {
            eventEmitterWrapperM2430d.dispatch(str, writableMap, i12, j10);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void startSurface(SurfaceHandlerBinding surfaceHandlerBinding, Context context, View view) {
        int iM20995a;
        if (view instanceof InterfaceC4811J) {
            iM20995a = ((InterfaceC4811J) view).getRootViewTag();
        } else {
            iM20995a = C4812K.m20995a();
        }
        this.mMountingManager.m2441p(iM20995a, new C4831X(this.mReactApplicationContext, context, surfaceHandlerBinding.m20488a(), iM20995a), view);
        AbstractC6007a.m25538d(this.mBinding, "Binding in FabricUIManager is null");
        this.mBinding.startSurfaceWithSurfaceHandler(iM20995a, surfaceHandlerBinding, view != 0);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
    }

    @Override // com.facebook.react.bridge.PerformanceCounter
    public void profileNextBatch() {
    }
}
