.class public final LE0/c$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LE0/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field static final synthetic a:LE0/c$a;

.field private static b:Lkotlin/jvm/functions/Function1;

.field private static final c:LE0/d;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, LE0/c$a;

    .line 2
    .line 3
    invoke-direct {v0}, LE0/c$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LE0/c$a;->a:LE0/c$a;

    .line 7
    .line 8
    new-instance v0, LE0/b;

    .line 9
    .line 10
    invoke-direct {v0}, LE0/b;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LE0/c$a;->b:Lkotlin/jvm/functions/Function1;

    .line 14
    .line 15
    new-instance v0, LE0/d;

    .line 16
    .line 17
    const/4 v1, 0x0

    .line 18
    const/4 v2, 0x1

    .line 19
    invoke-direct {v0, v1, v2, v1}, LE0/d;-><init>(LF0/g;ILkotlin/jvm/internal/DefaultConstructorMarker;)V

    .line 20
    .line 21
    .line 22
    sput-object v0, LE0/c$a;->c:LE0/d;

    .line 23
    .line 24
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

.method public static synthetic a(LE0/c;)LE0/c;
    .locals 0

    .line 1
    invoke-static {p0}, LE0/c$a;->b(LE0/c;)LE0/c;

    .line 2
    .line 3
    .line 4
    move-result-object p0

    .line 5
    return-object p0
.end method

.method private static final b(LE0/c;)LE0/c;
    .locals 1

    .line 1
    const-string v0, "it"

    .line 2
    .line 3
    invoke-static {p0, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    return-object p0
.end method


# virtual methods
.method public final c()LE0/c;
    .locals 1

    .line 1
    sget-object p0, LE0/c$a;->b:Lkotlin/jvm/functions/Function1;

    .line 2
    .line 3
    sget-object v0, LE0/c$a;->c:LE0/d;

    .line 4
    .line 5
    invoke-interface {p0, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    .line 7
    .line 8
    move-result-object p0

    .line 9
    check-cast p0, LE0/c;

    .line 10
    .line 11
    return-object p0
.end method
