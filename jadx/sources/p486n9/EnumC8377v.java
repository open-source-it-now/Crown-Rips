package p486n9;

import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p524q8.AbstractC8800a;

/* JADX INFO: renamed from: n9.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public enum EnumC8377v {
    VISIBILITY(true),
    MODALITY(true),
    OVERRIDE(true),
    ANNOTATIONS(false),
    INNER(true),
    MEMBER_KIND(true),
    DATA(true),
    INLINE(true),
    EXPECT(true),
    ACTUAL(true),
    CONST(true),
    LATEINIT(true),
    FUN(true),
    VALUE(true);


    /* JADX INFO: renamed from: c */
    public static final Set f31670c;

    /* JADX INFO: renamed from: d */
    public static final Set f31671d;

    /* JADX INFO: renamed from: a */
    private final boolean f31688a;

    /* JADX INFO: renamed from: z */
    private static final /* synthetic */ EnumEntries f31687z = AbstractC8800a.m37687a(m36156a());

    /* JADX INFO: renamed from: b */
    public static final a f31669b = new a(null);

    /* JADX INFO: renamed from: n9.v$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        EnumC8377v[] enumC8377vArrValues = values();
        ArrayList arrayList = new ArrayList();
        for (EnumC8377v enumC8377v : enumC8377vArrValues) {
            if (enumC8377v.f31688a) {
                arrayList.add(enumC8377v);
            }
        }
        f31670c = CollectionsKt.m34272Y0(arrayList);
        f31671d = AbstractC7967j.m34475V0(values());
    }

    EnumC8377v(boolean z10) {
        this.f31688a = z10;
    }
}
