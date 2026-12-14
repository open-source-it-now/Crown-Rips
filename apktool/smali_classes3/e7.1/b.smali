.class public final Le7/b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Lq7/W;

.field private c:Le7/g;


# direct methods
.method public constructor <init>(Ljava/lang/String;Lq7/W;)V
    .locals 1

    .line 1
    const-string v0, "name"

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
    iput-object p1, p0, Le7/b;->a:Ljava/lang/String;

    .line 10
    .line 11
    iput-object p2, p0, Le7/b;->b:Lq7/W;

    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final a()Le7/g;
    .locals 1

    .line 1
    iget-object p0, p0, Le7/b;->c:Le7/g;

    .line 2
    .line 3
    if-eqz p0, :cond_0

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 7
    .line 8
    const-string v0, "Required value was null."

    .line 9
    .line 10
    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 11
    .line 12
    .line 13
    throw p0
.end method

.method public final b()Lq7/W;
    .locals 0

    .line 1
    iget-object p0, p0, Le7/b;->b:Lq7/W;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Le7/b;->a:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d(Le7/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Le7/b;->c:Le7/g;

    .line 2
    .line 3
    return-void
.end method
