package p114J5;

import p126K5.C1223a;

/* JADX INFO: renamed from: J5.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C1086b extends AbstractC1091g {

    /* JADX INFO: renamed from: c */
    private final short f3489c;

    /* JADX INFO: renamed from: d */
    private final short f3490d;

    C1086b(AbstractC1091g abstractC1091g, int i10, int i11) {
        super(abstractC1091g);
        this.f3489c = (short) i10;
        this.f3490d = (short) i11;
    }

    @Override // p114J5.AbstractC1091g
    /* JADX INFO: renamed from: c */
    public void mo4126c(C1223a c1223a, byte[] bArr) {
        int i10 = 0;
        while (true) {
            short s10 = this.f3490d;
            if (i10 >= s10) {
                return;
            }
            if (i10 == 0 || (i10 == 31 && s10 <= 62)) {
                c1223a.m4578c(31, 5);
                short s11 = this.f3490d;
                if (s11 > 62) {
                    c1223a.m4578c(s11 - 31, 16);
                } else if (i10 == 0) {
                    c1223a.m4578c(Math.min((int) s11, 31), 5);
                } else {
                    c1223a.m4578c(s11 - 31, 5);
                }
            }
            c1223a.m4578c(bArr[this.f3489c + i10], 8);
            i10++;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("<");
        sb2.append((int) this.f3489c);
        sb2.append("::");
        sb2.append((this.f3489c + this.f3490d) - 1);
        sb2.append('>');
        return sb2.toString();
    }
}
