package p516q0;

import android.content.Context;
import android.content.Intent;
import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;
import p565u0.InterfaceC9094h;

/* JADX INFO: renamed from: q0.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C8664f {

    /* JADX INFO: renamed from: a */
    public final Context f32554a;

    /* JADX INFO: renamed from: b */
    public final String f32555b;

    /* JADX INFO: renamed from: c */
    public final InterfaceC9094h.c f32556c;

    /* JADX INFO: renamed from: d */
    public final AbstractC8675q.e f32557d;

    /* JADX INFO: renamed from: e */
    public final List f32558e;

    /* JADX INFO: renamed from: f */
    public final boolean f32559f;

    /* JADX INFO: renamed from: g */
    public final AbstractC8675q.d f32560g;

    /* JADX INFO: renamed from: h */
    public final Executor f32561h;

    /* JADX INFO: renamed from: i */
    public final Executor f32562i;

    /* JADX INFO: renamed from: j */
    public final Intent f32563j;

    /* JADX INFO: renamed from: k */
    public final boolean f32564k;

    /* JADX INFO: renamed from: l */
    public final boolean f32565l;

    /* JADX INFO: renamed from: m */
    private final Set f32566m;

    /* JADX INFO: renamed from: n */
    public final String f32567n;

    /* JADX INFO: renamed from: o */
    public final File f32568o;

    /* JADX INFO: renamed from: p */
    public final Callable f32569p;

    /* JADX INFO: renamed from: q */
    public final List f32570q;

    /* JADX INFO: renamed from: r */
    public final List f32571r;

    /* JADX INFO: renamed from: s */
    public final boolean f32572s;

    public C8664f(Context context, String str, InterfaceC9094h.c sqliteOpenHelperFactory, AbstractC8675q.e migrationContainer, List list, boolean z10, AbstractC8675q.d journalMode, Executor queryExecutor, Executor transactionExecutor, Intent intent, boolean z11, boolean z12, Set set, String str2, File file, Callable callable, AbstractC8675q.f fVar, List typeConverters, List autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sqliteOpenHelperFactory, "sqliteOpenHelperFactory");
        Intrinsics.checkNotNullParameter(migrationContainer, "migrationContainer");
        Intrinsics.checkNotNullParameter(journalMode, "journalMode");
        Intrinsics.checkNotNullParameter(queryExecutor, "queryExecutor");
        Intrinsics.checkNotNullParameter(transactionExecutor, "transactionExecutor");
        Intrinsics.checkNotNullParameter(typeConverters, "typeConverters");
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        this.f32554a = context;
        this.f32555b = str;
        this.f32556c = sqliteOpenHelperFactory;
        this.f32557d = migrationContainer;
        this.f32558e = list;
        this.f32559f = z10;
        this.f32560g = journalMode;
        this.f32561h = queryExecutor;
        this.f32562i = transactionExecutor;
        this.f32563j = intent;
        this.f32564k = z11;
        this.f32565l = z12;
        this.f32566m = set;
        this.f32567n = str2;
        this.f32568o = file;
        this.f32569p = callable;
        this.f32570q = typeConverters;
        this.f32571r = autoMigrationSpecs;
        this.f32572s = intent != null;
    }

    /* JADX INFO: renamed from: a */
    public boolean m37285a(int i10, int i11) {
        Set set;
        return (i10 <= i11 || !this.f32565l) && this.f32564k && ((set = this.f32566m) == null || !set.contains(Integer.valueOf(i10)));
    }
}
