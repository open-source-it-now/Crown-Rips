package io.sentry.android.replay.util;

import androidx.compose.ui.text.TextLayoutResult;
import kotlin.jvm.internal.Intrinsics;
import p636z8.AbstractC9503a;

/* JADX INFO: renamed from: io.sentry.android.replay.util.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7321b implements InterfaceC7335p {

    /* JADX INFO: renamed from: c */
    public static final int f28831c = TextLayoutResult.$stable;

    /* JADX INFO: renamed from: a */
    private final TextLayoutResult f28832a;

    /* JADX INFO: renamed from: b */
    private final boolean f28833b;

    public C7321b(TextLayoutResult layout, boolean z10) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        this.f28832a = layout;
        this.f28833b = z10;
    }

    @Override // io.sentry.android.replay.util.InterfaceC7335p
    /* JADX INFO: renamed from: a */
    public int mo31773a(int i10) {
        return AbstractC9503a.m40371c(this.f28832a.getLineTop(i10));
    }

    @Override // io.sentry.android.replay.util.InterfaceC7335p
    /* JADX INFO: renamed from: b */
    public float mo31774b(int i10, int i11) {
        float horizontalPosition = this.f28832a.getHorizontalPosition(i11, true);
        return (this.f28833b || mo31777e() != 1) ? horizontalPosition : horizontalPosition - this.f28832a.getLineLeft(i10);
    }

    @Override // io.sentry.android.replay.util.InterfaceC7335p
    /* JADX INFO: renamed from: c */
    public int mo31775c(int i10) {
        return AbstractC9503a.m40371c(this.f28832a.getLineBottom(i10));
    }

    @Override // io.sentry.android.replay.util.InterfaceC7335p
    /* JADX INFO: renamed from: d */
    public int mo31776d(int i10) {
        return this.f28832a.getLineStart(i10);
    }

    @Override // io.sentry.android.replay.util.InterfaceC7335p
    /* JADX INFO: renamed from: e */
    public int mo31777e() {
        return this.f28832a.getLineCount();
    }

    @Override // io.sentry.android.replay.util.InterfaceC7335p
    /* JADX INFO: renamed from: f */
    public Integer mo31778f() {
        return null;
    }

    @Override // io.sentry.android.replay.util.InterfaceC7335p
    /* JADX INFO: renamed from: g */
    public int mo31779g(int i10) {
        return this.f28832a.getLineEnd(i10, true);
    }

    @Override // io.sentry.android.replay.util.InterfaceC7335p
    /* JADX INFO: renamed from: h */
    public int mo31780h(int i10) {
        return this.f28832a.isLineEllipsized(i10) ? 1 : 0;
    }
}
