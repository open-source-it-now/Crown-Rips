package p299Ya;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.Map;
import java.util.TreeMap;
import p387fa.C6611t;
import p575ub.AbstractC9174e;

/* JADX INFO: renamed from: Ya.b */
/* JADX INFO: loaded from: classes.dex */
public class C3072b implements Serializable {
    private static final long serialVersionUID = -3464451825208522308L;

    /* JADX INFO: renamed from: a */
    private final Map f10980a = new TreeMap();

    /* JADX INFO: renamed from: b */
    private transient long f10981b;

    C3072b(long j10) {
        this.f10981b = j10;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        this.f10981b = objectInputStream.available() != 0 ? objectInputStream.readLong() : 0L;
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeLong(this.f10981b);
    }

    /* JADX INFO: renamed from: a */
    C3071a m11914a(int i10) {
        return (C3071a) this.f10980a.get(AbstractC9174e.m39391b(i10));
    }

    /* JADX INFO: renamed from: b */
    public long m11915b() {
        return this.f10981b;
    }

    /* JADX INFO: renamed from: c */
    void m11916c(int i10, C3071a c3071a) {
        this.f10980a.put(AbstractC9174e.m39391b(i10), c3071a);
    }

    /* JADX INFO: renamed from: d */
    C3071a m11917d(int i10, byte[] bArr, byte[] bArr2, C3080j c3080j) {
        return (C3071a) this.f10980a.put(AbstractC9174e.m39391b(i10), ((C3071a) this.f10980a.get(AbstractC9174e.m39391b(i10))).m11912d(bArr, bArr2, c3080j));
    }

    /* JADX INFO: renamed from: e */
    void m11918e(C3088r c3088r, long j10, byte[] bArr, byte[] bArr2) {
        C3094x c3094xM12009h = c3088r.m12009h();
        int iM12048b = c3094xM12009h.m12048b();
        long jM11898j = AbstractC3070A.m11898j(j10, iM12048b);
        int iM11897i = AbstractC3070A.m11897i(j10, iM12048b);
        C3080j c3080j = (C3080j) ((C3080j.b) new C3080j.b().m11997h(jM11898j)).m11972p(iM11897i).m11968l();
        int i10 = (1 << iM12048b) - 1;
        if (iM11897i < i10) {
            if (m11914a(0) == null || iM11897i == 0) {
                m11916c(0, new C3071a(c3094xM12009h, bArr, bArr2, c3080j));
            }
            m11917d(0, bArr, bArr2, c3080j);
        }
        for (int i11 = 1; i11 < c3088r.m12003b(); i11++) {
            int iM11897i2 = AbstractC3070A.m11897i(jM11898j, iM12048b);
            jM11898j = AbstractC3070A.m11898j(jM11898j, iM12048b);
            C3080j c3080j2 = (C3080j) ((C3080j.b) ((C3080j.b) new C3080j.b().m11996g(i11)).m11997h(jM11898j)).m11972p(iM11897i2).m11968l();
            if (this.f10980a.get(Integer.valueOf(i11)) == null || AbstractC3070A.m11902n(j10, iM12048b, i11)) {
                this.f10980a.put(Integer.valueOf(i11), new C3071a(c3094xM12009h, bArr, bArr2, c3080j2));
            }
            if (iM11897i2 < i10 && AbstractC3070A.m11901m(j10, iM12048b, i11)) {
                m11917d(i11, bArr, bArr2, c3080j2);
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public C3072b m11919f(C6611t c6611t) {
        C3072b c3072b = new C3072b(this.f10981b);
        for (Integer num : this.f10980a.keySet()) {
            c3072b.f10980a.put(num, ((C3071a) this.f10980a.get(num)).m11913h(c6611t));
        }
        return c3072b;
    }

    C3072b(C3072b c3072b, long j10) {
        for (Integer num : c3072b.f10980a.keySet()) {
            this.f10980a.put(num, new C3071a((C3071a) c3072b.f10980a.get(num)));
        }
        this.f10981b = j10;
    }

    C3072b(C3088r c3088r, long j10, byte[] bArr, byte[] bArr2) {
        this.f10981b = (1 << c3088r.m12002a()) - 1;
        for (long j11 = 0; j11 < j10; j11++) {
            m11918e(c3088r, j11, bArr, bArr2);
        }
    }
}
