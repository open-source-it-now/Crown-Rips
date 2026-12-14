package p143La;

/* JADX INFO: renamed from: La.j */
/* JADX INFO: loaded from: classes.dex */
class C1445j {

    /* JADX INFO: renamed from: a */
    private final C1443h[] f4701a;

    C1445j(C1436a c1436a) {
        int iM5306g = c1436a.m5306g();
        this.f4701a = new C1443h[iM5306g];
        for (int i10 = 0; i10 < iM5306g; i10++) {
            this.f4701a[i10] = new C1443h(c1436a);
        }
    }

    /* JADX INFO: renamed from: a */
    void m5349a(C1445j c1445j) {
        int i10 = 0;
        while (true) {
            C1443h[] c1443hArr = this.f4701a;
            if (i10 >= c1443hArr.length) {
                return;
            }
            c1443hArr[i10].m5324c(c1445j.f4701a[i10]);
            i10++;
        }
    }

    /* JADX INFO: renamed from: b */
    public C1443h m5350b(int i10) {
        return this.f4701a[i10];
    }

    /* JADX INFO: renamed from: c */
    public void m5351c() {
        int i10 = 0;
        while (true) {
            C1443h[] c1443hArr = this.f4701a;
            if (i10 >= c1443hArr.length) {
                return;
            }
            c1443hArr[i10].m5332k();
            i10++;
        }
    }

    /* JADX INFO: renamed from: d */
    void m5352d(byte[] bArr, int i10) {
        int i11 = 0;
        while (true) {
            C1443h[] c1443hArr = this.f4701a;
            if (i11 >= c1443hArr.length) {
                return;
            }
            c1443hArr[i11].m5340u(bArr, (short) (i10 + i11));
            i11++;
        }
    }

    /* JADX INFO: renamed from: e */
    public void m5353e(byte[] bArr, short s10) {
        int i10 = 0;
        while (i10 < this.f4701a.length) {
            m5350b(i10).m5341v(bArr, s10);
            i10++;
            s10 = (short) (s10 + 1);
        }
    }

    public String toString() {
        String str = "\n[";
        for (int i10 = 0; i10 < this.f4701a.length; i10++) {
            str = str + "Inner Matrix " + i10 + " " + m5350b(i10).toString();
            if (i10 != this.f4701a.length - 1) {
                str = str + ",\n";
            }
        }
        return str + "]";
    }
}
