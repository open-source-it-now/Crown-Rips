package p440k0;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: k0.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7814a {

    /* JADX INFO: renamed from: a */
    private final Map f30211a = new LinkedHashMap();

    /* JADX INFO: renamed from: k0.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC7814a {

        /* JADX INFO: renamed from: b */
        public static final a f30212b = new a();

        private a() {
        }

        @Override // p440k0.AbstractC7814a
        /* JADX INFO: renamed from: a */
        public Object mo33953a(b key) {
            Intrinsics.checkNotNullParameter(key, "key");
            return null;
        }
    }

    /* JADX INFO: renamed from: k0.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo33953a(b bVar);

    /* JADX INFO: renamed from: b */
    public final Map m33954b() {
        return this.f30211a;
    }
}
