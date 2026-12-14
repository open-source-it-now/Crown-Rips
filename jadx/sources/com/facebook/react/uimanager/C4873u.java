package com.facebook.react.uimanager;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.modules.i18nmanager.C4734a;
import com.facebook.yoga.C5089f;
import com.facebook.yoga.EnumC5084a;
import com.facebook.yoga.EnumC5090g;
import com.facebook.yoga.EnumC5093j;
import com.facebook.yoga.EnumC5095l;
import com.facebook.yoga.EnumC5102s;
import com.facebook.yoga.EnumC5103t;
import com.facebook.yoga.EnumC5104u;
import com.facebook.yoga.EnumC5105v;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import com.google.firebase.messaging.Constants;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p110J1.AbstractC1026a;
import p342c4.InterfaceC4073a;
import p342c4.InterfaceC4074b;
import p580v3.C9228b;
import p580v3.EnumC9227a;

/* JADX INFO: renamed from: com.facebook.react.uimanager.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4873u extends AbstractC4814M {

    /* JADX INFO: renamed from: n */
    public static final a f19362n = new a(null);

    /* JADX INFO: renamed from: l */
    private final b f19363l = new b();

    /* JADX INFO: renamed from: m */
    public boolean f19364m;

    /* JADX INFO: renamed from: com.facebook.react.uimanager.u$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.u$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b {

        /* JADX INFO: renamed from: a */
        private float f19365a;

        /* JADX INFO: renamed from: b */
        private EnumC5104u f19366b = EnumC5104u.UNDEFINED;

        /* JADX INFO: renamed from: a */
        public final EnumC5104u m21241a() {
            return this.f19366b;
        }

        /* JADX INFO: renamed from: b */
        public final float m21242b() {
            return this.f19365a;
        }

        /* JADX INFO: renamed from: c */
        public final void m21243c(Dynamic dynamic) {
            Intrinsics.checkNotNullParameter(dynamic, "dynamic");
            if (dynamic.isNull()) {
                this.f19366b = EnumC5104u.UNDEFINED;
                this.f19365a = C5089f.f20243b;
                return;
            }
            if (dynamic.getType() != ReadableType.String) {
                if (dynamic.getType() == ReadableType.Number) {
                    this.f19366b = EnumC5104u.POINT;
                    this.f19365a = C4878z.m21280h(dynamic.asDouble());
                    return;
                } else {
                    this.f19366b = EnumC5104u.UNDEFINED;
                    this.f19365a = C5089f.f20243b;
                    return;
                }
            }
            String strAsString = dynamic.asString();
            if (Intrinsics.m34617b(strAsString, "auto")) {
                this.f19366b = EnumC5104u.AUTO;
                this.f19365a = C5089f.f20243b;
                return;
            }
            if (strAsString != null && StringsKt.m35021v(strAsString, "%", false, 2, null)) {
                this.f19366b = EnumC5104u.PERCENT;
                String strSubstring = strAsString.substring(0, strAsString.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                this.f19365a = Float.parseFloat(strSubstring);
                return;
            }
            AbstractC1026a.m3944F("ReactNative", "Unknown value: " + strAsString);
            this.f19366b = EnumC5104u.UNDEFINED;
            this.f19365a = C5089f.f20243b;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.u$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f19367a;

        static {
            int[] iArr = new int[EnumC5104u.values().length];
            try {
                iArr[EnumC5104u.POINT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC5104u.UNDEFINED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC5104u.AUTO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC5104u.PERCENT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f19367a = iArr;
        }
    }

    static {
        C9228b.m39638a("LayoutShadowNode", EnumC9227a.ERROR);
    }

    /* JADX INFO: renamed from: T */
    private final int m21240T(int i10) {
        C4734a c4734aM20692a = C4734a.f18910a.m20692a();
        C4831X c4831xM21016b = m21016b();
        Intrinsics.checkNotNullExpressionValue(c4831xM21016b, "getThemedContext(...)");
        if (c4734aM20692a.m20688d(c4831xM21016b)) {
            if (i10 == 0) {
                return 4;
            }
            if (i10 == 2) {
                return 5;
            }
        }
        return i10;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @InterfaceC4073a(name = "alignContent")
    public void setAlignContent(String str) {
        if (m21017c()) {
            return;
        }
        if (str == null) {
            m21018d(EnumC5084a.FLEX_START);
            return;
        }
        switch (str.hashCode()) {
            case -1881872635:
                if (str.equals("stretch")) {
                    m21018d(EnumC5084a.STRETCH);
                    return;
                }
                break;
            case -1720785339:
                if (str.equals("baseline")) {
                    m21018d(EnumC5084a.BASELINE);
                    return;
                }
                break;
            case -1364013995:
                if (str.equals("center")) {
                    m21018d(EnumC5084a.CENTER);
                    return;
                }
                break;
            case -46581362:
                if (str.equals("flex-start")) {
                    m21018d(EnumC5084a.FLEX_START);
                    return;
                }
                break;
            case 3005871:
                if (str.equals("auto")) {
                    m21018d(EnumC5084a.AUTO);
                    return;
                }
                break;
            case 441309761:
                if (str.equals("space-between")) {
                    m21018d(EnumC5084a.SPACE_BETWEEN);
                    return;
                }
                break;
            case 1742952711:
                if (str.equals("flex-end")) {
                    m21018d(EnumC5084a.FLEX_END);
                    return;
                }
                break;
            case 1937124468:
                if (str.equals("space-around")) {
                    m21018d(EnumC5084a.SPACE_AROUND);
                    return;
                }
                break;
            case 2055030478:
                if (str.equals("space-evenly")) {
                    m21018d(EnumC5084a.SPACE_EVENLY);
                    return;
                }
                break;
        }
        AbstractC1026a.m3944F("ReactNative", "invalid value for alignContent: " + str);
        m21018d(EnumC5084a.FLEX_START);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @InterfaceC4073a(name = "alignItems")
    public void setAlignItems(String str) {
        if (m21017c()) {
            return;
        }
        if (str == null) {
            m21019e(EnumC5084a.STRETCH);
            return;
        }
        switch (str.hashCode()) {
            case -1881872635:
                if (str.equals("stretch")) {
                    m21019e(EnumC5084a.STRETCH);
                    return;
                }
                break;
            case -1720785339:
                if (str.equals("baseline")) {
                    m21019e(EnumC5084a.BASELINE);
                    return;
                }
                break;
            case -1364013995:
                if (str.equals("center")) {
                    m21019e(EnumC5084a.CENTER);
                    return;
                }
                break;
            case -46581362:
                if (str.equals("flex-start")) {
                    m21019e(EnumC5084a.FLEX_START);
                    return;
                }
                break;
            case 3005871:
                if (str.equals("auto")) {
                    m21019e(EnumC5084a.AUTO);
                    return;
                }
                break;
            case 441309761:
                if (str.equals("space-between")) {
                    m21019e(EnumC5084a.SPACE_BETWEEN);
                    return;
                }
                break;
            case 1742952711:
                if (str.equals("flex-end")) {
                    m21019e(EnumC5084a.FLEX_END);
                    return;
                }
                break;
            case 1937124468:
                if (str.equals("space-around")) {
                    m21019e(EnumC5084a.SPACE_AROUND);
                    return;
                }
                break;
        }
        AbstractC1026a.m3944F("ReactNative", "invalid value for alignItems: " + str);
        m21019e(EnumC5084a.STRETCH);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @InterfaceC4073a(name = "alignSelf")
    public void setAlignSelf(String str) {
        if (m21017c()) {
            return;
        }
        if (str == null) {
            m21020f(EnumC5084a.AUTO);
            return;
        }
        switch (str.hashCode()) {
            case -1881872635:
                if (str.equals("stretch")) {
                    m21020f(EnumC5084a.STRETCH);
                    return;
                }
                break;
            case -1720785339:
                if (str.equals("baseline")) {
                    m21020f(EnumC5084a.BASELINE);
                    return;
                }
                break;
            case -1364013995:
                if (str.equals("center")) {
                    m21020f(EnumC5084a.CENTER);
                    return;
                }
                break;
            case -46581362:
                if (str.equals("flex-start")) {
                    m21020f(EnumC5084a.FLEX_START);
                    return;
                }
                break;
            case 3005871:
                if (str.equals("auto")) {
                    m21020f(EnumC5084a.AUTO);
                    return;
                }
                break;
            case 441309761:
                if (str.equals("space-between")) {
                    m21020f(EnumC5084a.SPACE_BETWEEN);
                    return;
                }
                break;
            case 1742952711:
                if (str.equals("flex-end")) {
                    m21020f(EnumC5084a.FLEX_END);
                    return;
                }
                break;
            case 1937124468:
                if (str.equals("space-around")) {
                    m21020f(EnumC5084a.SPACE_AROUND);
                    return;
                }
                break;
        }
        AbstractC1026a.m3944F("ReactNative", "invalid value for alignSelf: " + str);
        m21020f(EnumC5084a.AUTO);
    }

    @InterfaceC4073a(defaultFloat = Float.NaN, name = "aspectRatio")
    public void setAspectRatio(float f10) {
        m21000D(f10);
    }

    @InterfaceC4074b(defaultFloat = Float.NaN, names = {"borderWidth", "borderStartWidth", "borderEndWidth", "borderTopWidth", "borderBottomWidth", "borderLeftWidth", "borderRightWidth"})
    public void setBorderWidths(int i10, float f10) {
        if (m21017c()) {
            return;
        }
        m21021g(m21240T(C4871s0.f19353b[i10]), C4878z.m21281i(f10));
    }

    @InterfaceC4073a(name = "collapsable")
    public void setCollapsable(boolean z10) {
        this.f19364m = z10;
    }

    @InterfaceC4073a(name = "columnGap")
    public void setColumnGap(Dynamic columnGap) {
        Intrinsics.checkNotNullParameter(columnGap, "columnGap");
        if (m21017c()) {
            return;
        }
        this.f19363l.m21243c(columnGap);
        int i10 = c.f19367a[this.f19363l.m21241a().ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            m21022h(this.f19363l.m21242b());
        } else if (i10 == 4) {
            m21023i(this.f19363l.m21242b());
        }
        columnGap.recycle();
    }

    @InterfaceC4073a(name = Constants.ScionAnalytics.MessageType.DISPLAY_NOTIFICATION)
    public void setDisplay(String str) {
        if (m21017c()) {
            return;
        }
        if (str == null) {
            m21024j(EnumC5090g.FLEX);
            return;
        }
        if (Intrinsics.m34617b(str, "flex")) {
            m21024j(EnumC5090g.FLEX);
            return;
        }
        if (Intrinsics.m34617b(str, DevicePublicKeyStringDef.NONE)) {
            m21024j(EnumC5090g.NONE);
            return;
        }
        AbstractC1026a.m3944F("ReactNative", "invalid value for display: " + str);
        m21024j(EnumC5090g.FLEX);
    }

    @Override // com.facebook.react.uimanager.AbstractC4814M
    @InterfaceC4073a(defaultFloat = 0.0f, name = "flex")
    public void setFlex(float f10) {
        if (m21017c()) {
            return;
        }
        super.setFlex(f10);
    }

    @InterfaceC4073a(name = "flexBasis")
    public void setFlexBasis(Dynamic flexBasis) {
        Intrinsics.checkNotNullParameter(flexBasis, "flexBasis");
        if (m21017c()) {
            return;
        }
        this.f19363l.m21243c(flexBasis);
        int i10 = c.f19367a[this.f19363l.m21241a().ordinal()];
        if (i10 == 1 || i10 == 2) {
            m21025k(this.f19363l.m21242b());
        } else if (i10 == 3) {
            m21026l();
        } else if (i10 == 4) {
            m21027m(this.f19363l.m21242b());
        }
        flexBasis.recycle();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @InterfaceC4073a(name = "flexDirection")
    public void setFlexDirection(String str) {
        if (m21017c()) {
            return;
        }
        if (str == null) {
            m21028n(EnumC5093j.COLUMN);
            return;
        }
        switch (str.hashCode()) {
            case -1448970769:
                if (str.equals("row-reverse")) {
                    m21028n(EnumC5093j.ROW_REVERSE);
                    return;
                }
                break;
            case -1354837162:
                if (str.equals("column")) {
                    m21028n(EnumC5093j.COLUMN);
                    return;
                }
                break;
            case 113114:
                if (str.equals("row")) {
                    m21028n(EnumC5093j.ROW);
                    return;
                }
                break;
            case 1272730475:
                if (str.equals("column-reverse")) {
                    m21028n(EnumC5093j.COLUMN_REVERSE);
                    return;
                }
                break;
        }
        AbstractC1026a.m3944F("ReactNative", "invalid value for flexDirection: " + str);
        m21028n(EnumC5093j.COLUMN);
    }

    @Override // com.facebook.react.uimanager.AbstractC4814M
    @InterfaceC4073a(defaultFloat = 0.0f, name = "flexGrow")
    public void setFlexGrow(float f10) {
        if (m21017c()) {
            return;
        }
        super.setFlexGrow(f10);
    }

    @Override // com.facebook.react.uimanager.AbstractC4814M
    @InterfaceC4073a(defaultFloat = 0.0f, name = "flexShrink")
    public void setFlexShrink(float f10) {
        if (m21017c()) {
            return;
        }
        super.setFlexShrink(f10);
    }

    @InterfaceC4073a(name = "flexWrap")
    public void setFlexWrap(String str) {
        if (m21017c()) {
            return;
        }
        if (str == null) {
            m21029o(EnumC5105v.NO_WRAP);
            return;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -1039592053) {
            if (iHashCode != -749527969) {
                if (iHashCode == 3657802 && str.equals("wrap")) {
                    m21029o(EnumC5105v.WRAP);
                    return;
                }
            } else if (str.equals("wrap-reverse")) {
                m21029o(EnumC5105v.WRAP_REVERSE);
                return;
            }
        } else if (str.equals("nowrap")) {
            m21029o(EnumC5105v.NO_WRAP);
            return;
        }
        AbstractC1026a.m3944F("ReactNative", "invalid value for flexWrap: " + str);
        m21029o(EnumC5105v.NO_WRAP);
    }

    @InterfaceC4073a(name = "gap")
    public void setGap(Dynamic gap) {
        Intrinsics.checkNotNullParameter(gap, "gap");
        if (m21017c()) {
            return;
        }
        this.f19363l.m21243c(gap);
        int i10 = c.f19367a[this.f19363l.m21241a().ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            m21030p(this.f19363l.m21242b());
        } else if (i10 == 4) {
            m21031q(this.f19363l.m21242b());
        }
        gap.recycle();
    }

    @InterfaceC4073a(name = "height")
    public void setHeight(Dynamic height) {
        Intrinsics.checkNotNullParameter(height, "height");
        if (m21017c()) {
            return;
        }
        this.f19363l.m21243c(height);
        int i10 = c.f19367a[this.f19363l.m21241a().ordinal()];
        if (i10 == 1 || i10 == 2) {
            m21001E(this.f19363l.m21242b());
        } else if (i10 == 3) {
            m21002F();
        } else if (i10 == 4) {
            m21003G(this.f19363l.m21242b());
        }
        height.recycle();
    }

    @InterfaceC4073a(name = "inset")
    public void setInset(Dynamic inset) {
        Intrinsics.checkNotNullParameter(inset, "inset");
    }

    @InterfaceC4074b(names = {"insetBlock", "insetBlockEnd", "insetBlockStart"})
    public void setInsetBlock(int i10, Dynamic inset) {
        Intrinsics.checkNotNullParameter(inset, "inset");
    }

    @InterfaceC4074b(names = {"insetInline", "insetInlineEnd", "insetInlineStart"})
    public void setInsetInline(int i10, Dynamic inset) {
        Intrinsics.checkNotNullParameter(inset, "inset");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @InterfaceC4073a(name = "justifyContent")
    public void setJustifyContent(String str) {
        if (m21017c()) {
            return;
        }
        if (str == null) {
            m21032r(EnumC5095l.FLEX_START);
            return;
        }
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    m21032r(EnumC5095l.CENTER);
                    return;
                }
                break;
            case -46581362:
                if (str.equals("flex-start")) {
                    m21032r(EnumC5095l.FLEX_START);
                    return;
                }
                break;
            case 441309761:
                if (str.equals("space-between")) {
                    m21032r(EnumC5095l.SPACE_BETWEEN);
                    return;
                }
                break;
            case 1742952711:
                if (str.equals("flex-end")) {
                    m21032r(EnumC5095l.FLEX_END);
                    return;
                }
                break;
            case 1937124468:
                if (str.equals("space-around")) {
                    m21032r(EnumC5095l.SPACE_AROUND);
                    return;
                }
                break;
            case 2055030478:
                if (str.equals("space-evenly")) {
                    m21032r(EnumC5095l.SPACE_EVENLY);
                    return;
                }
                break;
        }
        AbstractC1026a.m3944F("ReactNative", "invalid value for justifyContent: " + str);
        m21032r(EnumC5095l.FLEX_START);
    }

    @InterfaceC4074b(names = {"marginBlock", "marginBlockEnd", "marginBlockStart"})
    public void setMarginBlock(int i10, Dynamic margin) {
        Intrinsics.checkNotNullParameter(margin, "margin");
    }

    @InterfaceC4074b(names = {"marginInline", "marginInlineEnd", "marginInlineStart"})
    public void setMarginInline(int i10, Dynamic margin) {
        Intrinsics.checkNotNullParameter(margin, "margin");
    }

    @InterfaceC4074b(names = {"margin", "marginVertical", "marginHorizontal", "marginStart", "marginEnd", "marginTop", "marginBottom", "marginLeft", "marginRight"})
    public void setMargins(int i10, Dynamic margin) {
        Intrinsics.checkNotNullParameter(margin, "margin");
        if (m21017c()) {
            return;
        }
        int iM21240T = m21240T(C4871s0.f19354c[i10]);
        this.f19363l.m21243c(margin);
        int i11 = c.f19367a[this.f19363l.m21241a().ordinal()];
        if (i11 == 1 || i11 == 2) {
            m21033s(iM21240T, this.f19363l.m21242b());
        } else if (i11 == 3) {
            m21034t(iM21240T);
        } else if (i11 == 4) {
            m21035u(iM21240T, this.f19363l.m21242b());
        }
        margin.recycle();
    }

    @InterfaceC4073a(name = "maxHeight")
    public void setMaxHeight(Dynamic maxHeight) {
        Intrinsics.checkNotNullParameter(maxHeight, "maxHeight");
        if (m21017c()) {
            return;
        }
        this.f19363l.m21243c(maxHeight);
        int i10 = c.f19367a[this.f19363l.m21241a().ordinal()];
        if (i10 == 1 || i10 == 2) {
            m21004H(this.f19363l.m21242b());
        } else if (i10 == 4) {
            m21005I(this.f19363l.m21242b());
        }
        maxHeight.recycle();
    }

    @InterfaceC4073a(name = "maxWidth")
    public void setMaxWidth(Dynamic maxWidth) {
        Intrinsics.checkNotNullParameter(maxWidth, "maxWidth");
        if (m21017c()) {
            return;
        }
        this.f19363l.m21243c(maxWidth);
        int i10 = c.f19367a[this.f19363l.m21241a().ordinal()];
        if (i10 == 1 || i10 == 2) {
            m21006J(this.f19363l.m21242b());
        } else if (i10 == 4) {
            m21007K(this.f19363l.m21242b());
        }
        maxWidth.recycle();
    }

    @InterfaceC4073a(name = "minHeight")
    public void setMinHeight(Dynamic minHeight) {
        Intrinsics.checkNotNullParameter(minHeight, "minHeight");
        if (m21017c()) {
            return;
        }
        this.f19363l.m21243c(minHeight);
        int i10 = c.f19367a[this.f19363l.m21241a().ordinal()];
        if (i10 == 1 || i10 == 2) {
            m21008L(this.f19363l.m21242b());
        } else if (i10 == 4) {
            m21009M(this.f19363l.m21242b());
        }
        minHeight.recycle();
    }

    @InterfaceC4073a(name = "minWidth")
    public void setMinWidth(Dynamic minWidth) {
        Intrinsics.checkNotNullParameter(minWidth, "minWidth");
        if (m21017c()) {
            return;
        }
        this.f19363l.m21243c(minWidth);
        int i10 = c.f19367a[this.f19363l.m21241a().ordinal()];
        if (i10 == 1 || i10 == 2) {
            m21010N(this.f19363l.m21242b());
        } else if (i10 == 4) {
            m21011O(this.f19363l.m21242b());
        }
        minWidth.recycle();
    }

    @InterfaceC4073a(name = "overflow")
    public void setOverflow(String str) {
        if (m21017c()) {
            return;
        }
        if (str == null) {
            m21036v(EnumC5102s.VISIBLE);
            return;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != -1217487446) {
            if (iHashCode != -907680051) {
                if (iHashCode == 466743410 && str.equals("visible")) {
                    m21036v(EnumC5102s.VISIBLE);
                    return;
                }
            } else if (str.equals("scroll")) {
                m21036v(EnumC5102s.SCROLL);
                return;
            }
        } else if (str.equals("hidden")) {
            m21036v(EnumC5102s.HIDDEN);
            return;
        }
        AbstractC1026a.m3944F("ReactNative", "invalid value for overflow: " + str);
        m21036v(EnumC5102s.VISIBLE);
    }

    @InterfaceC4074b(names = {"paddingBlock", "paddingBlockEnd", "paddingBlockStart"})
    public void setPaddingBlock(int i10, Dynamic padding) {
        Intrinsics.checkNotNullParameter(padding, "padding");
    }

    @InterfaceC4074b(names = {"paddingInline", "paddingInlineEnd", "paddingInlineStart"})
    public void setPaddingInline(int i10, Dynamic padding) {
        Intrinsics.checkNotNullParameter(padding, "padding");
    }

    @InterfaceC4074b(names = {"padding", "paddingVertical", "paddingHorizontal", "paddingStart", "paddingEnd", "paddingTop", "paddingBottom", "paddingLeft", "paddingRight"})
    public void setPaddings(int i10, Dynamic padding) {
        Intrinsics.checkNotNullParameter(padding, "padding");
        if (m21017c()) {
            return;
        }
        int iM21240T = m21240T(C4871s0.f19354c[i10]);
        this.f19363l.m21243c(padding);
        int i11 = c.f19367a[this.f19363l.m21241a().ordinal()];
        if (i11 == 1 || i11 == 2) {
            m21037w(iM21240T, this.f19363l.m21242b());
        } else if (i11 == 4) {
            m21038x(iM21240T, this.f19363l.m21242b());
        }
        padding.recycle();
    }

    @InterfaceC4073a(name = "position")
    public void setPosition(String str) {
        if (m21017c()) {
            return;
        }
        if (str == null) {
            m20997A(EnumC5103t.RELATIVE);
            return;
        }
        if (Intrinsics.m34617b(str, "relative")) {
            m20997A(EnumC5103t.RELATIVE);
            return;
        }
        if (Intrinsics.m34617b(str, "absolute")) {
            m20997A(EnumC5103t.ABSOLUTE);
            return;
        }
        AbstractC1026a.m3944F("ReactNative", "invalid value for position: " + str);
        m20997A(EnumC5103t.RELATIVE);
    }

    @InterfaceC4074b(names = {"start", "end", "left", "right", "top", "bottom"})
    public void setPositionValues(int i10, Dynamic position) {
        Intrinsics.checkNotNullParameter(position, "position");
        if (m21017c()) {
            return;
        }
        int iM21240T = m21240T(new int[]{4, 5, 0, 2, 1, 3}[i10]);
        this.f19363l.m21243c(position);
        int i11 = c.f19367a[this.f19363l.m21241a().ordinal()];
        if (i11 == 1 || i11 == 2) {
            m21039y(iM21240T, this.f19363l.m21242b());
        } else if (i11 == 4) {
            m21040z(iM21240T, this.f19363l.m21242b());
        }
        position.recycle();
    }

    @InterfaceC4073a(name = "rowGap")
    public void setRowGap(Dynamic rowGap) {
        Intrinsics.checkNotNullParameter(rowGap, "rowGap");
        if (m21017c()) {
            return;
        }
        this.f19363l.m21243c(rowGap);
        int i10 = c.f19367a[this.f19363l.m21241a().ordinal()];
        if (i10 == 1 || i10 == 2 || i10 == 3) {
            m20998B(this.f19363l.m21242b());
        } else if (i10 == 4) {
            m20999C(this.f19363l.m21242b());
        }
        rowGap.recycle();
    }

    @Override // com.facebook.react.uimanager.AbstractC4814M
    @InterfaceC4073a(name = "onLayout")
    public void setShouldNotifyOnLayout(boolean z10) {
        super.setShouldNotifyOnLayout(z10);
    }

    @InterfaceC4073a(name = "width")
    public void setWidth(Dynamic width) {
        Intrinsics.checkNotNullParameter(width, "width");
        if (m21017c()) {
            return;
        }
        this.f19363l.m21243c(width);
        int i10 = c.f19367a[this.f19363l.m21241a().ordinal()];
        if (i10 == 1 || i10 == 2) {
            m21012P(this.f19363l.m21242b());
        } else if (i10 == 3) {
            m21013Q();
        } else if (i10 == 4) {
            m21014R(this.f19363l.m21242b());
        }
        width.recycle();
    }

    @InterfaceC4073a(name = "collapsableChildren")
    public void setCollapsableChildren(boolean z10) {
    }

    @InterfaceC4073a(name = "onPointerEnter")
    public void setShouldNotifyPointerEnter(boolean z10) {
    }

    @InterfaceC4073a(name = "onPointerLeave")
    public void setShouldNotifyPointerLeave(boolean z10) {
    }

    @InterfaceC4073a(name = "onPointerMove")
    public void setShouldNotifyPointerMove(boolean z10) {
    }
}
