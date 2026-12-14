.class public Lcom/facebook/imagepipeline/producers/k;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/facebook/imagepipeline/producers/a0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/imagepipeline/producers/k$a;
    }
.end annotation


# instance fields
.field private final a:LK2/x;

.field private final b:LI1/n;

.field private final c:LK2/k;

.field private final d:Lcom/facebook/imagepipeline/producers/a0;

.field private final e:LK2/d;

.field private final f:LK2/d;


# direct methods
.method public constructor <init>(LK2/x;LI1/n;LK2/k;LK2/d;LK2/d;Lcom/facebook/imagepipeline/producers/a0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lcom/facebook/imagepipeline/producers/k;->a:LK2/x;

    .line 5
    .line 6
    iput-object p2, p0, Lcom/facebook/imagepipeline/producers/k;->b:LI1/n;

    .line 7
    .line 8
    iput-object p3, p0, Lcom/facebook/imagepipeline/producers/k;->c:LK2/k;

    .line 9
    .line 10
    iput-object p4, p0, Lcom/facebook/imagepipeline/producers/k;->e:LK2/d;

    .line 11
    .line 12
    iput-object p5, p0, Lcom/facebook/imagepipeline/producers/k;->f:LK2/d;

    .line 13
    .line 14
    iput-object p6, p0, Lcom/facebook/imagepipeline/producers/k;->d:Lcom/facebook/imagepipeline/producers/a0;

    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public a(Lcom/facebook/imagepipeline/producers/n;Lcom/facebook/imagepipeline/producers/b0;)V
    .locals 10

    .line 1
    :try_start_0
    invoke-static {}, LY2/b;->d()Z

    .line 2
    .line 3
    .line 4
    move-result v0

    .line 5
    if-eqz v0, :cond_0

    .line 6
    .line 7
    const-string v0, "BitmapProbeProducer#produceResults"

    .line 8
    .line 9
    invoke-static {v0}, LY2/b;->a(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    :cond_0
    invoke-interface {p2}, Lcom/facebook/imagepipeline/producers/b0;->x0()Lcom/facebook/imagepipeline/producers/d0;

    .line 13
    .line 14
    .line 15
    move-result-object v0

    .line 16
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/producers/k;->c()Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object v1

    .line 20
    invoke-interface {v0, p2, v1}, Lcom/facebook/imagepipeline/producers/d0;->e(Lcom/facebook/imagepipeline/producers/b0;Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    new-instance v2, Lcom/facebook/imagepipeline/producers/k$a;

    .line 24
    .line 25
    iget-object v5, p0, Lcom/facebook/imagepipeline/producers/k;->a:LK2/x;

    .line 26
    .line 27
    iget-object v6, p0, Lcom/facebook/imagepipeline/producers/k;->b:LI1/n;

    .line 28
    .line 29
    iget-object v7, p0, Lcom/facebook/imagepipeline/producers/k;->c:LK2/k;

    .line 30
    .line 31
    iget-object v8, p0, Lcom/facebook/imagepipeline/producers/k;->e:LK2/d;

    .line 32
    .line 33
    iget-object v9, p0, Lcom/facebook/imagepipeline/producers/k;->f:LK2/d;

    .line 34
    .line 35
    move-object v3, p1

    .line 36
    move-object v4, p2

    .line 37
    invoke-direct/range {v2 .. v9}, Lcom/facebook/imagepipeline/producers/k$a;-><init>(Lcom/facebook/imagepipeline/producers/n;Lcom/facebook/imagepipeline/producers/b0;LK2/x;LI1/n;LK2/k;LK2/d;LK2/d;)V

    .line 38
    .line 39
    .line 40
    const-string p1, "BitmapProbeProducer"

    .line 41
    .line 42
    const/4 p2, 0x0

    .line 43
    invoke-interface {v0, v4, p1, p2}, Lcom/facebook/imagepipeline/producers/d0;->j(Lcom/facebook/imagepipeline/producers/b0;Ljava/lang/String;Ljava/util/Map;)V

    .line 44
    .line 45
    .line 46
    invoke-static {}, LY2/b;->d()Z

    .line 47
    .line 48
    .line 49
    move-result p1

    .line 50
    if-eqz p1, :cond_1

    .line 51
    .line 52
    const-string p1, "mInputProducer.produceResult"

    .line 53
    .line 54
    invoke-static {p1}, LY2/b;->a(Ljava/lang/String;)V

    .line 55
    .line 56
    .line 57
    :cond_1
    iget-object p0, p0, Lcom/facebook/imagepipeline/producers/k;->d:Lcom/facebook/imagepipeline/producers/a0;

    .line 58
    .line 59
    invoke-interface {p0, v2, v4}, Lcom/facebook/imagepipeline/producers/a0;->a(Lcom/facebook/imagepipeline/producers/n;Lcom/facebook/imagepipeline/producers/b0;)V

    .line 60
    .line 61
    .line 62
    invoke-static {}, LY2/b;->d()Z

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    if-eqz p0, :cond_2

    .line 67
    .line 68
    invoke-static {}, LY2/b;->b()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 69
    .line 70
    .line 71
    :cond_2
    invoke-static {}, LY2/b;->d()Z

    .line 72
    .line 73
    .line 74
    move-result p0

    .line 75
    if-eqz p0, :cond_3

    .line 76
    .line 77
    invoke-static {}, LY2/b;->b()V

    .line 78
    .line 79
    .line 80
    :cond_3
    return-void

    .line 81
    :catchall_0
    move-exception v0

    .line 82
    move-object p0, v0

    .line 83
    invoke-static {}, LY2/b;->d()Z

    .line 84
    .line 85
    .line 86
    move-result p1

    .line 87
    if-eqz p1, :cond_4

    .line 88
    .line 89
    invoke-static {}, LY2/b;->b()V

    .line 90
    .line 91
    .line 92
    :cond_4
    throw p0
.end method

.method protected c()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "BitmapProbeProducer"

    .line 2
    .line 3
    return-object p0
.end method
