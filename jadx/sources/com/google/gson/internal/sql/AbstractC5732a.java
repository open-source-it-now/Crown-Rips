package com.google.gson.internal.sql;

import com.google.gson.InterfaceC5742s;
import com.google.gson.internal.bind.AbstractC5726a;
import java.sql.Date;
import java.sql.Timestamp;

/* JADX INFO: renamed from: com.google.gson.internal.sql.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5732a {

    /* JADX INFO: renamed from: a */
    public static final boolean f22182a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC5726a f22183b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC5726a f22184c;

    /* JADX INFO: renamed from: d */
    public static final InterfaceC5742s f22185d;

    /* JADX INFO: renamed from: e */
    public static final InterfaceC5742s f22186e;

    /* JADX INFO: renamed from: f */
    public static final InterfaceC5742s f22187f;

    /* JADX INFO: renamed from: com.google.gson.internal.sql.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC5726a {
        a(Class cls) {
            super(cls);
        }
    }

    /* JADX INFO: renamed from: com.google.gson.internal.sql.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends AbstractC5726a {
        b(Class cls) {
            super(cls);
        }
    }

    static {
        boolean z10;
        try {
            Class.forName("java.sql.Date");
            z10 = true;
        } catch (ClassNotFoundException unused) {
            z10 = false;
        }
        f22182a = z10;
        if (z10) {
            f22183b = new a(Date.class);
            f22184c = new b(Timestamp.class);
            f22185d = SqlDateTypeAdapter.f22176b;
            f22186e = SqlTimeTypeAdapter.f22178b;
            f22187f = SqlTimestampTypeAdapter.f22180b;
            return;
        }
        f22183b = null;
        f22184c = null;
        f22185d = null;
        f22186e = null;
        f22187f = null;
    }
}
