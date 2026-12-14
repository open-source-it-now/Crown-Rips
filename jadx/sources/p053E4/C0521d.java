package p053E4;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: renamed from: E4.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0521d {

    /* JADX INFO: renamed from: c */
    private static final C0521d f1715c = new a().m2099a();

    /* JADX INFO: renamed from: a */
    private final String f1716a;

    /* JADX INFO: renamed from: b */
    private final List f1717b;

    /* JADX INFO: renamed from: E4.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private String f1718a = "";

        /* JADX INFO: renamed from: b */
        private List f1719b = new ArrayList();

        a() {
        }

        /* JADX INFO: renamed from: a */
        public C0521d m2099a() {
            return new C0521d(this.f1718a, Collections.unmodifiableList(this.f1719b));
        }

        /* JADX INFO: renamed from: b */
        public a m2100b(List list) {
            this.f1719b = list;
            return this;
        }

        /* JADX INFO: renamed from: c */
        public a m2101c(String str) {
            this.f1718a = str;
            return this;
        }
    }

    C0521d(String str, List list) {
        this.f1716a = str;
        this.f1717b = list;
    }

    /* JADX INFO: renamed from: c */
    public static a m2096c() {
        return new a();
    }

    /* JADX INFO: renamed from: a */
    public List m2097a() {
        return this.f1717b;
    }

    /* JADX INFO: renamed from: b */
    public String m2098b() {
        return this.f1716a;
    }
}
