.class public LM2/a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# instance fields
.field private final a:LM1/a$c;


# direct methods
.method public constructor <init>(LO2/a;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    new-instance v0, LM2/a$a;

    .line 5
    .line 6
    invoke-direct {v0, p0, p1}, LM2/a$a;-><init>(LM2/a;LO2/a;)V

    .line 7
    .line 8
    .line 9
    iput-object v0, p0, LM2/a;->a:LM1/a$c;

    .line 10
    .line 11
    return-void
.end method

.method static bridge synthetic a(Ljava/lang/Throwable;)Ljava/lang/String;
    .locals 0

    .line 1
    invoke-static {p0}, LM2/a;->d(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static d(Ljava/lang/Throwable;)Ljava/lang/String;
    .locals 0

    .line 1
    if-nez p0, :cond_0

    .line 2
    .line 3
    const-string p0, ""

    .line 4
    .line 5
    return-object p0

    .line 6
    :cond_0
    invoke-static {p0}, Landroid/util/Log;->getStackTraceString(Ljava/lang/Throwable;)Ljava/lang/String;

    .line 7
    .line 8
    .line 9
    move-result-object p0

    .line 10
    return-object p0
.end method


# virtual methods
.method public b(Ljava/io/Closeable;)LM1/a;
    .locals 0

    .line 1
    iget-object p0, p0, LM2/a;->a:LM1/a$c;

    .line 2
    .line 3
    invoke-static {p1, p0}, LM1/a;->Y0(Ljava/io/Closeable;LM1/a$c;)LM1/a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method

.method public c(Ljava/lang/Object;LM1/h;)LM1/a;
    .locals 0

    .line 1
    iget-object p0, p0, LM2/a;->a:LM1/a$c;

    .line 2
    .line 3
    invoke-static {p1, p2, p0}, LM1/a;->g1(Ljava/lang/Object;LM1/h;LM1/a$c;)LM1/a;

    .line 4
    .line 5
    .line 6
    move-result-object p0

    .line 7
    return-object p0
.end method
