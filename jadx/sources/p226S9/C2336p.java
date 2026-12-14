package p226S9;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: S9.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C2336p extends AbstractC2321a {

    /* JADX INFO: renamed from: a */
    private final Function2 f8021a;

    public C2336p(Function2 function2) {
        this.f8021a = function2;
    }

    @Override // p226S9.AbstractC2321a
    /* JADX INFO: renamed from: e */
    public Object mo9104e(InterfaceC2323c interfaceC2323c, InterfaceC8486c interfaceC8486c) {
        Object objInvoke = this.f8021a.invoke(interfaceC2323c, interfaceC8486c);
        return objInvoke == AbstractC8638b.m37196e() ? objInvoke : Unit.f30640a;
    }
}
