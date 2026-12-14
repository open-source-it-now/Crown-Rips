package p238T9;

import kotlin.Unit;
import p214R9.InterfaceC2224v;
import p226S9.InterfaceC2323c;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: T9.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2399s implements InterfaceC2323c {

    /* JADX INFO: renamed from: a */
    private final InterfaceC2224v f8219a;

    public C2399s(InterfaceC2224v interfaceC2224v) {
        this.f8219a = interfaceC2224v;
    }

    @Override // p226S9.InterfaceC2323c
    /* JADX INFO: renamed from: b */
    public Object mo9105b(Object obj, InterfaceC8486c interfaceC8486c) {
        Object objMo8449a = this.f8219a.mo8449a(obj, interfaceC8486c);
        return objMo8449a == AbstractC8638b.m37196e() ? objMo8449a : Unit.f30640a;
    }
}
