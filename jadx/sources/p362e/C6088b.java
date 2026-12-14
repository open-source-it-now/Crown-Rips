package p362e;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import p462l8.AbstractC8213r;
import p627z.AbstractC9471b;

/* JADX INFO: renamed from: e.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C6088b extends AbstractC6087a {

    /* JADX INFO: renamed from: a */
    public static final a f23035a = new a(null);

    /* JADX INFO: renamed from: e.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Intent m25820a(String[] input) {
            Intrinsics.checkNotNullParameter(input, "input");
            Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", input);
            Intrinsics.checkNotNullExpressionValue(intentPutExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
            return intentPutExtra;
        }

        private a() {
        }
    }

    @Override // p362e.AbstractC6087a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public Intent mo16130a(Context context, String[] input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        return f23035a.m25820a(input);
    }

    @Override // p362e.AbstractC6087a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public AbstractC6087a.a mo25815b(Context context, String[] input) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(input, "input");
        if (input.length == 0) {
            return new AbstractC6087a.a(AbstractC7944L.m34333i());
        }
        for (String str : input) {
            if (AbstractC9471b.m40252a(context, str) != 0) {
                return null;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC8056f.m34708c(AbstractC7944L.m34329e(input.length), 16));
        for (String str2 : input) {
            Pair pairM35247a = AbstractC8213r.m35247a(str2, Boolean.TRUE);
            linkedHashMap.put(pairM35247a.m34239c(), pairM35247a.m34240d());
        }
        return new AbstractC6087a.a(linkedHashMap);
    }

    @Override // p362e.AbstractC6087a
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public Map mo16131c(int i10, Intent intent) {
        if (i10 != -1) {
            return AbstractC7944L.m34333i();
        }
        if (intent == null) {
            return AbstractC7944L.m34333i();
        }
        String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
        int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
        if (intArrayExtra == null || stringArrayExtra == null) {
            return AbstractC7944L.m34333i();
        }
        ArrayList arrayList = new ArrayList(intArrayExtra.length);
        for (int i11 : intArrayExtra) {
            arrayList.add(Boolean.valueOf(i11 == 0));
        }
        return AbstractC7944L.m34342r(CollectionsKt.m34282d1(AbstractC7967j.m34440E(stringArrayExtra), arrayList));
    }
}
