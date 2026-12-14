package expo.modules.kotlin.types;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u0000 \u0003*\u0004\b\u0000\u0010\u00012\u00020\u0002:\u0003\u0004\u0005\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m34231d2 = {"Lexpo/modules/kotlin/types/ValueOrUndefined;", "T", "", "a", "c", "b", "Lexpo/modules/kotlin/types/ValueOrUndefined$b;", "Lexpo/modules/kotlin/types/ValueOrUndefined$c;", "expo-modules-core_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public interface ValueOrUndefined<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f23954a;

    /* JADX INFO: renamed from: expo.modules.kotlin.types.ValueOrUndefined$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f23954a = new Companion();

        private Companion() {
        }

        public final Object getUndefined() {
            return C6295b.f23955b;
        }
    }

    /* JADX INFO: renamed from: expo.modules.kotlin.types.ValueOrUndefined$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6295b implements ValueOrUndefined {

        /* JADX INFO: renamed from: b */
        public static final C6295b f23955b = new C6295b();

        private C6295b() {
        }
    }

    /* JADX INFO: renamed from: expo.modules.kotlin.types.ValueOrUndefined$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6296c implements ValueOrUndefined {

        /* JADX INFO: renamed from: b */
        private final Object f23956b;

        public C6296c(Object obj) {
            this.f23956b = obj;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C6296c) && Intrinsics.m34617b(this.f23956b, ((C6296c) obj).f23956b);
        }

        public int hashCode() {
            Object obj = this.f23956b;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        public String toString() {
            return "Value(value=" + this.f23956b + ")";
        }
    }

    static Object getUndefined() {
        return INSTANCE.getUndefined();
    }
}
