package com.facebook.react.uimanager;

import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.bridge.UiThreadUtil;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.Intrinsics;
import p110J1.AbstractC1026a;
import p331b4.InterfaceC3987c;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: com.facebook.react.uimanager.Y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4832Y {

    /* JADX INFO: renamed from: a */
    public static final C4832Y f19280a = new C4832Y();

    /* JADX INFO: renamed from: b */
    private static final float[] f19281b = new float[2];

    /* JADX INFO: renamed from: c */
    private static final PointF f19282c = new PointF();

    /* JADX INFO: renamed from: d */
    private static final float[] f19283d = new float[2];

    /* JADX INFO: renamed from: e */
    private static final Matrix f19284e = new Matrix();

    /* JADX INFO: renamed from: com.facebook.react.uimanager.Y$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private enum a {
        SELF,
        CHILD;


        /* JADX INFO: renamed from: d */
        private static final /* synthetic */ EnumEntries f19288d = AbstractC8800a.m37687a(m21073a());
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.Y$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final int f19289a;

        /* JADX INFO: renamed from: b */
        private final View f19290b;

        public b(int i10, View view) {
            this.f19289a = i10;
            this.f19290b = view;
        }

        /* JADX INFO: renamed from: a */
        public final View m21074a() {
            return this.f19290b;
        }

        /* JADX INFO: renamed from: b */
        public final int m21075b() {
            return this.f19289a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && ((b) obj).m21075b() == this.f19289a;
        }

        public int hashCode() {
            return Integer.hashCode(this.f19289a);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.Y$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f19291a;

        static {
            int[] iArr = new int[EnumC4800A.values().length];
            try {
                iArr[EnumC4800A.AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC4800A.BOX_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC4800A.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC4800A.BOX_NONE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f19291a = iArr;
        }
    }

    private C4832Y() {
    }

    /* JADX INFO: renamed from: a */
    private final View m21063a(View view) {
        while (view != null && view.getId() <= 0) {
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
        }
        return view;
    }

    /* JADX INFO: renamed from: b */
    public static final List m21064b(float f10, float f11, ViewGroup viewGroup, float[] viewCoords) {
        int iM21070h;
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(viewCoords, "viewCoords");
        UiThreadUtil.assertOnUiThread();
        viewCoords[0] = f10;
        viewCoords[1] = f11;
        ArrayList arrayList = new ArrayList();
        View viewM21067e = f19280a.m21067e(viewCoords, viewGroup, arrayList);
        if (viewM21067e != null) {
            int i10 = 0;
            while (viewM21067e != null && viewM21067e.getId() <= 0) {
                Object parent = viewM21067e.getParent();
                viewM21067e = parent instanceof View ? (View) parent : null;
                i10++;
            }
            if (i10 > 0 && i10 <= arrayList.size()) {
                arrayList.subList(i10, arrayList.size());
            }
            if (viewM21067e != null && (iM21070h = f19280a.m21070h(viewM21067e, viewCoords[0], viewCoords[1])) != viewM21067e.getId()) {
                arrayList.add(0, new b(iM21070h, null));
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: c */
    public static final int m21065c(float f10, float f11, ViewGroup viewGroup, float[] viewCoords, int[] iArr) {
        View viewM21063a;
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        Intrinsics.checkNotNullParameter(viewCoords, "viewCoords");
        UiThreadUtil.assertOnUiThread();
        int id = viewGroup.getId();
        viewCoords[0] = f10;
        viewCoords[1] = f11;
        C4832Y c4832y = f19280a;
        View viewM21068f = m21068f(c4832y, viewCoords, viewGroup, null, 4, null);
        if (viewM21068f == null || (viewM21063a = c4832y.m21063a(viewM21068f)) == null) {
            return id;
        }
        if (iArr != null) {
            iArr[0] = viewM21063a.getId();
        }
        return c4832y.m21070h(viewM21063a, viewCoords[0], viewCoords[1]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: d */
    private final View m21066d(float[] fArr, View view, EnumSet enumSet, List list) {
        if (enumSet.contains(a.CHILD) && (view instanceof ViewGroup)) {
            if (!m21071i(fArr[0], fArr[1], view)) {
                if (view instanceof InterfaceC4809H) {
                    if (!m21072j(fArr[0], fArr[1], view)) {
                        return null;
                    }
                    String overflow = ((InterfaceC4808G) view).getOverflow();
                    if (Intrinsics.m34617b("hidden", overflow) || Intrinsics.m34617b("scroll", overflow)) {
                        return null;
                    }
                }
                if (((ViewGroup) view).getClipChildren()) {
                    return null;
                }
            }
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount() - 1;
            while (-1 < childCount) {
                View childAt = viewGroup.getChildAt(childCount);
                PointF pointF = f19282c;
                float f10 = fArr[0];
                float f11 = fArr[1];
                Intrinsics.m34619d(childAt);
                C4832Y c4832y = this;
                if (c4832y.m21069g(f10, f11, viewGroup, childAt, pointF)) {
                    float f12 = fArr[0];
                    float f13 = fArr[1];
                    fArr[0] = pointF.x;
                    fArr[1] = pointF.y;
                    View viewM21067e = c4832y.m21067e(fArr, childAt, list);
                    if (viewM21067e != null) {
                        return viewM21067e;
                    }
                    fArr[0] = f12;
                    fArr[1] = f13;
                }
                childCount--;
                this = c4832y;
            }
        }
        C4832Y c4832y2 = this;
        if (enumSet.contains(a.SELF) && c4832y2.m21071i(fArr[0], fArr[1], view)) {
            return view;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: e */
    private final View m21067e(float[] fArr, View view, List list) {
        EnumC4800A pointerEvents = view instanceof InterfaceC4810I ? ((InterfaceC4810I) view).getPointerEvents() : EnumC4800A.AUTO;
        if (!view.isEnabled()) {
            int i10 = c.f19291a[pointerEvents.ordinal()];
            if (i10 == 1) {
                pointerEvents = EnumC4800A.BOX_NONE;
            } else if (i10 == 2) {
                pointerEvents = EnumC4800A.NONE;
            }
        }
        int i11 = c.f19291a[pointerEvents.ordinal()];
        if (i11 == 2) {
            EnumSet enumSetOf = EnumSet.of(a.SELF);
            Intrinsics.checkNotNullExpressionValue(enumSetOf, "of(...)");
            View viewM21066d = m21066d(fArr, view, enumSetOf, list);
            if (viewM21066d != null && list != null) {
                list.add(new b(view.getId(), view));
            }
            return viewM21066d;
        }
        if (i11 != 3) {
            if (i11 != 4) {
                if (pointerEvents != EnumC4800A.AUTO) {
                    AbstractC1026a.m3944F("ReactNative", "Unknown pointer event type: " + pointerEvents);
                }
                EnumSet enumSetOf2 = EnumSet.of(a.SELF, a.CHILD);
                Intrinsics.checkNotNullExpressionValue(enumSetOf2, "of(...)");
                View viewM21066d2 = m21066d(fArr, view, enumSetOf2, list);
                if (viewM21066d2 != null && list != null) {
                    list.add(new b(view.getId(), view));
                }
                return viewM21066d2;
            }
            EnumSet enumSetOf3 = EnumSet.of(a.CHILD);
            Intrinsics.checkNotNullExpressionValue(enumSetOf3, "of(...)");
            View viewM21066d3 = m21066d(fArr, view, enumSetOf3, list);
            if (viewM21066d3 != null) {
                if (list != null) {
                    list.add(new b(view.getId(), view));
                }
                return viewM21066d3;
            }
            if ((view instanceof InterfaceC4807F) && m21071i(fArr[0], fArr[1], view) && ((InterfaceC4807F) view).mo20993b(fArr[0], fArr[1]) != view.getId()) {
                if (list != null) {
                    list.add(new b(view.getId(), view));
                }
                return view;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    static /* synthetic */ View m21068f(C4832Y c4832y, float[] fArr, View view, List list, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            list = null;
        }
        return c4832y.m21067e(fArr, view, list);
    }

    /* JADX INFO: renamed from: g */
    private final boolean m21069g(float f10, float f11, ViewGroup viewGroup, View view, PointF pointF) {
        float scrollX = (f10 + viewGroup.getScrollX()) - view.getLeft();
        float scrollY = (f11 + viewGroup.getScrollY()) - view.getTop();
        Matrix matrix = view.getMatrix();
        if (!matrix.isIdentity()) {
            Matrix matrix2 = f19284e;
            if (!matrix.invert(matrix2)) {
                return false;
            }
            float[] fArr = f19283d;
            fArr[0] = scrollX;
            fArr[1] = scrollY;
            matrix2.mapPoints(fArr);
            scrollX = fArr[0];
            scrollY = fArr[1];
        }
        pointF.set(scrollX, scrollY);
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: h */
    private final int m21070h(View view, float f10, float f11) {
        return view instanceof InterfaceC4807F ? ((InterfaceC4807F) view).mo20993b(f10, f11) : view.getId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: i */
    private final boolean m21071i(float f10, float f11, View view) {
        InterfaceC3987c interfaceC3987c = view instanceof InterfaceC3987c ? (InterfaceC3987c) view : null;
        Rect hitSlopRect = interfaceC3987c != null ? interfaceC3987c.getHitSlopRect() : null;
        if (hitSlopRect != null) {
            return f10 >= ((float) (-hitSlopRect.left)) && f10 < ((float) (view.getWidth() + hitSlopRect.right)) && f11 >= ((float) (-hitSlopRect.top)) && f11 < ((float) (view.getHeight() + hitSlopRect.bottom));
        }
        return f10 >= 0.0f && f10 < ((float) view.getWidth()) && f11 >= 0.0f && f11 < ((float) view.getHeight());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j */
    private final boolean m21072j(float f10, float f11, View view) {
        if (!(view instanceof InterfaceC4809H)) {
            return false;
        }
        Rect overflowInset = ((InterfaceC4809H) view).getOverflowInset();
        return f10 >= ((float) overflowInset.left) && f10 < ((float) (view.getWidth() - overflowInset.right)) && f11 >= ((float) overflowInset.top) && f11 < ((float) (view.getHeight() - overflowInset.bottom));
    }
}
