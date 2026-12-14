package p296Y7;

import com.google.android.gms.common.api.Api;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p067F6.InterfaceC0622e;
import p190P9.AbstractC2007k;
import p190P9.AbstractC2037z;
import p190P9.InterfaceC1931B0;
import p190P9.InterfaceC1956O;
import p190P9.InterfaceC2033x;
import p214R9.AbstractC2212j;
import p214R9.InterfaceC2209g;
import p214R9.InterfaceC2211i;
import p272W7.InterfaceC2760a;
import p298Y9.AbstractC3063g;
import p298Y9.InterfaceC3057a;
import p335b8.AbstractC4005e;
import p335b8.EnumC4008h;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: Y7.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3002k {

    /* JADX INFO: renamed from: a */
    private final InterfaceC2760a f10763a;

    /* JADX INFO: renamed from: b */
    private final AbstractC3001j.b f10764b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1956O f10765c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC2209g f10766d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC3057a f10767e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC1931B0 f10768f;

    /* JADX INFO: renamed from: Y7.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        Object f10769a;

        /* JADX INFO: renamed from: b */
        int f10770b;

        a(InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return C3002k.this.new a(interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((a) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x003f  */
        /* JADX WARN: Code duplicated, block: B:18:0x004a  */
        /* JADX WARN: Code duplicated, block: B:21:0x005d  */
        /* JADX WARN: Code restructure failed: missing block: B:19:0x005a, code lost:
        
            if (r4.m11612e(r7, r6) == r0) goto L20;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x005a -> B:7:0x0015). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            InterfaceC2211i it;
            InterfaceC2211i interfaceC2211i;
            Object objMo8467a;
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f10770b;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                it = C3002k.this.f10766d.iterator();
                this.f10769a = it;
                this.f10770b = 1;
                objMo8467a = it.mo8467a(this);
                if (objMo8467a != objE) {
                    interfaceC2211i = it;
                    obj = objMo8467a;
                    if (!((Boolean) obj).booleanValue()) {
                        return Unit.f30640a;
                    }
                    b bVar = (b) interfaceC2211i.next();
                    C3002k c3002k = C3002k.this;
                    this.f10769a = interfaceC2211i;
                    this.f10770b = 2;
                }
                return objE;
            }
            if (i10 == 1) {
                interfaceC2211i = (InterfaceC2211i) this.f10769a;
                AbstractC8209n.m35242b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    return Unit.f30640a;
                }
                b bVar2 = (b) interfaceC2211i.next();
                C3002k c3002k2 = C3002k.this;
                this.f10769a = interfaceC2211i;
                this.f10770b = 2;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC2211i = (InterfaceC2211i) this.f10769a;
                AbstractC8209n.m35242b(obj);
            }
            it = interfaceC2211i;
            this.f10769a = it;
            this.f10770b = 1;
            objMo8467a = it.mo8467a(this);
            if (objMo8467a != objE) {
                interfaceC2211i = it;
                obj = objMo8467a;
                if (!((Boolean) obj).booleanValue()) {
                    return Unit.f30640a;
                }
                b bVar3 = (b) interfaceC2211i.next();
                C3002k c3002k3 = C3002k.this;
                this.f10769a = interfaceC2211i;
                this.f10770b = 2;
            }
            return objE;
        }
    }

    /* JADX INFO: renamed from: Y7.k$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b {

        /* JADX INFO: renamed from: a */
        private final AbstractC3001j f10772a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC2033x f10773b;

        public b(AbstractC3001j procedure, InterfaceC2033x onComplete) {
            Intrinsics.checkNotNullParameter(procedure, "procedure");
            Intrinsics.checkNotNullParameter(onComplete, "onComplete");
            this.f10772a = procedure;
            this.f10773b = onComplete;
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC2033x m11614a() {
            return this.f10773b;
        }

        /* JADX INFO: renamed from: b */
        public final AbstractC3001j m11615b() {
            return this.f10772a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.m34617b(this.f10772a, bVar.f10772a) && Intrinsics.m34617b(this.f10773b, bVar.f10773b);
        }

        public int hashCode() {
            return (this.f10772a.hashCode() * 31) + this.f10773b.hashCode();
        }

        public String toString() {
            return "ProcedureHolder(procedure=" + this.f10772a + ", onComplete=" + this.f10773b + ")";
        }
    }

    /* JADX INFO: renamed from: Y7.k$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f10774a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f10775b;

        /* JADX INFO: renamed from: d */
        int f10777d;

        c(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f10775b = obj;
            this.f10777d |= Integer.MIN_VALUE;
            return C3002k.this.m11612e(null, this);
        }
    }

    /* JADX INFO: renamed from: Y7.k$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d implements AbstractC3001j.a {

        /* JADX INFO: renamed from: a */
        private boolean f10778a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC0622e f10779b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ b f10780c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C3002k f10781d;

        d(InterfaceC0622e interfaceC0622e, b bVar, C3002k c3002k) {
            this.f10779b = interfaceC0622e;
            this.f10780c = bVar;
            this.f10781d = c3002k;
        }

        @Override // p296Y7.AbstractC3001j.b
        /* JADX INFO: renamed from: a */
        public EnumC4008h mo11605a() throws Exception {
            if (this.f10778a) {
                throw new Exception("Cannot get state after procedure completion");
            }
            return this.f10781d.f10764b.mo11605a();
        }

        @Override // p296Y7.AbstractC3001j.b
        /* JADX INFO: renamed from: b */
        public void mo11606b(AbstractC4005e event) throws Exception {
            Intrinsics.checkNotNullParameter(event, "event");
            if (this.f10778a) {
                throw new Exception("Cannot set state after procedure completion");
            }
            this.f10781d.f10764b.mo11606b(event);
        }

        @Override // p296Y7.AbstractC3001j.b
        /* JADX INFO: renamed from: c */
        public void mo11607c() throws Exception {
            if (this.f10778a) {
                throw new Exception("Cannot reset state after procedure completion");
            }
            this.f10781d.f10764b.mo11607c();
        }

        @Override // p296Y7.AbstractC3001j.a
        public void onComplete() {
            this.f10778a = true;
            this.f10779b.mo2553a();
            this.f10780c.m11614a().mo7848A(Unit.f30640a);
        }
    }

    /* JADX INFO: renamed from: Y7.k$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class e extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        Object f10782a;

        /* JADX INFO: renamed from: b */
        Object f10783b;

        /* JADX INFO: renamed from: c */
        Object f10784c;

        /* JADX INFO: renamed from: d */
        int f10785d;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ AbstractC3001j f10787f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(AbstractC3001j abstractC3001j, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f10787f = abstractC3001j;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return C3002k.this.new e(this.f10787f, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((e) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC3057a interfaceC3057a;
            C3002k c3002k;
            AbstractC3001j abstractC3001j;
            Throwable th;
            InterfaceC3057a interfaceC3057a2;
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f10785d;
            try {
                if (i10 == 0) {
                    AbstractC8209n.m35242b(obj);
                    interfaceC3057a = C3002k.this.f10767e;
                    c3002k = C3002k.this;
                    abstractC3001j = this.f10787f;
                    this.f10782a = interfaceC3057a;
                    this.f10783b = c3002k;
                    this.f10784c = abstractC3001j;
                    this.f10785d = 1;
                    if (interfaceC3057a.mo11831a(null, this) != objE) {
                    }
                    return objE;
                }
                if (i10 != 1) {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC3057a2 = (InterfaceC3057a) this.f10782a;
                    try {
                        AbstractC8209n.m35242b(obj);
                        Unit unit = Unit.f30640a;
                        interfaceC3057a2.mo11833c(null);
                        return Unit.f30640a;
                    } catch (Throwable th2) {
                        th = th2;
                        interfaceC3057a2.mo11833c(null);
                        throw th;
                    }
                }
                abstractC3001j = (AbstractC3001j) this.f10784c;
                c3002k = (C3002k) this.f10783b;
                InterfaceC3057a interfaceC3057a3 = (InterfaceC3057a) this.f10782a;
                AbstractC8209n.m35242b(obj);
                interfaceC3057a = interfaceC3057a3;
                InterfaceC2033x interfaceC2033xM7851b = AbstractC2037z.m7851b(null, 1, null);
                InterfaceC2209g interfaceC2209g = c3002k.f10766d;
                b bVar = new b(abstractC3001j, interfaceC2033xM7851b);
                this.f10782a = interfaceC3057a;
                this.f10783b = null;
                this.f10784c = null;
                this.f10785d = 2;
                if (interfaceC2209g.mo8449a(bVar, this) != objE) {
                    interfaceC3057a2 = interfaceC3057a;
                    Unit unit2 = Unit.f30640a;
                    interfaceC3057a2.mo11833c(null);
                    return Unit.f30640a;
                }
                return objE;
            } catch (Throwable th3) {
                InterfaceC3057a interfaceC3057a4 = interfaceC3057a;
                th = th3;
                interfaceC3057a2 = interfaceC3057a4;
                interfaceC3057a2.mo11833c(null);
                throw th;
            }
        }
    }

    public C3002k(InterfaceC2760a updatesLogger, AbstractC3001j.b stateMachineProcedureContext, InterfaceC1956O scope) {
        Intrinsics.checkNotNullParameter(updatesLogger, "updatesLogger");
        Intrinsics.checkNotNullParameter(stateMachineProcedureContext, "stateMachineProcedureContext");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f10763a = updatesLogger;
        this.f10764b = stateMachineProcedureContext;
        this.f10765c = scope;
        this.f10766d = AbstractC2212j.m8504b(Api.BaseClientBuilder.API_PRIORITY_OTHER, null, null, 6, null);
        this.f10767e = AbstractC3063g.m11855b(false, 1, null);
        this.f10768f = AbstractC2007k.m7755d(scope, null, null, new a(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x006f, code lost:
    
        if (r6.await(r0) == r1) goto L21;
     */
    /* JADX INFO: renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m11612e(b bVar, InterfaceC8486c interfaceC8486c) {
        c cVar;
        if (interfaceC8486c instanceof c) {
            cVar = (c) interfaceC8486c;
            int i10 = cVar.f10777d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f10777d = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(interfaceC8486c);
            }
        } else {
            cVar = new c(interfaceC8486c);
        }
        Object obj = cVar.f10775b;
        Object objE = AbstractC8638b.m37196e();
        int i11 = cVar.f10777d;
        if (i11 != 0) {
            if (i11 == 1) {
                bVar = (b) cVar.f10774a;
                AbstractC8209n.m35242b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            return Unit.f30640a;
        }
        AbstractC8209n.m35242b(obj);
        InterfaceC0622e interfaceC0622eMo10703a = this.f10763a.mo10703a(bVar.m11615b().mo11545a());
        AbstractC3001j abstractC3001jM11615b = bVar.m11615b();
        d dVar = new d(interfaceC0622eMo10703a, bVar, this);
        cVar.f10774a = bVar;
        cVar.f10777d = 1;
        if (abstractC3001jM11615b.mo11546b(dVar, cVar) != objE) {
        }
        return objE;
        InterfaceC2033x interfaceC2033xM11614a = bVar.m11614a();
        cVar.f10774a = null;
        cVar.f10777d = 2;
    }

    /* JADX INFO: renamed from: f */
    public final void m11613f(AbstractC3001j stateMachineProcedure) {
        Intrinsics.checkNotNullParameter(stateMachineProcedure, "stateMachineProcedure");
        AbstractC2007k.m7755d(this.f10765c, null, null, new e(stateMachineProcedure, null), 3, null);
    }
}
