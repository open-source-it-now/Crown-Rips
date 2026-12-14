.class public final LP8/c;
.super LL8/x0;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final c:LP8/c;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LP8/c;

    .line 2
    .line 3
    invoke-direct {v0}, LP8/c;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LP8/c;->c:LP8/c;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 2

    .line 1
    const-string v0, "protected_static"

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    invoke-direct {p0, v0, v1}, LL8/x0;-><init>(Ljava/lang/String;Z)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public b()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "protected/*protected static*/"

    .line 2
    .line 3
    return-object p0
.end method

.method public d()LL8/x0;
    .locals 0

    .line 1
    sget-object p0, LL8/w0$g;->c:LL8/w0$g;

    .line 2
    .line 3
    return-object p0
.end method
