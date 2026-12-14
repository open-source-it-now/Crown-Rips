package p410h9;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p386f9.C6529x;

/* JADX INFO: renamed from: h9.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6774i {

    /* JADX INFO: renamed from: b */
    public static final a f26852b = new a(null);

    /* JADX INFO: renamed from: c */
    private static final C6774i f26853c = new C6774i(CollectionsKt.m34527m());

    /* JADX INFO: renamed from: a */
    private final List f26854a;

    /* JADX INFO: renamed from: h9.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C6774i m29670a(C6529x table) {
            Intrinsics.checkNotNullParameter(table, "table");
            if (table.m28781w() == 0) {
                return m29671b();
            }
            List listM28782x = table.m28782x();
            Intrinsics.checkNotNullExpressionValue(listM28782x, "getRequirementList(...)");
            return new C6774i(listM28782x, null);
        }

        /* JADX INFO: renamed from: b */
        public final C6774i m29671b() {
            return C6774i.f26853c;
        }

        private a() {
        }
    }

    public /* synthetic */ C6774i(List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(list);
    }

    private C6774i(List list) {
        this.f26854a = list;
    }
}
