package io.sentry;

import java.util.Locale;

/* JADX INFO: renamed from: io.sentry.f3 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC7422f3 implements InterfaceC6921B0 {
    DEBUG,
    INFO,
    WARNING,
    ERROR,
    FATAL;

    /* JADX INFO: renamed from: io.sentry.f3$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements InterfaceC7583r0 {
        @Override // io.sentry.InterfaceC7583r0
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public EnumC7422f3 mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            return EnumC7422f3.valueOf(interfaceC7478j1.mo32300I().toUpperCase(Locale.ROOT));
        }
    }

    @Override // io.sentry.InterfaceC6921B0
    public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
        interfaceC7484k1.mo32388c(name().toLowerCase(Locale.ROOT));
    }
}
