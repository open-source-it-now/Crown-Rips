package p260V7;

import kotlin.Function;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InterfaceC8026h;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: V7.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class C2706i implements InterfaceC2700c, InterfaceC8026h {

    /* JADX INFO: renamed from: a */
    private final /* synthetic */ Function1 f9570a;

    C2706i(Function1 function) {
        Intrinsics.checkNotNullParameter(function, "function");
        this.f9570a = function;
    }

    @Override // kotlin.jvm.internal.InterfaceC8026h
    /* JADX INFO: renamed from: a */
    public final Function mo10508a() {
        return this.f9570a;
    }

    @Override // p260V7.InterfaceC2700c
    /* JADX INFO: renamed from: b */
    public final /* synthetic */ void mo10457b(double d10) {
        this.f9570a.invoke(Double.valueOf(d10));
    }

    @Override // p260V7.InterfaceC2700c
    /* JADX INFO: renamed from: c */
    public void mo10458c(long j10, long j11) {
        InterfaceC2700c.a.m10459a(this, j10, j11);
    }

    public final boolean equals(Object obj) {
        if ((obj instanceof InterfaceC2700c) && (obj instanceof InterfaceC8026h)) {
            return Intrinsics.m34617b(mo10508a(), ((InterfaceC8026h) obj).mo10508a());
        }
        return false;
    }

    public final int hashCode() {
        return mo10508a().hashCode();
    }
}
