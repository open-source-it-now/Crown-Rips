package com.facebook.react.views.text;

import android.graphics.Rect;
import android.os.Bundle;
import android.text.Layout;
import android.text.Spanned;
import android.text.style.ClickableSpan;
import android.view.View;
import android.widget.TextView;
import com.facebook.react.AbstractC4683k;
import com.facebook.react.AbstractC4774n;
import com.facebook.react.uimanager.C4801B;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p156N.AbstractC1618W;
import p168O.C1759i;
import p168O.C1760j;
import p485n8.AbstractC8343a;
import p493o4.C8453g;

/* JADX INFO: renamed from: com.facebook.react.views.text.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4961g extends C4801B {

    /* JADX INFO: renamed from: z */
    public static final b f19791z = new b(null);

    /* JADX INFO: renamed from: y */
    private a f19792y;

    /* JADX INFO: renamed from: com.facebook.react.views.text.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final List f19793a;

        /* JADX INFO: renamed from: com.facebook.react.views.text.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9582a {

            /* JADX INFO: renamed from: a */
            private String f19794a;

            /* JADX INFO: renamed from: b */
            private int f19795b;

            /* JADX INFO: renamed from: c */
            private int f19796c;

            /* JADX INFO: renamed from: d */
            private int f19797d;

            /* JADX INFO: renamed from: a */
            public final String m21692a() {
                return this.f19794a;
            }

            /* JADX INFO: renamed from: b */
            public final int m21693b() {
                return this.f19796c;
            }

            /* JADX INFO: renamed from: c */
            public final int m21694c() {
                return this.f19797d;
            }

            /* JADX INFO: renamed from: d */
            public final int m21695d() {
                return this.f19795b;
            }

            /* JADX INFO: renamed from: e */
            public final void m21696e(String str) {
                this.f19794a = str;
            }

            /* JADX INFO: renamed from: f */
            public final void m21697f(int i10) {
                this.f19796c = i10;
            }

            /* JADX INFO: renamed from: g */
            public final void m21698g(int i10) {
                this.f19797d = i10;
            }

            /* JADX INFO: renamed from: h */
            public final void m21699h(int i10) {
                this.f19795b = i10;
            }
        }

        /* JADX INFO: renamed from: com.facebook.react.views.text.g$a$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class b implements Comparator {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ Spanned f19798a;

            public b(Spanned spanned) {
                this.f19798a = spanned;
            }

            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AbstractC8343a.m35919a(Integer.valueOf(this.f19798a.getSpanStart((ClickableSpan) obj)), Integer.valueOf(this.f19798a.getSpanStart((ClickableSpan) obj2)));
            }
        }

        public a(Spanned text) {
            Intrinsics.checkNotNullParameter(text, "text");
            ArrayList arrayList = new ArrayList();
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) text.getSpans(0, text.length(), ClickableSpan.class);
            Intrinsics.m34619d(clickableSpanArr);
            if (!AbstractC4962h.m21703b(text, clickableSpanArr)) {
                if (clickableSpanArr.length > 1) {
                    AbstractC7967j.m34427w(clickableSpanArr, new b(text));
                }
                int length = clickableSpanArr.length;
                for (int i10 = 0; i10 < length; i10++) {
                    ClickableSpan clickableSpan = clickableSpanArr[i10];
                    int spanStart = text.getSpanStart(clickableSpan);
                    int spanEnd = text.getSpanEnd(clickableSpan);
                    if (spanStart != spanEnd && spanStart >= 0 && spanEnd >= 0 && spanStart <= text.length() && spanEnd <= text.length()) {
                        C9582a c9582a = new C9582a();
                        c9582a.m21696e(text.subSequence(spanStart, spanEnd).toString());
                        c9582a.m21699h(spanStart);
                        c9582a.m21697f(spanEnd);
                        c9582a.m21698g(i10);
                        arrayList.add(c9582a);
                    }
                }
            }
            this.f19793a = arrayList;
        }

        /* JADX INFO: renamed from: a */
        public final C9582a m21689a(int i10) {
            for (C9582a c9582a : this.f19793a) {
                if (c9582a.m21694c() == i10) {
                    return c9582a;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: b */
        public final C9582a m21690b(int i10, int i11) {
            for (C9582a c9582a : this.f19793a) {
                if (c9582a.m21695d() == i10 && c9582a.m21693b() == i11) {
                    return c9582a;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: c */
        public final int m21691c() {
            return this.f19793a.size();
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.views.text.g$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final void m21700a(View view, boolean z10, int i10) {
            Intrinsics.checkNotNullParameter(view, "view");
            AbstractC1618W.m6104i0(view, new C4961g(view, z10, i10));
        }

        /* JADX INFO: renamed from: b */
        public final void m21701b(View view, boolean z10, int i10) {
            Intrinsics.checkNotNullParameter(view, "view");
            if (AbstractC1618W.m6071K(view)) {
                return;
            }
            if (view.getTag(AbstractC4683k.f18796h) == null && view.getTag(AbstractC4683k.f18797i) == null && view.getTag(AbstractC4683k.f18789a) == null && view.getTag(AbstractC4683k.f18813y) == null && view.getTag(AbstractC4683k.f18791c) == null && view.getTag(AbstractC4683k.f18794f) == null && view.getTag(AbstractC4683k.f18783E) == null) {
                return;
            }
            AbstractC1618W.m6104i0(view, new C4961g(view, z10, i10));
        }

        private b() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4961g(View view, boolean z10, int i10) {
        super(view, z10, i10);
        Intrinsics.checkNotNullParameter(view, "view");
        this.f19792y = (a) m20956W().getTag(AbstractC4683k.f18794f);
    }

    /* JADX INFO: renamed from: a0 */
    private final Rect m21685a0(a.C9582a c9582a) {
        if (!(m20956W() instanceof TextView) && !(m20956W() instanceof PreparedLayoutTextView)) {
            return new Rect(0, 0, m20956W().getWidth(), m20956W().getHeight());
        }
        Layout layoutM21686c0 = m21686c0();
        if (layoutM21686c0 == null) {
            return new Rect(0, 0, m20956W().getWidth(), m20956W().getHeight());
        }
        int iM21695d = c9582a.m21695d();
        int iM21693b = c9582a.m21693b();
        int lineForOffset = layoutM21686c0.getLineForOffset(iM21695d);
        int lineEnd = layoutM21686c0.getLineEnd(lineForOffset);
        int lineForOffset2 = layoutM21686c0.getLineForOffset(iM21693b);
        int lineEnd2 = layoutM21686c0.getLineEnd(lineForOffset2);
        if (iM21695d > lineEnd || iM21693b > lineEnd2) {
            return null;
        }
        Rect rect = new Rect();
        double primaryHorizontal = layoutM21686c0.getPrimaryHorizontal(iM21695d);
        boolean z10 = lineForOffset != lineForOffset2;
        layoutM21686c0.getLineBounds(lineForOffset, rect);
        int scrollY = m20956W().getScrollY() + m20956W().getPaddingTop();
        rect.top += scrollY;
        rect.bottom += scrollY;
        rect.left = (int) (((double) rect.left) + ((primaryHorizontal + ((double) m20956W().getPaddingLeft())) - ((double) m20956W().getScrollX())));
        if (z10) {
            return new Rect(rect.left, rect.top, rect.right, rect.bottom);
        }
        return new Rect(rect.left, rect.top, (int) layoutM21686c0.getPrimaryHorizontal(iM21693b), rect.bottom);
    }

    /* JADX INFO: renamed from: c0 */
    private final Layout m21686c0() {
        if (m20956W() instanceof PreparedLayoutTextView) {
            View viewM20956W = m20956W();
            Intrinsics.m34620e(viewM20956W, "null cannot be cast to non-null type com.facebook.react.views.text.PreparedLayoutTextView");
            PreparedLayout preparedLayout = ((PreparedLayoutTextView) viewM20956W).getPreparedLayout();
            if (preparedLayout != null) {
                return preparedLayout.getLayout();
            }
            return null;
        }
        if (m20956W() instanceof C4960f) {
            View viewM20956W2 = m20956W();
            Intrinsics.m34620e(viewM20956W2, "null cannot be cast to non-null type com.facebook.react.views.text.ReactTextView");
            if (((C4960f) viewM20956W2).getPreparedLayout() != null) {
                View viewM20956W3 = m20956W();
                Intrinsics.m34620e(viewM20956W3, "null cannot be cast to non-null type com.facebook.react.views.text.ReactTextView");
                PreparedLayout preparedLayout2 = ((C4960f) viewM20956W3).getPreparedLayout();
                if (preparedLayout2 != null) {
                    return preparedLayout2.getLayout();
                }
                return null;
            }
        }
        if (!(m20956W() instanceof TextView)) {
            return null;
        }
        View viewM20956W4 = m20956W();
        Intrinsics.m34620e(viewM20956W4, "null cannot be cast to non-null type android.widget.TextView");
        return ((TextView) viewM20956W4).getLayout();
    }

    /* JADX INFO: renamed from: d0 */
    private final Spanned m21687d0() {
        Layout layout;
        Layout layout2;
        View viewM20956W = m20956W();
        if (viewM20956W instanceof PreparedLayoutTextView) {
            PreparedLayout preparedLayout = ((PreparedLayoutTextView) viewM20956W).getPreparedLayout();
            CharSequence text = (preparedLayout == null || (layout2 = preparedLayout.getLayout()) == null) ? null : layout2.getText();
            if (text instanceof Spanned) {
                return (Spanned) text;
            }
            return null;
        }
        if (viewM20956W instanceof C4960f) {
            C4960f c4960f = (C4960f) viewM20956W;
            if (c4960f.getPreparedLayout() != null) {
                PreparedLayout preparedLayout2 = c4960f.getPreparedLayout();
                CharSequence text2 = (preparedLayout2 == null || (layout = preparedLayout2.getLayout()) == null) ? null : layout.getText();
                if (text2 instanceof Spanned) {
                    return (Spanned) text2;
                }
                return null;
            }
        }
        if (viewM20956W instanceof TextView) {
            CharSequence text3 = ((TextView) viewM20956W).getText();
            if (text3 instanceof Spanned) {
                return (Spanned) text3;
            }
        }
        return null;
    }

    @Override // com.facebook.react.uimanager.C4801B, p216S.AbstractC2236a
    /* JADX INFO: renamed from: B */
    protected int mo8602B(float f10, float f11) {
        Spanned spannedM21687d0;
        a.C9582a c9582aM21690b;
        a aVar = this.f19792y;
        if (aVar != null && aVar.m21691c() != 0 && ((m20956W() instanceof TextView) || (m20956W() instanceof PreparedLayoutTextView))) {
            float paddingLeft = f10 - m20956W().getPaddingLeft();
            float paddingTop = f11 - m20956W().getPaddingTop();
            float scrollX = paddingLeft + m20956W().getScrollX();
            float scrollY = paddingTop + m20956W().getScrollY();
            Layout layoutM21686c0 = m21686c0();
            if (layoutM21686c0 == null) {
                return Integer.MIN_VALUE;
            }
            int offsetForHorizontal = layoutM21686c0.getOffsetForHorizontal(layoutM21686c0.getLineForVertical((int) scrollY), scrollX);
            ClickableSpan clickableSpan = (ClickableSpan) m21688b0(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
            if (clickableSpan != null && (spannedM21687d0 = m21687d0()) != null && (c9582aM21690b = aVar.m21690b(spannedM21687d0.getSpanStart(clickableSpan), spannedM21687d0.getSpanEnd(clickableSpan))) != null) {
                return c9582aM21690b.m21694c();
            }
        }
        return Integer.MIN_VALUE;
    }

    @Override // com.facebook.react.uimanager.C4801B, p216S.AbstractC2236a
    /* JADX INFO: renamed from: C */
    protected void mo8603C(List virtualViewIds) {
        Intrinsics.checkNotNullParameter(virtualViewIds, "virtualViewIds");
        a aVar = this.f19792y;
        if (aVar == null) {
            return;
        }
        int iM21691c = aVar.m21691c();
        for (int i10 = 0; i10 < iM21691c; i10++) {
            virtualViewIds.add(Integer.valueOf(i10));
        }
    }

    @Override // com.facebook.react.uimanager.C4801B, p216S.AbstractC2236a
    /* JADX INFO: renamed from: J */
    protected boolean mo8606J(int i10, int i11, Bundle bundle) {
        a.C9582a c9582aM21689a;
        ClickableSpan clickableSpan;
        a aVar = this.f19792y;
        if (aVar == null || aVar == null || (c9582aM21689a = aVar.m21689a(i10)) == null || (clickableSpan = (ClickableSpan) m21688b0(c9582aM21689a.m21695d(), c9582aM21689a.m21693b(), ClickableSpan.class)) == null || i11 != 16) {
            return false;
        }
        clickableSpan.onClick(m20956W());
        return true;
    }

    @Override // com.facebook.react.uimanager.C4801B, p216S.AbstractC2236a
    /* JADX INFO: renamed from: N */
    protected void mo8610N(int i10, C1759i node) {
        Intrinsics.checkNotNullParameter(node, "node");
        a aVar = this.f19792y;
        if (aVar == null) {
            node.m6930t0("");
            node.m6916l0(new Rect(0, 0, 1, 1));
            return;
        }
        a.C9582a c9582aM21689a = aVar.m21689a(i10);
        if (c9582aM21689a == null) {
            node.m6930t0("");
            node.m6916l0(new Rect(0, 0, 1, 1));
            return;
        }
        Rect rectM21685a0 = m21685a0(c9582aM21689a);
        if (rectM21685a0 == null) {
            node.m6930t0("");
            node.m6916l0(new Rect(0, 0, 1, 1));
            return;
        }
        node.m6930t0(c9582aM21689a.m21692a());
        node.m6899a(16);
        node.m6916l0(rectM21685a0);
        node.m6925q0(true);
        node.m6869I0(m20956W().getResources().getString(AbstractC4774n.f18980F));
        node.m6923p0(C4801B.b.f19157a.m20964d(C4801B.b.BUTTON));
    }

    @Override // p216S.AbstractC2236a
    /* JADX INFO: renamed from: O */
    protected void mo8611O(int i10, boolean z10) {
        a.C9582a c9582aM21689a;
        ClickableSpan clickableSpan;
        a aVar = this.f19792y;
        if (aVar == null || aVar == null || (c9582aM21689a = aVar.m21689a(i10)) == null || (clickableSpan = (ClickableSpan) m21688b0(c9582aM21689a.m21695d(), c9582aM21689a.m21693b(), ClickableSpan.class)) == null) {
            return;
        }
        if ((clickableSpan instanceof C8453g) && (m20956W() instanceof TextView)) {
            C8453g c8453g = (C8453g) clickableSpan;
            c8453g.m36614b(z10);
            View viewM20956W = m20956W();
            Intrinsics.m34620e(viewM20956W, "null cannot be cast to non-null type android.widget.TextView");
            c8453g.m36613a(((TextView) viewM20956W).getHighlightColor());
            m20956W().invalidate();
            return;
        }
        if (m20956W() instanceof PreparedLayoutTextView) {
            if (z10) {
                View viewM20956W2 = m20956W();
                Intrinsics.m34620e(viewM20956W2, "null cannot be cast to non-null type com.facebook.react.views.text.PreparedLayoutTextView");
                ((PreparedLayoutTextView) viewM20956W2).m21654f(c9582aM21689a.m21695d(), c9582aM21689a.m21693b());
            } else {
                View viewM20956W3 = m20956W();
                Intrinsics.m34620e(viewM20956W3, "null cannot be cast to non-null type com.facebook.react.views.text.PreparedLayoutTextView");
                ((PreparedLayoutTextView) viewM20956W3).m21652a();
            }
        }
    }

    @Override // com.facebook.react.uimanager.C4801B, p216S.AbstractC2236a, p156N.C1622a
    /* JADX INFO: renamed from: b */
    public C1760j mo6220b(View host) {
        Intrinsics.checkNotNullParameter(host, "host");
        if (this.f19792y != null) {
            return m20957Z(host);
        }
        return null;
    }

    /* JADX INFO: renamed from: b0 */
    protected final Object m21688b0(int i10, int i11, Class cls) {
        Spanned spannedM21687d0 = m21687d0();
        if (spannedM21687d0 == null) {
            return null;
        }
        Object[] spans = spannedM21687d0.getSpans(i10, i11, cls);
        Intrinsics.m34619d(spans);
        if (spans.length == 0) {
            return null;
        }
        return spans[0];
    }

    @Override // com.facebook.react.uimanager.C4801B, p216S.AbstractC2236a, p156N.C1622a
    /* JADX INFO: renamed from: g */
    public void mo6223g(View host, C1759i info) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(info, "info");
        super.mo6223g(host, info);
        if (host instanceof PreparedLayoutTextView) {
            info.m6884Q0(((PreparedLayoutTextView) host).getText());
        }
    }
}
