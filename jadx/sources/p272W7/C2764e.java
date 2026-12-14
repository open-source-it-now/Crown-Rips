package p272W7;

import java.io.File;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p067F6.C0629l;

/* JADX INFO: renamed from: W7.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2764e {

    /* JADX INFO: renamed from: b */
    public static final a f9829b = new a(null);

    /* JADX INFO: renamed from: a */
    private final C0629l f9830a;

    /* JADX INFO: renamed from: W7.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C2764e(File filesDirectory) {
        Intrinsics.checkNotNullParameter(filesDirectory, "filesDirectory");
        this.f9830a = new C0629l("dev.expo.updates", filesDirectory);
    }

    /* JADX INFO: renamed from: b */
    private final long m10717b(Date date) {
        return Long.max(date.getTime(), new Date().getTime() - 86400000);
    }

    /* JADX INFO: renamed from: d */
    private final boolean m10718d(String str, long j10) {
        Long lM10715b = C2762c.f9818i.m10715b(str);
        return lM10715b != null && lM10715b.longValue() >= j10;
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m10719f(C2764e c2764e, Date date, Function1 function1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            date = new Date(new Date().getTime() - 86400000);
        }
        c2764e.m10722e(date, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final boolean m10720g(C2764e c2764e, long j10, String entryString) {
        Intrinsics.checkNotNullParameter(entryString, "entryString");
        return c2764e.m10718d(entryString, j10);
    }

    /* JADX INFO: renamed from: c */
    public final List m10721c(Date newerThan) {
        Intrinsics.checkNotNullParameter(newerThan, "newerThan");
        long jM10717b = m10717b(newerThan);
        List listM2570m = this.f9830a.m2570m();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listM2570m) {
            if (m10718d((String) obj, jM10717b)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: e */
    public final void m10722e(Date olderThan, Function1 completionHandler) {
        Intrinsics.checkNotNullParameter(olderThan, "olderThan");
        Intrinsics.checkNotNullParameter(completionHandler, "completionHandler");
        final long jM10717b = m10717b(olderThan);
        this.f9830a.m2569k(new Function1() { // from class: W7.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(C2764e.m10720g(this.f9827a, jM10717b, (String) obj));
            }
        }, completionHandler);
    }
}
