package p039D2;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: D2.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0433b {

    /* JADX INFO: renamed from: a */
    public static final C0433b f1494a = new C0433b();

    /* JADX INFO: renamed from: b */
    public static final C0434c f1495b;

    /* JADX INFO: renamed from: c */
    public static final C0434c f1496c;

    /* JADX INFO: renamed from: d */
    public static final C0434c f1497d;

    /* JADX INFO: renamed from: e */
    public static final C0434c f1498e;

    /* JADX INFO: renamed from: f */
    public static final C0434c f1499f;

    /* JADX INFO: renamed from: g */
    public static final C0434c f1500g;

    /* JADX INFO: renamed from: h */
    public static final C0434c f1501h;

    /* JADX INFO: renamed from: i */
    public static final C0434c f1502i;

    /* JADX INFO: renamed from: j */
    public static final C0434c f1503j;

    /* JADX INFO: renamed from: k */
    public static final C0434c f1504k;

    /* JADX INFO: renamed from: l */
    public static final C0434c f1505l;

    /* JADX INFO: renamed from: m */
    public static final C0434c f1506m;

    /* JADX INFO: renamed from: n */
    public static final C0434c f1507n;

    /* JADX INFO: renamed from: o */
    public static final C0434c f1508o;

    /* JADX INFO: renamed from: p */
    public static final List f1509p;

    static {
        C0434c c0434c = new C0434c("JPEG", "jpeg");
        f1495b = c0434c;
        C0434c c0434c2 = new C0434c("PNG", "png");
        f1496c = c0434c2;
        C0434c c0434c3 = new C0434c("GIF", "gif");
        f1497d = c0434c3;
        C0434c c0434c4 = new C0434c("BMP", "bmp");
        f1498e = c0434c4;
        C0434c c0434c5 = new C0434c("ICO", "ico");
        f1499f = c0434c5;
        C0434c c0434c6 = new C0434c("WEBP_SIMPLE", "webp");
        f1500g = c0434c6;
        C0434c c0434c7 = new C0434c("WEBP_LOSSLESS", "webp");
        f1501h = c0434c7;
        C0434c c0434c8 = new C0434c("WEBP_EXTENDED", "webp");
        f1502i = c0434c8;
        C0434c c0434c9 = new C0434c("WEBP_EXTENDED_WITH_ALPHA", "webp");
        f1503j = c0434c9;
        C0434c c0434c10 = new C0434c("WEBP_ANIMATED", "webp");
        f1504k = c0434c10;
        C0434c c0434c11 = new C0434c("HEIF", "heif");
        f1505l = c0434c11;
        f1506m = new C0434c("DNG", "dng");
        C0434c c0434c12 = new C0434c("BINARY_XML", "xml");
        f1507n = c0434c12;
        C0434c c0434c13 = new C0434c("AVIF", "avif");
        f1508o = c0434c13;
        f1509p = CollectionsKt.m34530p(c0434c, c0434c2, c0434c3, c0434c4, c0434c5, c0434c6, c0434c7, c0434c8, c0434c9, c0434c10, c0434c11, c0434c12, c0434c13);
    }

    private C0433b() {
    }

    /* JADX INFO: renamed from: a */
    public static final boolean m1680a(C0434c imageFormat) {
        Intrinsics.checkNotNullParameter(imageFormat, "imageFormat");
        return imageFormat == f1500g || imageFormat == f1501h || imageFormat == f1502i || imageFormat == f1503j;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m1681b(C0434c imageFormat) {
        Intrinsics.checkNotNullParameter(imageFormat, "imageFormat");
        return m1680a(imageFormat) || imageFormat == f1504k;
    }
}
