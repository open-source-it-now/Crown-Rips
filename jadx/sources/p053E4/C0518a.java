package p053E4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p017B4.AbstractC0162l;

/* JADX INFO: renamed from: E4.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0518a {

    /* JADX INFO: renamed from: e */
    private static final C0518a f1689e = new a().m2082b();

    /* JADX INFO: renamed from: a */
    private final C0523f f1690a;

    /* JADX INFO: renamed from: b */
    private final List f1691b;

    /* JADX INFO: renamed from: c */
    private final C0519b f1692c;

    /* JADX INFO: renamed from: d */
    private final String f1693d;

    /* JADX INFO: renamed from: E4.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private C0523f f1694a = null;

        /* JADX INFO: renamed from: b */
        private List f1695b = new ArrayList();

        /* JADX INFO: renamed from: c */
        private C0519b f1696c = null;

        /* JADX INFO: renamed from: d */
        private String f1697d = "";

        a() {
        }

        /* JADX INFO: renamed from: a */
        public a m2081a(C0521d c0521d) {
            this.f1695b.add(c0521d);
            return this;
        }

        /* JADX INFO: renamed from: b */
        public C0518a m2082b() {
            return new C0518a(this.f1694a, Collections.unmodifiableList(this.f1695b), this.f1696c, this.f1697d);
        }

        /* JADX INFO: renamed from: c */
        public a m2083c(String str) {
            this.f1697d = str;
            return this;
        }

        /* JADX INFO: renamed from: d */
        public a m2084d(C0519b c0519b) {
            this.f1696c = c0519b;
            return this;
        }

        /* JADX INFO: renamed from: e */
        public a m2085e(C0523f c0523f) {
            this.f1694a = c0523f;
            return this;
        }
    }

    C0518a(C0523f c0523f, List list, C0519b c0519b, String str) {
        this.f1690a = c0523f;
        this.f1691b = list;
        this.f1692c = c0519b;
        this.f1693d = str;
    }

    /* JADX INFO: renamed from: e */
    public static a m2075e() {
        return new a();
    }

    /* JADX INFO: renamed from: a */
    public String m2076a() {
        return this.f1693d;
    }

    /* JADX INFO: renamed from: b */
    public C0519b m2077b() {
        return this.f1692c;
    }

    /* JADX INFO: renamed from: c */
    public List m2078c() {
        return this.f1691b;
    }

    /* JADX INFO: renamed from: d */
    public C0523f m2079d() {
        return this.f1690a;
    }

    /* JADX INFO: renamed from: f */
    public byte[] m2080f() {
        return AbstractC0162l.m680a(this);
    }
}
