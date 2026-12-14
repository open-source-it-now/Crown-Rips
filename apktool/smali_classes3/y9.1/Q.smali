.class public abstract Ly9/Q;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# static fields
.field public static final a:Lk9/c;

.field public static final b:Lk9/a;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Lk9/c;

    .line 2
    .line 3
    const-string v1, "kotlin.suspend"

    .line 4
    .line 5
    invoke-direct {v0, v1}, Lk9/c;-><init>(Ljava/lang/String;)V

    .line 6
    .line 7
    .line 8
    sput-object v0, Ly9/Q;->a:Lk9/c;

    .line 9
    .line 10
    new-instance v0, Lk9/a;

    .line 11
    .line 12
    sget-object v1, LI8/o;->A:Lk9/c;

    .line 13
    .line 14
    const-string v2, "suspend"

    .line 15
    .line 16
    invoke-static {v2}, Lk9/f;->f(Ljava/lang/String;)Lk9/f;

    .line 17
    .line 18
    .line 19
    move-result-object v2

    .line 20
    const-string v3, "identifier(...)"

    .line 21
    .line 22
    invoke-static {v2, v3}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullExpressionValue(Ljava/lang/Object;Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    invoke-direct {v0, v1, v2}, Lk9/a;-><init>(Lk9/c;Lk9/f;)V

    .line 26
    .line 27
    .line 28
    sput-object v0, Ly9/Q;->b:Lk9/a;

    .line 29
    .line 30
    return-void
.end method
