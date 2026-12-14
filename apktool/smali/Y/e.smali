.class public final LY/e;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final a:LY/e;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LY/e;

    .line 2
    .line 3
    invoke-direct {v0}, LY/e;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LY/e;->a:LY/e;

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
.method public final a(LU/E;LV/b;Ljava/util/List;LP9/O;)LU/i;
    .locals 1

    .line 1
    const-string p0, "storage"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "migrations"

    .line 7
    .line 8
    invoke-static {p3, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string p0, "scope"

    .line 12
    .line 13
    invoke-static {p4, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance p0, LY/d;

    .line 17
    .line 18
    sget-object v0, LU/j;->a:LU/j;

    .line 19
    .line 20
    invoke-virtual {v0, p1, p2, p3, p4}, LU/j;->a(LU/E;LV/b;Ljava/util/List;LP9/O;)LU/i;

    .line 21
    .line 22
    .line 23
    move-result-object p1

    .line 24
    invoke-direct {p0, p1}, LY/d;-><init>(LU/i;)V

    .line 25
    .line 26
    .line 27
    return-object p0
.end method

.method public final b(LV/b;Ljava/util/List;LP9/O;Lkotlin/jvm/functions/Function0;)LU/i;
    .locals 7

    .line 1
    const-string v0, "migrations"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string v0, "scope"

    .line 7
    .line 8
    invoke-static {p3, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    const-string v0, "produceFile"

    .line 12
    .line 13
    invoke-static {p4, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 14
    .line 15
    .line 16
    new-instance v1, LU/o;

    .line 17
    .line 18
    sget-object v2, LY/h;->a:LY/h;

    .line 19
    .line 20
    new-instance v4, LY/e$a;

    .line 21
    .line 22
    invoke-direct {v4, p4}, LY/e$a;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 23
    .line 24
    .line 25
    const/4 v5, 0x2

    .line 26
    const/4 v6, 0x0

    .line 27
    const/4 v3, 0x0

    .line 28
    invoke-direct/range {v1 .. v6}, LU/o;-><init>(LU/A;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 29
    .line 30
    .line 31
    invoke-virtual {p0, v1, p1, p2, p3}, LY/e;->a(LU/E;LV/b;Ljava/util/List;LP9/O;)LU/i;

    .line 32
    .line 33
    .line 34
    move-result-object p0

    .line 35
    new-instance p1, LY/d;

    .line 36
    .line 37
    invoke-direct {p1, p0}, LY/d;-><init>(LU/i;)V

    .line 38
    .line 39
    .line 40
    return-object p1
.end method
