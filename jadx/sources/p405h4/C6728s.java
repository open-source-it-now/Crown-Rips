package p405h4;

import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.uimanager.C4874v;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p462l8.C8206k;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: h4.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6728s implements InterfaceC6727r {

    /* JADX INFO: renamed from: c */
    public static final a f26627c = new a(null);

    /* JADX INFO: renamed from: a */
    private final b f26628a;

    /* JADX INFO: renamed from: b */
    private final List f26629b;

    /* JADX INFO: renamed from: h4.s$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0054  */
        /* JADX INFO: renamed from: a */
        public final InterfaceC6727r m29525a(ReadableMap gradientMap, Context context) {
            b c9608b;
            ArrayList arrayList;
            b.c cVarM29530a;
            Intrinsics.checkNotNullParameter(gradientMap, "gradientMap");
            Intrinsics.checkNotNullParameter(context, "context");
            ReadableMap readableMap = gradientMap.hasKey("direction") ? gradientMap : null;
            if (readableMap == null) {
                c9608b = null;
            } else {
                ReadableMap map = readableMap.getMap("direction");
                if (map == null) {
                    return null;
                }
                String string = map.getString("type");
                if (Intrinsics.m34617b(string, "angle")) {
                    c9608b = new b.a(map.getDouble("value"));
                } else if (!Intrinsics.m34617b(string, "keyword") || (cVarM29530a = b.c.f26632b.m29530a(map.getString("value"))) == null) {
                    c9608b = null;
                } else {
                    c9608b = new b.C9608b(cVarM29530a);
                }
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
                for (int i10 = 0; i10 < size; i10++) {
                    ReadableMap map2 = array.getMap(i10);
                    if (map2 != null) {
                        arrayList.add(new C6723n((!map2.hasKey("color") || map2.isNull("color")) ? null : map2.getType("color") == ReadableType.Map ? ColorPropConverter.getColor(map2.getMap("color"), context) : Integer.valueOf(map2.getInt("color")), C4874v.a.m21246b(C4874v.f19368c, map2.getDynamic("position"), false, 2, null)));
                    }
                }
            } else {
                arrayList = null;
            }
            if (c9608b == null || arrayList == null) {
                return null;
            }
            return new C6728s(c9608b, arrayList);
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: h4.s$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class b {

        /* JADX INFO: renamed from: h4.s$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a extends b {

            /* JADX INFO: renamed from: a */
            private final double f26630a;

            public a(double d10) {
                super(null);
                this.f26630a = d10;
            }

            /* JADX INFO: renamed from: a */
            public final double m29526a() {
                return this.f26630a;
            }
        }

        /* JADX INFO: renamed from: h4.s$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9608b extends b {

            /* JADX INFO: renamed from: a */
            private final c f26631a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C9608b(c keyword) {
                super(null);
                Intrinsics.checkNotNullParameter(keyword, "keyword");
                this.f26631a = keyword;
            }

            /* JADX INFO: renamed from: a */
            public final c m29527a() {
                return this.f26631a;
            }
        }

        /* JADX INFO: renamed from: h4.s$b$c */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public enum c {
            TO_TOP_RIGHT("to top right"),
            TO_BOTTOM_RIGHT("to bottom right"),
            TO_TOP_LEFT("to top left"),
            TO_BOTTOM_LEFT("to bottom left");


            /* JADX INFO: renamed from: a */
            private final String f26639a;

            /* JADX INFO: renamed from: n */
            private static final /* synthetic */ EnumEntries f26638n = AbstractC8800a.m37687a(m29528a());

            /* JADX INFO: renamed from: b */
            public static final a f26632b = new a(null);

            /* JADX INFO: renamed from: h4.s$b$c$a */
            /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
            public static final class a {
                public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                    this();
                }

                /* JADX INFO: renamed from: a */
                public final c m29530a(String str) {
                    for (c cVar : c.values()) {
                        if (Intrinsics.m34617b(cVar.m29529b(), str)) {
                            return cVar;
                        }
                    }
                    return null;
                }

                private a() {
                }
            }

            c(String str) {
                this.f26639a = str;
            }

            /* JADX INFO: renamed from: b */
            public final String m29529b() {
                return this.f26639a;
            }
        }

        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: h4.s$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f26640a;

        static {
            int[] iArr = new int[b.c.values().length];
            try {
                iArr[b.c.TO_TOP_RIGHT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b.c.TO_BOTTOM_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b.c.TO_TOP_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[b.c.TO_BOTTOM_LEFT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f26640a = iArr;
        }
    }

    public C6728s(b direction, List colorStops) {
        Intrinsics.checkNotNullParameter(direction, "direction");
        Intrinsics.checkNotNullParameter(colorStops, "colorStops");
        this.f26628a = direction;
        this.f26629b = colorStops;
    }

    /* JADX INFO: renamed from: b */
    private final Pair m29523b(double d10, float f10, float f11) {
        float[] fArr;
        double d11 = 360;
        double d12 = d10 % d11;
        if (d12 < 0.0d) {
            d12 += d11;
        }
        if (d12 == 0.0d) {
            return new Pair(new float[]{0.0f, f10}, new float[]{0.0f, 0.0f});
        }
        if (d12 == 90.0d) {
            return new Pair(new float[]{0.0f, 0.0f}, new float[]{f11, 0.0f});
        }
        if (d12 == 180.0d) {
            return new Pair(new float[]{0.0f, 0.0f}, new float[]{0.0f, f10});
        }
        if (d12 == 270.0d) {
            return new Pair(new float[]{f11, 0.0f}, new float[]{0.0f, 0.0f});
        }
        float fTan = (float) Math.tan(Math.toRadians(((double) 90) - d12));
        float f12 = (-1) / fTan;
        float f13 = 2;
        float f14 = f10 / f13;
        float f15 = f11 / f13;
        if (d12 < 90.0d) {
            fArr = new float[]{f15, f14};
        } else if (d12 < 180.0d) {
            fArr = new float[]{f15, -f14};
        } else {
            fArr = d12 < 270.0d ? new float[]{-f15, -f14} : new float[]{-f15, f14};
        }
        float f16 = fArr[1] - (fArr[0] * f12);
        float f17 = f16 / (fTan - f12);
        float f18 = (f12 * f17) + f16;
        return new Pair(new float[]{f15 - f17, f14 + f18}, new float[]{f15 + f17, f14 - f18});
    }

    /* JADX INFO: renamed from: c */
    private final double m29524c(b.c cVar, double d10, double d11) {
        double degrees;
        double d12;
        int i10;
        int i11 = c.f26640a[cVar.ordinal()];
        if (i11 == 1) {
            return ((double) 90) - Math.toDegrees(Math.atan(d10 / d11));
        }
        if (i11 != 2) {
            if (i11 == 3) {
                degrees = Math.toDegrees(Math.atan(d10 / d11));
                i10 = 270;
            } else {
                if (i11 != 4) {
                    throw new C8206k();
                }
                degrees = Math.toDegrees(Math.atan(d11 / d10));
                i10 = 180;
            }
            d12 = i10;
        } else {
            degrees = Math.toDegrees(Math.atan(d10 / d11));
            d12 = 90;
        }
        return degrees + d12;
    }

    @Override // p405h4.InterfaceC6727r
    /* JADX INFO: renamed from: a */
    public Shader mo29522a(float f10, float f11) {
        C6728s c6728s;
        double dM29524c;
        b bVar = this.f26628a;
        if (bVar instanceof b.a) {
            dM29524c = ((b.a) bVar).m29526a();
            c6728s = this;
        } else {
            if (!(bVar instanceof b.C9608b)) {
                throw new C8206k();
            }
            c6728s = this;
            dM29524c = c6728s.m29524c(((b.C9608b) bVar).m29527a(), f10, f11);
        }
        Pair pairM29523b = c6728s.m29523b(dM29524c, f11, f10);
        float[] fArr = (float[]) pairM29523b.getFirst();
        float[] fArr2 = (float[]) pairM29523b.getSecond();
        float f12 = fArr2[0] - fArr[0];
        float f13 = fArr2[1] - fArr[1];
        List listM29512a = C6724o.f26619a.m29512a(c6728s.f26629b, (float) Math.sqrt((f12 * f12) + (f13 * f13)));
        int[] iArr = new int[listM29512a.size()];
        float[] fArr3 = new float[listM29512a.size()];
        int i10 = 0;
        for (Object obj : listM29512a) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.m34537w();
            }
            C6732w c6732w = (C6732w) obj;
            Integer numM29541a = c6732w.m29541a();
            if (numM29541a != null && c6732w.m29542b() != null) {
                iArr[i10] = numM29541a.intValue();
                fArr3[i10] = c6732w.m29542b().floatValue();
            }
            i10 = i11;
        }
        return new LinearGradient(fArr[0], fArr[1], fArr2[0], fArr2[1], iArr, fArr3, Shader.TileMode.CLAMP);
    }
}
