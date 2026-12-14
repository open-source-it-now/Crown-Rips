package expo.modules.updates;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.google.firebase.analytics.FirebaseAnalytics;
import expo.modules.kotlin.exception.CodedException;
import expo.modules.updates.reloadscreen.ReloadScreenOptions;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8075o;
import kotlin.reflect.KTypeProjection;
import p190P9.AbstractC2003i;
import p190P9.C1995f0;
import p190P9.InterfaceC1956O;
import p236T7.InterfaceC2375b;
import p259V6.InterfaceC2691s;
import p272W7.C2762c;
import p272W7.C2764e;
import p272W7.C2766g;
import p272W7.EnumC2761b;
import p308Z7.C3156d;
import p335b8.C4002b;
import p345c7.C4078a;
import p345c7.EnumC4082e;
import p357d7.C6029j;
import p370e7.AbstractC6175g;
import p370e7.C6170b;
import p370e7.C6174f;
import p370e7.C6176h;
import p370e7.C6177i;
import p370e7.C6178j;
import p370e7.C6180l;
import p370e7.C6182n;
import p370e7.C6184p;
import p370e7.C6186r;
import p370e7.C6187s;
import p370e7.EnumC6181m;
import p408h7.AbstractC6740c;
import p408h7.C6741d;
import p408h7.C6742e;
import p409h8.C6750h;
import p409h8.C6752j;
import p409h8.C6753k;
import p409h8.C6755m;
import p409h8.C6763u;
import p409h8.EnumC6764v;
import p409h8.InterfaceC6754l;
import p409h8.InterfaceC6756n;
import p409h8.InterfaceC6758p;
import p447k7.InterfaceC7906a;
import p447k7.InterfaceC7910e;
import p462l8.AbstractC8209n;
import p462l8.C8206k;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
import p523q7.AbstractC8761T;
import p523q7.C8760S;
import p523q7.C8762U;
import p523q7.C8770b;
import p523q7.C8772c;
import p523q7.InterfaceC8749G;
import p523q7.InterfaceC8757O;
import p523q7.InterfaceC8764W;
import p535r7.AbstractC8887g;
import p535r7.AbstractC8888h;
import p535r7.C8884d;
import p610x8.InterfaceC9350n;
import p628z0.AbstractC9476a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00142\u00020\u00012\u00020\u0002:\u0002\u0015\u0016B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0010\u001a\u00020\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\t\u001a\u00020\u00118BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0017"}, m34231d2 = {"Lexpo/modules/updates/UpdatesModule;", "Lh7/c;", "LT7/b;", "<init>", "()V", "Lh7/e;", "e", "()Lh7/e;", "Lb8/b;", "context", "", "b", "(Lb8/b;)V", "LW7/g;", "p", "()LW7/g;", "logger", "Landroid/content/Context;", "o", "()Landroid/content/Context;", "d", "a", "UpdatesConfigurationOverrideParam", "expo-updates_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public final class UpdatesModule extends AbstractC6740c implements InterfaceC2375b {

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e */
    private static final String f24019e = UpdatesModule.class.getSimpleName();

    /* JADX INFO: renamed from: expo.modules.updates.UpdatesModule$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class Companion {

        /* JADX INFO: renamed from: expo.modules.updates.UpdatesModule$a$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static final class a extends AbstractC8004m implements Function2 {

            /* JADX INFO: renamed from: a */
            int f24022a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ File f24023b;

            /* JADX INFO: renamed from: c */
            final /* synthetic */ long f24024c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(File file, long j10, InterfaceC8486c interfaceC8486c) {
                super(2, interfaceC8486c);
                this.f24023b = file;
                this.f24024c = j10;
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
                return new a(this.f24023b, this.f24024c, interfaceC8486c);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC1956O interfaceC1956O, InterfaceC8486c interfaceC8486c) {
                return ((a) create(interfaceC1956O, interfaceC8486c)).invokeSuspend(Unit.f30640a);
            }

            @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
            public final Object invokeSuspend(Object obj) {
                AbstractC8638b.m37196e();
                if (this.f24022a != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                List listM10721c = new C2764e(this.f24023b).m10721c(new Date(new Date().getTime() - this.f24024c));
                ArrayList<C2762c> arrayList = new ArrayList();
                Iterator it = listM10721c.iterator();
                while (it.hasNext()) {
                    C2762c c2762cM10714a = C2762c.f9818i.m10714a((String) it.next());
                    if (c2762cM10714a != null) {
                        arrayList.add(c2762cM10714a);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(arrayList, 10));
                for (C2762c c2762c : arrayList) {
                    Bundle bundle = new Bundle();
                    bundle.putLong("timestamp", c2762c.m10712g());
                    bundle.putString("message", c2762c.m10710e());
                    bundle.putString("code", c2762c.m10708c());
                    bundle.putString(FirebaseAnalytics.Param.LEVEL, c2762c.m10709d());
                    if (c2762c.m10713h() != null) {
                        bundle.putString("updateId", c2762c.m10713h());
                    }
                    if (c2762c.m10707b() != null) {
                        bundle.putString("assetId", c2762c.m10707b());
                    }
                    if (c2762c.m10711f() != null) {
                        bundle.putStringArray("stacktrace", (String[]) c2762c.m10711f().toArray(new String[0]));
                    }
                    arrayList2.add(bundle);
                }
                return arrayList2;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Object m27036a(File file, Function1 function1, InterfaceC8486c interfaceC8486c) {
            new C2764e(file).m10722e(new Date(), function1);
            return Unit.f30640a;
        }

        /* JADX INFO: renamed from: b */
        public final Object m27037b(File file, long j10, InterfaceC8486c interfaceC8486c) {
            return AbstractC2003i.m7749g(C1995f0.m7739b(), new a(file, j10, null), interfaceC8486c);
        }

        private Companion() {
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.UpdatesModule$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C6329b implements Function1 {

        /* JADX INFO: renamed from: a */
        public static final C6329b f24025a = new C6329b();

        C6329b() {
        }

        /* JADX INFO: renamed from: a */
        public final void m27038a(Exception exc) throws CodedException {
            if (exc != null) {
                throw new CodedException("ERR_UPDATES_READ_LOGS", "There was an error when clearing the expo-updates log file", exc);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) throws CodedException {
            m27038a((Exception) obj);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.UpdatesModule$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C6330c implements Function0 {
        C6330c() {
        }

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Map invoke() {
            File filesDir = UpdatesModule.this.m27034o().getFilesDir();
            Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
            new C2766g(filesDir).m10735i("UpdatesModule: getConstants called", EnumC2761b.None);
            return C6373f.m27255a().mo27094l().m27144a();
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.UpdatesModule$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C6331d implements Function0 {
        C6331d() {
        }

        /* JADX INFO: renamed from: a */
        public final void m27040a() {
            C6373f.f24214a.m27260f(new WeakReference(UpdatesModule.this));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m27040a();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.UpdatesModule$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C6332e implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C6332e f24028a = new C6332e();

        C6332e() {
        }

        /* JADX INFO: renamed from: a */
        public final void m27041a() {
            C6373f.f24214a.m27259e();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m27041a();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.UpdatesModule$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6333f implements Function2 {
        public C6333f() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX INFO: renamed from: a */
        public final void m27042a(Object[] objArr, InterfaceC2691s promise) {
            Intrinsics.checkNotNullParameter(objArr, "<unused var>");
            Intrinsics.checkNotNullParameter(promise, "promise");
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
            m27042a((Object[]) obj, (InterfaceC2691s) obj2);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.UpdatesModule$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6334g implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C6334g f24030a = new C6334g();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(ReloadScreenOptions.class);
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.UpdatesModule$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6335h implements Function1 {
        public C6335h() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.UpdatesModule$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6336i implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.UpdatesModule$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6337j extends AbstractC8004m implements InterfaceC9350n {

        /* JADX INFO: renamed from: a */
        int f24032a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f24033b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ UpdatesModule f24034c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6337j(InterfaceC8486c interfaceC8486c, UpdatesModule updatesModule) {
            super(3, interfaceC8486c);
            this.f24034c = updatesModule;
        }

        @Override // p610x8.InterfaceC9350n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object mo741k(InterfaceC1956O interfaceC1956O, Object[] objArr, InterfaceC8486c interfaceC8486c) {
            C6337j c6337j = new C6337j(interfaceC8486c, this.f24034c);
            c6337j.f24033b = objArr;
            return c6337j.invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f24032a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                return obj;
            }
            AbstractC8209n.m35242b(obj);
            long jLongValue = ((Number) ((Object[]) this.f24033b)[0]).longValue();
            Companion companion = UpdatesModule.INSTANCE;
            File filesDir = this.f24034c.m27034o().getFilesDir();
            Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
            this.f24032a = 1;
            Object objM27037b = companion.m27037b(filesDir, jLongValue, this);
            return objM27037b == objE ? objE : objM27037b;
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.UpdatesModule$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6338k extends AbstractC8004m implements InterfaceC9350n {

        /* JADX INFO: renamed from: a */
        int f24035a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ UpdatesModule f24036b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6338k(InterfaceC8486c interfaceC8486c, UpdatesModule updatesModule) {
            super(3, interfaceC8486c);
            this.f24036b = updatesModule;
        }

        @Override // p610x8.InterfaceC9350n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object mo741k(InterfaceC1956O interfaceC1956O, Object[] objArr, InterfaceC8486c interfaceC8486c) {
            return new C6338k(interfaceC8486c, this.f24036b).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f24035a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                Companion companion = UpdatesModule.INSTANCE;
                File filesDir = this.f24036b.m27034o().getFilesDir();
                Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
                C6329b c6329b = C6329b.f24025a;
                this.f24035a = 1;
                if (companion.m27036a(filesDir, c6329b, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.UpdatesModule$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6339l implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C6339l f24037a = new C6339l();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(ReloadScreenOptions.class);
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.UpdatesModule$m */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6340m extends AbstractC8004m implements InterfaceC9350n {

        /* JADX INFO: renamed from: a */
        int f24038a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f24039b;

        public C6340m(InterfaceC8486c interfaceC8486c) {
            super(3, interfaceC8486c);
        }

        @Override // p610x8.InterfaceC9350n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object mo741k(InterfaceC1956O interfaceC1956O, Object[] objArr, InterfaceC8486c interfaceC8486c) {
            C6340m c6340m = new C6340m(interfaceC8486c);
            c6340m.f24039b = objArr;
            return c6340m.invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f24038a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                ReloadScreenOptions reloadScreenOptions = (ReloadScreenOptions) ((Object[]) this.f24039b)[0];
                C3156d c3156dMo27095m = C6373f.m27255a().mo27095m();
                if (c3156dMo27095m != null) {
                    c3156dMo27095m.m12282h(reloadScreenOptions);
                }
                InterfaceC6359c interfaceC6359cM27255a = C6373f.m27255a();
                this.f24038a = 1;
                if (interfaceC6359cM27255a.mo27101s(this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.UpdatesModule$n */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6341n extends AbstractC8004m implements InterfaceC9350n {

        /* JADX INFO: renamed from: a */
        int f24040a;

        public C6341n(InterfaceC8486c interfaceC8486c) {
            super(3, interfaceC8486c);
        }

        @Override // p610x8.InterfaceC9350n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object mo741k(InterfaceC1956O interfaceC1956O, Object[] objArr, InterfaceC8486c interfaceC8486c) {
            return new C6341n(interfaceC8486c).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) throws CodedException {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f24040a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                InterfaceC6359c interfaceC6359cM27255a = C6373f.m27255a();
                this.f24040a = 1;
                obj = interfaceC6359cM27255a.mo27098p(this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            InterfaceC6359c.a aVar = (InterfaceC6359c.a) obj;
            if (aVar instanceof InterfaceC6359c.a.C9597a) {
                throw new CodedException("ERR_UPDATES_CHECK", "Failed to check for update", ((InterfaceC6359c.a.C9597a) aVar).m27137a());
            }
            if (aVar instanceof InterfaceC6359c.a.b) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("isRollBackToEmbedded", false);
                bundle.putBoolean("isAvailable", false);
                bundle.putString("reason", ((InterfaceC6359c.a.b) aVar).m27138a().m10578b());
                return bundle;
            }
            if (aVar instanceof InterfaceC6359c.a.c) {
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("isRollBackToEmbedded", true);
                bundle2.putBoolean("isAvailable", false);
                return bundle2;
            }
            if (!(aVar instanceof InterfaceC6359c.a.e)) {
                throw new C8206k();
            }
            Bundle bundle3 = new Bundle();
            bundle3.putBoolean("isRollBackToEmbedded", false);
            bundle3.putBoolean("isAvailable", true);
            bundle3.putString("manifestString", ((InterfaceC6359c.a.e) aVar).m27140a().mo11135a().toString());
            return bundle3;
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.UpdatesModule$o */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6342o extends AbstractC8004m implements InterfaceC9350n {

        /* JADX INFO: renamed from: a */
        int f24041a;

        public C6342o(InterfaceC8486c interfaceC8486c) {
            super(3, interfaceC8486c);
        }

        @Override // p610x8.InterfaceC9350n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object mo741k(InterfaceC1956O interfaceC1956O, Object[] objArr, InterfaceC8486c interfaceC8486c) {
            return new C6342o(interfaceC8486c).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) throws CodedException {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f24041a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                InterfaceC6359c interfaceC6359cM27255a = C6373f.m27255a();
                this.f24041a = 1;
                obj = interfaceC6359cM27255a.mo27091i(this);
                if (obj == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            InterfaceC6359c.b bVar = (InterfaceC6359c.b) obj;
            if (bVar instanceof InterfaceC6359c.b.a) {
                throw new CodedException("ERR_UPDATES_FETCH", "Failed to download new update", ((InterfaceC6359c.b.a) bVar).m27141a());
            }
            if (bVar instanceof InterfaceC6359c.b.C9598b) {
                Bundle bundle = new Bundle();
                bundle.putBoolean("isRollBackToEmbedded", false);
                bundle.putBoolean("isNew", false);
                return bundle;
            }
            if (bVar instanceof InterfaceC6359c.b.c) {
                Bundle bundle2 = new Bundle();
                bundle2.putBoolean("isRollBackToEmbedded", true);
                bundle2.putBoolean("isNew", false);
                return bundle2;
            }
            if (!(bVar instanceof InterfaceC6359c.b.e)) {
                throw new C8206k();
            }
            Bundle bundle3 = new Bundle();
            bundle3.putBoolean("isRollBackToEmbedded", false);
            bundle3.putBoolean("isNew", true);
            bundle3.putString("manifestString", ((InterfaceC6359c.b.e) bVar).m27143a().m8049i().toString());
            return bundle3;
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.UpdatesModule$p */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6343p extends AbstractC8004m implements InterfaceC9350n {

        /* JADX INFO: renamed from: a */
        int f24042a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ UpdatesModule f24043b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6343p(InterfaceC8486c interfaceC8486c, UpdatesModule updatesModule) {
            super(3, interfaceC8486c);
            this.f24043b = updatesModule;
        }

        @Override // p610x8.InterfaceC9350n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object mo741k(InterfaceC1956O interfaceC1956O, Object[] objArr, InterfaceC8486c interfaceC8486c) {
            return new C6343p(interfaceC8486c, this.f24043b).invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f24042a;
            if (i10 != 0) {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
                return obj;
            }
            AbstractC8209n.m35242b(obj);
            C2766g.m10724e(this.f24043b.m27035p(), "Called getExtraParamsAsync", null, 2, null);
            InterfaceC6359c interfaceC6359cM27255a = C6373f.m27255a();
            this.f24042a = 1;
            Object objMo27100r = interfaceC6359cM27255a.mo27100r(this);
            return objMo27100r == objE ? objE : objMo27100r;
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.UpdatesModule$q */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6344q implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C6344q f24044a = new C6344q();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(String.class);
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.UpdatesModule$r */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6345r implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C6345r f24045a = new C6345r();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(String.class);
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.UpdatesModule$s */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6346s extends AbstractC8004m implements InterfaceC9350n {

        /* JADX INFO: renamed from: a */
        int f24046a;

        /* JADX INFO: renamed from: b */
        /* synthetic */ Object f24047b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ UpdatesModule f24048c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6346s(InterfaceC8486c interfaceC8486c, UpdatesModule updatesModule) {
            super(3, interfaceC8486c);
            this.f24048c = updatesModule;
        }

        @Override // p610x8.InterfaceC9350n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object mo741k(InterfaceC1956O interfaceC1956O, Object[] objArr, InterfaceC8486c interfaceC8486c) {
            C6346s c6346s = new C6346s(interfaceC8486c, this.f24048c);
            c6346s.f24047b = objArr;
            return c6346s.invokeSuspend(Unit.f30640a);
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        public final Object invokeSuspend(Object obj) {
            Object objE = AbstractC8638b.m37196e();
            int i10 = this.f24046a;
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                Object[] objArr = (Object[]) this.f24047b;
                Object obj2 = objArr[0];
                String str = (String) objArr[1];
                String str2 = (String) obj2;
                C2766g.m10724e(this.f24048c.m27035p(), "Called setExtraParamAsync with key = " + str2 + ", value = " + str, null, 2, null);
                InterfaceC6359c interfaceC6359cM27255a = C6373f.m27255a();
                this.f24046a = 1;
                if (interfaceC6359cM27255a.mo27093k(str2, str, this) == objE) {
                    return objE;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.UpdatesModule$t */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6347t implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C6347t f24049a = new C6347t();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34609l(Long.TYPE);
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.UpdatesModule$u */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6348u implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C6348u f24050a = new C6348u();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            return C8010F.m34602e(UpdatesConfigurationOverrideParam.class);
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.UpdatesModule$v */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6349v implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            UpdatesConfigurationOverrideParam updatesConfigurationOverrideParam = (UpdatesConfigurationOverrideParam) objArr[0];
            C6373f.m27255a().mo27099q(updatesConfigurationOverrideParam != null ? updatesConfigurationOverrideParam.toUpdatesConfigurationOverride() : null);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.UpdatesModule$w */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6350w implements Function0 {

        /* JADX INFO: renamed from: a */
        public static final C6350w f24051a = new C6350w();

        @Override // kotlin.jvm.functions.Function0
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC8075o invoke() {
            KTypeProjection.Companion companion = KTypeProjection.INSTANCE;
            return C8010F.m34603f(Map.class, companion.m34730d(C8010F.m34609l(String.class)), companion.m34730d(C8010F.m34609l(String.class)));
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.UpdatesModule$x */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6351x implements Function1 {
        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object invoke(Object[] objArr) {
            Intrinsics.checkNotNullParameter(objArr, "<destruct>");
            C6373f.m27255a().mo27089g((Map) objArr[0]);
            return Unit.f30640a;
        }
    }

    /* JADX INFO: renamed from: expo.modules.updates.UpdatesModule$y */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C6352y implements Function0 {
        /* JADX INFO: renamed from: a */
        public final void m27061a() {
            C6373f.f24214a.m27259e();
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Object invoke() {
            m27061a();
            return Unit.f30640a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public final Context m27034o() throws C6029j {
        Context contextM10378z = mo29572a().m10378z();
        if (contextM10378z != null) {
            return contextM10378z;
        }
        throw new C6029j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public final C2766g m27035p() {
        File filesDir = m27034o().getFilesDir();
        Intrinsics.checkNotNullExpressionValue(filesDir, "getFilesDir(...)");
        return new C2766g(filesDir);
    }

    @Override // p236T7.InterfaceC2375b
    /* JADX INFO: renamed from: b */
    public void mo9307b(C4002b context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Bundle bundle = new Bundle();
        bundle.putBundle("context", context.m18233f());
        Unit unit = Unit.f30640a;
        m29575i("Expo.nativeUpdatesStateChangeEvent", bundle);
    }

    @Override // p408h7.AbstractC6740c
    /* JADX INFO: renamed from: e */
    public C6742e mo130e() {
        Object objM35233b;
        Object objM35233b2;
        C8770b c8770b;
        Object objM35233b3;
        Object objM35233b4;
        Object objM35233b5;
        Object objM35233b6;
        Object objM35233b7;
        AbstractC6175g c6182n;
        AbstractC6175g c6174f;
        AbstractC9476a.m40298b("[ExpoModulesCore] " + (getClass() + ".ModuleDefinition"));
        try {
            C6741d c6741d = new C6741d(this);
            c6741d.m29562r("ExpoUpdates");
            c6741d.m29944d("Expo.nativeUpdatesStateChangeEvent");
            c6741d.m29943c(new C6330c());
            c6741d.m29945e("Expo.nativeUpdatesStateChangeEvent", new C6331d());
            c6741d.m29947g("Expo.nativeUpdatesStateChangeEvent", C6332e.f24028a);
            Map mapM29566v = c6741d.m29566v();
            EnumC4082e enumC4082e = EnumC4082e.MODULE_DESTROY;
            mapM29566v.put(enumC4082e, new C4078a(enumC4082e, new C6352y()));
            C6170b c6170bM29942b = c6741d.m29942b("reload");
            String strM26476c = c6170bM29942b.m26476c();
            InterfaceC8764W interfaceC8764WM26475b = c6170bM29942b.m26475b();
            C8770b c8770b2 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(ReloadScreenOptions.class), Boolean.TRUE));
            Object obj = null;
            if (c8770b2 == null) {
                try {
                    C8208m.a aVar = C8208m.f31136b;
                    objM35233b = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(ReloadScreenOptions.class, true, ReloadScreenOptions.C6376a.f24226b)), C6339l.f24037a));
                } catch (Throwable th) {
                    C8208m.a aVar2 = C8208m.f31136b;
                    objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(th));
                }
                if (C8208m.m35237f(objM35233b)) {
                    objM35233b = null;
                }
                C8884d c8884dM38013c = (C8884d) objM35233b;
                if (c8884dM38013c == null) {
                    c8884dM38013c = AbstractC8887g.m38013c(C8010F.m34602e(ReloadScreenOptions.class));
                }
                c8770b2 = new C8770b(c8884dM38013c, interfaceC8764WM26475b);
            }
            c6170bM29942b.m26477d(new C6184p(strM26476c, new C8770b[]{c8770b2}, new C6340m(null)));
            C6170b c6170bM29942b2 = c6741d.m29942b("checkForUpdateAsync");
            c6170bM29942b2.m26477d(new C6184p(c6170bM29942b2.m26476c(), new C8770b[0], new C6341n(null)));
            C6170b c6170bM29942b3 = c6741d.m29942b("fetchUpdateAsync");
            c6170bM29942b3.m26477d(new C6184p(c6170bM29942b3.m26476c(), new C8770b[0], new C6342o(null)));
            C6170b c6170bM29942b4 = c6741d.m29942b("getExtraParamsAsync");
            c6170bM29942b4.m26477d(new C6184p(c6170bM29942b4.m26476c(), new C8770b[0], new C6343p(null, this)));
            C6170b c6170bM29942b5 = c6741d.m29942b("setExtraParamAsync");
            String strM26476c2 = c6170bM29942b5.m26476c();
            InterfaceC8764W interfaceC8764WM26475b2 = c6170bM29942b5.m26475b();
            C8770b c8770b3 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.FALSE));
            if (c8770b3 != null) {
                c8770b = c8770b3;
            } else {
                try {
                    C8208m.a aVar3 = C8208m.f31136b;
                    objM35233b2 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26773l), C6344q.f24044a));
                } catch (Throwable th2) {
                    C8208m.a aVar4 = C8208m.f31136b;
                    objM35233b2 = C8208m.m35233b(AbstractC8209n.m35241a(th2));
                }
                if (C8208m.m35237f(objM35233b2)) {
                    objM35233b2 = null;
                }
                C8884d c8884dM38013c2 = (C8884d) objM35233b2;
                if (c8884dM38013c2 == null) {
                    c8884dM38013c2 = AbstractC8887g.m38013c(C8010F.m34609l(String.class));
                }
                c8770b = new C8770b(c8884dM38013c2, interfaceC8764WM26475b2);
            }
            C8770b c8770b4 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(String.class), Boolean.TRUE));
            if (c8770b4 == null) {
                try {
                    C8208m.a aVar5 = C8208m.f31136b;
                    objM35233b3 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26774m), C6345r.f24045a));
                } catch (Throwable th3) {
                    C8208m.a aVar6 = C8208m.f31136b;
                    objM35233b3 = C8208m.m35233b(AbstractC8209n.m35241a(th3));
                }
                if (C8208m.m35237f(objM35233b3)) {
                    objM35233b3 = null;
                }
                C8884d c8884dM38013c3 = (C8884d) objM35233b3;
                if (c8884dM38013c3 == null) {
                    c8884dM38013c3 = AbstractC8887g.m38013c(C8010F.m34602e(String.class));
                }
                c8770b4 = new C8770b(c8884dM38013c3, interfaceC8764WM26475b2);
            }
            c6170bM29942b5.m26477d(new C6184p(strM26476c2, new C8770b[]{c8770b, c8770b4}, new C6346s(null, this)));
            C6170b c6170bM29942b6 = c6741d.m29942b("readLogEntriesAsync");
            String strM26476c3 = c6170bM29942b6.m26476c();
            InterfaceC8764W interfaceC8764WM26475b3 = c6170bM29942b6.m26475b();
            C8770b c8770b5 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(Long.class), Boolean.FALSE));
            if (c8770b5 == null) {
                try {
                    C8208m.a aVar7 = C8208m.f31136b;
                    objM35233b4 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.f26765d), C6347t.f24049a));
                } catch (Throwable th4) {
                    C8208m.a aVar8 = C8208m.f31136b;
                    objM35233b4 = C8208m.m35233b(AbstractC8209n.m35241a(th4));
                }
                if (C8208m.m35237f(objM35233b4)) {
                    objM35233b4 = null;
                }
                C8884d c8884dM38013c4 = (C8884d) objM35233b4;
                if (c8884dM38013c4 == null) {
                    c8884dM38013c4 = AbstractC8887g.m38013c(C8010F.m34609l(Long.TYPE));
                }
                c8770b5 = new C8770b(c8884dM38013c4, interfaceC8764WM26475b3);
            }
            c6170bM29942b6.m26477d(new C6184p(strM26476c3, new C8770b[]{c8770b5}, new C6337j(null, this)));
            C6170b c6170bM29942b7 = c6741d.m29942b("clearLogEntriesAsync");
            c6170bM29942b7.m26477d(new C6184p(c6170bM29942b7.m26476c(), new C8770b[0], new C6338k(null, this)));
            InterfaceC8764W interfaceC8764WM29952m = c6741d.m29952m();
            C8770b c8770b6 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(UpdatesConfigurationOverrideParam.class), Boolean.TRUE));
            if (c8770b6 == null) {
                try {
                    C8208m.a aVar9 = C8208m.f31136b;
                    objM35233b5 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(UpdatesConfigurationOverrideParam.class, true, UpdatesConfigurationOverrideParam.C6327a.f24021b)), C6348u.f24050a));
                } catch (Throwable th5) {
                    C8208m.a aVar10 = C8208m.f31136b;
                    objM35233b5 = C8208m.m35233b(AbstractC8209n.m35241a(th5));
                }
                if (C8208m.m35237f(objM35233b5)) {
                    objM35233b5 = null;
                }
                C8884d c8884dM38013c5 = (C8884d) objM35233b5;
                if (c8884dM38013c5 == null) {
                    c8884dM38013c5 = AbstractC8887g.m38013c(C8010F.m34602e(UpdatesConfigurationOverrideParam.class));
                }
                c8770b6 = new C8770b(c8884dM38013c5, interfaceC8764WM29952m);
            }
            C8770b[] c8770bArr = {c8770b6};
            C8762U c8762u = C8762U.f32813a;
            C8760S c8760s = (C8760S) c8762u.m37531a().get(Unit.class);
            if (c8760s == null) {
                InterfaceC8749G interfaceC8749GM37529a = AbstractC8761T.m37529a(Unit.class);
                if (interfaceC8749GM37529a == null) {
                    interfaceC8749GM37529a = AbstractC8761T.m37530b(Unit.class, null);
                }
                C8760S c8760s2 = new C8760S(interfaceC8749GM37529a);
                c8762u.m37531a().put(Unit.class, c8760s2);
                c8760s = c8760s2;
            }
            c6741d.m29955p().put("setUpdateURLAndRequestHeadersOverride", new C6186r("setUpdateURLAndRequestHeadersOverride", c8770bArr, c8760s, new C6349v()));
            InterfaceC8764W interfaceC8764WM29952m2 = c6741d.m29952m();
            C8770b c8770b7 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(Map.class), Boolean.TRUE));
            if (c8770b7 == null) {
                try {
                    C8208m.a aVar11 = C8208m.f31136b;
                    InterfaceC6758p.a aVar12 = C6763u.f26773l;
                    objM35233b6 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29613i(Map.class, true, Arrays.asList(aVar12, aVar12), null)), C6350w.f24051a));
                } catch (Throwable th6) {
                    C8208m.a aVar13 = C8208m.f31136b;
                    objM35233b6 = C8208m.m35233b(AbstractC8209n.m35241a(th6));
                }
                if (C8208m.m35237f(objM35233b6)) {
                    objM35233b6 = null;
                }
                C8884d c8884dM38013c6 = (C8884d) objM35233b6;
                if (c8884dM38013c6 == null) {
                    KTypeProjection.Companion companion = KTypeProjection.INSTANCE;
                    c8884dM38013c6 = AbstractC8887g.m38013c(C8010F.m34603f(Map.class, companion.m34730d(C8010F.m34609l(String.class)), companion.m34730d(C8010F.m34609l(String.class))));
                }
                c8770b7 = new C8770b(c8884dM38013c6, interfaceC8764WM29952m2);
            }
            C8770b[] c8770bArr2 = {c8770b7};
            C8762U c8762u2 = C8762U.f32813a;
            C8760S c8760s3 = (C8760S) c8762u2.m37531a().get(Unit.class);
            if (c8760s3 == null) {
                InterfaceC8749G interfaceC8749GM37529a2 = AbstractC8761T.m37529a(Unit.class);
                if (interfaceC8749GM37529a2 == null) {
                    interfaceC8749GM37529a2 = AbstractC8761T.m37530b(Unit.class, null);
                }
                C8760S c8760s4 = new C8760S(interfaceC8749GM37529a2);
                c8762u2.m37531a().put(Unit.class, c8760s4);
                c8760s3 = c8760s4;
            }
            c6741d.m29955p().put("setUpdateRequestHeadersOverride", new C6186r("setUpdateRequestHeadersOverride", c8770bArr2, c8760s3, new C6351x()));
            if (Intrinsics.m34617b(ReloadScreenOptions.class, InterfaceC2691s.class)) {
                c6174f = new C6174f("showReloadScreen", new C8770b[0], new C6333f());
            } else {
                InterfaceC8764W interfaceC8764WM29952m3 = c6741d.m29952m();
                C8770b c8770b8 = (C8770b) C8772c.f32844a.m37554a().get(new Pair(C8010F.m34599b(ReloadScreenOptions.class), Boolean.TRUE));
                if (c8770b8 == null) {
                    try {
                        C8208m.a aVar14 = C8208m.f31136b;
                        objM35233b7 = C8208m.m35233b(new C8884d(AbstractC8888h.m38016a(C6763u.m29612h(ReloadScreenOptions.class, true, ReloadScreenOptions.C6376a.f24226b)), C6334g.f24030a));
                    } catch (Throwable th7) {
                        C8208m.a aVar15 = C8208m.f31136b;
                        objM35233b7 = C8208m.m35233b(AbstractC8209n.m35241a(th7));
                    }
                    if (!C8208m.m35237f(objM35233b7)) {
                        obj = objM35233b7;
                    }
                    C8884d c8884dM38013c7 = (C8884d) obj;
                    if (c8884dM38013c7 == null) {
                        c8884dM38013c7 = AbstractC8887g.m38013c(C8010F.m34602e(ReloadScreenOptions.class));
                    }
                    c8770b8 = new C8770b(c8884dM38013c7, interfaceC8764WM29952m3);
                }
                C8770b[] c8770bArr3 = {c8770b8};
                C6335h c6335h = new C6335h();
                if (Intrinsics.m34617b(Unit.class, Integer.TYPE)) {
                    c6182n = new C6180l("showReloadScreen", c8770bArr3, c6335h);
                } else if (Intrinsics.m34617b(Unit.class, Boolean.TYPE)) {
                    c6182n = new C6176h("showReloadScreen", c8770bArr3, c6335h);
                } else if (Intrinsics.m34617b(Unit.class, Double.TYPE)) {
                    c6182n = new C6177i("showReloadScreen", c8770bArr3, c6335h);
                } else if (Intrinsics.m34617b(Unit.class, Float.TYPE)) {
                    c6182n = new C6178j("showReloadScreen", c8770bArr3, c6335h);
                } else {
                    c6182n = Intrinsics.m34617b(Unit.class, String.class) ? new C6182n("showReloadScreen", c8770bArr3, c6335h) : new C6187s("showReloadScreen", c8770bArr3, c6335h);
                }
                c6174f = c6182n;
            }
            c6741d.m29950k().put("showReloadScreen", c6174f);
            EnumC6181m enumC6181m = EnumC6181m.MAIN;
            c6174f.m26485n(enumC6181m);
            C6187s c6187s = new C6187s("hideReloadScreen", new C8770b[0], new C6336i());
            c6741d.m29950k().put("hideReloadScreen", c6187s);
            c6187s.m26485n(enumC6181m);
            C6742e c6742eM29564t = c6741d.m29564t();
            AbstractC9476a.m40300d();
            return c6742eM29564t;
        } catch (Throwable th8) {
            AbstractC9476a.m40300d();
            throw th8;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    @Metadata(m34230d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0081\b\u0018\u00002\u00020\u00012\u00020\u0002:\u0001'B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\r\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0013\u0010\u000e\u001a\u0006\u0012\u0002\b\u00030\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u001c\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b\u0012\u0010\u0013J0\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR \u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0004\u0010 \u0012\u0004\b\"\u0010#\u001a\u0004\b!\u0010\u0011R,\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0007\u0010$\u0012\u0004\b&\u0010#\u001a\u0004\b%\u0010\u0013¨\u0006("}, m34231d2 = {"Lexpo/modules/updates/UpdatesModule$UpdatesConfigurationOverrideParam;", "Lk7/e;", "Lh8/l;", "Landroid/net/Uri;", "updateUrl", "", "", "requestHeaders", "<init>", "(Landroid/net/Uri;Ljava/util/Map;)V", "Lexpo/modules/updates/e;", "toUpdatesConfigurationOverride", "()Lexpo/modules/updates/e;", "Lh8/k;", "getIntrospectionData", "()Lh8/k;", "component1", "()Landroid/net/Uri;", "component2", "()Ljava/util/Map;", "copy", "(Landroid/net/Uri;Ljava/util/Map;)Lexpo/modules/updates/UpdatesModule$UpdatesConfigurationOverrideParam;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/net/Uri;", "getUpdateUrl", "getUpdateUrl$annotations", "()V", "Ljava/util/Map;", "getRequestHeaders", "getRequestHeaders$annotations", "a", "expo-updates_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
    public static final /* data */ class UpdatesConfigurationOverrideParam implements InterfaceC7910e, InterfaceC6754l {
        public Map<String, String> requestHeaders;
        public Uri updateUrl;

        /* JADX INFO: renamed from: expo.modules.updates.UpdatesModule$UpdatesConfigurationOverrideParam$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C6327a implements InterfaceC6756n {

            /* JADX INFO: renamed from: a */
            public static final C6327a f24020a;

            /* JADX INFO: renamed from: b */
            public static final C6753k f24021b;

            static {
                C6327a c6327a = new C6327a();
                f24020a = c6327a;
                C6750h[] c6750hArr = {new C6750h(InterfaceC8757O.class, AbstractC7944L.m34333i())};
                EnumC6764v enumC6764v = EnumC6764v.PUBLIC;
                C6755m c6755m = new C6755m("updateUrl", enumC6764v, new C6750h[]{new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())}, C6763u.m29612h(Uri.class, false, null), 0, c6327a, false, true, false);
                C6750h[] c6750hArr2 = {new C6750h(InterfaceC7906a.class, AbstractC7944L.m34333i())};
                InterfaceC6758p.a aVar = C6763u.f26773l;
                f24021b = new C6753k(UpdatesConfigurationOverrideParam.class, c6750hArr, new C6755m[]{c6755m, new C6755m("requestHeaders", enumC6764v, c6750hArr2, C6763u.m29613i(Map.class, false, CollectionsKt.m34530p(aVar, aVar), null), 1, c6327a, false, true, false)}, new C6752j[]{new C6752j("toUpdatesConfigurationOverride", enumC6764v), new C6752j("component1", enumC6764v), new C6752j("component2", enumC6764v), new C6752j("copy", enumC6764v), new C6752j("toString", enumC6764v), new C6752j("hashCode", enumC6764v), new C6752j("equals", enumC6764v)}, null);
            }

            private C6327a() {
            }

            @Override // p409h8.InterfaceC6756n
            /* JADX INFO: renamed from: a */
            public Object mo26627a(Object obj, int i10) {
                if (i10 == 0) {
                    Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.updates.UpdatesModule.UpdatesConfigurationOverrideParam");
                    return ((UpdatesConfigurationOverrideParam) obj).getUpdateUrl();
                }
                if (i10 != 1) {
                    throw new IndexOutOfBoundsException(String.valueOf(i10));
                }
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.updates.UpdatesModule.UpdatesConfigurationOverrideParam");
                return ((UpdatesConfigurationOverrideParam) obj).getRequestHeaders();
            }

            @Override // p409h8.InterfaceC6756n
            /* JADX INFO: renamed from: b */
            public void mo26628b(Object obj, int i10, Object obj2) {
                if (i10 == 0) {
                    Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.updates.UpdatesModule.UpdatesConfigurationOverrideParam");
                    Intrinsics.m34620e(obj2, "null cannot be cast to non-null type android.net.Uri");
                    ((UpdatesConfigurationOverrideParam) obj).updateUrl = (Uri) obj2;
                    return;
                }
                if (i10 != 1) {
                    throw new IndexOutOfBoundsException(String.valueOf(i10));
                }
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type expo.modules.updates.UpdatesModule.UpdatesConfigurationOverrideParam");
                Intrinsics.m34620e(obj2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
                ((UpdatesConfigurationOverrideParam) obj).requestHeaders = (Map) obj2;
            }
        }

        public UpdatesConfigurationOverrideParam(Uri updateUrl, Map<String, String> requestHeaders) {
            Intrinsics.checkNotNullParameter(updateUrl, "updateUrl");
            Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
            this.updateUrl = updateUrl;
            this.requestHeaders = requestHeaders;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ UpdatesConfigurationOverrideParam copy$default(UpdatesConfigurationOverrideParam updatesConfigurationOverrideParam, Uri uri, Map map, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                uri = updatesConfigurationOverrideParam.updateUrl;
            }
            if ((i10 & 2) != 0) {
                map = updatesConfigurationOverrideParam.requestHeaders;
            }
            return updatesConfigurationOverrideParam.copy(uri, map);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final Uri getUpdateUrl() {
            return this.updateUrl;
        }

        public final Map<String, String> component2() {
            return this.requestHeaders;
        }

        public final UpdatesConfigurationOverrideParam copy(Uri updateUrl, Map<String, String> requestHeaders) {
            Intrinsics.checkNotNullParameter(updateUrl, "updateUrl");
            Intrinsics.checkNotNullParameter(requestHeaders, "requestHeaders");
            return new UpdatesConfigurationOverrideParam(updateUrl, requestHeaders);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UpdatesConfigurationOverrideParam)) {
                return false;
            }
            UpdatesConfigurationOverrideParam updatesConfigurationOverrideParam = (UpdatesConfigurationOverrideParam) other;
            return Intrinsics.m34617b(this.updateUrl, updatesConfigurationOverrideParam.updateUrl) && Intrinsics.m34617b(this.requestHeaders, updatesConfigurationOverrideParam.requestHeaders);
        }

        @Override // p409h8.InterfaceC6754l
        public C6753k getIntrospectionData() {
            return C6327a.f24021b;
        }

        public final Map<String, String> getRequestHeaders() {
            return this.requestHeaders;
        }

        public final Uri getUpdateUrl() {
            return this.updateUrl;
        }

        public int hashCode() {
            return (this.updateUrl.hashCode() * 31) + this.requestHeaders.hashCode();
        }

        public String toString() {
            return "UpdatesConfigurationOverrideParam(updateUrl=" + this.updateUrl + ", requestHeaders=" + this.requestHeaders + ")";
        }

        public final C6372e toUpdatesConfigurationOverride() {
            return new C6372e(this.updateUrl, this.requestHeaders);
        }

        @InterfaceC7906a
        public static /* synthetic */ void getRequestHeaders$annotations() {
        }

        @InterfaceC7906a
        public static /* synthetic */ void getUpdateUrl$annotations() {
        }
    }
}
