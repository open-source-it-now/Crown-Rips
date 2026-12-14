package p151M6;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;
import java.io.File;
import java.nio.file.Path;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p139L6.C1324F;
import p139L6.C1333a;
import p139L6.C1334b;
import p139L6.C1335c;
import p175O6.C1814a;
import p175O6.C1815b;
import p175O6.C1817d;
import p175O6.C1818e;
import p175O6.InterfaceC1820g;
import p300Z.AbstractC3097a;
import p357d7.C6025f;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: M6.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1527a {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1820g f5074a;

    /* JADX INFO: renamed from: M6.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC1527a {

        /* JADX INFO: renamed from: b */
        private final C1814a f5075b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C1814a file) {
            super(file, null);
            Intrinsics.checkNotNullParameter(file, "file");
            this.f5075b = file;
        }

        @Override // p151M6.AbstractC1527a
        /* JADX INFO: renamed from: d */
        public Object mo5792d(C1530d c1530d, InterfaceC8486c interfaceC8486c) throws C1324F {
            throw new C1324F("Assets cannot be moved (provider-dependent)");
        }

        @Override // p151M6.AbstractC1527a
        /* JADX INFO: renamed from: f */
        public AbstractC1528b mo5793f(InterfaceC1820g source, C1530d spec) throws C1334b {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(spec, "spec");
            if (!mo5791c().exists() || spec.m5804a()) {
                return new AbstractC1528b.a(spec);
            }
            throw new C1334b();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p151M6.AbstractC1527a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public C1814a mo5791c() {
            return this.f5075b;
        }
    }

    /* JADX INFO: renamed from: M6.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC1527a {

        /* JADX INFO: renamed from: b */
        private final C1815b f5076b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C1815b file) {
            super(file, null);
            Intrinsics.checkNotNullParameter(file, "file");
            this.f5076b = file;
        }

        @Override // p151M6.AbstractC1527a
        /* JADX INFO: renamed from: d */
        public Object mo5792d(C1530d c1530d, InterfaceC8486c interfaceC8486c) throws C1324F {
            throw new C1324F("Content provider file cannot be moved (provider-dependent)");
        }

        @Override // p151M6.AbstractC1527a
        /* JADX INFO: renamed from: f */
        public AbstractC1528b mo5793f(InterfaceC1820g source, C1530d spec) throws C1334b {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(spec, "spec");
            if (!mo5791c().exists() || spec.m5804a()) {
                return new AbstractC1528b.b(spec);
            }
            throw new C1334b();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p151M6.AbstractC1527a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public C1815b mo5791c() {
            return this.f5076b;
        }
    }

    /* JADX INFO: renamed from: M6.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c extends AbstractC1527a {

        /* JADX INFO: renamed from: b */
        private final C1817d f5077b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C1817d file) {
            super(file, null);
            Intrinsics.checkNotNullParameter(file, "file");
            this.f5077b = file;
        }

        @Override // p151M6.AbstractC1527a
        /* JADX INFO: renamed from: f */
        public AbstractC1528b mo5793f(InterfaceC1820g source, C1530d spec) throws C1335c, C1334b, C1333a {
            C1817d c1817dMo5791c;
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(spec, "spec");
            boolean zIsDirectory = source.isDirectory();
            String fileName = source.getFileName();
            if (fileName == null) {
                throw new IllegalArgumentException("Source has no file name");
            }
            if (zIsDirectory && !spec.m5805b()) {
                throw new C1333a();
            }
            if (zIsDirectory && spec.m5805b()) {
                if (mo5791c().exists()) {
                    c1817dMo5791c = new C1817d(Uri.fromFile(new File(mo5791c(), fileName)));
                } else {
                    InterfaceC1820g interfaceC1820gM7054b = mo5791c().m7054b();
                    if (interfaceC1820gM7054b == null || !interfaceC1820gM7054b.exists()) {
                        throw new C1335c();
                    }
                    c1817dMo5791c = mo5791c();
                }
            } else if (zIsDirectory || !spec.m5805b()) {
                InterfaceC1820g interfaceC1820gM7054b2 = mo5791c().m7054b();
                if (interfaceC1820gM7054b2 == null || !interfaceC1820gM7054b2.exists()) {
                    throw new C1335c();
                }
                c1817dMo5791c = mo5791c();
            } else {
                if (!mo5791c().exists()) {
                    throw new C1335c();
                }
                c1817dMo5791c = new C1817d(Uri.fromFile(new File(mo5791c(), fileName)));
            }
            C1817d c1817d = c1817dMo5791c.exists() ? c1817dMo5791c : null;
            if (c1817d != null) {
                if (!spec.m5804a()) {
                    throw new C1334b();
                }
                c1817d.mo7045M();
            }
            return new AbstractC1528b.c(spec, c1817dMo5791c);
        }

        @Override // p151M6.AbstractC1527a
        /* JADX INFO: renamed from: g */
        protected Uri mo5794g(AbstractC1528b resolved) {
            Object objM35233b;
            Intrinsics.checkNotNullParameter(resolved, "resolved");
            if (!(resolved instanceof AbstractC1528b.c)) {
                return null;
            }
            AbstractC1528b.c cVar = (AbstractC1528b.c) resolved;
            if (mo5791c().renameTo(cVar.m5802c())) {
                return cVar.m5802c().mo7048P();
            }
            try {
                C8208m.a aVar = C8208m.f31136b;
                Path path = mo5791c().toPath();
                Intrinsics.checkNotNullExpressionValue(path, "toPath(...)");
                Path path2 = ((AbstractC1528b.c) resolved).m5802c().toPath();
                Intrinsics.checkNotNullExpressionValue(path2, "toPath(...)");
                AbstractC1531e.m5808b(path, path2);
                objM35233b = C8208m.m35233b(((AbstractC1528b.c) resolved).m5802c().mo7048P());
            } catch (Throwable th) {
                C8208m.a aVar2 = C8208m.f31136b;
                objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
            }
            return (Uri) (C8208m.m35237f(objM35233b) ? null : objM35233b);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p151M6.AbstractC1527a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public C1817d mo5791c() {
            return this.f5077b;
        }
    }

    /* JADX INFO: renamed from: M6.a$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d extends AbstractC1527a {

        /* JADX INFO: renamed from: b */
        private final C1818e f5078b;

        /* JADX INFO: renamed from: c */
        private final Context f5079c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C1818e file, Context context) {
            super(file, null);
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(context, "context");
            this.f5078b = file;
            this.f5079c = context;
        }

        @Override // p151M6.AbstractC1527a
        /* JADX INFO: renamed from: f */
        public AbstractC1528b mo5793f(InterfaceC1820g source, C1530d spec) throws C6025f, C1335c, C1334b {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(spec, "spec");
            String fileName = source.getFileName();
            if (fileName == null) {
                throw new C6025f("Source " + source.mo7048P() + " has no file name", null, 2, null);
            }
            if (!spec.m5805b()) {
                if (mo5791c().exists()) {
                    if (!spec.m5804a()) {
                        throw new C1334b();
                    }
                    mo5791c().mo7045M();
                }
                return new AbstractC1528b.d(spec, mo5791c(), false);
            }
            if (mo5791c().exists()) {
                C1818e c1818eM7056b = mo5791c().m7056b(fileName);
                if (c1818eM7056b != null) {
                    if (!spec.m5804a()) {
                        throw new C1334b();
                    }
                    c1818eM7056b.mo7045M();
                }
                return new AbstractC1528b.d(spec, mo5791c(), true);
            }
            if (!source.isDirectory()) {
                throw new C1335c();
            }
            InterfaceC1820g interfaceC1820gM7058d = mo5791c().m7058d();
            if (interfaceC1820gM7058d == null || !interfaceC1820gM7058d.exists()) {
                throw new C1335c();
            }
            return new AbstractC1528b.d(spec, mo5791c(), false);
        }

        @Override // p151M6.AbstractC1527a
        /* JADX INFO: renamed from: g */
        protected Uri mo5794g(AbstractC1528b resolved) {
            AbstractC3097a abstractC3097aM12098k;
            Uri uriMo12100m;
            AbstractC3097a abstractC3097aM7057c;
            AbstractC3097a abstractC3097aM12098k2;
            Uri uriMo12100m2;
            Object objM35233b;
            Intrinsics.checkNotNullParameter(resolved, "resolved");
            if (!(resolved instanceof AbstractC1528b.d)) {
                return null;
            }
            C1818e c1818eM5803b = ((AbstractC1528b.d) resolved).m5803b();
            AbstractC3097a abstractC3097aM7057c2 = mo5791c().m7057c();
            if (abstractC3097aM7057c2 == null || (abstractC3097aM12098k = abstractC3097aM7057c2.m12098k()) == null || (uriMo12100m = abstractC3097aM12098k.mo12100m()) == null || (abstractC3097aM7057c = c1818eM5803b.m7057c()) == null || (abstractC3097aM12098k2 = abstractC3097aM7057c.m12098k()) == null || (uriMo12100m2 = abstractC3097aM12098k2.mo12100m()) == null) {
                return null;
            }
            try {
                C8208m.a aVar = C8208m.f31136b;
                objM35233b = C8208m.m35233b(DocumentsContract.moveDocument(this.f5079c.getContentResolver(), mo5791c().mo7048P(), uriMo12100m, uriMo12100m2));
            } catch (Throwable th) {
                C8208m.a aVar2 = C8208m.f31136b;
                objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
            }
            return (Uri) (C8208m.m35237f(objM35233b) ? null : objM35233b);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p151M6.AbstractC1527a
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public C1818e mo5791c() {
            return this.f5078b;
        }
    }

    /* JADX INFO: renamed from: M6.a$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class e extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        Object f5080a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f5081b;

        /* JADX INFO: renamed from: d */
        int f5083d;

        e(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            this.f5081b = obj;
            this.f5083d |= Integer.MIN_VALUE;
            return AbstractC1527a.m5789e(AbstractC1527a.this, null, this);
        }
    }

    public /* synthetic */ AbstractC1527a(InterfaceC1820g interfaceC1820g, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC1820g);
    }

    /* JADX INFO: renamed from: b */
    static /* synthetic */ Object m5788b(AbstractC1527a abstractC1527a, C1530d c1530d, InterfaceC8486c interfaceC8486c) {
        Object objMo5799a = c1530d.m5806c(abstractC1527a.mo5791c()).mo5799a(abstractC1527a.mo5791c(), interfaceC8486c);
        return objMo5799a == AbstractC8638b.m37196e() ? objMo5799a : Unit.f30640a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX INFO: renamed from: e */
    static /* synthetic */ Object m5789e(AbstractC1527a abstractC1527a, C1530d c1530d, InterfaceC8486c interfaceC8486c) throws C1324F {
        e eVar;
        if (interfaceC8486c instanceof e) {
            eVar = (e) interfaceC8486c;
            int i10 = eVar.f5083d;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                eVar.f5083d = i10 - Integer.MIN_VALUE;
            } else {
                eVar = abstractC1527a.new e(interfaceC8486c);
            }
        } else {
            eVar = abstractC1527a.new e(interfaceC8486c);
        }
        Object objMo5799a = eVar.f5081b;
        Object objE = AbstractC8638b.m37196e();
        int i11 = eVar.f5083d;
        if (i11 == 0) {
            AbstractC8209n.m35242b(objMo5799a);
            AbstractC1528b abstractC1528bM5806c = c1530d.m5806c(abstractC1527a.mo5791c());
            Uri uriMo5794g = abstractC1527a.mo5794g(abstractC1528bM5806c);
            if (uriMo5794g != null) {
                return uriMo5794g;
            }
            InterfaceC1820g interfaceC1820gMo5791c = abstractC1527a.mo5791c();
            eVar.f5080a = abstractC1527a;
            eVar.f5083d = 1;
            objMo5799a = abstractC1528bM5806c.mo5799a(interfaceC1820gMo5791c, eVar);
            if (objMo5799a == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            abstractC1527a = (AbstractC1527a) eVar.f5080a;
            AbstractC8209n.m35242b(objMo5799a);
        }
        Uri uri = (Uri) objMo5799a;
        if (abstractC1527a.mo5791c().mo7045M()) {
            return uri;
        }
        throw new C1324F("Failed to delete source after move");
    }

    /* JADX INFO: renamed from: a */
    public Object m5790a(C1530d c1530d, InterfaceC8486c interfaceC8486c) {
        return m5788b(this, c1530d, interfaceC8486c);
    }

    /* JADX INFO: renamed from: c */
    protected abstract InterfaceC1820g mo5791c();

    /* JADX INFO: renamed from: d */
    public Object mo5792d(C1530d c1530d, InterfaceC8486c interfaceC8486c) {
        return m5789e(this, c1530d, interfaceC8486c);
    }

    /* JADX INFO: renamed from: f */
    public abstract AbstractC1528b mo5793f(InterfaceC1820g interfaceC1820g, C1530d c1530d);

    /* JADX INFO: renamed from: g */
    protected Uri mo5794g(AbstractC1528b resolved) {
        Intrinsics.checkNotNullParameter(resolved, "resolved");
        return null;
    }

    private AbstractC1527a(InterfaceC1820g interfaceC1820g) {
        this.f5074a = interfaceC1820g;
    }
}
