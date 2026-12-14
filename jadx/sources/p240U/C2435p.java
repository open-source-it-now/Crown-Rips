package p240U;

import java.io.File;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7993b;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p298Y9.AbstractC3063g;
import p298Y9.InterfaceC3057a;
import p462l8.AbstractC8196a;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
import p610x8.InterfaceC9350n;

/* JADX INFO: renamed from: U.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2435p implements InterfaceC2414F {

    /* JADX INFO: renamed from: a */
    private final File f8500a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2409A f8501b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC2439t f8502c;

    /* JADX INFO: renamed from: d */
    private final Function0 f8503d;

    /* JADX INFO: renamed from: e */
    private final AtomicBoolean f8504e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC3057a f8505f;

    /* JADX INFO: renamed from: U.p$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f8506a;

        /* JADX INFO: renamed from: b */
        Object f8507b;

        /* JADX INFO: renamed from: c */
        boolean f8508c;

        /* JADX INFO: renamed from: d */
        /* synthetic */ Object f8509d;

        /* JADX INFO: renamed from: f */
        int f8511f;

        a(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f8509d = obj;
            this.f8511f |= Integer.MIN_VALUE;
            return C2435p.this.mo9368a(null, this);
        }
    }

    /* JADX INFO: renamed from: U.p$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f8512a;

        /* JADX INFO: renamed from: b */
        Object f8513b;

        /* JADX INFO: renamed from: c */
        Object f8514c;

        /* JADX INFO: renamed from: d */
        Object f8515d;

        /* JADX INFO: renamed from: e */
        /* synthetic */ Object f8516e;

        /* JADX INFO: renamed from: i */
        int f8518i;

        b(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f8516e = obj;
            this.f8518i |= Integer.MIN_VALUE;
            return C2435p.this.mo9370e(null, this);
        }
    }

    public C2435p(File file, InterfaceC2409A serializer, InterfaceC2439t coordinator, Function0 onClose) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        Intrinsics.checkNotNullParameter(coordinator, "coordinator");
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        this.f8500a = file;
        this.f8501b = serializer;
        this.f8502c = coordinator;
        this.f8503d = onClose;
        this.f8504e = new AtomicBoolean(false);
        this.f8505f = AbstractC3063g.m11855b(false, 1, null);
    }

    /* JADX INFO: renamed from: f */
    private final void m9459f() {
        if (this.f8504e.get()) {
            throw new IllegalStateException("StorageConnection has already been disposed.");
        }
    }

    /* JADX INFO: renamed from: g */
    private final void m9460g(File file) throws IOException {
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile != null) {
            parentFile.mkdirs();
            if (parentFile.isDirectory()) {
                return;
            }
            throw new IOException("Unable to create parent directories of " + file);
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x008f */
    /* JADX WARN: Code duplicated, block: B:28:0x0076 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:29:0x0078  */
    /* JADX WARN: Code duplicated, block: B:55:0x007e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p240U.InterfaceC2414F
    /* JADX INFO: renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public Object mo9368a(InterfaceC9350n interfaceC9350n, InterfaceC8486c interfaceC8486c) throws Throwable {
        a aVar;
        boolean zM11834a;
        Throwable th;
        InterfaceC2422c interfaceC2422c;
        C2435p c2435p;
        boolean z10;
        if (interfaceC8486c instanceof a) {
            aVar = (a) interfaceC8486c;
            int i10 = aVar.f8511f;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f8511f = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC8486c);
            }
        } else {
            aVar = new a(interfaceC8486c);
        }
        Object obj = aVar.f8509d;
        Object objE = AbstractC8638b.m37196e();
        int i11 = aVar.f8511f;
        if (i11 == 0) {
            AbstractC8209n.m35242b(obj);
            m9459f();
            zM11834a = InterfaceC3057a.a.m11834a(this.f8505f, null, 1, null);
            C2433n c2433n = new C2433n(this.f8500a, this.f8501b);
            try {
                Object objM34579a = AbstractC7993b.m34579a(zM11834a);
                aVar.f8506a = this;
                aVar.f8507b = c2433n;
                aVar.f8508c = zM11834a;
                aVar.f8511f = 1;
                Object objMo741k = interfaceC9350n.mo741k(c2433n, objM34579a, aVar);
                if (objMo741k == objE) {
                    return objE;
                }
                c2435p = this;
                z10 = zM11834a;
                obj = objMo741k;
                interfaceC2422c = c2433n;
                interfaceC2422c.close();
                th = null;
                if (th != null) {
                    throw th;
                }
                if (z10) {
                    InterfaceC3057a.a.m11835b(c2435p.f8505f, null, 1, null);
                }
                return obj;
            } catch (Throwable th2) {
                th = th2;
                interfaceC2422c = c2433n;
                interfaceC2422c.close();
                throw th;
            }
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        z10 = aVar.f8508c;
        interfaceC2422c = (InterfaceC2422c) aVar.f8507b;
        c2435p = (C2435p) aVar.f8506a;
        try {
            AbstractC8209n.m35242b(obj);
            try {
                interfaceC2422c.close();
                th = null;
            } catch (Throwable th3) {
                th = th3;
            }
            if (th != null) {
                if (z10) {
                    InterfaceC3057a.a.m11835b(c2435p.f8505f, null, 1, null);
                }
                return obj;
            }
            try {
                throw th;
            } catch (Throwable th4) {
                th = th4;
                zM11834a = z10;
                this = c2435p;
            }
        } catch (Throwable th5) {
            zM11834a = z10;
            this = c2435p;
            th = th5;
            try {
                interfaceC2422c.close();
                throw th;
            } catch (Throwable th6) {
                AbstractC8196a.m35223a(th, th6);
                throw th;
            }
        }
        if (zM11834a) {
            InterfaceC3057a.a.m11835b(this.f8505f, null, 1, null);
        }
        throw th;
    }

    @Override // p240U.InterfaceC2414F
    /* JADX INFO: renamed from: b */
    public InterfaceC2439t mo9369b() {
        return this.f8502c;
    }

    @Override // p240U.InterfaceC2422c
    public void close() {
        this.f8504e.set(true);
        this.f8503d.invoke();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b9 A[Catch: all -> 0x00ee, IOException -> 0x00f1, TRY_ENTER, TryCatch #2 {IOException -> 0x00f1, blocks: (B:34:0x00b9, B:36:0x00bf, B:39:0x00c8, B:40:0x00ed, B:48:0x00fd, B:55:0x010b, B:54:0x0108), top: B:69:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x00fd A[Catch: all -> 0x00ee, IOException -> 0x00f1, TRY_ENTER, TRY_LEAVE, TryCatch #2 {IOException -> 0x00f1, blocks: (B:34:0x00b9, B:36:0x00bf, B:39:0x00c8, B:40:0x00ed, B:48:0x00fd, B:55:0x010b, B:54:0x0108), top: B:69:0x0023 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.File] */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [java.io.File, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v1, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r9v12, types: [java.lang.StringBuilder] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v3, types: [Y9.a] */
    @Override // p240U.InterfaceC2414F
    /* JADX INFO: renamed from: e */
    public Object mo9370e(Function2 function2, InterfaceC8486c interfaceC8486c) throws Throwable {
        b bVar;
        ?? file;
        InterfaceC3057a interfaceC3057a;
        C2436q c2436q;
        Throwable th;
        InterfaceC2422c interfaceC2422c;
        C2435p c2435p;
        InterfaceC3057a interfaceC3057a2;
        ?? r10;
        if (interfaceC8486c instanceof b) {
            bVar = (b) interfaceC8486c;
            int i10 = bVar.f8518i;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                bVar.f8518i = i10 - Integer.MIN_VALUE;
            } else {
                bVar = new b(interfaceC8486c);
            }
        } else {
            bVar = new b(interfaceC8486c);
        }
        ?? r11 = bVar.f8516e;
        Object objE = AbstractC8638b.m37196e();
        int i11 = bVar.f8518i;
        try {
            try {
                try {
                    try {
                        try {
                            if (i11 == 0) {
                                AbstractC8209n.m35242b(r11);
                                m9459f();
                                m9460g(this.f8500a);
                                interfaceC3057a = this.f8505f;
                                bVar.f8512a = this;
                                bVar.f8513b = function2;
                                bVar.f8514c = interfaceC3057a;
                                bVar.f8518i = 1;
                                if (interfaceC3057a.mo11831a(null, bVar) != objE) {
                                }
                                return objE;
                            }
                            if (i11 != 1) {
                                if (i11 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                interfaceC2422c = (InterfaceC2422c) bVar.f8515d;
                                File file2 = (File) bVar.f8514c;
                                interfaceC3057a2 = (InterfaceC3057a) bVar.f8513b;
                                c2435p = (C2435p) bVar.f8512a;
                                try {
                                    AbstractC8209n.m35242b(r11);
                                    r10 = file2;
                                    Unit unit = Unit.f30640a;
                                    try {
                                        interfaceC2422c.close();
                                        th = null;
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    if (th == null) {
                                        throw th;
                                    }
                                    if (r10.exists() && !AbstractC2432m.m9447a(r10, c2435p.f8500a)) {
                                        throw new IOException("Unable to rename " + r10 + " to " + c2435p.f8500a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                    }
                                    Unit unit2 = Unit.f30640a;
                                    interfaceC3057a2.mo11833c(null);
                                    return Unit.f30640a;
                                } catch (Throwable th3) {
                                    th = th3;
                                    try {
                                        interfaceC2422c.close();
                                    } catch (Throwable th4) {
                                        AbstractC8196a.m35223a(th, th4);
                                    }
                                    throw th;
                                }
                            }
                            InterfaceC3057a interfaceC3057a3 = (InterfaceC3057a) bVar.f8514c;
                            function2 = (Function2) bVar.f8513b;
                            C2435p c2435p2 = (C2435p) bVar.f8512a;
                            AbstractC8209n.m35242b(r11);
                            interfaceC3057a = interfaceC3057a3;
                            this = c2435p2;
                            bVar.f8512a = this;
                            bVar.f8513b = interfaceC3057a;
                            bVar.f8514c = file;
                            bVar.f8515d = c2436q;
                            bVar.f8518i = 2;
                            if (function2.invoke(c2436q, bVar) != objE) {
                                c2435p = this;
                                interfaceC3057a2 = interfaceC3057a;
                                r10 = file;
                                interfaceC2422c = c2436q;
                                Unit unit3 = Unit.f30640a;
                                interfaceC2422c.close();
                                th = null;
                                if (th == null) {
                                    throw th;
                                }
                                if (r10.exists()) {
                                    throw new IOException("Unable to rename " + r10 + " to " + c2435p.f8500a + ". This likely means that there are multiple instances of DataStore for this file. Ensure that you are only creating a single instance of datastore for this file.");
                                }
                                Unit unit4 = Unit.f30640a;
                                interfaceC3057a2.mo11833c(null);
                                return Unit.f30640a;
                            }
                            return objE;
                        } catch (Throwable th5) {
                            th = th5;
                            interfaceC2422c = c2436q;
                            interfaceC2422c.close();
                            throw th;
                        }
                        c2436q = new C2436q(file, this.f8501b);
                    } catch (IOException e10) {
                        e = e10;
                        if (file.exists()) {
                            file.delete();
                        }
                        throw e;
                    }
                    file = new File(this.f8500a.getAbsolutePath() + ".tmp");
                } catch (IOException e11) {
                    e = e11;
                    file = function2;
                }
            } catch (Throwable th6) {
                th = th6;
                r11.mo11833c(null);
                throw th;
            }
        } catch (Throwable th7) {
            th = th7;
            r11 = objE;
            r11.mo11833c(null);
            throw th;
        }
    }
}
