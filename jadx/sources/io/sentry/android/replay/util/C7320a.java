package io.sentry.android.replay.util;

import android.text.Layout;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.sentry.android.replay.util.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7320a implements InterfaceC7335p {

    /* JADX INFO: renamed from: a */
    private final Layout f28830a;

    public C7320a(Layout layout) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        this.f28830a = layout;
    }

    @Override // io.sentry.android.replay.util.InterfaceC7335p
    /* JADX INFO: renamed from: a */
    public int mo31773a(int i10) {
        return this.f28830a.getLineTop(i10);
    }

    @Override // io.sentry.android.replay.util.InterfaceC7335p
    /* JADX INFO: renamed from: b */
    public float mo31774b(int i10, int i11) {
        return this.f28830a.getPrimaryHorizontal(i11);
    }

    @Override // io.sentry.android.replay.util.InterfaceC7335p
    /* JADX INFO: renamed from: c */
    public int mo31775c(int i10) {
        return this.f28830a.getLineBottom(i10);
    }

    @Override // io.sentry.android.replay.util.InterfaceC7335p
    /* JADX INFO: renamed from: d */
    public int mo31776d(int i10) {
        return this.f28830a.getLineStart(i10);
    }

    @Override // io.sentry.android.replay.util.InterfaceC7335p
    /* JADX INFO: renamed from: e */
    public int mo31777e() {
        return this.f28830a.getLineCount();
    }

    @Override // io.sentry.android.replay.util.InterfaceC7335p
    /* JADX INFO: renamed from: f */
    public Integer mo31778f() {
        int i10;
        if (!(this.f28830a.getText() instanceof Spanned)) {
            return null;
        }
        CharSequence text = this.f28830a.getText();
        Intrinsics.m34620e(text, "null cannot be cast to non-null type android.text.Spanned");
        ForegroundColorSpan[] foregroundColorSpanArr = (ForegroundColorSpan[]) ((Spanned) text).getSpans(0, this.f28830a.getText().length(), ForegroundColorSpan.class);
        Intrinsics.m34619d(foregroundColorSpanArr);
        int i11 = Integer.MIN_VALUE;
        Integer numValueOf = null;
        for (ForegroundColorSpan foregroundColorSpan : foregroundColorSpanArr) {
            CharSequence text2 = this.f28830a.getText();
            Intrinsics.m34620e(text2, "null cannot be cast to non-null type android.text.Spanned");
            int spanStart = ((Spanned) text2).getSpanStart(foregroundColorSpan);
            CharSequence text3 = this.f28830a.getText();
            Intrinsics.m34620e(text3, "null cannot be cast to non-null type android.text.Spanned");
            int spanEnd = ((Spanned) text3).getSpanEnd(foregroundColorSpan);
            if (spanStart != -1 && spanEnd != -1 && (i10 = spanEnd - spanStart) > i11) {
                numValueOf = Integer.valueOf(foregroundColorSpan.getForegroundColor());
                i11 = i10;
            }
        }
        if (numValueOf != null) {
            return Integer.valueOf(AbstractC7336q.m31812j(numValueOf.intValue()));
        }
        return null;
    }

    @Override // io.sentry.android.replay.util.InterfaceC7335p
    /* JADX INFO: renamed from: g */
    public int mo31779g(int i10) {
        return this.f28830a.getLineVisibleEnd(i10);
    }

    @Override // io.sentry.android.replay.util.InterfaceC7335p
    /* JADX INFO: renamed from: h */
    public int mo31780h(int i10) {
        return this.f28830a.getEllipsisCount(i10);
    }
}
