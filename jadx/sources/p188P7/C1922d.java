package p188P7;

import android.database.Cursor;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p176O7.C1822b;
import p200Q7.C2077b;
import p516q0.AbstractC8667i;
import p516q0.AbstractC8675q;
import p516q0.AbstractC8682x;
import p516q0.C8679u;
import p541s0.AbstractC8901a;
import p541s0.AbstractC8902b;
import p541s0.AbstractC8904d;
import p565u0.InterfaceC9097k;

/* JADX INFO: renamed from: P7.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1922d extends AbstractC1921c {

    /* JADX INFO: renamed from: e */
    public static final c f6860e = new c(null);

    /* JADX INFO: renamed from: a */
    private final AbstractC8675q f6861a;

    /* JADX INFO: renamed from: b */
    private final AbstractC8667i f6862b;

    /* JADX INFO: renamed from: c */
    private final C1822b f6863c;

    /* JADX INFO: renamed from: d */
    private final AbstractC8682x f6864d;

    /* JADX INFO: renamed from: P7.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC8667i {

        /* JADX INFO: renamed from: d */
        final /* synthetic */ C1922d f6865d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(AbstractC8675q abstractC8675q, C1922d c1922d) {
            super(abstractC8675q);
            this.f6865d = c1922d;
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        protected String mo6490e() {
            return "INSERT OR ABORT INTO `json_data` (`key`,`value`,`last_updated`,`scope_key`,`id`) VALUES (?,?,?,?,nullif(?, 0))";
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p516q0.AbstractC8667i
        /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
        public void mo6491i(InterfaceC9097k statement, C2077b entity) {
            Intrinsics.checkNotNullParameter(statement, "statement");
            Intrinsics.checkNotNullParameter(entity, "entity");
            statement.mo37275M(1, entity.m8034b());
            statement.mo37275M(2, entity.m8037e());
            Long lM7073b = this.f6865d.f6863c.m7073b(entity.m8035c());
            if (lM7073b == null) {
                statement.mo37278c1(3);
            } else {
                statement.mo37279q0(3, lM7073b.longValue());
            }
            statement.mo37275M(4, entity.m8036d());
            statement.mo37279q0(5, entity.m8033a());
        }
    }

    /* JADX INFO: renamed from: P7.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC8682x {
        b(AbstractC8675q abstractC8675q) {
            super(abstractC8675q);
        }

        @Override // p516q0.AbstractC8682x
        /* JADX INFO: renamed from: e */
        public String mo6490e() {
            return "DELETE FROM json_data WHERE `key` = ? AND scope_key = ?;";
        }
    }

    /* JADX INFO: renamed from: P7.d$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c {
        public /* synthetic */ c(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final List m7452a() {
            return CollectionsKt.m34527m();
        }

        private c() {
        }
    }

    public C1922d(AbstractC8675q __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.f6863c = new C1822b();
        this.f6861a = __db;
        this.f6862b = new a(__db, this);
        this.f6864d = new b(__db);
    }

    @Override // p188P7.AbstractC1921c
    /* JADX INFO: renamed from: a */
    protected void mo7439a(String key, String scopeKey) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(scopeKey, "scopeKey");
        this.f6861a.m37302d();
        InterfaceC9097k interfaceC9097kM37368b = this.f6864d.m37368b();
        interfaceC9097kM37368b.mo37275M(1, key);
        interfaceC9097kM37368b.mo37275M(2, scopeKey);
        try {
            this.f6861a.m37303e();
            try {
                interfaceC9097kM37368b.mo37276R();
                this.f6861a.m37300B();
                this.f6861a.m37305i();
                this.f6864d.m37370h(interfaceC9097kM37368b);
            } catch (Throwable th) {
                this.f6861a.m37305i();
                throw th;
            }
        } catch (Throwable th2) {
            this.f6864d.m37370h(interfaceC9097kM37368b);
            throw th2;
        }
    }

    @Override // p188P7.AbstractC1921c
    /* JADX INFO: renamed from: b */
    public void mo7440b(List keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        this.f6861a.m37303e();
        try {
            super.mo7440b(keys);
            this.f6861a.m37300B();
        } finally {
            this.f6861a.m37305i();
        }
    }

    @Override // p188P7.AbstractC1921c
    /* JADX INFO: renamed from: c */
    protected void mo7441c(List keys) {
        Intrinsics.checkNotNullParameter(keys, "keys");
        this.f6861a.m37302d();
        StringBuilder sbM38045b = AbstractC8904d.m38045b();
        sbM38045b.append("DELETE FROM json_data WHERE `key` IN (");
        AbstractC8904d.m38044a(sbM38045b, keys.size());
        sbM38045b.append(")");
        String string = sbM38045b.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        InterfaceC9097k interfaceC9097kM37304f = this.f6861a.m37304f(string);
        Iterator it = keys.iterator();
        int i10 = 1;
        while (it.hasNext()) {
            interfaceC9097kM37304f.mo37275M(i10, (String) it.next());
            i10++;
        }
        this.f6861a.m37303e();
        try {
            interfaceC9097kM37304f.mo37276R();
            this.f6861a.m37300B();
        } finally {
            this.f6861a.m37305i();
        }
    }

    @Override // p188P7.AbstractC1921c
    /* JADX INFO: renamed from: d */
    protected void mo7442d(C2077b jsonDataEntity) {
        Intrinsics.checkNotNullParameter(jsonDataEntity, "jsonDataEntity");
        this.f6861a.m37302d();
        this.f6861a.m37303e();
        try {
            this.f6862b.m37288j(jsonDataEntity);
            this.f6861a.m37300B();
        } finally {
            this.f6861a.m37305i();
        }
    }

    @Override // p188P7.AbstractC1921c
    /* JADX INFO: renamed from: e */
    protected List mo7443e(String key, String scopeKey) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(scopeKey, "scopeKey");
        C8679u c8679uM37358a = C8679u.f32650o.m37358a("SELECT * FROM json_data WHERE `key` = ? AND scope_key = ? ORDER BY last_updated DESC LIMIT 1;", 2);
        c8679uM37358a.mo37275M(1, key);
        c8679uM37358a.mo37275M(2, scopeKey);
        this.f6861a.m37302d();
        Cursor cursorM38041b = AbstractC8902b.m38041b(this.f6861a, c8679uM37358a, false, null);
        try {
            int iM38039d = AbstractC8901a.m38039d(cursorM38041b, "key");
            int iM38039d2 = AbstractC8901a.m38039d(cursorM38041b, "value");
            int iM38039d3 = AbstractC8901a.m38039d(cursorM38041b, "last_updated");
            int iM38039d4 = AbstractC8901a.m38039d(cursorM38041b, "scope_key");
            int iM38039d5 = AbstractC8901a.m38039d(cursorM38041b, "id");
            ArrayList arrayList = new ArrayList(cursorM38041b.getCount());
            while (cursorM38041b.moveToNext()) {
                String string = cursorM38041b.getString(iM38039d);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = cursorM38041b.getString(iM38039d2);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                Date dateM7078g = this.f6863c.m7078g(cursorM38041b.isNull(iM38039d3) ? null : Long.valueOf(cursorM38041b.getLong(iM38039d3)));
                if (dateM7078g == null) {
                    throw new IllegalStateException("Expected NON-NULL 'java.util.Date', but it was NULL.");
                }
                String string3 = cursorM38041b.getString(iM38039d4);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                C2077b c2077b = new C2077b(string, string2, dateM7078g, string3);
                c2077b.m8038f(cursorM38041b.getLong(iM38039d5));
                arrayList.add(c2077b);
            }
            cursorM38041b.close();
            c8679uM37358a.release();
            return arrayList;
        } catch (Throwable th) {
            cursorM38041b.close();
            c8679uM37358a.release();
            throw th;
        }
    }

    @Override // p188P7.AbstractC1921c
    /* JADX INFO: renamed from: g */
    public void mo7445g(AbstractC1921c.a key, String value, String scopeKey) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(scopeKey, "scopeKey");
        this.f6861a.m37303e();
        try {
            super.mo7445g(key, value, scopeKey);
            this.f6861a.m37300B();
        } finally {
            this.f6861a.m37305i();
        }
    }

    @Override // p188P7.AbstractC1921c
    /* JADX INFO: renamed from: h */
    public void mo7446h(Map fields, String scopeKey) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(scopeKey, "scopeKey");
        this.f6861a.m37303e();
        try {
            super.mo7446h(fields, scopeKey);
            this.f6861a.m37300B();
        } finally {
            this.f6861a.m37305i();
        }
    }

    @Override // p188P7.AbstractC1921c
    /* JADX INFO: renamed from: i */
    public void mo7447i(AbstractC1921c.a key, String scopeKey, Function1 updater) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(scopeKey, "scopeKey");
        Intrinsics.checkNotNullParameter(updater, "updater");
        this.f6861a.m37303e();
        try {
            super.mo7447i(key, scopeKey, updater);
            this.f6861a.m37300B();
        } finally {
            this.f6861a.m37305i();
        }
    }
}
