package p405h4;

import android.content.Context;
import com.facebook.react.bridge.ColorPropConverter;
import com.facebook.react.bridge.JSApplicationCausedNativeException;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h4.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6721l {

    /* JADX INFO: renamed from: g */
    public static final a f26605g = new a(null);

    /* JADX INFO: renamed from: a */
    private final float f26606a;

    /* JADX INFO: renamed from: b */
    private final float f26607b;

    /* JADX INFO: renamed from: c */
    private final Integer f26608c;

    /* JADX INFO: renamed from: d */
    private final Float f26609d;

    /* JADX INFO: renamed from: e */
    private final Float f26610e;

    /* JADX INFO: renamed from: f */
    private final Boolean f26611f;

    /* JADX INFO: renamed from: h4.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: h4.l$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public /* synthetic */ class C9607a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f26612a;

            static {
                int[] iArr = new int[ReadableType.values().length];
                try {
                    iArr[ReadableType.Number.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ReadableType.Map.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f26612a = iArr;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C6721l m29503a(ReadableMap readableMap, Context context) {
            Integer num;
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(context, "context");
            if (readableMap == null || !readableMap.hasKey("offsetX") || !readableMap.hasKey("offsetY")) {
                return null;
            }
            float f10 = (float) readableMap.getDouble("offsetX");
            float f11 = (float) readableMap.getDouble("offsetY");
            if (readableMap.hasKey("color")) {
                ReadableType type = readableMap.getType("color");
                int i10 = C9607a.f26612a[type.ordinal()];
                if (i10 == 1) {
                    numValueOf = Integer.valueOf(readableMap.getInt("color"));
                } else {
                    if (i10 != 2) {
                        throw new JSApplicationCausedNativeException("Unsupported color type " + type);
                    }
                    numValueOf = ColorPropConverter.getColor(readableMap.getMap("color"), context);
                }
                num = numValueOf;
            } else {
                num = null;
            }
            return new C6721l(f10, f11, num, readableMap.hasKey("blurRadius") ? Float.valueOf((float) readableMap.getDouble("blurRadius")) : null, readableMap.hasKey("spreadDistance") ? Float.valueOf((float) readableMap.getDouble("spreadDistance")) : null, readableMap.hasKey("inset") ? Boolean.valueOf(readableMap.getBoolean("inset")) : null);
        }

        private a() {
        }
    }

    public C6721l(float f10, float f11, Integer num, Float f12, Float f13, Boolean bool) {
        this.f26606a = f10;
        this.f26607b = f11;
        this.f26608c = num;
        this.f26609d = f12;
        this.f26610e = f13;
        this.f26611f = bool;
    }

    /* JADX INFO: renamed from: a */
    public final Float m29497a() {
        return this.f26609d;
    }

    /* JADX INFO: renamed from: b */
    public final Integer m29498b() {
        return this.f26608c;
    }

    /* JADX INFO: renamed from: c */
    public final Boolean m29499c() {
        return this.f26611f;
    }

    /* JADX INFO: renamed from: d */
    public final float m29500d() {
        return this.f26606a;
    }

    /* JADX INFO: renamed from: e */
    public final float m29501e() {
        return this.f26607b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C6721l)) {
            return false;
        }
        C6721l c6721l = (C6721l) obj;
        return Float.compare(this.f26606a, c6721l.f26606a) == 0 && Float.compare(this.f26607b, c6721l.f26607b) == 0 && Intrinsics.m34617b(this.f26608c, c6721l.f26608c) && Intrinsics.m34617b(this.f26609d, c6721l.f26609d) && Intrinsics.m34617b(this.f26610e, c6721l.f26610e) && Intrinsics.m34617b(this.f26611f, c6721l.f26611f);
    }

    /* JADX INFO: renamed from: f */
    public final Float m29502f() {
        return this.f26610e;
    }

    public int hashCode() {
        int iHashCode = ((Float.hashCode(this.f26606a) * 31) + Float.hashCode(this.f26607b)) * 31;
        Integer num = this.f26608c;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Float f10 = this.f26609d;
        int iHashCode3 = (iHashCode2 + (f10 == null ? 0 : f10.hashCode())) * 31;
        Float f11 = this.f26610e;
        int iHashCode4 = (iHashCode3 + (f11 == null ? 0 : f11.hashCode())) * 31;
        Boolean bool = this.f26611f;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "BoxShadow(offsetX=" + this.f26606a + ", offsetY=" + this.f26607b + ", color=" + this.f26608c + ", blurRadius=" + this.f26609d + ", spreadDistance=" + this.f26610e + ", inset=" + this.f26611f + ")";
    }
}
