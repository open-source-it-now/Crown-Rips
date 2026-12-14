.class public final Lcom/facebook/imagepipeline/producers/l0;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/facebook/imagepipeline/producers/a0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/imagepipeline/producers/l0$a;
    }
.end annotation


# static fields
.field public static final c:Lcom/facebook/imagepipeline/producers/l0$a;


# instance fields
.field private final a:Lcom/facebook/imagepipeline/producers/a0;

.field private final b:Lcom/facebook/imagepipeline/producers/m0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/l0$a;

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    invoke-direct {v0, v1}, Lcom/facebook/imagepipeline/producers/l0$a;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 5
    .line 6
    .line 7
    sput-object v0, Lcom/facebook/imagepipeline/producers/l0;->c:Lcom/facebook/imagepipeline/producers/l0$a;

    .line 8
    .line 9
    return-void
.end method

.method public constructor <init>(Lcom/facebook/imagepipeline/producers/a0;Lcom/facebook/imagepipeline/producers/m0;)V
    .locals 1

    .line 1
    const-string v0, "inputProducer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "threadHandoffProducerQueue"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 12
    .line 13
    .line 14
    iput-object p1, p0, Lcom/facebook/imagepipeline/producers/l0;->a:Lcom/facebook/imagepipeline/producers/a0;

    .line 15
    .line 16
    iput-object p2, p0, Lcom/facebook/imagepipeline/producers/l0;->b:Lcom/facebook/imagepipeline/producers/m0;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public a(Lcom/facebook/imagepipeline/producers/n;Lcom/facebook/imagepipeline/producers/b0;)V
    .locals 5

    .line 1
    const-string v0, "consumer"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "context"

    .line 7
    .line 8
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-static {}, LY2/b;->d()Z

    .line 12
    .line 13
    .line 14
    move-result v0

    .line 15
    const/4 v1, 0x0

    .line 16
    const-string v2, "BackgroundThreadHandoffProducer"

    .line 17
    .line 18
    if-nez v0, :cond_1

    .line 19
    .line 20
    invoke-interface {p2}, Lcom/facebook/imagepipeline/producers/b0;->x0()Lcom/facebook/imagepipeline/producers/d0;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    sget-object v3, Lcom/facebook/imagepipeline/producers/l0;->c:Lcom/facebook/imagepipeline/producers/l0$a;

    .line 25
    .line 26
    invoke-static {v3, p2}, Lcom/facebook/imagepipeline/producers/l0$a;->b(Lcom/facebook/imagepipeline/producers/l0$a;Lcom/facebook/imagepipeline/producers/b0;)Z

    .line 27
    .line 28
    .line 29
    move-result v4

    .line 30
    if-eqz v4, :cond_0

    .line 31
    .line 32
    invoke-interface {v0, p2, v2}, Lcom/facebook/imagepipeline/producers/d0;->e(Lcom/facebook/imagepipeline/producers/b0;Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    invoke-interface {v0, p2, v2, v1}, Lcom/facebook/imagepipeline/producers/d0;->j(Lcom/facebook/imagepipeline/producers/b0;Ljava/lang/String;Ljava/util/Map;)V

    .line 36
    .line 37
    .line 38
    iget-object p0, p0, Lcom/facebook/imagepipeline/producers/l0;->a:Lcom/facebook/imagepipeline/producers/a0;

    .line 39
    .line 40
    invoke-interface {p0, p1, p2}, Lcom/facebook/imagepipeline/producers/a0;->a(Lcom/facebook/imagepipeline/producers/n;Lcom/facebook/imagepipeline/producers/b0;)V

    .line 41
    .line 42
    .line 43
    return-void

    .line 44
    :cond_0
    new-instance v1, Lcom/facebook/imagepipeline/producers/l0$c;

    .line 45
    .line 46
    invoke-direct {v1, p1, v0, p2, p0}, Lcom/facebook/imagepipeline/producers/l0$c;-><init>(Lcom/facebook/imagepipeline/producers/n;Lcom/facebook/imagepipeline/producers/d0;Lcom/facebook/imagepipeline/producers/b0;Lcom/facebook/imagepipeline/producers/l0;)V

    .line 47
    .line 48
    .line 49
    new-instance p1, Lcom/facebook/imagepipeline/producers/l0$b;

    .line 50
    .line 51
    invoke-direct {p1, v1, p0}, Lcom/facebook/imagepipeline/producers/l0$b;-><init>(Lcom/facebook/imagepipeline/producers/j0;Lcom/facebook/imagepipeline/producers/l0;)V

    .line 52
    .line 53
    .line 54
    invoke-interface {p2, p1}, Lcom/facebook/imagepipeline/producers/b0;->i(Lcom/facebook/imagepipeline/producers/c0;)V

    .line 55
    .line 56
    .line 57
    iget-object p0, p0, Lcom/facebook/imagepipeline/producers/l0;->b:Lcom/facebook/imagepipeline/producers/m0;

    .line 58
    .line 59
    invoke-static {v3, p2}, Lcom/facebook/imagepipeline/producers/l0$a;->a(Lcom/facebook/imagepipeline/producers/l0$a;Lcom/facebook/imagepipeline/producers/b0;)Ljava/lang/String;

    .line 60
    .line 61
    .line 62
    move-result-object p1

    .line 63
    invoke-static {v1, p1}, LS2/a;->a(Ljava/lang/Runnable;Ljava/lang/String;)Ljava/lang/Runnable;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    invoke-interface {p0, p1}, Lcom/facebook/imagepipeline/producers/m0;->b(Ljava/lang/Runnable;)V

    .line 68
    .line 69
    .line 70
    return-void

    .line 71
    :cond_1
    const-string v0, "ThreadHandoffProducer#produceResults"

    .line 72
    .line 73
    invoke-static {v0}, LY2/b;->a(Ljava/lang/String;)V

    .line 74
    .line 75
    .line 76
    :try_start_0
    invoke-interface {p2}, Lcom/facebook/imagepipeline/producers/b0;->x0()Lcom/facebook/imagepipeline/producers/d0;

    .line 77
    .line 78
    .line 79
    move-result-object v0

    .line 80
    sget-object v3, Lcom/facebook/imagepipeline/producers/l0;->c:Lcom/facebook/imagepipeline/producers/l0$a;

    .line 81
    .line 82
    invoke-static {v3, p2}, Lcom/facebook/imagepipeline/producers/l0$a;->b(Lcom/facebook/imagepipeline/producers/l0$a;Lcom/facebook/imagepipeline/producers/b0;)Z

    .line 83
    .line 84
    .line 85
    move-result v4

    .line 86
    if-eqz v4, :cond_2

    .line 87
    .line 88
    invoke-interface {v0, p2, v2}, Lcom/facebook/imagepipeline/producers/d0;->e(Lcom/facebook/imagepipeline/producers/b0;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    invoke-interface {v0, p2, v2, v1}, Lcom/facebook/imagepipeline/producers/d0;->j(Lcom/facebook/imagepipeline/producers/b0;Ljava/lang/String;Ljava/util/Map;)V

    .line 92
    .line 93
    .line 94
    iget-object p0, p0, Lcom/facebook/imagepipeline/producers/l0;->a:Lcom/facebook/imagepipeline/producers/a0;

    .line 95
    .line 96
    invoke-interface {p0, p1, p2}, Lcom/facebook/imagepipeline/producers/a0;->a(Lcom/facebook/imagepipeline/producers/n;Lcom/facebook/imagepipeline/producers/b0;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 97
    .line 98
    .line 99
    invoke-static {}, LY2/b;->b()V

    .line 100
    .line 101
    .line 102
    return-void

    .line 103
    :cond_2
    :try_start_1
    new-instance v1, Lcom/facebook/imagepipeline/producers/l0$c;

    .line 104
    .line 105
    invoke-direct {v1, p1, v0, p2, p0}, Lcom/facebook/imagepipeline/producers/l0$c;-><init>(Lcom/facebook/imagepipeline/producers/n;Lcom/facebook/imagepipeline/producers/d0;Lcom/facebook/imagepipeline/producers/b0;Lcom/facebook/imagepipeline/producers/l0;)V

    .line 106
    .line 107
    .line 108
    new-instance p1, Lcom/facebook/imagepipeline/producers/l0$b;

    .line 109
    .line 110
    invoke-direct {p1, v1, p0}, Lcom/facebook/imagepipeline/producers/l0$b;-><init>(Lcom/facebook/imagepipeline/producers/j0;Lcom/facebook/imagepipeline/producers/l0;)V

    .line 111
    .line 112
    .line 113
    invoke-interface {p2, p1}, Lcom/facebook/imagepipeline/producers/b0;->i(Lcom/facebook/imagepipeline/producers/c0;)V

    .line 114
    .line 115
    .line 116
    iget-object p0, p0, Lcom/facebook/imagepipeline/producers/l0;->b:Lcom/facebook/imagepipeline/producers/m0;

    .line 117
    .line 118
    invoke-static {v3, p2}, Lcom/facebook/imagepipeline/producers/l0$a;->a(Lcom/facebook/imagepipeline/producers/l0$a;Lcom/facebook/imagepipeline/producers/b0;)Ljava/lang/String;

    .line 119
    .line 120
    .line 121
    move-result-object p1

    .line 122
    invoke-static {v1, p1}, LS2/a;->a(Ljava/lang/Runnable;Ljava/lang/String;)Ljava/lang/Runnable;

    .line 123
    .line 124
    .line 125
    move-result-object p1

    .line 126
    invoke-interface {p0, p1}, Lcom/facebook/imagepipeline/producers/m0;->b(Ljava/lang/Runnable;)V

    .line 127
    .line 128
    .line 129
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 130
    .line 131
    invoke-static {}, LY2/b;->b()V

    .line 132
    .line 133
    .line 134
    return-void

    .line 135
    :catchall_0
    move-exception p0

    .line 136
    invoke-static {}, LY2/b;->b()V

    .line 137
    .line 138
    .line 139
    throw p0
.end method

.method public final c()Lcom/facebook/imagepipeline/producers/a0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/producers/l0;->a:Lcom/facebook/imagepipeline/producers/a0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d()Lcom/facebook/imagepipeline/producers/m0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/producers/l0;->b:Lcom/facebook/imagepipeline/producers/m0;

    .line 2
    .line 3
    return-object p0
.end method
