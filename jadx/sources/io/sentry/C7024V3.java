package io.sentry;

import io.sentry.util.C7694p;
import java.util.Objects;

/* JADX INFO: renamed from: io.sentry.V3 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7024V3 implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: b */
    public static final C7024V3 f27789b = new C7024V3("00000000-0000-0000-0000-000000000000".replace("-", "").substring(0, 16));

    /* JADX INFO: renamed from: a */
    private final C7694p f27790a;

    /* JADX INFO: renamed from: io.sentry.V3$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7024V3 mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            return new C7024V3(interfaceC7478j1.mo32300I());
        }
    }

    public C7024V3(final String str) {
        Objects.requireNonNull(str, "value is required");
        this.f27790a = new C7694p(new C7694p.a() { // from class: io.sentry.U3
            @Override // io.sentry.util.C7694p.a
            /* JADX INFO: renamed from: a */
            public final Object mo30661a() {
                return C7024V3.m30779a(str);
            }
        });
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7024V3.class != obj.getClass()) {
            return false;
        }
        return ((String) this.f27790a.m33419a()).equals(((C7024V3) obj).f27790a.m33419a());
    }

    public int hashCode() {
        return ((String) this.f27790a.m33419a()).hashCode();
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32388c((String) this.f27790a.m33419a());
    }

    public String toString() {
        return (String) this.f27790a.m33419a();
    }

    public C7024V3() {
        this.f27790a = new C7694p(new C7694p.a() { // from class: io.sentry.T3
            @Override // io.sentry.util.C7694p.a
            /* JADX INFO: renamed from: a */
            public final Object mo30661a() {
                return AbstractC6964J3.m30540b();
            }
        });
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ String m30779a(String str) {
        return str;
    }
}
