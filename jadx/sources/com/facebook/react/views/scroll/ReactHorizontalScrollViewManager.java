package com.facebook.react.views.scroll;

import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.RetryableMountingLayerException;
import com.facebook.react.uimanager.C4815N;
import com.facebook.react.uimanager.C4831X;
import com.facebook.react.uimanager.C4834a;
import com.facebook.react.uimanager.C4874v;
import com.facebook.react.uimanager.C4878z;
import com.facebook.react.uimanager.EnumC4800A;
import com.facebook.react.uimanager.EnumC4875w;
import com.facebook.react.uimanager.InterfaceC4830W;
import com.facebook.react.uimanager.ViewGroupManager;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p124K3.C1212b;
import p156N.AbstractC1618W;
import p160N3.InterfaceC1700a;
import p342c4.InterfaceC4073a;
import p342c4.InterfaceC4074b;
import p405h4.EnumC6718i;
import p405h4.EnumC6720k;
import p405h4.EnumC6729t;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0017\u0018\u0000 m2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0001nB\u0015\b\u0007\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u0004\u0018\u00010\u00022\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J)\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001eJ\u001f\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b\u001f\u0010\u001eJ\u001f\u0010\"\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010!\u001a\u00020 H\u0007¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010$\u001a\u00020\u001aH\u0007¢\u0006\u0004\b%\u0010\u001eJ\u001f\u0010'\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010&\u001a\u00020\u001aH\u0007¢\u0006\u0004\b'\u0010\u001eJ\u001f\u0010)\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010(\u001a\u00020 H\u0007¢\u0006\u0004\b)\u0010#J!\u0010+\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\b\u0010*\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b+\u0010,J!\u0010/\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\b\u0010.\u001a\u0004\u0018\u00010-H\u0007¢\u0006\u0004\b/\u00100J\u001f\u00102\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u00101\u001a\u00020\u001aH\u0007¢\u0006\u0004\b2\u0010\u001eJ\u001f\u00104\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u00103\u001a\u00020\u001aH\u0007¢\u0006\u0004\b4\u0010\u001eJ\u001f\u00106\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u00105\u001a\u00020\u001aH\u0007¢\u0006\u0004\b6\u0010\u001eJ\u001f\u00108\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u00107\u001a\u00020\u001aH\u0007¢\u0006\u0004\b8\u0010\u001eJ!\u0010:\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\b\u00109\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b:\u0010,J\u001f\u0010<\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010;\u001a\u00020\u001aH\u0007¢\u0006\u0004\b<\u0010\u001eJ!\u0010=\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010\rH\u0017¢\u0006\u0004\b=\u0010,J!\u0010>\u001a\u00020\u001c2\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b>\u0010\u001eJ)\u0010C\u001a\u00020\u001c2\u0006\u0010?\u001a\u00020\u00022\u0006\u0010A\u001a\u00020@2\b\u0010B\u001a\u0004\u0018\u00010-H\u0017¢\u0006\u0004\bC\u0010DJ)\u0010C\u001a\u00020\u001c2\u0006\u0010?\u001a\u00020\u00022\u0006\u0010A\u001a\u00020\r2\b\u0010B\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\bC\u0010EJ\u0017\u0010F\u001a\u00020\u001c2\u0006\u0010?\u001a\u00020\u0002H\u0016¢\u0006\u0004\bF\u0010GJ\u001f\u0010J\u001a\u00020\u001c2\u0006\u0010?\u001a\u00020\u00022\u0006\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bJ\u0010KJ\u001f\u0010M\u001a\u00020\u001c2\u0006\u0010?\u001a\u00020\u00022\u0006\u0010I\u001a\u00020LH\u0016¢\u0006\u0004\bM\u0010NJ\u001f\u0010P\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010O\u001a\u00020@H\u0007¢\u0006\u0004\bP\u0010QJ)\u0010T\u001a\u00020\u001c2\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010R\u001a\u00020@2\u0006\u0010S\u001a\u00020 H\u0007¢\u0006\u0004\bT\u0010UJ#\u0010W\u001a\u00020\u001c2\b\u0010\n\u001a\u0004\u0018\u00010\u00022\b\u0010V\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\bW\u0010,J)\u0010Y\u001a\u00020\u001c2\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010R\u001a\u00020@2\u0006\u0010X\u001a\u00020 H\u0007¢\u0006\u0004\bY\u0010UJ)\u0010Z\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010R\u001a\u00020@2\b\u0010O\u001a\u0004\u0018\u00010@H\u0007¢\u0006\u0004\bZ\u0010[J!\u0010]\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\\\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\b]\u0010,J\u001f\u0010^\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001aH\u0007¢\u0006\u0004\b^\u0010\u001eJ\u001f\u0010`\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020_H\u0007¢\u0006\u0004\b`\u0010aJ!\u0010c\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010bH\u0007¢\u0006\u0004\bc\u0010dJ!\u0010e\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\u001b\u001a\u0004\u0018\u00010bH\u0007¢\u0006\u0004\be\u0010dJ!\u0010g\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\b\u0010f\u001a\u0004\u0018\u00010\rH\u0007¢\u0006\u0004\bg\u0010,J\u001f\u0010i\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\u00022\u0006\u0010h\u001a\u00020@H\u0007¢\u0006\u0004\bi\u0010QJ!\u0010k\u001a\u00020\u001c2\b\u0010\n\u001a\u0004\u0018\u00010\u00022\u0006\u0010j\u001a\u00020\u001aH\u0007¢\u0006\u0004\bk\u0010\u001eR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010l¨\u0006o"}, m34231d2 = {"Lcom/facebook/react/views/scroll/ReactHorizontalScrollViewManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lcom/facebook/react/views/scroll/i;", "Lcom/facebook/react/views/scroll/m$b;", "Lcom/facebook/react/views/scroll/a;", "fpsListener", "<init>", "(Lcom/facebook/react/views/scroll/a;)V", "Lcom/facebook/react/uimanager/X;", "reactContext", "view", "prepareToRecycleView", "(Lcom/facebook/react/uimanager/X;Lcom/facebook/react/views/scroll/i;)Lcom/facebook/react/views/scroll/i;", "", "getName", "()Ljava/lang/String;", "context", "createViewInstance", "(Lcom/facebook/react/uimanager/X;)Lcom/facebook/react/views/scroll/i;", "Lcom/facebook/react/uimanager/N;", "props", "Lcom/facebook/react/uimanager/W;", "stateWrapper", "", "updateState", "(Lcom/facebook/react/views/scroll/i;Lcom/facebook/react/uimanager/N;Lcom/facebook/react/uimanager/W;)Ljava/lang/Object;", "", "value", "", "setScrollEnabled", "(Lcom/facebook/react/views/scroll/i;Z)V", "setShowsHorizontalScrollIndicator", "", "decelerationRate", "setDecelerationRate", "(Lcom/facebook/react/views/scroll/i;F)V", "disableIntervalMomentum", "setDisableIntervalMomentum", "scrollsChildToFocus", "setScrollsChildToFocus", "snapToInterval", "setSnapToInterval", "alignment", "setSnapToAlignment", "(Lcom/facebook/react/views/scroll/i;Ljava/lang/String;)V", "Lcom/facebook/react/bridge/ReadableArray;", "snapToOffsets", "setSnapToOffsets", "(Lcom/facebook/react/views/scroll/i;Lcom/facebook/react/bridge/ReadableArray;)V", "snapToStart", "setSnapToStart", "snapToEnd", "setSnapToEnd", "removeClippedSubviews", "setRemoveClippedSubviews", "sendMomentumEvents", "setSendMomentumEvents", "scrollPerfTag", "setScrollPerfTag", "pagingEnabled", "setPagingEnabled", "setOverScrollMode", "setNestedScrollEnabled", "scrollView", "", "commandId", "args", "receiveCommand", "(Lcom/facebook/react/views/scroll/i;ILcom/facebook/react/bridge/ReadableArray;)V", "(Lcom/facebook/react/views/scroll/i;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", "flashScrollIndicators", "(Lcom/facebook/react/views/scroll/i;)V", "Lcom/facebook/react/views/scroll/m$c;", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "scrollTo", "(Lcom/facebook/react/views/scroll/i;Lcom/facebook/react/views/scroll/m$c;)V", "Lcom/facebook/react/views/scroll/m$d;", "scrollToEnd", "(Lcom/facebook/react/views/scroll/i;Lcom/facebook/react/views/scroll/m$d;)V", "color", "setBottomFillColor", "(Lcom/facebook/react/views/scroll/i;I)V", FirebaseAnalytics.Param.INDEX, "borderRadius", "setBorderRadius", "(Lcom/facebook/react/views/scroll/i;IF)V", "borderStyle", "setBorderStyle", "width", "setBorderWidth", "setBorderColor", "(Lcom/facebook/react/views/scroll/i;ILjava/lang/Integer;)V", "overflow", "setOverflow", "setPersistentScrollbar", "Lcom/facebook/react/bridge/Dynamic;", "setFadingEdgeLength", "(Lcom/facebook/react/views/scroll/i;Lcom/facebook/react/bridge/Dynamic;)V", "Lcom/facebook/react/bridge/ReadableMap;", "setContentOffset", "(Lcom/facebook/react/views/scroll/i;Lcom/facebook/react/bridge/ReadableMap;)V", "setMaintainVisibleContentPosition", "pointerEventsStr", "setPointerEvents", "scrollEventThrottle", "setScrollEventThrottle", "horizontal", "setHorizontal", "Lcom/facebook/react/views/scroll/a;", "Companion", "a", "ReactAndroid_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
@InterfaceC1700a(name = ReactHorizontalScrollViewManager.REACT_CLASS)
public class ReactHorizontalScrollViewManager extends ViewGroupManager<ViewGroupOnHierarchyChangeListenerC4925i> implements AbstractC4929m.b {
    public static final String REACT_CLASS = "AndroidHorizontalScrollView";
    private final InterfaceC4917a fpsListener;

    /* JADX INFO: renamed from: com.facebook.react.views.scroll.ReactHorizontalScrollViewManager$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class C4912b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f19494a;

        static {
            int[] iArr = new int[ReadableType.values().length];
            try {
                iArr[ReadableType.Number.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ReadableType.Map.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f19494a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReactHorizontalScrollViewManager() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.InterfaceC4862o
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @InterfaceC4074b(customType = "Color", names = {"borderColor", "borderLeftColor", "borderRightColor", "borderTopColor", "borderBottomColor"})
    public final void setBorderColor(ViewGroupOnHierarchyChangeListenerC4925i view, int index, Integer color) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4834a.m21098t(view, EnumC6729t.ALL, color);
    }

    @InterfaceC4074b(defaultFloat = Float.NaN, names = {"borderRadius", "borderTopLeftRadius", "borderTopRightRadius", "borderBottomRightRadius", "borderBottomLeftRadius"})
    public final void setBorderRadius(ViewGroupOnHierarchyChangeListenerC4925i view, int index, float borderRadius) {
        if (view != null) {
            C4834a.m21099u(view, (EnumC6718i) EnumC6718i.m29489b().get(index), Float.isNaN(borderRadius) ? null : new C4874v(borderRadius, EnumC4875w.POINT));
        }
    }

    @InterfaceC4073a(name = "borderStyle")
    public final void setBorderStyle(ViewGroupOnHierarchyChangeListenerC4925i view, String borderStyle) {
        if (view != null) {
            C4834a.m21100v(view, borderStyle == null ? null : EnumC6720k.f26599a.m29496a(borderStyle));
        }
    }

    @InterfaceC4074b(defaultFloat = Float.NaN, names = {"borderWidth", "borderLeftWidth", "borderRightWidth", "borderTopWidth", "borderBottomWidth"})
    public final void setBorderWidth(ViewGroupOnHierarchyChangeListenerC4925i view, int index, float width) {
        if (view != null) {
            C4834a.m21101w(view, (EnumC6729t) EnumC6729t.m29532b().get(index), Float.valueOf(width));
        }
    }

    @InterfaceC4073a(customType = "Color", defaultInt = 0, name = "endFillColor")
    public final void setBottomFillColor(ViewGroupOnHierarchyChangeListenerC4925i view, int color) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setEndFillColor(color);
    }

    @InterfaceC4073a(name = "contentOffset")
    public final void setContentOffset(ViewGroupOnHierarchyChangeListenerC4925i view, ReadableMap value) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (value != null) {
            view.scrollTo((int) C4878z.m21280h(value.hasKey("x") ? value.getDouble("x") : 0.0d), (int) C4878z.m21280h(value.hasKey("y") ? value.getDouble("y") : 0.0d));
        } else {
            view.scrollTo(0, 0);
        }
    }

    @InterfaceC4073a(name = "decelerationRate")
    public final void setDecelerationRate(ViewGroupOnHierarchyChangeListenerC4925i view, float decelerationRate) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setDecelerationRate(decelerationRate);
    }

    @InterfaceC4073a(name = "disableIntervalMomentum")
    public final void setDisableIntervalMomentum(ViewGroupOnHierarchyChangeListenerC4925i view, boolean disableIntervalMomentum) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setDisableIntervalMomentum(disableIntervalMomentum);
    }

    @InterfaceC4073a(name = "fadingEdgeLength")
    public final void setFadingEdgeLength(ViewGroupOnHierarchyChangeListenerC4925i view, Dynamic value) {
        ReadableMap readableMapAsMap;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(value, "value");
        int i10 = C4912b.f19494a[value.getType().ordinal()];
        if (i10 == 1) {
            view.setFadingEdgeLengthStart(value.asInt());
            view.setFadingEdgeLengthEnd(value.asInt());
        } else if (i10 == 2 && (readableMapAsMap = value.asMap()) != null) {
            int i11 = (!readableMapAsMap.hasKey("start") || readableMapAsMap.getInt("start") <= 0) ? 0 : readableMapAsMap.getInt("start");
            int i12 = (!readableMapAsMap.hasKey("end") || readableMapAsMap.getInt("end") <= 0) ? 0 : readableMapAsMap.getInt("end");
            view.setFadingEdgeLengthStart(i11);
            view.setFadingEdgeLengthEnd(i12);
        }
        if (view.getFadingEdgeLengthStart() > 0 || view.getFadingEdgeLengthEnd() > 0) {
            view.setHorizontalFadingEdgeEnabled(true);
            view.setFadingEdgeLength(Math.round(C4878z.f19384a.m21288c(Math.max(view.getFadingEdgeLengthStart(), view.getFadingEdgeLengthEnd()))));
        } else {
            view.setHorizontalFadingEdgeEnabled(false);
            view.setFadingEdgeLength(0);
        }
    }

    @InterfaceC4073a(name = "maintainVisibleContentPosition")
    public final void setMaintainVisibleContentPosition(ViewGroupOnHierarchyChangeListenerC4925i view, ReadableMap value) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (value != null) {
            view.setMaintainVisibleContentPosition(C4922f.a.f19516c.m21408a(value));
        } else {
            view.setMaintainVisibleContentPosition(null);
        }
    }

    @InterfaceC4073a(name = "nestedScrollEnabled")
    public final void setNestedScrollEnabled(ViewGroupOnHierarchyChangeListenerC4925i view, boolean value) {
        if (view != null) {
            AbstractC1618W.m6126t0(view, value);
        }
    }

    @InterfaceC4073a(name = "overScrollMode")
    public void setOverScrollMode(ViewGroupOnHierarchyChangeListenerC4925i view, String value) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setOverScrollMode(C4930n.m21579q(value));
    }

    @InterfaceC4073a(name = "overflow")
    public final void setOverflow(ViewGroupOnHierarchyChangeListenerC4925i view, String overflow) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setOverflow(overflow);
    }

    @InterfaceC4073a(name = "pagingEnabled")
    public final void setPagingEnabled(ViewGroupOnHierarchyChangeListenerC4925i view, boolean pagingEnabled) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setPagingEnabled(pagingEnabled);
    }

    @InterfaceC4073a(name = "persistentScrollbar")
    public final void setPersistentScrollbar(ViewGroupOnHierarchyChangeListenerC4925i view, boolean value) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setScrollbarFadingEnabled(!value);
    }

    @InterfaceC4073a(name = "pointerEvents")
    public final void setPointerEvents(ViewGroupOnHierarchyChangeListenerC4925i view, String pointerEventsStr) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setPointerEvents(EnumC4800A.f19119a.m20953c(pointerEventsStr));
    }

    @InterfaceC4073a(name = "removeClippedSubviews")
    public final void setRemoveClippedSubviews(ViewGroupOnHierarchyChangeListenerC4925i view, boolean removeClippedSubviews) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setRemoveClippedSubviews(removeClippedSubviews);
    }

    @InterfaceC4073a(defaultBoolean = true, name = "scrollEnabled")
    public final void setScrollEnabled(ViewGroupOnHierarchyChangeListenerC4925i view, boolean value) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setScrollEnabled(value);
    }

    @InterfaceC4073a(name = "scrollEventThrottle")
    public final void setScrollEventThrottle(ViewGroupOnHierarchyChangeListenerC4925i view, int scrollEventThrottle) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setScrollEventThrottle(scrollEventThrottle);
    }

    @InterfaceC4073a(name = "scrollPerfTag")
    public final void setScrollPerfTag(ViewGroupOnHierarchyChangeListenerC4925i view, String scrollPerfTag) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setScrollPerfTag(scrollPerfTag);
    }

    @InterfaceC4073a(defaultBoolean = true, name = "scrollsChildToFocus")
    public final void setScrollsChildToFocus(ViewGroupOnHierarchyChangeListenerC4925i view, boolean scrollsChildToFocus) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setScrollsChildToFocus(scrollsChildToFocus);
    }

    @InterfaceC4073a(name = "sendMomentumEvents")
    public final void setSendMomentumEvents(ViewGroupOnHierarchyChangeListenerC4925i view, boolean sendMomentumEvents) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setSendMomentumEvents(sendMomentumEvents);
    }

    @InterfaceC4073a(defaultBoolean = true, name = "showsHorizontalScrollIndicator")
    public final void setShowsHorizontalScrollIndicator(ViewGroupOnHierarchyChangeListenerC4925i view, boolean value) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setHorizontalScrollBarEnabled(value);
    }

    @InterfaceC4073a(name = "snapToAlignment")
    public final void setSnapToAlignment(ViewGroupOnHierarchyChangeListenerC4925i view, String alignment) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setSnapToAlignment(C4930n.m21580r(alignment));
    }

    @InterfaceC4073a(name = "snapToEnd")
    public final void setSnapToEnd(ViewGroupOnHierarchyChangeListenerC4925i view, boolean snapToEnd) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setSnapToEnd(snapToEnd);
    }

    @InterfaceC4073a(name = "snapToInterval")
    public final void setSnapToInterval(ViewGroupOnHierarchyChangeListenerC4925i view, float snapToInterval) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setSnapInterval((int) (snapToInterval * C4878z.m21278d()));
    }

    @InterfaceC4073a(name = "snapToOffsets")
    public final void setSnapToOffsets(ViewGroupOnHierarchyChangeListenerC4925i view, ReadableArray snapToOffsets) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (snapToOffsets == null || snapToOffsets.size() == 0) {
            view.setSnapOffsets(null);
            return;
        }
        float fM21278d = C4878z.m21278d();
        ArrayList arrayList = new ArrayList();
        int size = snapToOffsets.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(Integer.valueOf((int) (snapToOffsets.getDouble(i10) * ((double) fM21278d))));
        }
        view.setSnapOffsets(arrayList);
    }

    @InterfaceC4073a(name = "snapToStart")
    public final void setSnapToStart(ViewGroupOnHierarchyChangeListenerC4925i view, boolean snapToStart) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setSnapToStart(snapToStart);
    }

    public /* synthetic */ ReactHorizontalScrollViewManager(InterfaceC4917a interfaceC4917a, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : interfaceC4917a);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public ViewGroupOnHierarchyChangeListenerC4925i createViewInstance(C4831X context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ViewGroupOnHierarchyChangeListenerC4925i(context, null);
    }

    @Override // com.facebook.react.views.scroll.AbstractC4929m.b
    public void flashScrollIndicators(ViewGroupOnHierarchyChangeListenerC4925i scrollView) {
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        scrollView.m21455x();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public ViewGroupOnHierarchyChangeListenerC4925i prepareToRecycleView(C4831X reactContext, ViewGroupOnHierarchyChangeListenerC4925i view) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        Intrinsics.checkNotNullParameter(view, "view");
        ViewGroupOnHierarchyChangeListenerC4925i viewGroupOnHierarchyChangeListenerC4925i = (ViewGroupOnHierarchyChangeListenerC4925i) super.prepareToRecycleView(reactContext, view);
        if (viewGroupOnHierarchyChangeListenerC4925i != null) {
            viewGroupOnHierarchyChangeListenerC4925i.m21446M();
        }
        return viewGroupOnHierarchyChangeListenerC4925i;
    }

    @Override // com.facebook.react.views.scroll.AbstractC4929m.b
    public void scrollTo(ViewGroupOnHierarchyChangeListenerC4925i scrollView, AbstractC4929m.c data) {
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        Intrinsics.checkNotNullParameter(data, "data");
        scrollView.m21454q();
        if (data.f19673c) {
            scrollView.mo21453d(data.f19671a, data.f19672b);
        } else {
            scrollView.scrollTo(data.f19671a, data.f19672b);
        }
    }

    @Override // com.facebook.react.views.scroll.AbstractC4929m.b
    public void scrollToEnd(ViewGroupOnHierarchyChangeListenerC4925i scrollView, AbstractC4929m.d data) {
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        Intrinsics.checkNotNullParameter(data, "data");
        View childAt = scrollView.getChildAt(0);
        if (childAt == null) {
            throw new RetryableMountingLayerException("scrollToEnd called on HorizontalScrollView without child");
        }
        int width = childAt.getWidth() + scrollView.getPaddingRight();
        scrollView.m21454q();
        if (data.f19674a) {
            scrollView.mo21453d(width, scrollView.getScrollY());
        } else {
            scrollView.scrollTo(width, scrollView.getScrollY());
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(ViewGroupOnHierarchyChangeListenerC4925i view, C4815N props, InterfaceC4830W stateWrapper) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(props, "props");
        Intrinsics.checkNotNullParameter(stateWrapper, "stateWrapper");
        view.setStateWrapper(stateWrapper);
        if (!C1212b.m4563v() && !C1212b.m4538M()) {
            return null;
        }
        C4930n.m21577o(view, stateWrapper);
        return null;
    }

    public ReactHorizontalScrollViewManager(InterfaceC4917a interfaceC4917a) {
        super(null, 1, null);
        if (C1212b.m4565x()) {
            setupViewRecycling();
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(ViewGroupOnHierarchyChangeListenerC4925i scrollView, int commandId, ReadableArray args) {
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        AbstractC4929m.f19670a.m21561b(this, scrollView, commandId, args);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(ViewGroupOnHierarchyChangeListenerC4925i scrollView, String commandId, ReadableArray args) {
        Intrinsics.checkNotNullParameter(scrollView, "scrollView");
        Intrinsics.checkNotNullParameter(commandId, "commandId");
        AbstractC4929m.f19670a.m21562c(this, scrollView, commandId, args);
    }

    @InterfaceC4073a(name = "horizontal")
    public final void setHorizontal(ViewGroupOnHierarchyChangeListenerC4925i view, boolean horizontal) {
    }
}
