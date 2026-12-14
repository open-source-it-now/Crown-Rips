.class public abstract LA4/m$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LA4/m;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x409
    name = "a"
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


# virtual methods
.method public abstract a()LA4/m;
.end method

.method public abstract b(LA4/k;)LA4/m$a;
.end method

.method public abstract c(Ljava/util/List;)LA4/m$a;
.end method

.method abstract d(Ljava/lang/Integer;)LA4/m$a;
.end method

.method abstract e(Ljava/lang/String;)LA4/m$a;
.end method

.method public abstract f(LA4/p;)LA4/m$a;
.end method

.method public abstract g(J)LA4/m$a;
.end method

.method public abstract h(J)LA4/m$a;
.end method

.method public i(I)LA4/m$a;
    .locals 0

    .line 1
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    invoke-virtual {p0, p1}, LA4/m$a;->d(Ljava/lang/Integer;)LA4/m$a;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    return-object p0
.end method

.method public j(Ljava/lang/String;)LA4/m$a;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, LA4/m$a;->e(Ljava/lang/String;)LA4/m$a;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method
