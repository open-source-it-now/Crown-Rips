package p288Y;

import java.io.File;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AbstractC8033o;
import kotlin.jvm.internal.Intrinsics;
import p190P9.InterfaceC1956O;
import p240U.C2429j;
import p240U.C2434o;
import p240U.InterfaceC2413E;
import p240U.InterfaceC2428i;
import p252V.C2616b;
import p573u8.AbstractC9154i;

/* JADX INFO: renamed from: Y.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2894e {

    /* JADX INFO: renamed from: a */
    public static final C2894e f10379a = new C2894e();

    /* JADX INFO: renamed from: Y.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8033o implements Function0 {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Function0 f10380a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(Function0 function0) {
            super(0);
            this.f10380a = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final File invoke() {
            File file = (File) this.f10380a.invoke();
            if (Intrinsics.m34617b(AbstractC9154i.m39346t(file), "preferences_pb")) {
                File absoluteFile = file.getAbsoluteFile();
                Intrinsics.checkNotNullExpressionValue(absoluteFile, "file.absoluteFile");
                return absoluteFile;
            }
            throw new IllegalStateException(("File extension for file: " + file + " does not match required extension for Preferences file: preferences_pb").toString());
        }
    }

    private C2894e() {
    }

    /* JADX INFO: renamed from: a */
    public final InterfaceC2428i m11323a(InterfaceC2413E storage, C2616b c2616b, List migrations, InterfaceC1956O scope) {
        Intrinsics.checkNotNullParameter(storage, "storage");
        Intrinsics.checkNotNullParameter(migrations, "migrations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        return new C2893d(C2429j.f8332a.m9393a(storage, c2616b, migrations, scope));
    }

    /* JADX INFO: renamed from: b */
    public final InterfaceC2428i m11324b(C2616b c2616b, List migrations, InterfaceC1956O scope, Function0 produceFile) {
        Intrinsics.checkNotNullParameter(migrations, "migrations");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(produceFile, "produceFile");
        return new C2893d(m11323a(new C2434o(C2897h.f10382a, null, new a(produceFile), 2, null), c2616b, migrations, scope));
    }
}
