package kotlin.random;

import java.util.Random;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.random.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8046b extends AbstractC8045a {

    /* JADX INFO: renamed from: c */
    private final a f30756c = new a();

    /* JADX INFO: renamed from: kotlin.random.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends ThreadLocal {
        a() {
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Random initialValue() {
            return new Random();
        }
    }

    @Override // kotlin.random.AbstractC8045a
    /* JADX INFO: renamed from: g */
    public Random mo756g() {
        Object obj = this.f30756c.get();
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (Random) obj;
    }
}
