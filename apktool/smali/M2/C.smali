.class public LM2/C;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field protected a:Landroid/content/ContentResolver;

.field protected b:Landroid/content/res/Resources;

.field protected c:Landroid/content/res/AssetManager;

.field protected final d:LL1/a;

.field protected final e:LP2/c;

.field protected final f:LP2/e;

.field protected final g:LM2/n;

.field protected final h:Z

.field protected final i:Z

.field protected final j:LM2/p;

.field protected final k:LL1/i;

.field protected final l:LI1/n;

.field protected final m:LK2/x;

.field protected final n:LK2/x;

.field protected final o:LK2/k;

.field protected final p:LK2/d;

.field protected final q:LK2/d;

.field protected final r:LJ2/d;

.field protected final s:I

.field protected final t:I

.field protected u:Z

.field protected final v:LM2/a;

.field protected final w:I

.field protected final x:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;LL1/a;LP2/c;LP2/e;LM2/n;ZZLM2/p;LL1/i;LK2/x;LK2/x;LI1/n;LK2/k;LJ2/d;IIZILM2/a;ZI)V
    .locals 2

    move/from16 v0, p21

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v1

    iput-object v1, p0, LM2/C;->a:Landroid/content/ContentResolver;

    .line 3
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    iput-object v1, p0, LM2/C;->b:Landroid/content/res/Resources;

    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object p1

    iput-object p1, p0, LM2/C;->c:Landroid/content/res/AssetManager;

    .line 5
    iput-object p2, p0, LM2/C;->d:LL1/a;

    .line 6
    iput-object p3, p0, LM2/C;->e:LP2/c;

    .line 7
    iput-object p4, p0, LM2/C;->f:LP2/e;

    .line 8
    iput-object p5, p0, LM2/C;->g:LM2/n;

    .line 9
    iput-boolean p6, p0, LM2/C;->h:Z

    .line 10
    iput-boolean p7, p0, LM2/C;->i:Z

    .line 11
    iput-object p8, p0, LM2/C;->j:LM2/p;

    .line 12
    iput-object p9, p0, LM2/C;->k:LL1/i;

    .line 13
    iput-object p10, p0, LM2/C;->n:LK2/x;

    .line 14
    iput-object p11, p0, LM2/C;->m:LK2/x;

    .line 15
    iput-object p12, p0, LM2/C;->l:LI1/n;

    .line 16
    iput-object p13, p0, LM2/C;->o:LK2/k;

    move-object/from16 p1, p14

    .line 17
    iput-object p1, p0, LM2/C;->r:LJ2/d;

    .line 18
    new-instance p1, LK2/d;

    invoke-direct {p1, v0}, LK2/d;-><init>(I)V

    iput-object p1, p0, LM2/C;->p:LK2/d;

    .line 19
    new-instance p1, LK2/d;

    invoke-direct {p1, v0}, LK2/d;-><init>(I)V

    iput-object p1, p0, LM2/C;->q:LK2/d;

    move/from16 p1, p15

    .line 20
    iput p1, p0, LM2/C;->s:I

    move/from16 p1, p16

    .line 21
    iput p1, p0, LM2/C;->t:I

    move/from16 p1, p17

    .line 22
    iput-boolean p1, p0, LM2/C;->u:Z

    move/from16 p1, p18

    .line 23
    iput p1, p0, LM2/C;->w:I

    move-object/from16 p1, p19

    .line 24
    iput-object p1, p0, LM2/C;->v:LM2/a;

    move/from16 p1, p20

    .line 25
    iput-boolean p1, p0, LM2/C;->x:Z

    return-void
.end method

.method public static a(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a;
    .locals 1

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/a;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lcom/facebook/imagepipeline/producers/a;-><init>(Lcom/facebook/imagepipeline/producers/a0;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method

.method public static h(Lcom/facebook/imagepipeline/producers/a0;Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/l;
    .locals 1

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/l;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lcom/facebook/imagepipeline/producers/l;-><init>(Lcom/facebook/imagepipeline/producers/a0;Lcom/facebook/imagepipeline/producers/a0;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public A(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/X;
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/X;

    .line 2
    .line 3
    iget-object v1, p0, LM2/C;->n:LK2/x;

    .line 4
    .line 5
    iget-object p0, p0, LM2/C;->o:LK2/k;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p1}, Lcom/facebook/imagepipeline/producers/X;-><init>(LK2/x;LK2/k;Lcom/facebook/imagepipeline/producers/a0;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public B(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/Y;
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/Y;

    .line 2
    .line 3
    iget-object v1, p0, LM2/C;->r:LJ2/d;

    .line 4
    .line 5
    iget-object p0, p0, LM2/C;->j:LM2/p;

    .line 6
    .line 7
    invoke-interface {p0}, LM2/p;->c()Ljava/util/concurrent/Executor;

    .line 8
    .line 9
    .line 10
    move-result-object p0

    .line 11
    invoke-direct {v0, p1, v1, p0}, Lcom/facebook/imagepipeline/producers/Y;-><init>(Lcom/facebook/imagepipeline/producers/a0;LJ2/d;Ljava/util/concurrent/Executor;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public C()Lcom/facebook/imagepipeline/producers/f0;
    .locals 3

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/f0;

    .line 2
    .line 3
    iget-object v1, p0, LM2/C;->j:LM2/p;

    .line 4
    .line 5
    invoke-interface {v1}, LM2/p;->e()Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, LM2/C;->k:LL1/i;

    .line 10
    .line 11
    iget-object p0, p0, LM2/C;->a:Landroid/content/ContentResolver;

    .line 12
    .line 13
    invoke-direct {v0, v1, v2, p0}, Lcom/facebook/imagepipeline/producers/f0;-><init>(Ljava/util/concurrent/Executor;LL1/i;Landroid/content/ContentResolver;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public D(Lcom/facebook/imagepipeline/producers/a0;ZLZ2/d;)Lcom/facebook/imagepipeline/producers/h0;
    .locals 6

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/h0;

    .line 2
    .line 3
    iget-object v1, p0, LM2/C;->j:LM2/p;

    .line 4
    .line 5
    invoke-interface {v1}, LM2/p;->c()Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, LM2/C;->k:LL1/i;

    .line 10
    .line 11
    move-object v3, p1

    .line 12
    move v4, p2

    .line 13
    move-object v5, p3

    .line 14
    invoke-direct/range {v0 .. v5}, Lcom/facebook/imagepipeline/producers/h0;-><init>(Ljava/util/concurrent/Executor;LL1/i;Lcom/facebook/imagepipeline/producers/a0;ZLZ2/d;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public E(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/k0;
    .locals 0

    .line 1
    new-instance p0, Lcom/facebook/imagepipeline/producers/k0;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lcom/facebook/imagepipeline/producers/k0;-><init>(Lcom/facebook/imagepipeline/producers/a0;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public F(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/o0;
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/o0;

    .line 2
    .line 3
    iget-object p0, p0, LM2/C;->j:LM2/p;

    .line 4
    .line 5
    invoke-interface {p0}, LM2/p;->b()Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    const/4 v1, 0x5

    .line 10
    invoke-direct {v0, v1, p0, p1}, Lcom/facebook/imagepipeline/producers/o0;-><init>(ILjava/util/concurrent/Executor;Lcom/facebook/imagepipeline/producers/a0;)V

    .line 11
    .line 12
    .line 13
    return-object v0
.end method

.method public G([Lcom/facebook/imagepipeline/producers/r0;)Lcom/facebook/imagepipeline/producers/q0;
    .locals 0

    .line 1
    new-instance p0, Lcom/facebook/imagepipeline/producers/q0;

    .line 2
    .line 3
    invoke-direct {p0, p1}, Lcom/facebook/imagepipeline/producers/q0;-><init>([Lcom/facebook/imagepipeline/producers/r0;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public b(Lcom/facebook/imagepipeline/producers/a0;Lcom/facebook/imagepipeline/producers/m0;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 0

    .line 1
    new-instance p0, Lcom/facebook/imagepipeline/producers/l0;

    .line 2
    .line 3
    invoke-direct {p0, p1, p2}, Lcom/facebook/imagepipeline/producers/l0;-><init>(Lcom/facebook/imagepipeline/producers/a0;Lcom/facebook/imagepipeline/producers/m0;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method

.method public c(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/g;
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/g;

    .line 2
    .line 3
    iget-object v1, p0, LM2/C;->n:LK2/x;

    .line 4
    .line 5
    iget-object p0, p0, LM2/C;->o:LK2/k;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p1}, Lcom/facebook/imagepipeline/producers/g;-><init>(LK2/x;LK2/k;Lcom/facebook/imagepipeline/producers/a0;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public d(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/h;
    .locals 1

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/h;

    .line 2
    .line 3
    iget-object p0, p0, LM2/C;->o:LK2/k;

    .line 4
    .line 5
    invoke-direct {v0, p0, p1}, Lcom/facebook/imagepipeline/producers/h;-><init>(LK2/k;Lcom/facebook/imagepipeline/producers/a0;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public e(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/i;
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/i;

    .line 2
    .line 3
    iget-object v1, p0, LM2/C;->n:LK2/x;

    .line 4
    .line 5
    iget-object p0, p0, LM2/C;->o:LK2/k;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p1}, Lcom/facebook/imagepipeline/producers/i;-><init>(LK2/x;LK2/k;Lcom/facebook/imagepipeline/producers/a0;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public f(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/j;
    .locals 3

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/j;

    .line 2
    .line 3
    iget v1, p0, LM2/C;->s:I

    .line 4
    .line 5
    iget v2, p0, LM2/C;->t:I

    .line 6
    .line 7
    iget-boolean p0, p0, LM2/C;->u:Z

    .line 8
    .line 9
    invoke-direct {v0, p1, v1, v2, p0}, Lcom/facebook/imagepipeline/producers/j;-><init>(Lcom/facebook/imagepipeline/producers/a0;IIZ)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public g(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/k;
    .locals 7

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/k;

    .line 2
    .line 3
    iget-object v1, p0, LM2/C;->m:LK2/x;

    .line 4
    .line 5
    iget-object v2, p0, LM2/C;->l:LI1/n;

    .line 6
    .line 7
    iget-object v3, p0, LM2/C;->o:LK2/k;

    .line 8
    .line 9
    iget-object v4, p0, LM2/C;->p:LK2/d;

    .line 10
    .line 11
    iget-object v5, p0, LM2/C;->q:LK2/d;

    .line 12
    .line 13
    move-object v6, p1

    .line 14
    invoke-direct/range {v0 .. v6}, Lcom/facebook/imagepipeline/producers/k;-><init>(LK2/x;LI1/n;LK2/k;LK2/d;LK2/d;Lcom/facebook/imagepipeline/producers/a0;)V

    .line 15
    .line 16
    .line 17
    return-object v0
.end method

.method public i()Lcom/facebook/imagepipeline/producers/o;
    .locals 1

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/o;

    .line 2
    .line 3
    iget-object p0, p0, LM2/C;->k:LL1/i;

    .line 4
    .line 5
    invoke-direct {v0, p0}, Lcom/facebook/imagepipeline/producers/o;-><init>(LL1/i;)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public j(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/p;
    .locals 13

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/p;

    .line 2
    .line 3
    iget-object v1, p0, LM2/C;->d:LL1/a;

    .line 4
    .line 5
    iget-object v2, p0, LM2/C;->j:LM2/p;

    .line 6
    .line 7
    invoke-interface {v2}, LM2/p;->a()Ljava/util/concurrent/Executor;

    .line 8
    .line 9
    .line 10
    move-result-object v2

    .line 11
    iget-object v3, p0, LM2/C;->e:LP2/c;

    .line 12
    .line 13
    iget-object v4, p0, LM2/C;->f:LP2/e;

    .line 14
    .line 15
    iget-object v5, p0, LM2/C;->g:LM2/n;

    .line 16
    .line 17
    iget-boolean v6, p0, LM2/C;->h:Z

    .line 18
    .line 19
    iget-boolean v7, p0, LM2/C;->i:Z

    .line 20
    .line 21
    iget v9, p0, LM2/C;->w:I

    .line 22
    .line 23
    iget-object v10, p0, LM2/C;->v:LM2/a;

    .line 24
    .line 25
    const/4 v11, 0x0

    .line 26
    sget-object v12, LI1/o;->b:LI1/n;

    .line 27
    .line 28
    move-object v8, p1

    .line 29
    invoke-direct/range {v0 .. v12}, Lcom/facebook/imagepipeline/producers/p;-><init>(LL1/a;Ljava/util/concurrent/Executor;LP2/c;LP2/e;LM2/n;ZZLcom/facebook/imagepipeline/producers/a0;ILM2/a;Ljava/lang/Runnable;LI1/n;)V

    .line 30
    .line 31
    .line 32
    return-object v0
.end method

.method public k(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/s;
    .locals 1

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/s;

    .line 2
    .line 3
    iget-object p0, p0, LM2/C;->j:LM2/p;

    .line 4
    .line 5
    invoke-interface {p0}, LM2/p;->g()Ljava/util/concurrent/ScheduledExecutorService;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    invoke-direct {v0, p1, p0}, Lcom/facebook/imagepipeline/producers/s;-><init>(Lcom/facebook/imagepipeline/producers/a0;Ljava/util/concurrent/ScheduledExecutorService;)V

    .line 10
    .line 11
    .line 12
    return-object v0
.end method

.method public l(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/v;
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/v;

    .line 2
    .line 3
    iget-object v1, p0, LM2/C;->l:LI1/n;

    .line 4
    .line 5
    iget-object p0, p0, LM2/C;->o:LK2/k;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p1}, Lcom/facebook/imagepipeline/producers/v;-><init>(LI1/n;LK2/k;Lcom/facebook/imagepipeline/producers/a0;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public m(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/w;
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/w;

    .line 2
    .line 3
    iget-object v1, p0, LM2/C;->l:LI1/n;

    .line 4
    .line 5
    iget-object p0, p0, LM2/C;->o:LK2/k;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p1}, Lcom/facebook/imagepipeline/producers/w;-><init>(LI1/n;LK2/k;Lcom/facebook/imagepipeline/producers/a0;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public n(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/y;
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/y;

    .line 2
    .line 3
    iget-object v1, p0, LM2/C;->o:LK2/k;

    .line 4
    .line 5
    iget-boolean p0, p0, LM2/C;->x:Z

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p1}, Lcom/facebook/imagepipeline/producers/y;-><init>(LK2/k;ZLcom/facebook/imagepipeline/producers/a0;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public o(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/z;

    .line 2
    .line 3
    iget-object v1, p0, LM2/C;->m:LK2/x;

    .line 4
    .line 5
    iget-object p0, p0, LM2/C;->o:LK2/k;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p1}, Lcom/facebook/imagepipeline/producers/z;-><init>(LK2/x;LK2/k;Lcom/facebook/imagepipeline/producers/a0;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public p(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/A;
    .locals 6

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/A;

    .line 2
    .line 3
    iget-object v1, p0, LM2/C;->l:LI1/n;

    .line 4
    .line 5
    iget-object v2, p0, LM2/C;->o:LK2/k;

    .line 6
    .line 7
    iget-object v3, p0, LM2/C;->p:LK2/d;

    .line 8
    .line 9
    iget-object v4, p0, LM2/C;->q:LK2/d;

    .line 10
    .line 11
    move-object v5, p1

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/facebook/imagepipeline/producers/A;-><init>(LI1/n;LK2/k;LK2/d;LK2/d;Lcom/facebook/imagepipeline/producers/a0;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method

.method public q()Lcom/facebook/imagepipeline/producers/H;
    .locals 3

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/H;

    .line 2
    .line 3
    iget-object v1, p0, LM2/C;->j:LM2/p;

    .line 4
    .line 5
    invoke-interface {v1}, LM2/p;->e()Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, LM2/C;->k:LL1/i;

    .line 10
    .line 11
    iget-object p0, p0, LM2/C;->c:Landroid/content/res/AssetManager;

    .line 12
    .line 13
    invoke-direct {v0, v1, v2, p0}, Lcom/facebook/imagepipeline/producers/H;-><init>(Ljava/util/concurrent/Executor;LL1/i;Landroid/content/res/AssetManager;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public r()Lcom/facebook/imagepipeline/producers/I;
    .locals 3

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/I;

    .line 2
    .line 3
    iget-object v1, p0, LM2/C;->j:LM2/p;

    .line 4
    .line 5
    invoke-interface {v1}, LM2/p;->e()Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, LM2/C;->k:LL1/i;

    .line 10
    .line 11
    iget-object p0, p0, LM2/C;->a:Landroid/content/ContentResolver;

    .line 12
    .line 13
    invoke-direct {v0, v1, v2, p0}, Lcom/facebook/imagepipeline/producers/I;-><init>(Ljava/util/concurrent/Executor;LL1/i;Landroid/content/ContentResolver;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public s()Lcom/facebook/imagepipeline/producers/J;
    .locals 3

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/J;

    .line 2
    .line 3
    iget-object v1, p0, LM2/C;->j:LM2/p;

    .line 4
    .line 5
    invoke-interface {v1}, LM2/p;->e()Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, LM2/C;->k:LL1/i;

    .line 10
    .line 11
    iget-object p0, p0, LM2/C;->a:Landroid/content/ContentResolver;

    .line 12
    .line 13
    invoke-direct {v0, v1, v2, p0}, Lcom/facebook/imagepipeline/producers/J;-><init>(Ljava/util/concurrent/Executor;LL1/i;Landroid/content/ContentResolver;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public t()Lcom/facebook/imagepipeline/producers/LocalExifThumbnailProducer;
    .locals 3

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/LocalExifThumbnailProducer;

    .line 2
    .line 3
    iget-object v1, p0, LM2/C;->j:LM2/p;

    .line 4
    .line 5
    invoke-interface {v1}, LM2/p;->f()Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, LM2/C;->k:LL1/i;

    .line 10
    .line 11
    iget-object p0, p0, LM2/C;->a:Landroid/content/ContentResolver;

    .line 12
    .line 13
    invoke-direct {v0, v1, v2, p0}, Lcom/facebook/imagepipeline/producers/LocalExifThumbnailProducer;-><init>(Ljava/util/concurrent/Executor;LL1/i;Landroid/content/ContentResolver;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public u()Lcom/facebook/imagepipeline/producers/M;
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/M;

    .line 2
    .line 3
    iget-object v1, p0, LM2/C;->j:LM2/p;

    .line 4
    .line 5
    invoke-interface {v1}, LM2/p;->e()Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object p0, p0, LM2/C;->k:LL1/i;

    .line 10
    .line 11
    invoke-direct {v0, v1, p0}, Lcom/facebook/imagepipeline/producers/M;-><init>(Ljava/util/concurrent/Executor;LL1/i;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public v()Lcom/facebook/imagepipeline/producers/N;
    .locals 3

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/N;

    .line 2
    .line 3
    iget-object v1, p0, LM2/C;->j:LM2/p;

    .line 4
    .line 5
    invoke-interface {v1}, LM2/p;->e()Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object v2, p0, LM2/C;->k:LL1/i;

    .line 10
    .line 11
    iget-object p0, p0, LM2/C;->b:Landroid/content/res/Resources;

    .line 12
    .line 13
    invoke-direct {v0, v1, v2, p0}, Lcom/facebook/imagepipeline/producers/N;-><init>(Ljava/util/concurrent/Executor;LL1/i;Landroid/content/res/Resources;)V

    .line 14
    .line 15
    .line 16
    return-object v0
.end method

.method public w()Lcom/facebook/imagepipeline/producers/O;
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/O;

    .line 2
    .line 3
    iget-object v1, p0, LM2/C;->j:LM2/p;

    .line 4
    .line 5
    invoke-interface {v1}, LM2/p;->c()Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object p0, p0, LM2/C;->a:Landroid/content/ContentResolver;

    .line 10
    .line 11
    invoke-direct {v0, v1, p0}, Lcom/facebook/imagepipeline/producers/O;-><init>(Ljava/util/concurrent/Executor;Landroid/content/ContentResolver;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public x()Lcom/facebook/imagepipeline/producers/P;
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/P;

    .line 2
    .line 3
    iget-object v1, p0, LM2/C;->j:LM2/p;

    .line 4
    .line 5
    invoke-interface {v1}, LM2/p;->e()Ljava/util/concurrent/Executor;

    .line 6
    .line 7
    .line 8
    move-result-object v1

    .line 9
    iget-object p0, p0, LM2/C;->a:Landroid/content/ContentResolver;

    .line 10
    .line 11
    invoke-direct {v0, v1, p0}, Lcom/facebook/imagepipeline/producers/P;-><init>(Ljava/util/concurrent/Executor;Landroid/content/ContentResolver;)V

    .line 12
    .line 13
    .line 14
    return-object v0
.end method

.method public y(Lcom/facebook/imagepipeline/producers/U;)Lcom/facebook/imagepipeline/producers/a0;
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/T;

    .line 2
    .line 3
    iget-object v1, p0, LM2/C;->k:LL1/i;

    .line 4
    .line 5
    iget-object p0, p0, LM2/C;->d:LL1/a;

    .line 6
    .line 7
    invoke-direct {v0, v1, p0, p1}, Lcom/facebook/imagepipeline/producers/T;-><init>(LL1/i;LL1/a;Lcom/facebook/imagepipeline/producers/U;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public z(Lcom/facebook/imagepipeline/producers/a0;)Lcom/facebook/imagepipeline/producers/V;
    .locals 6

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/V;

    .line 2
    .line 3
    iget-object v1, p0, LM2/C;->l:LI1/n;

    .line 4
    .line 5
    iget-object v2, p0, LM2/C;->o:LK2/k;

    .line 6
    .line 7
    iget-object v3, p0, LM2/C;->k:LL1/i;

    .line 8
    .line 9
    iget-object v4, p0, LM2/C;->d:LL1/a;

    .line 10
    .line 11
    move-object v5, p1

    .line 12
    invoke-direct/range {v0 .. v5}, Lcom/facebook/imagepipeline/producers/V;-><init>(LI1/n;LK2/k;LL1/i;LL1/a;Lcom/facebook/imagepipeline/producers/a0;)V

    .line 13
    .line 14
    .line 15
    return-object v0
.end method
