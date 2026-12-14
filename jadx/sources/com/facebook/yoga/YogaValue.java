package com.facebook.yoga;

import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class YogaValue {

    /* JADX INFO: renamed from: c */
    public static final C5082a f20218c = new C5082a(null);

    /* JADX INFO: renamed from: d */
    public static final YogaValue f20219d;

    /* JADX INFO: renamed from: e */
    public static final YogaValue f20220e;

    /* JADX INFO: renamed from: f */
    public static final YogaValue f20221f;

    /* JADX INFO: renamed from: a */
    public final float f20222a;

    /* JADX INFO: renamed from: b */
    public final EnumC5104u f20223b;

    /* JADX INFO: renamed from: com.facebook.yoga.YogaValue$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C5082a {
        public /* synthetic */ C5082a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final YogaValue m22273a(String str) {
            if (str == null) {
                return null;
            }
            if (Intrinsics.m34617b("undefined", str)) {
                return YogaValue.f20219d;
            }
            if (Intrinsics.m34617b("auto", str)) {
                return YogaValue.f20221f;
            }
            if (!StringsKt.m35021v(str, "%", false, 2, null)) {
                return new YogaValue(Float.parseFloat(str), EnumC5104u.POINT);
            }
            String strSubstring = str.substring(0, str.length() - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return new YogaValue(Float.parseFloat(strSubstring), EnumC5104u.PERCENT);
        }

        private C5082a() {
        }
    }

    /* JADX INFO: renamed from: com.facebook.yoga.YogaValue$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class C5083b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20224a;

        static {
            int[] iArr = new int[EnumC5104u.values().length];
            try {
                iArr[EnumC5104u.UNDEFINED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC5104u.POINT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC5104u.PERCENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC5104u.AUTO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f20224a = iArr;
        }
    }

    static {
        float f10 = C5089f.f20243b;
        f20219d = new YogaValue(f10, EnumC5104u.UNDEFINED);
        f20220e = new YogaValue(0.0f, EnumC5104u.POINT);
        f20221f = new YogaValue(f10, EnumC5104u.AUTO);
    }

    public YogaValue(float f10, EnumC5104u unit) {
        Intrinsics.checkNotNullParameter(unit, "unit");
        this.f20222a = f10;
        this.f20223b = unit;
    }

    public boolean equals(Object obj) {
        if (obj instanceof YogaValue) {
            EnumC5104u enumC5104u = this.f20223b;
            YogaValue yogaValue = (YogaValue) obj;
            if (enumC5104u == yogaValue.f20223b) {
                return enumC5104u == EnumC5104u.UNDEFINED || enumC5104u == EnumC5104u.AUTO || Float.compare(this.f20222a, yogaValue.f20222a) == 0;
            }
        }
        return false;
    }

    public int hashCode() {
        return Float.floatToIntBits(this.f20222a) + this.f20223b.m22304b();
    }

    public String toString() {
        int i10 = C5083b.f20224a[this.f20223b.ordinal()];
        if (i10 == 1) {
            return "undefined";
        }
        if (i10 == 2) {
            return String.valueOf(this.f20222a);
        }
        if (i10 != 3) {
            if (i10 == 4) {
                return "auto";
            }
            throw new IllegalStateException();
        }
        return this.f20222a + "%";
    }
}
