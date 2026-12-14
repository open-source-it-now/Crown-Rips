.class public final Lt9/f$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lt9/f;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field static final synthetic a:Lt9/f$a;

.field private static final b:Lt9/a;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lt9/f$a;

    .line 2
    .line 3
    invoke-direct {v0}, Lt9/f$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lt9/f$a;->a:Lt9/f$a;

    .line 7
    .line 8
    new-instance v0, Lt9/a;

    .line 9
    .line 10
    invoke-static {}, Lkotlin/collections/CollectionsKt;->m()Ljava/util/List;

    .line 11
    .line 12
    .line 13
    move-result-object v1

    .line 14
    invoke-direct {v0, v1}, Lt9/a;-><init>(Ljava/util/List;)V

    .line 15
    .line 16
    .line 17
    sput-object v0, Lt9/f$a;->b:Lt9/a;

    .line 18
    .line 19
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
.method public final a()Lt9/a;
    .locals 0

    .line 1
    sget-object p0, Lt9/f$a;->b:Lt9/a;

    .line 2
    .line 3
    return-object p0
.end method
