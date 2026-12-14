.class public final synthetic Lo3/C;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Le3/e$a;


# instance fields
.field public final synthetic a:Lo3/E;

.field public final synthetic b:Lcom/facebook/v;


# direct methods
.method public synthetic constructor <init>(Lo3/E;Lcom/facebook/v;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo3/C;->a:Lo3/E;

    .line 5
    .line 6
    iput-object p2, p0, Lo3/C;->b:Lcom/facebook/v;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final a(ILandroid/content/Intent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lo3/C;->a:Lo3/E;

    .line 2
    .line 3
    iget-object p0, p0, Lo3/C;->b:Lcom/facebook/v;

    .line 4
    .line 5
    invoke-static {v0, p0, p1, p2}, Lo3/E;->a(Lo3/E;Lcom/facebook/v;ILandroid/content/Intent;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method
