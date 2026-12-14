package p190P9;

import java.util.Collection;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: P9.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1994f {

    /* JADX INFO: renamed from: P9.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f6975a;

        /* JADX INFO: renamed from: b */
        int f6976b;

        /* JADX INFO: renamed from: c */
        int f6977c;

        /* JADX INFO: renamed from: d */
        /* synthetic */ Object f6978d;

        /* JADX INFO: renamed from: e */
        int f6979e;

        a(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f6978d = obj;
            this.f6979e |= Integer.MIN_VALUE;
            return AbstractC1994f.m7737d(null, this);
        }
    }

    /* JADX INFO: renamed from: P9.f$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f6980a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f6981b;

        /* JADX INFO: renamed from: c */
        int f6982c;

        b(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f6981b = obj;
            this.f6982c |= Integer.MIN_VALUE;
            return AbstractC1994f.m7736c(null, this);
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Object m7734a(Collection collection, InterfaceC8486c interfaceC8486c) {
        return collection.isEmpty() ? CollectionsKt.m34527m() : new C1991e((InterfaceC1971W[]) collection.toArray(new InterfaceC1971W[0])).m7722c(interfaceC8486c);
    }

    /* JADX INFO: renamed from: b */
    public static final Object m7735b(InterfaceC1971W[] interfaceC1971WArr, InterfaceC8486c interfaceC8486c) {
        return interfaceC1971WArr.length == 0 ? CollectionsKt.m34527m() : new C1991e(interfaceC1971WArr).m7722c(interfaceC8486c);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: c */
    public static final Object m7736c(Collection collection, InterfaceC8486c interfaceC8486c) {
        b bVar;
        Iterator it;
        if (interfaceC8486c instanceof b) {
            bVar = (b) interfaceC8486c;
            int i10 = bVar.f6982c;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f6982c = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC8486c);
            }
        } else {
            bVar = new b(interfaceC8486c);
        }
        Object obj = bVar.f6981b;
        Object objE = AbstractC8638b.m37196e();
        int i11 = bVar.f6982c;
        if (i11 == 0) {
            AbstractC8209n.m35242b(obj);
            it = collection.iterator();
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            it = (Iterator) bVar.f6980a;
            AbstractC8209n.m35242b(obj);
        }
        while (it.hasNext()) {
            InterfaceC1931B0 interfaceC1931B0 = (InterfaceC1931B0) it.next();
            bVar.f6980a = it;
            bVar.f6982c = 1;
            if (interfaceC1931B0.join(bVar) == objE) {
                return objE;
            }
        }
        return Unit.f30640a;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0044  */
    /* JADX WARN: Code duplicated, block: B:18:0x0054 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x0052 -> B:19:0x0055). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: d */
    public static final java.lang.Object m7737d(p190P9.InterfaceC1931B0[] r6, p497o8.InterfaceC8486c r7) {
        /*
            boolean r0 = r7 instanceof p190P9.AbstractC1994f.a
            if (r0 == 0) goto L13
            r0 = r7
            P9.f$a r0 = (p190P9.AbstractC1994f.a) r0
            int r1 = r0.f6979e
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f6979e = r1
            goto L18
        L13:
            P9.f$a r0 = new P9.f$a
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.f6978d
            java.lang.Object r1 = p512p8.AbstractC8638b.m37196e()
            int r2 = r0.f6979e
            r3 = 1
            if (r2 == 0) goto L3a
            if (r2 != r3) goto L32
            int r6 = r0.f6977c
            int r2 = r0.f6976b
            java.lang.Object r4 = r0.f6975a
            P9.B0[] r4 = (p190P9.InterfaceC1931B0[]) r4
            p462l8.AbstractC8209n.m35242b(r7)
            r7 = r4
            goto L55
        L32:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3a:
            p462l8.AbstractC8209n.m35242b(r7)
            int r7 = r6.length
            r2 = 0
            r5 = r7
            r7 = r6
            r6 = r5
        L42:
            if (r2 >= r6) goto L57
            r4 = r7[r2]
            r0.f6975a = r7
            r0.f6976b = r2
            r0.f6977c = r6
            r0.f6979e = r3
            java.lang.Object r4 = r4.join(r0)
            if (r4 != r1) goto L55
            return r1
        L55:
            int r2 = r2 + r3
            goto L42
        L57:
            kotlin.Unit r6 = kotlin.Unit.f30640a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: p190P9.AbstractC1994f.m7737d(P9.B0[], o8.c):java.lang.Object");
    }
}
