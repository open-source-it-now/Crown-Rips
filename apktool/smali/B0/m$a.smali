.class public final LB0/m$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LB0/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private final a:Ljava/util/concurrent/Executor;

.field private b:Z

.field private c:Ljava/util/Set;


# direct methods
.method public constructor <init>(Ljava/util/concurrent/Executor;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x1

    .line 5
    iput-boolean v0, p0, LB0/m$a;->b:Z

    .line 6
    .line 7
    const/4 v0, 0x0

    .line 8
    iput-object v0, p0, LB0/m$a;->c:Ljava/util/Set;

    .line 9
    .line 10
    iput-object p1, p0, LB0/m$a;->a:Ljava/util/concurrent/Executor;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public a()LB0/m;
    .locals 3

    .line 1
    iget-object v0, p0, LB0/m$a;->c:Ljava/util/Set;

    .line 2
    .line 3
    if-eqz v0, :cond_1

    .line 4
    .line 5
    iget-boolean v1, p0, LB0/m$a;->b:Z

    .line 6
    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 11
    .line 12
    const-string v0, "Can\'t specify profiles to load without running UI thread startup tasks"

    .line 13
    .line 14
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 15
    .line 16
    .line 17
    throw p0

    .line 18
    :cond_1
    :goto_0
    new-instance v1, LB0/m;

    .line 19
    .line 20
    iget-object v2, p0, LB0/m$a;->a:Ljava/util/concurrent/Executor;

    .line 21
    .line 22
    iget-boolean p0, p0, LB0/m$a;->b:Z

    .line 23
    .line 24
    invoke-direct {v1, v2, p0, v0}, LB0/m;-><init>(Ljava/util/concurrent/Executor;ZLjava/util/Set;)V

    .line 25
    .line 26
    .line 27
    return-object v1
.end method
