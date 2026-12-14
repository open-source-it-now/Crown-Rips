package p372e9;

import com.google.firebase.messaging.Constants;
import java.security.AccessControlException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p141L8.InterfaceC1400h0;
import p249U8.AbstractC2528I;
import p359d9.InterfaceC6080x;
import p410h9.C6768c;
import p436j9.AbstractC7795a;
import p449k9.C7918b;
import p449k9.C7919c;
import p449k9.C7922f;
import p525q9.C8813f;

/* JADX INFO: renamed from: e9.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C6201b implements InterfaceC6080x.c {

    /* JADX INFO: renamed from: j */
    private static boolean f23629j;

    /* JADX INFO: renamed from: k */
    private static final Map f23630k;

    /* JADX INFO: renamed from: a */
    private int[] f23631a = null;

    /* JADX INFO: renamed from: b */
    private String f23632b = null;

    /* JADX INFO: renamed from: c */
    private int f23633c = 0;

    /* JADX INFO: renamed from: d */
    private String f23634d = null;

    /* JADX INFO: renamed from: e */
    private String[] f23635e = null;

    /* JADX INFO: renamed from: f */
    private String[] f23636f = null;

    /* JADX INFO: renamed from: g */
    private String[] f23637g = null;

    /* JADX INFO: renamed from: h */
    private C6200a.a f23638h = null;

    /* JADX INFO: renamed from: i */
    private String[] f23639i = null;

    /* JADX INFO: renamed from: e9.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static abstract class b implements InterfaceC6080x.b {

        /* JADX INFO: renamed from: a */
        private final List f23640a = new ArrayList();

        /* JADX INFO: renamed from: f */
        private static /* synthetic */ void m26580f(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "enumEntryName";
            } else if (i10 == 2) {
                objArr[0] = "classLiteralValue";
            } else if (i10 != 3) {
                objArr[0] = "enumClassId";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$CollectStringArrayAnnotationVisitor";
            if (i10 == 2) {
                objArr[2] = "visitClassLiteral";
            } else if (i10 != 3) {
                objArr[2] = "visitEnum";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p359d9.InterfaceC6080x.b
        /* JADX INFO: renamed from: a */
        public void mo25728a() {
            mo26581g((String[]) this.f23640a.toArray(new String[0]));
        }

        @Override // p359d9.InterfaceC6080x.b
        /* JADX INFO: renamed from: b */
        public void mo25729b(C8813f c8813f) {
            if (c8813f == null) {
                m26580f(2);
            }
        }

        @Override // p359d9.InterfaceC6080x.b
        /* JADX INFO: renamed from: c */
        public void mo25730c(Object obj) {
            if (obj instanceof String) {
                this.f23640a.add((String) obj);
            }
        }

        @Override // p359d9.InterfaceC6080x.b
        /* JADX INFO: renamed from: d */
        public InterfaceC6080x.a mo25731d(C7918b c7918b) {
            if (c7918b != null) {
                return null;
            }
            m26580f(3);
            return null;
        }

        @Override // p359d9.InterfaceC6080x.b
        /* JADX INFO: renamed from: e */
        public void mo25732e(C7918b c7918b, C7922f c7922f) {
            if (c7918b == null) {
                m26580f(0);
            }
            if (c7922f == null) {
                m26580f(1);
            }
        }

        /* JADX INFO: renamed from: g */
        protected abstract void mo26581g(String[] strArr);
    }

    static {
        try {
            f23629j = "true".equals(System.getProperty("kotlin.ignore.old.metadata"));
        } catch (AccessControlException unused) {
            f23629j = false;
        }
        HashMap map = new HashMap();
        f23630k = map;
        map.put(C7918b.m34134k(new C7919c("kotlin.jvm.internal.KotlinClass")), C6200a.a.CLASS);
        map.put(C7918b.m34134k(new C7919c("kotlin.jvm.internal.KotlinFileFacade")), C6200a.a.FILE_FACADE);
        map.put(C7918b.m34134k(new C7919c("kotlin.jvm.internal.KotlinMultifileClass")), C6200a.a.MULTIFILE_CLASS);
        map.put(C7918b.m34134k(new C7919c("kotlin.jvm.internal.KotlinMultifileClassPart")), C6200a.a.MULTIFILE_CLASS_PART);
        map.put(C7918b.m34134k(new C7919c("kotlin.jvm.internal.KotlinSyntheticClass")), C6200a.a.SYNTHETIC_CLASS);
    }

    /* JADX INFO: renamed from: d */
    private static /* synthetic */ void m26568d(int i10) {
        Object[] objArr = new Object[3];
        if (i10 != 1) {
            objArr[0] = "classId";
        } else {
            objArr[0] = "source";
        }
        objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor";
        objArr[2] = "visitAnnotation";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
    }

    /* JADX INFO: renamed from: o */
    private boolean m26577o() {
        C6200a.a aVar = this.f23638h;
        return aVar == C6200a.a.CLASS || aVar == C6200a.a.FILE_FACADE || aVar == C6200a.a.MULTIFILE_CLASS_PART;
    }

    @Override // p359d9.InterfaceC6080x.c
    /* JADX INFO: renamed from: b */
    public InterfaceC6080x.a mo3397b(C7918b c7918b, InterfaceC1400h0 interfaceC1400h0) {
        C6200a.a aVar;
        if (c7918b == null) {
            m26568d(0);
        }
        if (interfaceC1400h0 == null) {
            m26568d(1);
        }
        C7919c c7919cM34135a = c7918b.m34135a();
        if (c7919cM34135a.equals(AbstractC2528I.f8992a)) {
            return new c();
        }
        if (c7919cM34135a.equals(AbstractC2528I.f9011t)) {
            return new d();
        }
        if (f23629j || this.f23638h != null || (aVar = (C6200a.a) f23630k.get(c7918b)) == null) {
            return null;
        }
        this.f23638h = aVar;
        return new e();
    }

    /* JADX INFO: renamed from: m */
    public C6200a m26578m(C6768c c6768c) {
        if (this.f23638h == null || this.f23631a == null) {
            return null;
        }
        C6768c c6768c2 = new C6768c(this.f23631a, (this.f23633c & 8) != 0);
        if (!c6768c2.m29639h(c6768c)) {
            this.f23637g = this.f23635e;
            this.f23635e = null;
        } else if (m26577o() && this.f23635e == null) {
            return null;
        }
        String[] strArr = this.f23639i;
        return new C6200a(this.f23638h, c6768c2, this.f23635e, this.f23637g, this.f23636f, this.f23632b, this.f23633c, this.f23634d, strArr != null ? AbstractC7795a.m33903e(strArr) : null);
    }

    /* JADX INFO: renamed from: n */
    public C6200a m26579n() {
        return m26578m(C6768c.f26844i);
    }

    /* JADX INFO: renamed from: e9.b$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class d implements InterfaceC6080x.a {

        /* JADX INFO: renamed from: e9.b$d$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a extends b {
            a() {
            }

            /* JADX INFO: renamed from: f */
            private static /* synthetic */ void m26589f(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor$1", "visitEnd"));
            }

            @Override // p372e9.C6201b.b
            /* JADX INFO: renamed from: g */
            protected void mo26581g(String[] strArr) {
                if (strArr == null) {
                    m26589f(0);
                }
                C6201b.this.f23639i = strArr;
            }
        }

        private d() {
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m26587g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "enumClassId";
            } else if (i10 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i10 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinSerializedIrArgumentVisitor";
            if (i10 == 1 || i10 == 2) {
                objArr[2] = "visitEnum";
            } else if (i10 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        /* JADX INFO: renamed from: h */
        private InterfaceC6080x.b m26588h() {
            return new a();
        }

        @Override // p359d9.InterfaceC6080x.a
        /* JADX INFO: renamed from: b */
        public void mo25719b(C7922f c7922f, C7918b c7918b, C7922f c7922f2) {
            if (c7918b == null) {
                m26587g(1);
            }
            if (c7922f2 == null) {
                m26587g(2);
            }
        }

        @Override // p359d9.InterfaceC6080x.a
        /* JADX INFO: renamed from: c */
        public InterfaceC6080x.a mo25720c(C7922f c7922f, C7918b c7918b) {
            if (c7918b != null) {
                return null;
            }
            m26587g(3);
            return null;
        }

        @Override // p359d9.InterfaceC6080x.a
        /* JADX INFO: renamed from: e */
        public InterfaceC6080x.b mo25722e(C7922f c7922f) {
            if ("b".equals(c7922f != null ? c7922f.m34183b() : null)) {
                return m26588h();
            }
            return null;
        }

        @Override // p359d9.InterfaceC6080x.a
        /* JADX INFO: renamed from: f */
        public void mo25723f(C7922f c7922f, C8813f c8813f) {
            if (c8813f == null) {
                m26587g(0);
            }
        }

        @Override // p359d9.InterfaceC6080x.a
        /* JADX INFO: renamed from: d */
        public void mo25721d(C7922f c7922f, Object obj) {
        }

        @Override // p359d9.InterfaceC6080x.a
        /* JADX INFO: renamed from: a */
        public void mo25726a() {
        }
    }

    /* JADX INFO: renamed from: e9.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class c implements InterfaceC6080x.a {

        /* JADX INFO: renamed from: e9.b$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a extends b {
            a() {
            }

            /* JADX INFO: renamed from: f */
            private static /* synthetic */ void m26585f(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$1", "visitEnd"));
            }

            @Override // p372e9.C6201b.b
            /* JADX INFO: renamed from: g */
            protected void mo26581g(String[] strArr) {
                if (strArr == null) {
                    m26585f(0);
                }
                C6201b.this.f23635e = strArr;
            }
        }

        /* JADX INFO: renamed from: e9.b$c$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class b extends b {
            b() {
            }

            /* JADX INFO: renamed from: f */
            private static /* synthetic */ void m26586f(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "result", "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor$2", "visitEnd"));
            }

            @Override // p372e9.C6201b.b
            /* JADX INFO: renamed from: g */
            protected void mo26581g(String[] strArr) {
                if (strArr == null) {
                    m26586f(0);
                }
                C6201b.this.f23636f = strArr;
            }
        }

        private c() {
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m26582g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "enumClassId";
            } else if (i10 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i10 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$KotlinMetadataArgumentVisitor";
            if (i10 == 1 || i10 == 2) {
                objArr[2] = "visitEnum";
            } else if (i10 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        /* JADX INFO: renamed from: h */
        private InterfaceC6080x.b m26583h() {
            return new a();
        }

        /* JADX INFO: renamed from: i */
        private InterfaceC6080x.b m26584i() {
            return new b();
        }

        @Override // p359d9.InterfaceC6080x.a
        /* JADX INFO: renamed from: b */
        public void mo25719b(C7922f c7922f, C7918b c7918b, C7922f c7922f2) {
            if (c7918b == null) {
                m26582g(1);
            }
            if (c7922f2 == null) {
                m26582g(2);
            }
        }

        @Override // p359d9.InterfaceC6080x.a
        /* JADX INFO: renamed from: c */
        public InterfaceC6080x.a mo25720c(C7922f c7922f, C7918b c7918b) {
            if (c7918b != null) {
                return null;
            }
            m26582g(3);
            return null;
        }

        @Override // p359d9.InterfaceC6080x.a
        /* JADX INFO: renamed from: d */
        public void mo25721d(C7922f c7922f, Object obj) {
            if (c7922f == null) {
                return;
            }
            String strM34183b = c7922f.m34183b();
            if ("k".equals(strM34183b)) {
                if (obj instanceof Integer) {
                    C6201b.this.f23638h = C6200a.a.m26566c(((Integer) obj).intValue());
                    return;
                }
                return;
            }
            if ("mv".equals(strM34183b)) {
                if (obj instanceof int[]) {
                    C6201b.this.f23631a = (int[]) obj;
                    return;
                }
                return;
            }
            if ("xs".equals(strM34183b)) {
                if (obj instanceof String) {
                    String str = (String) obj;
                    if (str.isEmpty()) {
                        return;
                    }
                    C6201b.this.f23632b = str;
                    return;
                }
                return;
            }
            if ("xi".equals(strM34183b)) {
                if (obj instanceof Integer) {
                    C6201b.this.f23633c = ((Integer) obj).intValue();
                    return;
                }
                return;
            }
            if ("pn".equals(strM34183b) && (obj instanceof String)) {
                String str2 = (String) obj;
                if (str2.isEmpty()) {
                    return;
                }
                C6201b.this.f23634d = str2;
            }
        }

        @Override // p359d9.InterfaceC6080x.a
        /* JADX INFO: renamed from: e */
        public InterfaceC6080x.b mo25722e(C7922f c7922f) {
            String strM34183b = c7922f != null ? c7922f.m34183b() : null;
            if ("d1".equals(strM34183b)) {
                return m26583h();
            }
            if ("d2".equals(strM34183b)) {
                return m26584i();
            }
            return null;
        }

        @Override // p359d9.InterfaceC6080x.a
        /* JADX INFO: renamed from: f */
        public void mo25723f(C7922f c7922f, C8813f c8813f) {
            if (c8813f == null) {
                m26582g(0);
            }
        }

        @Override // p359d9.InterfaceC6080x.a
        /* JADX INFO: renamed from: a */
        public void mo25726a() {
        }
    }

    /* JADX INFO: renamed from: e9.b$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class e implements InterfaceC6080x.a {

        /* JADX INFO: renamed from: e9.b$e$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a extends b {
            a() {
            }

            /* JADX INFO: renamed from: f */
            private static /* synthetic */ void m26593f(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$1", "visitEnd"));
            }

            @Override // p372e9.C6201b.b
            /* JADX INFO: renamed from: g */
            protected void mo26581g(String[] strArr) {
                if (strArr == null) {
                    m26593f(0);
                }
                C6201b.this.f23635e = strArr;
            }
        }

        /* JADX INFO: renamed from: e9.b$e$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class b extends b {
            b() {
            }

            /* JADX INFO: renamed from: f */
            private static /* synthetic */ void m26594f(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor$2", "visitEnd"));
            }

            @Override // p372e9.C6201b.b
            /* JADX INFO: renamed from: g */
            protected void mo26581g(String[] strArr) {
                if (strArr == null) {
                    m26594f(0);
                }
                C6201b.this.f23636f = strArr;
            }
        }

        private e() {
        }

        /* JADX INFO: renamed from: g */
        private static /* synthetic */ void m26590g(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "enumClassId";
            } else if (i10 == 2) {
                objArr[0] = "enumEntryName";
            } else if (i10 != 3) {
                objArr[0] = "classLiteralValue";
            } else {
                objArr[0] = "classId";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/kotlin/header/ReadKotlinClassHeaderAnnotationVisitor$OldDeprecatedAnnotationArgumentVisitor";
            if (i10 == 1 || i10 == 2) {
                objArr[2] = "visitEnum";
            } else if (i10 != 3) {
                objArr[2] = "visitClassLiteral";
            } else {
                objArr[2] = "visitAnnotation";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        /* JADX INFO: renamed from: h */
        private InterfaceC6080x.b m26591h() {
            return new a();
        }

        /* JADX INFO: renamed from: i */
        private InterfaceC6080x.b m26592i() {
            return new b();
        }

        @Override // p359d9.InterfaceC6080x.a
        /* JADX INFO: renamed from: b */
        public void mo25719b(C7922f c7922f, C7918b c7918b, C7922f c7922f2) {
            if (c7918b == null) {
                m26590g(1);
            }
            if (c7922f2 == null) {
                m26590g(2);
            }
        }

        @Override // p359d9.InterfaceC6080x.a
        /* JADX INFO: renamed from: c */
        public InterfaceC6080x.a mo25720c(C7922f c7922f, C7918b c7918b) {
            if (c7918b != null) {
                return null;
            }
            m26590g(3);
            return null;
        }

        @Override // p359d9.InterfaceC6080x.a
        /* JADX INFO: renamed from: d */
        public void mo25721d(C7922f c7922f, Object obj) {
            if (c7922f == null) {
                return;
            }
            String strM34183b = c7922f.m34183b();
            if ("version".equals(strM34183b)) {
                if (obj instanceof int[]) {
                    C6201b.this.f23631a = (int[]) obj;
                }
            } else if ("multifileClassName".equals(strM34183b)) {
                C6201b.this.f23632b = obj instanceof String ? (String) obj : null;
            }
        }

        @Override // p359d9.InterfaceC6080x.a
        /* JADX INFO: renamed from: e */
        public InterfaceC6080x.b mo25722e(C7922f c7922f) {
            String strM34183b = c7922f != null ? c7922f.m34183b() : null;
            if (Constants.ScionAnalytics.MessageType.DATA_MESSAGE.equals(strM34183b) || "filePartClassNames".equals(strM34183b)) {
                return m26591h();
            }
            if ("strings".equals(strM34183b)) {
                return m26592i();
            }
            return null;
        }

        @Override // p359d9.InterfaceC6080x.a
        /* JADX INFO: renamed from: f */
        public void mo25723f(C7922f c7922f, C8813f c8813f) {
            if (c8813f == null) {
                m26590g(0);
            }
        }

        @Override // p359d9.InterfaceC6080x.a
        /* JADX INFO: renamed from: a */
        public void mo25726a() {
        }
    }

    @Override // p359d9.InterfaceC6080x.c
    /* JADX INFO: renamed from: a */
    public void mo3396a() {
    }
}
