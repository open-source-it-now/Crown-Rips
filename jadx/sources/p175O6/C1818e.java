package p175O6;

import android.content.Context;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.AbstractC8002k;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.AbstractC8091i;
import kotlin.sequences.AbstractC8092j;
import kotlin.sequences.Sequence;
import p151M6.AbstractC1527a;
import p151M6.C1530d;
import p259V6.C2676d;
import p300Z.AbstractC3097a;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: O6.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1818e implements InterfaceC1820g {

    /* JADX INFO: renamed from: a */
    private final Context f6496a;

    /* JADX INFO: renamed from: b */
    private final Uri f6497b;

    /* JADX INFO: renamed from: c */
    private final AbstractC1527a f6498c;

    /* JADX INFO: renamed from: O6.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8002k implements Function2 {

        /* JADX INFO: renamed from: b */
        Object f6499b;

        /* JADX INFO: renamed from: c */
        Object f6500c;

        /* JADX INFO: renamed from: d */
        int f6501d;

        /* JADX INFO: renamed from: e */
        int f6502e;

        /* JADX INFO: renamed from: f */
        int f6503f;

        /* JADX INFO: renamed from: i */
        private /* synthetic */ Object f6504i;

        a(InterfaceC8486c interfaceC8486c) {
            super(2, interfaceC8486c);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(AbstractC8091i abstractC8091i, InterfaceC8486c interfaceC8486c) {
            return ((a) create(abstractC8091i, interfaceC8486c)).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
            a aVar = C1818e.this.new a(interfaceC8486c);
            aVar.f6504i = obj;
            return aVar;
        }

        /* JADX WARN: Code duplicated, block: B:21:0x0069  */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0045, code lost:
        
            if (r1.mo34764g(r12, r11) == r0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:22:0x0091, code lost:
        
            if (r7.m34767j(r12, r11) == r0) goto L23;
         */
        /* JADX WARN: Code restructure failed: missing block: B:23:0x0093, code lost:
        
            return r0;
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0091 -> B:24:0x0094). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            AbstractC8091i abstractC8091i;
            AbstractC3097a abstractC3097aM7057c;
            AbstractC3097a[] abstractC3097aArrMo12105r;
            AbstractC8091i abstractC8091i2;
            int length;
            C1818e c1818e;
            int i10;
            AbstractC3097a[] abstractC3097aArr;
            Object objE = AbstractC8638b.m37196e();
            int i11 = this.f6503f;
            if (i11 != 0) {
                if (i11 == 1) {
                    abstractC8091i = (AbstractC8091i) this.f6504i;
                    AbstractC8209n.m35242b(obj);
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    length = this.f6502e;
                    i10 = this.f6501d;
                    c1818e = (C1818e) this.f6500c;
                    abstractC3097aArr = (AbstractC3097a[]) this.f6499b;
                    abstractC8091i2 = (AbstractC8091i) this.f6504i;
                    AbstractC8209n.m35242b(obj);
                }
                i10++;
                if (i10 < length) {
                    AbstractC3097a abstractC3097a = abstractC3097aArr[i10];
                    Context context = c1818e.f6496a;
                    Uri uriMo12100m = abstractC3097a.mo12100m();
                    Intrinsics.checkNotNullExpressionValue(uriMo12100m, "getUri(...)");
                    Sequence sequenceMo7046N = new C1818e(context, uriMo12100m).mo7046N();
                    this.f6504i = abstractC8091i2;
                    this.f6499b = abstractC3097aArr;
                    this.f6500c = c1818e;
                    this.f6501d = i10;
                    this.f6502e = length;
                    this.f6503f = 2;
                }
                return Unit.f30640a;
            }
            AbstractC8209n.m35242b(obj);
            abstractC8091i = (AbstractC8091i) this.f6504i;
            C1818e c1818e2 = C1818e.this;
            this.f6504i = abstractC8091i;
            this.f6503f = 1;
            if (C1818e.this.isDirectory() && (abstractC3097aM7057c = C1818e.this.m7057c()) != null && (abstractC3097aArrMo12105r = abstractC3097aM7057c.mo12105r()) != null) {
                C1818e c1818e3 = C1818e.this;
                abstractC8091i2 = abstractC8091i;
                length = abstractC3097aArrMo12105r.length;
                c1818e = c1818e3;
                i10 = 0;
                abstractC3097aArr = abstractC3097aArrMo12105r;
                if (i10 < length) {
                    AbstractC3097a abstractC3097a2 = abstractC3097aArr[i10];
                    Context context2 = c1818e.f6496a;
                    Uri uriMo12100m2 = abstractC3097a2.mo12100m();
                    Intrinsics.checkNotNullExpressionValue(uriMo12100m2, "getUri(...)");
                    Sequence sequenceMo7046N2 = new C1818e(context2, uriMo12100m2).mo7046N();
                    this.f6504i = abstractC8091i2;
                    this.f6499b = abstractC3097aArr;
                    this.f6500c = c1818e;
                    this.f6501d = i10;
                    this.f6502e = length;
                    this.f6503f = 2;
                }
            }
            return Unit.f30640a;
        }
    }

    public C1818e(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.f6496a = context;
        this.f6497b = uri;
        this.f6498c = new AbstractC1527a.d(this, context);
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: C */
    public InputStream mo7035C() throws FileNotFoundException {
        InputStream inputStreamOpenInputStream = this.f6496a.getContentResolver().openInputStream(mo7048P());
        if (inputStreamOpenInputStream != null) {
            return inputStreamOpenInputStream;
        }
        throw new IllegalStateException("Unable to open input stream for URI: " + mo7048P());
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: D */
    public Object mo7036D(C1530d c1530d, InterfaceC8486c interfaceC8486c) {
        return InterfaceC1820g.a.m7061a(this, c1530d, interfaceC8486c);
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: E */
    public ParcelFileDescriptor mo7037E(String mode) {
        Object objM35233b;
        Intrinsics.checkNotNullParameter(mode, "mode");
        try {
            C8208m.a aVar = C8208m.f31136b;
            objM35233b = C8208m.m35233b(this.f6496a.getContentResolver().openFileDescriptor(mo7048P(), mode));
        } catch (Throwable th) {
            C8208m.a aVar2 = C8208m.f31136b;
            objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
        }
        if (C8208m.m35237f(objM35233b)) {
            objM35233b = null;
        }
        return (ParcelFileDescriptor) objM35233b;
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: F */
    public Uri mo7038F(C2676d appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return mo7048P();
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: G */
    public InterfaceC1820g mo7039G(String displayName) {
        Uri uriMo12100m;
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        AbstractC3097a abstractC3097aM7057c = m7057c();
        AbstractC3097a abstractC3097aMo12092c = abstractC3097aM7057c != null ? abstractC3097aM7057c.mo12092c(displayName) : null;
        if (abstractC3097aMo12092c == null || (uriMo12100m = abstractC3097aMo12092c.mo12100m()) == null) {
            return null;
        }
        return new C1818e(this.f6496a, uriMo12100m);
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: H */
    public Object mo7040H(C1530d c1530d, InterfaceC8486c interfaceC8486c) {
        return InterfaceC1820g.a.m7062b(this, c1530d, interfaceC8486c);
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: I */
    public OutputStream mo7041I(boolean z10) throws FileNotFoundException {
        OutputStream outputStreamOpenOutputStream = this.f6496a.getContentResolver().openOutputStream(mo7048P(), z10 ? "wa" : "w");
        if (outputStreamOpenOutputStream != null) {
            return outputStreamOpenOutputStream;
        }
        throw new IllegalStateException("Unable to open output stream for URI: " + mo7048P());
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: J */
    public List mo7042J() {
        AbstractC3097a[] abstractC3097aArrMo12105r;
        AbstractC3097a abstractC3097aM7057c = m7057c();
        if (abstractC3097aM7057c == null || (abstractC3097aArrMo12105r = abstractC3097aM7057c.mo12105r()) == null) {
            return CollectionsKt.m34527m();
        }
        ArrayList arrayList = new ArrayList(abstractC3097aArrMo12105r.length);
        for (AbstractC3097a abstractC3097a : abstractC3097aArrMo12105r) {
            Context context = this.f6496a;
            Uri uriMo12100m = abstractC3097a.mo12100m();
            Intrinsics.checkNotNullExpressionValue(uriMo12100m, "getUri(...)");
            arrayList.add(new C1818e(context, uriMo12100m));
        }
        return arrayList;
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: K */
    public AbstractC1527a mo7043K() {
        return this.f6498c;
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: L */
    public InterfaceC1820g mo7044L(String mimeType, String displayName) {
        Uri uriMo12100m;
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        AbstractC3097a abstractC3097aM7057c = m7057c();
        AbstractC3097a abstractC3097aMo12093d = abstractC3097aM7057c != null ? abstractC3097aM7057c.mo12093d(mimeType, displayName) : null;
        if (abstractC3097aMo12093d == null || (uriMo12100m = abstractC3097aMo12093d.mo12100m()) == null) {
            return null;
        }
        return new C1818e(this.f6496a, uriMo12100m);
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: M */
    public boolean mo7045M() {
        AbstractC3097a abstractC3097aM7057c = m7057c();
        return abstractC3097aM7057c != null && AbstractC1819f.m7060a(abstractC3097aM7057c);
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: N */
    public Sequence mo7046N() {
        return AbstractC8092j.m34769b(new a(null));
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: O */
    public Long mo7047O() {
        AbstractC3097a abstractC3097aM7057c = m7057c();
        if (abstractC3097aM7057c != null) {
            return Long.valueOf(abstractC3097aM7057c.mo12103p());
        }
        return null;
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: P */
    public Uri mo7048P() {
        return this.f6497b;
    }

    /* JADX INFO: renamed from: b */
    public final C1818e m7056b(String name) {
        AbstractC3097a abstractC3097aM12096g;
        Intrinsics.checkNotNullParameter(name, "name");
        AbstractC3097a abstractC3097aM7057c = m7057c();
        if (abstractC3097aM7057c == null || (abstractC3097aM12096g = abstractC3097aM7057c.m12096g(name)) == null) {
            return null;
        }
        Context context = this.f6496a;
        Uri uriMo12100m = abstractC3097aM12096g.mo12100m();
        Intrinsics.checkNotNullExpressionValue(uriMo12100m, "getUri(...)");
        return new C1818e(context, uriMo12100m);
    }

    /* JADX INFO: renamed from: c */
    public final AbstractC3097a m7057c() {
        List<String> pathSegments = mo7048P().getPathSegments();
        Intrinsics.checkNotNullExpressionValue(pathSegments, "getPathSegments(...)");
        String str = (String) CollectionsKt.m34290l0(pathSegments, 0);
        if (str == null) {
            str = "tree";
        }
        return Intrinsics.m34617b(str, "document") ? AbstractC3097a.m12088h(this.f6496a, mo7048P()) : AbstractC3097a.m12089i(this.f6496a, mo7048P());
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC1820g m7058d() {
        AbstractC3097a abstractC3097aM12098k;
        Uri uriMo12100m;
        AbstractC3097a abstractC3097aM7057c = m7057c();
        if (abstractC3097aM7057c == null || (abstractC3097aM12098k = abstractC3097aM7057c.m12098k()) == null || (uriMo12100m = abstractC3097aM12098k.mo12100m()) == null) {
            return null;
        }
        return new C1818e(this.f6496a, uriMo12100m);
    }

    @Override // p175O6.InterfaceC1820g
    public boolean delete() {
        AbstractC3097a abstractC3097aM7057c = m7057c();
        return abstractC3097aM7057c != null && abstractC3097aM7057c.mo12094e();
    }

    @Override // p175O6.InterfaceC1820g
    public boolean exists() {
        AbstractC3097a abstractC3097aM7057c = m7057c();
        return abstractC3097aM7057c != null && abstractC3097aM7057c.mo12095f();
    }

    @Override // p175O6.InterfaceC1820g
    public Long getCreationTime() {
        return null;
    }

    @Override // p175O6.InterfaceC1820g
    public String getFileName() {
        AbstractC3097a abstractC3097aM7057c = m7057c();
        if (abstractC3097aM7057c != null) {
            return abstractC3097aM7057c.mo12097j();
        }
        return null;
    }

    @Override // p175O6.InterfaceC1820g
    public String getType() {
        AbstractC3097a abstractC3097aM7057c = m7057c();
        if (abstractC3097aM7057c != null) {
            return abstractC3097aM7057c.mo12099l();
        }
        return null;
    }

    @Override // p175O6.InterfaceC1820g
    public boolean isDirectory() {
        AbstractC3097a abstractC3097aM7057c = m7057c();
        return abstractC3097aM7057c != null && abstractC3097aM7057c.mo12101n();
    }

    @Override // p175O6.InterfaceC1820g
    public boolean isFile() {
        AbstractC3097a abstractC3097aM7057c = m7057c();
        return abstractC3097aM7057c != null && abstractC3097aM7057c.mo12102o();
    }

    @Override // p175O6.InterfaceC1820g
    public long length() {
        AbstractC3097a abstractC3097aM7057c = m7057c();
        if (abstractC3097aM7057c != null) {
            return abstractC3097aM7057c.mo12104q();
        }
        return 0L;
    }
}
