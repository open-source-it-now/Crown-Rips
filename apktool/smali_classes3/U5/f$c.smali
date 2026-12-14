.class public LU5/f$c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LU5/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LU5/f$c$a;
    }
.end annotation


# instance fields
.field a:Ljava/util/Set;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, Ljava/util/HashSet;

    .line 5
    .line 6
    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LU5/f$c;->a:Ljava/util/Set;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method a(LU5/f$c$a;)Z
    .locals 0

    .line 1
    iget-object p0, p0, LU5/f$c;->a:Ljava/util/Set;

    .line 2
    .line 3
    invoke-interface {p0, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method public b()LU5/f$c;
    .locals 2

    .line 1
    iget-object v0, p0, LU5/f$c;->a:Ljava/util/Set;

    .line 2
    .line 3
    sget-object v1, LU5/f$c$a;->d:LU5/f$c$a;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public c()LU5/f$c;
    .locals 2

    .line 1
    iget-object v0, p0, LU5/f$c;->a:Ljava/util/Set;

    .line 2
    .line 3
    sget-object v1, LU5/f$c$a;->b:LU5/f$c$a;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    return-object p0
.end method

.method public d()LU5/f$c;
    .locals 2

    .line 1
    iget-object v0, p0, LU5/f$c;->a:Ljava/util/Set;

    .line 2
    .line 3
    sget-object v1, LU5/f$c$a;->a:LU5/f$c$a;

    .line 4
    .line 5
    invoke-interface {v0, v1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    .line 6
    .line 7
    .line 8
    return-object p0
.end method
