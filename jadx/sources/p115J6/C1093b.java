package p115J6;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8195A;
import p462l8.AbstractC8202g;
import p462l8.C8217v;

/* JADX INFO: renamed from: J6.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1093b {

    /* JADX INFO: renamed from: c */
    public static final a f3508c = new a(null);

    /* JADX INFO: renamed from: a */
    private final Context f3509a;

    /* JADX INFO: renamed from: b */
    private final Lazy f3510b;

    /* JADX INFO: renamed from: J6.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final double m4158a(UUID uuid) {
            Intrinsics.checkNotNullParameter(uuid, "uuid");
            long jM35261b = C8217v.m35261b(uuid.getLeastSignificantBits() ^ uuid.getMostSignificantBits());
            long jM35261b2 = C8217v.m35261b(C8217v.m35261b(jM35261b ^ C8217v.m35261b(jM35261b >>> 30)) * (-4658895280553007687L));
            long jM35261b3 = C8217v.m35261b(C8217v.m35261b(jM35261b2 ^ C8217v.m35261b(jM35261b2 >>> 27)) * (-7723592293110705685L));
            return AbstractC8195A.m35221c(C8217v.m35261b(C8217v.m35261b(jM35261b3 ^ C8217v.m35261b(jM35261b3 >>> 31)) >>> 11)) / 9.007199254740992E15d;
        }

        private a() {
        }
    }

    public C1093b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f3509a = context;
        this.f3510b = AbstractC8202g.m35228a(new Function0() { // from class: J6.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C1093b.m4156c(this.f3507a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final UUID m4156c(C1093b c1093b) {
        SharedPreferences sharedPreferences = c1093b.f3509a.getSharedPreferences("dev.expo.EASSharedPreferences", 0);
        String string = sharedPreferences.getString("eas-client-id", null);
        if (string == null) {
            string = UUID.randomUUID().toString();
            SharedPreferences.Editor editorEdit = sharedPreferences.edit();
            editorEdit.putString("eas-client-id", string);
            editorEdit.apply();
        }
        return UUID.fromString(string);
    }

    /* JADX INFO: renamed from: b */
    public final UUID m4157b() {
        Object value = this.f3510b.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (UUID) value;
    }
}
