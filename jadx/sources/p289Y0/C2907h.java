package p289Y0;

/* JADX INFO: renamed from: Y0.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2907h {

    /* JADX INFO: renamed from: a */
    private final String f10423a;

    /* JADX INFO: renamed from: b */
    public final float f10424b;

    /* JADX INFO: renamed from: c */
    public final float f10425c;

    public C2907h(String str, float f10, float f11) {
        this.f10423a = str;
        this.f10425c = f11;
        this.f10424b = f10;
    }

    /* JADX INFO: renamed from: a */
    public boolean m11373a(String str) {
        if (this.f10423a.equalsIgnoreCase(str)) {
            return true;
        }
        if (this.f10423a.endsWith("\r")) {
            String str2 = this.f10423a;
            if (str2.substring(0, str2.length() - 1).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }
}
