package p226S9;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import p214R9.AbstractC2215m;
import p214R9.InterfaceC2211i;
import p214R9.InterfaceC2223u;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: S9.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract /* synthetic */ class AbstractC2326f {

    /* JADX INFO: renamed from: S9.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f7967a;

        /* JADX INFO: renamed from: b */
        Object f7968b;

        /* JADX INFO: renamed from: c */
        Object f7969c;

        /* JADX INFO: renamed from: d */
        boolean f7970d;

        /* JADX INFO: renamed from: e */
        /* synthetic */ Object f7971e;

        /* JADX INFO: renamed from: f */
        int f7972f;

        a(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f7971e = obj;
            this.f7972f |= Integer.MIN_VALUE;
            return AbstractC2326f.m9122c(null, null, false, this);
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Object m9121b(InterfaceC2323c interfaceC2323c, InterfaceC2223u interfaceC2223u, InterfaceC8486c interfaceC8486c) {
        Object objM9122c = m9122c(interfaceC2323c, interfaceC2223u, true, interfaceC8486c);
        return objM9122c == AbstractC8638b.m37196e() ? objM9122c : Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0072  */
    /* JADX WARN: Code duplicated, block: B:27:0x0073  */
    /* JADX WARN: Code duplicated, block: B:30:0x007f A[Catch: all -> 0x003c, TRY_LEAVE, TryCatch #0 {all -> 0x003c, blocks: (B:13:0x0036, B:24:0x0062, B:28:0x0077, B:30:0x007f, B:20:0x0054, B:23:0x005e), top: B:42:0x0022 }] */
    /* JADX WARN: Code duplicated, block: B:33:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:34:0x0096  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0091, code lost:
    
        if (r2.mo9105b(r9, r0) == r1) goto L32;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:31:0x0091 -> B:14:0x0039). Please report as a decompilation issue!!! */
    /* JADX INFO: renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object m9122c(InterfaceC2323c interfaceC2323c, InterfaceC2223u interfaceC2223u, boolean z10, InterfaceC8486c interfaceC8486c) {
        a aVar;
        InterfaceC2211i it;
        InterfaceC2211i interfaceC2211i;
        InterfaceC2323c interfaceC2323c2;
        Object objMo8467a;
        if (interfaceC8486c instanceof a) {
            aVar = (a) interfaceC8486c;
            int i10 = aVar.f7972f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f7972f = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC8486c);
            }
        } else {
            aVar = new a(interfaceC8486c);
        }
        Object obj = aVar.f7971e;
        Object objE = AbstractC8638b.m37196e();
        int i11 = aVar.f7972f;
        try {
            if (i11 == 0) {
                AbstractC8209n.m35242b(obj);
                AbstractC2324d.m9113h(interfaceC2323c);
                it = interfaceC2223u.iterator();
                aVar.f7967a = interfaceC2323c;
                aVar.f7968b = interfaceC2223u;
                aVar.f7969c = it;
                aVar.f7970d = z10;
                aVar.f7972f = 1;
                objMo8467a = it.mo8467a(aVar);
                if (objMo8467a == objE) {
                    interfaceC2323c2 = interfaceC2323c;
                    interfaceC2211i = it;
                    obj = objMo8467a;
                    if (!((Boolean) obj).booleanValue()) {
                        if (z10) {
                            AbstractC2215m.m8528a(interfaceC2223u, null);
                        }
                        return Unit.f30640a;
                    }
                    Object next = interfaceC2211i.next();
                    aVar.f7967a = interfaceC2323c2;
                    aVar.f7968b = interfaceC2223u;
                    aVar.f7969c = interfaceC2211i;
                    aVar.f7970d = z10;
                    aVar.f7972f = 2;
                }
                return objE;
            }
            if (i11 == 1) {
                z10 = aVar.f7970d;
                interfaceC2211i = (InterfaceC2211i) aVar.f7969c;
                interfaceC2223u = (InterfaceC2223u) aVar.f7968b;
                interfaceC2323c2 = (InterfaceC2323c) aVar.f7967a;
                AbstractC8209n.m35242b(obj);
                if (!((Boolean) obj).booleanValue()) {
                    if (z10) {
                        AbstractC2215m.m8528a(interfaceC2223u, null);
                    }
                    return Unit.f30640a;
                }
                Object next2 = interfaceC2211i.next();
                aVar.f7967a = interfaceC2323c2;
                aVar.f7968b = interfaceC2223u;
                aVar.f7969c = interfaceC2211i;
                aVar.f7970d = z10;
                aVar.f7972f = 2;
            } else {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                z10 = aVar.f7970d;
                interfaceC2211i = (InterfaceC2211i) aVar.f7969c;
                interfaceC2223u = (InterfaceC2223u) aVar.f7968b;
                interfaceC2323c2 = (InterfaceC2323c) aVar.f7967a;
                AbstractC8209n.m35242b(obj);
            }
            it = interfaceC2211i;
            interfaceC2323c = interfaceC2323c2;
            aVar.f7967a = interfaceC2323c;
            aVar.f7968b = interfaceC2223u;
            aVar.f7969c = it;
            aVar.f7970d = z10;
            aVar.f7972f = 1;
            objMo8467a = it.mo8467a(aVar);
            if (objMo8467a == objE) {
                interfaceC2323c2 = interfaceC2323c;
                interfaceC2211i = it;
                obj = objMo8467a;
                if (!((Boolean) obj).booleanValue()) {
                    if (z10) {
                        AbstractC2215m.m8528a(interfaceC2223u, null);
                    }
                    return Unit.f30640a;
                }
                Object next3 = interfaceC2211i.next();
                aVar.f7967a = interfaceC2323c2;
                aVar.f7968b = interfaceC2223u;
                aVar.f7969c = interfaceC2211i;
                aVar.f7970d = z10;
                aVar.f7972f = 2;
            }
            return objE;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                if (z10) {
                    AbstractC2215m.m8528a(interfaceC2223u, th);
                }
                throw th2;
            }
        }
    }
}
