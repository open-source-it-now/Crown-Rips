.class Lcom/facebook/share/widget/a$b$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Le3/j$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/share/widget/a$b;->e(Ls4/e;)Le3/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Le3/a;

.field final synthetic b:Ls4/e;

.field final synthetic c:Z

.field final synthetic d:Lcom/facebook/share/widget/a$b;


# direct methods
.method constructor <init>(Lcom/facebook/share/widget/a$b;Le3/a;Ls4/e;Z)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/share/widget/a$b$a;->d:Lcom/facebook/share/widget/a$b;

    .line 2
    .line 3
    iput-object p2, p0, Lcom/facebook/share/widget/a$b$a;->a:Le3/a;

    .line 4
    .line 5
    iput-object p3, p0, Lcom/facebook/share/widget/a$b$a;->b:Ls4/e;

    .line 6
    .line 7
    iput-boolean p4, p0, Lcom/facebook/share/widget/a$b$a;->c:Z

    .line 8
    .line 9
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 10
    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public a()Landroid/os/Bundle;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/share/widget/a$b$a;->a:Le3/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Le3/a;->c()Ljava/util/UUID;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/facebook/share/widget/a$b$a;->b:Ls4/e;

    .line 8
    .line 9
    iget-boolean p0, p0, Lcom/facebook/share/widget/a$b$a;->c:Z

    .line 10
    .line 11
    invoke-static {v0, v1, p0}, Lr4/d;->a(Ljava/util/UUID;Ls4/e;Z)Landroid/os/Bundle;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method

.method public getParameters()Landroid/os/Bundle;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/share/widget/a$b$a;->a:Le3/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Le3/a;->c()Ljava/util/UUID;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/facebook/share/widget/a$b$a;->b:Ls4/e;

    .line 8
    .line 9
    iget-boolean p0, p0, Lcom/facebook/share/widget/a$b$a;->c:Z

    .line 10
    .line 11
    invoke-static {v0, v1, p0}, Lr4/f;->a(Ljava/util/UUID;Ls4/e;Z)Landroid/os/Bundle;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    return-object p0
.end method
