package sb;

/* JADX INFO: renamed from: sb.b */
/* JADX INFO: loaded from: classes.dex */
public class C9008b {

    /* JADX INFO: renamed from: a */
    private int f33801a;

    /* JADX INFO: renamed from: b */
    private int f33802b;

    public C9008b(byte[] bArr) {
        this.f33801a = 0;
        if (bArr.length != 4) {
            throw new IllegalArgumentException("byte array is not an encoded finite field");
        }
        int iM38630d = AbstractC9012f.m38630d(bArr);
        this.f33802b = iM38630d;
        if (!AbstractC9016j.m38656c(iM38630d)) {
            throw new IllegalArgumentException("byte array is not an encoded finite field");
        }
        this.f33801a = AbstractC9016j.m38654a(this.f33802b);
    }

    /* JADX INFO: renamed from: i */
    private static String m38614i(int i10) {
        if (i10 == 0) {
            return "0";
        }
        String str = ((byte) (i10 & 1)) == 1 ? "1" : "";
        int i11 = i10 >>> 1;
        int i12 = 1;
        while (i11 != 0) {
            if (((byte) (i11 & 1)) == 1) {
                str = str + "+x^" + i12;
            }
            i11 >>>= 1;
            i12++;
        }
        return str;
    }

    /* JADX INFO: renamed from: a */
    public int m38615a(int i10, int i11) {
        return i10 ^ i11;
    }

    /* JADX INFO: renamed from: b */
    public String m38616b(int i10) {
        StringBuilder sb2;
        String str;
        String string = "";
        for (int i11 = 0; i11 < this.f33801a; i11++) {
            if ((((byte) i10) & 1) == 0) {
                sb2 = new StringBuilder();
                str = "0";
            } else {
                sb2 = new StringBuilder();
                str = "1";
            }
            sb2.append(str);
            sb2.append(string);
            string = sb2.toString();
            i10 >>>= 1;
        }
        return string;
    }

    /* JADX INFO: renamed from: c */
    public int m38617c(int i10, int i11) {
        if (i11 == 0) {
            return 1;
        }
        if (i10 == 0) {
            return 0;
        }
        if (i10 == 1) {
            return 1;
        }
        if (i11 < 0) {
            i10 = m38620f(i10);
            i11 = -i11;
        }
        int iM38622h = 1;
        while (i11 != 0) {
            if ((i11 & 1) == 1) {
                iM38622h = m38622h(iM38622h, i10);
            }
            i10 = m38622h(i10, i10);
            i11 >>>= 1;
        }
        return iM38622h;
    }

    /* JADX INFO: renamed from: d */
    public int m38618d() {
        return this.f33801a;
    }

    /* JADX INFO: renamed from: e */
    public byte[] m38619e() {
        return AbstractC9012f.m38629c(this.f33802b);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C9008b)) {
            C9008b c9008b = (C9008b) obj;
            if (this.f33801a == c9008b.f33801a && this.f33802b == c9008b.f33802b) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public int m38620f(int i10) {
        return m38617c(i10, (1 << this.f33801a) - 2);
    }

    /* JADX INFO: renamed from: g */
    public boolean m38621g(int i10) {
        int i11 = this.f33801a;
        if (i11 == 31) {
            return i10 >= 0;
        }
        return i10 >= 0 && i10 < (1 << i11);
    }

    /* JADX INFO: renamed from: h */
    public int m38622h(int i10, int i11) {
        return AbstractC9016j.m38657d(i10, i11, this.f33802b);
    }

    public int hashCode() {
        return this.f33802b;
    }

    public String toString() {
        return "Finite Field GF(2^" + this.f33801a + ") = GF(2)[X]/<" + m38614i(this.f33802b) + "> ";
    }
}
