package p282X5;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.UUID;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import p356d6.AbstractC6019c;

/* JADX INFO: renamed from: X5.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C2828g {

    /* JADX INFO: renamed from: a */
    private final ReentrantReadWriteLock f10141a;

    /* JADX INFO: renamed from: b */
    private final ReentrantReadWriteLock.ReadLock f10142b;

    /* JADX INFO: renamed from: c */
    private final ReentrantReadWriteLock.WriteLock f10143c;

    /* JADX INFO: renamed from: d */
    private String f10144d;

    /* JADX INFO: renamed from: e */
    private String f10145e;

    /* JADX INFO: renamed from: f */
    private String f10146f;

    /* JADX INFO: renamed from: g */
    private String f10147g;

    /* JADX INFO: renamed from: h */
    private String f10148h;

    /* JADX INFO: renamed from: i */
    private long f10149i;

    /* JADX INFO: renamed from: j */
    private SharedPreferences f10150j;

    private C2828g() {
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        this.f10141a = reentrantReadWriteLock;
        this.f10142b = reentrantReadWriteLock.readLock();
        this.f10143c = reentrantReadWriteLock.writeLock();
        this.f10144d = null;
        this.f10145e = null;
        this.f10146f = null;
        this.f10147g = null;
        this.f10148h = null;
    }

    /* JADX INFO: renamed from: g */
    public static C2828g m11057g(Context context) {
        C2828g c2828g = new C2828g();
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.optimove.sdk.user_ids", 0);
        c2828g.f10150j = sharedPreferences;
        c2828g.f10144d = sharedPreferences.getString("userId", null);
        c2828g.f10147g = c2828g.f10150j.getString("userEmail", null);
        String string = c2828g.f10150j.getString("visitorId", null);
        c2828g.f10145e = string;
        if (string == null) {
            c2828g.m11066j(UUID.randomUUID().toString().replaceAll("-", ""));
        }
        String string2 = c2828g.f10150j.getString("initial_visitor_id", null);
        c2828g.f10146f = string2;
        if (string2 == null) {
            c2828g.f10146f = c2828g.f10145e;
            c2828g.f10150j.edit().putString("initial_visitor_id", c2828g.f10146f).apply();
        }
        String string3 = c2828g.f10150j.getString("installationIdKey", null);
        if (string3 != null) {
            c2828g.f10148h = string3;
        } else {
            String string4 = context.getSharedPreferences("com.optimove.sdk.registration_preferences", 0).getString("deviceIdKey", null);
            if (string4 != null) {
                c2828g.f10150j.edit().putString("installationIdKey", string4).apply();
                c2828g.f10148h = string4;
            } else {
                String string5 = UUID.randomUUID().toString();
                c2828g.f10150j.edit().putString("installationIdKey", string5).apply();
                c2828g.f10148h = string5;
            }
        }
        SharedPreferences sharedPreferences2 = context.getSharedPreferences("com.optimove.sdk.realtime_shared_pref", 0);
        if (sharedPreferences2.contains("first_visit_timestamp")) {
            c2828g.f10149i = sharedPreferences2.getLong("first_visit_timestamp", AbstractC6019c.m25606c());
            return c2828g;
        }
        c2828g.f10149i = AbstractC6019c.m25606c();
        sharedPreferences2.edit().putLong("first_visit_timestamp", c2828g.f10149i).apply();
        return c2828g;
    }

    /* JADX INFO: renamed from: a */
    public String m11058a() {
        this.f10142b.lock();
        String str = this.f10147g;
        this.f10142b.unlock();
        return str;
    }

    /* JADX INFO: renamed from: b */
    public long m11059b() {
        return this.f10149i;
    }

    /* JADX INFO: renamed from: c */
    public String m11060c() {
        return this.f10146f;
    }

    /* JADX INFO: renamed from: d */
    public String m11061d() {
        return this.f10148h;
    }

    /* JADX INFO: renamed from: e */
    public String m11062e() {
        this.f10142b.lock();
        String str = this.f10144d;
        this.f10142b.unlock();
        return str;
    }

    /* JADX INFO: renamed from: f */
    public String m11063f() {
        this.f10142b.lock();
        String str = this.f10145e;
        this.f10142b.unlock();
        return str;
    }

    /* JADX INFO: renamed from: h */
    public void m11064h(String str) {
        this.f10143c.lock();
        try {
            this.f10147g = str;
            this.f10150j.edit().putString("userEmail", str).apply();
        } finally {
            this.f10143c.unlock();
        }
    }

    /* JADX INFO: renamed from: i */
    public void m11065i(String str) {
        this.f10143c.lock();
        try {
            this.f10144d = str;
            this.f10150j.edit().putString("userId", str).apply();
        } finally {
            this.f10143c.unlock();
        }
    }

    /* JADX INFO: renamed from: j */
    public void m11066j(String str) {
        this.f10143c.lock();
        try {
            this.f10145e = str;
            this.f10150j.edit().putString("visitorId", str).apply();
        } finally {
            this.f10143c.unlock();
        }
    }
}
