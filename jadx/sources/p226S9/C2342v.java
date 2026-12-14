package p226S9;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.jvm.internal.Intrinsics;
import p214R9.EnumC2203a;
import p238T9.AbstractC2382b;
import p238T9.AbstractC2384d;
import p238T9.AbstractC2393m;
import p238T9.InterfaceC2391k;
import p250U9.C2571E;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: S9.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C2342v extends AbstractC2382b implements InterfaceC2334n, InterfaceC2322b, InterfaceC2391k {

    /* JADX INFO: renamed from: e */
    private static final /* synthetic */ AtomicReferenceFieldUpdater f8045e = AtomicReferenceFieldUpdater.newUpdater(C2342v.class, Object.class, "_state$volatile");
    private volatile /* synthetic */ Object _state$volatile;

    /* JADX INFO: renamed from: d */
    private int f8046d;

    /* JADX INFO: renamed from: S9.v$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f8047a;

        /* JADX INFO: renamed from: b */
        Object f8048b;

        /* JADX INFO: renamed from: c */
        Object f8049c;

        /* JADX INFO: renamed from: d */
        Object f8050d;

        /* JADX INFO: renamed from: e */
        Object f8051e;

        /* JADX INFO: renamed from: f */
        /* synthetic */ Object f8052f;

        /* JADX INFO: renamed from: n */
        int f8054n;

        a(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f8052f = obj;
            this.f8054n |= Integer.MIN_VALUE;
            return C2342v.this.mo9103a(null, this);
        }
    }

    public C2342v(Object obj) {
        this._state$volatile = obj;
    }

    /* JADX INFO: renamed from: p */
    private final boolean m9189p(Object obj, Object obj2) {
        int i10;
        AbstractC2384d[] abstractC2384dArrM9316l;
        synchronized (this) {
            Object obj3 = f8045e.get(this);
            if (obj != null && !Intrinsics.m34617b(obj3, obj)) {
                return false;
            }
            if (Intrinsics.m34617b(obj3, obj2)) {
                return true;
            }
            f8045e.set(this, obj2);
            int i11 = this.f8046d;
            if ((i11 & 1) != 0) {
                this.f8046d = i11 + 2;
                return true;
            }
            int i12 = i11 + 1;
            this.f8046d = i12;
            AbstractC2384d[] abstractC2384dArrM9316l2 = m9316l();
            Unit unit = Unit.f30640a;
            while (true) {
                C2344x[] c2344xArr = (C2344x[]) abstractC2384dArrM9316l2;
                if (c2344xArr != null) {
                    for (C2344x c2344x : c2344xArr) {
                        if (c2344x != null) {
                            c2344x.m9200g();
                        }
                    }
                }
                synchronized (this) {
                    i10 = this.f8046d;
                    if (i10 == i12) {
                        this.f8046d = i12 + 1;
                        return true;
                    }
                    abstractC2384dArrM9316l = m9316l();
                    Unit unit2 = Unit.f30640a;
                }
                abstractC2384dArrM9316l2 = abstractC2384dArrM9316l;
                i12 = i10;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0095 A[Catch: all -> 0x0042, PHI: r2 r6 r7 r9 r10
  0x0095: PHI (r2v7 ??) = (r2v14 ??), (r2v15 ??), (r2v16 ??), (r2v17 ??) binds: [B:31:0x0091, B:47:0x00c9, B:49:0x00db, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x0095: PHI (r6v3 S9.c) = (r6v1 S9.c), (r6v2 S9.c), (r6v2 S9.c), (r6v7 S9.c) binds: [B:31:0x0091, B:47:0x00c9, B:49:0x00db, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x0095: PHI (r7v5 ??) = (r7v3 ??), (r7v10 ??), (r7v11 ??), (r7v12 ??) binds: [B:31:0x0091, B:47:0x00c9, B:49:0x00db, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x0095: PHI (r9v8 java.lang.Object) = (r9v6 java.lang.Object), (r9v7 java.lang.Object), (r9v7 java.lang.Object), (r9v22 java.lang.Object) binds: [B:31:0x0091, B:47:0x00c9, B:49:0x00db, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE]
  0x0095: PHI (r10v5 P9.B0) = (r10v3 P9.B0), (r10v4 P9.B0), (r10v4 P9.B0), (r10v12 P9.B0) binds: [B:31:0x0091, B:47:0x00c9, B:49:0x00db, B:15:0x003e] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:32:0x0095, B:34:0x009f, B:36:0x00a4, B:46:0x00c5, B:48:0x00cb, B:38:0x00aa, B:42:0x00b1, B:22:0x005f), top: B:53:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x009f A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:32:0x0095, B:34:0x009f, B:36:0x00a4, B:46:0x00c5, B:48:0x00cb, B:38:0x00aa, B:42:0x00b1, B:22:0x005f), top: B:53:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a4 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:32:0x0095, B:34:0x009f, B:36:0x00a4, B:46:0x00c5, B:48:0x00cb, B:38:0x00aa, B:42:0x00b1, B:22:0x005f), top: B:53:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x00aa A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:32:0x0095, B:34:0x009f, B:36:0x00a4, B:46:0x00c5, B:48:0x00cb, B:38:0x00aa, B:42:0x00b1, B:22:0x005f), top: B:53:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:40:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:41:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:44:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:45:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:48:0x00cb A[Catch: all -> 0x0042, TRY_LEAVE, TryCatch #0 {all -> 0x0042, blocks: (B:15:0x003e, B:32:0x0095, B:34:0x009f, B:36:0x00a4, B:46:0x00c5, B:48:0x00cb, B:38:0x00aa, B:42:0x00b1, B:22:0x005f), top: B:53:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2, types: [T9.d] */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [S9.x, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v9, types: [S9.x] */
    /* JADX WARN: Type inference failed for: r7v1, types: [T9.b] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:47:0x00c9 -> B:32:0x0095). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:49:0x00db -> B:32:0x0095). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // p226S9.InterfaceC2337q, p226S9.InterfaceC2322b
    /* JADX INFO: renamed from: a */
    public java.lang.Object mo9103a(p226S9.InterfaceC2323c r10, p497o8.InterfaceC8486c r11) {
        /*
            Method dump skipped, instruction units count: 226
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p226S9.C2342v.mo9103a(S9.c, o8.c):java.lang.Object");
    }

    @Override // p226S9.InterfaceC2333m, p226S9.InterfaceC2323c
    /* JADX INFO: renamed from: b */
    public Object mo9105b(Object obj, InterfaceC8486c interfaceC8486c) {
        setValue(obj);
        return Unit.f30640a;
    }

    @Override // p226S9.InterfaceC2334n
    /* JADX INFO: renamed from: c */
    public boolean mo9136c(Object obj, Object obj2) {
        if (obj == null) {
            obj = AbstractC2393m.f8208a;
        }
        if (obj2 == null) {
            obj2 = AbstractC2393m.f8208a;
        }
        return m9189p(obj, obj2);
    }

    @Override // p238T9.InterfaceC2391k
    /* JADX INFO: renamed from: d */
    public InterfaceC2322b mo9137d(CoroutineContext coroutineContext, int i10, EnumC2203a enumC2203a) {
        return AbstractC2343w.m9195d(this, coroutineContext, i10, enumC2203a);
    }

    @Override // p226S9.InterfaceC2334n
    public Object getValue() {
        C2571E c2571e = AbstractC2393m.f8208a;
        Object obj = f8045e.get(this);
        if (obj == c2571e) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p238T9.AbstractC2382b
    /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
    public C2344x mo9175h() {
        return new C2344x();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p238T9.AbstractC2382b
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public C2344x[] mo9176i(int i10) {
        return new C2344x[i10];
    }

    @Override // p226S9.InterfaceC2334n
    public void setValue(Object obj) {
        if (obj == null) {
            obj = AbstractC2393m.f8208a;
        }
        m9189p(null, obj);
    }
}
