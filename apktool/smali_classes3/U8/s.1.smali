.class public final LU8/s;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lo9/j;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method


# virtual methods
.method public a()Lo9/j$a;
    .locals 0

    .line 1
    sget-object p0, Lo9/j$a;->c:Lo9/j$a;

    .line 2
    .line 3
    return-object p0
.end method

.method public b(LL8/a;LL8/a;LL8/e;)Lo9/j$b;
    .locals 0

    .line 1
    const-string p0, "superDescriptor"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "subDescriptor"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    instance-of p0, p2, LL8/Z;

    .line 12
    .line 13
    if-eqz p0, :cond_5

    .line 14
    .line 15
    instance-of p0, p1, LL8/Z;

    .line 16
    .line 17
    if-nez p0, :cond_0

    .line 18
    .line 19
    goto :goto_1

    .line 20
    :cond_0
    check-cast p2, LL8/Z;

    .line 21
    .line 22
    invoke-interface {p2}, LL8/J;->getName()Lk9/f;

    .line 23
    .line 24
    .line 25
    move-result-object p0

    .line 26
    check-cast p1, LL8/Z;

    .line 27
    .line 28
    invoke-interface {p1}, LL8/J;->getName()Lk9/f;

    .line 29
    .line 30
    .line 31
    move-result-object p3

    .line 32
    invoke-static {p0, p3}, Lkotlin/jvm/internal/Intrinsics;->b(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 33
    .line 34
    .line 35
    move-result p0

    .line 36
    if-nez p0, :cond_1

    .line 37
    .line 38
    sget-object p0, Lo9/j$b;->c:Lo9/j$b;

    .line 39
    .line 40
    return-object p0

    .line 41
    :cond_1
    invoke-static {p2}, LY8/d;->a(LL8/Z;)Z

    .line 42
    .line 43
    .line 44
    move-result p0

    .line 45
    if-eqz p0, :cond_2

    .line 46
    .line 47
    invoke-static {p1}, LY8/d;->a(LL8/Z;)Z

    .line 48
    .line 49
    .line 50
    move-result p0

    .line 51
    if-eqz p0, :cond_2

    .line 52
    .line 53
    sget-object p0, Lo9/j$b;->a:Lo9/j$b;

    .line 54
    .line 55
    return-object p0

    .line 56
    :cond_2
    invoke-static {p2}, LY8/d;->a(LL8/Z;)Z

    .line 57
    .line 58
    .line 59
    move-result p0

    .line 60
    if-nez p0, :cond_4

    .line 61
    .line 62
    invoke-static {p1}, LY8/d;->a(LL8/Z;)Z

    .line 63
    .line 64
    .line 65
    move-result p0

    .line 66
    if-eqz p0, :cond_3

    .line 67
    .line 68
    goto :goto_0

    .line 69
    :cond_3
    sget-object p0, Lo9/j$b;->c:Lo9/j$b;

    .line 70
    .line 71
    return-object p0

    .line 72
    :cond_4
    :goto_0
    sget-object p0, Lo9/j$b;->b:Lo9/j$b;

    .line 73
    .line 74
    return-object p0

    .line 75
    :cond_5
    :goto_1
    sget-object p0, Lo9/j$b;->c:Lo9/j$b;

    .line 76
    .line 77
    return-object p0
.end method
