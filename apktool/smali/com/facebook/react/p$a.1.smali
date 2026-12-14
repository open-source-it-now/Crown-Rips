.class Lcom/facebook/react/p$a;
.super Landroidx/activity/o;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/react/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic d:Lcom/facebook/react/p;


# direct methods
.method constructor <init>(Lcom/facebook/react/p;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/p$a;->d:Lcom/facebook/react/p;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Landroidx/activity/o;-><init>(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public d()V
    .locals 1

    .line 1
    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Landroidx/activity/o;->j(Z)V

    .line 3
    .line 4
    .line 5
    iget-object v0, p0, Lcom/facebook/react/p$a;->d:Lcom/facebook/react/p;

    .line 6
    .line 7
    invoke-virtual {v0}, Lcom/facebook/react/p;->onBackPressed()V

    .line 8
    .line 9
    .line 10
    const/4 v0, 0x1

    .line 11
    invoke-virtual {p0, v0}, Landroidx/activity/o;->j(Z)V

    .line 12
    .line 13
    .line 14
    return-void
.end method
