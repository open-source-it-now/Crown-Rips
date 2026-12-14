.class public final LU/j;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final a:LU/j;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LU/j;

    .line 2
    .line 3
    invoke-direct {v0}, LU/j;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LU/j;->a:LU/j;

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
    .locals 0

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
    if-eqz p2, :cond_0

    .line 17
    .line 18
    goto :goto_0

    .line 19
    :cond_0
    new-instance p2, LV/a;

    .line 20
    .line 21
    invoke-direct {p2}, LV/a;-><init>()V

    .line 22
    .line 23
    .line 24
    :goto_0
    sget-object p0, LU/h;->a:LU/h$a;

    .line 25
    .line 26
    invoke-virtual {p0, p3}, LU/h$a;->b(Ljava/util/List;)Lkotlin/jvm/functions/Function2;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    invoke-static {p0}, Lkotlin/collections/CollectionsKt;->e(Ljava/lang/Object;)Ljava/util/List;

    .line 31
    .line 32
    .line 33
    move-result-object p0

    .line 34
    new-instance p3, LU/k;

    .line 35
    .line 36
    invoke-direct {p3, p1, p0, p2, p4}, LU/k;-><init>(LU/E;Ljava/util/List;LU/e;LP9/O;)V

    .line 37
    .line 38
    .line 39
    return-object p3
.end method
