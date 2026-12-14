package p449k9;

import com.google.android.gms.measurement.api.AppMeasurementSdk;

/* JADX INFO: renamed from: k9.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7922f implements Comparable {

    /* JADX INFO: renamed from: a */
    private final String f30511a;

    /* JADX INFO: renamed from: b */
    private final boolean f30512b;

    private C7922f(String str, boolean z10) {
        if (str == null) {
            m34178a(0);
        }
        this.f30511a = str;
        this.f30512b = z10;
    }

    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m34178a(int i10) {
        String str = (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) ? 2 : 3];
        if (i10 == 1 || i10 == 2 || i10 == 3 || i10 == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/name/Name";
        } else {
            objArr[0] = AppMeasurementSdk.ConditionalUserProperty.NAME;
        }
        if (i10 == 1) {
            objArr[1] = "asString";
        } else if (i10 == 2) {
            objArr[1] = "getIdentifier";
        } else if (i10 == 3 || i10 == 4) {
            objArr[1] = "asStringStripSpecialMarkers";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/name/Name";
        }
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 4:
                break;
            case 5:
                objArr[2] = "identifier";
                break;
            case 6:
                objArr[2] = "isValidIdentifier";
                break;
            case 7:
                objArr[2] = "identifierIfValid";
                break;
            case 8:
                objArr[2] = "special";
                break;
            case 9:
                objArr[2] = "guessByFirstCharacter";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 1 && i10 != 2 && i10 != 3 && i10 != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: e */
    public static C7922f m34179e(String str) {
        if (str == null) {
            m34178a(9);
        }
        return str.startsWith("<") ? m34182k(str) : m34180f(str);
    }

    /* JADX INFO: renamed from: f */
    public static C7922f m34180f(String str) {
        if (str == null) {
            m34178a(5);
        }
        return new C7922f(str, false);
    }

    /* JADX INFO: renamed from: j */
    public static boolean m34181j(String str) {
        if (str == null) {
            m34178a(6);
        }
        if (str.isEmpty() || str.startsWith("<")) {
            return false;
        }
        for (int i10 = 0; i10 < str.length(); i10++) {
            char cCharAt = str.charAt(i10);
            if (cCharAt == '.' || cCharAt == '/' || cCharAt == '\\') {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: k */
    public static C7922f m34182k(String str) {
        if (str == null) {
            m34178a(8);
        }
        if (str.startsWith("<")) {
            return new C7922f(str, true);
        }
        throw new IllegalArgumentException("special name must start with '<': " + str);
    }

    /* JADX INFO: renamed from: b */
    public String m34183b() {
        String str = this.f30511a;
        if (str == null) {
            m34178a(1);
        }
        return str;
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public int compareTo(C7922f c7922f) {
        return this.f30511a.compareTo(c7922f.f30511a);
    }

    /* JADX INFO: renamed from: d */
    public String m34185d() {
        if (this.f30512b) {
            throw new IllegalStateException("not identifier: " + this);
        }
        String strM34183b = m34183b();
        if (strM34183b == null) {
            m34178a(2);
        }
        return strM34183b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7922f)) {
            return false;
        }
        C7922f c7922f = (C7922f) obj;
        return this.f30512b == c7922f.f30512b && this.f30511a.equals(c7922f.f30511a);
    }

    /* JADX INFO: renamed from: h */
    public boolean m34186h() {
        return this.f30512b;
    }

    public int hashCode() {
        return (this.f30511a.hashCode() * 31) + (this.f30512b ? 1 : 0);
    }

    public String toString() {
        return this.f30511a;
    }
}
