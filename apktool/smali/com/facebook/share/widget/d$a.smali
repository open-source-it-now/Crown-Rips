.class Lcom/facebook/share/widget/d$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/share/widget/d;->getShareOnClickListener()Landroid/view/View$OnClickListener;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/facebook/share/widget/d;


# direct methods
.method constructor <init>(Lcom/facebook/share/widget/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/share/widget/d$a;->a:Lcom/facebook/share/widget/d;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    invoke-static {p0}, Lj3/a;->c(Ljava/lang/Object;)Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    return-void

    .line 8
    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/facebook/share/widget/d$a;->a:Lcom/facebook/share/widget/d;

    .line 9
    .line 10
    invoke-static {v0, p1}, Lcom/facebook/share/widget/d;->m(Lcom/facebook/share/widget/d;Landroid/view/View;)V

    .line 11
    .line 12
    .line 13
    iget-object p1, p0, Lcom/facebook/share/widget/d$a;->a:Lcom/facebook/share/widget/d;

    .line 14
    .line 15
    invoke-virtual {p1}, Lcom/facebook/share/widget/d;->getDialog()Lcom/facebook/share/widget/e;

    .line 16
    .line 17
    .line 18
    move-result-object p1

    .line 19
    iget-object v0, p0, Lcom/facebook/share/widget/d$a;->a:Lcom/facebook/share/widget/d;

    .line 20
    .line 21
    invoke-virtual {v0}, Lcom/facebook/share/widget/d;->getShareContent()Ls4/e;

    .line 22
    .line 23
    .line 24
    move-result-object v0

    .line 25
    invoke-virtual {p1, v0}, Le3/k;->m(Ljava/lang/Object;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 26
    .line 27
    .line 28
    return-void

    .line 29
    :catchall_0
    move-exception p1

    .line 30
    invoke-static {p1, p0}, Lj3/a;->b(Ljava/lang/Throwable;Ljava/lang/Object;)V

    .line 31
    .line 32
    .line 33
    return-void
.end method
