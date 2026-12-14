package p244U3;

import com.facebook.react.bridge.ReadableMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p279X2.C2807b;
import p279X2.C2808c;

/* JADX INFO: renamed from: U3.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2498b extends C2807b {

    /* JADX INFO: renamed from: D */
    public static final a f8784D = new a(null);

    /* JADX INFO: renamed from: B */
    private final ReadableMap f8785B;

    /* JADX INFO: renamed from: C */
    private final EnumC2497a f8786C;

    /* JADX INFO: renamed from: U3.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ C2498b m9629b(a aVar, C2808c c2808c, ReadableMap readableMap, EnumC2497a enumC2497a, int i10, Object obj) {
            if ((i10 & 4) != 0) {
                enumC2497a = EnumC2497a.DEFAULT;
            }
            return aVar.m9630a(c2808c, readableMap, enumC2497a);
        }

        /* JADX INFO: renamed from: a */
        public final C2498b m9630a(C2808c builder, ReadableMap readableMap, EnumC2497a cacheControl) {
            Intrinsics.checkNotNullParameter(builder, "builder");
            Intrinsics.checkNotNullParameter(cacheControl, "cacheControl");
            return new C2498b(builder, readableMap, cacheControl, null);
        }

        private a() {
        }
    }

    public /* synthetic */ C2498b(C2808c c2808c, ReadableMap readableMap, EnumC2497a enumC2497a, DefaultConstructorMarker defaultConstructorMarker) {
        this(c2808c, readableMap, enumC2497a);
    }

    /* JADX INFO: renamed from: A */
    public final EnumC2497a m9627A() {
        return this.f8786C;
    }

    /* JADX INFO: renamed from: B */
    public final ReadableMap m9628B() {
        return this.f8785B;
    }

    private C2498b(C2808c c2808c, ReadableMap readableMap, EnumC2497a enumC2497a) {
        super(c2808c);
        this.f8785B = readableMap;
        this.f8786C = enumC2497a;
    }
}
