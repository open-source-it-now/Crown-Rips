package io.sentry.android.replay.util;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.InsetDrawable;
import android.graphics.drawable.VectorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.TextView;
import io.sentry.C7725w3;
import io.sentry.android.replay.viewhierarchy.AbstractC7342b;
import io.sentry.android.replay.viewhierarchy.C7341a;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: io.sentry.android.replay.util.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7336q {
    /* JADX INFO: renamed from: a */
    public static final void m31803a(View view, ViewTreeObserver.OnDrawListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (view == null || view.getViewTreeObserver() == null || !view.getViewTreeObserver().isAlive()) {
            return;
        }
        try {
            view.getViewTreeObserver().addOnDrawListener(listener);
        } catch (IllegalStateException unused) {
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m31804b(View view, ViewTreeObserver.OnPreDrawListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (view == null || view.getViewTreeObserver() == null || !view.getViewTreeObserver().isAlive()) {
            return;
        }
        try {
            view.getViewTreeObserver().addOnPreDrawListener(listener);
        } catch (IllegalStateException unused) {
        }
    }

    /* JADX INFO: renamed from: c */
    public static final int m31805c(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        try {
            return textView.getTotalPaddingTop();
        } catch (NullPointerException unused) {
            return textView.getExtendedPaddingTop();
        }
    }

    /* JADX INFO: renamed from: d */
    public static final List m31806d(InterfaceC7335p interfaceC7335p, Rect globalRect, int i10, int i11) {
        Intrinsics.checkNotNullParameter(globalRect, "globalRect");
        if (interfaceC7335p == null) {
            return CollectionsKt.m34519e(globalRect);
        }
        ArrayList arrayList = new ArrayList();
        int iMo31777e = interfaceC7335p.mo31777e();
        for (int i12 = 0; i12 < iMo31777e; i12++) {
            int iMo31774b = (int) interfaceC7335p.mo31774b(i12, interfaceC7335p.mo31776d(i12));
            int iMo31780h = interfaceC7335p.mo31780h(i12);
            int iMo31779g = interfaceC7335p.mo31779g(i12);
            int iMo31774b2 = (int) interfaceC7335p.mo31774b(i12, (iMo31779g - iMo31780h) + (iMo31780h > 0 ? 1 : 0));
            if (iMo31774b2 == 0 && iMo31779g > 0) {
                iMo31774b2 = ((int) interfaceC7335p.mo31774b(i12, iMo31779g - 1)) + 1;
            }
            int iMo31773a = interfaceC7335p.mo31773a(i12);
            int iMo31775c = interfaceC7335p.mo31775c(i12);
            Rect rect = new Rect();
            int i13 = globalRect.left + i10 + iMo31774b;
            rect.left = i13;
            rect.right = i13 + (iMo31774b2 - iMo31774b);
            int i14 = globalRect.top + i11 + iMo31773a;
            rect.top = i14;
            rect.bottom = i14 + (iMo31775c - iMo31773a);
            arrayList.add(rect);
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public static final boolean m31807e(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return view.getWidth() > 0 && view.getHeight() > 0;
    }

    /* JADX INFO: renamed from: f */
    public static final boolean m31808f(Drawable drawable) {
        if (drawable instanceof InsetDrawable ? true : drawable instanceof ColorDrawable ? true : drawable instanceof VectorDrawable ? true : drawable instanceof GradientDrawable) {
            return false;
        }
        if (!(drawable instanceof BitmapDrawable)) {
            return true;
        }
        Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
        return bitmap != null && !bitmap.isRecycled() && bitmap.getHeight() > 10 && bitmap.getWidth() > 10;
    }

    /* JADX INFO: renamed from: g */
    public static final Pair m31809g(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (!view.isAttachedToWindow()) {
            return AbstractC8213r.m35247a(Boolean.FALSE, null);
        }
        if (view.getWindowVisibility() != 0) {
            return AbstractC8213r.m35247a(Boolean.FALSE, null);
        }
        Object parent = view;
        while (parent instanceof View) {
            float transitionAlpha = ((View) parent).getTransitionAlpha();
            View view2 = (View) parent;
            if (view2.getAlpha() <= 0.0f || transitionAlpha <= 0.0f || view2.getVisibility() != 0) {
                return AbstractC8213r.m35247a(Boolean.FALSE, null);
            }
            parent = view2.getParent();
        }
        Rect rect = new Rect();
        return AbstractC8213r.m35247a(Boolean.valueOf(view.getGlobalVisibleRect(rect, new Point())), rect);
    }

    /* JADX INFO: renamed from: h */
    public static final void m31810h(View view, ViewTreeObserver.OnDrawListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (view == null || view.getViewTreeObserver() == null || !view.getViewTreeObserver().isAlive()) {
            return;
        }
        try {
            view.getViewTreeObserver().removeOnDrawListener(listener);
        } catch (IllegalStateException unused) {
        }
    }

    /* JADX INFO: renamed from: i */
    public static final void m31811i(View view, ViewTreeObserver.OnPreDrawListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (view == null || view.getViewTreeObserver() == null || !view.getViewTreeObserver().isAlive()) {
            return;
        }
        try {
            view.getViewTreeObserver().removeOnPreDrawListener(listener);
        } catch (IllegalStateException unused) {
        }
    }

    /* JADX INFO: renamed from: j */
    public static final int m31812j(int i10) {
        return i10 | (-16777216);
    }

    /* JADX INFO: renamed from: k */
    public static final void m31813k(View view, AbstractC7342b parentNode, C7725w3 options) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(parentNode, "parentNode");
        Intrinsics.checkNotNullParameter(options, "options");
        if ((view instanceof ViewGroup) && !C7341a.f28888a.m31849b(view, parentNode, options)) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() == 0) {
                return;
            }
            ArrayList arrayList = new ArrayList(viewGroup.getChildCount());
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                if (childAt != null) {
                    AbstractC7342b abstractC7342bM31863a = AbstractC7342b.f28894m.m31863a(childAt, parentNode, viewGroup.indexOfChild(childAt), options);
                    arrayList.add(abstractC7342bM31863a);
                    m31813k(childAt, abstractC7342bM31863a, options);
                }
            }
            parentNode.m31856f(arrayList);
        }
    }
}
