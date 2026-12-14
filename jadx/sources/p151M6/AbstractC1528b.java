package p151M6;

import java.io.IOException;
import java.nio.file.Path;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p139L6.C1320B;
import p175O6.C1817d;
import p175O6.C1818e;
import p175O6.InterfaceC1820g;
import p357d7.C6025f;
import p357d7.C6026g;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: M6.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1528b {

    /* JADX INFO: renamed from: a */
    private final C1530d f5084a;

    /* JADX INFO: renamed from: M6.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC1528b {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C1530d spec) {
            super(spec, null);
            Intrinsics.checkNotNullParameter(spec, "spec");
        }

        @Override // p151M6.AbstractC1528b
        /* JADX INFO: renamed from: a */
        public Object mo5799a(InterfaceC1820g interfaceC1820g, InterfaceC8486c interfaceC8486c) throws C1320B {
            throw new C1320B("Cannot copy to read-only destination");
        }
    }

    /* JADX INFO: renamed from: M6.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC1528b {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C1530d spec) {
            super(spec, null);
            Intrinsics.checkNotNullParameter(spec, "spec");
        }

        @Override // p151M6.AbstractC1528b
        /* JADX INFO: renamed from: a */
        public Object mo5799a(InterfaceC1820g interfaceC1820g, InterfaceC8486c interfaceC8486c) throws C1320B {
            throw new C1320B("Cannot copy to read-only destination");
        }
    }

    /* JADX INFO: renamed from: M6.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c extends AbstractC1528b {

        /* JADX INFO: renamed from: b */
        private final C1817d f5085b;

        /* JADX INFO: renamed from: M6.b$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class a extends AbstractC7995d {

            /* JADX INFO: renamed from: a */
            /* synthetic */ Object f5086a;

            /* JADX INFO: renamed from: c */
            int f5088c;

            a(InterfaceC8486c interfaceC8486c) {
                super(interfaceC8486c);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                this.f5086a = obj;
                this.f5088c |= Integer.MIN_VALUE;
                return c.this.mo5799a(null, this);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C1530d spec, C1817d target) {
            super(spec, null);
            Intrinsics.checkNotNullParameter(spec, "spec");
            Intrinsics.checkNotNullParameter(target, "target");
            this.f5085b = target;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d */
        public static final Unit m5801d(InterfaceC1820g src, InterfaceC1820g dst) throws IOException {
            Intrinsics.checkNotNullParameter(src, "src");
            Intrinsics.checkNotNullParameter(dst, "dst");
            Path path = ((C1817d) src).toPath();
            Intrinsics.checkNotNullExpressionValue(path, "toPath(...)");
            Path path2 = ((C1817d) dst).toPath();
            Intrinsics.checkNotNullExpressionValue(path2, "toPath(...)");
            AbstractC1531e.m5807a(path, path2);
            return Unit.f30640a;
        }

        /* JADX WARN: Code duplicated, block: B:8:0x0014  */
        @Override // p151M6.AbstractC1528b
        /* JADX INFO: renamed from: a */
        public Object mo5799a(InterfaceC1820g interfaceC1820g, InterfaceC8486c interfaceC8486c) throws C6026g, C6025f, IOException {
            a aVar;
            if (interfaceC8486c instanceof a) {
                aVar = (a) interfaceC8486c;
                int i10 = aVar.f5088c;
                if ((i10 & Integer.MIN_VALUE) != 0) {
                    aVar.f5088c = i10 - Integer.MIN_VALUE;
                } else {
                    aVar = new a(interfaceC8486c);
                }
            } else {
                aVar = new a(interfaceC8486c);
            }
            a aVar2 = aVar;
            Object obj = aVar2.f5086a;
            Object objE = AbstractC8638b.m37196e();
            int i11 = aVar2.f5088c;
            if (i11 == 0) {
                AbstractC8209n.m35242b(obj);
                if (interfaceC1820g instanceof C1817d) {
                    C1817d c1817d = (C1817d) interfaceC1820g;
                    if (c1817d.isDirectory()) {
                        this.f5085b.mkdir();
                        C1817d c1817d2 = this.f5085b;
                        Function2 function2 = new Function2() { // from class: M6.c
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj2, Object obj3) {
                                return AbstractC1528b.c.m5801d((InterfaceC1820g) obj2, (InterfaceC1820g) obj3);
                            }
                        };
                        aVar2.f5088c = 1;
                        if (AbstractC1532f.m5810b(interfaceC1820g, c1817d2, function2, 0, aVar2, 8, null) == objE) {
                            return objE;
                        }
                    } else {
                        Path path = c1817d.toPath();
                        Intrinsics.checkNotNullExpressionValue(path, "toPath(...)");
                        Path path2 = this.f5085b.toPath();
                        Intrinsics.checkNotNullExpressionValue(path2, "toPath(...)");
                        AbstractC1531e.m5807a(path, path2);
                    }
                } else if (interfaceC1820g.isDirectory()) {
                    this.f5085b.mkdir();
                    AbstractC1532f.m5811c(interfaceC1820g, this.f5085b);
                } else {
                    AbstractC1532f.m5814f(interfaceC1820g, this.f5085b);
                }
            } else {
                if (i11 != 1 && i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            return this.f5085b.mo7048P();
        }

        /* JADX INFO: renamed from: c */
        public final C1817d m5802c() {
            return this.f5085b;
        }
    }

    /* JADX INFO: renamed from: M6.b$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d extends AbstractC1528b {

        /* JADX INFO: renamed from: b */
        private final C1818e f5089b;

        /* JADX INFO: renamed from: c */
        private final boolean f5090c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C1530d spec, C1818e target, boolean z10) {
            super(spec, null);
            Intrinsics.checkNotNullParameter(spec, "spec");
            Intrinsics.checkNotNullParameter(target, "target");
            this.f5089b = target;
            this.f5090c = z10;
        }

        @Override // p151M6.AbstractC1528b
        /* JADX INFO: renamed from: a */
        public Object mo5799a(InterfaceC1820g interfaceC1820g, InterfaceC8486c interfaceC8486c) throws C6026g, C6025f, IOException {
            InterfaceC1820g interfaceC1820gMo7044L;
            InterfaceC1820g interfaceC1820gMo7039G;
            if (interfaceC1820g.isDirectory()) {
                if (this.f5090c) {
                    String fileName = interfaceC1820g.getFileName();
                    if (fileName == null) {
                        throw new C6026g("Source has no directory name", null, 2, null);
                    }
                    interfaceC1820gMo7039G = this.f5089b.mo7039G(fileName);
                    if (interfaceC1820gMo7039G == null) {
                        throw new C6026g("Failed to create directory: " + fileName, null, 2, null);
                    }
                } else {
                    interfaceC1820gMo7039G = this.f5089b;
                }
                AbstractC1532f.m5811c(interfaceC1820g, interfaceC1820gMo7039G);
                return interfaceC1820gMo7039G.mo7048P();
            }
            if (this.f5090c) {
                String fileName2 = interfaceC1820g.getFileName();
                if (fileName2 == null) {
                    throw new C6026g("Source has no file name", null, 2, null);
                }
                String type = interfaceC1820g.getType();
                if (type == null) {
                    type = "*/*";
                }
                interfaceC1820gMo7044L = this.f5089b.mo7044L(type, fileName2);
                if (interfaceC1820gMo7044L == null) {
                    throw new C6026g("Failed to create file: " + fileName2, null, 2, null);
                }
            } else {
                interfaceC1820gMo7044L = this.f5089b;
            }
            AbstractC1532f.m5814f(interfaceC1820g, interfaceC1820gMo7044L);
            return interfaceC1820gMo7044L.mo7048P();
        }

        /* JADX INFO: renamed from: b */
        public final C1818e m5803b() {
            return this.f5089b;
        }
    }

    public /* synthetic */ AbstractC1528b(C1530d c1530d, DefaultConstructorMarker defaultConstructorMarker) {
        this(c1530d);
    }

    /* JADX INFO: renamed from: a */
    public abstract Object mo5799a(InterfaceC1820g interfaceC1820g, InterfaceC8486c interfaceC8486c);

    private AbstractC1528b(C1530d c1530d) {
        this.f5084a = c1530d;
    }
}
