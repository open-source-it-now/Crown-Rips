package p115J6;

import android.content.Context;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import p408h7.AbstractC6740c;
import p408h7.C6741d;
import p408h7.C6742e;
import p421i7.C6845c;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: J6.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\n\u001a\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, m34231d2 = {"LJ6/c;", "Lh7/c;", "<init>", "()V", "Lh7/e;", "e", "()Lh7/e;", "Landroid/content/Context;", "n", "()Landroid/content/Context;", "context", "expo-eas-client_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class C1094c extends AbstractC6740c {

    /* JADX INFO: renamed from: J6.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Function0 {
        public a() {
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return new C1093b(C1094c.this.m4160n()).m4157b().toString();
        }
    }

    /* JADX INFO: renamed from: J6.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Function0 {
        public b() {
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Double.valueOf(C1093b.f3508c.m4158a(new C1093b(C1094c.this.m4160n()).m4157b()));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public final Context m4160n() {
        Context contextM10378z = mo29572a().m10378z();
        if (contextM10378z != null) {
            return contextM10378z;
        }
        throw new IllegalArgumentException("React Application Context is null");
    }

    @Override // p408h7.AbstractC6740c
    /* JADX INFO: renamed from: e */
    public C6742e mo130e() {
        AbstractC9476a.m40298b("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            C6741d c6741d = new C6741d(this);
            c6741d.m29562r("EASClient");
            C6845c c6845c = new C6845c("clientID");
            c6845c.m29932b(new a());
            c6741d.m29951l().put("clientID", c6845c);
            C6845c c6845c2 = new C6845c("deterministicUniformValue");
            c6845c2.m29932b(new b());
            c6741d.m29951l().put("deterministicUniformValue", c6845c2);
            return c6741d.m29564t();
        } finally {
            AbstractC9476a.m40300d();
        }
    }
}
