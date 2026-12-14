.class public Lpa/b;
.super Lla/o;

# interfaces
.implements Lpa/a;


# instance fields
.field private final b:Lla/a;

.field private final c:I

.field private d:[B

.field private e:[B

.field private f:[B

.field private g:I


# direct methods
.method public constructor <init>(Lla/a;)V
    .locals 1

    .line 1
    invoke-direct {p0, p1}, Lla/o;-><init>(Lla/a;)V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lpa/b;->b:Lla/a;

    .line 5
    .line 6
    invoke-interface {p1}, Lla/a;->a()I

    .line 7
    .line 8
    .line 9
    move-result p1

    .line 10
    iput p1, p0, Lpa/b;->c:I

    .line 11
    .line 12
    new-array v0, p1, [B

    .line 13
    .line 14
    iput-object v0, p0, Lpa/b;->d:[B

    .line 15
    .line 16
    new-array v0, p1, [B

    .line 17
    .line 18
    iput-object v0, p0, Lpa/b;->e:[B

    .line 19
    .line 20
    new-array p1, p1, [B

    .line 21
    .line 22
    iput-object p1, p0, Lpa/b;->f:[B

    .line 23
    .line 24
    const/4 p1, 0x0

    .line 25
    iput p1, p0, Lpa/b;->g:I

    .line 26
    .line 27
    return-void
.end method

.method public static b(Lla/a;)Lpa/a;
    .locals 1

    .line 1
    new-instance v0, Lpa/b;

    .line 2
    .line 3
    invoke-direct {v0, p0}, Lpa/b;-><init>(Lla/a;)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method


# virtual methods
.method public a()I
    .locals 0

    .line 1
    iget-object p0, p0, Lpa/b;->b:Lla/a;

    .line 2
    .line 3
    invoke-interface {p0}, Lla/a;->a()I

    .line 4
    .line 5
    .line 6
    move-result p0

    .line 7
    return p0
.end method
