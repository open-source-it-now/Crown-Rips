.class Lcom/facebook/react/s$a;
.super Lcom/facebook/react/w;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/react/s;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic j:Lcom/facebook/react/s;


# direct methods
.method constructor <init>(Lcom/facebook/react/s;Landroid/app/Activity;Lcom/facebook/react/L;Ljava/lang/String;Landroid/os/Bundle;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/s$a;->j:Lcom/facebook/react/s;

    .line 2
    .line 3
    move-object p1, p2

    .line 4
    move-object p2, p3

    .line 5
    move-object p3, p4

    .line 6
    move-object p4, p5

    .line 7
    move p5, p6

    .line 8
    invoke-direct/range {p0 .. p5}, Lcom/facebook/react/w;-><init>(Landroid/app/Activity;Lcom/facebook/react/L;Ljava/lang/String;Landroid/os/Bundle;Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method protected b()Lcom/facebook/react/Q;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/s$a;->j:Lcom/facebook/react/s;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/facebook/react/s;->createRootView()Lcom/facebook/react/Q;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    if-nez v0, :cond_0

    .line 8
    .line 9
    invoke-super {p0}, Lcom/facebook/react/w;->b()Lcom/facebook/react/Q;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0

    .line 14
    :cond_0
    return-object v0
.end method
