.class Landroidx/fragment/app/K$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Landroidx/fragment/app/K;->a(Landroidx/fragment/app/K$e$c;Landroidx/fragment/app/K$e$b;Landroidx/fragment/app/C;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroidx/fragment/app/K$d;

.field final synthetic b:Landroidx/fragment/app/K;


# direct methods
.method constructor <init>(Landroidx/fragment/app/K;Landroidx/fragment/app/K$d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Landroidx/fragment/app/K$a;->b:Landroidx/fragment/app/K;

    .line 2
    .line 3
    iput-object p2, p0, Landroidx/fragment/app/K$a;->a:Landroidx/fragment/app/K$d;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Landroidx/fragment/app/K$a;->b:Landroidx/fragment/app/K;

    .line 2
    .line 3
    iget-object v0, v0, Landroidx/fragment/app/K;->b:Ljava/util/ArrayList;

    .line 4
    .line 5
    iget-object v1, p0, Landroidx/fragment/app/K$a;->a:Landroidx/fragment/app/K$d;

    .line 6
    .line 7
    invoke-virtual {v0, v1}, Ljava/util/ArrayList;->contains(Ljava/lang/Object;)Z

    .line 8
    .line 9
    .line 10
    move-result v0

    .line 11
    if-eqz v0, :cond_0

    .line 12
    .line 13
    iget-object v0, p0, Landroidx/fragment/app/K$a;->a:Landroidx/fragment/app/K$d;

    .line 14
    .line 15
    invoke-virtual {v0}, Landroidx/fragment/app/K$e;->e()Landroidx/fragment/app/K$e$c;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    iget-object p0, p0, Landroidx/fragment/app/K$a;->a:Landroidx/fragment/app/K$d;

    .line 20
    .line 21
    invoke-virtual {p0}, Landroidx/fragment/app/K$e;->f()Landroidx/fragment/app/Fragment;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    iget-object p0, p0, Landroidx/fragment/app/Fragment;->mView:Landroid/view/View;

    .line 26
    .line 27
    invoke-virtual {v0, p0}, Landroidx/fragment/app/K$e$c;->a(Landroid/view/View;)V

    .line 28
    .line 29
    .line 30
    :cond_0
    return-void
.end method
