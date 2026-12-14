package androidx.recyclerview.widget;

import androidx.core.util.Pools$SimplePool;
import java.util.ArrayList;
import java.util.List;
import p144M.InterfaceC1453d;

/* JADX INFO: renamed from: androidx.recyclerview.widget.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C3850a implements C3857h.a {

    /* JADX INFO: renamed from: a */
    private InterfaceC1453d f15413a;

    /* JADX INFO: renamed from: b */
    final ArrayList f15414b;

    /* JADX INFO: renamed from: c */
    final ArrayList f15415c;

    /* JADX INFO: renamed from: d */
    final a f15416d;

    /* JADX INFO: renamed from: e */
    Runnable f15417e;

    /* JADX INFO: renamed from: f */
    final boolean f15418f;

    /* JADX INFO: renamed from: g */
    final C3857h f15419g;

    /* JADX INFO: renamed from: h */
    private int f15420h;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    interface a {
        /* JADX INFO: renamed from: a */
        void mo16814a(int i10, int i11);

        /* JADX INFO: renamed from: b */
        void mo16815b(b bVar);

        /* JADX INFO: renamed from: c */
        void mo16816c(int i10, int i11, Object obj);

        /* JADX INFO: renamed from: d */
        void mo16817d(b bVar);

        /* JADX INFO: renamed from: e */
        RecyclerView.AbstractC3817D mo16818e(int i10);

        /* JADX INFO: renamed from: f */
        void mo16819f(int i10, int i11);

        /* JADX INFO: renamed from: g */
        void mo16820g(int i10, int i11);

        /* JADX INFO: renamed from: h */
        void mo16821h(int i10, int i11);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b {

        /* JADX INFO: renamed from: a */
        int f15421a;

        /* JADX INFO: renamed from: b */
        int f15422b;

        /* JADX INFO: renamed from: c */
        Object f15423c;

        /* JADX INFO: renamed from: d */
        int f15424d;

        b(int i10, int i11, int i12, Object obj) {
            this.f15421a = i10;
            this.f15422b = i11;
            this.f15424d = i12;
            this.f15423c = obj;
        }

        /* JADX INFO: renamed from: a */
        String m17201a() {
            int i10 = this.f15421a;
            if (i10 == 1) {
                return "add";
            }
            if (i10 == 2) {
                return "rm";
            }
            if (i10 != 4) {
                return i10 != 8 ? "??" : "mv";
            }
            return "up";
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            int i10 = this.f15421a;
            if (i10 != bVar.f15421a) {
                return false;
            }
            if (i10 == 8 && Math.abs(this.f15424d - this.f15422b) == 1 && this.f15424d == bVar.f15422b && this.f15422b == bVar.f15424d) {
                return true;
            }
            if (this.f15424d != bVar.f15424d || this.f15422b != bVar.f15422b) {
                return false;
            }
            Object obj2 = this.f15423c;
            if (obj2 != null) {
                if (!obj2.equals(bVar.f15423c)) {
                    return false;
                }
            } else if (bVar.f15423c != null) {
                return false;
            }
            return true;
        }

        public int hashCode() {
            return (((this.f15421a * 31) + this.f15422b) * 31) + this.f15424d;
        }

        public String toString() {
            return Integer.toHexString(System.identityHashCode(this)) + "[" + m17201a() + ",s:" + this.f15422b + "c:" + this.f15424d + ",p:" + this.f15423c + "]";
        }
    }

    C3850a(a aVar) {
        this(aVar, false);
    }

    /* JADX INFO: renamed from: c */
    private void m17179c(b bVar) {
        m17185r(bVar);
    }

    /* JADX INFO: renamed from: d */
    private void m17180d(b bVar) {
        m17185r(bVar);
    }

    /* JADX INFO: renamed from: f */
    private void m17181f(b bVar) {
        boolean z10;
        byte b10;
        int i10 = bVar.f15422b;
        int i11 = bVar.f15424d + i10;
        byte b11 = -1;
        int i12 = i10;
        int i13 = 0;
        while (i12 < i11) {
            if (this.f15416d.mo16818e(i12) != null || m17183h(i12)) {
                if (b11 == 0) {
                    m17184k(mo17188b(2, i10, i13, null));
                    z10 = true;
                } else {
                    z10 = false;
                }
                b10 = 1;
            } else {
                if (b11 == 1) {
                    m17185r(mo17188b(2, i10, i13, null));
                    z10 = true;
                } else {
                    z10 = false;
                }
                b10 = 0;
            }
            if (z10) {
                i12 -= i13;
                i11 -= i13;
                i13 = 1;
            } else {
                i13++;
            }
            i12++;
            b11 = b10;
        }
        if (i13 != bVar.f15424d) {
            mo17187a(bVar);
            bVar = mo17188b(2, i10, i13, null);
        }
        if (b11 == 0) {
            m17184k(bVar);
        } else {
            m17185r(bVar);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m17182g(b bVar) {
        int i10 = bVar.f15422b;
        int i11 = bVar.f15424d + i10;
        int i12 = 0;
        byte b10 = -1;
        int i13 = i10;
        while (i10 < i11) {
            if (this.f15416d.mo16818e(i10) != null || m17183h(i10)) {
                if (b10 == 0) {
                    m17184k(mo17188b(4, i13, i12, bVar.f15423c));
                    i13 = i10;
                    i12 = 0;
                }
                b10 = 1;
            } else {
                if (b10 == 1) {
                    m17185r(mo17188b(4, i13, i12, bVar.f15423c));
                    i13 = i10;
                    i12 = 0;
                }
                b10 = 0;
            }
            i12++;
            i10++;
        }
        if (i12 != bVar.f15424d) {
            Object obj = bVar.f15423c;
            mo17187a(bVar);
            bVar = mo17188b(4, i13, i12, obj);
        }
        if (b10 == 0) {
            m17184k(bVar);
        } else {
            m17185r(bVar);
        }
    }

    /* JADX INFO: renamed from: h */
    private boolean m17183h(int i10) {
        int size = this.f15415c.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = (b) this.f15415c.get(i11);
            int i12 = bVar.f15421a;
            if (i12 == 8) {
                if (m17194n(bVar.f15424d, i11 + 1) == i10) {
                    return true;
                }
            } else if (i12 == 1) {
                int i13 = bVar.f15422b;
                int i14 = bVar.f15424d + i13;
                while (i13 < i14) {
                    if (m17194n(i13, i11 + 1) == i10) {
                        return true;
                    }
                    i13++;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: k */
    private void m17184k(b bVar) {
        int i10;
        int i11 = bVar.f15421a;
        if (i11 == 1 || i11 == 8) {
            throw new IllegalArgumentException("should not dispatch add or move for pre layout");
        }
        int iM17186v = m17186v(bVar.f15422b, i11);
        int i12 = bVar.f15422b;
        int i13 = bVar.f15421a;
        if (i13 == 2) {
            i10 = 0;
        } else {
            if (i13 != 4) {
                throw new IllegalArgumentException("op should be remove or update." + bVar);
            }
            i10 = 1;
        }
        int i14 = 1;
        for (int i15 = 1; i15 < bVar.f15424d; i15++) {
            int iM17186v2 = m17186v(bVar.f15422b + (i10 * i15), bVar.f15421a);
            int i16 = bVar.f15421a;
            if (i16 == 2 ? iM17186v2 != iM17186v : !(i16 == 4 && iM17186v2 == iM17186v + 1)) {
                b bVarMo17188b = mo17188b(i16, iM17186v, i14, bVar.f15423c);
                m17192l(bVarMo17188b, i12);
                mo17187a(bVarMo17188b);
                if (bVar.f15421a == 4) {
                    i12 += i14;
                }
                i14 = 1;
                iM17186v = iM17186v2;
            } else {
                i14++;
            }
        }
        Object obj = bVar.f15423c;
        mo17187a(bVar);
        if (i14 > 0) {
            b bVarMo17188b2 = mo17188b(bVar.f15421a, iM17186v, i14, obj);
            m17192l(bVarMo17188b2, i12);
            mo17187a(bVarMo17188b2);
        }
    }

    /* JADX INFO: renamed from: r */
    private void m17185r(b bVar) {
        this.f15415c.add(bVar);
        int i10 = bVar.f15421a;
        if (i10 == 1) {
            this.f15416d.mo16820g(bVar.f15422b, bVar.f15424d);
            return;
        }
        if (i10 == 2) {
            this.f15416d.mo16819f(bVar.f15422b, bVar.f15424d);
            return;
        }
        if (i10 == 4) {
            this.f15416d.mo16816c(bVar.f15422b, bVar.f15424d, bVar.f15423c);
        } else {
            if (i10 == 8) {
                this.f15416d.mo16814a(bVar.f15422b, bVar.f15424d);
                return;
            }
            throw new IllegalArgumentException("Unknown update op type for " + bVar);
        }
    }

    /* JADX INFO: renamed from: v */
    private int m17186v(int i10, int i11) {
        int i12;
        int i13;
        for (int size = this.f15415c.size() - 1; size >= 0; size--) {
            b bVar = (b) this.f15415c.get(size);
            int i14 = bVar.f15421a;
            if (i14 == 8) {
                int i15 = bVar.f15422b;
                int i16 = bVar.f15424d;
                if (i15 < i16) {
                    i13 = i15;
                    i12 = i16;
                } else {
                    i12 = i15;
                    i13 = i16;
                }
                if (i10 < i13 || i10 > i12) {
                    if (i10 < i15) {
                        if (i11 == 1) {
                            bVar.f15422b = i15 + 1;
                            bVar.f15424d = i16 + 1;
                        } else if (i11 == 2) {
                            bVar.f15422b = i15 - 1;
                            bVar.f15424d = i16 - 1;
                        }
                    }
                } else if (i13 == i15) {
                    if (i11 == 1) {
                        bVar.f15424d = i16 + 1;
                    } else if (i11 == 2) {
                        bVar.f15424d = i16 - 1;
                    }
                    i10++;
                } else {
                    if (i11 == 1) {
                        bVar.f15422b = i15 + 1;
                    } else if (i11 == 2) {
                        bVar.f15422b = i15 - 1;
                    }
                    i10--;
                }
            } else {
                int i17 = bVar.f15422b;
                if (i17 <= i10) {
                    if (i14 == 1) {
                        i10 -= bVar.f15424d;
                    } else if (i14 == 2) {
                        i10 += bVar.f15424d;
                    }
                } else if (i11 == 1) {
                    bVar.f15422b = i17 + 1;
                } else if (i11 == 2) {
                    bVar.f15422b = i17 - 1;
                }
            }
        }
        for (int size2 = this.f15415c.size() - 1; size2 >= 0; size2--) {
            b bVar2 = (b) this.f15415c.get(size2);
            if (bVar2.f15421a == 8) {
                int i18 = bVar2.f15424d;
                if (i18 == bVar2.f15422b || i18 < 0) {
                    this.f15415c.remove(size2);
                    mo17187a(bVar2);
                }
            } else if (bVar2.f15424d <= 0) {
                this.f15415c.remove(size2);
                mo17187a(bVar2);
            }
        }
        return i10;
    }

    @Override // androidx.recyclerview.widget.C3857h.a
    /* JADX INFO: renamed from: a */
    public void mo17187a(b bVar) {
        if (this.f15418f) {
            return;
        }
        bVar.f15423c = null;
        this.f15413a.mo4846a(bVar);
    }

    @Override // androidx.recyclerview.widget.C3857h.a
    /* JADX INFO: renamed from: b */
    public b mo17188b(int i10, int i11, int i12, Object obj) {
        b bVar = (b) this.f15413a.mo4847b();
        if (bVar == null) {
            return new b(i10, i11, i12, obj);
        }
        bVar.f15421a = i10;
        bVar.f15422b = i11;
        bVar.f15424d = i12;
        bVar.f15423c = obj;
        return bVar;
    }

    /* JADX INFO: renamed from: e */
    public int m17189e(int i10) {
        int size = this.f15414b.size();
        for (int i11 = 0; i11 < size; i11++) {
            b bVar = (b) this.f15414b.get(i11);
            int i12 = bVar.f15421a;
            if (i12 != 1) {
                if (i12 == 2) {
                    int i13 = bVar.f15422b;
                    if (i13 <= i10) {
                        int i14 = bVar.f15424d;
                        if (i13 + i14 > i10) {
                            return -1;
                        }
                        i10 -= i14;
                    } else {
                        continue;
                    }
                } else if (i12 == 8) {
                    int i15 = bVar.f15422b;
                    if (i15 == i10) {
                        i10 = bVar.f15424d;
                    } else {
                        if (i15 < i10) {
                            i10--;
                        }
                        if (bVar.f15424d <= i10) {
                            i10++;
                        }
                    }
                }
            } else if (bVar.f15422b <= i10) {
                i10 += bVar.f15424d;
            }
        }
        return i10;
    }

    /* JADX INFO: renamed from: i */
    void m17190i() {
        int size = this.f15415c.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f15416d.mo16817d((b) this.f15415c.get(i10));
        }
        m17199t(this.f15415c);
        this.f15420h = 0;
    }

    /* JADX INFO: renamed from: j */
    void m17191j() {
        m17190i();
        int size = this.f15414b.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = (b) this.f15414b.get(i10);
            int i11 = bVar.f15421a;
            if (i11 == 1) {
                this.f15416d.mo16817d(bVar);
                this.f15416d.mo16820g(bVar.f15422b, bVar.f15424d);
            } else if (i11 == 2) {
                this.f15416d.mo16817d(bVar);
                this.f15416d.mo16821h(bVar.f15422b, bVar.f15424d);
            } else if (i11 == 4) {
                this.f15416d.mo16817d(bVar);
                this.f15416d.mo16816c(bVar.f15422b, bVar.f15424d, bVar.f15423c);
            } else if (i11 == 8) {
                this.f15416d.mo16817d(bVar);
                this.f15416d.mo16814a(bVar.f15422b, bVar.f15424d);
            }
            Runnable runnable = this.f15417e;
            if (runnable != null) {
                runnable.run();
            }
        }
        m17199t(this.f15414b);
        this.f15420h = 0;
    }

    /* JADX INFO: renamed from: l */
    void m17192l(b bVar, int i10) {
        this.f15416d.mo16815b(bVar);
        int i11 = bVar.f15421a;
        if (i11 == 2) {
            this.f15416d.mo16821h(i10, bVar.f15424d);
        } else {
            if (i11 != 4) {
                throw new IllegalArgumentException("only remove and update ops can be dispatched in first pass");
            }
            this.f15416d.mo16816c(i10, bVar.f15424d, bVar.f15423c);
        }
    }

    /* JADX INFO: renamed from: m */
    int m17193m(int i10) {
        return m17194n(i10, 0);
    }

    /* JADX INFO: renamed from: n */
    int m17194n(int i10, int i11) {
        int size = this.f15415c.size();
        while (i11 < size) {
            b bVar = (b) this.f15415c.get(i11);
            int i12 = bVar.f15421a;
            if (i12 == 8) {
                int i13 = bVar.f15422b;
                if (i13 == i10) {
                    i10 = bVar.f15424d;
                } else {
                    if (i13 < i10) {
                        i10--;
                    }
                    if (bVar.f15424d <= i10) {
                        i10++;
                    }
                }
            } else {
                int i14 = bVar.f15422b;
                if (i14 > i10) {
                    continue;
                } else if (i12 == 2) {
                    int i15 = bVar.f15424d;
                    if (i10 < i14 + i15) {
                        return -1;
                    }
                    i10 -= i15;
                } else if (i12 == 1) {
                    i10 += bVar.f15424d;
                }
            }
            i11++;
        }
        return i10;
    }

    /* JADX INFO: renamed from: o */
    boolean m17195o(int i10) {
        return (this.f15420h & i10) != 0;
    }

    /* JADX INFO: renamed from: p */
    boolean m17196p() {
        return this.f15414b.size() > 0;
    }

    /* JADX INFO: renamed from: q */
    boolean m17197q() {
        return (this.f15415c.isEmpty() || this.f15414b.isEmpty()) ? false : true;
    }

    /* JADX INFO: renamed from: s */
    void m17198s() {
        this.f15419g.m17296b(this.f15414b);
        int size = this.f15414b.size();
        for (int i10 = 0; i10 < size; i10++) {
            b bVar = (b) this.f15414b.get(i10);
            int i11 = bVar.f15421a;
            if (i11 == 1) {
                m17179c(bVar);
            } else if (i11 == 2) {
                m17181f(bVar);
            } else if (i11 == 4) {
                m17182g(bVar);
            } else if (i11 == 8) {
                m17180d(bVar);
            }
            Runnable runnable = this.f15417e;
            if (runnable != null) {
                runnable.run();
            }
        }
        this.f15414b.clear();
    }

    /* JADX INFO: renamed from: t */
    void m17199t(List list) {
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            mo17187a((b) list.get(i10));
        }
        list.clear();
    }

    /* JADX INFO: renamed from: u */
    void m17200u() {
        m17199t(this.f15414b);
        m17199t(this.f15415c);
        this.f15420h = 0;
    }

    C3850a(a aVar, boolean z10) {
        this.f15413a = new Pools$SimplePool(30);
        this.f15414b = new ArrayList();
        this.f15415c = new ArrayList();
        this.f15420h = 0;
        this.f15416d = aVar;
        this.f15418f = z10;
        this.f15419g = new C3857h(this);
    }
}
