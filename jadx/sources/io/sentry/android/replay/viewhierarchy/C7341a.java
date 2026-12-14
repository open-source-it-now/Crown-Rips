package io.sentry.android.replay.viewhierarchy;

import android.graphics.Rect;
import android.view.View;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.semantics.AccessibilityAction;
import androidx.compose.ui.semantics.SemanticsActions;
import androidx.compose.ui.semantics.SemanticsConfiguration;
import androidx.compose.ui.semantics.SemanticsConfigurationKt;
import androidx.compose.ui.semantics.SemanticsProperties;
import androidx.compose.ui.text.TextLayoutInput;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.unit.TextUnit;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.android.replay.C7318t;
import io.sentry.android.replay.util.AbstractC7328i;
import io.sentry.android.replay.util.AbstractC7336q;
import io.sentry.android.replay.util.C7321b;
import io.sentry.android.replay.util.C7334o;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p462l8.AbstractC8202g;

/* JADX INFO: renamed from: io.sentry.android.replay.viewhierarchy.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7341a {

    /* JADX INFO: renamed from: c */
    private static boolean f28890c;

    /* JADX INFO: renamed from: d */
    private static WeakReference f28891d;

    /* JADX INFO: renamed from: a */
    public static final C7341a f28888a = new C7341a();

    /* JADX INFO: renamed from: b */
    private static final Lazy f28889b = AbstractC8202g.m35228a(a.f28893a);

    /* JADX INFO: renamed from: e */
    public static final int f28892e = 8;

    /* JADX INFO: renamed from: io.sentry.android.replay.viewhierarchy.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8033o implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final a f28893a = new a();

        a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Method invoke() {
            try {
                Method declaredMethod = LayoutNode.class.getDeclaredMethod("getSemanticsConfiguration", null);
                declaredMethod.setAccessible(true);
                return declaredMethod;
            } catch (Throwable unused) {
                return null;
            }
        }
    }

    private C7341a() {
    }

    /* JADX INFO: renamed from: a */
    private final AbstractC7342b m31843a(LayoutNode layoutNode, AbstractC7342b abstractC7342b, int i10, boolean z10, C7725w3 c7725w3) {
        TextLayoutInput layoutInput;
        TextStyle style;
        TextLayoutInput layoutInput2;
        TextStyle style2;
        AccessibilityAction accessibilityAction;
        Function1 function1;
        if (!layoutNode.isPlaced() || !layoutNode.isAttached()) {
            return null;
        }
        if (z10) {
            f28891d = new WeakReference(LayoutCoordinatesKt.findRootCoordinates(layoutNode.getCoordinates()));
        }
        LayoutCoordinates coordinates = layoutNode.getCoordinates();
        WeakReference weakReference = f28891d;
        Rect rectM31791a = AbstractC7328i.m31791a(coordinates, weakReference != null ? (LayoutCoordinates) weakReference.get() : null);
        try {
            SemanticsConfiguration semanticsConfigurationM31846e = m31846e(layoutNode);
            boolean z11 = !layoutNode.getOuterCoordinator$ui_release().isTransparent() && (semanticsConfigurationM31846e == null || !semanticsConfigurationM31846e.contains(SemanticsProperties.INSTANCE.getInvisibleToUser())) && rectM31791a.height() > 0 && rectM31791a.width() > 0;
            boolean z12 = (semanticsConfigurationM31846e != null && semanticsConfigurationM31846e.contains(SemanticsActions.INSTANCE.getSetText())) || (semanticsConfigurationM31846e != null && semanticsConfigurationM31846e.contains(SemanticsProperties.INSTANCE.getEditableText()));
            if ((semanticsConfigurationM31846e != null && semanticsConfigurationM31846e.contains(SemanticsProperties.INSTANCE.getText())) || z12) {
                boolean z13 = z11 && m31847f(semanticsConfigurationM31846e, false, c7725w3);
                if (abstractC7342b != null) {
                    abstractC7342b.m31857g(true);
                }
                ArrayList arrayList = new ArrayList();
                if (semanticsConfigurationM31846e != null && (accessibilityAction = (AccessibilityAction) SemanticsConfigurationKt.getOrNull(semanticsConfigurationM31846e, SemanticsActions.INSTANCE.getGetTextLayoutResult())) != null && (function1 = (Function1) accessibilityAction.getAction()) != null) {
                }
                C7334o c7334oM31793c = AbstractC7328i.m31793c(layoutNode);
                Color colorM31801a = c7334oM31793c.m31801a();
                boolean zM31802b = c7334oM31793c.m31802b();
                TextLayoutResult textLayoutResult = (TextLayoutResult) CollectionsKt.firstOrNull(arrayList);
                Color color = (textLayoutResult == null || (layoutInput2 = textLayoutResult.getLayoutInput()) == null || (style2 = layoutInput2.getStyle()) == null) ? null : Color.box-impl(style2.getColor-0d7_KjU());
                if (color == null || color.unbox-impl() != Color.Companion.getUnspecified-0d7_KjU()) {
                    colorM31801a = color;
                }
                TextUnit textUnit = (textLayoutResult == null || (layoutInput = textLayoutResult.getLayoutInput()) == null || (style = layoutInput.getStyle()) == null) ? null : TextUnit.box-impl(style.getFontSize-XSAIIZE());
                return new AbstractC7342b.d((textLayoutResult == null || z12 || (textUnit != null ? TextUnit.equals-impl0(textUnit.unbox-impl(), TextUnit.Companion.getUnspecified-XSAIIZE()) : false)) ? null : new C7321b(textLayoutResult, zM31802b), colorM31801a != null ? Integer.valueOf(AbstractC7336q.m31812j(ColorKt.toArgb-8_81llA(colorM31801a.unbox-impl()))) : null, 0, 0, rectM31791a.left, rectM31791a.top, layoutNode.getWidth(), layoutNode.getHeight(), abstractC7342b != null ? abstractC7342b.m31851a() : 0.0f, i10, abstractC7342b, z13, true, z11, rectM31791a, 12, null);
            }
            Painter painterM31792b = AbstractC7328i.m31792b(layoutNode);
            if (painterM31792b == null) {
                boolean z14 = false;
                if (z11 && m31847f(semanticsConfigurationM31846e, false, c7725w3)) {
                    z14 = true;
                }
                return new AbstractC7342b.b(rectM31791a.left, rectM31791a.top, layoutNode.getWidth(), layoutNode.getHeight(), abstractC7342b != null ? abstractC7342b.m31851a() : 0.0f, i10, abstractC7342b, z14, false, z11, rectM31791a);
            }
            boolean z15 = z11 && m31847f(semanticsConfigurationM31846e, true, c7725w3);
            if (abstractC7342b != null) {
                abstractC7342b.m31857g(true);
            }
            float f10 = rectM31791a.left;
            float f11 = rectM31791a.top;
            int width = layoutNode.getWidth();
            boolean z16 = false;
            int height = layoutNode.getHeight();
            float fM31851a = abstractC7342b != null ? abstractC7342b.m31851a() : 0.0f;
            if (z15 && AbstractC7328i.m31794d(painterM31792b)) {
                z16 = true;
            }
            return new AbstractC7342b.c(f10, f11, width, height, fM31851a, i10, abstractC7342b, z16, true, z11, rectM31791a);
        } catch (Throwable th) {
            if (!f28890c) {
                f28890c = true;
                c7725w3.getLogger().mo30528a(EnumC7422f3.ERROR, th, "Error retrieving semantics information from Compose tree. Most likely you're using\nan unsupported version of androidx.compose.ui:ui. The supported\nversion range is 1.5.0 - 1.8.0.\nIf you're using a newer version, please open a github issue with the version\nyou're using, so we can add support for it.", new Object[0]);
            }
            return new AbstractC7342b.b(rectM31791a.left, rectM31791a.top, layoutNode.getWidth(), layoutNode.getHeight(), abstractC7342b != null ? abstractC7342b.m31851a() : 0.0f, i10, abstractC7342b, true, false, !layoutNode.getOuterCoordinator$ui_release().isTransparent() && rectM31791a.height() > 0 && rectM31791a.width() > 0, rectM31791a);
        }
    }

    /* JADX INFO: renamed from: c */
    private final Method m31844c() {
        return (Method) f28889b.getValue();
    }

    /* JADX INFO: renamed from: d */
    private final String m31845d(boolean z10, SemanticsConfiguration semanticsConfiguration) {
        if (z10) {
            return "android.widget.ImageView";
        }
        if (semanticsConfiguration != null) {
            return (semanticsConfiguration.contains(SemanticsProperties.INSTANCE.getText()) || semanticsConfiguration.contains(SemanticsActions.INSTANCE.getSetText()) || semanticsConfiguration.contains(SemanticsProperties.INSTANCE.getEditableText())) ? "android.widget.TextView" : "android.view.View";
        }
        return "android.view.View";
    }

    /* JADX INFO: renamed from: e */
    public static final SemanticsConfiguration m31846e(LayoutNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        Method methodM31844c = f28888a.m31844c();
        return methodM31844c != null ? (SemanticsConfiguration) methodM31844c.invoke(node, null) : node.getCollapsedSemantics$ui_release();
    }

    /* JADX INFO: renamed from: f */
    private final boolean m31847f(SemanticsConfiguration semanticsConfiguration, boolean z10, C7725w3 c7725w3) {
        String str = semanticsConfiguration != null ? (String) SemanticsConfigurationKt.getOrNull(semanticsConfiguration, C7318t.f28826a.m31771a()) : null;
        if (Intrinsics.m34617b(str, "unmask")) {
            return false;
        }
        if (Intrinsics.m34617b(str, "mask")) {
            return true;
        }
        String strM31845d = m31845d(z10, semanticsConfiguration);
        if (c7725w3.getSessionReplay().m33697s().contains(strM31845d)) {
            return false;
        }
        return c7725w3.getSessionReplay().m33684e().contains(strM31845d);
    }

    /* JADX INFO: renamed from: g */
    private final void m31848g(LayoutNode layoutNode, AbstractC7342b abstractC7342b, boolean z10, C7725w3 c7725w3) {
        List children$ui_release = layoutNode.getChildren$ui_release();
        if (children$ui_release.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList(children$ui_release.size());
        int size = children$ui_release.size();
        int i10 = 0;
        while (i10 < size) {
            LayoutNode layoutNode2 = (LayoutNode) children$ui_release.get(i10);
            C7341a c7341a = this;
            AbstractC7342b abstractC7342b2 = abstractC7342b;
            boolean z11 = z10;
            C7725w3 c7725w4 = c7725w3;
            AbstractC7342b abstractC7342bM31843a = c7341a.m31843a(layoutNode2, abstractC7342b2, i10, z11, c7725w4);
            if (abstractC7342bM31843a != null) {
                arrayList.add(abstractC7342bM31843a);
                c7341a.m31848g(layoutNode2, abstractC7342bM31843a, false, c7725w4);
            }
            i10++;
            this = c7341a;
            abstractC7342b = abstractC7342b2;
            z10 = z11;
            c7725w3 = c7725w4;
        }
        abstractC7342b.m31856f(arrayList);
    }

    /* JADX INFO: renamed from: b */
    public final boolean m31849b(View view, AbstractC7342b abstractC7342b, C7725w3 options) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(options, "options");
        String name = view.getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        StringsKt.m34864Q(name, "AndroidComposeView", false, 2, null);
        return false;
    }
}
