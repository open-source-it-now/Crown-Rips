.class public abstract LC4/g;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LC4/g$a;
    }
.end annotation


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

.method public static a()LC4/g;
    .locals 4

    .line 1
    new-instance v0, LC4/b;

    .line 2
    .line 3
    sget-object v1, LC4/g$a;->c:LC4/g$a;

    .line 4
    .line 5
    const-wide/16 v2, -0x1

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, v3}, LC4/b;-><init>(LC4/g$a;J)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public static d()LC4/g;
    .locals 4

    .line 1
    new-instance v0, LC4/b;

    .line 2
    .line 3
    sget-object v1, LC4/g$a;->d:LC4/g$a;

    .line 4
    .line 5
    const-wide/16 v2, -0x1

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, v3}, LC4/b;-><init>(LC4/g$a;J)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method

.method public static e(J)LC4/g;
    .locals 2

    .line 1
    new-instance v0, LC4/b;

    .line 2
    .line 3
    sget-object v1, LC4/g$a;->a:LC4/g$a;

    .line 4
    .line 5
    invoke-direct {v0, v1, p0, p1}, LC4/b;-><init>(LC4/g$a;J)V

    .line 6
    .line 7
    .line 8
    return-object v0
.end method

.method public static f()LC4/g;
    .locals 4

    .line 1
    new-instance v0, LC4/b;

    .line 2
    .line 3
    sget-object v1, LC4/g$a;->b:LC4/g$a;

    .line 4
    .line 5
    const-wide/16 v2, -0x1

    .line 6
    .line 7
    invoke-direct {v0, v1, v2, v3}, LC4/b;-><init>(LC4/g$a;J)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method


# virtual methods
.method public abstract b()J
.end method

.method public abstract c()LC4/g$a;
.end method
