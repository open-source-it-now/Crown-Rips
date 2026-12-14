.class public final LF8/p$d;
.super LF8/p;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LF8/p;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation


# instance fields
.field private final a:LF8/n$e;

.field private final b:LF8/n$e;


# direct methods
.method public constructor <init>(LF8/n$e;LF8/n$e;)V
    .locals 1

    .line 1
    const-string v0, "getterSignature"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    invoke-direct {p0, v0}, LF8/p;-><init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 8
    .line 9
    .line 10
    iput-object p1, p0, LF8/p$d;->a:LF8/n$e;

    .line 11
    .line 12
    iput-object p2, p0, LF8/p$d;->b:LF8/n$e;

    .line 13
    .line 14
    return-void
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, LF8/p$d;->a:LF8/n$e;

    .line 2
    .line 3
    invoke-virtual {p0}, LF8/n$e;->a()Ljava/lang/String;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public final b()LF8/n$e;
    .locals 0

    .line 1
    iget-object p0, p0, LF8/p$d;->a:LF8/n$e;

    .line 2
    .line 3
    return-object p0
.end method

.method public final c()LF8/n$e;
    .locals 0

    .line 1
    iget-object p0, p0, LF8/p$d;->b:LF8/n$e;

    .line 2
    .line 3
    return-object p0
.end method
