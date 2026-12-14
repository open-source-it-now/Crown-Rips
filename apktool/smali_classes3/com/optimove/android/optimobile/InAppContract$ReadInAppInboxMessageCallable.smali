.class Lcom/optimove/android/optimobile/InAppContract$ReadInAppInboxMessageCallable;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/optimove/android/optimobile/InAppContract;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "ReadInAppInboxMessageCallable"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Lcom/optimove/android/optimobile/InAppMessage;",
        ">;"
    }
.end annotation


# static fields
.field private static final TAG:Ljava/lang/String; = "com.optimove.android.optimobile.InAppContract$ReadInAppInboxMessageCallable"


# instance fields
.field private final mContext:Landroid/content/Context;

.field private final mId:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    .line 1
    return-void
.end method

.method constructor <init>(Landroid/content/Context;I)V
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
    iput-object p1, p0, Lcom/optimove/android/optimobile/InAppContract$ReadInAppInboxMessageCallable;->mContext:Landroid/content/Context;

    .line 9
    .line 10
    iput p2, p0, Lcom/optimove/android/optimobile/InAppContract$ReadInAppInboxMessageCallable;->mId:I

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public call()Lcom/optimove/android/optimobile/InAppMessage;
    .locals 15

    .line 2
    const-string v0, "inboxConfigJson"

    const-string v1, "readAt"

    const-string v2, "dataJson"

    const-string v3, "contentJson"

    const/4 v4, 0x0

    .line 3
    :try_start_0
    new-instance v5, Lcom/optimove/android/optimobile/InAppDbHelper;

    iget-object v6, p0, Lcom/optimove/android/optimobile/InAppContract$ReadInAppInboxMessageCallable;->mContext:Landroid/content/Context;

    invoke-direct {v5, v6}, Lcom/optimove/android/optimobile/InAppDbHelper;-><init>(Landroid/content/Context;)V
    :try_end_0
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    :try_start_1
    invoke-virtual {v5}, Landroid/database/sqlite/SQLiteOpenHelper;->getReadableDatabase()Landroid/database/sqlite/SQLiteDatabase;

    move-result-object v7

    .line 5
    const-string v6, "inAppId"

    filled-new-array {v6, v3, v2, v1, v0}, [Ljava/lang/String;

    move-result-object v9

    .line 6
    const-string v10, "inboxConfigJson IS NOT NULL AND inAppId = ?"

    .line 7
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    iget v8, p0, Lcom/optimove/android/optimobile/InAppContract$ReadInAppInboxMessageCallable;->mId:I

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v8, ""

    invoke-virtual {v6, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    filled-new-array {v6}, [Ljava/lang/String;

    move-result-object v11

    .line 8
    const-string v8, "in_app_messages"

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v12, 0x0

    invoke-virtual/range {v7 .. v14}, Landroid/database/sqlite/SQLiteDatabase;->query(Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Landroid/database/Cursor;

    move-result-object v6

    .line 9
    invoke-interface {v6}, Landroid/database/Cursor;->moveToFirst()Z

    move-result v7

    if-eqz v7, :cond_0

    .line 10
    new-instance v8, Lcom/optimove/android/optimobile/InAppMessage;

    iget v9, p0, Lcom/optimove/android/optimobile/InAppContract$ReadInAppInboxMessageCallable;->mId:I

    .line 11
    invoke-static {v6, v3}, Lcom/optimove/android/optimobile/InAppContract;->getNullableJsonObject(Landroid/database/Cursor;Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v10

    .line 12
    invoke-static {v6, v2}, Lcom/optimove/android/optimobile/InAppContract;->getNullableJsonObject(Landroid/database/Cursor;Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v11

    .line 13
    invoke-static {v6, v0}, Lcom/optimove/android/optimobile/InAppContract;->getNullableJsonObject(Landroid/database/Cursor;Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v12

    .line 14
    invoke-static {v6, v1}, Lcom/optimove/android/optimobile/InAppContract;->getNullableDate(Landroid/database/Cursor;Ljava/lang/String;)Ljava/util/Date;

    move-result-object v13

    invoke-direct/range {v8 .. v13}, Lcom/optimove/android/optimobile/InAppMessage;-><init>(ILorg/json/JSONObject;Lorg/json/JSONObject;Lorg/json/JSONObject;Ljava/util/Date;)V

    move-object v4, v8

    goto :goto_0

    :catchall_0
    move-exception v0

    move-object p0, v0

    goto :goto_1

    .line 15
    :cond_0
    :goto_0
    invoke-interface {v6}, Landroid/database/Cursor;->close()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 16
    :try_start_2
    invoke-virtual {v5}, Landroid/database/sqlite/SQLiteOpenHelper;->close()V
    :try_end_2
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_2 .. :try_end_2} :catch_1
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    return-object v4

    :catch_0
    move-exception v0

    move-object p0, v0

    goto :goto_3

    :catch_1
    move-exception v0

    move-object p0, v0

    goto :goto_4

    .line 17
    :goto_1
    :try_start_3
    invoke-virtual {v5}, Landroid/database/sqlite/SQLiteOpenHelper;->close()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v0

    :try_start_4
    invoke-virtual {p0, v0}, Ljava/lang/Throwable;->addSuppressed(Ljava/lang/Throwable;)V

    :goto_2
    throw p0
    :try_end_4
    .catch Landroid/database/sqlite/SQLiteException; {:try_start_4 .. :try_end_4} :catch_1
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    .line 18
    :goto_3
    sget-object v0, Lcom/optimove/android/optimobile/InAppContract$ReadInAppInboxMessageCallable;->TAG:Ljava/lang/String;

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p0

    invoke-static {v0, p0}, Lcom/optimove/android/optimobile/Optimobile;->log(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_5

    .line 19
    :goto_4
    invoke-virtual {p0}, Ljava/lang/Throwable;->printStackTrace()V

    :goto_5
    return-object v4
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/optimove/android/optimobile/InAppContract$ReadInAppInboxMessageCallable;->call()Lcom/optimove/android/optimobile/InAppMessage;

    move-result-object p0

    return-object p0
.end method
