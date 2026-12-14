package com.facebook.react.views.text;

import android.content.Context;
import android.content.res.AssetManager;
import android.text.Layout;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import com.facebook.react.AbstractC4683k;
import com.facebook.react.common.mapbuffer.InterfaceC4545a;
import com.facebook.react.common.mapbuffer.ReadableMapBuffer;
import com.facebook.react.uimanager.BaseViewManager;
import com.facebook.react.uimanager.C4815N;
import com.facebook.react.uimanager.C4831X;
import com.facebook.react.uimanager.C4834a;
import com.facebook.react.uimanager.C4873u;
import com.facebook.react.uimanager.C4874v;
import com.facebook.react.uimanager.EnumC4875w;
import com.facebook.react.uimanager.InterfaceC4820S;
import com.facebook.react.uimanager.InterfaceC4830W;
import com.facebook.react.uimanager.InterfaceC4864p;
import com.google.android.gms.common.Scopes;
import com.google.android.gms.common.api.Api;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;
import p112J3.C1037c;
import p124K3.C1212b;
import p160N3.InterfaceC1700a;
import p342c4.InterfaceC4073a;
import p342c4.InterfaceC4074b;
import p405h4.EnumC6718i;
import p405h4.EnumC6720k;
import p405h4.EnumC6729t;
import p462l8.AbstractC8213r;
import p585v8.AbstractC9251a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34230d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0010\u0007\n\u0002\b%\b\u0017\u0018\u0000 r2\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u00042\u00020\u0005:\u0001sB\u0015\b\u0007\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J!\u0010\u0018\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010!\u001a\u00020\u00022\u0006\u0010 \u001a\u00020\u0016H\u0016¢\u0006\u0004\b!\u0010\"J\u001f\u0010$\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010#\u001a\u00020\u000eH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0003H\u0016¢\u0006\u0004\b&\u0010'J\u0017\u0010&\u001a\u00020\u00032\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b&\u0010(J\u0015\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00030)H\u0016¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\u0002H\u0014¢\u0006\u0004\b,\u0010\u001fJ\u000f\u0010.\u001a\u00020-H\u0016¢\u0006\u0004\b.\u0010/J)\u00102\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u00101\u001a\u000200H\u0016¢\u0006\u0004\b2\u00103J\u001d\u00105\u001a\u0010\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020\u000e\u0018\u000104H\u0016¢\u0006\u0004\b5\u00106J\u0017\u00109\u001a\u00020\u001d2\u0006\u00108\u001a\u000207H\u0016¢\u0006\u0004\b9\u0010:J7\u0010@\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010<\u001a\u00020;2\u0006\u0010=\u001a\u00020;2\u0006\u0010>\u001a\u00020;2\u0006\u0010?\u001a\u00020;H\u0016¢\u0006\u0004\b@\u0010AJ!\u0010C\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\u00022\b\u0010B\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0004\bC\u0010DJ\u001f\u0010F\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010E\u001a\u00020-H\u0007¢\u0006\u0004\bF\u0010GJ\u001f\u0010I\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010H\u001a\u00020;H\u0007¢\u0006\u0004\bI\u0010JJ!\u0010L\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\u00022\b\u0010K\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0004\bL\u0010DJ\u001f\u0010N\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010M\u001a\u00020-H\u0007¢\u0006\u0004\bN\u0010GJ\u001f\u0010Q\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010P\u001a\u00020OH\u0007¢\u0006\u0004\bQ\u0010RJ\u001f\u0010T\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010S\u001a\u00020OH\u0007¢\u0006\u0004\bT\u0010RJ!\u0010V\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\u00022\b\u0010U\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0004\bV\u0010DJ\u001f\u0010X\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010W\u001a\u00020-H\u0007¢\u0006\u0004\bX\u0010GJ!\u0010Z\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\u00022\b\u0010Y\u001a\u0004\u0018\u00010;H\u0007¢\u0006\u0004\bZ\u0010[J!\u0010]\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\u00022\b\u0010\\\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0004\b]\u0010DJ'\u0010`\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010^\u001a\u00020;2\u0006\u0010_\u001a\u00020OH\u0007¢\u0006\u0004\b`\u0010aJ!\u0010c\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\u00022\b\u0010b\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0004\bc\u0010DJ'\u0010e\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010^\u001a\u00020;2\u0006\u0010d\u001a\u00020OH\u0007¢\u0006\u0004\be\u0010aJ)\u0010f\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010^\u001a\u00020;2\b\u0010Y\u001a\u0004\u0018\u00010;H\u0007¢\u0006\u0004\bf\u0010gJ\u001f\u0010i\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010h\u001a\u00020-H\u0007¢\u0006\u0004\bi\u0010GJ\u001f\u0010k\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\u00022\u0006\u0010j\u001a\u00020-H\u0007¢\u0006\u0004\bk\u0010GJ!\u0010m\u001a\u00020\u001d2\u0006\u0010\t\u001a\u00020\u00022\b\u0010l\u001a\u0004\u0018\u00010\u001aH\u0007¢\u0006\u0004\bm\u0010DR$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010n\u001a\u0004\bo\u0010p\"\u0004\bq\u0010\b¨\u0006t"}, m34231d2 = {"Lcom/facebook/react/views/text/ReactTextViewManager;", "Lcom/facebook/react/uimanager/BaseViewManager;", "Lcom/facebook/react/views/text/f;", "Lcom/facebook/react/uimanager/u;", "Lcom/facebook/react/uimanager/p;", "Lcom/facebook/react/views/text/i;", "reactTextViewManagerCallback", "<init>", "(Lcom/facebook/react/views/text/i;)V", "view", "Lcom/facebook/react/uimanager/N;", "props", "Lcom/facebook/react/common/mapbuffer/a;", "state", "", "getReactTextUpdate", "(Lcom/facebook/react/views/text/f;Lcom/facebook/react/uimanager/N;Lcom/facebook/react/common/mapbuffer/a;)Ljava/lang/Object;", "Lcom/facebook/react/views/text/PreparedLayout;", "preparedLayout", "Lcom/facebook/react/views/text/e;", "getReactTextUpdateFromPreparedLayout", "(Lcom/facebook/react/views/text/f;Lcom/facebook/react/views/text/PreparedLayout;)Lcom/facebook/react/views/text/e;", "Lcom/facebook/react/uimanager/X;", "reactContext", "prepareToRecycleView", "(Lcom/facebook/react/uimanager/X;Lcom/facebook/react/views/text/f;)Lcom/facebook/react/views/text/f;", "", "getName", "()Ljava/lang/String;", "", "updateViewAccessibility", "(Lcom/facebook/react/views/text/f;)V", "context", "createViewInstance", "(Lcom/facebook/react/uimanager/X;)Lcom/facebook/react/views/text/f;", "extraData", "updateExtraData", "(Lcom/facebook/react/views/text/f;Ljava/lang/Object;)V", "createShadowNodeInstance", "()Lcom/facebook/react/uimanager/u;", "(Lcom/facebook/react/views/text/i;)Lcom/facebook/react/uimanager/u;", "Ljava/lang/Class;", "getShadowNodeClass", "()Ljava/lang/Class;", "onAfterUpdateTransaction", "", "needsCustomLayoutForChildren", "()Z", "Lcom/facebook/react/uimanager/W;", "stateWrapper", "updateState", "(Lcom/facebook/react/views/text/f;Lcom/facebook/react/uimanager/N;Lcom/facebook/react/uimanager/W;)Ljava/lang/Object;", "", "getExportedCustomDirectEventTypeConstants", "()Ljava/util/Map;", "Landroid/text/Spannable;", "text", "onPostProcessSpannable", "(Landroid/text/Spannable;)V", "", "left", "top", "right", "bottom", "setPadding", "(Lcom/facebook/react/views/text/f;IIII)V", "overflow", "setOverflow", "(Lcom/facebook/react/views/text/f;Ljava/lang/String;)V", "accessible", "setAccessible", "(Lcom/facebook/react/views/text/f;Z)V", "numberOfLines", "setNumberOfLines", "(Lcom/facebook/react/views/text/f;I)V", "ellipsizeMode", "setEllipsizeMode", "adjustsFontSizeToFit", "setAdjustFontSizeToFit", "", "fontSize", "setFontSize", "(Lcom/facebook/react/views/text/f;F)V", "letterSpacing", "setLetterSpacing", "textAlignVertical", "setTextAlignVertical", "isSelectable", "setSelectable", "color", "setSelectionColor", "(Lcom/facebook/react/views/text/f;Ljava/lang/Integer;)V", "frequency", "setAndroidHyphenationFrequency", FirebaseAnalytics.Param.INDEX, "borderRadius", "setBorderRadius", "(Lcom/facebook/react/views/text/f;IF)V", "borderStyle", "setBorderStyle", "width", "setBorderWidth", "setBorderColor", "(Lcom/facebook/react/views/text/f;ILjava/lang/Integer;)V", "includepad", "setIncludeFontPadding", "disabled", "setDisabled", "type", "setDataDetectorType", "Lcom/facebook/react/views/text/i;", "getReactTextViewManagerCallback", "()Lcom/facebook/react/views/text/i;", "setReactTextViewManagerCallback", "Companion", "a", "ReactAndroid_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
@InterfaceC1700a(name = "RCTText")
public class ReactTextViewManager extends BaseViewManager<C4960f, C4873u> implements InterfaceC4864p, InterfaceC4963i {
    public static final String REACT_CLASS = "RCTText";
    private static final short TX_STATE_KEY_ATTRIBUTED_STRING = 0;
    private static final short TX_STATE_KEY_PARAGRAPH_ATTRIBUTES = 1;
    private InterfaceC4963i reactTextViewManagerCallback;

    /* JADX INFO: renamed from: com.facebook.react.views.text.ReactTextViewManager$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class C4953b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f19766a;

        static {
            int[] iArr = new int[Layout.Alignment.values().length];
            try {
                iArr[Layout.Alignment.ALIGN_CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Layout.Alignment.ALIGN_OPPOSITE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f19766a = iArr;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReactTextViewManager() {
        this(null, 1, 0 == true ? 1 : 0);
    }

    private final Object getReactTextUpdate(C4960f view, C4815N props, InterfaceC4545a state) {
        InterfaceC4545a interfaceC4545aMo20173f1 = state.mo20173f1(0);
        InterfaceC4545a interfaceC4545aMo20173f2 = state.mo20173f1(1);
        C4969o c4969o = C4969o.f19838a;
        AssetManager assets = view.getContext().getAssets();
        Intrinsics.checkNotNullExpressionValue(assets, "getAssets(...)");
        Spannable spannableM21818o = c4969o.m21818o(assets, interfaceC4545aMo20173f1, this.reactTextViewManagerCallback);
        view.setSpanned(spannableM21818o);
        view.setMinimumFontSize((float) interfaceC4545aMo20173f2.getDouble(6));
        view.setPreparedLayout(null);
        C4965k.a aVar = C4965k.f19800C;
        return new C4959e(spannableM21818o, -1, C4969o.m21808r(interfaceC4545aMo20173f1, spannableM21818o), aVar.m21776g(interfaceC4545aMo20173f2.getString(2)), aVar.m21773d(props, view.getJustificationMode()));
    }

    private final C4959e getReactTextUpdateFromPreparedLayout(C4960f view, PreparedLayout preparedLayout) {
        Layout layout = preparedLayout.getLayout();
        CharSequence text = layout.getText();
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        Spannable spannableString = text instanceof Spannable ? (Spannable) text : new SpannableString(text);
        view.setSpanned(spannableString);
        view.setPreparedLayout(preparedLayout);
        int i10 = C4953b.f19766a[layout.getAlignment().ordinal()];
        int i11 = 1;
        if (i10 != 1) {
            i11 = i10 != 2 ? 8388611 : 8388613;
        }
        return new C4959e(spannableString, -1, i11, preparedLayout.getTextBreakStrategy(), preparedLayout.getJustificationMode());
    }

    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public Map<String, Object> getExportedCustomDirectEventTypeConstants() {
        Map<String, Object> exportedCustomDirectEventTypeConstants = super.getExportedCustomDirectEventTypeConstants();
        if (exportedCustomDirectEventTypeConstants == null) {
            exportedCustomDirectEventTypeConstants = new HashMap<>();
        }
        exportedCustomDirectEventTypeConstants.putAll(AbstractC7944L.m34330f(AbstractC8213r.m35247a("topTextLayout", AbstractC7944L.m34330f(AbstractC8213r.m35247a("registrationName", "onTextLayout")))));
        return exportedCustomDirectEventTypeConstants;
    }

    @Override // com.facebook.react.uimanager.ViewManager, com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RCTText";
    }

    protected final InterfaceC4963i getReactTextViewManagerCallback() {
        return this.reactTextViewManagerCallback;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Class<C4873u> getShadowNodeClass() {
        return C4873u.class;
    }

    @Override // com.facebook.react.uimanager.InterfaceC4864p
    public boolean needsCustomLayoutForChildren() {
        return true;
    }

    @Override // com.facebook.react.views.text.InterfaceC4963i
    public void onPostProcessSpannable(Spannable text) {
        Intrinsics.checkNotNullParameter(text, "text");
        InterfaceC4963i interfaceC4963i = this.reactTextViewManagerCallback;
        if (interfaceC4963i != null) {
            interfaceC4963i.onPostProcessSpannable(text);
        }
    }

    @InterfaceC4073a(name = "accessible")
    public final void setAccessible(C4960f view, boolean accessible) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setFocusable(accessible);
    }

    @InterfaceC4073a(name = "adjustsFontSizeToFit")
    public final void setAdjustFontSizeToFit(C4960f view, boolean adjustsFontSizeToFit) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setAdjustFontSizeToFit(adjustsFontSizeToFit);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x0022, code lost:
    
        if (r4.equals(com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef.NONE) == false) goto L21;
     */
    @InterfaceC4073a(name = "android_hyphenationFrequency")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setAndroidHyphenationFrequency(C4960f view, String frequency) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (frequency != null) {
            int iHashCode = frequency.hashCode();
            if (iHashCode != -1039745817) {
                if (iHashCode != 3154575) {
                    if (iHashCode == 3387192) {
                    }
                } else if (frequency.equals("full")) {
                    view.setHyphenationFrequency(2);
                    return;
                }
            } else if (frequency.equals("normal")) {
                view.setHyphenationFrequency(1);
                return;
            }
            AbstractC1026a.m3944F("ReactNative", "Invalid android_hyphenationFrequency: " + frequency);
            view.setHyphenationFrequency(0);
            return;
        }
        view.setHyphenationFrequency(0);
    }

    @InterfaceC4074b(customType = "Color", names = {"borderColor", "borderLeftColor", "borderRightColor", "borderTopColor", "borderBottomColor"})
    public final void setBorderColor(C4960f view, int index, Integer color) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4834a.m21098t(view, EnumC6729t.values()[index], color);
    }

    @InterfaceC4074b(defaultFloat = Float.NaN, names = {"borderRadius", "borderTopLeftRadius", "borderTopRightRadius", "borderBottomRightRadius", "borderBottomLeftRadius"})
    public final void setBorderRadius(C4960f view, int index, float borderRadius) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4834a.m21099u(view, EnumC6718i.values()[index], Float.isNaN(borderRadius) ? null : new C4874v(borderRadius, EnumC4875w.POINT));
    }

    @InterfaceC4073a(name = "borderStyle")
    public final void setBorderStyle(C4960f view, String borderStyle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4834a.m21100v(view, borderStyle == null ? null : EnumC6720k.f26599a.m29496a(borderStyle));
    }

    @InterfaceC4074b(defaultFloat = Float.NaN, names = {"borderWidth", "borderLeftWidth", "borderRightWidth", "borderTopWidth", "borderBottomWidth", "borderStartWidth", "borderEndWidth"})
    public final void setBorderWidth(C4960f view, int index, float width) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4834a.m21101w(view, EnumC6729t.values()[index], Float.valueOf(width));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @InterfaceC4073a(name = "dataDetectorType")
    public final void setDataDetectorType(C4960f view, String type) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (type != null) {
            switch (type.hashCode()) {
                case -1192969641:
                    if (type.equals("phoneNumber")) {
                        view.setLinkifyMask(4);
                        return;
                    }
                    break;
                case 96673:
                    if (type.equals("all")) {
                        view.setLinkifyMask(15);
                        return;
                    }
                    break;
                case 3321850:
                    if (type.equals("link")) {
                        view.setLinkifyMask(1);
                        return;
                    }
                    break;
                case 96619420:
                    if (type.equals(Scopes.EMAIL)) {
                        view.setLinkifyMask(2);
                        return;
                    }
                    break;
            }
        }
        view.setLinkifyMask(0);
    }

    @InterfaceC4073a(defaultBoolean = false, name = "disabled")
    public final void setDisabled(C4960f view, boolean disabled) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setEnabled(!disabled);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0015, code lost:
    
        if (r3.equals("tail") == false) goto L22;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @InterfaceC4073a(name = "ellipsizeMode")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setEllipsizeMode(C4960f view, String ellipsizeMode) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (ellipsizeMode != null) {
            switch (ellipsizeMode.hashCode()) {
                case -1074341483:
                    if (ellipsizeMode.equals("middle")) {
                        view.setEllipsizeLocation(TextUtils.TruncateAt.MIDDLE);
                    }
                    AbstractC1026a.m3944F("ReactNative", "Invalid ellipsizeMode: " + ellipsizeMode);
                    view.setEllipsizeLocation(TextUtils.TruncateAt.END);
                    break;
                case 3056464:
                    if (ellipsizeMode.equals("clip")) {
                        view.setEllipsizeLocation(null);
                    }
                    AbstractC1026a.m3944F("ReactNative", "Invalid ellipsizeMode: " + ellipsizeMode);
                    view.setEllipsizeLocation(TextUtils.TruncateAt.END);
                    break;
                case 3198432:
                    if (ellipsizeMode.equals("head")) {
                        view.setEllipsizeLocation(TextUtils.TruncateAt.START);
                    }
                    AbstractC1026a.m3944F("ReactNative", "Invalid ellipsizeMode: " + ellipsizeMode);
                    view.setEllipsizeLocation(TextUtils.TruncateAt.END);
                    break;
                case 3552336:
                    break;
                default:
                    AbstractC1026a.m3944F("ReactNative", "Invalid ellipsizeMode: " + ellipsizeMode);
                    view.setEllipsizeLocation(TextUtils.TruncateAt.END);
                    break;
            }
            return;
        }
        view.setEllipsizeLocation(TextUtils.TruncateAt.END);
    }

    @InterfaceC4073a(name = "fontSize")
    public final void setFontSize(C4960f view, float fontSize) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setFontSize(fontSize);
    }

    @InterfaceC4073a(defaultBoolean = true, name = "includeFontPadding")
    public final void setIncludeFontPadding(C4960f view, boolean includepad) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setIncludeFontPadding(includepad);
    }

    @InterfaceC4073a(defaultFloat = 0.0f, name = "letterSpacing")
    public final void setLetterSpacing(C4960f view, float letterSpacing) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setLetterSpacing(letterSpacing);
    }

    @InterfaceC4073a(defaultInt = Api.BaseClientBuilder.API_PRIORITY_OTHER, name = "numberOfLines")
    public final void setNumberOfLines(C4960f view, int numberOfLines) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setNumberOfLines(numberOfLines);
    }

    @InterfaceC4073a(name = "overflow")
    public final void setOverflow(C4960f view, String overflow) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setOverflow(overflow);
    }

    protected final void setReactTextViewManagerCallback(InterfaceC4963i interfaceC4963i) {
        this.reactTextViewManagerCallback = interfaceC4963i;
    }

    @InterfaceC4073a(name = "selectable")
    public final void setSelectable(C4960f view, boolean isSelectable) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setTextIsSelectable(isSelectable);
    }

    @InterfaceC4073a(customType = "Color", name = "selectionColor")
    public final void setSelectionColor(C4960f view, Integer color) {
        int iM21665c;
        Intrinsics.checkNotNullParameter(view, "view");
        if (color != null) {
            iM21665c = color.intValue();
        } else {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iM21665c = C4955a.m21665c(context);
        }
        view.setHighlightColor(iM21665c);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        if (r4.equals("auto") == false) goto L22;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @InterfaceC4073a(name = "textAlignVertical")
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void setTextAlignVertical(C4960f view, String textAlignVertical) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (textAlignVertical != null) {
            switch (textAlignVertical.hashCode()) {
                case -1383228885:
                    if (textAlignVertical.equals("bottom")) {
                        view.setGravityVertical(80);
                    }
                    AbstractC1026a.m3944F("ReactNative", "Invalid textAlignVertical: " + textAlignVertical);
                    view.setGravityVertical(0);
                    break;
                case -1364013995:
                    if (textAlignVertical.equals("center")) {
                        view.setGravityVertical(16);
                    }
                    AbstractC1026a.m3944F("ReactNative", "Invalid textAlignVertical: " + textAlignVertical);
                    view.setGravityVertical(0);
                    break;
                case 115029:
                    if (textAlignVertical.equals("top")) {
                        view.setGravityVertical(48);
                    }
                    AbstractC1026a.m3944F("ReactNative", "Invalid textAlignVertical: " + textAlignVertical);
                    view.setGravityVertical(0);
                    break;
                case 3005871:
                    break;
                default:
                    AbstractC1026a.m3944F("ReactNative", "Invalid textAlignVertical: " + textAlignVertical);
                    view.setGravityVertical(0);
                    break;
            }
            return;
        }
        view.setGravityVertical(0);
    }

    public /* synthetic */ ReactTextViewManager(InterfaceC4963i interfaceC4963i, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : interfaceC4963i);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public C4873u createShadowNodeInstance() {
        return new C4873u();
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public C4960f createViewInstance(C4831X context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C4960f(context);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public void onAfterUpdateTransaction(C4960f view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onAfterUpdateTransaction(view);
        view.m21684x();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager, com.facebook.react.uimanager.ViewManager
    public C4960f prepareToRecycleView(C4831X reactContext, C4960f view) {
        Intrinsics.checkNotNullParameter(reactContext, "reactContext");
        Intrinsics.checkNotNullParameter(view, "view");
        C4960f c4960f = (C4960f) super.prepareToRecycleView(reactContext, view);
        if (c4960f != null) {
            c4960f.m21682v();
            setSelectionColor(c4960f, null);
        }
        return c4960f;
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void setPadding(C4960f view, int left, int top, int right, int bottom) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setPadding(left, top, right, bottom);
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public void updateExtraData(C4960f view, Object extraData) throws Exception {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        C1037c c1037c = new C1037c("ReactTextViewManager.updateExtraData");
        try {
            C4959e c4959e = (C4959e) extraData;
            Spanned spannedM21676c = c4959e.m21676c();
            view.setText(c4959e);
            C4961g.a aVar = new C4961g.a(spannedM21676c);
            int i10 = AbstractC4683k.f18794f;
            if (aVar.m21691c() <= 0) {
                aVar = null;
            }
            view.setTag(i10, aVar);
            C4961g.f19791z.m21700a(view, view.isFocusable(), view.getImportantForAccessibility());
            Unit unit = Unit.f30640a;
            AbstractC9251a.m39692a(c1037c, null);
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC9251a.m39692a(c1037c, th);
                throw th2;
            }
        }
    }

    @Override // com.facebook.react.uimanager.ViewManager
    public Object updateState(C4960f view, C4815N props, InterfaceC4830W stateWrapper) throws Exception {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(props, "props");
        Intrinsics.checkNotNullParameter(stateWrapper, "stateWrapper");
        C1037c c1037c = new C1037c("ReactTextViewManager.updateState");
        try {
            InterfaceC4820S interfaceC4820S = stateWrapper instanceof InterfaceC4820S ? (InterfaceC4820S) stateWrapper : null;
            Object stateDataReference = interfaceC4820S != null ? interfaceC4820S.getStateDataReference() : null;
            if (stateDataReference instanceof PreparedLayout) {
                C4959e reactTextUpdateFromPreparedLayout = getReactTextUpdateFromPreparedLayout(view, (PreparedLayout) stateDataReference);
                AbstractC9251a.m39692a(c1037c, null);
                return reactTextUpdateFromPreparedLayout;
            }
            ReadableMapBuffer stateDataMapBuffer = stateWrapper.getStateDataMapBuffer();
            Object reactTextUpdate = stateDataMapBuffer != null ? getReactTextUpdate(view, props, stateDataMapBuffer) : null;
            AbstractC9251a.m39692a(c1037c, null);
            return reactTextUpdate;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC9251a.m39692a(c1037c, th);
                throw th2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.react.uimanager.BaseViewManager
    public void updateViewAccessibility(C4960f view) {
        Intrinsics.checkNotNullParameter(view, "view");
        C4961g.f19791z.m21701b(view, view.isFocusable(), view.getImportantForAccessibility());
    }

    public ReactTextViewManager(InterfaceC4963i interfaceC4963i) {
        this.reactTextViewManagerCallback = interfaceC4963i;
        if (C1212b.m4566y()) {
            setupViewRecycling();
        }
    }

    public final C4873u createShadowNodeInstance(InterfaceC4963i reactTextViewManagerCallback) {
        return new C4873u();
    }
}
