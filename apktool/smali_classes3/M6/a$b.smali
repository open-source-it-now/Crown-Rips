.class public final LM6/a$b;
.super LM6/a;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LM6/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final b:LO6/b;


# direct methods
.method public constructor <init>(LO6/b;)V
    .locals 1

    .line 1
    const-string v0, "file"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, p1, v0}, LM6/a;-><init>(LO6/g;Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, LM6/a$b;->b:LO6/b;

    .line 11
    .line 12
    return-void
.end method


# virtual methods
.method public bridge synthetic c()LO6/g;
    .locals 0

    .line 1
    invoke-virtual {p0}, LM6/a$b;->h()LO6/b;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public d(LM6/d;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    new-instance p0, LL6/F;

    .line 2
    .line 3
    const-string p1, "Content provider file cannot be moved (provider-dependent)"

    .line 4
    .line 5
    invoke-direct {p0, p1}, LL6/F;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method

.method public f(LO6/g;LM6/d;)LM6/b;
    .locals 1

    .line 1
    const-string v0, "source"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p1, "spec"

    .line 7
    .line 8
    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    invoke-virtual {p0}, LM6/a$b;->h()LO6/b;

    .line 12
    .line 13
    .line 14
    move-result-object p0

    .line 15
    invoke-virtual {p0}, LO6/b;->exists()Z

    .line 16
    .line 17
    .line 18
    move-result p0

    .line 19
    if-eqz p0, :cond_1

    .line 20
    .line 21
    invoke-virtual {p2}, LM6/d;->a()Z

    .line 22
    .line 23
    .line 24
    move-result p0

    .line 25
    if-eqz p0, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance p0, LL6/b;

    .line 29
    .line 30
    invoke-direct {p0}, LL6/b;-><init>()V

    .line 31
    .line 32
    .line 33
    throw p0

    .line 34
    :cond_1
    :goto_0
    new-instance p0, LM6/b$b;

    .line 35
    .line 36
    invoke-direct {p0, p2}, LM6/b$b;-><init>(LM6/d;)V

    .line 37
    .line 38
    .line 39
    return-object p0
.end method

.method protected h()LO6/b;
    .locals 0

    .line 1
    iget-object p0, p0, LM6/a$b;->b:LO6/b;

    .line 2
    .line 3
    return-object p0
.end method
