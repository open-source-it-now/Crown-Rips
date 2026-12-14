package p405h4;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableType;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h4.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6714e {

    /* JADX INFO: renamed from: a */
    public static final a f26562a = new a(null);

    /* JADX INFO: renamed from: h4.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: h4.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public /* synthetic */ class C9605a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f26563a;

            static {
                int[] iArr = new int[ReadableType.values().length];
                try {
                    iArr[ReadableType.Map.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f26563a = iArr;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC6714e m29478a(Dynamic dynamic) {
            ReadableMap readableMapAsMap;
            C6715f c6715fM29482a;
            if (dynamic == null) {
                return null;
            }
            if (C9605a.f26563a[dynamic.getType().ordinal()] != 1 || (readableMapAsMap = dynamic.asMap()) == null || (c6715fM29482a = C6715f.f26565c.m29482a(readableMapAsMap)) == null) {
                return null;
            }
            return new b(c6715fM29482a);
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: h4.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC6714e {

        /* JADX INFO: renamed from: b */
        private final C6715f f26564b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C6715f lengthPercentage) {
            super(null);
            Intrinsics.checkNotNullParameter(lengthPercentage, "lengthPercentage");
            this.f26564b = lengthPercentage;
        }

        /* JADX INFO: renamed from: a */
        public final C6715f m29479a() {
            return this.f26564b;
        }
    }

    public /* synthetic */ AbstractC6714e(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private AbstractC6714e() {
    }
}
