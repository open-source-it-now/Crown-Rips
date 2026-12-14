package p162N5;

/* JADX INFO: renamed from: N5.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C1715n extends C1704c {
    C1715n() {
    }

    @Override // p162N5.C1704c, p162N5.InterfaceC1708g
    /* JADX INFO: renamed from: a */
    public void mo6578a(C1709h c1709h) {
        StringBuilder sb2 = new StringBuilder();
        while (c1709h.m6612i()) {
            char cM6607c = c1709h.m6607c();
            c1709h.f5590d++;
            mo6585c(cM6607c, sb2);
            if (sb2.length() % 3 == 0) {
                C1704c.m6584g(c1709h, sb2);
                if (AbstractC1711j.m6639n(c1709h.m6608d(), c1709h.f5590d, mo6586e()) != mo6586e()) {
                    c1709h.m6618o(0);
                    break;
                }
            }
        }
        mo6587f(c1709h, sb2);
    }

    @Override // p162N5.C1704c
    /* JADX INFO: renamed from: c */
    int mo6585c(char c10, StringBuilder sb2) {
        if (c10 == '\r') {
            sb2.append((char) 0);
        } else if (c10 == ' ') {
            sb2.append((char) 3);
        } else if (c10 == '*') {
            sb2.append((char) 1);
        } else if (c10 == '>') {
            sb2.append((char) 2);
        } else if (c10 >= '0' && c10 <= '9') {
            sb2.append((char) (c10 - ','));
        } else if (c10 < 'A' || c10 > 'Z') {
            AbstractC1711j.m6630e(c10);
        } else {
            sb2.append((char) (c10 - '3'));
        }
        return 1;
    }

    @Override // p162N5.C1704c
    /* JADX INFO: renamed from: e */
    public int mo6586e() {
        return 3;
    }

    @Override // p162N5.C1704c
    /* JADX INFO: renamed from: f */
    void mo6587f(C1709h c1709h, StringBuilder sb2) {
        c1709h.m6619p();
        int iM6644a = c1709h.m6611g().m6644a() - c1709h.m6605a();
        c1709h.f5590d -= sb2.length();
        if (c1709h.m6610f() > 1 || iM6644a > 1 || c1709h.m6610f() != iM6644a) {
            c1709h.m6621r((char) 254);
        }
        if (c1709h.m6609e() < 0) {
            c1709h.m6618o(0);
        }
    }
}
