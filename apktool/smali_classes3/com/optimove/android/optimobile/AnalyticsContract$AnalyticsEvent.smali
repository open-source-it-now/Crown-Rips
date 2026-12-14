.class Lcom/optimove/android/optimobile/AnalyticsContract$AnalyticsEvent;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/optimove/android/optimobile/AnalyticsContract;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "AnalyticsEvent"
.end annotation


# static fields
.field static final COL_EVENT_TYPE:Ljava/lang/String; = "type"

.field static final COL_HAPPENED_AT_MILLIS:Ljava/lang/String; = "happened_at"

.field static final COL_ID:Ljava/lang/String; = "id"

.field static final COL_PROPERTIES:Ljava/lang/String; = "properties"

.field static final COL_USER_IDENTIFIER:Ljava/lang/String; = "user_identifier"

.field static final COL_UUID:Ljava/lang/String; = "uuid"

.field static final TABLE_NAME:Ljava/lang/String; = "events"


# direct methods
.method constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method
