.class public abstract Lcom/google/common/collect/u;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/util/Comparator;


# direct methods
.method protected constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a(Ljava/util/Comparator;)Lcom/google/common/collect/u;
    .locals 1

    .line 1
    instance-of v0, p0, Lcom/google/common/collect/u;

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    check-cast p0, Lcom/google/common/collect/u;

    .line 6
    .line 7
    return-object p0

    .line 8
    :cond_0
    new-instance v0, Lcom/google/common/collect/e;

    .line 9
    .line 10
    invoke-direct {v0, p0}, Lcom/google/common/collect/e;-><init>(Ljava/util/Comparator;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public static b()Lcom/google/common/collect/u;
    .locals 1

    .line 1
    sget-object v0, Lcom/google/common/collect/s;->a:Lcom/google/common/collect/s;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public c(Ls5/e;)Lcom/google/common/collect/u;
    .locals 1

    .line 1
    new-instance v0, Lcom/google/common/collect/b;

    .line 2
    .line 3
    invoke-direct {v0, p1, p0}, Lcom/google/common/collect/b;-><init>(Ls5/e;Lcom/google/common/collect/u;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public abstract compare(Ljava/lang/Object;Ljava/lang/Object;)I
.end method
