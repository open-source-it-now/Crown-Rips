package p299Ya;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Stack;
import java.util.TreeMap;
import p387fa.C6611t;

/* JADX INFO: renamed from: Ya.a */
/* JADX INFO: loaded from: classes.dex */
public final class C3071a implements Serializable {
    private static final long serialVersionUID = 1;

    /* JADX INFO: renamed from: a */
    private transient C3081k f10968a;

    /* JADX INFO: renamed from: b */
    private final int f10969b;

    /* JADX INFO: renamed from: c */
    private final List f10970c;

    /* JADX INFO: renamed from: d */
    private int f10971d;

    /* JADX INFO: renamed from: e */
    private C3091u f10972e;

    /* JADX INFO: renamed from: f */
    private List f10973f;

    /* JADX INFO: renamed from: i */
    private Map f10974i;

    /* JADX INFO: renamed from: n */
    private Stack f10975n;

    /* JADX INFO: renamed from: o */
    private Map f10976o;

    /* JADX INFO: renamed from: p */
    private int f10977p;

    /* JADX INFO: renamed from: q */
    private boolean f10978q;

    /* JADX INFO: renamed from: r */
    private transient int f10979r;

    C3071a(C3071a c3071a) {
        this.f10968a = new C3081k(c3071a.f10968a.m11976d());
        this.f10969b = c3071a.f10969b;
        this.f10971d = c3071a.f10971d;
        this.f10972e = c3071a.f10972e;
        ArrayList arrayList = new ArrayList();
        this.f10973f = arrayList;
        arrayList.addAll(c3071a.f10973f);
        this.f10974i = new TreeMap();
        for (Integer num : c3071a.f10974i.keySet()) {
            this.f10974i.put(num, (LinkedList) ((LinkedList) c3071a.f10974i.get(num)).clone());
        }
        Stack stack = new Stack();
        this.f10975n = stack;
        stack.addAll(c3071a.f10975n);
        this.f10970c = new ArrayList();
        Iterator it = c3071a.f10970c.iterator();
        while (it.hasNext()) {
            this.f10970c.add(((C3073c) it.next()).clone());
        }
        this.f10976o = new TreeMap(c3071a.f10976o);
        this.f10977p = c3071a.f10977p;
        this.f10979r = c3071a.f10979r;
        this.f10978q = c3071a.f10978q;
    }

    /* JADX INFO: renamed from: a */
    private C3073c m11906a() {
        C3073c c3073c = null;
        for (C3073c c3073c2 : this.f10970c) {
            if (!c3073c2.m11925f() && c3073c2.m11926h() && (c3073c == null || c3073c2.m11921b() < c3073c.m11921b() || (c3073c2.m11921b() == c3073c.m11921b() && c3073c2.m11922c() < c3073c.m11922c()))) {
                c3073c = c3073c2;
            }
        }
        return c3073c;
    }

    /* JADX INFO: renamed from: e */
    private void m11907e(byte[] bArr, byte[] bArr2, C3080j c3080j) {
        if (c3080j == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        C3079i c3079i = (C3079i) ((C3079i.b) ((C3079i.b) new C3079i.b().m11996g(c3080j.m11989b())).m11997h(c3080j.m11990c())).m11957l();
        C3077g c3077g = (C3077g) ((C3077g.b) ((C3077g.b) new C3077g.b().m11996g(c3080j.m11989b())).m11997h(c3080j.m11990c())).m11943k();
        for (int i10 = 0; i10 < (1 << this.f10969b); i10++) {
            c3080j = (C3080j) ((C3080j.b) ((C3080j.b) ((C3080j.b) new C3080j.b().m11996g(c3080j.m11989b())).m11997h(c3080j.m11990c())).m11972p(i10).m11970n(c3080j.m11962e()).m11971o(c3080j.m11963f()).m11995f(c3080j.m11988a())).m11968l();
            C3081k c3081k = this.f10968a;
            c3081k.m11980h(c3081k.m11979g(bArr2, c3080j), bArr);
            C3084n c3084nM11977e = this.f10968a.m11977e(c3080j);
            c3079i = (C3079i) ((C3079i.b) ((C3079i.b) ((C3079i.b) new C3079i.b().m11996g(c3079i.m11989b())).m11997h(c3079i.m11990c())).m11959n(i10).m11960o(c3079i.m11952f()).m11961p(c3079i.m11953g()).m11995f(c3079i.m11988a())).m11957l();
            C3091u c3091uM12044a = AbstractC3092v.m12044a(this.f10968a, c3084nM11977e, c3079i);
            c3077g = (C3077g) ((C3077g.b) ((C3077g.b) ((C3077g.b) new C3077g.b().m11996g(c3077g.m11989b())).m11997h(c3077g.m11990c())).m11946n(i10).m11995f(c3077g.m11988a())).m11943k();
            while (!this.f10975n.isEmpty() && ((C3091u) this.f10975n.peek()).m12042a() == c3091uM12044a.m12042a()) {
                int iM12042a = i10 / (1 << c3091uM12044a.m12042a());
                if (iM12042a == 1) {
                    this.f10973f.add(c3091uM12044a);
                }
                if (iM12042a == 3 && c3091uM12044a.m12042a() < this.f10969b - this.f10971d) {
                    ((C3073c) this.f10970c.get(c3091uM12044a.m12042a())).m11927j(c3091uM12044a);
                }
                if (iM12042a >= 3 && (iM12042a & 1) == 1 && c3091uM12044a.m12042a() >= this.f10969b - this.f10971d && c3091uM12044a.m12042a() <= this.f10969b - 2) {
                    if (this.f10974i.get(Integer.valueOf(c3091uM12044a.m12042a())) == null) {
                        LinkedList linkedList = new LinkedList();
                        linkedList.add(c3091uM12044a);
                        this.f10974i.put(Integer.valueOf(c3091uM12044a.m12042a()), linkedList);
                    } else {
                        ((LinkedList) this.f10974i.get(Integer.valueOf(c3091uM12044a.m12042a()))).add(c3091uM12044a);
                    }
                }
                C3077g c3077g2 = (C3077g) ((C3077g.b) ((C3077g.b) ((C3077g.b) new C3077g.b().m11996g(c3077g.m11989b())).m11997h(c3077g.m11990c())).m11945m(c3077g.m11938e()).m11946n((c3077g.m11939f() - 1) / 2).m11995f(c3077g.m11988a())).m11943k();
                C3091u c3091uM12045b = AbstractC3092v.m12045b(this.f10968a, (C3091u) this.f10975n.pop(), c3091uM12044a, c3077g2);
                C3091u c3091u = new C3091u(c3091uM12045b.m12042a() + 1, c3091uM12045b.m12043b());
                c3077g = (C3077g) ((C3077g.b) ((C3077g.b) ((C3077g.b) new C3077g.b().m11996g(c3077g2.m11989b())).m11997h(c3077g2.m11990c())).m11945m(c3077g2.m11938e() + 1).m11946n(c3077g2.m11939f()).m11995f(c3077g2.m11988a())).m11943k();
                c3091uM12044a = c3091u;
            }
            this.f10975n.push(c3091uM12044a);
        }
        this.f10972e = (C3091u) this.f10975n.pop();
    }

    /* JADX INFO: renamed from: f */
    private void m11908f(byte[] bArr, byte[] bArr2, C3080j c3080j) {
        List list;
        Object objRemoveFirst;
        byte[] bArr3;
        byte[] bArr4;
        if (c3080j == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        if (this.f10978q) {
            throw new IllegalStateException("index already used");
        }
        int i10 = this.f10977p;
        if (i10 > this.f10979r - 1) {
            throw new IllegalStateException("index out of bounds");
        }
        int iM11890b = AbstractC3070A.m11890b(i10, this.f10969b);
        if (((this.f10977p >> (iM11890b + 1)) & 1) == 0 && iM11890b < this.f10969b - 1) {
            this.f10976o.put(Integer.valueOf(iM11890b), this.f10973f.get(iM11890b));
        }
        C3079i c3079i = (C3079i) ((C3079i.b) ((C3079i.b) new C3079i.b().m11996g(c3080j.m11989b())).m11997h(c3080j.m11990c())).m11957l();
        C3077g c3077g = (C3077g) ((C3077g.b) ((C3077g.b) new C3077g.b().m11996g(c3080j.m11989b())).m11997h(c3080j.m11990c())).m11943k();
        int i11 = 0;
        if (iM11890b == 0) {
            c3080j = (C3080j) ((C3080j.b) ((C3080j.b) ((C3080j.b) new C3080j.b().m11996g(c3080j.m11989b())).m11997h(c3080j.m11990c())).m11972p(this.f10977p).m11970n(c3080j.m11962e()).m11971o(c3080j.m11963f()).m11995f(c3080j.m11988a())).m11968l();
            C3081k c3081k = this.f10968a;
            c3081k.m11980h(c3081k.m11979g(bArr2, c3080j), bArr);
            this.f10973f.set(0, AbstractC3092v.m12044a(this.f10968a, this.f10968a.m11977e(c3080j), (C3079i) ((C3079i.b) ((C3079i.b) ((C3079i.b) new C3079i.b().m11996g(c3079i.m11989b())).m11997h(c3079i.m11990c())).m11959n(this.f10977p).m11960o(c3079i.m11952f()).m11961p(c3079i.m11953g()).m11995f(c3079i.m11988a())).m11957l()));
        } else {
            int i12 = iM11890b - 1;
            C3077g c3077g2 = (C3077g) ((C3077g.b) ((C3077g.b) ((C3077g.b) new C3077g.b().m11996g(c3077g.m11989b())).m11997h(c3077g.m11990c())).m11945m(i12).m11946n(this.f10977p >> iM11890b).m11995f(c3077g.m11988a())).m11943k();
            C3081k c3081k2 = this.f10968a;
            c3081k2.m11980h(c3081k2.m11979g(bArr2, c3080j), bArr);
            C3091u c3091uM12045b = AbstractC3092v.m12045b(this.f10968a, (C3091u) this.f10973f.get(i12), (C3091u) this.f10976o.get(Integer.valueOf(i12)), c3077g2);
            this.f10973f.set(iM11890b, new C3091u(c3091uM12045b.m12042a() + 1, c3091uM12045b.m12043b()));
            this.f10976o.remove(Integer.valueOf(i12));
            for (int i13 = 0; i13 < iM11890b; i13++) {
                if (i13 < this.f10969b - this.f10971d) {
                    list = this.f10973f;
                    objRemoveFirst = ((C3073c) this.f10970c.get(i13)).m11923d();
                } else {
                    list = this.f10973f;
                    objRemoveFirst = ((LinkedList) this.f10974i.get(Integer.valueOf(i13))).removeFirst();
                }
                list.set(i13, objRemoveFirst);
            }
            int iMin = Math.min(iM11890b, this.f10969b - this.f10971d);
            for (int i14 = 0; i14 < iMin; i14++) {
                int i15 = this.f10977p + 1 + ((1 << i14) * 3);
                if (i15 < (1 << this.f10969b)) {
                    ((C3073c) this.f10970c.get(i14)).m11924e(i15);
                }
            }
        }
        C3080j c3080j2 = c3080j;
        while (i11 < ((this.f10969b - this.f10971d) >> 1)) {
            C3073c c3073cM11906a = m11906a();
            if (c3073cM11906a != null) {
                bArr3 = bArr;
                bArr4 = bArr2;
                c3073cM11906a.m11928k(this.f10975n, this.f10968a, bArr3, bArr4, c3080j2);
            } else {
                bArr3 = bArr;
                bArr4 = bArr2;
            }
            i11++;
            bArr = bArr3;
            bArr2 = bArr4;
        }
        this.f10977p++;
    }

    /* JADX INFO: renamed from: g */
    private void m11909g() {
        if (this.f10973f == null) {
            throw new IllegalStateException("authenticationPath == null");
        }
        if (this.f10974i == null) {
            throw new IllegalStateException("retain == null");
        }
        if (this.f10975n == null) {
            throw new IllegalStateException("stack == null");
        }
        if (this.f10970c == null) {
            throw new IllegalStateException("treeHashInstances == null");
        }
        if (this.f10976o == null) {
            throw new IllegalStateException("keep == null");
        }
        if (!AbstractC3070A.m11900l(this.f10969b, this.f10977p)) {
            throw new IllegalStateException("index in BDS state out of bounds");
        }
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f10979r = objectInputStream.available() != 0 ? objectInputStream.readInt() : (1 << this.f10969b) - 1;
        int i10 = this.f10979r;
        if (i10 > (1 << this.f10969b) - 1 || this.f10977p > i10 + 1 || objectInputStream.available() != 0) {
            throw new IOException("inconsistent BDS data detected");
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(this.f10979r);
    }

    /* JADX INFO: renamed from: b */
    protected int m11910b() {
        return this.f10977p;
    }

    /* JADX INFO: renamed from: c */
    public int m11911c() {
        return this.f10979r;
    }

    /* JADX INFO: renamed from: d */
    public C3071a m11912d(byte[] bArr, byte[] bArr2, C3080j c3080j) {
        return new C3071a(this, bArr, bArr2, c3080j);
    }

    /* JADX INFO: renamed from: h */
    public C3071a m11913h(C6611t c6611t) {
        return new C3071a(this, c6611t);
    }

    private C3071a(C3071a c3071a, C6611t c6611t) {
        this.f10968a = new C3081k(new C3083m(c6611t));
        this.f10969b = c3071a.f10969b;
        this.f10971d = c3071a.f10971d;
        this.f10972e = c3071a.f10972e;
        ArrayList arrayList = new ArrayList();
        this.f10973f = arrayList;
        arrayList.addAll(c3071a.f10973f);
        this.f10974i = new TreeMap();
        for (Integer num : c3071a.f10974i.keySet()) {
            this.f10974i.put(num, (LinkedList) ((LinkedList) c3071a.f10974i.get(num)).clone());
        }
        Stack stack = new Stack();
        this.f10975n = stack;
        stack.addAll(c3071a.f10975n);
        this.f10970c = new ArrayList();
        Iterator it = c3071a.f10970c.iterator();
        while (it.hasNext()) {
            this.f10970c.add(((C3073c) it.next()).clone());
        }
        this.f10976o = new TreeMap(c3071a.f10976o);
        this.f10977p = c3071a.f10977p;
        this.f10979r = c3071a.f10979r;
        this.f10978q = c3071a.f10978q;
        m11909g();
    }

    private C3071a(C3071a c3071a, byte[] bArr, byte[] bArr2, C3080j c3080j) {
        this.f10968a = new C3081k(c3071a.f10968a.m11976d());
        this.f10969b = c3071a.f10969b;
        this.f10971d = c3071a.f10971d;
        this.f10972e = c3071a.f10972e;
        ArrayList arrayList = new ArrayList();
        this.f10973f = arrayList;
        arrayList.addAll(c3071a.f10973f);
        this.f10974i = new TreeMap();
        for (Integer num : c3071a.f10974i.keySet()) {
            this.f10974i.put(num, (LinkedList) ((LinkedList) c3071a.f10974i.get(num)).clone());
        }
        Stack stack = new Stack();
        this.f10975n = stack;
        stack.addAll(c3071a.f10975n);
        this.f10970c = new ArrayList();
        Iterator it = c3071a.f10970c.iterator();
        while (it.hasNext()) {
            this.f10970c.add(((C3073c) it.next()).clone());
        }
        this.f10976o = new TreeMap(c3071a.f10976o);
        this.f10977p = c3071a.f10977p;
        this.f10979r = c3071a.f10979r;
        this.f10978q = false;
        m11908f(bArr, bArr2, c3080j);
    }

    private C3071a(C3081k c3081k, int i10, int i11, int i12) {
        this.f10968a = c3081k;
        this.f10969b = i10;
        this.f10979r = i12;
        this.f10971d = i11;
        if (i11 <= i10 && i11 >= 2) {
            int i13 = i10 - i11;
            if (i13 % 2 == 0) {
                this.f10973f = new ArrayList();
                this.f10974i = new TreeMap();
                this.f10975n = new Stack();
                this.f10970c = new ArrayList();
                for (int i14 = 0; i14 < i13; i14++) {
                    this.f10970c.add(new C3073c(i14));
                }
                this.f10976o = new TreeMap();
                this.f10977p = 0;
                this.f10978q = false;
                return;
            }
        }
        throw new IllegalArgumentException("illegal value for BDS parameter k");
    }

    C3071a(C3094x c3094x, int i10, int i11) {
        this(c3094x.m12055i(), c3094x.m12048b(), c3094x.m12049c(), i11);
        this.f10979r = i10;
        this.f10977p = i11;
        this.f10978q = true;
    }

    C3071a(C3094x c3094x, byte[] bArr, byte[] bArr2, C3080j c3080j) {
        this(c3094x.m12055i(), c3094x.m12048b(), c3094x.m12049c(), (1 << c3094x.m12048b()) - 1);
        m11907e(bArr, bArr2, c3080j);
    }

    C3071a(C3094x c3094x, byte[] bArr, byte[] bArr2, C3080j c3080j, int i10) {
        this(c3094x.m12055i(), c3094x.m12048b(), c3094x.m12049c(), (1 << c3094x.m12048b()) - 1);
        m11907e(bArr, bArr2, c3080j);
        while (this.f10977p < i10) {
            m11908f(bArr, bArr2, c3080j);
            this.f10978q = false;
        }
    }
}
