package p238T9;

import com.google.android.gms.common.api.Api;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.C7991e;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p190P9.AbstractC1958P;
import p190P9.AbstractC1965T;
import p190P9.EnumC1960Q;
import p190P9.InterfaceC1956O;
import p214R9.AbstractC2220r;
import p214R9.EnumC2203a;
import p214R9.InterfaceC2222t;
import p214R9.InterfaceC2223u;
import p226S9.AbstractC2324d;
import p226S9.InterfaceC2322b;
import p226S9.InterfaceC2323c;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: T9.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2385e implements InterfaceC2391k {

    /* JADX INFO: renamed from: a */
    public final CoroutineContext f8190a;

    /* JADX INFO: renamed from: b */
    public final int f8191b;

    /* JADX INFO: renamed from: c */
    public final EnumC2203a f8192c;

    /* JADX INFO: renamed from: T9.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f8193a;

        /* JADX INFO: renamed from: b */
        private /* synthetic */ Object f8194b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ InterfaceC2323c f8195c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ AbstractC2385e f8196d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(InterfaceC2323c interfaceC2323c, AbstractC2385e abstractC2385e, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f8195c = interfaceC2323c;
            this.f8196d = abstractC2385e;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            a aVar = new a(this.f8195c, this.f8196d, interfaceC8486c);
            aVar.f8194b = obj;
            return aVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((a) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f8193a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                InterfaceC1956O interfaceC1956O = (InterfaceC1956O) this.f8194b;
                InterfaceC2323c interfaceC2323c = this.f8195c;
                InterfaceC2223u interfaceC2223uM9323k = this.f8196d.m9323k(interfaceC1956O);
                this.f8193a = 1;
                if (AbstractC2324d.m9111f(interfaceC2323c, interfaceC2223uM9323k, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: T9.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f8197a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f8198b;

        b(InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2222t interfaceC2222t, InterfaceC8486c interfaceC8486c) {
            return ((b) create(interfaceC2222t, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            b bVar = AbstractC2385e.this.new b(interfaceC8486c);
            bVar.f8198b = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f8197a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                InterfaceC2222t interfaceC2222t = (InterfaceC2222t) this.f8198b;
                AbstractC2385e abstractC2385e = AbstractC2385e.this;
                this.f8197a = 1;
                if (abstractC2385e.mo9319g(interfaceC2222t, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            return Unit.f30640a;
        }
    }

    public AbstractC2385e(CoroutineContext coroutineContext, int i10, EnumC2203a enumC2203a) {
        this.f8190a = coroutineContext;
        this.f8191b = i10;
        this.f8192c = enumC2203a;
    }

    /* JADX INFO: renamed from: f */
    static /* synthetic */ Object m9317f(AbstractC2385e abstractC2385e, InterfaceC2323c interfaceC2323c, InterfaceC8486c interfaceC8486c) {
        Object objM7658e = AbstractC1958P.m7658e(new a(interfaceC2323c, abstractC2385e, null), interfaceC8486c);
        return objM7658e == AbstractC8638b.m37196e() ? objM7658e : Unit.f30640a;
    }

    @Override // p226S9.InterfaceC2322b
    /* JADX INFO: renamed from: a */
    public Object mo9103a(InterfaceC2323c interfaceC2323c, InterfaceC8486c interfaceC8486c) {
        return m9317f(this, interfaceC2323c, interfaceC8486c);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0013  */
    @Override // p238T9.InterfaceC2391k
    /* JADX INFO: renamed from: d */
    public InterfaceC2322b mo9137d(CoroutineContext coroutineContext, int i10, EnumC2203a enumC2203a) {
        CoroutineContext coroutineContextPlus = coroutineContext.plus(this.f8190a);
        if (enumC2203a == EnumC2203a.SUSPEND) {
            int i11 = this.f8191b;
            if (i11 != -3) {
                if (i10 == -3) {
                    i10 = i11;
                } else if (i11 != -2) {
                    if (i10 == -2) {
                        i10 = i11;
                    } else {
                        i10 += i11;
                        if (i10 < 0) {
                            i10 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
                        }
                    }
                }
            }
            enumC2203a = this.f8192c;
        }
        return (Intrinsics.m34617b(coroutineContextPlus, this.f8190a) && i10 == this.f8191b && enumC2203a == this.f8192c) ? this : mo9320h(coroutineContextPlus, i10, enumC2203a);
    }

    /* JADX INFO: renamed from: e */
    protected String m9318e() {
        return null;
    }

    /* JADX INFO: renamed from: g */
    protected abstract Object mo9319g(InterfaceC2222t interfaceC2222t, InterfaceC8486c interfaceC8486c);

    /* JADX INFO: renamed from: h */
    protected abstract AbstractC2385e mo9320h(CoroutineContext coroutineContext, int i10, EnumC2203a enumC2203a);

    /* JADX INFO: renamed from: i */
    public final Function2 m9321i() {
        return new b(null);
    }

    /* JADX INFO: renamed from: j */
    public final int m9322j() {
        int i10 = this.f8191b;
        if (i10 == -3) {
            return -2;
        }
        return i10;
    }

    /* JADX INFO: renamed from: k */
    public InterfaceC2223u m9323k(InterfaceC1956O interfaceC1956O) {
        return AbstractC2220r.m8534b(interfaceC1956O, this.f8190a, m9322j(), this.f8192c, EnumC1960Q.ATOMIC, null, m9321i(), 16, null);
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strM9318e = m9318e();
        if (strM9318e != null) {
            arrayList.add(strM9318e);
        }
        if (this.f8190a != C7991e.f30709a) {
            arrayList.add("context=" + this.f8190a);
        }
        if (this.f8191b != -3) {
            arrayList.add("capacity=" + this.f8191b);
        }
        if (this.f8192c != EnumC2203a.SUSPEND) {
            arrayList.add("onBufferOverflow=" + this.f8192c);
        }
        return AbstractC1965T.m7664a(this) + '[' + CollectionsKt.m34297s0(arrayList, ", ", null, null, 0, null, null, 62, null) + ']';
    }
}
