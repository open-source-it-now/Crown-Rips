package com.facebook.react.views.scroll;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import com.facebook.react.AbstractC4683k;
import com.facebook.react.bridge.AssertionException;
import com.facebook.react.bridge.ReactSoftExceptionLogger;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.uimanager.C4801B;
import kotlin.jvm.internal.Intrinsics;
import p156N.C1622a;
import p168O.C1759i;

/* JADX INFO: renamed from: com.facebook.react.views.scroll.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4928l extends C1622a {

    /* JADX INFO: renamed from: d */
    private final String f19669d;

    public C4928l() {
        String simpleName = C4928l.class.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        this.f19669d = simpleName;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n */
    private final void m21556n(View view, AccessibilityEvent accessibilityEvent) {
        Object tag = view.getTag(AbstractC4683k.f18790b);
        Integer numValueOf = null;
        ReadableMap readableMap = tag instanceof ReadableMap ? (ReadableMap) tag : null;
        if (readableMap == null) {
            return;
        }
        accessibilityEvent.setItemCount(readableMap.getInt("itemCount"));
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        View childAt = viewGroup != null ? viewGroup.getChildAt(0) : null;
        ViewGroup viewGroup2 = childAt instanceof ViewGroup ? (ViewGroup) childAt : null;
        if (viewGroup2 == null) {
            return;
        }
        int childCount = viewGroup2.getChildCount();
        Integer numValueOf2 = null;
        for (int i10 = 0; i10 < childCount; i10++) {
            View childAt2 = viewGroup2.getChildAt(i10);
            if (!(view instanceof InterfaceC4924h)) {
                return;
            }
            Intrinsics.m34619d(childAt2);
            boolean zMo21412e = ((InterfaceC4924h) view).mo21412e(childAt2);
            Object tag2 = childAt2.getTag(AbstractC4683k.f18791c);
            Intrinsics.m34620e(tag2, "null cannot be cast to non-null type com.facebook.react.bridge.ReadableMap");
            ReadableMap readableMap2 = (ReadableMap) tag2;
            if (!(childAt2 instanceof ViewGroup)) {
                return;
            }
            ((ViewGroup) childAt2).getChildCount();
            if (zMo21412e) {
                if (numValueOf == null) {
                    numValueOf = Integer.valueOf(readableMap2.getInt("itemIndex"));
                }
                numValueOf2 = Integer.valueOf(readableMap2.getInt("itemIndex"));
            }
            if (numValueOf != null && numValueOf2 != null) {
                accessibilityEvent.setFromIndex(numValueOf.intValue());
                accessibilityEvent.setToIndex(numValueOf2.intValue());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: o */
    private final void m21557o(View view, C1759i c1759i) {
        C4801B.b bVarM20963c = C4801B.b.f19157a.m20963c(view);
        if (bVarM20963c != null) {
            C4801B.c cVar = C4801B.f19126u;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            cVar.m20978m(c1759i, bVarM20963c, context);
        }
        Object tag = view.getTag(AbstractC4683k.f18790b);
        ReadableMap readableMap = tag instanceof ReadableMap ? (ReadableMap) tag : null;
        if (readableMap != null) {
            c1759i.m6926r0(C1759i.f.m6959a(readableMap.getInt("rowCount"), readableMap.getInt("columnCount"), readableMap.getBoolean("hierarchical")));
        }
        if (view instanceof InterfaceC4924h) {
            c1759i.m6872K0(((InterfaceC4924h) view).getScrollEnabled());
        }
    }

    @Override // p156N.C1622a
    /* JADX INFO: renamed from: f */
    public void mo6222f(View host, AccessibilityEvent event) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(event, "event");
        super.mo6222f(host, event);
        if (host instanceof InterfaceC4924h) {
            m21556n(host, event);
            return;
        }
        ReactSoftExceptionLogger.logSoftException(this.f19669d, new AssertionException("ReactScrollViewAccessibilityDelegate should only be used with ReactAccessibleScrollView, not with class: " + host.getClass().getSimpleName()));
    }

    @Override // p156N.C1622a
    /* JADX INFO: renamed from: g */
    public void mo6223g(View host, C1759i info) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(info, "info");
        super.mo6223g(host, info);
        if (host instanceof InterfaceC4924h) {
            m21557o(host, info);
            return;
        }
        ReactSoftExceptionLogger.logSoftException(this.f19669d, new AssertionException("ReactScrollViewAccessibilityDelegate should only be used with ReactAccessibleScrollView, not with class: " + host.getClass().getSimpleName()));
    }
}
