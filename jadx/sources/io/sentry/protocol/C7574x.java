package io.sentry.protocol;

import io.sentry.AbstractC6964J3;
import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.util.AbstractC7671D;
import io.sentry.util.AbstractC7677J;
import io.sentry.util.C7694p;
import java.util.UUID;

/* JADX INFO: renamed from: io.sentry.protocol.x */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7574x implements InterfaceC6921B0 {

    /* JADX INFO: renamed from: b */
    public static final C7574x f29569b = new C7574x("00000000-0000-0000-0000-000000000000".replace("-", ""));

    /* JADX INFO: renamed from: a */
    private final C7694p f29570a;

    /* JADX INFO: renamed from: io.sentry.protocol.x$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public C7574x mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            return new C7574x(interfaceC7478j1.mo32300I());
        }
    }

    public C7574x() {
        this((UUID) null);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ String m32948a(C7574x c7574x, UUID uuid) {
        c7574x.getClass();
        return c7574x.m32951d(AbstractC7677J.m33358c(uuid));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public String m32951d(String str) {
        return AbstractC7671D.m33343e(str).replace("-", "");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C7574x.class != obj.getClass()) {
            return false;
        }
        return ((String) this.f29570a.m33419a()).equals(((C7574x) obj).f29570a.m33419a());
    }

    public int hashCode() {
        return ((String) this.f29570a.m33419a()).hashCode();
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32388c(toString());
    }

    public String toString() {
        return (String) this.f29570a.m33419a();
    }

    public C7574x(final UUID uuid) {
        if (uuid != null) {
            this.f29570a = new C7694p(new C7694p.a() { // from class: io.sentry.protocol.t
                @Override // io.sentry.util.C7694p.a
                /* JADX INFO: renamed from: a */
                public final Object mo30661a() {
                    return C7574x.m32948a(this.f29564a, uuid);
                }
            });
        } else {
            this.f29570a = new C7694p(new C7694p.a() { // from class: io.sentry.protocol.u
                @Override // io.sentry.util.C7694p.a
                /* JADX INFO: renamed from: a */
                public final Object mo30661a() {
                    return AbstractC6964J3.m30539a();
                }
            });
        }
    }

    public C7574x(String str) {
        final String strM33343e = AbstractC7671D.m33343e(str);
        if (strM33343e.length() != 32 && strM33343e.length() != 36) {
            throw new IllegalArgumentException("String representation of SentryId has either 32 (UUID no dashes) or 36 characters long (completed UUID). Received: " + str);
        }
        if (strM33343e.length() == 36) {
            this.f29570a = new C7694p(new C7694p.a() { // from class: io.sentry.protocol.v
                @Override // io.sentry.util.C7694p.a
                /* JADX INFO: renamed from: a */
                public final Object mo30661a() {
                    return this.f29566a.m32951d(strM33343e);
                }
            });
        } else {
            this.f29570a = new C7694p(new C7694p.a() { // from class: io.sentry.protocol.w
                @Override // io.sentry.util.C7694p.a
                /* JADX INFO: renamed from: a */
                public final Object mo30661a() {
                    return C7574x.m32949b(strM33343e);
                }
            });
        }
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ String m32949b(String str) {
        return str;
    }
}
