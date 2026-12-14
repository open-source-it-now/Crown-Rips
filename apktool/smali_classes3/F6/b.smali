.class public final LF6/b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final a:LF6/b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LF6/b;

    .line 2
    .line 3
    invoke-direct {v0}, LF6/b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LF6/b;->a:LF6/b;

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
.method public final a(Ljava/lang/String;)LF6/a;
    .locals 0

    .line 1
    const-string p0, "category"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, LF6/g;

    .line 7
    .line 8
    invoke-direct {p0, p1}, LF6/g;-><init>(Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-object p0
.end method

.method public final b(Ljava/io/File;Ljava/lang/String;)LF6/a;
    .locals 0

    .line 1
    const-string p0, "filesDirectory"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    const-string p0, "category"

    .line 7
    .line 8
    invoke-static {p2, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    .line 10
    .line 11
    new-instance p0, LF6/m;

    .line 12
    .line 13
    invoke-direct {p0, p2, p1}, LF6/m;-><init>(Ljava/lang/String;Ljava/io/File;)V

    .line 14
    .line 15
    .line 16
    return-object p0
.end method
