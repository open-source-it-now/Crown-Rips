package com.facebook.react.views.view;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.DynamicFromObject;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.modules.appstate.AppStateModule;
import com.facebook.react.uimanager.C4804C;
import com.facebook.react.uimanager.C4831X;
import com.facebook.react.uimanager.C4834a;
import com.facebook.react.uimanager.C4837b0;
import com.facebook.react.uimanager.C4874v;
import com.facebook.react.uimanager.C4878z;
import com.facebook.react.uimanager.EnumC4800A;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;
import p124K3.C1212b;
import p160N3.InterfaceC1700a;
import p342c4.InterfaceC4073a;
import p342c4.InterfaceC4074b;
import p405h4.AbstractC6714e;
import p405h4.C6710a;
import p405h4.C6711b;
import p405h4.C6712c;
import p405h4.EnumC6718i;
import p405h4.EnumC6720k;
import p405h4.EnumC6729t;
import p462l8.AbstractC8213r;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b,\n\u0002\u0010%\n\u0002\b\t\b\u0017\u0018\u0000 k2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001lB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\t\u001a\u00020\b*\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J!\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0014\u0010\u0013J!\u0010\u0018\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001a\u0010\u0013J\u001f\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\u001c\u001a\u00020\u001bH\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ!\u0010 \u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00022\b\u0010\u001f\u001a\u0004\u0018\u00010\fH\u0017¢\u0006\u0004\b \u0010\u0010J\u001f\u0010\"\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u001bH\u0017¢\u0006\u0004\b\"\u0010\u001eJ!\u0010$\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00022\b\u0010#\u001a\u0004\u0018\u00010\fH\u0017¢\u0006\u0004\b$\u0010\u0010J!\u0010&\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00022\b\u0010%\u001a\u0004\u0018\u00010\fH\u0017¢\u0006\u0004\b&\u0010\u0010J!\u0010(\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00022\b\u0010'\u001a\u0004\u0018\u00010\fH\u0017¢\u0006\u0004\b(\u0010\u0010J!\u0010*\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00022\b\u0010)\u001a\u0004\u0018\u00010\fH\u0017¢\u0006\u0004\b*\u0010\u0010J\u001f\u0010,\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\bH\u0017¢\u0006\u0004\b,\u0010-J\u001f\u0010.\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\bH\u0017¢\u0006\u0004\b.\u0010-J\u001f\u0010/\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\bH\u0017¢\u0006\u0004\b/\u0010-J\u001f\u00100\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\bH\u0017¢\u0006\u0004\b0\u0010-J\u001f\u00101\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010+\u001a\u00020\bH\u0017¢\u0006\u0004\b1\u0010-J'\u00105\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u00102\u001a\u00020\b2\u0006\u00104\u001a\u000203H\u0017¢\u0006\u0004\b5\u00106J'\u00105\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u00102\u001a\u00020\b2\u0006\u00108\u001a\u000207H\u0017¢\u0006\u0004\b5\u00109J!\u0010;\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00022\b\u0010:\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b;\u0010<J\u001f\u0010>\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010=\u001a\u000203H\u0017¢\u0006\u0004\b>\u0010?J!\u0010A\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00022\b\u0010@\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\bA\u0010<J!\u0010C\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00022\b\u0010B\u001a\u0004\u0018\u00010\u0005H\u0017¢\u0006\u0004\bC\u0010DJ!\u0010F\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00022\b\u0010E\u001a\u0004\u0018\u00010\u0005H\u0017¢\u0006\u0004\bF\u0010DJ\u001f\u0010H\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010G\u001a\u00020\u001bH\u0017¢\u0006\u0004\bH\u0010\u001eJ'\u0010J\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u00102\u001a\u00020\b2\u0006\u0010I\u001a\u000207H\u0017¢\u0006\u0004\bJ\u00109J)\u0010L\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u00102\u001a\u00020\b2\b\u0010K\u001a\u0004\u0018\u00010\bH\u0017¢\u0006\u0004\bL\u0010MJ\u001f\u0010O\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010N\u001a\u00020\u001bH\u0017¢\u0006\u0004\bO\u0010\u001eJ\u001f\u0010Q\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010P\u001a\u00020\u001bH\u0017¢\u0006\u0004\bQ\u0010\u001eJ\u001f\u0010S\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010R\u001a\u00020\u001bH\u0017¢\u0006\u0004\bS\u0010\u001eJ!\u0010U\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00022\b\u0010T\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\bU\u0010<J\u001f\u0010W\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010V\u001a\u00020\u0006H\u0017¢\u0006\u0004\bW\u0010<J\u001f\u0010Y\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010X\u001a\u000207H\u0016¢\u0006\u0004\bY\u0010ZJ+\u0010]\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u00022\b\u0010[\u001a\u0004\u0018\u00010\f2\b\u0010\\\u001a\u0004\u0018\u00010\fH\u0014¢\u0006\u0004\b]\u0010^J\u000f\u0010_\u001a\u00020\u0006H\u0016¢\u0006\u0004\b_\u0010`J\u0017\u0010b\u001a\u00020\u00022\u0006\u0010a\u001a\u00020\u0015H\u0016¢\u0006\u0004\bb\u0010cJ\u001b\u0010e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0dH\u0016¢\u0006\u0004\be\u0010fJ)\u0010h\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010g\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0017¢\u0006\u0004\bh\u0010iJ)\u0010h\u001a\u00020\u000e2\u0006\u0010\u000b\u001a\u00020\u00022\u0006\u0010g\u001a\u00020\u00062\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\bh\u0010j¨\u0006m"}, m34231d2 = {"Lcom/facebook/react/views/view/ReactViewManager;", "Lcom/facebook/react/views/view/ReactClippingViewManager;", "Lcom/facebook/react/views/view/f;", "<init>", "()V", "Lcom/facebook/react/bridge/ReadableMap;", "", "key", "", "px", "(Lcom/facebook/react/bridge/ReadableMap;Ljava/lang/String;)I", "root", "Lcom/facebook/react/bridge/ReadableArray;", "args", "", "handleSetPressed", "(Lcom/facebook/react/views/view/f;Lcom/facebook/react/bridge/ReadableArray;)V", "handleHotspotUpdate", "handleFocus", "(Lcom/facebook/react/views/view/f;)V", "handleBlur", "Lcom/facebook/react/uimanager/X;", "reactContext", "view", "prepareToRecycleView", "(Lcom/facebook/react/uimanager/X;Lcom/facebook/react/views/view/f;)Lcom/facebook/react/views/view/f;", "onDropViewInstance", "", "accessible", "setAccessible", "(Lcom/facebook/react/views/view/f;Z)V", "nativeIds", "setAccessibilityOrder", "hasTVPreferredFocus", "setTVPreferredFocus", "backgroundImage", "setBackgroundImage", "backgroundSize", "setBackgroundSize", "backgroundPosition", "setBackgroundPosition", "backgroundRepeat", "setBackgroundRepeat", "viewId", "nextFocusDown", "(Lcom/facebook/react/views/view/f;I)V", "nextFocusForward", "nextFocusLeft", "nextFocusRight", "nextFocusUp", FirebaseAnalytics.Param.INDEX, "Lcom/facebook/react/bridge/Dynamic;", "rawBorderRadius", "setBorderRadius", "(Lcom/facebook/react/views/view/f;ILcom/facebook/react/bridge/Dynamic;)V", "", "borderRadius", "(Lcom/facebook/react/views/view/f;IF)V", "borderStyle", "setBorderStyle", "(Lcom/facebook/react/views/view/f;Ljava/lang/String;)V", "hitSlop", "setHitSlop", "(Lcom/facebook/react/views/view/f;Lcom/facebook/react/bridge/Dynamic;)V", "pointerEventsStr", "setPointerEvents", AppStateModule.APP_STATE_BACKGROUND, "setNativeBackground", "(Lcom/facebook/react/views/view/f;Lcom/facebook/react/bridge/ReadableMap;)V", "foreground", "setNativeForeground", "needsOffscreenAlphaCompositing", "setNeedsOffscreenAlphaCompositing", "width", "setBorderWidth", "color", "setBorderColor", "(Lcom/facebook/react/views/view/f;ILjava/lang/Integer;)V", "collapsable", "setCollapsable", "collapsableChildren", "setCollapsableChildren", "focusable", "setFocusable", "overflow", "setOverflow", "backfaceVisibility", "setBackfaceVisibility", "opacity", "setOpacity", "(Lcom/facebook/react/views/view/f;F)V", "transforms", "transformOrigin", "setTransformProperty", "(Lcom/facebook/react/views/view/f;Lcom/facebook/react/bridge/ReadableArray;Lcom/facebook/react/bridge/ReadableArray;)V", "getName", "()Ljava/lang/String;", "context", "createViewInstance", "(Lcom/facebook/react/uimanager/X;)Lcom/facebook/react/views/view/f;", "", "getCommandsMap", "()Ljava/util/Map;", "commandId", "receiveCommand", "(Lcom/facebook/react/views/view/f;ILcom/facebook/react/bridge/ReadableArray;)V", "(Lcom/facebook/react/views/view/f;Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V", "Companion", "a", "ReactAndroid_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
@InterfaceC1700a(name = ReactViewManager.REACT_CLASS)
public class ReactViewManager extends ReactClippingViewManager<C5007f> {
    private static final int CMD_HOTSPOT_UPDATE = 1;
    private static final int CMD_SET_PRESSED = 2;
    private static final String HOTSPOT_UPDATE_KEY = "hotspotUpdate";
    public static final String REACT_CLASS = "RCTView";
    private static final int[] SPACING_TYPES = {8, 0, 2, 1, 3, 4, 5, 9, 10, 11};

    /* JADX INFO: renamed from: com.facebook.react.views.view.ReactViewManager$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class C5001b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f19970a;

        static {
            int[] iArr = new int[ReadableType.values().length];
            try {
                iArr[ReadableType.Map.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ReadableType.Number.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ReadableType.Null.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f19970a = iArr;
        }
    }

    public ReactViewManager() {
        if (C1212b.m4567z() && Intrinsics.m34617b(getClass(), ReactViewManager.class)) {
            setupViewRecycling();
        }
    }

    private final void handleBlur(C5007f root) {
        if (C1212b.m4558q()) {
            root.m21958q();
        }
    }

    private final void handleFocus(C5007f root) {
        if (C1212b.m4558q()) {
            root.m21950A();
        }
    }

    private final void handleHotspotUpdate(C5007f root, ReadableArray args) {
        if (args == null || args.size() != 2) {
            throw new JSApplicationIllegalArgumentException("Illegal number of arguments for 'updateHotspot' command");
        }
        C4878z c4878z = C4878z.f19384a;
        root.drawableHotspotChanged(c4878z.m21286a(args.getDouble(0)), c4878z.m21286a(args.getDouble(1)));
    }

    private final void handleSetPressed(C5007f root, ReadableArray args) {
        if (args == null || args.size() != 1) {
            throw new JSApplicationIllegalArgumentException("Illegal number of arguments for 'setPressed' command");
        }
        root.setPressed(args.getBoolean(0));
    }

    /* JADX INFO: renamed from: px */
    private final int m21918px(ReadableMap readableMap, String str) {
        if (readableMap.hasKey(str)) {
            return (int) C4878z.f19384a.m21286a(readableMap.getDouble(str));
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setFocusable$lambda$3(C5007f c5007f, View view) {
        Context context = c5007f.getContext();
        Intrinsics.m34620e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        EventDispatcher eventDispatcherM21109b = C4837b0.m21109b((ReactContext) context);
        if (eventDispatcherM21109b != null) {
            eventDispatcherM21109b.mo21136b(new C5009h(C4837b0.m21112e(c5007f.getContext()), c5007f.getId()));
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Integer> getCommandsMap() {
        return AbstractC7944L.m34337m(AbstractC8213r.m35247a(HOTSPOT_UPDATE_KEY, 1), AbstractC8213r.m35247a("setPressed", 2));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @InterfaceC4073a(defaultInt = -1, name = "nextFocusDown")
    public void nextFocusDown(C5007f view, int viewId) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setNextFocusDownId(viewId);
    }

    @InterfaceC4073a(defaultInt = -1, name = "nextFocusForward")
    public void nextFocusForward(C5007f view, int viewId) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setNextFocusForwardId(viewId);
    }

    @InterfaceC4073a(defaultInt = -1, name = "nextFocusLeft")
    public void nextFocusLeft(C5007f view, int viewId) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setNextFocusLeftId(viewId);
    }

    @InterfaceC4073a(defaultInt = -1, name = "nextFocusRight")
    public void nextFocusRight(C5007f view, int viewId) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setNextFocusRightId(viewId);
    }

    @InterfaceC4073a(defaultInt = -1, name = "nextFocusUp")
    public void nextFocusUp(C5007f view, int viewId) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setNextFocusUpId(viewId);
    }

    @InterfaceC4073a(name = "experimental_accessibilityOrder")
    public void setAccessibilityOrder(C5007f view, ReadableArray nativeIds) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (C1212b.m4548g()) {
            int childCount = view.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = view.getChildAt(i10);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                C4804C.m20986b(childAt);
            }
            if (nativeIds == null) {
                view.setAxOrderList(null);
                return;
            }
            ArrayList arrayList = new ArrayList();
            int size = nativeIds.size();
            for (int i11 = 0; i11 < size; i11++) {
                String string = nativeIds.getString(i11);
                if (string != null) {
                    arrayList.add(string);
                }
            }
            view.setAxOrderList(arrayList);
        }
    }

    @InterfaceC4073a(name = "accessible")
    public void setAccessible(C5007f view, boolean accessible) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setFocusable(accessible);
    }

    @InterfaceC4073a(name = "backfaceVisibility")
    public void setBackfaceVisibility(C5007f view, String backfaceVisibility) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(backfaceVisibility, "backfaceVisibility");
        view.setBackfaceVisibility(backfaceVisibility);
    }

    @InterfaceC4073a(customType = "BackgroundImage", name = "experimental_backgroundImage")
    public void setBackgroundImage(C5007f view, ReadableArray backgroundImage) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (backgroundImage == null || backgroundImage.size() <= 0) {
            C4834a.m21094p(view, null);
            return;
        }
        ArrayList arrayList = new ArrayList(backgroundImage.size());
        int size = backgroundImage.size();
        for (int i10 = 0; i10 < size; i10++) {
            ReadableMap map = backgroundImage.getMap(i10);
            C6710a.a aVar = C6710a.f26546b;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            C6710a c6710aM29467a = aVar.m29467a(map, context);
            if (c6710aM29467a != null) {
                arrayList.add(c6710aM29467a);
            }
        }
        C4834a.m21094p(view, arrayList);
    }

    @InterfaceC4073a(customType = "BackgroundPosition", name = "experimental_backgroundPosition")
    public void setBackgroundPosition(C5007f view, ReadableArray backgroundPosition) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (backgroundPosition == null || backgroundPosition.size() <= 0) {
            C4834a.m21095q(view, null);
            return;
        }
        ArrayList arrayList = new ArrayList(backgroundPosition.size());
        int size = backgroundPosition.size();
        for (int i10 = 0; i10 < size; i10++) {
            C6711b c6711bM29472a = C6711b.f26548e.m29472a(backgroundPosition.getMap(i10));
            if (c6711bM29472a != null) {
                arrayList.add(c6711bM29472a);
            }
        }
        C4834a.m21095q(view, arrayList.isEmpty() ? null : arrayList);
    }

    @InterfaceC4073a(customType = "BackgroundRepeat", name = "experimental_backgroundRepeat")
    public void setBackgroundRepeat(C5007f view, ReadableArray backgroundRepeat) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (backgroundRepeat == null || backgroundRepeat.size() <= 0) {
            C4834a.m21096r(view, null);
            return;
        }
        ArrayList arrayList = new ArrayList(backgroundRepeat.size());
        int size = backgroundRepeat.size();
        for (int i10 = 0; i10 < size; i10++) {
            C6712c c6712cM29476a = C6712c.f26553c.m29476a(backgroundRepeat.getMap(i10));
            if (c6712cM29476a != null) {
                arrayList.add(c6712cM29476a);
            }
        }
        C4834a.m21096r(view, arrayList.isEmpty() ? null : arrayList);
    }

    @InterfaceC4073a(customType = "BackgroundSize", name = "experimental_backgroundSize")
    public void setBackgroundSize(C5007f view, ReadableArray backgroundSize) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (backgroundSize == null || backgroundSize.size() <= 0) {
            C4834a.m21097s(view, null);
            return;
        }
        ArrayList arrayList = new ArrayList(backgroundSize.size());
        int size = backgroundSize.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC6714e abstractC6714eM29478a = AbstractC6714e.f26562a.m29478a(backgroundSize.getDynamic(i10));
            if (abstractC6714eM29478a != null) {
                arrayList.add(abstractC6714eM29478a);
            }
        }
        C4834a.m21097s(view, arrayList.isEmpty() ? null : arrayList);
    }

    @InterfaceC4074b(customType = "Color", names = {"borderColor", "borderLeftColor", "borderRightColor", "borderTopColor", "borderBottomColor", "borderStartColor", "borderEndColor", "borderBlockColor", "borderBlockEndColor", "borderBlockStartColor"})
    public void setBorderColor(C5007f view, int index, Integer color) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4834a.m21098t(view, EnumC6729t.f26641a.m29534a(SPACING_TYPES[index]), color);
    }

    @InterfaceC4074b(names = {"borderRadius", "borderTopLeftRadius", "borderTopRightRadius", "borderBottomRightRadius", "borderBottomLeftRadius", "borderTopStartRadius", "borderTopEndRadius", "borderBottomStartRadius", "borderBottomEndRadius", "borderEndEndRadius", "borderEndStartRadius", "borderStartEndRadius", "borderStartStartRadius"})
    public void setBorderRadius(C5007f view, int index, Dynamic rawBorderRadius) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(rawBorderRadius, "rawBorderRadius");
        C4834a.m21099u(view, EnumC6718i.values()[index], C4874v.a.m21246b(C4874v.f19368c, rawBorderRadius, false, 2, null));
    }

    @InterfaceC4073a(name = "borderStyle")
    public void setBorderStyle(C5007f view, String borderStyle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4834a.m21100v(view, borderStyle == null ? null : EnumC6720k.f26599a.m29496a(borderStyle));
    }

    @InterfaceC4074b(defaultFloat = Float.NaN, names = {"borderWidth", "borderLeftWidth", "borderRightWidth", "borderTopWidth", "borderBottomWidth", "borderStartWidth", "borderEndWidth"})
    public void setBorderWidth(C5007f view, int index, float width) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4834a.m21101w(view, EnumC6729t.values()[index], Float.valueOf(width));
    }

    @InterfaceC4073a(name = "collapsable")
    public void setCollapsable(C5007f view, boolean collapsable) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @InterfaceC4073a(name = "collapsableChildren")
    public void setCollapsableChildren(C5007f view, boolean collapsableChildren) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @InterfaceC4073a(name = "focusable")
    public void setFocusable(final C5007f view, boolean focusable) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (focusable) {
            view.setOnClickListener(new View.OnClickListener() { // from class: com.facebook.react.views.view.g
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ReactViewManager.setFocusable$lambda$3(view, view2);
                }
            });
            view.setFocusable(true);
        } else {
            view.setOnClickListener(null);
            view.setClickable(false);
        }
    }

    @InterfaceC4073a(name = "hitSlop")
    public void setHitSlop(C5007f view, Dynamic hitSlop) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(hitSlop, "hitSlop");
        int i10 = C5001b.f19970a[hitSlop.getType().ordinal()];
        if (i10 == 1) {
            ReadableMap readableMapAsMap = hitSlop.asMap();
            if (readableMapAsMap == null) {
                view.setHitSlopRect(null);
                return;
            } else {
                view.setHitSlopRect(new Rect(m21918px(readableMapAsMap, "left"), m21918px(readableMapAsMap, "top"), m21918px(readableMapAsMap, "right"), m21918px(readableMapAsMap, "bottom")));
                return;
            }
        }
        if (i10 == 2) {
            int iM21286a = (int) C4878z.f19384a.m21286a(hitSlop.asDouble());
            view.setHitSlopRect(new Rect(iM21286a, iM21286a, iM21286a, iM21286a));
        } else {
            if (i10 == 3) {
                view.setHitSlopRect(null);
                return;
            }
            AbstractC1026a.m3944F("ReactNative", "Invalid type for 'hitSlop' value " + hitSlop.getType());
            view.setHitSlopRect(null);
        }
    }

    @InterfaceC4073a(name = "nativeBackgroundAndroid")
    public void setNativeBackground(C5007f view, ReadableMap background) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.m21955m(background);
    }

    @InterfaceC4073a(name = "nativeForegroundAndroid")
    public void setNativeForeground(C5007f view, ReadableMap foreground) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.m21956n(foreground);
    }

    @InterfaceC4073a(name = "needsOffscreenAlphaCompositing")
    public void setNeedsOffscreenAlphaCompositing(C5007f view, boolean needsOffscreenAlphaCompositing) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setNeedsOffscreenAlphaCompositing(needsOffscreenAlphaCompositing);
    }

    @InterfaceC4073a(name = "overflow")
    public void setOverflow(C5007f view, String overflow) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setOverflow(overflow);
    }

    @InterfaceC4073a(name = "pointerEvents")
    public void setPointerEvents(C5007f view, String pointerEventsStr) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setPointerEvents(EnumC4800A.f19119a.m20953c(pointerEventsStr));
        C5004c.m21923a(view, view.getPointerEvents());
    }

    @InterfaceC4073a(name = "hasTVPreferredFocus")
    public void setTVPreferredFocus(C5007f view, boolean hasTVPreferredFocus) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (hasTVPreferredFocus) {
            view.setFocusable(true);
            view.setFocusableInTouchMode(true);
            view.requestFocus();
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public C5007f createViewInstance(C4831X context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C5007f(context);
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(C5007f view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onDropViewInstance(view);
        view.m21957p();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public C5007f prepareToRecycleView(C4831X reactContext, C5007f view) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        Intrinsics.checkNotNullParameter(view, "view");
        view.setRemoveClippedSubviews(false);
        C5007f c5007f = (C5007f) super.prepareToRecycleView(reactContext, view);
        if (c5007f != null) {
            c5007f.mo21960w();
        }
        return c5007f;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setOpacity(C5007f view, float opacity) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setOpacityIfPossible(opacity);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setTransformProperty(C5007f view, ReadableArray transforms, ReadableArray transformOrigin) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.setTransformProperty(view, transforms, transformOrigin);
        view.m21951D();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(C5007f root, int commandId, ReadableArray args) {
        Intrinsics.checkNotNullParameter(root, "root");
        if (commandId == 1) {
            handleHotspotUpdate(root, args);
        } else {
            if (commandId != 2) {
                return;
            }
            handleSetPressed(root, args);
        }
    }

    public void setBorderRadius(C5007f view, int index, float borderRadius) {
        Intrinsics.checkNotNullParameter(view, "view");
        setBorderRadius(view, index, new DynamicFromObject(Float.valueOf(borderRadius)));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(C5007f root, String commandId, ReadableArray args) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(commandId, "commandId");
        switch (commandId.hashCode()) {
            case -1639565984:
                if (commandId.equals("setPressed")) {
                    handleSetPressed(root, args);
                    break;
                }
                break;
            case -399823752:
                if (commandId.equals(HOTSPOT_UPDATE_KEY)) {
                    handleHotspotUpdate(root, args);
                    break;
                }
                break;
            case 3027047:
                if (commandId.equals("blur")) {
                    handleBlur(root);
                    break;
                }
                break;
            case 97604824:
                if (commandId.equals("focus")) {
                    handleFocus(root);
                    break;
                }
                break;
        }
    }
}
