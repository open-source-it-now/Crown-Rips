package p119Ja;

import java.io.ByteArrayInputStream;
import java.io.DataInputStream;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p575ub.AbstractC9170a;
import p600wb.AbstractC9315a;

/* JADX INFO: renamed from: Ja.c */
/* JADX INFO: loaded from: classes.dex */
public class C1134c extends AbstractC1141j {

    /* JADX INFO: renamed from: b */
    private final int f3673b;

    /* JADX INFO: renamed from: c */
    private final boolean f3674c;

    /* JADX INFO: renamed from: d */
    private List f3675d;

    /* JADX INFO: renamed from: e */
    private List f3676e;

    /* JADX INFO: renamed from: f */
    private final long f3677f;

    /* JADX INFO: renamed from: i */
    private long f3678i;

    /* JADX INFO: renamed from: n */
    private C1135d f3679n;

    private C1134c(int i10, List list, List list2, long j10, long j11, boolean z10) {
        super(true);
        this.f3678i = 0L;
        this.f3673b = i10;
        this.f3675d = Collections.unmodifiableList(list);
        this.f3676e = Collections.unmodifiableList(list2);
        this.f3678i = j10;
        this.f3677f = j11;
        this.f3674c = z10;
    }

    /* JADX INFO: renamed from: c */
    public static C1134c m4277c(Object obj) throws Throwable {
        Throwable th;
        if (obj instanceof C1134c) {
            return (C1134c) obj;
        }
        if (obj instanceof DataInputStream) {
            DataInputStream dataInputStream = (DataInputStream) obj;
            if (dataInputStream.readInt() != 0) {
                throw new IllegalStateException("unknown version for hss private key");
            }
            int i10 = dataInputStream.readInt();
            long j10 = dataInputStream.readLong();
            long j11 = dataInputStream.readLong();
            boolean z10 = dataInputStream.readBoolean();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            for (int i11 = 0; i11 < i10; i11++) {
                arrayList.add(C1142k.m4314i(obj));
            }
            for (int i12 = 0; i12 < i10 - 1; i12++) {
                arrayList2.add(C1144m.m4329a(obj));
            }
            return new C1134c(i10, arrayList, arrayList2, j10, j11, z10);
        }
        if (!(obj instanceof byte[])) {
            if (obj instanceof InputStream) {
                return m4277c(AbstractC9315a.m39856c((InputStream) obj));
            }
            throw new IllegalArgumentException("cannot parse " + obj);
        }
        DataInputStream dataInputStream2 = null;
        try {
            DataInputStream dataInputStream3 = new DataInputStream(new ByteArrayInputStream((byte[]) obj));
            try {
                try {
                    C1134c c1134cM4277c = m4277c(dataInputStream3);
                    dataInputStream3.close();
                    return c1134cM4277c;
                } catch (Exception unused) {
                    C1142k c1142kM4314i = C1142k.m4314i(obj);
                    C1134c c1134c = new C1134c(c1142kM4314i, c1142kM4314i.m4318g(), c1142kM4314i.m4319h());
                    dataInputStream3.close();
                    return c1134c;
                }
            } catch (Throwable th2) {
                th = th2;
                dataInputStream2 = dataInputStream3;
                if (dataInputStream2 == null) {
                    throw th;
                }
                dataInputStream2.close();
                throw th;
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    /* JADX INFO: renamed from: d */
    public static C1134c m4278d(byte[] bArr, byte[] bArr2) throws Throwable {
        C1134c c1134cM4277c = m4277c(bArr);
        c1134cM4277c.f3679n = C1135d.m4287b(bArr2);
        return c1134cM4277c;
    }

    /* JADX INFO: renamed from: i */
    private static C1134c m4279i(C1134c c1134c) {
        try {
            return m4277c(c1134c.getEncoded());
        } catch (Exception e10) {
            throw new RuntimeException(e10.getMessage(), e10);
        }
    }

    /* JADX INFO: renamed from: b */
    public synchronized long m4280b() {
        return this.f3678i;
    }

    protected Object clone() {
        return m4279i(this);
    }

    /* JADX INFO: renamed from: e */
    synchronized List m4281e() {
        return this.f3675d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C1134c c1134c = (C1134c) obj;
        if (this.f3673b == c1134c.f3673b && this.f3674c == c1134c.f3674c && this.f3677f == c1134c.f3677f && this.f3678i == c1134c.f3678i && this.f3675d.equals(c1134c.f3675d)) {
            return this.f3676e.equals(c1134c.f3676e);
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public int m4282f() {
        return this.f3673b;
    }

    /* JADX INFO: renamed from: g */
    public synchronized C1135d m4283g() {
        return new C1135d(this.f3673b, m4284h().m4323m());
    }

    @Override // p119Ja.AbstractC1141j, p575ub.InterfaceC9172c
    public synchronized byte[] getEncoded() {
        C1132a c1132aM4260a;
        try {
            c1132aM4260a = C1132a.m4259f().m4267i(0).m4267i(this.f3673b).m4268j(this.f3678i).m4268j(this.f3677f).m4260a(this.f3674c);
            Iterator it = this.f3675d.iterator();
            while (it.hasNext()) {
                c1132aM4260a.m4262c((C1142k) it.next());
            }
            Iterator it2 = this.f3676e.iterator();
            while (it2.hasNext()) {
                c1132aM4260a.m4262c((C1144m) it2.next());
            }
        } catch (Throwable th) {
            throw th;
        }
        return c1132aM4260a.m4261b();
    }

    /* JADX INFO: renamed from: h */
    C1142k m4284h() {
        return (C1142k) this.f3675d.get(0);
    }

    public int hashCode() {
        int iHashCode = ((((((this.f3673b * 31) + (this.f3674c ? 1 : 0)) * 31) + this.f3675d.hashCode()) * 31) + this.f3676e.hashCode()) * 31;
        long j10 = this.f3677f;
        int i10 = (iHashCode + ((int) (j10 ^ (j10 >>> 32)))) * 31;
        long j11 = this.f3678i;
        return i10 + ((int) (j11 ^ (j11 >>> 32)));
    }

    /* JADX INFO: renamed from: j */
    void m4285j() {
        boolean z10;
        List listM4281e = m4281e();
        int size = listM4281e.size();
        long[] jArr = new long[size];
        long jM4280b = m4280b();
        for (int size2 = listM4281e.size() - 1; size2 >= 0; size2--) {
            C1145n c1145nM4324n = ((C1142k) listM4281e.get(size2)).m4324n();
            jArr[size2] = ((long) ((1 << c1145nM4324n.m4333c()) - 1)) & jM4280b;
            jM4280b >>>= c1145nM4324n.m4333c();
        }
        C1142k[] c1142kArr = (C1142k[]) listM4281e.toArray(new C1142k[listM4281e.size()]);
        List list = this.f3676e;
        C1144m[] c1144mArr = (C1144m[]) list.toArray(new C1144m[list.size()]);
        C1142k c1142kM4284h = m4284h();
        if (c1142kArr[0].m4318g() - 1 != jArr[0]) {
            c1142kArr[0] = AbstractC1139h.m4304a(c1142kM4284h.m4324n(), c1142kM4284h.m4322l(), (int) jArr[0], c1142kM4284h.m4317f(), c1142kM4284h.m4320j());
            z10 = true;
        } else {
            z10 = false;
        }
        int i10 = 1;
        while (i10 < size) {
            int i11 = i10 - 1;
            C1142k c1142k = c1142kArr[i11];
            int iM4294d = c1142k.m4322l().m4294d();
            byte[] bArr = new byte[16];
            byte[] bArr2 = new byte[iM4294d];
            C1148q c1148q = new C1148q(c1142k.m4317f(), c1142k.m4320j(), AbstractC1133b.m4271c(c1142k.m4322l()));
            c1148q.m4347e((int) jArr[i11]);
            c1148q.m4346d(-2);
            c1148q.m4343a(bArr2, true);
            byte[] bArr3 = new byte[iM4294d];
            c1148q.m4343a(bArr3, false);
            System.arraycopy(bArr3, 0, bArr, 0, 16);
            boolean z11 = i10 >= size + (-1) ? jArr[i10] == ((long) c1142kArr[i10].m4318g()) : jArr[i10] == ((long) (c1142kArr[i10].m4318g() - 1));
            if (AbstractC9170a.m39369c(bArr, c1142kArr[i10].m4317f()) && AbstractC9170a.m39369c(bArr2, c1142kArr[i10].m4320j())) {
                if (!z11) {
                    c1142kArr[i10] = AbstractC1139h.m4304a(((C1142k) listM4281e.get(i10)).m4324n(), ((C1142k) listM4281e.get(i10)).m4322l(), (int) jArr[i10], bArr, bArr2);
                }
                i10++;
            } else {
                C1142k c1142kM4304a = AbstractC1139h.m4304a(((C1142k) listM4281e.get(i10)).m4324n(), ((C1142k) listM4281e.get(i10)).m4322l(), (int) jArr[i10], bArr, bArr2);
                c1142kArr[i10] = c1142kM4304a;
                c1144mArr[i11] = AbstractC1139h.m4306c(c1142kArr[i11], c1142kM4304a.m4323m().m4328c());
            }
            z10 = true;
            i10++;
        }
        if (z10) {
            m4286k(c1142kArr, c1144mArr);
        }
    }

    /* JADX INFO: renamed from: k */
    protected void m4286k(C1142k[] c1142kArr, C1144m[] c1144mArr) {
        synchronized (this) {
            this.f3675d = Collections.unmodifiableList(Arrays.asList(c1142kArr));
            this.f3676e = Collections.unmodifiableList(Arrays.asList(c1144mArr));
        }
    }

    public C1134c(C1142k c1142k, long j10, long j11) {
        super(true);
        this.f3678i = 0L;
        this.f3673b = 1;
        this.f3675d = Collections.singletonList(c1142k);
        this.f3676e = Collections.EMPTY_LIST;
        this.f3678i = j10;
        this.f3677f = j11;
        this.f3674c = false;
        m4285j();
    }
}
