package p415i1;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i1.O */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6796O {

    /* JADX INFO: renamed from: a */
    private int f26977a;

    /* JADX INFO: renamed from: b */
    private EnumC6795N f26978b = EnumC6795N.SUCCESS;

    /* JADX INFO: renamed from: a */
    public final int m29713a() {
        return this.f26977a;
    }

    /* JADX INFO: renamed from: b */
    public final EnumC6795N m29714b() {
        return this.f26978b;
    }

    /* JADX INFO: renamed from: c */
    public final void m29715c(int i10) {
        this.f26977a = i10;
    }

    /* JADX INFO: renamed from: d */
    public final void m29716d(EnumC6795N enumC6795N) {
        Intrinsics.checkNotNullParameter(enumC6795N, "<set-?>");
        this.f26978b = enumC6795N;
    }
}
