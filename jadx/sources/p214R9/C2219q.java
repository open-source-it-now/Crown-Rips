package p214R9;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C8010F;
import p250U9.AbstractC2609x;
import p250U9.C2585T;
import p462l8.AbstractC8196a;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: R9.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C2219q extends C2207e {

    /* JADX INFO: renamed from: s */
    private final int f7452s;

    /* JADX INFO: renamed from: t */
    private final EnumC2203a f7453t;

    public C2219q(int i10, EnumC2203a enumC2203a, Function1 function1) {
        super(i10, function1);
        this.f7452s = i10;
        this.f7453t = enumC2203a;
        if (enumC2203a == EnumC2203a.SUSPEND) {
            throw new IllegalArgumentException(("This implementation does not support suspension for senders, use " + C8010F.m34599b(C2207e.class).mo2722l() + " instead").toString());
        }
        if (i10 >= 1) {
            return;
        }
        throw new IllegalArgumentException(("Buffered channel capacity must be at least 1, but " + i10 + " was specified").toString());
    }

    /* JADX INFO: renamed from: b1 */
    static /* synthetic */ Object m8530b1(C2219q c2219q, Object obj, InterfaceC8486c interfaceC8486c) throws Throwable {
        C2585T c2585tM10138c;
        Object objM8532d1 = c2219q.m8532d1(obj, true);
        if (!(objM8532d1 instanceof AbstractC2213k.a)) {
            return Unit.f30640a;
        }
        AbstractC2213k.m8507c(objM8532d1);
        Function1 function1 = c2219q.f7418b;
        if (function1 == null || (c2585tM10138c = AbstractC2609x.m10138c(function1, obj, null, 2, null)) == null) {
            throw c2219q.m8448Z();
        }
        AbstractC8196a.m35223a(c2585tM10138c, c2219q.m8448Z());
        throw c2585tM10138c;
    }

    /* JADX INFO: renamed from: c1 */
    private final Object m8531c1(Object obj, boolean z10) {
        Function1 function1;
        C2585T c2585tM10138c;
        Object objMo8457m = super.mo8457m(obj);
        if (AbstractC2213k.m8510f(objMo8457m) || AbstractC2213k.m8509e(objMo8457m)) {
            return objMo8457m;
        }
        if (!z10 || (function1 = this.f7418b) == null || (c2585tM10138c = AbstractC2609x.m10138c(function1, obj, null, 2, null)) == null) {
            return AbstractC2213k.f7447a.m8513c(Unit.f30640a);
        }
        throw c2585tM10138c;
    }

    /* JADX INFO: renamed from: d1 */
    private final Object m8532d1(Object obj, boolean z10) {
        return this.f7453t == EnumC2203a.DROP_LATEST ? m8531c1(obj, z10) : m8445R0(obj);
    }

    @Override // p214R9.C2207e, p214R9.InterfaceC2224v
    /* JADX INFO: renamed from: a */
    public Object mo8449a(Object obj, InterfaceC8486c interfaceC8486c) {
        return m8530b1(this, obj, interfaceC8486c);
    }

    @Override // p214R9.C2207e, p214R9.InterfaceC2224v
    /* JADX INFO: renamed from: m */
    public Object mo8457m(Object obj) {
        return m8532d1(obj, false);
    }

    @Override // p214R9.C2207e
    /* JADX INFO: renamed from: o0 */
    protected boolean mo8459o0() {
        return this.f7453t == EnumC2203a.DROP_OLDEST;
    }
}
