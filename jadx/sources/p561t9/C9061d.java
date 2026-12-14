package p561t9;

import p449k9.C7918b;
import p449k9.C7919c;

/* JADX INFO: renamed from: t9.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C9061d {

    /* JADX INFO: renamed from: a */
    private final String f33928a;

    /* JADX INFO: renamed from: b */
    private C7919c f33929b;

    private C9061d(String str) {
        if (str == null) {
            m38814a(7);
        }
        this.f33928a = str;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x000c  */
    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m38814a(int i10) {
        String str;
        int i11;
        if (i10 != 3 && i10 != 5) {
            switch (i10) {
                case 8:
                case 9:
                case 10:
                    str = "@NotNull method %s.%s must not return null";
                    break;
                default:
                    str = "Argument for @NotNull parameter '%s' of %s.%s must not be null";
                    break;
            }
        } else {
            str = "@NotNull method %s.%s must not return null";
        }
        if (i10 != 3 && i10 != 5) {
            switch (i10) {
                case 8:
                case 9:
                case 10:
                    i11 = 2;
                    break;
                default:
                    i11 = 3;
                    break;
            }
        } else {
            i11 = 2;
        }
        Object[] objArr = new Object[i11];
        switch (i10) {
            case 1:
            case 2:
                objArr[0] = "classId";
                break;
            case 3:
            case 5:
            case 8:
            case 9:
            case 10:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
                break;
            case 4:
            case 6:
                objArr[0] = "fqName";
                break;
            case 7:
            default:
                objArr[0] = "internalName";
                break;
        }
        if (i10 == 3) {
            objArr[1] = "internalNameByClassId";
        } else if (i10 != 5) {
            switch (i10) {
                case 8:
                    objArr[1] = "getFqNameForClassNameWithoutDollars";
                    break;
                case 9:
                    objArr[1] = "getPackageFqName";
                    break;
                case 10:
                    objArr[1] = "getInternalName";
                    break;
                default:
                    objArr[1] = "kotlin/reflect/jvm/internal/impl/resolve/jvm/JvmClassName";
                    break;
            }
        } else {
            objArr[1] = "byFqNameWithoutInnerClasses";
        }
        switch (i10) {
            case 1:
                objArr[2] = "byClassId";
                break;
            case 2:
                objArr[2] = "internalNameByClassId";
                break;
            case 3:
            case 5:
            case 8:
            case 9:
            case 10:
                break;
            case 4:
            case 6:
                objArr[2] = "byFqNameWithoutInnerClasses";
                break;
            case 7:
                objArr[2] = "<init>";
                break;
            default:
                objArr[2] = "byInternalName";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 3 && i10 != 5) {
            switch (i10) {
                case 8:
                case 9:
                case 10:
                    break;
                default:
                    throw new IllegalArgumentException(str2);
            }
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    public static C9061d m38815b(C7918b c7918b) {
        if (c7918b == null) {
            m38814a(1);
        }
        return new C9061d(m38818h(c7918b));
    }

    /* JADX INFO: renamed from: c */
    public static C9061d m38816c(C7919c c7919c) {
        if (c7919c == null) {
            m38814a(4);
        }
        C9061d c9061d = new C9061d(c7919c.m34147a().replace('.', '/'));
        c9061d.f33929b = c7919c;
        return c9061d;
    }

    /* JADX INFO: renamed from: d */
    public static C9061d m38817d(String str) {
        if (str == null) {
            m38814a(0);
        }
        return new C9061d(str);
    }

    /* JADX INFO: renamed from: h */
    public static String m38818h(C7918b c7918b) {
        if (c7918b == null) {
            m38814a(2);
        }
        C7919c c7919cM34139f = c7918b.m34139f();
        String strReplace = c7918b.m34140g().m34147a().replace('.', '$');
        if (!c7919cM34139f.m34149c()) {
            strReplace = c7919cM34139f.m34147a().replace('.', '/') + "/" + strReplace;
        }
        if (strReplace == null) {
            m38814a(3);
        }
        return strReplace;
    }

    /* JADX INFO: renamed from: e */
    public C7919c m38819e() {
        return new C7919c(this.f33928a.replace('/', '.'));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return this.f33928a.equals(((C9061d) obj).f33928a);
    }

    /* JADX INFO: renamed from: f */
    public String m38820f() {
        String str = this.f33928a;
        if (str == null) {
            m38814a(10);
        }
        return str;
    }

    /* JADX INFO: renamed from: g */
    public C7919c m38821g() {
        int iLastIndexOf = this.f33928a.lastIndexOf("/");
        if (iLastIndexOf != -1) {
            return new C7919c(this.f33928a.substring(0, iLastIndexOf).replace('/', '.'));
        }
        C7919c c7919c = C7919c.f30500d;
        if (c7919c == null) {
            m38814a(9);
        }
        return c7919c;
    }

    public int hashCode() {
        return this.f33928a.hashCode();
    }

    public String toString() {
        return this.f33928a;
    }
}
