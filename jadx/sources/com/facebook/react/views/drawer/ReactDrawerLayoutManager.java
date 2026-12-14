package com.facebook.react.views.drawer;

import android.view.View;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.JSApplicationIllegalArgumentException;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.C4831X;
import com.facebook.react.uimanager.C4837b0;
import com.facebook.react.uimanager.C4878z;
import com.facebook.react.uimanager.InterfaceC4845f0;
import com.facebook.react.uimanager.ViewGroupManager;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;
import p160N3.InterfaceC1700a;
import p327b0.AbstractC3969a;
import p342c4.InterfaceC4073a;
import p444k4.C7844a;
import p444k4.InterfaceC7845b;
import p462l8.AbstractC8213r;
import p469m4.C8259a;
import p469m4.C8260b;
import p469m4.C8261c;
import p469m4.C8262d;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 B2\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u0003:\u0002CDB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\n\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0013\u0010\u0014J!\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\u0016\u0010\u000bJ\u001f\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0017H\u0007¢\u0006\u0004\b\u0016\u0010\u0018J\u001f\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ!\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001dJ!\u0010\u001e\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u0017¢\u0006\u0004\b\u001e\u0010\u000bJ\u0017\u0010\u001f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b!\u0010 J!\u0010\"\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u0017¢\u0006\u0004\b\"\u0010\u000bJ!\u0010$\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010#H\u0017¢\u0006\u0004\b$\u0010%J!\u0010&\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010#H\u0017¢\u0006\u0004\b&\u0010%J\u001f\u0010(\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010'\u001a\u00020\u0019H\u0016¢\u0006\u0004\b(\u0010\u001cJ\u000f\u0010*\u001a\u00020)H\u0016¢\u0006\u0004\b*\u0010+J\u001b\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020#0,H\u0016¢\u0006\u0004\b-\u0010.J)\u00102\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00022\u0006\u0010/\u001a\u00020#2\b\u00101\u001a\u0004\u0018\u000100H\u0017¢\u0006\u0004\b2\u00103J\u001b\u00105\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u0002040,H\u0016¢\u0006\u0004\b5\u0010.J\u001b\u00106\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u0002040,H\u0016¢\u0006\u0004\b6\u0010.J'\u0010;\u001a\u00020\t2\u0006\u00107\u001a\u00020\u00022\u0006\u00109\u001a\u0002082\u0006\u0010:\u001a\u00020#H\u0016¢\u0006\u0004\b;\u0010<J\u0015\u0010>\u001a\b\u0012\u0004\u0012\u00020\u00020=H\u0016¢\u0006\u0004\b>\u0010?R\u001a\u0010@\u001a\b\u0012\u0004\u0012\u00020\u00020=8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006E"}, m34231d2 = {"Lcom/facebook/react/views/drawer/ReactDrawerLayoutManager;", "Lcom/facebook/react/uimanager/ViewGroupManager;", "Lcom/facebook/react/views/drawer/a;", "Lk4/b;", "<init>", "()V", "view", "", "drawerPosition", "", "setDrawerPositionInternal", "(Lcom/facebook/react/views/drawer/a;Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", "Lcom/facebook/react/uimanager/X;", "reactContext", "addEventEmitters", "(Lcom/facebook/react/uimanager/X;Lcom/facebook/react/views/drawer/a;)V", "context", "createViewInstance", "(Lcom/facebook/react/uimanager/X;)Lcom/facebook/react/views/drawer/a;", "value", "setDrawerPosition", "Lcom/facebook/react/bridge/Dynamic;", "(Lcom/facebook/react/views/drawer/a;Lcom/facebook/react/bridge/Dynamic;)V", "", "width", "setDrawerWidth", "(Lcom/facebook/react/views/drawer/a;F)V", "(Lcom/facebook/react/views/drawer/a;Ljava/lang/Float;)V", "setDrawerLockMode", ReactDrawerLayoutManager.COMMAND_OPEN_DRAWER, "(Lcom/facebook/react/views/drawer/a;)V", ReactDrawerLayoutManager.COMMAND_CLOSE_DRAWER, "setKeyboardDismissMode", "", "setDrawerBackgroundColor", "(Lcom/facebook/react/views/drawer/a;Ljava/lang/Integer;)V", "setStatusBarBackgroundColor", "elevation", "setElevation", "", "needsCustomLayoutForChildren", "()Z", "", "getCommandsMap", "()Ljava/util/Map;", "commandId", "Lcom/facebook/react/bridge/ReadableArray;", "args", "receiveCommand", "(Lcom/facebook/react/views/drawer/a;ILcom/facebook/react/bridge/ReadableArray;)V", "", "getExportedViewConstants", "getExportedCustomDirectEventTypeConstants", "parent", "Landroid/view/View;", "child", FirebaseAnalytics.Param.INDEX, "addView", "(Lcom/facebook/react/views/drawer/a;Landroid/view/View;I)V", "Lcom/facebook/react/uimanager/f0;", "getDelegate", "()Lcom/facebook/react/uimanager/f0;", "delegate", "Lcom/facebook/react/uimanager/f0;", "Companion", "b", "a", "ReactAndroid_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
@InterfaceC1700a(name = ReactDrawerLayoutManager.REACT_CLASS)
public final class ReactDrawerLayoutManager extends ViewGroupManager<C4886a> implements InterfaceC7845b {
    public static final int CLOSE_DRAWER = 2;
    public static final String COMMAND_CLOSE_DRAWER = "closeDrawer";
    public static final String COMMAND_OPEN_DRAWER = "openDrawer";
    private static final String DRAWER_POSITION = "DrawerPosition";
    private static final String DRAWER_POSITION_LEFT = "Left";
    private static final String DRAWER_POSITION_RIGHT = "Right";
    public static final int OPEN_DRAWER = 1;
    public static final String REACT_CLASS = "AndroidDrawerLayout";
    private final InterfaceC4845f0 delegate;

    /* JADX INFO: renamed from: com.facebook.react.views.drawer.ReactDrawerLayoutManager$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C4885b implements AbstractC3969a.e {

        /* JADX INFO: renamed from: a */
        private final AbstractC3969a f19396a;

        /* JADX INFO: renamed from: b */
        private final EventDispatcher f19397b;

        public C4885b(AbstractC3969a drawerLayout, EventDispatcher eventDispatcher) {
            Intrinsics.checkNotNullParameter(drawerLayout, "drawerLayout");
            Intrinsics.checkNotNullParameter(eventDispatcher, "eventDispatcher");
            this.f19396a = drawerLayout;
            this.f19397b = eventDispatcher;
        }

        @Override // p327b0.AbstractC3969a.e
        /* JADX INFO: renamed from: a */
        public void mo18079a(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.f19397b.mo21136b(new C8260b(C4837b0.m21113f(this.f19396a), this.f19396a.getId()));
        }

        @Override // p327b0.AbstractC3969a.e
        /* JADX INFO: renamed from: b */
        public void mo18080b(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.f19397b.mo21136b(new C8259a(C4837b0.m21113f(this.f19396a), this.f19396a.getId()));
        }

        @Override // p327b0.AbstractC3969a.e
        /* JADX INFO: renamed from: c */
        public void mo18081c(int i10) {
            this.f19397b.mo21136b(new C8262d(C4837b0.m21113f(this.f19396a), this.f19396a.getId(), i10));
        }

        @Override // p327b0.AbstractC3969a.e
        /* JADX INFO: renamed from: d */
        public void mo18082d(View view, float f10) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.f19397b.mo21136b(new C8261c(C4837b0.m21113f(this.f19396a), this.f19396a.getId(), f10));
        }
    }

    public ReactDrawerLayoutManager() {
        super(null, 1, null);
        this.delegate = new C7844a(this);
    }

    private final void setDrawerPositionInternal(C4886a view, String drawerPosition) {
        if (Intrinsics.m34617b(drawerPosition, "left")) {
            view.setDrawerPosition$ReactAndroid_release(8388611);
            return;
        }
        if (Intrinsics.m34617b(drawerPosition, "right")) {
            view.setDrawerPosition$ReactAndroid_release(8388613);
            return;
        }
        AbstractC1026a.m3944F("ReactNative", "drawerPosition must be 'left' or 'right', received" + drawerPosition);
        view.setDrawerPosition$ReactAndroid_release(8388611);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Integer> getCommandsMap() {
        return AbstractC7944L.m34336l(AbstractC8213r.m35247a(COMMAND_OPEN_DRAWER, 1), AbstractC8213r.m35247a(COMMAND_CLOSE_DRAWER, 2));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public InterfaceC4845f0 getDelegate() {
        return this.delegate;
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new LinkedHashMap<>();
        }
        exportedCustomDirectEventTypeConstants.put("topDrawerSlide", AbstractC7944L.m34330f(AbstractC8213r.m35247a("registrationName", "onDrawerSlide")));
        exportedCustomDirectEventTypeConstants.put("topDrawerOpen", AbstractC7944L.m34330f(AbstractC8213r.m35247a("registrationName", "onDrawerOpen")));
        exportedCustomDirectEventTypeConstants.put("topDrawerClose", AbstractC7944L.m34330f(AbstractC8213r.m35247a("registrationName", "onDrawerClose")));
        exportedCustomDirectEventTypeConstants.put("topDrawerStateChanged", AbstractC7944L.m34330f(AbstractC8213r.m35247a("registrationName", "onDrawerStateChanged")));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedViewConstants() {
        return AbstractC7944L.m34330f(AbstractC8213r.m35247a(DRAWER_POSITION, AbstractC7944L.m34336l(AbstractC8213r.m35247a(DRAWER_POSITION_LEFT, 8388611), AbstractC8213r.m35247a(DRAWER_POSITION_RIGHT, 8388613))));
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.InterfaceC4864p
    public boolean needsCustomLayoutForChildren() {
        return true;
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager, com.facebook.react.uimanager.InterfaceC4862o
    public /* bridge */ /* synthetic */ void removeAllViews(View view) {
        super.removeAllViews(view);
    }

    @Override // p444k4.InterfaceC7845b
    @InterfaceC4073a(customType = "Color", name = "drawerBackgroundColor")
    public void setDrawerBackgroundColor(C4886a view, Integer value) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // p444k4.InterfaceC7845b
    @InterfaceC4073a(name = "keyboardDismissMode")
    public void setKeyboardDismissMode(C4886a view, String value) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // p444k4.InterfaceC7845b
    @InterfaceC4073a(customType = "Color", name = "statusBarBackgroundColor")
    public void setStatusBarBackgroundColor(C4886a view, Integer value) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void addEventEmitters(C4831X reactContext, C4886a view) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        Intrinsics.checkNotNullParameter(view, "view");
        EventDispatcher eventDispatcherM21109b = C4837b0.m21109b(reactContext);
        if (eventDispatcherM21109b == null) {
            return;
        }
        view.m18057a(new C4885b(view, eventDispatcherM21109b));
    }

    @Override // p444k4.InterfaceC7845b
    public void closeDrawer(C4886a view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.m21297W();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.ViewManager
    public C4886a createViewInstance(C4831X context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C4886a(context);
    }

    @Override // p444k4.InterfaceC7845b
    public void openDrawer(C4886a view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.m21298X();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void receiveCommand(C4886a view, int commandId, ReadableArray args) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (commandId == 1) {
            view.m21298X();
        } else {
            if (commandId != 2) {
                return;
            }
            view.m21297W();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0030, code lost:
    
        if (r4.equals("unlocked") != false) goto L25;
     */
    @Override // p444k4.InterfaceC7845b
    @InterfaceC4073a(name = "drawerLockMode")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void setDrawerLockMode(C4886a view, String value) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (value != null) {
            int iHashCode = value.hashCode();
            if (iHashCode != -1292600945) {
                if (iHashCode != -210949405) {
                    if (iHashCode == 168848173 && value.equals("locked-open")) {
                        view.setDrawerLockMode(2);
                        return;
                    }
                }
            } else if (value.equals("locked-closed")) {
                view.setDrawerLockMode(1);
                return;
            }
            AbstractC1026a.m3944F("ReactNative", "Unknown drawerLockMode " + value);
            view.setDrawerLockMode(0);
            return;
        }
        view.setDrawerLockMode(0);
    }

    @Override // p444k4.InterfaceC7845b
    public void setDrawerPosition(C4886a view, String value) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (value == null) {
            view.setDrawerPosition$ReactAndroid_release(8388611);
        } else {
            setDrawerPositionInternal(view, value);
        }
    }

    @InterfaceC4073a(defaultFloat = Float.NaN, name = "drawerWidth")
    public final void setDrawerWidth(C4886a view, float width) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setDrawerWidth$ReactAndroid_release(Float.isNaN(width) ? -1 : Math.round(C4878z.f19384a.m21287b(width)));
    }

    @Override // com.facebook.react.uimanager.BaseViewManager
    public void setElevation(C4886a view, float elevation) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setDrawerElevation(C4878z.f19384a.m21287b(elevation));
    }

    @Override // com.facebook.react.uimanager.ViewGroupManager
    public void addView(C4886a parent, View child, int index) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(child, "child");
        if (getChildCount(parent) >= 2) {
            throw new JSApplicationIllegalArgumentException("The Drawer cannot have more than two children");
        }
        if (index != 0 && index != 1) {
            throw new JSApplicationIllegalArgumentException("The only valid indices for drawer's child are 0 or 1. Got " + index + " instead.");
        }
        parent.addView(child, index);
        parent.m21299Y();
    }

    @InterfaceC4073a(name = "drawerPosition")
    public final void setDrawerPosition(C4886a view, Dynamic drawerPosition) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(drawerPosition, "drawerPosition");
        if (drawerPosition.isNull()) {
            view.setDrawerPosition$ReactAndroid_release(8388611);
            return;
        }
        if (drawerPosition.getType() == ReadableType.Number) {
            int iAsInt = drawerPosition.asInt();
            if (8388611 != iAsInt && 8388613 != iAsInt) {
                AbstractC1026a.m3944F("ReactNative", "Unknown drawerPosition " + iAsInt);
                view.setDrawerPosition$ReactAndroid_release(8388611);
                return;
            }
            view.setDrawerPosition$ReactAndroid_release(iAsInt);
            return;
        }
        if (drawerPosition.getType() == ReadableType.String) {
            String strAsString = drawerPosition.asString();
            if (strAsString == null) {
                throw new IllegalStateException("Required value was null.");
            }
            setDrawerPositionInternal(view, strAsString);
            return;
        }
        AbstractC1026a.m3944F("ReactNative", "drawerPosition must be a string or int");
        view.setDrawerPosition$ReactAndroid_release(8388611);
    }

    @Override // p444k4.InterfaceC7845b
    public void setDrawerWidth(C4886a view, Float value) {
        int iRound;
        Intrinsics.checkNotNullParameter(view, "view");
        if (value != null) {
            iRound = Math.round(C4878z.f19384a.m21287b(value.floatValue()));
        } else {
            iRound = -1;
        }
        view.setDrawerWidth$ReactAndroid_release(iRound);
    }
}
