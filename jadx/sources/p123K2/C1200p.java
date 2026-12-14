package p123K2;

import android.net.Uri;
import p014B1.C0128i;
import p014B1.InterfaceC0123d;
import p279X2.C2807b;
import p279X2.InterfaceC2809d;

/* JADX INFO: renamed from: K2.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1200p implements InterfaceC1195k {

    /* JADX INFO: renamed from: a */
    private static C1200p f3872a = null;

    /* JADX INFO: renamed from: b */
    private static boolean f3873b = false;

    protected C1200p() {
    }

    /* JADX INFO: renamed from: f */
    public static synchronized C1200p m4483f() {
        try {
            if (f3872a == null) {
                f3872a = new C1200p();
            }
        } catch (Throwable th) {
            throw th;
        }
        return f3872a;
    }

    @Override // p123K2.InterfaceC1195k
    /* JADX INFO: renamed from: a */
    public InterfaceC0123d mo4461a(C2807b c2807b, Object obj) {
        return mo4462b(c2807b, c2807b.m10936v(), obj);
    }

    @Override // p123K2.InterfaceC1195k
    /* JADX INFO: renamed from: b */
    public InterfaceC0123d mo4462b(C2807b c2807b, Uri uri, Object obj) {
        return new C0128i(m4484e(uri).toString());
    }

    @Override // p123K2.InterfaceC1195k
    /* JADX INFO: renamed from: c */
    public InterfaceC0123d mo4463c(C2807b c2807b, Object obj) {
        InterfaceC0123d interfaceC0123d;
        String name;
        InterfaceC2809d interfaceC2809dM10926l = c2807b.m10926l();
        if (interfaceC2809dM10926l != null) {
            InterfaceC0123d interfaceC0123dMo10679b = interfaceC2809dM10926l.mo10679b();
            name = interfaceC2809dM10926l.getClass().getName();
            interfaceC0123d = interfaceC0123dMo10679b;
        } else {
            interfaceC0123d = null;
            name = null;
        }
        C1186b c1186b = new C1186b(m4484e(c2807b.m10936v()).toString(), c2807b.m10932r(), c2807b.m10934t(), c2807b.m10922h(), interfaceC0123d, name);
        if (f3873b) {
            c1186b.m4436d(null);
            return c1186b;
        }
        c1186b.m4436d(obj);
        return c1186b;
    }

    @Override // p123K2.InterfaceC1195k
    /* JADX INFO: renamed from: d */
    public InterfaceC0123d mo4464d(C2807b c2807b, Object obj) {
        C1186b c1186b = new C1186b(m4484e(c2807b.m10936v()).toString(), c2807b.m10932r(), c2807b.m10934t(), c2807b.m10922h(), null, null);
        if (f3873b) {
            c1186b.m4436d(null);
            return c1186b;
        }
        c1186b.m4436d(obj);
        return c1186b;
    }

    /* JADX INFO: renamed from: e */
    protected Uri m4484e(Uri uri) {
        return uri;
    }
}
