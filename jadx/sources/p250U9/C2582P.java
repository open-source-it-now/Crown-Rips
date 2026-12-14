package p250U9;

import java.util.Arrays;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: U9.P */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C2582P {

    /* JADX INFO: renamed from: b */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f9156b = AtomicIntegerFieldUpdater.newUpdater(C2582P.class, "_size$volatile");
    private volatile /* synthetic */ int _size$volatile;

    /* JADX INFO: renamed from: a */
    private InterfaceC2583Q[] f9157a;

    /* JADX INFO: renamed from: g */
    private final InterfaceC2583Q[] m10029g() {
        InterfaceC2583Q[] interfaceC2583QArr = this.f9157a;
        if (interfaceC2583QArr == null) {
            InterfaceC2583Q[] interfaceC2583QArr2 = new InterfaceC2583Q[4];
            this.f9157a = interfaceC2583QArr2;
            return interfaceC2583QArr2;
        }
        if (m10036c() < interfaceC2583QArr.length) {
            return interfaceC2583QArr;
        }
        Object[] objArrCopyOf = Arrays.copyOf(interfaceC2583QArr, m10036c() * 2);
        Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        InterfaceC2583Q[] interfaceC2583QArr3 = (InterfaceC2583Q[]) objArrCopyOf;
        this.f9157a = interfaceC2583QArr3;
        return interfaceC2583QArr3;
    }

    /* JADX INFO: renamed from: k */
    private final void m10030k(int i10) {
        f9156b.set(this, i10);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x002b  */
    /* JADX INFO: renamed from: l */
    private final void m10031l(int i10) {
        while (true) {
            int i11 = i10 * 2;
            int i12 = i11 + 1;
            if (i12 >= m10036c()) {
                return;
            }
            InterfaceC2583Q[] interfaceC2583QArr = this.f9157a;
            Intrinsics.m34619d(interfaceC2583QArr);
            int i13 = i11 + 2;
            if (i13 < m10036c()) {
                InterfaceC2583Q interfaceC2583Q = interfaceC2583QArr[i13];
                Intrinsics.m34619d(interfaceC2583Q);
                InterfaceC2583Q interfaceC2583Q2 = interfaceC2583QArr[i12];
                Intrinsics.m34619d(interfaceC2583Q2);
                if (((Comparable) interfaceC2583Q).compareTo(interfaceC2583Q2) >= 0) {
                    i13 = i12;
                }
            } else {
                i13 = i12;
            }
            InterfaceC2583Q interfaceC2583Q3 = interfaceC2583QArr[i10];
            Intrinsics.m34619d(interfaceC2583Q3);
            InterfaceC2583Q interfaceC2583Q4 = interfaceC2583QArr[i13];
            Intrinsics.m34619d(interfaceC2583Q4);
            if (((Comparable) interfaceC2583Q3).compareTo(interfaceC2583Q4) <= 0) {
                return;
            }
            m10033n(i10, i13);
            i10 = i13;
        }
    }

    /* JADX INFO: renamed from: m */
    private final void m10032m(int i10) {
        while (i10 > 0) {
            InterfaceC2583Q[] interfaceC2583QArr = this.f9157a;
            Intrinsics.m34619d(interfaceC2583QArr);
            int i11 = (i10 - 1) / 2;
            InterfaceC2583Q interfaceC2583Q = interfaceC2583QArr[i11];
            Intrinsics.m34619d(interfaceC2583Q);
            InterfaceC2583Q interfaceC2583Q2 = interfaceC2583QArr[i10];
            Intrinsics.m34619d(interfaceC2583Q2);
            if (((Comparable) interfaceC2583Q).compareTo(interfaceC2583Q2) <= 0) {
                return;
            }
            m10033n(i10, i11);
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: n */
    private final void m10033n(int i10, int i11) {
        InterfaceC2583Q[] interfaceC2583QArr = this.f9157a;
        Intrinsics.m34619d(interfaceC2583QArr);
        InterfaceC2583Q interfaceC2583Q = interfaceC2583QArr[i11];
        Intrinsics.m34619d(interfaceC2583Q);
        InterfaceC2583Q interfaceC2583Q2 = interfaceC2583QArr[i10];
        Intrinsics.m34619d(interfaceC2583Q2);
        interfaceC2583QArr[i10] = interfaceC2583Q;
        interfaceC2583QArr[i11] = interfaceC2583Q2;
        interfaceC2583Q.setIndex(i10);
        interfaceC2583Q2.setIndex(i11);
    }

    /* JADX INFO: renamed from: a */
    public final void m10034a(InterfaceC2583Q interfaceC2583Q) {
        interfaceC2583Q.mo7785b(this);
        InterfaceC2583Q[] interfaceC2583QArrM10029g = m10029g();
        int iM10036c = m10036c();
        m10030k(iM10036c + 1);
        interfaceC2583QArrM10029g[iM10036c] = interfaceC2583Q;
        interfaceC2583Q.setIndex(iM10036c);
        m10032m(iM10036c);
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC2583Q m10035b() {
        InterfaceC2583Q[] interfaceC2583QArr = this.f9157a;
        if (interfaceC2583QArr != null) {
            return interfaceC2583QArr[0];
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public final int m10036c() {
        return f9156b.get(this);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m10037e() {
        return m10036c() == 0;
    }

    /* JADX INFO: renamed from: f */
    public final InterfaceC2583Q m10038f() {
        InterfaceC2583Q interfaceC2583QM10035b;
        synchronized (this) {
            interfaceC2583QM10035b = m10035b();
        }
        return interfaceC2583QM10035b;
    }

    /* JADX INFO: renamed from: h */
    public final boolean m10039h(InterfaceC2583Q interfaceC2583Q) {
        boolean z10;
        synchronized (this) {
            if (interfaceC2583Q.mo7786d() == null) {
                z10 = false;
            } else {
                m10040i(interfaceC2583Q.getIndex());
                z10 = true;
            }
        }
        return z10;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x003a  */
    /* JADX INFO: renamed from: i */
    public final InterfaceC2583Q m10040i(int i10) {
        InterfaceC2583Q[] interfaceC2583QArr = this.f9157a;
        Intrinsics.m34619d(interfaceC2583QArr);
        m10030k(m10036c() - 1);
        if (i10 < m10036c()) {
            m10033n(i10, m10036c());
            int i11 = (i10 - 1) / 2;
            if (i10 > 0) {
                InterfaceC2583Q interfaceC2583Q = interfaceC2583QArr[i10];
                Intrinsics.m34619d(interfaceC2583Q);
                InterfaceC2583Q interfaceC2583Q2 = interfaceC2583QArr[i11];
                Intrinsics.m34619d(interfaceC2583Q2);
                if (((Comparable) interfaceC2583Q).compareTo(interfaceC2583Q2) < 0) {
                    m10033n(i10, i11);
                    m10032m(i11);
                } else {
                    m10031l(i10);
                }
            } else {
                m10031l(i10);
            }
        }
        InterfaceC2583Q interfaceC2583Q3 = interfaceC2583QArr[m10036c()];
        Intrinsics.m34619d(interfaceC2583Q3);
        interfaceC2583Q3.mo7785b(null);
        interfaceC2583Q3.setIndex(-1);
        interfaceC2583QArr[m10036c()] = null;
        return interfaceC2583Q3;
    }

    /* JADX INFO: renamed from: j */
    public final InterfaceC2583Q m10041j() {
        InterfaceC2583Q interfaceC2583QM10040i;
        synchronized (this) {
            interfaceC2583QM10040i = m10036c() > 0 ? m10040i(0) : null;
        }
        return interfaceC2583QM10040i;
    }
}
