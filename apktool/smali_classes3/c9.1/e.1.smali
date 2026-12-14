.class final Lc9/e;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements LM8/c;


# static fields
.field public static final a:Lc9/e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lc9/e;

    .line 2
    .line 3
    invoke-direct {v0}, Lc9/e;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lc9/e;->a:Lc9/e;

    .line 7
    .line 8
    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    return-void
.end method

.method private final b()Ljava/lang/Void;
    .locals 1

    .line 1
    new-instance p0, Ljava/lang/IllegalStateException;

    .line 2
    .line 3
    const-string v0, "No methods should be called on this descriptor. Only its presence matters"

    .line 4
    .line 5
    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    throw p0
.end method


# virtual methods
.method public a()Ljava/util/Map;
    .locals 0

    .line 1
    invoke-direct {p0}, Lc9/e;->b()Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    new-instance p0, Ll8/d;

    .line 5
    .line 6
    invoke-direct {p0}, Ll8/d;-><init>()V

    .line 7
    .line 8
    .line 9
    throw p0
.end method

.method public d()Lk9/c;
    .locals 0

    .line 1
    invoke-static {p0}, LM8/c$a;->a(LM8/c;)Lk9/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method public getType()LC9/S;
    .locals 0

    .line 1
    invoke-direct {p0}, Lc9/e;->b()Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    new-instance p0, Ll8/d;

    .line 5
    .line 6
    invoke-direct {p0}, Ll8/d;-><init>()V

    .line 7
    .line 8
    .line 9
    throw p0
.end method

.method public j()LL8/h0;
    .locals 0

    .line 1
    invoke-direct {p0}, Lc9/e;->b()Ljava/lang/Void;

    .line 2
    .line 3
    .line 4
    new-instance p0, Ll8/d;

    .line 5
    .line 6
    invoke-direct {p0}, Ll8/d;-><init>()V

    .line 7
    .line 8
    .line 9
    throw p0
.end method

.method public toString()Ljava/lang/String;
    .locals 0

    .line 1
    const-string p0, "[EnhancedType]"

    .line 2
    .line 3
    return-object p0
.end method
