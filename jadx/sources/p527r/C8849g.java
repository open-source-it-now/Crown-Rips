package p527r;

/* JADX INFO: renamed from: r.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C8849g implements InterfaceC8848f {

    /* JADX INFO: renamed from: a */
    private final Object[] f33087a;

    /* JADX INFO: renamed from: b */
    private int f33088b;

    C8849g(int i10) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("The max pool size must be > 0");
        }
        this.f33087a = new Object[i10];
    }

    @Override // p527r.InterfaceC8848f
    /* JADX INFO: renamed from: a */
    public boolean mo37837a(Object obj) {
        int i10 = this.f33088b;
        Object[] objArr = this.f33087a;
        if (i10 >= objArr.length) {
            return false;
        }
        objArr[i10] = obj;
        this.f33088b = i10 + 1;
        return true;
    }

    @Override // p527r.InterfaceC8848f
    /* JADX INFO: renamed from: b */
    public Object mo37838b() {
        int i10 = this.f33088b;
        if (i10 <= 0) {
            return null;
        }
        int i11 = i10 - 1;
        Object[] objArr = this.f33087a;
        Object obj = objArr[i11];
        objArr[i11] = null;
        this.f33088b = i10 - 1;
        return obj;
    }

    @Override // p527r.InterfaceC8848f
    /* JADX INFO: renamed from: c */
    public void mo37839c(Object[] objArr, int i10) {
        if (i10 > objArr.length) {
            i10 = objArr.length;
        }
        for (int i11 = 0; i11 < i10; i11++) {
            Object obj = objArr[i11];
            int i12 = this.f33088b;
            Object[] objArr2 = this.f33087a;
            if (i12 < objArr2.length) {
                objArr2[i12] = obj;
                this.f33088b = i12 + 1;
            }
        }
    }
}
