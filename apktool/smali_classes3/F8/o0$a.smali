.class public final LF8/o0$a;
.super LF8/K0$d;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lkotlin/reflect/h$a;
.implements Lx8/n;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LF8/o0;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private final p:LF8/o0;


# direct methods
.method public constructor <init>(LF8/o0;)V
    .locals 1

    .line 1
    const-string v0, "property"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, LF8/K0$d;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LF8/o0$a;->p:LF8/o0;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public bridge synthetic a0()LF8/K0;
    .locals 0

    .line 1
    invoke-virtual {p0}, LF8/o0$a;->g0()LF8/o0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public bridge synthetic b()Lkotlin/reflect/k;
    .locals 0

    .line 1
    invoke-virtual {p0}, LF8/o0$a;->g0()LF8/o0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public g0()LF8/o0;
    .locals 0

    .line 1
    iget-object p0, p0, LF8/o0$a;->p:LF8/o0;

    .line 2
    .line 3
    return-object p0
.end method

.method public h0(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    invoke-virtual {p0}, LF8/o0$a;->g0()LF8/o0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1, p2, p3}, LF8/o0;->s0(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 6
    .line 7
    .line 8
    return-void
.end method

.method public bridge synthetic k(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2, p3}, LF8/o0$a;->h0(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    sget-object p0, Lkotlin/Unit;->a:Lkotlin/Unit;

    .line 5
    .line 6
    return-object p0
.end method
