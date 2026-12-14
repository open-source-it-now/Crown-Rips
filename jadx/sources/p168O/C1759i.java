package p168O;

import android.R;
import android.graphics.Rect;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.media.session.AbstractC3267b;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.Log;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.ArrayList;
import java.util.List;
import okhttp3.internal.http2.Http2;

/* JADX INFO: renamed from: O.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1759i {

    /* JADX INFO: renamed from: a */
    private final AccessibilityNodeInfo f5771a;

    /* JADX INFO: renamed from: b */
    public int f5772b = -1;

    /* JADX INFO: renamed from: c */
    private int f5773c = -1;

    /* JADX INFO: renamed from: O.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a {

        /* JADX INFO: renamed from: A */
        public static final a f5774A;

        /* JADX INFO: renamed from: B */
        public static final a f5775B;

        /* JADX INFO: renamed from: C */
        public static final a f5776C;

        /* JADX INFO: renamed from: D */
        public static final a f5777D;

        /* JADX INFO: renamed from: E */
        public static final a f5778E;

        /* JADX INFO: renamed from: F */
        public static final a f5779F;

        /* JADX INFO: renamed from: G */
        public static final a f5780G;

        /* JADX INFO: renamed from: H */
        public static final a f5781H;

        /* JADX INFO: renamed from: I */
        public static final a f5782I;

        /* JADX INFO: renamed from: J */
        public static final a f5783J;

        /* JADX INFO: renamed from: K */
        public static final a f5784K;

        /* JADX INFO: renamed from: L */
        public static final a f5785L;

        /* JADX INFO: renamed from: M */
        public static final a f5786M;

        /* JADX INFO: renamed from: N */
        public static final a f5787N;

        /* JADX INFO: renamed from: O */
        public static final a f5788O;

        /* JADX INFO: renamed from: P */
        public static final a f5789P;

        /* JADX INFO: renamed from: Q */
        public static final a f5790Q;

        /* JADX INFO: renamed from: R */
        public static final a f5791R;

        /* JADX INFO: renamed from: S */
        public static final a f5792S;

        /* JADX INFO: renamed from: T */
        public static final a f5793T;

        /* JADX INFO: renamed from: U */
        public static final a f5794U;

        /* JADX INFO: renamed from: V */
        public static final a f5795V;

        /* JADX INFO: renamed from: e */
        public static final a f5796e = new a(1, null);

        /* JADX INFO: renamed from: f */
        public static final a f5797f = new a(2, null);

        /* JADX INFO: renamed from: g */
        public static final a f5798g = new a(4, null);

        /* JADX INFO: renamed from: h */
        public static final a f5799h = new a(8, null);

        /* JADX INFO: renamed from: i */
        public static final a f5800i = new a(16, null);

        /* JADX INFO: renamed from: j */
        public static final a f5801j = new a(32, null);

        /* JADX INFO: renamed from: k */
        public static final a f5802k = new a(64, null);

        /* JADX INFO: renamed from: l */
        public static final a f5803l = new a(128, null);

        /* JADX INFO: renamed from: m */
        public static final a f5804m = new a(UserVerificationMethods.USER_VERIFY_HANDPRINT, (CharSequence) null, InterfaceC1762l.b.class);

        /* JADX INFO: renamed from: n */
        public static final a f5805n = new a(UserVerificationMethods.USER_VERIFY_NONE, (CharSequence) null, InterfaceC1762l.b.class);

        /* JADX INFO: renamed from: o */
        public static final a f5806o = new a(UserVerificationMethods.USER_VERIFY_ALL, (CharSequence) null, InterfaceC1762l.c.class);

        /* JADX INFO: renamed from: p */
        public static final a f5807p = new a(2048, (CharSequence) null, InterfaceC1762l.c.class);

        /* JADX INFO: renamed from: q */
        public static final a f5808q = new a(4096, null);

        /* JADX INFO: renamed from: r */
        public static final a f5809r = new a(8192, null);

        /* JADX INFO: renamed from: s */
        public static final a f5810s = new a(Http2.INITIAL_MAX_FRAME_SIZE, null);

        /* JADX INFO: renamed from: t */
        public static final a f5811t = new a(32768, null);

        /* JADX INFO: renamed from: u */
        public static final a f5812u = new a(65536, null);

        /* JADX INFO: renamed from: v */
        public static final a f5813v = new a(131072, (CharSequence) null, InterfaceC1762l.g.class);

        /* JADX INFO: renamed from: w */
        public static final a f5814w = new a(262144, null);

        /* JADX INFO: renamed from: x */
        public static final a f5815x = new a(524288, null);

        /* JADX INFO: renamed from: y */
        public static final a f5816y = new a(1048576, null);

        /* JADX INFO: renamed from: z */
        public static final a f5817z = new a(2097152, (CharSequence) null, InterfaceC1762l.h.class);

        /* JADX INFO: renamed from: a */
        final Object f5818a;

        /* JADX INFO: renamed from: b */
        private final int f5819b;

        /* JADX INFO: renamed from: c */
        private final Class f5820c;

        /* JADX INFO: renamed from: d */
        protected final InterfaceC1762l f5821d;

        static {
            int i10 = Build.VERSION.SDK_INT;
            f5774A = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_ON_SCREEN, R.id.accessibilityActionShowOnScreen, null, null, null);
            f5775B = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_TO_POSITION, R.id.accessibilityActionScrollToPosition, null, null, InterfaceC1762l.e.class);
            f5776C = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_UP, R.id.accessibilityActionScrollUp, null, null, null);
            f5777D = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_LEFT, R.id.accessibilityActionScrollLeft, null, null, null);
            f5778E = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_DOWN, R.id.accessibilityActionScrollDown, null, null, null);
            f5779F = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_RIGHT, R.id.accessibilityActionScrollRight, null, null, null);
            f5780G = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_UP, R.id.accessibilityActionPageUp, null, null, null);
            f5781H = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_DOWN, R.id.accessibilityActionPageDown, null, null, null);
            f5782I = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_LEFT, R.id.accessibilityActionPageLeft, null, null, null);
            f5783J = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_PAGE_RIGHT, R.id.accessibilityActionPageRight, null, null, null);
            f5784K = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_CONTEXT_CLICK, R.id.accessibilityActionContextClick, null, null, null);
            f5785L = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS, R.id.accessibilityActionSetProgress, null, null, InterfaceC1762l.f.class);
            f5786M = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW, R.id.accessibilityActionMoveWindow, null, null, InterfaceC1762l.d.class);
            f5787N = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TOOLTIP, R.id.accessibilityActionShowTooltip, null, null, null);
            f5788O = new a(AccessibilityNodeInfo.AccessibilityAction.ACTION_HIDE_TOOLTIP, R.id.accessibilityActionHideTooltip, null, null, null);
            f5789P = new a(i10 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_PRESS_AND_HOLD : null, R.id.accessibilityActionPressAndHold, null, null, null);
            f5790Q = new a(i10 >= 30 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_IME_ENTER : null, R.id.accessibilityActionImeEnter, null, null, null);
            f5791R = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_START : null, R.id.accessibilityActionDragStart, null, null, null);
            f5792S = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_DROP : null, R.id.accessibilityActionDragDrop, null, null, null);
            f5793T = new a(i10 >= 32 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_DRAG_CANCEL : null, R.id.accessibilityActionDragCancel, null, null, null);
            f5794U = new a(i10 >= 33 ? AccessibilityNodeInfo.AccessibilityAction.ACTION_SHOW_TEXT_SUGGESTIONS : null, R.id.accessibilityActionShowTextSuggestions, null, null, null);
            f5795V = new a(i10 >= 34 ? d.m6950a() : null, R.id.accessibilityActionScrollInDirection, null, null, null);
        }

        public a(int i10, CharSequence charSequence) {
            this(null, i10, charSequence, null, null);
        }

        /* JADX INFO: renamed from: a */
        public a m6942a(CharSequence charSequence, InterfaceC1762l interfaceC1762l) {
            return new a(null, this.f5819b, charSequence, interfaceC1762l, this.f5820c);
        }

        /* JADX INFO: renamed from: b */
        public int m6943b() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f5818a).getId();
        }

        /* JADX INFO: renamed from: c */
        public CharSequence m6944c() {
            return ((AccessibilityNodeInfo.AccessibilityAction) this.f5818a).getLabel();
        }

        /* JADX INFO: renamed from: d */
        public boolean m6945d(View view, Bundle bundle) {
            if (this.f5821d == null) {
                return false;
            }
            Class cls = this.f5820c;
            if (cls != null) {
                try {
                    AbstractC3267b.m12643a(cls.getDeclaredConstructor(null).newInstance(null));
                    throw null;
                } catch (Exception e10) {
                    Class cls2 = this.f5820c;
                    Log.e("A11yActionCompat", "Failed to execute command with argument class ViewCommandArgument: " + (cls2 == null ? "null" : cls2.getName()), e10);
                }
            }
            return this.f5821d.mo6976a(view, null);
        }

        public boolean equals(Object obj) {
            if (obj == null || !(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            Object obj2 = this.f5818a;
            if (obj2 == null) {
                return aVar.f5818a == null;
            }
            return obj2.equals(aVar.f5818a);
        }

        public int hashCode() {
            Object obj = this.f5818a;
            if (obj != null) {
                return obj.hashCode();
            }
            return 0;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("AccessibilityActionCompat: ");
            String strM6847h = C1759i.m6847h(this.f5819b);
            if (strM6847h.equals("ACTION_UNKNOWN") && m6944c() != null) {
                strM6847h = m6944c().toString();
            }
            sb2.append(strM6847h);
            return sb2.toString();
        }

        public a(int i10, CharSequence charSequence, InterfaceC1762l interfaceC1762l) {
            this(null, i10, charSequence, interfaceC1762l, null);
        }

        a(Object obj) {
            this(obj, 0, null, null, null);
        }

        private a(int i10, CharSequence charSequence, Class cls) {
            this(null, i10, charSequence, null, cls);
        }

        a(Object obj, int i10, CharSequence charSequence, InterfaceC1762l interfaceC1762l, Class cls) {
            this.f5819b = i10;
            this.f5821d = interfaceC1762l;
            if (obj == null) {
                this.f5818a = new AccessibilityNodeInfo.AccessibilityAction(i10, charSequence);
            } else {
                this.f5818a = obj;
            }
            this.f5820c = cls;
        }
    }

    /* JADX INFO: renamed from: O.i$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b {
        /* JADX INFO: renamed from: a */
        public static CharSequence m6946a(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getStateDescription();
        }

        /* JADX INFO: renamed from: b */
        public static void m6947b(AccessibilityNodeInfo accessibilityNodeInfo, CharSequence charSequence) {
            accessibilityNodeInfo.setStateDescription(charSequence);
        }
    }

    /* JADX INFO: renamed from: O.i$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class c {
        /* JADX INFO: renamed from: a */
        public static String m6948a(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getUniqueId();
        }

        /* JADX INFO: renamed from: b */
        public static boolean m6949b(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isTextSelectable();
        }
    }

    /* JADX INFO: renamed from: O.i$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class d {
        /* JADX INFO: renamed from: a */
        public static AccessibilityNodeInfo.AccessibilityAction m6950a() {
            return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
        }

        /* JADX INFO: renamed from: b */
        public static void m6951b(AccessibilityNodeInfo accessibilityNodeInfo, Rect rect) {
            accessibilityNodeInfo.getBoundsInWindow(rect);
        }

        /* JADX INFO: renamed from: c */
        public static CharSequence m6952c(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getContainerTitle();
        }

        /* JADX INFO: renamed from: d */
        public static boolean m6953d(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isAccessibilityDataSensitive();
        }
    }

    /* JADX INFO: renamed from: O.i$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class e {
        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public static int m6955b(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getChecked();
        }

        /* JADX INFO: renamed from: c */
        public static int m6956c(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getExpandedState();
        }

        /* JADX INFO: renamed from: d */
        public static CharSequence m6957d(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.getSupplementalDescription();
        }

        /* JADX INFO: renamed from: e */
        public static boolean m6958e(AccessibilityNodeInfo accessibilityNodeInfo) {
            return accessibilityNodeInfo.isFieldRequired();
        }
    }

    /* JADX INFO: renamed from: O.i$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class f {

        /* JADX INFO: renamed from: a */
        final Object f5822a;

        f(Object obj) {
            this.f5822a = obj;
        }

        /* JADX INFO: renamed from: a */
        public static f m6959a(int i10, int i11, boolean z10) {
            return new f(AccessibilityNodeInfo.CollectionInfo.obtain(i10, i11, z10));
        }

        /* JADX INFO: renamed from: b */
        public static f m6960b(int i10, int i11, boolean z10, int i12) {
            return new f(AccessibilityNodeInfo.CollectionInfo.obtain(i10, i11, z10, i12));
        }
    }

    /* JADX INFO: renamed from: O.i$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class g {

        /* JADX INFO: renamed from: a */
        final Object f5823a;

        g(Object obj) {
            this.f5823a = obj;
        }

        /* JADX INFO: renamed from: a */
        public static g m6961a(int i10, int i11, int i12, int i13, boolean z10) {
            return new g(AccessibilityNodeInfo.CollectionItemInfo.obtain(i10, i11, i12, i13, z10));
        }

        /* JADX INFO: renamed from: b */
        public static g m6962b(int i10, int i11, int i12, int i13, boolean z10, boolean z11) {
            return new g(AccessibilityNodeInfo.CollectionItemInfo.obtain(i10, i11, i12, i13, z10, z11));
        }
    }

    /* JADX INFO: renamed from: O.i$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class h {

        /* JADX INFO: renamed from: a */
        final Object f5824a;

        h(Object obj) {
            this.f5824a = obj;
        }

        /* JADX INFO: renamed from: d */
        public static h m6963d(int i10, float f10, float f11, float f12) {
            return new h(AccessibilityNodeInfo.RangeInfo.obtain(i10, f10, f11, f12));
        }

        /* JADX INFO: renamed from: a */
        public float m6964a() {
            return ((AccessibilityNodeInfo.RangeInfo) this.f5824a).getCurrent();
        }

        /* JADX INFO: renamed from: b */
        public float m6965b() {
            return ((AccessibilityNodeInfo.RangeInfo) this.f5824a).getMax();
        }

        /* JADX INFO: renamed from: c */
        public float m6966c() {
            return ((AccessibilityNodeInfo.RangeInfo) this.f5824a).getMin();
        }
    }

    private C1759i(AccessibilityNodeInfo accessibilityNodeInfo) {
        this.f5771a = accessibilityNodeInfo;
    }

    /* JADX INFO: renamed from: J */
    private boolean m6841J() {
        return !m6844f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY").isEmpty();
    }

    /* JADX INFO: renamed from: W0 */
    public static C1759i m6842W0(AccessibilityNodeInfo accessibilityNodeInfo) {
        return new C1759i(accessibilityNodeInfo);
    }

    /* JADX INFO: renamed from: e0 */
    public static C1759i m6843e0() {
        return m6842W0(AccessibilityNodeInfo.obtain());
    }

    /* JADX INFO: renamed from: f */
    private List m6844f(String str) {
        ArrayList<Integer> integerArrayList = this.f5771a.getExtras().getIntegerArrayList(str);
        if (integerArrayList != null) {
            return integerArrayList;
        }
        ArrayList<Integer> arrayList = new ArrayList<>();
        this.f5771a.getExtras().putIntegerArrayList(str, arrayList);
        return arrayList;
    }

    /* JADX INFO: renamed from: f0 */
    public static C1759i m6845f0(C1759i c1759i) {
        return m6842W0(AccessibilityNodeInfo.obtain(c1759i.f5771a));
    }

    /* JADX INFO: renamed from: g0 */
    public static C1759i m6846g0(View view) {
        return m6842W0(AccessibilityNodeInfo.obtain(view));
    }

    /* JADX INFO: renamed from: h */
    static String m6847h(int i10) {
        if (i10 == 1) {
            return "ACTION_FOCUS";
        }
        if (i10 == 2) {
            return "ACTION_CLEAR_FOCUS";
        }
        switch (i10) {
            case 4:
                return "ACTION_SELECT";
            case 8:
                return "ACTION_CLEAR_SELECTION";
            case 16:
                return "ACTION_CLICK";
            case 32:
                return "ACTION_LONG_CLICK";
            case 64:
                return "ACTION_ACCESSIBILITY_FOCUS";
            case 128:
                return "ACTION_CLEAR_ACCESSIBILITY_FOCUS";
            case UserVerificationMethods.USER_VERIFY_HANDPRINT /* 256 */:
                return "ACTION_NEXT_AT_MOVEMENT_GRANULARITY";
            case UserVerificationMethods.USER_VERIFY_NONE /* 512 */:
                return "ACTION_PREVIOUS_AT_MOVEMENT_GRANULARITY";
            case UserVerificationMethods.USER_VERIFY_ALL /* 1024 */:
                return "ACTION_NEXT_HTML_ELEMENT";
            case 2048:
                return "ACTION_PREVIOUS_HTML_ELEMENT";
            case 4096:
                return "ACTION_SCROLL_FORWARD";
            case 8192:
                return "ACTION_SCROLL_BACKWARD";
            case Http2.INITIAL_MAX_FRAME_SIZE /* 16384 */:
                return "ACTION_COPY";
            case 32768:
                return "ACTION_PASTE";
            case 65536:
                return "ACTION_CUT";
            case 131072:
                return "ACTION_SET_SELECTION";
            case 262144:
                return "ACTION_EXPAND";
            case 524288:
                return "ACTION_COLLAPSE";
            case 2097152:
                return "ACTION_SET_TEXT";
            case R.id.accessibilityActionMoveWindow:
                return "ACTION_MOVE_WINDOW";
            case R.id.accessibilityActionScrollInDirection:
                return "ACTION_SCROLL_IN_DIRECTION";
            default:
                switch (i10) {
                    case R.id.accessibilityActionShowOnScreen:
                        return "ACTION_SHOW_ON_SCREEN";
                    case R.id.accessibilityActionScrollToPosition:
                        return "ACTION_SCROLL_TO_POSITION";
                    case R.id.accessibilityActionScrollUp:
                        return "ACTION_SCROLL_UP";
                    case R.id.accessibilityActionScrollLeft:
                        return "ACTION_SCROLL_LEFT";
                    case R.id.accessibilityActionScrollDown:
                        return "ACTION_SCROLL_DOWN";
                    case R.id.accessibilityActionScrollRight:
                        return "ACTION_SCROLL_RIGHT";
                    case R.id.accessibilityActionContextClick:
                        return "ACTION_CONTEXT_CLICK";
                    case R.id.accessibilityActionSetProgress:
                        return "ACTION_SET_PROGRESS";
                    default:
                        switch (i10) {
                            case R.id.accessibilityActionShowTooltip:
                                return "ACTION_SHOW_TOOLTIP";
                            case R.id.accessibilityActionHideTooltip:
                                return "ACTION_HIDE_TOOLTIP";
                            case R.id.accessibilityActionPageUp:
                                return "ACTION_PAGE_UP";
                            case R.id.accessibilityActionPageDown:
                                return "ACTION_PAGE_DOWN";
                            case R.id.accessibilityActionPageLeft:
                                return "ACTION_PAGE_LEFT";
                            case R.id.accessibilityActionPageRight:
                                return "ACTION_PAGE_RIGHT";
                            case R.id.accessibilityActionPressAndHold:
                                return "ACTION_PRESS_AND_HOLD";
                            default:
                                switch (i10) {
                                    case R.id.accessibilityActionImeEnter:
                                        return "ACTION_IME_ENTER";
                                    case R.id.accessibilityActionDragStart:
                                        return "ACTION_DRAG_START";
                                    case R.id.accessibilityActionDragDrop:
                                        return "ACTION_DRAG_DROP";
                                    case R.id.accessibilityActionDragCancel:
                                        return "ACTION_DRAG_CANCEL";
                                    default:
                                        return "ACTION_UNKNOWN";
                                }
                        }
                }
        }
    }

    /* JADX INFO: renamed from: j */
    private boolean m6848j(int i10) {
        Bundle bundleM6938y = m6938y();
        return bundleM6938y != null && (bundleM6938y.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & i10) == i10;
    }

    /* JADX INFO: renamed from: o */
    private String m6849o() {
        int iM6919n = m6919n();
        if (iM6919n == 1) {
            return "TRUE";
        }
        return iM6919n == 2 ? "PARTIAL" : "FALSE";
    }

    /* JADX INFO: renamed from: r */
    public static ClickableSpan[] m6850r(CharSequence charSequence) {
        if (charSequence instanceof Spanned) {
            return (ClickableSpan[]) ((Spanned) charSequence).getSpans(0, charSequence.length(), ClickableSpan.class);
        }
        return null;
    }

    /* JADX INFO: renamed from: x */
    static String m6851x(int i10) {
        if (i10 == 0) {
            return "UNDEFINED";
        }
        if (i10 == 1) {
            return "COLLAPSED";
        }
        if (i10 != 2) {
            return i10 != 3 ? "UNKNOWN" : "FULL";
        }
        return "PARTIAL";
    }

    /* JADX INFO: renamed from: A */
    public int m6852A() {
        return this.f5771a.getMaxTextLength();
    }

    /* JADX INFO: renamed from: A0 */
    public void m6853A0(View view) {
        this.f5771a.setLabelFor(view);
    }

    /* JADX INFO: renamed from: B */
    public CharSequence m6854B() {
        return this.f5771a.getPackageName();
    }

    /* JADX INFO: renamed from: B0 */
    public void m6855B0(View view) {
        this.f5771a.setLabeledBy(view);
    }

    /* JADX INFO: renamed from: C */
    public h m6856C() {
        AccessibilityNodeInfo.RangeInfo rangeInfo = this.f5771a.getRangeInfo();
        if (rangeInfo != null) {
            return new h(rangeInfo);
        }
        return null;
    }

    /* JADX INFO: renamed from: C0 */
    public void m6857C0(int i10) {
        this.f5771a.setMaxTextLength(i10);
    }

    /* JADX INFO: renamed from: D */
    public CharSequence m6858D() {
        return Build.VERSION.SDK_INT >= 30 ? b.m6946a(this.f5771a) : this.f5771a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY");
    }

    /* JADX INFO: renamed from: D0 */
    public void m6859D0(CharSequence charSequence) {
        this.f5771a.setPackageName(charSequence);
    }

    /* JADX INFO: renamed from: E */
    public CharSequence m6860E() {
        return Build.VERSION.SDK_INT >= 36 ? e.m6957d(this.f5771a) : this.f5771a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.SUPPLEMENTAL_DESCRIPTION_KEY");
    }

    /* JADX INFO: renamed from: E0 */
    public void m6861E0(CharSequence charSequence) {
        this.f5771a.setPaneTitle(charSequence);
    }

    /* JADX INFO: renamed from: F */
    public CharSequence m6862F() {
        if (!m6841J()) {
            return this.f5771a.getText();
        }
        List listM6844f = m6844f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_START_KEY");
        List listM6844f2 = m6844f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_END_KEY");
        List listM6844f3 = m6844f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_FLAGS_KEY");
        List listM6844f4 = m6844f("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ID_KEY");
        SpannableString spannableString = new SpannableString(TextUtils.substring(this.f5771a.getText(), 0, this.f5771a.getText().length()));
        for (int i10 = 0; i10 < listM6844f.size(); i10++) {
            spannableString.setSpan(new C1751a(((Integer) listM6844f4.get(i10)).intValue(), this, m6938y().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.SPANS_ACTION_ID_KEY")), ((Integer) listM6844f.get(i10)).intValue(), ((Integer) listM6844f2.get(i10)).intValue(), ((Integer) listM6844f3.get(i10)).intValue());
        }
        return spannableString;
    }

    /* JADX INFO: renamed from: F0 */
    public void m6863F0(View view) {
        this.f5772b = -1;
        this.f5771a.setParent(view);
    }

    /* JADX INFO: renamed from: G */
    public CharSequence m6864G() {
        return this.f5771a.getTooltipText();
    }

    /* JADX INFO: renamed from: G0 */
    public void m6865G0(View view, int i10) {
        this.f5772b = i10;
        this.f5771a.setParent(view, i10);
    }

    /* JADX INFO: renamed from: H */
    public String m6866H() {
        return Build.VERSION.SDK_INT >= 33 ? c.m6948a(this.f5771a) : this.f5771a.getExtras().getString("androidx.view.accessibility.AccessibilityNodeInfoCompat.UNIQUE_ID_KEY");
    }

    /* JADX INFO: renamed from: H0 */
    public void m6867H0(h hVar) {
        this.f5771a.setRangeInfo((AccessibilityNodeInfo.RangeInfo) hVar.f5824a);
    }

    /* JADX INFO: renamed from: I */
    public String m6868I() {
        return this.f5771a.getViewIdResourceName();
    }

    /* JADX INFO: renamed from: I0 */
    public void m6869I0(CharSequence charSequence) {
        this.f5771a.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", charSequence);
    }

    /* JADX INFO: renamed from: J0 */
    public void m6870J0(boolean z10) {
        this.f5771a.setScreenReaderFocusable(z10);
    }

    /* JADX INFO: renamed from: K */
    public boolean m6871K() {
        return Build.VERSION.SDK_INT >= 34 ? d.m6953d(this.f5771a) : m6848j(64);
    }

    /* JADX INFO: renamed from: K0 */
    public void m6872K0(boolean z10) {
        this.f5771a.setScrollable(z10);
    }

    /* JADX INFO: renamed from: L */
    public boolean m6873L() {
        return this.f5771a.isAccessibilityFocused();
    }

    /* JADX INFO: renamed from: L0 */
    public void m6874L0(boolean z10) {
        this.f5771a.setSelected(z10);
    }

    /* JADX INFO: renamed from: M */
    public boolean m6875M() {
        return this.f5771a.isCheckable();
    }

    /* JADX INFO: renamed from: M0 */
    public void m6876M0(boolean z10) {
        this.f5771a.setShowingHintText(z10);
    }

    /* JADX INFO: renamed from: N */
    public boolean m6877N() {
        return this.f5771a.isChecked();
    }

    /* JADX INFO: renamed from: N0 */
    public void m6878N0(View view) {
        this.f5773c = -1;
        this.f5771a.setSource(view);
    }

    /* JADX INFO: renamed from: O */
    public boolean m6879O() {
        return this.f5771a.isClickable();
    }

    /* JADX INFO: renamed from: O0 */
    public void m6880O0(View view, int i10) {
        this.f5773c = i10;
        this.f5771a.setSource(view, i10);
    }

    /* JADX INFO: renamed from: P */
    public boolean m6881P() {
        return this.f5771a.isContextClickable();
    }

    /* JADX INFO: renamed from: P0 */
    public void m6882P0(CharSequence charSequence) {
        if (Build.VERSION.SDK_INT >= 30) {
            b.m6947b(this.f5771a, charSequence);
        } else {
            this.f5771a.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", charSequence);
        }
    }

    /* JADX INFO: renamed from: Q */
    public boolean m6883Q() {
        return this.f5771a.isEnabled();
    }

    /* JADX INFO: renamed from: Q0 */
    public void m6884Q0(CharSequence charSequence) {
        this.f5771a.setText(charSequence);
    }

    /* JADX INFO: renamed from: R */
    public boolean m6885R() {
        return Build.VERSION.SDK_INT >= 36 ? e.m6958e(this.f5771a) : this.f5771a.getExtras().getBoolean("androidx.view.accessibility.AccessibilityNodeInfoCompat.IS_REQUIRED_KEY");
    }

    /* JADX INFO: renamed from: R0 */
    public void m6886R0(CharSequence charSequence) {
        this.f5771a.setTooltipText(charSequence);
    }

    /* JADX INFO: renamed from: S */
    public boolean m6887S() {
        return this.f5771a.isFocusable();
    }

    /* JADX INFO: renamed from: S0 */
    public void m6888S0(View view) {
        this.f5771a.setTraversalAfter(view);
    }

    /* JADX INFO: renamed from: T */
    public boolean m6889T() {
        return this.f5771a.isFocused();
    }

    /* JADX INFO: renamed from: T0 */
    public void m6890T0(String str) {
        this.f5771a.setViewIdResourceName(str);
    }

    /* JADX INFO: renamed from: U */
    public boolean m6891U() {
        return m6848j(67108864);
    }

    /* JADX INFO: renamed from: U0 */
    public void m6892U0(boolean z10) {
        this.f5771a.setVisibleToUser(z10);
    }

    /* JADX INFO: renamed from: V */
    public boolean m6893V() {
        return this.f5771a.isImportantForAccessibility();
    }

    /* JADX INFO: renamed from: V0 */
    public AccessibilityNodeInfo m6894V0() {
        return this.f5771a;
    }

    /* JADX INFO: renamed from: W */
    public boolean m6895W() {
        return this.f5771a.isLongClickable();
    }

    /* JADX INFO: renamed from: X */
    public boolean m6896X() {
        return this.f5771a.isPassword();
    }

    /* JADX INFO: renamed from: Y */
    public boolean m6897Y() {
        return this.f5771a.isScreenReaderFocusable();
    }

    /* JADX INFO: renamed from: Z */
    public boolean m6898Z() {
        return this.f5771a.isScrollable();
    }

    /* JADX INFO: renamed from: a */
    public void m6899a(int i10) {
        this.f5771a.addAction(i10);
    }

    /* JADX INFO: renamed from: a0 */
    public boolean m6900a0() {
        return this.f5771a.isSelected();
    }

    /* JADX INFO: renamed from: b */
    public void m6901b(a aVar) {
        this.f5771a.addAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f5818a);
    }

    /* JADX INFO: renamed from: b0 */
    public boolean m6902b0() {
        return this.f5771a.isShowingHintText();
    }

    /* JADX INFO: renamed from: c */
    public void m6903c(View view) {
        this.f5771a.addChild(view);
    }

    /* JADX INFO: renamed from: c0 */
    public boolean m6904c0() {
        return Build.VERSION.SDK_INT >= 33 ? c.m6949b(this.f5771a) : m6848j(8388608);
    }

    /* JADX INFO: renamed from: d */
    public void m6905d(View view, int i10) {
        this.f5771a.addChild(view, i10);
    }

    /* JADX INFO: renamed from: d0 */
    public boolean m6906d0() {
        return this.f5771a.isVisibleToUser();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C1759i)) {
            return false;
        }
        C1759i c1759i = (C1759i) obj;
        AccessibilityNodeInfo accessibilityNodeInfo = this.f5771a;
        if (accessibilityNodeInfo == null) {
            if (c1759i.f5771a != null) {
                return false;
            }
        } else if (!accessibilityNodeInfo.equals(c1759i.f5771a)) {
            return false;
        }
        return this.f5773c == c1759i.f5773c && this.f5772b == c1759i.f5772b;
    }

    /* JADX INFO: renamed from: g */
    public List m6908g() {
        List<AccessibilityNodeInfo.AccessibilityAction> actionList = this.f5771a.getActionList();
        ArrayList arrayList = new ArrayList();
        int size = actionList.size();
        for (int i10 = 0; i10 < size; i10++) {
            arrayList.add(new a(actionList.get(i10)));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: h0 */
    public boolean m6909h0(int i10, Bundle bundle) {
        return this.f5771a.performAction(i10, bundle);
    }

    public int hashCode() {
        AccessibilityNodeInfo accessibilityNodeInfo = this.f5771a;
        if (accessibilityNodeInfo == null) {
            return 0;
        }
        return accessibilityNodeInfo.hashCode();
    }

    /* JADX INFO: renamed from: i */
    public int m6910i() {
        return this.f5771a.getActions();
    }

    /* JADX INFO: renamed from: j0 */
    public boolean m6912j0(a aVar) {
        return this.f5771a.removeAction((AccessibilityNodeInfo.AccessibilityAction) aVar.f5818a);
    }

    /* JADX INFO: renamed from: k */
    public void m6913k(Rect rect) {
        this.f5771a.getBoundsInParent(rect);
    }

    /* JADX INFO: renamed from: k0 */
    public void m6914k0(boolean z10) {
        this.f5771a.setAccessibilityFocused(z10);
    }

    /* JADX INFO: renamed from: l */
    public void m6915l(Rect rect) {
        this.f5771a.getBoundsInScreen(rect);
    }

    /* JADX INFO: renamed from: l0 */
    public void m6916l0(Rect rect) {
        this.f5771a.setBoundsInParent(rect);
    }

    /* JADX INFO: renamed from: m */
    public void m6917m(Rect rect) {
        if (Build.VERSION.SDK_INT >= 34) {
            d.m6951b(this.f5771a, rect);
            return;
        }
        Rect rect2 = (Rect) this.f5771a.getExtras().getParcelable("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOUNDS_IN_WINDOW_KEY");
        if (rect2 != null) {
            rect.set(rect2.left, rect2.top, rect2.right, rect2.bottom);
        }
    }

    /* JADX INFO: renamed from: m0 */
    public void m6918m0(Rect rect) {
        this.f5771a.setBoundsInScreen(rect);
    }

    /* JADX INFO: renamed from: n */
    public int m6919n() {
        return Build.VERSION.SDK_INT >= 36 ? e.m6955b(this.f5771a) : this.f5771a.getExtras().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.CHECKED_KEY", this.f5771a.isChecked() ? 1 : 0);
    }

    /* JADX INFO: renamed from: n0 */
    public void m6920n0(boolean z10) {
        this.f5771a.setCheckable(z10);
    }

    /* JADX INFO: renamed from: o0 */
    public void m6921o0(boolean z10) {
        this.f5771a.setChecked(z10);
    }

    /* JADX INFO: renamed from: p */
    public int m6922p() {
        return this.f5771a.getChildCount();
    }

    /* JADX INFO: renamed from: p0 */
    public void m6923p0(CharSequence charSequence) {
        this.f5771a.setClassName(charSequence);
    }

    /* JADX INFO: renamed from: q */
    public CharSequence m6924q() {
        return this.f5771a.getClassName();
    }

    /* JADX INFO: renamed from: q0 */
    public void m6925q0(boolean z10) {
        this.f5771a.setClickable(z10);
    }

    /* JADX INFO: renamed from: r0 */
    public void m6926r0(Object obj) {
        this.f5771a.setCollectionInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionInfo) ((f) obj).f5822a);
    }

    /* JADX INFO: renamed from: s */
    public f m6927s() {
        AccessibilityNodeInfo.CollectionInfo collectionInfo = this.f5771a.getCollectionInfo();
        if (collectionInfo != null) {
            return new f(collectionInfo);
        }
        return null;
    }

    /* JADX INFO: renamed from: s0 */
    public void m6928s0(Object obj) {
        this.f5771a.setCollectionItemInfo(obj == null ? null : (AccessibilityNodeInfo.CollectionItemInfo) ((g) obj).f5823a);
    }

    /* JADX INFO: renamed from: t */
    public CharSequence m6929t() {
        return Build.VERSION.SDK_INT >= 34 ? d.m6952c(this.f5771a) : this.f5771a.getExtras().getCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.CONTAINER_TITLE_KEY");
    }

    /* JADX INFO: renamed from: t0 */
    public void m6930t0(CharSequence charSequence) {
        this.f5771a.setContentDescription(charSequence);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(super.toString());
        Rect rect = new Rect();
        m6913k(rect);
        sb2.append("; boundsInParent: " + rect);
        m6915l(rect);
        sb2.append("; boundsInScreen: " + rect);
        m6917m(rect);
        sb2.append("; boundsInWindow: " + rect);
        sb2.append("; packageName: ");
        sb2.append(m6854B());
        sb2.append("; className: ");
        sb2.append(m6924q());
        sb2.append("; text: ");
        sb2.append(m6862F());
        sb2.append("; error: ");
        sb2.append(m6933v());
        sb2.append("; maxTextLength: ");
        sb2.append(m6852A());
        sb2.append("; stateDescription: ");
        sb2.append(m6858D());
        sb2.append("; contentDescription: ");
        sb2.append(m6931u());
        sb2.append("; supplementalDescription: ");
        sb2.append(m6860E());
        sb2.append("; tooltipText: ");
        sb2.append(m6864G());
        sb2.append("; viewIdResName: ");
        sb2.append(m6868I());
        sb2.append("; uniqueId: ");
        sb2.append(m6866H());
        sb2.append("; checkable: ");
        sb2.append(m6875M());
        sb2.append("; checked: ");
        sb2.append(m6849o());
        sb2.append("; fieldRequired: ");
        sb2.append(m6885R());
        sb2.append("; focusable: ");
        sb2.append(m6887S());
        sb2.append("; focused: ");
        sb2.append(m6889T());
        sb2.append("; selected: ");
        sb2.append(m6900a0());
        sb2.append("; clickable: ");
        sb2.append(m6879O());
        sb2.append("; longClickable: ");
        sb2.append(m6895W());
        sb2.append("; contextClickable: ");
        sb2.append(m6881P());
        sb2.append("; expandedState: ");
        sb2.append(m6851x(m6935w()));
        sb2.append("; enabled: ");
        sb2.append(m6883Q());
        sb2.append("; password: ");
        sb2.append(m6896X());
        sb2.append("; scrollable: " + m6898Z());
        sb2.append("; containerTitle: ");
        sb2.append(m6929t());
        sb2.append("; granularScrollingSupported: ");
        sb2.append(m6891U());
        sb2.append("; importantForAccessibility: ");
        sb2.append(m6893V());
        sb2.append("; visible: ");
        sb2.append(m6906d0());
        sb2.append("; isTextSelectable: ");
        sb2.append(m6904c0());
        sb2.append("; accessibilityDataSensitive: ");
        sb2.append(m6871K());
        sb2.append("; [");
        List listM6908g = m6908g();
        for (int i10 = 0; i10 < listM6908g.size(); i10++) {
            a aVar = (a) listM6908g.get(i10);
            String strM6847h = m6847h(aVar.m6943b());
            if (strM6847h.equals("ACTION_UNKNOWN") && aVar.m6944c() != null) {
                strM6847h = aVar.m6944c().toString();
            }
            sb2.append(strM6847h);
            if (i10 != listM6908g.size() - 1) {
                sb2.append(", ");
            }
        }
        sb2.append("]");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: u */
    public CharSequence m6931u() {
        return this.f5771a.getContentDescription();
    }

    /* JADX INFO: renamed from: u0 */
    public void m6932u0(boolean z10) {
        this.f5771a.setEnabled(z10);
    }

    /* JADX INFO: renamed from: v */
    public CharSequence m6933v() {
        return this.f5771a.getError();
    }

    /* JADX INFO: renamed from: v0 */
    public void m6934v0(CharSequence charSequence) {
        this.f5771a.setError(charSequence);
    }

    /* JADX INFO: renamed from: w */
    public int m6935w() {
        return Build.VERSION.SDK_INT >= 36 ? e.m6956c(this.f5771a) : this.f5771a.getExtras().getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.EXPANDED_STATE_KEY", 0);
    }

    /* JADX INFO: renamed from: w0 */
    public void m6936w0(boolean z10) {
        this.f5771a.setFocusable(z10);
    }

    /* JADX INFO: renamed from: x0 */
    public void m6937x0(boolean z10) {
        this.f5771a.setFocused(z10);
    }

    /* JADX INFO: renamed from: y */
    public Bundle m6938y() {
        return this.f5771a.getExtras();
    }

    /* JADX INFO: renamed from: y0 */
    public void m6939y0(boolean z10) {
        this.f5771a.setHeading(z10);
    }

    /* JADX INFO: renamed from: z */
    public CharSequence m6940z() {
        return this.f5771a.getHintText();
    }

    /* JADX INFO: renamed from: z0 */
    public void m6941z0(CharSequence charSequence) {
        this.f5771a.setHintText(charSequence);
    }

    /* JADX INFO: renamed from: e */
    public void m6907e(CharSequence charSequence, View view) {
    }

    /* JADX INFO: renamed from: i0 */
    public void m6911i0() {
    }
}
