.class public LX5/e;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:I

.field private final b:LX5/g;


# direct methods
.method public constructor <init>(ILX5/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput p1, p0, LX5/e;->a:I

    .line 5
    .line 6
    iput-object p2, p0, LX5/e;->b:LX5/g;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public a(La6/a;Z)Lcom/optimove/android/optistream/OptistreamEvent;
    .locals 8

    .line 1
    :try_start_0
    new-instance v0, Ljava/text/SimpleDateFormat;

    .line 2
    .line 3
    const-string v1, "yyyy-MM-dd\'T\'HH:mm:ssXXX"

    .line 4
    .line 5
    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 6
    .line 7
    invoke-direct {v0, v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    .line 9
    .line 10
    goto :goto_0

    .line 11
    :catchall_0
    new-instance v0, Ljava/text/SimpleDateFormat;

    .line 12
    .line 13
    const-string v1, "yyyy-MM-dd\'T\'HH:mm:ss.SSSZZZZZ"

    .line 14
    .line 15
    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    .line 16
    .line 17
    invoke-direct {v0, v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 18
    .line 19
    .line 20
    :goto_0
    const-string v1, "GMT"

    .line 21
    .line 22
    invoke-static {v1}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    .line 23
    .line 24
    .line 25
    move-result-object v1

    .line 26
    invoke-virtual {v0, v1}, Ljava/text/DateFormat;->setTimeZone(Ljava/util/TimeZone;)V

    .line 27
    .line 28
    .line 29
    invoke-static {}, Lcom/optimove/android/optistream/OptistreamEvent;->a()Lcom/optimove/android/optistream/OptistreamEvent$i;

    .line 30
    .line 31
    .line 32
    move-result-object v1

    .line 33
    iget v2, p0, LX5/e;->a:I

    .line 34
    .line 35
    invoke-interface {v1, v2}, Lcom/optimove/android/optistream/OptistreamEvent$i;->b(I)Lcom/optimove/android/optistream/OptistreamEvent$d;

    .line 36
    .line 37
    .line 38
    move-result-object v1

    .line 39
    const-string v2, "track"

    .line 40
    .line 41
    invoke-interface {v1, v2}, Lcom/optimove/android/optistream/OptistreamEvent$d;->a(Ljava/lang/String;)Lcom/optimove/android/optistream/OptistreamEvent$g;

    .line 42
    .line 43
    .line 44
    move-result-object v1

    .line 45
    invoke-virtual {p1}, La6/a;->a()Ljava/lang/String;

    .line 46
    .line 47
    .line 48
    move-result-object v2

    .line 49
    invoke-interface {v1, v2}, Lcom/optimove/android/optistream/OptistreamEvent$g;->g(Ljava/lang/String;)Lcom/optimove/android/optistream/OptistreamEvent$h;

    .line 50
    .line 51
    .line 52
    move-result-object v1

    .line 53
    const-string v2, "sdk"

    .line 54
    .line 55
    invoke-interface {v1, v2}, Lcom/optimove/android/optistream/OptistreamEvent$h;->i(Ljava/lang/String;)Lcom/optimove/android/optistream/OptistreamEvent$k;

    .line 56
    .line 57
    .line 58
    move-result-object v1

    .line 59
    iget-object v2, p0, LX5/e;->b:LX5/g;

    .line 60
    .line 61
    invoke-virtual {v2}, LX5/g;->e()Ljava/lang/String;

    .line 62
    .line 63
    .line 64
    move-result-object v2

    .line 65
    invoke-interface {v1, v2}, Lcom/optimove/android/optistream/OptistreamEvent$k;->f(Ljava/lang/String;)Lcom/optimove/android/optistream/OptistreamEvent$l;

    .line 66
    .line 67
    .line 68
    move-result-object v1

    .line 69
    iget-object v2, p0, LX5/e;->b:LX5/g;

    .line 70
    .line 71
    invoke-virtual {v2}, LX5/g;->f()Ljava/lang/String;

    .line 72
    .line 73
    .line 74
    move-result-object v2

    .line 75
    invoke-interface {v1, v2}, Lcom/optimove/android/optistream/OptistreamEvent$l;->e(Ljava/lang/String;)Lcom/optimove/android/optistream/OptistreamEvent$j;

    .line 76
    .line 77
    .line 78
    move-result-object v1

    .line 79
    new-instance v2, Ljava/util/Date;

    .line 80
    .line 81
    invoke-virtual {p1}, La6/a;->d()J

    .line 82
    .line 83
    .line 84
    move-result-wide v3

    .line 85
    invoke-direct {v2, v3, v4}, Ljava/util/Date;-><init>(J)V

    .line 86
    .line 87
    .line 88
    invoke-virtual {v0, v2}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    .line 89
    .line 90
    .line 91
    move-result-object v0

    .line 92
    invoke-interface {v1, v0}, Lcom/optimove/android/optistream/OptistreamEvent$j;->c(Ljava/lang/String;)Lcom/optimove/android/optistream/OptistreamEvent$e;

    .line 93
    .line 94
    .line 95
    move-result-object v0

    .line 96
    invoke-virtual {p1}, La6/a;->b()Ljava/util/Map;

    .line 97
    .line 98
    .line 99
    move-result-object v1

    .line 100
    invoke-interface {v0, v1}, Lcom/optimove/android/optistream/OptistreamEvent$e;->h(Ljava/util/Map;)Lcom/optimove/android/optistream/OptistreamEvent$f;

    .line 101
    .line 102
    .line 103
    move-result-object v0

    .line 104
    new-instance v1, Lcom/optimove/android/optistream/OptistreamEvent$m;

    .line 105
    .line 106
    iget-object p0, p0, LX5/e;->b:LX5/g;

    .line 107
    .line 108
    invoke-virtual {p0}, LX5/g;->b()J

    .line 109
    .line 110
    .line 111
    move-result-wide v3

    .line 112
    const-string v6, "7.14.0"

    .line 113
    .line 114
    invoke-virtual {p1}, La6/a;->c()Ljava/lang/String;

    .line 115
    .line 116
    .line 117
    move-result-object v7

    .line 118
    const-string v5, "Android"

    .line 119
    .line 120
    move v2, p2

    .line 121
    invoke-direct/range {v1 .. v7}, Lcom/optimove/android/optistream/OptistreamEvent$m;-><init>(ZJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    invoke-interface {v0, v1}, Lcom/optimove/android/optistream/OptistreamEvent$f;->d(Lcom/optimove/android/optistream/OptistreamEvent$m;)Lcom/optimove/android/optistream/OptistreamEvent$c;

    .line 125
    .line 126
    .line 127
    move-result-object p0

    .line 128
    invoke-interface {p0}, Lcom/optimove/android/optistream/OptistreamEvent$c;->build()Lcom/optimove/android/optistream/OptistreamEvent;

    .line 129
    .line 130
    .line 131
    move-result-object p0

    .line 132
    return-object p0
.end method
