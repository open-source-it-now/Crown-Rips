package io.sentry.rrweb;

import io.sentry.ILogger;
import io.sentry.InterfaceC6921B0;
import io.sentry.InterfaceC7478j1;
import io.sentry.InterfaceC7484k1;
import io.sentry.InterfaceC7583r0;
import io.sentry.util.AbstractC7706w;

/* JADX INFO: renamed from: io.sentry.rrweb.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7618d extends AbstractC7616b {

    /* JADX INFO: renamed from: c */
    private b f29693c;

    /* JADX INFO: renamed from: io.sentry.rrweb.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        /* JADX INFO: renamed from: a */
        public boolean m33146a(AbstractC7618d abstractC7618d, String str, InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
            if (!str.equals("source")) {
                return false;
            }
            abstractC7618d.f29693c = (b) AbstractC7706w.m33458c((b) interfaceC7478j1.mo32308d1(iLogger, new b.a()), "");
            return true;
        }
    }

    /* JADX INFO: renamed from: io.sentry.rrweb.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum b implements InterfaceC6921B0 {
        Mutation,
        MouseMove,
        MouseInteraction,
        Scroll,
        ViewportResize,
        Input,
        TouchMove,
        MediaInteraction,
        StyleSheetRule,
        CanvasMutation,
        Font,
        Log,
        Drag,
        StyleDeclaration,
        Selection,
        AdoptedStyleSheet,
        CustomElement;

        /* JADX INFO: renamed from: io.sentry.rrweb.d$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a implements InterfaceC7583r0 {
            @Override // io.sentry.InterfaceC7583r0
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public b mo30240a(InterfaceC7478j1 interfaceC7478j1, ILogger iLogger) {
                return b.values()[interfaceC7478j1.nextInt()];
            }
        }

        @Override // io.sentry.InterfaceC6921B0
        public void serialize(InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
            interfaceC7484k1.mo32386a(ordinal());
        }
    }

    /* JADX INFO: renamed from: io.sentry.rrweb.d$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c {
        /* JADX INFO: renamed from: a */
        public void m33148a(AbstractC7618d abstractC7618d, InterfaceC7484k1 interfaceC7484k1, ILogger iLogger) {
            interfaceC7484k1.mo32397l("source").mo32394i(iLogger, abstractC7618d.f29693c);
        }
    }

    public AbstractC7618d(b bVar) {
        super(EnumC7617c.IncrementalSnapshot);
        this.f29693c = bVar;
    }
}
