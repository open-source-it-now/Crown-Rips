.class public Lcom/facebook/reactnative/androidsdk/a;
.super Lcom/facebook/react/bridge/BaseActivityEventListener;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private a:Lcom/facebook/r;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/bridge/BaseActivityEventListener;-><init>()V

    .line 2
    .line 3
    .line 4
    invoke-static {}, Lcom/facebook/r$b;->a()Lcom/facebook/r;

    .line 5
    .line 6
    .line 7
    move-result-object v0

    .line 8
    iput-object v0, p0, Lcom/facebook/reactnative/androidsdk/a;->a:Lcom/facebook/r;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a()Lcom/facebook/r;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/reactnative/androidsdk/a;->a:Lcom/facebook/r;

    .line 2
    .line 3
    return-object p0
.end method

.method public onActivityResult(Landroid/app/Activity;IILandroid/content/Intent;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/reactnative/androidsdk/a;->a:Lcom/facebook/r;

    .line 2
    .line 3
    invoke-interface {p0, p2, p3, p4}, Lcom/facebook/r;->a(IILandroid/content/Intent;)Z

    .line 4
    .line 5
    .line 6
    return-void
.end method
