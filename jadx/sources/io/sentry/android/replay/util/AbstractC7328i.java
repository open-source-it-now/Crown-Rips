package io.sentry.android.replay.util;

import android.graphics.Rect;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.LayoutCoordinatesKt;
import androidx.compose.ui.layout.ModifierInfo;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.unit.IntSize;
import java.lang.reflect.Field;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: io.sentry.android.replay.util.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7328i {
    /* JADX INFO: renamed from: a */
    public static final Rect m31791a(LayoutCoordinates layoutCoordinates, LayoutCoordinates layoutCoordinates2) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "<this>");
        if (layoutCoordinates2 == null) {
            layoutCoordinates2 = LayoutCoordinatesKt.findRootCoordinates(layoutCoordinates);
        }
        float f10 = IntSize.getWidth-impl(layoutCoordinates2.getSize-YbymL2g());
        float f11 = IntSize.getHeight-impl(layoutCoordinates2.getSize-YbymL2g());
        androidx.compose.ui.geometry.Rect rectLocalBoundingBoxOf$default = LayoutCoordinates.localBoundingBoxOf$default(layoutCoordinates2, layoutCoordinates, false, 2, (Object) null);
        float left = rectLocalBoundingBoxOf$default.getLeft();
        if (left < 0.0f) {
            left = 0.0f;
        }
        if (left > f10) {
            left = f10;
        }
        float top = rectLocalBoundingBoxOf$default.getTop();
        if (top < 0.0f) {
            top = 0.0f;
        }
        if (top > f11) {
            top = f11;
        }
        float right = rectLocalBoundingBoxOf$default.getRight();
        if (right < 0.0f) {
            right = 0.0f;
        }
        if (right <= f10) {
            f10 = right;
        }
        float bottom = rectLocalBoundingBoxOf$default.getBottom();
        float f12 = bottom >= 0.0f ? bottom : 0.0f;
        if (f12 <= f11) {
            f11 = f12;
        }
        if (left == f10 || top == f11) {
            return new Rect();
        }
        long j10 = layoutCoordinates2.localToWindow-MK-Hz9U(OffsetKt.Offset(left, top));
        long j11 = layoutCoordinates2.localToWindow-MK-Hz9U(OffsetKt.Offset(f10, top));
        long j12 = layoutCoordinates2.localToWindow-MK-Hz9U(OffsetKt.Offset(f10, f11));
        long j13 = layoutCoordinates2.localToWindow-MK-Hz9U(OffsetKt.Offset(left, f11));
        float f13 = Offset.getX-impl(j10);
        float f14 = Offset.getX-impl(j11);
        float f15 = Offset.getX-impl(j13);
        float f16 = Offset.getX-impl(j12);
        float fMin = Math.min(f13, Math.min(f14, Math.min(f15, f16)));
        float fMax = Math.max(f13, Math.max(f14, Math.max(f15, f16)));
        float f17 = Offset.getY-impl(j10);
        float f18 = Offset.getY-impl(j11);
        float f19 = Offset.getY-impl(j13);
        float f20 = Offset.getY-impl(j12);
        return new Rect((int) fMin, (int) Math.min(f17, Math.min(f18, Math.min(f19, f20))), (int) fMax, (int) Math.max(f17, Math.max(f18, Math.max(f19, f20))));
    }

    /* JADX INFO: renamed from: b */
    public static final Painter m31792b(LayoutNode layoutNode) {
        Intrinsics.checkNotNullParameter(layoutNode, "<this>");
        List modifierInfo = layoutNode.getModifierInfo();
        int size = modifierInfo.size();
        for (int i10 = 0; i10 < size; i10++) {
            Modifier modifier = ((ModifierInfo) modifierInfo.get(i10)).getModifier();
            String name = modifier.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (StringsKt.m34864Q(name, "Painter", false, 2, null)) {
                try {
                    Field declaredField = modifier.getClass().getDeclaredField("painter");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(modifier);
                    if (obj instanceof Painter) {
                        return (Painter) obj;
                    }
                } catch (Throwable unused) {
                }
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final C7334o m31793c(LayoutNode layoutNode) {
        Intrinsics.checkNotNullParameter(layoutNode, "<this>");
        List modifierInfo = layoutNode.getModifierInfo();
        int size = modifierInfo.size();
        Color color = null;
        boolean z10 = false;
        for (int i10 = 0; i10 < size; i10++) {
            Modifier modifier = ((ModifierInfo) modifierInfo.get(i10)).getModifier();
            String name = modifier.getClass().getName();
            Intrinsics.m34619d(name);
            if (StringsKt.m34864Q(name, "Text", false, 2, null)) {
                try {
                    Field declaredField = modifier.getClass().getDeclaredField("color");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(modifier);
                    ColorProducer colorProducer = obj instanceof ColorProducer ? (ColorProducer) obj : null;
                    color = colorProducer != null ? Color.box-impl(colorProducer.invoke-0d7_KjU()) : null;
                } catch (Throwable unused) {
                }
            } else if (StringsKt.m34864Q(name, "Fill", false, 2, null)) {
                z10 = true;
            }
        }
        return new C7334o(color, z10, null);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m31794d(Painter painter) {
        Intrinsics.checkNotNullParameter(painter, "<this>");
        String name = painter.getClass().getName();
        Intrinsics.m34619d(name);
        return (StringsKt.m34864Q(name, "Vector", false, 2, null) || StringsKt.m34864Q(name, "Color", false, 2, null) || StringsKt.m34864Q(name, "Brush", false, 2, null)) ? false : true;
    }
}
