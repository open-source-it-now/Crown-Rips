package p240U;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.AbstractC7993b;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.C8006B;
import kotlin.jvm.internal.C8007C;
import kotlin.jvm.internal.C8009E;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p190P9.AbstractC2003i;
import p190P9.AbstractC2007k;
import p190P9.AbstractC2037z;
import p190P9.InterfaceC1931B0;
import p190P9.InterfaceC1956O;
import p190P9.InterfaceC2033x;
import p226S9.AbstractC2324d;
import p226S9.InterfaceC2322b;
import p226S9.InterfaceC2323c;
import p298Y9.AbstractC3063g;
import p298Y9.InterfaceC3057a;
import p462l8.AbstractC8196a;
import p462l8.AbstractC8202g;
import p462l8.AbstractC8209n;
import p462l8.AbstractC8213r;
import p462l8.C8206k;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
import p610x8.InterfaceC9350n;

/* JADX INFO: renamed from: U.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2430k implements InterfaceC2428i {

    /* JADX INFO: renamed from: m */
    public static final a f8333m = new a(null);

    /* JADX INFO: renamed from: a */
    private final InterfaceC2413E f8334a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2424e f8335b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC1956O f8336c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC2322b f8337d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC3057a f8338e;

    /* JADX INFO: renamed from: f */
    private int f8339f;

    /* JADX INFO: renamed from: g */
    private InterfaceC1931B0 f8340g;

    /* JADX INFO: renamed from: h */
    private final C2431l f8341h;

    /* JADX INFO: renamed from: i */
    private final b f8342i;

    /* JADX INFO: renamed from: j */
    private final Lazy f8343j;

    /* JADX INFO: renamed from: k */
    private final Lazy f8344k;

    /* JADX INFO: renamed from: l */
    private final C2410B f8345l;

    /* JADX INFO: renamed from: U.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: U.k$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class b extends AbstractC2445z {

        /* JADX INFO: renamed from: c */
        private List f8346c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C2430k f8347d;

        /* JADX INFO: renamed from: U.k$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class a extends AbstractC7995d {

            /* JADX INFO: renamed from: a */
            Object f8348a;

            /* JADX INFO: renamed from: b */
            /* synthetic */ Object f8349b;

            /* JADX INFO: renamed from: d */
            int f8351d;

            a(InterfaceC8486c interfaceC8486c) {
                super(interfaceC8486c);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                this.f8349b = obj;
                this.f8351d |= Integer.MIN_VALUE;
                return b.this.mo9423b(this);
            }
        }

        /* JADX INFO: renamed from: U.k$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class C9537b extends AbstractC8004m implements Function1 {

            /* JADX INFO: renamed from: a */
            Object f8352a;

            /* JADX INFO: renamed from: b */
            Object f8353b;

            /* JADX INFO: renamed from: c */
            Object f8354c;

            /* JADX INFO: renamed from: d */
            Object f8355d;

            /* JADX INFO: renamed from: e */
            Object f8356e;

            /* JADX INFO: renamed from: f */
            int f8357f;

            /* JADX INFO: renamed from: i */
            int f8358i;

            /* JADX INFO: renamed from: n */
            final /* synthetic */ C2430k f8359n;

            /* JADX INFO: renamed from: o */
            final /* synthetic */ b f8360o;

            /* JADX INFO: renamed from: U.k$b$b$a */
            /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
            public static final class a implements InterfaceC2438s {

                /* JADX INFO: renamed from: a */
                final /* synthetic */ InterfaceC3057a f8361a;

                /* JADX INFO: renamed from: b */
                final /* synthetic */ C8006B f8362b;

                /* JADX INFO: renamed from: c */
                final /* synthetic */ C8009E f8363c;

                /* JADX INFO: renamed from: d */
                final /* synthetic */ C2430k f8364d;

                /* JADX INFO: renamed from: U.k$b$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
                static final class C9538a extends AbstractC7995d {

                    /* JADX INFO: renamed from: a */
                    Object f8365a;

                    /* JADX INFO: renamed from: b */
                    Object f8366b;

                    /* JADX INFO: renamed from: c */
                    Object f8367c;

                    /* JADX INFO: renamed from: d */
                    Object f8368d;

                    /* JADX INFO: renamed from: e */
                    Object f8369e;

                    /* JADX INFO: renamed from: f */
                    /* synthetic */ Object f8370f;

                    /* JADX INFO: renamed from: n */
                    int f8372n;

                    C9538a(InterfaceC8486c interfaceC8486c) {
                        super(interfaceC8486c);
                    }

                    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
                    public final Object invokeSuspend(Object obj) {
                        this.f8370f = obj;
                        this.f8372n |= Integer.MIN_VALUE;
                        return a.this.mo9425a(null, this);
                    }
                }

                a(InterfaceC3057a interfaceC3057a, C8006B c8006b, C8009E c8009e, C2430k c2430k) {
                    this.f8361a = interfaceC3057a;
                    this.f8362b = c8006b;
                    this.f8363c = c8009e;
                    this.f8364d = c2430k;
                }

                /* JADX WARN: Code duplicated, block: B:37:0x00b8 A[Catch: all -> 0x0056, TRY_LEAVE, TryCatch #1 {all -> 0x0056, blocks: (B:21:0x0052, B:35:0x00b0, B:37:0x00b8), top: B:53:0x0052 }] */
                /* JADX WARN: Code duplicated, block: B:40:0x00c8  */
                /* JADX WARN: Code duplicated, block: B:42:0x00cd  */
                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p240U.InterfaceC2438s
                /* JADX INFO: renamed from: a */
                public Object mo9425a(Function2 function2, InterfaceC8486c interfaceC8486c) throws Throwable {
                    C9538a c9538a;
                    InterfaceC3057a interfaceC3057a;
                    C8006B c8006b;
                    C8009E c8009e;
                    C2430k c2430k;
                    InterfaceC3057a interfaceC3057a2;
                    InterfaceC3057a interfaceC3057a3;
                    C8009E c8009e2;
                    Object obj;
                    if (interfaceC8486c instanceof C9538a) {
                        c9538a = (C9538a) interfaceC8486c;
                        int i10 = c9538a.f8372n;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c9538a.f8372n = i10 - Integer.MIN_VALUE;
                        } else {
                            c9538a = new C9538a(interfaceC8486c);
                        }
                    } else {
                        c9538a = new C9538a(interfaceC8486c);
                    }
                    Object obj2 = c9538a.f8370f;
                    Object objE = AbstractC8638b.m37196e();
                    int i11 = c9538a.f8372n;
                    try {
                        if (i11 == 0) {
                            AbstractC8209n.m35242b(obj2);
                            interfaceC3057a = this.f8361a;
                            c8006b = this.f8362b;
                            c8009e = this.f8363c;
                            c2430k = this.f8364d;
                            c9538a.f8365a = function2;
                            c9538a.f8366b = interfaceC3057a;
                            c9538a.f8367c = c8006b;
                            c9538a.f8368d = c8009e;
                            c9538a.f8369e = c2430k;
                            c9538a.f8372n = 1;
                            if (interfaceC3057a.mo11831a(null, c9538a) != objE) {
                            }
                            return objE;
                        }
                        if (i11 != 1) {
                            if (i11 != 2) {
                                if (i11 != 3) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                obj = c9538a.f8367c;
                                c8009e2 = (C8009E) c9538a.f8366b;
                                interfaceC3057a2 = (InterfaceC3057a) c9538a.f8365a;
                                try {
                                    AbstractC8209n.m35242b(obj2);
                                    c8009e2.f30725a = obj;
                                    Object obj3 = c8009e2.f30725a;
                                    interfaceC3057a2.mo11833c(null);
                                    return obj3;
                                } catch (Throwable th) {
                                    th = th;
                                    interfaceC3057a2.mo11833c(null);
                                    throw th;
                                }
                            }
                            c2430k = (C2430k) c9538a.f8367c;
                            c8009e2 = (C8009E) c9538a.f8366b;
                            interfaceC3057a3 = (InterfaceC3057a) c9538a.f8365a;
                            try {
                                AbstractC8209n.m35242b(obj2);
                                if (!Intrinsics.m34617b(obj2, c8009e2.f30725a)) {
                                    c9538a.f8365a = interfaceC3057a3;
                                    c9538a.f8366b = c8009e2;
                                    c9538a.f8367c = obj2;
                                    c9538a.f8372n = 3;
                                    if (c2430k.m9419B(obj2, false, c9538a) != objE) {
                                        obj = obj2;
                                        interfaceC3057a2 = interfaceC3057a3;
                                        c8009e2.f30725a = obj;
                                    }
                                    return objE;
                                }
                                interfaceC3057a2 = interfaceC3057a3;
                                Object obj4 = c8009e2.f30725a;
                                interfaceC3057a2.mo11833c(null);
                                return obj4;
                            } catch (Throwable th2) {
                                th = th2;
                                interfaceC3057a2 = interfaceC3057a3;
                                interfaceC3057a2.mo11833c(null);
                                throw th;
                            }
                        }
                        c2430k = (C2430k) c9538a.f8369e;
                        C8009E c8009e3 = (C8009E) c9538a.f8368d;
                        c8006b = (C8006B) c9538a.f8367c;
                        InterfaceC3057a interfaceC3057a4 = (InterfaceC3057a) c9538a.f8366b;
                        Function2 function3 = (Function2) c9538a.f8365a;
                        AbstractC8209n.m35242b(obj2);
                        c8009e = c8009e3;
                        function2 = function3;
                        interfaceC3057a = interfaceC3057a4;
                        if (c8006b.f30722a) {
                            throw new IllegalStateException("InitializerApi.updateData should not be called after initialization is complete.");
                        }
                        Object obj5 = c8009e.f30725a;
                        c9538a.f8365a = interfaceC3057a;
                        c9538a.f8366b = c8009e;
                        c9538a.f8367c = c2430k;
                        c9538a.f8368d = null;
                        c9538a.f8369e = null;
                        c9538a.f8372n = 2;
                        Object objInvoke = function2.invoke(obj5, c9538a);
                        if (objInvoke != objE) {
                            interfaceC3057a3 = interfaceC3057a;
                            obj2 = objInvoke;
                            c8009e2 = c8009e;
                            if (!Intrinsics.m34617b(obj2, c8009e2.f30725a)) {
                                c9538a.f8365a = interfaceC3057a3;
                                c9538a.f8366b = c8009e2;
                                c9538a.f8367c = obj2;
                                c9538a.f8372n = 3;
                                if (c2430k.m9419B(obj2, false, c9538a) != objE) {
                                    obj = obj2;
                                    interfaceC3057a2 = interfaceC3057a3;
                                    c8009e2.f30725a = obj;
                                }
                            } else {
                                interfaceC3057a2 = interfaceC3057a3;
                            }
                            Object obj6 = c8009e2.f30725a;
                            interfaceC3057a2.mo11833c(null);
                            return obj6;
                        }
                        return objE;
                    } catch (Throwable th3) {
                        th = th3;
                        interfaceC3057a2 = interfaceC3057a;
                        interfaceC3057a2.mo11833c(null);
                        throw th;
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C9537b(C2430k c2430k, b bVar, InterfaceC8486c interfaceC8486c) {
                super(1, interfaceC8486c);
                this.f8359n = c2430k;
                this.f8360o = bVar;
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC8486c interfaceC8486c) {
                return ((C9537b) create(interfaceC8486c)).invokeSuspend(Unit.f30640a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final InterfaceC8486c create(InterfaceC8486c interfaceC8486c) {
                return new C9537b(this.f8359n, this.f8360o, interfaceC8486c);
            }

            /* JADX WARN: Code duplicated, block: B:23:0x00af  */
            /* JADX WARN: Code duplicated, block: B:31:0x00e6  */
            /* JADX WARN: Code duplicated, block: B:35:0x00f2  */
            /* JADX WARN: Code duplicated, block: B:39:0x010d  */
            /* JADX WARN: Code duplicated, block: B:48:0x010c A[SYNTHETIC] */
            /* JADX WARN: Code duplicated, block: B:50:? A[LOOP:0: B:21:0x00a9->B:50:?, LOOP_END, SYNTHETIC] */
            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) throws C2423d {
                InterfaceC3057a interfaceC3057aM11855b;
                C8006B c8006b;
                C8009E c8009e;
                C8009E c8009e2;
                C8006B c8006b2;
                InterfaceC3057a interfaceC3057a;
                Iterator it;
                InterfaceC3057a interfaceC3057a2;
                C8006B c8006b3;
                C8009E c8009e3;
                a aVar;
                C8009E c8009e4;
                Function2 function2;
                Object obj2;
                int iHashCode;
                Object objMo9362c;
                Object obj3;
                int i10;
                Object objE = AbstractC8638b.m37196e();
                int i11 = this.f8358i;
                if (i11 == 0) {
                    AbstractC8209n.m35242b(obj);
                    interfaceC3057aM11855b = AbstractC3063g.m11855b(false, 1, null);
                    c8006b = new C8006B();
                    c8009e = new C8009E();
                    C2430k c2430k = this.f8359n;
                    this.f8352a = interfaceC3057aM11855b;
                    this.f8353b = c8006b;
                    this.f8354c = c8009e;
                    this.f8355d = c8009e;
                    this.f8358i = 1;
                    obj = c2430k.m9417y(true, this);
                    if (obj != objE) {
                        c8009e2 = c8009e;
                    }
                    return objE;
                }
                if (i11 == 1) {
                    c8009e = (C8009E) this.f8355d;
                    c8009e2 = (C8009E) this.f8354c;
                    c8006b = (C8006B) this.f8353b;
                    interfaceC3057aM11855b = (InterfaceC3057a) this.f8352a;
                    AbstractC8209n.m35242b(obj);
                } else {
                    if (i11 == 2) {
                        it = (Iterator) this.f8356e;
                        aVar = (a) this.f8355d;
                        c8009e3 = (C8009E) this.f8354c;
                        c8006b3 = (C8006B) this.f8353b;
                        interfaceC3057a2 = (InterfaceC3057a) this.f8352a;
                        AbstractC8209n.m35242b(obj);
                        while (it.hasNext()) {
                            function2 = (Function2) it.next();
                            this.f8352a = interfaceC3057a2;
                            this.f8353b = c8006b3;
                            this.f8354c = c8009e3;
                            this.f8355d = aVar;
                            this.f8356e = it;
                            this.f8358i = 2;
                            if (function2.invoke(aVar, this) == objE) {
                                return objE;
                            }
                        }
                        c8009e2 = c8009e3;
                        c8006b2 = c8006b3;
                        interfaceC3057a = interfaceC3057a2;
                        this.f8360o.f8346c = null;
                        this.f8352a = c8006b2;
                        this.f8353b = c8009e2;
                        this.f8354c = interfaceC3057a;
                        this.f8355d = null;
                        this.f8356e = null;
                        this.f8358i = 3;
                        if (interfaceC3057a.mo11831a(null, this) != objE) {
                            c8009e4 = c8009e2;
                            c8006b2.f30722a = true;
                            Unit unit = Unit.f30640a;
                            interfaceC3057a.mo11833c(null);
                            obj2 = c8009e4.f30725a;
                            if (obj2 != null) {
                            }
                            InterfaceC2439t interfaceC2439tM9411r = this.f8359n.m9411r();
                            this.f8352a = obj2;
                            this.f8353b = null;
                            this.f8354c = null;
                            this.f8357f = iHashCode;
                            this.f8358i = 4;
                            objMo9362c = interfaceC2439tM9411r.mo9362c(this);
                            if (objMo9362c != objE) {
                                obj = objMo9362c;
                                obj3 = obj2;
                                i10 = iHashCode;
                            }
                        }
                        return objE;
                    }
                    if (i11 == 3) {
                        interfaceC3057a = (InterfaceC3057a) this.f8354c;
                        c8009e4 = (C8009E) this.f8353b;
                        c8006b2 = (C8006B) this.f8352a;
                        AbstractC8209n.m35242b(obj);
                        try {
                            c8006b2.f30722a = true;
                            Unit unit2 = Unit.f30640a;
                            interfaceC3057a.mo11833c(null);
                            obj2 = c8009e4.f30725a;
                            iHashCode = obj2 != null ? obj2.hashCode() : 0;
                            InterfaceC2439t interfaceC2439tM9411r2 = this.f8359n.m9411r();
                            this.f8352a = obj2;
                            this.f8353b = null;
                            this.f8354c = null;
                            this.f8357f = iHashCode;
                            this.f8358i = 4;
                            objMo9362c = interfaceC2439tM9411r2.mo9362c(this);
                            if (objMo9362c != objE) {
                                obj = objMo9362c;
                                obj3 = obj2;
                                i10 = iHashCode;
                            }
                            return objE;
                        } catch (Throwable th) {
                            interfaceC3057a.mo11833c(null);
                            throw th;
                        }
                    }
                    if (i11 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    i10 = this.f8357f;
                    obj3 = this.f8352a;
                    AbstractC8209n.m35242b(obj);
                }
                return new C2425f(obj3, i10, ((Number) obj).intValue());
                c8009e.f30725a = ((C2425f) obj).m9382c();
                a aVar2 = new a(interfaceC3057aM11855b, c8006b, c8009e2, this.f8359n);
                List list = this.f8360o.f8346c;
                if (list != null) {
                    it = list.iterator();
                    interfaceC3057a2 = interfaceC3057aM11855b;
                    c8006b3 = c8006b;
                    c8009e3 = c8009e2;
                    aVar = aVar2;
                    while (it.hasNext()) {
                        function2 = (Function2) it.next();
                        this.f8352a = interfaceC3057a2;
                        this.f8353b = c8006b3;
                        this.f8354c = c8009e3;
                        this.f8355d = aVar;
                        this.f8356e = it;
                        this.f8358i = 2;
                        if (function2.invoke(aVar, this) == objE) {
                            return objE;
                        }
                    }
                    c8009e2 = c8009e3;
                    c8006b2 = c8006b3;
                    interfaceC3057a = interfaceC3057a2;
                } else {
                    c8006b2 = c8006b;
                    interfaceC3057a = interfaceC3057aM11855b;
                }
                this.f8360o.f8346c = null;
                this.f8352a = c8006b2;
                this.f8353b = c8009e2;
                this.f8354c = interfaceC3057a;
                this.f8355d = null;
                this.f8356e = null;
                this.f8358i = 3;
                if (interfaceC3057a.mo11831a(null, this) != objE) {
                    c8009e4 = c8009e2;
                    c8006b2.f30722a = true;
                    Unit unit3 = Unit.f30640a;
                    interfaceC3057a.mo11833c(null);
                    obj2 = c8009e4.f30725a;
                    if (obj2 != null) {
                    }
                    InterfaceC2439t interfaceC2439tM9411r3 = this.f8359n.m9411r();
                    this.f8352a = obj2;
                    this.f8353b = null;
                    this.f8354c = null;
                    this.f8357f = iHashCode;
                    this.f8358i = 4;
                    objMo9362c = interfaceC2439tM9411r3.mo9362c(this);
                    if (objMo9362c != objE) {
                        obj = objMo9362c;
                        obj3 = obj2;
                        i10 = iHashCode;
                        return new C2425f(obj3, i10, ((Number) obj).intValue());
                    }
                }
                return objE;
            }
        }

        public b(C2430k c2430k, List initTasksList) {
            Intrinsics.checkNotNullParameter(initTasksList, "initTasksList");
            this.f8347d = c2430k;
            this.f8346c = CollectionsKt.m34262T0(initTasksList);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x006d  */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0067, code lost:
        
            if (r7 == r1) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x0078, code lost:
        
            if (r7 == r1) goto L27;
         */
        @Override // p240U.AbstractC2445z
        /* JADX INFO: renamed from: b */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        protected Object mo9423b(InterfaceC8486c interfaceC8486c) throws C2423d {
            a aVar;
            C2425f c2425f;
            if (interfaceC8486c instanceof a) {
                aVar = (a) interfaceC8486c;
                int i10 = aVar.f8351d;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f8351d = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(interfaceC8486c);
                }
            } else {
                aVar = new a(interfaceC8486c);
            }
            Object objM9417y = aVar.f8349b;
            Object objE = AbstractC8638b.m37196e();
            int i11 = aVar.f8351d;
            if (i11 == 0) {
                AbstractC8209n.m35242b(objM9417y);
                List list = this.f8346c;
                if (list != null) {
                    Intrinsics.m34619d(list);
                    if (list.isEmpty()) {
                        C2430k c2430k = this.f8347d;
                        aVar.f8348a = this;
                        aVar.f8351d = 1;
                        objM9417y = c2430k.m9417y(false, aVar);
                    } else {
                        InterfaceC2439t interfaceC2439tM9411r = this.f8347d.m9411r();
                        C9537b c9537b = new C9537b(this.f8347d, this, null);
                        aVar.f8348a = this;
                        aVar.f8351d = 2;
                        objM9417y = interfaceC2439tM9411r.mo9363d(c9537b, aVar);
                    }
                } else {
                    C2430k c2430k2 = this.f8347d;
                    aVar.f8348a = this;
                    aVar.f8351d = 1;
                    objM9417y = c2430k2.m9417y(false, aVar);
                }
                return objE;
            }
            if (i11 == 1) {
                this = (b) aVar.f8348a;
                AbstractC8209n.m35242b(objM9417y);
                c2425f = (C2425f) objM9417y;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                this = (b) aVar.f8348a;
                AbstractC8209n.m35242b(objM9417y);
                c2425f = (C2425f) objM9417y;
            }
            this.f8347d.f8341h.m9446c(c2425f);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: U.k$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c extends AbstractC8033o implements Function0 {
        c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC2439t invoke() {
            return C2430k.this.m9420s().mo9369b();
        }
    }

    /* JADX INFO: renamed from: U.k$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class d extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        Object f8374a;

        /* JADX INFO: renamed from: b */
        int f8375b;

        /* JADX INFO: renamed from: c */
        private /* synthetic */ Object f8376c;

        /* JADX INFO: renamed from: U.k$d$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class a extends AbstractC8004m implements Function2 {

            /* JADX INFO: renamed from: a */
            int f8378a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ C2430k f8379b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(C2430k c2430k, InterfaceC8486c interfaceC8486c) {
                super(2, interfaceC8486c);
                this.f8379b = c2430k;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2323c interfaceC2323c, InterfaceC8486c interfaceC8486c) {
                return ((a) create(interfaceC2323c, interfaceC8486c)).invokeSuspend(Unit.f30640a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
                return new a(this.f8379b, interfaceC8486c);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                Object objE = AbstractC8638b.m37196e();
                int i10 = this.f8378a;
                if (i10 == 0) {
                    AbstractC8209n.m35242b(obj);
                    C2430k c2430k = this.f8379b;
                    this.f8378a = 1;
                    if (c2430k.m9413u(this) == objE) {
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

        /* JADX INFO: renamed from: U.k$d$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class b extends AbstractC8004m implements Function2 {

            /* JADX INFO: renamed from: a */
            int f8380a;

            /* JADX INFO: renamed from: b */
            /* synthetic */ Object f8381b;

            b(InterfaceC8486c interfaceC8486c) {
                super(2, interfaceC8486c);
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(AbstractC2412D abstractC2412D, InterfaceC8486c interfaceC8486c) {
                return ((b) create(abstractC2412D, interfaceC8486c)).invokeSuspend(Unit.f30640a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
                b bVar = new b(interfaceC8486c);
                bVar.f8381b = obj;
                return bVar;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                AbstractC8638b.m37196e();
                if (this.f8380a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                return AbstractC7993b.m34579a(!(((AbstractC2412D) this.f8381b) instanceof C2437r));
            }
        }

        /* JADX INFO: renamed from: U.k$d$c */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class c extends AbstractC8004m implements Function2 {

            /* JADX INFO: renamed from: a */
            int f8382a;

            /* JADX INFO: renamed from: b */
            /* synthetic */ Object f8383b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ AbstractC2412D f8384c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(AbstractC2412D abstractC2412D, InterfaceC8486c interfaceC8486c) {
                super(2, interfaceC8486c);
                this.f8384c = abstractC2412D;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(AbstractC2412D abstractC2412D, InterfaceC8486c interfaceC8486c) {
                return ((c) create(abstractC2412D, interfaceC8486c)).invokeSuspend(Unit.f30640a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
                c cVar = new c(this.f8384c, interfaceC8486c);
                cVar.f8383b = obj;
                return cVar;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                AbstractC8638b.m37196e();
                if (this.f8382a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                AbstractC2412D abstractC2412D = (AbstractC2412D) this.f8383b;
                return AbstractC7993b.m34579a((abstractC2412D instanceof C2425f) && abstractC2412D.m9366a() <= this.f8384c.m9366a());
            }
        }

        /* JADX INFO: renamed from: U.k$d$d, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class C9539d extends AbstractC8004m implements InterfaceC9350n {

            /* JADX INFO: renamed from: a */
            int f8385a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ C2430k f8386b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C9539d(C2430k c2430k, InterfaceC8486c interfaceC8486c) {
                super(3, interfaceC8486c);
                this.f8386b = c2430k;
            }

            @Override // p610x8.InterfaceC9350n
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object mo741k(InterfaceC2323c interfaceC2323c, Throwable th, InterfaceC8486c interfaceC8486c) {
                return new C9539d(this.f8386b, interfaceC8486c).invokeSuspend(Unit.f30640a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                Object objE = AbstractC8638b.m37196e();
                int i10 = this.f8385a;
                if (i10 == 0) {
                    AbstractC8209n.m35242b(obj);
                    C2430k c2430k = this.f8386b;
                    this.f8385a = 1;
                    if (c2430k.m9409p(this) == objE) {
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

        /* JADX INFO: renamed from: U.k$d$e */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class e implements InterfaceC2322b {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ InterfaceC2322b f8387a;

            /* JADX INFO: renamed from: U.k$d$e$a */
            /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
            public static final class a implements InterfaceC2323c {

                /* JADX INFO: renamed from: a */
                final /* synthetic */ InterfaceC2323c f8388a;

                /* JADX INFO: renamed from: U.k$d$e$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
                public static final class C9540a extends AbstractC7995d {

                    /* JADX INFO: renamed from: a */
                    /* synthetic */ Object f8389a;

                    /* JADX INFO: renamed from: b */
                    int f8390b;

                    public C9540a(InterfaceC8486c interfaceC8486c) {
                        super(interfaceC8486c);
                    }

                    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
                    public final Object invokeSuspend(Object obj) {
                        this.f8389a = obj;
                        this.f8390b |= Integer.MIN_VALUE;
                        return a.this.mo9105b(null, this);
                    }
                }

                public a(InterfaceC2323c interfaceC2323c) {
                    this.f8388a = interfaceC2323c;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // p226S9.InterfaceC2323c
                /* JADX INFO: renamed from: b */
                public final Object mo9105b(Object obj, InterfaceC8486c interfaceC8486c) throws Throwable {
                    C9540a c9540a;
                    if (interfaceC8486c instanceof C9540a) {
                        c9540a = (C9540a) interfaceC8486c;
                        int i10 = c9540a.f8390b;
                        if ((i10 & Integer.MIN_VALUE) != 0) {
                            c9540a.f8390b = i10 - Integer.MIN_VALUE;
                        } else {
                            c9540a = new C9540a(interfaceC8486c);
                        }
                    } else {
                        c9540a = new C9540a(interfaceC8486c);
                    }
                    Object obj2 = c9540a.f8389a;
                    Object objE = AbstractC8638b.m37196e();
                    int i11 = c9540a.f8390b;
                    if (i11 == 0) {
                        AbstractC8209n.m35242b(obj2);
                        InterfaceC2323c interfaceC2323c = this.f8388a;
                        AbstractC2412D abstractC2412D = (AbstractC2412D) obj;
                        if (abstractC2412D instanceof C2443x) {
                            throw ((C2443x) abstractC2412D).m9468b();
                        }
                        if (!(abstractC2412D instanceof C2425f)) {
                            if (abstractC2412D instanceof C2437r ? true : abstractC2412D instanceof C2416H) {
                                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                            }
                            throw new C8206k();
                        }
                        Object objM9382c = ((C2425f) abstractC2412D).m9382c();
                        c9540a.f8390b = 1;
                        if (interfaceC2323c.mo9105b(objM9382c, c9540a) == objE) {
                            return objE;
                        }
                    } else {
                        if (i11 != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC8209n.m35242b(obj2);
                    }
                    return Unit.f30640a;
                }
            }

            public e(InterfaceC2322b interfaceC2322b) {
                this.f8387a = interfaceC2322b;
            }

            @Override // p226S9.InterfaceC2322b
            /* JADX INFO: renamed from: a */
            public Object mo9103a(InterfaceC2323c interfaceC2323c, InterfaceC8486c interfaceC8486c) {
                Object objMo9103a = this.f8387a.mo9103a(new a(interfaceC2323c), interfaceC8486c);
                return objMo9103a == AbstractC8638b.m37196e() ? objMo9103a : Unit.f30640a;
            }
        }

        d(InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2323c interfaceC2323c, InterfaceC8486c interfaceC8486c) {
            return ((d) create(interfaceC2323c, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            d dVar = C2430k.this.new d(interfaceC8486c);
            dVar.f8376c = obj;
            return dVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:32:0x00bb, code lost:
        
            if (p226S9.AbstractC2324d.m9112g(r1, r9, r8) == r0) goto L33;
         */
        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            InterfaceC2323c interfaceC2323c;
            AbstractC2412D abstractC2412D;
            InterfaceC2323c interfaceC2323c2;
            AbstractC2412D abstractC2412D2;
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f8375b;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                InterfaceC2323c interfaceC2323c3 = (InterfaceC2323c) this.f8376c;
                C2430k c2430k = C2430k.this;
                this.f8376c = interfaceC2323c3;
                this.f8375b = 1;
                Object objM9418z = c2430k.m9418z(false, this);
                if (objM9418z != objE) {
                    interfaceC2323c = interfaceC2323c3;
                    obj = objM9418z;
                }
                return objE;
            }
            if (i10 == 1) {
                interfaceC2323c = (InterfaceC2323c) this.f8376c;
                AbstractC8209n.m35242b(obj);
            } else if (i10 == 2) {
                abstractC2412D2 = (AbstractC2412D) this.f8374a;
                interfaceC2323c2 = (InterfaceC2323c) this.f8376c;
                AbstractC8209n.m35242b(obj);
                abstractC2412D = abstractC2412D2;
                interfaceC2323c = interfaceC2323c2;
                InterfaceC2322b interfaceC2322bM9116k = AbstractC2324d.m9116k(new e(AbstractC2324d.m9110e(AbstractC2324d.m9118m(AbstractC2324d.m9117l(C2430k.this.f8341h.m9445b(), new a(C2430k.this, null)), new b(null)), new c(abstractC2412D, null))), new C9539d(C2430k.this, null));
                this.f8376c = null;
                this.f8374a = null;
                this.f8375b = 3;
            } else {
                if (i10 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            return Unit.f30640a;
            abstractC2412D = (AbstractC2412D) obj;
            if (abstractC2412D instanceof C2425f) {
                Object objM9382c = ((C2425f) abstractC2412D).m9382c();
                this.f8376c = interfaceC2323c;
                this.f8374a = abstractC2412D;
                this.f8375b = 2;
                if (interfaceC2323c.mo9105b(objM9382c, this) != objE) {
                    interfaceC2323c2 = interfaceC2323c;
                    abstractC2412D2 = abstractC2412D;
                    abstractC2412D = abstractC2412D2;
                    interfaceC2323c = interfaceC2323c2;
                    InterfaceC2322b interfaceC2322bM9116k2 = AbstractC2324d.m9116k(new e(AbstractC2324d.m9110e(AbstractC2324d.m9118m(AbstractC2324d.m9117l(C2430k.this.f8341h.m9445b(), new a(C2430k.this, null)), new b(null)), new c(abstractC2412D, null))), new C9539d(C2430k.this, null));
                    this.f8376c = null;
                    this.f8374a = null;
                    this.f8375b = 3;
                }
            } else {
                if (abstractC2412D instanceof C2416H) {
                    throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                }
                if (abstractC2412D instanceof C2443x) {
                    throw ((C2443x) abstractC2412D).m9468b();
                }
                if (abstractC2412D instanceof C2437r) {
                    return Unit.f30640a;
                }
                InterfaceC2322b interfaceC2322bM9116k3 = AbstractC2324d.m9116k(new e(AbstractC2324d.m9110e(AbstractC2324d.m9118m(AbstractC2324d.m9117l(C2430k.this.f8341h.m9445b(), new a(C2430k.this, null)), new b(null)), new c(abstractC2412D, null))), new C9539d(C2430k.this, null));
                this.f8376c = null;
                this.f8374a = null;
                this.f8375b = 3;
            }
            return objE;
        }
    }

    /* JADX INFO: renamed from: U.k$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class e extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f8392a;

        /* JADX INFO: renamed from: b */
        Object f8393b;

        /* JADX INFO: renamed from: c */
        /* synthetic */ Object f8394c;

        /* JADX INFO: renamed from: e */
        int f8396e;

        e(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f8394c = obj;
            this.f8396e |= Integer.MIN_VALUE;
            return C2430k.this.m9409p(this);
        }
    }

    /* JADX INFO: renamed from: U.k$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class f extends AbstractC8004m implements Function1 {

        /* JADX INFO: renamed from: a */
        int f8397a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Function1 f8398b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(Function1 function1, InterfaceC8486c interfaceC8486c) {
            super(1, interfaceC8486c);
            this.f8398b = function1;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC8486c interfaceC8486c) {
            return ((f) create(interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(InterfaceC8486c interfaceC8486c) {
            return new f(this.f8398b, interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f8397a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                return obj;
            }
            AbstractC8209n.m35242b(obj);
            Function1 function1 = this.f8398b;
            this.f8397a = 1;
            Object objInvoke = function1.invoke(this);
            return objInvoke == objE ? objE : objInvoke;
        }
    }

    /* JADX INFO: renamed from: U.k$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class g extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f8399a;

        /* JADX INFO: renamed from: b */
        Object f8400b;

        /* JADX INFO: renamed from: c */
        Object f8401c;

        /* JADX INFO: renamed from: d */
        /* synthetic */ Object f8402d;

        /* JADX INFO: renamed from: f */
        int f8404f;

        g(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f8402d = obj;
            this.f8404f |= Integer.MIN_VALUE;
            return C2430k.this.m9412t(null, this);
        }
    }

    /* JADX INFO: renamed from: U.k$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class h extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f8405a;

        /* JADX INFO: renamed from: b */
        Object f8406b;

        /* JADX INFO: renamed from: c */
        /* synthetic */ Object f8407c;

        /* JADX INFO: renamed from: e */
        int f8409e;

        h(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f8407c = obj;
            this.f8409e |= Integer.MIN_VALUE;
            return C2430k.this.m9413u(this);
        }
    }

    /* JADX INFO: renamed from: U.k$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class i extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f8410a;

        /* JADX INFO: renamed from: U.k$i$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class a implements InterfaceC2323c {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ C2430k f8412a;

            a(C2430k c2430k) {
                this.f8412a = c2430k;
            }

            @Override // p226S9.InterfaceC2323c
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object mo9105b(Unit unit, InterfaceC8486c interfaceC8486c) {
                if (this.f8412a.f8341h.m9444a() instanceof C2437r) {
                    return Unit.f30640a;
                }
                Object objM9415w = this.f8412a.m9415w(true, interfaceC8486c);
                return objM9415w == AbstractC8638b.m37196e() ? objM9415w : Unit.f30640a;
            }
        }

        i(InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return C2430k.this.new i(interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((i) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x004b, code lost:
        
            if (r5.mo9103a(r1, r4) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f8410a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                b bVar = C2430k.this.f8342i;
                this.f8410a = 1;
                if (bVar.m9469a(this) != objE) {
                }
                return objE;
            }
            if (i10 == 1) {
                AbstractC8209n.m35242b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            return Unit.f30640a;
            InterfaceC2322b interfaceC2322bM9109d = AbstractC2324d.m9109d(C2430k.this.m9411r().mo9364e());
            a aVar = new a(C2430k.this);
            this.f8410a = 2;
        }
    }

    /* JADX INFO: renamed from: U.k$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class j extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f8413a;

        /* JADX INFO: renamed from: b */
        int f8414b;

        /* JADX INFO: renamed from: c */
        /* synthetic */ Object f8415c;

        /* JADX INFO: renamed from: e */
        int f8417e;

        j(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f8415c = obj;
            this.f8417e |= Integer.MIN_VALUE;
            return C2430k.this.m9414v(this);
        }
    }

    /* JADX INFO: renamed from: U.k$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class k extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f8418a;

        /* JADX INFO: renamed from: b */
        Object f8419b;

        /* JADX INFO: renamed from: c */
        boolean f8420c;

        /* JADX INFO: renamed from: d */
        /* synthetic */ Object f8421d;

        /* JADX INFO: renamed from: f */
        int f8423f;

        k(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f8421d = obj;
            this.f8423f |= Integer.MIN_VALUE;
            return C2430k.this.m9415w(false, this);
        }
    }

    /* JADX INFO: renamed from: U.k$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class l extends AbstractC8004m implements Function1 {

        /* JADX INFO: renamed from: a */
        Object f8424a;

        /* JADX INFO: renamed from: b */
        int f8425b;

        l(InterfaceC8486c interfaceC8486c) {
            super(1, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC8486c interfaceC8486c) {
            return ((l) create(interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(InterfaceC8486c interfaceC8486c) {
            return C2430k.this.new l(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Throwable th;
            AbstractC2412D c2443x;
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f8425b;
            try {
                if (i10 == 0) {
                    AbstractC8209n.m35242b(obj);
                    C2430k c2430k = C2430k.this;
                    this.f8425b = 1;
                    obj = c2430k.m9417y(true, this);
                    if (obj == objE) {
                        return objE;
                    }
                } else {
                    if (i10 != 1) {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        th = (Throwable) this.f8424a;
                        AbstractC8209n.m35242b(obj);
                        c2443x = new C2443x(th, ((Number) obj).intValue());
                        return AbstractC8213r.m35247a(c2443x, AbstractC7993b.m34579a(true));
                    }
                    AbstractC8209n.m35242b(obj);
                }
                c2443x = (AbstractC2412D) obj;
            } catch (Throwable th2) {
                InterfaceC2439t interfaceC2439tM9411r = C2430k.this.m9411r();
                this.f8424a = th2;
                this.f8425b = 2;
                Object objMo9362c = interfaceC2439tM9411r.mo9362c(this);
                if (objMo9362c != objE) {
                    obj = objMo9362c;
                    th = th2;
                }
                return objE;
            }
            return AbstractC8213r.m35247a(c2443x, AbstractC7993b.m34579a(true));
        }
    }

    /* JADX INFO: renamed from: U.k$m */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class m extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        Object f8427a;

        /* JADX INFO: renamed from: b */
        int f8428b;

        /* JADX INFO: renamed from: c */
        /* synthetic */ boolean f8429c;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ int f8431e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(int i10, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f8431e = i10;
        }

        /* JADX INFO: renamed from: a */
        public final Object m9435a(boolean z10, InterfaceC8486c interfaceC8486c) {
            return ((m) create(Boolean.valueOf(z10), interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            m mVar = C2430k.this.new m(this.f8431e, interfaceC8486c);
            mVar.f8429c = ((Boolean) obj).booleanValue();
            return mVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m9435a(((Boolean) obj).booleanValue(), (InterfaceC8486c) obj2);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r1v0, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [boolean] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v12 */
        /* JADX WARN: Type inference failed for: r1v13 */
        /* JADX WARN: Type inference failed for: r1v2, types: [boolean] */
        /* JADX WARN: Type inference failed for: r1v3 */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r1v9 */
        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            int iIntValue;
            Throwable th;
            boolean z10;
            AbstractC2412D c2443x;
            ?? r10;
            ?? r11;
            Object objE = AbstractC8638b.m37196e();
            ?? r12 = this.f8428b;
            try {
                if (r12 == 0) {
                    AbstractC8209n.m35242b(obj);
                    boolean z11 = this.f8429c;
                    C2430k c2430k = C2430k.this;
                    this.f8429c = z11;
                    this.f8428b = 1;
                    obj = c2430k.m9417y(z11, this);
                    r12 = z11;
                    if (obj == objE) {
                        return objE;
                    }
                } else {
                    if (r12 != 1) {
                        if (r12 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        z10 = this.f8429c;
                        th = (Throwable) this.f8427a;
                        AbstractC8209n.m35242b(obj);
                        iIntValue = ((Number) obj).intValue();
                        r11 = z10;
                        c2443x = new C2443x(th, iIntValue);
                        r10 = r11;
                        return AbstractC8213r.m35247a(c2443x, AbstractC7993b.m34579a(r10));
                    }
                    boolean z12 = this.f8429c;
                    AbstractC8209n.m35242b(obj);
                    r12 = z12;
                }
                c2443x = (AbstractC2412D) obj;
                r10 = r12;
            } catch (Throwable th2) {
                if (r12 != 0) {
                    InterfaceC2439t interfaceC2439tM9411r = C2430k.this.m9411r();
                    this.f8427a = th2;
                    this.f8429c = r12;
                    this.f8428b = 2;
                    Object objMo9362c = interfaceC2439tM9411r.mo9362c(this);
                    if (objMo9362c != objE) {
                        obj = objMo9362c;
                        th = th2;
                        z10 = r12 == true ? 1 : 0;
                    }
                    return objE;
                }
                iIntValue = this.f8431e;
                th = th2;
                r11 = r12;
            }
            return AbstractC8213r.m35247a(c2443x, AbstractC7993b.m34579a(r10));
        }
    }

    /* JADX INFO: renamed from: U.k$n */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class n extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f8432a;

        /* JADX INFO: renamed from: b */
        Object f8433b;

        /* JADX INFO: renamed from: c */
        Object f8434c;

        /* JADX INFO: renamed from: d */
        Object f8435d;

        /* JADX INFO: renamed from: e */
        boolean f8436e;

        /* JADX INFO: renamed from: f */
        int f8437f;

        /* JADX INFO: renamed from: i */
        /* synthetic */ Object f8438i;

        /* JADX INFO: renamed from: o */
        int f8440o;

        n(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f8438i = obj;
            this.f8440o |= Integer.MIN_VALUE;
            return C2430k.this.m9417y(false, this);
        }
    }

    /* JADX INFO: renamed from: U.k$o */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class o extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        Object f8441a;

        /* JADX INFO: renamed from: b */
        int f8442b;

        /* JADX INFO: renamed from: c */
        /* synthetic */ boolean f8443c;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ int f8445e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o(int i10, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f8445e = i10;
        }

        /* JADX INFO: renamed from: a */
        public final Object m9436a(boolean z10, InterfaceC8486c interfaceC8486c) {
            return ((o) create(Boolean.valueOf(z10), interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            o oVar = C2430k.this.new o(this.f8445e, interfaceC8486c);
            oVar.f8443c = ((Boolean) obj).booleanValue();
            return oVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            return m9436a(((Boolean) obj).booleanValue(), (InterfaceC8486c) obj2);
        }

        /* JADX WARN: Code duplicated, block: B:22:0x005a  */
        /* JADX WARN: Code duplicated, block: B:23:0x005f  */
        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            boolean z10;
            int iIntValue;
            Object obj2;
            int iHashCode;
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f8442b;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                z10 = this.f8443c;
                C2430k c2430k = C2430k.this;
                this.f8443c = z10;
                this.f8442b = 1;
                obj = c2430k.m9416x(this);
                if (obj != objE) {
                }
                return objE;
            }
            if (i10 == 1) {
                z10 = this.f8443c;
                AbstractC8209n.m35242b(obj);
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                obj2 = this.f8441a;
                AbstractC8209n.m35242b(obj);
            }
            iIntValue = ((Number) obj).intValue();
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            return new C2425f(obj2, iHashCode, iIntValue);
            if (z10) {
                InterfaceC2439t interfaceC2439tM9411r = C2430k.this.m9411r();
                this.f8441a = obj;
                this.f8442b = 2;
                Object objMo9362c = interfaceC2439tM9411r.mo9362c(this);
                if (objMo9362c != objE) {
                    Object obj3 = obj;
                    obj = objMo9362c;
                    obj2 = obj3;
                    iIntValue = ((Number) obj).intValue();
                }
                return objE;
            }
            Object obj4 = obj;
            iIntValue = this.f8445e;
            obj2 = obj4;
            if (obj2 != null) {
                iHashCode = obj2.hashCode();
            } else {
                iHashCode = 0;
            }
            return new C2425f(obj2, iHashCode, iIntValue);
        }
    }

    /* JADX INFO: renamed from: U.k$p */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class p extends AbstractC8004m implements Function1 {

        /* JADX INFO: renamed from: a */
        Object f8446a;

        /* JADX INFO: renamed from: b */
        int f8447b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ C8009E f8448c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C2430k f8449d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ C8007C f8450e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        p(C8009E c8009e, C2430k c2430k, C8007C c8007c, InterfaceC8486c interfaceC8486c) {
            super(1, interfaceC8486c);
            this.f8448c = c8009e;
            this.f8449d = c2430k;
            this.f8450e = c8007c;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC8486c interfaceC8486c) {
            return ((p) create(interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(InterfaceC8486c interfaceC8486c) {
            return new p(this.f8448c, this.f8449d, this.f8450e, interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            C8007C c8007c;
            C8009E c8009e;
            C8007C c8007c2;
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f8447b;
            try {
                if (i10 == 0) {
                    AbstractC8209n.m35242b(obj);
                    c8009e = this.f8448c;
                    C2430k c2430k = this.f8449d;
                    this.f8446a = c8009e;
                    this.f8447b = 1;
                    obj = c2430k.m9416x(this);
                    if (obj == objE) {
                    }
                    return objE;
                }
                if (i10 == 1) {
                    c8009e = (C8009E) this.f8446a;
                    AbstractC8209n.m35242b(obj);
                } else {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        c8007c = (C8007C) this.f8446a;
                        AbstractC8209n.m35242b(obj);
                        c8007c.f30723a = ((Number) obj).intValue();
                        return Unit.f30640a;
                    }
                    c8007c2 = (C8007C) this.f8446a;
                    AbstractC8209n.m35242b(obj);
                }
                c8007c2.f30723a = ((Number) obj).intValue();
                return Unit.f30640a;
                c8009e.f30725a = obj;
                c8007c2 = this.f8450e;
                InterfaceC2439t interfaceC2439tM9411r = this.f8449d.m9411r();
                this.f8446a = c8007c2;
                this.f8447b = 2;
                obj = interfaceC2439tM9411r.mo9362c(this);
                if (obj == objE) {
                    return objE;
                }
                c8007c2.f30723a = ((Number) obj).intValue();
            } catch (C2423d unused) {
                C8007C c8007c3 = this.f8450e;
                C2430k c2430k2 = this.f8449d;
                Object obj2 = this.f8448c.f30725a;
                this.f8446a = c8007c3;
                this.f8447b = 3;
                Object objM9419B = c2430k2.m9419B(obj2, true, this);
                if (objM9419B != objE) {
                    obj = objM9419B;
                    c8007c = c8007c3;
                }
                return objE;
            }
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: U.k$q */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class q extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f8451a;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ boolean f8453c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        q(boolean z10, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f8453c = z10;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return C2430k.this.new q(this.f8453c, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((q) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x004f, code lost:
        
            if (r5 == r0) goto L20;
         */
        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f8451a;
            try {
                if (i10 != 0) {
                    if (i10 == 1) {
                        AbstractC8209n.m35242b(obj);
                    } else {
                        if (i10 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        AbstractC8209n.m35242b(obj);
                    }
                    return (AbstractC2412D) obj;
                }
                AbstractC8209n.m35242b(obj);
                if (C2430k.this.f8341h.m9444a() instanceof C2437r) {
                    return C2430k.this.f8341h.m9444a();
                }
                C2430k c2430k = C2430k.this;
                this.f8451a = 1;
                if (c2430k.m9414v(this) != objE) {
                }
                return objE;
                C2430k c2430k2 = C2430k.this;
                boolean z10 = this.f8453c;
                this.f8451a = 2;
                obj = c2430k2.m9415w(z10, this);
            } catch (Throwable th) {
                return new C2443x(th, -1);
            }
        }
    }

    /* JADX INFO: renamed from: U.k$r */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class r extends AbstractC8033o implements Function0 {
        r() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC2414F invoke() {
            return C2430k.this.f8334a.mo9367a();
        }
    }

    /* JADX INFO: renamed from: U.k$s */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class s extends AbstractC8004m implements Function1 {

        /* JADX INFO: renamed from: a */
        Object f8455a;

        /* JADX INFO: renamed from: b */
        int f8456b;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ CoroutineContext f8458d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ Function2 f8459e;

        /* JADX INFO: renamed from: U.k$s$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class a extends AbstractC8004m implements Function2 {

            /* JADX INFO: renamed from: a */
            int f8460a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Function2 f8461b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ C2425f f8462c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(Function2 function2, C2425f c2425f, InterfaceC8486c interfaceC8486c) {
                super(2, interfaceC8486c);
                this.f8461b = function2;
                this.f8462c = c2425f;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
                return new a(this.f8461b, this.f8462c, interfaceC8486c);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
                return ((a) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                Object objE = AbstractC8638b.m37196e();
                int i10 = this.f8460a;
                if (i10 != 0) {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC8209n.m35242b(obj);
                    return obj;
                }
                AbstractC8209n.m35242b(obj);
                Function2 function2 = this.f8461b;
                Object objM9382c = this.f8462c.m9382c();
                this.f8460a = 1;
                Object objInvoke = function2.invoke(objM9382c, this);
                return objInvoke == objE ? objE : objInvoke;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        s(CoroutineContext coroutineContext, Function2 function2, InterfaceC8486c interfaceC8486c) {
            super(1, interfaceC8486c);
            this.f8458d = coroutineContext;
            this.f8459e = function2;
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC8486c interfaceC8486c) {
            return ((s) create(interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(InterfaceC8486c interfaceC8486c) {
            return C2430k.this.new s(this.f8458d, this.f8459e, interfaceC8486c);
        }

        /* JADX WARN: Code duplicated, block: B:21:0x005e  */
        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) throws C2423d {
            C2425f c2425f;
            C2430k c2430k;
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f8456b;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                C2430k c2430k2 = C2430k.this;
                this.f8456b = 1;
                obj = c2430k2.m9417y(true, this);
                if (obj != objE) {
                }
                return objE;
            }
            if (i10 == 1) {
                AbstractC8209n.m35242b(obj);
            } else {
                if (i10 != 2) {
                    if (i10 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    Object obj2 = this.f8455a;
                    AbstractC8209n.m35242b(obj);
                    return obj2;
                }
                c2425f = (C2425f) this.f8455a;
                AbstractC8209n.m35242b(obj);
            }
            c2425f.m9381b();
            if (!Intrinsics.m34617b(c2425f.m9382c(), obj)) {
                c2430k = C2430k.this;
                this.f8455a = obj;
                this.f8456b = 3;
                if (c2430k.m9419B(obj, true, this) == objE) {
                    return objE;
                }
            }
            return obj;
            c2425f = (C2425f) obj;
            CoroutineContext coroutineContext = this.f8458d;
            a aVar = new a(this.f8459e, c2425f, null);
            this.f8455a = c2425f;
            this.f8456b = 2;
            obj = AbstractC2003i.m7749g(coroutineContext, aVar, this);
            if (obj != objE) {
                c2425f.m9381b();
                if (!Intrinsics.m34617b(c2425f.m9382c(), obj)) {
                    c2430k = C2430k.this;
                    this.f8455a = obj;
                    this.f8456b = 3;
                    if (c2430k.m9419B(obj, true, this) == objE) {
                    }
                }
                return obj;
            }
            return objE;
        }
    }

    /* JADX INFO: renamed from: U.k$t */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class t extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f8463a;

        /* JADX INFO: renamed from: b */
        private /* synthetic */ Object f8464b;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Function2 f8466d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        t(Function2 function2, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f8466d = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            t tVar = C2430k.this.new t(this.f8466d, interfaceC8486c);
            tVar.f8464b = obj;
            return tVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((t) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f8463a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                return obj;
            }
            AbstractC8209n.m35242b(obj);
            InterfaceC1956O interfaceC1956O = (InterfaceC1956O) this.f8464b;
            InterfaceC2033x interfaceC2033xM7851b = AbstractC2037z.m7851b(null, 1, null);
            C2430k.this.f8345l.m9358e(new AbstractC2442w.a(this.f8466d, interfaceC2033xM7851b, C2430k.this.f8341h.m9444a(), interfaceC1956O.getCoroutineContext()));
            this.f8463a = 1;
            Object objAwait = interfaceC2033xM7851b.await(this);
            return objAwait == objE ? objE : objAwait;
        }
    }

    /* JADX INFO: renamed from: U.k$u */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class u extends AbstractC8033o implements Function1 {
        u() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m9440a(Throwable th) {
            if (th != null) {
                C2430k.this.f8341h.m9446c(new C2437r(th));
            }
            if (C2430k.this.f8343j.mo34228d()) {
                C2430k.this.m9420s().close();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            m9440a((Throwable) obj);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: U.k$v */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class v extends AbstractC8033o implements Function2 {

        /* JADX INFO: renamed from: a */
        public static final v f8468a = new v();

        v() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m9441a(AbstractC2442w.a msg, Throwable th) {
            Intrinsics.checkNotNullParameter(msg, "msg");
            InterfaceC2033x interfaceC2033xM9464a = msg.m9464a();
            if (th == null) {
                th = new CancellationException("DataStore scope was cancelled before updateData could complete");
            }
            interfaceC2033xM9464a.mo7849p(th);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m9441a((AbstractC2442w.a) obj, (Throwable) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: U.k$w */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class w extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f8469a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f8470b;

        w(InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AbstractC2442w.a aVar, InterfaceC8486c interfaceC8486c) {
            return ((w) create(aVar, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            w wVar = C2430k.this.new w(interfaceC8486c);
            wVar.f8470b = obj;
            return wVar;
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f8469a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                AbstractC2442w.a aVar = (AbstractC2442w.a) this.f8470b;
                C2430k c2430k = C2430k.this;
                this.f8469a = 1;
                if (c2430k.m9412t(aVar, this) == objE) {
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

    /* JADX INFO: renamed from: U.k$x */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class x extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f8472a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f8473b;

        /* JADX INFO: renamed from: d */
        int f8475d;

        x(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f8473b = obj;
            this.f8475d |= Integer.MIN_VALUE;
            return C2430k.this.m9419B(null, false, this);
        }
    }

    /* JADX INFO: renamed from: U.k$y */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class y extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        Object f8476a;

        /* JADX INFO: renamed from: b */
        int f8477b;

        /* JADX INFO: renamed from: c */
        private /* synthetic */ Object f8478c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C8007C f8479d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ C2430k f8480e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ Object f8481f;

        /* JADX INFO: renamed from: i */
        final /* synthetic */ boolean f8482i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        y(C8007C c8007c, C2430k c2430k, Object obj, boolean z10, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f8479d = c8007c;
            this.f8480e = c2430k;
            this.f8481f = obj;
            this.f8482i = z10;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC2419K interfaceC2419K, InterfaceC8486c interfaceC8486c) {
            return ((y) create(interfaceC2419K, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            y yVar = new y(this.f8479d, this.f8480e, this.f8481f, this.f8482i, interfaceC8486c);
            yVar.f8478c = obj;
            return yVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x005a, code lost:
        
            if (r3.mo9374d(r7, r6) == r0) goto L16;
         */
        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            C8007C c8007c;
            InterfaceC2419K interfaceC2419K;
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f8477b;
            if (i10 != 0) {
                if (i10 == 1) {
                    c8007c = (C8007C) this.f8476a;
                    interfaceC2419K = (InterfaceC2419K) this.f8478c;
                    AbstractC8209n.m35242b(obj);
                } else {
                    if (i10 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    AbstractC8209n.m35242b(obj);
                }
                if (this.f8482i) {
                    C2431l c2431l = this.f8480e.f8341h;
                    Object obj2 = this.f8481f;
                    c2431l.m9446c(new C2425f(obj2, obj2 != null ? obj2.hashCode() : 0, this.f8479d.f30723a));
                }
                return Unit.f30640a;
            }
            AbstractC8209n.m35242b(obj);
            InterfaceC2419K interfaceC2419K2 = (InterfaceC2419K) this.f8478c;
            c8007c = this.f8479d;
            InterfaceC2439t interfaceC2439tM9411r = this.f8480e.m9411r();
            this.f8478c = interfaceC2419K2;
            this.f8476a = c8007c;
            this.f8477b = 1;
            Object objMo9361b = interfaceC2439tM9411r.mo9361b(this);
            if (objMo9361b != objE) {
                interfaceC2419K = interfaceC2419K2;
                obj = objMo9361b;
            }
            return objE;
            c8007c.f30723a = ((Number) obj).intValue();
            Object obj3 = this.f8481f;
            this.f8478c = null;
            this.f8476a = null;
            this.f8477b = 2;
        }
    }

    public C2430k(InterfaceC2413E storage, List initTasksList, InterfaceC2424e corruptionHandler, InterfaceC1956O scope) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(initTasksList, "initTasksList");
        Intrinsics.checkNotNullParameter(corruptionHandler, "corruptionHandler");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f8334a = storage;
        this.f8335b = corruptionHandler;
        this.f8336c = scope;
        this.f8337d = AbstractC2324d.m9115j(new d(null));
        this.f8338e = AbstractC3063g.m11855b(false, 1, null);
        this.f8341h = new C2431l();
        this.f8342i = new b(this, initTasksList);
        this.f8343j = AbstractC8202g.m35228a(new r());
        this.f8344k = AbstractC8202g.m35228a(new c());
        this.f8345l = new C2410B(scope, new u(), v.f8468a, new w(null));
    }

    /* JADX INFO: renamed from: A */
    private final Object m9394A(Function2 function2, CoroutineContext coroutineContext, InterfaceC8486c interfaceC8486c) {
        return m9411r().mo9363d(new s(coroutineContext, function2, null), interfaceC8486c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: p */
    public final Object m9409p(InterfaceC8486c interfaceC8486c) {
        e eVar;
        InterfaceC3057a interfaceC3057a;
        if (interfaceC8486c instanceof e) {
            eVar = (e) interfaceC8486c;
            int i10 = eVar.f8396e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f8396e = i10 - Integer.MIN_VALUE;
            } else {
                eVar = new e(interfaceC8486c);
            }
        } else {
            eVar = new e(interfaceC8486c);
        }
        Object obj = eVar.f8394c;
        Object objE = AbstractC8638b.m37196e();
        int i11 = eVar.f8396e;
        if (i11 == 0) {
            AbstractC8209n.m35242b(obj);
            interfaceC3057a = this.f8338e;
            eVar.f8392a = this;
            eVar.f8393b = interfaceC3057a;
            eVar.f8396e = 1;
            if (interfaceC3057a.mo11831a(null, eVar) == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            InterfaceC3057a interfaceC3057a2 = (InterfaceC3057a) eVar.f8393b;
            C2430k c2430k = (C2430k) eVar.f8392a;
            AbstractC8209n.m35242b(obj);
            interfaceC3057a = interfaceC3057a2;
            this = c2430k;
        }
        try {
            int i12 = this.f8339f - 1;
            this.f8339f = i12;
            if (i12 == 0) {
                InterfaceC1931B0 interfaceC1931B0 = this.f8340g;
                if (interfaceC1931B0 != null) {
                    InterfaceC1931B0.a.m7488b(interfaceC1931B0, null, 1, null);
                }
                this.f8340g = null;
            }
            Unit unit = Unit.f30640a;
            return Unit.f30640a;
        } finally {
            interfaceC3057a.mo11833c(null);
        }
    }

    /* JADX INFO: renamed from: q */
    private final Object m9410q(boolean z10, Function1 function1, InterfaceC8486c interfaceC8486c) {
        return z10 ? function1.invoke(interfaceC8486c) : m9411r().mo9363d(new f(function1, null), interfaceC8486c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public final InterfaceC2439t m9411r() {
        return (InterfaceC2439t) this.f8344k.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b2, code lost:
    
        if (r8 == r1) goto L44;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [U.k, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v14 */
    /* JADX WARN: Type inference failed for: r8v15, types: [U.k] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v23 */
    /* JADX WARN: Type inference failed for: r8v24 */
    /* JADX WARN: Type inference failed for: r8v25 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v3, types: [P9.x] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX INFO: renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m9412t(AbstractC2442w.a aVar, InterfaceC8486c interfaceC8486c) {
        g gVar;
        Object objM35233b;
        ?? r10;
        InterfaceC2033x interfaceC2033xM9464a;
        Object objM9394A;
        ?? r11;
        if (interfaceC8486c instanceof g) {
            gVar = (g) interfaceC8486c;
            int i10 = gVar.f8404f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                gVar.f8404f = i10 - Integer.MIN_VALUE;
            } else {
                gVar = new g(interfaceC8486c);
            }
        } else {
            gVar = new g(interfaceC8486c);
        }
        Object obj = gVar.f8402d;
        Object objE = AbstractC8638b.m37196e();
        int i11 = gVar.f8404f;
        boolean z10 = true;
        try {
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 == 2) {
                        InterfaceC2033x interfaceC2033x = (InterfaceC2033x) gVar.f8401c;
                        C2430k c2430k = (C2430k) gVar.f8400b;
                        AbstractC2442w.a aVar2 = (AbstractC2442w.a) gVar.f8399a;
                        AbstractC8209n.m35242b(obj);
                        interfaceC2033xM9464a = interfaceC2033x;
                        r11 = c2430k;
                        aVar = aVar2;
                    } else if (i11 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                InterfaceC2033x interfaceC2033x2 = (InterfaceC2033x) gVar.f8399a;
                AbstractC8209n.m35242b(obj);
                this = interfaceC2033x2;
                objM35233b = C8208m.m35233b(obj);
                r10 = this;
                AbstractC2037z.m7852c(r10, objM35233b);
                return Unit.f30640a;
            }
            AbstractC8209n.m35242b(obj);
            interfaceC2033xM9464a = aVar.m9464a();
            try {
                C8208m.a aVar3 = C8208m.f31136b;
                AbstractC2412D abstractC2412DM9444a = this.f8341h.m9444a();
                if (abstractC2412DM9444a instanceof C2425f) {
                    Function2 function2M9467d = aVar.m9467d();
                    CoroutineContext coroutineContextM9465b = aVar.m9465b();
                    gVar.f8399a = interfaceC2033xM9464a;
                    gVar.f8404f = 1;
                    objM9394A = m9394A(function2M9467d, coroutineContextM9465b, gVar);
                    if (objM9394A == objE) {
                    }
                    InterfaceC2033x interfaceC2033x3 = interfaceC2033xM9464a;
                    obj = objM9394A;
                    this = interfaceC2033x3;
                    objM35233b = C8208m.m35233b(obj);
                    r10 = this;
                    AbstractC2037z.m7852c(r10, objM35233b);
                    return Unit.f30640a;
                }
                if (!(abstractC2412DM9444a instanceof C2443x)) {
                    z10 = abstractC2412DM9444a instanceof C2416H;
                }
                if (!z10) {
                    if (abstractC2412DM9444a instanceof C2437r) {
                        throw ((C2437r) abstractC2412DM9444a).m9461b();
                    }
                    throw new C8206k();
                }
                if (abstractC2412DM9444a != aVar.m9466c()) {
                    Intrinsics.m34620e(abstractC2412DM9444a, "null cannot be cast to non-null type androidx.datastore.core.ReadException<T of androidx.datastore.core.DataStoreImpl.handleUpdate$lambda$2>");
                    throw ((C2443x) abstractC2412DM9444a).m9468b();
                }
                gVar.f8399a = aVar;
                gVar.f8400b = this;
                gVar.f8401c = interfaceC2033xM9464a;
                gVar.f8404f = 2;
                Object objM9414v = m9414v(gVar);
                this = this;
                if (objM9414v == objE) {
                }
                return objE;
            } catch (Throwable th) {
                th = th;
                this = interfaceC2033xM9464a;
                C8208m.a aVar4 = C8208m.f31136b;
                objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
                r10 = this;
            }
            Function2 function2M9467d2 = aVar.m9467d();
            CoroutineContext coroutineContextM9465b2 = aVar.m9465b();
            gVar.f8399a = interfaceC2033xM9464a;
            gVar.f8400b = null;
            gVar.f8401c = null;
            gVar.f8404f = 3;
            objM9394A = r11.m9394A(function2M9467d2, coroutineContextM9465b2, gVar);
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: u */
    public final Object m9413u(InterfaceC8486c interfaceC8486c) {
        h hVar;
        InterfaceC3057a interfaceC3057a;
        if (interfaceC8486c instanceof h) {
            hVar = (h) interfaceC8486c;
            int i10 = hVar.f8409e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f8409e = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(interfaceC8486c);
            }
        } else {
            hVar = new h(interfaceC8486c);
        }
        Object obj = hVar.f8407c;
        Object objE = AbstractC8638b.m37196e();
        int i11 = hVar.f8409e;
        if (i11 == 0) {
            AbstractC8209n.m35242b(obj);
            interfaceC3057a = this.f8338e;
            hVar.f8405a = this;
            hVar.f8406b = interfaceC3057a;
            hVar.f8409e = 1;
            if (interfaceC3057a.mo11831a(null, hVar) == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            InterfaceC3057a interfaceC3057a2 = (InterfaceC3057a) hVar.f8406b;
            C2430k c2430k = (C2430k) hVar.f8405a;
            AbstractC8209n.m35242b(obj);
            interfaceC3057a = interfaceC3057a2;
            this = c2430k;
        }
        try {
            int i12 = this.f8339f + 1;
            this.f8339f = i12;
            if (i12 == 1) {
                this.f8340g = AbstractC2007k.m7755d(this.f8336c, null, null, this.new i(null), 3, null);
            }
            Unit unit = Unit.f30640a;
            return Unit.f30640a;
        } finally {
            interfaceC3057a.mo11833c(null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0068, code lost:
    
        if (r2.m9470c(r0) == r1) goto L26;
     */
    /* JADX INFO: renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object m9414v(InterfaceC8486c interfaceC8486c) throws Throwable {
        j jVar;
        int iIntValue;
        C2430k c2430k;
        int i10;
        Throwable th;
        if (interfaceC8486c instanceof j) {
            jVar = (j) interfaceC8486c;
            int i11 = jVar.f8417e;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                jVar.f8417e = i11 - Integer.MIN_VALUE;
            } else {
                jVar = new j(interfaceC8486c);
            }
        } else {
            jVar = new j(interfaceC8486c);
        }
        Object objMo9362c = jVar.f8415c;
        Object objE = AbstractC8638b.m37196e();
        int i12 = jVar.f8417e;
        try {
            if (i12 == 0) {
                AbstractC8209n.m35242b(objMo9362c);
                InterfaceC2439t interfaceC2439tM9411r = m9411r();
                jVar.f8413a = this;
                jVar.f8417e = 1;
                objMo9362c = interfaceC2439tM9411r.mo9362c(jVar);
                if (objMo9362c != objE) {
                }
                return objE;
            }
            if (i12 != 1) {
                if (i12 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                i10 = jVar.f8414b;
                c2430k = (C2430k) jVar.f8413a;
                try {
                    AbstractC8209n.m35242b(objMo9362c);
                    return Unit.f30640a;
                } catch (Throwable th2) {
                    th = th2;
                    c2430k.f8341h.m9446c(new C2443x(th, i10));
                    throw th;
                }
            }
            this = (C2430k) jVar.f8413a;
            AbstractC8209n.m35242b(objMo9362c);
            b bVar = this.f8342i;
            jVar.f8413a = this;
            jVar.f8414b = iIntValue;
            jVar.f8417e = 2;
        } catch (Throwable th3) {
            c2430k = this;
            i10 = iIntValue;
            th = th3;
            c2430k.f8341h.m9446c(new C2443x(th, i10));
            throw th;
        }
        iIntValue = ((Number) objMo9362c).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:45:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: w */
    public final Object m9415w(boolean z10, InterfaceC8486c interfaceC8486c) {
        k kVar;
        C2430k c2430k;
        AbstractC2412D abstractC2412D;
        C2430k c2430k2;
        Pair pair;
        AbstractC2412D abstractC2412D2;
        if (interfaceC8486c instanceof k) {
            kVar = (k) interfaceC8486c;
            int i10 = kVar.f8423f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                kVar.f8423f = i10 - Integer.MIN_VALUE;
            } else {
                kVar = new k(interfaceC8486c);
            }
        } else {
            kVar = new k(interfaceC8486c);
        }
        Object objMo9360a = kVar.f8421d;
        Object objE = AbstractC8638b.m37196e();
        int i11 = kVar.f8423f;
        if (i11 == 0) {
            AbstractC8209n.m35242b(objMo9360a);
            AbstractC2412D abstractC2412DM9444a = this.f8341h.m9444a();
            if (abstractC2412DM9444a instanceof C2416H) {
                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
            }
            InterfaceC2439t interfaceC2439tM9411r = m9411r();
            kVar.f8418a = this;
            kVar.f8419b = abstractC2412DM9444a;
            kVar.f8420c = z10;
            kVar.f8423f = 1;
            Object objMo9362c = interfaceC2439tM9411r.mo9362c(kVar);
            if (objMo9362c != objE) {
                c2430k = this;
                abstractC2412D = abstractC2412DM9444a;
                objMo9360a = objMo9362c;
            }
            return objE;
        }
        if (i11 != 1) {
            if (i11 == 2) {
                c2430k2 = (C2430k) kVar.f8418a;
                AbstractC8209n.m35242b(objMo9360a);
                pair = (Pair) objMo9360a;
                abstractC2412D2 = (AbstractC2412D) pair.getFirst();
                if (((Boolean) pair.getSecond()).booleanValue()) {
                    c2430k2.f8341h.m9446c(abstractC2412D2);
                }
                return abstractC2412D2;
            }
            if (i11 != 3) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c2430k2 = (C2430k) kVar.f8418a;
            AbstractC8209n.m35242b(objMo9360a);
            pair = (Pair) objMo9360a;
            abstractC2412D2 = (AbstractC2412D) pair.getFirst();
            if (((Boolean) pair.getSecond()).booleanValue()) {
                c2430k2.f8341h.m9446c(abstractC2412D2);
            }
            return abstractC2412D2;
        }
        z10 = kVar.f8420c;
        abstractC2412D = (AbstractC2412D) kVar.f8419b;
        c2430k = (C2430k) kVar.f8418a;
        AbstractC8209n.m35242b(objMo9360a);
        int iIntValue = ((Number) objMo9360a).intValue();
        boolean z11 = abstractC2412D instanceof C2425f;
        int iM9366a = z11 ? abstractC2412D.m9366a() : -1;
        if (z11 && iIntValue == iM9366a) {
            return abstractC2412D;
        }
        if (z10) {
            InterfaceC2439t interfaceC2439tM9411r2 = c2430k.m9411r();
            l lVar = c2430k.new l(null);
            kVar.f8418a = c2430k;
            kVar.f8419b = null;
            kVar.f8423f = 2;
            objMo9360a = interfaceC2439tM9411r2.mo9363d(lVar, kVar);
            if (objMo9360a != objE) {
                c2430k2 = c2430k;
                pair = (Pair) objMo9360a;
                abstractC2412D2 = (AbstractC2412D) pair.getFirst();
                if (((Boolean) pair.getSecond()).booleanValue()) {
                    c2430k2.f8341h.m9446c(abstractC2412D2);
                }
                return abstractC2412D2;
            }
        } else {
            InterfaceC2439t interfaceC2439tM9411r3 = c2430k.m9411r();
            m mVar = c2430k.new m(iM9366a, null);
            kVar.f8418a = c2430k;
            kVar.f8419b = null;
            kVar.f8423f = 3;
            objMo9360a = interfaceC2439tM9411r3.mo9360a(mVar, kVar);
            if (objMo9360a != objE) {
                c2430k2 = c2430k;
                pair = (Pair) objMo9360a;
                abstractC2412D2 = (AbstractC2412D) pair.getFirst();
                if (((Boolean) pair.getSecond()).booleanValue()) {
                    c2430k2.f8341h.m9446c(abstractC2412D2);
                }
                return abstractC2412D2;
            }
        }
        return objE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public final Object m9416x(InterfaceC8486c interfaceC8486c) {
        return AbstractC2415G.m9371a(m9420s(), interfaceC8486c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:40:0x00a3 A[Catch: d -> 0x0063, TryCatch #2 {d -> 0x0063, blocks: (B:19:0x005e, B:54:0x0100, B:24:0x006c, B:51:0x00e3, B:32:0x0089, B:40:0x00a3, B:42:0x00a9, B:36:0x0092, B:48:0x00d1), top: B:78:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:64:0x0142  */
    /* JADX WARN: Code duplicated, block: B:67:0x014a  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: y */
    public final Object m9417y(boolean z10, InterfaceC8486c interfaceC8486c) throws C2423d {
        n nVar;
        C8009E c8009e;
        C2423d c2423d;
        C2430k c2430k;
        boolean z11;
        C8009E c8009e2;
        C8007C c8007c;
        C2423d c2423d2;
        p pVar;
        C8007C c8007c2;
        C8009E c8009e3;
        int iHashCode;
        Object objMo9362c;
        C2430k c2430k2;
        int i10;
        Object obj;
        if (interfaceC8486c instanceof n) {
            nVar = (n) interfaceC8486c;
            int i11 = nVar.f8440o;
            if ((i11 & Integer.MIN_VALUE) != 0) {
                nVar.f8440o = i11 - Integer.MIN_VALUE;
            } else {
                nVar = new n(interfaceC8486c);
            }
        } else {
            nVar = new n(interfaceC8486c);
        }
        Object objMo9362c2 = nVar.f8438i;
        Object objE = AbstractC8638b.m37196e();
        try {
            switch (nVar.f8440o) {
                case 0:
                    AbstractC8209n.m35242b(objMo9362c2);
                    if (z10) {
                        nVar.f8432a = this;
                        nVar.f8436e = z10;
                        nVar.f8440o = 1;
                        objMo9362c2 = m9416x(nVar);
                        if (objMo9362c2 != objE) {
                            if (objMo9362c2 != null) {
                                iHashCode = objMo9362c2.hashCode();
                            } else {
                                iHashCode = 0;
                            }
                            InterfaceC2439t interfaceC2439tM9411r = this.m9411r();
                            nVar.f8432a = this;
                            nVar.f8433b = objMo9362c2;
                            nVar.f8436e = z10;
                            nVar.f8437f = iHashCode;
                            nVar.f8440o = 2;
                            objMo9362c = interfaceC2439tM9411r.mo9362c(nVar);
                            if (objMo9362c != objE) {
                                c2430k2 = this;
                                i10 = iHashCode;
                                obj = objMo9362c2;
                                objMo9362c2 = objMo9362c;
                                return new C2425f(obj, i10, ((Number) objMo9362c2).intValue());
                            }
                        }
                    } else {
                        InterfaceC2439t interfaceC2439tM9411r2 = m9411r();
                        nVar.f8432a = this;
                        nVar.f8436e = z10;
                        nVar.f8440o = 3;
                        objMo9362c2 = interfaceC2439tM9411r2.mo9362c(nVar);
                        if (objMo9362c2 != objE) {
                            int iIntValue = ((Number) objMo9362c2).intValue();
                            InterfaceC2439t interfaceC2439tM9411r3 = this.m9411r();
                            o oVar = this.new o(iIntValue, null);
                            nVar.f8432a = this;
                            nVar.f8436e = z10;
                            nVar.f8440o = 4;
                            objMo9362c2 = interfaceC2439tM9411r3.mo9360a(oVar, nVar);
                            if (objMo9362c2 == objE) {
                            }
                            return (C2425f) objMo9362c2;
                        }
                    }
                    return objE;
                case 1:
                    z10 = nVar.f8436e;
                    this = (C2430k) nVar.f8432a;
                    AbstractC8209n.m35242b(objMo9362c2);
                    if (objMo9362c2 != null) {
                        iHashCode = objMo9362c2.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    InterfaceC2439t interfaceC2439tM9411r4 = this.m9411r();
                    nVar.f8432a = this;
                    nVar.f8433b = objMo9362c2;
                    nVar.f8436e = z10;
                    nVar.f8437f = iHashCode;
                    nVar.f8440o = 2;
                    objMo9362c = interfaceC2439tM9411r4.mo9362c(nVar);
                    if (objMo9362c != objE) {
                        c2430k2 = this;
                        i10 = iHashCode;
                        obj = objMo9362c2;
                        objMo9362c2 = objMo9362c;
                        return new C2425f(obj, i10, ((Number) objMo9362c2).intValue());
                    }
                    return objE;
                case 2:
                    i10 = nVar.f8437f;
                    z10 = nVar.f8436e;
                    obj = nVar.f8433b;
                    c2430k2 = (C2430k) nVar.f8432a;
                    try {
                        AbstractC8209n.m35242b(objMo9362c2);
                        return new C2425f(obj, i10, ((Number) objMo9362c2).intValue());
                    } catch (C2423d e10) {
                        e = e10;
                        this = c2430k2;
                        c8009e = new C8009E();
                        InterfaceC2424e interfaceC2424e = this.f8335b;
                        nVar.f8432a = this;
                        nVar.f8433b = e;
                        nVar.f8434c = c8009e;
                        nVar.f8435d = c8009e;
                        nVar.f8436e = z10;
                        nVar.f8440o = 5;
                        Object objMo9380a = interfaceC2424e.mo9380a(e, nVar);
                        if (objMo9380a != objE) {
                            c2423d = e;
                            objMo9362c2 = objMo9380a;
                            c2430k = this;
                            z11 = z10;
                            c8009e2 = c8009e;
                            c8009e2.f30725a = objMo9362c2;
                            c8007c = new C8007C();
                            try {
                                pVar = new p(c8009e, c2430k, c8007c, null);
                                nVar.f8432a = c2423d;
                                nVar.f8433b = c8009e;
                                nVar.f8434c = c8007c;
                                nVar.f8435d = null;
                                nVar.f8440o = 6;
                                if (c2430k.m9410q(z11, pVar, nVar) != objE) {
                                    c8007c2 = c8007c;
                                    c8009e3 = c8009e;
                                    Object obj2 = c8009e3.f30725a;
                                    return new C2425f(obj2, obj2 != null ? obj2.hashCode() : 0, c8007c2.f30723a);
                                }
                            } catch (Throwable th) {
                                th = th;
                                c2423d2 = c2423d;
                                AbstractC8196a.m35223a(c2423d2, th);
                                throw c2423d2;
                            }
                        }
                        return objE;
                    }
                case 3:
                    z10 = nVar.f8436e;
                    this = (C2430k) nVar.f8432a;
                    AbstractC8209n.m35242b(objMo9362c2);
                    int iIntValue2 = ((Number) objMo9362c2).intValue();
                    InterfaceC2439t interfaceC2439tM9411r5 = this.m9411r();
                    o oVar2 = this.new o(iIntValue2, null);
                    nVar.f8432a = this;
                    nVar.f8436e = z10;
                    nVar.f8440o = 4;
                    objMo9362c2 = interfaceC2439tM9411r5.mo9360a(oVar2, nVar);
                    if (objMo9362c2 == objE) {
                        return objE;
                    }
                    return (C2425f) objMo9362c2;
                case 4:
                    boolean z12 = nVar.f8436e;
                    AbstractC8209n.m35242b(objMo9362c2);
                    return (C2425f) objMo9362c2;
                case 5:
                    z11 = nVar.f8436e;
                    c8009e2 = (C8009E) nVar.f8435d;
                    c8009e = (C8009E) nVar.f8434c;
                    c2423d = (C2423d) nVar.f8433b;
                    c2430k = (C2430k) nVar.f8432a;
                    AbstractC8209n.m35242b(objMo9362c2);
                    c8009e2.f30725a = objMo9362c2;
                    c8007c = new C8007C();
                    pVar = new p(c8009e, c2430k, c8007c, null);
                    nVar.f8432a = c2423d;
                    nVar.f8433b = c8009e;
                    nVar.f8434c = c8007c;
                    nVar.f8435d = null;
                    nVar.f8440o = 6;
                    if (c2430k.m9410q(z11, pVar, nVar) != objE) {
                        c8007c2 = c8007c;
                        c8009e3 = c8009e;
                        Object obj3 = c8009e3.f30725a;
                        return new C2425f(obj3, obj3 != null ? obj3.hashCode() : 0, c8007c2.f30723a);
                    }
                    return objE;
                case 6:
                    c8007c2 = (C8007C) nVar.f8434c;
                    c8009e3 = (C8009E) nVar.f8433b;
                    c2423d2 = (C2423d) nVar.f8432a;
                    try {
                        AbstractC8209n.m35242b(objMo9362c2);
                        Object obj4 = c8009e3.f30725a;
                        return new C2425f(obj4, obj4 != null ? obj4.hashCode() : 0, c8007c2.f30723a);
                    } catch (Throwable th2) {
                        th = th2;
                        AbstractC8196a.m35223a(c2423d2, th);
                        throw c2423d2;
                    }
                default:
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } catch (C2423d e11) {
            e = e11;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public final Object m9418z(boolean z10, InterfaceC8486c interfaceC8486c) {
        return AbstractC2003i.m7749g(this.f8336c.getCoroutineContext(), new q(z10, null), interfaceC8486c);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: B */
    public final Object m9419B(Object obj, boolean z10, InterfaceC8486c interfaceC8486c) {
        x xVar;
        C8007C c8007c;
        if (interfaceC8486c instanceof x) {
            xVar = (x) interfaceC8486c;
            int i10 = xVar.f8475d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                xVar.f8475d = i10 - Integer.MIN_VALUE;
            } else {
                xVar = new x(interfaceC8486c);
            }
        } else {
            xVar = new x(interfaceC8486c);
        }
        Object obj2 = xVar.f8473b;
        Object objE = AbstractC8638b.m37196e();
        int i11 = xVar.f8475d;
        if (i11 == 0) {
            AbstractC8209n.m35242b(obj2);
            C8007C c8007c2 = new C8007C();
            InterfaceC2414F interfaceC2414FM9420s = m9420s();
            y yVar = new y(c8007c2, this, obj, z10, null);
            xVar.f8472a = c8007c2;
            xVar.f8475d = 1;
            if (interfaceC2414FM9420s.mo9370e(yVar, xVar) == objE) {
                return objE;
            }
            c8007c = c8007c2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c8007c = (C8007C) xVar.f8472a;
            AbstractC8209n.m35242b(obj2);
        }
        return AbstractC7993b.m34581c(c8007c.f30723a);
    }

    @Override // p240U.InterfaceC2428i
    /* JADX INFO: renamed from: a */
    public Object mo9392a(Function2 function2, InterfaceC8486c interfaceC8486c) {
        C2418J c2418j = (C2418J) interfaceC8486c.getContext().get(C2418J.a.C9534a.f8309a);
        if (c2418j != null) {
            c2418j.m9373a(this);
        }
        return AbstractC2003i.m7749g(new C2418J(c2418j, this), new t(function2, null), interfaceC8486c);
    }

    @Override // p240U.InterfaceC2428i
    public InterfaceC2322b getData() {
        return this.f8337d;
    }

    /* JADX INFO: renamed from: s */
    public final InterfaceC2414F m9420s() {
        return (InterfaceC2414F) this.f8343j.getValue();
    }
}
