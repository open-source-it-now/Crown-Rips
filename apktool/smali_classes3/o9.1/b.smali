.class final Lo9/b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements Lo9/u;


# static fields
.field public static final a:Lo9/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lo9/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lo9/b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lo9/b;->a:Lo9/b;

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


# virtual methods
.method public a(LL8/H;)LL8/e;
    .locals 0

    .line 1
    const-string p0, "moduleDescriptor"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    sget-object p0, Lk9/i;->a:Lk9/i;

    .line 7
    .line 8
    invoke-virtual {p0}, Lk9/i;->i()Lk9/b;

    .line 9
    .line 10
    .line 11
    move-result-object p0

    .line 12
    invoke-static {p1, p0}, LL8/y;->b(LL8/H;Lk9/b;)LL8/e;

    .line 13
    .line 14
    .line 15
    move-result-object p0

    .line 16
    return-object p0
.end method
