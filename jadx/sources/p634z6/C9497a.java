package p634z6;

import expo.modules.interfaces.constants.ConstantsInterface;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.AbstractC7944L;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p370e7.C6187s;
import p408h7.AbstractC6740c;
import p408h7.C6741d;
import p408h7.C6742e;
import p523q7.C8770b;
import p628z0.AbstractC9476a;

/* JADX INFO: renamed from: z6.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34231d2 = {"Lz6/a;", "Lh7/c;", "<init>", "()V", "Lh7/e;", "e", "()Lh7/e;", "expo-constants_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class C9497a extends AbstractC6740c {

    /* JADX INFO: renamed from: z6.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a implements Function0 {
        a() {
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map invoke() {
            Map constants;
            Object obj = C9497a.this.mo29572a().m10347C().m26935a().get(ConstantsInterface.class);
            if (!(obj instanceof ConstantsInterface)) {
                obj = null;
            }
            ConstantsInterface constantsInterface = (ConstantsInterface) obj;
            return (constantsInterface == null || (constants = constantsInterface.getConstants()) == null) ? AbstractC7944L.m34333i() : constants;
        }
    }

    /* JADX INFO: renamed from: z6.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return System.getProperty("http.agent");
        }
    }

    @Override // p408h7.AbstractC6740c
    /* JADX INFO: renamed from: e */
    public C6742e mo130e() {
        AbstractC9476a.m40298b("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            C6741d c6741d = new C6741d(this);
            c6741d.m29562r("ExponentConstants");
            c6741d.m29943c(new a());
            c6741d.m29950k().put("getWebViewUserAgentAsync", new C6187s("getWebViewUserAgentAsync", new C8770b[0], new b()));
            return c6741d.m29564t();
        } finally {
            AbstractC9476a.m40300d();
        }
    }
}
