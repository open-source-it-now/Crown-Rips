.class public abstract LX9/f;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field private static final a:Lx8/n;

.field private static final b:LU9/E;

.field private static final c:LU9/E;

.field private static final d:LU9/E;

.field private static final e:LU9/E;

.field private static final f:LU9/E;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, LX9/f$a;->a:LX9/f$a;

    .line 2
    .line 3
    sput-object v0, LX9/f;->a:Lx8/n;

    .line 4
    .line 5
    new-instance v0, LU9/E;

    .line 6
    .line 7
    const-string v1, "STATE_REG"

    .line 8
    .line 9
    invoke-direct {v0, v1}, LU9/E;-><init>(Ljava/lang/String;)V

    .line 10
    .line 11
    .line 12
    sput-object v0, LX9/f;->b:LU9/E;

    .line 13
    .line 14
    new-instance v0, LU9/E;

    .line 15
    .line 16
    const-string v1, "STATE_COMPLETED"

    .line 17
    .line 18
    invoke-direct {v0, v1}, LU9/E;-><init>(Ljava/lang/String;)V

    .line 19
    .line 20
    .line 21
    sput-object v0, LX9/f;->c:LU9/E;

    .line 22
    .line 23
    new-instance v0, LU9/E;

    .line 24
    .line 25
    const-string v1, "STATE_CANCELLED"

    .line 26
    .line 27
    invoke-direct {v0, v1}, LU9/E;-><init>(Ljava/lang/String;)V

    .line 28
    .line 29
    .line 30
    sput-object v0, LX9/f;->d:LU9/E;

    .line 31
    .line 32
    new-instance v0, LU9/E;

    .line 33
    .line 34
    const-string v1, "NO_RESULT"

    .line 35
    .line 36
    invoke-direct {v0, v1}, LU9/E;-><init>(Ljava/lang/String;)V

    .line 37
    .line 38
    .line 39
    sput-object v0, LX9/f;->e:LU9/E;

    .line 40
    .line 41
    new-instance v0, LU9/E;

    .line 42
    .line 43
    const-string v1, "PARAM_CLAUSE_0"

    .line 44
    .line 45
    invoke-direct {v0, v1}, LU9/E;-><init>(Ljava/lang/String;)V

    .line 46
    .line 47
    .line 48
    sput-object v0, LX9/f;->f:LU9/E;

    .line 49
    .line 50
    return-void
.end method

.method public static final synthetic a()Lx8/n;
    .locals 1

    .line 1
    sget-object v0, LX9/f;->a:Lx8/n;

    .line 2
    .line 3
    return-object v0
.end method
