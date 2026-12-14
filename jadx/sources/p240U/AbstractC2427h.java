package p240U;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8009E;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8196a;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: U.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC2427h {

    /* JADX INFO: renamed from: a */
    public static final a f8314a = new a(null);

    /* JADX INFO: renamed from: U.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: U.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class C9535a extends AbstractC8004m implements Function2 {

            /* JADX INFO: renamed from: a */
            int f8315a;

            /* JADX INFO: renamed from: b */
            /* synthetic */ Object f8316b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ List f8317c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C9535a(List list, InterfaceC8486c interfaceC8486c) {
                super(2, interfaceC8486c);
                this.f8317c = list;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(InterfaceC2438s interfaceC2438s, InterfaceC8486c interfaceC8486c) {
                return ((C9535a) create(interfaceC2438s, interfaceC8486c)).invokeSuspend(Unit.f30640a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
                C9535a c9535a = new C9535a(this.f8317c, interfaceC8486c);
                c9535a.f8316b = obj;
                return c9535a;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                Object objE = AbstractC8638b.m37196e();
                int i10 = this.f8315a;
                if (i10 == 0) {
                    AbstractC8209n.m35242b(obj);
                    InterfaceC2438s interfaceC2438s = (InterfaceC2438s) this.f8316b;
                    a aVar = AbstractC2427h.f8314a;
                    List list = this.f8317c;
                    this.f8315a = 1;
                    if (aVar.m9387c(list, interfaceC2438s, this) == objE) {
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

        /* JADX INFO: renamed from: U.h$a$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class b extends AbstractC7995d {

            /* JADX INFO: renamed from: a */
            Object f8318a;

            /* JADX INFO: renamed from: b */
            Object f8319b;

            /* JADX INFO: renamed from: c */
            /* synthetic */ Object f8320c;

            /* JADX INFO: renamed from: e */
            int f8322e;

            b(InterfaceC8486c interfaceC8486c) {
                super(interfaceC8486c);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                this.f8320c = obj;
                this.f8322e |= Integer.MIN_VALUE;
                return a.this.m9387c(null, null, this);
            }
        }

        /* JADX INFO: renamed from: U.h$a$c */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class c extends AbstractC8004m implements Function2 {

            /* JADX INFO: renamed from: a */
            Object f8323a;

            /* JADX INFO: renamed from: b */
            Object f8324b;

            /* JADX INFO: renamed from: c */
            Object f8325c;

            /* JADX INFO: renamed from: d */
            int f8326d;

            /* JADX INFO: renamed from: e */
            /* synthetic */ Object f8327e;

            /* JADX INFO: renamed from: f */
            final /* synthetic */ List f8328f;

            /* JADX INFO: renamed from: i */
            final /* synthetic */ List f8329i;

            /* JADX INFO: renamed from: U.h$a$c$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
            static final class C9536a extends AbstractC8004m implements Function1 {

                /* JADX INFO: renamed from: a */
                int f8330a;

                /* JADX INFO: renamed from: b */
                final /* synthetic */ InterfaceC2426g f8331b;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C9536a(InterfaceC2426g interfaceC2426g, InterfaceC8486c interfaceC8486c) {
                    super(1, interfaceC8486c);
                    this.f8331b = interfaceC2426g;
                }

                @Override // kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object invoke(InterfaceC8486c interfaceC8486c) {
                    return ((C9536a) create(interfaceC8486c)).invokeSuspend(Unit.f30640a);
                }

                @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
                public final InterfaceC8486c create(InterfaceC8486c interfaceC8486c) {
                    return new C9536a(this.f8331b, interfaceC8486c);
                }

                @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
                public final Object invokeSuspend(Object obj) {
                    Object objE = AbstractC8638b.m37196e();
                    int i10 = this.f8330a;
                    if (i10 == 0) {
                        AbstractC8209n.m35242b(obj);
                        InterfaceC2426g interfaceC2426g = this.f8331b;
                        this.f8330a = 1;
                        if (interfaceC2426g.mo9385c(this) == objE) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(List list, List list2, InterfaceC8486c interfaceC8486c) {
                super(2, interfaceC8486c);
                this.f8328f = list;
                this.f8329i = list2;
            }

            @Override // kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object invoke(Object obj, InterfaceC8486c interfaceC8486c) {
                return ((c) create(obj, interfaceC8486c)).invokeSuspend(Unit.f30640a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
                c cVar = new c(this.f8328f, this.f8329i, interfaceC8486c);
                cVar.f8327e = obj;
                return cVar;
            }

            /* JADX WARN: Code duplicated, block: B:13:0x004a  */
            /* JADX WARN: Code duplicated, block: B:16:0x0061  */
            /* JADX WARN: Code duplicated, block: B:19:0x006e  */
            /* JADX WARN: Code duplicated, block: B:22:0x0088  */
            /* JADX WARN: Code duplicated, block: B:23:0x008a  */
            /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
                jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
                	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
                	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
                	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
                */
            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final java.lang.Object invokeSuspend(java.lang.Object r10) {
                /*
                    r9 = this;
                    java.lang.Object r0 = p512p8.AbstractC8638b.m37196e()
                    int r1 = r9.f8326d
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L37
                    if (r1 == r3) goto L22
                    if (r1 != r2) goto L1a
                    java.lang.Object r1 = r9.f8323a
                    java.util.Iterator r1 = (java.util.Iterator) r1
                    java.lang.Object r4 = r9.f8327e
                    java.util.List r4 = (java.util.List) r4
                    p462l8.AbstractC8209n.m35242b(r10)
                    goto L44
                L1a:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                    r9.<init>(r10)
                    throw r9
                L22:
                    java.lang.Object r1 = r9.f8325c
                    java.lang.Object r4 = r9.f8324b
                    U.g r4 = (p240U.InterfaceC2426g) r4
                    java.lang.Object r5 = r9.f8323a
                    java.util.Iterator r5 = (java.util.Iterator) r5
                    java.lang.Object r6 = r9.f8327e
                    java.util.List r6 = (java.util.List) r6
                    p462l8.AbstractC8209n.m35242b(r10)
                    r8 = r6
                    r6 = r4
                    r4 = r8
                    goto L66
                L37:
                    p462l8.AbstractC8209n.m35242b(r10)
                    java.lang.Object r10 = r9.f8327e
                    java.util.List r1 = r9.f8328f
                    java.util.List r4 = r9.f8329i
                    java.util.Iterator r1 = r1.iterator()
                L44:
                    boolean r5 = r1.hasNext()
                    if (r5 == 0) goto L8c
                    java.lang.Object r5 = r1.next()
                    U.g r5 = (p240U.InterfaceC2426g) r5
                    r9.f8327e = r4
                    r9.f8323a = r1
                    r9.f8324b = r5
                    r9.f8325c = r10
                    r9.f8326d = r3
                    java.lang.Object r6 = r5.mo9384b(r10, r9)
                    if (r6 != r0) goto L61
                    goto L87
                L61:
                    r8 = r1
                    r1 = r10
                    r10 = r6
                    r6 = r5
                    r5 = r8
                L66:
                    java.lang.Boolean r10 = (java.lang.Boolean) r10
                    boolean r10 = r10.booleanValue()
                    if (r10 == 0) goto L8a
                    U.h$a$c$a r10 = new U.h$a$c$a
                    r7 = 0
                    r10.<init>(r6, r7)
                    r4.add(r10)
                    r9.f8327e = r4
                    r9.f8323a = r5
                    r9.f8324b = r7
                    r9.f8325c = r7
                    r9.f8326d = r2
                    java.lang.Object r10 = r6.mo9383a(r1, r9)
                    if (r10 != r0) goto L88
                L87:
                    return r0
                L88:
                    r1 = r5
                    goto L44
                L8a:
                    r10 = r1
                    goto L88
                L8c:
                    return r10
                */
                throw new UnsupportedOperationException("Method not decompiled: p240U.AbstractC2427h.a.c.invokeSuspend(java.lang.Object):java.lang.Object");
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:27:0x0070  */
        /* JADX WARN: Code duplicated, block: B:37:0x0099  */
        /* JADX WARN: Code duplicated, block: B:39:0x009c  */
        /* JADX WARN: Code duplicated, block: B:43:0x0082 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:25:0x006a->B:45:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0087 -> B:25:0x006a). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x008a -> B:25:0x006a). Please report as a decompilation issue!!! */
        /* JADX INFO: renamed from: c */
        public final Object m9387c(List list, InterfaceC2438s interfaceC2438s, InterfaceC8486c interfaceC8486c) throws Throwable {
            b bVar;
            List list2;
            Iterator it;
            C8009E c8009e;
            Throwable th;
            Function1 function1;
            if (interfaceC8486c instanceof b) {
                bVar = (b) interfaceC8486c;
                int i10 = bVar.f8322e;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    bVar.f8322e = i10 - Integer.MIN_VALUE;
                } else {
                    bVar = new b(interfaceC8486c);
                }
            } else {
                bVar = new b(interfaceC8486c);
            }
            Object obj = bVar.f8320c;
            Object objE = AbstractC8638b.m37196e();
            int i11 = bVar.f8322e;
            if (i11 == 0) {
                AbstractC8209n.m35242b(obj);
                ArrayList arrayList = new ArrayList();
                Function2 cVar = new c(list, arrayList, null);
                bVar.f8318a = arrayList;
                bVar.f8322e = 1;
                if (interfaceC2438s.mo9425a(cVar, bVar) != objE) {
                    list2 = arrayList;
                }
                return objE;
            }
            if (i11 == 1) {
                list2 = (List) bVar.f8318a;
                AbstractC8209n.m35242b(obj);
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                it = (Iterator) bVar.f8319b;
                c8009e = (C8009E) bVar.f8318a;
                try {
                    AbstractC8209n.m35242b(obj);
                } catch (Throwable th2) {
                    Object obj2 = c8009e.f30725a;
                    if (obj2 == null) {
                        c8009e.f30725a = th2;
                    } else {
                        Intrinsics.m34619d(obj2);
                        AbstractC8196a.m35223a((Throwable) obj2, th2);
                    }
                }
            }
            while (it.hasNext()) {
                function1 = (Function1) it.next();
                bVar.f8318a = c8009e;
                bVar.f8319b = it;
                bVar.f8322e = 2;
                if (function1.invoke(bVar) == objE) {
                    return objE;
                }
            }
            th = (Throwable) c8009e.f30725a;
            if (th == null) {
                return Unit.f30640a;
            }
            throw th;
            C8009E c8009e2 = new C8009E();
            it = list2.iterator();
            c8009e = c8009e2;
            while (it.hasNext()) {
                function1 = (Function1) it.next();
                bVar.f8318a = c8009e;
                bVar.f8319b = it;
                bVar.f8322e = 2;
                if (function1.invoke(bVar) == objE) {
                    return objE;
                }
            }
            th = (Throwable) c8009e.f30725a;
            if (th == null) {
                return Unit.f30640a;
            }
            throw th;
        }

        /* JADX INFO: renamed from: b */
        public final Function2 m9388b(List migrations) {
            Intrinsics.checkNotNullParameter(migrations, "migrations");
            return new C9535a(migrations, null);
        }

        private a() {
        }
    }
}
