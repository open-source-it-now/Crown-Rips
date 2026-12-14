package p156N;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ContentInfo;
import android.view.Display;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;
import p168O.C1759i;
import p168O.InterfaceC1762l;
import p614y.AbstractC9374b;

/* JADX INFO: renamed from: N.W */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1618W {

    /* JADX INFO: renamed from: a */
    private static WeakHashMap f5357a;

    /* JADX INFO: renamed from: b */
    private static final int[] f5358b = {AbstractC9374b.f35119b, AbstractC9374b.f35120c, AbstractC9374b.f35131n, AbstractC9374b.f35142y, AbstractC9374b.f35101B, AbstractC9374b.f35102C, AbstractC9374b.f35103D, AbstractC9374b.f35104E, AbstractC9374b.f35105F, AbstractC9374b.f35106G, AbstractC9374b.f35121d, AbstractC9374b.f35122e, AbstractC9374b.f35123f, AbstractC9374b.f35124g, AbstractC9374b.f35125h, AbstractC9374b.f35126i, AbstractC9374b.f35127j, AbstractC9374b.f35128k, AbstractC9374b.f35129l, AbstractC9374b.f35130m, AbstractC9374b.f35132o, AbstractC9374b.f35133p, AbstractC9374b.f35134q, AbstractC9374b.f35135r, AbstractC9374b.f35136s, AbstractC9374b.f35137t, AbstractC9374b.f35138u, AbstractC9374b.f35139v, AbstractC9374b.f35140w, AbstractC9374b.f35141x, AbstractC9374b.f35143z, AbstractC9374b.f35100A};

    /* JADX INFO: renamed from: c */
    private static final InterfaceC1597H f5359c = new InterfaceC1597H() { // from class: N.V
        @Override // p156N.InterfaceC1597H
        /* JADX INFO: renamed from: a */
        public final C1628d mo6000a(C1628d c1628d) {
            return AbstractC1618W.m6087a(c1628d);
        }
    };

    /* JADX INFO: renamed from: d */
    private static final e f5360d = new e();

    /* JADX INFO: renamed from: N.W$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends f {
        a(int i10, Class cls, int i11) {
            super(i10, cls, i11);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p156N.AbstractC1618W.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean mo6139c(View view) {
            return Boolean.valueOf(k.m6189c(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p156N.AbstractC1618W.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo6140d(View view, Boolean bool) {
            k.m6192f(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p156N.AbstractC1618W.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean mo6141g(Boolean bool, Boolean bool2) {
            return !m6159a(bool, bool2);
        }
    }

    /* JADX INFO: renamed from: N.W$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends f {
        b(int i10, Class cls, int i11, int i12) {
            super(i10, cls, i11, i12);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p156N.AbstractC1618W.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence mo6139c(View view) {
            return k.m6187a(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p156N.AbstractC1618W.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo6140d(View view, CharSequence charSequence) {
            k.m6191e(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p156N.AbstractC1618W.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean mo6141g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* JADX INFO: renamed from: N.W$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c extends f {
        c(int i10, Class cls, int i11, int i12) {
            super(i10, cls, i11, i12);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p156N.AbstractC1618W.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public CharSequence mo6139c(View view) {
            return m.m6196b(view);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p156N.AbstractC1618W.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo6140d(View view, CharSequence charSequence) {
            m.m6198d(view, charSequence);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p156N.AbstractC1618W.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean mo6141g(CharSequence charSequence, CharSequence charSequence2) {
            return !TextUtils.equals(charSequence, charSequence2);
        }
    }

    /* JADX INFO: renamed from: N.W$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class d extends f {
        d(int i10, Class cls, int i11) {
            super(i10, cls, i11);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p156N.AbstractC1618W.f
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public Boolean mo6139c(View view) {
            return Boolean.valueOf(k.m6188b(view));
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p156N.AbstractC1618W.f
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public void mo6140d(View view, Boolean bool) {
            k.m6190d(view, bool.booleanValue());
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // p156N.AbstractC1618W.f
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public boolean mo6141g(Boolean bool, Boolean bool2) {
            return !m6159a(bool, bool2);
        }
    }

    /* JADX INFO: renamed from: N.W$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static abstract class f {

        /* JADX INFO: renamed from: a */
        private final int f5362a;

        /* JADX INFO: renamed from: b */
        private final Class f5363b;

        /* JADX INFO: renamed from: c */
        private final int f5364c;

        /* JADX INFO: renamed from: d */
        private final int f5365d;

        f(int i10, Class cls, int i11) {
            this(i10, cls, 0, i11);
        }

        /* JADX INFO: renamed from: b */
        private boolean m6158b() {
            return Build.VERSION.SDK_INT >= this.f5364c;
        }

        /* JADX INFO: renamed from: a */
        boolean m6159a(Boolean bool, Boolean bool2) {
            return (bool != null && bool.booleanValue()) == (bool2 != null && bool2.booleanValue());
        }

        /* JADX INFO: renamed from: c */
        abstract Object mo6139c(View view);

        /* JADX INFO: renamed from: d */
        abstract void mo6140d(View view, Object obj);

        /* JADX INFO: renamed from: e */
        Object m6160e(View view) {
            if (m6158b()) {
                return mo6139c(view);
            }
            Object tag = view.getTag(this.f5362a);
            if (this.f5363b.isInstance(tag)) {
                return tag;
            }
            return null;
        }

        /* JADX INFO: renamed from: f */
        void m6161f(View view, Object obj) {
            if (m6158b()) {
                mo6140d(view, obj);
            } else if (mo6141g(m6160e(view), obj)) {
                AbstractC1618W.m6103i(view);
                view.setTag(this.f5362a, obj);
                AbstractC1618W.m6078R(view, this.f5365d);
            }
        }

        /* JADX INFO: renamed from: g */
        abstract boolean mo6141g(Object obj, Object obj2);

        f(int i10, Class cls, int i11, int i12) {
            this.f5362a = i10;
            this.f5363b = cls;
            this.f5365d = i11;
            this.f5364c = i12;
        }
    }

    /* JADX INFO: renamed from: N.W$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class g {
        /* JADX INFO: renamed from: a */
        static WindowInsets m6162a(View view, WindowInsets windowInsets) {
            return AbstractC1625b0.f5381b ? AbstractC1625b0.m6239b(view, windowInsets) : view.dispatchApplyWindowInsets(windowInsets);
        }

        /* JADX INFO: renamed from: b */
        static WindowInsets m6163b(View view, WindowInsets windowInsets) {
            return view.onApplyWindowInsets(windowInsets);
        }

        /* JADX INFO: renamed from: c */
        static void m6164c(View view) {
            view.requestApplyInsets();
        }
    }

    /* JADX INFO: renamed from: N.W$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class h {

        /* JADX INFO: renamed from: N.W$h$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements View.OnApplyWindowInsetsListener {

            /* JADX INFO: renamed from: a */
            C1669x0 f5366a = null;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ View f5367b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ InterfaceC1593F f5368c;

            a(View view, InterfaceC1593F interfaceC1593F) {
                this.f5367b = view;
                this.f5368c = interfaceC1593F;
            }

            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                C1669x0 c1669x0M6394x = C1669x0.m6394x(windowInsets, view);
                int i10 = Build.VERSION.SDK_INT;
                if (i10 < 30) {
                    h.m6165a(windowInsets, this.f5367b);
                    if (c1669x0M6394x.equals(this.f5366a)) {
                        return this.f5368c.mo1123a(view, c1669x0M6394x).m6415v();
                    }
                }
                this.f5366a = c1669x0M6394x;
                C1669x0 c1669x0Mo1123a = this.f5368c.mo1123a(view, c1669x0M6394x);
                if (i10 >= 30) {
                    return c1669x0Mo1123a.m6415v();
                }
                AbstractC1618W.m6098f0(view);
                return c1669x0Mo1123a.m6415v();
            }
        }

        /* JADX INFO: renamed from: a */
        static void m6165a(WindowInsets windowInsets, View view) {
            View.OnApplyWindowInsetsListener onApplyWindowInsetsListener = (View.OnApplyWindowInsetsListener) view.getTag(AbstractC9374b.f35117R);
            if (onApplyWindowInsetsListener != null) {
                onApplyWindowInsetsListener.onApplyWindowInsets(view, windowInsets);
            }
        }

        /* JADX INFO: renamed from: b */
        static C1669x0 m6166b(View view, C1669x0 c1669x0, Rect rect) {
            WindowInsets windowInsetsM6415v = c1669x0.m6415v();
            if (windowInsetsM6415v != null) {
                return C1669x0.m6394x(view.computeSystemWindowInsets(windowInsetsM6415v, rect), view);
            }
            rect.setEmpty();
            return c1669x0;
        }

        /* JADX INFO: renamed from: c */
        static ColorStateList m6167c(View view) {
            return view.getBackgroundTintList();
        }

        /* JADX INFO: renamed from: d */
        static PorterDuff.Mode m6168d(View view) {
            return view.getBackgroundTintMode();
        }

        /* JADX INFO: renamed from: e */
        static float m6169e(View view) {
            return view.getElevation();
        }

        /* JADX INFO: renamed from: f */
        static String m6170f(View view) {
            return view.getTransitionName();
        }

        /* JADX INFO: renamed from: g */
        static float m6171g(View view) {
            return view.getTranslationZ();
        }

        /* JADX INFO: renamed from: h */
        static float m6172h(View view) {
            return view.getZ();
        }

        /* JADX INFO: renamed from: i */
        static boolean m6173i(View view) {
            return view.isNestedScrollingEnabled();
        }

        /* JADX INFO: renamed from: j */
        static void m6174j(View view, ColorStateList colorStateList) {
            view.setBackgroundTintList(colorStateList);
        }

        /* JADX INFO: renamed from: k */
        static void m6175k(View view, PorterDuff.Mode mode) {
            view.setBackgroundTintMode(mode);
        }

        /* JADX INFO: renamed from: l */
        static void m6176l(View view, float f10) {
            view.setElevation(f10);
        }

        /* JADX INFO: renamed from: m */
        static void m6177m(View view, boolean z10) {
            view.setNestedScrollingEnabled(z10);
        }

        /* JADX INFO: renamed from: n */
        static void m6178n(View view, InterfaceC1593F interfaceC1593F) {
            a aVar = interfaceC1593F != null ? new a(view, interfaceC1593F) : null;
            if (Build.VERSION.SDK_INT < 30) {
                view.setTag(AbstractC9374b.f35112M, aVar);
            }
            if (view.getTag(AbstractC9374b.f35111L) != null) {
                return;
            }
            if (aVar != null) {
                view.setOnApplyWindowInsetsListener(aVar);
            } else {
                view.setOnApplyWindowInsetsListener((View.OnApplyWindowInsetsListener) view.getTag(AbstractC9374b.f35117R));
            }
        }

        /* JADX INFO: renamed from: o */
        static void m6179o(View view, String str) {
            view.setTransitionName(str);
        }

        /* JADX INFO: renamed from: p */
        static void m6180p(View view, float f10) {
            view.setTranslationZ(f10);
        }

        /* JADX INFO: renamed from: q */
        static void m6181q(View view, float f10) {
            view.setZ(f10);
        }

        /* JADX INFO: renamed from: r */
        static void m6182r(View view) {
            view.stopNestedScroll();
        }
    }

    /* JADX INFO: renamed from: N.W$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class i {
        /* JADX INFO: renamed from: a */
        public static C1669x0 m6183a(View view) {
            WindowInsets rootWindowInsets = view.getRootWindowInsets();
            if (rootWindowInsets == null) {
                return null;
            }
            C1669x0 c1669x0M6393w = C1669x0.m6393w(rootWindowInsets);
            c1669x0M6393w.m6413t(c1669x0M6393w);
            c1669x0M6393w.m6398d(view.getRootView());
            return c1669x0M6393w;
        }

        /* JADX INFO: renamed from: b */
        static void m6184b(View view, int i10, int i11) {
            view.setScrollIndicators(i10, i11);
        }
    }

    /* JADX INFO: renamed from: N.W$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class j {
        /* JADX INFO: renamed from: a */
        static int m6185a(View view) {
            return view.getImportantForAutofill();
        }

        /* JADX INFO: renamed from: b */
        static void m6186b(View view, int i10) {
            view.setImportantForAutofill(i10);
        }
    }

    /* JADX INFO: renamed from: N.W$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class k {
        /* JADX INFO: renamed from: a */
        static CharSequence m6187a(View view) {
            return view.getAccessibilityPaneTitle();
        }

        /* JADX INFO: renamed from: b */
        static boolean m6188b(View view) {
            return view.isAccessibilityHeading();
        }

        /* JADX INFO: renamed from: c */
        static boolean m6189c(View view) {
            return view.isScreenReaderFocusable();
        }

        /* JADX INFO: renamed from: d */
        static void m6190d(View view, boolean z10) {
            view.setAccessibilityHeading(z10);
        }

        /* JADX INFO: renamed from: e */
        static void m6191e(View view, CharSequence charSequence) {
            view.setAccessibilityPaneTitle(charSequence);
        }

        /* JADX INFO: renamed from: f */
        static void m6192f(View view, boolean z10) {
            view.setScreenReaderFocusable(z10);
        }
    }

    /* JADX INFO: renamed from: N.W$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class l {
        /* JADX INFO: renamed from: a */
        static View.AccessibilityDelegate m6193a(View view) {
            return view.getAccessibilityDelegate();
        }

        /* JADX INFO: renamed from: b */
        static void m6194b(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i10, int i11) {
            view.saveAttributeDataForStyleable(context, iArr, attributeSet, typedArray, i10, i11);
        }
    }

    /* JADX INFO: renamed from: N.W$m */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class m {
        /* JADX INFO: renamed from: a */
        static WindowInsets m6195a(View view, WindowInsets windowInsets) {
            return view.dispatchApplyWindowInsets(windowInsets);
        }

        /* JADX INFO: renamed from: b */
        static CharSequence m6196b(View view) {
            return view.getStateDescription();
        }

        /* JADX INFO: renamed from: c */
        public static C1604K0 m6197c(View view) {
            WindowInsetsController windowInsetsController = view.getWindowInsetsController();
            if (windowInsetsController != null) {
                return C1604K0.m6009h(windowInsetsController);
            }
            return null;
        }

        /* JADX INFO: renamed from: d */
        static void m6198d(View view, CharSequence charSequence) {
            view.setStateDescription(charSequence);
        }
    }

    /* JADX INFO: renamed from: N.W$n */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class n {
        /* JADX INFO: renamed from: a */
        public static String[] m6199a(View view) {
            return view.getReceiveContentMimeTypes();
        }

        /* JADX INFO: renamed from: b */
        public static C1628d m6200b(View view, C1628d c1628d) {
            ContentInfo contentInfoM6252f = c1628d.m6252f();
            ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoM6252f);
            if (contentInfoPerformReceiveContent == null) {
                return null;
            }
            return contentInfoPerformReceiveContent == contentInfoM6252f ? c1628d : C1628d.m6248g(contentInfoPerformReceiveContent);
        }
    }

    /* JADX INFO: renamed from: A */
    public static int m6058A(View view) {
        return view.getPaddingEnd();
    }

    /* JADX INFO: renamed from: A0 */
    public static void m6059A0(View view, float f10) {
        h.m6181q(view, f10);
    }

    /* JADX INFO: renamed from: B */
    public static int m6060B(View view) {
        return view.getPaddingStart();
    }

    /* JADX INFO: renamed from: B0 */
    private static f m6061B0() {
        return new c(AbstractC9374b.f35116Q, CharSequence.class, 64, 30);
    }

    /* JADX INFO: renamed from: C */
    public static ViewParent m6062C(View view) {
        return view.getParentForAccessibility();
    }

    /* JADX INFO: renamed from: C0 */
    public static void m6063C0(View view) {
        h.m6182r(view);
    }

    /* JADX INFO: renamed from: D */
    public static C1669x0 m6064D(View view) {
        return i.m6183a(view);
    }

    /* JADX INFO: renamed from: E */
    public static CharSequence m6065E(View view) {
        return (CharSequence) m6061B0().m6160e(view);
    }

    /* JADX INFO: renamed from: F */
    public static String m6066F(View view) {
        return h.m6170f(view);
    }

    /* JADX INFO: renamed from: G */
    public static float m6067G(View view) {
        return h.m6171g(view);
    }

    /* JADX INFO: renamed from: H */
    public static C1604K0 m6068H(View view) {
        if (Build.VERSION.SDK_INT >= 30) {
            return m.m6197c(view);
        }
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                Window window = ((Activity) context).getWindow();
                if (window != null) {
                    return AbstractC1641j0.m6299a(window, view);
                }
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: I */
    public static int m6069I(View view) {
        return view.getWindowSystemUiVisibility();
    }

    /* JADX INFO: renamed from: J */
    public static float m6070J(View view) {
        return h.m6172h(view);
    }

    /* JADX INFO: renamed from: K */
    public static boolean m6071K(View view) {
        return m6107k(view) != null;
    }

    /* JADX INFO: renamed from: L */
    public static boolean m6072L(View view) {
        return view.hasTransientState();
    }

    /* JADX INFO: renamed from: M */
    public static boolean m6073M(View view) {
        Boolean bool = (Boolean) m6089b().m6160e(view);
        return bool != null && bool.booleanValue();
    }

    /* JADX INFO: renamed from: N */
    public static boolean m6074N(View view) {
        return view.isAttachedToWindow();
    }

    /* JADX INFO: renamed from: O */
    public static boolean m6075O(View view) {
        return view.isLaidOut();
    }

    /* JADX INFO: renamed from: P */
    public static boolean m6076P(View view) {
        return h.m6173i(view);
    }

    /* JADX INFO: renamed from: Q */
    public static boolean m6077Q(View view) {
        Boolean bool = (Boolean) m6102h0().m6160e(view);
        return bool != null && bool.booleanValue();
    }

    /* JADX INFO: renamed from: R */
    static void m6078R(View view, int i10) {
        AccessibilityManager accessibilityManager = (AccessibilityManager) view.getContext().getSystemService("accessibility");
        if (accessibilityManager.isEnabled()) {
            boolean z10 = m6109l(view) != null && view.isShown() && view.getWindowVisibility() == 0;
            if (view.getAccessibilityLiveRegion() != 0 || z10) {
                AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
                accessibilityEventObtain.setEventType(z10 ? 32 : 2048);
                accessibilityEventObtain.setContentChangeTypes(i10);
                if (z10) {
                    accessibilityEventObtain.getText().add(m6109l(view));
                    m6122r0(view);
                }
                view.sendAccessibilityEventUnchecked(accessibilityEventObtain);
                return;
            }
            if (i10 == 32) {
                AccessibilityEvent accessibilityEventObtain2 = AccessibilityEvent.obtain();
                view.onInitializeAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.setEventType(32);
                accessibilityEventObtain2.setContentChangeTypes(i10);
                accessibilityEventObtain2.setSource(view);
                view.onPopulateAccessibilityEvent(accessibilityEventObtain2);
                accessibilityEventObtain2.getText().add(m6109l(view));
                accessibilityManager.sendAccessibilityEvent(accessibilityEventObtain2);
                return;
            }
            if (view.getParent() != null) {
                try {
                    view.getParent().notifySubtreeAccessibilityStateChanged(view, view, i10);
                } catch (AbstractMethodError e10) {
                    Log.e("ViewCompat", view.getParent().getClass().getSimpleName() + " does not fully implement ViewParent", e10);
                }
            }
        }
    }

    /* JADX INFO: renamed from: S */
    public static void m6079S(View view, int i10) {
        view.offsetLeftAndRight(i10);
    }

    /* JADX INFO: renamed from: T */
    public static void m6080T(View view, int i10) {
        view.offsetTopAndBottom(i10);
    }

    /* JADX INFO: renamed from: U */
    public static C1669x0 m6081U(View view, C1669x0 c1669x0) {
        WindowInsets windowInsetsM6415v = c1669x0.m6415v();
        if (windowInsetsM6415v != null) {
            WindowInsets windowInsetsM6163b = g.m6163b(view, windowInsetsM6415v);
            if (!windowInsetsM6163b.equals(windowInsetsM6415v)) {
                return C1669x0.m6394x(windowInsetsM6163b, view);
            }
        }
        return c1669x0;
    }

    /* JADX INFO: renamed from: V */
    public static void m6082V(View view, C1759i c1759i) {
        view.onInitializeAccessibilityNodeInfo(c1759i.m6894V0());
    }

    /* JADX INFO: renamed from: W */
    private static f m6083W() {
        return new b(AbstractC9374b.f35110K, CharSequence.class, 8, 28);
    }

    /* JADX INFO: renamed from: X */
    public static boolean m6084X(View view, int i10, Bundle bundle) {
        return view.performAccessibilityAction(i10, bundle);
    }

    /* JADX INFO: renamed from: Y */
    public static C1628d m6085Y(View view, C1628d c1628d) {
        if (Log.isLoggable("ViewCompat", 3)) {
            Log.d("ViewCompat", "performReceiveContent: " + c1628d + ", view=" + view.getClass().getSimpleName() + "[" + view.getId() + "]");
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return n.m6200b(view, c1628d);
        }
        InterfaceC1595G interfaceC1595G = (InterfaceC1595G) view.getTag(AbstractC9374b.f35113N);
        if (interfaceC1595G == null) {
            return m6123s(view).mo6000a(c1628d);
        }
        C1628d c1628dMo5998a = interfaceC1595G.mo5998a(view, c1628d);
        if (c1628dMo5998a == null) {
            return null;
        }
        return m6123s(view).mo6000a(c1628dMo5998a);
    }

    /* JADX INFO: renamed from: Z */
    public static void m6086Z(View view) {
        view.postInvalidateOnAnimation();
    }

    /* JADX INFO: renamed from: a0 */
    public static void m6088a0(View view, Runnable runnable) {
        view.postOnAnimation(runnable);
    }

    /* JADX INFO: renamed from: b */
    private static f m6089b() {
        return new d(AbstractC9374b.f35109J, Boolean.class, 28);
    }

    /* JADX INFO: renamed from: b0 */
    public static void m6090b0(View view, Runnable runnable, long j10) {
        view.postOnAnimationDelayed(runnable, j10);
    }

    /* JADX INFO: renamed from: c */
    public static int m6091c(View view, CharSequence charSequence, InterfaceC1762l interfaceC1762l) {
        int iM6113n = m6113n(view, charSequence);
        if (iM6113n != -1) {
            m6093d(view, new C1759i.a(iM6113n, charSequence, interfaceC1762l));
        }
        return iM6113n;
    }

    /* JADX INFO: renamed from: c0 */
    public static void m6092c0(View view, int i10) {
        m6094d0(i10, view);
        m6078R(view, 0);
    }

    /* JADX INFO: renamed from: d */
    private static void m6093d(View view, C1759i.a aVar) {
        m6103i(view);
        m6094d0(aVar.m6943b(), view);
        m6111m(view).add(aVar);
        m6078R(view, 0);
    }

    /* JADX INFO: renamed from: d0 */
    private static void m6094d0(int i10, View view) {
        List listM6111m = m6111m(view);
        for (int i11 = 0; i11 < listM6111m.size(); i11++) {
            if (((C1759i.a) listM6111m.get(i11)).m6943b() == i10) {
                listM6111m.remove(i11);
                return;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static C1633f0 m6095e(View view) {
        if (f5357a == null) {
            f5357a = new WeakHashMap();
        }
        C1633f0 c1633f0 = (C1633f0) f5357a.get(view);
        if (c1633f0 != null) {
            return c1633f0;
        }
        C1633f0 c1633f1 = new C1633f0(view);
        f5357a.put(view, c1633f1);
        return c1633f1;
    }

    /* JADX INFO: renamed from: e0 */
    public static void m6096e0(View view, C1759i.a aVar, CharSequence charSequence, InterfaceC1762l interfaceC1762l) {
        if (interfaceC1762l == null && charSequence == null) {
            m6092c0(view, aVar.m6943b());
        } else {
            m6093d(view, aVar.m6942a(charSequence, interfaceC1762l));
        }
    }

    /* JADX INFO: renamed from: f */
    public static C1669x0 m6097f(View view, C1669x0 c1669x0, Rect rect) {
        return h.m6166b(view, c1669x0, rect);
    }

    /* JADX INFO: renamed from: f0 */
    public static void m6098f0(View view) {
        g.m6164c(view);
    }

    /* JADX INFO: renamed from: g */
    public static C1669x0 m6099g(View view, C1669x0 c1669x0) {
        int i10 = Build.VERSION.SDK_INT;
        WindowInsets windowInsetsM6415v = c1669x0.m6415v();
        if (windowInsetsM6415v != null) {
            WindowInsets windowInsetsM6195a = i10 >= 30 ? m.m6195a(view, windowInsetsM6415v) : g.m6162a(view, windowInsetsM6415v);
            if (!windowInsetsM6195a.equals(windowInsetsM6415v)) {
                return C1669x0.m6394x(windowInsetsM6195a, view);
            }
        }
        return c1669x0;
    }

    /* JADX INFO: renamed from: g0 */
    public static void m6100g0(View view, Context context, int[] iArr, AttributeSet attributeSet, TypedArray typedArray, int i10, int i11) {
        l.m6194b(view, context, iArr, attributeSet, typedArray, i10, i11);
    }

    /* JADX INFO: renamed from: h */
    static boolean m6101h(View view, KeyEvent keyEvent) {
        return false;
    }

    /* JADX INFO: renamed from: h0 */
    private static f m6102h0() {
        return new a(AbstractC9374b.f35115P, Boolean.class, 28);
    }

    /* JADX INFO: renamed from: i */
    static void m6103i(View view) {
        C1622a c1622aM6105j = m6105j(view);
        if (c1622aM6105j == null) {
            c1622aM6105j = new C1622a();
        }
        m6104i0(view, c1622aM6105j);
    }

    /* JADX INFO: renamed from: i0 */
    public static void m6104i0(View view, C1622a c1622a) {
        if (c1622a == null && (m6107k(view) instanceof C1622a.a)) {
            c1622a = new C1622a();
        }
        m6122r0(view);
        view.setAccessibilityDelegate(c1622a == null ? null : c1622a.m6221d());
    }

    /* JADX INFO: renamed from: j */
    public static C1622a m6105j(View view) {
        View.AccessibilityDelegate accessibilityDelegateM6107k = m6107k(view);
        if (accessibilityDelegateM6107k == null) {
            return null;
        }
        return accessibilityDelegateM6107k instanceof C1622a.a ? ((C1622a.a) accessibilityDelegateM6107k).f5374a : new C1622a(accessibilityDelegateM6107k);
    }

    /* JADX INFO: renamed from: j0 */
    public static void m6106j0(View view, boolean z10) {
        m6089b().m6161f(view, Boolean.valueOf(z10));
    }

    /* JADX INFO: renamed from: k */
    private static View.AccessibilityDelegate m6107k(View view) {
        return l.m6193a(view);
    }

    /* JADX INFO: renamed from: k0 */
    public static void m6108k0(View view, int i10) {
        view.setAccessibilityLiveRegion(i10);
    }

    /* JADX INFO: renamed from: l */
    public static CharSequence m6109l(View view) {
        return (CharSequence) m6083W().m6160e(view);
    }

    /* JADX INFO: renamed from: l0 */
    public static void m6110l0(View view, CharSequence charSequence) {
        m6083W().m6161f(view, charSequence);
        if (charSequence != null) {
            f5360d.m6156a(view);
        } else {
            f5360d.m6157c(view);
        }
    }

    /* JADX INFO: renamed from: m */
    private static List m6111m(View view) {
        ArrayList arrayList = (ArrayList) view.getTag(AbstractC9374b.f35107H);
        if (arrayList != null) {
            return arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        view.setTag(AbstractC9374b.f35107H, arrayList2);
        return arrayList2;
    }

    /* JADX INFO: renamed from: m0 */
    public static void m6112m0(View view, Drawable drawable) {
        view.setBackground(drawable);
    }

    /* JADX INFO: renamed from: n */
    private static int m6113n(View view, CharSequence charSequence) {
        List listM6111m = m6111m(view);
        for (int i10 = 0; i10 < listM6111m.size(); i10++) {
            if (TextUtils.equals(charSequence, ((C1759i.a) listM6111m.get(i10)).m6944c())) {
                return ((C1759i.a) listM6111m.get(i10)).m6943b();
            }
        }
        int i11 = -1;
        int i12 = 0;
        while (true) {
            int[] iArr = f5358b;
            if (i12 >= iArr.length || i11 != -1) {
                break;
            }
            int i13 = iArr[i12];
            boolean z10 = true;
            for (int i14 = 0; i14 < listM6111m.size(); i14++) {
                z10 &= ((C1759i.a) listM6111m.get(i14)).m6943b() != i13;
            }
            if (z10) {
                i11 = i13;
            }
            i12++;
        }
        return i11;
    }

    /* JADX INFO: renamed from: n0 */
    public static void m6114n0(View view, ColorStateList colorStateList) {
        h.m6174j(view, colorStateList);
    }

    /* JADX INFO: renamed from: o */
    public static ColorStateList m6115o(View view) {
        return h.m6167c(view);
    }

    /* JADX INFO: renamed from: o0 */
    public static void m6116o0(View view, PorterDuff.Mode mode) {
        h.m6175k(view, mode);
    }

    /* JADX INFO: renamed from: p */
    public static PorterDuff.Mode m6117p(View view) {
        return h.m6168d(view);
    }

    /* JADX INFO: renamed from: p0 */
    public static void m6118p0(View view, float f10) {
        h.m6176l(view, f10);
    }

    /* JADX INFO: renamed from: q */
    public static Display m6119q(View view) {
        return view.getDisplay();
    }

    /* JADX INFO: renamed from: q0 */
    public static void m6120q0(View view, int i10) {
        view.setImportantForAccessibility(i10);
    }

    /* JADX INFO: renamed from: r */
    public static float m6121r(View view) {
        return h.m6169e(view);
    }

    /* JADX INFO: renamed from: r0 */
    private static void m6122r0(View view) {
        if (view.getImportantForAccessibility() == 0) {
            view.setImportantForAccessibility(1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: s */
    private static InterfaceC1597H m6123s(View view) {
        return view instanceof InterfaceC1597H ? (InterfaceC1597H) view : f5359c;
    }

    /* JADX INFO: renamed from: s0 */
    public static void m6124s0(View view, int i10) {
        j.m6186b(view, i10);
    }

    /* JADX INFO: renamed from: t */
    public static boolean m6125t(View view) {
        return view.getFitsSystemWindows();
    }

    /* JADX INFO: renamed from: t0 */
    public static void m6126t0(View view, boolean z10) {
        h.m6177m(view, z10);
    }

    /* JADX INFO: renamed from: u */
    public static int m6127u(View view) {
        return view.getImportantForAccessibility();
    }

    /* JADX INFO: renamed from: u0 */
    public static void m6128u0(View view, InterfaceC1593F interfaceC1593F) {
        h.m6178n(view, interfaceC1593F);
    }

    /* JADX INFO: renamed from: v */
    public static int m6129v(View view) {
        return j.m6185a(view);
    }

    /* JADX INFO: renamed from: v0 */
    public static void m6130v0(View view, int i10, int i11) {
        i.m6184b(view, i10, i11);
    }

    /* JADX INFO: renamed from: w */
    public static int m6131w(View view) {
        return view.getLayoutDirection();
    }

    /* JADX INFO: renamed from: w0 */
    public static void m6132w0(View view, CharSequence charSequence) {
        m6061B0().m6161f(view, charSequence);
    }

    /* JADX INFO: renamed from: x */
    public static int m6133x(View view) {
        return view.getMinimumHeight();
    }

    /* JADX INFO: renamed from: x0 */
    public static void m6134x0(View view, String str) {
        h.m6179o(view, str);
    }

    /* JADX INFO: renamed from: y */
    public static int m6135y(View view) {
        return view.getMinimumWidth();
    }

    /* JADX INFO: renamed from: y0 */
    public static void m6136y0(View view, float f10) {
        h.m6180p(view, f10);
    }

    /* JADX INFO: renamed from: z */
    public static String[] m6137z(View view) {
        return Build.VERSION.SDK_INT >= 31 ? n.m6199a(view) : (String[]) view.getTag(AbstractC9374b.f35114O);
    }

    /* JADX INFO: renamed from: z0 */
    public static void m6138z0(View view, C1643k0.b bVar) {
        C1643k0.m6305d(view, bVar);
    }

    /* JADX INFO: renamed from: N.W$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class e implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {

        /* JADX INFO: renamed from: a */
        private final WeakHashMap f5361a = new WeakHashMap();

        e() {
        }

        /* JADX INFO: renamed from: b */
        private void m6154b(View view) {
            view.getViewTreeObserver().addOnGlobalLayoutListener(this);
        }

        /* JADX INFO: renamed from: d */
        private void m6155d(View view) {
            view.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }

        /* JADX INFO: renamed from: a */
        void m6156a(View view) {
            this.f5361a.put(view, Boolean.valueOf(view.isShown() && view.getWindowVisibility() == 0));
            view.addOnAttachStateChangeListener(this);
            if (view.isAttachedToWindow()) {
                m6154b(view);
            }
        }

        /* JADX INFO: renamed from: c */
        void m6157c(View view) {
            this.f5361a.remove(view);
            view.removeOnAttachStateChangeListener(this);
            m6155d(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            m6154b(view);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
        }

        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public void onGlobalLayout() {
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ C1628d m6087a(C1628d c1628d) {
        return c1628d;
    }
}
