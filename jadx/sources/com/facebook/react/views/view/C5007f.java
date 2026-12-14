package com.facebook.react.views.view;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStructure;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Animation;
import com.facebook.react.AbstractC4683k;
import com.facebook.react.bridge.ReactNoCrashSoftException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.config.ReactFeatureFlags;
import com.facebook.react.uimanager.C4804C;
import com.facebook.react.uimanager.C4806E;
import com.facebook.react.uimanager.C4834a;
import com.facebook.react.uimanager.C4840d;
import com.facebook.react.uimanager.C4874v;
import com.facebook.react.uimanager.C4877y;
import com.facebook.react.uimanager.EnumC4800A;
import com.facebook.react.uimanager.EnumC4875w;
import com.facebook.react.uimanager.InterfaceC4805D;
import com.facebook.react.uimanager.InterfaceC4809H;
import com.facebook.react.uimanager.InterfaceC4810I;
import com.facebook.react.uimanager.InterfaceC4818Q;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p110J1.AbstractC1026a;
import p124K3.C1212b;
import p331b4.InterfaceC3986b;
import p331b4.InterfaceC3987c;
import p331b4.InterfaceC3988d;
import p405h4.EnumC6718i;
import p405h4.EnumC6720k;
import p405h4.EnumC6731v;

/* JADX INFO: renamed from: com.facebook.react.views.view.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C5007f extends ViewGroup implements InterfaceC3988d, InterfaceC4805D, InterfaceC4810I, InterfaceC3987c, InterfaceC4818Q, InterfaceC4809H {

    /* JADX INFO: renamed from: B */
    private static final b f19980B = new b(null);

    /* JADX INFO: renamed from: C */
    private static final ViewGroup.LayoutParams f19981C = new ViewGroup.LayoutParams(0, 0);

    /* JADX INFO: renamed from: A */
    private EnumC6731v f19982A;

    /* JADX INFO: renamed from: a */
    private final Rect f19983a;

    /* JADX INFO: renamed from: b */
    private int f19984b;

    /* JADX INFO: renamed from: c */
    private boolean f19985c;

    /* JADX INFO: renamed from: d */
    private volatile boolean f19986d;

    /* JADX INFO: renamed from: e */
    private View[] f19987e;

    /* JADX INFO: renamed from: f */
    private int f19988f;

    /* JADX INFO: renamed from: i */
    private Rect f19989i;

    /* JADX INFO: renamed from: n */
    private Rect f19990n;

    /* JADX INFO: renamed from: o */
    private EnumC4800A f19991o;

    /* JADX INFO: renamed from: p */
    private List f19992p;

    /* JADX INFO: renamed from: q */
    private a f19993q;

    /* JADX INFO: renamed from: r */
    private InterfaceC3986b f19994r;

    /* JADX INFO: renamed from: s */
    private boolean f19995s;

    /* JADX INFO: renamed from: t */
    private float f19996t;

    /* JADX INFO: renamed from: u */
    private boolean f19997u;

    /* JADX INFO: renamed from: v */
    private Set f19998v;

    /* JADX INFO: renamed from: w */
    private AccessibilityManager.AccessibilityStateChangeListener f19999w;

    /* JADX INFO: renamed from: x */
    private boolean f20000x;

    /* JADX INFO: renamed from: y */
    private ReadableMap f20001y;

    /* JADX INFO: renamed from: z */
    private ReadableMap f20002z;

    /* JADX INFO: renamed from: com.facebook.react.views.view.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a implements View.OnLayoutChangeListener {

        /* JADX INFO: renamed from: a */
        private C5007f f20003a;

        public a(C5007f c5007f) {
            this.f20003a = c5007f;
        }

        /* JADX INFO: renamed from: a */
        public final void m21963a() {
            this.f20003a = null;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View v10, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
            C5007f c5007f;
            Intrinsics.checkNotNullParameter(v10, "v");
            C5007f c5007f2 = this.f20003a;
            if (c5007f2 == null || !c5007f2.getRemoveClippedSubviews() || (c5007f = this.f20003a) == null) {
                return;
            }
            c5007f.m21938K(v10);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.view.f$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final void m21965b(View view, boolean z10) {
            view.setTag(AbstractC4683k.f18787I, Boolean.valueOf(z10));
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.view.f$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20004a;

        static {
            int[] iArr = new int[EnumC6731v.values().length];
            try {
                iArr[EnumC6731v.HIDDEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC6731v.SCROLL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC6731v.VISIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f20004a = iArr;
        }
    }

    public C5007f(Context context) {
        super(context);
        this.f19983a = new Rect();
        this.f19991o = EnumC4800A.AUTO;
        m21946t();
    }

    /* JADX INFO: renamed from: B */
    private final void m21932B() {
        setPointerEvents(EnumC4800A.AUTO);
    }

    /* JADX INFO: renamed from: C */
    private final void m21933C(ArrayList arrayList) {
        try {
            super.addChildrenForAccessibility(arrayList);
        } catch (IllegalArgumentException e10) {
            String message = e10.getMessage();
            if (message == null || !StringsKt.m34864Q(message, "descendant of this view", false, 2, null)) {
                throw e10;
            }
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.RVG_ADD_CHILDREN_FOR_ACCESSIBILITY, e10);
        }
    }

    /* JADX INFO: renamed from: E */
    private final void m21934E(int i10) {
        if (this.f19998v == null) {
            this.f19998v = new LinkedHashSet();
        }
        Set set = this.f19998v;
        if (set != null) {
            set.add(Integer.valueOf(i10));
        }
    }

    /* JADX INFO: renamed from: F */
    private final void m21935F(Drawable drawable) {
        super.setBackground(drawable);
    }

    /* JADX INFO: renamed from: I */
    public static /* synthetic */ void m21936I(C5007f c5007f, Rect rect, Set set, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateClippingToRect");
        }
        if ((i10 & 2) != 0) {
            set = null;
        }
        c5007f.m21953H(rect, set);
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0097  */
    /* JADX WARN: Code duplicated, block: B:44:0x009b  */
    /* JADX WARN: Code duplicated, block: B:50:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:54:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: J */
    private final void m21937J(Rect rect, int i10, int i11, Set set) {
        InterfaceC4805D interfaceC4805D;
        UiThreadUtil.assertOnUiThread();
        View[] viewArr = this.f19987e;
        View view = viewArr != null ? viewArr[i10] : 0;
        if (view == 0) {
            throw new IllegalStateException("Required value was null.");
        }
        boolean zIntersects = rect.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        Animation animation = view.getAnimation();
        boolean z10 = false;
        boolean z11 = (animation == null || animation.hasEnded()) ? false : true;
        boolean z12 = set != null && set.contains(Integer.valueOf(view.getId()));
        boolean z13 = set != null;
        if (!zIntersects && !m21948v(view, Integer.valueOf(i10)) && !z11 && view != getFocusedChild() && !z12) {
            f19980B.m21965b(view, true);
            removeViewInLayout(view);
        } else {
            if ((!z12 && !zIntersects) || !m21948v(view, Integer.valueOf(i10))) {
                if (zIntersects) {
                }
                if (z13) {
                    interfaceC4805D = view instanceof InterfaceC4805D ? (InterfaceC4805D) view : null;
                    if (interfaceC4805D != null && interfaceC4805D.getRemoveClippedSubviews()) {
                        z10 = true;
                    }
                    if (z10) {
                        ((InterfaceC4805D) view).mo20990c(set);
                    }
                }
            }
            int i12 = i10 - i11;
            if (i12 < 0) {
                throw new IllegalStateException("Check failed.");
            }
            f19980B.m21965b(view, false);
            addViewInLayout(view, i12, f19981C, true);
            invalidate();
        }
        z13 = true;
        if (z13) {
            if (view instanceof InterfaceC4805D) {
            }
            if (interfaceC4805D != null) {
                z10 = true;
            }
            if (z10) {
                ((InterfaceC4805D) view).mo20990c(set);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public final void m21938K(View view) {
        if (!this.f19985c || getParent() == null) {
            return;
        }
        Rect rect = this.f19989i;
        if (rect == null) {
            throw new IllegalStateException("Required value was null.");
        }
        View[] viewArr = this.f19987e;
        if (viewArr == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (rect.intersects(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()) != (!m21948v(view, null))) {
            this.f19986d = true;
            int i10 = this.f19988f;
            int i11 = 0;
            for (int i12 = 0; i12 < i10; i12++) {
                View view2 = viewArr[i12];
                if (view2 == view) {
                    m21939L(this, rect, i12, i11, null, 8, null);
                    break;
                } else {
                    if (m21948v(view2, Integer.valueOf(i12))) {
                        i11++;
                    }
                }
            }
            this.f19986d = false;
        }
    }

    /* JADX INFO: renamed from: L */
    static /* synthetic */ void m21939L(C5007f c5007f, Rect rect, int i10, int i11, Set set, int i12, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: updateSubviewClipStatus");
        }
        if ((i12 & 8) != 0) {
            set = null;
        }
        c5007f.m21937J(rect, i10, i11, set);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final void m21942j(C5007f c5007f, boolean z10) {
        if (z10) {
            return;
        }
        int childCount = c5007f.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt = c5007f.getChildAt(i10);
            Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
            C4804C.m20987d(childAt);
        }
    }

    /* JADX INFO: renamed from: k */
    private final void m21943k(View view, int i10) {
        View[] viewArr = this.f19987e;
        if (viewArr == null) {
            throw new IllegalStateException("Required value was null.");
        }
        int i11 = this.f19988f;
        int length = viewArr.length;
        if (i10 == i11) {
            if (length == i11) {
                View[] viewArr2 = new View[length + 12];
                System.arraycopy(viewArr, 0, viewArr2, 0, length);
                this.f19987e = viewArr2;
                viewArr = viewArr2;
            }
            int i12 = this.f19988f;
            this.f19988f = i12 + 1;
            viewArr[i12] = view;
            return;
        }
        if (i10 >= i11) {
            throw new IndexOutOfBoundsException("index=" + i10 + " count=" + i11);
        }
        if (length == i11) {
            View[] viewArr3 = new View[length + 12];
            System.arraycopy(viewArr, 0, viewArr3, 0, i10);
            System.arraycopy(viewArr, i10, viewArr3, i10 + 1, i11 - i10);
            this.f19987e = viewArr3;
            viewArr = viewArr3;
        } else {
            System.arraycopy(viewArr, i10, viewArr, i10 + 1, i11 - i10);
        }
        viewArr[i10] = view;
        this.f19988f++;
    }

    /* JADX INFO: renamed from: o */
    private final void m21944o(View view, boolean z10) {
        if (this.f19986d) {
            Object tag = view.getTag(AbstractC4683k.f18787I);
            if (!Intrinsics.m34617b(Boolean.valueOf(z10), tag)) {
                ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.RVG_ON_VIEW_REMOVED, new ReactNoCrashSoftException("View clipping tag mismatch: tag=" + tag + " expected=" + z10));
            }
        }
        if (this.f19985c) {
            view.setTag(AbstractC4683k.f18787I, Boolean.valueOf(z10));
        } else {
            view.setTag(AbstractC4683k.f18787I, null);
        }
    }

    /* JADX INFO: renamed from: s */
    private final int m21945s(View view) {
        int i10 = this.f19988f;
        View[] viewArr = this.f19987e;
        if (viewArr == null) {
            throw new IllegalStateException("Required value was null.");
        }
        for (int i11 = 0; i11 < i10; i11++) {
            if (viewArr[i11] == view) {
                return i11;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: t */
    private final void m21946t() {
        setClipChildren(false);
        this.f19985c = false;
        this.f19986d = false;
        this.f19987e = null;
        this.f19988f = 0;
        this.f19989i = null;
        setHitSlopRect(null);
        this.f19982A = EnumC6731v.VISIBLE;
        setPointerEvents(EnumC4800A.AUTO);
        C5004c.m21923a(this, getPointerEvents());
        this.f19993q = null;
        this.f19994r = null;
        this.f19995s = false;
        this.f19996t = 1.0f;
        this.f19997u = true;
        this.f19998v = null;
        this.f20001y = null;
        this.f20002z = null;
    }

    /* JADX INFO: renamed from: u */
    private final boolean m21947u(View view) {
        Set set = this.f19998v;
        return set != null && set.contains(Integer.valueOf(view.getId()));
    }

    /* JADX INFO: renamed from: v */
    private final boolean m21948v(View view, Integer num) {
        if (view == null) {
            throw new IllegalStateException("Required value was null.");
        }
        Object tag = view.getTag(AbstractC4683k.f18787I);
        if (tag != null) {
            return ((Boolean) tag).booleanValue();
        }
        ViewParent parent = view.getParent();
        boolean zM21947u = m21947u(view);
        if (num != null) {
            ReactSoftExceptionLogger.logSoftException(ReactSoftExceptionLogger.Categories.RVG_IS_VIEW_CLIPPED, new ReactNoCrashSoftException("View missing clipping tag: index=" + num + " parentNull=" + (parent == null) + " parentThis=" + (parent == this) + " transitioning=" + zM21947u));
        }
        if (parent == null || zM21947u) {
            return true;
        }
        if (parent == this) {
            return false;
        }
        throw new IllegalStateException("Check failed.");
    }

    /* JADX INFO: renamed from: y */
    private final void m21949y(int i10) {
        View[] viewArr = this.f19987e;
        if (viewArr == null) {
            throw new IllegalStateException("Required value was null.");
        }
        int i11 = this.f19988f;
        if (i10 == i11 - 1) {
            int i12 = i11 - 1;
            this.f19988f = i12;
            viewArr[i12] = null;
        } else {
            if (i10 < 0 || i10 >= i11) {
                throw new IndexOutOfBoundsException();
            }
            System.arraycopy(viewArr, i10 + 1, viewArr, i10, (i11 - i10) - 1);
            int i13 = this.f19988f - 1;
            this.f19988f = i13;
            viewArr[i13] = null;
        }
    }

    /* JADX INFO: renamed from: A */
    public final void m21950A() {
        if (isAttachedToWindow()) {
            super.requestFocus(130, null);
        } else {
            this.f20000x = true;
        }
    }

    /* JADX INFO: renamed from: D */
    public final void m21951D() {
        if (this.f19997u) {
            setAlpha(this.f19996t);
            return;
        }
        float rotationX = getRotationX();
        float rotationY = getRotationY();
        if (rotationX < -90.0f || rotationX >= 90.0f || rotationY < -90.0f || rotationY >= 90.0f) {
            setAlpha(0.0f);
        } else {
            setAlpha(this.f19996t);
        }
    }

    /* JADX INFO: renamed from: G */
    public void m21952G() {
        mo20990c(null);
    }

    /* JADX INFO: renamed from: H */
    public final void m21953H(Rect clippingRect, Set set) {
        Intrinsics.checkNotNullParameter(clippingRect, "clippingRect");
        View[] viewArr = this.f19987e;
        if (viewArr == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f19986d = true;
        int i10 = this.f19988f;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            try {
                m21937J(clippingRect, i12, i11, set);
                if (m21948v(viewArr[i12], Integer.valueOf(i12))) {
                    i11++;
                }
                if (i12 - i11 > getChildCount()) {
                    throw new IllegalStateException("Invalid clipping state. i=" + i12 + " clippedSoFar=" + i11 + " count=" + getChildCount() + " allChildrenCount=" + this.f19988f + " recycleCount=" + this.f19984b + "  excludedViews=" + (set != null ? set.size() : 0));
                }
            } catch (IndexOutOfBoundsException e10) {
                HashSet hashSet = new HashSet();
                int i13 = 0;
                for (int i14 = 0; i14 < i12; i14++) {
                    i13 += m21948v(viewArr[i14], Integer.valueOf(i14)) ? 1 : 0;
                    hashSet.add(viewArr[i14]);
                }
                throw new IllegalStateException("Invalid clipping state. i=" + i12 + " clippedSoFar=" + i11 + " count=" + getChildCount() + " allChildrenCount=" + this.f19988f + " recycleCount=" + this.f19984b + " realClippedSoFar=" + i13 + " uniqueViewsCount=" + hashSet.size() + " excludedViews=" + (set != null ? set.size() : 0), e10);
            }
        }
        this.f19986d = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addChildrenForAccessibility(ArrayList outChildren) {
        Intrinsics.checkNotNullParameter(outChildren, "outChildren");
        Object tag = getTag(AbstractC4683k.f18795g);
        List list = tag instanceof C5007f ? ((C5007f) tag).f19992p : null;
        List list2 = this.f19992p;
        int i10 = 0;
        if (list2 == null) {
            if (list == null) {
                m21933C(outChildren);
                return;
            }
            if (!isFocusable()) {
                m21933C(outChildren);
                return;
            }
            if (!isFocusable() || (getContentDescription() != null && !Intrinsics.m34617b(getContentDescription(), ""))) {
                if (!isFocusable() || getContentDescription() == null) {
                    return;
                }
                Intrinsics.m34617b(getContentDescription(), "");
                return;
            }
            m21933C(outChildren);
            int childCount = getChildCount();
            while (i10 < childCount) {
                C4804C c4804c = C4804C.f19249a;
                View childAt = getChildAt(i10);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                c4804c.m20989c(childAt, list);
                i10++;
            }
            return;
        }
        AccessibilityManager accessibilityManager = (AccessibilityManager) getContext().getSystemService("accessibility");
        if (this.f19999w == null && accessibilityManager != null) {
            AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener = new AccessibilityManager.AccessibilityStateChangeListener() { // from class: com.facebook.react.views.view.e
                @Override // android.view.accessibility.AccessibilityManager.AccessibilityStateChangeListener
                public final void onAccessibilityStateChanged(boolean z10) {
                    C5007f.m21942j(this.f19979a, z10);
                }
            };
            accessibilityManager.addAccessibilityStateChangeListener(accessibilityStateChangeListener);
            this.f19999w = accessibilityStateChangeListener;
        }
        int size = list2.size();
        View[] viewArr = new View[size];
        int childCount2 = getChildCount();
        for (int i11 = 0; i11 < childCount2; i11++) {
            C4804C c4804c2 = C4804C.f19249a;
            View childAt2 = getChildAt(i11);
            Intrinsics.checkNotNullExpressionValue(childAt2, "getChildAt(...)");
            c4804c2.m20988a(childAt2, this, list2, viewArr);
        }
        while (i10 < size) {
            View view = viewArr[i10];
            if (view != null) {
                if (view.isFocusable()) {
                    outChildren.add(view);
                } else {
                    view.addChildrenForAccessibility(outChildren);
                }
            }
            i10++;
        }
    }

    @Override // com.facebook.react.uimanager.InterfaceC4805D
    /* JADX INFO: renamed from: c */
    public void mo20990c(Set set) {
        if (this.f19985c) {
            Rect rect = this.f19989i;
            if (rect == null) {
                throw new IllegalStateException("Required value was null.");
            }
            C4806E.m20992a(this, rect);
            m21953H(rect, set);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.f19982A != EnumC6731v.VISIBLE || getTag(AbstractC4683k.f18804p) != null) {
            C4834a.m21080a(this, canvas);
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.View
    public boolean dispatchGenericMotionEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (EnumC4800A.f19119a.m20952b(getPointerEvents())) {
            return super.dispatchGenericMotionEvent(ev);
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideStructure(ViewStructure structure) {
        Intrinsics.checkNotNullParameter(structure, "structure");
        try {
            super.dispatchProvideStructure(structure);
        } catch (NullPointerException e10) {
            AbstractC1026a.m3960k("ReactNative", "NullPointerException when executing dispatchProvideStructure", e10);
        }
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (!C4840d.m21119a(this)) {
            super.draw(canvas);
            return;
        }
        Rect overflowInset = getOverflowInset();
        canvas.saveLayer(overflowInset.left, overflowInset.top, getWidth() + (-overflowInset.right), getHeight() + (-overflowInset.bottom), null);
        super.draw(canvas);
        canvas.restore();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005c A[PHI: r3
  0x005c: PHI (r3v1 android.graphics.BlendMode) = (r3v0 android.graphics.BlendMode), (r3v3 android.graphics.BlendMode) binds: [B:9:0x0022, B:13:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.ViewGroup
    protected boolean drawChild(Canvas canvas, View child, long j10) {
        Canvas canvas2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(child, "child");
        boolean z10 = child.getElevation() > 0.0f;
        if (z10) {
            C5002a.m21920a(canvas, true);
        }
        BlendMode blendMode = null;
        if (C4840d.m21119a(this)) {
            Object tag = child.getTag(AbstractC4683k.f18810v);
            blendMode = tag instanceof BlendMode ? (BlendMode) tag : null;
            if (blendMode != null) {
                Paint paint = new Paint();
                paint.setBlendMode(blendMode);
                Rect overflowInset = getOverflowInset();
                canvas2 = canvas;
                canvas2.saveLayer(overflowInset.left, overflowInset.top, getWidth() + (-overflowInset.right), getHeight() + (-overflowInset.bottom), paint);
            } else {
                canvas2 = canvas;
            }
        } else {
            canvas2 = canvas;
        }
        boolean zDrawChild = super.drawChild(canvas2, child, j10);
        if (blendMode != null) {
            canvas2.restore();
        }
        if (z10) {
            C5002a.m21920a(canvas2, false);
        }
        return zDrawChild;
    }

    @Override // android.view.ViewGroup
    public void endViewTransition(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.endViewTransition(view);
        Set set = this.f19998v;
        if (set != null) {
            set.remove(Integer.valueOf(view.getId()));
        }
    }

    @Override // com.facebook.react.uimanager.InterfaceC4809H
    /* JADX INFO: renamed from: f */
    public void mo20994f(int i10, int i11, int i12, int i13) {
        if (C4840d.m21119a(this) && (getOverflowInset().left != i10 || getOverflowInset().top != i11 || getOverflowInset().right != i12 || getOverflowInset().bottom != i13)) {
            invalidate();
        }
        getOverflowInset().set(i10, i11, i12, i13);
    }

    @Override // com.facebook.react.uimanager.InterfaceC4805D
    /* JADX INFO: renamed from: g */
    public void mo20991g(Rect outClippingRect) {
        Intrinsics.checkNotNullParameter(outClippingRect, "outClippingRect");
        Rect rect = this.f19989i;
        if (rect == null) {
            throw new IllegalStateException("Required value was null.");
        }
        outClippingRect.set(rect);
    }

    public final int getAllChildrenCount$ReactAndroid_release() {
        return this.f19988f;
    }

    public final List<String> getAxOrderList() {
        return this.f19992p;
    }

    @Override // android.view.View
    public Rect getClipBounds() {
        EnumC6731v enumC6731v;
        if (!C1212b.m4533H() || (enumC6731v = this.f19982A) == null || enumC6731v == EnumC6731v.VISIBLE) {
            return super.getClipBounds();
        }
        Rect rect = new Rect();
        C4834a.f19292a.m21105m(this, rect);
        return rect;
    }

    public final Rect getClippingRect$ReactAndroid_release() {
        return this.f19989i;
    }

    @Override // p331b4.InterfaceC3987c
    public Rect getHitSlopRect() {
        return this.f19990n;
    }

    public final ReadableMap getNativeBackgroundMap$ReactAndroid_release() {
        return this.f20001y;
    }

    public final ReadableMap getNativeForegroundMap$ReactAndroid_release() {
        return this.f20002z;
    }

    @Override // com.facebook.react.uimanager.InterfaceC4808G
    public String getOverflow() {
        EnumC6731v enumC6731v = this.f19982A;
        int i10 = enumC6731v == null ? -1 : c.f20004a[enumC6731v.ordinal()];
        if (i10 == 1) {
            return "hidden";
        }
        if (i10 == 2) {
            return "scroll";
        }
        if (i10 != 3) {
            return null;
        }
        return "visible";
    }

    @Override // com.facebook.react.uimanager.InterfaceC4809H
    public Rect getOverflowInset() {
        return this.f19983a;
    }

    @Override // com.facebook.react.uimanager.InterfaceC4810I
    public EnumC4800A getPointerEvents() {
        return this.f19991o;
    }

    @Override // com.facebook.react.uimanager.InterfaceC4805D
    public boolean getRemoveClippedSubviews() {
        if (C1212b.m4546e()) {
            return false;
        }
        return this.f19985c;
    }

    public final boolean get_removeClippedSubviews$ReactAndroid_release() {
        return this.f19985c;
    }

    @Override // android.view.View
    public boolean hasOverlappingRendering() {
        return this.f19995s;
    }

    /* JADX INFO: renamed from: l */
    public final void m21954l(View child, int i10) {
        Intrinsics.checkNotNullParameter(child, "child");
        if (!this.f19985c) {
            throw new IllegalStateException("Check failed.");
        }
        f19980B.m21965b(child, true);
        m21943k(child, i10);
        Rect rect = this.f19989i;
        if (rect == null) {
            throw new IllegalStateException("Required value was null.");
        }
        View[] viewArr = this.f19987e;
        if (viewArr == null) {
            throw new IllegalStateException("Required value was null.");
        }
        this.f19986d = true;
        int i11 = 0;
        for (int i12 = 0; i12 < i10; i12++) {
            if (m21948v(viewArr[i12], Integer.valueOf(i12))) {
                i11++;
            }
        }
        m21939L(this, rect, i10, i11, null, 8, null);
        this.f19986d = false;
        child.addOnLayoutChangeListener(this.f19993q);
    }

    /* JADX INFO: renamed from: m */
    public final void m21955m(ReadableMap readableMap) {
        Drawable drawableM21924a;
        this.f20001y = readableMap;
        if (readableMap != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            drawableM21924a = C5005d.m21924a(context, readableMap);
        } else {
            drawableM21924a = null;
        }
        C4834a.m21104z(this, drawableM21924a);
    }

    /* JADX INFO: renamed from: n */
    public final void m21956n(ReadableMap readableMap) {
        Drawable drawableM21924a;
        this.f20002z = readableMap;
        if (readableMap != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            drawableM21924a = C5005d.m21924a(context, readableMap);
        } else {
            drawableM21924a = null;
        }
        setForeground(drawableM21924a);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (this.f19985c) {
            m21952G();
        }
        if (this.f20000x) {
            m21950A();
            this.f20000x = false;
        }
    }

    @Override // android.view.View
    protected void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        ReadableMap readableMap = this.f20001y;
        if (readableMap != null) {
            m21955m(readableMap);
        }
        ReadableMap readableMap2 = this.f20002z;
        if (readableMap2 != null) {
            m21956n(readableMap2);
        }
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return ReactFeatureFlags.dispatchPointerEvents ? EnumC4800A.f19119a.m20951a(getPointerEvents()) : super.onHoverEvent(event);
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC3986b interfaceC3986b = this.f19994r;
        if ((interfaceC3986b == null || !interfaceC3986b.mo18196a(this, event)) && EnumC4800A.f19119a.m20952b(getPointerEvents())) {
            return super.onInterceptTouchEvent(event);
        }
        return true;
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        C4877y.m21277a(i10, i11);
        setMeasuredDimension(View.MeasureSpec.getSize(i10), View.MeasureSpec.getSize(i11));
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (this.f19985c) {
            m21952G();
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return EnumC4800A.f19119a.m20951a(getPointerEvents());
    }

    @Override // android.view.ViewGroup
    public void onViewAdded(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        UiThreadUtil.assertOnUiThread();
        m21944o(child, false);
        super.onViewAdded(child);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View child) {
        Intrinsics.checkNotNullParameter(child, "child");
        UiThreadUtil.assertOnUiThread();
        m21944o(child, true);
        if (child.getParent() != null) {
            m21934E(child.getId());
        }
        super.onViewRemoved(child);
    }

    /* JADX INFO: renamed from: p */
    public final void m21957p() {
        AccessibilityManager.AccessibilityStateChangeListener accessibilityStateChangeListener;
        Object systemService = getContext().getSystemService("accessibility");
        AccessibilityManager accessibilityManager = systemService instanceof AccessibilityManager ? (AccessibilityManager) systemService : null;
        if (accessibilityManager != null && (accessibilityStateChangeListener = this.f19999w) != null) {
            accessibilityManager.removeAccessibilityStateChangeListener(accessibilityStateChangeListener);
        }
        this.f19999w = null;
    }

    /* JADX INFO: renamed from: q */
    public final void m21958q() {
        this.f20000x = false;
        super.clearFocus();
    }

    /* JADX INFO: renamed from: r */
    public final View m21959r(int i10) {
        if (i10 < 0 || i10 >= this.f19988f) {
            return null;
        }
        View[] viewArr = this.f19987e;
        if (viewArr != null) {
            return viewArr[i10];
        }
        throw new IllegalStateException("Required value was null.");
    }

    public final void setAxOrderList(List<String> list) {
        this.f19992p = list;
    }

    public final void setBackfaceVisibility(String backfaceVisibility) {
        Intrinsics.checkNotNullParameter(backfaceVisibility, "backfaceVisibility");
        this.f19997u = Intrinsics.m34617b("visible", backfaceVisibility);
        m21951D();
    }

    @Override // android.view.View
    public void setBackgroundColor(int i10) {
        C4834a.m21093o(this, Integer.valueOf(i10));
    }

    public final void setBorderRadius(float f10) {
        C4834a.m21099u(this, EnumC6718i.BORDER_RADIUS, Float.isNaN(f10) ? null : new C4874v(f10, EnumC4875w.POINT));
    }

    public final void setBorderStyle(String str) {
        C4834a.m21100v(this, str != null ? EnumC6720k.f26599a.m29496a(str) : null);
    }

    public final void setClippingRect$ReactAndroid_release(Rect rect) {
        this.f19989i = rect;
    }

    public void setHitSlopRect(Rect rect) {
        this.f19990n = rect;
    }

    public final void setNativeBackgroundMap$ReactAndroid_release(ReadableMap readableMap) {
        this.f20001y = readableMap;
    }

    public final void setNativeForegroundMap$ReactAndroid_release(ReadableMap readableMap) {
        this.f20002z = readableMap;
    }

    public final void setNeedsOffscreenAlphaCompositing(boolean z10) {
        this.f19995s = z10;
    }

    @Override // p331b4.InterfaceC3988d
    public void setOnInterceptTouchEventListener(InterfaceC3986b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f19994r = listener;
    }

    public final void setOpacityIfPossible(float f10) {
        this.f19996t = f10;
        m21951D();
    }

    public void setOverflow(String str) {
        this.f19982A = str == null ? EnumC6731v.VISIBLE : EnumC6731v.f26662a.m29540a(str);
        invalidate();
    }

    public void setPointerEvents(EnumC4800A enumC4800A) {
        Intrinsics.checkNotNullParameter(enumC4800A, "<set-?>");
        this.f19991o = enumC4800A;
    }

    public void setRemoveClippedSubviews(boolean z10) {
        if (C1212b.m4546e() || z10 == this.f19985c) {
            return;
        }
        this.f19985c = z10;
        this.f19998v = null;
        if (z10) {
            Rect rect = new Rect();
            C4806E.m20992a(this, rect);
            this.f19989i = rect;
            int childCount = getChildCount();
            this.f19988f = childCount;
            View[] viewArr = new View[Math.max(12, childCount)];
            this.f19993q = new a(this);
            int i10 = this.f19988f;
            for (int i11 = 0; i11 < i10; i11++) {
                View childAt = getChildAt(i11);
                viewArr[i11] = childAt;
                childAt.addOnLayoutChangeListener(this.f19993q);
                b bVar = f19980B;
                Intrinsics.m34619d(childAt);
                bVar.m21965b(childAt, false);
            }
            this.f19987e = viewArr;
            m21952G();
            return;
        }
        View[] viewArr2 = this.f19987e;
        if (viewArr2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        if (this.f19993q == null) {
            throw new IllegalStateException("Required value was null.");
        }
        int i12 = this.f19988f;
        for (int i13 = 0; i13 < i12; i13++) {
            View view = viewArr2[i13];
            if (view != null) {
                view.removeOnLayoutChangeListener(this.f19993q);
            }
        }
        Rect rect2 = this.f19989i;
        if (rect2 == null) {
            throw new IllegalStateException("Required value was null.");
        }
        getDrawingRect(rect2);
        m21936I(this, rect2, null, 2, null);
        this.f19987e = null;
        this.f19989i = null;
        this.f19988f = 0;
        this.f19993q = null;
    }

    public final void setTranslucentBackgroundDrawable(Drawable drawable) {
        C4834a.m21104z(this, drawable);
    }

    public final void set_removeClippedSubviews$ReactAndroid_release(boolean z10) {
        this.f19985c = z10;
    }

    /* JADX INFO: renamed from: w */
    public void mo21960w() {
        a aVar;
        this.f19984b++;
        View[] viewArr = this.f19987e;
        if (viewArr != null && (aVar = this.f19993q) != null) {
            if (aVar != null) {
                aVar.m21963a();
            }
            int i10 = this.f19988f;
            for (int i11 = 0; i11 < i10; i11++) {
                View view = viewArr[i11];
                if (view != null) {
                    view.removeOnLayoutChangeListener(this.f19993q);
                }
            }
        }
        m21946t();
        getOverflowInset().setEmpty();
        removeAllViews();
        if (getParent() != null) {
            ViewParent parent = getParent();
            Intrinsics.m34620e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            ((ViewGroup) parent).removeView(this);
        }
        m21935F(null);
        m21932B();
        this.f20000x = false;
    }

    /* JADX INFO: renamed from: x */
    public final void m21961x() {
        if (!this.f19985c) {
            throw new IllegalStateException("Check failed.");
        }
        View[] viewArr = this.f19987e;
        if (viewArr == null) {
            throw new IllegalStateException("Required value was null.");
        }
        int i10 = this.f19988f;
        for (int i11 = 0; i11 < i10; i11++) {
            View view = viewArr[i11];
            if (view != null) {
                view.removeOnLayoutChangeListener(this.f19993q);
            }
        }
        removeAllViewsInLayout();
        this.f19988f = 0;
    }

    /* JADX INFO: renamed from: z */
    public final void m21962z(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        UiThreadUtil.assertOnUiThread();
        if (!this.f19985c) {
            throw new IllegalStateException("Check failed.");
        }
        View[] viewArr = this.f19987e;
        if (viewArr == null) {
            throw new IllegalStateException("Required value was null.");
        }
        view.removeOnLayoutChangeListener(this.f19993q);
        int iM21945s = m21945s(view);
        if (!m21948v(viewArr[iM21945s], Integer.valueOf(iM21945s))) {
            int i10 = 0;
            for (int i11 = 0; i11 < iM21945s; i11++) {
                if (m21948v(viewArr[i11], Integer.valueOf(i11))) {
                    i10++;
                }
            }
            removeViewsInLayout(iM21945s - i10, 1);
            invalidate();
        }
        m21949y(iM21945s);
    }

    @Override // android.view.View
    public boolean getClipBounds(Rect outRect) {
        EnumC6731v enumC6731v;
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        if (C1212b.m4533H() && (enumC6731v = this.f19982A) != null && enumC6731v != EnumC6731v.VISIBLE) {
            C4834a.f19292a.m21105m(this, outRect);
            return true;
        }
        return super.getClipBounds(outRect);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSetPressed(boolean z10) {
    }

    @Override // com.facebook.react.uimanager.InterfaceC4818Q
    /* JADX INFO: renamed from: d */
    public void mo21046d() {
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
    }
}
