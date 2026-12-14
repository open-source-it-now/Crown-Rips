.class public final Lq7/G$o;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lq7/G;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lq7/G;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "o"
.end annotation


# instance fields
.field private final a:Lh8/k;


# direct methods
.method public constructor <init>(Lh8/k;)V
    .locals 1

    .line 1
    const-string v0, "introspectableData"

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
    iput-object p1, p0, Lq7/G$o;->a:Lh8/k;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lk7/e;

    .line 2
    .line 3
    if-eqz p1, :cond_0

    .line 4
    .line 5
    iget-object p0, p0, Lq7/G$o;->a:Lh8/k;

    .line 6
    .line 7
    invoke-static {p1, p0}, Lq7/H;->y(Lk7/e;Lh8/k;)Ljava/util/Map;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    return-object p0

    .line 12
    :cond_0
    const/4 p0, 0x0

    .line 13
    return-object p0
.end method

.method public getReturnType()Lf7/j;
    .locals 0

    .line 1
    sget-object p0, Lf7/j;->v:Lf7/j;

    .line 2
    .line 3
    return-object p0
.end method
