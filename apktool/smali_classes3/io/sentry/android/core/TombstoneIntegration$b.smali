.class public Lio/sentry/android/core/TombstoneIntegration$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lio/sentry/android/core/d0$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/sentry/android/core/TombstoneIntegration;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field private final a:Lio/sentry/android/core/SentryAndroidOptions;


# direct methods
.method public constructor <init>(Lio/sentry/android/core/SentryAndroidOptions;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lio/sentry/android/core/TombstoneIntegration$b;->a:Lio/sentry/android/core/SentryAndroidOptions;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a()I
    .locals 0

    .line 1
    const/4 p0, 0x5

    .line 2
    return p0
.end method

.method public b()Ljava/lang/Long;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/android/core/TombstoneIntegration$b;->a:Lio/sentry/android/core/SentryAndroidOptions;

    .line 2
    .line 3
    invoke-static {p0}, Lio/sentry/android/core/cache/f;->T(Lio/sentry/w3;)Ljava/lang/Long;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public c()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "Tombstone"

    .line 2
    .line 3
    return-object p0
.end method

.method public d()Z
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/android/core/TombstoneIntegration$b;->a:Lio/sentry/android/core/SentryAndroidOptions;

    .line 2
    .line 3
    invoke-virtual {p0}, Lio/sentry/android/core/SentryAndroidOptions;->isReportHistoricalTombstones()Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public e(Landroid/app/ApplicationExitInfo;Z)Lio/sentry/android/core/d0$b;
    .locals 10

    .line 1
    const/4 v1, 0x0

    .line 2
    :try_start_0
    invoke-static {p1}, Lio/sentry/android/core/W;->a(Landroid/app/ApplicationExitInfo;)Ljava/io/InputStream;

    .line 3
    .line 4
    .line 5
    move-result-object v0

    .line 6
    if-nez v0, :cond_0

    .line 7
    .line 8
    iget-object p2, p0, Lio/sentry/android/core/TombstoneIntegration$b;->a:Lio/sentry/android/core/SentryAndroidOptions;

    .line 9
    .line 10
    invoke-virtual {p2}, Lio/sentry/w3;->getLogger()Lio/sentry/ILogger;

    .line 11
    .line 12
    .line 13
    move-result-object p2

    .line 14
    sget-object v0, Lio/sentry/f3;->WARNING:Lio/sentry/f3;

    .line 15
    .line 16
    const-string v2, "No tombstone InputStream available for ApplicationExitInfo from %s"

    .line 17
    .line 18
    sget-object v3, Ljava/time/format/DateTimeFormatter;->ISO_INSTANT:Ljava/time/format/DateTimeFormatter;

    .line 19
    .line 20
    invoke-static {p1}, Lp6/e;->a(Landroid/app/ApplicationExitInfo;)J

    .line 21
    .line 22
    .line 23
    move-result-wide v4

    .line 24
    invoke-static {v4, v5}, Ljava/time/Instant;->ofEpochMilli(J)Ljava/time/Instant;

    .line 25
    .line 26
    .line 27
    move-result-object v4

    .line 28
    invoke-virtual {v3, v4}, Ljava/time/format/DateTimeFormatter;->format(Ljava/time/temporal/TemporalAccessor;)Ljava/lang/String;

    .line 29
    .line 30
    .line 31
    move-result-object v3

    .line 32
    filled-new-array {v3}, [Ljava/lang/Object;

    .line 33
    .line 34
    .line 35
    move-result-object v3

    .line 36
    invoke-interface {p2, v0, v2, v3}, Lio/sentry/ILogger;->c(Lio/sentry/f3;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    return-object v1

    .line 40
    :catchall_0
    move-exception v0

    .line 41
    move-object p2, v0

    .line 42
    goto :goto_1

    .line 43
    :cond_0
    new-instance v2, Lio/sentry/android/core/internal/tombstone/a;

    .line 44
    .line 45
    invoke-direct {v2, v0}, Lio/sentry/android/core/internal/tombstone/a;-><init>(Ljava/io/InputStream;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 46
    .line 47
    .line 48
    :try_start_1
    invoke-virtual {v2}, Lio/sentry/android/core/internal/tombstone/a;->p()Lio/sentry/V2;

    .line 49
    .line 50
    .line 51
    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 52
    :try_start_2
    invoke-virtual {v2}, Lio/sentry/android/core/internal/tombstone/a;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 53
    .line 54
    .line 55
    invoke-static {p1}, Lp6/e;->a(Landroid/app/ApplicationExitInfo;)J

    .line 56
    .line 57
    .line 58
    move-result-wide v7

    .line 59
    invoke-static {v7, v8}, Lio/sentry/l;->e(J)Ljava/util/Date;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-virtual {v0, p1}, Lio/sentry/V2;->G0(Ljava/util/Date;)V

    .line 64
    .line 65
    .line 66
    new-instance v3, Lio/sentry/android/core/TombstoneIntegration$a;

    .line 67
    .line 68
    iget-object p1, p0, Lio/sentry/android/core/TombstoneIntegration$b;->a:Lio/sentry/android/core/SentryAndroidOptions;

    .line 69
    .line 70
    invoke-virtual {p1}, Lio/sentry/w3;->getFlushTimeoutMillis()J

    .line 71
    .line 72
    .line 73
    move-result-wide v4

    .line 74
    iget-object p0, p0, Lio/sentry/android/core/TombstoneIntegration$b;->a:Lio/sentry/android/core/SentryAndroidOptions;

    .line 75
    .line 76
    invoke-virtual {p0}, Lio/sentry/w3;->getLogger()Lio/sentry/ILogger;

    .line 77
    .line 78
    .line 79
    move-result-object v6

    .line 80
    move v9, p2

    .line 81
    invoke-direct/range {v3 .. v9}, Lio/sentry/android/core/TombstoneIntegration$a;-><init>(JLio/sentry/ILogger;JZ)V

    .line 82
    .line 83
    .line 84
    invoke-static {v3}, Lio/sentry/util/l;->c(Ljava/lang/Object;)Lio/sentry/H;

    .line 85
    .line 86
    .line 87
    move-result-object p0

    .line 88
    new-instance p1, Lio/sentry/android/core/d0$b;

    .line 89
    .line 90
    invoke-direct {p1, v0, p0, v3}, Lio/sentry/android/core/d0$b;-><init>(Lio/sentry/V2;Lio/sentry/H;Lio/sentry/hints/d;)V

    .line 91
    .line 92
    .line 93
    return-object p1

    .line 94
    :catchall_1
    move-exception v0

    .line 95
    move-object p2, v0

    .line 96
    :try_start_3
    invoke-virtual {v2}, Lio/sentry/android/core/internal/tombstone/a;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    .line 97
    .line 98
    .line 99
    goto :goto_0

    .line 100
    :catchall_2
    move-exception v0

    .line 101
    :try_start_4
    invoke-virtual {p2, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 102
    .line 103
    .line 104
    :goto_0
    throw p2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    .line 105
    :goto_1
    iget-object p0, p0, Lio/sentry/android/core/TombstoneIntegration$b;->a:Lio/sentry/android/core/SentryAndroidOptions;

    .line 106
    .line 107
    invoke-virtual {p0}, Lio/sentry/w3;->getLogger()Lio/sentry/ILogger;

    .line 108
    .line 109
    .line 110
    move-result-object p0

    .line 111
    sget-object v0, Lio/sentry/f3;->WARNING:Lio/sentry/f3;

    .line 112
    .line 113
    sget-object v2, Ljava/time/format/DateTimeFormatter;->ISO_INSTANT:Ljava/time/format/DateTimeFormatter;

    .line 114
    .line 115
    invoke-static {p1}, Lp6/e;->a(Landroid/app/ApplicationExitInfo;)J

    .line 116
    .line 117
    .line 118
    move-result-wide v3

    .line 119
    invoke-static {v3, v4}, Ljava/time/Instant;->ofEpochMilli(J)Ljava/time/Instant;

    .line 120
    .line 121
    .line 122
    move-result-object p1

    .line 123
    invoke-virtual {v2, p1}, Ljava/time/format/DateTimeFormatter;->format(Ljava/time/temporal/TemporalAccessor;)Ljava/lang/String;

    .line 124
    .line 125
    .line 126
    move-result-object p1

    .line 127
    invoke-virtual {p2}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 128
    .line 129
    .line 130
    move-result-object p2

    .line 131
    filled-new-array {p1, p2}, [Ljava/lang/Object;

    .line 132
    .line 133
    .line 134
    move-result-object p1

    .line 135
    const-string p2, "Failed to parse tombstone from %s: %s"

    .line 136
    .line 137
    invoke-interface {p0, v0, p2, p1}, Lio/sentry/ILogger;->c(Lio/sentry/f3;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 138
    .line 139
    .line 140
    return-object v1
.end method
