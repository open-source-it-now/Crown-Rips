.class public final LJ6/b$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ6/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/jvm/internal/DefaultConstructorMarker;)V
    .locals 0

    .line 1
    invoke-direct {p0}, LJ6/b$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/UUID;)D
    .locals 2

    .line 1
    const-string p0, "uuid"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-virtual {p1}, Ljava/util/UUID;->getMostSignificantBits()J

    .line 7
    .line 8
    .line 9
    move-result-wide v0

    .line 10
    invoke-virtual {p1}, Ljava/util/UUID;->getLeastSignificantBits()J

    .line 11
    .line 12
    .line 13
    move-result-wide p0

    .line 14
    xor-long/2addr p0, v0

    .line 15
    invoke-static {p0, p1}, Ll8/v;->b(J)J

    .line 16
    .line 17
    .line 18
    move-result-wide p0

    .line 19
    const/16 v0, 0x1e

    .line 20
    .line 21
    ushr-long v0, p0, v0

    .line 22
    .line 23
    invoke-static {v0, v1}, Ll8/v;->b(J)J

    .line 24
    .line 25
    .line 26
    move-result-wide v0

    .line 27
    xor-long/2addr p0, v0

    .line 28
    invoke-static {p0, p1}, Ll8/v;->b(J)J

    .line 29
    .line 30
    .line 31
    move-result-wide p0

    .line 32
    const-wide v0, -0x40a7b892e31b1a47L    # -0.0014818730883930777

    .line 33
    .line 34
    .line 35
    .line 36
    .line 37
    mul-long/2addr p0, v0

    .line 38
    invoke-static {p0, p1}, Ll8/v;->b(J)J

    .line 39
    .line 40
    .line 41
    move-result-wide p0

    .line 42
    const/16 v0, 0x1b

    .line 43
    .line 44
    ushr-long v0, p0, v0

    .line 45
    .line 46
    invoke-static {v0, v1}, Ll8/v;->b(J)J

    .line 47
    .line 48
    .line 49
    move-result-wide v0

    .line 50
    xor-long/2addr p0, v0

    .line 51
    invoke-static {p0, p1}, Ll8/v;->b(J)J

    .line 52
    .line 53
    .line 54
    move-result-wide p0

    .line 55
    const-wide v0, -0x6b2fb644ecceee15L    # -1.981759996145912E-208

    .line 56
    .line 57
    .line 58
    .line 59
    .line 60
    mul-long/2addr p0, v0

    .line 61
    invoke-static {p0, p1}, Ll8/v;->b(J)J

    .line 62
    .line 63
    .line 64
    move-result-wide p0

    .line 65
    const/16 v0, 0x1f

    .line 66
    .line 67
    ushr-long v0, p0, v0

    .line 68
    .line 69
    invoke-static {v0, v1}, Ll8/v;->b(J)J

    .line 70
    .line 71
    .line 72
    move-result-wide v0

    .line 73
    xor-long/2addr p0, v0

    .line 74
    invoke-static {p0, p1}, Ll8/v;->b(J)J

    .line 75
    .line 76
    .line 77
    move-result-wide p0

    .line 78
    const/16 v0, 0xb

    .line 79
    .line 80
    ushr-long/2addr p0, v0

    .line 81
    invoke-static {p0, p1}, Ll8/v;->b(J)J

    .line 82
    .line 83
    .line 84
    move-result-wide p0

    .line 85
    invoke-static {p0, p1}, Ll8/A;->c(J)D

    .line 86
    .line 87
    .line 88
    move-result-wide p0

    .line 89
    const-wide/high16 v0, 0x4340000000000000L    # 9.007199254740992E15

    .line 90
    .line 91
    div-double/2addr p0, v0

    .line 92
    return-wide p0
.end method
