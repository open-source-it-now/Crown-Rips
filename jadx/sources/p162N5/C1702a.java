package p162N5;

/* JADX INFO: renamed from: N5.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C1702a implements InterfaceC1708g {
    C1702a() {
    }

    /* JADX INFO: renamed from: b */
    private static char m6577b(char c10, char c11) {
        if (AbstractC1711j.m6631f(c10) && AbstractC1711j.m6631f(c11)) {
            return (char) (((c10 - '0') * 10) + (c11 - '0') + 130);
        }
        throw new IllegalArgumentException("not digits: " + c10 + c11);
    }

    @Override // p162N5.InterfaceC1708g
    /* JADX INFO: renamed from: a */
    public void mo6578a(C1709h c1709h) {
        if (AbstractC1711j.m6626a(c1709h.m6608d(), c1709h.f5590d) >= 2) {
            c1709h.m6621r(m6577b(c1709h.m6608d().charAt(c1709h.f5590d), c1709h.m6608d().charAt(c1709h.f5590d + 1)));
            c1709h.f5590d += 2;
            return;
        }
        char cM6607c = c1709h.m6607c();
        int iM6639n = AbstractC1711j.m6639n(c1709h.m6608d(), c1709h.f5590d, m6579c());
        if (iM6639n == m6579c()) {
            if (!AbstractC1711j.m6632g(cM6607c)) {
                c1709h.m6621r((char) (cM6607c + 1));
                c1709h.f5590d++;
                return;
            } else {
                c1709h.m6621r((char) 235);
                c1709h.m6621r((char) (cM6607c - 127));
                c1709h.f5590d++;
                return;
            }
        }
        if (iM6639n == 1) {
            c1709h.m6621r((char) 230);
            c1709h.m6618o(1);
            return;
        }
        if (iM6639n == 2) {
            c1709h.m6621r((char) 239);
            c1709h.m6618o(2);
            return;
        }
        if (iM6639n == 3) {
            c1709h.m6621r((char) 238);
            c1709h.m6618o(3);
        } else if (iM6639n == 4) {
            c1709h.m6621r((char) 240);
            c1709h.m6618o(4);
        } else {
            if (iM6639n != 5) {
                throw new IllegalStateException("Illegal mode: ".concat(String.valueOf(iM6639n)));
            }
            c1709h.m6621r((char) 231);
            c1709h.m6618o(5);
        }
    }

    /* JADX INFO: renamed from: c */
    public int m6579c() {
        return 0;
    }
}
