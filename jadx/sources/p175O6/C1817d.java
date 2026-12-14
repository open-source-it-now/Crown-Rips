package p175O6;

import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.webkit.MimeTypeMap;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p452io.FileWalkDirection;
import kotlin.sequences.AbstractC8092j;
import kotlin.sequences.Sequence;
import kotlin.time.AbstractC8136b;
import kotlin.time.C8135a;
import p151M6.AbstractC1527a;
import p151M6.C1530d;
import p178O9.EnumC1888b;
import p259V6.C2676d;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p573u8.AbstractC9154i;
import p627z.AbstractC9472c;

/* JADX INFO: renamed from: O6.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1817d extends File implements InterfaceC1820g {

    /* JADX INFO: renamed from: a */
    private final Uri f6494a;

    /* JADX INFO: renamed from: b */
    private final AbstractC1527a f6495b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1817d(Uri uri) {
        super(URI.create(uri.toString()));
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.f6494a = uri;
        this.f6495b = new AbstractC1527a.c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final C1817d m7053c(File it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new C1817d(Uri.fromFile(it));
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: C */
    public InputStream mo7035C() {
        return new FileInputStream(this);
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
        int i10;
        Intrinsics.checkNotNullParameter(mode, "mode");
        try {
            C8208m.a aVar = C8208m.f31136b;
            if (Intrinsics.m34617b(mode, "r")) {
                i10 = 268435456;
            } else {
                if (!Intrinsics.m34617b(mode, "w")) {
                    return null;
                }
                i10 = 738197504;
            }
            objM35233b = C8208m.m35233b(ParcelFileDescriptor.open(this, i10));
        } catch (Throwable th) {
            C8208m.a aVar2 = C8208m.f31136b;
            objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
        }
        return (ParcelFileDescriptor) (C8208m.m35237f(objM35233b) ? null : objM35233b);
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: F */
    public Uri mo7038F(C2676d appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Uri uriM40286h = AbstractC9472c.m40286h(appContext.m10348D().getApplication(), appContext.m10348D().getApplication().getPackageName() + ".FileSystemFileProvider", this);
        Intrinsics.checkNotNullExpressionValue(uriM40286h, "getUriForFile(...)");
        return uriM40286h;
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: G */
    public InterfaceC1820g mo7039G(String displayName) {
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        File file = new File(this, displayName);
        file.mkdir();
        return new C1817d(Uri.fromFile(file));
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: H */
    public Object mo7040H(C1530d c1530d, InterfaceC8486c interfaceC8486c) {
        return InterfaceC1820g.a.m7062b(this, c1530d, interfaceC8486c);
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: I */
    public OutputStream mo7041I(boolean z10) {
        return new FileOutputStream(this, z10);
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: J */
    public List mo7042J() {
        File[] fileArrListFiles = super.listFiles();
        if (fileArrListFiles == null) {
            return CollectionsKt.m34527m();
        }
        ArrayList arrayList = new ArrayList(fileArrListFiles.length);
        for (File file : fileArrListFiles) {
            Intrinsics.m34619d(file);
            arrayList.add(new C1817d(Uri.fromFile(file)));
        }
        return arrayList;
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: K */
    public AbstractC1527a mo7043K() {
        return this.f6495b;
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: L */
    public InterfaceC1820g mo7044L(String mimeType, String displayName) throws IOException {
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        File file = new File(this, displayName);
        file.createNewFile();
        return new C1817d(Uri.fromFile(file));
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: M */
    public boolean mo7045M() {
        File[] fileArrListFiles;
        if (isDirectory() && (fileArrListFiles = listFiles()) != null) {
            for (File file : fileArrListFiles) {
                Intrinsics.m34619d(file);
                AbstractC9154i.m39345s(file);
            }
        }
        return super.delete();
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: N */
    public Sequence mo7046N() {
        return AbstractC8092j.m34795I(AbstractC9154i.m39341o(this, FileWalkDirection.TOP_DOWN), new Function1() { // from class: O6.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C1817d.m7053c((File) obj);
            }
        });
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: O */
    public /* bridge */ /* synthetic */ Long mo7047O() {
        return Long.valueOf(lastModified());
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: P */
    public Uri mo7048P() {
        return this.f6494a;
    }

    /* JADX INFO: renamed from: b */
    public InterfaceC1820g m7054b() {
        Uri uriFromFile;
        File parentFile = super.getParentFile();
        if (parentFile == null || (uriFromFile = Uri.fromFile(parentFile)) == null) {
            return null;
        }
        return new C1817d(uriFromFile);
    }

    @Override // p175O6.InterfaceC1820g
    public Long getCreationTime() throws IOException {
        String path = getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        Path path2 = Paths.get(path, new String[0]);
        Intrinsics.checkNotNullExpressionValue(path2, "get(...)");
        BasicFileAttributes attributes = Files.readAttributes(path2, (Class<BasicFileAttributes>) BasicFileAttributes.class, (LinkOption[]) Arrays.copyOf(new LinkOption[0], 0));
        Intrinsics.checkNotNullExpressionValue(attributes, "readAttributes(...)");
        C8135a.a aVar = C8135a.f30947b;
        return Long.valueOf(C8135a.m35044m(AbstractC8136b.m35070k(attributes.creationTime().toMillis(), EnumC1888b.MILLISECONDS)));
    }

    @Override // p175O6.InterfaceC1820g
    public String getFileName() {
        return super.getName();
    }

    @Override // p175O6.InterfaceC1820g
    public String getType() {
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(getPath());
        if (fileExtensionFromUrl == null) {
            return null;
        }
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String lowerCase = fileExtensionFromUrl.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return singleton.getMimeTypeFromExtension(lowerCase);
    }
}
