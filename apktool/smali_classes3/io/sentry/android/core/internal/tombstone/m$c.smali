.class abstract Lio/sentry/android/core/internal/tombstone/m$c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/sentry/android/core/internal/tombstone/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1a
    name = "c"
.end annotation


# static fields
.field static final a:Lcom/google/protobuf/w;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    sget-object v0, Lcom/google/protobuf/e0$b;->u:Lcom/google/protobuf/e0$b;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 5
    .line 6
    .line 7
    move-result-object v1

    .line 8
    sget-object v2, Lcom/google/protobuf/e0$b;->s:Lcom/google/protobuf/e0$b;

    .line 9
    .line 10
    invoke-static {}, Lio/sentry/android/core/internal/tombstone/l;->H()Lio/sentry/android/core/internal/tombstone/l;

    .line 11
    .line 12
    .line 13
    move-result-object v3

    .line 14
    invoke-static {v0, v1, v2, v3}, Lcom/google/protobuf/w;->b(Lcom/google/protobuf/e0$b;Ljava/lang/Object;Lcom/google/protobuf/e0$b;Ljava/lang/Object;)Lcom/google/protobuf/w;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    sput-object v0, Lio/sentry/android/core/internal/tombstone/m$c;->a:Lcom/google/protobuf/w;

    .line 19
    .line 20
    return-void
.end method
