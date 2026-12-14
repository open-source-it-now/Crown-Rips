.class public final LR8/D;
.super LR8/y;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lb9/w;


# instance fields
.field private final a:Ljava/lang/Object;


# direct methods
.method public constructor <init>(Ljava/lang/Object;)V
    .locals 1

    .line 1
    const-string v0, "recordComponent"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, LR8/y;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LR8/D;->a:Ljava/lang/Object;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public R()Ljava/lang/reflect/Member;
    .locals 1

    .line 1
    sget-object v0, LR8/a;->a:LR8/a;

    .line 2
    .line 3
    iget-object p0, p0, LR8/D;->a:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, LR8/a;->c(Ljava/lang/Object;)Ljava/lang/reflect/Method;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    return-object p0

    .line 12
    :cond_0
    new-instance p0, Ljava/lang/NoSuchMethodError;

    .line 13
    .line 14
    const-string v0, "Can\'t find `getAccessor` method"

    .line 15
    .line 16
    invoke-direct {p0, v0}, Ljava/lang/NoSuchMethodError;-><init>(Ljava/lang/String;)V

    .line 17
    .line 18
    .line 19
    throw p0
.end method

.method public a()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method public getType()Lb9/x;
    .locals 1

    .line 1
    sget-object v0, LR8/a;->a:LR8/a;

    .line 2
    .line 3
    iget-object p0, p0, LR8/D;->a:Ljava/lang/Object;

    .line 4
    .line 5
    invoke-virtual {v0, p0}, LR8/a;->d(Ljava/lang/Object;)Ljava/lang/Class;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    if-eqz p0, :cond_0

    .line 10
    .line 11
    new-instance v0, LR8/s;

    .line 12
    .line 13
    invoke-direct {v0, p0}, LR8/s;-><init>(Ljava/lang/reflect/Type;)V

    .line 14
    .line 15
    .line 16
    return-object v0

    .line 17
    :cond_0
    new-instance p0, Ljava/lang/NoSuchMethodError;

    .line 18
    .line 19
    const-string v0, "Can\'t find `getType` method"

    .line 20
    .line 21
    invoke-direct {p0, v0}, Ljava/lang/NoSuchMethodError;-><init>(Ljava/lang/String;)V

    .line 22
    .line 23
    .line 24
    throw p0
.end method
