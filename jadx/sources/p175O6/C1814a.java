package p175O6;

import android.content.Context;
import android.content.res.AssetFileDescriptor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.AbstractC8002k;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.AbstractC8091i;
import kotlin.sequences.AbstractC8092j;
import kotlin.sequences.Sequence;
import kotlin.text.StringsKt;
import p151M6.AbstractC1527a;
import p151M6.C1530d;
import p259V6.C2676d;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
import p573u8.AbstractC9147b;
import p573u8.AbstractC9148c;

/* JADX INFO: renamed from: O6.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1814a implements InterfaceC1820g {

    /* JADX INFO: renamed from: a */
    private final Context f6478a;

    /* JADX INFO: renamed from: b */
    private final Uri f6479b;

    /* JADX INFO: renamed from: c */
    private final String f6480c;

    /* JADX INFO: renamed from: d */
    private Uri f6481d;

    /* JADX INFO: renamed from: e */
    private final AbstractC1527a f6482e;

    /* JADX INFO: renamed from: O6.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a extends AbstractC8002k implements Function2 {

        /* JADX INFO: renamed from: b */
        Object f6483b;

        /* JADX INFO: renamed from: c */
        Object f6484c;

        /* JADX INFO: renamed from: d */
        int f6485d;

        /* JADX INFO: renamed from: e */
        int f6486e;

        /* JADX INFO: renamed from: f */
        int f6487f;

        /* JADX INFO: renamed from: i */
        private /* synthetic */ Object f6488i;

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
            a aVar = C1814a.this.new a(interfaceC8486c);
            aVar.f6488i = obj;
            return aVar;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x0072  */
        /* JADX WARN: Code duplicated, block: B:22:0x007f  */
        /* JADX WARN: Code restructure failed: missing block: B:11:0x0045, code lost:
        
            if (r1.mo34764g(r13, r12) == r0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:24:0x00c9, code lost:
        
            if (r7.m34767j(r13, r12) == r0) goto L25;
         */
        /* JADX WARN: Code restructure failed: missing block: B:25:0x00cb, code lost:
        
            return r0;
         */
        /* JADX WARN: Instruction removed from duplicated block: B:22:0x007f, please report this as an issue */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x00c9 -> B:26:0x00cc). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) {
            AbstractC8091i abstractC8091i;
            String[] list;
            AbstractC8091i abstractC8091i2;
            int length;
            C1814a c1814a;
            int i10;
            String[] strArr;
            String str;
            Object objE = AbstractC8638b.m37196e();
            int i11 = this.f6487f;
            if (i11 != 0) {
                if (i11 == 1) {
                    abstractC8091i = (AbstractC8091i) this.f6488i;
                    AbstractC8209n.m35242b(obj);
                } else {
                    if (i11 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    length = this.f6486e;
                    i10 = this.f6485d;
                    c1814a = (C1814a) this.f6484c;
                    strArr = (String[]) this.f6483b;
                    abstractC8091i2 = (AbstractC8091i) this.f6488i;
                    AbstractC8209n.m35242b(obj);
                }
                i10++;
                if (i10 < length) {
                    str = strArr[i10];
                    if (c1814a.m7049b().length() != 0) {
                        str = c1814a.m7049b() + "/" + str;
                    }
                    Sequence sequenceMo7046N = new C1814a(c1814a.f6478a, Uri.parse("asset:///" + str)).mo7046N();
                    this.f6488i = abstractC8091i2;
                    this.f6483b = strArr;
                    this.f6484c = c1814a;
                    this.f6485d = i10;
                    this.f6486e = length;
                    this.f6487f = 2;
                }
                return Unit.f30640a;
            }
            AbstractC8209n.m35242b(obj);
            abstractC8091i = (AbstractC8091i) this.f6488i;
            C1814a c1814a2 = C1814a.this;
            this.f6488i = abstractC8091i;
            this.f6487f = 1;
            if (C1814a.this.isDirectory() && (list = C1814a.this.f6478a.getAssets().list(C1814a.this.m7049b())) != null) {
                C1814a c1814a3 = C1814a.this;
                abstractC8091i2 = abstractC8091i;
                length = list.length;
                c1814a = c1814a3;
                i10 = 0;
                strArr = list;
                if (i10 < length) {
                    str = strArr[i10];
                    if (c1814a.m7049b().length() != 0) {
                        str = c1814a.m7049b() + "/" + str;
                    }
                    Sequence sequenceMo7046N2 = new C1814a(c1814a.f6478a, Uri.parse("asset:///" + str)).mo7046N();
                    this.f6488i = abstractC8091i2;
                    this.f6483b = strArr;
                    this.f6484c = c1814a;
                    this.f6485d = i10;
                    this.f6486e = length;
                    this.f6487f = 2;
                }
            }
            return Unit.f30640a;
        }
    }

    public C1814a(Context context, Uri uri) {
        String strF1;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.f6478a = context;
        this.f6479b = uri;
        String path = mo7048P().getPath();
        if (path != null && (strF1 = StringsKt.m34895f1(path, '/')) != null) {
            this.f6480c = strF1;
            this.f6482e = new AbstractC1527a.a(this);
        } else {
            throw new IllegalArgumentException("Invalid asset URI: " + mo7048P());
        }
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: C */
    public InputStream mo7035C() throws IOException {
        InputStream inputStreamOpen = this.f6478a.getAssets().open(this.f6480c);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
        return inputStreamOpen;
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: D */
    public Object mo7036D(C1530d c1530d, InterfaceC8486c interfaceC8486c) {
        return InterfaceC1820g.a.m7061a(this, c1530d, interfaceC8486c);
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: E */
    public ParcelFileDescriptor mo7037E(String str) {
        return InterfaceC1820g.a.m7063c(this, str);
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: F */
    public Uri mo7038F(C2676d appContext) throws IOException {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        InputStream inputStreamMo7035C = mo7035C();
        try {
            File file = new File(this.f6478a.getCacheDir(), "expo_shared_assets/" + getFileName());
            File parentFile = file.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                AbstractC9147b.m39311b(inputStreamMo7035C, fileOutputStream, 0, 2, null);
                AbstractC9148c.m39313a(fileOutputStream, null);
                Uri uriMo7038F = new C1817d(Uri.fromFile(file)).mo7038F(appContext);
                this.f6481d = uriMo7038F;
                AbstractC9148c.m39313a(inputStreamMo7035C, null);
                return uriMo7038F;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC9148c.m39313a(fileOutputStream, th);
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

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: G */
    public InterfaceC1820g mo7039G(String displayName) {
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        throw new UnsupportedOperationException("Asset directories are not writable and cannot be created");
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: H */
    public Object mo7040H(C1530d c1530d, InterfaceC8486c interfaceC8486c) {
        return InterfaceC1820g.a.m7062b(this, c1530d, interfaceC8486c);
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: I */
    public OutputStream mo7041I(boolean z10) {
        throw new UnsupportedOperationException("Asset files are not writable");
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: J */
    public List mo7042J() throws IOException {
        String[] list = this.f6478a.getAssets().list(this.f6480c);
        if (list == null) {
            return CollectionsKt.m34527m();
        }
        ArrayList arrayList = new ArrayList(list.length);
        for (String str : list) {
            if (this.f6480c.length() != 0) {
                str = this.f6480c + "/" + str;
            }
            arrayList.add(new C1814a(this.f6478a, Uri.parse("asset:///" + str)));
        }
        return arrayList;
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: K */
    public AbstractC1527a mo7043K() {
        return this.f6482e;
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: L */
    public InterfaceC1820g mo7044L(String mimeType, String displayName) {
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        throw new UnsupportedOperationException("Asset files are not writable and cannot be created");
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: M */
    public boolean mo7045M() {
        throw new UnsupportedOperationException("Asset files are not writable and cannot be deleted");
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: N */
    public Sequence mo7046N() {
        return AbstractC8092j.m34769b(new a(null));
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: O */
    public Long mo7047O() {
        return null;
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: P */
    public Uri mo7048P() {
        return this.f6479b;
    }

    /* JADX INFO: renamed from: b */
    public final String m7049b() {
        return this.f6480c;
    }

    @Override // p175O6.InterfaceC1820g
    public boolean delete() {
        throw new UnsupportedOperationException("Asset files are not writable and cannot be deleted");
    }

    @Override // p175O6.InterfaceC1820g
    public boolean exists() {
        return isDirectory() || isFile();
    }

    @Override // p175O6.InterfaceC1820g
    public Long getCreationTime() {
        return null;
    }

    @Override // p175O6.InterfaceC1820g
    public String getFileName() {
        return mo7048P().getLastPathSegment();
    }

    @Override // p175O6.InterfaceC1820g
    public String getType() {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(mo7048P().toString());
        Intrinsics.m34619d(fileExtensionFromUrl);
        if (fileExtensionFromUrl.length() <= 0) {
            return null;
        }
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String lowerCase = fileExtensionFromUrl.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return singleton.getMimeTypeFromExtension(lowerCase);
    }

    @Override // p175O6.InterfaceC1820g
    public boolean isDirectory() throws IOException {
        String[] list = this.f6478a.getAssets().list(this.f6480c);
        if (list != null) {
            if (!(list.length == 0)) {
                return true;
            }
        }
        return false;
    }

    @Override // p175O6.InterfaceC1820g
    public boolean isFile() {
        Object objM35233b;
        try {
            C8208m.a aVar = C8208m.f31136b;
            AbstractC9148c.m39313a(this.f6478a.getAssets().open(this.f6480c), null);
            objM35233b = C8208m.m35233b(Boolean.TRUE);
        } catch (Throwable th) {
            C8208m.a aVar2 = C8208m.f31136b;
            objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
        }
        if (C8208m.m35235d(objM35233b) != null) {
            objM35233b = Boolean.FALSE;
        }
        return ((Boolean) objM35233b).booleanValue();
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0052 A[Catch: all -> 0x005d, LOOP:0: B:23:0x004b->B:25:0x0052, LOOP_END, TryCatch #3 {all -> 0x005d, blocks: (B:22:0x0048, B:23:0x004b, B:25:0x0052, B:26:0x0055), top: B:43:0x0048, outer: #1 }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0055 A[SYNTHETIC] */
    @Override // p175O6.InterfaceC1820g
    public long length() {
        InputStream inputStreamOpen;
        byte[] bArr;
        long j10;
        int i10;
        try {
            try {
                try {
                    C8208m.a aVar = C8208m.f31136b;
                    AssetFileDescriptor assetFileDescriptorOpenFd = this.f6478a.getAssets().openFd(this.f6480c);
                    try {
                        long length = assetFileDescriptorOpenFd.getLength();
                        if (length > 0) {
                            AbstractC9148c.m39313a(assetFileDescriptorOpenFd, null);
                            return length;
                        }
                        Unit unit = Unit.f30640a;
                        AbstractC9148c.m39313a(assetFileDescriptorOpenFd, null);
                        C8208m.m35233b(Unit.f30640a);
                        inputStreamOpen = this.f6478a.getAssets().open(this.f6480c);
                        bArr = new byte[8192];
                        j10 = 0;
                        while (true) {
                            i10 = inputStreamOpen.read(bArr);
                            if (i10 != -1) {
                                Unit unit2 = Unit.f30640a;
                                AbstractC9148c.m39313a(inputStreamOpen, null);
                                return j10;
                            }
                            j10 += (long) i10;
                        }
                        while (true) {
                            i10 = inputStreamOpen.read(bArr);
                            if (i10 != -1) {
                                Unit unit3 = Unit.f30640a;
                                AbstractC9148c.m39313a(inputStreamOpen, null);
                                return j10;
                            }
                            j10 += (long) i10;
                            C8208m.a aVar2 = C8208m.f31136b;
                            C8208m.m35233b(AbstractC8209n.m35241a(th));
                            return 0L;
                        }
                    } catch (Throwable th) {
                        try {
                            throw th;
                        } catch (Throwable th2) {
                            AbstractC9148c.m39313a(assetFileDescriptorOpenFd, th);
                            throw th2;
                        }
                    }
                } catch (Throwable th3) {
                    C8208m.a aVar3 = C8208m.f31136b;
                    C8208m.m35233b(AbstractC8209n.m35241a(th3));
                }
                bArr = new byte[8192];
                j10 = 0;
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    AbstractC9148c.m39313a(inputStreamOpen, th4);
                    throw th5;
                }
            }
            inputStreamOpen = this.f6478a.getAssets().open(this.f6480c);
        } catch (Throwable th6) {
            C8208m.a aVar4 = C8208m.f31136b;
            C8208m.m35233b(AbstractC8209n.m35241a(th6));
            return 0L;
        }
        C8208m.a aVar5 = C8208m.f31136b;
        C8208m.m35233b(AbstractC8209n.m35241a(th3));
    }
}
