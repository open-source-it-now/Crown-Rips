package p252V;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p240U.C2423d;
import p240U.InterfaceC2424e;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: V.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2616b implements InterfaceC2424e {

    /* JADX INFO: renamed from: a */
    private final Function1 f9261a;

    public C2616b(Function1 produceNewData) {
        Intrinsics.checkNotNullParameter(produceNewData, "produceNewData");
        this.f9261a = produceNewData;
    }

    @Override // p240U.InterfaceC2424e
    /* JADX INFO: renamed from: a */
    public Object mo9380a(C2423d c2423d, InterfaceC8486c interfaceC8486c) {
        return this.f9261a.invoke(c2423d);
    }
}
