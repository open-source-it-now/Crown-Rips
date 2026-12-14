package p289Y0;

import java.util.List;

/* JADX INFO: renamed from: Y0.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2903d {

    /* JADX INFO: renamed from: a */
    private final List f10412a;

    /* JADX INFO: renamed from: b */
    private final char f10413b;

    /* JADX INFO: renamed from: c */
    private final double f10414c;

    /* JADX INFO: renamed from: d */
    private final double f10415d;

    /* JADX INFO: renamed from: e */
    private final String f10416e;

    /* JADX INFO: renamed from: f */
    private final String f10417f;

    public C2903d(List list, char c10, double d10, double d11, String str, String str2) {
        this.f10412a = list;
        this.f10413b = c10;
        this.f10414c = d10;
        this.f10415d = d11;
        this.f10416e = str;
        this.f10417f = str2;
    }

    /* JADX INFO: renamed from: c */
    public static int m11358c(char c10, String str, String str2) {
        return (((c10 * 31) + str.hashCode()) * 31) + str2.hashCode();
    }

    /* JADX INFO: renamed from: a */
    public List m11359a() {
        return this.f10412a;
    }

    /* JADX INFO: renamed from: b */
    public double m11360b() {
        return this.f10415d;
    }

    public int hashCode() {
        return m11358c(this.f10413b, this.f10417f, this.f10416e);
    }
}
