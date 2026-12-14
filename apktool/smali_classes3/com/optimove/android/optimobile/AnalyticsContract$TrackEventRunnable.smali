.class Lcom/optimove/android/optimobile/AnalyticsContract$TrackEventRunnable;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/optimove/android/optimobile/AnalyticsContract;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "TrackEventRunnable"
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "com.optimove.android.optimobile.AnalyticsContract$TrackEventRunnable"


# instance fields
.field private eventType:Ljava/lang/String;

.field private happenedAt:J

.field private immediateFlush:Z

.field private mContext:Landroid/content/Context;

.field private properties:Lorg/json/JSONObject;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method constructor <init>(Landroid/content/Context;Ljava/lang/String;JLorg/json/JSONObject;Z)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, p0, Lcom/optimove/android/optimobile/AnalyticsContract$TrackEventRunnable;->mContext:Landroid/content/Context;

    .line 4
    iput-object p2, p0, Lcom/optimove/android/optimobile/AnalyticsContract$TrackEventRunnable;->eventType:Ljava/lang/String;

    .line 5
    iput-wide p3, p0, Lcom/optimove/android/optimobile/AnalyticsContract$TrackEventRunnable;->happenedAt:J

    .line 6
    iput-object p5, p0, Lcom/optimove/android/optimobile/AnalyticsContract$TrackEventRunnable;->properties:Lorg/json/JSONObject;

    .line 7
    iput-boolean p6, p0, Lcom/optimove/android/optimobile/AnalyticsContract$TrackEventRunnable;->immediateFlush:Z

    return-void
.end method


# virtual methods
.method public run()V
    .locals 6

    .line 1
    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    .line 2
    .line 3
    .line 4
    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 6
    .line 7
    .line 8
    move-result-object v0

    .line 9
    new-instance v1, Landroid/content/ContentValues;

    .line 10
    .line 11
    invoke-direct {v1}, Landroid/content/ContentValues;-><init>()V

    .line 12
    .line 13
    .line 14
    const-string v2, "type"

    .line 15
    .line 16
    iget-object v3, p0, Lcom/optimove/android/optimobile/AnalyticsContract$TrackEventRunnable;->eventType:Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v1, v2, v3}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    const-string v2, "uuid"

    .line 22
    .line 23
    invoke-virtual {v1, v2, v0}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 24
    .line 25
    .line 26
    iget-wide v2, p0, Lcom/optimove/android/optimobile/AnalyticsContract$TrackEventRunnable;->happenedAt:J

    .line 27
    .line 28
    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    .line 29
    .line 30
    .line 31
    move-result-object v2

    .line 32
    const-string v3, "happened_at"

    .line 33
    .line 34
    invoke-virtual {v1, v3, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/Long;)V

    .line 35
    .line 36
    .line 37
    iget-object v2, p0, Lcom/optimove/android/optimobile/AnalyticsContract$TrackEventRunnable;->mContext:Landroid/content/Context;

    .line 38
    .line 39
    invoke-static {v2}, Lcom/optimove/android/optimobile/Optimobile;->getCurrentUserIdentifier(Landroid/content/Context;)Ljava/lang/String;

    .line 40
    .line 41
    .line 42
    move-result-object v2

    .line 43
    const-string v3, "user_identifier"

    .line 44
    .line 45
    invoke-virtual {v1, v3, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    iget-object v2, p0, Lcom/optimove/android/optimobile/AnalyticsContract$TrackEventRunnable;->properties:Lorg/json/JSONObject;

    .line 49
    .line 50
    const/4 v3, 0x0

    .line 51
    if-nez v2, :cond_0

    .line 52
    .line 53
    move-object v2, v3

    .line 54
    goto :goto_0

    .line 55
    :cond_0
    invoke-virtual {v2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    .line 56
    .line 57
    .line 58
    move-result-object v2

    .line 59
    :goto_0
    const-string v4, "properties"

    .line 60
    .line 61
    invoke-virtual {v1, v4, v2}, Landroid/content/ContentValues;->put(Ljava/lang/String;Ljava/lang/String;)V

    .line 62
    .line 63
    .line 64
    :try_start_0
    new-instance v2, Lcom/optimove/android/optimobile/AnalyticsDbHelper;

    .line 65
    .line 66
    iget-object v4, p0, Lcom/optimove/android/optimobile/AnalyticsContract$TrackEventRunnable;->mContext:Landroid/content/Context;

    .line 67
    .line 68
    invoke-direct {v2, v4}, Lcom/optimove/android/optimobile/AnalyticsDbHelper;-><init>(Landroid/content/Context;)V
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_0

    .line 69
    .line 70
    .line 71
    :try_start_1
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteOpenHelper;->getWritableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 72
    .line 73
    .line 74
    move-result-object v4

    .line 75
    const-string v5, "events"

    .line 76
    .line 77
    invoke-virtual {v4, v5, v3, v1}, Landroid/database/sqlite/SQLiteDatabase;->insertOrThrow(Ljava/lang/String;Ljava/lang/String;Landroid/content/ContentValues;)J

    .line 78
    .line 79
    .line 80
    sget-object v1, Lcom/optimove/android/optimobile/AnalyticsContract$TrackEventRunnable;->TAG:Ljava/lang/String;

    .line 81
    .line 82
    new-instance v3, Ljava/lang/StringBuilder;

    .line 83
    .line 84
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 85
    .line 86
    .line 87
    const-string v4, "Tracked event "

    .line 88
    .line 89
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    iget-object v4, p0, Lcom/optimove/android/optimobile/AnalyticsContract$TrackEventRunnable;->eventType:Ljava/lang/String;

    .line 93
    .line 94
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    const-string v4, " with UUID "

    .line 98
    .line 99
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 100
    .line 101
    .line 102
    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 103
    .line 104
    .line 105
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 106
    .line 107
    .line 108
    move-result-object v0

    .line 109
    invoke-static {v1, v0}, Lcom/optimove/android/optimobile/Optimobile;->log(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 110
    .line 111
    .line 112
    :try_start_2
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteOpenHelper;->close()V
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_0

    .line 113
    .line 114
    .line 115
    iget-boolean v0, p0, Lcom/optimove/android/optimobile/AnalyticsContract$TrackEventRunnable;->immediateFlush:Z

    .line 116
    .line 117
    if-eqz v0, :cond_1

    .line 118
    .line 119
    new-instance v0, Lcom/optimove/android/optimobile/AnalyticsUploadHelper;

    .line 120
    .line 121
    invoke-direct {v0}, Lcom/optimove/android/optimobile/AnalyticsUploadHelper;-><init>()V

    .line 122
    .line 123
    .line 124
    iget-object v1, p0, Lcom/optimove/android/optimobile/AnalyticsContract$TrackEventRunnable;->mContext:Landroid/content/Context;

    .line 125
    .line 126
    invoke-virtual {v0, v1}, Lcom/optimove/android/optimobile/AnalyticsUploadHelper;->flushEvents(Landroid/content/Context;)Lcom/optimove/android/optimobile/AnalyticsUploadHelper$Result;

    .line 127
    .line 128
    .line 129
    move-result-object v0

    .line 130
    sget-object v1, Lcom/optimove/android/optimobile/AnalyticsUploadHelper$Result;->FAILED_RETRY_LATER:Lcom/optimove/android/optimobile/AnalyticsUploadHelper$Result;

    .line 131
    .line 132
    if-eq v0, v1, :cond_1

    .line 133
    .line 134
    return-void

    .line 135
    :cond_1
    iget-object p0, p0, Lcom/optimove/android/optimobile/AnalyticsContract$TrackEventRunnable;->mContext:Landroid/content/Context;

    .line 136
    .line 137
    invoke-static {p0}, Lcom/optimove/android/optimobile/AnalyticsContract;->access$000(Landroid/content/Context;)V

    .line 138
    .line 139
    .line 140
    return-void

    .line 141
    :catchall_0
    move-exception p0

    .line 142
    :try_start_3
    invoke-virtual {v2}, Landroid/database/sqlite/SQLiteOpenHelper;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 143
    .line 144
    .line 145
    goto :goto_1

    .line 146
    :catchall_1
    move-exception v0

    .line 147
    :try_start_4
    invoke-virtual {p0, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 148
    .line 149
    .line 150
    :goto_1
    throw p0
    :try_end_4
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_4 .. :try_end_4} :catch_0

    .line 151
    :catch_0
    move-exception p0

    .line 152
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 153
    .line 154
    .line 155
    return-void
.end method
