package p067F6;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p573u8.AbstractC9154i;

/* JADX INFO: renamed from: F6.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0629l {

    /* JADX INFO: renamed from: b */
    public static final a f2143b = new a(null);

    /* JADX INFO: renamed from: c */
    private static final C0632o f2144c = new C0632o();

    /* JADX INFO: renamed from: a */
    private final String f2145a;

    /* JADX INFO: renamed from: F6.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public C0629l(String category, File filesDirectory) throws IOException {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(filesDirectory, "filesDirectory");
        this.f2145a = filesDirectory.getPath() + "/dev.expo.modules.core.logging." + category;
        m2563i();
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m2559e(C0629l c0629l, String str, Function1 function1, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function1 = new Function1() { // from class: F6.i
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C0629l.m2560f((Error) obj2);
                }
            };
        }
        c0629l.m2568d(str, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final Unit m2560f(Error error) {
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final Unit m2561g(C0629l c0629l, String str, Function1 function1) {
        try {
            if (c0629l.m2564j() != 0) {
                str = "\n" + str;
            }
            c0629l.m2562h(str);
            function1.invoke(null);
        } catch (IOException e10) {
            function1.invoke(new Error(e10));
        } catch (Error e11) {
            function1.invoke(e11);
        }
        return Unit.f30640a;
    }

    /* JADX INFO: renamed from: h */
    private final void m2562h(String str) {
        File file = new File(this.f2145a);
        Charset charsetDefaultCharset = Charset.defaultCharset();
        Intrinsics.checkNotNullExpressionValue(charsetDefaultCharset, "defaultCharset(...)");
        AbstractC9154i.m39328b(file, str, charsetDefaultCharset);
    }

    /* JADX INFO: renamed from: i */
    private final void m2563i() throws IOException {
        File file = new File(this.f2145a);
        if (file.exists() || file.createNewFile()) {
            return;
        }
        throw new IOException("Unable to create file at path " + this.f2145a);
    }

    /* JADX INFO: renamed from: j */
    private final long m2564j() {
        Object objM35233b;
        File file = new File(this.f2145a);
        if (!file.exists()) {
            return 0L;
        }
        try {
            C8208m.a aVar = C8208m.f31136b;
            objM35233b = C8208m.m35233b(Long.valueOf(file.length()));
        } catch (Throwable th) {
            C8208m.a aVar2 = C8208m.f31136b;
            objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
        }
        if (C8208m.m35237f(objM35233b)) {
            objM35233b = 0L;
        }
        return ((Number) objM35233b).longValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final Unit m2565l(C0629l c0629l, Function1 function1, Function1 function2) {
        try {
            List listM2566n = c0629l.m2566n();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listM2566n) {
                if (((Boolean) function1.invoke(obj)).booleanValue()) {
                    arrayList.add(obj);
                }
            }
            c0629l.m2567o(arrayList);
            function2.invoke(null);
        } catch (Throwable th) {
            function2.invoke(new Exception(th));
        }
        return Unit.f30640a;
    }

    /* JADX INFO: renamed from: n */
    private final List m2566n() {
        File file = new File(this.f2145a);
        Charset charsetDefaultCharset = Charset.defaultCharset();
        Intrinsics.checkNotNullExpressionValue(charsetDefaultCharset, "defaultCharset(...)");
        List listG = AbstractC9154i.m39333g(file, charsetDefaultCharset);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listG) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: o */
    private final void m2567o(List list) {
        File file = new File(this.f2145a);
        String strS0 = CollectionsKt.m34297s0(list, "\n", null, null, 0, null, null, 62, null);
        Charset charsetDefaultCharset = Charset.defaultCharset();
        Intrinsics.checkNotNullExpressionValue(charsetDefaultCharset, "defaultCharset(...)");
        AbstractC9154i.m39338l(file, strS0, charsetDefaultCharset);
    }

    /* JADX INFO: renamed from: d */
    public final void m2568d(final String entry, final Function1 completionHandler) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(completionHandler, "completionHandler");
        f2144c.m2573b(new Function0() { // from class: F6.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C0629l.m2561g(this.f2140a, entry, completionHandler);
            }
        });
    }

    /* JADX INFO: renamed from: k */
    public final void m2569k(final Function1 filter, final Function1 completionHandler) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(completionHandler, "completionHandler");
        f2144c.m2573b(new Function0() { // from class: F6.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C0629l.m2565l(this.f2137a, filter, completionHandler);
            }
        });
    }

    /* JADX INFO: renamed from: m */
    public final List m2570m() {
        return 0 == m2564j() ? CollectionsKt.m34527m() : m2566n();
    }
}
