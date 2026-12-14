package p523q7;

import android.graphics.Color;
import com.facebook.imageutils.JfifUtil;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import kotlin.text.CharsKt;
import kotlin.text.EnumC8120k;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import p462l8.AbstractC8213r;

/* JADX INFO: renamed from: q7.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8787n {

    /* JADX INFO: renamed from: a */
    private static final Map f32937a;

    /* JADX INFO: renamed from: b */
    private static final Regex f32938b;

    /* JADX INFO: renamed from: c */
    private static final Regex f32939c;

    /* JADX INFO: renamed from: d */
    private static final Regex f32940d;

    /* JADX INFO: renamed from: e */
    private static final Regex f32941e;

    /* JADX INFO: renamed from: f */
    private static final Regex f32942f;

    /* JADX INFO: renamed from: g */
    private static final Regex f32943g;

    /* JADX INFO: renamed from: h */
    private static final Regex f32944h;

    /* JADX INFO: renamed from: i */
    private static final Regex f32945i;

    static {
        Integer numValueOf = Integer.valueOf(JfifUtil.MARKER_FIRST_BYTE);
        Map mapL = AbstractC7944L.m34336l(AbstractC8213r.m35247a("aliceblue", new Integer[]{240, 248, numValueOf, numValueOf}), AbstractC8213r.m35247a("antiquewhite", new Integer[]{250, 235, Integer.valueOf(JfifUtil.MARKER_RST7), numValueOf}), AbstractC8213r.m35247a("aqua", new Integer[]{0, numValueOf, numValueOf, numValueOf}), AbstractC8213r.m35247a("aquamarine", new Integer[]{127, numValueOf, 212, numValueOf}), AbstractC8213r.m35247a("azure", new Integer[]{240, numValueOf, numValueOf, numValueOf}), AbstractC8213r.m35247a("beige", new Integer[]{245, 245, 220, numValueOf}), AbstractC8213r.m35247a("bisque", new Integer[]{numValueOf, 228, 196, numValueOf}), AbstractC8213r.m35247a("black", new Integer[]{0, 0, 0, numValueOf}), AbstractC8213r.m35247a("blanchedalmond", new Integer[]{numValueOf, 235, 205, numValueOf}), AbstractC8213r.m35247a("blue", new Integer[]{0, 0, numValueOf, numValueOf}), AbstractC8213r.m35247a("blueviolet", new Integer[]{138, 43, 226, numValueOf}), AbstractC8213r.m35247a("brown", new Integer[]{165, 42, 42, numValueOf}), AbstractC8213r.m35247a("burlywood", new Integer[]{222, 184, 135, numValueOf}), AbstractC8213r.m35247a("cadetblue", new Integer[]{95, 158, 160, numValueOf}), AbstractC8213r.m35247a("chartreuse", new Integer[]{127, numValueOf, 0, numValueOf}), AbstractC8213r.m35247a("chocolate", new Integer[]{210, 105, 30, numValueOf}), AbstractC8213r.m35247a("coral", new Integer[]{numValueOf, 127, 80, numValueOf}), AbstractC8213r.m35247a("cornflowerblue", new Integer[]{100, 149, 237, numValueOf}), AbstractC8213r.m35247a("cornsilk", new Integer[]{numValueOf, 248, 220, numValueOf}), AbstractC8213r.m35247a("crimson", new Integer[]{220, 20, 60, numValueOf}), AbstractC8213r.m35247a("cyan", new Integer[]{0, numValueOf, numValueOf, numValueOf}), AbstractC8213r.m35247a("darkblue", new Integer[]{0, 0, 139, numValueOf}), AbstractC8213r.m35247a("darkcyan", new Integer[]{0, 139, 139, numValueOf}), AbstractC8213r.m35247a("darkgoldenrod", new Integer[]{184, 134, 11, numValueOf}), AbstractC8213r.m35247a("darkgray", new Integer[]{169, 169, 169, numValueOf}), AbstractC8213r.m35247a("darkgreen", new Integer[]{0, 100, 0, numValueOf}), AbstractC8213r.m35247a("darkgrey", new Integer[]{169, 169, 169, numValueOf}), AbstractC8213r.m35247a("darkkhaki", new Integer[]{189, 183, 107, numValueOf}), AbstractC8213r.m35247a("darkmagenta", new Integer[]{139, 0, 139, numValueOf}), AbstractC8213r.m35247a("darkolivegreen", new Integer[]{85, 107, 47, numValueOf}), AbstractC8213r.m35247a("darkorange", new Integer[]{numValueOf, 140, 0, numValueOf}), AbstractC8213r.m35247a("darkorchid", new Integer[]{153, 50, 204, numValueOf}), AbstractC8213r.m35247a("darkred", new Integer[]{139, 0, 0, numValueOf}), AbstractC8213r.m35247a("darksalmon", new Integer[]{233, 150, 122, numValueOf}), AbstractC8213r.m35247a("darkseagreen", new Integer[]{143, 188, 143, numValueOf}), AbstractC8213r.m35247a("darkslateblue", new Integer[]{72, 61, 139, numValueOf}), AbstractC8213r.m35247a("darkslategray", new Integer[]{47, 79, 79, numValueOf}), AbstractC8213r.m35247a("darkslategrey", new Integer[]{47, 79, 79, numValueOf}), AbstractC8213r.m35247a("darkturquoise", new Integer[]{0, 206, 209, numValueOf}), AbstractC8213r.m35247a("darkviolet", new Integer[]{148, 0, 211, numValueOf}), AbstractC8213r.m35247a("deeppink", new Integer[]{numValueOf, 20, 147, numValueOf}), AbstractC8213r.m35247a("deepskyblue", new Integer[]{0, 191, numValueOf, numValueOf}), AbstractC8213r.m35247a("dimgray", new Integer[]{105, 105, 105, numValueOf}), AbstractC8213r.m35247a("dimgrey", new Integer[]{105, 105, 105, numValueOf}), AbstractC8213r.m35247a("dodgerblue", new Integer[]{30, 144, numValueOf, numValueOf}), AbstractC8213r.m35247a("firebrick", new Integer[]{178, 34, 34, numValueOf}), AbstractC8213r.m35247a("floralwhite", new Integer[]{numValueOf, 250, 240, numValueOf}), AbstractC8213r.m35247a("forestgreen", new Integer[]{34, 139, 34, numValueOf}), AbstractC8213r.m35247a("fuchsia", new Integer[]{numValueOf, 0, numValueOf, numValueOf}), AbstractC8213r.m35247a("gainsboro", new Integer[]{220, 220, 220, numValueOf}), AbstractC8213r.m35247a("ghostwhite", new Integer[]{248, 248, numValueOf, numValueOf}), AbstractC8213r.m35247a("gold", new Integer[]{numValueOf, Integer.valueOf(JfifUtil.MARKER_RST7), 0, numValueOf}), AbstractC8213r.m35247a("goldenrod", new Integer[]{Integer.valueOf(JfifUtil.MARKER_SOS), 165, 32, numValueOf}), AbstractC8213r.m35247a("gray", new Integer[]{128, 128, 128, numValueOf}), AbstractC8213r.m35247a("green", new Integer[]{0, 128, 0, numValueOf}), AbstractC8213r.m35247a("greenyellow", new Integer[]{173, numValueOf, 47, numValueOf}), AbstractC8213r.m35247a("grey", new Integer[]{128, 128, 128, numValueOf}), AbstractC8213r.m35247a("honeydew", new Integer[]{240, numValueOf, 240, numValueOf}), AbstractC8213r.m35247a("hotpink", new Integer[]{numValueOf, 105, 180, numValueOf}), AbstractC8213r.m35247a("indianred", new Integer[]{205, 92, 92, numValueOf}), AbstractC8213r.m35247a("indigo", new Integer[]{75, 0, 130, numValueOf}), AbstractC8213r.m35247a("ivory", new Integer[]{numValueOf, numValueOf, 240, numValueOf}), AbstractC8213r.m35247a("khaki", new Integer[]{240, 230, 140, numValueOf}), AbstractC8213r.m35247a("lavender", new Integer[]{230, 230, 250, numValueOf}), AbstractC8213r.m35247a("lavenderblush", new Integer[]{numValueOf, 240, 245, numValueOf}), AbstractC8213r.m35247a("lawngreen", new Integer[]{124, 252, 0, numValueOf}), AbstractC8213r.m35247a("lemonchiffon", new Integer[]{numValueOf, 250, 205, numValueOf}), AbstractC8213r.m35247a("lightblue", new Integer[]{173, Integer.valueOf(JfifUtil.MARKER_SOI), 230, numValueOf}), AbstractC8213r.m35247a("lightcoral", new Integer[]{240, 128, 128, numValueOf}), AbstractC8213r.m35247a("lightcyan", new Integer[]{224, numValueOf, numValueOf, numValueOf}), AbstractC8213r.m35247a("lightgoldenrodyellow", new Integer[]{250, 250, 210, numValueOf}), AbstractC8213r.m35247a("lightgray", new Integer[]{211, 211, 211, numValueOf}), AbstractC8213r.m35247a("lightgreen", new Integer[]{144, 238, 144, numValueOf}), AbstractC8213r.m35247a("lightgrey", new Integer[]{211, 211, 211, numValueOf}), AbstractC8213r.m35247a("lightpink", new Integer[]{numValueOf, 182, 193, numValueOf}), AbstractC8213r.m35247a("lightsalmon", new Integer[]{numValueOf, 160, 122, numValueOf}), AbstractC8213r.m35247a("lightseagreen", new Integer[]{32, 178, 170, numValueOf}), AbstractC8213r.m35247a("lightskyblue", new Integer[]{135, 206, 250, numValueOf}), AbstractC8213r.m35247a("lightslategray", new Integer[]{119, 136, 153, numValueOf}), AbstractC8213r.m35247a("lightslategrey", new Integer[]{119, 136, 153, numValueOf}), AbstractC8213r.m35247a("lightsteelblue", new Integer[]{176, 196, 222, numValueOf}), AbstractC8213r.m35247a("lightyellow", new Integer[]{numValueOf, numValueOf, 224, numValueOf}), AbstractC8213r.m35247a("lime", new Integer[]{0, numValueOf, 0, numValueOf}), AbstractC8213r.m35247a("limegreen", new Integer[]{50, 205, 50, numValueOf}), AbstractC8213r.m35247a("linen", new Integer[]{250, 240, 230, numValueOf}), AbstractC8213r.m35247a("magenta", new Integer[]{numValueOf, 0, numValueOf, numValueOf}), AbstractC8213r.m35247a("maroon", new Integer[]{128, 0, 0, numValueOf}), AbstractC8213r.m35247a("mediumaquamarine", new Integer[]{102, 205, 170, numValueOf}), AbstractC8213r.m35247a("mediumblue", new Integer[]{0, 0, 205, numValueOf}), AbstractC8213r.m35247a("mediumorchid", new Integer[]{186, 85, 211, numValueOf}), AbstractC8213r.m35247a("mediumpurple", new Integer[]{147, 112, 219, numValueOf}), AbstractC8213r.m35247a("mediumseagreen", new Integer[]{60, 179, 113, numValueOf}), AbstractC8213r.m35247a("mediumslateblue", new Integer[]{123, 104, 238, numValueOf}), AbstractC8213r.m35247a("mediumspringgreen", new Integer[]{0, 250, 154, numValueOf}), AbstractC8213r.m35247a("mediumturquoise", new Integer[]{72, 209, 204, numValueOf}), AbstractC8213r.m35247a("mediumvioletred", new Integer[]{199, 21, 133, numValueOf}), AbstractC8213r.m35247a("midnightblue", new Integer[]{25, 25, 112, numValueOf}), AbstractC8213r.m35247a("mintcream", new Integer[]{245, numValueOf, 250, numValueOf}), AbstractC8213r.m35247a("mistyrose", new Integer[]{numValueOf, 228, Integer.valueOf(JfifUtil.MARKER_APP1), numValueOf}), AbstractC8213r.m35247a("moccasin", new Integer[]{numValueOf, 228, 181, numValueOf}), AbstractC8213r.m35247a("navajowhite", new Integer[]{numValueOf, 222, 173, numValueOf}), AbstractC8213r.m35247a("navy", new Integer[]{0, 0, 128, numValueOf}), AbstractC8213r.m35247a("oldlace", new Integer[]{253, 245, 230, numValueOf}), AbstractC8213r.m35247a("olive", new Integer[]{128, 128, 0, numValueOf}), AbstractC8213r.m35247a("olivedrab", new Integer[]{107, 142, 35, numValueOf}), AbstractC8213r.m35247a("orange", new Integer[]{numValueOf, 165, 0, numValueOf}), AbstractC8213r.m35247a("orangered", new Integer[]{numValueOf, 69, 0, numValueOf}), AbstractC8213r.m35247a("orchid", new Integer[]{Integer.valueOf(JfifUtil.MARKER_SOS), 112, 214, numValueOf}), AbstractC8213r.m35247a("palegoldenrod", new Integer[]{238, 232, 170, numValueOf}), AbstractC8213r.m35247a("palegreen", new Integer[]{152, 251, 152, numValueOf}), AbstractC8213r.m35247a("paleturquoise", new Integer[]{175, 238, 238, numValueOf}), AbstractC8213r.m35247a("palevioletred", new Integer[]{219, 112, 147, numValueOf}), AbstractC8213r.m35247a("papayawhip", new Integer[]{numValueOf, 239, 213, numValueOf}), AbstractC8213r.m35247a("peachpuff", new Integer[]{numValueOf, Integer.valueOf(JfifUtil.MARKER_SOS), Integer.valueOf(ModuleDescriptor.MODULE_VERSION), numValueOf}), AbstractC8213r.m35247a("peru", new Integer[]{205, 133, 63, numValueOf}), AbstractC8213r.m35247a("pink", new Integer[]{numValueOf, Integer.valueOf(JfifUtil.MARKER_SOFn), 203, numValueOf}), AbstractC8213r.m35247a("plum", new Integer[]{221, 160, 221, numValueOf}), AbstractC8213r.m35247a("powderblue", new Integer[]{176, 224, 230, numValueOf}), AbstractC8213r.m35247a("purple", new Integer[]{128, 0, 128, numValueOf}), AbstractC8213r.m35247a("rebeccapurple", new Integer[]{102, 51, 153, numValueOf}), AbstractC8213r.m35247a("red", new Integer[]{numValueOf, 0, 0, numValueOf}), AbstractC8213r.m35247a("rosybrown", new Integer[]{188, 143, 143, numValueOf}), AbstractC8213r.m35247a("royalblue", new Integer[]{65, 105, Integer.valueOf(JfifUtil.MARKER_APP1), numValueOf}), AbstractC8213r.m35247a("saddlebrown", new Integer[]{139, 69, 19, numValueOf}), AbstractC8213r.m35247a("salmon", new Integer[]{250, 128, 114, numValueOf}), AbstractC8213r.m35247a("sandybrown", new Integer[]{244, 164, 96, numValueOf}), AbstractC8213r.m35247a("seagreen", new Integer[]{46, 139, 87, numValueOf}), AbstractC8213r.m35247a("seashell", new Integer[]{numValueOf, 245, 238, numValueOf}), AbstractC8213r.m35247a("sienna", new Integer[]{160, 82, 45, numValueOf}), AbstractC8213r.m35247a("silver", new Integer[]{Integer.valueOf(JfifUtil.MARKER_SOFn), Integer.valueOf(JfifUtil.MARKER_SOFn), Integer.valueOf(JfifUtil.MARKER_SOFn), numValueOf}), AbstractC8213r.m35247a("skyblue", new Integer[]{135, 206, 235, numValueOf}), AbstractC8213r.m35247a("slateblue", new Integer[]{106, 90, 205, numValueOf}), AbstractC8213r.m35247a("slategray", new Integer[]{112, 128, 144, numValueOf}), AbstractC8213r.m35247a("slategrey", new Integer[]{112, 128, 144, numValueOf}), AbstractC8213r.m35247a("snow", new Integer[]{numValueOf, 250, 250, numValueOf}), AbstractC8213r.m35247a("springgreen", new Integer[]{0, numValueOf, 127, numValueOf}), AbstractC8213r.m35247a("steelblue", new Integer[]{70, 130, 180, numValueOf}), AbstractC8213r.m35247a("tan", new Integer[]{210, 180, 140, numValueOf}), AbstractC8213r.m35247a("teal", new Integer[]{0, 128, 128, numValueOf}), AbstractC8213r.m35247a("thistle", new Integer[]{Integer.valueOf(JfifUtil.MARKER_SOI), 191, Integer.valueOf(JfifUtil.MARKER_SOI), numValueOf}), AbstractC8213r.m35247a("tomato", new Integer[]{numValueOf, 99, 71, numValueOf}), AbstractC8213r.m35247a("transparent", new Integer[]{0, 0, 0, 0}), AbstractC8213r.m35247a("turquoise", new Integer[]{64, 224, Integer.valueOf(JfifUtil.MARKER_RST0), numValueOf}), AbstractC8213r.m35247a("violet", new Integer[]{238, 130, 238, numValueOf}), AbstractC8213r.m35247a("wheat", new Integer[]{245, 222, 179, numValueOf}), AbstractC8213r.m35247a("white", new Integer[]{numValueOf, numValueOf, numValueOf, numValueOf}), AbstractC8213r.m35247a("whitesmoke", new Integer[]{245, 245, 245, numValueOf}), AbstractC8213r.m35247a("yellow", new Integer[]{numValueOf, numValueOf, 0, numValueOf}), AbstractC8213r.m35247a("yellowgreen", new Integer[]{154, 205, 50, numValueOf}));
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC7944L.m34329e(mapL.size()));
        for (Map.Entry entry : mapL.entrySet()) {
            Object key = entry.getKey();
            Integer[] numArr = (Integer[]) entry.getValue();
            ArrayList arrayList = new ArrayList(numArr.length);
            for (Integer num : numArr) {
                arrayList.add(Float.valueOf(num.intValue() / 255.0f));
            }
            linkedHashMap.put(key, arrayList);
        }
        f32937a = linkedHashMap;
        EnumC8120k enumC8120k = EnumC8120k.IGNORE_CASE;
        f32938b = new Regex("rgba?\\(\\s*([-+]?\\d*\\.?\\d+%?)\\s*,\\s*([-+]?\\d*\\.?\\d+%?)\\s*,\\s*([-+]?\\d*\\.?\\d+%?)\\s*(?:,\\s*([-+]?\\d*\\.?\\d+%?)\\s*)?\\)", enumC8120k);
        f32939c = new Regex("rgba?\\(\\s*([-+]?\\d*\\.?\\d+%?)\\s+([-+]?\\d*\\.?\\d+%?)\\s+([-+]?\\d*\\.?\\d+%?)\\s*(?:/\\s*([-+]?\\d*\\.?\\d+%?)\\s*)?\\)", enumC8120k);
        f32940d = new Regex("hsla?\\(\\s*([-+]?\\d*\\.?\\d+)\\s*,\\s*([-+]?\\d*\\.?\\d+)%\\s*,\\s*([-+]?\\d*\\.?\\d+)%\\s*(?:,\\s*([-+]?\\d*\\.?\\d+%?)\\s*)?\\)", enumC8120k);
        f32941e = new Regex("hsla?\\(\\s*([-+]?\\d*\\.?\\d+)\\s+([-+]?\\d*\\.?\\d+)%\\s+([-+]?\\d*\\.?\\d+)%\\s*(?:/\\s*([-+]?\\d*\\.?\\d+%?)\\s*)?\\)", enumC8120k);
        f32942f = new Regex("hwb\\(\\s*([-+]?\\d*\\.?\\d+)\\s+([-+]?\\d*\\.?\\d+)%\\s+([-+]?\\d*\\.?\\d+)%\\s*(?:/\\s*([-+]?\\d*\\.?\\d+%?)\\s*)?\\)", enumC8120k);
        f32943g = new Regex("^#([0-9a-fA-F])([0-9a-fA-F])([0-9a-fA-F])$");
        f32944h = new Regex("^#([0-9a-fA-F])([0-9a-fA-F])([0-9a-fA-F])([0-9a-fA-F])$");
        f32945i = new Regex("^#([0-9a-fA-F]{8})$");
    }

    /* JADX INFO: renamed from: d */
    private static final Color m37659d(float f10, float f11, float f12, float f13) {
        float fM37660e;
        float fM37660e2;
        float f14 = (((f10 % 360.0f) + 360.0f) % 360.0f) / 360.0f;
        if (f11 == 0.0f) {
            fM37660e2 = f12;
            fM37660e = fM37660e2;
        } else {
            float f15 = f12 < 0.5f ? (f11 + 1.0f) * f12 : (f12 + f11) - (f11 * f12);
            float f16 = (f12 * 2.0f) - f15;
            float fM37660e3 = m37660e(f16, f15, f14 + 0.33333334f);
            fM37660e = m37660e(f16, f15, f14);
            fM37660e2 = m37660e(f16, f15, f14 - 0.33333334f);
            f12 = fM37660e3;
        }
        return AbstractC8785l.f32928a.m37649d(AbstractC8056f.m34715j(f12, 0.0f, 1.0f), AbstractC8056f.m34715j(fM37660e, 0.0f, 1.0f), AbstractC8056f.m34715j(fM37660e2, 0.0f, 1.0f), f13);
    }

    /* JADX INFO: renamed from: e */
    private static final float m37660e(float f10, float f11, float f12) {
        float f13;
        if (f12 < 0.0f) {
            f12 += 1.0f;
        } else if (f12 > 1.0f) {
            f12 -= 1.0f;
        }
        if (f12 < 0.16666667f) {
            f13 = (f11 - f10) * 6.0f * f12;
        } else {
            if (f12 < 0.5f) {
                return f11;
            }
            if (f12 >= 0.6666667f) {
                return f10;
            }
            f13 = (f11 - f10) * (0.6666667f - f12) * 6.0f;
        }
        return f10 + f13;
    }

    /* JADX INFO: renamed from: f */
    private static final Color m37661f(float f10, float f11, float f12, float f13) {
        float fJ = AbstractC8056f.m34715j(f11, 0.0f, 1.0f);
        float fJ2 = AbstractC8056f.m34715j(f12, 0.0f, 1.0f);
        float f14 = fJ + fJ2;
        if (f14 > 1.0f) {
            fJ /= f14;
        }
        if (f14 > 1.0f) {
            fJ2 /= f14;
        }
        Color colorM37659d = m37659d(f10, 1.0f, 0.5f, 1.0f);
        AbstractC8785l.b bVar = AbstractC8785l.f32928a;
        float f15 = (1.0f - fJ) - fJ2;
        return bVar.m37649d(AbstractC8056f.m34715j((bVar.m37648c(colorM37659d) * f15) + fJ, 0.0f, 1.0f), AbstractC8056f.m34715j((bVar.m37647b(colorM37659d) * f15) + fJ, 0.0f, 1.0f), AbstractC8056f.m34715j((bVar.m37646a(colorM37659d) * f15) + fJ, 0.0f, 1.0f), f13);
    }

    /* JADX INFO: renamed from: g */
    private static final float m37662g(String str) {
        if (str == null) {
            return 1.0f;
        }
        return AbstractC8056f.m34715j(StringsKt.m35021v(str, "%", false, 2, null) ? Float.parseFloat(StringsKt.m35027h1(str, 1)) / 100.0f : Float.parseFloat(str), 0.0f, 1.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h */
    public static final Color m37663h(String str) {
        String lowerCase = StringsKt.m34891d1(str).toString().toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        MatchResult matchResultM34833c = f32938b.m34833c(lowerCase);
        if (matchResultM34833c == null) {
            matchResultM34833c = f32939c.m34833c(lowerCase);
        }
        if (matchResultM34833c != null) {
            float fM37665j = m37665j((String) matchResultM34833c.mo34826b().get(1));
            float fM37665j2 = m37665j((String) matchResultM34833c.mo34826b().get(2));
            float fM37665j3 = m37665j((String) matchResultM34833c.mo34826b().get(3));
            CharSequence charSequence = (CharSequence) matchResultM34833c.mo34826b().get(4);
            return AbstractC8785l.f32928a.m37649d(fM37665j, fM37665j2, fM37665j3, m37662g((String) (charSequence.length() != 0 ? charSequence : null)));
        }
        MatchResult matchResultM34833c2 = f32940d.m34833c(lowerCase);
        if (matchResultM34833c2 == null) {
            matchResultM34833c2 = f32941e.m34833c(lowerCase);
        }
        if (matchResultM34833c2 != null) {
            float f10 = Float.parseFloat((String) matchResultM34833c2.mo34826b().get(1));
            float f11 = Float.parseFloat((String) matchResultM34833c2.mo34826b().get(2)) / 100.0f;
            float f12 = Float.parseFloat((String) matchResultM34833c2.mo34826b().get(3)) / 100.0f;
            CharSequence charSequence2 = (CharSequence) matchResultM34833c2.mo34826b().get(4);
            return m37659d(f10, AbstractC8056f.m34715j(f11, 0.0f, 1.0f), AbstractC8056f.m34715j(f12, 0.0f, 1.0f), m37662g((String) (charSequence2.length() != 0 ? charSequence2 : null)));
        }
        MatchResult matchResultM34833c3 = f32942f.m34833c(lowerCase);
        if (matchResultM34833c3 == null) {
            return null;
        }
        float f13 = Float.parseFloat((String) matchResultM34833c3.mo34826b().get(1));
        float f14 = Float.parseFloat((String) matchResultM34833c3.mo34826b().get(2)) / 100.0f;
        float f15 = Float.parseFloat((String) matchResultM34833c3.mo34826b().get(3)) / 100.0f;
        CharSequence charSequence3 = (CharSequence) matchResultM34833c3.mo34826b().get(4);
        return m37661f(f13, f14, f15, m37662g((String) (charSequence3.length() != 0 ? charSequence3 : null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final Color m37664i(String str) {
        MatchResult matchResultM34833c = f32943g.m34833c(str);
        if (matchResultM34833c != null) {
            return AbstractC8785l.f32928a.m37649d(Integer.parseInt(StringsKt.m35005A((CharSequence) matchResultM34833c.mo34826b().get(1), 2), CharsKt.checkRadix(16)) / 255.0f, Integer.parseInt(StringsKt.m35005A((CharSequence) matchResultM34833c.mo34826b().get(2), 2), CharsKt.checkRadix(16)) / 255.0f, Integer.parseInt(StringsKt.m35005A((CharSequence) matchResultM34833c.mo34826b().get(3), 2), CharsKt.checkRadix(16)) / 255.0f, 1.0f);
        }
        MatchResult matchResultM34833c2 = f32944h.m34833c(str);
        if (matchResultM34833c2 != null) {
            return AbstractC8785l.f32928a.m37649d(Integer.parseInt(StringsKt.m35005A((CharSequence) matchResultM34833c2.mo34826b().get(1), 2), CharsKt.checkRadix(16)) / 255.0f, Integer.parseInt(StringsKt.m35005A((CharSequence) matchResultM34833c2.mo34826b().get(2), 2), CharsKt.checkRadix(16)) / 255.0f, Integer.parseInt(StringsKt.m35005A((CharSequence) matchResultM34833c2.mo34826b().get(3), 2), CharsKt.checkRadix(16)) / 255.0f, Integer.parseInt(StringsKt.m35005A((CharSequence) matchResultM34833c2.mo34826b().get(4), 2), CharsKt.checkRadix(16)) / 255.0f);
        }
        MatchResult matchResultM34833c3 = f32945i.m34833c(str);
        if (matchResultM34833c3 == null) {
            return null;
        }
        long j10 = Long.parseLong((String) matchResultM34833c3.mo34826b().get(1), CharsKt.checkRadix(16));
        return AbstractC8785l.f32928a.m37649d(((int) ((j10 >> 24) & 255)) / 255.0f, ((int) ((j10 >> 16) & 255)) / 255.0f, ((int) ((j10 >> 8) & 255)) / 255.0f, ((int) (j10 & 255)) / 255.0f);
    }

    /* JADX INFO: renamed from: j */
    private static final float m37665j(String str) {
        float f10;
        float f11;
        if (StringsKt.m35021v(str, "%", false, 2, null)) {
            f10 = Float.parseFloat(StringsKt.m35027h1(str, 1));
            f11 = 100.0f;
        } else {
            f10 = Float.parseFloat(str);
            f11 = 255.0f;
        }
        return AbstractC8056f.m34715j(f10 / f11, 0.0f, 1.0f);
    }
}
