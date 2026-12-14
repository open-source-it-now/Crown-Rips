package p240U;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7993b;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p226S9.AbstractC2324d;
import p226S9.InterfaceC2322b;
import p226S9.InterfaceC2323c;
import p298Y9.AbstractC3063g;
import p298Y9.InterfaceC3057a;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: U.C */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2411C implements InterfaceC2439t {

    /* JADX INFO: renamed from: a */
    private final String f8285a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC3057a f8286b;

    /* JADX INFO: renamed from: c */
    private final C2421b f8287c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC2322b f8288d;

    /* JADX INFO: renamed from: U.C$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f8289a;

        /* JADX INFO: renamed from: b */
        Object f8290b;

        /* JADX INFO: renamed from: c */
        /* synthetic */ Object f8291c;

        /* JADX INFO: renamed from: e */
        int f8293e;

        a(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f8291c = obj;
            this.f8293e |= Integer.MIN_VALUE;
            return C2411C.this.mo9363d(null, this);
        }
    }

    /* JADX INFO: renamed from: U.C$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f8294a;

        /* JADX INFO: renamed from: b */
        boolean f8295b;

        /* JADX INFO: renamed from: c */
        /* synthetic */ Object f8296c;

        /* JADX INFO: renamed from: e */
        int f8298e;

        b(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f8296c = obj;
            this.f8298e |= Integer.MIN_VALUE;
            return C2411C.this.mo9360a(null, this);
        }
    }

    /* JADX INFO: renamed from: U.C$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f8299a;

        c(InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2323c interfaceC2323c, InterfaceC8486c interfaceC8486c) {
            return ((c) create(interfaceC2323c, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return new c(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            AbstractC8638b.m37196e();
            if (this.f8299a != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC8209n.m35242b(obj);
            return Unit.f30640a;
        }
    }

    public C2411C(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.f8285a = filePath;
        this.f8286b = AbstractC3063g.m11855b(false, 1, null);
        this.f8287c = new C2421b(0);
        this.f8288d = AbstractC2324d.m9115j(new c(null));
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005a  */
    /* JADX WARN: Code duplicated, block: B:29:0x0065  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p240U.InterfaceC2439t
    /* JADX INFO: renamed from: a */
    public Object mo9360a(Function2 function2, InterfaceC8486c interfaceC8486c) throws Throwable {
        b bVar;
        InterfaceC3057a interfaceC3057a;
        boolean z10;
        Throwable th;
        if (interfaceC8486c instanceof b) {
            bVar = (b) interfaceC8486c;
            int i10 = bVar.f8298e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f8298e = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC8486c);
            }
        } else {
            bVar = new b(interfaceC8486c);
        }
        Object obj = bVar.f8296c;
        Object objE = AbstractC8638b.m37196e();
        int i11 = bVar.f8298e;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            z10 = bVar.f8295b;
            interfaceC3057a = (InterfaceC3057a) bVar.f8294a;
            try {
                AbstractC8209n.m35242b(obj);
                if (z10) {
                    interfaceC3057a.mo11833c(null);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                if (z10) {
                    interfaceC3057a.mo11833c(null);
                }
                throw th;
            }
        }
        AbstractC8209n.m35242b(obj);
        InterfaceC3057a interfaceC3057a2 = this.f8286b;
        boolean zMo11832b = interfaceC3057a2.mo11832b(null);
        try {
            Object objM34579a = AbstractC7993b.m34579a(zMo11832b);
            bVar.f8294a = interfaceC3057a2;
            bVar.f8295b = zMo11832b;
            bVar.f8298e = 1;
            Object objInvoke = function2.invoke(objM34579a, bVar);
            if (objInvoke == objE) {
                return objE;
            }
            interfaceC3057a = interfaceC3057a2;
            z10 = zMo11832b;
            obj = objInvoke;
            if (z10) {
                interfaceC3057a.mo11833c(null);
            }
            return obj;
        } catch (Throwable th3) {
            interfaceC3057a = interfaceC3057a2;
            z10 = zMo11832b;
            th = th3;
            if (z10) {
                interfaceC3057a.mo11833c(null);
            }
            throw th;
        }
    }

    @Override // p240U.InterfaceC2439t
    /* JADX INFO: renamed from: b */
    public Object mo9361b(InterfaceC8486c interfaceC8486c) {
        return AbstractC7993b.m34581c(this.f8287c.m9379d());
    }

    @Override // p240U.InterfaceC2439t
    /* JADX INFO: renamed from: c */
    public Object mo9362c(InterfaceC8486c interfaceC8486c) {
        return AbstractC7993b.m34581c(this.f8287c.m9377b());
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0063, code lost:
    
        if (r8 == r1) goto L25;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [U.C] */
    /* JADX WARN: Type inference failed for: r6v1, types: [Y9.a] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v4, types: [Y9.a] */
    @Override // p240U.InterfaceC2439t
    /* JADX INFO: renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo9363d(Function1 function1, InterfaceC8486c interfaceC8486c) {
        a aVar;
        InterfaceC3057a interfaceC3057a;
        if (interfaceC8486c instanceof a) {
            aVar = (a) interfaceC8486c;
            int i10 = aVar.f8293e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f8293e = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC8486c);
            }
        } else {
            aVar = new a(interfaceC8486c);
        }
        Object objInvoke = aVar.f8291c;
        Object objE = AbstractC8638b.m37196e();
        int i11 = aVar.f8293e;
        try {
            if (i11 == 0) {
                AbstractC8209n.m35242b(objInvoke);
                InterfaceC3057a interfaceC3057a2 = this.f8286b;
                aVar.f8289a = function1;
                aVar.f8290b = interfaceC3057a2;
                aVar.f8293e = 1;
                Object objMo11831a = interfaceC3057a2.mo11831a(null, aVar);
                interfaceC3057a = interfaceC3057a2;
                if (objMo11831a != objE) {
                }
                return objE;
            }
            if (i11 == 1) {
                InterfaceC3057a interfaceC3057a3 = (InterfaceC3057a) aVar.f8290b;
                function1 = (Function1) aVar.f8289a;
                AbstractC8209n.m35242b(objInvoke);
                interfaceC3057a = interfaceC3057a3;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                InterfaceC3057a interfaceC3057a4 = (InterfaceC3057a) aVar.f8289a;
                AbstractC8209n.m35242b(objInvoke);
                this = interfaceC3057a4;
            }
            this.mo11833c(null);
            return objInvoke;
            aVar.f8289a = interfaceC3057a;
            aVar.f8290b = null;
            aVar.f8293e = 2;
            objInvoke = function1.invoke(aVar);
            this = interfaceC3057a;
        } catch (Throwable th) {
            this.mo11833c(null);
            throw th;
        }
    }

    @Override // p240U.InterfaceC2439t
    /* JADX INFO: renamed from: e */
    public InterfaceC2322b mo9364e() {
        return this.f8288d;
    }
}
