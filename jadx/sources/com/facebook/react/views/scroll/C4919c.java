package com.facebook.react.views.scroll;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: com.facebook.react.views.scroll.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C4919c {

    /* JADX INFO: renamed from: a */
    private C4918b f19500a;

    /* JADX INFO: renamed from: b */
    private InterfaceC4934r f19501b;

    /* JADX INFO: renamed from: c */
    private int f19502c;

    /* JADX INFO: renamed from: d */
    private int f19503d;

    /* JADX INFO: renamed from: e */
    private C4919c f19504e;

    /* JADX INFO: renamed from: f */
    private C4919c f19505f;

    public C4919c(C4918b interval, InterfaceC4934r virtualView, int i10, int i11, C4919c c4919c, C4919c c4919c2) {
        Intrinsics.checkNotNullParameter(interval, "interval");
        Intrinsics.checkNotNullParameter(virtualView, "virtualView");
        this.f19500a = interval;
        this.f19501b = virtualView;
        this.f19502c = i10;
        this.f19503d = i11;
        this.f19504e = c4919c;
        this.f19505f = c4919c2;
    }

    /* JADX INFO: renamed from: a */
    public final int m21364a() {
        return this.f19503d;
    }

    /* JADX INFO: renamed from: b */
    public final C4918b m21365b() {
        return this.f19500a;
    }

    /* JADX INFO: renamed from: c */
    public final C4919c m21366c() {
        return this.f19504e;
    }

    /* JADX INFO: renamed from: d */
    public final int m21367d() {
        return this.f19502c;
    }

    /* JADX INFO: renamed from: e */
    public final C4919c m21368e() {
        return this.f19505f;
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC4934r m21369f() {
        return this.f19501b;
    }

    /* JADX INFO: renamed from: g */
    public final void m21370g(int i10) {
        this.f19503d = i10;
    }

    /* JADX INFO: renamed from: h */
    public final void m21371h(C4918b c4918b) {
        Intrinsics.checkNotNullParameter(c4918b, "<set-?>");
        this.f19500a = c4918b;
    }

    /* JADX INFO: renamed from: i */
    public final void m21372i(C4919c c4919c) {
        this.f19504e = c4919c;
    }

    /* JADX INFO: renamed from: j */
    public final void m21373j(int i10) {
        this.f19502c = i10;
    }

    /* JADX INFO: renamed from: k */
    public final void m21374k(C4919c c4919c) {
        this.f19505f = c4919c;
    }

    /* JADX INFO: renamed from: l */
    public final void m21375l(InterfaceC4934r interfaceC4934r) {
        Intrinsics.checkNotNullParameter(interfaceC4934r, "<set-?>");
        this.f19501b = interfaceC4934r;
    }

    public /* synthetic */ C4919c(C4918b c4918b, InterfaceC4934r interfaceC4934r, int i10, int i11, C4919c c4919c, C4919c c4919c2, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(c4918b, interfaceC4934r, (i12 & 4) != 0 ? c4918b.m21360a() : i10, (i12 & 8) != 0 ? 1 : i11, (i12 & 16) != 0 ? null : c4919c, (i12 & 32) != 0 ? null : c4919c2);
    }
}
