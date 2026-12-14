package p240U;

import com.google.android.gms.common.api.Api;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.Intrinsics;
import p190P9.AbstractC1958P;
import p190P9.AbstractC2007k;
import p190P9.InterfaceC1931B0;
import p190P9.InterfaceC1956O;
import p214R9.AbstractC2212j;
import p214R9.AbstractC2213k;
import p214R9.C2218p;
import p214R9.InterfaceC2209g;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: U.B */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2410B {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1956O f8275a;

    /* JADX INFO: renamed from: b */
    private final Function2 f8276b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC2209g f8277c;

    /* JADX INFO: renamed from: d */
    private final C2421b f8278d;

    /* JADX INFO: renamed from: U.B$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8033o implements Function1 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Function1 f8279a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C2410B f8280b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Function2 f8281c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function1 function1, C2410B c2410b, Function2 function2) {
            super(1);
            this.f8279a = function1;
            this.f8280b = c2410b;
            this.f8281c = function2;
        }

        /* JADX INFO: renamed from: a */
        public final void m9359a(Throwable th) {
            Unit unit;
            this.f8279a.invoke(th);
            this.f8280b.f8277c.mo8452c(th);
            do {
                Object objM8508d = AbstractC2213k.m8508d(this.f8280b.f8277c.mo8451b());
                if (objM8508d != null) {
                    this.f8281c.invoke(objM8508d, th);
                    unit = Unit.f30640a;
                } else {
                    unit = null;
                }
            } while (unit != null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m9359a((Throwable) obj);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: U.B$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        Object f8282a;

        /* JADX INFO: renamed from: b */
        int f8283b;

        b(InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return C2410B.this.new b(interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((b) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        /* JADX WARN: Code duplicated, block: B:15:0x0051 A[PHI: r1 r6
  0x0051: PHI (r1v1 kotlin.jvm.functions.Function2) = (r1v2 kotlin.jvm.functions.Function2), (r1v4 kotlin.jvm.functions.Function2) binds: [B:13:0x004e, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]
  0x0051: PHI (r6v5 java.lang.Object) = (r6v12 java.lang.Object), (r6v0 java.lang.Object) binds: [B:13:0x004e, B:9:0x001a] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x005a, code lost:
        
            if (r1.invoke(r6, r5) == r0) goto L17;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x005a -> B:18:0x005d). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Function2 function2;
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f8283b;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                if (C2410B.this.f8278d.m9377b() <= 0) {
                    throw new IllegalStateException("Check failed.");
                }
                AbstractC1958P.m7659f(C2410B.this.f8275a);
                function2 = C2410B.this.f8276b;
                InterfaceC2209g interfaceC2209g = C2410B.this.f8277c;
                this.f8282a = function2;
                this.f8283b = 1;
                obj = interfaceC2209g.mo8455k(this);
                if (obj != objE) {
                    this.f8282a = null;
                    this.f8283b = 2;
                }
                return objE;
            }
            if (i10 == 1) {
                function2 = (Function2) this.f8282a;
                AbstractC8209n.m35242b(obj);
                this.f8282a = null;
                this.f8283b = 2;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            if (C2410B.this.f8278d.m9376a() == 0) {
                return Unit.f30640a;
            }
            AbstractC1958P.m7659f(C2410B.this.f8275a);
            function2 = C2410B.this.f8276b;
            InterfaceC2209g interfaceC2209g2 = C2410B.this.f8277c;
            this.f8282a = function2;
            this.f8283b = 1;
            obj = interfaceC2209g2.mo8455k(this);
            if (obj != objE) {
                this.f8282a = null;
                this.f8283b = 2;
            }
            return objE;
        }
    }

    public C2410B(InterfaceC1956O scope, Function1 onComplete, Function2 onUndeliveredElement, Function2 consumeMessage) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        Intrinsics.checkNotNullParameter(onUndeliveredElement, "onUndeliveredElement");
        Intrinsics.checkNotNullParameter(consumeMessage, "consumeMessage");
        this.f8275a = scope;
        this.f8276b = consumeMessage;
        this.f8277c = AbstractC2212j.m8504b(Api.BaseClientBuilder.API_PRIORITY_OTHER, null, null, 6, null);
        this.f8278d = new C2421b(0);
        InterfaceC1931B0 interfaceC1931B0 = (InterfaceC1931B0) scope.getCoroutineContext().get(InterfaceC1931B0.f6889j);
        if (interfaceC1931B0 != null) {
            interfaceC1931B0.invokeOnCompletion(new a(onComplete, this, onUndeliveredElement));
        }
    }

    /* JADX INFO: renamed from: e */
    public final void m9358e(Object obj) throws Throwable {
        Object objMo8457m = this.f8277c.mo8457m(obj);
        if (objMo8457m instanceof AbstractC2213k.a) {
            Throwable thM8507c = AbstractC2213k.m8507c(objMo8457m);
            if (thM8507c != null) {
                throw thM8507c;
            }
            throw new C2218p("Channel was closed normally");
        }
        if (!AbstractC2213k.m8510f(objMo8457m)) {
            throw new IllegalStateException("Check failed.");
        }
        if (this.f8278d.m9378c() == 0) {
            AbstractC2007k.m7755d(this.f8275a, null, null, new b(null), 3, null);
        }
    }
}
