package androidx.recyclerview.widget;

import java.util.List;

/* JADX INFO: renamed from: androidx.recyclerview.widget.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3857h {

    /* JADX INFO: renamed from: a */
    final a f15549a;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    interface a {
        /* JADX INFO: renamed from: a */
        void mo17187a(C3850a.b bVar);

        /* JADX INFO: renamed from: b */
        C3850a.b mo17188b(int i10, int i11, int i12, Object obj);
    }

    C3857h(a aVar) {
        this.f15549a = aVar;
    }

    /* JADX INFO: renamed from: a */
    private int m17293a(List list) {
        boolean z10 = false;
        for (int size = list.size() - 1; size >= 0; size--) {
            if (((C3850a.b) list.get(size)).f15421a != 8) {
                z10 = true;
            } else if (z10) {
                return size;
            }
        }
        return -1;
    }

    /* JADX INFO: renamed from: c */
    private void m17294c(List list, int i10, C3850a.b bVar, int i11, C3850a.b bVar2) {
        int i12 = bVar.f15424d;
        int i13 = bVar2.f15422b;
        int i14 = i12 < i13 ? -1 : 0;
        int i15 = bVar.f15422b;
        if (i15 < i13) {
            i14++;
        }
        if (i13 <= i15) {
            bVar.f15422b = i15 + bVar2.f15424d;
        }
        int i16 = bVar2.f15422b;
        if (i16 <= i12) {
            bVar.f15424d = i12 + bVar2.f15424d;
        }
        bVar2.f15422b = i16 + i14;
        list.set(i10, bVar2);
        list.set(i11, bVar);
    }

    /* JADX INFO: renamed from: d */
    private void m17295d(List list, int i10, int i11) {
        C3850a.b bVar = (C3850a.b) list.get(i10);
        C3850a.b bVar2 = (C3850a.b) list.get(i11);
        int i12 = bVar2.f15421a;
        if (i12 == 1) {
            m17294c(list, i10, bVar, i11, bVar2);
        } else if (i12 == 2) {
            m17297e(list, i10, bVar, i11, bVar2);
        } else {
            if (i12 != 4) {
                return;
            }
            m17298f(list, i10, bVar, i11, bVar2);
        }
    }

    /* JADX INFO: renamed from: b */
    void m17296b(List list) {
        while (true) {
            int iM17293a = m17293a(list);
            if (iM17293a == -1) {
                return;
            } else {
                m17295d(list, iM17293a, iM17293a + 1);
            }
        }
    }

    /* JADX INFO: renamed from: e */
    void m17297e(List list, int i10, C3850a.b bVar, int i11, C3850a.b bVar2) {
        boolean z10;
        int i12 = bVar.f15422b;
        int i13 = bVar.f15424d;
        boolean z11 = false;
        if (i12 < i13) {
            if (bVar2.f15422b == i12 && bVar2.f15424d == i13 - i12) {
                z10 = false;
                z11 = true;
            } else {
                z10 = false;
            }
        } else if (bVar2.f15422b == i13 + 1 && bVar2.f15424d == i12 - i13) {
            z10 = true;
            z11 = true;
        } else {
            z10 = true;
        }
        int i14 = bVar2.f15422b;
        if (i13 < i14) {
            bVar2.f15422b = i14 - 1;
        } else {
            int i15 = bVar2.f15424d;
            if (i13 < i14 + i15) {
                bVar2.f15424d = i15 - 1;
                bVar.f15421a = 2;
                bVar.f15424d = 1;
                if (bVar2.f15424d == 0) {
                    list.remove(i11);
                    this.f15549a.mo17187a(bVar2);
                    return;
                }
                return;
            }
        }
        int i16 = bVar.f15422b;
        int i17 = bVar2.f15422b;
        C3850a.b bVarMo17188b = null;
        if (i16 <= i17) {
            bVar2.f15422b = i17 + 1;
        } else {
            int i18 = bVar2.f15424d;
            if (i16 < i17 + i18) {
                bVarMo17188b = this.f15549a.mo17188b(2, i16 + 1, (i17 + i18) - i16, null);
                bVar2.f15424d = bVar.f15422b - bVar2.f15422b;
            }
        }
        if (z11) {
            list.set(i10, bVar2);
            list.remove(i11);
            this.f15549a.mo17187a(bVar);
            return;
        }
        if (z10) {
            if (bVarMo17188b != null) {
                int i19 = bVar.f15422b;
                if (i19 > bVarMo17188b.f15422b) {
                    bVar.f15422b = i19 - bVarMo17188b.f15424d;
                }
                int i20 = bVar.f15424d;
                if (i20 > bVarMo17188b.f15422b) {
                    bVar.f15424d = i20 - bVarMo17188b.f15424d;
                }
            }
            int i21 = bVar.f15422b;
            if (i21 > bVar2.f15422b) {
                bVar.f15422b = i21 - bVar2.f15424d;
            }
            int i22 = bVar.f15424d;
            if (i22 > bVar2.f15422b) {
                bVar.f15424d = i22 - bVar2.f15424d;
            }
        } else {
            if (bVarMo17188b != null) {
                int i23 = bVar.f15422b;
                if (i23 >= bVarMo17188b.f15422b) {
                    bVar.f15422b = i23 - bVarMo17188b.f15424d;
                }
                int i24 = bVar.f15424d;
                if (i24 >= bVarMo17188b.f15422b) {
                    bVar.f15424d = i24 - bVarMo17188b.f15424d;
                }
            }
            int i25 = bVar.f15422b;
            if (i25 >= bVar2.f15422b) {
                bVar.f15422b = i25 - bVar2.f15424d;
            }
            int i26 = bVar.f15424d;
            if (i26 >= bVar2.f15422b) {
                bVar.f15424d = i26 - bVar2.f15424d;
            }
        }
        list.set(i10, bVar2);
        if (bVar.f15422b != bVar.f15424d) {
            list.set(i11, bVar);
        } else {
            list.remove(i11);
        }
        if (bVarMo17188b != null) {
            list.add(i10, bVarMo17188b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0027  */
    /* JADX WARN: Code duplicated, block: B:12:0x002b  */
    /* JADX WARN: Code duplicated, block: B:14:0x0031  */
    /* JADX WARN: Code duplicated, block: B:17:0x0048  */
    /* JADX WARN: Code duplicated, block: B:18:0x004c  */
    /* JADX WARN: Code duplicated, block: B:20:0x0056  */
    /* JADX WARN: Code duplicated, block: B:22:0x005b  */
    /* JADX WARN: Code duplicated, block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: f */
    void m17298f(List list, int i10, C3850a.b bVar, int i11, C3850a.b bVar2) {
        C3850a.b bVarMo17188b;
        int i12;
        int i13;
        int i14;
        int i15 = bVar.f15424d;
        int i16 = bVar2.f15422b;
        C3850a.b bVarMo17188b2 = null;
        if (i15 >= i16) {
            int i17 = bVar2.f15424d;
            if (i15 < i16 + i17) {
                bVar2.f15424d = i17 - 1;
                bVarMo17188b = this.f15549a.mo17188b(4, bVar.f15422b, 1, bVar2.f15423c);
            }
            i12 = bVar.f15422b;
            i13 = bVar2.f15422b;
            if (i12 <= i13) {
                bVar2.f15422b = i13 + 1;
            } else {
                i14 = bVar2.f15424d;
                if (i12 < i13 + i14) {
                    int i18 = (i13 + i14) - i12;
                    bVarMo17188b2 = this.f15549a.mo17188b(4, i12 + 1, i18, bVar2.f15423c);
                    bVar2.f15424d -= i18;
                }
            }
            list.set(i11, bVar);
            if (bVar2.f15424d > 0) {
                list.set(i10, bVar2);
            } else {
                list.remove(i10);
                this.f15549a.mo17187a(bVar2);
            }
            if (bVarMo17188b != null) {
                list.add(i10, bVarMo17188b);
            }
            if (bVarMo17188b2 != null) {
                list.add(i10, bVarMo17188b2);
            }
        }
        bVar2.f15422b = i16 - 1;
        bVarMo17188b = null;
        i12 = bVar.f15422b;
        i13 = bVar2.f15422b;
        if (i12 <= i13) {
            bVar2.f15422b = i13 + 1;
        } else {
            i14 = bVar2.f15424d;
            if (i12 < i13 + i14) {
                int i19 = (i13 + i14) - i12;
                bVarMo17188b2 = this.f15549a.mo17188b(4, i12 + 1, i19, bVar2.f15423c);
                bVar2.f15424d -= i19;
            }
        }
        list.set(i11, bVar);
        if (bVar2.f15424d > 0) {
            list.set(i10, bVar2);
        } else {
            list.remove(i10);
            this.f15549a.mo17187a(bVar2);
        }
        if (bVarMo17188b != null) {
            list.add(i10, bVarMo17188b);
        }
        if (bVarMo17188b2 != null) {
            list.add(i10, bVarMo17188b2);
        }
    }
}
