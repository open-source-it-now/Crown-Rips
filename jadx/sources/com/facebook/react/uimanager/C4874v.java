package com.facebook.react.uimanager;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p110J1.AbstractC1026a;

/* JADX INFO: renamed from: com.facebook.react.uimanager.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C4874v {

    /* JADX INFO: renamed from: c */
    public static final a f19368c = new a(null);

    /* JADX INFO: renamed from: a */
    private final float f19369a;

    /* JADX INFO: renamed from: b */
    private final EnumC4875w f19370b;

    /* JADX INFO: renamed from: com.facebook.react.uimanager.v$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: com.facebook.react.uimanager.v$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public /* synthetic */ class C9578a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f19371a;

            static {
                int[] iArr = new int[ReadableType.values().length];
                try {
                    iArr[ReadableType.Number.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ReadableType.String.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f19371a = iArr;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ C4874v m21246b(a aVar, Dynamic dynamic, boolean z10, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = false;
            }
            return aVar.m21247a(dynamic, z10);
        }

        /* JADX INFO: renamed from: a */
        public final C4874v m21247a(Dynamic dynamic, boolean z10) {
            Intrinsics.checkNotNullParameter(dynamic, "dynamic");
            int i10 = C9578a.f19371a[dynamic.getType().ordinal()];
            if (i10 == 1) {
                double dAsDouble = dynamic.asDouble();
                if (dAsDouble >= 0.0d || z10) {
                    return new C4874v((float) dAsDouble, EnumC4875w.POINT);
                }
                return null;
            }
            if (i10 != 2) {
                AbstractC1026a.m3944F("ReactNative", "Unsupported type for radius property: " + dynamic.getType());
                return null;
            }
            String strAsString = dynamic.asString();
            if (strAsString == null || !StringsKt.m35021v(strAsString, "%", false, 2, null)) {
                AbstractC1026a.m3944F("ReactNative", "Invalid string value: " + strAsString);
                return null;
            }
            try {
                String strSubstring = strAsString.substring(0, strAsString.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                float f10 = Float.parseFloat(strSubstring);
                if (f10 >= 0.0f || z10) {
                    return new C4874v(f10, EnumC4875w.PERCENT);
                }
                return null;
            } catch (NumberFormatException unused) {
                AbstractC1026a.m3944F("ReactNative", "Invalid percentage format: " + strAsString);
                return null;
            }
        }

        private a() {
        }
    }

    public C4874v(float f10, EnumC4875w type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.f19369a = f10;
        this.f19370b = type;
    }

    /* JADX INFO: renamed from: a */
    public final EnumC4875w m21244a() {
        return this.f19370b;
    }

    /* JADX INFO: renamed from: b */
    public final float m21245b(float f10) {
        return this.f19370b == EnumC4875w.PERCENT ? (this.f19369a / 100) * f10 : this.f19369a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C4874v)) {
            return false;
        }
        C4874v c4874v = (C4874v) obj;
        return Float.compare(this.f19369a, c4874v.f19369a) == 0 && this.f19370b == c4874v.f19370b;
    }

    public int hashCode() {
        return (Float.hashCode(this.f19369a) * 31) + this.f19370b.hashCode();
    }

    public String toString() {
        return "LengthPercentage(value=" + this.f19369a + ", type=" + this.f19370b + ")";
    }
}
