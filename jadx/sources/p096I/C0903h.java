package p096I;

import android.os.LocaleList;
import java.util.Locale;

/* JADX INFO: renamed from: I.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0903h {

    /* JADX INFO: renamed from: b */
    private static final C0903h f2904b = m3448a(new Locale[0]);

    /* JADX INFO: renamed from: a */
    private final InterfaceC0904i f2905a;

    /* JADX INFO: renamed from: I.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {

        /* JADX INFO: renamed from: a */
        private static final Locale[] f2906a = {new Locale("en", "XA"), new Locale("ar", "XB")};

        /* JADX INFO: renamed from: a */
        static Locale m3456a(String str) {
            return Locale.forLanguageTag(str);
        }
    }

    /* JADX INFO: renamed from: I.h$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b {
        /* JADX INFO: renamed from: a */
        static LocaleList m3457a(Locale... localeArr) {
            return new LocaleList(localeArr);
        }
    }

    private C0903h(InterfaceC0904i interfaceC0904i) {
        this.f2905a = interfaceC0904i;
    }

    /* JADX INFO: renamed from: a */
    public static C0903h m3448a(Locale... localeArr) {
        return m3451h(b.m3457a(localeArr));
    }

    /* JADX INFO: renamed from: b */
    public static C0903h m3449b(String str) {
        if (str == null || str.isEmpty()) {
            return m3450d();
        }
        String[] strArrSplit = str.split(",", -1);
        int length = strArrSplit.length;
        Locale[] localeArr = new Locale[length];
        for (int i10 = 0; i10 < length; i10++) {
            localeArr[i10] = a.m3456a(strArrSplit[i10]);
        }
        return m3448a(localeArr);
    }

    /* JADX INFO: renamed from: d */
    public static C0903h m3450d() {
        return f2904b;
    }

    /* JADX INFO: renamed from: h */
    public static C0903h m3451h(LocaleList localeList) {
        return new C0903h(new C0905j(localeList));
    }

    /* JADX INFO: renamed from: c */
    public Locale m3452c(int i10) {
        return this.f2905a.get(i10);
    }

    /* JADX INFO: renamed from: e */
    public boolean m3453e() {
        return this.f2905a.isEmpty();
    }

    public boolean equals(Object obj) {
        return (obj instanceof C0903h) && this.f2905a.equals(((C0903h) obj).f2905a);
    }

    /* JADX INFO: renamed from: f */
    public int m3454f() {
        return this.f2905a.size();
    }

    /* JADX INFO: renamed from: g */
    public String m3455g() {
        return this.f2905a.mo3458a();
    }

    public int hashCode() {
        return this.f2905a.hashCode();
    }

    public String toString() {
        return this.f2905a.toString();
    }
}
