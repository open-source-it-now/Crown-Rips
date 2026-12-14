package p162N5;

import com.facebook.imageutils.JfifUtil;

/* JADX INFO: renamed from: N5.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C1703b implements InterfaceC1708g {
    C1703b() {
    }

    /* JADX INFO: renamed from: c */
    private static char m6580c(char c10, int i10) {
        int i11 = c10 + ((i10 * 149) % JfifUtil.MARKER_FIRST_BYTE) + 1;
        return i11 <= 255 ? (char) i11 : (char) (i11 - 256);
    }

    @Override // p162N5.InterfaceC1708g
    /* JADX INFO: renamed from: a */
    public void mo6578a(C1709h c1709h) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append((char) 0);
        while (c1709h.m6612i()) {
            sb2.append(c1709h.m6607c());
            c1709h.f5590d++;
            if (AbstractC1711j.m6639n(c1709h.m6608d(), c1709h.f5590d, m6581b()) != m6581b()) {
                c1709h.m6618o(0);
                break;
            }
        }
        int length = sb2.length() - 1;
        int iM6605a = c1709h.m6605a() + length + 1;
        c1709h.m6620q(iM6605a);
        boolean z10 = c1709h.m6611g().m6644a() - iM6605a > 0;
        if (c1709h.m6612i() || z10) {
            if (length <= 249) {
                sb2.setCharAt(0, (char) length);
            } else {
                if (length > 1555) {
                    throw new IllegalStateException("Message length not in valid ranges: ".concat(String.valueOf(length)));
                }
                sb2.setCharAt(0, (char) ((length / 250) + 249));
                sb2.insert(1, (char) (length % 250));
            }
        }
        int length2 = sb2.length();
        for (int i10 = 0; i10 < length2; i10++) {
            c1709h.m6621r(m6580c(sb2.charAt(i10), c1709h.m6605a() + 1));
        }
    }

    /* JADX INFO: renamed from: b */
    public int m6581b() {
        return 5;
    }
}
