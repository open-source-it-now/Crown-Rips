.class public final Lio/sentry/android/core/internal/tombstone/l;
.super Lcom/google/protobuf/p;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lcom/google/protobuf/E;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lio/sentry/android/core/internal/tombstone/l$a;
    }
.end annotation


# static fields
.field private static final r:Lio/sentry/android/core/internal/tombstone/l;

.field private static volatile s:Lcom/google/protobuf/L;


# instance fields
.field private e:I

.field private f:Ljava/lang/String;

.field private i:Lcom/google/protobuf/q$b;

.field private n:Lcom/google/protobuf/q$b;

.field private o:Lcom/google/protobuf/q$b;

.field private p:Lcom/google/protobuf/q$b;

.field private q:Lcom/google/protobuf/q$b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lio/sentry/android/core/internal/tombstone/l;

    .line 2
    .line 3
    invoke-direct {v0}, Lio/sentry/android/core/internal/tombstone/l;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lio/sentry/android/core/internal/tombstone/l;->r:Lio/sentry/android/core/internal/tombstone/l;

    .line 7
    .line 8
    const-class v1, Lio/sentry/android/core/internal/tombstone/l;

    .line 9
    .line 10
    invoke-static {v1, v0}, Lcom/google/protobuf/p;->C(Ljava/lang/Class;Lcom/google/protobuf/p;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/google/protobuf/p;-><init>()V

    .line 2
    .line 3
    .line 4
    const-string v0, ""

    .line 5
    .line 6
    iput-object v0, p0, Lio/sentry/android/core/internal/tombstone/l;->f:Ljava/lang/String;

    .line 7
    .line 8
    invoke-static {}, Lcom/google/protobuf/p;->m()Lcom/google/protobuf/q$b;

    .line 9
    .line 10
    .line 11
    move-result-object v0

    .line 12
    iput-object v0, p0, Lio/sentry/android/core/internal/tombstone/l;->i:Lcom/google/protobuf/q$b;

    .line 13
    .line 14
    invoke-static {}, Lcom/google/protobuf/p;->m()Lcom/google/protobuf/q$b;

    .line 15
    .line 16
    .line 17
    move-result-object v0

    .line 18
    iput-object v0, p0, Lio/sentry/android/core/internal/tombstone/l;->n:Lcom/google/protobuf/q$b;

    .line 19
    .line 20
    invoke-static {}, Lcom/google/protobuf/p;->m()Lcom/google/protobuf/q$b;

    .line 21
    .line 22
    .line 23
    move-result-object v0

    .line 24
    iput-object v0, p0, Lio/sentry/android/core/internal/tombstone/l;->o:Lcom/google/protobuf/q$b;

    .line 25
    .line 26
    invoke-static {}, Lcom/google/protobuf/p;->m()Lcom/google/protobuf/q$b;

    .line 27
    .line 28
    .line 29
    move-result-object v0

    .line 30
    iput-object v0, p0, Lio/sentry/android/core/internal/tombstone/l;->p:Lcom/google/protobuf/q$b;

    .line 31
    .line 32
    invoke-static {}, Lcom/google/protobuf/p;->m()Lcom/google/protobuf/q$b;

    .line 33
    .line 34
    .line 35
    move-result-object v0

    .line 36
    iput-object v0, p0, Lio/sentry/android/core/internal/tombstone/l;->q:Lcom/google/protobuf/q$b;

    .line 37
    .line 38
    return-void
.end method

.method static synthetic F()Lio/sentry/android/core/internal/tombstone/l;
    .locals 1

    .line 1
    sget-object v0, Lio/sentry/android/core/internal/tombstone/l;->r:Lio/sentry/android/core/internal/tombstone/l;

    .line 2
    .line 3
    return-object v0
.end method

.method public static H()Lio/sentry/android/core/internal/tombstone/l;
    .locals 1

    .line 1
    sget-object v0, Lio/sentry/android/core/internal/tombstone/l;->r:Lio/sentry/android/core/internal/tombstone/l;

    .line 2
    .line 3
    return-object v0
.end method


# virtual methods
.method public G()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/android/core/internal/tombstone/l;->p:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method public I()I
    .locals 0

    .line 1
    iget p0, p0, Lio/sentry/android/core/internal/tombstone/l;->e:I

    .line 2
    .line 3
    return p0
.end method

.method public J()Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/android/core/internal/tombstone/l;->f:Ljava/lang/String;

    .line 2
    .line 3
    return-object p0
.end method

.method public K()Ljava/util/List;
    .locals 0

    .line 1
    iget-object p0, p0, Lio/sentry/android/core/internal/tombstone/l;->i:Lcom/google/protobuf/q$b;

    .line 2
    .line 3
    return-object p0
.end method

.method protected final l(Lcom/google/protobuf/p$d;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    .line 1
    sget-object p0, Lio/sentry/android/core/internal/tombstone/b;->a:[I

    .line 2
    .line 3
    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    .line 4
    .line 5
    .line 6
    move-result p1

    .line 7
    aget p0, p0, p1

    .line 8
    .line 9
    const/4 p1, 0x0

    .line 10
    packed-switch p0, :pswitch_data_0

    .line 11
    .line 12
    .line 13
    new-instance p0, Ljava/lang/UnsupportedOperationException;

    .line 14
    .line 15
    invoke-direct {p0}, Ljava/lang/UnsupportedOperationException;-><init>()V

    .line 16
    .line 17
    .line 18
    throw p0

    .line 19
    :pswitch_0
    return-object p1

    .line 20
    :pswitch_1
    const/4 p0, 0x1

    .line 21
    invoke-static {p0}, Ljava/lang/Byte;->valueOf(B)Ljava/lang/Byte;

    .line 22
    .line 23
    .line 24
    move-result-object p0

    .line 25
    return-object p0

    .line 26
    :pswitch_2
    sget-object p0, Lio/sentry/android/core/internal/tombstone/l;->s:Lcom/google/protobuf/L;

    .line 27
    .line 28
    if-nez p0, :cond_1

    .line 29
    .line 30
    const-class p1, Lio/sentry/android/core/internal/tombstone/l;

    .line 31
    .line 32
    monitor-enter p1

    .line 33
    :try_start_0
    sget-object p0, Lio/sentry/android/core/internal/tombstone/l;->s:Lcom/google/protobuf/L;

    .line 34
    .line 35
    if-nez p0, :cond_0

    .line 36
    .line 37
    new-instance p0, Lcom/google/protobuf/p$b;

    .line 38
    .line 39
    sget-object p2, Lio/sentry/android/core/internal/tombstone/l;->r:Lio/sentry/android/core/internal/tombstone/l;

    .line 40
    .line 41
    invoke-direct {p0, p2}, Lcom/google/protobuf/p$b;-><init>(Lcom/google/protobuf/p;)V

    .line 42
    .line 43
    .line 44
    sput-object p0, Lio/sentry/android/core/internal/tombstone/l;->s:Lcom/google/protobuf/L;

    .line 45
    .line 46
    goto :goto_0

    .line 47
    :catchall_0
    move-exception v0

    .line 48
    move-object p0, v0

    .line 49
    goto :goto_1

    .line 50
    :cond_0
    :goto_0
    monitor-exit p1

    .line 51
    return-object p0

    .line 52
    :goto_1
    monitor-exit p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 53
    throw p0

    .line 54
    :cond_1
    return-object p0

    .line 55
    :pswitch_3
    sget-object p0, Lio/sentry/android/core/internal/tombstone/l;->r:Lio/sentry/android/core/internal/tombstone/l;

    .line 56
    .line 57
    return-object p0

    .line 58
    :pswitch_4
    const-string v0, "id_"

    .line 59
    .line 60
    const-string v1, "name_"

    .line 61
    .line 62
    const-string v2, "registers_"

    .line 63
    .line 64
    const-class v3, Lio/sentry/android/core/internal/tombstone/j;

    .line 65
    .line 66
    const-string v4, "currentBacktrace_"

    .line 67
    .line 68
    const-class v5, Lio/sentry/android/core/internal/tombstone/c;

    .line 69
    .line 70
    const-string v6, "memoryDump_"

    .line 71
    .line 72
    const-class v7, Lio/sentry/android/core/internal/tombstone/h;

    .line 73
    .line 74
    const-string v8, "taggedAddrCtrl_"

    .line 75
    .line 76
    const-string v9, "backtraceNote_"

    .line 77
    .line 78
    const-string v10, "pacEnabledKeys_"

    .line 79
    .line 80
    const-string v11, "unreadableElfFiles_"

    .line 81
    .line 82
    filled-new-array/range {v0 .. v11}, [Ljava/lang/Object;

    .line 83
    .line 84
    .line 85
    move-result-object p0

    .line 86
    const-string p1, "\u0000\t\u0000\u0000\u0001\t\t\u0000\u0005\u0000\u0001\u0004\u0002\u0208\u0003\u001b\u0004\u001b\u0005\u001b\u0006\u0002\u0007\u021a\u0008\u0002\t\u021a"

    .line 87
    .line 88
    sget-object p2, Lio/sentry/android/core/internal/tombstone/l;->r:Lio/sentry/android/core/internal/tombstone/l;

    .line 89
    .line 90
    invoke-static {p2, p1, p0}, Lcom/google/protobuf/p;->y(Lcom/google/protobuf/D;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/Object;

    .line 91
    .line 92
    .line 93
    move-result-object p0

    .line 94
    return-object p0

    .line 95
    :pswitch_5
    new-instance p0, Lio/sentry/android/core/internal/tombstone/l$a;

    .line 96
    .line 97
    invoke-direct {p0, p1}, Lio/sentry/android/core/internal/tombstone/l$a;-><init>(Lio/sentry/android/core/internal/tombstone/b;)V

    .line 98
    .line 99
    .line 100
    return-object p0

    .line 101
    :pswitch_6
    new-instance p0, Lio/sentry/android/core/internal/tombstone/l;

    .line 102
    .line 103
    invoke-direct {p0}, Lio/sentry/android/core/internal/tombstone/l;-><init>()V

    .line 104
    .line 105
    .line 106
    return-object p0

    .line 107
    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
