package p542s1;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.IBinder;
import com.facebook.C4322M;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import p430j3.C7754a;

/* JADX INFO: renamed from: s1.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8923q {

    /* JADX INFO: renamed from: a */
    public static final C8923q f33431a = new C8923q();

    /* JADX INFO: renamed from: b */
    private static final HashMap f33432b = new HashMap();

    /* JADX INFO: renamed from: c */
    private static final HashMap f33433c = new HashMap();

    /* JADX INFO: renamed from: d */
    private static final String f33434d = C4322M.m19014m().getPackageName();

    /* JADX INFO: renamed from: e */
    private static final SharedPreferences f33435e = C4322M.m19014m().getSharedPreferences("com.facebook.internal.SKU_DETAILS", 0);

    /* JADX INFO: renamed from: f */
    private static final SharedPreferences f33436f = C4322M.m19014m().getSharedPreferences("com.facebook.internal.PURCHASE", 0);

    private C8923q() {
    }

    /* JADX INFO: renamed from: a */
    public static final Object m38155a(Context context, IBinder iBinder) {
        if (C7754a.m33777c(C8923q.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            return f33431a.m38167n(context, "com.android.vending.billing.IInAppBillingService$Stub", "asInterface", null, new Object[]{iBinder});
        } catch (Throwable th) {
            C7754a.m33776b(th, C8923q.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m38156b() {
        if (C7754a.m33777c(C8923q.class)) {
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            SharedPreferences sharedPreferences = f33435e;
            long j10 = sharedPreferences.getLong("LAST_CLEARED_TIME", 0L);
            if (j10 == 0) {
                sharedPreferences.edit().putLong("LAST_CLEARED_TIME", jCurrentTimeMillis).apply();
            } else if (jCurrentTimeMillis - j10 > 604800) {
                sharedPreferences.edit().clear().putLong("LAST_CLEARED_TIME", jCurrentTimeMillis).apply();
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C8923q.class);
        }
    }

    /* JADX INFO: renamed from: c */
    private final ArrayList m38157c(ArrayList arrayList) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            ArrayList arrayList2 = new ArrayList();
            SharedPreferences.Editor editorEdit = f33436f.edit();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    String string = jSONObject.getString("productId");
                    long j10 = jSONObject.getLong("purchaseTime");
                    String string2 = jSONObject.getString("purchaseToken");
                    if (jCurrentTimeMillis - (j10 / 1000) <= 86400 && !Intrinsics.m34617b(f33436f.getString(string, ""), string2)) {
                        editorEdit.putString(string, string2);
                        arrayList2.add(str);
                    }
                } catch (JSONException unused) {
                }
            }
            editorEdit.apply();
            return arrayList2;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private final Class m38158d(Context context, String str) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            HashMap map = f33433c;
            Class cls = (Class) map.get(str);
            if (cls != null) {
                return cls;
            }
            Class clsM38196b = C8927u.m38196b(context, str);
            if (clsM38196b == null) {
                return clsM38196b;
            }
            map.put(str, clsM38196b);
            return clsM38196b;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:0x0070  */
    /* JADX INFO: renamed from: e */
    private final Method m38159e(Class cls, String str) {
        Class[] clsArr;
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            HashMap map = f33432b;
            Method method = (Method) map.get(str);
            if (method != null) {
                return method;
            }
            Class TYPE = Integer.TYPE;
            switch (str) {
                case "getPurchases":
                    Intrinsics.checkNotNullExpressionValue(TYPE, "TYPE");
                    clsArr = new Class[]{TYPE, String.class, String.class, String.class};
                    break;
                case "isBillingSupported":
                    Intrinsics.checkNotNullExpressionValue(TYPE, "TYPE");
                    clsArr = new Class[]{TYPE, String.class, String.class};
                    break;
                case "asInterface":
                    clsArr = new Class[]{IBinder.class};
                    break;
                case "getPurchaseHistory":
                    Intrinsics.checkNotNullExpressionValue(TYPE, "TYPE");
                    clsArr = new Class[]{TYPE, String.class, String.class, String.class, Bundle.class};
                    break;
                case "getSkuDetails":
                    Intrinsics.checkNotNullExpressionValue(TYPE, "TYPE");
                    clsArr = new Class[]{TYPE, String.class, String.class, Bundle.class};
                    break;
                default:
                    clsArr = null;
                    break;
            }
            Method methodM38197c = clsArr == null ? C8927u.m38197c(cls, str, null) : C8927u.m38197c(cls, str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            if (methodM38197c != null) {
                map.put(str, methodM38197c);
            }
            return methodM38197c;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0089  */
    /* JADX INFO: renamed from: f */
    private final ArrayList m38160f(Context context, Object obj, String str) {
        ArrayList<String> stringArrayList;
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (m38168o(context, obj, str)) {
                int i10 = 0;
                String string = null;
                boolean z10 = false;
                do {
                    Object objM38167n = m38167n(context, "com.android.vending.billing.IInAppBillingService", "getPurchaseHistory", obj, new Object[]{6, f33434d, str, string, new Bundle()});
                    if (objM38167n != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                        Bundle bundle = (Bundle) objM38167n;
                        if (bundle.getInt("RESPONSE_CODE") != 0 || (stringArrayList = bundle.getStringArrayList("INAPP_PURCHASE_DATA_LIST")) == null) {
                            string = null;
                        } else {
                            for (String str2 : stringArrayList) {
                                try {
                                    if (jCurrentTimeMillis - (new JSONObject(str2).getLong("purchaseTime") / 1000) > 1200) {
                                        z10 = true;
                                        break;
                                    }
                                    arrayList.add(str2);
                                    i10++;
                                } catch (JSONException unused) {
                                }
                            }
                            string = bundle.getString("INAPP_CONTINUATION_TOKEN");
                        }
                    } else {
                        string = null;
                    }
                    if (i10 >= 30 || string == null) {
                        break;
                    }
                } while (!z10);
            }
            return arrayList;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: g */
    public static final ArrayList m38161g(Context context, Object obj) {
        C8923q c8923q;
        Class clsM38158d;
        if (C7754a.m33777c(C8923q.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            ArrayList arrayList = new ArrayList();
            if (obj != null && (clsM38158d = (c8923q = f33431a).m38158d(context, "com.android.vending.billing.IInAppBillingService")) != null && c8923q.m38159e(clsM38158d, "getPurchaseHistory") != null) {
                return c8923q.m38157c(c8923q.m38160f(context, obj, "inapp"));
            }
            return arrayList;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8923q.class);
            return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0055  */
    /* JADX INFO: renamed from: h */
    private final ArrayList m38162h(Context context, Object obj, String str) {
        C8923q c8923q;
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            ArrayList arrayList = new ArrayList();
            if (obj != null && m38168o(context, obj, str)) {
                int size = 0;
                String string = null;
                while (true) {
                    c8923q = this;
                    Context context2 = context;
                    Object obj2 = obj;
                    try {
                        Object objM38167n = c8923q.m38167n(context2, "com.android.vending.billing.IInAppBillingService", "getPurchases", obj2, new Object[]{3, f33434d, str, string});
                        if (objM38167n == null) {
                            string = null;
                            if (size >= 30) {
                                break;
                            }
                            break;
                            break;
                        }
                        Bundle bundle = (Bundle) objM38167n;
                        if (bundle.getInt("RESPONSE_CODE") == 0) {
                            ArrayList<String> stringArrayList = bundle.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
                            if (stringArrayList == null) {
                                break;
                            }
                            size += stringArrayList.size();
                            arrayList.addAll(stringArrayList);
                            string = bundle.getString("INAPP_CONTINUATION_TOKEN");
                        } else {
                            string = null;
                        }
                        if (size >= 30 || string == null) {
                            break;
                        }
                        this = c8923q;
                        context = context2;
                        obj = obj2;
                    } catch (Throwable th) {
                        th = th;
                        C7754a.m33776b(th, c8923q);
                        return null;
                    }
                }
            }
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            c8923q = this;
        }
    }

    /* JADX INFO: renamed from: i */
    public static final ArrayList m38163i(Context context, Object obj) {
        if (C7754a.m33777c(C8923q.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            C8923q c8923q = f33431a;
            return c8923q.m38157c(c8923q.m38162h(context, obj, "inapp"));
        } catch (Throwable th) {
            C7754a.m33776b(th, C8923q.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: j */
    public static final ArrayList m38164j(Context context, Object obj) {
        if (C7754a.m33777c(C8923q.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            C8923q c8923q = f33431a;
            return c8923q.m38157c(c8923q.m38162h(context, obj, "subs"));
        } catch (Throwable th) {
            C7754a.m33776b(th, C8923q.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: k */
    public static final Map m38165k(Context context, ArrayList skuList, Object obj, boolean z10) {
        if (C7754a.m33777c(C8923q.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(skuList, "skuList");
            Map mapM38169p = f33431a.m38169p(skuList);
            ArrayList arrayList = new ArrayList();
            Iterator it = skuList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (!mapM38169p.containsKey(str)) {
                    arrayList.add(str);
                }
            }
            mapM38169p.putAll(f33431a.m38166l(context, arrayList, obj, z10));
            return mapM38169p;
        } catch (Throwable th) {
            C7754a.m33776b(th, C8923q.class);
            return null;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    /* JADX INFO: renamed from: l */
    private final Map m38166l(Context context, ArrayList arrayList, Object obj, boolean z10) {
        C8923q c8923q;
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (obj != null && !arrayList.isEmpty()) {
                Bundle bundle = new Bundle();
                bundle.putStringArrayList("ITEM_ID_LIST", arrayList);
                c8923q = this;
                try {
                    Object objM38167n = c8923q.m38167n(context, "com.android.vending.billing.IInAppBillingService", "getSkuDetails", obj, new Object[]{3, f33434d, z10 ? "subs" : "inapp", bundle});
                    if (objM38167n != null) {
                        Bundle bundle2 = (Bundle) objM38167n;
                        if (bundle2.getInt("RESPONSE_CODE") == 0) {
                            ArrayList<String> stringArrayList = bundle2.getStringArrayList("DETAILS_LIST");
                            if (stringArrayList != null && arrayList.size() == stringArrayList.size()) {
                                int size = arrayList.size();
                                for (int i10 = 0; i10 < size; i10++) {
                                    Object obj2 = arrayList.get(i10);
                                    Intrinsics.checkNotNullExpressionValue(obj2, "skuList[i]");
                                    String str = stringArrayList.get(i10);
                                    Intrinsics.checkNotNullExpressionValue(str, "skuDetailsList[i]");
                                    linkedHashMap.put(obj2, str);
                                }
                            }
                            c8923q.m38170q(linkedHashMap);
                            return linkedHashMap;
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    C7754a.m33776b(th, c8923q);
                    return null;
                }
            }
            return linkedHashMap;
        } catch (Throwable th2) {
            th = th2;
            c8923q = this;
            C7754a.m33776b(th, c8923q);
            return null;
        }
    }

    /* JADX INFO: renamed from: n */
    private final Object m38167n(Context context, String str, String str2, Object obj, Object[] objArr) {
        Method methodM38159e;
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            Class clsM38158d = m38158d(context, str);
            if (clsM38158d == null || (methodM38159e = m38159e(clsM38158d, str2)) == null) {
                return null;
            }
            return C8927u.m38199e(clsM38158d, methodM38159e, obj, Arrays.copyOf(objArr, objArr.length));
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: o */
    private final boolean m38168o(Context context, Object obj, String str) {
        C8923q c8923q;
        if (C7754a.m33777c(this) || obj == null) {
            return false;
        }
        try {
            c8923q = this;
            try {
                Object objM38167n = c8923q.m38167n(context, "com.android.vending.billing.IInAppBillingService", "isBillingSupported", obj, new Object[]{3, f33434d, str});
                return objM38167n != null && ((Integer) objM38167n).intValue() == 0;
            } catch (Throwable th) {
                th = th;
                C7754a.m33776b(th, c8923q);
                return false;
            }
        } catch (Throwable th2) {
            th = th2;
            c8923q = this;
        }
    }

    /* JADX INFO: renamed from: p */
    private final Map m38169p(ArrayList arrayList) {
        if (C7754a.m33777c(this)) {
            return null;
        }
        try {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String sku = (String) it.next();
                String string = f33435e.getString(sku, null);
                if (string != null) {
                    List listSplit$default = StringsKt.split$default(string, new String[]{";"}, false, 2, 2, null);
                    if (jCurrentTimeMillis - Long.parseLong((String) listSplit$default.get(0)) < 43200) {
                        Intrinsics.checkNotNullExpressionValue(sku, "sku");
                        linkedHashMap.put(sku, listSplit$default.get(1));
                    } else {
                        continue;
                    }
                }
            }
            return linkedHashMap;
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return null;
        }
    }

    /* JADX INFO: renamed from: q */
    private final void m38170q(Map map) {
        if (C7754a.m33777c(this)) {
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            SharedPreferences.Editor editorEdit = f33435e.edit();
            for (Map.Entry entry : map.entrySet()) {
                editorEdit.putString((String) entry.getKey(), jCurrentTimeMillis + ';' + ((String) entry.getValue()));
            }
            editorEdit.apply();
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
        }
    }

    /* JADX INFO: renamed from: m */
    public final boolean m38171m(String skuDetail) {
        if (C7754a.m33777c(this)) {
            return false;
        }
        try {
            Intrinsics.checkNotNullParameter(skuDetail, "skuDetail");
            try {
                String strOptString = new JSONObject(skuDetail).optString("freeTrialPeriod");
                return strOptString != null && strOptString.length() > 0;
            } catch (JSONException unused) {
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, this);
            return false;
        }
    }
}
