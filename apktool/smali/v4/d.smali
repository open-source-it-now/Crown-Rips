.class public Lv4/d;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lv4/h;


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
.method public a(Ljava/lang/UnsatisfiedLinkError;[Lcom/facebook/soloader/E;)Z
    .locals 10

    .line 1
    instance-of p0, p1, Lcom/facebook/soloader/C;

    .line 2
    .line 3
    const/4 p1, 0x0

    .line 4
    if-nez p0, :cond_0

    .line 5
    .line 6
    return p1

    .line 7
    :cond_0
    const-string p0, "Checking /data/data missing libraries."

    .line 8
    .line 9
    const-string v0, "SoLoader"

    .line 10
    .line 11
    invoke-static {v0, p0}, Lcom/facebook/soloader/p;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    .line 13
    .line 14
    array-length p0, p2

    .line 15
    move v1, p1

    .line 16
    move v2, v1

    .line 17
    :goto_0
    const/4 v3, 0x1

    .line 18
    if-ge v1, p0, :cond_5

    .line 19
    .line 20
    aget-object v4, p2, v1

    .line 21
    .line 22
    instance-of v5, v4, Lcom/facebook/soloader/G;

    .line 23
    .line 24
    if-nez v5, :cond_1

    .line 25
    .line 26
    goto :goto_2

    .line 27
    :cond_1
    instance-of v5, v4, Lcom/facebook/soloader/c;

    .line 28
    .line 29
    if-eqz v5, :cond_2

    .line 30
    .line 31
    goto :goto_2

    .line 32
    :cond_2
    check-cast v4, Lcom/facebook/soloader/G;

    .line 33
    .line 34
    :try_start_0
    invoke-virtual {v4}, Lcom/facebook/soloader/G;->o()[Lcom/facebook/soloader/G$c;

    .line 35
    .line 36
    .line 37
    move-result-object v5

    .line 38
    array-length v6, v5

    .line 39
    move v7, p1

    .line 40
    :goto_1
    if-ge v7, v6, :cond_4

    .line 41
    .line 42
    aget-object v8, v5, v7

    .line 43
    .line 44
    iget-object v9, v8, Lcom/facebook/soloader/G$c;->a:Ljava/lang/String;

    .line 45
    .line 46
    invoke-virtual {v4, v9}, Lcom/facebook/soloader/f;->f(Ljava/lang/String;)Ljava/io/File;

    .line 47
    .line 48
    .line 49
    move-result-object v9

    .line 50
    if-nez v9, :cond_3

    .line 51
    .line 52
    new-instance v2, Ljava/lang/StringBuilder;

    .line 53
    .line 54
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 55
    .line 56
    .line 57
    const-string v5, "Missing "

    .line 58
    .line 59
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    iget-object v5, v8, Lcom/facebook/soloader/G$c;->a:Ljava/lang/String;

    .line 63
    .line 64
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 65
    .line 66
    .line 67
    const-string v5, " from "

    .line 68
    .line 69
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 70
    .line 71
    .line 72
    invoke-virtual {v4}, Lcom/facebook/soloader/f;->c()Ljava/lang/String;

    .line 73
    .line 74
    .line 75
    move-result-object v5

    .line 76
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 77
    .line 78
    .line 79
    const-string v5, ", will force prepare."

    .line 80
    .line 81
    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 82
    .line 83
    .line 84
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 85
    .line 86
    .line 87
    move-result-object v2

    .line 88
    invoke-static {v0, v2}, Lcom/facebook/soloader/p;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 89
    .line 90
    .line 91
    const/4 v2, 0x2

    .line 92
    invoke-virtual {v4, v2}, Lcom/facebook/soloader/G;->e(I)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    .line 93
    .line 94
    .line 95
    move v2, v3

    .line 96
    goto :goto_2

    .line 97
    :catch_0
    move-exception p0

    .line 98
    goto :goto_3

    .line 99
    :cond_3
    add-int/lit8 v7, v7, 0x1

    .line 100
    .line 101
    goto :goto_1

    .line 102
    :cond_4
    :goto_2
    add-int/lit8 v1, v1, 0x1

    .line 103
    .line 104
    goto :goto_0

    .line 105
    :goto_3
    const-string p2, "Encountered an exception while recovering from /data/data failure "

    .line 106
    .line 107
    invoke-static {v0, p2, p0}, Lcom/facebook/soloader/p;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 108
    .line 109
    .line 110
    return p1

    .line 111
    :cond_5
    if-eqz v2, :cond_6

    .line 112
    .line 113
    const-string p0, "Successfully recovered from /data/data disk failure."

    .line 114
    .line 115
    invoke-static {v0, p0}, Lcom/facebook/soloader/p;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 116
    .line 117
    .line 118
    return v3

    .line 119
    :cond_6
    const-string p0, "No libraries missing from unpacking so paths while recovering /data/data failure"

    .line 120
    .line 121
    invoke-static {v0, p0}, Lcom/facebook/soloader/p;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 122
    .line 123
    .line 124
    return p1
.end method
