package p405h4;

import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: h4.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6732w {

    /* JADX INFO: renamed from: a */
    private Integer f26668a;

    /* JADX INFO: renamed from: b */
    private final Float f26669b;

    public C6732w(Integer num, Float f10) {
        this.f26668a = num;
        this.f26669b = f10;
    }

    /* JADX INFO: renamed from: a */
    public final Integer m29541a() {
        return this.f26668a;
    }

    /* JADX INFO: renamed from: b */
    public final Float m29542b() {
        return this.f26669b;
    }

    /* JADX INFO: renamed from: c */
    public final void m29543c(Integer num) {
        this.f26668a = num;
    }

    public /* synthetic */ C6732w(Integer num, Float f10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : num, (i10 & 2) != 0 ? null : f10);
    }
}
