package com.facebook.react.uimanager;

import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.EditText;
import com.facebook.react.AbstractC4683k;
import com.facebook.react.AbstractC4774n;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.UIManager;
import com.facebook.react.bridge.WritableMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.CommonStatusCodes;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.messaging.Constants;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p156N.AbstractC1618W;
import p168O.C1759i;
import p168O.C1760j;
import p216S.AbstractC2236a;
import p353d3.AbstractC6007a;
import p381f4.AbstractC6457e;
import p418i4.C6838a;
import p462l8.AbstractC8213r;
import p462l8.C8206k;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: com.facebook.react.uimanager.B */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4801B extends AbstractC2236a {

    /* JADX INFO: renamed from: u */
    public static final c f19126u = new c(null);

    /* JADX INFO: renamed from: v */
    private static final Map f19127v = AbstractC7944L.m34336l(AbstractC8213r.m35247a("activate", Integer.valueOf(C1759i.a.f5800i.m6943b())), AbstractC8213r.m35247a("longpress", Integer.valueOf(C1759i.a.f5801j.m6943b())), AbstractC8213r.m35247a("increment", Integer.valueOf(C1759i.a.f5808q.m6943b())), AbstractC8213r.m35247a("decrement", Integer.valueOf(C1759i.a.f5809r.m6943b())), AbstractC8213r.m35247a("expand", Integer.valueOf(C1759i.a.f5814w.m6943b())), AbstractC8213r.m35247a("collapse", Integer.valueOf(C1759i.a.f5815x.m6943b())));

    /* JADX INFO: renamed from: w */
    private static int f19128w = 1056964608;

    /* JADX INFO: renamed from: x */
    private static final Map f19129x = new HashMap();

    /* JADX INFO: renamed from: q */
    private final View f19130q;

    /* JADX INFO: renamed from: r */
    private final Handler f19131r;

    /* JADX INFO: renamed from: s */
    private final HashMap f19132s;

    /* JADX INFO: renamed from: t */
    private View f19133t;

    /* JADX INFO: renamed from: com.facebook.react.uimanager.B$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a extends AbstractC6457e {

        /* JADX INFO: renamed from: i */
        private final WritableMap f19134i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(WritableMap accessibilityEventData, int i10, int i11) {
            super(i10, i11);
            Intrinsics.checkNotNullParameter(accessibilityEventData, "accessibilityEventData");
            this.f19134i = accessibilityEventData;
        }

        @Override // p381f4.AbstractC6457e
        /* JADX INFO: renamed from: i */
        public WritableMap mo4909i() {
            return this.f19134i;
        }

        @Override // p381f4.AbstractC6457e
        /* JADX INFO: renamed from: j */
        public String mo4910j() {
            return "topAccessibilityAction";
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.B$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum b {
        NONE,
        BUTTON,
        DROPDOWNLIST,
        TOGGLEBUTTON,
        LINK,
        SEARCH,
        IMAGE,
        IMAGEBUTTON,
        KEYBOARDKEY,
        TEXT,
        ADJUSTABLE,
        SUMMARY,
        HEADER,
        ALERT,
        CHECKBOX,
        COMBOBOX,
        MENU,
        MENUBAR,
        MENUITEM,
        PROGRESSBAR,
        RADIO,
        RADIOGROUP,
        SCROLLBAR,
        SPINBUTTON,
        SWITCH,
        TAB,
        TABLIST,
        TIMER,
        LIST,
        GRID,
        PAGER,
        SCROLLVIEW,
        HORIZONTALSCROLLVIEW,
        VIEWGROUP,
        WEBVIEW,
        DRAWERLAYOUT,
        SLIDINGDRAWER,
        ICONMENU,
        TOOLBAR;


        /* JADX INFO: renamed from: V */
        private static final /* synthetic */ EnumEntries f19156V = AbstractC8800a.m37687a(m20958a());

        /* JADX INFO: renamed from: a */
        public static final a f19157a = new a(null);

        /* JADX INFO: renamed from: com.facebook.react.uimanager.B$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a {

            /* JADX INFO: renamed from: com.facebook.react.uimanager.B$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
            public /* synthetic */ class C9577a {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f19177a;

                /* JADX INFO: renamed from: b */
                public static final /* synthetic */ int[] f19178b;

                static {
                    int[] iArr = new int[b.values().length];
                    try {
                        iArr[b.BUTTON.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[b.DROPDOWNLIST.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[b.TOGGLEBUTTON.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    try {
                        iArr[b.SEARCH.ordinal()] = 4;
                    } catch (NoSuchFieldError unused4) {
                    }
                    try {
                        iArr[b.IMAGE.ordinal()] = 5;
                    } catch (NoSuchFieldError unused5) {
                    }
                    try {
                        iArr[b.IMAGEBUTTON.ordinal()] = 6;
                    } catch (NoSuchFieldError unused6) {
                    }
                    try {
                        iArr[b.KEYBOARDKEY.ordinal()] = 7;
                    } catch (NoSuchFieldError unused7) {
                    }
                    try {
                        iArr[b.TEXT.ordinal()] = 8;
                    } catch (NoSuchFieldError unused8) {
                    }
                    try {
                        iArr[b.ADJUSTABLE.ordinal()] = 9;
                    } catch (NoSuchFieldError unused9) {
                    }
                    try {
                        iArr[b.CHECKBOX.ordinal()] = 10;
                    } catch (NoSuchFieldError unused10) {
                    }
                    try {
                        iArr[b.RADIO.ordinal()] = 11;
                    } catch (NoSuchFieldError unused11) {
                    }
                    try {
                        iArr[b.SPINBUTTON.ordinal()] = 12;
                    } catch (NoSuchFieldError unused12) {
                    }
                    try {
                        iArr[b.SWITCH.ordinal()] = 13;
                    } catch (NoSuchFieldError unused13) {
                    }
                    try {
                        iArr[b.LIST.ordinal()] = 14;
                    } catch (NoSuchFieldError unused14) {
                    }
                    try {
                        iArr[b.GRID.ordinal()] = 15;
                    } catch (NoSuchFieldError unused15) {
                    }
                    try {
                        iArr[b.SCROLLVIEW.ordinal()] = 16;
                    } catch (NoSuchFieldError unused16) {
                    }
                    try {
                        iArr[b.HORIZONTALSCROLLVIEW.ordinal()] = 17;
                    } catch (NoSuchFieldError unused17) {
                    }
                    try {
                        iArr[b.PAGER.ordinal()] = 18;
                    } catch (NoSuchFieldError unused18) {
                    }
                    try {
                        iArr[b.DRAWERLAYOUT.ordinal()] = 19;
                    } catch (NoSuchFieldError unused19) {
                    }
                    try {
                        iArr[b.SLIDINGDRAWER.ordinal()] = 20;
                    } catch (NoSuchFieldError unused20) {
                    }
                    try {
                        iArr[b.ICONMENU.ordinal()] = 21;
                    } catch (NoSuchFieldError unused21) {
                    }
                    try {
                        iArr[b.VIEWGROUP.ordinal()] = 22;
                    } catch (NoSuchFieldError unused22) {
                    }
                    try {
                        iArr[b.WEBVIEW.ordinal()] = 23;
                    } catch (NoSuchFieldError unused23) {
                    }
                    try {
                        iArr[b.NONE.ordinal()] = 24;
                    } catch (NoSuchFieldError unused24) {
                    }
                    try {
                        iArr[b.LINK.ordinal()] = 25;
                    } catch (NoSuchFieldError unused25) {
                    }
                    try {
                        iArr[b.SUMMARY.ordinal()] = 26;
                    } catch (NoSuchFieldError unused26) {
                    }
                    try {
                        iArr[b.HEADER.ordinal()] = 27;
                    } catch (NoSuchFieldError unused27) {
                    }
                    try {
                        iArr[b.ALERT.ordinal()] = 28;
                    } catch (NoSuchFieldError unused28) {
                    }
                    try {
                        iArr[b.COMBOBOX.ordinal()] = 29;
                    } catch (NoSuchFieldError unused29) {
                    }
                    try {
                        iArr[b.MENU.ordinal()] = 30;
                    } catch (NoSuchFieldError unused30) {
                    }
                    try {
                        iArr[b.MENUBAR.ordinal()] = 31;
                    } catch (NoSuchFieldError unused31) {
                    }
                    try {
                        iArr[b.MENUITEM.ordinal()] = 32;
                    } catch (NoSuchFieldError unused32) {
                    }
                    try {
                        iArr[b.PROGRESSBAR.ordinal()] = 33;
                    } catch (NoSuchFieldError unused33) {
                    }
                    try {
                        iArr[b.RADIOGROUP.ordinal()] = 34;
                    } catch (NoSuchFieldError unused34) {
                    }
                    try {
                        iArr[b.SCROLLBAR.ordinal()] = 35;
                    } catch (NoSuchFieldError unused35) {
                    }
                    try {
                        iArr[b.TAB.ordinal()] = 36;
                    } catch (NoSuchFieldError unused36) {
                    }
                    try {
                        iArr[b.TABLIST.ordinal()] = 37;
                    } catch (NoSuchFieldError unused37) {
                    }
                    try {
                        iArr[b.TIMER.ordinal()] = 38;
                    } catch (NoSuchFieldError unused38) {
                    }
                    try {
                        iArr[b.TOOLBAR.ordinal()] = 39;
                    } catch (NoSuchFieldError unused39) {
                    }
                    f19177a = iArr;
                    int[] iArr2 = new int[d.values().length];
                    try {
                        iArr2[d.ALERT.ordinal()] = 1;
                    } catch (NoSuchFieldError unused40) {
                    }
                    try {
                        iArr2[d.BUTTON.ordinal()] = 2;
                    } catch (NoSuchFieldError unused41) {
                    }
                    try {
                        iArr2[d.CHECKBOX.ordinal()] = 3;
                    } catch (NoSuchFieldError unused42) {
                    }
                    try {
                        iArr2[d.COMBOBOX.ordinal()] = 4;
                    } catch (NoSuchFieldError unused43) {
                    }
                    try {
                        iArr2[d.GRID.ordinal()] = 5;
                    } catch (NoSuchFieldError unused44) {
                    }
                    try {
                        iArr2[d.HEADING.ordinal()] = 6;
                    } catch (NoSuchFieldError unused45) {
                    }
                    try {
                        iArr2[d.IMG.ordinal()] = 7;
                    } catch (NoSuchFieldError unused46) {
                    }
                    try {
                        iArr2[d.LINK.ordinal()] = 8;
                    } catch (NoSuchFieldError unused47) {
                    }
                    try {
                        iArr2[d.LIST.ordinal()] = 9;
                    } catch (NoSuchFieldError unused48) {
                    }
                    try {
                        iArr2[d.MENU.ordinal()] = 10;
                    } catch (NoSuchFieldError unused49) {
                    }
                    try {
                        iArr2[d.MENUBAR.ordinal()] = 11;
                    } catch (NoSuchFieldError unused50) {
                    }
                    try {
                        iArr2[d.MENUITEM.ordinal()] = 12;
                    } catch (NoSuchFieldError unused51) {
                    }
                    try {
                        iArr2[d.NONE.ordinal()] = 13;
                    } catch (NoSuchFieldError unused52) {
                    }
                    try {
                        iArr2[d.PROGRESSBAR.ordinal()] = 14;
                    } catch (NoSuchFieldError unused53) {
                    }
                    try {
                        iArr2[d.RADIO.ordinal()] = 15;
                    } catch (NoSuchFieldError unused54) {
                    }
                    try {
                        iArr2[d.RADIOGROUP.ordinal()] = 16;
                    } catch (NoSuchFieldError unused55) {
                    }
                    try {
                        iArr2[d.SCROLLBAR.ordinal()] = 17;
                    } catch (NoSuchFieldError unused56) {
                    }
                    try {
                        iArr2[d.SEARCHBOX.ordinal()] = 18;
                    } catch (NoSuchFieldError unused57) {
                    }
                    try {
                        iArr2[d.SLIDER.ordinal()] = 19;
                    } catch (NoSuchFieldError unused58) {
                    }
                    try {
                        iArr2[d.SPINBUTTON.ordinal()] = 20;
                    } catch (NoSuchFieldError unused59) {
                    }
                    try {
                        iArr2[d.SUMMARY.ordinal()] = 21;
                    } catch (NoSuchFieldError unused60) {
                    }
                    try {
                        iArr2[d.SWITCH.ordinal()] = 22;
                    } catch (NoSuchFieldError unused61) {
                    }
                    try {
                        iArr2[d.TAB.ordinal()] = 23;
                    } catch (NoSuchFieldError unused62) {
                    }
                    try {
                        iArr2[d.TABLIST.ordinal()] = 24;
                    } catch (NoSuchFieldError unused63) {
                    }
                    try {
                        iArr2[d.TIMER.ordinal()] = 25;
                    } catch (NoSuchFieldError unused64) {
                    }
                    try {
                        iArr2[d.TOOLBAR.ordinal()] = 26;
                    } catch (NoSuchFieldError unused65) {
                    }
                    f19178b = iArr2;
                }
            }

            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final b m20961a(d role) {
                Intrinsics.checkNotNullParameter(role, "role");
                switch (C9577a.f19178b[role.ordinal()]) {
                    case 1:
                        return b.ALERT;
                    case 2:
                        return b.BUTTON;
                    case 3:
                        return b.CHECKBOX;
                    case 4:
                        return b.COMBOBOX;
                    case 5:
                        return b.GRID;
                    case 6:
                        return b.HEADER;
                    case 7:
                        return b.IMAGE;
                    case 8:
                        return b.LINK;
                    case 9:
                        return b.LIST;
                    case 10:
                        return b.MENU;
                    case 11:
                        return b.MENUBAR;
                    case 12:
                        return b.MENUITEM;
                    case 13:
                        return b.NONE;
                    case 14:
                        return b.PROGRESSBAR;
                    case 15:
                        return b.RADIO;
                    case 16:
                        return b.RADIOGROUP;
                    case 17:
                        return b.SCROLLBAR;
                    case ConnectionResult.SERVICE_UPDATING /* 18 */:
                        return b.SEARCH;
                    case 19:
                        return b.ADJUSTABLE;
                    case 20:
                        return b.SPINBUTTON;
                    case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                        return b.SUMMARY;
                    case 22:
                        return b.SWITCH;
                    case ConnectionResult.API_DISABLED /* 23 */:
                        return b.TAB;
                    case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                        return b.TABLIST;
                    case 25:
                        return b.TIMER;
                    case 26:
                        return b.TOOLBAR;
                    default:
                        return null;
                }
            }

            /* JADX INFO: renamed from: b */
            public final b m20962b(String str) {
                if (str == null) {
                    return b.NONE;
                }
                for (b bVar : b.m20960c()) {
                    if (StringsKt.m35022w(bVar.name(), str, true)) {
                        return bVar;
                    }
                }
                throw new IllegalArgumentException("Invalid accessibility role value: " + str);
            }

            /* JADX INFO: renamed from: c */
            public final b m20963c(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                d dVar = (d) view.getTag(AbstractC4683k.f18783E);
                return dVar != null ? m20961a(dVar) : (b) view.getTag(AbstractC4683k.f18796h);
            }

            /* JADX INFO: renamed from: d */
            public final String m20964d(b role) {
                Intrinsics.checkNotNullParameter(role, "role");
                switch (C9577a.f19177a[role.ordinal()]) {
                    case 1:
                        return "android.widget.Button";
                    case 2:
                        return "android.widget.Spinner";
                    case 3:
                        return "android.widget.ToggleButton";
                    case 4:
                        return "android.widget.EditText";
                    case 5:
                        return "android.widget.ImageView";
                    case 6:
                        return "android.widget.ImageButton";
                    case 7:
                        return "android.inputmethodservice.Keyboard$Key";
                    case 8:
                        return "android.widget.TextView";
                    case 9:
                        return "android.widget.SeekBar";
                    case 10:
                        return "android.widget.CheckBox";
                    case 11:
                        return "android.widget.RadioButton";
                    case 12:
                        return "android.widget.SpinButton";
                    case 13:
                        return "android.widget.Switch";
                    case 14:
                        return "android.widget.AbsListView";
                    case 15:
                        return "android.widget.GridView";
                    case 16:
                        return "android.widget.ScrollView";
                    case 17:
                        return "android.widget.HorizontalScrollView";
                    case ConnectionResult.SERVICE_UPDATING /* 18 */:
                        return "androidx.viewpager.widget.ViewPager";
                    case 19:
                        return "androidx.drawerlayout.widget.DrawerLayout";
                    case 20:
                        return "android.widget.SlidingDrawer";
                    case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                        return "com.android.internal.view.menu.IconMenuView";
                    case 22:
                        return "android.view.ViewGroup";
                    case ConnectionResult.API_DISABLED /* 23 */:
                        return "android.webkit.WebView";
                    case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                        return "android.view.View";
                    default:
                        throw new C8206k();
                }
            }

            private a() {
            }
        }

        /* JADX INFO: renamed from: b */
        public static final b m20959b(String str) {
            return f19157a.m20962b(str);
        }

        /* JADX INFO: renamed from: c */
        public static EnumEntries m20960c() {
            return f19156V;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.B$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c {

        /* JADX INFO: renamed from: com.facebook.react.uimanager.B$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f19179a;

            static {
                int[] iArr = new int[b.values().length];
                try {
                    iArr[b.LINK.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[b.IMAGE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[b.IMAGEBUTTON.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[b.BUTTON.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[b.TOGGLEBUTTON.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                try {
                    iArr[b.SUMMARY.ordinal()] = 6;
                } catch (NoSuchFieldError unused6) {
                }
                try {
                    iArr[b.HEADER.ordinal()] = 7;
                } catch (NoSuchFieldError unused7) {
                }
                try {
                    iArr[b.ALERT.ordinal()] = 8;
                } catch (NoSuchFieldError unused8) {
                }
                try {
                    iArr[b.COMBOBOX.ordinal()] = 9;
                } catch (NoSuchFieldError unused9) {
                }
                try {
                    iArr[b.MENU.ordinal()] = 10;
                } catch (NoSuchFieldError unused10) {
                }
                try {
                    iArr[b.MENUBAR.ordinal()] = 11;
                } catch (NoSuchFieldError unused11) {
                }
                try {
                    iArr[b.MENUITEM.ordinal()] = 12;
                } catch (NoSuchFieldError unused12) {
                }
                try {
                    iArr[b.PROGRESSBAR.ordinal()] = 13;
                } catch (NoSuchFieldError unused13) {
                }
                try {
                    iArr[b.RADIOGROUP.ordinal()] = 14;
                } catch (NoSuchFieldError unused14) {
                }
                try {
                    iArr[b.SCROLLBAR.ordinal()] = 15;
                } catch (NoSuchFieldError unused15) {
                }
                try {
                    iArr[b.SPINBUTTON.ordinal()] = 16;
                } catch (NoSuchFieldError unused16) {
                }
                try {
                    iArr[b.TAB.ordinal()] = 17;
                } catch (NoSuchFieldError unused17) {
                }
                try {
                    iArr[b.TABLIST.ordinal()] = 18;
                } catch (NoSuchFieldError unused18) {
                }
                try {
                    iArr[b.TIMER.ordinal()] = 19;
                } catch (NoSuchFieldError unused19) {
                }
                try {
                    iArr[b.TOOLBAR.ordinal()] = 20;
                } catch (NoSuchFieldError unused20) {
                }
                f19179a = iArr;
            }
        }

        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: e */
        private final boolean m20966e(C1759i c1759i) {
            if (c1759i == null) {
                return false;
            }
            CharSequence charSequenceM6858D = c1759i.m6858D();
            return !(charSequenceM6858D == null || charSequenceM6858D.length() == 0) || c1759i.m6875M() || m20973g(c1759i);
        }

        /* JADX INFO: renamed from: k */
        private final String m20967k(StringBuilder sb2) {
            int length = sb2.length();
            if (length > 0) {
                sb2.delete(length - 2, length);
            }
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: n */
        public final void m20968n(C1759i c1759i, ReadableMap readableMap) {
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                Dynamic dynamic = readableMap.getDynamic(strNextKey);
                if (Intrinsics.m34617b(strNextKey, "selected") && dynamic.getType() == ReadableType.Boolean) {
                    c1759i.m6874L0(dynamic.asBoolean());
                } else if (Intrinsics.m34617b(strNextKey, "disabled") && dynamic.getType() == ReadableType.Boolean) {
                    c1759i.m6932u0(!dynamic.asBoolean());
                } else if (Intrinsics.m34617b(strNextKey, "checked") && dynamic.getType() == ReadableType.Boolean) {
                    boolean zAsBoolean = dynamic.asBoolean();
                    c1759i.m6920n0(true);
                    c1759i.m6921o0(zAsBoolean);
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public final C1759i m20969b(View view) {
            if (view == null) {
                return null;
            }
            C1759i c1759iM6843e0 = C1759i.m6843e0();
            try {
                AbstractC1618W.m6082V(view, c1759iM6843e0);
                return c1759iM6843e0;
            } catch (NullPointerException unused) {
                return null;
            }
        }

        /* JADX INFO: renamed from: c */
        public final CharSequence m20970c(View view, C1759i c1759i) {
            Intrinsics.checkNotNullParameter(view, "view");
            C1759i c1759iM20969b = c1759i == null ? m20969b(view) : C1759i.m6845f0(c1759i);
            if (c1759iM20969b == null) {
                return null;
            }
            CharSequence charSequenceM6931u = c1759iM20969b.m6931u();
            CharSequence charSequenceM6862F = c1759iM20969b.m6862F();
            boolean z10 = charSequenceM6862F == null || charSequenceM6862F.length() == 0;
            boolean z11 = view instanceof EditText;
            StringBuilder sb2 = new StringBuilder();
            if (charSequenceM6931u != null && charSequenceM6931u.length() != 0 && (!z11 || z10)) {
                sb2.append(charSequenceM6931u);
                return sb2;
            }
            if (!z10) {
                sb2.append(charSequenceM6862F);
                return sb2;
            }
            if (!(view instanceof ViewGroup)) {
                return null;
            }
            StringBuilder sb3 = new StringBuilder();
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                C1759i c1759iM6843e0 = C1759i.m6843e0();
                AbstractC1618W.m6082V(childAt, c1759iM6843e0);
                if (m20976j(c1759iM6843e0, childAt) && !m20974h(c1759iM6843e0, childAt)) {
                    Intrinsics.m34619d(childAt);
                    CharSequence charSequenceM20970c = m20970c(childAt, null);
                    if (charSequenceM20970c != null && charSequenceM20970c.length() != 0) {
                        sb3.append(((Object) charSequenceM20970c) + ", ");
                    }
                }
            }
            return m20967k(sb3);
        }

        /* JADX INFO: renamed from: d */
        public final boolean m20971d(C1759i c1759i, View view) {
            if (c1759i != null && view != null && (view instanceof ViewGroup)) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i10 = 0; i10 < childCount; i10++) {
                    View childAt = viewGroup.getChildAt(i10);
                    if (childAt != null) {
                        C1759i c1759iM6843e0 = C1759i.m6843e0();
                        AbstractC1618W.m6082V(childAt, c1759iM6843e0);
                        if (c1759iM6843e0.m6906d0() && !m20974h(c1759iM6843e0, childAt) && m20976j(c1759iM6843e0, childAt)) {
                            return true;
                        }
                    }
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: f */
        public final boolean m20972f(C1759i c1759i) {
            if (c1759i == null || c1759i.m6927s() != null) {
                return false;
            }
            CharSequence charSequenceM6862F = c1759i.m6862F();
            if (charSequenceM6862F != null && charSequenceM6862F.length() != 0) {
                return true;
            }
            CharSequence charSequenceM6931u = c1759i.m6931u();
            if (charSequenceM6931u != null && charSequenceM6931u.length() != 0) {
                return true;
            }
            CharSequence charSequenceM6940z = c1759i.m6940z();
            return (charSequenceM6940z == null || charSequenceM6940z.length() == 0) ? false : true;
        }

        /* JADX INFO: renamed from: g */
        public final boolean m20973g(C1759i c1759i) {
            C1759i.h hVarM6856C;
            if (c1759i == null || (hVarM6856C = c1759i.m6856C()) == null) {
                return false;
            }
            float fM6965b = hVarM6856C.m6965b();
            float fM6966c = hVarM6856C.m6966c();
            float fM6964a = hVarM6856C.m6964a();
            return fM6965b - fM6966c > 0.0f && fM6964a >= fM6966c && fM6964a <= fM6965b;
        }

        /* JADX INFO: renamed from: h */
        public final boolean m20974h(C1759i c1759i, View view) {
            if (c1759i == null || view == null || !c1759i.m6906d0()) {
                return false;
            }
            return c1759i.m6897Y() || m20975i(c1759i);
        }

        /* JADX INFO: renamed from: i */
        public final boolean m20975i(C1759i c1759i) {
            if (c1759i == null) {
                return false;
            }
            if (c1759i.m6879O() || c1759i.m6895W() || c1759i.m6887S()) {
                return true;
            }
            List<C1759i.a> listM6908g = c1759i.m6908g();
            Intrinsics.checkNotNullExpressionValue(listM6908g, "getActionList(...)");
            if (listM6908g != null && listM6908g.isEmpty()) {
                return false;
            }
            for (C1759i.a aVar : listM6908g) {
                if (Intrinsics.m34617b(aVar, C1759i.a.f5800i) || Intrinsics.m34617b(aVar, C1759i.a.f5801j) || Intrinsics.m34617b(aVar, C1759i.a.f5796e)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: j */
        public final boolean m20976j(C1759i c1759i, View view) {
            int iM6127u;
            if (c1759i == null || view == null || (iM6127u = AbstractC1618W.m6127u(view)) == 4 || (iM6127u == 2 && c1759i.m6922p() <= 0)) {
                return false;
            }
            return m20972f(c1759i) || m20966e(c1759i) || c1759i.m6875M() || m20971d(c1759i, view);
        }

        /* JADX INFO: renamed from: l */
        public final void m20977l(View view, boolean z10, int i10) {
            Intrinsics.checkNotNullParameter(view, "view");
            if (AbstractC1618W.m6071K(view)) {
                return;
            }
            if (view.getTag(AbstractC4683k.f18796h) == null && view.getTag(AbstractC4683k.f18797i) == null && view.getTag(AbstractC4683k.f18789a) == null && view.getTag(AbstractC4683k.f18813y) == null && view.getTag(AbstractC4683k.f18791c) == null && view.getTag(AbstractC4683k.f18794f) == null && view.getTag(AbstractC4683k.f18783E) == null) {
                return;
            }
            AbstractC1618W.m6104i0(view, new C4801B(view, z10, i10));
        }

        /* JADX INFO: renamed from: m */
        public final void m20978m(C1759i nodeInfo, b bVar, Context context) {
            Intrinsics.checkNotNullParameter(nodeInfo, "nodeInfo");
            Intrinsics.checkNotNullParameter(context, "context");
            if (bVar == null) {
                bVar = b.NONE;
            }
            nodeInfo.m6923p0(b.f19157a.m20964d(bVar));
            switch (a.f19179a[bVar.ordinal()]) {
                case 1:
                    nodeInfo.m6869I0(context.getString(AbstractC4774n.f18980F));
                    break;
                case 2:
                    nodeInfo.m6869I0(context.getString(AbstractC4774n.f18978D));
                    break;
                case 3:
                    nodeInfo.m6869I0(context.getString(AbstractC4774n.f18979E));
                    nodeInfo.m6925q0(true);
                    break;
                case 4:
                    nodeInfo.m6925q0(true);
                    break;
                case 5:
                    nodeInfo.m6925q0(true);
                    nodeInfo.m6920n0(true);
                    break;
                case 6:
                    nodeInfo.m6869I0(context.getString(AbstractC4774n.f18993S));
                    break;
                case 7:
                    nodeInfo.m6939y0(true);
                    break;
                case 8:
                    nodeInfo.m6869I0(context.getString(AbstractC4774n.f18997a));
                    break;
                case 9:
                    nodeInfo.m6869I0(context.getString(AbstractC4774n.f18977C));
                    break;
                case 10:
                    nodeInfo.m6869I0(context.getString(AbstractC4774n.f18981G));
                    break;
                case 11:
                    nodeInfo.m6869I0(context.getString(AbstractC4774n.f18982H));
                    break;
                case 12:
                    nodeInfo.m6869I0(context.getString(AbstractC4774n.f18983I));
                    break;
                case 13:
                    nodeInfo.m6869I0(context.getString(AbstractC4774n.f18984J));
                    break;
                case 14:
                    nodeInfo.m6869I0(context.getString(AbstractC4774n.f18985K));
                    break;
                case 15:
                    nodeInfo.m6869I0(context.getString(AbstractC4774n.f18988N));
                    break;
                case 16:
                    nodeInfo.m6869I0(context.getString(AbstractC4774n.f18989O));
                    break;
                case 17:
                    nodeInfo.m6869I0(context.getString(AbstractC4774n.f18987M));
                    break;
                case ConnectionResult.SERVICE_UPDATING /* 18 */:
                    nodeInfo.m6869I0(context.getString(AbstractC4774n.f18994T));
                    break;
                case 19:
                    nodeInfo.m6869I0(context.getString(AbstractC4774n.f18995U));
                    break;
                case 20:
                    nodeInfo.m6869I0(context.getString(AbstractC4774n.f18996V));
                    break;
            }
        }

        private c() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.B$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum d {
        ALERT,
        ALERTDIALOG,
        APPLICATION,
        ARTICLE,
        BANNER,
        BUTTON,
        CELL,
        CHECKBOX,
        COLUMNHEADER,
        COMBOBOX,
        COMPLEMENTARY,
        CONTENTINFO,
        DEFINITION,
        DIALOG,
        DIRECTORY,
        DOCUMENT,
        FEED,
        FIGURE,
        FORM,
        GRID,
        GROUP,
        HEADING,
        IMG,
        LINK,
        LIST,
        LISTITEM,
        LOG,
        MAIN,
        MARQUEE,
        MATH,
        MENU,
        MENUBAR,
        MENUITEM,
        METER,
        NAVIGATION,
        NONE,
        NOTE,
        OPTION,
        PRESENTATION,
        PROGRESSBAR,
        RADIO,
        RADIOGROUP,
        REGION,
        ROW,
        ROWGROUP,
        ROWHEADER,
        SCROLLBAR,
        SEARCHBOX,
        SEPARATOR,
        SLIDER,
        SPINBUTTON,
        STATUS,
        SUMMARY,
        SWITCH,
        TAB,
        TABLE,
        TABLIST,
        TABPANEL,
        TERM,
        TIMER,
        TOOLBAR,
        TOOLTIP,
        TREE,
        TREEGRID,
        TREEITEM;


        /* JADX INFO: renamed from: v0 */
        private static final /* synthetic */ EnumEntries f19243v0 = AbstractC8800a.m37687a(m20979a());

        /* JADX INFO: renamed from: a */
        public static final a f19206a = new a(null);

        /* JADX INFO: renamed from: com.facebook.react.uimanager.B$d$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final d m20982a(String str) {
                for (d dVar : d.m20981c()) {
                    if (StringsKt.m35022w(dVar.name(), str, true)) {
                        return dVar;
                    }
                }
                return null;
            }

            private a() {
            }
        }

        /* JADX INFO: renamed from: b */
        public static final d m20980b(String str) {
            return f19206a.m20982a(str);
        }

        /* JADX INFO: renamed from: c */
        public static EnumEntries m20981c() {
            return f19243v0;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.B$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e extends Handler {
        e() {
        }

        @Override // android.os.Handler
        public void handleMessage(Message msg) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            View view = (View) msg.obj;
            if (view != null) {
                view.sendAccessibilityEvent(4);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4801B(View hostView, boolean z10, int i10) {
        super(hostView);
        Intrinsics.checkNotNullParameter(hostView, "hostView");
        this.f19130q = hostView;
        this.f19131r = new e();
        this.f19132s = new HashMap();
        hostView.setFocusable(z10);
        hostView.setImportantForAccessibility(i10);
    }

    /* JADX INFO: renamed from: X */
    private final void m20954X(View view) {
        if (this.f19131r.hasMessages(1, view)) {
            this.f19131r.removeMessages(1, view);
        }
        Message messageObtainMessage = this.f19131r.obtainMessage(1, view);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        this.f19131r.sendMessageDelayed(messageObtainMessage, 200L);
    }

    /* JADX INFO: renamed from: Y */
    public static final void m20955Y(View view, boolean z10, int i10) {
        f19126u.m20977l(view, z10, i10);
    }

    @Override // p216S.AbstractC2236a
    /* JADX INFO: renamed from: B */
    protected int mo8602B(float f10, float f11) {
        return Integer.MIN_VALUE;
    }

    @Override // p216S.AbstractC2236a
    /* JADX INFO: renamed from: C */
    protected void mo8603C(List virtualViewIds) {
        Intrinsics.checkNotNullParameter(virtualViewIds, "virtualViewIds");
    }

    @Override // p216S.AbstractC2236a
    /* JADX INFO: renamed from: J */
    protected boolean mo8606J(int i10, int i11, Bundle bundle) {
        return false;
    }

    @Override // p216S.AbstractC2236a
    /* JADX INFO: renamed from: N */
    protected void mo8610N(int i10, C1759i node) {
        Intrinsics.checkNotNullParameter(node, "node");
        node.m6930t0("");
        node.m6916l0(new Rect(0, 0, 1, 1));
    }

    /* JADX INFO: renamed from: W */
    protected final View m20956W() {
        return this.f19130q;
    }

    /* JADX INFO: renamed from: Z */
    protected final C1760j m20957Z(View host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return super.mo6220b(host);
    }

    @Override // p216S.AbstractC2236a, p156N.C1622a
    /* JADX INFO: renamed from: b */
    public C1760j mo6220b(View host) {
        Intrinsics.checkNotNullParameter(host, "host");
        return null;
    }

    @Override // p216S.AbstractC2236a, p156N.C1622a
    /* JADX INFO: renamed from: f */
    public void mo6222f(View host, AccessibilityEvent event) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(event, "event");
        super.mo6222f(host, event);
        ReadableMap readableMap = (ReadableMap) host.getTag(AbstractC4683k.f18799k);
        if (readableMap != null && readableMap.hasKey("min") && readableMap.hasKey("now") && readableMap.hasKey("max")) {
            Dynamic dynamic = readableMap.getDynamic("min");
            Dynamic dynamic2 = readableMap.getDynamic("now");
            Dynamic dynamic3 = readableMap.getDynamic("max");
            ReadableType type = dynamic.getType();
            ReadableType readableType = ReadableType.Number;
            if (type == readableType && dynamic2.getType() == readableType && dynamic3.getType() == readableType) {
                int iAsInt = dynamic.asInt();
                int iAsInt2 = dynamic2.asInt();
                int iAsInt3 = dynamic3.asInt();
                if (iAsInt3 <= iAsInt || iAsInt2 < iAsInt || iAsInt3 < iAsInt2) {
                    return;
                }
                event.setItemCount(iAsInt3 - iAsInt);
                event.setCurrentItemIndex(iAsInt2);
            }
        }
    }

    @Override // p216S.AbstractC2236a, p156N.C1622a
    /* JADX INFO: renamed from: g */
    public void mo6223g(View host, C1759i info) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(info, "info");
        super.mo6223g(host, info);
        if (host.getTag(AbstractC4683k.f18798j) != null) {
            Object tag = host.getTag(AbstractC4683k.f18798j);
            Intrinsics.m34620e(tag, "null cannot be cast to non-null type kotlin.Boolean");
            info.m6899a(((Boolean) tag).booleanValue() ? 524288 : 262144);
        }
        b bVarM20963c = b.f19157a.m20963c(host);
        String str = (String) host.getTag(AbstractC4683k.f18792d);
        if (bVarM20963c != null) {
            c cVar = f19126u;
            Context context = host.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            cVar.m20978m(info, bVarM20963c, context);
        }
        if (str != null) {
            info.m6886R0(str);
        }
        Object tag2 = host.getTag(AbstractC4683k.f18808t);
        if (tag2 != null) {
            View rootView = host.getRootView();
            Intrinsics.checkNotNullExpressionValue(rootView, "getRootView(...)");
            View viewM29914a = C6838a.m29914a(rootView, (String) tag2);
            this.f19133t = viewM29914a;
            if (viewM29914a != null) {
                info.m6855B0(viewM29914a);
            }
        }
        ReadableMap readableMap = (ReadableMap) host.getTag(AbstractC4683k.f18797i);
        if (readableMap != null) {
            f19126u.m20968n(info, readableMap);
        }
        ReadableArray readableArray = (ReadableArray) host.getTag(AbstractC4683k.f18789a);
        ReadableMap readableMap2 = (ReadableMap) host.getTag(AbstractC4683k.f18791c);
        if (readableMap2 != null) {
            info.m6928s0(C1759i.g.m6961a(readableMap2.getInt("rowIndex"), readableMap2.getInt("rowSpan"), readableMap2.getInt("columnIndex"), readableMap2.getInt("columnSpan"), readableMap2.getBoolean("heading")));
        }
        if (readableArray != null) {
            int size = readableArray.size();
            for (int i10 = 0; i10 < size; i10++) {
                ReadableMap map = readableArray.getMap(i10);
                if (map == null || !map.hasKey(AppMeasurementSdk.ConditionalUserProperty.NAME)) {
                    throw new IllegalArgumentException("Unknown accessibility action.");
                }
                String string = map.getString(AppMeasurementSdk.ConditionalUserProperty.NAME);
                String str2 = map.hasKey(Constants.ScionAnalytics.PARAM_LABEL) ? (String) AbstractC6007a.m25537c(map.getString(Constants.ScionAnalytics.PARAM_LABEL)) : "";
                Integer num = (Integer) f19127v.get(string);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    Map map2 = f19129x;
                    Object objValueOf = map2.get(string);
                    if (objValueOf == null) {
                        int i11 = f19128w;
                        f19128w = i11 + 1;
                        objValueOf = Integer.valueOf(i11);
                        map2.put(string, objValueOf);
                    }
                    iIntValue = ((Number) objValueOf).intValue();
                }
                this.f19132s.put(Integer.valueOf(iIntValue), string);
                info.m6901b(new C1759i.a(iIntValue, str2));
            }
        }
        ReadableMap readableMap3 = (ReadableMap) host.getTag(AbstractC4683k.f18799k);
        if (readableMap3 != null && readableMap3.hasKey("min") && readableMap3.hasKey("now") && readableMap3.hasKey("max")) {
            Dynamic dynamic = readableMap3.getDynamic("min");
            Dynamic dynamic2 = readableMap3.getDynamic("now");
            Dynamic dynamic3 = readableMap3.getDynamic("max");
            ReadableType type = dynamic.getType();
            ReadableType readableType = ReadableType.Number;
            if (type == readableType && dynamic2.getType() == readableType && dynamic3.getType() == readableType) {
                int iAsInt = dynamic.asInt();
                int iAsInt2 = dynamic2.asInt();
                int iAsInt3 = dynamic3.asInt();
                if (iAsInt3 > iAsInt && iAsInt2 >= iAsInt && iAsInt3 >= iAsInt2) {
                    info.m6867H0(C1759i.h.m6963d(0, iAsInt, iAsInt3, iAsInt2));
                }
            }
        }
        String str3 = (String) host.getTag(AbstractC4683k.f18813y);
        if (str3 != null) {
            info.m6890T0(str3);
        }
        CharSequence charSequenceM6931u = info.m6931u();
        boolean z10 = charSequenceM6931u == null || charSequenceM6931u.length() == 0;
        CharSequence charSequenceM6862F = info.m6862F();
        boolean z11 = z10 && (charSequenceM6862F == null || charSequenceM6862F.length() == 0);
        boolean z12 = (readableArray == null && readableMap == null && tag2 == null && bVarM20963c == null) ? false : true;
        if (z11 && z12) {
            info.m6930t0(f19126u.m20970c(host, info));
        }
    }

    @Override // p156N.C1622a
    /* JADX INFO: renamed from: j */
    public boolean mo6226j(View host, int i10, Bundle bundle) {
        Intrinsics.checkNotNullParameter(host, "host");
        if (i10 == 524288) {
            host.setTag(AbstractC4683k.f18798j, Boolean.FALSE);
        }
        if (i10 == 262144) {
            host.setTag(AbstractC4683k.f18798j, Boolean.TRUE);
        }
        if (!this.f19132s.containsKey(Integer.valueOf(i10))) {
            return super.mo6226j(host, i10, bundle);
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("actionName", (String) this.f19132s.get(Integer.valueOf(i10)));
        Context context = host.getContext();
        Intrinsics.m34620e(context, "null cannot be cast to non-null type com.facebook.react.bridge.ReactContext");
        ReactContext reactContext = (ReactContext) context;
        if (reactContext.hasActiveReactInstance()) {
            int id = host.getId();
            int iM21112e = C4837b0.m21112e(reactContext);
            UIManager uIManagerM21114g = C4837b0.m21114g(reactContext, 2);
            if (uIManagerM21114g != null) {
                uIManagerM21114g.getEventDispatcher().mo21136b(new a(writableMapCreateMap, iM21112e, id));
            }
        } else {
            ReactSoftExceptionLogger.logSoftException("ReactAccessibilityDelegate", new ReactNoCrashSoftException("Cannot get RCTEventEmitter, no CatalystInstance"));
        }
        b bVar = (b) host.getTag(AbstractC4683k.f18796h);
        ReadableMap readableMap = (ReadableMap) host.getTag(AbstractC4683k.f18799k);
        if (bVar != b.ADJUSTABLE) {
            return true;
        }
        if (i10 != C1759i.a.f5808q.m6943b() && i10 != C1759i.a.f5809r.m6943b()) {
            return true;
        }
        if (readableMap != null && !readableMap.hasKey("text")) {
            m20954X(host);
        }
        return super.mo6226j(host, i10, bundle);
    }
}
