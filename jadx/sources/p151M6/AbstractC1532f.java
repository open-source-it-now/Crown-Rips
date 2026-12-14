package p151M6;

import android.os.ParcelFileDescriptor;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.channels.FileChannel;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC8029k;
import kotlin.jvm.internal.Intrinsics;
import p175O6.InterfaceC1820g;
import p190P9.AbstractC1958P;
import p190P9.InterfaceC1956O;
import p298Y9.AbstractC3068l;
import p298Y9.InterfaceC3064h;
import p357d7.C6025f;
import p357d7.C6026g;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
import p573u8.AbstractC9147b;
import p573u8.AbstractC9148c;

/* JADX INFO: renamed from: M6.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1532f {

    /* JADX INFO: renamed from: M6.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class a extends AbstractC8029k implements Function2 {

        /* JADX INFO: renamed from: a */
        public static final a f5094a = new a();

        a() {
            super(2, AbstractC1532f.class, "copyFileWithChannelFallback", "copyFileWithChannelFallback(Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;Lexpo/modules/filesystem/unifiedfile/UnifiedFileInterface;)V", 1);
        }

        /* JADX INFO: renamed from: b */
        public final void m5815b(InterfaceC1820g p10, InterfaceC1820g p11) throws IOException {
            Intrinsics.checkNotNullParameter(p10, "p0");
            Intrinsics.checkNotNullParameter(p11, "p1");
            AbstractC1532f.m5814f(p10, p11);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) throws IOException {
            m5815b((InterfaceC1820g) obj, (InterfaceC1820g) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: M6.f$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends AbstractC8004m implements Function2 {

        /* JADX INFO: renamed from: a */
        int f5095a;

        /* JADX INFO: renamed from: b */
        private /* synthetic */ Object f5096b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ InterfaceC1820g f5097c;

        /* JADX INFO: renamed from: d */
        final /* synthetic */ InterfaceC1820g f5098d;

        /* JADX INFO: renamed from: e */
        final /* synthetic */ int f5099e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ Function2 f5100f;

        /* JADX INFO: renamed from: M6.f$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class a extends AbstractC7995d {

            /* JADX INFO: renamed from: a */
            Object f5101a;

            /* JADX INFO: renamed from: b */
            Object f5102b;

            /* JADX INFO: renamed from: c */
            Object f5103c;

            /* JADX INFO: renamed from: d */
            Object f5104d;

            /* JADX INFO: renamed from: e */
            Object f5105e;

            /* JADX INFO: renamed from: f */
            Object f5106f;

            /* JADX INFO: renamed from: i */
            Object f5107i;

            /* JADX INFO: renamed from: n */
            /* synthetic */ Object f5108n;

            /* JADX INFO: renamed from: o */
            int f5109o;

            a(InterfaceC8486c interfaceC8486c) {
                super(interfaceC8486c);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                this.f5108n = obj;
                this.f5109o |= Integer.MIN_VALUE;
                return b.m5817j(null, null, null, null, null, this);
            }
        }

        /* JADX INFO: renamed from: M6.f$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class C9524b extends AbstractC8004m implements Function2 {

            /* JADX INFO: renamed from: a */
            int f5110a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Function2 f5111b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ InterfaceC1820g f5112c;

            /* JADX INFO: renamed from: d */
            final /* synthetic */ InterfaceC1820g f5113d;

            /* JADX INFO: renamed from: e */
            final /* synthetic */ InterfaceC3064h f5114e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C9524b(Function2 function2, InterfaceC1820g interfaceC1820g, InterfaceC1820g interfaceC1820g2, InterfaceC3064h interfaceC3064h, InterfaceC8486c interfaceC8486c) {
                super(2, interfaceC8486c);
                this.f5111b = function2;
                this.f5112c = interfaceC1820g;
                this.f5113d = interfaceC1820g2;
                this.f5114e = interfaceC3064h;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
                return new C9524b(this.f5111b, this.f5112c, this.f5113d, this.f5114e, interfaceC8486c);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
                return ((C9524b) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                AbstractC8638b.m37196e();
                if (this.f5110a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                try {
                    this.f5111b.invoke(this.f5112c, this.f5113d);
                    return Unit.f30640a;
                } finally {
                    this.f5114e.release();
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(InterfaceC1820g interfaceC1820g, InterfaceC1820g interfaceC1820g2, int i10, Function2 function2, InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
            this.f5097c = interfaceC1820g;
            this.f5098d = interfaceC1820g2;
            this.f5099e = i10;
            this.f5100f = function2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX WARN: Code duplicated, block: B:19:0x0087  */
        /* JADX WARN: Code duplicated, block: B:21:0x0093  */
        /* JADX WARN: Code duplicated, block: B:23:0x0099  */
        /* JADX WARN: Code duplicated, block: B:25:0x009f  */
        /* JADX WARN: Code duplicated, block: B:28:0x00c8  */
        /* JADX WARN: Code duplicated, block: B:35:0x0107  */
        /* JADX WARN: Code duplicated, block: B:38:0x0113  */
        /* JADX WARN: Code duplicated, block: B:43:0x011e A[Catch: all -> 0x0116, TRY_LEAVE, TryCatch #0 {all -> 0x0116, blocks: (B:36:0x010d, B:41:0x0118, B:43:0x011e, B:47:0x0142, B:50:0x0151, B:51:0x0167), top: B:58:0x010d }] */
        /* JADX WARN: Code duplicated, block: B:64:0x016c A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:65:0x00eb A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:66:0x00d4 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:67:0x0106 A[SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0015  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:35:0x0107 -> B:58:0x010d). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        /* JADX INFO: renamed from: j */
        public static final java.lang.Object m5817j(p298Y9.InterfaceC3064h r15, p190P9.InterfaceC1956O r16, kotlin.jvm.functions.Function2 r17, p175O6.InterfaceC1820g r18, p175O6.InterfaceC1820g r19, p497o8.InterfaceC8486c r20) {
            /*
                Method dump skipped, instruction units count: 375
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: p151M6.AbstractC1532f.b.m5817j(Y9.h, P9.O, kotlin.jvm.functions.Function2, O6.g, O6.g, o8.c):java.lang.Object");
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            b bVar = new b(this.f5097c, this.f5098d, this.f5099e, this.f5100f, interfaceC8486c);
            bVar.f5096b = obj;
            return bVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
            return ((b) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f5095a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                InterfaceC1956O interfaceC1956O = (InterfaceC1956O) this.f5096b;
                if (!this.f5097c.isDirectory()) {
                    throw new IllegalArgumentException("Source must be directory");
                }
                if (!this.f5098d.isDirectory()) {
                    throw new IllegalArgumentException("Dest must be directory");
                }
                InterfaceC3064h interfaceC3064hM11879b = AbstractC3068l.m11879b(this.f5099e, 0, 2, null);
                Function2 function2 = this.f5100f;
                InterfaceC1820g interfaceC1820g = this.f5097c;
                InterfaceC1820g interfaceC1820g2 = this.f5098d;
                this.f5095a = 1;
                if (m5817j(interfaceC3064hM11879b, interfaceC1956O, function2, interfaceC1820g, interfaceC1820g2, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: a */
    public static final Object m5809a(InterfaceC1820g interfaceC1820g, InterfaceC1820g interfaceC1820g2, Function2 function2, int i10, InterfaceC8486c interfaceC8486c) {
        Object objM7658e = AbstractC1958P.m7658e(new b(interfaceC1820g, interfaceC1820g2, i10, function2, null), interfaceC8486c);
        return objM7658e == AbstractC8638b.m37196e() ? objM7658e : Unit.f30640a;
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Object m5810b(InterfaceC1820g interfaceC1820g, InterfaceC1820g interfaceC1820g2, Function2 function2, int i10, InterfaceC8486c interfaceC8486c, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            function2 = a.f5094a;
        }
        if ((i11 & 8) != 0) {
            i10 = 4;
        }
        return m5809a(interfaceC1820g, interfaceC1820g2, function2, i10, interfaceC8486c);
    }

    /* JADX INFO: renamed from: c */
    public static final void m5811c(InterfaceC1820g source, InterfaceC1820g dest) throws C6026g, C6025f, IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(dest, "dest");
        if (!source.isDirectory()) {
            throw new IllegalArgumentException("Source must be directory");
        }
        if (!dest.isDirectory()) {
            throw new IllegalArgumentException("Dest must be directory");
        }
        for (InterfaceC1820g interfaceC1820g : source.mo7042J()) {
            String fileName = interfaceC1820g.getFileName();
            if (fileName == null) {
                throw new C6025f("Child has no file name", null, 2, null);
            }
            if (interfaceC1820g.isDirectory()) {
                InterfaceC1820g interfaceC1820gMo7039G = dest.mo7039G(fileName);
                if (interfaceC1820gMo7039G == null) {
                    throw new C6026g("Failed to create directory: " + fileName, null, 2, null);
                }
                m5811c(interfaceC1820g, interfaceC1820gMo7039G);
            } else {
                String type = interfaceC1820g.getType();
                if (type == null) {
                    type = "*/*";
                }
                InterfaceC1820g interfaceC1820gMo7044L = dest.mo7044L(type, fileName);
                if (interfaceC1820gMo7044L == null) {
                    throw new C6026g("Failed to create file: " + fileName, null, 2, null);
                }
                m5814f(interfaceC1820g, interfaceC1820gMo7044L);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0089  */
    /* JADX WARN: Code duplicated, block: B:42:0x008a A[Catch: all -> 0x009c, TryCatch #6 {all -> 0x009c, blocks: (B:39:0x0083, B:43:0x008c, B:42:0x008a, B:38:0x0079), top: B:68:0x0079, outer: #4 }] */
    /* JADX INFO: renamed from: d */
    public static final boolean m5812d(InterfaceC1820g source, InterfaceC1820g dest) throws IOException {
        Object objM35233b;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(dest, "dest");
        ParcelFileDescriptor parcelFileDescriptorMo7037E = source.mo7037E("r");
        boolean z10 = false;
        if (parcelFileDescriptorMo7037E == null) {
            return false;
        }
        try {
            ParcelFileDescriptor parcelFileDescriptorMo7037E2 = dest.mo7037E("w");
            if (parcelFileDescriptorMo7037E2 == null) {
                AbstractC9148c.m39313a(parcelFileDescriptorMo7037E, null);
                return false;
            }
            try {
                C8208m.a aVar = C8208m.f31136b;
                FileChannel channel = new FileInputStream(parcelFileDescriptorMo7037E.getFileDescriptor()).getChannel();
                try {
                    FileChannel channel2 = new FileOutputStream(parcelFileDescriptorMo7037E2.getFileDescriptor()).getChannel();
                    try {
                        long size = channel.size();
                        long j10 = 0;
                        while (true) {
                            if (j10 >= size) {
                                z10 = true;
                                break;
                            }
                            long jTransferTo = channel.transferTo(j10, size - j10, channel2);
                            if (jTransferTo <= 0) {
                                break;
                            }
                            j10 += jTransferTo;
                        }
                        AbstractC9148c.m39313a(channel2, null);
                        AbstractC9148c.m39313a(channel, null);
                        objM35233b = C8208m.m35233b(Boolean.valueOf(z10));
                        if (C8208m.m35235d(objM35233b) == null) {
                            objM35233b = Boolean.FALSE;
                        }
                        boolean zBooleanValue = ((Boolean) objM35233b).booleanValue();
                        AbstractC9148c.m39313a(parcelFileDescriptorMo7037E2, null);
                        AbstractC9148c.m39313a(parcelFileDescriptorMo7037E, null);
                        return zBooleanValue;
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC9148c.m39313a(channel2, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    try {
                        throw th3;
                    } catch (Throwable th4) {
                        AbstractC9148c.m39313a(channel, th3);
                        throw th4;
                    }
                }
            } catch (Throwable th5) {
                try {
                    C8208m.a aVar2 = C8208m.f31136b;
                    objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th5));
                    if (C8208m.m35235d(objM35233b) == null) {
                        objM35233b = Boolean.FALSE;
                    }
                    boolean zBooleanValue2 = ((Boolean) objM35233b).booleanValue();
                    AbstractC9148c.m39313a(parcelFileDescriptorMo7037E2, null);
                    AbstractC9148c.m39313a(parcelFileDescriptorMo7037E, null);
                    return zBooleanValue2;
                } catch (Throwable th6) {
                    try {
                        throw th6;
                    } catch (Throwable th7) {
                        AbstractC9148c.m39313a(parcelFileDescriptorMo7037E2, th6);
                        throw th7;
                    }
                }
            }
        } catch (Throwable th8) {
            try {
                throw th8;
            } catch (Throwable th9) {
                AbstractC9148c.m39313a(parcelFileDescriptorMo7037E, th8);
                throw th9;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public static final void m5813e(InterfaceC1820g source, InterfaceC1820g dest) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(dest, "dest");
        if (!source.isFile()) {
            throw new IllegalArgumentException("Source must be a file");
        }
        InputStream inputStreamMo7035C = source.mo7035C();
        try {
            OutputStream outputStreamM7064d = InterfaceC1820g.a.m7064d(dest, false, 1, null);
            try {
                AbstractC9147b.m39310a(inputStreamMo7035C, outputStreamM7064d, 65536);
                AbstractC9148c.m39313a(outputStreamM7064d, null);
                AbstractC9148c.m39313a(inputStreamMo7035C, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC9148c.m39313a(outputStreamM7064d, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            try {
                throw th3;
            } catch (Throwable th4) {
                AbstractC9148c.m39313a(inputStreamMo7035C, th3);
                throw th4;
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public static final void m5814f(InterfaceC1820g source, InterfaceC1820g dest) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(dest, "dest");
        if (m5812d(source, dest)) {
            return;
        }
        m5813e(source, dest);
    }
}
