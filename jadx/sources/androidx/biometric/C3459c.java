package androidx.biometric;

import java.util.Arrays;

/* JADX INFO: renamed from: androidx.biometric.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3459c {

    /* JADX INFO: renamed from: a */
    private final int f12843a;

    /* JADX INFO: renamed from: b */
    private final CharSequence f12844b;

    C3459c(int i10, CharSequence charSequence) {
        this.f12843a = i10;
        this.f12844b = charSequence;
    }

    /* JADX INFO: renamed from: a */
    private static String m13879a(CharSequence charSequence) {
        if (charSequence != null) {
            return charSequence.toString();
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private boolean m13880d(CharSequence charSequence) {
        String strM13879a = m13879a(this.f12844b);
        String strM13879a2 = m13879a(charSequence);
        if (strM13879a == null && strM13879a2 == null) {
            return true;
        }
        return strM13879a != null && strM13879a.equals(strM13879a2);
    }

    /* JADX INFO: renamed from: b */
    int m13881b() {
        return this.f12843a;
    }

    /* JADX INFO: renamed from: c */
    CharSequence m13882c() {
        return this.f12844b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C3459c) {
            C3459c c3459c = (C3459c) obj;
            if (this.f12843a == c3459c.f12843a && m13880d(c3459c.f12844b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f12843a), m13879a(this.f12844b)});
    }
}
