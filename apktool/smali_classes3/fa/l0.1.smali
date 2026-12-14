.class public Lfa/l0;
.super Lfa/p;


# static fields
.field public static final b:Lfa/l0;

.field private static final c:[B


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lfa/l0;

    .line 2
    .line 3
    invoke-direct {v0}, Lfa/l0;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lfa/l0;->b:Lfa/l0;

    .line 7
    .line 8
    const/4 v0, 0x0

    .line 9
    new-array v0, v0, [B

    .line 10
    .line 11
    sput-object v0, Lfa/l0;->c:[B

    .line 12
    .line 13
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lfa/p;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method k(Lfa/w;Z)V
    .locals 1

    .line 1
    const/4 p0, 0x5

    .line 2
    sget-object v0, Lfa/l0;->c:[B

    .line 3
    .line 4
    invoke-virtual {p1, p2, p0, v0}, Lfa/w;->o(ZI[B)V

    .line 5
    .line 6
    .line 7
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
    const/4 p0, 0x0

    .line 2
    invoke-static {p1, p0}, Lfa/w;->g(ZI)I

    .line 3
    .line 4
    .line 5
    move-result p0

    .line 6
    return p0
.end method
