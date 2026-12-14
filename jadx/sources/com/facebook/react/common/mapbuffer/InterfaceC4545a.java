package com.facebook.react.common.mapbuffer;

import kotlin.enums.EnumEntries;
import kotlin.ranges.IntRange;
import okhttp3.internal.http2.Settings;
import p524q8.AbstractC8800a;
import p623y8.InterfaceC9409a;

/* JADX INFO: renamed from: com.facebook.react.common.mapbuffer.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public interface InterfaceC4545a extends Iterable, InterfaceC9409a {

    /* JADX INFO: renamed from: l */
    public static final a f18382l = a.f18383a;

    /* JADX INFO: renamed from: com.facebook.react.common.mapbuffer.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ a f18383a = new a();

        /* JADX INFO: renamed from: b */
        private static final IntRange f18384b = new IntRange(0, Settings.DEFAULT_INITIAL_WINDOW_SIZE);

        private a() {
        }

        /* JADX INFO: renamed from: a */
        public final IntRange m20188a() {
            return f18384b;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.common.mapbuffer.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum b {
        BOOL,
        INT,
        DOUBLE,
        STRING,
        MAP,
        LONG;


        /* JADX INFO: renamed from: n */
        private static final /* synthetic */ EnumEntries f18392n = AbstractC8800a.m37687a(m20189a());
    }

    /* JADX INFO: renamed from: com.facebook.react.common.mapbuffer.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface c {
        /* JADX INFO: renamed from: a */
        long mo20177a();

        /* JADX INFO: renamed from: b */
        double mo20178b();

        /* JADX INFO: renamed from: c */
        String mo20179c();

        /* JADX INFO: renamed from: d */
        int mo20180d();

        /* JADX INFO: renamed from: e */
        InterfaceC4545a mo20181e();

        /* JADX INFO: renamed from: f */
        boolean mo20182f();

        int getKey();

        b getType();
    }

    /* JADX INFO: renamed from: f1 */
    InterfaceC4545a mo20173f1(int i10);

    boolean getBoolean(int i10);

    int getCount();

    double getDouble(int i10);

    int getInt(int i10);

    String getString(int i10);

    /* JADX INFO: renamed from: p */
    boolean mo20174p(int i10);
}
