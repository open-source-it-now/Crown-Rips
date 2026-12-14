.class public Ld9/d$a$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ld9/x$c;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ld9/d$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = "b"
.end annotation


# instance fields
.field private final a:Ld9/A;

.field private final b:Ljava/util/ArrayList;

.field final synthetic c:Ld9/d$a;


# direct methods
.method public constructor <init>(Ld9/d$a;Ld9/A;)V
    .locals 1

    .line 1
    const-string v0, "signature"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Ld9/d$a$b;->c:Ld9/d$a;

    .line 7
    .line 8
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 9
    .line 10
    .line 11
    iput-object p2, p0, Ld9/d$a$b;->a:Ld9/A;

    .line 12
    .line 13
    new-instance p1, Ljava/util/ArrayList;

    .line 14
    .line 15
    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Ld9/d$a$b;->b:Ljava/util/ArrayList;

    .line 19
    .line 20
    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    iget-object v0, p0, Ld9/d$a$b;->b:Ljava/util/ArrayList;

    .line 2
    .line 3
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    iget-object v0, p0, Ld9/d$a$b;->c:Ld9/d$a;

    .line 10
    .line 11
    iget-object v0, v0, Ld9/d$a;->b:Ljava/util/HashMap;

    .line 12
    .line 13
    iget-object v1, p0, Ld9/d$a$b;->a:Ld9/A;

    .line 14
    .line 15
    iget-object p0, p0, Ld9/d$a$b;->b:Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-interface {v0, v1, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    .line 19
    .line 20
    :cond_0
    return-void
.end method

.method public b(Lk9/b;LL8/h0;)Ld9/x$a;
    .locals 1

    .line 1
    const-string v0, "classId"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "source"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    iget-object v0, p0, Ld9/d$a$b;->c:Ld9/d$a;

    .line 12
    .line 13
    iget-object v0, v0, Ld9/d$a;->a:Ld9/d;

    .line 14
    .line 15
    iget-object p0, p0, Ld9/d$a$b;->b:Ljava/util/ArrayList;

    .line 16
    .line 17
    invoke-virtual {v0, p1, p2, p0}, Ld9/e;->y(Lk9/b;LL8/h0;Ljava/util/List;)Ld9/x$a;

    .line 18
    .line 19
    .line 20
    move-result-object p0

    .line 21
    return-object p0
.end method

.method protected final d()Ld9/A;
    .locals 0

    .line 1
    iget-object p0, p0, Ld9/d$a$b;->a:Ld9/A;

    .line 2
    .line 3
    return-object p0
.end method
