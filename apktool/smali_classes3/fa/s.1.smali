.class public final Lfa/s;
.super Lfa/y;


# static fields
.field static final b:Lfa/L;


# instance fields
.field private final a:Lfa/l;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lfa/s$a;

    .line 2
    .line 3
    const-class v1, Lfa/s;

    .line 4
    .line 5
    const/4 v2, 0x7

    .line 6
    invoke-direct {v0, v1, v2}, Lfa/s$a;-><init>(Ljava/lang/Class;I)V

    .line 7
    .line 8
    .line 9
    sput-object v0, Lfa/s;->b:Lfa/L;

    .line 10
    .line 11
    return-void
.end method

.method public constructor <init>(Lfa/l;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lfa/y;-><init>()V

    .line 2
    .line 3
    .line 4
    if-eqz p1, :cond_0

    .line 5
    .line 6
    iput-object p1, p0, Lfa/s;->a:Lfa/l;

    .line 7
    .line 8
    return-void

    .line 9
    :cond_0
    new-instance p0, Ljava/lang/NullPointerException;

    .line 10
    .line 11
    const-string p1, "\'baseGraphicString\' cannot be null"

    .line 12
    .line 13
    invoke-direct {p0, p1}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    throw p0
.end method

.method static w([B)Lfa/s;
    .locals 1

    .line 1
    new-instance v0, Lfa/s;

    .line 2
    .line 3
    invoke-static {p0}, Lfa/l;->w([B)Lfa/l;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    invoke-direct {v0, p0}, Lfa/s;-><init>(Lfa/l;)V

    .line 8
    .line 9
    .line 10
    return-object v0
.end method


# virtual methods
.method public hashCode()I
    .locals 0

    .line 1
    iget-object p0, p0, Lfa/s;->a:Lfa/l;

    .line 2
    .line 3
    invoke-virtual {p0}, Lfa/l;->hashCode()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    not-int p0, p0

    .line 8
    return p0
.end method

.method i(Lfa/y;)Z
    .locals 1

    .line 1
    instance-of v0, p1, Lfa/s;

    .line 2
    .line 3
    if-nez v0, :cond_0

    .line 4
    .line 5
    const/4 p0, 0x0

    .line 6
    return p0

    .line 7
    :cond_0
    check-cast p1, Lfa/s;

    .line 8
    .line 9
    iget-object p0, p0, Lfa/s;->a:Lfa/l;

    .line 10
    .line 11
    iget-object p1, p1, Lfa/s;->a:Lfa/l;

    .line 12
    .line 13
    invoke-virtual {p0, p1}, Lfa/l;->i(Lfa/y;)Z

    .line 14
    .line 15
    .line 16
    move-result p0

    .line 17
    return p0
.end method

.method k(Lfa/w;Z)V
    .locals 1

    .line 1
    const/4 v0, 0x7

    .line 2
    invoke-virtual {p1, p2, v0}, Lfa/w;->s(ZI)V

    .line 3
    .line 4
    .line 5
    iget-object p0, p0, Lfa/s;->a:Lfa/l;

    .line 6
    .line 7
    const/4 p2, 0x0

    .line 8
    invoke-virtual {p0, p1, p2}, Lfa/l;->k(Lfa/w;Z)V

    .line 9
    .line 10
    .line 11
    return-void
.end method

.method l()Z
    .locals 0

    .line 1
    const/4 p0, 0x0

    .line 2
    return p0
.end method

.method q(Z)I
    .locals 0

    .line 1
    iget-object p0, p0, Lfa/s;->a:Lfa/l;

    .line 2
    .line 3
    invoke-virtual {p0, p1}, Lfa/l;->q(Z)I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method

.method t()Lfa/y;
    .locals 2

    .line 1
    iget-object v0, p0, Lfa/s;->a:Lfa/l;

    .line 2
    .line 3
    invoke-virtual {v0}, Lfa/y;->t()Lfa/y;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lfa/l;

    .line 8
    .line 9
    iget-object v1, p0, Lfa/s;->a:Lfa/l;

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    new-instance p0, Lfa/s;

    .line 15
    .line 16
    invoke-direct {p0, v0}, Lfa/s;-><init>(Lfa/l;)V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method

.method u()Lfa/y;
    .locals 2

    .line 1
    iget-object v0, p0, Lfa/s;->a:Lfa/l;

    .line 2
    .line 3
    invoke-virtual {v0}, Lfa/y;->u()Lfa/y;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    check-cast v0, Lfa/l;

    .line 8
    .line 9
    iget-object v1, p0, Lfa/s;->a:Lfa/l;

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    return-object p0

    .line 14
    :cond_0
    new-instance p0, Lfa/s;

    .line 15
    .line 16
    invoke-direct {p0, v0}, Lfa/s;-><init>(Lfa/l;)V

    .line 17
    .line 18
    .line 19
    return-object p0
.end method
