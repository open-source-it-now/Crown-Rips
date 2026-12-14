package p026C1;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import p002A1.InterfaceC0002a;
import p014B1.C0124e;
import p014B1.InterfaceC0120a;
import p014B1.InterfaceC0122c;
import p014B1.InterfaceC0123d;
import p014B1.InterfaceC0129j;
import p062F1.InterfaceC0594a;
import p062F1.InterfaceC0595b;
import p098I1.AbstractC0924k;
import p110J1.AbstractC1026a;
import p158N1.C1696a;
import p182P1.C1899d;
import p182P1.InterfaceC1896a;

/* JADX INFO: renamed from: C1.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0277g implements InterfaceC0281k, InterfaceC0594a {

    /* JADX INFO: renamed from: r */
    private static final Class f1093r = C0277g.class;

    /* JADX INFO: renamed from: s */
    private static final long f1094s = TimeUnit.HOURS.toMillis(2);

    /* JADX INFO: renamed from: t */
    private static final long f1095t = TimeUnit.MINUTES.toMillis(30);

    /* JADX INFO: renamed from: a */
    private final long f1096a;

    /* JADX INFO: renamed from: b */
    private final long f1097b;

    /* JADX INFO: renamed from: c */
    private final CountDownLatch f1098c;

    /* JADX INFO: renamed from: d */
    private long f1099d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC0122c f1100e;

    /* JADX INFO: renamed from: f */
    final Set f1101f;

    /* JADX INFO: renamed from: g */
    private long f1102g;

    /* JADX INFO: renamed from: h */
    private final long f1103h;

    /* JADX INFO: renamed from: i */
    private final C1696a f1104i;

    /* JADX INFO: renamed from: j */
    private final InterfaceC0276f f1105j;

    /* JADX INFO: renamed from: k */
    private final InterfaceC0280j f1106k;

    /* JADX INFO: renamed from: l */
    private final InterfaceC0120a f1107l;

    /* JADX INFO: renamed from: m */
    private final boolean f1108m;

    /* JADX INFO: renamed from: n */
    private final b f1109n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC1896a f1110o;

    /* JADX INFO: renamed from: p */
    private final Object f1111p = new Object();

    /* JADX INFO: renamed from: q */
    private boolean f1112q;

    /* JADX INFO: renamed from: C1.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (C0277g.this.f1111p) {
                C0277g.this.m1067p();
            }
            C0277g.this.f1112q = true;
            C0277g.this.f1098c.countDown();
        }
    }

    /* JADX INFO: renamed from: C1.g$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b {

        /* JADX INFO: renamed from: a */
        private boolean f1114a = false;

        /* JADX INFO: renamed from: b */
        private long f1115b = -1;

        /* JADX INFO: renamed from: c */
        private long f1116c = -1;

        b() {
        }

        /* JADX INFO: renamed from: a */
        public synchronized long m1078a() {
            return this.f1116c;
        }

        /* JADX INFO: renamed from: b */
        public synchronized long m1079b() {
            return this.f1115b;
        }

        /* JADX INFO: renamed from: c */
        public synchronized void m1080c(long j10, long j11) {
            if (this.f1114a) {
                this.f1115b += j10;
                this.f1116c += j11;
            }
        }

        /* JADX INFO: renamed from: d */
        public synchronized boolean m1081d() {
            return this.f1114a;
        }

        /* JADX INFO: renamed from: e */
        public synchronized void m1082e() {
            this.f1114a = false;
            this.f1116c = -1L;
            this.f1115b = -1L;
        }

        /* JADX INFO: renamed from: f */
        public synchronized void m1083f(long j10, long j11) {
            this.f1116c = j11;
            this.f1115b = j10;
            this.f1114a = true;
        }
    }

    /* JADX INFO: renamed from: C1.g$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class c {

        /* JADX INFO: renamed from: a */
        public final long f1117a;

        /* JADX INFO: renamed from: b */
        public final long f1118b;

        /* JADX INFO: renamed from: c */
        public final long f1119c;

        public c(long j10, long j11, long j12) {
            this.f1117a = j10;
            this.f1118b = j11;
            this.f1119c = j12;
        }
    }

    public C0277g(InterfaceC0276f interfaceC0276f, InterfaceC0280j interfaceC0280j, c cVar, InterfaceC0122c interfaceC0122c, InterfaceC0120a interfaceC0120a, InterfaceC0595b interfaceC0595b, Executor executor, boolean z10) {
        this.f1096a = cVar.f1118b;
        long j10 = cVar.f1119c;
        this.f1097b = j10;
        this.f1099d = j10;
        this.f1104i = C1696a.m6550d();
        this.f1105j = interfaceC0276f;
        this.f1106k = interfaceC0280j;
        this.f1102g = -1L;
        this.f1100e = interfaceC0122c;
        this.f1103h = cVar.f1117a;
        this.f1107l = interfaceC0120a;
        this.f1109n = new b();
        this.f1110o = C1899d.m7362a();
        this.f1108m = z10;
        this.f1101f = new HashSet();
        if (interfaceC0595b != null) {
            interfaceC0595b.mo2370a(this);
        }
        if (!z10) {
            this.f1098c = new CountDownLatch(0);
        } else {
            this.f1098c = new CountDownLatch(1);
            executor.execute(new a());
        }
    }

    /* JADX INFO: renamed from: l */
    private InterfaceC0002a m1063l(InterfaceC0276f.b bVar, InterfaceC0123d interfaceC0123d, String str) {
        InterfaceC0002a interfaceC0002aMo1026g;
        synchronized (this.f1111p) {
            interfaceC0002aMo1026g = bVar.mo1026g(interfaceC0123d);
            this.f1101f.add(str);
            this.f1109n.m1080c(interfaceC0002aMo1026g.size(), 1L);
        }
        return interfaceC0002aMo1026g;
    }

    /* JADX INFO: renamed from: m */
    private void m1064m(long j10, InterfaceC0122c.a aVar) throws IOException {
        try {
            Collection<InterfaceC0276f.a> collectionM1065n = m1065n(this.f1105j.mo1010g());
            long jM1079b = this.f1109n.m1079b();
            long j11 = jM1079b - j10;
            int i10 = 0;
            long j12 = 0;
            for (InterfaceC0276f.a aVar2 : collectionM1065n) {
                if (j12 > j11) {
                    break;
                }
                long jMo1011h = this.f1105j.mo1011h(aVar2);
                this.f1101f.remove(aVar2.getId());
                if (jMo1011h > 0) {
                    i10++;
                    j12 += jMo1011h;
                    C0282l c0282lM1093e = C0282l.m1089a().m1098j(aVar2.getId()).m1095g(aVar).m1097i(jMo1011h).m1094f(jM1079b - j12).m1093e(j10);
                    InterfaceC0122c interfaceC0122c = this.f1100e;
                    if (interfaceC0122c != null) {
                        interfaceC0122c.mo506a(c0282lM1093e);
                    }
                    c0282lM1093e.m1091b();
                }
            }
            this.f1109n.m1080c(-j12, -i10);
            this.f1105j.mo1005b();
        } catch (IOException e10) {
            this.f1107l.mo505a(InterfaceC0120a.a.EVICTION, f1093r, "evictAboveSize: " + e10.getMessage(), e10);
            throw e10;
        }
    }

    /* JADX INFO: renamed from: n */
    private Collection m1065n(Collection collection) {
        long jNow = this.f1110o.now() + f1094s;
        ArrayList arrayList = new ArrayList(collection.size());
        ArrayList arrayList2 = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            InterfaceC0276f.a aVar = (InterfaceC0276f.a) it.next();
            if (aVar.mo1020d() > jNow) {
                arrayList.add(aVar);
            } else {
                arrayList2.add(aVar);
            }
        }
        Collections.sort(arrayList2, this.f1106k.get());
        arrayList.addAll(arrayList2);
        return arrayList;
    }

    /* JADX INFO: renamed from: o */
    private void m1066o() {
        synchronized (this.f1111p) {
            try {
                boolean zM1067p = m1067p();
                m1070s();
                long jM1079b = this.f1109n.m1079b();
                if (jM1079b > this.f1099d && !zM1067p) {
                    this.f1109n.m1082e();
                    m1067p();
                }
                long j10 = this.f1099d;
                if (jM1079b > j10) {
                    m1064m((j10 * 9) / 10, InterfaceC0122c.a.CACHE_FULL);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public boolean m1067p() {
        long jNow = this.f1110o.now();
        if (this.f1109n.m1081d()) {
            long j10 = this.f1102g;
            if (j10 != -1 && jNow - j10 <= f1095t) {
                return false;
            }
        }
        return m1068q();
    }

    /* JADX INFO: renamed from: q */
    private boolean m1068q() {
        boolean z10;
        long j10;
        long jNow = this.f1110o.now();
        long j11 = f1094s + jNow;
        Set hashSet = (this.f1108m && this.f1101f.isEmpty()) ? this.f1101f : this.f1108m ? new HashSet() : null;
        try {
            long jMo1019c = 0;
            long jMax = -1;
            int iMo1019c = 0;
            boolean z11 = false;
            int i10 = 0;
            int i11 = 0;
            z10 = false;
            for (InterfaceC0276f.a aVar : this.f1105j.mo1010g()) {
                try {
                    i10++;
                    jMo1019c += aVar.mo1019c();
                    if (aVar.mo1020d() > j11) {
                        i11++;
                        iMo1019c = (int) (((long) iMo1019c) + aVar.mo1019c());
                        j10 = j11;
                        jMax = Math.max(aVar.mo1020d() - jNow, jMax);
                        z11 = true;
                    } else {
                        j10 = j11;
                        if (this.f1108m) {
                            AbstractC0924k.m3502g(hashSet);
                            hashSet.add(aVar.getId());
                        }
                    }
                    j11 = j10;
                } catch (IOException e10) {
                    e = e10;
                    this.f1107l.mo505a(InterfaceC0120a.a.GENERIC_IO, f1093r, "calcFileCacheSize: " + e.getMessage(), e);
                    return z10;
                }
            }
            if (z11) {
                this.f1107l.mo505a(InterfaceC0120a.a.READ_INVALID_ENTRY, f1093r, "Future timestamp found in " + i11 + " files , with a total size of " + iMo1019c + " bytes, and a maximum time delta of " + jMax + "ms", null);
            }
            long j12 = i10;
            if (this.f1109n.m1078a() != j12 || this.f1109n.m1079b() != jMo1019c) {
                if (this.f1108m && this.f1101f != hashSet) {
                    AbstractC0924k.m3502g(hashSet);
                    this.f1101f.clear();
                    this.f1101f.addAll(hashSet);
                }
                this.f1109n.m1083f(jMo1019c, j12);
            }
            this.f1102g = jNow;
            return true;
        } catch (IOException e11) {
            e = e11;
            z10 = false;
        }
    }

    /* JADX INFO: renamed from: r */
    private InterfaceC0276f.b m1069r(String str, InterfaceC0123d interfaceC0123d) {
        m1066o();
        return this.f1105j.mo1006c(str, interfaceC0123d);
    }

    /* JADX INFO: renamed from: s */
    private void m1070s() {
        if (this.f1104i.m6555f(this.f1105j.isExternal() ? C1696a.a.EXTERNAL : C1696a.a.INTERNAL, this.f1097b - this.f1109n.m1079b())) {
            this.f1099d = this.f1096a;
        } else {
            this.f1099d = this.f1097b;
        }
    }

    @Override // p026C1.InterfaceC0281k
    /* JADX INFO: renamed from: a */
    public void mo1071a() {
        synchronized (this.f1111p) {
            try {
                this.f1105j.mo1004a();
                this.f1101f.clear();
                InterfaceC0122c interfaceC0122c = this.f1100e;
                if (interfaceC0122c != null) {
                    interfaceC0122c.mo509d();
                }
            } catch (IOException | NullPointerException e10) {
                this.f1107l.mo505a(InterfaceC0120a.a.EVICTION, f1093r, "clearAll: " + e10.getMessage(), e10);
            }
            this.f1109n.m1082e();
        }
    }

    @Override // p026C1.InterfaceC0281k
    /* JADX INFO: renamed from: b */
    public boolean mo1072b(InterfaceC0123d interfaceC0123d) {
        synchronized (this.f1111p) {
            try {
                List listM518b = C0124e.m518b(interfaceC0123d);
                for (int i10 = 0; i10 < listM518b.size(); i10++) {
                    if (this.f1101f.contains((String) listM518b.get(i10))) {
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p026C1.InterfaceC0281k
    /* JADX INFO: renamed from: c */
    public boolean mo1073c(InterfaceC0123d interfaceC0123d) throws Throwable {
        String str;
        IOException e10;
        String str2 = null;
        try {
            try {
                synchronized (this.f1111p) {
                    try {
                        List listM518b = C0124e.m518b(interfaceC0123d);
                        int i10 = 0;
                        while (i10 < listM518b.size()) {
                            String str3 = (String) listM518b.get(i10);
                            if (this.f1105j.mo1007d(str3, interfaceC0123d)) {
                                this.f1101f.add(str3);
                                return true;
                            }
                            i10++;
                            str2 = str3;
                        }
                        return false;
                    } catch (Throwable th) {
                        str = str2;
                        th = th;
                        try {
                            throw th;
                        } catch (IOException e11) {
                            e10 = e11;
                            C0282l c0282lM1096h = C0282l.m1089a().m1092d(interfaceC0123d).m1098j(str).m1096h(e10);
                            InterfaceC0122c interfaceC0122c = this.f1100e;
                            if (interfaceC0122c != null) {
                                interfaceC0122c.mo508c(c0282lM1096h);
                            }
                            c0282lM1096h.m1091b();
                            return false;
                        }
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e12) {
            str = null;
            e10 = e12;
        }
    }

    @Override // p026C1.InterfaceC0281k
    /* JADX INFO: renamed from: d */
    public InterfaceC0002a mo1074d(InterfaceC0123d interfaceC0123d, InterfaceC0129j interfaceC0129j) {
        String strM517a;
        C0282l c0282lM1092d = C0282l.m1089a().m1092d(interfaceC0123d);
        InterfaceC0122c interfaceC0122c = this.f1100e;
        if (interfaceC0122c != null) {
            interfaceC0122c.mo513h(c0282lM1092d);
        }
        synchronized (this.f1111p) {
            strM517a = C0124e.m517a(interfaceC0123d);
        }
        c0282lM1092d.m1098j(strM517a);
        try {
            try {
                InterfaceC0276f.b bVarM1069r = m1069r(strM517a, interfaceC0123d);
                try {
                    bVarM1069r.mo1027h(interfaceC0129j, interfaceC0123d);
                    InterfaceC0002a interfaceC0002aM1063l = m1063l(bVarM1069r, interfaceC0123d, strM517a);
                    c0282lM1092d.m1097i(interfaceC0002aM1063l.size()).m1094f(this.f1109n.m1079b());
                    InterfaceC0122c interfaceC0122c2 = this.f1100e;
                    if (interfaceC0122c2 != null) {
                        interfaceC0122c2.mo511f(c0282lM1092d);
                    }
                    if (!bVarM1069r.mo1025f()) {
                        AbstractC1026a.m3955f(f1093r, "Failed to delete temp file");
                    }
                    c0282lM1092d.m1091b();
                    return interfaceC0002aM1063l;
                } catch (Throwable th) {
                    if (!bVarM1069r.mo1025f()) {
                        AbstractC1026a.m3955f(f1093r, "Failed to delete temp file");
                    }
                    throw th;
                }
            } catch (IOException e10) {
                c0282lM1092d.m1096h(e10);
                InterfaceC0122c interfaceC0122c3 = this.f1100e;
                if (interfaceC0122c3 != null) {
                    interfaceC0122c3.mo510e(c0282lM1092d);
                }
                AbstractC1026a.m3956g(f1093r, "Failed inserting a file into the cache", e10);
                throw e10;
            }
        } catch (Throwable th2) {
            c0282lM1092d.m1091b();
            throw th2;
        }
    }

    @Override // p026C1.InterfaceC0281k
    /* JADX INFO: renamed from: e */
    public void mo1075e(InterfaceC0123d interfaceC0123d) {
        synchronized (this.f1111p) {
            try {
                List listM518b = C0124e.m518b(interfaceC0123d);
                for (int i10 = 0; i10 < listM518b.size(); i10++) {
                    String str = (String) listM518b.get(i10);
                    this.f1105j.remove(str);
                    this.f1101f.remove(str);
                }
            } catch (IOException e10) {
                this.f1107l.mo505a(InterfaceC0120a.a.DELETE_FILE, f1093r, "delete: " + e10.getMessage(), e10);
            }
        }
    }

    @Override // p026C1.InterfaceC0281k
    /* JADX INFO: renamed from: f */
    public boolean mo1076f(InterfaceC0123d interfaceC0123d) {
        synchronized (this.f1111p) {
            if (mo1072b(interfaceC0123d)) {
                return true;
            }
            try {
                List listM518b = C0124e.m518b(interfaceC0123d);
                for (int i10 = 0; i10 < listM518b.size(); i10++) {
                    String str = (String) listM518b.get(i10);
                    if (this.f1105j.mo1008e(str, interfaceC0123d)) {
                        this.f1101f.add(str);
                        return true;
                    }
                }
                return false;
            } catch (IOException unused) {
                return false;
            }
        }
    }

    @Override // p026C1.InterfaceC0281k
    /* JADX INFO: renamed from: g */
    public InterfaceC0002a mo1077g(InterfaceC0123d interfaceC0123d) {
        InterfaceC0002a interfaceC0002aMo1009f;
        C0282l c0282lM1092d = C0282l.m1089a().m1092d(interfaceC0123d);
        try {
            try {
                synchronized (this.f1111p) {
                    try {
                        List listM518b = C0124e.m518b(interfaceC0123d);
                        String str = null;
                        interfaceC0002aMo1009f = null;
                        for (int i10 = 0; i10 < listM518b.size(); i10++) {
                            str = (String) listM518b.get(i10);
                            c0282lM1092d.m1098j(str);
                            interfaceC0002aMo1009f = this.f1105j.mo1009f(str, interfaceC0123d);
                            if (interfaceC0002aMo1009f != null) {
                                break;
                            }
                        }
                        if (interfaceC0002aMo1009f == null) {
                            InterfaceC0122c interfaceC0122c = this.f1100e;
                            if (interfaceC0122c != null) {
                                interfaceC0122c.mo507b(c0282lM1092d);
                            }
                            this.f1101f.remove(str);
                        } else {
                            AbstractC0924k.m3502g(str);
                            InterfaceC0122c interfaceC0122c2 = this.f1100e;
                            if (interfaceC0122c2 != null) {
                                interfaceC0122c2.mo512g(c0282lM1092d);
                            }
                            this.f1101f.add(str);
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                c0282lM1092d.m1091b();
                return interfaceC0002aMo1009f;
            } catch (IOException e10) {
                this.f1107l.mo505a(InterfaceC0120a.a.GENERIC_IO, f1093r, "getResource", e10);
                c0282lM1092d.m1096h(e10);
                InterfaceC0122c interfaceC0122c3 = this.f1100e;
                if (interfaceC0122c3 != null) {
                    interfaceC0122c3.mo508c(c0282lM1092d);
                }
                c0282lM1092d.m1091b();
                return null;
            }
        } catch (Throwable th2) {
            c0282lM1092d.m1091b();
            throw th2;
        }
    }
}
