package p190P9;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7999h;
import kotlin.jvm.internal.Intrinsics;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: P9.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C1991e {

    /* JADX INFO: renamed from: b */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f6965b = AtomicIntegerFieldUpdater.newUpdater(C1991e.class, "notCompletedCount$volatile");

    /* JADX INFO: renamed from: a */
    private final InterfaceC1971W[] f6966a;
    private volatile /* synthetic */ int notCompletedCount$volatile;

    /* JADX INFO: renamed from: P9.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class a extends AbstractC1941G0 {

        /* JADX INFO: renamed from: n */
        private static final /* synthetic */ AtomicReferenceFieldUpdater f6967n = AtomicReferenceFieldUpdater.newUpdater(a.class, Object.class, "_disposer$volatile");
        private volatile /* synthetic */ Object _disposer$volatile;

        /* JADX INFO: renamed from: e */
        private final InterfaceC2013n f6968e;

        /* JADX INFO: renamed from: f */
        public InterfaceC2001h0 f6969f;

        public a(InterfaceC2013n interfaceC2013n) {
            this.f6968e = interfaceC2013n;
        }

        /* JADX INFO: renamed from: B */
        public final void m7724B(b bVar) {
            f6967n.set(this, bVar);
        }

        /* JADX INFO: renamed from: C */
        public final void m7725C(InterfaceC2001h0 interfaceC2001h0) {
            this.f6969f = interfaceC2001h0;
        }

        @Override // p190P9.AbstractC1941G0
        /* JADX INFO: renamed from: v */
        public boolean mo7481v() {
            return false;
        }

        @Override // p190P9.AbstractC1941G0
        /* JADX INFO: renamed from: w */
        public void mo7482w(Throwable th) {
            if (th != null) {
                Object objMo7793i = this.f6968e.mo7793i(th);
                if (objMo7793i != null) {
                    this.f6968e.mo7795r(objMo7793i);
                    b bVarM7726y = m7726y();
                    if (bVarM7726y != null) {
                        bVarM7726y.m7729b();
                        return;
                    }
                    return;
                }
                return;
            }
            if (C1991e.m7721d().decrementAndGet(C1991e.this) == 0) {
                InterfaceC2013n interfaceC2013n = this.f6968e;
                InterfaceC1971W[] interfaceC1971WArr = C1991e.this.f6966a;
                ArrayList arrayList = new ArrayList(interfaceC1971WArr.length);
                for (InterfaceC1971W interfaceC1971W : interfaceC1971WArr) {
                    arrayList.add(interfaceC1971W.getCompleted());
                }
                interfaceC2013n.resumeWith(C8208m.m35233b(arrayList));
            }
        }

        /* JADX INFO: renamed from: y */
        public final b m7726y() {
            return (b) f6967n.get(this);
        }

        /* JADX INFO: renamed from: z */
        public final InterfaceC2001h0 m7727z() {
            InterfaceC2001h0 interfaceC2001h0 = this.f6969f;
            if (interfaceC2001h0 != null) {
                return interfaceC2001h0;
            }
            Intrinsics.m34635t("handle");
            return null;
        }
    }

    /* JADX INFO: renamed from: P9.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class b implements InterfaceC2011m {

        /* JADX INFO: renamed from: a */
        private final a[] f6971a;

        public b(a[] aVarArr) {
            this.f6971a = aVarArr;
        }

        @Override // p190P9.InterfaceC2011m
        /* JADX INFO: renamed from: a */
        public void mo7728a(Throwable th) {
            m7729b();
        }

        /* JADX INFO: renamed from: b */
        public final void m7729b() {
            for (a aVar : this.f6971a) {
                aVar.m7727z().mo7529a();
            }
        }

        public String toString() {
            return "DisposeHandlersOnCancel[" + this.f6971a + ']';
        }
    }

    public C1991e(InterfaceC1971W[] interfaceC1971WArr) {
        this.f6966a = interfaceC1971WArr;
        this.notCompletedCount$volatile = interfaceC1971WArr.length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final /* synthetic */ AtomicIntegerFieldUpdater m7721d() {
        return f6965b;
    }

    /* JADX INFO: renamed from: c */
    public final Object m7722c(InterfaceC8486c interfaceC8486c) {
        C2017p c2017p = new C2017p(AbstractC8638b.m37194c(interfaceC8486c), 1);
        c2017p.m7819E();
        int length = this.f6966a.length;
        a[] aVarArr = new a[length];
        for (int i10 = 0; i10 < length; i10++) {
            InterfaceC1971W interfaceC1971W = this.f6966a[i10];
            interfaceC1971W.start();
            a aVar = new a(c2017p);
            aVar.m7725C(AbstractC1939F0.m7527l(interfaceC1971W, false, aVar, 1, null));
            Unit unit = Unit.f30640a;
            aVarArr[i10] = aVar;
        }
        b bVar = new b(aVarArr);
        for (int i11 = 0; i11 < length; i11++) {
            aVarArr[i11].m7724B(bVar);
        }
        if (c2017p.isCompleted()) {
            bVar.m7729b();
        } else {
            AbstractC2021r.m7837c(c2017p, bVar);
        }
        Object objM7829y = c2017p.m7829y();
        if (objM7829y == AbstractC8638b.m37196e()) {
            AbstractC7999h.m34593c(interfaceC8486c);
        }
        return objM7829y;
    }
}
