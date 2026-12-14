package p162N5;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;

/* JADX INFO: renamed from: N5.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class C1704c implements InterfaceC1708g {
    C1704c() {
    }

    /* JADX INFO: renamed from: b */
    private int m6582b(C1709h c1709h, StringBuilder sb2, StringBuilder sb3, int i10) {
        int length = sb2.length();
        sb2.delete(length - i10, length);
        c1709h.f5590d--;
        int iMo6585c = mo6585c(c1709h.m6607c(), sb3);
        c1709h.m6614k();
        return iMo6585c;
    }

    /* JADX INFO: renamed from: d */
    private static String m6583d(CharSequence charSequence, int i10) {
        int iCharAt = (charSequence.charAt(i10) * 1600) + (charSequence.charAt(i10 + 1) * '(') + charSequence.charAt(i10 + 2) + 1;
        return new String(new char[]{(char) (iCharAt / UserVerificationMethods.USER_VERIFY_HANDPRINT), (char) (iCharAt % UserVerificationMethods.USER_VERIFY_HANDPRINT)});
    }

    /* JADX INFO: renamed from: g */
    static void m6584g(C1709h c1709h, StringBuilder sb2) {
        c1709h.m6622s(m6583d(sb2, 0));
        sb2.delete(0, 3);
    }

    @Override // p162N5.InterfaceC1708g
    /* JADX INFO: renamed from: a */
    public void mo6578a(C1709h c1709h) {
        StringBuilder sb2 = new StringBuilder();
        while (c1709h.m6612i()) {
            char cM6607c = c1709h.m6607c();
            c1709h.f5590d++;
            int iMo6585c = mo6585c(cM6607c, sb2);
            int iM6605a = c1709h.m6605a() + ((sb2.length() / 3) << 1);
            c1709h.m6620q(iM6605a);
            int iM6644a = c1709h.m6611g().m6644a() - iM6605a;
            if (!c1709h.m6612i()) {
                StringBuilder sb3 = new StringBuilder();
                if (sb2.length() % 3 == 2 && (iM6644a < 2 || iM6644a > 2)) {
                    iMo6585c = m6582b(c1709h, sb2, sb3, iMo6585c);
                }
                while (sb2.length() % 3 == 1 && ((iMo6585c <= 3 && iM6644a != 1) || iMo6585c > 3)) {
                    iMo6585c = m6582b(c1709h, sb2, sb3, iMo6585c);
                }
                break;
            }
            if (sb2.length() % 3 == 0 && AbstractC1711j.m6639n(c1709h.m6608d(), c1709h.f5590d, mo6586e()) != mo6586e()) {
                c1709h.m6618o(0);
                break;
            }
        }
        mo6587f(c1709h, sb2);
    }

    /* JADX INFO: renamed from: c */
    int mo6585c(char c10, StringBuilder sb2) {
        if (c10 == ' ') {
            sb2.append((char) 3);
            return 1;
        }
        if (c10 >= '0' && c10 <= '9') {
            sb2.append((char) (c10 - ','));
            return 1;
        }
        if (c10 >= 'A' && c10 <= 'Z') {
            sb2.append((char) (c10 - '3'));
            return 1;
        }
        if (c10 < ' ') {
            sb2.append((char) 0);
            sb2.append(c10);
            return 2;
        }
        if (c10 >= '!' && c10 <= '/') {
            sb2.append((char) 1);
            sb2.append((char) (c10 - '!'));
            return 2;
        }
        if (c10 >= ':' && c10 <= '@') {
            sb2.append((char) 1);
            sb2.append((char) (c10 - '+'));
            return 2;
        }
        if (c10 >= '[' && c10 <= '_') {
            sb2.append((char) 1);
            sb2.append((char) (c10 - 'E'));
            return 2;
        }
        if (c10 < '`' || c10 > 127) {
            sb2.append("\u0001\u001e");
            return mo6585c((char) (c10 - 128), sb2) + 2;
        }
        sb2.append((char) 2);
        sb2.append((char) (c10 - '`'));
        return 2;
    }

    /* JADX INFO: renamed from: e */
    public int mo6586e() {
        return 1;
    }

    /* JADX INFO: renamed from: f */
    void mo6587f(C1709h c1709h, StringBuilder sb2) {
        int length = (sb2.length() / 3) << 1;
        int length2 = sb2.length() % 3;
        int iM6605a = c1709h.m6605a() + length;
        c1709h.m6620q(iM6605a);
        int iM6644a = c1709h.m6611g().m6644a() - iM6605a;
        if (length2 == 2) {
            sb2.append((char) 0);
            while (sb2.length() >= 3) {
                m6584g(c1709h, sb2);
            }
            if (c1709h.m6612i()) {
                c1709h.m6621r((char) 254);
            }
        } else if (iM6644a == 1 && length2 == 1) {
            while (sb2.length() >= 3) {
                m6584g(c1709h, sb2);
            }
            if (c1709h.m6612i()) {
                c1709h.m6621r((char) 254);
            }
            c1709h.f5590d--;
        } else {
            if (length2 != 0) {
                throw new IllegalStateException("Unexpected case. Please report!");
            }
            while (sb2.length() >= 3) {
                m6584g(c1709h, sb2);
            }
            if (iM6644a > 0 || c1709h.m6612i()) {
                c1709h.m6621r((char) 254);
            }
        }
        c1709h.m6618o(0);
    }
}
