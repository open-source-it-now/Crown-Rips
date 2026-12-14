.class public final LY/d;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LU/i;


# instance fields
.field private final a:LU/i;


# direct methods
.method public constructor <init>(LU/i;)V
    .locals 1

    .line 1
    const-string v0, "delegate"

    .line 2
    .line 3
    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 7
    .line 8
    .line 9
    iput-object p1, p0, LY/d;->a:LU/i;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public a(Lkotlin/jvm/functions/Function2;Lo8/c;)Ljava/lang/Object;
    .locals 2

    .line 1
    iget-object p0, p0, LY/d;->a:LU/i;

    .line 2
    .line 3
    new-instance v0, LY/d$a;

    .line 4
    .line 5
    const/4 v1, 0x0

    .line 6
    invoke-direct {v0, p1, v1}, LY/d$a;-><init>(Lkotlin/jvm/functions/Function2;Lo8/c;)V

    .line 7
    .line 8
    .line 9
    invoke-interface {p0, v0, p2}, LU/i;->a(Lkotlin/jvm/functions/Function2;Lo8/c;)Ljava/lang/Object;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method

.method public getData()LS9/b;
    .locals 0

    .line 1
    iget-object p0, p0, LY/d;->a:LU/i;

    .line 2
    .line 3
    invoke-interface {p0}, LU/i;->getData()LS9/b;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
