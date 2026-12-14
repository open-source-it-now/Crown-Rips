package p516q0;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p565u0.InterfaceC9095i;
import p565u0.InterfaceC9096j;

/* JADX INFO: renamed from: q0.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8679u implements InterfaceC9096j, InterfaceC9095i {

    /* JADX INFO: renamed from: o */
    public static final a f32650o = new a(null);

    /* JADX INFO: renamed from: p */
    public static final TreeMap f32651p = new TreeMap();

    /* JADX INFO: renamed from: a */
    private final int f32652a;

    /* JADX INFO: renamed from: b */
    private volatile String f32653b;

    /* JADX INFO: renamed from: c */
    public final long[] f32654c;

    /* JADX INFO: renamed from: d */
    public final double[] f32655d;

    /* JADX INFO: renamed from: e */
    public final String[] f32656e;

    /* JADX INFO: renamed from: f */
    public final byte[][] f32657f;

    /* JADX INFO: renamed from: i */
    private final int[] f32658i;

    /* JADX INFO: renamed from: n */
    private int f32659n;

    /* JADX INFO: renamed from: q0.u$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C8679u m37358a(String query, int i10) {
            Intrinsics.checkNotNullParameter(query, "query");
            TreeMap treeMap = C8679u.f32651p;
            synchronized (treeMap) {
                Map.Entry entryCeilingEntry = treeMap.ceilingEntry(Integer.valueOf(i10));
                if (entryCeilingEntry == null) {
                    Unit unit = Unit.f30640a;
                    C8679u c8679u = new C8679u(i10, null);
                    c8679u.m37357j(query, i10);
                    return c8679u;
                }
                treeMap.remove(entryCeilingEntry.getKey());
                C8679u sqliteQuery = (C8679u) entryCeilingEntry.getValue();
                sqliteQuery.m37357j(query, i10);
                Intrinsics.checkNotNullExpressionValue(sqliteQuery, "sqliteQuery");
                return sqliteQuery;
            }
        }

        /* JADX INFO: renamed from: b */
        public final void m37359b() {
            TreeMap treeMap = C8679u.f32651p;
            if (treeMap.size() <= 15) {
                return;
            }
            int size = treeMap.size() - 10;
            Iterator it = treeMap.descendingKeySet().iterator();
            Intrinsics.checkNotNullExpressionValue(it, "queryPool.descendingKeySet().iterator()");
            while (true) {
                int i10 = size - 1;
                if (size <= 0) {
                    return;
                }
                it.next();
                it.remove();
                size = i10;
            }
        }

        private a() {
        }
    }

    public /* synthetic */ C8679u(int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10);
    }

    /* JADX INFO: renamed from: h */
    public static final C8679u m37353h(String str, int i10) {
        return f32650o.m37358a(str, i10);
    }

    @Override // p565u0.InterfaceC9095i
    /* JADX INFO: renamed from: M */
    public void mo37275M(int i10, String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f32658i[i10] = 4;
        this.f32656e[i10] = value;
    }

    @Override // p565u0.InterfaceC9095i
    /* JADX INFO: renamed from: X */
    public void mo37277X(int i10, double d10) {
        this.f32658i[i10] = 3;
        this.f32655d[i10] = d10;
    }

    @Override // p565u0.InterfaceC9096j
    /* JADX INFO: renamed from: c */
    public void mo37354c(InterfaceC9095i statement) {
        Intrinsics.checkNotNullParameter(statement, "statement");
        int iM37356i = m37356i();
        if (1 > iM37356i) {
            return;
        }
        int i10 = 1;
        while (true) {
            int i11 = this.f32658i[i10];
            if (i11 == 1) {
                statement.mo37278c1(i10);
            } else if (i11 == 2) {
                statement.mo37279q0(i10, this.f32654c[i10]);
            } else if (i11 == 3) {
                statement.mo37277X(i10, this.f32655d[i10]);
            } else if (i11 == 4) {
                String str = this.f32656e[i10];
                if (str == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                statement.mo37275M(i10, str);
            } else if (i11 == 5) {
                byte[] bArr = this.f32657f[i10];
                if (bArr == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                statement.mo37280w0(i10, bArr);
            }
            if (i10 == iM37356i) {
                return;
            } else {
                i10++;
            }
        }
    }

    @Override // p565u0.InterfaceC9095i
    /* JADX INFO: renamed from: c1 */
    public void mo37278c1(int i10) {
        this.f32658i[i10] = 1;
    }

    @Override // p565u0.InterfaceC9096j
    /* JADX INFO: renamed from: g */
    public String mo37355g() {
        String str = this.f32653b;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Required value was null.");
    }

    /* JADX INFO: renamed from: i */
    public int m37356i() {
        return this.f32659n;
    }

    /* JADX INFO: renamed from: j */
    public final void m37357j(String query, int i10) {
        Intrinsics.checkNotNullParameter(query, "query");
        this.f32653b = query;
        this.f32659n = i10;
    }

    @Override // p565u0.InterfaceC9095i
    /* JADX INFO: renamed from: q0 */
    public void mo37279q0(int i10, long j10) {
        this.f32658i[i10] = 2;
        this.f32654c[i10] = j10;
    }

    public final void release() {
        TreeMap treeMap = f32651p;
        synchronized (treeMap) {
            treeMap.put(Integer.valueOf(this.f32652a), this);
            f32650o.m37359b();
            Unit unit = Unit.f30640a;
        }
    }

    @Override // p565u0.InterfaceC9095i
    /* JADX INFO: renamed from: w0 */
    public void mo37280w0(int i10, byte[] value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f32658i[i10] = 5;
        this.f32657f[i10] = value;
    }

    private C8679u(int i10) {
        this.f32652a = i10;
        int i11 = i10 + 1;
        this.f32658i = new int[i11];
        this.f32654c = new long[i11];
        this.f32655d = new double[i11];
        this.f32656e = new String[i11];
        this.f32657f = new byte[i11][];
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}
