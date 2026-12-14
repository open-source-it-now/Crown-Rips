package p405h4;

import android.content.Context;
import android.graphics.Matrix;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.C4858m;
import com.facebook.react.uimanager.C4874v;
import com.facebook.react.uimanager.C4878z;
import com.facebook.react.uimanager.EnumC4875w;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p462l8.C8206k;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: h4.x */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6733x implements InterfaceC6727r {

    /* JADX INFO: renamed from: e */
    public static final a f26670e = new a(null);

    /* JADX INFO: renamed from: a */
    private final d f26671a;

    /* JADX INFO: renamed from: b */
    private final b f26672b;

    /* JADX INFO: renamed from: c */
    private final c f26673c;

    /* JADX INFO: renamed from: d */
    private final List f26674d;

    /* JADX INFO: renamed from: h4.x$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: h4.x$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public /* synthetic */ class C9609a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f26675a;

            static {
                int[] iArr = new int[ReadableType.values().length];
                try {
                    iArr[ReadableType.String.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ReadableType.Map.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f26675a = iArr;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:37:0x0090  */
        /* JADX INFO: renamed from: a */
        public final InterfaceC6727r m29548a(ReadableMap gradientMap, Context context) {
            b c9610b;
            c cVar;
            ArrayList arrayList;
            C4874v c4874vM21246b;
            C4874v c4874vM21246b2;
            C4874v c4874vM21246b3;
            C4874v c4874vM21246b4;
            ReadableMap map;
            String string;
            Intrinsics.checkNotNullParameter(gradientMap, "gradientMap");
            Intrinsics.checkNotNullParameter(context, "context");
            ReadableMap readableMap = gradientMap.hasKey("shape") ? gradientMap : null;
            d dVarM29560a = (readableMap == null || (string = readableMap.getString("shape")) == null) ? null : d.f26691a.m29560a(string);
            ReadableMap readableMap2 = gradientMap.hasKey("size") ? gradientMap : null;
            if (readableMap2 != null) {
                int i10 = C9609a.f26675a[readableMap2.getType("size").ordinal()];
                if (i10 == 1) {
                    b.c cVarM29554a = b.c.f26679b.m29554a(readableMap2.getString("size"));
                    if (cVarM29554a != null) {
                        c9610b = new b.C9610b(cVarM29554a);
                    } else {
                        c9610b = null;
                    }
                } else if (i10 == 2 && (map = readableMap2.getMap("size")) != null) {
                    if (!map.hasKey("x") || !map.hasKey("y")) {
                        map = null;
                    }
                    if (map != null) {
                        C4874v.a aVar = C4874v.f19368c;
                        C4874v c4874vM21246b5 = C4874v.a.m21246b(aVar, map.getDynamic("x"), false, 2, null);
                        C4874v c4874vM21246b6 = C4874v.a.m21246b(aVar, map.getDynamic("y"), false, 2, null);
                        if (c4874vM21246b5 == null || c4874vM21246b6 == null) {
                            c9610b = null;
                        } else {
                            c9610b = new b.a(c4874vM21246b5, c4874vM21246b6);
                        }
                    } else {
                        c9610b = null;
                    }
                } else {
                    c9610b = null;
                }
            } else {
                c9610b = null;
            }
            ReadableMap readableMap3 = gradientMap.hasKey("position") ? gradientMap : null;
            if (readableMap3 != null) {
                ReadableMap map2 = readableMap3.getMap("position");
                if (map2 == null) {
                    return null;
                }
                if (!map2.hasKey("top")) {
                    if (map2.hasKey("bottom")) {
                        c4874vM21246b = C4874v.a.m21246b(C4874v.f19368c, map2.getDynamic("bottom"), false, 2, null);
                        c4874vM21246b2 = null;
                    }
                    return null;
                }
                c4874vM21246b2 = C4874v.a.m21246b(C4874v.f19368c, map2.getDynamic("top"), false, 2, null);
                c4874vM21246b = null;
                if (!map2.hasKey("left")) {
                    if (map2.hasKey("right")) {
                        c4874vM21246b3 = C4874v.a.m21246b(C4874v.f19368c, map2.getDynamic("right"), false, 2, null);
                        c4874vM21246b4 = null;
                    }
                    return null;
                }
                c4874vM21246b4 = C4874v.a.m21246b(C4874v.f19368c, map2.getDynamic("left"), false, 2, null);
                c4874vM21246b3 = null;
                cVar = new c(c4874vM21246b2, c4874vM21246b4, c4874vM21246b3, c4874vM21246b);
            } else {
                cVar = null;
            }
            if (!gradientMap.hasKey("colorStops")) {
                gradientMap = null;
            }
            if (gradientMap != null) {
                ReadableArray array = gradientMap.getArray("colorStops");
                if (array == null) {
                    return null;
                }
                arrayList = new ArrayList(array.size());
                int size = array.size();
                for (int i11 = 0; i11 < size; i11++) {
                    ReadableMap map3 = array.getMap(i11);
                    if (map3 != null) {
                        arrayList.add(new C6723n((!map3.hasKey("color") || map3.isNull("color")) ? null : map3.getType("color") == ReadableType.Map ? ColorPropConverter.getColor(map3.getMap("color"), context) : Integer.valueOf(map3.getInt("color")), C4874v.a.m21246b(C4874v.f19368c, map3.getDynamic("position"), false, 2, null)));
                    }
                }
            } else {
                arrayList = null;
            }
            if (dVarM29560a == null || c9610b == null || cVar == null || arrayList == null) {
                return null;
            }
            return new C6733x(dVarM29560a, c9610b, cVar, arrayList);
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: h4.x$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class b {

        /* JADX INFO: renamed from: h4.x$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a extends b {

            /* JADX INFO: renamed from: a */
            private final C4874v f26676a;

            /* JADX INFO: renamed from: b */
            private final C4874v f26677b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C4874v x10, C4874v y10) {
                super(null);
                Intrinsics.checkNotNullParameter(x10, "x");
                Intrinsics.checkNotNullParameter(y10, "y");
                this.f26676a = x10;
                this.f26677b = y10;
            }

            /* JADX INFO: renamed from: a */
            public final C4874v m29549a() {
                return this.f26676a;
            }

            /* JADX INFO: renamed from: b */
            public final C4874v m29550b() {
                return this.f26677b;
            }
        }

        /* JADX INFO: renamed from: h4.x$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9610b extends b {

            /* JADX INFO: renamed from: a */
            private final c f26678a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C9610b(c keyword) {
                super(null);
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                this.f26678a = keyword;
            }

            /* JADX INFO: renamed from: a */
            public final c m29551a() {
                return this.f26678a;
            }
        }

        /* JADX INFO: renamed from: h4.x$b$c */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public enum c {
            CLOSEST_SIDE("closest-side"),
            FARTHEST_SIDE("farthest-side"),
            CLOSEST_CORNER("closest-corner"),
            FARTHEST_CORNER("farthest-corner");


            /* JADX INFO: renamed from: a */
            private final String f26686a;

            /* JADX INFO: renamed from: n */
            private static final /* synthetic */ EnumEntries f26685n = AbstractC8800a.m37687a(m29552a());

            /* JADX INFO: renamed from: b */
            public static final a f26679b = new a(null);

            /* JADX INFO: renamed from: h4.x$b$c$a */
            /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
            public static final class a {
                public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                /* JADX INFO: renamed from: a */
                public final c m29554a(String str) {
                    for (c cVar : c.values()) {
                        if (Intrinsics.m34617b(cVar.m29553b(), str)) {
                            return cVar;
                        }
                    }
                    return null;
                }

                private a() {
                }
            }

            c(String str) {
                this.f26686a = str;
            }

            /* JADX INFO: renamed from: b */
            public final String m29553b() {
                return this.f26686a;
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: h4.x$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c {

        /* JADX INFO: renamed from: a */
        private final C4874v f26687a;

        /* JADX INFO: renamed from: b */
        private final C4874v f26688b;

        /* JADX INFO: renamed from: c */
        private final C4874v f26689c;

        /* JADX INFO: renamed from: d */
        private final C4874v f26690d;

        public c(C4874v c4874v, C4874v c4874v2, C4874v c4874v3, C4874v c4874v4) {
            this.f26687a = c4874v;
            this.f26688b = c4874v2;
            this.f26689c = c4874v3;
            this.f26690d = c4874v4;
        }

        /* JADX INFO: renamed from: a */
        public final C4874v m29555a() {
            return this.f26690d;
        }

        /* JADX INFO: renamed from: b */
        public final C4874v m29556b() {
            return this.f26688b;
        }

        /* JADX INFO: renamed from: c */
        public final C4874v m29557c() {
            return this.f26689c;
        }

        /* JADX INFO: renamed from: d */
        public final C4874v m29558d() {
            return this.f26687a;
        }
    }

    /* JADX INFO: renamed from: h4.x$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum d {
        CIRCLE,
        ELLIPSE;


        /* JADX INFO: renamed from: e */
        private static final /* synthetic */ EnumEntries f26695e = AbstractC8800a.m37687a(m29559a());

        /* JADX INFO: renamed from: a */
        public static final a f26691a = new a(null);

        /* JADX INFO: renamed from: h4.x$d$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            /* JADX INFO: renamed from: a */
            public final d m29560a(String value) {
                Intrinsics.checkNotNullParameter(value, "value");
                if (Intrinsics.m34617b(value, "circle")) {
                    return d.CIRCLE;
                }
                if (Intrinsics.m34617b(value, "ellipse")) {
                    return d.ELLIPSE;
                }
                return null;
            }

            private a() {
            }
        }
    }

    /* JADX INFO: renamed from: h4.x$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class e {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f26696a;

        static {
            int[] iArr = new int[b.c.values().length];
            try {
                iArr[b.c.CLOSEST_SIDE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.c.FARTHEST_SIDE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.c.CLOSEST_CORNER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b.c.FARTHEST_CORNER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f26696a = iArr;
        }
    }

    public C6733x(d shape, b size, c position, List colorStops) {
        Intrinsics.checkNotNullParameter(shape, "shape");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(colorStops, "colorStops");
        this.f26671a = shape;
        this.f26672b = size;
        this.f26673c = position;
        this.f26674d = colorStops;
    }

    /* JADX INFO: renamed from: b */
    private final Pair m29544b(float f10, float f11, float f12) {
        Float fValueOf = Float.valueOf(0.0f);
        if (f12 == 0.0f || Math.abs(f12) > Float.MAX_VALUE) {
            return new Pair(fValueOf, fValueOf);
        }
        float fSqrt = (float) Math.sqrt((f10 * f10) + (f11 * f11 * f12 * f12));
        return new Pair(Float.valueOf(fSqrt), Float.valueOf(fSqrt / f12));
    }

    /* JADX INFO: renamed from: c */
    private final Pair m29545c(float f10, float f11, float f12, float f13) {
        b bVar = this.f26672b;
        if (bVar instanceof b.C9610b) {
            b.c cVarM29551a = ((b.C9610b) bVar).m29551a();
            int i10 = e.f26696a[cVarM29551a.ordinal()];
            if (i10 == 1 || i10 == 2) {
                return m29547e(f10, f11, f12, f13, cVarM29551a);
            }
            if (i10 == 3 || i10 == 4) {
                return m29546d(f10, f11, f12, f13, cVarM29551a);
            }
            throw new C8206k();
        }
        if (!(bVar instanceof b.a)) {
            return m29546d(f10, f11, f12, f13, b.c.FARTHEST_CORNER);
        }
        EnumC4875w enumC4875wM21244a = ((b.a) bVar).m29549a().m21244a();
        EnumC4875w enumC4875w = EnumC4875w.PERCENT;
        float fM21245b = enumC4875wM21244a == enumC4875w ? ((b.a) this.f26672b).m29549a().m21245b(f12) : C4878z.f19384a.m21287b(((b.a) this.f26672b).m29549a().m21245b(f12));
        float fM21245b2 = ((b.a) this.f26672b).m29550b().m21244a() == enumC4875w ? ((b.a) this.f26672b).m29550b().m21245b(f13) : C4878z.f19384a.m21287b(((b.a) this.f26672b).m29550b().m21245b(f13));
        if (this.f26671a != d.CIRCLE) {
            return new Pair(Float.valueOf(fM21245b), Float.valueOf(fM21245b2));
        }
        float fMax = Math.max(fM21245b, fM21245b2);
        return new Pair(Float.valueOf(fMax), Float.valueOf(fMax));
    }

    /* JADX WARN: Code duplicated, block: B:15:0x00a4  */
    /* JADX INFO: renamed from: d */
    private final Pair m29546d(float f10, float f11, float f12, float f13, b.c cVar) {
        Float fValueOf = Float.valueOf(0.0f);
        Pair[] pairArr = {new Pair(fValueOf, fValueOf), new Pair(Float.valueOf(f12), fValueOf), new Pair(Float.valueOf(f12), Float.valueOf(f13)), new Pair(fValueOf, Float.valueOf(f13))};
        int i10 = 0;
        double d10 = 2;
        float fSqrt = (float) Math.sqrt(((float) Math.pow(f10 - ((Number) pairArr[0].m34239c()).floatValue(), d10)) + ((float) Math.pow(f11 - ((Number) pairArr[0].m34240d()).floatValue(), d10)));
        boolean z10 = cVar == b.c.CLOSEST_CORNER;
        for (int i11 = 1; i11 < 4; i11++) {
            float fSqrt2 = (float) Math.sqrt(((float) Math.pow(f10 - ((Number) pairArr[i11].m34239c()).floatValue(), d10)) + ((float) Math.pow(f11 - ((Number) pairArr[i11].m34240d()).floatValue(), d10)));
            if (z10) {
                if (fSqrt2 < fSqrt) {
                    fSqrt = fSqrt2;
                    i10 = i11;
                }
            } else if (fSqrt2 > fSqrt) {
                fSqrt = fSqrt2;
                i10 = i11;
            }
        }
        if (this.f26671a == d.CIRCLE) {
            return new Pair(Float.valueOf(fSqrt), Float.valueOf(fSqrt));
        }
        Pair pairM29547e = m29547e(f10, f11, f12, f13, z10 ? b.c.CLOSEST_SIDE : b.c.FARTHEST_SIDE);
        return m29544b(((Number) pairArr[i10].m34239c()).floatValue() - f10, ((Number) pairArr[i10].m34240d()).floatValue() - f11, ((Number) pairM29547e.m34239c()).floatValue() / ((Number) pairM29547e.m34240d()).floatValue());
    }

    /* JADX INFO: renamed from: e */
    private final Pair m29547e(float f10, float f11, float f12, float f13, b.c cVar) {
        float fMax;
        float fMax2;
        float f14 = f12 - f10;
        float f15 = f13 - f11;
        b.c cVar2 = b.c.CLOSEST_SIDE;
        if (cVar == cVar2) {
            fMax = Math.min(f10, f14);
            fMax2 = Math.min(f11, f15);
        } else {
            fMax = Math.max(f10, f14);
            fMax2 = Math.max(f11, f15);
        }
        if (this.f26671a != d.CIRCLE) {
            return new Pair(Float.valueOf(fMax), Float.valueOf(fMax2));
        }
        float fMin = cVar == cVar2 ? Math.min(fMax, fMax2) : Math.max(fMax, fMax2);
        return new Pair(Float.valueOf(fMin), Float.valueOf(fMin));
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0111  */
    /* JADX WARN: Code duplicated, block: B:36:0x0119  */
    @Override // p405h4.InterfaceC6727r
    /* JADX INFO: renamed from: a */
    public Shader mo29522a(float f10, float f11) {
        float fM21245b;
        float f12;
        float fFloatValue;
        float fFloatValue2;
        int i10;
        RadialGradient radialGradient;
        Integer numM29541a;
        float f13 = f10 / 2.0f;
        float fM21245b2 = f11 / 2.0f;
        if (this.f26673c.m29558d() != null) {
            fM21245b2 = this.f26673c.m29558d().m21244a() == EnumC4875w.PERCENT ? this.f26673c.m29558d().m21245b(f11) : C4878z.f19384a.m21287b(this.f26673c.m29558d().m21245b(f11));
        } else if (this.f26673c.m29555a() != null) {
            fM21245b2 = f11 - (this.f26673c.m29555a().m21244a() == EnumC4875w.PERCENT ? this.f26673c.m29555a().m21245b(f11) : C4878z.f19384a.m21287b(this.f26673c.m29555a().m21245b(f11)));
        }
        float f14 = fM21245b2;
        if (this.f26673c.m29556b() == null) {
            if (this.f26673c.m29557c() != null) {
                fM21245b = f10 - (this.f26673c.m29557c().m21244a() == EnumC4875w.PERCENT ? this.f26673c.m29557c().m21245b(f10) : C4878z.f19384a.m21287b(this.f26673c.m29557c().m21245b(f10)));
            }
            f12 = f13;
            Pair pairM29545c = m29545c(f12, f14, f10, f11);
            fFloatValue = ((Number) pairM29545c.getFirst()).floatValue();
            fFloatValue2 = ((Number) pairM29545c.getSecond()).floatValue();
            List listM29512a = C6724o.f26619a.m29512a(this.f26674d, Math.max(fFloatValue, fFloatValue2));
            int[] iArr = new int[listM29512a.size()];
            float[] fArr = new float[listM29512a.size()];
            i10 = 0;
            for (Object obj : listM29512a) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.m34537w();
                }
                C6732w c6732w = (C6732w) obj;
                numM29541a = c6732w.m29541a();
                if (numM29541a == null && c6732w.m29542b() != null) {
                    iArr[i10] = numM29541a.intValue();
                    fArr[i10] = c6732w.m29542b().floatValue();
                }
                i10 = i11;
            }
            radialGradient = new RadialGradient(f12, f14, Math.max(fFloatValue, 1.0E-5f), iArr, fArr, Shader.TileMode.CLAMP);
            if (this.f26671a == d.CIRCLE && !C4858m.m21177a(fFloatValue, fFloatValue2)) {
                Matrix matrix = new Matrix();
                matrix.setScale(1.0f, fFloatValue2 / fFloatValue, f12, f14);
                radialGradient.setLocalMatrix(matrix);
            }
            return radialGradient;
        }
        fM21245b = this.f26673c.m29556b().m21244a() == EnumC4875w.PERCENT ? this.f26673c.m29556b().m21245b(f10) : C4878z.f19384a.m21287b(this.f26673c.m29556b().m21245b(f10));
        f13 = fM21245b;
        f12 = f13;
        Pair pairM29545c2 = m29545c(f12, f14, f10, f11);
        fFloatValue = ((Number) pairM29545c2.getFirst()).floatValue();
        fFloatValue2 = ((Number) pairM29545c2.getSecond()).floatValue();
        List listM29512a2 = C6724o.f26619a.m29512a(this.f26674d, Math.max(fFloatValue, fFloatValue2));
        int[] iArr2 = new int[listM29512a2.size()];
        float[] fArr2 = new float[listM29512a2.size()];
        i10 = 0;
        while (r0.hasNext()) {
            int i12 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.m34537w();
            }
            C6732w c6732w2 = (C6732w) obj;
            numM29541a = c6732w2.m29541a();
            if (numM29541a == null) {
            }
            i10 = i12;
        }
        radialGradient = new RadialGradient(f12, f14, Math.max(fFloatValue, 1.0E-5f), iArr2, fArr2, Shader.TileMode.CLAMP);
        if (this.f26671a == d.CIRCLE) {
            return radialGradient;
        }
        Matrix matrix2 = new Matrix();
        matrix2.setScale(1.0f, fFloatValue2 / fFloatValue, f12, f14);
        radialGradient.setLocalMatrix(matrix2);
        return radialGradient;
    }
}
