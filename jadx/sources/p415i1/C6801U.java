package p415i1;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p430j3.C7754a;

/* JADX INFO: renamed from: i1.U */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6801U implements Serializable {

    /* JADX INFO: renamed from: b */
    public static final a f26995b = new a(null);
    private static final long serialVersionUID = 20160629001L;

    /* JADX INFO: renamed from: a */
    private final HashMap f26996a;

    /* JADX INFO: renamed from: i1.U$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: i1.U$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Serializable {

        /* JADX INFO: renamed from: b */
        public static final a f26997b = new a(null);
        private static final long serialVersionUID = 20160629001L;

        /* JADX INFO: renamed from: a */
        private final HashMap f26998a;

        /* JADX INFO: renamed from: i1.U$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private a() {
            }
        }

        public b(HashMap proxyEvents) {
            Intrinsics.checkNotNullParameter(proxyEvents, "proxyEvents");
            this.f26998a = proxyEvents;
        }

        private final Object readResolve() {
            return new C6801U(this.f26998a);
        }
    }

    public C6801U() {
        this.f26996a = new HashMap();
    }

    private final Object writeReplace() {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            return new b(this.f26996a);
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: a */
    public final void m29745a(C6806a accessTokenAppIdPair, List appEvents) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(accessTokenAppIdPair, "accessTokenAppIdPair");
            Intrinsics.checkNotNullParameter(appEvents, "appEvents");
            if (!this.f26996a.containsKey(accessTokenAppIdPair)) {
                this.f26996a.put(accessTokenAppIdPair, CollectionsKt.m34268W0(appEvents));
                return;
            }
            List list = (List) this.f26996a.get(accessTokenAppIdPair);
            if (list != null) {
                list.addAll(appEvents);
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: b */
    public final Set m29746b() {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            Set setEntrySet = this.f26996a.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "events.entries");
            return setEntrySet;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    public C6801U(HashMap appEventMap) {
        Intrinsics.checkNotNullParameter(appEventMap, "appEventMap");
        HashMap map = new HashMap();
        this.f26996a = map;
        map.putAll(appEventMap);
    }
}
