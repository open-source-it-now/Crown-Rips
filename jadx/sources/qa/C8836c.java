package qa;

import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: qa.c */
/* JADX INFO: loaded from: classes3.dex */
public class C8836c {

    /* JADX INFO: renamed from: a */
    private byte[] f33018a;

    /* JADX INFO: renamed from: b */
    private int f33019b;

    public C8836c(byte[] bArr, int i10) {
        this.f33018a = AbstractC9170a.m39372f(bArr);
        this.f33019b = i10;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof C8836c)) {
            return false;
        }
        C8836c c8836c = (C8836c) obj;
        if (c8836c.f33019b != this.f33019b) {
            return false;
        }
        return AbstractC9170a.m39369c(this.f33018a, c8836c.f33018a);
    }

    public int hashCode() {
        return AbstractC9170a.m39383q(this.f33018a) ^ this.f33019b;
    }
}
