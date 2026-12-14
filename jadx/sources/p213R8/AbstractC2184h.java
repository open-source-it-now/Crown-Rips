package p213R8;

import java.lang.annotation.Annotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p336b9.InterfaceC4014b;
import p449k9.C7922f;

/* JADX INFO: renamed from: R8.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2184h implements InterfaceC4014b {

    /* JADX INFO: renamed from: b */
    public static final a f7373b = new a(null);

    /* JADX INFO: renamed from: a */
    private final C7922f f7374a;

    /* JADX INFO: renamed from: R8.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC2184h m8291a(Object value, C7922f c7922f) {
            Intrinsics.checkNotNullParameter(value, "value");
            if (AbstractC2182f.m8283l(value.getClass())) {
                return new C2198v(c7922f, (Enum) value);
            }
            if (value instanceof Annotation) {
                return new C2185i(c7922f, (Annotation) value);
            }
            if (value instanceof Object[]) {
                return new C2188l(c7922f, (Object[]) value);
            }
            return value instanceof Class ? new C2194r(c7922f, (Class) value) : new C2200x(c7922f, value);
        }

        private a() {
        }
    }

    public /* synthetic */ AbstractC2184h(C7922f c7922f, DefaultConstructorMarker defaultConstructorMarker) {
        this(c7922f);
    }

    @Override // p336b9.InterfaceC4014b
    public C7922f getName() {
        return this.f7374a;
    }

    private AbstractC2184h(C7922f c7922f) {
        this.f7374a = c7922f;
    }
}
