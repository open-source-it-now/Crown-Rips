.class public final Lio/sentry/h4;
.super Lio/sentry/W3;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private g:Z

.field private h:Z

.field private i:Ljava/lang/Long;

.field private j:Ljava/lang/Long;

.field private k:Lio/sentry/g4;

.field private l:Lio/sentry/i0;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lio/sentry/W3;-><init>()V

    .line 2
    .line 3
    .line 4
    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lio/sentry/h4;->g:Z

    .line 6
    .line 7
    iput-boolean v0, p0, Lio/sentry/h4;->h:Z

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iput-object v0, p0, Lio/sentry/h4;->i:Ljava/lang/Long;

    .line 11
    .line 12
    iput-object v0, p0, Lio/sentry/h4;->j:Ljava/lang/Long;

    .line 13
    .line 14
    iput-object v0, p0, Lio/sentry/h4;->k:Lio/sentry/g4;

    .line 15
    .line 16
    iput-object v0, p0, Lio/sentry/h4;->l:Lio/sentry/i0;

    .line 17
    .line 18
    return-void
.end method


# virtual methods
.method public j()Lio/sentry/j;
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return-object p0
.end method

.method public k()Ljava/lang/Long;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/h4;->j:Ljava/lang/Long;

    .line 2
    .line 3
    return-object p0
.end method

.method public l()Ljava/lang/Long;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/h4;->i:Ljava/lang/Long;

    .line 2
    .line 3
    return-object p0
.end method

.method public m()Lio/sentry/i0;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/h4;->l:Lio/sentry/i0;

    .line 2
    .line 3
    return-object p0
.end method

.method public n()Lio/sentry/g4;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/h4;->k:Lio/sentry/g4;

    .line 2
    .line 3
    return-object p0
.end method

.method public o()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lio/sentry/h4;->g:Z

    .line 2
    .line 3
    return p0
.end method

.method public p()Z
    .locals 1

    .line 1
    sget-object v0, Lio/sentry/F1;->ON:Lio/sentry/F1;

    .line 2
    .line 3
    invoke-virtual {p0}, Lio/sentry/W3;->b()Lio/sentry/F1;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    if-ne v0, p0, :cond_0

    .line 8
    .line 9
    const/4 p0, 0x1

    .line 10
    return p0

    .line 11
    :cond_0
    const/4 p0, 0x0

    .line 12
    return p0
.end method

.method public q()Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lio/sentry/h4;->h:Z

    .line 2
    .line 3
    return p0
.end method

.method public r(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lio/sentry/h4;->g:Z

    .line 2
    .line 3
    return-void
.end method

.method public s(Ljava/lang/Long;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lio/sentry/h4;->j:Ljava/lang/Long;

    .line 2
    .line 3
    return-void
.end method

.method public t(Ljava/lang/Long;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lio/sentry/h4;->i:Ljava/lang/Long;

    .line 2
    .line 3
    return-void
.end method

.method public u(Lio/sentry/g4;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lio/sentry/h4;->k:Lio/sentry/g4;

    .line 2
    .line 3
    return-void
.end method

.method public v(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lio/sentry/h4;->h:Z

    .line 2
    .line 3
    return-void
.end method
