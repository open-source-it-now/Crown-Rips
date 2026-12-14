package androidx.loader.content;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.Arrays;
import p096I.C0899d;
import p096I.C0906k;
import p627z.AbstractC9470a;

/* JADX INFO: renamed from: androidx.loader.content.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3769b extends AbstractC3768a {

    /* JADX INFO: renamed from: a */
    private final AbstractC3770c.a f14988a;

    /* JADX INFO: renamed from: b */
    private Uri f14989b;

    /* JADX INFO: renamed from: c */
    private String[] f14990c;

    /* JADX INFO: renamed from: d */
    private String f14991d;

    /* JADX INFO: renamed from: e */
    private String[] f14992e;

    /* JADX INFO: renamed from: f */
    private String f14993f;

    /* JADX INFO: renamed from: g */
    private Cursor f14994g;

    /* JADX INFO: renamed from: h */
    private C0899d f14995h;

    public C3769b(Context context, Uri uri, String[] strArr, String str, String[] strArr2, String str2) {
        super(context);
        this.f14988a = new AbstractC3770c.a();
        this.f14989b = uri;
        this.f14990c = strArr;
        this.f14991d = str;
        this.f14992e = strArr2;
        this.f14993f = str2;
    }

    @Override // androidx.loader.content.AbstractC3770c
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void deliverResult(Cursor cursor) {
        if (isReset()) {
            if (cursor != null) {
                cursor.close();
                return;
            }
            return;
        }
        Cursor cursor2 = this.f14994g;
        this.f14994g = cursor;
        if (isStarted()) {
            super.deliverResult(cursor);
        }
        if (cursor2 == null || cursor2 == cursor || cursor2.isClosed()) {
            return;
        }
        cursor2.close();
    }

    @Override // androidx.loader.content.AbstractC3768a
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Cursor loadInBackground() {
        synchronized (this) {
            if (isLoadInBackgroundCanceled()) {
                throw new C0906k();
            }
            this.f14995h = new C0899d();
        }
        try {
            Cursor cursorM40250a = AbstractC9470a.m40250a(getContext().getContentResolver(), this.f14989b, this.f14990c, this.f14991d, this.f14992e, this.f14993f, this.f14995h);
            if (cursorM40250a != null) {
                try {
                    cursorM40250a.getCount();
                    cursorM40250a.registerContentObserver(this.f14988a);
                } catch (RuntimeException e10) {
                    cursorM40250a.close();
                    throw e10;
                }
            }
            synchronized (this) {
                this.f14995h = null;
            }
            return cursorM40250a;
        } catch (Throwable th) {
            synchronized (this) {
                this.f14995h = null;
                throw th;
            }
        }
    }

    @Override // androidx.loader.content.AbstractC3768a
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onCanceled(Cursor cursor) {
        if (cursor == null || cursor.isClosed()) {
            return;
        }
        cursor.close();
    }

    @Override // androidx.loader.content.AbstractC3768a
    public void cancelLoadInBackground() {
        super.cancelLoadInBackground();
        synchronized (this) {
            try {
                C0899d c0899d = this.f14995h;
                if (c0899d != null) {
                    c0899d.m3441a();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // androidx.loader.content.AbstractC3768a, androidx.loader.content.AbstractC3770c
    public void dump(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        super.dump(str, fileDescriptor, printWriter, strArr);
        printWriter.print(str);
        printWriter.print("mUri=");
        printWriter.println(this.f14989b);
        printWriter.print(str);
        printWriter.print("mProjection=");
        printWriter.println(Arrays.toString(this.f14990c));
        printWriter.print(str);
        printWriter.print("mSelection=");
        printWriter.println(this.f14991d);
        printWriter.print(str);
        printWriter.print("mSelectionArgs=");
        printWriter.println(Arrays.toString(this.f14992e));
        printWriter.print(str);
        printWriter.print("mSortOrder=");
        printWriter.println(this.f14993f);
        printWriter.print(str);
        printWriter.print("mCursor=");
        printWriter.println(this.f14994g);
    }

    @Override // androidx.loader.content.AbstractC3770c
    protected void onReset() {
        super.onReset();
        onStopLoading();
        Cursor cursor = this.f14994g;
        if (cursor != null && !cursor.isClosed()) {
            this.f14994g.close();
        }
        this.f14994g = null;
    }

    @Override // androidx.loader.content.AbstractC3770c
    protected void onStartLoading() {
        Cursor cursor = this.f14994g;
        if (cursor != null) {
            deliverResult(cursor);
        }
        if (takeContentChanged() || this.f14994g == null) {
            forceLoad();
        }
    }

    @Override // androidx.loader.content.AbstractC3770c
    protected void onStopLoading() {
        cancelLoad();
    }
}
