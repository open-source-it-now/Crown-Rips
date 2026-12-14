package kotlin.sequences;

import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p512p8.AbstractC8638b;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: kotlin.sequences.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C8093k {

    /* JADX INFO: renamed from: kotlin.sequences.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Sequence {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Function2 f30841a;

        public a(Function2 function2) {
            this.f30841a = function2;
        }

        @Override // kotlin.sequences.Sequence
        public Iterator iterator() {
            return C8093k.m34768a(this.f30841a);
        }
    }

    /* JADX INFO: renamed from: a */
    public static Iterator m34768a(Function2 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        C8090h c8090h = new C8090h();
        c8090h.m34766n(AbstractC8638b.m37192a(block, c8090h, c8090h));
        return c8090h;
    }

    /* JADX INFO: renamed from: b */
    public static Sequence m34769b(Function2 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        return new a(block);
    }
}
