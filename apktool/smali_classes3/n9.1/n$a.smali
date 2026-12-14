.class public final Ln9/n$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Ln9/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Ln9/n$a$a;
    }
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
    invoke-direct {p0}, Ln9/n$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(LL8/i;)Ljava/lang/String;
    .locals 2

    .line 1
    const-string p0, "classifier"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    instance-of p0, p1, LL8/l0;

    .line 7
    .line 8
    if-eqz p0, :cond_0

    .line 9
    .line 10
    const-string p0, "typealias"

    .line 11
    .line 12
    return-object p0

    .line 13
    :cond_0
    instance-of p0, p1, LL8/e;

    .line 14
    .line 15
    if-eqz p0, :cond_2

    .line 16
    .line 17
    check-cast p1, LL8/e;

    .line 18
    .line 19
    invoke-interface {p1}, LL8/e;->z()Z

    .line 20
    .line 21
    .line 22
    move-result p0

    .line 23
    if-eqz p0, :cond_1

    .line 24
    .line 25
    const-string p0, "companion object"

    .line 26
    .line 27
    return-object p0

    .line 28
    :cond_1
    invoke-interface {p1}, LL8/e;->i()LL8/f;

    .line 29
    .line 30
    .line 31
    move-result-object p0

    .line 32
    sget-object p1, Ln9/n$a$a;->a:[I

    .line 33
    .line 34
    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    .line 35
    .line 36
    .line 37
    move-result p0

    .line 38
    aget p0, p1, p0

    .line 39
    .line 40
    packed-switch p0, :pswitch_data_0

    .line 41
    .line 42
    .line 43
    new-instance p0, Ll8/k;

    .line 44
    .line 45
    invoke-direct {p0}, Ll8/k;-><init>()V

    .line 46
    .line 47
    .line 48
    throw p0

    .line 49
    :pswitch_0
    const-string p0, "enum entry"

    .line 50
    .line 51
    return-object p0

    .line 52
    :pswitch_1
    const-string p0, "annotation class"

    .line 53
    .line 54
    return-object p0

    .line 55
    :pswitch_2
    const-string p0, "object"

    .line 56
    .line 57
    return-object p0

    .line 58
    :pswitch_3
    const-string p0, "enum class"

    .line 59
    .line 60
    return-object p0

    .line 61
    :pswitch_4
    const-string p0, "interface"

    .line 62
    .line 63
    return-object p0

    .line 64
    :pswitch_5
    const-string p0, "class"

    .line 65
    .line 66
    return-object p0

    .line 67
    :cond_2
    new-instance p0, Ljava/lang/AssertionError;

    .line 68
    .line 69
    new-instance v0, Ljava/lang/StringBuilder;

    .line 70
    .line 71
    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 72
    .line 73
    .line 74
    const-string v1, "Unexpected classifier: "

    .line 75
    .line 76
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    .line 80
    .line 81
    .line 82
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 83
    .line 84
    .line 85
    move-result-object p1

    .line 86
    invoke-direct {p0, p1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    .line 87
    .line 88
    .line 89
    throw p0

    .line 90
    nop

    .line 91
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public final b(Lkotlin/jvm/functions/Function1;)Ln9/n;
    .locals 0

    .line 1
    const-string p0, "changeOptions"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, Ln9/z;

    .line 7
    .line 8
    invoke-direct {p0}, Ln9/z;-><init>()V

    .line 9
    .line 10
    .line 11
    invoke-interface {p1, p0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    invoke-virtual {p0}, Ln9/z;->q0()V

    .line 15
    .line 16
    .line 17
    new-instance p1, Ln9/u;

    .line 18
    .line 19
    invoke-direct {p1, p0}, Ln9/u;-><init>(Ln9/z;)V

    .line 20
    .line 21
    .line 22
    return-object p1
.end method
