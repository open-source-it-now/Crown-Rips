package com.facebook.react.uimanager;

import android.graphics.Paint;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.facebook.react.AbstractC4683k;
import com.facebook.react.AbstractC4774n;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.C4873u;
import com.facebook.react.uimanager.events.EventDispatcher;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import p110J1.AbstractC1026a;
import p156N.AbstractC1618W;
import p342c4.InterfaceC4073a;
import p381f4.C6455c;
import p381f4.C6463k;
import p381f4.C6473u;
import p405h4.EnumC6730u;
import p418i4.C6838a;
import p555t3.C9037c;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class BaseViewManager<T extends View, C extends C4873u> extends ViewManager<T, C> implements View.OnLayoutChangeListener {
    private static final int PERSPECTIVE_ARRAY_INVERTED_CAMERA_DISTANCE_INDEX = 2;
    private static final String STATE_BUSY = "busy";
    private static final String STATE_CHECKED = "checked";
    private static final String STATE_EXPANDED = "expanded";
    private static final String STATE_MIXED = "mixed";
    private static final float CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER = (float) Math.sqrt(5.0d);
    private static final C4876x.a sMatrixDecompositionContext = new C4876x.a();
    private static final double[] sTransformDecompositionArray = new double[16];

    /* JADX INFO: renamed from: com.facebook.react.uimanager.BaseViewManager$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class ViewOnFocusChangeListenerC4802a implements View.OnFocusChangeListener {

        /* JADX INFO: renamed from: a */
        private View.OnFocusChangeListener f19248a;

        public ViewOnFocusChangeListenerC4802a(View.OnFocusChangeListener onFocusChangeListener) {
            this.f19248a = onFocusChangeListener;
        }

        /* JADX INFO: renamed from: a */
        public void m20983a(View view) {
            view.setOnFocusChangeListener(this);
        }

        /* JADX INFO: renamed from: b */
        public void m20984b(View view) {
            view.setOnFocusChangeListener(this.f19248a);
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z10) {
            EventDispatcher eventDispatcherM21109b;
            View.OnFocusChangeListener onFocusChangeListener = this.f19248a;
            if (onFocusChangeListener != null) {
                onFocusChangeListener.onFocusChange(view, z10);
            }
            int iM21112e = C4837b0.m21112e(view.getContext());
            if (iM21112e == -1 || !(view.getContext() instanceof C4831X) || (eventDispatcherM21109b = C4837b0.m21109b((C4831X) view.getContext())) == null) {
                return;
            }
            if (z10) {
                eventDispatcherM21109b.mo21136b(new C6463k(iM21112e, view.getId()));
            } else {
                eventDispatcherM21109b.mo21136b(new C6455c(iM21112e, view.getId()));
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.BaseViewManager$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class C4803b {
        /* JADX INFO: renamed from: a */
        public static void m20985a(View view, ReadableArray readableArray, Boolean bool) {
            Paint paint;
            int i10 = Build.VERSION.SDK_INT;
            if (i10 >= 31) {
                view.setRenderEffect(null);
            }
            if (readableArray == null) {
                paint = null;
            } else if (C4856l.m21161t(readableArray)) {
                paint = new Paint();
                paint.setColorFilter(C4856l.m21162v(readableArray));
            } else {
                if (i10 >= 31) {
                    view.setRenderEffect(C4856l.m21163w(readableArray));
                }
                paint = null;
            }
            if (paint == null) {
                view.setLayerType((bool == null || !bool.booleanValue()) ? 0 : 2, null);
            } else {
                view.setLayerType(2, paint);
            }
        }
    }

    public BaseViewManager() {
        super(null);
    }

    private void logUnsupportedPropertyWarning(String str) {
        AbstractC1026a.m3946H("ReactNative", "%s doesn't support property '%s'", getName(), str);
    }

    private static float sanitizeFloatPropertyValue(float f10) {
        if (f10 >= -3.4028235E38f && f10 <= Float.MAX_VALUE) {
            return f10;
        }
        if (f10 < -3.4028235E38f || f10 == Float.NEGATIVE_INFINITY) {
            return -3.4028235E38f;
        }
        if (f10 > Float.MAX_VALUE || f10 == Float.POSITIVE_INFINITY) {
            return Float.MAX_VALUE;
        }
        if (Float.isNaN(f10)) {
            return 0.0f;
        }
        throw new IllegalStateException("Invalid float property value: " + f10);
    }

    private static void setPointerEventsFlag(View view, C6473u.a aVar, boolean z10) {
        Integer num = (Integer) view.getTag(AbstractC4683k.f18812x);
        int iIntValue = num != null ? num.intValue() : 0;
        int iOrdinal = 1 << aVar.ordinal();
        view.setTag(AbstractC4683k.f18812x, Integer.valueOf(z10 ? iOrdinal | iIntValue : (~iOrdinal) & iIntValue));
    }

    private void updateViewContentDescription(T t10) {
        Dynamic dynamic;
        String str = (String) t10.getTag(AbstractC4683k.f18793e);
        ReadableMap readableMap = (ReadableMap) t10.getTag(AbstractC4683k.f18797i);
        ArrayList arrayList = new ArrayList();
        ReadableMap readableMap2 = (ReadableMap) t10.getTag(AbstractC4683k.f18799k);
        if (str != null) {
            arrayList.add(str);
        }
        if (readableMap != null) {
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                Dynamic dynamic2 = readableMap.getDynamic(strNextKey);
                if (strNextKey.equals(STATE_CHECKED) && dynamic2.getType() == ReadableType.String && dynamic2.asString().equals(STATE_MIXED)) {
                    arrayList.add(t10.getContext().getString(AbstractC4774n.f18991Q));
                } else if (strNextKey.equals(STATE_BUSY) && dynamic2.getType() == ReadableType.Boolean && dynamic2.asBoolean()) {
                    arrayList.add(t10.getContext().getString(AbstractC4774n.f18990P));
                }
            }
        }
        if (readableMap2 != null && readableMap2.hasKey("text") && (dynamic = readableMap2.getDynamic("text")) != null && dynamic.getType() == ReadableType.String) {
            arrayList.add(dynamic.asString());
        }
        if (arrayList.isEmpty()) {
            return;
        }
        t10.setContentDescription(TextUtils.join(", ", arrayList));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected void addEventEmitters(C4831X c4831x, T t10) {
        super.addEventEmitters(c4831x, t10);
        new ViewOnFocusChangeListenerC4802a(t10.getOnFocusChangeListener()).m20983a(t10);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomBubblingEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        C9037c.a aVarM38750b = C9037c.m38744a().m38750b("topPointerCancel", C9037c.m38746c("phasedRegistrationNames", C9037c.m38747d("bubbled", "onPointerCancel", "captured", "onPointerCancelCapture"))).m38750b("topPointerDown", C9037c.m38746c("phasedRegistrationNames", C9037c.m38747d("bubbled", "onPointerDown", "captured", "onPointerDownCapture")));
        Boolean bool = Boolean.TRUE;
        exportedCustomDirectEventTypeConstants.putAll(aVarM38750b.m38750b("topPointerEnter", C9037c.m38746c("phasedRegistrationNames", C9037c.m38748e("bubbled", "onPointerEnter", "captured", "onPointerEnterCapture", "skipBubbling", bool))).m38750b("topPointerLeave", C9037c.m38746c("phasedRegistrationNames", C9037c.m38748e("bubbled", "onPointerLeave", "captured", "onPointerLeaveCapture", "skipBubbling", bool))).m38750b("topPointerMove", C9037c.m38746c("phasedRegistrationNames", C9037c.m38747d("bubbled", "onPointerMove", "captured", "onPointerMoveCapture"))).m38750b("topPointerUp", C9037c.m38746c("phasedRegistrationNames", C9037c.m38747d("bubbled", "onPointerUp", "captured", "onPointerUpCapture"))).m38750b("topPointerOut", C9037c.m38746c("phasedRegistrationNames", C9037c.m38747d("bubbled", "onPointerOut", "captured", "onPointerOutCapture"))).m38750b("topPointerOver", C9037c.m38746c("phasedRegistrationNames", C9037c.m38747d("bubbled", "onPointerOver", "captured", "onPointerOverCapture"))).m38750b("topClick", C9037c.m38746c("phasedRegistrationNames", C9037c.m38747d("bubbled", "onClick", "captured", "onClickCapture"))).m38750b("topBlur", C9037c.m38746c("phasedRegistrationNames", C9037c.m38747d("bubbled", "onBlur", "captured", "onBlurCapture"))).m38750b("topFocus", C9037c.m38746c("phasedRegistrationNames", C9037c.m38747d("bubbled", "onFocus", "captured", "onFocusCapture"))).m38750b("topKeyDown", C9037c.m38746c("phasedRegistrationNames", C9037c.m38747d("bubbled", "onKeyDown", "captured", "onKeyDownCapture"))).m38750b("topKeyUp", C9037c.m38746c("phasedRegistrationNames", C9037c.m38747d("bubbled", "onKeyUp", "captured", "onKeyUpCapture"))).m38749a());
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        exportedCustomDirectEventTypeConstants.putAll(C9037c.m38744a().m38750b("topAccessibilityAction", C9037c.m38746c("registrationName", "onAccessibilityAction")).m38749a());
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected void onAfterUpdateTransaction(T t10) {
        super.onAfterUpdateTransaction(t10);
        updateViewAccessibility(t10);
        Boolean bool = (Boolean) t10.getTag(AbstractC4683k.f18807s);
        if (bool != null && bool.booleanValue()) {
            t10.addOnLayoutChangeListener(this);
            setTransformProperty(t10, (ReadableArray) t10.getTag(AbstractC4683k.f18784F), (ReadableArray) t10.getTag(AbstractC4683k.f18785G));
            t10.setTag(AbstractC4683k.f18807s, Boolean.FALSE);
        }
        C4803b.m20985a(t10, (ReadableArray) t10.getTag(AbstractC4683k.f18804p), (Boolean) t10.getTag(AbstractC4683k.f18786H));
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void onDropViewInstance(T t10) {
        super.onDropViewInstance(t10);
        View.OnFocusChangeListener onFocusChangeListener = t10.getOnFocusChangeListener();
        if (onFocusChangeListener instanceof ViewOnFocusChangeListenerC4802a) {
            ((ViewOnFocusChangeListenerC4802a) onFocusChangeListener).m20984b(t10);
        }
        if (t10 instanceof ViewGroup) {
            ((ViewGroup) t10).setOnHierarchyChangeListener(null);
        }
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        int i18 = i16 - i14;
        int i19 = i12 - i10;
        if (i13 - i11 == i17 - i15 && i19 == i18) {
            return;
        }
        ReadableArray readableArray = (ReadableArray) view.getTag(AbstractC4683k.f18785G);
        ReadableArray readableArray2 = (ReadableArray) view.getTag(AbstractC4683k.f18784F);
        if (readableArray2 == null && readableArray == null) {
            return;
        }
        setTransformProperty(view, readableArray2, readableArray);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    protected T prepareToRecycleView(C4831X c4831x, T t10) {
        t10.setTag(null);
        t10.setTag(AbstractC4683k.f18812x, null);
        t10.setTag(AbstractC4683k.f18806r, null);
        t10.setTag(AbstractC4683k.f18813y, null);
        t10.setTag(AbstractC4683k.f18788J, null);
        t10.setTag(AbstractC4683k.f18808t, null);
        t10.setTag(AbstractC4683k.f18793e, null);
        t10.setTag(AbstractC4683k.f18792d, null);
        t10.setTag(AbstractC4683k.f18796h, null);
        t10.setTag(AbstractC4683k.f18797i, null);
        t10.setTag(AbstractC4683k.f18789a, null);
        t10.setTag(AbstractC4683k.f18799k, null);
        t10.setTag(AbstractC4683k.f18798j, null);
        t10.setTag(AbstractC4683k.f18787I, null);
        setTransformProperty(t10, null, null);
        t10.resetPivot();
        t10.setTop(0);
        t10.setBottom(0);
        t10.setLeft(0);
        t10.setRight(0);
        t10.setElevation(0.0f);
        t10.setAnimationMatrix(null);
        t10.setTag(AbstractC4683k.f18784F, null);
        t10.setTag(AbstractC4683k.f18785G, null);
        t10.setTag(AbstractC4683k.f18807s, null);
        t10.removeOnLayoutChangeListener(this);
        t10.setTag(AbstractC4683k.f18786H, null);
        t10.setTag(AbstractC4683k.f18804p, null);
        t10.setTag(AbstractC4683k.f18810v, null);
        C4803b.m20985a(t10, null, null);
        t10.setOutlineAmbientShadowColor(-16777216);
        t10.setOutlineSpotShadowColor(-16777216);
        t10.setNextFocusDownId(-1);
        t10.setNextFocusForwardId(-1);
        t10.setNextFocusRightId(-1);
        t10.setNextFocusUpId(-1);
        t10.setOnClickListener(null);
        t10.setClickable(false);
        t10.setFocusable(false);
        t10.setFocusableInTouchMode(false);
        t10.setElevation(0.0f);
        t10.setAlpha(1.0f);
        setPadding(t10, 0, 0, 0, 0);
        t10.setForeground(null);
        return t10;
    }

    @InterfaceC4073a(name = "accessibilityActions")
    public void setAccessibilityActions(T t10, ReadableArray readableArray) {
        if (readableArray == null) {
            return;
        }
        t10.setTag(AbstractC4683k.f18789a, readableArray);
    }

    @InterfaceC4073a(name = "accessibilityCollection")
    public void setAccessibilityCollection(T t10, ReadableMap readableMap) {
        t10.setTag(AbstractC4683k.f18790b, readableMap);
    }

    @InterfaceC4073a(name = "accessibilityCollectionItem")
    public void setAccessibilityCollectionItem(T t10, ReadableMap readableMap) {
        t10.setTag(AbstractC4683k.f18791c, readableMap);
    }

    @InterfaceC4073a(name = "accessibilityHint")
    public void setAccessibilityHint(T t10, String str) {
        t10.setTag(AbstractC4683k.f18792d, str);
        updateViewContentDescription(t10);
    }

    @InterfaceC4073a(name = "accessibilityLabel")
    public void setAccessibilityLabel(T t10, String str) {
        t10.setTag(AbstractC4683k.f18793e, str);
        updateViewContentDescription(t10);
    }

    @InterfaceC4073a(name = "accessibilityLabelledBy")
    public void setAccessibilityLabelledBy(T t10, Dynamic dynamic) {
        if (dynamic.isNull()) {
            return;
        }
        if (dynamic.getType() == ReadableType.String) {
            t10.setTag(AbstractC4683k.f18808t, dynamic.asString());
        } else if (dynamic.getType() == ReadableType.Array) {
            t10.setTag(AbstractC4683k.f18808t, dynamic.asArray().getString(0));
        }
    }

    @InterfaceC4073a(name = "accessibilityLiveRegion")
    public void setAccessibilityLiveRegion(T t10, String str) {
        if (str == null || str.equals(DevicePublicKeyStringDef.NONE)) {
            AbstractC1618W.m6108k0(t10, 0);
        } else if (str.equals("polite")) {
            AbstractC1618W.m6108k0(t10, 1);
        } else if (str.equals("assertive")) {
            AbstractC1618W.m6108k0(t10, 2);
        }
    }

    @InterfaceC4073a(name = "accessibilityRole")
    public void setAccessibilityRole(T t10, String str) {
        if (str == null) {
            t10.setTag(AbstractC4683k.f18796h, null);
        } else {
            t10.setTag(AbstractC4683k.f18796h, C4801B.b.m20959b(str));
        }
    }

    @InterfaceC4073a(name = "accessibilityValue")
    public void setAccessibilityValue(T t10, ReadableMap readableMap) {
        if (readableMap == null) {
            t10.setTag(AbstractC4683k.f18799k, null);
            t10.setContentDescription(null);
        } else {
            t10.setTag(AbstractC4683k.f18799k, readableMap);
            if (readableMap.hasKey("text")) {
                updateViewContentDescription(t10);
            }
        }
    }

    @InterfaceC4073a(customType = "Color", defaultInt = 0, name = "backgroundColor")
    public void setBackgroundColor(T t10, int i10) {
        C4834a.m21093o(t10, Integer.valueOf(i10));
    }

    public void setBorderBottomLeftRadius(T t10, float f10) {
        logUnsupportedPropertyWarning("borderBottomLeftRadius");
    }

    public void setBorderBottomRightRadius(T t10, float f10) {
        logUnsupportedPropertyWarning("borderBottomRightRadius");
    }

    public void setBorderRadius(T t10, float f10) {
        logUnsupportedPropertyWarning("borderRadius");
    }

    public void setBorderTopLeftRadius(T t10, float f10) {
        logUnsupportedPropertyWarning("borderTopLeftRadius");
    }

    public void setBorderTopRightRadius(T t10, float f10) {
        logUnsupportedPropertyWarning("borderTopRightRadius");
    }

    @InterfaceC4073a(customType = "BoxShadow", name = "boxShadow")
    public void setBoxShadow(T t10, ReadableArray readableArray) {
        C4834a.m21102x(t10, readableArray);
    }

    @InterfaceC4073a(name = "onClick")
    public void setClick(T t10, boolean z10) {
        setPointerEventsFlag(t10, C6473u.a.CLICK, z10);
    }

    @InterfaceC4073a(name = "onClickCapture")
    public void setClickCapture(T t10, boolean z10) {
        setPointerEventsFlag(t10, C6473u.a.CLICK_CAPTURE, z10);
    }

    @InterfaceC4073a(name = "elevation")
    public void setElevation(T t10, float f10) {
        AbstractC1618W.m6118p0(t10, C4878z.m21281i(f10));
    }

    @InterfaceC4073a(customType = "Filter", name = "filter")
    public void setFilter(T t10, ReadableArray readableArray) {
        t10.setTag(AbstractC4683k.f18804p, readableArray);
    }

    @InterfaceC4073a(name = "importantForAccessibility")
    public void setImportantForAccessibility(T t10, String str) {
        if (str == null || str.equals("auto")) {
            t10.setImportantForAccessibility(0);
            return;
        }
        if (str.equals("yes")) {
            t10.setImportantForAccessibility(1);
        } else if (str.equals("no")) {
            t10.setImportantForAccessibility(2);
        } else if (str.equals("no-hide-descendants")) {
            t10.setImportantForAccessibility(4);
        }
    }

    @InterfaceC4073a(name = "mixBlendMode")
    public void setMixBlendMode(T t10, String str) {
        t10.setTag(AbstractC4683k.f18810v, C4840d.m21120b(str));
        if (t10.getParent() instanceof View) {
            ((View) t10.getParent()).invalidate();
        }
    }

    @InterfaceC4073a(name = "nativeID")
    public void setNativeId(T t10, String str) {
        t10.setTag(AbstractC4683k.f18788J, str);
        C6838a.m29916c(t10);
    }

    @InterfaceC4073a(defaultFloat = 1.0f, name = "opacity")
    public void setOpacity(T t10, float f10) {
        t10.setAlpha(f10);
    }

    @InterfaceC4073a(customType = "Color", name = "outlineColor")
    public void setOutlineColor(T t10, Integer num) {
        C4834a.m21076A(t10, num);
    }

    @InterfaceC4073a(name = "outlineOffset")
    public void setOutlineOffset(T t10, float f10) {
        C4834a.m21077B(t10, f10);
    }

    @InterfaceC4073a(name = "outlineStyle")
    public void setOutlineStyle(T t10, String str) {
        C4834a.m21078C(t10, str == null ? null : EnumC6730u.m29536b(str));
    }

    @InterfaceC4073a(name = "outlineWidth")
    public void setOutlineWidth(T t10, float f10) {
        C4834a.m21079D(t10, f10);
    }

    @InterfaceC4073a(name = "onPointerEnter")
    public void setPointerEnter(T t10, boolean z10) {
        setPointerEventsFlag(t10, C6473u.a.ENTER, z10);
    }

    @InterfaceC4073a(name = "onPointerEnterCapture")
    public void setPointerEnterCapture(T t10, boolean z10) {
        setPointerEventsFlag(t10, C6473u.a.ENTER_CAPTURE, z10);
    }

    @InterfaceC4073a(name = "onPointerLeave")
    public void setPointerLeave(T t10, boolean z10) {
        setPointerEventsFlag(t10, C6473u.a.LEAVE, z10);
    }

    @InterfaceC4073a(name = "onPointerLeaveCapture")
    public void setPointerLeaveCapture(T t10, boolean z10) {
        setPointerEventsFlag(t10, C6473u.a.LEAVE_CAPTURE, z10);
    }

    @InterfaceC4073a(name = "onPointerMove")
    public void setPointerMove(T t10, boolean z10) {
        setPointerEventsFlag(t10, C6473u.a.MOVE, z10);
    }

    @InterfaceC4073a(name = "onPointerMoveCapture")
    public void setPointerMoveCapture(T t10, boolean z10) {
        setPointerEventsFlag(t10, C6473u.a.MOVE_CAPTURE, z10);
    }

    @InterfaceC4073a(name = "onPointerOut")
    public void setPointerOut(T t10, boolean z10) {
        setPointerEventsFlag(t10, C6473u.a.OUT, z10);
    }

    @InterfaceC4073a(name = "onPointerOutCapture")
    public void setPointerOutCapture(T t10, boolean z10) {
        setPointerEventsFlag(t10, C6473u.a.OUT_CAPTURE, z10);
    }

    @InterfaceC4073a(name = "onPointerOver")
    public void setPointerOver(T t10, boolean z10) {
        setPointerEventsFlag(t10, C6473u.a.OVER, z10);
    }

    @InterfaceC4073a(name = "onPointerOverCapture")
    public void setPointerOverCapture(T t10, boolean z10) {
        setPointerEventsFlag(t10, C6473u.a.OVER_CAPTURE, z10);
    }

    @InterfaceC4073a(name = "renderToHardwareTextureAndroid")
    public void setRenderToHardwareTexture(T t10, boolean z10) {
        t10.setTag(AbstractC4683k.f18786H, Boolean.valueOf(z10));
    }

    @InterfaceC4073a(name = "role")
    public void setRole(T t10, String str) {
        if (str == null) {
            t10.setTag(AbstractC4683k.f18783E, null);
        } else {
            t10.setTag(AbstractC4683k.f18783E, C4801B.d.m20980b(str));
        }
    }

    @InterfaceC4073a(name = "rotation")
    @Deprecated
    public void setRotation(T t10, float f10) {
        t10.setRotation(f10);
    }

    @InterfaceC4073a(defaultFloat = 1.0f, name = "scaleX")
    @Deprecated
    public void setScaleX(T t10, float f10) {
        t10.setScaleX(f10);
    }

    @InterfaceC4073a(defaultFloat = 1.0f, name = "scaleY")
    @Deprecated
    public void setScaleY(T t10, float f10) {
        t10.setScaleY(f10);
    }

    @InterfaceC4073a(name = "screenReaderFocusable")
    public void setScreenReaderFocusable(T t10, boolean z10) {
        t10.setScreenReaderFocusable(z10);
    }

    @InterfaceC4073a(customType = "Color", defaultInt = -16777216, name = "shadowColor")
    public void setShadowColor(T t10, int i10) {
        t10.setOutlineAmbientShadowColor(i10);
        t10.setOutlineSpotShadowColor(i10);
    }

    @InterfaceC4073a(name = "testID")
    public void setTestId(T t10, String str) {
        t10.setTag(AbstractC4683k.f18813y, str);
        t10.setTag(str);
    }

    @InterfaceC4073a(name = "transform")
    public void setTransform(T t10, ReadableArray readableArray) {
        if (Objects.equals((ReadableArray) t10.getTag(AbstractC4683k.f18784F), readableArray)) {
            return;
        }
        t10.setTag(AbstractC4683k.f18784F, readableArray);
        t10.setTag(AbstractC4683k.f18807s, Boolean.TRUE);
    }

    @InterfaceC4073a(name = "transformOrigin")
    public void setTransformOrigin(T t10, ReadableArray readableArray) {
        if (Objects.equals((ReadableArray) t10.getTag(AbstractC4683k.f18785G), readableArray)) {
            return;
        }
        t10.setTag(AbstractC4683k.f18785G, readableArray);
        t10.setTag(AbstractC4683k.f18807s, Boolean.TRUE);
    }

    protected void setTransformProperty(T t10, ReadableArray readableArray, ReadableArray readableArray2) {
        if (readableArray == null) {
            t10.setTranslationX(C4878z.m21281i(0.0f));
            t10.setTranslationY(C4878z.m21281i(0.0f));
            t10.setRotation(0.0f);
            t10.setRotationX(0.0f);
            t10.setRotationY(0.0f);
            t10.setScaleX(1.0f);
            t10.setScaleY(1.0f);
            t10.setCameraDistance(0.0f);
            return;
        }
        C4876x.a aVar = sMatrixDecompositionContext;
        aVar.m21274a();
        double[] dArr = sTransformDecompositionArray;
        TransformHelper.m21050d(readableArray, dArr, C4878z.m21279g(t10.getWidth()), C4878z.m21279g(t10.getHeight()), readableArray2);
        C4876x.m21259k(dArr, aVar);
        t10.setTranslationX(C4878z.m21281i(sanitizeFloatPropertyValue((float) aVar.f19381d[0])));
        t10.setTranslationY(C4878z.m21281i(sanitizeFloatPropertyValue((float) aVar.f19381d[1])));
        t10.setRotation(sanitizeFloatPropertyValue((float) aVar.f19382e[2]));
        t10.setRotationX(sanitizeFloatPropertyValue((float) aVar.f19382e[0]));
        t10.setRotationY(sanitizeFloatPropertyValue((float) aVar.f19382e[1]));
        t10.setScaleX(sanitizeFloatPropertyValue((float) aVar.f19379b[0]));
        t10.setScaleY(sanitizeFloatPropertyValue((float) aVar.f19379b[1]));
        double[] dArr2 = aVar.f19378a;
        if (dArr2.length > 2) {
            float f10 = (float) dArr2[2];
            if (f10 == 0.0f) {
                f10 = 7.8125E-4f;
            }
            float f11 = (-1.0f) / f10;
            float f12 = C4842e.m21122c().density;
            t10.setCameraDistance(sanitizeFloatPropertyValue(f12 * f12 * f11 * CAMERA_DISTANCE_NORMALIZATION_MULTIPLIER));
        }
    }

    @InterfaceC4073a(defaultFloat = 0.0f, name = "translateX")
    @Deprecated
    public void setTranslateX(T t10, float f10) {
        t10.setTranslationX(C4878z.m21281i(f10));
    }

    @InterfaceC4073a(defaultFloat = 0.0f, name = "translateY")
    @Deprecated
    public void setTranslateY(T t10, float f10) {
        t10.setTranslationY(C4878z.m21281i(f10));
    }

    @InterfaceC4073a(name = "accessibilityState")
    public void setViewState(T t10, ReadableMap readableMap) {
        if (readableMap == null) {
            return;
        }
        if (readableMap.hasKey(STATE_EXPANDED)) {
            t10.setTag(AbstractC4683k.f18798j, Boolean.valueOf(readableMap.getBoolean(STATE_EXPANDED)));
        }
        if (readableMap.hasKey("selected")) {
            boolean zIsSelected = t10.isSelected();
            boolean z10 = readableMap.getBoolean("selected");
            t10.setSelected(z10);
            if (t10.isAccessibilityFocused() && zIsSelected && !z10) {
                t10.announceForAccessibility(t10.getContext().getString(AbstractC4774n.f18992R));
            }
        } else {
            t10.setSelected(false);
        }
        t10.setTag(AbstractC4683k.f18797i, readableMap);
        if (readableMap.hasKey("disabled")) {
            t10.setEnabled(!readableMap.getBoolean("disabled"));
        }
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            if (strNextKey.equals(STATE_BUSY) || strNextKey.equals(STATE_EXPANDED) || (strNextKey.equals(STATE_CHECKED) && readableMap.getType(STATE_CHECKED) == ReadableType.String)) {
                updateViewContentDescription(t10);
                return;
            } else if (t10.isAccessibilityFocused()) {
                t10.sendAccessibilityEvent(1);
            }
        }
    }

    @InterfaceC4073a(name = "zIndex")
    public void setZIndex(T t10, float f10) {
        ViewGroupManager.setViewZIndex(t10, Math.round(f10));
        ViewParent parent = t10.getParent();
        if (parent instanceof InterfaceC4818Q) {
            ((InterfaceC4818Q) parent).mo21046d();
        }
    }

    protected void updateViewAccessibility(T t10) {
        C4801B.m20955Y(t10, t10.isFocusable(), t10.getImportantForAccessibility());
    }

    public BaseViewManager(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
    }

    @InterfaceC4073a(name = "onMoveShouldSetResponder")
    public void setMoveShouldSetResponder(T t10, boolean z10) {
    }

    @InterfaceC4073a(name = "onMoveShouldSetResponderCapture")
    public void setMoveShouldSetResponderCapture(T t10, boolean z10) {
    }

    @InterfaceC4073a(name = "onResponderEnd")
    public void setResponderEnd(T t10, boolean z10) {
    }

    @InterfaceC4073a(name = "onResponderGrant")
    public void setResponderGrant(T t10, boolean z10) {
    }

    @InterfaceC4073a(name = "onResponderMove")
    public void setResponderMove(T t10, boolean z10) {
    }

    @InterfaceC4073a(name = "onResponderReject")
    public void setResponderReject(T t10, boolean z10) {
    }

    @InterfaceC4073a(name = "onResponderRelease")
    public void setResponderRelease(T t10, boolean z10) {
    }

    @InterfaceC4073a(name = "onResponderStart")
    public void setResponderStart(T t10, boolean z10) {
    }

    @InterfaceC4073a(name = "onResponderTerminate")
    public void setResponderTerminate(T t10, boolean z10) {
    }

    @InterfaceC4073a(name = "onResponderTerminationRequest")
    public void setResponderTerminationRequest(T t10, boolean z10) {
    }

    @InterfaceC4073a(name = "onShouldBlockNativeResponder")
    public void setShouldBlockNativeResponder(T t10, boolean z10) {
    }

    @InterfaceC4073a(name = "onStartShouldSetResponder")
    public void setStartShouldSetResponder(T t10, boolean z10) {
    }

    @InterfaceC4073a(name = "onStartShouldSetResponderCapture")
    public void setStartShouldSetResponderCapture(T t10, boolean z10) {
    }

    @InterfaceC4073a(name = "onTouchCancel")
    public void setTouchCancel(T t10, boolean z10) {
    }

    @InterfaceC4073a(name = "onTouchEnd")
    public void setTouchEnd(T t10, boolean z10) {
    }

    @InterfaceC4073a(name = "onTouchMove")
    public void setTouchMove(T t10, boolean z10) {
    }

    @InterfaceC4073a(name = "onTouchStart")
    public void setTouchStart(T t10, boolean z10) {
    }
}
