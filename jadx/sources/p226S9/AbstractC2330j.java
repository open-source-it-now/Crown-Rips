package p226S9;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC8030l;
import kotlin.jvm.internal.C8006B;
import p190P9.AbstractC1937E0;
import p238T9.AbstractC2390j;
import p238T9.C2381a;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: S9.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract /* synthetic */ class AbstractC2330j {

    /* JADX INFO: renamed from: S9.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC2322b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC2322b f7991a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Function2 f7992b;

        public a(InterfaceC2322b interfaceC2322b, Function2 function2) {
            this.f7991a = interfaceC2322b;
            this.f7992b = function2;
        }

        @Override // p226S9.InterfaceC2322b
        /* JADX INFO: renamed from: a */
        public Object mo9103a(InterfaceC2323c interfaceC2323c, InterfaceC8486c interfaceC8486c) {
            Object objMo9103a = this.f7991a.mo9103a(new b(new C8006B(), interfaceC2323c, this.f7992b), interfaceC8486c);
            return objMo9103a == AbstractC8638b.m37196e() ? objMo9103a : Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: S9.j$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b implements InterfaceC2323c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C8006B f7993a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC2323c f7994b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Function2 f7995c;

        /* JADX INFO: renamed from: S9.j$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class a extends AbstractC7995d {

            /* JADX INFO: renamed from: a */
            Object f7996a;

            /* JADX INFO: renamed from: b */
            Object f7997b;

            /* JADX INFO: renamed from: c */
            /* synthetic */ Object f7998c;

            /* JADX INFO: renamed from: e */
            int f8000e;

            a(InterfaceC8486c interfaceC8486c) {
                super(interfaceC8486c);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                this.f7998c = obj;
                this.f8000e |= Integer.MIN_VALUE;
                return b.this.mo9105b(null, this);
            }
        }

        b(C8006B c8006b, InterfaceC2323c interfaceC2323c, Function2 function2) {
            this.f7993a = c8006b;
            this.f7994b = interfaceC2323c;
            this.f7995c = function2;
        }

        /* JADX WARN: Code duplicated, block: B:30:0x0073  */
        /* JADX WARN: Code duplicated, block: B:35:0x008a  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0056, code lost:
        
            if (r6.mo9105b(r7, r0) == r1) goto L32;
         */
        /* JADX WARN: Code restructure failed: missing block: B:31:0x0084, code lost:
        
            if (r6.mo9105b(r7, r0) == r1) goto L32;
         */
        @Override // p226S9.InterfaceC2323c
        /* JADX INFO: renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object mo9105b(Object obj, InterfaceC8486c interfaceC8486c) {
            a aVar;
            if (interfaceC8486c instanceof a) {
                aVar = (a) interfaceC8486c;
                int i10 = aVar.f8000e;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f8000e = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(interfaceC8486c);
                }
            } else {
                aVar = new a(interfaceC8486c);
            }
            Object objInvoke = aVar.f7998c;
            Object objE = AbstractC8638b.m37196e();
            int i11 = aVar.f8000e;
            if (i11 != 0) {
                if (i11 == 1) {
                    AbstractC8209n.m35242b(objInvoke);
                    return Unit.f30640a;
                }
                if (i11 == 2) {
                    obj = aVar.f7997b;
                    this = (b) aVar.f7996a;
                    AbstractC8209n.m35242b(objInvoke);
                    if (!((Boolean) objInvoke).booleanValue()) {
                        return Unit.f30640a;
                    }
                    this.f7993a.f30722a = true;
                    InterfaceC2323c interfaceC2323c = this.f7994b;
                    aVar.f7996a = null;
                    aVar.f7997b = null;
                    aVar.f8000e = 3;
                } else {
                    if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC8209n.m35242b(objInvoke);
                }
                return Unit.f30640a;
            }
            AbstractC8209n.m35242b(objInvoke);
            if (this.f7993a.f30722a) {
                InterfaceC2323c interfaceC2323c2 = this.f7994b;
                aVar.f8000e = 1;
            } else {
                Function2 function2 = this.f7995c;
                aVar.f7996a = this;
                aVar.f7997b = obj;
                aVar.f8000e = 2;
                objInvoke = function2.invoke(obj, aVar);
                if (objInvoke != objE) {
                    if (!((Boolean) objInvoke).booleanValue()) {
                        return Unit.f30640a;
                    }
                    this.f7993a.f30722a = true;
                    InterfaceC2323c interfaceC2323c3 = this.f7994b;
                    aVar.f7996a = null;
                    aVar.f7997b = null;
                    aVar.f8000e = 3;
                }
            }
            return objE;
        }
    }

    /* JADX INFO: renamed from: S9.j$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c implements InterfaceC2322b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC2322b f8001a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Function2 f8002b;

        /* JADX INFO: renamed from: S9.j$c$a */
        public static final class a extends AbstractC7995d {

            /* JADX INFO: renamed from: a */
            /* synthetic */ Object f8003a;

            /* JADX INFO: renamed from: b */
            int f8004b;

            /* JADX INFO: renamed from: d */
            Object f8006d;

            public a(InterfaceC8486c interfaceC8486c) {
                super(interfaceC8486c);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                this.f8003a = obj;
                this.f8004b |= Integer.MIN_VALUE;
                return c.this.mo9103a(null, this);
            }
        }

        public c(InterfaceC2322b interfaceC2322b, Function2 function2) {
            this.f8001a = interfaceC2322b;
            this.f8002b = function2;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // p226S9.InterfaceC2322b
        /* JADX INFO: renamed from: a */
        public Object mo9103a(InterfaceC2323c interfaceC2323c, InterfaceC8486c interfaceC8486c) {
            a aVar;
            d dVar;
            if (interfaceC8486c instanceof a) {
                aVar = (a) interfaceC8486c;
                int i10 = aVar.f8004b;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f8004b = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(interfaceC8486c);
                }
            } else {
                aVar = new a(interfaceC8486c);
            }
            Object obj = aVar.f8003a;
            Object objE = AbstractC8638b.m37196e();
            int i11 = aVar.f8004b;
            if (i11 == 0) {
                AbstractC8209n.m35242b(obj);
                InterfaceC2322b interfaceC2322b = this.f8001a;
                d dVar2 = new d(this.f8002b, interfaceC2323c);
                try {
                    aVar.f8006d = dVar2;
                    aVar.f8004b = 1;
                    if (interfaceC2322b.mo9103a(dVar2, aVar) == objE) {
                        return objE;
                    }
                } catch (C2381a e10) {
                    e = e10;
                    dVar = dVar2;
                    AbstractC2390j.m9334a(e, dVar);
                    AbstractC1937E0.m7512i(aVar.getContext());
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dVar = (d) aVar.f8006d;
                try {
                    AbstractC8209n.m35242b(obj);
                } catch (C2381a e11) {
                    e = e11;
                    AbstractC2390j.m9334a(e, dVar);
                    AbstractC1937E0.m7512i(aVar.getContext());
                }
            }
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: S9.j$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d implements InterfaceC2323c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Function2 f8007a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ InterfaceC2323c f8008b;

        /* JADX INFO: renamed from: S9.j$d$a */
        public static final class a extends AbstractC7995d {

            /* JADX INFO: renamed from: a */
            Object f8009a;

            /* JADX INFO: renamed from: b */
            /* synthetic */ Object f8010b;

            /* JADX INFO: renamed from: c */
            int f8011c;

            /* JADX INFO: renamed from: e */
            Object f8013e;

            public a(InterfaceC8486c interfaceC8486c) {
                super(interfaceC8486c);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                this.f8010b = obj;
                this.f8011c |= Integer.MIN_VALUE;
                return d.this.mo9105b(null, this);
            }
        }

        public d(Function2 function2, InterfaceC2323c interfaceC2323c) {
            this.f8007a = function2;
            this.f8008b = interfaceC2323c;
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0077  */
        /* JADX WARN: Code duplicated, block: B:28:0x007a  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0071, code lost:
        
            if (r7.mo9105b(r6, r0) == r1) goto L23;
         */
        @Override // p226S9.InterfaceC2323c
        /* JADX INFO: renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public Object mo9105b(Object obj, InterfaceC8486c interfaceC8486c) {
            a aVar;
            if (interfaceC8486c instanceof a) {
                aVar = (a) interfaceC8486c;
                int i10 = aVar.f8011c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f8011c = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(interfaceC8486c);
                }
            } else {
                aVar = new a(interfaceC8486c);
            }
            Object objInvoke = aVar.f8010b;
            Object objE = AbstractC8638b.m37196e();
            int i11 = aVar.f8011c;
            boolean z10 = true;
            if (i11 == 0) {
                AbstractC8209n.m35242b(objInvoke);
                Function2 function2 = this.f8007a;
                aVar.f8009a = this;
                aVar.f8013e = obj;
                aVar.f8011c = 1;
                AbstractC8030l.m34673c(6);
                objInvoke = function2.invoke(obj, aVar);
                AbstractC8030l.m34673c(7);
                if (objInvoke != objE) {
                }
                return objE;
            }
            if (i11 == 1) {
                obj = aVar.f8013e;
                this = (d) aVar.f8009a;
                AbstractC8209n.m35242b(objInvoke);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (d) aVar.f8009a;
                AbstractC8209n.m35242b(objInvoke);
            }
            if (z10) {
                return Unit.f30640a;
            }
            throw new C2381a(this);
            if (((Boolean) objInvoke).booleanValue()) {
                InterfaceC2323c interfaceC2323c = this.f8008b;
                aVar.f8009a = this;
                aVar.f8013e = null;
                aVar.f8011c = 2;
            } else {
                z10 = false;
            }
            if (z10) {
                return Unit.f30640a;
            }
            throw new C2381a(this);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final InterfaceC2322b m9132a(InterfaceC2322b interfaceC2322b, Function2 function2) {
        return new a(interfaceC2322b, function2);
    }

    /* JADX INFO: renamed from: b */
    public static final InterfaceC2322b m9133b(InterfaceC2322b interfaceC2322b, Function2 function2) {
        return new c(interfaceC2322b, function2);
    }
}
