package p421i7;

import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p462l8.C8206k;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: i7.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6846d {

    /* JADX INFO: renamed from: a */
    private final d f27111a;

    /* JADX INFO: renamed from: b */
    private final b f27112b;

    /* JADX INFO: renamed from: c */
    private final Function0 f27113c;

    /* JADX INFO: renamed from: i7.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends b {

        /* JADX INFO: renamed from: a */
        public static final a f27114a = new a();

        private a() {
            super(null);
        }

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof a);
        }

        public int hashCode() {
            return 728698842;
        }

        public String toString() {
            return "AllEventsFilter";
        }
    }

    /* JADX INFO: renamed from: i7.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: i7.d$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c extends b {

        /* JADX INFO: renamed from: a */
        private final String f27115a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String event) {
            super(null);
            Intrinsics.checkNotNullParameter(event, "event");
            this.f27115a = event;
        }

        /* JADX INFO: renamed from: a */
        public final String m29935a() {
            return this.f27115a;
        }
    }

    /* JADX INFO: renamed from: i7.d$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum d {
        StartObserving("startObserving"),
        StopObserving("stopObserving");


        /* JADX INFO: renamed from: e */
        private static final /* synthetic */ EnumEntries f27119e = AbstractC8800a.m37687a(m29936a());

        /* JADX INFO: renamed from: a */
        private final String f27120a;

        d(String str) {
            this.f27120a = str;
        }

        /* JADX INFO: renamed from: b */
        public static EnumEntries m29937b() {
            return f27119e;
        }

        /* JADX INFO: renamed from: c */
        public final String m29938c() {
            return this.f27120a;
        }
    }

    public C6846d(d type, b filer, Function0 body) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(filer, "filer");
        Intrinsics.checkNotNullParameter(body, "body");
        this.f27111a = type;
        this.f27112b = filer;
        this.f27113c = body;
    }

    /* JADX INFO: renamed from: a */
    public final void m29933a(d eventType, String eventName) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (eventType == this.f27111a && m29934b(eventName)) {
            this.f27113c.invoke();
        }
    }

    /* JADX INFO: renamed from: b */
    public final boolean m29934b(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        b bVar = this.f27112b;
        if (bVar instanceof a) {
            return true;
        }
        if (bVar instanceof c) {
            return Intrinsics.m34617b(((c) bVar).m29935a(), eventName);
        }
        throw new C8206k();
    }
}
