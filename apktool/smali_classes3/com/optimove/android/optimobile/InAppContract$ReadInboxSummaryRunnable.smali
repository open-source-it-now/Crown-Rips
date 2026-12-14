.class Lcom/optimove/android/optimobile/InAppContract$ReadInboxSummaryRunnable;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/optimove/android/optimobile/InAppContract;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "ReadInboxSummaryRunnable"
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "com.optimove.android.optimobile.InAppContract$ReadInboxSummaryRunnable"


# instance fields
.field private final callback:Lcom/optimove/android/optimobile/OptimoveInApp$InAppInboxSummaryHandler;

.field private final mContext:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method constructor <init>(Landroid/content/Context;Lcom/optimove/android/optimobile/OptimoveInApp$InAppInboxSummaryHandler;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 5
    .line 6
    .line 7
    move-result-object p1

    .line 8
    iput-object p1, p0, Lcom/optimove/android/optimobile/InAppContract$ReadInboxSummaryRunnable;->mContext:Landroid/content/Context;

    .line 9
    .line 10
    iput-object p2, p0, Lcom/optimove/android/optimobile/InAppContract$ReadInboxSummaryRunnable;->callback:Lcom/optimove/android/optimobile/OptimoveInApp$InAppInboxSummaryHandler;

    .line 11
    .line 12
    return-void
.end method

.method public static synthetic a(Lcom/optimove/android/optimobile/InAppContract$ReadInboxSummaryRunnable;Lcom/optimove/android/optimobile/InAppInboxSummary;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/optimove/android/optimobile/InAppContract$ReadInboxSummaryRunnable;->callback:Lcom/optimove/android/optimobile/OptimoveInApp$InAppInboxSummaryHandler;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Lcom/optimove/android/optimobile/OptimoveInApp$InAppInboxSummaryHandler;->run(Lcom/optimove/android/optimobile/InAppInboxSummary;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method private fireCallback(Lcom/optimove/android/optimobile/InAppInboxSummary;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/optimove/android/optimobile/Optimobile;->handler:Landroid/os/Handler;

    .line 2
    .line 3
    new-instance v1, Lcom/optimove/android/optimobile/k;

    .line 4
    .line 5
    invoke-direct {v1, p0, p1}, Lcom/optimove/android/optimobile/k;-><init>(Lcom/optimove/android/optimobile/InAppContract$ReadInboxSummaryRunnable;Lcom/optimove/android/optimobile/InAppInboxSummary;)V

    .line 6
    .line 7
    .line 8
    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    .line 1
    const/4 v0, 0x0

    .line 2
    :try_start_0
    new-instance v1, Lcom/optimove/android/optimobile/InAppDbHelper;

    .line 3
    .line 4
    iget-object v2, p0, Lcom/optimove/android/optimobile/InAppContract$ReadInboxSummaryRunnable;->mContext:Landroid/content/Context;

    .line 5
    .line 6
    invoke-direct {v1, v2}, Lcom/optimove/android/optimobile/InAppDbHelper;-><init>(Landroid/content/Context;)V
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_1

    .line 7
    .line 8
    .line 9
    :try_start_1
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    .line 10
    .line 11
    .line 12
    move-result-object v2

    .line 13
    const-string v3, "SELECT COUNT(*) as totalCount, SUM(isUnread) as unreadCount FROM (SELECT CASE WHEN readAt IS NULL THEN 1 ELSE 0 END AS isUnread  FROM in_app_messages WHERE inboxConfigJson IS NOT NULL  AND (datetime(\'now\') BETWEEN IFNULL(inboxFrom, \'1970-01-01\') AND IFNULL(inboxTo, \'3970-01-01\'))) as sub"

    .line 14
    .line 15
    const/4 v4, 0x0

    .line 16
    new-array v4, v4, [Ljava/lang/String;

    .line 17
    .line 18
    invoke-virtual {v2, v3, v4}, Landroid/database/sqlite/SQLiteDatabase;->rawQuery(Ljava/lang/String;[Ljava/lang/String;)Landroid/database/Cursor;

    .line 19
    .line 20
    .line 21
    move-result-object v2

    .line 22
    invoke-interface {v2}, Landroid/database/Cursor;->moveToNext()Z

    .line 23
    .line 24
    .line 25
    const-string v3, "totalCount"

    .line 26
    .line 27
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 28
    .line 29
    .line 30
    move-result v3

    .line 31
    invoke-interface {v2, v3}, Landroid/database/Cursor;->getInt(I)I

    .line 32
    .line 33
    .line 34
    move-result v3

    .line 35
    const-string v4, "unreadCount"

    .line 36
    .line 37
    invoke-interface {v2, v4}, Landroid/database/Cursor;->getColumnIndexOrThrow(Ljava/lang/String;)I

    .line 38
    .line 39
    .line 40
    move-result v4

    .line 41
    invoke-interface {v2, v4}, Landroid/database/Cursor;->getInt(I)I

    .line 42
    .line 43
    .line 44
    move-result v4

    .line 45
    invoke-interface {v2}, Landroid/database/Cursor;->close()V

    .line 46
    .line 47
    .line 48
    new-instance v2, Lcom/optimove/android/optimobile/InAppInboxSummary;

    .line 49
    .line 50
    invoke-direct {v2, v3, v4}, Lcom/optimove/android/optimobile/InAppInboxSummary;-><init>(II)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 51
    .line 52
    .line 53
    :try_start_2
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteOpenHelper;->close()V
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_0

    .line 54
    .line 55
    .line 56
    goto :goto_2

    .line 57
    :catch_0
    move-exception v0

    .line 58
    goto :goto_1

    .line 59
    :catchall_0
    move-exception v2

    .line 60
    :try_start_3
    invoke-virtual {v1}, Landroid/database/sqlite/SQLiteOpenHelper;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :catchall_1
    move-exception v1

    .line 65
    :try_start_4
    invoke-virtual {v2, v1}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    .line 66
    .line 67
    .line 68
    :goto_0
    throw v2
    :try_end_4
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_4 .. :try_end_4} :catch_1

    .line 69
    :catch_1
    move-exception v1

    .line 70
    move-object v2, v0

    .line 71
    move-object v0, v1

    .line 72
    :goto_1
    sget-object v1, Lcom/optimove/android/optimobile/InAppContract$ReadInboxSummaryRunnable;->TAG:Ljava/lang/String;

    .line 73
    .line 74
    const-string v3, "Failed to read inbox summary"

    .line 75
    .line 76
    invoke-static {v1, v3}, Lcom/optimove/android/optimobile/Optimobile;->log(Ljava/lang/String;Ljava/lang/String;)V

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0}, Ljava/lang/Throwable;->printStackTrace()V

    .line 80
    .line 81
    .line 82
    :goto_2
    invoke-direct {p0, v2}, Lcom/optimove/android/optimobile/InAppContract$ReadInboxSummaryRunnable;->fireCallback(Lcom/optimove/android/optimobile/InAppInboxSummary;)V

    .line 83
    .line 84
    .line 85
    return-void
.end method
