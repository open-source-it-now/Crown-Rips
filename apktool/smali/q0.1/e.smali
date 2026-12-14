.class public final Lq0/e;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lu0/h$c;


# instance fields
.field private final a:Lu0/h$c;

.field private final b:Lq0/c;


# direct methods
.method public constructor <init>(Lu0/h$c;Lq0/c;)V
    .locals 1

    .line 1
    const-string v0, "delegate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "autoCloser"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lq0/e;->a:Lu0/h$c;

    .line 15
    .line 16
    iput-object p2, p0, Lq0/e;->b:Lq0/c;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lu0/h$b;)Lu0/h;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lq0/e;->b(Lu0/h$b;)Lq0/d;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public b(Lu0/h$b;)Lq0/d;
    .locals 2

    .line 1
    const-string v0, "configuration"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lq0/d;

    .line 7
    .line 8
    iget-object v1, p0, Lq0/e;->a:Lu0/h$c;

    .line 9
    .line 10
    invoke-interface {v1, p1}, Lu0/h$c;->a(Lu0/h$b;)Lu0/h;

    .line 11
    .line 12
    .line 13
    move-result-object p1

    .line 14
    iget-object p0, p0, Lq0/e;->b:Lq0/c;

    .line 15
    .line 16
    invoke-direct {v0, p1, p0}, Lq0/d;-><init>(Lu0/h;Lq0/c;)V

    .line 17
    .line 18
    .line 19
    return-object v0
.end method
