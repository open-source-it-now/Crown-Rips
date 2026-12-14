package com.facebook.react.runtime;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;
import android.view.View;
import android.view.Window;
import androidx.appcompat.app.AbstractC3328f;
import com.facebook.react.ComponentCallbacks2C4676h;
import com.facebook.react.InterfaceC5016x;
import com.facebook.react.InterfaceC5017y;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.JavaScriptContextHolder;
import com.facebook.react.bridge.MemoryPressureListener;
import com.facebook.react.bridge.NativeArray;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactMarker;
import com.facebook.react.bridge.ReactMarkerConstants;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.RuntimeExecutor;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.queue.QueueThreadExceptionHandler;
import com.facebook.react.bridge.queue.ReactQueueConfiguration;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.devsupport.AbstractC4586Y;
import com.facebook.react.devsupport.C4632t;
import com.facebook.react.devsupport.C4636v;
import com.facebook.react.devsupport.InspectorFlags;
import com.facebook.react.devsupport.InterfaceC4591b0;
import com.facebook.react.devsupport.inspector.FrameTimingSequence;
import com.facebook.react.devsupport.inspector.FrameTimingsObserver;
import com.facebook.react.devsupport.inspector.InspectorNetworkRequestListener;
import com.facebook.react.devsupport.inspector.TracingState;
import com.facebook.react.devsupport.inspector.TracingStateListener;
import com.facebook.react.fabric.ComponentFactory;
import com.facebook.react.fabric.FabricUIManager;
import com.facebook.react.modules.appearance.AppearanceModule;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.modules.systeminfo.C4764a;
import com.facebook.react.runtime.ReactHostImpl;
import com.facebook.react.runtime.ReactInstance;
import com.facebook.react.turbomodule.core.interfaces.CallInvokerHolder;
import com.facebook.react.uimanager.C4842e;
import com.facebook.react.uimanager.C4878z;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.android.gms.common.internal.ImagesContract;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC8026h;
import kotlin.jvm.internal.Intrinsics;
import p004A3.C0010e;
import p016B3.InterfaceC0140a;
import p016B3.InterfaceC0145f;
import p016B3.InterfaceC0147h;
import p088H3.InterfaceC0855a;
import p100I3.InterfaceC0934a;
import p110J1.AbstractC1026a;
import p124K3.C1212b;
import p124K3.C1219i;
import p208R3.InterfaceC2147a;
import p292Y3.C2942Y;
import p292Y3.C2945a0;
import p292Y3.C2946b;
import p292Y3.C2955f0;
import p292Y3.C2959h0;
import p292Y3.C2961i0;
import p292Y3.InterfaceC2952e;
import p304Z3.C3139n;
import p304Z3.C3140o;
import p304Z3.InterfaceC3126a;
import p353d3.AbstractC6007a;
import p381f4.C6454b;
import p462l8.C8206k;
import p481n4.C8332c;
import p605x3.C9327a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u0000²\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010#\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010$\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u001e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 ±\u00022\u00020\u0001:\u0003¯\u0001wBO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011B1\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b\u0010\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00152\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001e\u001a\u00020\u001dH\u0003¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010\"\u001a\u00020\u00152\u0006\u0010!\u001a\u00020\u0018H\u0003¢\u0006\u0004\b\"\u0010\u001bJ!\u0010&\u001a\u0004\u0018\u00010\u00182\u0006\u0010#\u001a\u00020\u00182\u0006\u0010%\u001a\u00020$H\u0003¢\u0006\u0004\b&\u0010'J\u0017\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\b+\u0010,J\u0015\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-H\u0003¢\u0006\u0004\b/\u00100J\u0019\u00103\u001a\u00020\u00152\b\u00102\u001a\u0004\u0018\u000101H\u0003¢\u0006\u0004\b3\u00104J+\u00108\u001a\u00020\u00152\u0006\u00105\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u00107\u001a\u0004\u0018\u000106H\u0002¢\u0006\u0004\b8\u00109J;\u0010=\u001a\b\u0012\u0004\u0012\u00020\u000b0-2\u0006\u00105\u001a\u00020\u00182\b\b\u0002\u0010:\u001a\u00020\b2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00150;H\u0002¢\u0006\u0004\b=\u0010>J;\u0010?\u001a\b\u0012\u0004\u0012\u00020.0-2\u0006\u00105\u001a\u00020\u00182\b\b\u0002\u0010:\u001a\u00020\b2\u0012\u0010<\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00150;H\u0002¢\u0006\u0004\b?\u0010>J\u0015\u0010@\u001a\b\u0012\u0004\u0012\u00020(0-H\u0002¢\u0006\u0004\b@\u00100J\u0015\u0010A\u001a\b\u0012\u0004\u0012\u00020(0-H\u0003¢\u0006\u0004\bA\u00100J%\u0010D\u001a\b\u0012\u0004\u0012\u00020(0-2\u0006\u0010B\u001a\u00020$2\u0006\u0010C\u001a\u00020$H\u0003¢\u0006\u0004\bD\u0010EJ\u0015\u0010F\u001a\b\u0012\u0004\u0012\u00020(0-H\u0003¢\u0006\u0004\bF\u00100J\u0015\u0010H\u001a\b\u0012\u0004\u0012\u00020G0-H\u0002¢\u0006\u0004\bH\u00100J\u001f\u0010J\u001a\u00020\u00152\u0006\u0010I\u001a\u00020\u00182\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\bJ\u0010KJ\u001f\u0010L\u001a\u00020\u00152\u0006\u0010I\u001a\u00020\u00182\u0006\u0010)\u001a\u00020(H\u0002¢\u0006\u0004\bL\u0010KJA\u0010P\u001a\u001c\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0-\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010(0O2\u0006\u0010M\u001a\u00020\u00182\u0006\u0010I\u001a\u00020\u00182\u0006\u0010N\u001a\u00020\u0018H\u0002¢\u0006\u0004\bP\u0010QJ\u001d\u0010R\u001a\b\u0012\u0004\u0012\u00020(0-2\u0006\u0010N\u001a\u00020\u0018H\u0003¢\u0006\u0004\bR\u0010SJ-\u0010W\u001a\b\u0012\u0004\u0012\u00020.0-2\u0006\u0010N\u001a\u00020\u00182\u000e\u0010V\u001a\n\u0018\u00010Tj\u0004\u0018\u0001`UH\u0003¢\u0006\u0004\bW\u0010XJ\u000f\u0010Z\u001a\u00020YH\u0002¢\u0006\u0004\bZ\u0010[J\u000f\u0010\\\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\\\u0010]J\u0015\u0010_\u001a\b\u0012\u0004\u0012\u00020.0^H\u0016¢\u0006\u0004\b_\u0010`J\u001d\u0010c\u001a\b\u0012\u0004\u0012\u00020.0^2\u0006\u0010b\u001a\u00020aH\u0000¢\u0006\u0004\bc\u0010dJ\u001d\u0010e\u001a\b\u0012\u0004\u0012\u00020.0^2\u0006\u0010b\u001a\u00020aH\u0000¢\u0006\u0004\be\u0010dJ#\u0010j\u001a\u00020\u00152\b\u0010g\u001a\u0004\u0018\u00010f2\b\u0010i\u001a\u0004\u0018\u00010hH\u0017¢\u0006\u0004\bj\u0010kJ\u0019\u0010l\u001a\u00020\u00152\b\u0010g\u001a\u0004\u0018\u00010fH\u0017¢\u0006\u0004\bl\u0010mJ\u0019\u0010n\u001a\u00020\u00152\b\u0010g\u001a\u0004\u0018\u00010fH\u0017¢\u0006\u0004\bn\u0010mJ\u0019\u0010o\u001a\u00020\u00152\b\u0010g\u001a\u0004\u0018\u00010fH\u0017¢\u0006\u0004\bo\u0010mJ\u0019\u0010p\u001a\u00020\u00152\b\u0010g\u001a\u0004\u0018\u00010fH\u0017¢\u0006\u0004\bp\u0010mJ)\u0010u\u001a\u00020t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010q\u001a\u00020\u00182\b\u0010s\u001a\u0004\u0018\u00010rH\u0016¢\u0006\u0004\bu\u0010vJ\u000f\u0010w\u001a\u00020\u000bH\u0017¢\u0006\u0004\bw\u0010xJ\u0017\u0010z\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020yH\u0016¢\u0006\u0004\bz\u0010{J\u0017\u0010|\u001a\u00020\u00152\u0006\u0010\u001e\u001a\u00020yH\u0016¢\u0006\u0004\b|\u0010{J\u001d\u0010}\u001a\b\u0012\u0004\u0012\u00020.0^2\u0006\u0010N\u001a\u00020\u0018H\u0016¢\u0006\u0004\b}\u0010~J.\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020.0^2\u0006\u0010N\u001a\u00020\u00182\u000e\u0010V\u001a\n\u0018\u00010Tj\u0004\u0018\u0001`UH\u0016¢\u0006\u0005\b\u007f\u0010\u0080\u0001J.\u0010\u0085\u0001\u001a\u00020\u000b\"\n\b\u0000\u0010\u0082\u0001*\u00030\u0081\u00012\u000e\u0010\u0084\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0083\u0001H\u0000¢\u0006\u0006\b\u0085\u0001\u0010\u0086\u0001J0\u0010\u0087\u0001\u001a\u0004\u0018\u00018\u0000\"\n\b\u0000\u0010\u0082\u0001*\u00030\u0081\u00012\u000e\u0010\u0084\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000\u0083\u0001H\u0000¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J\u001e\u0010\u008a\u0001\u001a\u0005\u0018\u00010\u0081\u00012\u0007\u0010\u0089\u0001\u001a\u00020\u0018H\u0000¢\u0006\u0006\b\u008a\u0001\u0010\u008b\u0001J8\u0010\u0090\u0001\u001a\u00020\u00152\u0006\u0010g\u001a\u00020f2\u0007\u0010\u008c\u0001\u001a\u00020$2\u0007\u0010\u008d\u0001\u001a\u00020$2\n\u0010\u008f\u0001\u001a\u0005\u0018\u00010\u008e\u0001H\u0017¢\u0006\u0006\b\u0090\u0001\u0010\u0091\u0001J\u001a\u0010\u0093\u0001\u001a\u00020\u00152\u0007\u0010\u0092\u0001\u001a\u00020\u000bH\u0017¢\u0006\u0005\b\u0093\u0001\u0010\u0017J\u001c\u0010\u0095\u0001\u001a\u00020\u00152\b\u0010\u0094\u0001\u001a\u00030\u008e\u0001H\u0017¢\u0006\u0006\b\u0095\u0001\u0010\u0096\u0001J\u001a\u0010\u0097\u0001\u001a\u00020\u00152\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0006\b\u0097\u0001\u0010\u0098\u0001J6\u0010\u009d\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0-2\u0007\u0010\u0099\u0001\u001a\u00020$2\u0007\u0010\u009a\u0001\u001a\u00020\u00182\n\u0010\u009c\u0001\u001a\u0005\u0018\u00010\u009b\u0001H\u0000¢\u0006\u0006\b\u009d\u0001\u0010\u009e\u0001J\u001f\u0010\u009f\u0001\u001a\u00020\u00152\u000b\u0010\u0097\u0001\u001a\u00060Tj\u0002`UH\u0000¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J3\u0010¤\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0-2\u0006\u0010q\u001a\u00020\u00182\u0007\u0010¡\u0001\u001a\u00020\u00182\b\u0010£\u0001\u001a\u00030¢\u0001H\u0000¢\u0006\u0006\b¤\u0001\u0010¥\u0001J\u001a\u0010¦\u0001\u001a\u00020\u00152\u0006\u0010b\u001a\u00020aH\u0000¢\u0006\u0006\b¦\u0001\u0010§\u0001J\u001a\u0010¨\u0001\u001a\u00020\u00152\u0006\u0010b\u001a\u00020aH\u0000¢\u0006\u0006\b¨\u0001\u0010§\u0001J\u001a\u0010©\u0001\u001a\u00020\u000b2\u0006\u0010q\u001a\u00020\u0018H\u0000¢\u0006\u0006\b©\u0001\u0010ª\u0001J\u0013\u0010«\u0001\u001a\u0004\u0018\u00010YH\u0000¢\u0006\u0005\b«\u0001\u0010[J\u001c\u0010¬\u0001\u001a\u00020\u00152\b\u0010)\u001a\u0004\u0018\u00010(H\u0001¢\u0006\u0006\b¬\u0001\u0010\u00ad\u0001R\u0015\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bw\u0010®\u0001R\u0016\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¯\u0001\u0010°\u0001R\u0015\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b}\u0010±\u0001R\u0015\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bu\u0010²\u0001R\u0016\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b\u0097\u0001\u0010²\u0001R\u0015\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bo\u0010³\u0001R\u0015\u0010\r\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b|\u0010³\u0001R\u0017\u0010¶\u0001\u001a\u00030´\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bp\u0010µ\u0001R \u0010¼\u0001\u001a\u00030·\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¸\u0001\u0010¹\u0001\u001a\u0006\bº\u0001\u0010»\u0001R \u0010Â\u0001\u001a\u00030½\u00018\u0016X\u0096\u0004¢\u0006\u0010\n\u0006\b¾\u0001\u0010¿\u0001\u001a\u0006\bÀ\u0001\u0010Á\u0001R\u001d\u0010Å\u0001\u001a\t\u0012\u0004\u0012\u00020a0Ã\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bj\u0010Ä\u0001R$\u0010È\u0001\u001a\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00020(0-0Æ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bº\u0001\u0010Ç\u0001R\u0019\u0010)\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bn\u0010É\u0001R\u001e\u0010Ë\u0001\u001a\n\u0012\u0005\u0012\u00030Ê\u00010Æ\u00018\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bl\u0010Ç\u0001R\u0016\u0010Í\u0001\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bz\u0010Ì\u0001R\u001f\u0010g\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00010f0Î\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÏ\u0001\u0010Ð\u0001R9\u0010Ô\u0001\u001a$\u0012\u001f\u0012\u001d\u0012\u0006\u0012\u0004\u0018\u00010f Ò\u0001*\r\u0012\u0006\u0012\u0004\u0018\u00010f\u0018\u00010Ñ\u00010Ñ\u00010Î\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÓ\u0001\u0010Ð\u0001R\u0018\u0010Ø\u0001\u001a\u00030Õ\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÖ\u0001\u0010×\u0001R\u0018\u0010Ü\u0001\u001a\u00030Ù\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÚ\u0001\u0010Û\u0001R\u001b\u0010ß\u0001\u001a\u0004\u0018\u00010*8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÝ\u0001\u0010Þ\u0001R\u001b\u0010â\u0001\u001a\u0004\u0018\u00010h8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bà\u0001\u0010á\u0001R\u001e\u0010æ\u0001\u001a\t\u0012\u0004\u0012\u00020y0ã\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bä\u0001\u0010å\u0001R%\u0010é\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00150ç\u00010ã\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bè\u0001\u0010å\u0001R*\u0010ï\u0001\u001a\u0004\u0018\u00010Y8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bê\u0001\u0010ë\u0001\u001a\u0005\bì\u0001\u0010[\"\u0006\bí\u0001\u0010î\u0001R\u001c\u0010ó\u0001\u001a\u0005\u0018\u00010ð\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bñ\u0001\u0010ò\u0001R\u0019\u0010õ\u0001\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bô\u0001\u0010³\u0001R!\u0010ø\u0001\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010-8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\bö\u0001\u0010÷\u0001R!\u0010ú\u0001\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010-8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\bù\u0001\u0010÷\u0001R!\u0010ü\u0001\u001a\n\u0012\u0004\u0012\u00020.\u0018\u00010-8\u0002@\u0002X\u0083\u000e¢\u0006\b\n\u0006\bû\u0001\u0010÷\u0001R&\u0010\u0080\u0002\u001a\u0011\u0012\u0004\u0012\u00020\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u00180ý\u00018CX\u0082\u0004¢\u0006\b\u001a\u0006\bþ\u0001\u0010ÿ\u0001R,\u0010\u0084\u0002\u001a\u0004\u0018\u00010f2\b\u0010g\u001a\u0004\u0018\u00010f8@@BX\u0080\u000e¢\u0006\u000f\u001a\u0006\b\u0081\u0002\u0010\u0082\u0002\"\u0005\b\u0083\u0002\u0010mR\u001c\u0010\u0086\u0002\u001a\b\u0012\u0004\u0012\u00020G0-8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0085\u0002\u00100R\u001c\u0010\u0088\u0002\u001a\b\u0012\u0004\u0012\u00020\u000b0-8BX\u0082\u0004¢\u0006\u0007\u001a\u0005\b\u0087\u0002\u00100R\u0018\u0010\u008b\u0002\u001a\u00030\u0089\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b¸\u0001\u0010\u008a\u0002R\u0019\u0010\u008d\u0002\u001a\u0004\u0018\u0001018VX\u0096\u0004¢\u0006\b\u001a\u0006\b¾\u0001\u0010\u008c\u0002R\u0016\u0010\u008f\u0002\u001a\u00020\u000b8@X\u0080\u0004¢\u0006\u0007\u001a\u0005\b\u008e\u0002\u0010xR\u001a\u0010\u0093\u0002\u001a\u0005\u0018\u00010\u0090\u00028VX\u0096\u0004¢\u0006\b\u001a\u0006\b\u0091\u0002\u0010\u0092\u0002R\u0019\u0010\u0095\u0002\u001a\u0004\u0018\u00010f8@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0094\u0002\u0010\u0082\u0002R\u0018\u0010\u0099\u0002\u001a\u00030\u0096\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u0097\u0002\u0010\u0098\u0002R\u001a\u0010\u009d\u0002\u001a\u0005\u0018\u00010\u009a\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u009b\u0002\u0010\u009c\u0002R\u001f\u0010¡\u0002\u001a\n\u0012\u0005\u0012\u00030\u0081\u00010\u009e\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\b\u009f\u0002\u0010 \u0002R\u001a\u0010¥\u0002\u001a\u0005\u0018\u00010¢\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\b£\u0002\u0010¤\u0002R\u001a\u0010©\u0002\u001a\u0005\u0018\u00010¦\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\b§\u0002\u0010¨\u0002R\u001a\u0010\u00ad\u0002\u001a\u0005\u0018\u00010ª\u00028@X\u0080\u0004¢\u0006\b\u001a\u0006\b«\u0002\u0010¬\u0002R\u0017\u0010°\u0002\u001a\u00020h8@X\u0080\u0004¢\u0006\b\u001a\u0006\b®\u0002\u0010¯\u0002¨\u0006²\u0002"}, m34231d2 = {"Lcom/facebook/react/runtime/ReactHostImpl;", "Lcom/facebook/react/x;", "Landroid/content/Context;", "context", "LY3/e;", "reactHostDelegate", "Lcom/facebook/react/fabric/ComponentFactory;", "componentFactory", "Ljava/util/concurrent/Executor;", "bgExecutor", "uiExecutor", "", "allowPackagerServerAccess", "useDevSupport", "Lcom/facebook/react/devsupport/b0;", "devSupportManagerFactory", "<init>", "(Landroid/content/Context;LY3/e;Lcom/facebook/react/fabric/ComponentFactory;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;ZZLcom/facebook/react/devsupport/b0;)V", "delegate", "(Landroid/content/Context;LY3/e;Lcom/facebook/react/fabric/ComponentFactory;ZZ)V", "enabled", "", "C1", "(Z)V", "", "message", "setPausedInDebuggerMessage", "(Ljava/lang/String;)V", ImagesContract.URL, "Lcom/facebook/react/devsupport/inspector/InspectorNetworkRequestListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "loadNetworkResource", "(Ljava/lang/String;Lcom/facebook/react/devsupport/inspector/InspectorNetworkRequestListener;)V", "colorScheme", "setEmulatedMedia", "format", "", "quality", "captureScreenshot", "(Ljava/lang/String;I)Ljava/lang/String;", "Lcom/facebook/react/runtime/ReactInstance;", "reactInstance", "Lcom/facebook/react/bridge/MemoryPressureListener;", "s0", "(Lcom/facebook/react/runtime/ReactInstance;)Lcom/facebook/react/bridge/MemoryPressureListener;", "LZ3/n;", "Ljava/lang/Void;", "p1", "()LZ3/n;", "Lcom/facebook/react/bridge/ReactContext;", "currentContext", "D1", "(Lcom/facebook/react/bridge/ReactContext;)V", "callingMethod", "", "throwable", "E1", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V", "executor", "Lkotlin/Function1;", "runnable", "p0", "(Ljava/lang/String;Ljava/util/concurrent/Executor;Lkotlin/jvm/functions/Function1;)LZ3/n;", "l0", "X0", "V1", "tryNum", "maxTries", "W1", "(II)LZ3/n;", "Z0", "Lcom/facebook/react/bridge/JSBundleLoader;", "B1", FirebaseAnalytics.Param.METHOD, "R1", "(Ljava/lang/String;Lcom/facebook/react/runtime/ReactInstance;)V", "O1", "tag", "reason", "Lkotlin/Function2;", "y0", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lkotlin/jvm/functions/Function2;", "i1", "(Ljava/lang/String;)LZ3/n;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "ex", "Q0", "(Ljava/lang/String;Ljava/lang/Exception;)LZ3/n;", "Lcom/facebook/react/runtime/ReactHostInspectorTarget;", "v0", "()Lcom/facebook/react/runtime/ReactHostInspectorTarget;", "D0", "()V", "LH3/a;", "start", "()LH3/a;", "LY3/h0;", "surface", "P1", "(LY3/h0;)LH3/a;", "S1", "Landroid/app/Activity;", "activity", "LR3/a;", "defaultBackButtonImpl", "k", "(Landroid/app/Activity;LR3/a;)V", "n", "(Landroid/app/Activity;)V", "m", "f", "h", "moduleName", "Landroid/os/Bundle;", "initialProps", "LI3/a;", "d", "(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)LI3/a;", "a", "()Z", "Lcom/facebook/react/y;", "o", "(Lcom/facebook/react/y;)V", "g", "c", "(Ljava/lang/String;)LH3/a;", "A0", "(Ljava/lang/String;Ljava/lang/Exception;)LH3/a;", "Lcom/facebook/react/bridge/NativeModule;", "T", "Ljava/lang/Class;", "nativeModuleInterface", "x1", "(Ljava/lang/Class;)Z", "N0", "(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;", "nativeModuleName", "O0", "(Ljava/lang/String;)Lcom/facebook/react/bridge/NativeModule;", "requestCode", "resultCode", "Landroid/content/Intent;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "onActivityResult", "(Landroid/app/Activity;IILandroid/content/Intent;)V", "hasFocus", "onWindowFocusChange", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "e", "(Landroid/content/Context;)V", "segmentId", "path", "Lcom/facebook/react/bridge/Callback;", "callback", "G1", "(ILjava/lang/String;Lcom/facebook/react/bridge/Callback;)LZ3/n;", "w1", "(Ljava/lang/Exception;)V", "methodName", "Lcom/facebook/react/bridge/NativeArray;", "args", "n0", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/react/bridge/NativeArray;)LZ3/n;", "k0", "(LY3/h0;)V", "E0", "A1", "(Ljava/lang/String;)Z", "W0", "U1", "(Lcom/facebook/react/runtime/ReactInstance;)V", "Landroid/content/Context;", "b", "LY3/e;", "Lcom/facebook/react/fabric/ComponentFactory;", "Ljava/util/concurrent/Executor;", "Z", "LY3/Y;", "LY3/Y;", "reactHostImplDevHelper", "LB3/f;", "i", "LB3/f;", "l", "()LB3/f;", "devSupportManager", "Lcom/facebook/react/h;", "j", "Lcom/facebook/react/h;", "M0", "()Lcom/facebook/react/h;", "memoryPressureRouter", "", "Ljava/util/Set;", "attachedSurfaces", "Lcom/facebook/react/runtime/a;", "Lcom/facebook/react/runtime/a;", "createReactInstanceTaskRef", "Lcom/facebook/react/runtime/ReactInstance;", "LY3/b;", "bridgelessReactContextRef", "I", "id", "Ljava/util/concurrent/atomic/AtomicReference;", "p", "Ljava/util/concurrent/atomic/AtomicReference;", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "q", "lastUsedActivityRef", "LY3/a0;", "r", "LY3/a0;", "stateTracker", "LY3/f0;", "s", "LY3/f0;", "reactLifecycleStateManager", "t", "Lcom/facebook/react/bridge/MemoryPressureListener;", "memoryPressureListener", "u", "LR3/a;", "defaultHardwareBackBtnHandler", "", "v", "Ljava/util/List;", "reactInstanceEventListeners", "Lkotlin/Function0;", "w", "beforeDestroyListeners", "x", "Lcom/facebook/react/runtime/ReactHostInspectorTarget;", "s1", "setReactHostInspectorTarget$ReactAndroid_release", "(Lcom/facebook/react/runtime/ReactHostInspectorTarget;)V", "reactHostInspectorTarget", "Lcom/facebook/react/devsupport/inspector/FrameTimingsObserver;", "y", "Lcom/facebook/react/devsupport/inspector/FrameTimingsObserver;", "frameTimingsObserver", "z", "hostInvalidated", "A", "LZ3/n;", "startTask", "B", "reloadTask", "C", "destroyTask", "", "getHostMetadata", "()Ljava/util/Map;", "hostMetadata", "F0", "()Landroid/app/Activity;", "L1", "currentActivity", "J0", "jsBundleLoader", "z1", "isMetroRunning", "Lcom/facebook/react/common/LifecycleState;", "()Lcom/facebook/react/common/LifecycleState;", "lifecycleState", "()Lcom/facebook/react/bridge/ReactContext;", "currentReactContext", "y1", "isInstanceInitialized", "Lcom/facebook/react/bridge/queue/ReactQueueConfiguration;", "t1", "()Lcom/facebook/react/bridge/queue/ReactQueueConfiguration;", "reactQueueConfiguration", "L0", "lastUsedActivity", "Lcom/facebook/react/uimanager/events/EventDispatcher;", "H0", "()Lcom/facebook/react/uimanager/events/EventDispatcher;", "eventDispatcher", "Lcom/facebook/react/fabric/FabricUIManager;", "v1", "()Lcom/facebook/react/fabric/FabricUIManager;", "uiManager", "", "P0", "()Ljava/util/Collection;", "nativeModules", "Lcom/facebook/react/bridge/RuntimeExecutor;", "u1", "()Lcom/facebook/react/bridge/RuntimeExecutor;", "runtimeExecutor", "Lcom/facebook/react/turbomodule/core/interfaces/CallInvokerHolder;", "K0", "()Lcom/facebook/react/turbomodule/core/interfaces/CallInvokerHolder;", "jsCallInvokerHolder", "Lcom/facebook/react/bridge/JavaScriptContextHolder;", "I0", "()Lcom/facebook/react/bridge/JavaScriptContextHolder;", "javaScriptContextHolder", "G0", "()LR3/a;", "defaultBackButtonHandler", "D", "ReactAndroid_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class ReactHostImpl implements InterfaceC5016x {

    /* JADX INFO: renamed from: D */
    private static final C4782a f19039D = new C4782a(null);

    /* JADX INFO: renamed from: E */
    private static final AtomicInteger f19040E = new AtomicInteger(0);

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    private C3139n startTask;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    private C3139n reloadTask;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    private C3139n destroyTask;

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    private final Context context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    private final InterfaceC2952e reactHostDelegate;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    private final ComponentFactory componentFactory;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    private final Executor bgExecutor;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final Executor uiExecutor;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final boolean allowPackagerServerAccess;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    private final boolean useDevSupport;

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    private final C2942Y reactHostImplDevHelper;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    private final InterfaceC0145f devSupportManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    private final ComponentCallbacks2C4676h memoryPressureRouter;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    private final Set attachedSurfaces;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    private final C4795a createReactInstanceTaskRef;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    private ReactInstance reactInstance;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    private final C4795a bridgelessReactContextRef;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    private final int id;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    private final AtomicReference activity;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    private final AtomicReference lastUsedActivityRef;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    private final C2945a0 stateTracker;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    private final C2955f0 reactLifecycleStateManager;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    private MemoryPressureListener memoryPressureListener;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    private InterfaceC2147a defaultHardwareBackBtnHandler;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    private final List reactInstanceEventListeners;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    private final List beforeDestroyListeners;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    private ReactHostInspectorTarget reactHostInspectorTarget;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    private FrameTimingsObserver frameTimingsObserver;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    private volatile boolean hostInvalidated;

    /* JADX INFO: renamed from: com.facebook.react.runtime.ReactHostImpl$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class C4782a {
        public /* synthetic */ C4782a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private C4782a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: com.facebook.react.runtime.ReactHostImpl$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4783b {

        /* JADX INFO: renamed from: a */
        private final ReactInstance f19070a;

        /* JADX INFO: renamed from: b */
        private final ReactContext f19071b;

        /* JADX INFO: renamed from: c */
        private final boolean f19072c;

        public C4783b(ReactInstance instance, ReactContext context, boolean z10) {
            Intrinsics.checkNotNullParameter(instance, "instance");
            Intrinsics.checkNotNullParameter(context, "context");
            this.f19070a = instance;
            this.f19071b = context;
            this.f19072c = z10;
        }

        /* JADX INFO: renamed from: a */
        public final ReactContext m20888a() {
            return this.f19071b;
        }

        /* JADX INFO: renamed from: b */
        public final ReactInstance m20889b() {
            return this.f19070a;
        }

        /* JADX INFO: renamed from: c */
        public final boolean m20890c() {
            return this.f19072c;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.runtime.ReactHostImpl$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class C4784c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f19073a;

        static {
            int[] iArr = new int[TracingState.values().length];
            try {
                iArr[TracingState.ENABLED_IN_BACKGROUND_MODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TracingState.ENABLED_IN_CDP_MODE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TracingState.DISABLED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f19073a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.runtime.ReactHostImpl$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4785d implements InterfaceC0140a {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f19075b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ String f19076c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ AbstractC4586Y f19077d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ C3140o f19078e;

        C4785d(String str, String str2, AbstractC4586Y abstractC4586Y, C3140o c3140o) {
            this.f19075b = str;
            this.f19076c = str2;
            this.f19077d = abstractC4586Y;
            this.f19078e = c3140o;
        }

        @Override // p016B3.InterfaceC0140a
        /* JADX INFO: renamed from: a */
        public void mo571a(Exception cause) {
            Intrinsics.checkNotNullParameter(cause, "cause");
            this.f19078e.m12237c(cause);
        }

        @Override // p016B3.InterfaceC0140a
        public void onSuccess() {
            ReactHostImpl.this.stateTracker.m11450a(this.f19075b, "Creating BundleLoader");
            this.f19078e.m12238d(JSBundleLoader.INSTANCE.createCachedBundleFromNetworkLoader(this.f19076c, this.f19077d.mo596k()));
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.runtime.ReactHostImpl$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C4786e implements InterfaceC3126a, InterfaceC8026h {

        /* JADX INFO: renamed from: a */
        private final /* synthetic */ Function1 f19079a;

        C4786e(Function1 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            this.f19079a = function;
        }

        @Override // kotlin.jvm.internal.InterfaceC8026h
        /* JADX INFO: renamed from: a */
        public final Function mo10508a() {
            return this.f19079a;
        }

        @Override // p304Z3.InterfaceC3126a
        /* JADX INFO: renamed from: b */
        public final /* synthetic */ Object mo11443b(C3139n c3139n) {
            return this.f19079a.invoke(c3139n);
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof InterfaceC3126a) && (obj instanceof InterfaceC8026h)) {
                return Intrinsics.m34617b(mo10508a(), ((InterfaceC8026h) obj).mo10508a());
            }
            return false;
        }

        public final int hashCode() {
            return mo10508a().hashCode();
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.runtime.ReactHostImpl$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4787f implements InterfaceC0145f.a {
        C4787f() {
        }

        @Override // p016B3.InterfaceC0145f.a
        public void onResume() {
            UiThreadUtil.assertOnUiThread();
            ReactHostInspectorTarget reactHostInspectorTarget = ReactHostImpl.this.getReactHostInspectorTarget();
            if (reactHostInspectorTarget != null) {
                reactHostInspectorTarget.sendDebuggerResumeCommand();
            }
        }
    }

    public ReactHostImpl(Context context, InterfaceC2952e reactHostDelegate, ComponentFactory componentFactory, Executor bgExecutor, Executor uiExecutor, boolean z10, boolean z11, InterfaceC4591b0 interfaceC4591b0) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(reactHostDelegate, "reactHostDelegate");
        Intrinsics.checkNotNullParameter(componentFactory, "componentFactory");
        Intrinsics.checkNotNullParameter(bgExecutor, "bgExecutor");
        Intrinsics.checkNotNullParameter(uiExecutor, "uiExecutor");
        this.context = context;
        this.reactHostDelegate = reactHostDelegate;
        this.componentFactory = componentFactory;
        this.bgExecutor = bgExecutor;
        this.uiExecutor = uiExecutor;
        this.allowPackagerServerAccess = z10;
        this.useDevSupport = z11;
        C2942Y c2942y = new C2942Y(this);
        this.reactHostImplDevHelper = c2942y;
        InterfaceC4591b0 c4632t = interfaceC4591b0 == null ? new C4632t() : interfaceC4591b0;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        InterfaceC0145f interfaceC0145fMo20349b = c4632t.mo20349b(applicationContext, c2942y, reactHostDelegate.getJsMainModulePath(), true, null, null, 2, null, null, null, null, z11);
        if (interfaceC0145fMo20349b instanceof AbstractC4586Y) {
            ((AbstractC4586Y) interfaceC0145fMo20349b).m20310O0(c2942y);
        }
        this.devSupportManager = interfaceC0145fMo20349b;
        this.memoryPressureRouter = new ComponentCallbacks2C4676h(context);
        this.attachedSurfaces = new HashSet();
        this.createReactInstanceTaskRef = new C4795a(C3139n.f11180g.m12234r(null));
        this.bridgelessReactContextRef = new C4795a(null, 1, null);
        int andIncrement = f19040E.getAndIncrement();
        this.id = andIncrement;
        this.activity = new AtomicReference();
        this.lastUsedActivityRef = new AtomicReference(new WeakReference(null));
        C2945a0 c2945a0 = new C2945a0(andIncrement);
        this.stateTracker = c2945a0;
        this.reactLifecycleStateManager = new C2955f0(c2945a0);
        this.reactInstanceEventListeners = new CopyOnWriteArrayList();
        this.beforeDestroyListeners = new CopyOnWriteArrayList();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B0 */
    public static final C3139n m20736B0(final ReactHostImpl reactHostImpl, final String str, final Exception exc) {
        C3139n c3139n = reactHostImpl.reloadTask;
        if (c3139n == null) {
            return reactHostImpl.m20768Q0(str, exc);
        }
        reactHostImpl.stateTracker.m11450a("destroy()", "Reloading React Native. Waiting for reload to finish before destroying React Native.");
        return c3139n.m12209o(new InterfaceC3126a() { // from class: Y3.x
            @Override // p304Z3.InterfaceC3126a
            /* JADX INFO: renamed from: b */
            public final Object mo11443b(C3139n c3139n2) {
                return ReactHostImpl.m20739C0(this.f10603a, str, exc, c3139n2);
            }
        }, reactHostImpl.bgExecutor);
    }

    /* JADX INFO: renamed from: B1 */
    private final C3139n m20737B1() {
        C2945a0.m11449b(this.stateTracker, "loadJSBundleFromMetro()", null, 2, null);
        C3140o c3140o = new C3140o();
        InterfaceC0145f devSupportManager = getDevSupportManager();
        Intrinsics.m34620e(devSupportManager, "null cannot be cast to non-null type com.facebook.react.devsupport.DevSupportManagerBase");
        AbstractC4586Y abstractC4586Y = (AbstractC4586Y) devSupportManager;
        C4636v c4636vM20314t0 = abstractC4586Y.m20314t0();
        String strM20315u0 = abstractC4586Y.m20315u0();
        if (strM20315u0 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        String strM20433q = c4636vM20314t0.m20433q(strM20315u0);
        abstractC4586Y.m20308E0(strM20433q, new C4785d("loadJSBundleFromMetro()", strM20433q, abstractC4586Y, c3140o));
        return c3140o.m12235a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C0 */
    public static final C3139n m20739C0(ReactHostImpl reactHostImpl, String str, Exception exc, C3139n it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return reactHostImpl.m20768Q0(str, exc);
    }

    /* JADX INFO: renamed from: C1 */
    private final void m20740C1(boolean enabled) {
        if (this.useDevSupport) {
            getDevSupportManager().mo605t(enabled);
        }
    }

    /* JADX INFO: renamed from: D0 */
    private final void m20742D0() {
        FrameTimingsObserver frameTimingsObserver = this.frameTimingsObserver;
        if (frameTimingsObserver != null) {
            frameTimingsObserver.stop();
        }
        this.frameTimingsObserver = null;
        ReactHostInspectorTarget reactHostInspectorTarget = this.reactHostInspectorTarget;
        if (reactHostInspectorTarget != null) {
            reactHostInspectorTarget.close();
        }
        this.reactHostInspectorTarget = null;
    }

    /* JADX INFO: renamed from: D1 */
    private final void m20743D1(ReactContext currentContext) {
        this.reactLifecycleStateManager.m11465b(currentContext);
        m20759L1(null);
        FrameTimingsObserver frameTimingsObserver = this.frameTimingsObserver;
        if (frameTimingsObserver != null) {
            frameTimingsObserver.setCurrentWindow(null);
        }
    }

    /* JADX INFO: renamed from: E1 */
    private final void m20745E1(String callingMethod, String message, Throwable throwable) {
        String str = "raiseSoftException(" + callingMethod + ")";
        this.stateTracker.m11450a(str, message);
        ReactSoftExceptionLogger.logSoftException("ReactHost", new ReactNoCrashSoftException(str + ": " + message, throwable));
    }

    /* JADX INFO: renamed from: F1 */
    static /* synthetic */ void m20747F1(ReactHostImpl reactHostImpl, String str, String str2, Throwable th, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            th = null;
        }
        reactHostImpl.m20745E1(str, str2, th);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H1 */
    public static final Unit m20750H1(ReactHostImpl reactHostImpl, String str, int i10, String str2, Callback callback, ReactInstance reactInstance) {
        Intrinsics.checkNotNullParameter(reactInstance, "reactInstance");
        reactHostImpl.stateTracker.m11450a(str, "Execute");
        reactInstance.m20919z(i10, str2);
        if (callback == null) {
            throw new IllegalStateException("Required value was null.");
        }
        callback.invoke(new Object[0]);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:6:0x001a  */
    /* JADX INFO: renamed from: I1 */
    public static final C3139n m20752I1(final ReactHostImpl reactHostImpl, final String str) {
        C3139n c3139nM20810i1;
        C3139n c3139n = reactHostImpl.destroyTask;
        if (c3139n != null) {
            reactHostImpl.stateTracker.m11450a("reload()", "Waiting for destroy to finish, before reloading React Native.");
            c3139nM20810i1 = c3139n.m12209o(new InterfaceC3126a() { // from class: Y3.W
                @Override // p304Z3.InterfaceC3126a
                /* JADX INFO: renamed from: b */
                public final Object mo11443b(C3139n c3139n2) {
                    return ReactHostImpl.m20755J1(this.f10516a, str, c3139n2);
                }
            }, reactHostImpl.bgExecutor);
            if (c3139nM20810i1 == null) {
                c3139nM20810i1 = reactHostImpl.m20810i1(str);
            }
        } else {
            c3139nM20810i1 = reactHostImpl.m20810i1(str);
        }
        return c3139nM20810i1.m12215w().m12209o(new InterfaceC3126a() { // from class: Y3.X
            @Override // p304Z3.InterfaceC3126a
            /* JADX INFO: renamed from: b */
            public final Object mo11443b(C3139n c3139n2) {
                return ReactHostImpl.m20757K1(this.f10518a, c3139n2);
            }
        }, reactHostImpl.bgExecutor);
    }

    /* JADX INFO: renamed from: J0 */
    private final C3139n m20754J0() {
        C2945a0.m11449b(this.stateTracker, "getJSBundleLoader()", null, 2, null);
        if (getDevSupportManager().mo607v() != null) {
            try {
                C3139n.a aVar = C3139n.f11180g;
                JSBundleLoader.Companion companion = JSBundleLoader.INSTANCE;
                String strMo607v = getDevSupportManager().mo607v();
                if (strMo607v != null) {
                    return aVar.m12234r(companion.createFileLoader(strMo607v));
                }
                throw new IllegalStateException("Required value was null.");
            } catch (Exception e10) {
                return C3139n.f11180g.m12233q(e10);
            }
        }
        if (this.useDevSupport && this.allowPackagerServerAccess) {
            return m20846z1().m12204B(new InterfaceC3126a() { // from class: Y3.G
                @Override // p304Z3.InterfaceC3126a
                /* JADX INFO: renamed from: b */
                public final Object mo11443b(C3139n c3139n) {
                    return ReactHostImpl.m20809i0(this.f10481a, c3139n);
                }
            }, this.bgExecutor);
        }
        if (C9327a.f34962b) {
            AbstractC1026a.m3951b("ReactHost", "Packager server access is disabled in this environment");
        }
        try {
            return C3139n.f11180g.m12234r(this.reactHostDelegate.getJsBundleLoader());
        } catch (Exception e11) {
            return C3139n.f11180g.m12233q(e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J1 */
    public static final C3139n m20755J1(ReactHostImpl reactHostImpl, String str, C3139n it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return reactHostImpl.m20810i1(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K1 */
    public static final C3139n m20757K1(ReactHostImpl reactHostImpl, C3139n task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (!task.m12214v()) {
            return task;
        }
        Exception excM12210r = task.m12210r();
        if (excM12210r == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (reactHostImpl.useDevSupport) {
            reactHostImpl.getDevSupportManager().handleException(excM12210r);
        } else {
            reactHostImpl.reactHostDelegate.mo11460c(excM12210r);
        }
        return reactHostImpl.m20768Q0("Reload failed", excM12210r);
    }

    /* JADX INFO: renamed from: L1 */
    private final void m20759L1(Activity activity) {
        this.activity.set(activity);
        if (activity != null) {
            this.lastUsedActivityRef.set(new WeakReference(activity));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M1 */
    public static final void m20761M1(String str) {
        int i10;
        if (Intrinsics.m34617b(str, "dark")) {
            i10 = 2;
        } else {
            i10 = Intrinsics.m34617b(str, "light") ? 1 : -1;
        }
        AbstractC3328f.m12821L(i10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: N1 */
    public static final C3139n m20763N1(ReactHostImpl reactHostImpl) {
        return reactHostImpl.m20823p1();
    }

    /* JADX INFO: renamed from: O1 */
    private final void m20765O1(String method, ReactInstance reactInstance) {
        this.stateTracker.m11450a(method, "Restarting previously running React Native Surfaces");
        synchronized (this.attachedSurfaces) {
            try {
                Iterator it = this.attachedSurfaces.iterator();
                while (it.hasNext()) {
                    reactInstance.m20905A((C2959h0) it.next());
                }
                Unit unit = Unit.f30640a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: Q0 */
    private final C3139n m20768Q0(final String reason, Exception ex) {
        final String str = "getOrCreateDestroyTask()";
        C2945a0.m11449b(this.stateTracker, "getOrCreateDestroyTask()", null, 2, null);
        C3139n c3139n = this.destroyTask;
        if (c3139n != null) {
            return c3139n;
        }
        final Function2 function2M20843y0 = m20843y0("Destroy", "getOrCreateDestroyTask()", reason);
        this.stateTracker.m11450a("getOrCreateDestroyTask()", "Resetting createReactInstance task ref");
        C3139n c3139nM12198m = C3139n.m12198m(((C3139n) this.createReactInstanceTaskRef.m20930b()).m12209o(new InterfaceC3126a() { // from class: Y3.s
            @Override // p304Z3.InterfaceC3126a
            /* JADX INFO: renamed from: b */
            public final Object mo11443b(C3139n c3139n2) {
                return ReactHostImpl.m20771R0(this.f10586a, str, function2M20843y0, reason, c3139n2);
            }
        }, this.uiExecutor).m12209o(new InterfaceC3126a() { // from class: Y3.t
            @Override // p304Z3.InterfaceC3126a
            /* JADX INFO: renamed from: b */
            public final Object mo11443b(C3139n c3139n2) {
                return ReactHostImpl.m20774S0(function2M20843y0, this, str, c3139n2);
            }
        }, this.bgExecutor).m12209o(new InterfaceC3126a() { // from class: Y3.u
            @Override // p304Z3.InterfaceC3126a
            /* JADX INFO: renamed from: b */
            public final Object mo11443b(C3139n c3139n2) {
                return ReactHostImpl.m20776T0(function2M20843y0, this, str, reason, c3139n2);
            }
        }, this.uiExecutor).m12209o(new InterfaceC3126a() { // from class: Y3.v
            @Override // p304Z3.InterfaceC3126a
            /* JADX INFO: renamed from: b */
            public final Object mo11443b(C3139n c3139n2) {
                return ReactHostImpl.m20779U0(function2M20843y0, this, str, c3139n2);
            }
        }, this.bgExecutor), new InterfaceC3126a() { // from class: Y3.w
            @Override // p304Z3.InterfaceC3126a
            /* JADX INFO: renamed from: b */
            public final Object mo11443b(C3139n c3139n2) {
                return ReactHostImpl.m20781V0(this.f10600a, str, reason, c3139n2);
            }
        }, null, 2, null);
        this.destroyTask = c3139nM12198m;
        return c3139nM12198m;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q1 */
    public static final Unit m20769Q1(ReactHostImpl reactHostImpl, String str, C2959h0 c2959h0, ReactInstance reactInstance) {
        Intrinsics.checkNotNullParameter(reactInstance, "reactInstance");
        reactHostImpl.stateTracker.m11450a(str, "Execute");
        reactInstance.m20905A(c2959h0);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: R0 */
    public static final C3139n m20771R0(ReactHostImpl reactHostImpl, String str, Function2 function2, String str2, C3139n task) {
        ReactHostImpl reactHostImpl2;
        String str3;
        Intrinsics.checkNotNullParameter(task, "task");
        reactHostImpl.stateTracker.m11450a(str, "Starting React Native destruction");
        ReactInstance reactInstance = (ReactInstance) function2.invoke(task, "1: Starting destroy");
        reactHostImpl.m20863U1(reactInstance);
        if (reactHostImpl.hostInvalidated) {
            reactHostImpl.m20742D0();
        }
        if (reactHostImpl.useDevSupport) {
            reactHostImpl.stateTracker.m11450a(str, "DevSupportManager cleanup");
            reactHostImpl.getDevSupportManager().mo598m();
        }
        C2946b c2946b = (C2946b) reactHostImpl.bridgelessReactContextRef.m20931c();
        if (c2946b == null) {
            reactHostImpl2 = reactHostImpl;
            str3 = str;
            m20747F1(reactHostImpl2, str3, "ReactContext is null. Destroy reason: " + str2, null, 4, null);
        } else {
            reactHostImpl2 = reactHostImpl;
            str3 = str;
        }
        reactHostImpl2.stateTracker.m11450a(str3, "Move ReactHost to onHostDestroy()");
        reactHostImpl2.reactLifecycleStateManager.m11465b(c2946b);
        return C3139n.f11180g.m12234r(reactInstance);
    }

    /* JADX INFO: renamed from: R1 */
    private final void m20772R1(String method, ReactInstance reactInstance) {
        this.stateTracker.m11450a(method, "Stopping all React Native surfaces");
        synchronized (this.attachedSurfaces) {
            try {
                for (C2959h0 c2959h0 : this.attachedSurfaces) {
                    reactInstance.m20906B(c2959h0);
                    c2959h0.m11473e();
                }
                Unit unit = Unit.f30640a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S0 */
    public static final C3139n m20774S0(Function2 function2, ReactHostImpl reactHostImpl, String str, C3139n task) {
        Intrinsics.checkNotNullParameter(task, "task");
        ReactInstance reactInstance = (ReactInstance) function2.invoke(task, "2: Stopping surfaces");
        if (reactInstance == null) {
            m20747F1(reactHostImpl, str, "Skipping surface shutdown: ReactInstance null", null, 4, null);
            return task;
        }
        reactHostImpl.m20772R1(str, reactInstance);
        synchronized (reactHostImpl.attachedSurfaces) {
            reactHostImpl.attachedSurfaces.clear();
            Unit unit = Unit.f30640a;
        }
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T0 */
    public static final C3139n m20776T0(Function2 function2, ReactHostImpl reactHostImpl, String str, String str2, C3139n task) {
        ReactHostImpl reactHostImpl2;
        String str3;
        Intrinsics.checkNotNullParameter(task, "task");
        function2.invoke(task, "3: Destroying ReactContext");
        Iterator it = reactHostImpl.beforeDestroyListeners.iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
        C2946b c2946b = (C2946b) reactHostImpl.bridgelessReactContextRef.m20931c();
        if (c2946b == null) {
            reactHostImpl2 = reactHostImpl;
            str3 = str;
            m20747F1(reactHostImpl2, str3, "ReactContext is null. Destroy reason: " + str2, null, 4, null);
        } else {
            reactHostImpl2 = reactHostImpl;
            str3 = str;
        }
        reactHostImpl2.stateTracker.m11450a(str3, "Destroying MemoryPressureRouter");
        reactHostImpl2.getMemoryPressureRouter().m20557b(reactHostImpl2.context);
        if (c2946b != null) {
            reactHostImpl2.stateTracker.m11450a(str3, "Resetting ReactContext ref");
            reactHostImpl2.bridgelessReactContextRef.m20933e();
            reactHostImpl2.stateTracker.m11450a(str3, "Destroying ReactContext");
            c2946b.destroy();
        }
        reactHostImpl2.m20759L1(null);
        C8332c.m35878b();
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T1 */
    public static final Unit m20777T1(ReactHostImpl reactHostImpl, String str, C2959h0 c2959h0, ReactInstance reactInstance) {
        Intrinsics.checkNotNullParameter(reactInstance, "reactInstance");
        reactHostImpl.stateTracker.m11450a(str, "Execute");
        reactInstance.m20906B(c2959h0);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U0 */
    public static final C3139n m20779U0(Function2 function2, ReactHostImpl reactHostImpl, String str, C3139n task) {
        ReactHostImpl reactHostImpl2;
        String str2;
        Intrinsics.checkNotNullParameter(task, "task");
        ReactInstance reactInstance = (ReactInstance) function2.invoke(task, "4: Destroying ReactInstance");
        if (reactInstance == null) {
            reactHostImpl2 = reactHostImpl;
            str2 = str;
            m20747F1(reactHostImpl2, str2, "Skipping ReactInstance.destroy(): ReactInstance null", null, 4, null);
        } else {
            reactHostImpl2 = reactHostImpl;
            str2 = str;
            reactHostImpl2.stateTracker.m11450a(str2, "Resetting ReactInstance ptr");
            reactHostImpl2.reactInstance = null;
            reactHostImpl2.stateTracker.m11450a(str2, "Destroying ReactInstance");
            reactInstance.m20907m();
        }
        reactHostImpl2.stateTracker.m11450a(str2, "Resetting start/destroy task ref");
        reactHostImpl2.startTask = null;
        reactHostImpl2.destroyTask = null;
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V0 */
    public static final Void m20781V0(ReactHostImpl reactHostImpl, String str, String str2, C3139n task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.m12214v()) {
            Exception excM12210r = task.m12210r();
            if (excM12210r == null) {
                throw new IllegalStateException("Required value was null.");
            }
            reactHostImpl.m20745E1(str, "React destruction failed. ReactInstance task faulted. Fault reason: " + excM12210r.getMessage() + ". Destroy reason: " + str2, task.m12210r());
        }
        if (!task.m12212t()) {
            return null;
        }
        m20747F1(reactHostImpl, str, "React destruction failed. ReactInstance task cancelled. Destroy reason: " + str2, null, 4, null);
        return null;
    }

    /* JADX INFO: renamed from: V1 */
    private final C3139n m20782V1() {
        return m20784W1(0, 4);
    }

    /* JADX INFO: renamed from: W1 */
    private final C3139n m20784W1(final int tryNum, final int maxTries) {
        ReactHostImpl reactHostImpl;
        C3139n c3139n = this.reloadTask;
        if (c3139n != null) {
            this.stateTracker.m11450a("waitThenCallGetOrCreateReactInstanceTaskWithRetries", "React Native is reloading. Return reload task.");
            return c3139n;
        }
        C3139n c3139n2 = this.destroyTask;
        if (c3139n2 == null) {
            reactHostImpl = this;
        } else {
            if (tryNum < maxTries) {
                this.stateTracker.m11450a("waitThenCallGetOrCreateReactInstanceTaskWithRetries", "React Native is tearing down.Wait for teardown to finish, before trying again (try count = " + tryNum + ").");
                return c3139n2.m12204B(new InterfaceC3126a() { // from class: Y3.V
                    @Override // p304Z3.InterfaceC3126a
                    /* JADX INFO: renamed from: b */
                    public final Object mo11443b(C3139n c3139n3) {
                        return ReactHostImpl.m20787X1(this.f10513a, tryNum, maxTries, c3139n3);
                    }
                }, this.bgExecutor);
            }
            reactHostImpl = this;
            m20747F1(reactHostImpl, "waitThenCallGetOrCreateReactInstanceTaskWithRetries", "React Native is tearing down. Not wait for teardown to finish: reached max retries.", null, 4, null);
        }
        return reactHostImpl.m20791Z0();
    }

    /* JADX INFO: renamed from: X0 */
    private final C3139n m20786X0() {
        return C3139n.f11180g.m12231h(new Callable() { // from class: Y3.j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ReactHostImpl.m20789Y0(this.f10563a);
            }
        }, this.bgExecutor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X1 */
    public static final C3139n m20787X1(ReactHostImpl reactHostImpl, int i10, int i11, C3139n it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return reactHostImpl.m20784W1(i10 + 1, i11);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y0 */
    public static final C3139n m20789Y0(ReactHostImpl reactHostImpl) {
        return reactHostImpl.m20782V1();
    }

    /* JADX INFO: renamed from: Z0 */
    private final C3139n m20791Z0() {
        final String str = "getOrCreateReactInstanceTask()";
        C2945a0.m11449b(this.stateTracker, "getOrCreateReactInstanceTask()", null, 2, null);
        return (C3139n) this.createReactInstanceTaskRef.m20932d(new C4795a.a() { // from class: Y3.r
            @Override // com.facebook.react.runtime.C4795a.a
            public final Object get() {
                return ReactHostImpl.m20793a1(this.f10584a, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a1 */
    public static final C3139n m20793a1(final ReactHostImpl reactHostImpl, final String str) {
        reactHostImpl.stateTracker.m11450a(str, "Start");
        AbstractC6007a.m25536b(!reactHostImpl.hostInvalidated, "Cannot start a new ReactInstance on an invalidated ReactHost");
        ReactMarker.logMarker(ReactMarkerConstants.REACT_BRIDGELESS_LOADING_START, 1);
        C3139n c3139nM12216y = reactHostImpl.m20754J0().m12216y(new InterfaceC3126a() { // from class: Y3.z
            @Override // p304Z3.InterfaceC3126a
            /* JADX INFO: renamed from: b */
            public final Object mo11443b(C3139n c3139n) {
                return ReactHostImpl.m20796b1(this.f10610a, str, c3139n);
            }
        }, reactHostImpl.bgExecutor);
        c3139nM12216y.m12208l(new C4786e(new Function1() { // from class: Y3.A
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReactHostImpl.m20804f1(this.f10474a, str, (C3139n) obj);
            }
        }), reactHostImpl.uiExecutor);
        return C3139n.m12203z(c3139nM12216y, new InterfaceC3126a() { // from class: Y3.C
            @Override // p304Z3.InterfaceC3126a
            /* JADX INFO: renamed from: b */
            public final Object mo11443b(C3139n c3139n) {
                return ReactHostImpl.m20808h1(c3139n);
            }
        }, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b1 */
    public static final C4783b m20796b1(final ReactHostImpl reactHostImpl, final String str, C3139n task) {
        Intrinsics.checkNotNullParameter(task, "task");
        Object objM12211s = task.m12211s();
        if (objM12211s == null) {
            throw new IllegalStateException("Required value was null.");
        }
        C2946b c2946b = (C2946b) reactHostImpl.bridgelessReactContextRef.m20932d(new C4795a.a() { // from class: Y3.D
            @Override // com.facebook.react.runtime.C4795a.a
            public final Object get() {
                return ReactHostImpl.m20798c1(this.f10478a, str);
            }
        });
        c2946b.setJSExceptionHandler(reactHostImpl.getDevSupportManager());
        reactHostImpl.stateTracker.m11450a(str, "Creating ReactInstance");
        ReactInstance reactInstance = new ReactInstance(c2946b, reactHostImpl.reactHostDelegate, reactHostImpl.componentFactory, reactHostImpl.getDevSupportManager(), new QueueThreadExceptionHandler() { // from class: Y3.E
            @Override // com.facebook.react.bridge.queue.QueueThreadExceptionHandler
            public final void handleException(Exception exc) {
                ReactHostImpl.m20800d1(this.f10480a, exc);
            }
        }, reactHostImpl.useDevSupport, reactHostImpl.m20864W0());
        reactHostImpl.reactInstance = reactInstance;
        MemoryPressureListener memoryPressureListenerM20831s0 = reactHostImpl.m20831s0(reactInstance);
        reactHostImpl.memoryPressureListener = memoryPressureListenerM20831s0;
        reactHostImpl.getMemoryPressureRouter().m20556a(memoryPressureListenerM20831s0);
        reactInstance.m20917w();
        reactHostImpl.stateTracker.m11450a(str, "Loading JS Bundle");
        reactInstance.m20918y((JSBundleLoader) objM12211s);
        reactHostImpl.stateTracker.m11450a(str, "DevSupportManager.onNewReactContextCreated()");
        reactHostImpl.getDevSupportManager().mo602q(c2946b);
        c2946b.runOnJSQueueThread(new Runnable() { // from class: Y3.F
            @Override // java.lang.Runnable
            public final void run() {
                ReactHostImpl.m20802e1();
            }
        });
        return new C4783b(reactInstance, c2946b, reactHostImpl.reloadTask != null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c1 */
    public static final C2946b m20798c1(ReactHostImpl reactHostImpl, String str) {
        reactHostImpl.stateTracker.m11450a(str, "Creating BridgelessReactContext");
        return new C2946b(reactHostImpl.context, reactHostImpl);
    }

    private final String captureScreenshot(String format, int quality) {
        Window window;
        Bitmap.CompressFormat compressFormat;
        Activity activityM20850F0 = m20850F0();
        if (activityM20850F0 == null || (window = activityM20850F0.getWindow()) == null) {
            return null;
        }
        View rootView = window.getDecorView().getRootView();
        int width = rootView.getWidth();
        int height = rootView.getHeight();
        if (width <= 0 || height <= 0) {
            return null;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        rootView.draw(new Canvas(bitmapCreateBitmap));
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (Intrinsics.m34617b(format, "jpeg")) {
            compressFormat = Bitmap.CompressFormat.JPEG;
        } else if (Intrinsics.m34617b(format, "webp")) {
            compressFormat = Build.VERSION.SDK_INT >= 30 ? Bitmap.CompressFormat.WEBP_LOSSY : Bitmap.CompressFormat.WEBP;
        } else {
            compressFormat = Bitmap.CompressFormat.PNG;
        }
        if (quality < 0 || quality >= 101) {
            quality = 80;
        }
        bitmapCreateBitmap.compress(compressFormat, quality, byteArrayOutputStream);
        bitmapCreateBitmap.recycle();
        return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d1 */
    public static final void m20800d1(ReactHostImpl reactHostImpl, Exception e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        reactHostImpl.m20885w1(e10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e1 */
    public static final void m20802e1() {
        ReactMarker.logMarker(ReactMarkerConstants.REACT_BRIDGELESS_LOADING_END, 1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f1 */
    public static final Unit m20804f1(final ReactHostImpl reactHostImpl, String str, final C3139n task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.m12214v()) {
            reactHostImpl.uiExecutor.execute(new Runnable() { // from class: Y3.H
                @Override // java.lang.Runnable
                public final void run() {
                    ReactHostImpl.m20806g1(this.f10482a, task);
                }
            });
            return Unit.f30640a;
        }
        Object objM12211s = task.m12211s();
        if (objM12211s == null) {
            throw new IllegalStateException("Required value was null.");
        }
        C4783b c4783b = (C4783b) objM12211s;
        ReactContext reactContextM20888a = c4783b.m20888a();
        boolean zM20890c = c4783b.m20890c();
        boolean z10 = reactHostImpl.reactLifecycleStateManager.m11464a() == LifecycleState.RESUMED;
        if (!zM20890c || z10) {
            reactHostImpl.reactLifecycleStateManager.m11468e(reactContextM20888a, reactHostImpl.m20850F0());
        } else {
            reactHostImpl.reactLifecycleStateManager.m11467d(reactContextM20888a, reactHostImpl.m20850F0());
        }
        reactHostImpl.stateTracker.m11450a(str, "Executing ReactInstanceEventListeners");
        Iterator it = reactHostImpl.reactInstanceEventListeners.iterator();
        while (it.hasNext()) {
            ((InterfaceC5017y) it.next()).mo20554a(reactContextM20888a);
        }
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public static final void m20805g0(ReactHostImpl reactHostImpl) {
        UiThreadUtil.assertOnUiThread();
        InterfaceC2147a interfaceC2147a = reactHostImpl.defaultHardwareBackBtnHandler;
        if (interfaceC2147a != null) {
            interfaceC2147a.mo8222a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g1 */
    public static final void m20806g1(ReactHostImpl reactHostImpl, C3139n c3139n) {
        Exception excM12210r = c3139n.m12210r();
        if (excM12210r == null) {
            throw new IllegalStateException("Required value was null.");
        }
        reactHostImpl.m20885w1(excM12210r);
    }

    private final Map<String, String> getHostMetadata() {
        return C4764a.m20709f(this.context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public static final void m20807h0(ReactHostImpl reactHostImpl, String str, C3140o c3140o, boolean z10) {
        reactHostImpl.stateTracker.m11450a(str, "Async result = " + z10);
        c3140o.m12238d(Boolean.valueOf(z10));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h1 */
    public static final ReactInstance m20808h1(C3139n task) {
        Intrinsics.checkNotNullParameter(task, "task");
        Object objM12211s = task.m12211s();
        if (objM12211s != null) {
            return ((C4783b) objM12211s).m20889b();
        }
        throw new IllegalStateException("Required value was null.");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public static final C3139n m20809i0(ReactHostImpl reactHostImpl, C3139n task) {
        Intrinsics.checkNotNullParameter(task, "task");
        Object objM12211s = task.m12211s();
        if (objM12211s != null) {
            return ((Boolean) objM12211s).booleanValue() ? reactHostImpl.m20737B1() : C3139n.f11180g.m12234r(reactHostImpl.reactHostDelegate.getJsBundleLoader());
        }
        throw new IllegalStateException("Required value was null.");
    }

    /* JADX INFO: renamed from: i1 */
    private final C3139n m20810i1(final String reason) {
        final String str = "getOrCreateReloadTask()";
        C2945a0.m11449b(this.stateTracker, "getOrCreateReloadTask()", null, 2, null);
        C3139n c3139n = this.reloadTask;
        if (c3139n != null) {
            return c3139n;
        }
        final Function2 function2M20843y0 = m20843y0("Reload", "getOrCreateReloadTask()", reason);
        this.stateTracker.m11450a("getOrCreateReloadTask()", "Resetting createReactInstance task ref");
        C3139n c3139nM12209o = ((C3139n) this.createReactInstanceTaskRef.m20930b()).m12209o(new InterfaceC3126a() { // from class: Y3.k
            @Override // p304Z3.InterfaceC3126a
            /* JADX INFO: renamed from: b */
            public final Object mo11443b(C3139n c3139n2) {
                return ReactHostImpl.m20812j1(this.f10564a, str, function2M20843y0, reason, c3139n2);
            }
        }, this.uiExecutor).m12209o(new InterfaceC3126a() { // from class: Y3.l
            @Override // p304Z3.InterfaceC3126a
            /* JADX INFO: renamed from: b */
            public final Object mo11443b(C3139n c3139n2) {
                return ReactHostImpl.m20813k1(function2M20843y0, this, str, c3139n2);
            }
        }, this.bgExecutor).m12209o(new InterfaceC3126a() { // from class: Y3.m
            @Override // p304Z3.InterfaceC3126a
            /* JADX INFO: renamed from: b */
            public final Object mo11443b(C3139n c3139n2) {
                return ReactHostImpl.m20815l1(function2M20843y0, this, str, c3139n2);
            }
        }, this.uiExecutor).m12209o(new InterfaceC3126a() { // from class: Y3.n
            @Override // p304Z3.InterfaceC3126a
            /* JADX INFO: renamed from: b */
            public final Object mo11443b(C3139n c3139n2) {
                return ReactHostImpl.m20817m1(function2M20843y0, this, str, c3139n2);
            }
        }, this.bgExecutor).m12209o(new InterfaceC3126a() { // from class: Y3.o
            @Override // p304Z3.InterfaceC3126a
            /* JADX INFO: renamed from: b */
            public final Object mo11443b(C3139n c3139n2) {
                return ReactHostImpl.m20818n1(function2M20843y0, this, str, c3139n2);
            }
        }, this.bgExecutor).m12209o(new InterfaceC3126a() { // from class: Y3.p
            @Override // p304Z3.InterfaceC3126a
            /* JADX INFO: renamed from: b */
            public final Object mo11443b(C3139n c3139n2) {
                return ReactHostImpl.m20820o1(this.f10580a, str, reason, c3139n2);
            }
        }, this.bgExecutor);
        this.reloadTask = c3139nM12209o;
        return c3139nM12209o;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j1 */
    public static final C3139n m20812j1(ReactHostImpl reactHostImpl, String str, Function2 function2, String str2, C3139n task) {
        ReactHostImpl reactHostImpl2;
        String str3;
        Intrinsics.checkNotNullParameter(task, "task");
        reactHostImpl.stateTracker.m11450a(str, "Starting React Native reload");
        ReactInstance reactInstance = (ReactInstance) function2.invoke(task, "1: Starting reload");
        reactHostImpl.m20863U1(reactInstance);
        C2946b c2946b = (C2946b) reactHostImpl.bridgelessReactContextRef.m20931c();
        if (c2946b == null) {
            reactHostImpl2 = reactHostImpl;
            str3 = str;
            m20747F1(reactHostImpl2, str3, "ReactContext is null. Reload reason: " + str2, null, 4, null);
        } else {
            reactHostImpl2 = reactHostImpl;
            str3 = str;
        }
        if (c2946b != null && reactHostImpl2.reactLifecycleStateManager.m11464a() == LifecycleState.RESUMED) {
            reactHostImpl2.stateTracker.m11450a(str3, "Calling ReactContext.onHostPause()");
            c2946b.onHostPause();
        }
        return C3139n.f11180g.m12234r(reactInstance);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k1 */
    public static final C3139n m20813k1(Function2 function2, ReactHostImpl reactHostImpl, String str, C3139n task) {
        Intrinsics.checkNotNullParameter(task, "task");
        ReactInstance reactInstance = (ReactInstance) function2.invoke(task, "2: Surface shutdown");
        if (reactInstance == null) {
            m20747F1(reactHostImpl, str, "Skipping surface shutdown: ReactInstance null", null, 4, null);
            return task;
        }
        reactHostImpl.m20772R1(str, reactInstance);
        return task;
    }

    /* JADX INFO: renamed from: l0 */
    private final C3139n m20814l0(final String callingMethod, Executor executor, final Function1 runnable) {
        return m20786X0().m12216y(new InterfaceC3126a() { // from class: Y3.U
            @Override // p304Z3.InterfaceC3126a
            /* JADX INFO: renamed from: b */
            public final Object mo11443b(C3139n c3139n) {
                return ReactHostImpl.m20816m0(this.f10510a, callingMethod, runnable, c3139n);
            }
        }, executor);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l1 */
    public static final C3139n m20815l1(Function2 function2, ReactHostImpl reactHostImpl, String str, C3139n task) {
        Intrinsics.checkNotNullParameter(task, "task");
        function2.invoke(task, "3: Destroying ReactContext");
        Iterator it = reactHostImpl.beforeDestroyListeners.iterator();
        while (it.hasNext()) {
            ((Function0) it.next()).invoke();
        }
        MemoryPressureListener memoryPressureListener = reactHostImpl.memoryPressureListener;
        if (memoryPressureListener != null) {
            reactHostImpl.stateTracker.m11450a(str, "Removing memory pressure listener");
            reactHostImpl.getMemoryPressureRouter().m20558d(memoryPressureListener);
        }
        C2946b c2946b = (C2946b) reactHostImpl.bridgelessReactContextRef.m20931c();
        if (c2946b != null) {
            reactHostImpl.stateTracker.m11450a(str, "Resetting ReactContext ref");
            reactHostImpl.bridgelessReactContextRef.m20933e();
            reactHostImpl.stateTracker.m11450a(str, "Destroying ReactContext");
            c2946b.destroy();
        }
        if (reactHostImpl.useDevSupport && c2946b != null) {
            reactHostImpl.stateTracker.m11450a(str, "Calling DevSupportManager.onReactInstanceDestroyed(reactContext)");
            reactHostImpl.getDevSupportManager().mo585F(c2946b);
        }
        return task;
    }

    private final void loadNetworkResource(String url, InspectorNetworkRequestListener listener) {
        C0010e.m21a(url, listener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public static final Void m20816m0(ReactHostImpl reactHostImpl, String str, Function1 function1, C3139n task) {
        Intrinsics.checkNotNullParameter(task, "task");
        ReactInstance reactInstance = (ReactInstance) task.m12211s();
        if (reactInstance != null) {
            function1.invoke(reactInstance);
            return null;
        }
        m20747F1(reactHostImpl, "callAfterGetOrCreateReactInstance(" + str + ")", "Execute: reactInstance is null. Dropping work.", null, 4, null);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m1 */
    public static final C3139n m20817m1(Function2 function2, ReactHostImpl reactHostImpl, String str, C3139n task) {
        ReactHostImpl reactHostImpl2;
        String str2;
        Intrinsics.checkNotNullParameter(task, "task");
        ReactInstance reactInstance = (ReactInstance) function2.invoke(task, "4: Destroying ReactInstance");
        if (reactInstance == null) {
            reactHostImpl2 = reactHostImpl;
            str2 = str;
            m20747F1(reactHostImpl2, str2, "Skipping ReactInstance.destroy(): ReactInstance null", null, 4, null);
        } else {
            reactHostImpl2 = reactHostImpl;
            str2 = str;
            reactHostImpl2.stateTracker.m11450a(str2, "Resetting ReactInstance ptr");
            reactHostImpl2.reactInstance = null;
            reactHostImpl2.stateTracker.m11450a(str2, "Destroying ReactInstance");
            reactInstance.m20907m();
        }
        reactHostImpl2.stateTracker.m11450a(str2, "Resetting start task ref");
        reactHostImpl2.startTask = null;
        return reactHostImpl2.m20791Z0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n1 */
    public static final C3139n m20818n1(Function2 function2, ReactHostImpl reactHostImpl, String str, C3139n task) {
        Intrinsics.checkNotNullParameter(task, "task");
        ReactInstance reactInstance = (ReactInstance) function2.invoke(task, "5: Restarting surfaces");
        if (reactInstance == null) {
            m20747F1(reactHostImpl, str, "Skipping surface restart: ReactInstance null", null, 4, null);
            return task;
        }
        reactHostImpl.m20765O1(str, reactInstance);
        return task;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0 */
    public static final Unit m20819o0(String str, String str2, NativeArray nativeArray, ReactInstance reactInstance) {
        Intrinsics.checkNotNullParameter(reactInstance, "reactInstance");
        reactInstance.callFunctionOnModule(str, str2, nativeArray);
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o1 */
    public static final C3139n m20820o1(ReactHostImpl reactHostImpl, String str, String str2, C3139n task) {
        ReactHostImpl reactHostImpl2;
        String str3;
        Intrinsics.checkNotNullParameter(task, "task");
        if (task.m12214v()) {
            Exception excM12210r = task.m12210r();
            if (excM12210r == null) {
                throw new IllegalStateException("Required value was null.");
            }
            reactHostImpl.m20745E1(str, "Error during reload. ReactInstance task faulted. Fault reason: " + excM12210r.getMessage() + ". Reload reason: " + str2, task.m12210r());
        }
        if (task.m12212t()) {
            reactHostImpl2 = reactHostImpl;
            str3 = str;
            m20747F1(reactHostImpl2, str3, "Error during reload. ReactInstance task cancelled. Reload reason: " + str2, null, 4, null);
        } else {
            reactHostImpl2 = reactHostImpl;
            str3 = str;
        }
        reactHostImpl2.stateTracker.m11450a(str3, "Resetting reload task ref");
        reactHostImpl2.reloadTask = null;
        return task;
    }

    /* JADX INFO: renamed from: p0 */
    private final C3139n m20822p0(final String callingMethod, Executor executor, final Function1 runnable) {
        return ((C3139n) this.createReactInstanceTaskRef.m20929a()).m12216y(new InterfaceC3126a() { // from class: Y3.g
            @Override // p304Z3.InterfaceC3126a
            /* JADX INFO: renamed from: b */
            public final Object mo11443b(C3139n c3139n) {
                return ReactHostImpl.m20828r0(this.f10542a, callingMethod, runnable, c3139n);
            }
        }, executor);
    }

    /* JADX INFO: renamed from: p1 */
    private final C3139n m20823p1() {
        C3139n c3139n = this.startTask;
        if (c3139n != null) {
            return c3139n;
        }
        this.stateTracker.m11450a("getOrCreateStartTask()", "Schedule");
        if (C9327a.f34962b) {
            AbstractC6007a.m25536b(C1219i.m4569a(), "enableBridgelessArchitecture FeatureFlag must be set to start ReactNative.");
            AbstractC6007a.m25536b(C1219i.m4570b(), "enableFabricRenderer FeatureFlag must be set to start ReactNative.");
            AbstractC6007a.m25536b(C1219i.m4573e(), "useTurboModules FeatureFlag must be set to start ReactNative.");
        }
        if (C9327a.f34966f) {
            AbstractC6007a.m25536b(!C1219i.m4571c(), "useFabricInterop FeatureFlag must be false when UNSTABLE_ENABLE_MINIFY_LEGACY_ARCHITECTURE == true.");
            AbstractC6007a.m25536b(!C1219i.m4572d(), "useTurboModuleInterop FeatureFlag must be false when UNSTABLE_ENABLE_MINIFY_LEGACY_ARCHITECTURE == true.");
        }
        C3139n c3139nM12209o = m20782V1().m12209o(new InterfaceC3126a() { // from class: Y3.S
            @Override // p304Z3.InterfaceC3126a
            /* JADX INFO: renamed from: b */
            public final Object mo11443b(C3139n c3139n2) {
                return ReactHostImpl.m20826q1(this.f10506a, c3139n2);
            }
        }, this.bgExecutor);
        this.startTask = c3139nM12209o;
        return c3139nM12209o;
    }

    /* JADX INFO: renamed from: q0 */
    static /* synthetic */ C3139n m20825q0(ReactHostImpl reactHostImpl, String str, Executor executor, Function1 function1, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            executor = C3139n.f11181h;
        }
        return reactHostImpl.m20822p0(str, executor, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q1 */
    public static final C3139n m20826q1(ReactHostImpl reactHostImpl, C3139n task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (!task.m12214v()) {
            return task.m12215w();
        }
        final Exception excM12210r = task.m12210r();
        if (excM12210r == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (reactHostImpl.useDevSupport) {
            reactHostImpl.getDevSupportManager().handleException(excM12210r);
        } else {
            reactHostImpl.reactHostDelegate.mo11460c(excM12210r);
        }
        return C3139n.m12200p(reactHostImpl.m20768Q0("getOrCreateStartTask() failure: " + excM12210r.getMessage(), excM12210r), new InterfaceC3126a() { // from class: Y3.h
            @Override // p304Z3.InterfaceC3126a
            /* JADX INFO: renamed from: b */
            public final Object mo11443b(C3139n c3139n) {
                return ReactHostImpl.m20829r1(excM12210r, c3139n);
            }
        }, null, 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0 */
    public static final Boolean m20828r0(ReactHostImpl reactHostImpl, String str, Function1 function1, C3139n task) {
        boolean z10;
        Intrinsics.checkNotNullParameter(task, "task");
        ReactInstance reactInstance = (ReactInstance) task.m12211s();
        if (reactInstance == null) {
            m20747F1(reactHostImpl, "callWithExistingReactInstance(" + str + ")", "Execute: reactInstance is null. Dropping work.", null, 4, null);
            z10 = false;
        } else {
            function1.invoke(reactInstance);
            z10 = true;
        }
        return Boolean.valueOf(z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r1 */
    public static final C3139n m20829r1(Exception exc, C3139n it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return C3139n.f11180g.m12233q(exc);
    }

    /* JADX INFO: renamed from: s0 */
    private final MemoryPressureListener m20831s0(ReactInstance reactInstance) {
        final WeakReference weakReference = new WeakReference(reactInstance);
        return new MemoryPressureListener() { // from class: Y3.K
            @Override // com.facebook.react.bridge.MemoryPressureListener
            public final void handleMemoryPressure(int i10) {
                ReactHostImpl.m20833t0(this.f10492a, weakReference, i10);
            }
        };
    }

    private final void setEmulatedMedia(final String colorScheme) {
        UiThreadUtil.runOnUiThread(new Runnable() { // from class: Y3.q
            @Override // java.lang.Runnable
            public final void run() {
                ReactHostImpl.m20761M1(colorScheme);
            }
        });
    }

    private final void setPausedInDebuggerMessage(String message) {
        if (message == null) {
            getDevSupportManager().mo593h();
        } else {
            getDevSupportManager().mo590e(message, new C4787f());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t0 */
    public static final void m20833t0(ReactHostImpl reactHostImpl, final WeakReference weakReference, final int i10) {
        reactHostImpl.bgExecutor.execute(new Runnable() { // from class: Y3.Q
            @Override // java.lang.Runnable
            public final void run() {
                ReactHostImpl.m20835u0(weakReference, i10);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u0 */
    public static final void m20835u0(WeakReference weakReference, int i10) {
        ReactInstance reactInstance = (ReactInstance) weakReference.get();
        if (reactInstance != null) {
            reactInstance.m20915u(i10);
        }
    }

    /* JADX INFO: renamed from: v0 */
    private final ReactHostInspectorTarget m20837v0() {
        final ReactHostInspectorTarget reactHostInspectorTarget = new ReactHostInspectorTarget(this);
        reactHostInspectorTarget.registerTracingStateListener(new TracingStateListener() { // from class: Y3.L
            @Override // com.facebook.react.devsupport.inspector.TracingStateListener
            public final void onStateChanged(TracingState tracingState, boolean z10) {
                ReactHostImpl.m20839w0(this.f10494a, reactHostInspectorTarget, tracingState, z10);
            }
        });
        return reactHostInspectorTarget;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w0 */
    public static final void m20839w0(ReactHostImpl reactHostImpl, final ReactHostInspectorTarget reactHostInspectorTarget, TracingState state, boolean z10) {
        Intrinsics.checkNotNullParameter(state, "state");
        int i10 = C4784c.f19073a[state.ordinal()];
        if (i10 != 1 && i10 != 2) {
            if (i10 != 3) {
                throw new C8206k();
            }
            FrameTimingsObserver frameTimingsObserver = reactHostImpl.frameTimingsObserver;
            if (frameTimingsObserver != null) {
                frameTimingsObserver.stop();
            }
            reactHostImpl.frameTimingsObserver = null;
            return;
        }
        if (InspectorFlags.getFrameRecordingEnabled()) {
            FrameTimingsObserver frameTimingsObserver2 = new FrameTimingsObserver(z10, new Function1() { // from class: Y3.O
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ReactHostImpl.m20841x0(reactHostInspectorTarget, (FrameTimingSequence) obj);
                }
            });
            Activity activityM20850F0 = reactHostImpl.m20850F0();
            frameTimingsObserver2.setCurrentWindow(activityM20850F0 != null ? activityM20850F0.getWindow() : null);
            frameTimingsObserver2.start();
            reactHostImpl.frameTimingsObserver = frameTimingsObserver2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x0 */
    public static final Unit m20841x0(ReactHostInspectorTarget reactHostInspectorTarget, FrameTimingSequence frameTimingsSequence) {
        Intrinsics.checkNotNullParameter(frameTimingsSequence, "frameTimingsSequence");
        reactHostInspectorTarget.recordFrameTimings(frameTimingsSequence);
        return Unit.f30640a;
    }

    /* JADX INFO: renamed from: y0 */
    private final Function2 m20843y0(final String tag, final String method, final String reason) {
        return new Function2() { // from class: Y3.y
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ReactHostImpl.m20845z0(this.f10606a, tag, reason, method, (C3139n) obj, (String) obj2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z0 */
    public static final ReactInstance m20845z0(ReactHostImpl reactHostImpl, String str, String str2, String str3, C3139n task, String stage) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(stage, "stage");
        ReactInstance reactInstance = (ReactInstance) task.m12211s();
        ReactInstance reactInstance2 = reactHostImpl.reactInstance;
        String str4 = "Stage: " + stage;
        String str5 = str + " reason: " + str2;
        if (task.m12214v()) {
            Exception excM12210r = task.m12210r();
            if (excM12210r == null) {
                throw new IllegalStateException("Required value was null.");
            }
            m20747F1(reactHostImpl, str3, str + ": ReactInstance task faulted. " + str4 + ". " + ("Fault reason: " + excM12210r.getMessage()) + ". " + str5, null, 4, null);
            return reactInstance2;
        }
        if (task.m12212t()) {
            m20747F1(reactHostImpl, str3, str + ": ReactInstance task cancelled. " + str4 + ". " + str5, null, 4, null);
            return reactInstance2;
        }
        if (reactInstance == null) {
            m20747F1(reactHostImpl, str3, str + ": ReactInstance task returned null. " + str4 + ". " + str5, null, 4, null);
            return reactInstance2;
        }
        if (reactInstance2 != null && !Intrinsics.m34617b(reactInstance, reactInstance2)) {
            m20747F1(reactHostImpl, str3, str + ": Detected two different ReactInstances. Returning old. " + str4 + ". " + str5, null, 4, null);
        }
        return reactInstance;
    }

    /* JADX INFO: renamed from: z1 */
    private final C3139n m20846z1() {
        final String str = "isMetroRunning()";
        C2945a0.m11449b(this.stateTracker, "isMetroRunning()", null, 2, null);
        final C3140o c3140o = new C3140o();
        getDevSupportManager().mo609x(new InterfaceC0147h() { // from class: Y3.N
            @Override // p016B3.InterfaceC0147h
            /* JADX INFO: renamed from: a */
            public final void mo613a(boolean z10) {
                ReactHostImpl.m20807h0(this.f10499a, str, c3140o, z10);
            }
        });
        return c3140o.m12235a();
    }

    /* JADX INFO: renamed from: A0 */
    public InterfaceC0855a m20847A0(final String reason, final Exception ex) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        return C3139n.f11180g.m12231h(new Callable() { // from class: Y3.i
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ReactHostImpl.m20736B0(this.f10552a, reason, ex);
            }
        }, this.bgExecutor);
    }

    /* JADX INFO: renamed from: A1 */
    public final boolean m20848A1(String moduleName) {
        boolean z10;
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        synchronized (this.attachedSurfaces) {
            try {
                Set set = this.attachedSurfaces;
                z10 = false;
                if (set == null || !set.isEmpty()) {
                    Iterator it = set.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.m34617b(((C2959h0) it.next()).m11477j(), moduleName)) {
                            z10 = true;
                            break;
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z10;
    }

    /* JADX INFO: renamed from: E0 */
    public final void m20849E0(C2959h0 surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        C2945a0.m11449b(this.stateTracker, "detachSurface(surfaceId = " + surface.m11480m() + ")", null, 2, null);
        synchronized (this.attachedSurfaces) {
            this.attachedSurfaces.remove(surface);
        }
    }

    /* JADX INFO: renamed from: F0 */
    public final Activity m20850F0() {
        return (Activity) this.activity.get();
    }

    /* JADX INFO: renamed from: G0 */
    public final InterfaceC2147a m20851G0() {
        return new InterfaceC2147a() { // from class: Y3.P
            @Override // p208R3.InterfaceC2147a
            /* JADX INFO: renamed from: a */
            public final void mo8222a() {
                ReactHostImpl.m20805g0(this.f10503a);
            }
        };
    }

    /* JADX INFO: renamed from: G1 */
    public final C3139n m20852G1(final int segmentId, final String path, final Callback callback) {
        Intrinsics.checkNotNullParameter(path, "path");
        final String str = "registerSegment(segmentId = \"" + segmentId + "\", path = \"" + path + "\")";
        this.stateTracker.m11450a(str, "Schedule");
        return m20825q0(this, str, null, new Function1() { // from class: Y3.J
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReactHostImpl.m20750H1(this.f10487a, str, segmentId, path, callback, (ReactInstance) obj);
            }
        }, 2, null);
    }

    /* JADX INFO: renamed from: H0 */
    public final EventDispatcher m20853H0() {
        EventDispatcher eventDispatcherM20908n;
        ReactInstance reactInstance = this.reactInstance;
        return (reactInstance == null || (eventDispatcherM20908n = reactInstance.m20908n()) == null) ? C6454b.f24902a : eventDispatcherM20908n;
    }

    /* JADX INFO: renamed from: I0 */
    public final JavaScriptContextHolder m20854I0() {
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.getJavaScriptContextHolder();
        }
        return null;
    }

    /* JADX INFO: renamed from: K0 */
    public final CallInvokerHolder m20855K0() {
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.getJSCallInvokerHolder();
        }
        m20747F1(this, "getJSCallInvokerHolder()", "Tried to get JSCallInvokerHolder while instance is not ready", null, 4, null);
        return null;
    }

    /* JADX INFO: renamed from: L0 */
    public final Activity m20856L0() {
        WeakReference weakReference = (WeakReference) this.lastUsedActivityRef.get();
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    /* JADX INFO: renamed from: M0, reason: from getter */
    public ComponentCallbacks2C4676h getMemoryPressureRouter() {
        return this.memoryPressureRouter;
    }

    /* JADX INFO: renamed from: N0 */
    public final NativeModule m20858N0(Class nativeModuleInterface) {
        Intrinsics.checkNotNullParameter(nativeModuleInterface, "nativeModuleInterface");
        if (!C9327a.f34966f && Intrinsics.m34617b(nativeModuleInterface, UIManagerModule.class)) {
            ReactSoftExceptionLogger.logSoftExceptionVerbose("ReactHost", new ReactNoCrashSoftException("getNativeModule(UIManagerModule.class) cannot be called when the bridge is disabled"));
        }
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.m20911q(nativeModuleInterface);
        }
        return null;
    }

    /* JADX INFO: renamed from: O0 */
    public final NativeModule m20859O0(String nativeModuleName) {
        Intrinsics.checkNotNullParameter(nativeModuleName, "nativeModuleName");
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.m20912r(nativeModuleName);
        }
        return null;
    }

    /* JADX INFO: renamed from: P0 */
    public final Collection m20860P0() {
        Collection collectionM20913s;
        ReactInstance reactInstance = this.reactInstance;
        return (reactInstance == null || (collectionM20913s = reactInstance.m20913s()) == null) ? CollectionsKt.m34527m() : collectionM20913s;
    }

    /* JADX INFO: renamed from: P1 */
    public final InterfaceC0855a m20861P1(final C2959h0 surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        final String str = "startSurface(surfaceId = " + surface.m11480m() + ")";
        this.stateTracker.m11450a(str, "Schedule");
        m20875k0(surface);
        return m20814l0(str, this.bgExecutor, new Function1() { // from class: Y3.M
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReactHostImpl.m20769Q1(this.f10496a, str, surface, (ReactInstance) obj);
            }
        });
    }

    /* JADX INFO: renamed from: S1 */
    public final InterfaceC0855a m20862S1(final C2959h0 surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        final String str = "stopSurface(surfaceId = " + surface.m11480m() + ")";
        this.stateTracker.m11450a(str, "Schedule");
        m20849E0(surface);
        return m20822p0(str, this.bgExecutor, new Function1() { // from class: Y3.T
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReactHostImpl.m20777T1(this.f10507a, str, surface, (ReactInstance) obj);
            }
        }).m12215w();
    }

    /* JADX INFO: renamed from: U1 */
    public final void m20863U1(ReactInstance reactInstance) {
        if (reactInstance != null) {
            if (InspectorFlags.getFuseboxEnabled()) {
                ReactHostInspectorTarget reactHostInspectorTarget = this.reactHostInspectorTarget;
                boolean z10 = false;
                if (reactHostInspectorTarget != null && reactHostInspectorTarget.isValid()) {
                    z10 = true;
                }
                AbstractC6007a.m25536b(z10, "Host inspector target destroyed before instance was unregistered");
            }
            reactInstance.unregisterFromInspector();
        }
    }

    /* JADX INFO: renamed from: W0 */
    public final ReactHostInspectorTarget m20864W0() {
        if (this.reactHostInspectorTarget == null && InspectorFlags.getFuseboxEnabled()) {
            this.reactHostInspectorTarget = m20837v0();
        }
        return this.reactHostInspectorTarget;
    }

    @Override // com.facebook.react.InterfaceC5016x
    /* JADX INFO: renamed from: a */
    public boolean mo20865a() {
        DeviceEventManagerModule deviceEventManagerModule;
        UiThreadUtil.assertOnUiThread();
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance == null || (deviceEventManagerModule = (DeviceEventManagerModule) reactInstance.m20911q(DeviceEventManagerModule.class)) == null) {
            return false;
        }
        deviceEventManagerModule.emitHardwareBackPressed();
        return true;
    }

    @Override // com.facebook.react.InterfaceC5016x
    /* JADX INFO: renamed from: c */
    public InterfaceC0855a mo20866c(final String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        return C3139n.f11180g.m12231h(new Callable() { // from class: Y3.B
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ReactHostImpl.m20752I1(this.f10476a, reason);
            }
        }, this.bgExecutor);
    }

    @Override // com.facebook.react.InterfaceC5016x
    /* JADX INFO: renamed from: d */
    public InterfaceC0934a mo20867d(Context context, String moduleName, Bundle initialProps) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        C2959h0 c2959h0 = new C2959h0(context, moduleName, initialProps);
        C2961i0 c2961i0 = new C2961i0(context, c2959h0);
        c2961i0.setShouldLogContentAppeared(true);
        c2959h0.m11472d(c2961i0);
        c2959h0.m11471c(this);
        return c2959h0;
    }

    @Override // com.facebook.react.InterfaceC5016x
    /* JADX INFO: renamed from: e */
    public void mo20868e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ReactContext reactContextMo20873j = mo20873j();
        if (reactContextMo20873j != null) {
            if (C1212b.m4556o()) {
                float fM21282j = C4878z.m21282j(1.0d);
                C4842e.m21124f(reactContextMo20873j);
                if (fM21282j != C4878z.m21282j(1.0d)) {
                    synchronized (this.attachedSurfaces) {
                        try {
                            Iterator it = this.attachedSurfaces.iterator();
                            while (it.hasNext()) {
                                C2961i0 c2961i0Mo3536a = ((C2959h0) it.next()).mo3536a();
                                if (c2961i0Mo3536a != null) {
                                    c2961i0Mo3536a.requestLayout();
                                }
                            }
                            Unit unit = Unit.f30640a;
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                }
            }
            AppearanceModule appearanceModule = (AppearanceModule) reactContextMo20873j.getNativeModule(AppearanceModule.class);
            if (appearanceModule != null) {
                appearanceModule.onConfigurationChanged(context);
            }
        }
    }

    @Override // com.facebook.react.InterfaceC5016x
    /* JADX INFO: renamed from: f */
    public void mo20869f(Activity activity) {
        C2945a0.m11449b(this.stateTracker, "onHostPause(activity)", null, 2, null);
        Activity activityM20850F0 = m20850F0();
        if (activityM20850F0 != null) {
            boolean z10 = activity == activityM20850F0;
            if (!z10) {
                String str = "Pausing an activity that is not the current activity, this is incorrect! Current activity: " + activityM20850F0.getClass().getSimpleName() + " Paused activity: " + (activity == null ? "null" : activity.getClass().getSimpleName());
                if (C1212b.m4532G()) {
                    AbstractC1026a.m3946H("ReactHost", "onHostPause(activity)", str);
                } else {
                    AbstractC6007a.m25536b(z10, str);
                }
            }
        }
        m20740C1(false);
        this.defaultHardwareBackBtnHandler = null;
        this.reactLifecycleStateManager.m11466c(mo20873j(), activityM20850F0);
    }

    @Override // com.facebook.react.InterfaceC5016x
    /* JADX INFO: renamed from: g */
    public void mo20870g(InterfaceC5017y listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.reactInstanceEventListeners.remove(listener);
    }

    @Override // com.facebook.react.InterfaceC5016x
    /* JADX INFO: renamed from: h */
    public void mo20871h(Activity activity) {
        C2945a0.m11449b(this.stateTracker, "onHostDestroy(activity)", null, 2, null);
        if (m20850F0() == activity) {
            m20740C1(false);
            m20743D1(mo20873j());
        }
    }

    @Override // com.facebook.react.InterfaceC5016x
    /* JADX INFO: renamed from: i */
    public LifecycleState mo20872i() {
        return this.reactLifecycleStateManager.m11464a();
    }

    @Override // com.facebook.react.InterfaceC5016x
    /* JADX INFO: renamed from: j */
    public ReactContext mo20873j() {
        return (ReactContext) this.bridgelessReactContextRef.m20931c();
    }

    @Override // com.facebook.react.InterfaceC5016x
    /* JADX INFO: renamed from: k */
    public void mo20874k(Activity activity, InterfaceC2147a defaultBackButtonImpl) {
        this.defaultHardwareBackBtnHandler = defaultBackButtonImpl;
        mo20878n(activity);
    }

    /* JADX INFO: renamed from: k0 */
    public final void m20875k0(C2959h0 surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        C2945a0.m11449b(this.stateTracker, "attachSurface(surfaceId = " + surface.m11480m() + ")", null, 2, null);
        synchronized (this.attachedSurfaces) {
            this.attachedSurfaces.add(surface);
        }
    }

    @Override // com.facebook.react.InterfaceC5016x
    /* JADX INFO: renamed from: l, reason: from getter */
    public InterfaceC0145f getDevSupportManager() {
        return this.devSupportManager;
    }

    @Override // com.facebook.react.InterfaceC5016x
    /* JADX INFO: renamed from: m */
    public void mo20877m(Activity activity) {
        C2945a0.m11449b(this.stateTracker, "onUserLeaveHint(activity)", null, 2, null);
        ReactContext reactContextMo20873j = mo20873j();
        if (reactContextMo20873j != null) {
            reactContextMo20873j.onUserLeaveHint(activity);
        }
    }

    @Override // com.facebook.react.InterfaceC5016x
    /* JADX INFO: renamed from: n */
    public void mo20878n(Activity activity) {
        C2945a0.m11449b(this.stateTracker, "onHostResume(activity)", null, 2, null);
        m20759L1(activity);
        FrameTimingsObserver frameTimingsObserver = this.frameTimingsObserver;
        if (frameTimingsObserver != null) {
            frameTimingsObserver.setCurrentWindow(activity != null ? activity.getWindow() : null);
        }
        m20740C1(true);
        this.reactLifecycleStateManager.m11467d(mo20873j(), activity);
    }

    /* JADX INFO: renamed from: n0 */
    public final C3139n m20879n0(final String moduleName, final String methodName, final NativeArray args) {
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(args, "args");
        return m20825q0(this, "callFunctionOnModule(\"" + moduleName + "\", \"" + methodName + "\")", null, new Function1() { // from class: Y3.I
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ReactHostImpl.m20819o0(moduleName, methodName, args, (ReactInstance) obj);
            }
        }, 2, null);
    }

    @Override // com.facebook.react.InterfaceC5016x
    /* JADX INFO: renamed from: o */
    public void mo20880o(InterfaceC5017y listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.reactInstanceEventListeners.add(listener);
    }

    @Override // com.facebook.react.InterfaceC5016x
    public void onActivityResult(Activity activity, int requestCode, int resultCode, Intent data) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        String str = "onActivityResult(activity = \"" + activity + "\", requestCode = \"" + requestCode + "\", resultCode = \"" + resultCode + "\", data = \"" + data + "\")";
        ReactContext reactContextMo20873j = mo20873j();
        if (reactContextMo20873j != null) {
            reactContextMo20873j.onActivityResult(activity, requestCode, resultCode, data);
        } else {
            m20747F1(this, str, "Tried to access onActivityResult while context is not ready", null, 4, null);
        }
    }

    @Override // com.facebook.react.InterfaceC5016x
    public void onNewIntent(Intent intent) {
        DeviceEventManagerModule deviceEventManagerModule;
        Intrinsics.checkNotNullParameter(intent, "intent");
        ReactContext reactContextMo20873j = mo20873j();
        if (reactContextMo20873j == null) {
            m20747F1(this, "onNewIntent(intent = \"" + intent + "\")", "Tried to access onNewIntent while context is not ready", null, 4, null);
            return;
        }
        String action = intent.getAction();
        Uri data = intent.getData();
        if (data != null && ((Intrinsics.m34617b("android.intent.action.VIEW", action) || Intrinsics.m34617b("android.nfc.action.NDEF_DISCOVERED", action)) && (deviceEventManagerModule = (DeviceEventManagerModule) reactContextMo20873j.getNativeModule(DeviceEventManagerModule.class)) != null)) {
            deviceEventManagerModule.emitNewIntentReceived(data);
        }
        reactContextMo20873j.onNewIntent(m20850F0(), intent);
    }

    @Override // com.facebook.react.InterfaceC5016x
    public void onWindowFocusChange(boolean hasFocus) {
        ReactContext reactContextMo20873j = mo20873j();
        if (reactContextMo20873j != null) {
            reactContextMo20873j.onWindowFocusChange(hasFocus);
            return;
        }
        m20747F1(this, "onWindowFocusChange(hasFocus = \"" + hasFocus + "\")", "Tried to access onWindowFocusChange while context is not ready", null, 4, null);
    }

    /* JADX INFO: renamed from: s1, reason: from getter */
    public final ReactHostInspectorTarget getReactHostInspectorTarget() {
        return this.reactHostInspectorTarget;
    }

    @Override // com.facebook.react.InterfaceC5016x
    public InterfaceC0855a start() {
        return C3139n.f11180g.m12231h(new Callable() { // from class: Y3.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ReactHostImpl.m20763N1(this.f10538a);
            }
        }, this.bgExecutor);
    }

    /* JADX INFO: renamed from: t1 */
    public ReactQueueConfiguration m20882t1() {
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.getReactQueueConfiguration();
        }
        return null;
    }

    /* JADX INFO: renamed from: u1 */
    public final RuntimeExecutor m20883u1() {
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.getBufferedRuntimeExecutor();
        }
        m20747F1(this, "getRuntimeExecutor()", "Tried to get runtime executor while instance is not ready", null, 4, null);
        return null;
    }

    /* JADX INFO: renamed from: v1 */
    public final FabricUIManager m20884v1() {
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.getFabricUIManager();
        }
        return null;
    }

    /* JADX INFO: renamed from: w1 */
    public final void m20885w1(Exception e10) {
        Intrinsics.checkNotNullParameter(e10, "e");
        String str = "handleHostException(message = \"" + e10.getMessage() + "\")";
        C2945a0.m11449b(this.stateTracker, str, null, 2, null);
        if (this.useDevSupport) {
            getDevSupportManager().handleException(e10);
        } else {
            this.reactHostDelegate.mo11460c(e10);
        }
        m20847A0(str, e10);
    }

    /* JADX INFO: renamed from: x1 */
    public final boolean m20886x1(Class nativeModuleInterface) {
        Intrinsics.checkNotNullParameter(nativeModuleInterface, "nativeModuleInterface");
        ReactInstance reactInstance = this.reactInstance;
        if (reactInstance != null) {
            return reactInstance.m20916v(nativeModuleInterface);
        }
        return false;
    }

    /* JADX INFO: renamed from: y1 */
    public final boolean m20887y1() {
        return this.reactInstance != null;
    }

    public /* synthetic */ ReactHostImpl(Context context, InterfaceC2952e interfaceC2952e, ComponentFactory componentFactory, Executor executor, Executor executor2, boolean z10, boolean z11, InterfaceC4591b0 interfaceC4591b0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, interfaceC2952e, componentFactory, (i10 & 8) != 0 ? Executors.newSingleThreadExecutor() : executor, (i10 & 16) != 0 ? C3139n.f11182i : executor2, z10, z11, (i10 & 128) != 0 ? null : interfaceC4591b0);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ReactHostImpl(Context context, InterfaceC2952e delegate, ComponentFactory componentFactory, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(componentFactory, "componentFactory");
        ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
        Intrinsics.checkNotNullExpressionValue(executorServiceNewSingleThreadExecutor, "newSingleThreadExecutor(...)");
        this(context, delegate, componentFactory, executorServiceNewSingleThreadExecutor, C3139n.f11182i, z10, z11, null, 128, null);
    }
}
