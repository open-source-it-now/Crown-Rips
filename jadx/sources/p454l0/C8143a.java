package p454l0;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.firebase.messaging.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* JADX INFO: renamed from: l0.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8143a {

    /* JADX INFO: renamed from: f */
    private static final Object f30962f = new Object();

    /* JADX INFO: renamed from: g */
    private static C8143a f30963g;

    /* JADX INFO: renamed from: a */
    private final Context f30964a;

    /* JADX INFO: renamed from: b */
    private final HashMap f30965b = new HashMap();

    /* JADX INFO: renamed from: c */
    private final HashMap f30966c = new HashMap();

    /* JADX INFO: renamed from: d */
    private final ArrayList f30967d = new ArrayList();

    /* JADX INFO: renamed from: e */
    private final Handler f30968e;

    /* JADX INFO: renamed from: l0.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends Handler {
        a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                super.handleMessage(message);
            } else {
                C8143a.this.m35084a();
            }
        }
    }

    /* JADX INFO: renamed from: l0.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b {

        /* JADX INFO: renamed from: a */
        final Intent f30970a;

        /* JADX INFO: renamed from: b */
        final ArrayList f30971b;

        b(Intent intent, ArrayList arrayList) {
            this.f30970a = intent;
            this.f30971b = arrayList;
        }
    }

    /* JADX INFO: renamed from: l0.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c {

        /* JADX INFO: renamed from: a */
        final IntentFilter f30972a;

        /* JADX INFO: renamed from: b */
        final BroadcastReceiver f30973b;

        /* JADX INFO: renamed from: c */
        boolean f30974c;

        /* JADX INFO: renamed from: d */
        boolean f30975d;

        c(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
            this.f30972a = intentFilter;
            this.f30973b = broadcastReceiver;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(128);
            sb2.append("Receiver{");
            sb2.append(this.f30973b);
            sb2.append(" filter=");
            sb2.append(this.f30972a);
            if (this.f30975d) {
                sb2.append(" DEAD");
            }
            sb2.append("}");
            return sb2.toString();
        }
    }

    private C8143a(Context context) {
        this.f30964a = context;
        this.f30968e = new a(context.getMainLooper());
    }

    /* JADX INFO: renamed from: b */
    public static C8143a m35083b(Context context) {
        C8143a c8143a;
        synchronized (f30962f) {
            try {
                if (f30963g == null) {
                    f30963g = new C8143a(context.getApplicationContext());
                }
                c8143a = f30963g;
            } catch (Throwable th) {
                throw th;
            }
        }
        return c8143a;
    }

    /* JADX INFO: renamed from: a */
    void m35084a() {
        int size;
        b[] bVarArr;
        while (true) {
            synchronized (this.f30965b) {
                try {
                    size = this.f30967d.size();
                    if (size <= 0) {
                        return;
                    }
                    bVarArr = new b[size];
                    this.f30967d.toArray(bVarArr);
                    this.f30967d.clear();
                } catch (Throwable th) {
                    throw th;
                }
            }
            for (int i10 = 0; i10 < size; i10++) {
                b bVar = bVarArr[i10];
                int size2 = bVar.f30971b.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    c cVar = (c) bVar.f30971b.get(i11);
                    if (!cVar.f30975d) {
                        cVar.f30973b.onReceive(this.f30964a, bVar.f30970a);
                    }
                }
            }
        }
    }

    /* JADX INFO: renamed from: c */
    public void m35085c(BroadcastReceiver broadcastReceiver, IntentFilter intentFilter) {
        synchronized (this.f30965b) {
            try {
                c cVar = new c(intentFilter, broadcastReceiver);
                ArrayList arrayList = (ArrayList) this.f30965b.get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList(1);
                    this.f30965b.put(broadcastReceiver, arrayList);
                }
                arrayList.add(cVar);
                for (int i10 = 0; i10 < intentFilter.countActions(); i10++) {
                    String action = intentFilter.getAction(i10);
                    ArrayList arrayList2 = (ArrayList) this.f30966c.get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList(1);
                        this.f30966c.put(action, arrayList2);
                    }
                    arrayList2.add(cVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public boolean m35086d(Intent intent) {
        String str;
        synchronized (this.f30965b) {
            try {
                String action = intent.getAction();
                String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f30964a.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z10 = (intent.getFlags() & 8) != 0;
                if (z10) {
                    Log.v("LocalBroadcastManager", "Resolving type " + strResolveTypeIfNeeded + " scheme " + scheme + " of intent " + intent);
                }
                ArrayList arrayList = (ArrayList) this.f30966c.get(intent.getAction());
                if (arrayList != null) {
                    if (z10) {
                        Log.v("LocalBroadcastManager", "Action list: " + arrayList);
                    }
                    ArrayList arrayList2 = null;
                    int i10 = 0;
                    while (i10 < arrayList.size()) {
                        c cVar = (c) arrayList.get(i10);
                        if (z10) {
                            Log.v("LocalBroadcastManager", "Matching against filter " + cVar.f30972a);
                        }
                        if (cVar.f30974c) {
                            if (z10) {
                                Log.v("LocalBroadcastManager", "  Filter's target already added");
                            }
                            action = action;
                        } else {
                            int iMatch = cVar.f30972a.match(action, strResolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager");
                            if (iMatch >= 0) {
                                if (z10) {
                                    Log.v("LocalBroadcastManager", "  Filter matched!  match=0x" + Integer.toHexString(iMatch));
                                }
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                }
                                arrayList2.add(cVar);
                                cVar.f30974c = true;
                            } else {
                                action = action;
                                if (z10) {
                                    if (iMatch == -4) {
                                        str = "category";
                                    } else if (iMatch == -3) {
                                        str = "action";
                                    } else if (iMatch != -2) {
                                        str = iMatch != -1 ? "unknown reason" : "type";
                                    } else {
                                        str = Constants.ScionAnalytics.MessageType.DATA_MESSAGE;
                                    }
                                    Log.v("LocalBroadcastManager", "  Filter did not match: " + str);
                                }
                            }
                        }
                        i10++;
                        action = action;
                    }
                    if (arrayList2 != null) {
                        for (int i11 = 0; i11 < arrayList2.size(); i11++) {
                            ((c) arrayList2.get(i11)).f30974c = false;
                        }
                        this.f30967d.add(new b(intent, arrayList2));
                        if (!this.f30968e.hasMessages(1)) {
                            this.f30968e.sendEmptyMessage(1);
                        }
                        return true;
                    }
                }
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public void m35087e(BroadcastReceiver broadcastReceiver) {
        synchronized (this.f30965b) {
            try {
                ArrayList arrayList = (ArrayList) this.f30965b.remove(broadcastReceiver);
                if (arrayList == null) {
                    return;
                }
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    c cVar = (c) arrayList.get(size);
                    cVar.f30975d = true;
                    for (int i10 = 0; i10 < cVar.f30972a.countActions(); i10++) {
                        String action = cVar.f30972a.getAction(i10);
                        ArrayList arrayList2 = (ArrayList) this.f30966c.get(action);
                        if (arrayList2 != null) {
                            for (int size2 = arrayList2.size() - 1; size2 >= 0; size2--) {
                                c cVar2 = (c) arrayList2.get(size2);
                                if (cVar2.f30973b == broadcastReceiver) {
                                    cVar2.f30975d = true;
                                    arrayList2.remove(size2);
                                }
                            }
                            if (arrayList2.size() <= 0) {
                                this.f30966c.remove(action);
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
