package p330b3;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p012B.AbstractC0100k;
import p110J1.AbstractC1026a;
import p135L2.C1303c;
import p183P2.InterfaceC1902c;
import p194Q1.AbstractC2064f;
import p207R2.C2140j;
import p207R2.C2141k;
import p207R2.InterfaceC2135e;
import p207R2.InterfaceC2146p;

/* JADX INFO: renamed from: b3.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3984b implements InterfaceC1902c {

    /* JADX INFO: renamed from: c */
    public static final a f16506c = new a(null);

    /* JADX INFO: renamed from: a */
    private final Resources f16507a;

    /* JADX INFO: renamed from: b */
    private final Map f16508b;

    /* JADX INFO: renamed from: b3.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C3984b(Resources resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.f16507a = resources;
        this.f16508b = new ConcurrentHashMap();
    }

    /* JADX INFO: renamed from: b */
    private final int m18193b(String str) {
        Map map = this.f16508b;
        Object objValueOf = map.get(str);
        if (objValueOf == null) {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            objValueOf = Integer.valueOf(m18194c(uri));
            map.put(str, objValueOf);
        }
        return ((Number) objValueOf).intValue();
    }

    /* JADX INFO: renamed from: c */
    private final int m18194c(Uri uri) {
        Integer intOrNull;
        if (!AbstractC2064f.m7944m(uri) && !AbstractC2064f.m7946o(uri)) {
            throw new IllegalStateException(("Unsupported uri " + uri).toString());
        }
        List<String> pathSegments = uri.getPathSegments();
        Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
        String str = (String) CollectionsKt.m34301w0(pathSegments);
        if (str != null && (intOrNull = StringsKt.toIntOrNull(str)) != null) {
            return intOrNull.intValue();
        }
        throw new IllegalStateException(("Unable to read resource ID from " + uri.getPath()).toString());
    }

    @Override // p183P2.InterfaceC1902c
    /* JADX INFO: renamed from: a */
    public InterfaceC2135e mo7367a(C2141k encodedImage, int i10, InterfaceC2146p qualityInfo, C1303c options) {
        Intrinsics.checkNotNullParameter(encodedImage, "encodedImage");
        Intrinsics.checkNotNullParameter(qualityInfo, "qualityInfo");
        Intrinsics.checkNotNullParameter(options, "options");
        try {
            String strM8194C0 = encodedImage.m8194C0();
            if (strM8194C0 == null) {
                throw new IllegalStateException("No source in encoded image");
            }
            Drawable drawableM436f = AbstractC0100k.m436f(this.f16507a, m18193b(strM8194C0), null);
            if (drawableM436f != null) {
                return new C2140j(drawableM436f);
            }
            return null;
        } catch (Throwable th) {
            AbstractC1026a.m3960k("XmlFormatDecoder", "Cannot decode xml", th);
            return null;
        }
    }
}
