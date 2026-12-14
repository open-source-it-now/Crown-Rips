package io.sentry;

import com.google.firebase.messaging.ServiceStarter;
import java.util.Locale;

/* JADX INFO: renamed from: io.sentry.X3 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC7034X3 implements InterfaceC6921B0 {
    OK(0, 399),
    CANCELLED(499),
    INTERNAL_ERROR(ServiceStarter.ERROR_UNKNOWN),
    UNKNOWN(ServiceStarter.ERROR_UNKNOWN),
    UNKNOWN_ERROR(ServiceStarter.ERROR_UNKNOWN),
    INVALID_ARGUMENT(400),
    DEADLINE_EXCEEDED(504),
    NOT_FOUND(404),
    ALREADY_EXISTS(409),
    PERMISSION_DENIED(403),
    RESOURCE_EXHAUSTED(429),
    FAILED_PRECONDITION(400),
    ABORTED(409),
    OUT_OF_RANGE(400),
    UNIMPLEMENTED(501),
    UNAVAILABLE(503),
    DATA_LOSS(ServiceStarter.ERROR_UNKNOWN),
    UNAUTHENTICATED(401);

    private final int maxHttpStatusCode;
    private final int minHttpStatusCode;

    /* JADX INFO: renamed from: io.sentry.X3$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public EnumC7034X3 mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            return EnumC7034X3.valueOf(interfaceC7478j1.mo32300I().toUpperCase(Locale.ROOT));
        }
    }

    EnumC7034X3(int i10) {
        this.minHttpStatusCode = i10;
        this.maxHttpStatusCode = i10;
    }

    public static EnumC7034X3 fromApiNameSafely(String str) {
        if (str == null) {
            return null;
        }
        try {
            return valueOf(str.toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public static EnumC7034X3 fromHttpStatusCode(int i10) {
        for (EnumC7034X3 enumC7034X3 : values()) {
            if (enumC7034X3.matches(i10)) {
                return enumC7034X3;
            }
        }
        return null;
    }

    private boolean matches(int i10) {
        return i10 >= this.minHttpStatusCode && i10 <= this.maxHttpStatusCode;
    }

    public String apiName() {
        return name().toLowerCase(Locale.ROOT);
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32388c(apiName());
    }

    public static EnumC7034X3 fromHttpStatusCode(Integer num, EnumC7034X3 enumC7034X3) {
        EnumC7034X3 enumC7034X3FromHttpStatusCode = num != null ? fromHttpStatusCode(num.intValue()) : enumC7034X3;
        return enumC7034X3FromHttpStatusCode != null ? enumC7034X3FromHttpStatusCode : enumC7034X3;
    }

    EnumC7034X3(int i10, int i11) {
        this.minHttpStatusCode = i10;
        this.maxHttpStatusCode = i11;
    }
}
