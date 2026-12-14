package p433j6;

import p246U5.C2507f;

/* JADX INFO: renamed from: j6.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7761b {

    /* JADX INFO: renamed from: a */
    private final String f30081a;

    /* JADX INFO: renamed from: b */
    private final String f30082b;

    /* JADX INFO: renamed from: c */
    private final boolean f30083c;

    /* JADX INFO: renamed from: d */
    private final C2507f.d f30084d;

    /* JADX INFO: renamed from: e */
    private final Integer f30085e;

    /* JADX INFO: renamed from: f */
    private final String f30086f;

    /* JADX INFO: renamed from: j6.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a implements e, d, b, c {

        /* JADX INFO: renamed from: a */
        private String f30087a;

        /* JADX INFO: renamed from: b */
        private String f30088b;

        /* JADX INFO: renamed from: c */
        private boolean f30089c;

        /* JADX INFO: renamed from: d */
        private Integer f30090d;

        /* JADX INFO: renamed from: e */
        private C2507f.d f30091e;

        /* JADX INFO: renamed from: f */
        private String f30092f;

        @Override // p433j6.C7761b.e
        /* JADX INFO: renamed from: a */
        public d mo33802a(String str) {
            this.f30087a = str;
            return this;
        }

        @Override // p433j6.C7761b.c
        /* JADX INFO: renamed from: b */
        public c mo33803b(Integer num) {
            this.f30090d = num;
            return this;
        }

        @Override // p433j6.C7761b.c
        public C7761b build() {
            return new C7761b(this.f30087a, this.f30088b, this.f30089c, this.f30091e, this.f30090d, this.f30092f);
        }

        @Override // p433j6.C7761b.d
        /* JADX INFO: renamed from: c */
        public b mo33804c(String str) {
            this.f30088b = str;
            return this;
        }

        @Override // p433j6.C7761b.c
        /* JADX INFO: renamed from: d */
        public c mo33805d(C2507f.d dVar) {
            this.f30091e = dVar;
            return this;
        }

        @Override // p433j6.C7761b.b
        /* JADX INFO: renamed from: e */
        public c mo33806e(boolean z10) {
            this.f30089c = z10;
            return this;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: j6.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: e */
        c mo33806e(boolean z10);
    }

    /* JADX INFO: renamed from: j6.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface c {
        /* JADX INFO: renamed from: b */
        c mo33803b(Integer num);

        C7761b build();

        /* JADX INFO: renamed from: d */
        c mo33805d(C2507f.d dVar);
    }

    /* JADX INFO: renamed from: j6.b$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface d {
        /* JADX INFO: renamed from: c */
        b mo33804c(String str);
    }

    /* JADX INFO: renamed from: j6.b$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface e {
        /* JADX INFO: renamed from: a */
        d mo33802a(String str);
    }

    /* JADX INFO: renamed from: g */
    public static e m33795g() {
        return new a();
    }

    /* JADX INFO: renamed from: a */
    public boolean m33796a() {
        return this.f30083c;
    }

    /* JADX INFO: renamed from: b */
    public String m33797b() {
        return this.f30086f;
    }

    /* JADX INFO: renamed from: c */
    public C2507f.d m33798c() {
        return this.f30084d;
    }

    /* JADX INFO: renamed from: d */
    public Integer m33799d() {
        return this.f30085e;
    }

    /* JADX INFO: renamed from: e */
    public String m33800e() {
        return this.f30082b;
    }

    /* JADX INFO: renamed from: f */
    public String m33801f() {
        return this.f30081a;
    }

    private C7761b(String str, String str2, boolean z10, C2507f.d dVar, Integer num, String str3) {
        this.f30081a = str;
        this.f30082b = str2;
        this.f30083c = z10;
        this.f30084d = dVar;
        this.f30085e = num;
        this.f30086f = str3;
    }
}
