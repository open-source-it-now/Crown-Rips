package p387fa;

/* JADX INFO: renamed from: fa.f */
/* JADX INFO: loaded from: classes3.dex */
public class C6583f {

    /* JADX INFO: renamed from: d */
    static final InterfaceC6581e[] f25821d = new InterfaceC6581e[0];

    /* JADX INFO: renamed from: a */
    private InterfaceC6581e[] f25822a;

    /* JADX INFO: renamed from: b */
    private int f25823b;

    /* JADX INFO: renamed from: c */
    private boolean f25824c;

    public C6583f() {
        this(10);
    }

    /* JADX INFO: renamed from: b */
    static InterfaceC6581e[] m28919b(InterfaceC6581e[] interfaceC6581eArr) {
        return interfaceC6581eArr.length < 1 ? f25821d : (InterfaceC6581e[]) interfaceC6581eArr.clone();
    }

    /* JADX INFO: renamed from: e */
    private void m28920e(int i10) {
        InterfaceC6581e[] interfaceC6581eArr = new InterfaceC6581e[Math.max(this.f25822a.length, i10 + (i10 >> 1))];
        System.arraycopy(this.f25822a, 0, interfaceC6581eArr, 0, this.f25823b);
        this.f25822a = interfaceC6581eArr;
        this.f25824c = false;
    }

    /* JADX INFO: renamed from: a */
    public void m28921a(InterfaceC6581e interfaceC6581e) {
        if (interfaceC6581e == null) {
            throw new NullPointerException("'element' cannot be null");
        }
        int length = this.f25822a.length;
        int i10 = this.f25823b + 1;
        if (this.f25824c | (i10 > length)) {
            m28920e(i10);
        }
        this.f25822a[this.f25823b] = interfaceC6581e;
        this.f25823b = i10;
    }

    /* JADX INFO: renamed from: c */
    InterfaceC6581e[] m28922c() {
        int i10 = this.f25823b;
        if (i10 == 0) {
            return f25821d;
        }
        InterfaceC6581e[] interfaceC6581eArr = new InterfaceC6581e[i10];
        System.arraycopy(this.f25822a, 0, interfaceC6581eArr, 0, i10);
        return interfaceC6581eArr;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC6581e m28923d(int i10) {
        if (i10 < this.f25823b) {
            return this.f25822a[i10];
        }
        throw new ArrayIndexOutOfBoundsException(i10 + " >= " + this.f25823b);
    }

    /* JADX INFO: renamed from: f */
    public int m28924f() {
        return this.f25823b;
    }

    /* JADX INFO: renamed from: g */
    InterfaceC6581e[] m28925g() {
        int i10 = this.f25823b;
        if (i10 == 0) {
            return f25821d;
        }
        InterfaceC6581e[] interfaceC6581eArr = this.f25822a;
        if (interfaceC6581eArr.length == i10) {
            this.f25824c = true;
            return interfaceC6581eArr;
        }
        InterfaceC6581e[] interfaceC6581eArr2 = new InterfaceC6581e[i10];
        System.arraycopy(interfaceC6581eArr, 0, interfaceC6581eArr2, 0, i10);
        return interfaceC6581eArr2;
    }

    public C6583f(int i10) {
        if (i10 < 0) {
            throw new IllegalArgumentException("'initialCapacity' must not be negative");
        }
        this.f25822a = i10 == 0 ? f25821d : new InterfaceC6581e[i10];
        this.f25823b = 0;
        this.f25824c = false;
    }
}
