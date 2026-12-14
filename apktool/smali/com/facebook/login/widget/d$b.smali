.class public Lcom/facebook/login/widget/d$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/login/widget/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field private a:Lo3/e;

.field private b:Ljava/util/List;

.field private c:Lo3/u;

.field private d:Ljava/lang/String;

.field private e:Lo3/H;

.field private f:Z

.field private g:Ljava/lang/String;

.field private h:Z


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    sget-object v0, Lo3/e;->d:Lo3/e;

    .line 5
    .line 6
    iput-object v0, p0, Lcom/facebook/login/widget/d$b;->a:Lo3/e;

    .line 7
    .line 8
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lcom/facebook/login/widget/d$b;->b:Ljava/util/List;

    .line 13
    .line 14
    sget-object v0, Lo3/u;->n:Lo3/u;

    .line 15
    .line 16
    iput-object v0, p0, Lcom/facebook/login/widget/d$b;->c:Lo3/u;

    .line 17
    .line 18
    const-string v0, "rerequest"

    .line 19
    .line 20
    iput-object v0, p0, Lcom/facebook/login/widget/d$b;->d:Ljava/lang/String;

    .line 21
    .line 22
    sget-object v0, Lo3/H;->c:Lo3/H;

    .line 23
    .line 24
    iput-object v0, p0, Lcom/facebook/login/widget/d$b;->e:Lo3/H;

    .line 25
    .line 26
    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/login/widget/d$b;->d:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final b()Lo3/e;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/login/widget/d$b;->a:Lo3/e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c()Lo3/u;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/login/widget/d$b;->c:Lo3/u;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d()Lo3/H;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/login/widget/d$b;->e:Lo3/H;

    .line 2
    .line 3
    return-object p0
.end method

.method public final e()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/login/widget/d$b;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public final f()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/login/widget/d$b;->b:Ljava/util/List;

    .line 2
    .line 3
    return-object p0
.end method

.method public final g()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/facebook/login/widget/d$b;->h:Z

    .line 2
    .line 3
    return p0
.end method

.method public final h()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/facebook/login/widget/d$b;->f:Z

    .line 2
    .line 3
    return p0
.end method

.method public final i(Ljava/lang/String;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/facebook/login/widget/d$b;->d:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method

.method public final j(Lo3/e;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/facebook/login/widget/d$b;->a:Lo3/e;

    .line 7
    .line 8
    return-void
.end method

.method public final k(Lo3/u;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/facebook/login/widget/d$b;->c:Lo3/u;

    .line 7
    .line 8
    return-void
.end method

.method public final l(Lo3/H;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/facebook/login/widget/d$b;->e:Lo3/H;

    .line 7
    .line 8
    return-void
.end method

.method public final m(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/login/widget/d$b;->g:Ljava/lang/String;

    .line 2
    .line 3
    return-void
.end method

.method public final n(Ljava/util/List;)V
    .locals 1

    .line 1
    const-string v0, "<set-?>"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    iput-object p1, p0, Lcom/facebook/login/widget/d$b;->b:Ljava/util/List;

    .line 7
    .line 8
    return-void
.end method

.method public final o(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/facebook/login/widget/d$b;->h:Z

    .line 2
    .line 3
    return-void
.end method
