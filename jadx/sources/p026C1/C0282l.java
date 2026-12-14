package p026C1;

import java.io.IOException;
import p014B1.InterfaceC0121b;
import p014B1.InterfaceC0122c;
import p014B1.InterfaceC0123d;

/* JADX INFO: renamed from: C1.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0282l implements InterfaceC0121b {

    /* JADX INFO: renamed from: i */
    private static final Object f1128i = new Object();

    /* JADX INFO: renamed from: j */
    private static C0282l f1129j;

    /* JADX INFO: renamed from: k */
    private static int f1130k;

    /* JADX INFO: renamed from: a */
    private InterfaceC0123d f1131a;

    /* JADX INFO: renamed from: b */
    private String f1132b;

    /* JADX INFO: renamed from: c */
    private long f1133c;

    /* JADX INFO: renamed from: d */
    private long f1134d;

    /* JADX INFO: renamed from: e */
    private long f1135e;

    /* JADX INFO: renamed from: f */
    private IOException f1136f;

    /* JADX INFO: renamed from: g */
    private InterfaceC0122c.a f1137g;

    /* JADX INFO: renamed from: h */
    private C0282l f1138h;

    private C0282l() {
    }

    /* JADX INFO: renamed from: a */
    public static C0282l m1089a() {
        synchronized (f1128i) {
            try {
                C0282l c0282l = f1129j;
                if (c0282l == null) {
                    return new C0282l();
                }
                f1129j = c0282l.f1138h;
                c0282l.f1138h = null;
                f1130k--;
                return c0282l;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: c */
    private void m1090c() {
        this.f1131a = null;
        this.f1132b = null;
        this.f1133c = 0L;
        this.f1134d = 0L;
        this.f1135e = 0L;
        this.f1136f = null;
        this.f1137g = null;
    }

    /* JADX INFO: renamed from: b */
    public void m1091b() {
        synchronized (f1128i) {
            try {
                if (f1130k < 5) {
                    m1090c();
                    f1130k++;
                    C0282l c0282l = f1129j;
                    if (c0282l != null) {
                        this.f1138h = c0282l;
                    }
                    f1129j = this;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public C0282l m1092d(InterfaceC0123d interfaceC0123d) {
        this.f1131a = interfaceC0123d;
        return this;
    }

    /* JADX INFO: renamed from: e */
    public C0282l m1093e(long j10) {
        this.f1134d = j10;
        return this;
    }

    /* JADX INFO: renamed from: f */
    public C0282l m1094f(long j10) {
        this.f1135e = j10;
        return this;
    }

    /* JADX INFO: renamed from: g */
    public C0282l m1095g(InterfaceC0122c.a aVar) {
        this.f1137g = aVar;
        return this;
    }

    /* JADX INFO: renamed from: h */
    public C0282l m1096h(IOException iOException) {
        this.f1136f = iOException;
        return this;
    }

    /* JADX INFO: renamed from: i */
    public C0282l m1097i(long j10) {
        this.f1133c = j10;
        return this;
    }

    /* JADX INFO: renamed from: j */
    public C0282l m1098j(String str) {
        this.f1132b = str;
        return this;
    }
}
