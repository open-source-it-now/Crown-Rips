.class public final LJ8/c$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LJ8/c;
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
    invoke-direct {p0}, LJ8/c$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(LJ8/f;)LJ8/c;
    .locals 0

    .line 1
    const-string p0, "functionTypeKind"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, LJ8/f$a;->f:LJ8/f$a;

    .line 7
    .line 8
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 9
    .line 10
    .line 11
    move-result p0

    .line 12
    if-eqz p0, :cond_0

    .line 13
    .line 14
    sget-object p0, LJ8/c;->b:LJ8/c;

    .line 15
    .line 16
    return-object p0

    .line 17
    :cond_0
    sget-object p0, LJ8/f$d;->f:LJ8/f$d;

    .line 18
    .line 19
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-eqz p0, :cond_1

    .line 24
    .line 25
    sget-object p0, LJ8/c;->c:LJ8/c;

    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_1
    sget-object p0, LJ8/f$b;->f:LJ8/f$b;

    .line 29
    .line 30
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 31
    .line 32
    .line 33
    move-result p0

    .line 34
    if-eqz p0, :cond_2

    .line 35
    .line 36
    sget-object p0, LJ8/c;->d:LJ8/c;

    .line 37
    .line 38
    return-object p0

    .line 39
    :cond_2
    sget-object p0, LJ8/f$c;->f:LJ8/f$c;

    .line 40
    .line 41
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    if-eqz p0, :cond_3

    .line 46
    .line 47
    sget-object p0, LJ8/c;->e:LJ8/c;

    .line 48
    .line 49
    return-object p0

    .line 50
    :cond_3
    sget-object p0, LJ8/c;->f:LJ8/c;

    .line 51
    .line 52
    return-object p0
.end method
