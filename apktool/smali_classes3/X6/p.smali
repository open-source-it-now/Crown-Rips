.class public final LX6/p;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LX6/c;


# instance fields
.field private final a:LX6/a;


# direct methods
.method public constructor <init>(LX6/a;)V
    .locals 1

    .line 1
    const-string v0, "activityResultsManager"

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
    iput-object p1, p0, LX6/p;->a:LX6/a;

    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public c(LX6/d;LX6/e;Lo8/c;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, LX6/p;->a:LX6/a;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2, p3}, LX6/a;->c(LX6/d;LX6/e;Lo8/c;)Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
