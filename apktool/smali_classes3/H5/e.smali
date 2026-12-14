.class public final LH5/e;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LH5/g;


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
.method public a(Ljava/lang/String;LH5/a;IILjava/util/Map;)LK5/b;
    .locals 6

    .line 1
    sget-object p0, LH5/e$a;->a:[I

    .line 2
    .line 3
    invoke-virtual {p2}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result v0

    .line 7
    aget p0, p0, v0

    .line 8
    .line 9
    packed-switch p0, :pswitch_data_0

    .line 10
    .line 11
    .line 12
    new-instance p0, Ljava/lang/IllegalArgumentException;

    .line 13
    .line 14
    const-string p1, "No encoder available for format "

    .line 15
    .line 16
    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    .line 17
    .line 18
    .line 19
    move-result-object p2

    .line 20
    invoke-virtual {p1, p2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    .line 25
    .line 26
    .line 27
    throw p0

    .line 28
    :pswitch_0
    new-instance p0, LI5/a;

    .line 29
    .line 30
    invoke-direct {p0}, LI5/a;-><init>()V

    .line 31
    .line 32
    .line 33
    :goto_0
    move-object v0, p0

    .line 34
    move-object v1, p1

    .line 35
    move-object v2, p2

    .line 36
    move v3, p3

    .line 37
    move v4, p4

    .line 38
    move-object v5, p5

    .line 39
    goto :goto_1

    .line 40
    :pswitch_1
    new-instance p0, LM5/a;

    .line 41
    .line 42
    invoke-direct {p0}, LM5/a;-><init>()V

    .line 43
    .line 44
    .line 45
    goto :goto_0

    .line 46
    :pswitch_2
    new-instance p0, LO5/b;

    .line 47
    .line 48
    invoke-direct {p0}, LO5/b;-><init>()V

    .line 49
    .line 50
    .line 51
    goto :goto_0

    .line 52
    :pswitch_3
    new-instance p0, LP5/a;

    .line 53
    .line 54
    invoke-direct {p0}, LP5/a;-><init>()V

    .line 55
    .line 56
    .line 57
    goto :goto_0

    .line 58
    :pswitch_4
    new-instance p0, LO5/l;

    .line 59
    .line 60
    invoke-direct {p0}, LO5/l;-><init>()V

    .line 61
    .line 62
    .line 63
    goto :goto_0

    .line 64
    :pswitch_5
    new-instance p0, LO5/d;

    .line 65
    .line 66
    invoke-direct {p0}, LO5/d;-><init>()V

    .line 67
    .line 68
    .line 69
    goto :goto_0

    .line 70
    :pswitch_6
    new-instance p0, LO5/h;

    .line 71
    .line 72
    invoke-direct {p0}, LO5/h;-><init>()V

    .line 73
    .line 74
    .line 75
    goto :goto_0

    .line 76
    :pswitch_7
    new-instance p0, LO5/f;

    .line 77
    .line 78
    invoke-direct {p0}, LO5/f;-><init>()V

    .line 79
    .line 80
    .line 81
    goto :goto_0

    .line 82
    :pswitch_8
    new-instance p0, LR5/a;

    .line 83
    .line 84
    invoke-direct {p0}, LR5/a;-><init>()V

    .line 85
    .line 86
    .line 87
    goto :goto_0

    .line 88
    :pswitch_9
    new-instance p0, LO5/o;

    .line 89
    .line 90
    invoke-direct {p0}, LO5/o;-><init>()V

    .line 91
    .line 92
    .line 93
    goto :goto_0

    .line 94
    :pswitch_a
    new-instance p0, LO5/j;

    .line 95
    .line 96
    invoke-direct {p0}, LO5/j;-><init>()V

    .line 97
    .line 98
    .line 99
    goto :goto_0

    .line 100
    :pswitch_b
    new-instance p0, LO5/s;

    .line 101
    .line 102
    invoke-direct {p0}, LO5/s;-><init>()V

    .line 103
    .line 104
    .line 105
    goto :goto_0

    .line 106
    :pswitch_c
    new-instance p0, LO5/k;

    .line 107
    .line 108
    invoke-direct {p0}, LO5/k;-><init>()V

    .line 109
    .line 110
    .line 111
    goto :goto_0

    .line 112
    :goto_1
    invoke-interface/range {v0 .. v5}, LH5/g;->a(Ljava/lang/String;LH5/a;IILjava/util/Map;)LK5/b;

    .line 113
    .line 114
    .line 115
    move-result-object p0

    .line 116
    return-object p0

    .line 117
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_c
        :pswitch_b
        :pswitch_a
        :pswitch_9
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
