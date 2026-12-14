package p127K6;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: K6.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1239n {

    /* JADX INFO: renamed from: a */
    private final List f4074a;

    /* JADX INFO: renamed from: b */
    private final int f4075b;

    /* JADX INFO: renamed from: c */
    private final String f4076c;

    /* JADX INFO: renamed from: d */
    private final String f4077d;

    /* JADX INFO: renamed from: e */
    private final boolean f4078e;

    public C1239n(List headers, int i10, String statusText, String url, boolean z10) {
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(statusText, "statusText");
        Intrinsics.checkNotNullParameter(url, "url");
        this.f4074a = headers;
        this.f4075b = i10;
        this.f4076c = statusText;
        this.f4077d = url;
        this.f4078e = z10;
    }

    /* JADX INFO: renamed from: a */
    public final List m4653a() {
        return this.f4074a;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m4654b() {
        return this.f4078e;
    }

    /* JADX INFO: renamed from: c */
    public final int m4655c() {
        return this.f4075b;
    }

    /* JADX INFO: renamed from: d */
    public final String m4656d() {
        return this.f4076c;
    }

    /* JADX INFO: renamed from: e */
    public final String m4657e() {
        return this.f4077d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1239n)) {
            return false;
        }
        C1239n c1239n = (C1239n) obj;
        return Intrinsics.m34617b(this.f4074a, c1239n.f4074a) && this.f4075b == c1239n.f4075b && Intrinsics.m34617b(this.f4076c, c1239n.f4076c) && Intrinsics.m34617b(this.f4077d, c1239n.f4077d) && this.f4078e == c1239n.f4078e;
    }

    public int hashCode() {
        return (((((((this.f4074a.hashCode() * 31) + Integer.hashCode(this.f4075b)) * 31) + this.f4076c.hashCode()) * 31) + this.f4077d.hashCode()) * 31) + Boolean.hashCode(this.f4078e);
    }

    public String toString() {
        return "NativeResponseInit(headers=" + this.f4074a + ", status=" + this.f4075b + ", statusText=" + this.f4076c + ", url=" + this.f4077d + ", redirected=" + this.f4078e + ")";
    }
}
