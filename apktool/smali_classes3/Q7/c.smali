.class public final LQ7/c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private a:Ljava/util/UUID;

.field private b:J


# direct methods
.method public constructor <init>(Ljava/util/UUID;J)V
    .locals 1

    .line 1
    const-string v0, "updateId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LQ7/c;->a:Ljava/util/UUID;

    .line 10
    .line 11
    iput-wide p2, p0, LQ7/c;->b:J

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a()J
    .locals 2

    .line 1
    iget-wide v0, p0, LQ7/c;->b:J

    .line 2
    .line 3
    return-wide v0
.end method

.method public final b()Ljava/util/UUID;
    .locals 0

    .line 1
    iget-object p0, p0, LQ7/c;->a:Ljava/util/UUID;

    .line 2
    .line 3
    return-object p0
.end method
