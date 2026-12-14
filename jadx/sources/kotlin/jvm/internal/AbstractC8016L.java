package kotlin.jvm.internal;

import kotlin.Unit;
import kotlin.reflect.EnumC8077q;
import kotlin.reflect.InterfaceC8076p;
import p462l8.C8206k;

/* JADX INFO: renamed from: kotlin.jvm.internal.L */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8016L implements InterfaceC8076p {

    /* JADX INFO: renamed from: a */
    public static final a f30730a = new a(null);

    /* JADX INFO: renamed from: kotlin.jvm.internal.L$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: kotlin.jvm.internal.L$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final /* synthetic */ class C9622a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f30731a;

            static {
                int[] iArr = new int[EnumC8077q.values().length];
                try {
                    iArr[EnumC8077q.INVARIANT.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC8077q.IN.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC8077q.OUT.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f30731a = iArr;
            }
        }

        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final String m34654a(InterfaceC8076p typeParameter) {
            Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
            StringBuilder sb2 = new StringBuilder();
            int i10 = C9622a.f30731a[typeParameter.mo2703n().ordinal()];
            if (i10 == 1) {
                Unit unit = Unit.f30640a;
            } else if (i10 == 2) {
                sb2.append("in ");
            } else {
                if (i10 != 3) {
                    throw new C8206k();
                }
                sb2.append("out ");
            }
            sb2.append(typeParameter.getName());
            return sb2.toString();
        }

        private a() {
        }
    }
}
