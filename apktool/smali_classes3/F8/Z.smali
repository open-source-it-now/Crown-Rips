.class LF8/Z;
.super Ljava/lang/Object;

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# static fields
.field public static final a:LF8/Z;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LF8/Z;

    .line 2
    .line 3
    invoke-direct {v0}, LF8/Z;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LF8/Z;->a:LF8/Z;

    .line 7
    .line 8
    return-void
.end method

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
.method public invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LL8/u;

    .line 2
    .line 3
    check-cast p2, LL8/u;

    .line 4
    .line 5
    invoke-static {p1, p2}, LF8/d0;->o(LL8/u;LL8/u;)I

    .line 6
    .line 7
    .line 8
    move-result p0

    .line 9
    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 10
    .line 11
    .line 12
    move-result-object p0

    .line 13
    return-object p0
.end method
