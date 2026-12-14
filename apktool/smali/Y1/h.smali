.class public LY1/h;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private a:Landroid/content/res/Resources;

.field private b:Lb2/a;

.field private c:LQ2/a;

.field private d:LQ2/a;

.field private e:Ljava/util/concurrent/Executor;

.field private f:LK2/x;

.field private g:LI1/f;

.field private h:LI1/n;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a(Landroid/content/res/Resources;Lb2/a;LQ2/a;LQ2/a;Ljava/util/concurrent/Executor;LK2/x;LI1/f;LI1/n;)V
    .locals 0

    .line 1
    iput-object p1, p0, LY1/h;->a:Landroid/content/res/Resources;

    .line 2
    .line 3
    iput-object p2, p0, LY1/h;->b:Lb2/a;

    .line 4
    .line 5
    iput-object p3, p0, LY1/h;->c:LQ2/a;

    .line 6
    .line 7
    iput-object p4, p0, LY1/h;->d:LQ2/a;

    .line 8
    .line 9
    iput-object p5, p0, LY1/h;->e:Ljava/util/concurrent/Executor;

    .line 10
    .line 11
    iput-object p6, p0, LY1/h;->f:LK2/x;

    .line 12
    .line 13
    iput-object p7, p0, LY1/h;->g:LI1/f;

    .line 14
    .line 15
    iput-object p8, p0, LY1/h;->h:LI1/n;

    .line 16
    .line 17
    return-void
.end method

.method protected b(Landroid/content/res/Resources;Lb2/a;LQ2/a;LQ2/a;Ljava/util/concurrent/Executor;LK2/x;LI1/f;)LY1/e;
    .locals 0

    .line 1
    new-instance p0, LY1/e;

    .line 2
    .line 3
    invoke-direct/range {p0 .. p7}, LY1/e;-><init>(Landroid/content/res/Resources;Lb2/a;LQ2/a;LQ2/a;Ljava/util/concurrent/Executor;LK2/x;LI1/f;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public c()LY1/e;
    .locals 8

    .line 1
    iget-object v1, p0, LY1/h;->a:Landroid/content/res/Resources;

    .line 2
    .line 3
    iget-object v2, p0, LY1/h;->b:Lb2/a;

    .line 4
    .line 5
    iget-object v3, p0, LY1/h;->c:LQ2/a;

    .line 6
    .line 7
    iget-object v4, p0, LY1/h;->d:LQ2/a;

    .line 8
    .line 9
    iget-object v5, p0, LY1/h;->e:Ljava/util/concurrent/Executor;

    .line 10
    .line 11
    iget-object v6, p0, LY1/h;->f:LK2/x;

    .line 12
    .line 13
    iget-object v7, p0, LY1/h;->g:LI1/f;

    .line 14
    .line 15
    move-object v0, p0

    .line 16
    invoke-virtual/range {v0 .. v7}, LY1/h;->b(Landroid/content/res/Resources;Lb2/a;LQ2/a;LQ2/a;Ljava/util/concurrent/Executor;LK2/x;LI1/f;)LY1/e;

    .line 17
    .line 18
    .line 19
    move-result-object p0

    .line 20
    iget-object v0, v0, LY1/h;->h:LI1/n;

    .line 21
    .line 22
    if-eqz v0, :cond_0

    .line 23
    .line 24
    invoke-interface {v0}, LI1/n;->get()Ljava/lang/Object;

    .line 25
    .line 26
    .line 27
    move-result-object v0

    .line 28
    check-cast v0, Ljava/lang/Boolean;

    .line 29
    .line 30
    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    .line 31
    .line 32
    .line 33
    move-result v0

    .line 34
    invoke-virtual {p0, v0}, LY1/e;->A0(Z)V

    .line 35
    .line 36
    .line 37
    :cond_0
    return-object p0
.end method
