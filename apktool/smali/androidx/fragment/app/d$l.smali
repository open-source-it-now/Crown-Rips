.class abstract Landroidx/fragment/app/d$l;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Landroidx/fragment/app/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "l"
.end annotation


# instance fields
.field private final a:Landroidx/fragment/app/K$e;

.field private final b:LI/d;


# direct methods
.method constructor <init>(Landroidx/fragment/app/K$e;LI/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/fragment/app/d$l;->a:Landroidx/fragment/app/K$e;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/fragment/app/d$l;->b:LI/d;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method a()V
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/d$l;->a:Landroidx/fragment/app/K$e;

    .line 2
    .line 3
    iget-object p0, p0, Landroidx/fragment/app/d$l;->b:LI/d;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, Landroidx/fragment/app/K$e;->d(LI/d;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method b()Landroidx/fragment/app/K$e;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/fragment/app/d$l;->a:Landroidx/fragment/app/K$e;

    .line 2
    .line 3
    return-object p0
.end method

.method c()LI/d;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/fragment/app/d$l;->b:LI/d;

    .line 2
    .line 3
    return-object p0
.end method

.method d()Z
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/d$l;->a:Landroidx/fragment/app/K$e;

    .line 2
    .line 3
    invoke-virtual {v0}, Landroidx/fragment/app/K$e;->f()Landroidx/fragment/app/Fragment;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v0, v0, Landroidx/fragment/app/Fragment;->mView:Landroid/view/View;

    .line 8
    .line 9
    invoke-static {v0}, Landroidx/fragment/app/K$e$c;->c(Landroid/view/View;)Landroidx/fragment/app/K$e$c;

    .line 10
    .line 11
    .line 12
    move-result-object v0

    .line 13
    iget-object p0, p0, Landroidx/fragment/app/d$l;->a:Landroidx/fragment/app/K$e;

    .line 14
    .line 15
    invoke-virtual {p0}, Landroidx/fragment/app/K$e;->e()Landroidx/fragment/app/K$e$c;

    .line 16
    .line 17
    .line 18
    move-result-object p0

    .line 19
    if-eq v0, p0, :cond_1

    .line 20
    .line 21
    sget-object v1, Landroidx/fragment/app/K$e$c;->b:Landroidx/fragment/app/K$e$c;

    .line 22
    .line 23
    if-eq v0, v1, :cond_0

    .line 24
    .line 25
    if-eq p0, v1, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    const/4 p0, 0x0

    .line 29
    return p0

    .line 30
    :cond_1
    :goto_0
    const/4 p0, 0x1

    .line 31
    return p0
.end method
