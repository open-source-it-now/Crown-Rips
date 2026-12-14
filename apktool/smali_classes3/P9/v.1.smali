.class final LP9/v;
.super LP9/G0;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LP9/u;


# instance fields
.field public final e:LP9/w;


# direct methods
.method public constructor <init>(LP9/w;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LP9/G0;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, LP9/v;->e:LP9/w;

    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public c(Ljava/lang/Throwable;)Z
    .locals 0

    .line 1
    invoke-virtual {p0}, LP9/G0;->u()LP9/H0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    invoke-virtual {p0, p1}, LP9/H0;->I(Ljava/lang/Throwable;)Z

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method

.method public getParent()LP9/B0;
    .locals 0

    .line 1
    invoke-virtual {p0}, LP9/G0;->u()LP9/H0;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public v()Z
    .locals 0

    .line 1
    const/4 p0, 0x1

    .line 2
    return p0
.end method

.method public w(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iget-object p1, p0, LP9/v;->e:LP9/w;

    .line 2
    .line 3
    invoke-virtual {p0}, LP9/G0;->u()LP9/H0;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-interface {p1, p0}, LP9/w;->g(LP9/Q0;)V

    .line 8
    .line 9
    .line 10
    return-void
.end method
