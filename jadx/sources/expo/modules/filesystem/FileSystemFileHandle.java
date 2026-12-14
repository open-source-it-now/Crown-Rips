package expo.modules.filesystem;

import android.content.ContentResolver;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import com.appsflyer.AppsFlyerProperties;
import com.google.firebase.messaging.Constants;
import expo.modules.kotlin.sharedobjects.SharedRef;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import p139L6.C1325G;
import p139L6.C1327I;
import p357d7.C6025f;
import p357d7.C6026g;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0015\u0018\u0000 $2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00060\u0003j\u0002`\u0004:\u0001%B\u0019\b\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ\u0015\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u0011¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001b\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR(\u0010!\u001a\u0004\u0018\u00010\u000f2\b\u0010\u001c\u001a\u0004\u0018\u00010\u000f8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u0013\u0010#\u001a\u0004\u0018\u00010\u000f8F¢\u0006\u0006\u001a\u0004\b\"\u0010\u001e¨\u0006&"}, m34231d2 = {"Lexpo/modules/filesystem/FileSystemFileHandle;", "Lexpo/modules/kotlin/sharedobjects/SharedRef;", "Ljava/nio/channels/FileChannel;", "Ljava/lang/AutoCloseable;", "Lkotlin/AutoCloseable;", AppsFlyerProperties.CHANNEL, "Lexpo/modules/filesystem/FileMode;", "mode", "<init>", "(Ljava/nio/channels/FileChannel;Lexpo/modules/filesystem/FileMode;)V", "", "k1", "()V", "Y0", "close", "", "length", "", "v1", "(J)[B", Constants.ScionAnalytics.MessageType.DATA_MESSAGE, "write", "([B)V", "e", "Lexpo/modules/filesystem/FileMode;", "f", "Ljava/nio/channels/FileChannel;", "fileChannel", "value", "m1", "()Ljava/lang/Long;", "H1", "(Ljava/lang/Long;)V", "offset", "q1", "size", "i", "a", "expo-file-system_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class FileSystemFileHandle extends SharedRef<FileChannel> implements AutoCloseable {

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    private final FileMode mode;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    private final FileChannel fileChannel;

    /* JADX INFO: renamed from: expo.modules.filesystem.FileSystemFileHandle$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class Companion {

        /* JADX INFO: renamed from: expo.modules.filesystem.FileSystemFileHandle$a$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f23780a;

            static {
                int[] iArr = new int[FileMode.values().length];
                try {
                    iArr[FileMode.APPEND.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[FileMode.TRUNCATE.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[FileMode.READ.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[FileMode.WRITE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f23780a = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final FileSystemFileHandle m26770a(Uri uri, FileMode mode, ContentResolver contentResolver) throws C6026g, C6025f, FileNotFoundException {
            FileChannel channel;
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(mode, "mode");
            Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(uri, mode.getDescriptor());
            DefaultConstructorMarker defaultConstructorMarker = null;
            if (parcelFileDescriptorOpenFileDescriptor == null) {
                throw new C6026g("Could not open file descriptor for uri: " + uri, null, 2, null);
            }
            int i10 = a.f23780a[mode.ordinal()];
            if (i10 == 1 || i10 == 2) {
                channel = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).getChannel();
            } else if (i10 != 3) {
                if (i10 != 4) {
                    throw new C6025f("Unsupported file mode: '" + mode + "'", null, 2, null);
                }
                channel = new FileOutputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).getChannel();
            } else {
                channel = new FileInputStream(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor()).getChannel();
            }
            Intrinsics.m34619d(channel);
            return new FileSystemFileHandle(channel, mode, defaultConstructorMarker);
        }

        /* JADX INFO: renamed from: b */
        public final FileSystemFileHandle m26771b(File file, FileMode mode) throws IOException {
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(mode, "mode");
            FileChannel channel = new RandomAccessFile(file, mode.getRafMode()).getChannel();
            int i10 = a.f23780a[mode.ordinal()];
            if (i10 == 1) {
                channel.position(channel.size());
            } else if (i10 != 2) {
                Unit unit = Unit.f30640a;
            } else {
                channel.truncate(0L);
            }
            Intrinsics.m34619d(channel);
            return new FileSystemFileHandle(channel, mode, null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ FileSystemFileHandle(FileChannel fileChannel, FileMode fileMode, DefaultConstructorMarker defaultConstructorMarker) {
        this(fileChannel, fileMode);
    }

    /* JADX INFO: renamed from: k1 */
    private final void m26765k1() throws C1325G {
        if (!this.fileChannel.isOpen()) {
            throw new C1325G("file handle is closed");
        }
    }

    /* JADX INFO: renamed from: H1 */
    public final void m26766H1(Long l10) throws IOException {
        if (l10 == null) {
            return;
        }
        this.fileChannel.position(l10.longValue());
    }

    @Override // expo.modules.kotlin.sharedobjects.SharedObject
    /* JADX INFO: renamed from: Y0 */
    public void mo26741Y0() throws IOException {
        close();
    }

    @Override // java.lang.AutoCloseable
    public void close() throws IOException {
        this.fileChannel.close();
    }

    /* JADX INFO: renamed from: m1 */
    public final Long m26767m1() {
        try {
            return Long.valueOf(this.fileChannel.position());
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: q1 */
    public final Long m26768q1() {
        try {
            return Long.valueOf(this.fileChannel.size());
        } catch (Exception unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: v1 */
    public final byte[] m26769v1(long length) throws C1325G, C6026g {
        m26765k1();
        this.mode.ensureCanRead();
        try {
            int iH = (int) AbstractC8056f.m34713h(Math.min(length, this.fileChannel.size() - this.fileChannel.position()), 2147483647L);
            int i10 = 0;
            if (iH <= 0) {
                return new byte[0];
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(iH);
            while (i10 < iH) {
                int i11 = this.fileChannel.read(byteBufferAllocate);
                if (i11 == -1) {
                    break;
                }
                i10 += i11;
            }
            byte[] bArrArray = byteBufferAllocate.array();
            Intrinsics.checkNotNullExpressionValue(bArrArray, "array(...)");
            return bArrArray;
        } catch (Exception e10) {
            String message = e10.getMessage();
            if (message == null) {
                message = "unknown error";
            }
            throw new C1325G(message);
        }
    }

    public final void write(byte[] data) throws C1325G, C6026g, C1327I {
        Intrinsics.checkNotNullParameter(data, "data");
        m26765k1();
        this.mode.ensureCanWrite();
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(data);
            while (byteBufferWrap.hasRemaining()) {
                this.fileChannel.write(byteBufferWrap);
            }
        } catch (Exception e10) {
            String message = e10.getMessage();
            if (message == null) {
                message = "unknown error";
            }
            throw new C1327I(message);
        }
    }

    private FileSystemFileHandle(FileChannel fileChannel, FileMode fileMode) {
        super(fileChannel, null, 2, null);
        this.mode = fileMode;
        this.fileChannel = (FileChannel) getRef();
    }
}
