.class public abstract Ly9/N;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ly9/N$a;,
        Ly9/N$b;
    }
.end annotation


# instance fields
.field private final a:Lh9/d;

.field private final b:Lh9/h;

.field private final c:LL8/h0;


# direct methods
.method private constructor <init>(Lh9/d;Lh9/h;LL8/h0;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Ly9/N;->a:Lh9/d;

    .line 4
    iput-object p2, p0, Ly9/N;->b:Lh9/h;

    .line 5
    iput-object p3, p0, Ly9/N;->c:LL8/h0;

    return-void
.end method

.method public synthetic constructor <init>(Lh9/d;Lh9/h;LL8/h0;Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Ly9/N;-><init>(Lh9/d;Lh9/h;LL8/h0;)V

    return-void
.end method


# virtual methods
.method public abstract a()Lk9/c;
.end method

.method public final b()Lh9/d;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/N;->a:Lh9/d;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c()LL8/h0;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/N;->c:LL8/h0;

    .line 2
    .line 3
    return-object p0
.end method

.method public final d()Lh9/h;
    .locals 0

    .line 1
    iget-object p0, p0, Ly9/N;->b:Lh9/h;

    .line 2
    .line 3
    return-object p0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 7
    .line 8
    .line 9
    move-result-object v1

    .line 10
    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    .line 16
    .line 17
    const-string v1, ": "

    .line 18
    .line 19
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 20
    .line 21
    .line 22
    invoke-virtual {p0}, Ly9/N;->a()Lk9/c;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 27
    .line 28
    .line 29
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 30
    .line 31
    .line 32
    move-result-object p0

    .line 33
    return-object p0
.end method
