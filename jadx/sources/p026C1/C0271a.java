package p026C1;

import android.os.Environment;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p002A1.C0003b;
import p002A1.InterfaceC0002a;
import p014B1.InterfaceC0120a;
import p014B1.InterfaceC0129j;
import p086H1.AbstractC0851a;
import p086H1.AbstractC0853c;
import p086H1.InterfaceC0852b;
import p098I1.AbstractC0924k;
import p098I1.C0916c;
import p182P1.C1899d;
import p182P1.InterfaceC1896a;

/* JADX INFO: renamed from: C1.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0271a implements InterfaceC0276f {

    /* JADX INFO: renamed from: f */
    private static final Class f1047f = C0271a.class;

    /* JADX INFO: renamed from: g */
    static final long f1048g = TimeUnit.MINUTES.toMillis(30);

    /* JADX INFO: renamed from: a */
    private final File f1049a;

    /* JADX INFO: renamed from: b */
    private final boolean f1050b;

    /* JADX INFO: renamed from: c */
    private final File f1051c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC0120a f1052d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC1896a f1053e;

    /* JADX INFO: renamed from: C1.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class a implements InterfaceC0852b {

        /* JADX INFO: renamed from: a */
        private final List f1054a;

        @Override // p086H1.InterfaceC0852b
        /* JADX INFO: renamed from: a */
        public void mo1014a(File file) {
            c cVarM998u = C0271a.this.m998u(file);
            if (cVarM998u == null || cVarM998u.f1060a != ".cnt") {
                return;
            }
            this.f1054a.add(new b(cVarM998u.f1061b, file));
        }

        /* JADX INFO: renamed from: d */
        public List m1017d() {
            return Collections.unmodifiableList(this.f1054a);
        }

        private a() {
            this.f1054a = new ArrayList();
        }

        @Override // p086H1.InterfaceC0852b
        /* JADX INFO: renamed from: b */
        public void mo1015b(File file) {
        }

        @Override // p086H1.InterfaceC0852b
        /* JADX INFO: renamed from: c */
        public void mo1016c(File file) {
        }
    }

    /* JADX INFO: renamed from: C1.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b implements InterfaceC0276f.a {

        /* JADX INFO: renamed from: a */
        private final String f1056a;

        /* JADX INFO: renamed from: b */
        private final C0003b f1057b;

        /* JADX INFO: renamed from: c */
        private long f1058c;

        /* JADX INFO: renamed from: d */
        private long f1059d;

        /* JADX INFO: renamed from: a */
        public C0003b m1018a() {
            return this.f1057b;
        }

        @Override // p026C1.InterfaceC0276f.a
        /* JADX INFO: renamed from: c */
        public long mo1019c() {
            if (this.f1058c < 0) {
                this.f1058c = this.f1057b.size();
            }
            return this.f1058c;
        }

        @Override // p026C1.InterfaceC0276f.a
        /* JADX INFO: renamed from: d */
        public long mo1020d() {
            if (this.f1059d < 0) {
                this.f1059d = this.f1057b.m5d().lastModified();
            }
            return this.f1059d;
        }

        @Override // p026C1.InterfaceC0276f.a
        public String getId() {
            return this.f1056a;
        }

        private b(String str, File file) {
            AbstractC0924k.m3502g(file);
            this.f1056a = (String) AbstractC0924k.m3502g(str);
            this.f1057b = C0003b.m3b(file);
            this.f1058c = -1L;
            this.f1059d = -1L;
        }
    }

    /* JADX INFO: renamed from: C1.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class c {

        /* JADX INFO: renamed from: a */
        public final String f1060a;

        /* JADX INFO: renamed from: b */
        public final String f1061b;

        /* JADX INFO: renamed from: b */
        public static c m1021b(File file) {
            String strM996s;
            String name = file.getName();
            int iLastIndexOf = name.lastIndexOf(46);
            if (iLastIndexOf <= 0 || (strM996s = C0271a.m996s(name.substring(iLastIndexOf))) == null) {
                return null;
            }
            String strSubstring = name.substring(0, iLastIndexOf);
            if (strM996s.equals(".tmp")) {
                int iLastIndexOf2 = strSubstring.lastIndexOf(46);
                if (iLastIndexOf2 <= 0) {
                    return null;
                }
                strSubstring = strSubstring.substring(0, iLastIndexOf2);
            }
            return new c(strM996s, strSubstring);
        }

        /* JADX INFO: renamed from: a */
        public File m1022a(File file) {
            return File.createTempFile(this.f1061b + ".", ".tmp", file);
        }

        /* JADX INFO: renamed from: c */
        public String m1023c(String str) {
            return str + File.separator + this.f1061b + this.f1060a;
        }

        public String toString() {
            return this.f1060a + "(" + this.f1061b + ")";
        }

        private c(String str, String str2) {
            this.f1060a = str;
            this.f1061b = str2;
        }
    }

    /* JADX INFO: renamed from: C1.a$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class d extends IOException {
        public d(long j10, long j11) {
            super("File was not written completely. Expected: " + j10 + ", found: " + j11);
        }
    }

    /* JADX INFO: renamed from: C1.a$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class e implements InterfaceC0276f.b {

        /* JADX INFO: renamed from: a */
        private final String f1062a;

        /* JADX INFO: renamed from: b */
        final File f1063b;

        public e(String str, File file) {
            this.f1062a = str;
            this.f1063b = file;
        }

        /* JADX INFO: renamed from: a */
        public InterfaceC0002a m1024a(Object obj, long j10) throws AbstractC0853c.d {
            InterfaceC0120a.a aVar;
            File fileM1012q = C0271a.this.m1012q(this.f1062a);
            try {
                AbstractC0853c.m3303b(this.f1063b, fileM1012q);
                if (fileM1012q.exists()) {
                    fileM1012q.setLastModified(j10);
                }
                return C0003b.m3b(fileM1012q);
            } catch (AbstractC0853c.d e10) {
                Throwable cause = e10.getCause();
                if (cause == null) {
                    aVar = InterfaceC0120a.a.WRITE_RENAME_FILE_OTHER;
                } else if (cause instanceof AbstractC0853c.c) {
                    aVar = InterfaceC0120a.a.WRITE_RENAME_FILE_TEMPFILE_PARENT_NOT_FOUND;
                } else {
                    aVar = cause instanceof FileNotFoundException ? InterfaceC0120a.a.WRITE_RENAME_FILE_TEMPFILE_NOT_FOUND : InterfaceC0120a.a.WRITE_RENAME_FILE_OTHER;
                }
                C0271a.this.f1052d.mo505a(aVar, C0271a.f1047f, "commit", e10);
                throw e10;
            }
        }

        @Override // p026C1.InterfaceC0276f.b
        /* JADX INFO: renamed from: f */
        public boolean mo1025f() {
            return !this.f1063b.exists() || this.f1063b.delete();
        }

        @Override // p026C1.InterfaceC0276f.b
        /* JADX INFO: renamed from: g */
        public InterfaceC0002a mo1026g(Object obj) {
            return m1024a(obj, C0271a.this.f1053e.now());
        }

        @Override // p026C1.InterfaceC0276f.b
        /* JADX INFO: renamed from: h */
        public void mo1027h(InterfaceC0129j interfaceC0129j, Object obj) throws IOException {
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(this.f1063b);
                try {
                    C0916c c0916c = new C0916c(fileOutputStream);
                    interfaceC0129j.mo523a(c0916c);
                    c0916c.flush();
                    long jM3482c = c0916c.m3482c();
                    fileOutputStream.close();
                    if (this.f1063b.length() != jM3482c) {
                        throw new d(jM3482c, this.f1063b.length());
                    }
                } catch (Throwable th) {
                    fileOutputStream.close();
                    throw th;
                }
            } catch (FileNotFoundException e10) {
                C0271a.this.f1052d.mo505a(InterfaceC0120a.a.WRITE_UPDATE_FILE_NOT_FOUND, C0271a.f1047f, "updateResource", e10);
                throw e10;
            }
        }
    }

    /* JADX INFO: renamed from: C1.a$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class f implements InterfaceC0852b {

        /* JADX INFO: renamed from: a */
        private boolean f1065a;

        /* JADX INFO: renamed from: d */
        private boolean m1028d(File file) {
            c cVarM998u = C0271a.this.m998u(file);
            if (cVarM998u == null) {
                return false;
            }
            String str = cVarM998u.f1060a;
            if (str == ".tmp") {
                return m1029e(file);
            }
            AbstractC0924k.m3504i(str == ".cnt");
            return true;
        }

        /* JADX INFO: renamed from: e */
        private boolean m1029e(File file) {
            return file.lastModified() > C0271a.this.f1053e.now() - C0271a.f1048g;
        }

        @Override // p086H1.InterfaceC0852b
        /* JADX INFO: renamed from: a */
        public void mo1014a(File file) {
            if (this.f1065a && m1028d(file)) {
                return;
            }
            file.delete();
        }

        @Override // p086H1.InterfaceC0852b
        /* JADX INFO: renamed from: b */
        public void mo1015b(File file) {
            if (this.f1065a || !file.equals(C0271a.this.f1051c)) {
                return;
            }
            this.f1065a = true;
        }

        @Override // p086H1.InterfaceC0852b
        /* JADX INFO: renamed from: c */
        public void mo1016c(File file) {
            if (!C0271a.this.f1049a.equals(file) && !this.f1065a) {
                file.delete();
            }
            if (this.f1065a && file.equals(C0271a.this.f1051c)) {
                this.f1065a = false;
            }
        }

        private f() {
        }
    }

    public C0271a(File file, int i10, InterfaceC0120a interfaceC0120a) {
        AbstractC0924k.m3502g(file);
        this.f1049a = file;
        this.f1050b = m1002y(file, interfaceC0120a);
        this.f1051c = new File(file, m1001x(i10));
        this.f1052d = interfaceC0120a;
        m987B();
        this.f1053e = C1899d.m7362a();
    }

    /* JADX INFO: renamed from: A */
    private boolean m986A(String str, boolean z10) {
        File fileM1012q = m1012q(str);
        boolean zExists = fileM1012q.exists();
        if (z10 && zExists) {
            fileM1012q.setLastModified(this.f1053e.now());
        }
        return zExists;
    }

    /* JADX INFO: renamed from: B */
    private void m987B() {
        if (this.f1049a.exists()) {
            if (this.f1051c.exists()) {
                return;
            } else {
                AbstractC0851a.m3300b(this.f1049a);
            }
        }
        try {
            AbstractC0853c.m3302a(this.f1051c);
        } catch (AbstractC0853c.a unused) {
            this.f1052d.mo505a(InterfaceC0120a.a.WRITE_CREATE_DIR, f1047f, "version directory could not be created: " + this.f1051c, null);
        }
    }

    /* JADX INFO: renamed from: p */
    private long m995p(File file) {
        if (!file.exists()) {
            return 0L;
        }
        long length = file.length();
        if (file.delete()) {
            return length;
        }
        return -1L;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static String m996s(String str) {
        if (".cnt".equals(str)) {
            return ".cnt";
        }
        if (".tmp".equals(str)) {
            return ".tmp";
        }
        return null;
    }

    /* JADX INFO: renamed from: t */
    private String m997t(String str) {
        c cVar = new c(".cnt", str);
        return cVar.m1023c(m1000w(cVar.f1061b));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public c m998u(File file) {
        c cVarM1021b = c.m1021b(file);
        if (cVarM1021b != null && m999v(cVarM1021b.f1061b).equals(file.getParentFile())) {
            return cVarM1021b;
        }
        return null;
    }

    /* JADX INFO: renamed from: v */
    private File m999v(String str) {
        return new File(m1000w(str));
    }

    /* JADX INFO: renamed from: w */
    private String m1000w(String str) {
        return this.f1051c + File.separator + String.valueOf(Math.abs(str.hashCode() % 100));
    }

    /* JADX INFO: renamed from: x */
    static String m1001x(int i10) {
        return String.format(null, "%s.ols%d.%d", "v2", 100, Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: y */
    private static boolean m1002y(File file, InterfaceC0120a interfaceC0120a) {
        String canonicalPath;
        try {
            File externalStorageDirectory = Environment.getExternalStorageDirectory();
            if (externalStorageDirectory == null) {
                return false;
            }
            String string = externalStorageDirectory.toString();
            try {
                canonicalPath = file.getCanonicalPath();
                try {
                    return canonicalPath.contains(string);
                } catch (IOException e10) {
                    e = e10;
                    interfaceC0120a.mo505a(InterfaceC0120a.a.OTHER, f1047f, "failed to read folder to check if external: " + canonicalPath, e);
                    return false;
                }
            } catch (IOException e11) {
                e = e11;
                canonicalPath = null;
            }
        } catch (Exception e12) {
            interfaceC0120a.mo505a(InterfaceC0120a.a.OTHER, f1047f, "failed to get the external storage directory!", e12);
            return false;
        }
    }

    /* JADX INFO: renamed from: z */
    private void m1003z(File file, String str) throws AbstractC0853c.a {
        try {
            AbstractC0853c.m3302a(file);
        } catch (AbstractC0853c.a e10) {
            this.f1052d.mo505a(InterfaceC0120a.a.WRITE_CREATE_DIR, f1047f, str, e10);
            throw e10;
        }
    }

    @Override // p026C1.InterfaceC0276f
    /* JADX INFO: renamed from: a */
    public void mo1004a() {
        AbstractC0851a.m3299a(this.f1049a);
    }

    @Override // p026C1.InterfaceC0276f
    /* JADX INFO: renamed from: b */
    public void mo1005b() {
        AbstractC0851a.m3301c(this.f1049a, new f());
    }

    @Override // p026C1.InterfaceC0276f
    /* JADX INFO: renamed from: c */
    public InterfaceC0276f.b mo1006c(String str, Object obj) throws IOException {
        c cVar = new c(".tmp", str);
        File fileM999v = m999v(cVar.f1061b);
        if (!fileM999v.exists()) {
            m1003z(fileM999v, "insert");
        }
        try {
            return new e(str, cVar.m1022a(fileM999v));
        } catch (IOException e10) {
            this.f1052d.mo505a(InterfaceC0120a.a.WRITE_CREATE_TEMPFILE, f1047f, "insert", e10);
            throw e10;
        }
    }

    @Override // p026C1.InterfaceC0276f
    /* JADX INFO: renamed from: d */
    public boolean mo1007d(String str, Object obj) {
        return m986A(str, true);
    }

    @Override // p026C1.InterfaceC0276f
    /* JADX INFO: renamed from: e */
    public boolean mo1008e(String str, Object obj) {
        return m986A(str, false);
    }

    @Override // p026C1.InterfaceC0276f
    /* JADX INFO: renamed from: f */
    public InterfaceC0002a mo1009f(String str, Object obj) {
        File fileM1012q = m1012q(str);
        if (!fileM1012q.exists()) {
            return null;
        }
        fileM1012q.setLastModified(this.f1053e.now());
        return C0003b.m4c(fileM1012q);
    }

    @Override // p026C1.InterfaceC0276f
    /* JADX INFO: renamed from: h */
    public long mo1011h(InterfaceC0276f.a aVar) {
        return m995p(((b) aVar).m1018a().m5d());
    }

    @Override // p026C1.InterfaceC0276f
    public boolean isExternal() {
        return this.f1050b;
    }

    /* JADX INFO: renamed from: q */
    File m1012q(String str) {
        return new File(m997t(str));
    }

    @Override // p026C1.InterfaceC0276f
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public List mo1010g() {
        a aVar = new a();
        AbstractC0851a.m3301c(this.f1051c, aVar);
        return aVar.m1017d();
    }

    @Override // p026C1.InterfaceC0276f
    public long remove(String str) {
        return m995p(m1012q(str));
    }
}
