.class final Lfa/s$a;
.super Lfa/L;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lfa/s;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# direct methods
.method constructor <init>(Ljava/lang/Class;I)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lfa/L;-><init>(Ljava/lang/Class;I)V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method c(Lfa/B;)Lfa/y;
    .locals 1

    .line 1
    new-instance p0, Lfa/s;

    .line 2
    .line 3
    sget-object v0, Lfa/l;->b:Lfa/L;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lfa/L;->c(Lfa/B;)Lfa/y;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lfa/l;

    .line 10
    .line 11
    invoke-direct {p0, p1}, Lfa/s;-><init>(Lfa/l;)V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method

.method d(Lfa/n0;)Lfa/y;
    .locals 1

    .line 1
    new-instance p0, Lfa/s;

    .line 2
    .line 3
    sget-object v0, Lfa/l;->b:Lfa/L;

    .line 4
    .line 5
    invoke-virtual {v0, p1}, Lfa/L;->d(Lfa/n0;)Lfa/y;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lfa/l;

    .line 10
    .line 11
    invoke-direct {p0, p1}, Lfa/s;-><init>(Lfa/l;)V

    .line 12
    .line 13
    .line 14
    return-object p0
.end method
