package p218S1;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import p074G1.C0771a;
import p098I1.AbstractC0922i;
import p098I1.AbstractC0924k;
import p098I1.InterfaceC0927n;

/* JADX INFO: renamed from: S1.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2300h implements InterfaceC0927n {

    /* JADX INFO: renamed from: a */
    private final List f7879a;

    /* JADX INFO: renamed from: b */
    private final boolean f7880b;

    private C2300h(List list, boolean z10) {
        AbstractC0924k.m3498c(!list.isEmpty(), "List of suppliers is empty!");
        this.f7879a = list;
        this.f7880b = z10;
    }

    /* JADX INFO: renamed from: c */
    public static C2300h m8998c(List list, boolean z10) {
        return new C2300h(list, z10);
    }

    @Override // p098I1.InterfaceC0927n
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public InterfaceC2295c get() {
        return new a();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2300h) {
            return AbstractC0922i.m3489a(this.f7879a, ((C2300h) obj).f7879a);
        }
        return false;
    }

    public int hashCode() {
        return this.f7879a.hashCode();
    }

    public String toString() {
        return AbstractC0922i.m3490b(this).m3494b("list", this.f7879a).toString();
    }

    /* JADX INFO: renamed from: S1.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class a extends AbstractC2293a {

        /* JADX INFO: renamed from: h */
        private ArrayList f7881h;

        /* JADX INFO: renamed from: i */
        private int f7882i;

        /* JADX INFO: renamed from: j */
        private int f7883j;

        /* JADX INFO: renamed from: k */
        private AtomicInteger f7884k;

        /* JADX INFO: renamed from: l */
        private Throwable f7885l;

        /* JADX INFO: renamed from: m */
        private Map f7886m;

        public a() {
            if (C2300h.this.f7880b) {
                return;
            }
            m9011z();
        }

        /* JADX INFO: renamed from: A */
        private synchronized InterfaceC2295c m9000A(int i10) {
            InterfaceC2295c interfaceC2295c;
            ArrayList arrayList = this.f7881h;
            interfaceC2295c = null;
            if (arrayList != null && i10 < arrayList.size()) {
                interfaceC2295c = (InterfaceC2295c) this.f7881h.set(i10, null);
            }
            return interfaceC2295c;
        }

        /* JADX INFO: renamed from: B */
        private synchronized InterfaceC2295c m9001B(int i10) {
            ArrayList arrayList;
            arrayList = this.f7881h;
            return (arrayList == null || i10 >= arrayList.size()) ? null : (InterfaceC2295c) this.f7881h.get(i10);
        }

        /* JADX INFO: renamed from: C */
        private synchronized InterfaceC2295c m9002C() {
            return m9001B(this.f7882i);
        }

        /* JADX INFO: renamed from: D */
        private void m9003D() {
            Throwable th;
            if (this.f7884k.incrementAndGet() != this.f7883j || (th = this.f7885l) == null) {
                return;
            }
            m8970p(th, this.f7886m);
        }

        /* JADX INFO: renamed from: E */
        private void m9004E(int i10, InterfaceC2295c interfaceC2295c, boolean z10) {
            synchronized (this) {
                try {
                    int i11 = this.f7882i;
                    if (interfaceC2295c == m9001B(i10) && i10 != this.f7882i) {
                        if (m9002C() == null || (z10 && i10 < this.f7882i)) {
                            this.f7882i = i10;
                        } else {
                            i10 = i11;
                        }
                        while (i11 > i10) {
                            m9010y(m9000A(i11));
                            i11--;
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: F */
        public void m9005F(int i10, InterfaceC2295c interfaceC2295c) {
            m9010y(m9007H(i10, interfaceC2295c));
            if (i10 == 0) {
                this.f7885l = interfaceC2295c.mo8960c();
                this.f7886m = interfaceC2295c.getExtras();
            }
            m9003D();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: G */
        public void m9006G(int i10, InterfaceC2295c interfaceC2295c) {
            m9004E(i10, interfaceC2295c, interfaceC2295c.mo8958a());
            if (interfaceC2295c == m9002C()) {
                m8972t(null, i10 == 0 && interfaceC2295c.mo8958a(), interfaceC2295c.getExtras());
            }
            m9003D();
        }

        /* JADX INFO: renamed from: H */
        private synchronized InterfaceC2295c m9007H(int i10, InterfaceC2295c interfaceC2295c) {
            if (interfaceC2295c == m9002C()) {
                return null;
            }
            if (interfaceC2295c != m9001B(i10)) {
                return interfaceC2295c;
            }
            return m9000A(i10);
        }

        /* JADX INFO: renamed from: y */
        private void m9010y(InterfaceC2295c interfaceC2295c) {
            if (interfaceC2295c != null) {
                interfaceC2295c.close();
            }
        }

        /* JADX INFO: renamed from: z */
        private void m9011z() {
            if (this.f7884k != null) {
                return;
            }
            synchronized (this) {
                try {
                    if (this.f7884k == null) {
                        this.f7884k = new AtomicInteger(0);
                        int size = C2300h.this.f7879a.size();
                        this.f7883j = size;
                        this.f7882i = size;
                        this.f7881h = new ArrayList(size);
                        for (int i10 = 0; i10 < size; i10++) {
                            InterfaceC2295c interfaceC2295c = (InterfaceC2295c) ((InterfaceC0927n) C2300h.this.f7879a.get(i10)).get();
                            this.f7881h.add(interfaceC2295c);
                            interfaceC2295c.mo8962e(new C9533a(i10), C0771a.m3083g());
                            if (interfaceC2295c.mo8959b()) {
                                break;
                            }
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // p218S1.AbstractC2293a, p218S1.InterfaceC2295c
        /* JADX INFO: renamed from: b */
        public synchronized boolean mo8959b() {
            InterfaceC2295c interfaceC2295cM9002C;
            try {
                if (C2300h.this.f7880b) {
                    m9011z();
                }
                interfaceC2295cM9002C = m9002C();
            } catch (Throwable th) {
                throw th;
            }
            return interfaceC2295cM9002C != null && interfaceC2295cM9002C.mo8959b();
        }

        @Override // p218S1.AbstractC2293a, p218S1.InterfaceC2295c
        public boolean close() {
            if (C2300h.this.f7880b) {
                m9011z();
            }
            synchronized (this) {
                try {
                    if (!super.close()) {
                        return false;
                    }
                    ArrayList arrayList = this.f7881h;
                    this.f7881h = null;
                    if (arrayList == null) {
                        return true;
                    }
                    for (int i10 = 0; i10 < arrayList.size(); i10++) {
                        m9010y((InterfaceC2295c) arrayList.get(i10));
                    }
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // p218S1.AbstractC2293a, p218S1.InterfaceC2295c
        public synchronized Object getResult() {
            InterfaceC2295c interfaceC2295cM9002C;
            try {
                if (C2300h.this.f7880b) {
                    m9011z();
                }
                interfaceC2295cM9002C = m9002C();
            } catch (Throwable th) {
                throw th;
            }
            return interfaceC2295cM9002C != null ? interfaceC2295cM9002C.getResult() : null;
        }

        /* JADX INFO: renamed from: S1.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        private class C9533a implements InterfaceC2297e {

            /* JADX INFO: renamed from: a */
            private int f7888a;

            public C9533a(int i10) {
                this.f7888a = i10;
            }

            @Override // p218S1.InterfaceC2297e
            /* JADX INFO: renamed from: a */
            public void mo8973a(InterfaceC2295c interfaceC2295c) {
                if (interfaceC2295c.mo8959b()) {
                    a.this.m9006G(this.f7888a, interfaceC2295c);
                } else if (interfaceC2295c.mo8958a()) {
                    a.this.m9005F(this.f7888a, interfaceC2295c);
                }
            }

            @Override // p218S1.InterfaceC2297e
            /* JADX INFO: renamed from: c */
            public void mo8975c(InterfaceC2295c interfaceC2295c) {
                a.this.m9005F(this.f7888a, interfaceC2295c);
            }

            @Override // p218S1.InterfaceC2297e
            /* JADX INFO: renamed from: d */
            public void mo8976d(InterfaceC2295c interfaceC2295c) {
                if (this.f7888a == 0) {
                    a.this.m8971r(interfaceC2295c.mo8961d());
                }
            }

            @Override // p218S1.InterfaceC2297e
            /* JADX INFO: renamed from: b */
            public void mo8974b(InterfaceC2295c interfaceC2295c) {
            }
        }
    }
}
