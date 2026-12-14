package p176O7;

import expo.modules.updates.p375db.UpdatesDatabase;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p190P9.AbstractC2005j;
import p190P9.InterfaceC1956O;
import p298Y9.AbstractC3063g;
import p298Y9.InterfaceC3057a;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: O7.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1823c {

    /* JADX INFO: renamed from: d */
    public static final a f6510d = new a(null);

    /* JADX INFO: renamed from: e */
    private static final String f6511e = C1823c.class.getSimpleName();

    /* JADX INFO: renamed from: a */
    private final UpdatesDatabase f6512a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC3057a f6513b;

    /* JADX INFO: renamed from: c */
    private final UpdatesDatabase f6514c;

    /* JADX INFO: renamed from: O7.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: O7.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        Object f6515a;

        /* JADX INFO: renamed from: b */
        Object f6516b;

        /* JADX INFO: renamed from: c */
        int f6517c;

        b(InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            return C1823c.this.new b(interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((b) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            InterfaceC3057a interfaceC3057a;
            C1823c c1823c;
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f6517c;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                InterfaceC3057a interfaceC3057a2 = C1823c.this.f6513b;
                C1823c c1823c2 = C1823c.this;
                this.f6515a = interfaceC3057a2;
                this.f6516b = c1823c2;
                this.f6517c = 1;
                if (interfaceC3057a2.mo11831a(null, this) == objE) {
                    return objE;
                }
                interfaceC3057a = interfaceC3057a2;
                c1823c = c1823c2;
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c1823c = (C1823c) this.f6516b;
                interfaceC3057a = (InterfaceC3057a) this.f6515a;
                AbstractC8209n.m35242b(obj);
            }
            try {
                return c1823c.f6512a;
            } finally {
                interfaceC3057a.mo11833c(null);
            }
        }
    }

    /* JADX INFO: renamed from: O7.c$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f6519a;

        /* JADX INFO: renamed from: b */
        Object f6520b;

        /* JADX INFO: renamed from: c */
        /* synthetic */ Object f6521c;

        /* JADX INFO: renamed from: e */
        int f6523e;

        c(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f6521c = obj;
            this.f6523e |= Integer.MIN_VALUE;
            return C1823c.this.m7089d(null, this);
        }
    }

    public C1823c(UpdatesDatabase mDatabase) {
        Intrinsics.checkNotNullParameter(mDatabase, "mDatabase");
        this.f6512a = mDatabase;
        this.f6513b = AbstractC3063g.m11855b(false, 1, null);
        this.f6514c = (UpdatesDatabase) AbstractC2005j.m7751b(null, new b(null), 1, null);
    }

    /* JADX INFO: renamed from: c */
    public final UpdatesDatabase m7088c() {
        return this.f6514c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: d */
    public final Object m7089d(Function2 function2, InterfaceC8486c interfaceC8486c) throws Throwable {
        c cVar;
        Function2 function3;
        InterfaceC3057a interfaceC3057a;
        Throwable th;
        InterfaceC3057a interfaceC3057a2;
        if (interfaceC8486c instanceof c) {
            cVar = (c) interfaceC8486c;
            int i10 = cVar.f6523e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                cVar.f6523e = i10 - Integer.MIN_VALUE;
            } else {
                cVar = new c(interfaceC8486c);
            }
        } else {
            cVar = new c(interfaceC8486c);
        }
        Object objInvoke = cVar.f6521c;
        Object objE = AbstractC8638b.m37196e();
        int i11 = cVar.f6523e;
        try {
            if (i11 == 0) {
                AbstractC8209n.m35242b(objInvoke);
                InterfaceC3057a interfaceC3057a3 = this.f6513b;
                cVar.f6519a = function2;
                cVar.f6520b = interfaceC3057a3;
                cVar.f6523e = 1;
                if (interfaceC3057a3.mo11831a(null, cVar) != objE) {
                    function3 = function2;
                    interfaceC3057a = interfaceC3057a3;
                }
                return objE;
            }
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC3057a2 = (InterfaceC3057a) cVar.f6519a;
                try {
                    AbstractC8209n.m35242b(objInvoke);
                    interfaceC3057a2.mo11833c(null);
                    return objInvoke;
                } catch (Throwable th2) {
                    th = th2;
                    interfaceC3057a2.mo11833c(null);
                    throw th;
                }
            }
            interfaceC3057a = (InterfaceC3057a) cVar.f6520b;
            function3 = (Function2) cVar.f6519a;
            AbstractC8209n.m35242b(objInvoke);
            UpdatesDatabase updatesDatabase = this.f6512a;
            cVar.f6519a = interfaceC3057a;
            cVar.f6520b = null;
            cVar.f6523e = 2;
            objInvoke = function3.invoke(updatesDatabase, cVar);
            if (objInvoke != objE) {
                interfaceC3057a2 = interfaceC3057a;
                interfaceC3057a2.mo11833c(null);
                return objInvoke;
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
