package p346c8;

import android.content.Context;
import android.net.Uri;
import java.io.IOException;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p031C6.C0327d;
import p200Q7.C2076a;

/* JADX INFO: renamed from: c8.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C4088a {

    /* JADX INFO: renamed from: a */
    public static final C4088a f16794a = new C4088a();

    /* JADX INFO: renamed from: c8.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final String f16795a;

        /* JADX INFO: renamed from: b */
        private final String f16796b;

        /* JADX INFO: renamed from: c */
        private final String f16797c;

        public a(String str, String str2, String str3) {
            this.f16795a = str;
            this.f16796b = str2;
            this.f16797c = str3;
        }

        /* JADX INFO: renamed from: a */
        public final String m18493a() {
            return this.f16795a;
        }

        /* JADX INFO: renamed from: b */
        public final String m18494b() {
            return this.f16796b;
        }

        /* JADX INFO: renamed from: c */
        public final String m18495c() {
            return this.f16797c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m34617b(this.f16795a, aVar.f16795a) && Intrinsics.m34617b(this.f16796b, aVar.f16796b) && Intrinsics.m34617b(this.f16797c, aVar.f16797c);
        }

        public int hashCode() {
            String str = this.f16795a;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.f16796b;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f16797c;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            return "AndroidResourceAsset(embeddedAssetFilename=" + this.f16795a + ", resourcesFolder=" + this.f16796b + ", resourceFilename=" + this.f16797c + ")";
        }
    }

    private C4088a() {
    }

    /* JADX INFO: renamed from: b */
    private final String m18486b(Float f10) {
        if (Intrinsics.m34616a(f10, 0.75f)) {
            return "-ldpi";
        }
        if (Intrinsics.m34616a(f10, 1.0f)) {
            return "-mdpi";
        }
        if (Intrinsics.m34616a(f10, 1.5f)) {
            return "-hdpi";
        }
        if (Intrinsics.m34616a(f10, 2.0f)) {
            return "-xhdpi";
        }
        if (Intrinsics.m34616a(f10, 3.0f)) {
            return "-xxhdpi";
        }
        return Intrinsics.m34616a(f10, 4.0f) ? "-xxxhdpi" : "";
    }

    /* JADX INFO: renamed from: a */
    public final String m18487a(C2076a asset) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        String strM8011e = asset.m8011e();
        if (asset.m8008b() != null) {
            return "file:///android_asset/" + asset.m8008b() + strM8011e;
        }
        if (asset.m8021o() == null || asset.m8020n() == null) {
            return null;
        }
        return "file:///android_res/" + asset.m8021o() + m18486b(asset.m8022p()) + "/" + asset.m8020n() + strM8011e;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m18488c(Context context, String name) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(name, "name");
        try {
            context.getAssets().open(name).close();
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    /* JADX INFO: renamed from: d */
    public final boolean m18489d(Context context, String filePath) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        a aVarM18492g = m18492g(filePath);
        String strM18493a = aVarM18492g.m18493a();
        String strM18494b = aVarM18492g.m18494b();
        String strM18495c = aVarM18492g.m18495c();
        if (strM18493a != null) {
            return m18488c(context, strM18493a);
        }
        if (strM18494b == null || strM18495c == null) {
            return false;
        }
        return m18491f(context, strM18494b, strM18495c);
    }

    /* JADX INFO: renamed from: e */
    public final boolean m18490e(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        return StringsKt.m35015K(filePath, "file:///android_res/", false, 2, null) || StringsKt.m35015K(filePath, "file:///android_asset/", false, 2, null);
    }

    /* JADX INFO: renamed from: f */
    public final boolean m18491f(Context context, String resourceFolder, String resourceFilename) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(resourceFolder, "resourceFolder");
        Intrinsics.checkNotNullParameter(resourceFilename, "resourceFilename");
        return context.getResources().getIdentifier(resourceFilename, resourceFolder, context.getPackageName()) != 0;
    }

    /* JADX INFO: renamed from: g */
    public final a m18492g(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        if (!StringsKt.m35015K(filePath, "file:///android_res/", false, 2, null)) {
            return StringsKt.m35015K(filePath, "file:///android_asset/", false, 2, null) ? new a(StringsKt.m34873U0(filePath, '/', null, 2, null), null, null) : new a(null, null, null);
        }
        List<String> pathSegments = Uri.parse(filePath).getPathSegments();
        if (pathSegments.size() < 3) {
            throw new C0327d("Invalid resource file path: " + filePath);
        }
        String str = pathSegments.get(1);
        Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        String strY0 = StringsKt.m34881Y0(str, '-', null, 2, null);
        String str2 = pathSegments.get(2);
        Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
        String str3 = pathSegments.get(2);
        Intrinsics.checkNotNullExpressionValue(str3, "get(...)");
        return new a(null, strY0, StringsKt.m34885a1(str2, '.', str3));
    }
}
