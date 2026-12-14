package p516q0;

import java.util.concurrent.RejectedExecutionException;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.InterfaceC7990d;
import kotlin.coroutines.jvm.internal.AbstractC7999h;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p190P9.AbstractC1976Y0;
import p190P9.AbstractC2003i;
import p190P9.C2017p;
import p190P9.InterfaceC1956O;
import p190P9.InterfaceC2013n;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: q0.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8676r {

    /* JADX INFO: renamed from: q0.r$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ CoroutineContext f32628a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC2013n f32629b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AbstractC8675q f32630c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Function2 f32631d;

        /* JADX INFO: renamed from: q0.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class C9635a extends AbstractC8004m implements Function2 {

            /* JADX INFO: renamed from: a */
            int f32632a;

            /* JADX INFO: renamed from: b */
            private /* synthetic */ Object f32633b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ AbstractC8675q f32634c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ InterfaceC2013n f32635d;

            /* JADX INFO: renamed from: e */
            final /* synthetic */ Function2 f32636e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C9635a(AbstractC8675q abstractC8675q, InterfaceC2013n interfaceC2013n, Function2 function2, InterfaceC8486c interfaceC8486c) {
                super(2, interfaceC8486c);
                this.f32634c = abstractC8675q;
                this.f32635d = interfaceC2013n;
                this.f32636e = function2;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
                C9635a c9635a = new C9635a(this.f32634c, this.f32635d, this.f32636e, interfaceC8486c);
                c9635a.f32633b = obj;
                return c9635a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
                return ((C9635a) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                InterfaceC8486c interfaceC8486c;
                Object objE = AbstractC8638b.m37196e();
                int i10 = this.f32632a;
                if (i10 == 0) {
                    AbstractC8209n.m35242b(obj);
                    CoroutineContext.Element element = ((InterfaceC1956O) this.f32633b).getCoroutineContext().get(InterfaceC7990d.f30707m);
                    Intrinsics.m34619d(element);
                    CoroutineContext coroutineContextM37339b = AbstractC8676r.m37339b(this.f32634c, (InterfaceC7990d) element);
                    InterfaceC2013n interfaceC2013n = this.f32635d;
                    C8208m.a aVar = C8208m.f31136b;
                    Function2 function2 = this.f32636e;
                    this.f32633b = interfaceC2013n;
                    this.f32632a = 1;
                    obj = AbstractC2003i.m7749g(coroutineContextM37339b, function2, this);
                    if (obj == objE) {
                        return objE;
                    }
                    interfaceC8486c = interfaceC2013n;
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    interfaceC8486c = (InterfaceC8486c) this.f32633b;
                    AbstractC8209n.m35242b(obj);
                }
                interfaceC8486c.resumeWith(C8208m.m35233b(obj));
                return Unit.f30640a;
            }
        }

        a(CoroutineContext coroutineContext, InterfaceC2013n interfaceC2013n, AbstractC8675q abstractC8675q, Function2 function2) {
            this.f32628a = coroutineContext;
            this.f32629b = interfaceC2013n;
            this.f32630c = abstractC8675q;
            this.f32631d = function2;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                AbstractC2003i.m7747e(this.f32628a.minusKey(InterfaceC7990d.f30707m), new C9635a(this.f32630c, this.f32629b, this.f32631d, null));
            } catch (Throwable th) {
                this.f32629b.cancel(th);
            }
        }
    }

    /* JADX INFO: renamed from: q0.r$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f32637a;

        /* JADX INFO: renamed from: b */
        private /* synthetic */ Object f32638b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ AbstractC8675q f32639c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Function1 f32640d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(AbstractC8675q abstractC8675q, Function1 function1, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f32639c = abstractC8675q;
            this.f32640d = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            b bVar = new b(this.f32639c, this.f32640d, interfaceC8486c);
            bVar.f32638b = obj;
            return bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((b) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) throws Throwable {
            C8683y c8683y;
            Throwable th;
            C8683y c8683y2;
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f32637a;
            try {
                if (i10 == 0) {
                    AbstractC8209n.m35242b(obj);
                    CoroutineContext.Element element = ((InterfaceC1956O) this.f32638b).getCoroutineContext().get(C8683y.f32676c);
                    Intrinsics.m34619d(element);
                    c8683y = (C8683y) element;
                    c8683y.m37372a();
                    try {
                        this.f32639c.m37303e();
                        try {
                            Function1 function1 = this.f32640d;
                            this.f32638b = c8683y;
                            this.f32637a = 1;
                            Object objInvoke = function1.invoke(this);
                            if (objInvoke == objE) {
                                return objE;
                            }
                            c8683y2 = c8683y;
                            obj = objInvoke;
                        } catch (Throwable th2) {
                            th = th2;
                            this.f32639c.m37305i();
                            throw th;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        c8683y.m37374c();
                        throw th;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    C8683y c8683y3 = (C8683y) this.f32638b;
                    try {
                        AbstractC8209n.m35242b(obj);
                        c8683y2 = c8683y3;
                    } catch (Throwable th4) {
                        th = th4;
                        this.f32639c.m37305i();
                        throw th;
                    }
                }
                this.f32639c.m37300B();
                this.f32639c.m37305i();
                c8683y2.m37374c();
                return obj;
            } catch (Throwable th5) {
                th = th5;
                c8683y = objE;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b */
    public static final CoroutineContext m37339b(AbstractC8675q abstractC8675q, InterfaceC7990d interfaceC7990d) {
        C8683y c8683y = new C8683y(interfaceC7990d);
        return interfaceC7990d.plus(c8683y).plus(AbstractC1976Y0.m7688a(abstractC8675q.m37310q(), Integer.valueOf(System.identityHashCode(c8683y))));
    }

    /* JADX INFO: renamed from: c */
    private static final Object m37340c(AbstractC8675q abstractC8675q, CoroutineContext coroutineContext, Function2 function2, InterfaceC8486c interfaceC8486c) {
        C2017p c2017p = new C2017p(AbstractC8638b.m37194c(interfaceC8486c), 1);
        c2017p.m7819E();
        try {
            abstractC8675q.m37311r().execute(new a(coroutineContext, c2017p, abstractC8675q, function2));
        } catch (RejectedExecutionException e10) {
            c2017p.cancel(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e10));
        }
        Object objM7829y = c2017p.m7829y();
        if (objM7829y == AbstractC8638b.m37196e()) {
            AbstractC7999h.m34593c(interfaceC8486c);
        }
        return objM7829y;
    }

    /* JADX INFO: renamed from: d */
    public static final Object m37341d(AbstractC8675q abstractC8675q, Function1 function1, InterfaceC8486c interfaceC8486c) {
        b bVar = new b(abstractC8675q, function1, null);
        C8683y c8683y = (C8683y) interfaceC8486c.getContext().get(C8683y.f32676c);
        InterfaceC7990d interfaceC7990dM37373b = c8683y != null ? c8683y.m37373b() : null;
        return interfaceC7990dM37373b != null ? AbstractC2003i.m7749g(interfaceC7990dM37373b, bVar, interfaceC8486c) : m37340c(abstractC8675q, interfaceC8486c.getContext(), bVar, interfaceC8486c);
    }
}
