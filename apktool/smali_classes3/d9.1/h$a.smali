.class abstract Ld9/h$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ld9/x$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ld9/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x402
    name = "a"
.end annotation


# instance fields
.field final synthetic a:Ld9/h;


# direct methods
.method public constructor <init>(Ld9/h;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ld9/h$a;->a:Ld9/h;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public b(Lk9/f;Lk9/b;Lk9/f;)V
    .locals 1

    .line 1
    const-string v0, "enumClassId"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "enumEntryName"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance v0, Lq9/k;

    .line 12
    .line 13
    invoke-direct {v0, p2, p3}, Lq9/k;-><init>(Lk9/b;Lk9/f;)V

    .line 14
    .line 15
    .line 16
    invoke-virtual {p0, p1, v0}, Ld9/h$a;->h(Lk9/f;Lq9/g;)V

    .line 17
    .line 18
    .line 19
    return-void
.end method

.method public c(Lk9/f;Lk9/b;)Ld9/x$a;
    .locals 4

    .line 1
    const-string v0, "classId"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Ljava/util/ArrayList;

    .line 7
    .line 8
    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    .line 10
    .line 11
    iget-object v1, p0, Ld9/h$a;->a:Ld9/h;

    .line 12
    .line 13
    sget-object v2, LL8/h0;->a:LL8/h0;

    .line 14
    .line 15
    const-string v3, "NO_SOURCE"

    .line 16
    .line 17
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 18
    .line 19
    .line 20
    invoke-virtual {v1, p2, v2, v0}, Ld9/h;->x(Lk9/b;LL8/h0;Ljava/util/List;)Ld9/x$a;

    .line 21
    .line 22
    .line 23
    move-result-object p2

    .line 24
    invoke-static {p2}, Lkotlin/jvm/internal/Intrinsics;->d(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    new-instance v1, Ld9/h$a$a;

    .line 28
    .line 29
    invoke-direct {v1, p2, p0, p1, v0}, Ld9/h$a$a;-><init>(Ld9/x$a;Ld9/h$a;Lk9/f;Ljava/util/ArrayList;)V

    .line 30
    .line 31
    .line 32
    return-object v1
.end method

.method public d(Lk9/f;Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Ld9/h$a;->a:Ld9/h;

    .line 2
    .line 3
    invoke-static {v0, p1, p2}, Ld9/h;->N(Ld9/h;Lk9/f;Ljava/lang/Object;)Lq9/g;

    .line 4
    .line 5
    .line 6
    move-result-object p2

    .line 7
    invoke-virtual {p0, p1, p2}, Ld9/h$a;->h(Lk9/f;Lq9/g;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method

.method public e(Lk9/f;)Ld9/x$b;
    .locals 2

    .line 1
    new-instance v0, Ld9/h$a$b;

    .line 2
    .line 3
    iget-object v1, p0, Ld9/h$a;->a:Ld9/h;

    .line 4
    .line 5
    invoke-direct {v0, v1, p1, p0}, Ld9/h$a$b;-><init>(Ld9/h;Lk9/f;Ld9/h$a;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public f(Lk9/f;Lq9/f;)V
    .locals 1

    .line 1
    const-string v0, "value"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lq9/s;

    .line 7
    .line 8
    invoke-direct {v0, p2}, Lq9/s;-><init>(Lq9/f;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0, p1, v0}, Ld9/h$a;->h(Lk9/f;Lq9/g;)V

    .line 12
    .line 13
    .line 14
    return-void
.end method

.method public abstract g(Lk9/f;Ljava/util/ArrayList;)V
.end method

.method public abstract h(Lk9/f;Lq9/g;)V
.end method
