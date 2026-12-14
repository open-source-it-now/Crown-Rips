.class public final LD9/r;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final a:LD9/r;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LD9/r;

    .line 2
    .line 3
    invoke-direct {v0}, LD9/r;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LD9/r;->a:LD9/r;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public final a(LC9/M0;)Z
    .locals 6

    .line 1
    const-string p0, "type"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, LC9/c;->a:LC9/c;

    .line 7
    .line 8
    sget-object v0, LD9/s;->a:LD9/s;

    .line 9
    .line 10
    const/4 v4, 0x4

    .line 11
    const/4 v5, 0x0

    .line 12
    const/4 v1, 0x0

    .line 13
    const/4 v2, 0x1

    .line 14
    const/4 v3, 0x0

    .line 15
    invoke-static/range {v0 .. v5}, LG9/n;->a(LG9/o;ZZZILjava/lang/Object;)LC9/u0;

    .line 16
    .line 17
    .line 18
    move-result-object v0

    .line 19
    invoke-static {p1}, LC9/L;->c(LC9/S;)LC9/d0;

    .line 20
    .line 21
    .line 22
    move-result-object p1

    .line 23
    sget-object v1, LC9/u0$c$b;->a:LC9/u0$c$b;

    .line 24
    .line 25
    invoke-virtual {p0, v0, p1, v1}, LC9/c;->a(LC9/u0;LG9/j;LC9/u0$c;)Z

    .line 26
    .line 27
    .line 28
    move-result p0

    .line 29
    return p0
.end method
