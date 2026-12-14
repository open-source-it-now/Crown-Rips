package p123K2;

import android.net.Uri;
import com.facebook.common.time.RealtimeSinceBootClock;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p014B1.InterfaceC0123d;
import p135L2.C1303c;
import p135L2.C1306f;
import p135L2.C1307g;

/* JADX INFO: renamed from: K2.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C1186b implements InterfaceC0123d {

    /* JADX INFO: renamed from: a */
    private final String f3823a;

    /* JADX INFO: renamed from: b */
    private final C1306f f3824b;

    /* JADX INFO: renamed from: c */
    private final C1307g f3825c;

    /* JADX INFO: renamed from: d */
    private final C1303c f3826d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC0123d f3827e;

    /* JADX INFO: renamed from: f */
    private final String f3828f;

    /* JADX INFO: renamed from: g */
    private Object f3829g;

    /* JADX INFO: renamed from: h */
    private final int f3830h;

    /* JADX INFO: renamed from: i */
    private final long f3831i;

    public C1186b(String sourceString, C1306f c1306f, C1307g rotationOptions, C1303c imageDecodeOptions, InterfaceC0123d interfaceC0123d, String str) {
        Intrinsics.checkNotNullParameter(sourceString, "sourceString");
        Intrinsics.checkNotNullParameter(rotationOptions, "rotationOptions");
        Intrinsics.checkNotNullParameter(imageDecodeOptions, "imageDecodeOptions");
        this.f3823a = sourceString;
        this.f3824b = c1306f;
        this.f3825c = rotationOptions;
        this.f3826d = imageDecodeOptions;
        this.f3827e = interfaceC0123d;
        this.f3828f = str;
        this.f3830h = (((((((((sourceString.hashCode() * 31) + (c1306f != null ? c1306f.hashCode() : 0)) * 31) + rotationOptions.hashCode()) * 31) + imageDecodeOptions.hashCode()) * 31) + (interfaceC0123d != null ? interfaceC0123d.hashCode() : 0)) * 31) + (str != null ? str.hashCode() : 0);
        this.f3831i = RealtimeSinceBootClock.get().now();
    }

    @Override // p014B1.InterfaceC0123d
    /* JADX INFO: renamed from: a */
    public boolean mo514a(Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        String strMo516c = mo516c();
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.m34864Q(strMo516c, string, false, 2, null);
    }

    @Override // p014B1.InterfaceC0123d
    /* JADX INFO: renamed from: b */
    public boolean mo515b() {
        return false;
    }

    @Override // p014B1.InterfaceC0123d
    /* JADX INFO: renamed from: c */
    public String mo516c() {
        return this.f3823a;
    }

    /* JADX INFO: renamed from: d */
    public final void m4436d(Object obj) {
        this.f3829g = obj;
    }

    @Override // p014B1.InterfaceC0123d
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.m34617b(C1186b.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.m34620e(obj, "null cannot be cast to non-null type com.facebook.imagepipeline.cache.BitmapMemoryCacheKey");
        C1186b c1186b = (C1186b) obj;
        return Intrinsics.m34617b(this.f3823a, c1186b.f3823a) && Intrinsics.m34617b(this.f3824b, c1186b.f3824b) && Intrinsics.m34617b(this.f3825c, c1186b.f3825c) && Intrinsics.m34617b(this.f3826d, c1186b.f3826d) && Intrinsics.m34617b(this.f3827e, c1186b.f3827e) && Intrinsics.m34617b(this.f3828f, c1186b.f3828f);
    }

    @Override // p014B1.InterfaceC0123d
    public int hashCode() {
        return this.f3830h;
    }

    public String toString() {
        return "BitmapMemoryCacheKey(sourceString=" + this.f3823a + ", resizeOptions=" + this.f3824b + ", rotationOptions=" + this.f3825c + ", imageDecodeOptions=" + this.f3826d + ", postprocessorCacheKey=" + this.f3827e + ", postprocessorName=" + this.f3828f + ")";
    }
}
