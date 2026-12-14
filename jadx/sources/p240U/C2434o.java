package p240U;

import java.io.File;
import java.io.IOException;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: U.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2434o implements InterfaceC2413E {

    /* JADX INFO: renamed from: d */
    public static final b f8492d = new b(null);

    /* JADX INFO: renamed from: e */
    private static final Set f8493e = new LinkedHashSet();

    /* JADX INFO: renamed from: f */
    private static final Object f8494f = new Object();

    /* JADX INFO: renamed from: a */
    private final InterfaceC2409A f8495a;

    /* JADX INFO: renamed from: b */
    private final Function1 f8496b;

    /* JADX INFO: renamed from: c */
    private final Function0 f8497c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: U.o$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC8033o implements Function1 {

        /* JADX INFO: renamed from: a */
        public static final a f8498a = new a();

        a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC2439t invoke(File it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return AbstractC2441v.m9463a(it);
        }
    }

    /* JADX INFO: renamed from: U.o$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Set m9456a() {
            return C2434o.f8493e;
        }

        /* JADX INFO: renamed from: b */
        public final Object m9457b() {
            return C2434o.f8494f;
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: U.o$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class c extends AbstractC8033o implements Function0 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ File f8499a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(File file) {
            super(0);
            this.f8499a = file;
        }

        /* JADX INFO: renamed from: a */
        public final void m9458a() {
            b bVar = C2434o.f8492d;
            Object objM9457b = bVar.m9457b();
            File file = this.f8499a;
            synchronized (objM9457b) {
                bVar.m9456a().remove(file.getAbsolutePath());
                Unit unit = Unit.f30640a;
            }
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m9458a();
            return Unit.f30640a;
        }
    }

    public C2434o(InterfaceC2409A serializer, Function1 coordinatorProducer, Function0 produceFile) {
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(coordinatorProducer, "coordinatorProducer");
        Intrinsics.checkNotNullParameter(produceFile, "produceFile");
        this.f8495a = serializer;
        this.f8496b = coordinatorProducer;
        this.f8497c = produceFile;
    }

    @Override // p240U.InterfaceC2413E
    /* JADX INFO: renamed from: a */
    public InterfaceC2414F mo9367a() throws IOException {
        File file = ((File) this.f8497c.invoke()).getCanonicalFile();
        synchronized (f8494f) {
            String path = file.getAbsolutePath();
            Set set = f8493e;
            if (set.contains(path)) {
                throw new IllegalStateException(("There are multiple DataStores active for the same file: " + path + ". You should either maintain your DataStore as a singleton or confirm that there is no two DataStore's active on the same file (by confirming that the scope is cancelled).").toString());
            }
            Intrinsics.checkNotNullExpressionValue(path, "path");
            set.add(path);
        }
        Intrinsics.checkNotNullExpressionValue(file, "file");
        return new C2435p(file, this.f8495a, (InterfaceC2439t) this.f8496b.invoke(file), new c(file));
    }

    public /* synthetic */ C2434o(InterfaceC2409A interfaceC2409A, Function1 function1, Function0 function0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC2409A, (i10 & 2) != 0 ? a.f8498a : function1, function0);
    }
}
