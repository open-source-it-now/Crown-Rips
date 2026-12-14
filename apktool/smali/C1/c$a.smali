.class LC1/c$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LC1/i;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LC1/c;->get()LC1/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:LC1/c;


# direct methods
.method constructor <init>(LC1/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, LC1/c$a;->a:LC1/c;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    return-void
.end method


# virtual methods
.method public a(LC1/f$a;LC1/f$a;)I
    .locals 2

    .line 1
    invoke-interface {p1}, LC1/f$a;->d()J

    .line 2
    .line 3
    .line 4
    move-result-wide p0

    .line 5
    invoke-interface {p2}, LC1/f$a;->d()J

    .line 6
    .line 7
    .line 8
    move-result-wide v0

    .line 9
    cmp-long p2, p0, v0

    .line 10
    .line 11
    if-gez p2, :cond_0

    .line 12
    .line 13
    const/4 p0, -0x1

    .line 14
    return p0

    .line 15
    :cond_0
    cmp-long p0, v0, p0

    .line 16
    .line 17
    if-nez p0, :cond_1

    .line 18
    .line 19
    const/4 p0, 0x0

    .line 20
    return p0

    .line 21
    :cond_1
    const/4 p0, 0x1

    .line 22
    return p0
.end method

.method public bridge synthetic compare(Ljava/lang/Object;Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, LC1/f$a;

    .line 2
    .line 3
    check-cast p2, LC1/f$a;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, LC1/c$a;->a(LC1/f$a;LC1/f$a;)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    return p0
.end method
