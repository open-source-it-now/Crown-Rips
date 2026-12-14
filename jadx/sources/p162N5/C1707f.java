package p162N5;

import com.facebook.imageutils.JfifUtil;

/* JADX INFO: renamed from: N5.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C1707f implements InterfaceC1708g {
    C1707f() {
    }

    /* JADX INFO: renamed from: b */
    private static void m6600b(char c10, StringBuilder sb2) {
        if (c10 >= ' ' && c10 <= '?') {
            sb2.append(c10);
        } else if (c10 < '@' || c10 > '^') {
            AbstractC1711j.m6630e(c10);
        } else {
            sb2.append((char) (c10 - '@'));
        }
    }

    /* JADX INFO: renamed from: c */
    private static String m6601c(CharSequence charSequence, int i10) {
        int length = charSequence.length() - i10;
        if (length == 0) {
            throw new IllegalStateException("StringBuilder must not be empty");
        }
        int iCharAt = (charSequence.charAt(i10) << 18) + ((length >= 2 ? charSequence.charAt(i10 + 1) : (char) 0) << '\f') + ((length >= 3 ? charSequence.charAt(i10 + 2) : (char) 0) << 6) + (length >= 4 ? charSequence.charAt(i10 + 3) : (char) 0);
        char c10 = (char) ((iCharAt >> 16) & JfifUtil.MARKER_FIRST_BYTE);
        char c11 = (char) ((iCharAt >> 8) & JfifUtil.MARKER_FIRST_BYTE);
        char c12 = (char) (iCharAt & JfifUtil.MARKER_FIRST_BYTE);
        StringBuilder sb2 = new StringBuilder(3);
        sb2.append(c10);
        if (length >= 2) {
            sb2.append(c11);
        }
        if (length >= 3) {
            sb2.append(c12);
        }
        return sb2.toString();
    }

    /* JADX INFO: renamed from: e */
    private static void m6602e(C1709h c1709h, CharSequence charSequence) {
        try {
            int length = charSequence.length();
            if (length == 0) {
                c1709h.m6618o(0);
                return;
            }
            boolean z10 = true;
            if (length == 1) {
                c1709h.m6619p();
                int iM6644a = c1709h.m6611g().m6644a() - c1709h.m6605a();
                int iM6610f = c1709h.m6610f();
                if (iM6610f > iM6644a) {
                    c1709h.m6620q(c1709h.m6605a() + 1);
                    iM6644a = c1709h.m6611g().m6644a() - c1709h.m6605a();
                }
                if (iM6610f <= iM6644a && iM6644a <= 2) {
                    c1709h.m6618o(0);
                    return;
                }
            }
            if (length > 4) {
                throw new IllegalStateException("Count must not exceed 4");
            }
            int i10 = length - 1;
            String strM6601c = m6601c(charSequence, 0);
            if (c1709h.m6612i() || i10 > 2) {
                z10 = false;
            }
            if (i10 <= 2) {
                c1709h.m6620q(c1709h.m6605a() + i10);
                if (c1709h.m6611g().m6644a() - c1709h.m6605a() >= 3) {
                    c1709h.m6620q(c1709h.m6605a() + strM6601c.length());
                    z10 = false;
                }
            }
            if (z10) {
                c1709h.m6614k();
                c1709h.f5590d -= i10;
            } else {
                c1709h.m6622s(strM6601c);
            }
            c1709h.m6618o(0);
        } catch (Throwable th) {
            c1709h.m6618o(0);
            throw th;
        }
    }

    @Override // p162N5.InterfaceC1708g
    /* JADX INFO: renamed from: a */
    public void mo6578a(C1709h c1709h) {
        StringBuilder sb2 = new StringBuilder();
        while (c1709h.m6612i()) {
            m6600b(c1709h.m6607c(), sb2);
            c1709h.f5590d++;
            if (sb2.length() >= 4) {
                c1709h.m6622s(m6601c(sb2, 0));
                sb2.delete(0, 4);
                if (AbstractC1711j.m6639n(c1709h.m6608d(), c1709h.f5590d, m6603d()) != m6603d()) {
                    c1709h.m6618o(0);
                    break;
                }
            }
        }
        sb2.append((char) 31);
        m6602e(c1709h, sb2);
    }

    /* JADX INFO: renamed from: d */
    public int m6603d() {
        return 4;
    }
}
