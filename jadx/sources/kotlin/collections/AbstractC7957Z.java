package kotlin.collections;

import java.util.Iterator;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8002k;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.AbstractC8091i;
import kotlin.sequences.AbstractC8092j;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: kotlin.collections.Z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7957Z {

    /* JADX INFO: renamed from: kotlin.collections.Z$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8002k implements Function2 {

        /* JADX INFO: renamed from: b */
        Object f30666b;

        /* JADX INFO: renamed from: c */
        Object f30667c;

        /* JADX INFO: renamed from: d */
        Object f30668d;

        /* JADX INFO: renamed from: e */
        int f30669e;

        /* JADX INFO: renamed from: f */
        int f30670f;

        /* JADX INFO: renamed from: i */
        int f30671i;

        /* JADX INFO: renamed from: n */
        int f30672n;

        /* JADX INFO: renamed from: o */
        private /* synthetic */ Object f30673o;

        /* JADX INFO: renamed from: p */
        final /* synthetic */ int f30674p;

        /* JADX INFO: renamed from: q */
        final /* synthetic */ int f30675q;

        /* JADX INFO: renamed from: r */
        final /* synthetic */ Iterator f30676r;

        /* JADX INFO: renamed from: s */
        final /* synthetic */ boolean f30677s;

        /* JADX INFO: renamed from: t */
        final /* synthetic */ boolean f30678t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(int i10, int i11, Iterator it, boolean z10, boolean z11, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f30674p = i10;
            this.f30675q = i11;
            this.f30676r = it;
            this.f30677s = z10;
            this.f30678t = z11;
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AbstractC8091i abstractC8091i, InterfaceC8486c interfaceC8486c) {
            return ((a) create(abstractC8091i, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            a aVar = new a(this.f30674p, this.f30675q, this.f30676r, this.f30677s, this.f30678t, interfaceC8486c);
            aVar.f30673o = obj;
            return aVar;
        }

        /* JADX WARN: Code duplicated, block: B:23:0x0085  */
        /* JADX WARN: Code duplicated, block: B:33:0x00b9  */
        /* JADX WARN: Code duplicated, block: B:34:0x00bd  */
        /* JADX WARN: Code duplicated, block: B:38:0x00cd  */
        /* JADX WARN: Code duplicated, block: B:66:0x015a  */
        /* JADX WARN: Code duplicated, block: B:68:0x015e  */
        /* JADX WARN: Code duplicated, block: B:69:0x0160  */
        /* JADX WARN: Code duplicated, block: B:74:0x0180  */
        /* JADX WARN: Code duplicated, block: B:76:0x0186  */
        /* JADX WARN: Code duplicated, block: B:88:0x00c7 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:89:0x008e A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:90:0x008b A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:91:0x0099 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:93:0x007f A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:29:0x00b1 -> B:17:0x005f). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:58:0x0143 -> B:60:0x0146). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x0177 -> B:73:0x017a). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:21:0x007f
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final java.lang.Object invokeSuspend(java.lang.Object r14) {
            /*
                Method dump skipped, instruction units count: 422
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.collections.AbstractC7957Z.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: renamed from: a */
    public static final void m34374a(int i10, int i11) {
        String str;
        if (i10 <= 0 || i11 <= 0) {
            if (i10 != i11) {
                str = "Both size " + i10 + " and step " + i11 + " must be greater than zero.";
            } else {
                str = "size " + i10 + " must be greater than zero.";
            }
            throw new IllegalArgumentException(str.toString());
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Iterator m34375b(Iterator iterator, int i10, int i11, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(iterator, "iterator");
        return !iterator.hasNext() ? C7934C.f30643a : AbstractC8092j.m34768a(new a(i10, i11, iterator, z11, z10, null));
    }
}
