package p026C1;

import android.content.Context;
import java.io.File;
import p014B1.C0126g;
import p014B1.C0127h;
import p014B1.InterfaceC0120a;
import p014B1.InterfaceC0122c;
import p062F1.C0596c;
import p062F1.InterfaceC0595b;
import p098I1.AbstractC0924k;
import p098I1.InterfaceC0927n;

/* JADX INFO: renamed from: C1.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0274d {

    /* JADX INFO: renamed from: a */
    private final int f1068a;

    /* JADX INFO: renamed from: b */
    private final String f1069b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC0927n f1070c;

    /* JADX INFO: renamed from: d */
    private final long f1071d;

    /* JADX INFO: renamed from: e */
    private final long f1072e;

    /* JADX INFO: renamed from: f */
    private final long f1073f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC0280j f1074g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC0120a f1075h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC0122c f1076i;

    /* JADX INFO: renamed from: j */
    private final InterfaceC0595b f1077j;

    /* JADX INFO: renamed from: k */
    private final Context f1078k;

    /* JADX INFO: renamed from: l */
    private final boolean f1079l;

    /* JADX INFO: renamed from: C1.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC0927n {
        a() {
        }

        @Override // p098I1.InterfaceC0927n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public File get() {
            AbstractC0924k.m3502g(C0274d.this.f1078k);
            return C0274d.this.f1078k.getApplicationContext().getCacheDir();
        }
    }

    /* JADX INFO: renamed from: C1.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private int f1081a;

        /* JADX INFO: renamed from: b */
        private String f1082b;

        /* JADX INFO: renamed from: c */
        private InterfaceC0927n f1083c;

        /* JADX INFO: renamed from: d */
        private long f1084d;

        /* JADX INFO: renamed from: e */
        private long f1085e;

        /* JADX INFO: renamed from: f */
        private long f1086f;

        /* JADX INFO: renamed from: g */
        private InterfaceC0280j f1087g;

        /* JADX INFO: renamed from: h */
        private InterfaceC0120a f1088h;

        /* JADX INFO: renamed from: i */
        private InterfaceC0122c f1089i;

        /* JADX INFO: renamed from: j */
        private InterfaceC0595b f1090j;

        /* JADX INFO: renamed from: k */
        private boolean f1091k;

        /* JADX INFO: renamed from: l */
        private final Context f1092l;

        /* JADX INFO: renamed from: n */
        public C0274d m1058n() {
            return new C0274d(this);
        }

        private b(Context context) {
            this.f1081a = 1;
            this.f1082b = "image_cache";
            this.f1084d = 41943040L;
            this.f1085e = 10485760L;
            this.f1086f = 2097152L;
            this.f1087g = new C0273c();
            this.f1092l = context;
        }
    }

    protected C0274d(b bVar) {
        Context context = bVar.f1092l;
        this.f1078k = context;
        AbstractC0924k.m3505j((bVar.f1083c == null && context == null) ? false : true, "Either a non-null context or a base directory path or supplier must be provided.");
        if (bVar.f1083c == null && context != null) {
            bVar.f1083c = new a();
        }
        this.f1068a = bVar.f1081a;
        this.f1069b = (String) AbstractC0924k.m3502g(bVar.f1082b);
        this.f1070c = (InterfaceC0927n) AbstractC0924k.m3502g(bVar.f1083c);
        this.f1071d = bVar.f1084d;
        this.f1072e = bVar.f1085e;
        this.f1073f = bVar.f1086f;
        this.f1074g = (InterfaceC0280j) AbstractC0924k.m3502g(bVar.f1087g);
        this.f1075h = bVar.f1088h == null ? C0126g.m521b() : bVar.f1088h;
        this.f1076i = bVar.f1089i == null ? C0127h.m522i() : bVar.f1089i;
        this.f1077j = bVar.f1090j == null ? C0596c.m2371b() : bVar.f1090j;
        this.f1079l = bVar.f1091k;
    }

    /* JADX INFO: renamed from: m */
    public static b m1032m(Context context) {
        return new b(context);
    }

    /* JADX INFO: renamed from: b */
    public String m1033b() {
        return this.f1069b;
    }

    /* JADX INFO: renamed from: c */
    public InterfaceC0927n m1034c() {
        return this.f1070c;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC0120a m1035d() {
        return this.f1075h;
    }

    /* JADX INFO: renamed from: e */
    public InterfaceC0122c m1036e() {
        return this.f1076i;
    }

    /* JADX INFO: renamed from: f */
    public long m1037f() {
        return this.f1071d;
    }

    /* JADX INFO: renamed from: g */
    public InterfaceC0595b m1038g() {
        return this.f1077j;
    }

    /* JADX INFO: renamed from: h */
    public InterfaceC0280j m1039h() {
        return this.f1074g;
    }

    /* JADX INFO: renamed from: i */
    public boolean m1040i() {
        return this.f1079l;
    }

    /* JADX INFO: renamed from: j */
    public long m1041j() {
        return this.f1072e;
    }

    /* JADX INFO: renamed from: k */
    public long m1042k() {
        return this.f1073f;
    }

    /* JADX INFO: renamed from: l */
    public int m1043l() {
        return this.f1068a;
    }
}
