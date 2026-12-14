package p238T9;

import kotlin.Unit;
import kotlin.coroutines.C7991e;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p214R9.EnumC2203a;
import p226S9.InterfaceC2322b;
import p226S9.InterfaceC2323c;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: T9.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2388h extends AbstractC2387g {
    public /* synthetic */ C2388h(InterfaceC2322b interfaceC2322b, CoroutineContext coroutineContext, int i10, EnumC2203a enumC2203a, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC2322b, (i11 & 2) != 0 ? C7991e.f30709a : coroutineContext, (i11 & 4) != 0 ? -3 : i10, (i11 & 8) != 0 ? EnumC2203a.SUSPEND : enumC2203a);
    }

    @Override // p238T9.AbstractC2385e
    /* JADX INFO: renamed from: h */
    protected AbstractC2385e mo9320h(CoroutineContext coroutineContext, int i10, EnumC2203a enumC2203a) {
        return new C2388h(this.f8200d, coroutineContext, i10, enumC2203a);
    }

    @Override // p238T9.AbstractC2387g
    /* JADX INFO: renamed from: o */
    protected Object mo9332o(InterfaceC2323c interfaceC2323c, InterfaceC8486c interfaceC8486c) {
        Object objMo9103a = this.f8200d.mo9103a(interfaceC2323c, interfaceC8486c);
        return objMo9103a == AbstractC8638b.m37196e() ? objMo9103a : Unit.f30640a;
    }

    public C2388h(InterfaceC2322b interfaceC2322b, CoroutineContext coroutineContext, int i10, EnumC2203a enumC2203a) {
        super(interfaceC2322b, coroutineContext, i10, enumC2203a);
    }
}
