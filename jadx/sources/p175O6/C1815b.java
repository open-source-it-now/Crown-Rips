package p175O6;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.webkit.MimeTypeMap;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.AbstractC8092j;
import kotlin.sequences.Sequence;
import kotlin.text.StringsKt;
import p151M6.AbstractC1527a;
import p151M6.C1530d;
import p259V6.C2676d;
import p357d7.C6026g;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p573u8.AbstractC9148c;

/* JADX INFO: renamed from: O6.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1815b implements InterfaceC1820g {

    /* JADX INFO: renamed from: a */
    private final Context f6490a;

    /* JADX INFO: renamed from: b */
    private final Uri f6491b;

    /* JADX INFO: renamed from: c */
    private final Long f6492c;

    /* JADX INFO: renamed from: d */
    private final AbstractC1527a f6493d;

    public C1815b(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.f6490a = context;
        this.f6491b = uri;
        this.f6493d = new AbstractC1527a.b(this);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0043  */
    /* JADX INFO: renamed from: a */
    private final String m7051a(String str) {
        Object objM35233b;
        String string;
        try {
            C8208m.a aVar = C8208m.f31136b;
            Cursor cursorQuery = this.f6490a.getContentResolver().query(mo7048P(), new String[]{str}, null, null, null);
            if (cursorQuery != null) {
                try {
                    Cursor cursor = cursorQuery.moveToFirst() ? cursorQuery : null;
                    if (cursor != null) {
                        Integer numValueOf = Integer.valueOf(cursor.getColumnIndex(str));
                        if (numValueOf.intValue() < 0) {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            string = cursor.getString(numValueOf.intValue());
                        } else {
                            string = null;
                        }
                    } else {
                        string = null;
                    }
                    AbstractC9148c.m39313a(cursorQuery, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC9148c.m39313a(cursorQuery, th);
                        throw th2;
                    }
                }
            } else {
                string = null;
            }
            objM35233b = C8208m.m35233b(string);
        } catch (Throwable th3) {
            C8208m.a aVar2 = C8208m.f31136b;
            objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th3));
        }
        return (String) (C8208m.m35237f(objM35233b) ? null : objM35233b);
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: C */
    public InputStream mo7035C() throws C6026g, FileNotFoundException {
        InputStream inputStreamOpenInputStream = this.f6490a.getContentResolver().openInputStream(mo7048P());
        if (inputStreamOpenInputStream != null) {
            return inputStreamOpenInputStream;
        }
        throw new C6026g("Unable to open input stream for URI: " + mo7048P(), null, 2, null);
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
            objM35233b = C8208m.m35233b(this.f6490a.getContentResolver().openFileDescriptor(mo7048P(), mode));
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
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        throw new UnsupportedOperationException("Cannot create directories in generic content provider: " + mo7048P());
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: H */
    public Object mo7040H(C1530d c1530d, InterfaceC8486c interfaceC8486c) {
        return InterfaceC1820g.a.m7062b(this, c1530d, interfaceC8486c);
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: I */
    public OutputStream mo7041I(boolean z10) throws C6026g, FileNotFoundException {
        OutputStream outputStreamOpenOutputStream = this.f6490a.getContentResolver().openOutputStream(mo7048P());
        if (outputStreamOpenOutputStream != null) {
            return outputStreamOpenOutputStream;
        }
        throw new C6026g("Unable to open output stream for URI: " + mo7048P(), null, 2, null);
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: J */
    public List mo7042J() {
        return CollectionsKt.m34527m();
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: K */
    public AbstractC1527a mo7043K() {
        return this.f6493d;
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: L */
    public InterfaceC1820g mo7044L(String mimeType, String displayName) {
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(displayName, "displayName");
        throw new UnsupportedOperationException("Cannot create files in generic content provider: " + mo7048P());
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: M */
    public boolean mo7045M() {
        throw new UnsupportedOperationException("Cannot delete from generic content provider: " + mo7048P());
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: N */
    public Sequence mo7046N() {
        return AbstractC8092j.m34786s(this);
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: O */
    public Long mo7047O() {
        return null;
    }

    @Override // p175O6.InterfaceC1820g
    /* JADX INFO: renamed from: P */
    public Uri mo7048P() {
        return this.f6491b;
    }

    @Override // p175O6.InterfaceC1820g
    public boolean delete() {
        throw new UnsupportedOperationException("Cannot delete from generic content provider: " + mo7048P());
    }

    @Override // p175O6.InterfaceC1820g
    public boolean exists() {
        Object objM35233b;
        Boolean bool;
        try {
            C8208m.a aVar = C8208m.f31136b;
            InputStream inputStreamOpenInputStream = this.f6490a.getContentResolver().openInputStream(mo7048P());
            if (inputStreamOpenInputStream != null) {
                try {
                    bool = Boolean.TRUE;
                    AbstractC9148c.m39313a(inputStreamOpenInputStream, null);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        AbstractC9148c.m39313a(inputStreamOpenInputStream, th);
                        throw th2;
                    }
                }
            } else {
                bool = null;
            }
            objM35233b = C8208m.m35233b(bool);
        } catch (Throwable th3) {
            C8208m.a aVar2 = C8208m.f31136b;
            objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th3));
        }
        Boolean bool2 = (Boolean) (C8208m.m35237f(objM35233b) ? null : objM35233b);
        if (bool2 != null) {
            return bool2.booleanValue();
        }
        return false;
    }

    @Override // p175O6.InterfaceC1820g
    public Long getCreationTime() {
        return this.f6492c;
    }

    @Override // p175O6.InterfaceC1820g
    public String getFileName() {
        String strM7051a = m7051a("_display_name");
        return strM7051a == null ? mo7048P().getLastPathSegment() : strM7051a;
    }

    @Override // p175O6.InterfaceC1820g
    public String getType() {
        String type = this.f6490a.getContentResolver().getType(mo7048P());
        if (type != null) {
            return type;
        }
        String fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(mo7048P().toString());
        if (fileExtensionFromUrl == null || fileExtensionFromUrl.length() == 0) {
            fileExtensionFromUrl = null;
        }
        if (fileExtensionFromUrl == null) {
            return null;
        }
        MimeTypeMap singleton = MimeTypeMap.getSingleton();
        String lowerCase = fileExtensionFromUrl.toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        return singleton.getMimeTypeFromExtension(lowerCase);
    }

    @Override // p175O6.InterfaceC1820g
    public boolean isDirectory() {
        return false;
    }

    @Override // p175O6.InterfaceC1820g
    public boolean isFile() {
        return exists();
    }

    @Override // p175O6.InterfaceC1820g
    public long length() {
        Object objM35233b;
        Long lO;
        String strM7051a = m7051a("_size");
        if (strM7051a != null && (lO = StringsKt.m34841o(strM7051a)) != null) {
            return lO.longValue();
        }
        try {
            C8208m.a aVar = C8208m.f31136b;
            InputStream inputStreamMo7035C = mo7035C();
            try {
                byte[] bArr = new byte[8192];
                long j10 = 0;
                while (true) {
                    int i10 = inputStreamMo7035C.read(bArr);
                    if (i10 == -1) {
                        break;
                    }
                    j10 += (long) i10;
                }
                AbstractC9148c.m39313a(inputStreamMo7035C, null);
                objM35233b = C8208m.m35233b(Long.valueOf(j10));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC9148c.m39313a(inputStreamMo7035C, th);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            C8208m.a aVar2 = C8208m.f31136b;
            objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th3));
        }
        Long l10 = (Long) (C8208m.m35237f(objM35233b) ? null : objM35233b);
        if (l10 != null) {
            return l10.longValue();
        }
        return 0L;
    }
}
