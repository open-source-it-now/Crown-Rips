.class LN0/f$a;
.super Lq0/i;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LN0/f;-><init>(Lq0/q;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic d:LN0/f;


# direct methods
.method constructor <init>(LN0/f;Lq0/q;)V
    .locals 0

    .line 1
    iput-object p1, p0, LN0/f$a;->d:LN0/f;

    .line 2
    .line 3
    invoke-direct {p0, p2}, Lq0/i;-><init>(Lq0/q;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public e()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)"

    .line 2
    .line 3
    return-object p0
.end method

.method public bridge synthetic i(Lu0/k;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, LN0/d;

    .line 2
    .line 3
    invoke-virtual {p0, p1, p2}, LN0/f$a;->l(Lu0/k;LN0/d;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method

.method public l(Lu0/k;LN0/d;)V
    .locals 2

    .line 1
    iget-object p0, p2, LN0/d;->a:Ljava/lang/String;

    .line 2
    .line 3
    const/4 v0, 0x1

    .line 4
    if-nez p0, :cond_0

    .line 5
    .line 6
    invoke-interface {p1, v0}, Lu0/i;->c1(I)V

    .line 7
    .line 8
    .line 9
    goto :goto_0

    .line 10
    :cond_0
    invoke-interface {p1, v0, p0}, Lu0/i;->M(ILjava/lang/String;)V

    .line 11
    .line 12
    .line 13
    :goto_0
    iget-object p0, p2, LN0/d;->b:Ljava/lang/Long;

    .line 14
    .line 15
    const/4 p2, 0x2

    .line 16
    if-nez p0, :cond_1

    .line 17
    .line 18
    invoke-interface {p1, p2}, Lu0/i;->c1(I)V

    .line 19
    .line 20
    .line 21
    return-void

    .line 22
    :cond_1
    invoke-virtual {p0}, Ljava/lang/Long;->longValue()J

    .line 23
    .line 24
    .line 25
    move-result-wide v0

    .line 26
    invoke-interface {p1, p2, v0, v1}, Lu0/i;->q0(IJ)V

    .line 27
    .line 28
    .line 29
    return-void
.end method
