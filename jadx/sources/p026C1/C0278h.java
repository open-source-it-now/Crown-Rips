package p026C1;

import java.io.File;
import java.io.IOException;
import java.util.Collection;
import p002A1.InterfaceC0002a;
import p014B1.InterfaceC0120a;
import p086H1.AbstractC0851a;
import p086H1.AbstractC0853c;
import p098I1.AbstractC0924k;
import p098I1.InterfaceC0927n;
import p110J1.AbstractC1026a;

/* JADX INFO: renamed from: C1.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0278h implements InterfaceC0276f {

    /* JADX INFO: renamed from: f */
    private static final Class f1120f = C0278h.class;

    /* JADX INFO: renamed from: a */
    private final int f1121a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC0927n f1122b;

    /* JADX INFO: renamed from: c */
    private final String f1123c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC0120a f1124d;

    /* JADX INFO: renamed from: e */
    volatile a f1125e = new a(null, null);

    /* JADX INFO: renamed from: C1.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {

        /* JADX INFO: renamed from: a */
        public final InterfaceC0276f f1126a;

        /* JADX INFO: renamed from: b */
        public final File f1127b;

        a(File file, InterfaceC0276f interfaceC0276f) {
            this.f1126a = interfaceC0276f;
            this.f1127b = file;
        }
    }

    public C0278h(int i10, InterfaceC0927n interfaceC0927n, String str, InterfaceC0120a interfaceC0120a) {
        this.f1121a = i10;
        this.f1124d = interfaceC0120a;
        this.f1122b = interfaceC0927n;
        this.f1123c = str;
    }

    /* JADX INFO: renamed from: j */
    private void m1084j() throws AbstractC0853c.a {
        File file = new File((File) this.f1122b.get(), this.f1123c);
        m1086i(file);
        this.f1125e = new a(file, new C0271a(file, this.f1121a, this.f1124d));
    }

    /* JADX INFO: renamed from: m */
    private boolean m1085m() {
        File file;
        a aVar = this.f1125e;
        return aVar.f1126a == null || (file = aVar.f1127b) == null || !file.exists();
    }

    @Override // p026C1.InterfaceC0276f
    /* JADX INFO: renamed from: a */
    public void mo1004a() {
        m1088l().mo1004a();
    }

    @Override // p026C1.InterfaceC0276f
    /* JADX INFO: renamed from: b */
    public void mo1005b() {
        try {
            m1088l().mo1005b();
        } catch (IOException e10) {
            AbstractC1026a.m3956g(f1120f, "purgeUnexpectedResources", e10);
        }
    }

    @Override // p026C1.InterfaceC0276f
    /* JADX INFO: renamed from: c */
    public InterfaceC0276f.b mo1006c(String str, Object obj) {
        return m1088l().mo1006c(str, obj);
    }

    @Override // p026C1.InterfaceC0276f
    /* JADX INFO: renamed from: d */
    public boolean mo1007d(String str, Object obj) {
        return m1088l().mo1007d(str, obj);
    }

    @Override // p026C1.InterfaceC0276f
    /* JADX INFO: renamed from: e */
    public boolean mo1008e(String str, Object obj) {
        return m1088l().mo1008e(str, obj);
    }

    @Override // p026C1.InterfaceC0276f
    /* JADX INFO: renamed from: f */
    public InterfaceC0002a mo1009f(String str, Object obj) {
        return m1088l().mo1009f(str, obj);
    }

    @Override // p026C1.InterfaceC0276f
    /* JADX INFO: renamed from: g */
    public Collection mo1010g() {
        return m1088l().mo1010g();
    }

    @Override // p026C1.InterfaceC0276f
    /* JADX INFO: renamed from: h */
    public long mo1011h(InterfaceC0276f.a aVar) {
        return m1088l().mo1011h(aVar);
    }

    /* JADX INFO: renamed from: i */
    void m1086i(File file) throws AbstractC0853c.a {
        try {
            AbstractC0853c.m3302a(file);
            AbstractC1026a.m3950a(f1120f, "Created cache directory %s", file.getAbsolutePath());
        } catch (AbstractC0853c.a e10) {
            this.f1124d.mo505a(InterfaceC0120a.a.WRITE_CREATE_DIR, f1120f, "createRootDirectoryIfNecessary", e10);
            throw e10;
        }
    }

    @Override // p026C1.InterfaceC0276f
    public boolean isExternal() {
        try {
            return m1088l().isExternal();
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: k */
    void m1087k() {
        if (this.f1125e.f1126a == null || this.f1125e.f1127b == null) {
            return;
        }
        AbstractC0851a.m3300b(this.f1125e.f1127b);
    }

    /* JADX INFO: renamed from: l */
    synchronized InterfaceC0276f m1088l() {
        try {
            if (m1085m()) {
                m1087k();
                m1084j();
            }
        } catch (Throwable th) {
            throw th;
        }
        return (InterfaceC0276f) AbstractC0924k.m3502g(this.f1125e.f1126a);
    }

    @Override // p026C1.InterfaceC0276f
    public long remove(String str) {
        return m1088l().remove(str);
    }
}
