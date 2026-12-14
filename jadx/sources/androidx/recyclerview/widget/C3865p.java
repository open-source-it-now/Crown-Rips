package androidx.recyclerview.widget;

import androidx.collection.C3495i;
import androidx.collection.C3503q;
import androidx.core.util.Pools$SimplePool;
import p144M.InterfaceC1453d;

/* JADX INFO: renamed from: androidx.recyclerview.widget.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3865p {

    /* JADX INFO: renamed from: a */
    final C3503q f15573a = new C3503q();

    /* JADX INFO: renamed from: b */
    final C3495i f15574b = new C3495i();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.p$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {

        /* JADX INFO: renamed from: d */
        static InterfaceC1453d f15575d = new Pools$SimplePool(20);

        /* JADX INFO: renamed from: a */
        int f15576a;

        /* JADX INFO: renamed from: b */
        RecyclerView.AbstractC3830m.b f15577b;

        /* JADX INFO: renamed from: c */
        RecyclerView.AbstractC3830m.b f15578c;

        private a() {
        }

        /* JADX INFO: renamed from: a */
        static void m17381a() {
            while (f15575d.mo4847b() != null) {
            }
        }

        /* JADX INFO: renamed from: b */
        static a m17382b() {
            a aVar = (a) f15575d.mo4847b();
            return aVar == null ? new a() : aVar;
        }

        /* JADX INFO: renamed from: c */
        static void m17383c(a aVar) {
            aVar.f15576a = 0;
            aVar.f15577b = null;
            aVar.f15578c = null;
            f15575d.mo4846a(aVar);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.p$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    interface b {
        /* JADX INFO: renamed from: a */
        void mo16799a(RecyclerView.AbstractC3817D abstractC3817D);

        /* JADX INFO: renamed from: b */
        void mo16800b(RecyclerView.AbstractC3817D abstractC3817D, RecyclerView.AbstractC3830m.b bVar, RecyclerView.AbstractC3830m.b bVar2);

        /* JADX INFO: renamed from: c */
        void mo16801c(RecyclerView.AbstractC3817D abstractC3817D, RecyclerView.AbstractC3830m.b bVar, RecyclerView.AbstractC3830m.b bVar2);

        /* JADX INFO: renamed from: d */
        void mo16802d(RecyclerView.AbstractC3817D abstractC3817D, RecyclerView.AbstractC3830m.b bVar, RecyclerView.AbstractC3830m.b bVar2);
    }

    C3865p() {
    }

    /* JADX INFO: renamed from: l */
    private RecyclerView.AbstractC3830m.b m17364l(RecyclerView.AbstractC3817D abstractC3817D, int i10) {
        a aVar;
        RecyclerView.AbstractC3830m.b bVar;
        int iM14195e = this.f15573a.m14195e(abstractC3817D);
        if (iM14195e >= 0 && (aVar = (a) this.f15573a.m14200k(iM14195e)) != null) {
            int i11 = aVar.f15576a;
            if ((i11 & i10) != 0) {
                int i12 = (~i10) & i11;
                aVar.f15576a = i12;
                if (i10 == 4) {
                    bVar = aVar.f15577b;
                } else {
                    if (i10 != 8) {
                        throw new IllegalArgumentException("Must provide flag PRE or POST");
                    }
                    bVar = aVar.f15578c;
                }
                if ((i12 & 12) == 0) {
                    this.f15573a.m14198i(iM14195e);
                    a.m17383c(aVar);
                }
                return bVar;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: a */
    void m17365a(RecyclerView.AbstractC3817D abstractC3817D, RecyclerView.AbstractC3830m.b bVar) {
        a aVarM17382b = (a) this.f15573a.get(abstractC3817D);
        if (aVarM17382b == null) {
            aVarM17382b = a.m17382b();
            this.f15573a.put(abstractC3817D, aVarM17382b);
        }
        aVarM17382b.f15576a |= 2;
        aVarM17382b.f15577b = bVar;
    }

    /* JADX INFO: renamed from: b */
    void m17366b(RecyclerView.AbstractC3817D abstractC3817D) {
        a aVarM17382b = (a) this.f15573a.get(abstractC3817D);
        if (aVarM17382b == null) {
            aVarM17382b = a.m17382b();
            this.f15573a.put(abstractC3817D, aVarM17382b);
        }
        aVarM17382b.f15576a |= 1;
    }

    /* JADX INFO: renamed from: c */
    void m17367c(long j10, RecyclerView.AbstractC3817D abstractC3817D) {
        this.f15574b.m14157h(j10, abstractC3817D);
    }

    /* JADX INFO: renamed from: d */
    void m17368d(RecyclerView.AbstractC3817D abstractC3817D, RecyclerView.AbstractC3830m.b bVar) {
        a aVarM17382b = (a) this.f15573a.get(abstractC3817D);
        if (aVarM17382b == null) {
            aVarM17382b = a.m17382b();
            this.f15573a.put(abstractC3817D, aVarM17382b);
        }
        aVarM17382b.f15578c = bVar;
        aVarM17382b.f15576a |= 8;
    }

    /* JADX INFO: renamed from: e */
    void m17369e(RecyclerView.AbstractC3817D abstractC3817D, RecyclerView.AbstractC3830m.b bVar) {
        a aVarM17382b = (a) this.f15573a.get(abstractC3817D);
        if (aVarM17382b == null) {
            aVarM17382b = a.m17382b();
            this.f15573a.put(abstractC3817D, aVarM17382b);
        }
        aVarM17382b.f15577b = bVar;
        aVarM17382b.f15576a |= 4;
    }

    /* JADX INFO: renamed from: f */
    void m17370f() {
        this.f15573a.clear();
        this.f15574b.m14151a();
    }

    /* JADX INFO: renamed from: g */
    RecyclerView.AbstractC3817D m17371g(long j10) {
        return (RecyclerView.AbstractC3817D) this.f15574b.m14154d(j10);
    }

    /* JADX INFO: renamed from: h */
    boolean m17372h(RecyclerView.AbstractC3817D abstractC3817D) {
        a aVar = (a) this.f15573a.get(abstractC3817D);
        return (aVar == null || (aVar.f15576a & 1) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: i */
    boolean m17373i(RecyclerView.AbstractC3817D abstractC3817D) {
        a aVar = (a) this.f15573a.get(abstractC3817D);
        return (aVar == null || (aVar.f15576a & 4) == 0) ? false : true;
    }

    /* JADX INFO: renamed from: j */
    void m17374j() {
        a.m17381a();
    }

    /* JADX INFO: renamed from: k */
    public void m17375k(RecyclerView.AbstractC3817D abstractC3817D) {
        m17379p(abstractC3817D);
    }

    /* JADX INFO: renamed from: m */
    RecyclerView.AbstractC3830m.b m17376m(RecyclerView.AbstractC3817D abstractC3817D) {
        return m17364l(abstractC3817D, 8);
    }

    /* JADX INFO: renamed from: n */
    RecyclerView.AbstractC3830m.b m17377n(RecyclerView.AbstractC3817D abstractC3817D) {
        return m17364l(abstractC3817D, 4);
    }

    /* JADX INFO: renamed from: o */
    void m17378o(b bVar) {
        for (int size = this.f15573a.size() - 1; size >= 0; size--) {
            RecyclerView.AbstractC3817D abstractC3817D = (RecyclerView.AbstractC3817D) this.f15573a.m14196g(size);
            a aVar = (a) this.f15573a.m14198i(size);
            int i10 = aVar.f15576a;
            if ((i10 & 3) == 3) {
                bVar.mo16799a(abstractC3817D);
            } else if ((i10 & 1) != 0) {
                RecyclerView.AbstractC3830m.b bVar2 = aVar.f15577b;
                if (bVar2 == null) {
                    bVar.mo16799a(abstractC3817D);
                } else {
                    bVar.mo16801c(abstractC3817D, bVar2, aVar.f15578c);
                }
            } else if ((i10 & 14) == 14) {
                bVar.mo16800b(abstractC3817D, aVar.f15577b, aVar.f15578c);
            } else if ((i10 & 12) == 12) {
                bVar.mo16802d(abstractC3817D, aVar.f15577b, aVar.f15578c);
            } else if ((i10 & 4) != 0) {
                bVar.mo16801c(abstractC3817D, aVar.f15577b, null);
            } else if ((i10 & 8) != 0) {
                bVar.mo16800b(abstractC3817D, aVar.f15577b, aVar.f15578c);
            }
            a.m17383c(aVar);
        }
    }

    /* JADX INFO: renamed from: p */
    void m17379p(RecyclerView.AbstractC3817D abstractC3817D) {
        a aVar = (a) this.f15573a.get(abstractC3817D);
        if (aVar == null) {
            return;
        }
        aVar.f15576a &= -2;
    }

    /* JADX INFO: renamed from: q */
    void m17380q(RecyclerView.AbstractC3817D abstractC3817D) {
        for (int iM14160l = this.f15574b.m14160l() - 1; iM14160l >= 0; iM14160l--) {
            if (abstractC3817D == this.f15574b.m14161m(iM14160l)) {
                this.f15574b.m14159k(iM14160l);
                break;
            }
        }
        a aVar = (a) this.f15573a.remove(abstractC3817D);
        if (aVar != null) {
            a.m17383c(aVar);
        }
    }
}
