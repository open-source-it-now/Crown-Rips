.class public Lcom/reactnativecommunity/netinfo/d;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/reactnativecommunity/netinfo/a$a;


# instance fields
.field private final a:Lcom/reactnativecommunity/netinfo/c;

.field private final b:Lcom/reactnativecommunity/netinfo/a;

.field private c:I


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput v0, p0, Lcom/reactnativecommunity/netinfo/d;->c:I

    .line 6
    .line 7
    new-instance v0, Lcom/reactnativecommunity/netinfo/i;

    .line 8
    .line 9
    invoke-direct {v0, p1}, Lcom/reactnativecommunity/netinfo/i;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    .line 10
    .line 11
    .line 12
    iput-object v0, p0, Lcom/reactnativecommunity/netinfo/d;->a:Lcom/reactnativecommunity/netinfo/c;

    .line 13
    .line 14
    new-instance v0, Lcom/reactnativecommunity/netinfo/a;

    .line 15
    .line 16
    invoke-direct {v0, p1, p0}, Lcom/reactnativecommunity/netinfo/a;-><init>(Landroid/content/Context;Lcom/reactnativecommunity/netinfo/a$a;)V

    .line 17
    .line 18
    .line 19
    iput-object v0, p0, Lcom/reactnativecommunity/netinfo/d;->b:Lcom/reactnativecommunity/netinfo/a;

    .line 20
    .line 21
    return-void
.end method


# virtual methods
.method public a(Z)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/reactnativecommunity/netinfo/d;->a:Lcom/reactnativecommunity/netinfo/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lcom/reactnativecommunity/netinfo/c;->i(Z)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public b(Ljava/lang/String;)V
    .locals 1

    .line 1
    iget p1, p0, Lcom/reactnativecommunity/netinfo/d;->c:I

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    add-int/2addr p1, v0

    .line 5
    iput p1, p0, Lcom/reactnativecommunity/netinfo/d;->c:I

    .line 6
    .line 7
    iget-object p0, p0, Lcom/reactnativecommunity/netinfo/d;->a:Lcom/reactnativecommunity/netinfo/c;

    .line 8
    .line 9
    iput-boolean v0, p0, Lcom/reactnativecommunity/netinfo/c;->e:Z

    .line 10
    .line 11
    return-void
.end method

.method public c(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/reactnativecommunity/netinfo/d;->a:Lcom/reactnativecommunity/netinfo/c;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/reactnativecommunity/netinfo/c;->d(Ljava/lang/String;Lcom/facebook/react/bridge/Promise;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public d()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/reactnativecommunity/netinfo/d;->a:Lcom/reactnativecommunity/netinfo/c;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/reactnativecommunity/netinfo/c;->g()V

    .line 4
    .line 5
    .line 6
    iget-object p0, p0, Lcom/reactnativecommunity/netinfo/d;->b:Lcom/reactnativecommunity/netinfo/a;

    .line 7
    .line 8
    invoke-virtual {p0}, Lcom/reactnativecommunity/netinfo/a;->g()V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method public e()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/reactnativecommunity/netinfo/d;->b:Lcom/reactnativecommunity/netinfo/a;

    .line 2
    .line 3
    invoke-virtual {v0}, Lcom/reactnativecommunity/netinfo/a;->k()V

    .line 4
    .line 5
    .line 6
    iget-object v0, p0, Lcom/reactnativecommunity/netinfo/d;->a:Lcom/reactnativecommunity/netinfo/c;

    .line 7
    .line 8
    invoke-virtual {v0}, Lcom/reactnativecommunity/netinfo/c;->j()V

    .line 9
    .line 10
    .line 11
    iget-object p0, p0, Lcom/reactnativecommunity/netinfo/d;->a:Lcom/reactnativecommunity/netinfo/c;

    .line 12
    .line 13
    const/4 v0, 0x0

    .line 14
    iput-boolean v0, p0, Lcom/reactnativecommunity/netinfo/c;->e:Z

    .line 15
    .line 16
    return-void
.end method

.method public f()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/reactnativecommunity/netinfo/d;->e()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public g(D)V
    .locals 2

    .line 1
    iget v0, p0, Lcom/reactnativecommunity/netinfo/d;->c:I

    .line 2
    .line 3
    int-to-double v0, v0

    .line 4
    sub-double/2addr v0, p1

    .line 5
    double-to-int p1, v0

    .line 6
    iput p1, p0, Lcom/reactnativecommunity/netinfo/d;->c:I

    .line 7
    .line 8
    if-nez p1, :cond_0

    .line 9
    .line 10
    iget-object p0, p0, Lcom/reactnativecommunity/netinfo/d;->a:Lcom/reactnativecommunity/netinfo/c;

    .line 11
    .line 12
    const/4 p1, 0x0

    .line 13
    iput-boolean p1, p0, Lcom/reactnativecommunity/netinfo/c;->e:Z

    .line 14
    .line 15
    :cond_0
    return-void
.end method
