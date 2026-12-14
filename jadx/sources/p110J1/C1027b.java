package p110J1;

import android.util.Log;

/* JADX INFO: renamed from: J1.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1027b implements InterfaceC1028c {

    /* JADX INFO: renamed from: c */
    public static final C1027b f3390c = new C1027b();

    /* JADX INFO: renamed from: a */
    private String f3391a = "unknown";

    /* JADX INFO: renamed from: b */
    private int f3392b = 5;

    private C1027b() {
    }

    /* JADX INFO: renamed from: l */
    public static C1027b m3976l() {
        return f3390c;
    }

    /* JADX INFO: renamed from: m */
    private static String m3977m(String str, Throwable th) {
        return str + '\n' + m3978n(th);
    }

    /* JADX INFO: renamed from: n */
    private static String m3978n(Throwable th) {
        return th == null ? "" : Log.getStackTraceString(th);
    }

    /* JADX INFO: renamed from: o */
    private String m3979o(String str) {
        if (this.f3391a == null) {
            return str;
        }
        return this.f3391a + ":" + str;
    }

    /* JADX INFO: renamed from: p */
    private void m3980p(int i10, String str, String str2) {
        Log.println(i10, m3979o(str), str2);
    }

    /* JADX INFO: renamed from: q */
    private void m3981q(int i10, String str, String str2, Throwable th) {
        Log.println(i10, m3979o(str), m3977m(str2, th));
    }

    @Override // p110J1.InterfaceC1028c
    /* JADX INFO: renamed from: a */
    public void mo3982a(String str, String str2, Throwable th) {
        m3981q(6, str, str2, th);
    }

    @Override // p110J1.InterfaceC1028c
    /* JADX INFO: renamed from: b */
    public void mo3983b(String str, String str2) {
        m3980p(5, str, str2);
    }

    @Override // p110J1.InterfaceC1028c
    /* JADX INFO: renamed from: c */
    public void mo3984c(String str, String str2, Throwable th) {
        m3981q(5, str, str2, th);
    }

    @Override // p110J1.InterfaceC1028c
    /* JADX INFO: renamed from: d */
    public void mo3985d(String str, String str2) {
        m3980p(6, str, str2);
    }

    @Override // p110J1.InterfaceC1028c
    /* JADX INFO: renamed from: e */
    public void mo3986e(String str, String str2) {
        m3980p(2, str, str2);
    }

    @Override // p110J1.InterfaceC1028c
    /* JADX INFO: renamed from: f */
    public void mo3987f(String str, String str2) {
        m3980p(6, str, str2);
    }

    @Override // p110J1.InterfaceC1028c
    /* JADX INFO: renamed from: g */
    public void mo3988g(String str, String str2, Throwable th) {
        m3981q(6, str, str2, th);
    }

    @Override // p110J1.InterfaceC1028c
    /* JADX INFO: renamed from: h */
    public void mo3989h(String str, String str2) {
        m3980p(3, str, str2);
    }

    @Override // p110J1.InterfaceC1028c
    /* JADX INFO: renamed from: i */
    public void mo3990i(String str, String str2, Throwable th) {
        m3981q(3, str, str2, th);
    }

    @Override // p110J1.InterfaceC1028c
    /* JADX INFO: renamed from: j */
    public boolean mo3991j(int i10) {
        return this.f3392b <= i10;
    }

    @Override // p110J1.InterfaceC1028c
    /* JADX INFO: renamed from: k */
    public void mo3992k(String str, String str2) {
        m3980p(4, str, str2);
    }
}
