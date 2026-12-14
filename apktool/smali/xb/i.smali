.class final Lxb/i;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private a:[B

.field private b:[I


# direct methods
.method constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method static a(Lxb/i;I)V
    .locals 6

    .line 1
    const/4 v0, 0x0

    .line 2
    :goto_0
    if-ge v0, p1, :cond_0

    .line 3
    .line 4
    iget-object v1, p0, Lxb/i;->b:[I

    .line 5
    .line 6
    iget-object v2, p0, Lxb/i;->a:[B

    .line 7
    .line 8
    mul-int/lit8 v3, v0, 0x4

    .line 9
    .line 10
    aget-byte v4, v2, v3

    .line 11
    .line 12
    and-int/lit16 v4, v4, 0xff

    .line 13
    .line 14
    add-int/lit8 v5, v3, 0x1

    .line 15
    .line 16
    aget-byte v5, v2, v5

    .line 17
    .line 18
    and-int/lit16 v5, v5, 0xff

    .line 19
    .line 20
    shl-int/lit8 v5, v5, 0x8

    .line 21
    .line 22
    or-int/2addr v4, v5

    .line 23
    add-int/lit8 v5, v3, 0x2

    .line 24
    .line 25
    aget-byte v5, v2, v5

    .line 26
    .line 27
    and-int/lit16 v5, v5, 0xff

    .line 28
    .line 29
    shl-int/lit8 v5, v5, 0x10

    .line 30
    .line 31
    or-int/2addr v4, v5

    .line 32
    add-int/lit8 v3, v3, 0x3

    .line 33
    .line 34
    aget-byte v2, v2, v3

    .line 35
    .line 36
    and-int/lit16 v2, v2, 0xff

    .line 37
    .line 38
    shl-int/lit8 v2, v2, 0x18

    .line 39
    .line 40
    or-int/2addr v2, v4

    .line 41
    aput v2, v1, v0

    .line 42
    .line 43
    add-int/lit8 v0, v0, 0x1

    .line 44
    .line 45
    goto :goto_0

    .line 46
    :cond_0
    return-void
.end method

.method static b(Lxb/i;[B[I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lxb/i;->a:[B

    .line 2
    .line 3
    iput-object p2, p0, Lxb/i;->b:[I

    .line 4
    .line 5
    return-void
.end method
