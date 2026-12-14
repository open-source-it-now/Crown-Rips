package p240U;

import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
import p573u8.AbstractC9148c;

/* JADX INFO: renamed from: U.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C2436q extends C2433n implements InterfaceC2419K {

    /* JADX INFO: renamed from: U.q$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f8519a;

        /* JADX INFO: renamed from: b */
        Object f8520b;

        /* JADX INFO: renamed from: c */
        /* synthetic */ Object f8521c;

        /* JADX INFO: renamed from: e */
        int f8523e;

        a(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f8521c = obj;
            this.f8523e |= Integer.MIN_VALUE;
            return C2436q.this.mo9374d(null, this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2436q(File file, InterfaceC2409A serializer) {
        super(file, serializer);
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // p240U.InterfaceC2419K
    /* JADX INFO: renamed from: d */
    public Object mo9374d(Object obj, InterfaceC8486c interfaceC8486c) throws IOException {
        a aVar;
        Closeable closeable;
        FileOutputStream fileOutputStream;
        if (interfaceC8486c instanceof a) {
            aVar = (a) interfaceC8486c;
            int i10 = aVar.f8523e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                aVar.f8523e = i10 - Integer.MIN_VALUE;
            } else {
                aVar = new a(interfaceC8486c);
            }
        } else {
            aVar = new a(interfaceC8486c);
        }
        Object obj2 = aVar.f8521c;
        Object objE = AbstractC8638b.m37196e();
        int i11 = aVar.f8523e;
        if (i11 == 0) {
            AbstractC8209n.m35242b(obj2);
            m9450f();
            FileOutputStream fileOutputStream2 = new FileOutputStream(m9451g());
            try {
                InterfaceC2409A interfaceC2409AM9452h = m9452h();
                C2417I c2417i = new C2417I(fileOutputStream2);
                aVar.f8519a = fileOutputStream2;
                aVar.f8520b = fileOutputStream2;
                aVar.f8523e = 1;
                if (interfaceC2409AM9452h.mo9352b(obj, c2417i, aVar) == objE) {
                    return objE;
                }
                fileOutputStream = fileOutputStream2;
                closeable = fileOutputStream;
            } catch (Throwable th) {
                th = th;
                closeable = fileOutputStream2;
                throw th;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            fileOutputStream = (FileOutputStream) aVar.f8520b;
            closeable = (Closeable) aVar.f8519a;
            try {
                AbstractC8209n.m35242b(obj2);
            } catch (Throwable th2) {
                th = th2;
                try {
                    throw th;
                } catch (Throwable th3) {
                    AbstractC9148c.m39313a(closeable, th);
                    throw th3;
                }
            }
        }
        fileOutputStream.getFD().sync();
        Unit unit = Unit.f30640a;
        AbstractC9148c.m39313a(closeable, null);
        return Unit.f30640a;
    }
}
