package androidx.transition;

import android.animation.TimeInterpolator;
import android.util.AndroidRuntimeException;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: renamed from: androidx.transition.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3903t extends AbstractC3894k {

    /* JADX INFO: renamed from: U */
    int f15881U;

    /* JADX INFO: renamed from: S */
    ArrayList f15879S = new ArrayList();

    /* JADX INFO: renamed from: T */
    private boolean f15880T = true;

    /* JADX INFO: renamed from: V */
    boolean f15882V = false;

    /* JADX INFO: renamed from: W */
    private int f15883W = 0;

    /* JADX INFO: renamed from: androidx.transition.t$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC3900q {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ AbstractC3894k f15884a;

        a(AbstractC3894k abstractC3894k) {
            this.f15884a = abstractC3894k;
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: d */
        public void mo17553d(AbstractC3894k abstractC3894k) {
            this.f15884a.mo17610X();
            abstractC3894k.mo17607T(this);
        }
    }

    /* JADX INFO: renamed from: androidx.transition.t$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b extends AbstractC3900q {

        /* JADX INFO: renamed from: a */
        C3903t f15886a;

        b(C3903t c3903t) {
            this.f15886a = c3903t;
        }

        @Override // androidx.transition.AbstractC3900q, androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: a */
        public void mo17551a(AbstractC3894k abstractC3894k) {
            C3903t c3903t = this.f15886a;
            if (c3903t.f15882V) {
                return;
            }
            c3903t.m17620e0();
            this.f15886a.f15882V = true;
        }

        @Override // androidx.transition.AbstractC3894k.f
        /* JADX INFO: renamed from: d */
        public void mo17553d(AbstractC3894k abstractC3894k) {
            C3903t c3903t = this.f15886a;
            int i10 = c3903t.f15881U - 1;
            c3903t.f15881U = i10;
            if (i10 == 0) {
                c3903t.f15882V = false;
                c3903t.m17627q();
            }
            abstractC3894k.mo17607T(this);
        }
    }

    /* JADX INFO: renamed from: j0 */
    private void m17646j0(AbstractC3894k abstractC3894k) {
        this.f15879S.add(abstractC3894k);
        abstractC3894k.f15855x = this;
    }

    /* JADX INFO: renamed from: s0 */
    private void m17647s0() {
        b bVar = new b(this);
        Iterator it = this.f15879S.iterator();
        while (it.hasNext()) {
            ((AbstractC3894k) it.next()).mo17613a(bVar);
        }
        this.f15881U = this.f15879S.size();
    }

    @Override // androidx.transition.AbstractC3894k
    /* JADX INFO: renamed from: R */
    public void mo17605R(View view) {
        super.mo17605R(view);
        int size = this.f15879S.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((AbstractC3894k) this.f15879S.get(i10)).mo17605R(view);
        }
    }

    @Override // androidx.transition.AbstractC3894k
    /* JADX INFO: renamed from: V */
    public void mo17609V(View view) {
        super.mo17609V(view);
        int size = this.f15879S.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((AbstractC3894k) this.f15879S.get(i10)).mo17609V(view);
        }
    }

    @Override // androidx.transition.AbstractC3894k
    /* JADX INFO: renamed from: X */
    protected void mo17610X() {
        if (this.f15879S.isEmpty()) {
            m17620e0();
            m17627q();
            return;
        }
        m17647s0();
        if (this.f15880T) {
            Iterator it = this.f15879S.iterator();
            while (it.hasNext()) {
                ((AbstractC3894k) it.next()).mo17610X();
            }
            return;
        }
        for (int i10 = 1; i10 < this.f15879S.size(); i10++) {
            ((AbstractC3894k) this.f15879S.get(i10 - 1)).mo17613a(new a((AbstractC3894k) this.f15879S.get(i10)));
        }
        AbstractC3894k abstractC3894k = (AbstractC3894k) this.f15879S.get(0);
        if (abstractC3894k != null) {
            abstractC3894k.mo17610X();
        }
    }

    @Override // androidx.transition.AbstractC3894k
    /* JADX INFO: renamed from: Z */
    public void mo17612Z(AbstractC3894k.e eVar) {
        super.mo17612Z(eVar);
        this.f15883W |= 8;
        int size = this.f15879S.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((AbstractC3894k) this.f15879S.get(i10)).mo17612Z(eVar);
        }
    }

    @Override // androidx.transition.AbstractC3894k
    /* JADX INFO: renamed from: b0 */
    public void mo17616b0(AbstractC3890g abstractC3890g) {
        super.mo17616b0(abstractC3890g);
        this.f15883W |= 4;
        if (this.f15879S != null) {
            for (int i10 = 0; i10 < this.f15879S.size(); i10++) {
                ((AbstractC3894k) this.f15879S.get(i10)).mo17616b0(abstractC3890g);
            }
        }
    }

    @Override // androidx.transition.AbstractC3894k
    /* JADX INFO: renamed from: c0 */
    public void mo17617c0(AbstractC3902s abstractC3902s) {
        super.mo17617c0(abstractC3902s);
        this.f15883W |= 2;
        int size = this.f15879S.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((AbstractC3894k) this.f15879S.get(i10)).mo17617c0(abstractC3902s);
        }
    }

    @Override // androidx.transition.AbstractC3894k
    protected void cancel() {
        super.cancel();
        int size = this.f15879S.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((AbstractC3894k) this.f15879S.get(i10)).cancel();
        }
    }

    @Override // androidx.transition.AbstractC3894k
    /* JADX INFO: renamed from: f */
    public void mo17541f(C3905v c3905v) {
        if (m17603I(c3905v.f15889b)) {
            for (AbstractC3894k abstractC3894k : this.f15879S) {
                if (abstractC3894k.m17603I(c3905v.f15889b)) {
                    abstractC3894k.mo17541f(c3905v);
                    c3905v.f15890c.add(abstractC3894k);
                }
            }
        }
    }

    @Override // androidx.transition.AbstractC3894k
    /* JADX INFO: renamed from: f0 */
    String mo17621f0(String str) {
        String strMo17621f0 = super.mo17621f0(str);
        for (int i10 = 0; i10 < this.f15879S.size(); i10++) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strMo17621f0);
            sb2.append("\n");
            sb2.append(((AbstractC3894k) this.f15879S.get(i10)).mo17621f0(str + "  "));
            strMo17621f0 = sb2.toString();
        }
        return strMo17621f0;
    }

    @Override // androidx.transition.AbstractC3894k
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public C3903t mo17613a(AbstractC3894k.f fVar) {
        return (C3903t) super.mo17613a(fVar);
    }

    @Override // androidx.transition.AbstractC3894k
    /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
    public C3903t mo17615b(View view) {
        for (int i10 = 0; i10 < this.f15879S.size(); i10++) {
            ((AbstractC3894k) this.f15879S.get(i10)).mo17615b(view);
        }
        return (C3903t) super.mo17615b(view);
    }

    /* JADX INFO: renamed from: i0 */
    public C3903t m17650i0(AbstractC3894k abstractC3894k) {
        m17646j0(abstractC3894k);
        long j10 = this.f15840c;
        if (j10 >= 0) {
            abstractC3894k.mo17611Y(j10);
        }
        if ((this.f15883W & 1) != 0) {
            abstractC3894k.mo17614a0(m17630t());
        }
        if ((this.f15883W & 2) != 0) {
            m17634x();
            abstractC3894k.mo17617c0(null);
        }
        if ((this.f15883W & 4) != 0) {
            abstractC3894k.mo17616b0(m17633w());
        }
        if ((this.f15883W & 8) != 0) {
            abstractC3894k.mo17612Z(m17629s());
        }
        return this;
    }

    @Override // androidx.transition.AbstractC3894k
    /* JADX INFO: renamed from: j */
    void mo17622j(C3905v c3905v) {
        super.mo17622j(c3905v);
        int size = this.f15879S.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((AbstractC3894k) this.f15879S.get(i10)).mo17622j(c3905v);
        }
    }

    @Override // androidx.transition.AbstractC3894k
    /* JADX INFO: renamed from: k */
    public void mo17544k(C3905v c3905v) {
        if (m17603I(c3905v.f15889b)) {
            for (AbstractC3894k abstractC3894k : this.f15879S) {
                if (abstractC3894k.m17603I(c3905v.f15889b)) {
                    abstractC3894k.mo17544k(c3905v);
                    c3905v.f15890c.add(abstractC3894k);
                }
            }
        }
    }

    /* JADX INFO: renamed from: k0 */
    public AbstractC3894k m17651k0(int i10) {
        if (i10 < 0 || i10 >= this.f15879S.size()) {
            return null;
        }
        return (AbstractC3894k) this.f15879S.get(i10);
    }

    /* JADX INFO: renamed from: l0 */
    public int m17652l0() {
        return this.f15879S.size();
    }

    @Override // androidx.transition.AbstractC3894k
    /* JADX INFO: renamed from: m0, reason: merged with bridge method [inline-methods] */
    public C3903t mo17607T(AbstractC3894k.f fVar) {
        return (C3903t) super.mo17607T(fVar);
    }

    @Override // androidx.transition.AbstractC3894k
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public AbstractC3894k clone() {
        C3903t c3903t = (C3903t) super.clone();
        c3903t.f15879S = new ArrayList();
        int size = this.f15879S.size();
        for (int i10 = 0; i10 < size; i10++) {
            c3903t.m17646j0(((AbstractC3894k) this.f15879S.get(i10)).clone());
        }
        return c3903t;
    }

    @Override // androidx.transition.AbstractC3894k
    /* JADX INFO: renamed from: n0, reason: merged with bridge method [inline-methods] */
    public C3903t mo17608U(View view) {
        for (int i10 = 0; i10 < this.f15879S.size(); i10++) {
            ((AbstractC3894k) this.f15879S.get(i10)).mo17608U(view);
        }
        return (C3903t) super.mo17608U(view);
    }

    @Override // androidx.transition.AbstractC3894k
    /* JADX INFO: renamed from: o0, reason: merged with bridge method [inline-methods] */
    public C3903t mo17611Y(long j10) {
        ArrayList arrayList;
        super.mo17611Y(j10);
        if (this.f15840c >= 0 && (arrayList = this.f15879S) != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((AbstractC3894k) this.f15879S.get(i10)).mo17611Y(j10);
            }
        }
        return this;
    }

    @Override // androidx.transition.AbstractC3894k
    /* JADX INFO: renamed from: p */
    void mo17626p(ViewGroup viewGroup, C3906w c3906w, C3906w c3906w2, ArrayList arrayList, ArrayList arrayList2) {
        long jM17597A = m17597A();
        int size = this.f15879S.size();
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC3894k abstractC3894k = (AbstractC3894k) this.f15879S.get(i10);
            if (jM17597A > 0 && (this.f15880T || i10 == 0)) {
                long jM17597A2 = abstractC3894k.m17597A();
                if (jM17597A2 > 0) {
                    abstractC3894k.mo17618d0(jM17597A2 + jM17597A);
                } else {
                    abstractC3894k.mo17618d0(jM17597A);
                }
            }
            abstractC3894k.mo17626p(viewGroup, c3906w, c3906w2, arrayList, arrayList2);
        }
    }

    @Override // androidx.transition.AbstractC3894k
    /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
    public C3903t mo17614a0(TimeInterpolator timeInterpolator) {
        this.f15883W |= 1;
        ArrayList arrayList = this.f15879S;
        if (arrayList != null) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((AbstractC3894k) this.f15879S.get(i10)).mo17614a0(timeInterpolator);
            }
        }
        return (C3903t) super.mo17614a0(timeInterpolator);
    }

    /* JADX INFO: renamed from: q0 */
    public C3903t m17657q0(int i10) {
        if (i10 == 0) {
            this.f15880T = true;
            return this;
        }
        if (i10 == 1) {
            this.f15880T = false;
            return this;
        }
        throw new AndroidRuntimeException("Invalid parameter for TransitionSet ordering: " + i10);
    }

    @Override // androidx.transition.AbstractC3894k
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public C3903t mo17618d0(long j10) {
        return (C3903t) super.mo17618d0(j10);
    }
}
