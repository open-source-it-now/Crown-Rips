.class final Lio/sentry/cache/tape/d$c;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Ljava/util/Iterator;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/sentry/cache/tape/d;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x12
    name = "c"
.end annotation


# instance fields
.field a:I

.field private b:J

.field c:I

.field final synthetic d:Lio/sentry/cache/tape/d;


# direct methods
.method constructor <init>(Lio/sentry/cache/tape/d;)V
    .locals 2

    .line 1
    iput-object p1, p0, Lio/sentry/cache/tape/d$c;->d:Lio/sentry/cache/tape/d;

    .line 2
    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    const/4 v0, 0x0

    .line 7
    iput v0, p0, Lio/sentry/cache/tape/d$c;->a:I

    .line 8
    .line 9
    iget-object v0, p1, Lio/sentry/cache/tape/d;->f:Lio/sentry/cache/tape/d$b;

    .line 10
    .line 11
    iget-wide v0, v0, Lio/sentry/cache/tape/d$b;->a:J

    .line 12
    .line 13
    iput-wide v0, p0, Lio/sentry/cache/tape/d$c;->b:J

    .line 14
    .line 15
    iget p1, p1, Lio/sentry/cache/tape/d;->o:I

    .line 16
    .line 17
    iput p1, p0, Lio/sentry/cache/tape/d$c;->c:I

    .line 18
    .line 19
    return-void
.end method

.method private b()V
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/cache/tape/d$c;->d:Lio/sentry/cache/tape/d;

    .line 2
    .line 3
    iget v0, v0, Lio/sentry/cache/tape/d;->o:I

    .line 4
    .line 5
    iget p0, p0, Lio/sentry/cache/tape/d$c;->c:I

    .line 6
    .line 7
    if-ne v0, p0, :cond_0

    .line 8
    .line 9
    return-void

    .line 10
    :cond_0
    new-instance p0, Ljava/util/ConcurrentModificationException;

    .line 11
    .line 12
    invoke-direct {p0}, Ljava/util/ConcurrentModificationException;-><init>()V

    .line 13
    .line 14
    .line 15
    throw p0
.end method


# virtual methods
.method public c()[B
    .locals 10

    .line 1
    iget-object v0, p0, Lio/sentry/cache/tape/d$c;->d:Lio/sentry/cache/tape/d;

    .line 2
    .line 3
    iget-boolean v0, v0, Lio/sentry/cache/tape/d;->r:Z

    .line 4
    .line 5
    if-nez v0, :cond_3

    .line 6
    .line 7
    invoke-direct {p0}, Lio/sentry/cache/tape/d$c;->b()V

    .line 8
    .line 9
    .line 10
    iget-object v0, p0, Lio/sentry/cache/tape/d$c;->d:Lio/sentry/cache/tape/d;

    .line 11
    .line 12
    invoke-virtual {v0}, Lio/sentry/cache/tape/d;->isEmpty()Z

    .line 13
    .line 14
    .line 15
    move-result v0

    .line 16
    if-nez v0, :cond_2

    .line 17
    .line 18
    iget v0, p0, Lio/sentry/cache/tape/d$c;->a:I

    .line 19
    .line 20
    iget-object v1, p0, Lio/sentry/cache/tape/d$c;->d:Lio/sentry/cache/tape/d;

    .line 21
    .line 22
    iget v2, v1, Lio/sentry/cache/tape/d;->e:I

    .line 23
    .line 24
    if-ge v0, v2, :cond_1

    .line 25
    .line 26
    :try_start_0
    iget-wide v2, p0, Lio/sentry/cache/tape/d$c;->b:J

    .line 27
    .line 28
    invoke-virtual {v1, v2, v3}, Lio/sentry/cache/tape/d;->I1(J)Lio/sentry/cache/tape/d$b;

    .line 29
    .line 30
    .line 31
    move-result-object v0

    .line 32
    iget v1, v0, Lio/sentry/cache/tape/d$b;->b:I

    .line 33
    .line 34
    new-array v5, v1, [B

    .line 35
    .line 36
    iget-object v1, p0, Lio/sentry/cache/tape/d$c;->d:Lio/sentry/cache/tape/d;

    .line 37
    .line 38
    iget-wide v2, v0, Lio/sentry/cache/tape/d$b;->a:J

    .line 39
    .line 40
    const-wide/16 v8, 0x4

    .line 41
    .line 42
    add-long/2addr v2, v8

    .line 43
    invoke-virtual {v1, v2, v3}, Lio/sentry/cache/tape/d;->V1(J)J

    .line 44
    .line 45
    .line 46
    move-result-wide v3

    .line 47
    iput-wide v3, p0, Lio/sentry/cache/tape/d$c;->b:J

    .line 48
    .line 49
    iget-object v2, p0, Lio/sentry/cache/tape/d$c;->d:Lio/sentry/cache/tape/d;

    .line 50
    .line 51
    iget v7, v0, Lio/sentry/cache/tape/d$b;->b:I

    .line 52
    .line 53
    const/4 v6, 0x0

    .line 54
    invoke-virtual/range {v2 .. v7}, Lio/sentry/cache/tape/d;->R1(J[BII)Z

    .line 55
    .line 56
    .line 57
    move-result v1

    .line 58
    if-nez v1, :cond_0

    .line 59
    .line 60
    iget-object v0, p0, Lio/sentry/cache/tape/d$c;->d:Lio/sentry/cache/tape/d;

    .line 61
    .line 62
    iget v0, v0, Lio/sentry/cache/tape/d;->e:I

    .line 63
    .line 64
    iput v0, p0, Lio/sentry/cache/tape/d$c;->a:I

    .line 65
    .line 66
    invoke-static {}, Lio/sentry/cache/tape/d;->g()[B

    .line 67
    .line 68
    .line 69
    move-result-object p0

    .line 70
    return-object p0

    .line 71
    :cond_0
    iget-object v1, p0, Lio/sentry/cache/tape/d$c;->d:Lio/sentry/cache/tape/d;

    .line 72
    .line 73
    iget-wide v2, v0, Lio/sentry/cache/tape/d$b;->a:J

    .line 74
    .line 75
    add-long/2addr v2, v8

    .line 76
    iget v0, v0, Lio/sentry/cache/tape/d$b;->b:I

    .line 77
    .line 78
    int-to-long v6, v0

    .line 79
    add-long/2addr v2, v6

    .line 80
    invoke-virtual {v1, v2, v3}, Lio/sentry/cache/tape/d;->V1(J)J

    .line 81
    .line 82
    .line 83
    move-result-wide v0

    .line 84
    iput-wide v0, p0, Lio/sentry/cache/tape/d$c;->b:J

    .line 85
    .line 86
    iget v0, p0, Lio/sentry/cache/tape/d$c;->a:I

    .line 87
    .line 88
    add-int/lit8 v0, v0, 0x1

    .line 89
    .line 90
    iput v0, p0, Lio/sentry/cache/tape/d$c;->a:I
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/OutOfMemoryError; {:try_start_0 .. :try_end_0} :catch_0

    .line 91
    .line 92
    return-object v5

    .line 93
    :catch_0
    :try_start_1
    iget-object v0, p0, Lio/sentry/cache/tape/d$c;->d:Lio/sentry/cache/tape/d;

    .line 94
    .line 95
    invoke-static {v0}, Lio/sentry/cache/tape/d;->i(Lio/sentry/cache/tape/d;)V

    .line 96
    .line 97
    .line 98
    iget-object v0, p0, Lio/sentry/cache/tape/d$c;->d:Lio/sentry/cache/tape/d;

    .line 99
    .line 100
    iget v0, v0, Lio/sentry/cache/tape/d;->e:I

    .line 101
    .line 102
    iput v0, p0, Lio/sentry/cache/tape/d$c;->a:I
    :try_end_1
    .catch Ljava/io/IOException; {:try_start_1 .. :try_end_1} :catch_1

    .line 103
    .line 104
    invoke-static {}, Lio/sentry/cache/tape/d;->g()[B

    .line 105
    .line 106
    .line 107
    move-result-object p0

    .line 108
    return-object p0

    .line 109
    :catch_1
    move-exception v0

    .line 110
    move-object p0, v0

    .line 111
    invoke-static {p0}, Lio/sentry/cache/tape/d;->k1(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 112
    .line 113
    .line 114
    move-result-object p0

    .line 115
    check-cast p0, Ljava/lang/Error;

    .line 116
    .line 117
    throw p0

    .line 118
    :catch_2
    move-exception v0

    .line 119
    move-object p0, v0

    .line 120
    invoke-static {p0}, Lio/sentry/cache/tape/d;->k1(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 121
    .line 122
    .line 123
    move-result-object p0

    .line 124
    check-cast p0, Ljava/lang/Error;

    .line 125
    .line 126
    throw p0

    .line 127
    :cond_1
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 128
    .line 129
    invoke-direct {p0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 130
    .line 131
    .line 132
    throw p0

    .line 133
    :cond_2
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 134
    .line 135
    invoke-direct {p0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 136
    .line 137
    .line 138
    throw p0

    .line 139
    :cond_3
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 140
    .line 141
    const-string v0, "closed"

    .line 142
    .line 143
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 144
    .line 145
    .line 146
    throw p0
.end method

.method public hasNext()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lio/sentry/cache/tape/d$c;->d:Lio/sentry/cache/tape/d;

    .line 2
    .line 3
    iget-boolean v0, v0, Lio/sentry/cache/tape/d;->r:Z

    .line 4
    .line 5
    if-nez v0, :cond_1

    .line 6
    .line 7
    invoke-direct {p0}, Lio/sentry/cache/tape/d$c;->b()V

    .line 8
    .line 9
    .line 10
    iget v0, p0, Lio/sentry/cache/tape/d$c;->a:I

    .line 11
    .line 12
    iget-object p0, p0, Lio/sentry/cache/tape/d$c;->d:Lio/sentry/cache/tape/d;

    .line 13
    .line 14
    iget p0, p0, Lio/sentry/cache/tape/d;->e:I

    .line 15
    .line 16
    if-eq v0, p0, :cond_0

    .line 17
    .line 18
    const/4 p0, 0x1

    .line 19
    return p0

    .line 20
    :cond_0
    const/4 p0, 0x0

    .line 21
    return p0

    .line 22
    :cond_1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 23
    .line 24
    const-string v0, "closed"

    .line 25
    .line 26
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 27
    .line 28
    .line 29
    throw p0
.end method

.method public bridge synthetic next()Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Lio/sentry/cache/tape/d$c;->c()[B

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public remove()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lio/sentry/cache/tape/d$c;->b()V

    .line 2
    .line 3
    .line 4
    iget-object v0, p0, Lio/sentry/cache/tape/d$c;->d:Lio/sentry/cache/tape/d;

    .line 5
    .line 6
    invoke-virtual {v0}, Lio/sentry/cache/tape/d;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result v0

    .line 10
    if-nez v0, :cond_1

    .line 11
    .line 12
    iget v0, p0, Lio/sentry/cache/tape/d$c;->a:I

    .line 13
    .line 14
    const/4 v1, 0x1

    .line 15
    if-ne v0, v1, :cond_0

    .line 16
    .line 17
    :try_start_0
    iget-object v0, p0, Lio/sentry/cache/tape/d$c;->d:Lio/sentry/cache/tape/d;

    .line 18
    .line 19
    invoke-virtual {v0}, Lio/sentry/cache/tape/d;->N1()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 20
    .line 21
    .line 22
    iget-object v0, p0, Lio/sentry/cache/tape/d$c;->d:Lio/sentry/cache/tape/d;

    .line 23
    .line 24
    iget v0, v0, Lio/sentry/cache/tape/d;->o:I

    .line 25
    .line 26
    iput v0, p0, Lio/sentry/cache/tape/d$c;->c:I

    .line 27
    .line 28
    iget v0, p0, Lio/sentry/cache/tape/d$c;->a:I

    .line 29
    .line 30
    sub-int/2addr v0, v1

    .line 31
    iput v0, p0, Lio/sentry/cache/tape/d$c;->a:I

    .line 32
    .line 33
    return-void

    .line 34
    :catch_0
    move-exception p0

    .line 35
    invoke-static {p0}, Lio/sentry/cache/tape/d;->k1(Ljava/lang/Throwable;)Ljava/lang/Throwable;

    .line 36
    .line 37
    .line 38
    move-result-object p0

    .line 39
    check-cast p0, Ljava/lang/Error;

    .line 40
    .line 41
    throw p0

    .line 42
    :cond_0
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 43
    .line 44
    const-string v0, "Removal is only permitted from the head."

    .line 45
    .line 46
    invoke-direct {p0, v0}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    .line 47
    .line 48
    .line 49
    throw p0

    .line 50
    :cond_1
    new-instance p0, Ljava/util/NoSuchElementException;

    .line 51
    .line 52
    invoke-direct {p0}, Ljava/util/NoSuchElementException;-><init>()V

    .line 53
    .line 54
    .line 55
    throw p0
.end method
