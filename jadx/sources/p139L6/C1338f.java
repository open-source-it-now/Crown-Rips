package p139L6;

import android.content.ClipData;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import expo.modules.filesystem.FileSystemDirectory;
import expo.modules.filesystem.FileSystemFile;
import expo.modules.filesystem.FileSystemPath;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p283X6.InterfaceC2832d;
import p434j7.InterfaceC7776a;
import p462l8.C8206k;

/* JADX INFO: renamed from: L6.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1338f implements InterfaceC2832d {

    /* JADX INFO: renamed from: a */
    private final InterfaceC7776a f4365a;

    /* JADX INFO: renamed from: L6.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f4366a;

        static {
            int[] iArr = new int[EnumC1319A.values().length];
            try {
                iArr[EnumC1319A.DIRECTORY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC1319A.FILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f4366a = iArr;
        }
    }

    public C1338f(InterfaceC7776a appContextProvider) {
        Intrinsics.checkNotNullParameter(appContextProvider, "appContextProvider");
        this.f4365a = appContextProvider;
    }

    /* JADX INFO: renamed from: d */
    private final ContentResolver m4944d() {
        Context contextM10378z = this.f4365a.mo29572a().m10378z();
        if (contextM10378z == null) {
            throw new IllegalArgumentException("React Application Context is null");
        }
        ContentResolver contentResolver = contextM10378z.getContentResolver();
        Intrinsics.checkNotNullExpressionValue(contentResolver, "getContentResolver(...)");
        return contentResolver;
    }

    @Override // p283X6.InterfaceC2832d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public Intent mo4946b(Context context, C1339g input) {
        Intent intent;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        if (input.m4952d() == EnumC1319A.FILE) {
            intent = new Intent("android.intent.action.OPEN_DOCUMENT");
            String str = (String) CollectionsKt.firstOrNull(input.m4950b());
            if (str == null) {
                str = "*/*";
            }
            intent.setType(str);
            if (input.m4950b().size() > 1) {
                intent.putExtra("android.intent.extra.MIME_TYPES", (String[]) input.m4950b().toArray(new String[0]));
            }
            intent.putExtra("android.intent.extra.ALLOW_MULTIPLE", input.m4951c());
        } else {
            intent = new Intent("android.intent.action.OPEN_DOCUMENT_TREE");
        }
        intent.putExtra("android.provider.extra.INITIAL_URI", input.m4949a());
        return intent;
    }

    @Override // p283X6.InterfaceC2832d
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public AbstractC1340h mo4945a(C1339g input, int i10, Intent intent) {
        FileSystemPath fileSystemDirectory;
        Object fileSystemDirectory2;
        Intrinsics.checkNotNullParameter(input, "input");
        if (i10 == 0 || intent == null) {
            return AbstractC1340h.a.f4371a;
        }
        int flags = intent.getFlags() & 3;
        if (intent.getClipData() == null) {
            Uri data = intent.getData();
            if (data != null) {
                m4944d().takePersistableUriPermission(data, flags);
            } else {
                data = null;
            }
            int i11 = a.f4366a[input.m4952d().ordinal()];
            if (i11 == 1) {
                if (data == null) {
                    data = Uri.EMPTY;
                }
                Intrinsics.m34619d(data);
                fileSystemDirectory2 = new FileSystemDirectory(data);
            } else {
                if (i11 != 2) {
                    throw new C8206k();
                }
                if (data == null) {
                    data = Uri.EMPTY;
                }
                Intrinsics.m34619d(data);
                fileSystemDirectory2 = new FileSystemFile(data);
            }
            return new AbstractC1340h.b(CollectionsKt.m34519e(fileSystemDirectory2));
        }
        ArrayList arrayList = new ArrayList();
        ClipData clipData = intent.getClipData();
        Intrinsics.m34619d(clipData);
        int itemCount = clipData.getItemCount();
        for (int i12 = 0; i12 < itemCount; i12++) {
            ClipData clipData2 = intent.getClipData();
            Intrinsics.m34619d(clipData2);
            Uri uri = clipData2.getItemAt(i12).getUri();
            if (uri != null) {
                m4944d().takePersistableUriPermission(uri, flags);
                int i13 = a.f4366a[input.m4952d().ordinal()];
                if (i13 == 1) {
                    fileSystemDirectory = new FileSystemDirectory(uri);
                } else {
                    if (i13 != 2) {
                        throw new C8206k();
                    }
                    fileSystemDirectory = new FileSystemFile(uri);
                }
                arrayList.add(fileSystemDirectory);
            }
        }
        return new AbstractC1340h.b(arrayList);
    }
}
