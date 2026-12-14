.class public abstract Landroidx/work/y;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Landroidx/work/y$a;
    }
.end annotation


# instance fields
.field private a:Ljava/util/UUID;

.field private b:LN0/p;

.field private c:Ljava/util/Set;


# direct methods
.method protected constructor <init>(Ljava/util/UUID;LN0/p;Ljava/util/Set;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Landroidx/work/y;->a:Ljava/util/UUID;

    .line 5
    .line 6
    iput-object p2, p0, Landroidx/work/y;->b:LN0/p;

    .line 7
    .line 8
    iput-object p3, p0, Landroidx/work/y;->c:Ljava/util/Set;

    .line 9
    .line 10
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/work/y;->a:Ljava/util/UUID;

    .line 2
    .line 3
    invoke-virtual {p0}, Ljava/util/UUID;->toString()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public b()Ljava/util/Set;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/work/y;->c:Ljava/util/Set;

    .line 2
    .line 3
    return-object p0
.end method

.method public c()LN0/p;
    .locals 0

    .line 1
    iget-object p0, p0, Landroidx/work/y;->b:LN0/p;

    .line 2
    .line 3
    return-object p0
.end method
