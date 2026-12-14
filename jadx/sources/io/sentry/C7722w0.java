package io.sentry;

import io.sentry.vendor.gson.stream.EnumC7718b;
import java.util.ArrayList;
import java.util.HashMap;

/* JADX INFO: renamed from: io.sentry.w0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7722w0 {

    /* JADX INFO: renamed from: a */
    private final ArrayList f29945a = new ArrayList();

    /* JADX INFO: renamed from: io.sentry.w0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f29946a;

        static {
            int[] iArr = new int[EnumC7718b.values().length];
            f29946a = iArr;
            try {
                iArr[EnumC7718b.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f29946a[EnumC7718b.END_ARRAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f29946a[EnumC7718b.BEGIN_OBJECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f29946a[EnumC7718b.END_OBJECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f29946a[EnumC7718b.NAME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f29946a[EnumC7718b.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f29946a[EnumC7718b.NUMBER.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f29946a[EnumC7718b.BOOLEAN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f29946a[EnumC7718b.NULL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f29946a[EnumC7718b.END_DOCUMENT.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: io.sentry.w0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    interface b {
        /* JADX INFO: renamed from: a */
        Object mo33247a();
    }

    /* JADX INFO: renamed from: io.sentry.w0$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private interface c {
        Object getValue();
    }

    /* JADX INFO: renamed from: io.sentry.w0$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class f implements c {

        /* JADX INFO: renamed from: a */
        final String f29949a;

        f(String str) {
            this.f29949a = str;
        }

        @Override // io.sentry.C7722w0.c
        public Object getValue() {
            return this.f29949a;
        }
    }

    /* JADX INFO: renamed from: io.sentry.w0$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class g implements c {

        /* JADX INFO: renamed from: a */
        final Object f29950a;

        g(Object obj) {
            this.f29950a = obj;
        }

        @Override // io.sentry.C7722w0.c
        public Object getValue() {
            return this.f29950a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m33577a() {
        return null;
    }

    /* JADX INFO: renamed from: f */
    private c m33581f() {
        if (this.f29945a.isEmpty()) {
            return null;
        }
        ArrayList arrayList = this.f29945a;
        return (c) arrayList.get(arrayList.size() - 1);
    }

    /* JADX INFO: renamed from: g */
    private boolean m33582g() {
        if (m33584i()) {
            return true;
        }
        c cVarM33581f = m33581f();
        m33587l();
        if (!(m33581f() instanceof f)) {
            if (!(m33581f() instanceof d)) {
                return false;
            }
            d dVar = (d) m33581f();
            if (cVarM33581f == null || dVar == null) {
                return false;
            }
            dVar.f29947a.add(cVarM33581f.getValue());
            return false;
        }
        f fVar = (f) m33581f();
        m33587l();
        e eVar = (e) m33581f();
        if (fVar == null || cVarM33581f == null || eVar == null) {
            return false;
        }
        eVar.f29948a.put(fVar.f29949a, cVarM33581f.getValue());
        return false;
    }

    /* JADX INFO: renamed from: h */
    private boolean m33583h(b bVar) {
        Object objMo33247a = bVar.mo33247a();
        if (m33581f() == null && objMo33247a != null) {
            m33588m(new g(objMo33247a));
            return true;
        }
        if (m33581f() instanceof f) {
            f fVar = (f) m33581f();
            m33587l();
            ((e) m33581f()).f29948a.put(fVar.f29949a, objMo33247a);
            return false;
        }
        if (!(m33581f() instanceof d)) {
            return false;
        }
        ((d) m33581f()).f29947a.add(objMo33247a);
        return false;
    }

    /* JADX INFO: renamed from: i */
    private boolean m33584i() {
        return this.f29945a.size() == 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public Object m33585j(C7727x0 c7727x0) {
        try {
            try {
                return Integer.valueOf(c7727x0.nextInt());
            } catch (Exception unused) {
                return Double.valueOf(c7727x0.nextDouble());
            }
        } catch (Exception unused2) {
            return Long.valueOf(c7727x0.nextLong());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX INFO: renamed from: k */
    private void m33586k(final C7727x0 c7727x0) {
        boolean zM33582g;
        a aVar = null;
        switch (a.f29946a[c7727x0.peek().ordinal()]) {
            case 1:
                c7727x0.mo32319z();
                m33588m(new d(aVar));
                zM33582g = false;
                break;
            case 2:
                c7727x0.mo32318w();
                zM33582g = m33582g();
                break;
            case 3:
                c7727x0.mo32315u();
                m33588m(new e(aVar));
                zM33582g = false;
                break;
            case 4:
                c7727x0.mo32314q();
                zM33582g = m33582g();
                break;
            case 5:
                m33588m(new f(c7727x0.mo32320z0()));
                zM33582g = false;
                break;
            case 6:
                zM33582g = m33583h(new b() { // from class: io.sentry.s0
                    @Override // io.sentry.C7722w0.b
                    /* JADX INFO: renamed from: a */
                    public final Object mo33247a() {
                        return c7727x0.mo32300I();
                    }
                });
                break;
            case 7:
                zM33582g = m33583h(new b() { // from class: io.sentry.t0
                    @Override // io.sentry.C7722w0.b
                    /* JADX INFO: renamed from: a */
                    public final Object mo33247a() {
                        return this.f29763a.m33585j(c7727x0);
                    }
                });
                break;
            case 8:
                zM33582g = m33583h(new b() { // from class: io.sentry.u0
                    @Override // io.sentry.C7722w0.b
                    /* JADX INFO: renamed from: a */
                    public final Object mo33247a() {
                        return Boolean.valueOf(c7727x0.m33633c());
                    }
                });
                break;
            case 9:
                c7727x0.m33634g();
                zM33582g = m33583h(new b() { // from class: io.sentry.v0
                    @Override // io.sentry.C7722w0.b
                    /* JADX INFO: renamed from: a */
                    public final Object mo33247a() {
                        return C7722w0.m33577a();
                    }
                });
                break;
            case 10:
                zM33582g = true;
                break;
            default:
                zM33582g = false;
                break;
        }
        if (zM33582g) {
            return;
        }
        m33586k(c7727x0);
    }

    /* JADX INFO: renamed from: l */
    private void m33587l() {
        if (this.f29945a.isEmpty()) {
            return;
        }
        ArrayList arrayList = this.f29945a;
        arrayList.remove(arrayList.size() - 1);
    }

    /* JADX INFO: renamed from: m */
    private void m33588m(c cVar) {
        this.f29945a.add(cVar);
    }

    /* JADX INFO: renamed from: e */
    public Object m33589e(C7727x0 c7727x0) {
        m33586k(c7727x0);
        c cVarM33581f = m33581f();
        if (cVarM33581f != null) {
            return cVarM33581f.getValue();
        }
        return null;
    }

    /* JADX INFO: renamed from: io.sentry.w0$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class d implements c {

        /* JADX INFO: renamed from: a */
        final ArrayList f29947a;

        private d() {
            this.f29947a = new ArrayList();
        }

        @Override // io.sentry.C7722w0.c
        public Object getValue() {
            return this.f29947a;
        }

        /* synthetic */ d(a aVar) {
            this();
        }
    }

    /* JADX INFO: renamed from: io.sentry.w0$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class e implements c {

        /* JADX INFO: renamed from: a */
        final HashMap f29948a;

        private e() {
            this.f29948a = new HashMap();
        }

        @Override // io.sentry.C7722w0.c
        public Object getValue() {
            return this.f29948a;
        }

        /* synthetic */ e(a aVar) {
            this();
        }
    }
}
