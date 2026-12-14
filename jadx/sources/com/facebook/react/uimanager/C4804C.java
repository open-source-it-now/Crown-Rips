package com.facebook.react.uimanager;

import android.view.View;
import android.view.ViewGroup;
import com.facebook.react.AbstractC4683k;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.react.uimanager.C */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4804C {

    /* JADX INFO: renamed from: a */
    public static final C4804C f19249a = new C4804C();

    private C4804C() {
    }

    /* JADX INFO: renamed from: b */
    public static final void m20986b(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Boolean bool = (Boolean) view.getTag(AbstractC4683k.f18811w);
        if (bool != null) {
            view.setFocusable(bool.booleanValue());
        }
        if (((View) view.getTag(AbstractC4683k.f18795g)) != null) {
            view.setTag(AbstractC4683k.f18795g, null);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                m20986b(childAt);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static final void m20987d(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Boolean bool = (Boolean) view.getTag(AbstractC4683k.f18811w);
        if (bool != null) {
            view.setFocusable(bool.booleanValue());
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                m20987d(childAt);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m20988a(View view, View parent, List axOrderList, View[] result) {
        int iN0;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(axOrderList, "axOrderList");
        Intrinsics.checkNotNullParameter(result, "result");
        Object tag = view.getTag(AbstractC4683k.f18788J);
        view.setTag(AbstractC4683k.f18795g, parent);
        if (CollectionsKt.m34271Y(axOrderList, tag) && (iN0 = CollectionsKt.m34292n0(axOrderList, tag)) != -1) {
            result[iN0] = view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                m20988a(childAt, parent, axOrderList, result);
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public final void m20989c(View view, List axOrderList) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(axOrderList, "axOrderList");
        if (!CollectionsKt.m34271Y(axOrderList, view.getTag(AbstractC4683k.f18788J))) {
            if (view.getTag(AbstractC4683k.f18811w) == null) {
                view.setTag(AbstractC4683k.f18811w, Boolean.valueOf(view.isFocusable()));
            }
            view.setFocusable(false);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i10 = 0; i10 < childCount; i10++) {
                View childAt = viewGroup.getChildAt(i10);
                Intrinsics.checkNotNullExpressionValue(childAt, "getChildAt(...)");
                m20989c(childAt, axOrderList);
            }
        }
    }
}
