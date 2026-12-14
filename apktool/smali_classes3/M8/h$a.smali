.class public final LM8/h$a;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LM8/h;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# static fields
.field static final synthetic a:LM8/h$a;

.field private static final b:LM8/h;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LM8/h$a;

    .line 2
    .line 3
    invoke-direct {v0}, LM8/h$a;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LM8/h$a;->a:LM8/h$a;

    .line 7
    .line 8
    new-instance v0, LM8/h$a$a;

    .line 9
    .line 10
    invoke-direct {v0}, LM8/h$a$a;-><init>()V

    .line 11
    .line 12
    .line 13
    sput-object v0, LM8/h$a;->b:LM8/h;

    .line 14
    .line 15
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
.method public final a(Ljava/util/List;)LM8/h;
    .locals 0

    .line 1
    const-string p0, "annotations"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    invoke-interface {p1}, Ljava/util/List;->isEmpty()Z

    .line 7
    .line 8
    .line 9
    move-result p0

    .line 10
    if-eqz p0, :cond_0

    .line 11
    .line 12
    sget-object p0, LM8/h$a;->b:LM8/h;

    .line 13
    .line 14
    return-object p0

    .line 15
    :cond_0
    new-instance p0, LM8/i;

    .line 16
    .line 17
    invoke-direct {p0, p1}, LM8/i;-><init>(Ljava/util/List;)V

    .line 18
    .line 19
    .line 20
    return-object p0
.end method

.method public final b()LM8/h;
    .locals 0

    .line 1
    sget-object p0, LM8/h$a;->b:LM8/h;

    .line 2
    .line 3
    return-object p0
.end method
