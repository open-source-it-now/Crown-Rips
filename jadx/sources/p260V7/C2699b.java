package p260V7;

import android.content.Context;
import expo.modules.updates.C6360d;
import expo.modules.updates.C6374g;
import expo.modules.updates.p375db.UpdatesDatabase;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Date;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p190P9.AbstractC1958P;
import p190P9.AbstractC1972W0;
import p190P9.C1995f0;
import p190P9.InterfaceC1956O;
import p200Q7.C2076a;
import p200Q7.C2079d;
import p272W7.C2766g;
import p284X7.InterfaceC2861q;
import p346c8.C4088a;
import p497o8.InterfaceC8486c;

/* JADX INFO: renamed from: V7.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2699b extends AbstractC2707j {

    /* JADX INFO: renamed from: w */
    public static final a f9513w = new a(null);

    /* JADX INFO: renamed from: t */
    private final C6360d f9514t;

    /* JADX INFO: renamed from: u */
    private final C2708k f9515u;

    /* JADX INFO: renamed from: v */
    private final boolean f9516v;

    /* JADX INFO: renamed from: V7.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    public /* synthetic */ C2699b(Context context, C6360d c6360d, C2766g c2766g, UpdatesDatabase updatesDatabase, File file, C2708k c2708k, boolean z10, InterfaceC1956O interfaceC1956O, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, c6360d, c2766g, updatesDatabase, file, c2708k, (i10 & 64) != 0 ? false : z10, (i10 & 128) != 0 ? AbstractC1958P.m7654a(AbstractC1972W0.m7680b(null, 1, null).plus(C1995f0.m7739b())) : interfaceC1956O);
    }

    @Override // p260V7.AbstractC2707j
    /* JADX INFO: renamed from: p */
    protected Object mo10455p(C2076a c2076a, File file, C6360d c6360d, C2079d c2079d, C2079d c2079d2, InterfaceC8486c interfaceC8486c) {
        if (!this.f9516v) {
            c2076a.m8027u(new Date());
            c2076a.m8001F(C4088a.f16794a.m18487a(c2076a));
            return new C2705h.a(c2076a, true);
        }
        String strM27264c = C6374g.f24218a.m27264c(c2076a);
        File file2 = new File(file, strM27264c);
        if (this.f9515u.m10540d(m10524l(), file, strM27264c)) {
            c2076a.m8001F(strM27264c);
            return new C2705h.a(c2076a, false);
        }
        try {
            c2076a.m8031y(this.f9515u.m10537a(c2076a, file2, m10524l()));
            c2076a.m8027u(new Date());
            c2076a.m8001F(strM27264c);
            return new C2705h.a(c2076a, true);
        } catch (FileNotFoundException unused) {
            throw new AssertionError("APK bundle must contain the expected embedded asset " + (c2076a.m8008b() != null ? c2076a.m8008b() : c2076a.m8020n()));
        }
    }

    @Override // p260V7.AbstractC2707j
    /* JADX INFO: renamed from: q */
    protected Object mo10456q(UpdatesDatabase updatesDatabase, C6360d c6360d, InterfaceC8486c interfaceC8486c) throws Exception {
        InterfaceC2861q interfaceC2861qM10541e = this.f9515u.m10541e(m10524l(), this.f9514t);
        if (interfaceC2861qM10541e != null) {
            return new C2721x(null, new AbstractC2722y.b(interfaceC2861qM10541e), null);
        }
        throw new Exception("Embedded manifest is null");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2699b(Context context, C6360d configuration, C2766g logger, UpdatesDatabase database, File updatesDirectory, C2708k loaderFiles, boolean z10, InterfaceC1956O scope) {
        super(context, configuration, logger, database, updatesDirectory, loaderFiles, scope);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(updatesDirectory, "updatesDirectory");
        Intrinsics.checkNotNullParameter(loaderFiles, "loaderFiles");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.f9514t = configuration;
        this.f9515u = loaderFiles;
        this.f9516v = z10;
    }

    public /* synthetic */ C2699b(Context context, C6360d c6360d, C2766g c2766g, UpdatesDatabase updatesDatabase, File file, InterfaceC1956O interfaceC1956O, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, c6360d, c2766g, updatesDatabase, file, (i10 & 32) != 0 ? AbstractC1958P.m7654a(AbstractC1972W0.m7680b(null, 1, null).plus(C1995f0.m7739b())) : interfaceC1956O);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C2699b(Context context, C6360d configuration, C2766g logger, UpdatesDatabase database, File updatesDirectory, InterfaceC1956O scope) {
        this(context, configuration, logger, database, updatesDirectory, new C2708k(), false, scope, 64, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(logger, "logger");
        Intrinsics.checkNotNullParameter(database, "database");
        Intrinsics.checkNotNullParameter(updatesDirectory, "updatesDirectory");
        Intrinsics.checkNotNullParameter(scope, "scope");
    }
}
