package com.facebook.react.animated;

import android.view.ViewGroup;
import androidx.lifecycle.AbstractC3749j;
import com.facebook.fbreact.specs.NativeAnimatedModuleSpec;
import com.facebook.react.animated.NativeAnimatedModule;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableArrayBuilder;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapBuilder;
import com.facebook.react.bridge.ScrollEndedListener;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.UIManagerListener;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.C4713b;
import com.facebook.react.uimanager.AbstractChoreographerFrameCallbackC4860n;
import com.facebook.react.uimanager.C4837b0;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.CommonStatusCodes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p160N3.InterfaceC1700a;
import p462l8.C8206k;
import p524q8.AbstractC8800a;
import p544s3.C8949r;
import p544s3.InterfaceC8934c;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u0000\u009b\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\b\u000e*\u0001t\b\u0007\u0018\u0000 |2\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0005}~\u007f\u0080\u0001B\u000f\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\f\u001a\u00020\u000b2\n\u0010\n\u001a\u00060\tR\u00020\u0000H\u0002¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000e\u001a\u00020\u000b2\n\u0010\n\u001a\u00060\tR\u00020\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\rJ\u001b\u0010\u000f\u001a\u00020\u000b2\n\u0010\n\u001a\u00060\tR\u00020\u0000H\u0002¢\u0006\u0004\b\u000f\u0010\rJ\u000f\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0012\u0010\u0011J\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0017\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0011J\u0017\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u001d\u0010\u0011J\u0017\u0010 \u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b \u0010!J\u0017\u0010\"\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\"\u0010!J\u0017\u0010#\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b#\u0010!J\u0017\u0010$\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0017¢\u0006\u0004\b$\u0010!J\u0017\u0010%\u001a\u00020\u000b2\u0006\u0010\u001f\u001a\u00020\u001eH\u0017¢\u0006\u0004\b%\u0010!J\u000f\u0010&\u001a\u00020\u000bH\u0016¢\u0006\u0004\b&\u0010\u0011J\u000f\u0010'\u001a\u00020\u000bH\u0016¢\u0006\u0004\b'\u0010\u0011J\u000f\u0010(\u001a\u00020\u000bH\u0016¢\u0006\u0004\b(\u0010\u0011J\u000f\u0010)\u001a\u00020\u000bH\u0016¢\u0006\u0004\b)\u0010\u0011J\u001f\u0010.\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b.\u0010/J\u001f\u00100\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020*2\u0006\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b0\u0010/J\u0017\u00101\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b1\u00102J\u0017\u00103\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b3\u00102J\u0017\u00104\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b4\u00102J\u001f\u00106\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020*2\u0006\u00105\u001a\u00020*H\u0016¢\u0006\u0004\b6\u00107J\u001f\u00108\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020*2\u0006\u00105\u001a\u00020*H\u0016¢\u0006\u0004\b8\u00107J\u0017\u00109\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b9\u00102J\u0017\u0010:\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020*H\u0016¢\u0006\u0004\b:\u00102J/\u0010@\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020*2\u0006\u0010<\u001a\u00020*2\u0006\u0010=\u001a\u00020,2\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\b@\u0010AJ\u0017\u0010B\u001a\u00020\u000b2\u0006\u0010;\u001a\u00020*H\u0016¢\u0006\u0004\bB\u00102J\u001f\u0010E\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020*2\u0006\u0010D\u001a\u00020*H\u0016¢\u0006\u0004\bE\u00107J\u001f\u0010F\u001a\u00020\u000b2\u0006\u0010C\u001a\u00020*2\u0006\u0010D\u001a\u00020*H\u0016¢\u0006\u0004\bF\u00107J\u001f\u0010H\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020*2\u0006\u0010G\u001a\u00020*H\u0016¢\u0006\u0004\bH\u00107J\u001f\u0010I\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020*2\u0006\u0010G\u001a\u00020*H\u0016¢\u0006\u0004\bI\u00107J\u0017\u0010J\u001a\u00020\u000b2\u0006\u0010<\u001a\u00020*H\u0016¢\u0006\u0004\bJ\u00102J'\u0010N\u001a\u00020\u000b2\u0006\u0010G\u001a\u00020*2\u0006\u0010L\u001a\u00020K2\u0006\u0010M\u001a\u00020,H\u0016¢\u0006\u0004\bN\u0010OJ'\u0010Q\u001a\u00020\u000b2\u0006\u0010G\u001a\u00020*2\u0006\u0010L\u001a\u00020K2\u0006\u0010P\u001a\u00020*H\u0016¢\u0006\u0004\bQ\u0010RJ\u0017\u0010S\u001a\u00020\u000b2\u0006\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bS\u0010TJ\u0017\u0010V\u001a\u00020\u000b2\u0006\u0010U\u001a\u00020*H\u0016¢\u0006\u0004\bV\u00102J\u001f\u0010Y\u001a\u00020\u000b2\u0006\u0010W\u001a\u00020*2\u0006\u0010X\u001a\u00020>H\u0016¢\u0006\u0004\bY\u0010ZJ\u000f\u0010[\u001a\u00020\u000bH\u0016¢\u0006\u0004\b[\u0010\u0011J\u0017\u0010^\u001a\u00020\u000b2\u0006\u0010]\u001a\u00020\\H\u0016¢\u0006\u0004\b^\u0010_R\u0014\u0010a\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010bR\u0018\u0010d\u001a\u00060cR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bd\u0010eR\u0018\u0010f\u001a\u00060cR\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bf\u0010eR\u001c\u0010i\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010h0g8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010l\u001a\u00020k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u0016\u0010o\u001a\u00020n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bo\u0010pR\u0016\u0010q\u001a\u00020n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010pR\u0016\u0010r\u001a\u00020k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\br\u0010mR\u0016\u0010s\u001a\u00020k8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bs\u0010mR\u0014\u0010u\u001a\u00020t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bu\u0010vR(\u0010w\u001a\u0004\u0018\u00010h2\b\u0010w\u001a\u0004\u0018\u00010h8F@GX\u0086\u000e¢\u0006\f\u001a\u0004\bx\u0010y\"\u0004\bz\u0010{¨\u0006\u0081\u0001"}, m34231d2 = {"Lcom/facebook/react/animated/NativeAnimatedModule;", "Lcom/facebook/fbreact/specs/NativeAnimatedModuleSpec;", "Lcom/facebook/react/bridge/LifecycleEventListener;", "Lcom/facebook/react/bridge/UIManagerListener;", "Lcom/facebook/react/bridge/ScrollEndedListener;", "Lcom/facebook/react/bridge/ReactApplicationContext;", "reactContext", "<init>", "(Lcom/facebook/react/bridge/ReactApplicationContext;)V", "Lcom/facebook/react/animated/NativeAnimatedModule$d;", "operation", "", "addOperation", "(Lcom/facebook/react/animated/NativeAnimatedModule$d;)V", "addUnbatchedOperation", "addPreOperation", "clearFrameCallback", "()V", "enqueueFrameCallback", "", "viewTag", "initializeLifecycleEventListenersForViewTag", "(I)V", "userDrivenScrollEnded", "initialize", "Landroid/view/ViewGroup;", "scrollView", "onScrollEnded", "(Landroid/view/ViewGroup;)V", "onHostResume", "Lcom/facebook/react/bridge/UIManager;", "uiManager", "didScheduleMountItems", "(Lcom/facebook/react/bridge/UIManager;)V", "willMountItems", "didMountItems", "didDispatchMountItems", "willDispatchViewUpdates", "onHostPause", "onHostDestroy", "startOperationBatch", "finishOperationBatch", "", "tagDouble", "Lcom/facebook/react/bridge/ReadableMap;", "config", "createAnimatedNode", "(DLcom/facebook/react/bridge/ReadableMap;)V", "updateAnimatedNodeConfig", "startListeningToAnimatedNodeValue", "(D)V", "stopListeningToAnimatedNodeValue", "dropAnimatedNode", "value", "setAnimatedNodeValue", "(DD)V", "setAnimatedNodeOffset", "flattenAnimatedNodeOffset", "extractAnimatedNodeOffset", "animationIdDouble", "animatedNodeTagDouble", "animationConfig", "Lcom/facebook/react/bridge/Callback;", "endCallback", "startAnimatingNode", "(DDLcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Callback;)V", "stopAnimation", "parentNodeTagDouble", "childNodeTagDouble", "connectAnimatedNodes", "disconnectAnimatedNodes", "viewTagDouble", "connectAnimatedNodeToView", "disconnectAnimatedNodeFromView", "restoreDefaultValues", "", "eventName", "eventMapping", "addAnimatedEventToView", "(DLjava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V", "animatedValueTagDouble", "removeAnimatedEventFromView", "(DLjava/lang/String;D)V", "addListener", "(Ljava/lang/String;)V", "count", "removeListeners", "animatedValueNodeTagDouble", "callback", "getValue", "(DLcom/facebook/react/bridge/Callback;)V", "invalidate", "Lcom/facebook/react/bridge/ReadableArray;", "opsAndArgs", "queueAndExecuteBatchedOperations", "(Lcom/facebook/react/bridge/ReadableArray;)V", "Lcom/facebook/react/modules/core/b;", "reactChoreographer", "Lcom/facebook/react/modules/core/b;", "Lcom/facebook/react/animated/NativeAnimatedModule$c;", "operations", "Lcom/facebook/react/animated/NativeAnimatedModule$c;", "preOperations", "Ljava/util/concurrent/atomic/AtomicReference;", "Ls3/r;", "nodesManagerRef", "Ljava/util/concurrent/atomic/AtomicReference;", "", "batchingControlledByJS", "Z", "", "currentFrameNumber", "J", "currentBatchNumber", "initializedForFabric", "enqueuedAnimationOnFrame", "com/facebook/react/animated/NativeAnimatedModule$g", "animatedFrameCallback", "Lcom/facebook/react/animated/NativeAnimatedModule$g;", "nodesManager", "getNodesManager", "()Ls3/r;", "setNodesManager", "(Ls3/r;)V", "Companion", "a", "d", "c", "b", "ReactAndroid_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
@InterfaceC1700a(name = "NativeAnimatedModule")
public final class NativeAnimatedModule extends NativeAnimatedModuleSpec implements LifecycleEventListener, UIManagerListener, ScrollEndedListener {
    public static final boolean ANIMATED_MODULE_DEBUG = false;
    public static final String NAME = "NativeAnimatedModule";
    private final C4500g animatedFrameCallback;
    private boolean batchingControlledByJS;
    private volatile long currentBatchNumber;
    private volatile long currentFrameNumber;
    private boolean enqueuedAnimationOnFrame;
    private boolean initializedForFabric;
    private final AtomicReference<C8949r> nodesManagerRef;
    private final C4496c operations;
    private final C4496c preOperations;
    private final C4713b reactChoreographer;

    /* JADX INFO: renamed from: com.facebook.react.animated.NativeAnimatedModule$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private enum EnumC4494a {
        OP_CODE_CREATE_ANIMATED_NODE(1),
        OP_CODE_UPDATE_ANIMATED_NODE_CONFIG(2),
        OP_CODE_GET_VALUE(3),
        OP_START_LISTENING_TO_ANIMATED_NODE_VALUE(4),
        OP_STOP_LISTENING_TO_ANIMATED_NODE_VALUE(5),
        OP_CODE_CONNECT_ANIMATED_NODES(6),
        OP_CODE_DISCONNECT_ANIMATED_NODES(7),
        OP_CODE_START_ANIMATING_NODE(8),
        OP_CODE_STOP_ANIMATION(9),
        OP_CODE_SET_ANIMATED_NODE_VALUE(10),
        OP_CODE_SET_ANIMATED_NODE_OFFSET(11),
        OP_CODE_FLATTEN_ANIMATED_NODE_OFFSET(12),
        OP_CODE_EXTRACT_ANIMATED_NODE_OFFSET(13),
        OP_CODE_CONNECT_ANIMATED_NODE_TO_VIEW(14),
        OP_CODE_DISCONNECT_ANIMATED_NODE_FROM_VIEW(15),
        OP_CODE_RESTORE_DEFAULT_VALUES(16),
        OP_CODE_DROP_ANIMATED_NODE(17),
        OP_CODE_ADD_ANIMATED_EVENT_TO_VIEW(18),
        OP_CODE_REMOVE_ANIMATED_EVENT_FROM_VIEW(19),
        OP_CODE_ADD_LISTENER(20),
        OP_CODE_REMOVE_LISTENERS(21);


        /* JADX INFO: renamed from: E */
        private static final /* synthetic */ EnumEntries f18284E = AbstractC8800a.m37687a(m20112a());

        /* JADX INFO: renamed from: a */
        public static final a f18285a = new a(null);

        /* JADX INFO: renamed from: b */
        private static EnumC4494a[] f18286b;

        /* JADX INFO: renamed from: com.facebook.react.animated.NativeAnimatedModule$a$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final EnumC4494a m20115a(int i10) {
                EnumC4494a[] enumC4494aArrValues = EnumC4494a.f18286b;
                if (enumC4494aArrValues == null) {
                    enumC4494aArrValues = EnumC4494a.values();
                }
                if (EnumC4494a.f18286b == null) {
                    EnumC4494a.f18286b = enumC4494aArrValues;
                }
                return enumC4494aArrValues[i10 - 1];
            }

            private a() {
            }
        }

        EnumC4494a(int i10) {
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.animated.NativeAnimatedModule$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class C4496c {

        /* JADX INFO: renamed from: a */
        private final Queue f18305a = new ConcurrentLinkedQueue();

        /* JADX INFO: renamed from: b */
        private AbstractC4497d f18306b;

        public C4496c() {
        }

        /* JADX INFO: renamed from: a */
        public final void m20116a(AbstractC4497d operation) {
            Intrinsics.checkNotNullParameter(operation, "operation");
            this.f18305a.add(operation);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x002a  */
        /* JADX WARN: Code duplicated, block: B:19:0x0035 A[LOOP:0: B:6:0x000d->B:19:0x0035, LOOP_END] */
        /* JADX WARN: Code duplicated, block: B:20:0x0032 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:22:0x0029 A[SYNTHETIC] */
        /* JADX INFO: renamed from: b */
        public final List m20117b(long j10) {
            AbstractC4497d abstractC4497d;
            if (m20119d()) {
                return null;
            }
            ArrayList arrayList = new ArrayList();
            while (true) {
                AbstractC4497d abstractC4497d2 = this.f18306b;
                if (abstractC4497d2 == null) {
                    abstractC4497d = (AbstractC4497d) this.f18305a.poll();
                    if (abstractC4497d == null) {
                        if (abstractC4497d.m20121b() > j10) {
                            this.f18306b = abstractC4497d;
                            return arrayList;
                        }
                        arrayList.add(abstractC4497d);
                    }
                } else if (abstractC4497d2.m20121b() <= j10) {
                    arrayList.add(abstractC4497d2);
                    this.f18306b = null;
                    abstractC4497d = (AbstractC4497d) this.f18305a.poll();
                    if (abstractC4497d == null) {
                        if (abstractC4497d.m20121b() > j10) {
                            this.f18306b = abstractC4497d;
                            return arrayList;
                        }
                        arrayList.add(abstractC4497d);
                    }
                }
                return arrayList;
            }
        }

        /* JADX INFO: renamed from: c */
        public final void m20118c(long j10, C8949r c8949r) {
            List<AbstractC4497d> listM20117b = m20117b(j10);
            if (listM20117b != null) {
                for (AbstractC4497d abstractC4497d : listM20117b) {
                    if (c8949r == null) {
                        throw new IllegalStateException("Required value was null.");
                    }
                    abstractC4497d.mo20120a(c8949r);
                }
            }
        }

        /* JADX INFO: renamed from: d */
        public final boolean m20119d() {
            return this.f18305a.isEmpty() && this.f18306b == null;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.animated.NativeAnimatedModule$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private abstract class AbstractC4497d {

        /* JADX INFO: renamed from: a */
        private long f18308a = -1;

        public AbstractC4497d() {
        }

        /* JADX INFO: renamed from: a */
        public abstract void mo20120a(C8949r c8949r);

        /* JADX INFO: renamed from: b */
        public final long m20121b() {
            return this.f18308a;
        }

        /* JADX INFO: renamed from: c */
        public final void m20122c(long j10) {
            this.f18308a = j10;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.animated.NativeAnimatedModule$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class C4498e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f18310a;

        static {
            int[] iArr = new int[EnumC4494a.values().length];
            try {
                iArr[EnumC4494a.OP_CODE_GET_VALUE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4494a.OP_START_LISTENING_TO_ANIMATED_NODE_VALUE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC4494a.OP_STOP_LISTENING_TO_ANIMATED_NODE_VALUE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC4494a.OP_CODE_STOP_ANIMATION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC4494a.OP_CODE_FLATTEN_ANIMATED_NODE_OFFSET.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC4494a.OP_CODE_EXTRACT_ANIMATED_NODE_OFFSET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC4494a.OP_CODE_RESTORE_DEFAULT_VALUES.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[EnumC4494a.OP_CODE_DROP_ANIMATED_NODE.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[EnumC4494a.OP_CODE_ADD_LISTENER.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[EnumC4494a.OP_CODE_REMOVE_LISTENERS.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[EnumC4494a.OP_CODE_CREATE_ANIMATED_NODE.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[EnumC4494a.OP_CODE_UPDATE_ANIMATED_NODE_CONFIG.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[EnumC4494a.OP_CODE_CONNECT_ANIMATED_NODES.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[EnumC4494a.OP_CODE_DISCONNECT_ANIMATED_NODES.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[EnumC4494a.OP_CODE_SET_ANIMATED_NODE_VALUE.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[EnumC4494a.OP_CODE_SET_ANIMATED_NODE_OFFSET.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[EnumC4494a.OP_CODE_DISCONNECT_ANIMATED_NODE_FROM_VIEW.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[EnumC4494a.OP_CODE_START_ANIMATING_NODE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[EnumC4494a.OP_CODE_REMOVE_ANIMATED_EVENT_FROM_VIEW.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[EnumC4494a.OP_CODE_CONNECT_ANIMATED_NODE_TO_VIEW.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[EnumC4494a.OP_CODE_ADD_ANIMATED_EVENT_TO_VIEW.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            f18310a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.animated.NativeAnimatedModule$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4499f extends AbstractC4497d {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f18311c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ String f18312d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ ReadableMap f18313e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4499f(NativeAnimatedModule nativeAnimatedModule, int i10, String str, ReadableMap readableMap) {
            super();
            this.f18311c = i10;
            this.f18312d = str;
            this.f18313e = readableMap;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.AbstractC4497d
        /* JADX INFO: renamed from: a */
        public void mo20120a(C8949r animatedNodesManager) {
            Intrinsics.checkNotNullParameter(animatedNodesManager, "animatedNodesManager");
            animatedNodesManager.m38249c(this.f18311c, this.f18312d, this.f18313e);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.animated.NativeAnimatedModule$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4500g extends AbstractChoreographerFrameCallbackC4860n {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ NativeAnimatedModule f18314b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4500g(ReactApplicationContext reactApplicationContext, NativeAnimatedModule nativeAnimatedModule) {
            super(reactApplicationContext);
            this.f18314b = nativeAnimatedModule;
        }

        @Override // com.facebook.react.uimanager.AbstractChoreographerFrameCallbackC4860n
        /* JADX INFO: renamed from: a */
        protected void mo20123a(long j10) {
            try {
                this.f18314b.enqueuedAnimationOnFrame = false;
                C8949r nodesManager = this.f18314b.getNodesManager();
                if (nodesManager == null) {
                    return;
                }
                if (nodesManager.m38261p()) {
                    nodesManager.m38265v(j10);
                }
                this.f18314b.enqueueFrameCallback();
            } catch (Exception e10) {
                throw new RuntimeException(e10);
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.animated.NativeAnimatedModule$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4501h extends AbstractC4497d {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f18315c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ int f18316d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4501h(NativeAnimatedModule nativeAnimatedModule, int i10, int i11) {
            super();
            this.f18315c = i10;
            this.f18316d = i11;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.AbstractC4497d
        /* JADX INFO: renamed from: a */
        public void mo20120a(C8949r animatedNodesManager) {
            Intrinsics.checkNotNullParameter(animatedNodesManager, "animatedNodesManager");
            animatedNodesManager.m38250d(this.f18315c, this.f18316d);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.animated.NativeAnimatedModule$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4502i extends AbstractC4497d {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f18317c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ int f18318d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4502i(NativeAnimatedModule nativeAnimatedModule, int i10, int i11) {
            super();
            this.f18317c = i10;
            this.f18318d = i11;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.AbstractC4497d
        /* JADX INFO: renamed from: a */
        public void mo20120a(C8949r animatedNodesManager) {
            Intrinsics.checkNotNullParameter(animatedNodesManager, "animatedNodesManager");
            animatedNodesManager.m38251e(this.f18317c, this.f18318d);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.animated.NativeAnimatedModule$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4503j extends AbstractC4497d {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f18319c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ ReadableMap f18320d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4503j(NativeAnimatedModule nativeAnimatedModule, int i10, ReadableMap readableMap) {
            super();
            this.f18319c = i10;
            this.f18320d = readableMap;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.AbstractC4497d
        /* JADX INFO: renamed from: a */
        public void mo20120a(C8949r animatedNodesManager) {
            Intrinsics.checkNotNullParameter(animatedNodesManager, "animatedNodesManager");
            animatedNodesManager.m38252f(this.f18319c, this.f18320d);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.animated.NativeAnimatedModule$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4504k extends AbstractC4497d {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f18321c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ int f18322d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4504k(NativeAnimatedModule nativeAnimatedModule, int i10, int i11) {
            super();
            this.f18321c = i10;
            this.f18322d = i11;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.AbstractC4497d
        /* JADX INFO: renamed from: a */
        public void mo20120a(C8949r animatedNodesManager) {
            Intrinsics.checkNotNullParameter(animatedNodesManager, "animatedNodesManager");
            animatedNodesManager.m38253g(this.f18321c, this.f18322d);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.animated.NativeAnimatedModule$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4505l extends AbstractC4497d {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f18323c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ int f18324d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4505l(NativeAnimatedModule nativeAnimatedModule, int i10, int i11) {
            super();
            this.f18323c = i10;
            this.f18324d = i11;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.AbstractC4497d
        /* JADX INFO: renamed from: a */
        public void mo20120a(C8949r animatedNodesManager) {
            Intrinsics.checkNotNullParameter(animatedNodesManager, "animatedNodesManager");
            animatedNodesManager.m38254h(this.f18323c, this.f18324d);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.animated.NativeAnimatedModule$m */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4506m extends AbstractC4497d {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f18325c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4506m(NativeAnimatedModule nativeAnimatedModule, int i10) {
            super();
            this.f18325c = i10;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.AbstractC4497d
        /* JADX INFO: renamed from: a */
        public void mo20120a(C8949r animatedNodesManager) {
            Intrinsics.checkNotNullParameter(animatedNodesManager, "animatedNodesManager");
            animatedNodesManager.m38255i(this.f18325c);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.animated.NativeAnimatedModule$n */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4507n extends AbstractC4497d {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f18326c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4507n(NativeAnimatedModule nativeAnimatedModule, int i10) {
            super();
            this.f18326c = i10;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.AbstractC4497d
        /* JADX INFO: renamed from: a */
        public void mo20120a(C8949r animatedNodesManager) {
            Intrinsics.checkNotNullParameter(animatedNodesManager, "animatedNodesManager");
            animatedNodesManager.m38256j(this.f18326c);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.animated.NativeAnimatedModule$o */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4508o extends AbstractC4497d {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f18327c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4508o(NativeAnimatedModule nativeAnimatedModule, int i10) {
            super();
            this.f18327c = i10;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.AbstractC4497d
        /* JADX INFO: renamed from: a */
        public void mo20120a(C8949r animatedNodesManager) {
            Intrinsics.checkNotNullParameter(animatedNodesManager, "animatedNodesManager");
            animatedNodesManager.m38257k(this.f18327c);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.animated.NativeAnimatedModule$p */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4509p extends AbstractC4497d {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f18328c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Callback f18329d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4509p(NativeAnimatedModule nativeAnimatedModule, int i10, Callback callback) {
            super();
            this.f18328c = i10;
            this.f18329d = callback;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.AbstractC4497d
        /* JADX INFO: renamed from: a */
        public void mo20120a(C8949r animatedNodesManager) {
            Intrinsics.checkNotNullParameter(animatedNodesManager, "animatedNodesManager");
            animatedNodesManager.m38260n(this.f18328c, this.f18329d);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.animated.NativeAnimatedModule$q */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4510q extends AbstractC4497d {

        /* JADX INFO: renamed from: d */
        final /* synthetic */ int f18331d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ ReadableArray f18332e;

        /* JADX INFO: renamed from: com.facebook.react.animated.NativeAnimatedModule$q$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f18333a;

            static {
                int[] iArr = new int[EnumC4494a.values().length];
                try {
                    iArr[EnumC4494a.OP_CODE_CREATE_ANIMATED_NODE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC4494a.OP_CODE_UPDATE_ANIMATED_NODE_CONFIG.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC4494a.OP_CODE_GET_VALUE.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC4494a.OP_START_LISTENING_TO_ANIMATED_NODE_VALUE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[EnumC4494a.OP_STOP_LISTENING_TO_ANIMATED_NODE_VALUE.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[EnumC4494a.OP_CODE_CONNECT_ANIMATED_NODES.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[EnumC4494a.OP_CODE_DISCONNECT_ANIMATED_NODES.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[EnumC4494a.OP_CODE_START_ANIMATING_NODE.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[EnumC4494a.OP_CODE_STOP_ANIMATION.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[EnumC4494a.OP_CODE_SET_ANIMATED_NODE_VALUE.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[EnumC4494a.OP_CODE_SET_ANIMATED_NODE_OFFSET.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[EnumC4494a.OP_CODE_FLATTEN_ANIMATED_NODE_OFFSET.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[EnumC4494a.OP_CODE_EXTRACT_ANIMATED_NODE_OFFSET.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[EnumC4494a.OP_CODE_CONNECT_ANIMATED_NODE_TO_VIEW.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr[EnumC4494a.OP_CODE_DISCONNECT_ANIMATED_NODE_FROM_VIEW.ordinal()] = 15;
                } catch (NoSuchFieldError unused15) {
                }
                try {
                    iArr[EnumC4494a.OP_CODE_RESTORE_DEFAULT_VALUES.ordinal()] = 16;
                } catch (NoSuchFieldError unused16) {
                }
                try {
                    iArr[EnumC4494a.OP_CODE_DROP_ANIMATED_NODE.ordinal()] = 17;
                } catch (NoSuchFieldError unused17) {
                }
                try {
                    iArr[EnumC4494a.OP_CODE_ADD_ANIMATED_EVENT_TO_VIEW.ordinal()] = 18;
                } catch (NoSuchFieldError unused18) {
                }
                try {
                    iArr[EnumC4494a.OP_CODE_REMOVE_ANIMATED_EVENT_FROM_VIEW.ordinal()] = 19;
                } catch (NoSuchFieldError unused19) {
                }
                try {
                    iArr[EnumC4494a.OP_CODE_ADD_LISTENER.ordinal()] = 20;
                } catch (NoSuchFieldError unused20) {
                }
                try {
                    iArr[EnumC4494a.OP_CODE_REMOVE_LISTENERS.ordinal()] = 21;
                } catch (NoSuchFieldError unused21) {
                }
                f18333a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4510q(int i10, ReadableArray readableArray) {
            super();
            this.f18331d = i10;
            this.f18332e = readableArray;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public static final void m20125e(NativeAnimatedModule nativeAnimatedModule, int i10, double d10, double d11) {
            WritableMap writableMapCreateMap = Arguments.createMap();
            ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
            readableMapBuilder.put("tag", i10);
            readableMapBuilder.put("value", d10);
            readableMapBuilder.put("offset", d11);
            ReactApplicationContext reactApplicationContextIfActiveOrWarn = nativeAnimatedModule.getReactApplicationContextIfActiveOrWarn();
            if (reactApplicationContextIfActiveOrWarn != null) {
                reactApplicationContextIfActiveOrWarn.emitDeviceEvent("onAnimatedValueUpdate", writableMapCreateMap);
            }
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.AbstractC4497d
        /* JADX INFO: renamed from: a */
        public void mo20120a(C8949r animatedNodesManager) {
            Intrinsics.checkNotNullParameter(animatedNodesManager, "animatedNodesManager");
            NativeAnimatedModule.this.getReactApplicationContextIfActiveOrWarn();
            int i10 = 0;
            while (i10 < this.f18331d) {
                int i11 = i10 + 1;
                switch (a.f18333a[EnumC4494a.f18285a.m20115a(this.f18332e.getInt(i10)).ordinal()]) {
                    case 1:
                        int i12 = i10 + 2;
                        int i13 = this.f18332e.getInt(i11);
                        i10 += 3;
                        ReadableMap map = this.f18332e.getMap(i12);
                        if (map == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        animatedNodesManager.m38252f(i13, map);
                        break;
                        break;
                    case 2:
                        int i14 = i10 + 2;
                        int i15 = this.f18332e.getInt(i11);
                        i10 += 3;
                        ReadableMap map2 = this.f18332e.getMap(i14);
                        if (map2 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        animatedNodesManager.m38248D(i15, map2);
                        break;
                        break;
                    case 3:
                        i10 += 2;
                        animatedNodesManager.m38260n(this.f18332e.getInt(i11), null);
                        break;
                    case 4:
                        i10 += 2;
                        final int i16 = this.f18332e.getInt(i11);
                        final NativeAnimatedModule nativeAnimatedModule = NativeAnimatedModule.this;
                        animatedNodesManager.m38269z(i16, new InterfaceC8934c() { // from class: s3.p
                            @Override // p544s3.InterfaceC8934c
                            /* JADX INFO: renamed from: a */
                            public final void mo38216a(double d10, double d11) {
                                NativeAnimatedModule.C4510q.m20125e(nativeAnimatedModule, i16, d10, d11);
                            }
                        });
                        break;
                    case 5:
                        i10 += 2;
                        animatedNodesManager.m38247C(this.f18332e.getInt(i11));
                        break;
                    case 6:
                        int i17 = i10 + 2;
                        i10 += 3;
                        animatedNodesManager.m38251e(this.f18332e.getInt(i11), this.f18332e.getInt(i17));
                        break;
                    case 7:
                        int i18 = i10 + 2;
                        i10 += 3;
                        animatedNodesManager.m38254h(this.f18332e.getInt(i11), this.f18332e.getInt(i18));
                        break;
                    case 8:
                        int i19 = this.f18332e.getInt(i11);
                        int i20 = i10 + 3;
                        int i21 = this.f18332e.getInt(i10 + 2);
                        i10 += 4;
                        ReadableMap map3 = this.f18332e.getMap(i20);
                        if (map3 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        animatedNodesManager.m38268y(i19, i21, map3, null);
                        break;
                        break;
                    case 9:
                        i10 += 2;
                        animatedNodesManager.m38246A(this.f18332e.getInt(i11));
                        break;
                    case 10:
                        int i22 = i10 + 2;
                        i10 += 3;
                        animatedNodesManager.m38267x(this.f18332e.getInt(i11), this.f18332e.getDouble(i22));
                        break;
                    case 11:
                        int i23 = i10 + 2;
                        i10 += 3;
                        animatedNodesManager.m38266w(this.f18332e.getInt(i11), this.f18332e.getDouble(i23));
                        break;
                    case 12:
                        i10 += 2;
                        animatedNodesManager.m38257k(this.f18332e.getInt(i11));
                        break;
                    case 13:
                        i10 += 2;
                        animatedNodesManager.m38256j(this.f18332e.getInt(i11));
                        break;
                    case 14:
                        int i24 = i10 + 2;
                        i10 += 3;
                        animatedNodesManager.m38250d(this.f18332e.getInt(i11), this.f18332e.getInt(i24));
                        break;
                    case 15:
                        int i25 = i10 + 2;
                        i10 += 3;
                        animatedNodesManager.m38253g(this.f18332e.getInt(i11), this.f18332e.getInt(i25));
                        break;
                    case 16:
                        i10 += 2;
                        animatedNodesManager.m38264u(this.f18332e.getInt(i11));
                        break;
                    case 17:
                        i10 += 2;
                        animatedNodesManager.m38255i(this.f18332e.getInt(i11));
                        break;
                    case ConnectionResult.SERVICE_UPDATING /* 18 */:
                        int i26 = this.f18332e.getInt(i11);
                        int i27 = i10 + 3;
                        String string = this.f18332e.getString(i10 + 2);
                        if (string == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        i10 += 4;
                        ReadableMap map4 = this.f18332e.getMap(i27);
                        if (map4 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        animatedNodesManager.m38249c(i26, string, map4);
                        break;
                        break;
                    case 19:
                        int i28 = this.f18332e.getInt(i11);
                        int i29 = i10 + 3;
                        String string2 = this.f18332e.getString(i10 + 2);
                        if (string2 == null) {
                            throw new IllegalStateException("Required value was null.");
                        }
                        i10 += 4;
                        animatedNodesManager.m38263t(i28, string2, this.f18332e.getInt(i29));
                        break;
                        break;
                    case 20:
                    case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                        i10 += 2;
                        break;
                    default:
                        throw new C8206k();
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.animated.NativeAnimatedModule$r */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4511r extends AbstractC4497d {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f18334c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ String f18335d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ int f18336e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4511r(NativeAnimatedModule nativeAnimatedModule, int i10, String str, int i11) {
            super();
            this.f18334c = i10;
            this.f18335d = str;
            this.f18336e = i11;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.AbstractC4497d
        /* JADX INFO: renamed from: a */
        public void mo20120a(C8949r animatedNodesManager) {
            Intrinsics.checkNotNullParameter(animatedNodesManager, "animatedNodesManager");
            animatedNodesManager.m38263t(this.f18334c, this.f18335d, this.f18336e);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.animated.NativeAnimatedModule$s */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4512s extends AbstractC4497d {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f18337c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4512s(NativeAnimatedModule nativeAnimatedModule, int i10) {
            super();
            this.f18337c = i10;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.AbstractC4497d
        /* JADX INFO: renamed from: a */
        public void mo20120a(C8949r animatedNodesManager) {
            Intrinsics.checkNotNullParameter(animatedNodesManager, "animatedNodesManager");
            animatedNodesManager.m38264u(this.f18337c);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.animated.NativeAnimatedModule$t */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4513t extends AbstractC4497d {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f18338c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ double f18339d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4513t(NativeAnimatedModule nativeAnimatedModule, int i10, double d10) {
            super();
            this.f18338c = i10;
            this.f18339d = d10;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.AbstractC4497d
        /* JADX INFO: renamed from: a */
        public void mo20120a(C8949r animatedNodesManager) {
            Intrinsics.checkNotNullParameter(animatedNodesManager, "animatedNodesManager");
            animatedNodesManager.m38266w(this.f18338c, this.f18339d);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.animated.NativeAnimatedModule$u */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4514u extends AbstractC4497d {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f18340c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ double f18341d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4514u(NativeAnimatedModule nativeAnimatedModule, int i10, double d10) {
            super();
            this.f18340c = i10;
            this.f18341d = d10;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.AbstractC4497d
        /* JADX INFO: renamed from: a */
        public void mo20120a(C8949r animatedNodesManager) {
            Intrinsics.checkNotNullParameter(animatedNodesManager, "animatedNodesManager");
            animatedNodesManager.m38267x(this.f18340c, this.f18341d);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.animated.NativeAnimatedModule$v */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4515v extends AbstractC4497d {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f18342c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ int f18343d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ ReadableMap f18344e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ Callback f18345f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4515v(NativeAnimatedModule nativeAnimatedModule, int i10, int i11, ReadableMap readableMap, Callback callback) {
            super();
            this.f18342c = i10;
            this.f18343d = i11;
            this.f18344e = readableMap;
            this.f18345f = callback;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.AbstractC4497d
        /* JADX INFO: renamed from: a */
        public void mo20120a(C8949r animatedNodesManager) {
            Intrinsics.checkNotNullParameter(animatedNodesManager, "animatedNodesManager");
            animatedNodesManager.m38268y(this.f18342c, this.f18343d, this.f18344e, this.f18345f);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.animated.NativeAnimatedModule$w */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4516w extends AbstractC4497d {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f18346c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ InterfaceC8934c f18347d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4516w(NativeAnimatedModule nativeAnimatedModule, int i10, InterfaceC8934c interfaceC8934c) {
            super();
            this.f18346c = i10;
            this.f18347d = interfaceC8934c;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.AbstractC4497d
        /* JADX INFO: renamed from: a */
        public void mo20120a(C8949r animatedNodesManager) {
            Intrinsics.checkNotNullParameter(animatedNodesManager, "animatedNodesManager");
            animatedNodesManager.m38269z(this.f18346c, this.f18347d);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.animated.NativeAnimatedModule$x */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4517x extends AbstractC4497d {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f18348c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4517x(NativeAnimatedModule nativeAnimatedModule, int i10) {
            super();
            this.f18348c = i10;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.AbstractC4497d
        /* JADX INFO: renamed from: a */
        public void mo20120a(C8949r animatedNodesManager) {
            Intrinsics.checkNotNullParameter(animatedNodesManager, "animatedNodesManager");
            animatedNodesManager.m38246A(this.f18348c);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.animated.NativeAnimatedModule$y */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4518y extends AbstractC4497d {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f18349c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4518y(NativeAnimatedModule nativeAnimatedModule, int i10) {
            super();
            this.f18349c = i10;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.AbstractC4497d
        /* JADX INFO: renamed from: a */
        public void mo20120a(C8949r animatedNodesManager) {
            Intrinsics.checkNotNullParameter(animatedNodesManager, "animatedNodesManager");
            animatedNodesManager.m38247C(this.f18349c);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.animated.NativeAnimatedModule$z */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4519z extends AbstractC4497d {

        /* JADX INFO: renamed from: c */
        final /* synthetic */ int f18350c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ ReadableMap f18351d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C4519z(NativeAnimatedModule nativeAnimatedModule, int i10, ReadableMap readableMap) {
            super();
            this.f18350c = i10;
            this.f18351d = readableMap;
        }

        @Override // com.facebook.react.animated.NativeAnimatedModule.AbstractC4497d
        /* JADX INFO: renamed from: a */
        public void mo20120a(C8949r animatedNodesManager) {
            Intrinsics.checkNotNullParameter(animatedNodesManager, "animatedNodesManager");
            animatedNodesManager.m38248D(this.f18350c, this.f18351d);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAnimatedModule(ReactApplicationContext reactContext) {
        super(reactContext);
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        this.reactChoreographer = C4713b.f18865f.m20639a();
        this.operations = new C4496c();
        this.preOperations = new C4496c();
        this.nodesManagerRef = new AtomicReference<>();
        this.animatedFrameCallback = new C4500g(reactContext, this);
    }

    private final void addOperation(AbstractC4497d operation) {
        operation.m20122c(this.currentBatchNumber);
        this.operations.m20116a(operation);
    }

    private final void addPreOperation(AbstractC4497d operation) {
        operation.m20122c(this.currentBatchNumber);
        this.preOperations.m20116a(operation);
    }

    private final void addUnbatchedOperation(AbstractC4497d operation) {
        operation.m20122c(-1L);
        this.operations.m20116a(operation);
    }

    private final void clearFrameCallback() {
        this.reactChoreographer.m20635n(C4713b.a.NATIVE_ANIMATED_MODULE, this.animatedFrameCallback);
        this.enqueuedAnimationOnFrame = false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void enqueueFrameCallback() {
        if (this.enqueuedAnimationOnFrame) {
            return;
        }
        this.reactChoreographer.m20634k(C4713b.a.NATIVE_ANIMATED_MODULE, this.animatedFrameCallback);
        this.enqueuedAnimationOnFrame = true;
    }

    private final void initializeLifecycleEventListenersForViewTag(int viewTag) {
        ReactApplicationContext reactApplicationContextIfActiveOrWarn;
        UIManager uIManagerM21114g;
        C8949r nodesManager = getNodesManager();
        if (nodesManager != null) {
            nodesManager.m38262q(2);
        } else {
            ReactSoftExceptionLogger.logSoftException("NativeAnimatedModule", new RuntimeException("initializeLifecycleEventListenersForViewTag could not get NativeAnimatedNodesManager"));
        }
        if (this.initializedForFabric || (reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn()) == null || (uIManagerM21114g = C4837b0.m21114g(reactApplicationContextIfActiveOrWarn, 2)) == null) {
            return;
        }
        uIManagerM21114g.addUIManagerEventListener(this);
        this.initializedForFabric = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void startListeningToAnimatedNodeValue$lambda$4(NativeAnimatedModule nativeAnimatedModule, int i10, double d10, double d11) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        ReadableMapBuilder readableMapBuilder = new ReadableMapBuilder(writableMapCreateMap);
        readableMapBuilder.put("tag", i10);
        readableMapBuilder.put("value", d10);
        readableMapBuilder.put("offset", d11);
        ReactApplicationContext reactApplicationContextIfActiveOrWarn = nativeAnimatedModule.getReactApplicationContextIfActiveOrWarn();
        if (reactApplicationContextIfActiveOrWarn != null) {
            reactApplicationContextIfActiveOrWarn.emitDeviceEvent("onAnimatedValueUpdate", writableMapCreateMap);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit userDrivenScrollEnded$lambda$2$lambda$1(Set set, ReadableArrayBuilder putArray) {
        Intrinsics.checkNotNullParameter(putArray, "$this$putArray");
        Iterator it = set.iterator();
        while (it.hasNext()) {
            putArray.add(((Number) it.next()).intValue());
        }
        return Unit.f30640a;
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void addAnimatedEventToView(double viewTagDouble, String eventName, ReadableMap eventMapping) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(eventMapping, "eventMapping");
        int i10 = (int) viewTagDouble;
        initializeLifecycleEventListenersForViewTag(i10);
        addOperation(new C4499f(this, i10, eventName, eventMapping));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void addListener(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void connectAnimatedNodeToView(double animatedNodeTagDouble, double viewTagDouble) {
        int i10 = (int) viewTagDouble;
        initializeLifecycleEventListenersForViewTag(i10);
        addOperation(new C4501h(this, (int) animatedNodeTagDouble, i10));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void connectAnimatedNodes(double parentNodeTagDouble, double childNodeTagDouble) {
        addOperation(new C4502i(this, (int) parentNodeTagDouble, (int) childNodeTagDouble));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void createAnimatedNode(double tagDouble, ReadableMap config) {
        Intrinsics.checkNotNullParameter(config, "config");
        addOperation(new C4503j(this, (int) tagDouble, config));
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didDispatchMountItems(UIManager uiManager) {
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        long j10 = this.currentBatchNumber - 1;
        if (!this.batchingControlledByJS) {
            this.currentFrameNumber++;
            if (this.currentFrameNumber - this.currentBatchNumber > 2) {
                this.currentBatchNumber = this.currentFrameNumber;
                j10 = this.currentBatchNumber;
            }
        }
        this.preOperations.m20118c(j10, getNodesManager());
        this.operations.m20118c(j10, getNodesManager());
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didMountItems(UIManager uiManager) {
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void didScheduleMountItems(UIManager uiManager) {
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        this.currentFrameNumber++;
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void disconnectAnimatedNodeFromView(double animatedNodeTagDouble, double viewTagDouble) {
        addOperation(new C4504k(this, (int) animatedNodeTagDouble, (int) viewTagDouble));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void disconnectAnimatedNodes(double parentNodeTagDouble, double childNodeTagDouble) {
        addOperation(new C4505l(this, (int) parentNodeTagDouble, (int) childNodeTagDouble));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void dropAnimatedNode(double tagDouble) {
        addOperation(new C4506m(this, (int) tagDouble));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void extractAnimatedNodeOffset(double tagDouble) {
        addOperation(new C4507n(this, (int) tagDouble));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void finishOperationBatch() {
        this.batchingControlledByJS = false;
        this.currentBatchNumber++;
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void flattenAnimatedNodeOffset(double tagDouble) {
        addOperation(new C4508o(this, (int) tagDouble));
    }

    public final C8949r getNodesManager() {
        ReactApplicationContext reactApplicationContextIfActiveOrWarn;
        if (this.nodesManagerRef.get() == null && (reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn()) != null) {
            AbstractC3749j.m16272a(this.nodesManagerRef, null, new C8949r(reactApplicationContextIfActiveOrWarn));
        }
        return this.nodesManagerRef.get();
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void getValue(double animatedValueNodeTagDouble, Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        addOperation(new C4509p(this, (int) animatedValueNodeTagDouble, callback));
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void initialize() {
        super.initialize();
        getReactApplicationContext().addLifecycleEventListener(this);
        getReactApplicationContext().getScrollEndedListeners().addListener(this);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule, com.facebook.react.turbomodule.core.interfaces.TurboModule
    public void invalidate() {
        super.invalidate();
        getReactApplicationContext().getScrollEndedListeners().removeListener(this);
        getReactApplicationContext().removeLifecycleEventListener(this);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        clearFrameCallback();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        clearFrameCallback();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        enqueueFrameCallback();
    }

    @Override // com.facebook.react.bridge.ScrollEndedListener
    public void onScrollEnded(ViewGroup scrollView) {
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        userDrivenScrollEnded(scrollView.getId());
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void queueAndExecuteBatchedOperations(ReadableArray opsAndArgs) {
        Intrinsics.checkNotNullParameter(opsAndArgs, "opsAndArgs");
        int size = opsAndArgs.size();
        int i10 = 0;
        while (i10 < size) {
            int i11 = i10 + 1;
            switch (C4498e.f18310a[EnumC4494a.f18285a.m20115a(opsAndArgs.getInt(i10)).ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                    i10 += 2;
                    continue;
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                case 16:
                case 17:
                    i10 += 3;
                    continue;
                case ConnectionResult.SERVICE_UPDATING /* 18 */:
                case 19:
                    break;
                case 20:
                    int i12 = i10 + 2;
                    i10 += 3;
                    initializeLifecycleEventListenersForViewTag(opsAndArgs.getInt(i12));
                    continue;
                case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                    initializeLifecycleEventListenersForViewTag(opsAndArgs.getInt(i11));
                    break;
                default:
                    throw new C8206k();
            }
            i10 += 4;
        }
        startOperationBatch();
        addUnbatchedOperation(new C4510q(size, opsAndArgs));
        finishOperationBatch();
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void removeAnimatedEventFromView(double viewTagDouble, String eventName, double animatedValueTagDouble) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        addOperation(new C4511r(this, (int) viewTagDouble, eventName, (int) animatedValueTagDouble));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void restoreDefaultValues(double animatedNodeTagDouble) {
        addPreOperation(new C4512s(this, (int) animatedNodeTagDouble));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void setAnimatedNodeOffset(double tagDouble, double value) {
        addOperation(new C4513t(this, (int) tagDouble, value));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void setAnimatedNodeValue(double tagDouble, double value) {
        addOperation(new C4514u(this, (int) tagDouble, value));
    }

    public final void setNodesManager(C8949r c8949r) {
        this.nodesManagerRef.set(c8949r);
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void startAnimatingNode(double animationIdDouble, double animatedNodeTagDouble, ReadableMap animationConfig, Callback endCallback) {
        Intrinsics.checkNotNullParameter(animationConfig, "animationConfig");
        Intrinsics.checkNotNullParameter(endCallback, "endCallback");
        addUnbatchedOperation(new C4515v(this, (int) animationIdDouble, (int) animatedNodeTagDouble, animationConfig, endCallback));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void startListeningToAnimatedNodeValue(double tagDouble) {
        final int i10 = (int) tagDouble;
        addOperation(new C4516w(this, i10, new InterfaceC8934c() { // from class: s3.n
            @Override // p544s3.InterfaceC8934c
            /* JADX INFO: renamed from: a */
            public final void mo38216a(double d10, double d11) {
                NativeAnimatedModule.startListeningToAnimatedNodeValue$lambda$4(this.f33541a, i10, d10, d11);
            }
        }));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void startOperationBatch() {
        this.batchingControlledByJS = true;
        this.currentBatchNumber++;
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void stopAnimation(double animationIdDouble) {
        addOperation(new C4517x(this, (int) animationIdDouble));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void stopListeningToAnimatedNodeValue(double tagDouble) {
        addOperation(new C4518y(this, (int) tagDouble));
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void updateAnimatedNodeConfig(double tagDouble, ReadableMap config) {
        Intrinsics.checkNotNullParameter(config, "config");
        addOperation(new C4519z(this, (int) tagDouble, config));
    }

    public final void userDrivenScrollEnded(int viewTag) {
        C8949r c8949r = this.nodesManagerRef.get();
        if (c8949r == null) {
            return;
        }
        final Set setM38259m = c8949r.m38259m(viewTag, "topScrollEnded");
        if (setM38259m.isEmpty()) {
            return;
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        new ReadableMapBuilder(writableMapCreateMap).putArray("tags", new Function1() { // from class: s3.o
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return NativeAnimatedModule.userDrivenScrollEnded$lambda$2$lambda$1(setM38259m, (ReadableArrayBuilder) obj);
            }
        });
        ReactApplicationContext reactApplicationContextIfActiveOrWarn = getReactApplicationContextIfActiveOrWarn();
        if (reactApplicationContextIfActiveOrWarn != null) {
            reactApplicationContextIfActiveOrWarn.emitDeviceEvent("onUserDrivenAnimationEnded", writableMapCreateMap);
        }
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void willDispatchViewUpdates(UIManager uiManager) {
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
    }

    @Override // com.facebook.react.bridge.UIManagerListener
    public void willMountItems(UIManager uiManager) {
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
    }

    @Override // com.facebook.fbreact.specs.NativeAnimatedModuleSpec
    public void removeListeners(double count) {
    }
}
