package p541s0;

import android.database.AbstractWindowedCursor;
import android.database.Cursor;
import android.os.CancellationSignal;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.FileChannel;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p516q0.AbstractC8675q;
import p565u0.InterfaceC9093g;
import p565u0.InterfaceC9096j;
import p573u8.AbstractC9148c;

/* JADX INFO: renamed from: s0.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC8902b {
    /* JADX INFO: renamed from: a */
    public static final void m38040a(InterfaceC9093g db2) throws IOException {
        Intrinsics.checkNotNullParameter(db2, "db");
        List listC = CollectionsKt.m34517c();
        Cursor cursorMo37248F0 = db2.mo37248F0("SELECT name FROM sqlite_master WHERE type = 'trigger'");
        while (cursorMo37248F0.moveToNext()) {
            try {
                listC.add(cursorMo37248F0.getString(0));
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    AbstractC9148c.m39313a(cursorMo37248F0, th);
                    throw th2;
                }
            }
        }
        Unit unit = Unit.f30640a;
        AbstractC9148c.m39313a(cursorMo37248F0, null);
        for (String triggerName : CollectionsKt.m34515a(listC)) {
            Intrinsics.checkNotNullExpressionValue(triggerName, "triggerName");
            if (StringsKt.m35015K(triggerName, "room_fts_content_sync_", false, 2, null)) {
                db2.mo37251L("DROP TRIGGER IF EXISTS " + triggerName);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Cursor m38041b(AbstractC8675q db2, InterfaceC9096j sqLiteQuery, boolean z10, CancellationSignal cancellationSignal) {
        Intrinsics.checkNotNullParameter(db2, "db");
        Intrinsics.checkNotNullParameter(sqLiteQuery, "sqLiteQuery");
        Cursor cursorM37317z = db2.m37317z(sqLiteQuery, cancellationSignal);
        if (!z10 || !(cursorM37317z instanceof AbstractWindowedCursor)) {
            return cursorM37317z;
        }
        AbstractWindowedCursor abstractWindowedCursor = (AbstractWindowedCursor) cursorM37317z;
        int count = abstractWindowedCursor.getCount();
        return (abstractWindowedCursor.hasWindow() ? abstractWindowedCursor.getWindow().getNumRows() : count) < count ? AbstractC8901a.m38036a(cursorM37317z) : cursorM37317z;
    }

    /* JADX INFO: renamed from: c */
    public static final int m38042c(File databaseFile) throws IOException {
        Intrinsics.checkNotNullParameter(databaseFile, "databaseFile");
        FileChannel channel = new FileInputStream(databaseFile).getChannel();
        try {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(4);
            channel.tryLock(60L, 4L, true);
            channel.position(60L);
            if (channel.read(byteBufferAllocate) != 4) {
                throw new IOException("Bad database header, unable to read 4 bytes at offset 60");
            }
            byteBufferAllocate.rewind();
            int i10 = byteBufferAllocate.getInt();
            AbstractC9148c.m39313a(channel, null);
            return i10;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                AbstractC9148c.m39313a(channel, th);
                throw th2;
            }
        }
    }
}
