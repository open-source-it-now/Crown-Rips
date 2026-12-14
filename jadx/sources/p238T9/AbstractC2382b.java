package p238T9;

import java.util.Arrays;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: T9.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2382b {

    /* JADX INFO: renamed from: a */
    private AbstractC2384d[] f8186a;

    /* JADX INFO: renamed from: b */
    private int f8187b;

    /* JADX INFO: renamed from: c */
    private int f8188c;

    /* JADX INFO: renamed from: g */
    protected final AbstractC2384d m9313g() {
        AbstractC2384d abstractC2384dMo9175h;
        synchronized (this) {
            try {
                AbstractC2384d[] abstractC2384dArrMo9176i = this.f8186a;
                if (abstractC2384dArrMo9176i == null) {
                    abstractC2384dArrMo9176i = mo9176i(2);
                    this.f8186a = abstractC2384dArrMo9176i;
                } else if (this.f8187b >= abstractC2384dArrMo9176i.length) {
                    Object[] objArrCopyOf = Arrays.copyOf(abstractC2384dArrMo9176i, abstractC2384dArrMo9176i.length * 2);
                    Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                    this.f8186a = (AbstractC2384d[]) objArrCopyOf;
                    abstractC2384dArrMo9176i = (AbstractC2384d[]) objArrCopyOf;
                }
                int i10 = this.f8188c;
                do {
                    abstractC2384dMo9175h = abstractC2384dArrMo9176i[i10];
                    if (abstractC2384dMo9175h == null) {
                        abstractC2384dMo9175h = mo9175h();
                        abstractC2384dArrMo9176i[i10] = abstractC2384dMo9175h;
                    }
                    i10++;
                    if (i10 >= abstractC2384dArrMo9176i.length) {
                        i10 = 0;
                    }
                    Intrinsics.m34620e(abstractC2384dMo9175h, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                } while (!abstractC2384dMo9175h.mo9184a(this));
                this.f8188c = i10;
                this.f8187b++;
            } catch (Throwable th) {
                throw th;
            }
        }
        return abstractC2384dMo9175h;
    }

    /* JADX INFO: renamed from: h */
    protected abstract AbstractC2384d mo9175h();

    /* JADX INFO: renamed from: i */
    protected abstract AbstractC2384d[] mo9176i(int i10);

    /* JADX INFO: renamed from: j */
    protected final void m9314j(AbstractC2384d abstractC2384d) {
        int i10;
        InterfaceC8486c[] interfaceC8486cArrMo9185b;
        synchronized (this) {
            try {
                int i11 = this.f8187b - 1;
                this.f8187b = i11;
                if (i11 == 0) {
                    this.f8188c = 0;
                }
                Intrinsics.m34620e(abstractC2384d, "null cannot be cast to non-null type kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot<kotlin.Any>");
                interfaceC8486cArrMo9185b = abstractC2384d.mo9185b(this);
            } catch (Throwable th) {
                throw th;
            }
        }
        for (InterfaceC8486c interfaceC8486c : interfaceC8486cArrMo9185b) {
            if (interfaceC8486c != null) {
                C8208m.a aVar = C8208m.f31136b;
                interfaceC8486c.resumeWith(C8208m.m35233b(Unit.f30640a));
            }
        }
    }

    /* JADX INFO: renamed from: k */
    protected final int m9315k() {
        return this.f8187b;
    }

    /* JADX INFO: renamed from: l */
    protected final AbstractC2384d[] m9316l() {
        return this.f8186a;
    }
}
