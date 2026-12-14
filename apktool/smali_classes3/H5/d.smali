.class public final LH5/d;
.super LH5/f;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field private static final c:LH5/d;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, LH5/d;

    .line 2
    .line 3
    invoke-direct {v0}, LH5/d;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LH5/d;->c:LH5/d;

    .line 7
    .line 8
    sget-object v1, LH5/f;->b:[Ljava/lang/StackTraceElement;

    .line 9
    .line 10
    invoke-virtual {v0, v1}, Ljava/lang/Throwable;->setStackTrace([Ljava/lang/StackTraceElement;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, LH5/f;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method public static a()LH5/d;
    .locals 1

    .line 1
    sget-boolean v0, LH5/f;->a:Z

    .line 2
    .line 3
    if-eqz v0, :cond_0

    .line 4
    .line 5
    new-instance v0, LH5/d;

    .line 6
    .line 7
    invoke-direct {v0}, LH5/d;-><init>()V

    .line 8
    .line 9
    .line 10
    return-object v0

    .line 11
    :cond_0
    sget-object v0, LH5/d;->c:LH5/d;

    .line 12
    .line 13
    return-object v0
.end method
