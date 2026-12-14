package p226S9;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC8030l;
import p238T9.C2395o;
import p462l8.AbstractC8196a;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
import p610x8.InterfaceC9350n;

/* JADX INFO: renamed from: S9.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract /* synthetic */ class AbstractC2329i {

    /* JADX INFO: renamed from: S9.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f7973a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f7974b;

        /* JADX INFO: renamed from: c */
        int f7975c;

        a(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f7974b = obj;
            this.f7975c |= Integer.MIN_VALUE;
            return AbstractC2329i.m9129c(null, null, null, this);
        }
    }

    /* JADX INFO: renamed from: S9.i$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements InterfaceC2322b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC2322b f7976a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC9350n f7977b;

        /* JADX INFO: renamed from: S9.i$b$a */
        public static final class a extends AbstractC7995d {

            /* JADX INFO: renamed from: a */
            /* synthetic */ Object f7978a;

            /* JADX INFO: renamed from: b */
            int f7979b;

            /* JADX INFO: renamed from: d */
            Object f7981d;

            /* JADX INFO: renamed from: e */
            Object f7982e;

            public a(InterfaceC8486c interfaceC8486c) {
                super(interfaceC8486c);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                this.f7978a = obj;
                this.f7979b |= Integer.MIN_VALUE;
                return b.this.mo9103a(null, this);
            }
        }

        public b(InterfaceC2322b interfaceC2322b, InterfaceC9350n interfaceC9350n) {
            this.f7976a = interfaceC2322b;
            this.f7977b = interfaceC9350n;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p226S9.InterfaceC2322b
        /* JADX INFO: renamed from: a */
        public Object mo9103a(InterfaceC2323c interfaceC2323c, InterfaceC8486c interfaceC8486c) throws Throwable {
            a aVar;
            C2395o c2395o;
            C2395o c2395o2;
            if (interfaceC8486c instanceof a) {
                aVar = (a) interfaceC8486c;
                int i10 = aVar.f7979b;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f7979b = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(interfaceC8486c);
                }
            } else {
                aVar = new a(interfaceC8486c);
            }
            Object obj = aVar.f7978a;
            Object objE = AbstractC8638b.m37196e();
            int i11 = aVar.f7979b;
            try {
                try {
                    if (i11 == 0) {
                        AbstractC8209n.m35242b(obj);
                        InterfaceC2322b interfaceC2322b = this.f7976a;
                        aVar.f7981d = this;
                        aVar.f7982e = interfaceC2323c;
                        aVar.f7979b = 1;
                        if (interfaceC2322b.mo9103a(interfaceC2323c, aVar) != objE) {
                        }
                        return objE;
                    }
                    if (i11 != 1) {
                        if (i11 == 2) {
                            Throwable th = (Throwable) aVar.f7981d;
                            AbstractC8209n.m35242b(obj);
                            throw th;
                        }
                        if (i11 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c2395o2 = (C2395o) aVar.f7981d;
                        try {
                            AbstractC8209n.m35242b(obj);
                            c2395o2.releaseIntercepted();
                            return Unit.f30640a;
                        } catch (Throwable th2) {
                            th = th2;
                            c2395o2.releaseIntercepted();
                            throw th;
                        }
                    }
                    interfaceC2323c = (InterfaceC2323c) aVar.f7982e;
                    this = (b) aVar.f7981d;
                    AbstractC8209n.m35242b(obj);
                    InterfaceC9350n interfaceC9350n = this.f7977b;
                    aVar.f7981d = c2395o;
                    aVar.f7982e = null;
                    aVar.f7979b = 3;
                    AbstractC8030l.m34673c(6);
                    Object objMo741k = interfaceC9350n.mo741k(c2395o, null, aVar);
                    AbstractC8030l.m34673c(7);
                    if (objMo741k != objE) {
                        c2395o2 = c2395o;
                        c2395o2.releaseIntercepted();
                        return Unit.f30640a;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    c2395o2 = c2395o;
                    c2395o2.releaseIntercepted();
                    throw th;
                }
                c2395o = new C2395o(interfaceC2323c, aVar.getContext());
            } catch (Throwable th4) {
                b bVar = this;
                C2345y c2345y = new C2345y(th4);
                InterfaceC9350n interfaceC9350n2 = bVar.f7977b;
                aVar.f7981d = th4;
                aVar.f7982e = null;
                aVar.f7979b = 2;
                if (AbstractC2329i.m9129c(c2345y, interfaceC9350n2, th4, aVar) != objE) {
                    throw th4;
                }
            }
            return objE;
        }
    }

    /* JADX INFO: renamed from: S9.i$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements InterfaceC2322b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Function2 f7983a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC2322b f7984b;

        /* JADX INFO: renamed from: S9.i$c$a */
        public static final class a extends AbstractC7995d {

            /* JADX INFO: renamed from: a */
            /* synthetic */ Object f7985a;

            /* JADX INFO: renamed from: b */
            int f7986b;

            /* JADX INFO: renamed from: d */
            Object f7988d;

            /* JADX INFO: renamed from: e */
            Object f7989e;

            /* JADX INFO: renamed from: f */
            Object f7990f;

            public a(InterfaceC8486c interfaceC8486c) {
                super(interfaceC8486c);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                this.f7985a = obj;
                this.f7986b |= Integer.MIN_VALUE;
                return c.this.mo9103a(null, this);
            }
        }

        public c(Function2 function2, InterfaceC2322b interfaceC2322b) {
            this.f7983a = function2;
            this.f7984b = interfaceC2322b;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x007f, code lost:
        
            if (r5.mo9103a(r6, r0) == r1) goto L27;
         */
        @Override // p226S9.InterfaceC2322b
        /* JADX INFO: renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object mo9103a(InterfaceC2323c interfaceC2323c, InterfaceC8486c interfaceC8486c) throws Throwable {
            a aVar;
            C2395o c2395o;
            c cVar;
            if (interfaceC8486c instanceof a) {
                aVar = (a) interfaceC8486c;
                int i10 = aVar.f7986b;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f7986b = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(interfaceC8486c);
                }
            } else {
                aVar = new a(interfaceC8486c);
            }
            Object obj = aVar.f7985a;
            Object objE = AbstractC8638b.m37196e();
            int i11 = aVar.f7986b;
            if (i11 != 0) {
                if (i11 == 1) {
                    c2395o = (C2395o) aVar.f7990f;
                    interfaceC2323c = (InterfaceC2323c) aVar.f7989e;
                    cVar = (c) aVar.f7988d;
                    try {
                        AbstractC8209n.m35242b(obj);
                        c2395o.releaseIntercepted();
                        InterfaceC2322b interfaceC2322b = cVar.f7984b;
                        aVar.f7988d = null;
                        aVar.f7989e = null;
                        aVar.f7990f = null;
                        aVar.f7986b = 2;
                    } catch (Throwable th) {
                        th = th;
                        c2395o.releaseIntercepted();
                        throw th;
                    }
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC8209n.m35242b(obj);
                }
                return Unit.f30640a;
            }
            AbstractC8209n.m35242b(obj);
            C2395o c2395o2 = new C2395o(interfaceC2323c, aVar.getContext());
            try {
                Function2 function2 = this.f7983a;
                aVar.f7988d = this;
                aVar.f7989e = interfaceC2323c;
                aVar.f7990f = c2395o2;
                aVar.f7986b = 1;
                AbstractC8030l.m34673c(6);
                Object objInvoke = function2.invoke(c2395o2, aVar);
                AbstractC8030l.m34673c(7);
                if (objInvoke != objE) {
                    cVar = this;
                    c2395o = c2395o2;
                    c2395o.releaseIntercepted();
                    InterfaceC2322b interfaceC2322b2 = cVar.f7984b;
                    aVar.f7988d = null;
                    aVar.f7989e = null;
                    aVar.f7990f = null;
                    aVar.f7986b = 2;
                }
                return objE;
            } catch (Throwable th2) {
                th = th2;
                c2395o = c2395o2;
                c2395o.releaseIntercepted();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m9128b(InterfaceC2323c interfaceC2323c) throws Throwable {
        if (interfaceC2323c instanceof C2345y) {
            throw ((C2345y) interfaceC2323c).f8058a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final Object m9129c(InterfaceC2323c interfaceC2323c, InterfaceC9350n interfaceC9350n, Throwable th, InterfaceC8486c interfaceC8486c) {
        a aVar;
        if (interfaceC8486c instanceof a) {
            aVar = (a) interfaceC8486c;
            int i10 = aVar.f7975c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f7975c = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC8486c);
            }
        } else {
            aVar = new a(interfaceC8486c);
        }
        Object obj = aVar.f7974b;
        Object objE = AbstractC8638b.m37196e();
        int i11 = aVar.f7975c;
        try {
            if (i11 == 0) {
                AbstractC8209n.m35242b(obj);
                aVar.f7973a = th;
                aVar.f7975c = 1;
                if (interfaceC9350n.mo741k(interfaceC2323c, th, aVar) == objE) {
                    return objE;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = (Throwable) aVar.f7973a;
                AbstractC8209n.m35242b(obj);
            }
            return Unit.f30640a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                AbstractC8196a.m35223a(th2, th);
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final InterfaceC2322b m9130d(InterfaceC2322b interfaceC2322b, InterfaceC9350n interfaceC9350n) {
        return new b(interfaceC2322b, interfaceC9350n);
    }

    /* JADX INFO: renamed from: e */
    public static final InterfaceC2322b m9131e(InterfaceC2322b interfaceC2322b, Function2 function2) {
        return new c(function2, interfaceC2322b);
    }
}
