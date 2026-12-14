.class Ly2/a$b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Le3/e$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ly2/a;->k(Le3/e;Lcom/facebook/v;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lr4/g;

.field final synthetic b:Ly2/a;


# direct methods
.method constructor <init>(Ly2/a;Lr4/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Ly2/a$b;->b:Ly2/a;

    .line 2
    .line 3
    iput-object p2, p0, Ly2/a$b;->a:Lr4/g;

    .line 4
    .line 5
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 6
    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(ILandroid/content/Intent;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Ly2/a$b;->b:Ly2/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Le3/k;->h()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    iget-object p0, p0, Ly2/a$b;->a:Lr4/g;

    .line 8
    .line 9
    invoke-static {v0, p1, p2, p0}, Lr4/m;->p(IILandroid/content/Intent;Lr4/g;)Z

    .line 10
    .line 11
    .line 12
    move-result p0

    .line 13
    return p0
.end method
