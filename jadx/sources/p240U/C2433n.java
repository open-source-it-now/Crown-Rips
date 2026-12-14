package p240U;

import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
import p573u8.AbstractC9148c;

/* JADX INFO: renamed from: U.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2433n implements InterfaceC2444y {

    /* JADX INFO: renamed from: a */
    private final File f8484a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2409A f8485b;

    /* JADX INFO: renamed from: c */
    private final AtomicBoolean f8486c;

    /* JADX INFO: renamed from: U.n$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f8487a;

        /* JADX INFO: renamed from: b */
        Object f8488b;

        /* JADX INFO: renamed from: c */
        /* synthetic */ Object f8489c;

        /* JADX INFO: renamed from: e */
        int f8491e;

        a(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f8489c = obj;
            this.f8491e |= Integer.MIN_VALUE;
            return C2433n.m9448i(C2433n.this, this);
        }
    }

    public C2433n(File file, InterfaceC2409A serializer) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        this.f8484a = file;
        this.f8485b = serializer;
        this.f8486c = new AtomicBoolean(false);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [int] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11, types: [U.n] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r7v0, types: [U.n, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [U.n] */
    /* JADX INFO: renamed from: i */
    static /* synthetic */ Object m9448i(C2433n c2433n, InterfaceC8486c interfaceC8486c) throws IOException {
        a aVar;
        Throwable th;
        Closeable closeable;
        Closeable closeable2;
        Throwable th2;
        if (interfaceC8486c instanceof a) {
            aVar = (a) interfaceC8486c;
            int i10 = aVar.f8491e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f8491e = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC8486c);
            }
        } else {
            aVar = new a(interfaceC8486c);
        }
        Object obj = aVar.f8489c;
        Object objE = AbstractC8638b.m37196e();
        ?? r10 = aVar.f8491e;
        try {
            if (r10 != 0) {
                if (r10 == 1) {
                    closeable2 = (Closeable) aVar.f8488b;
                    r10 = (C2433n) aVar.f8487a;
                    try {
                        AbstractC8209n.m35242b(obj);
                        AbstractC9148c.m39313a(closeable2, null);
                        return obj;
                    } catch (Throwable th3) {
                        th2 = th3;
                        try {
                            throw th2;
                        } catch (Throwable th4) {
                            AbstractC9148c.m39313a(closeable2, th2);
                            throw th4;
                        }
                    }
                }
                if (r10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                closeable = (Closeable) aVar.f8487a;
                try {
                    AbstractC8209n.m35242b(obj);
                    AbstractC9148c.m39313a(closeable, null);
                    return obj;
                } catch (Throwable th5) {
                    th = th5;
                    try {
                        throw th;
                    } catch (Throwable th6) {
                        AbstractC9148c.m39313a(closeable, th);
                        throw th6;
                    }
                }
            }
            AbstractC8209n.m35242b(obj);
            c2433n.m9450f();
            try {
                FileInputStream fileInputStream = new FileInputStream(((C2433n) c2433n).f8484a);
                try {
                    InterfaceC2409A interfaceC2409A = ((C2433n) c2433n).f8485b;
                    aVar.f8487a = c2433n;
                    aVar.f8488b = fileInputStream;
                    aVar.f8491e = 1;
                    Object objMo9353c = interfaceC2409A.mo9353c(fileInputStream, aVar);
                    if (objMo9353c != objE) {
                        closeable2 = fileInputStream;
                        obj = objMo9353c;
                        AbstractC9148c.m39313a(closeable2, null);
                        return obj;
                    }
                } catch (Throwable th7) {
                    r10 = c2433n;
                    closeable2 = fileInputStream;
                    th2 = th7;
                    throw th2;
                }
            } catch (FileNotFoundException unused) {
                if (!((C2433n) c2433n).f8484a.exists()) {
                    return ((C2433n) c2433n).f8485b.mo9351a();
                }
                FileInputStream fileInputStream2 = new FileInputStream(((C2433n) c2433n).f8484a);
                try {
                    InterfaceC2409A interfaceC2409A2 = ((C2433n) c2433n).f8485b;
                    aVar.f8487a = fileInputStream2;
                    aVar.f8488b = null;
                    aVar.f8491e = 2;
                    Object objMo9353c2 = interfaceC2409A2.mo9353c(fileInputStream2, aVar);
                    if (objMo9353c2 != objE) {
                        obj = objMo9353c2;
                        closeable = fileInputStream2;
                        AbstractC9148c.m39313a(closeable, null);
                        return obj;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    closeable = fileInputStream2;
                    throw th;
                }
            }
            return objE;
        } catch (FileNotFoundException unused2) {
            c2433n = r10;
        }
    }

    @Override // p240U.InterfaceC2444y
    /* JADX INFO: renamed from: c */
    public Object mo9449c(InterfaceC8486c interfaceC8486c) {
        return m9448i(this, interfaceC8486c);
    }

    @Override // p240U.InterfaceC2422c
    public void close() {
        this.f8486c.set(true);
    }

    /* JADX INFO: renamed from: f */
    protected final void m9450f() {
        if (this.f8486c.get()) {
            throw new IllegalStateException("This scope has already been closed.");
        }
    }

    /* JADX INFO: renamed from: g */
    protected final File m9451g() {
        return this.f8484a;
    }

    /* JADX INFO: renamed from: h */
    protected final InterfaceC2409A m9452h() {
        return this.f8485b;
    }
}
