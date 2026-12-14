package p637z9;

import java.io.IOException;
import java.io.InputStream;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p022B9.InterfaceC0205n;
import p105I8.InterfaceC0983c;
import p141L8.InterfaceC1367H;
import p386f9.C6519n;
import p399g9.AbstractC6692c;
import p399g9.C6690a;
import p449k9.C7919c;
import p550s9.AbstractC9005e;
import p624y9.AbstractC9460u;

/* JADX INFO: renamed from: z9.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9508c extends AbstractC9460u implements InterfaceC0983c {

    /* JADX INFO: renamed from: u */
    public static final a f35496u = new a(null);

    /* JADX INFO: renamed from: t */
    private final boolean f35497t;

    /* JADX INFO: renamed from: z9.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C9508c m40378a(C7919c fqName, InterfaceC0205n storageManager, InterfaceC1367H module, InputStream inputStream, boolean z10) throws IOException {
            Intrinsics.checkNotNullParameter(fqName, "fqName");
            Intrinsics.checkNotNullParameter(storageManager, "storageManager");
            Intrinsics.checkNotNullParameter(module, "module");
            Intrinsics.checkNotNullParameter(inputStream, "inputStream");
            Pair pairM29445a = AbstractC6692c.m29445a(inputStream);
            C6519n c6519n = (C6519n) pairM29445a.getFirst();
            C6690a c6690a = (C6690a) pairM29445a.getSecond();
            if (c6519n != null) {
                return new C9508c(fqName, storageManager, module, c6519n, c6690a, z10, null);
            }
            throw new UnsupportedOperationException("Kotlin built-in definition format version is not supported: expected " + C6690a.f26181h + ", actual " + c6690a + ". Please update Kotlin");
        }

        private a() {
        }
    }

    public /* synthetic */ C9508c(C7919c c7919c, InterfaceC0205n interfaceC0205n, InterfaceC1367H interfaceC1367H, C6519n c6519n, C6690a c6690a, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(c7919c, interfaceC0205n, interfaceC1367H, c6519n, c6690a, z10);
    }

    @Override // p177O8.AbstractC1844H, p177O8.AbstractC1873m
    public String toString() {
        return "builtins package fragment for " + mo5180d() + " from " + AbstractC9005e.m38601s(this);
    }

    private C9508c(C7919c c7919c, InterfaceC0205n interfaceC0205n, InterfaceC1367H interfaceC1367H, C6519n c6519n, C6690a c6690a, boolean z10) {
        super(c7919c, interfaceC0205n, interfaceC1367H, c6519n, c6690a, null);
        this.f35497t = z10;
    }
}
