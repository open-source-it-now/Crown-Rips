.class public final LQ8/l;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"

# interfaces
.implements La9/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LQ8/l$a;
    }
.end annotation


# static fields
.field public static final a:LQ8/l;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LQ8/l;

    .line 2
    .line 3
    invoke-direct {v0}, LQ8/l;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LQ8/l;->a:LQ8/l;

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
.method public a(Lb9/l;)La9/a;
    .locals 0

    .line 1
    const-string p0, "javaElement"

    .line 2
    .line 3
    invoke-static {p1, p0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance p0, LQ8/l$a;

    .line 7
    .line 8
    check-cast p1, LR8/u;

    .line 9
    .line 10
    invoke-direct {p0, p1}, LQ8/l$a;-><init>(LR8/u;)V

    .line 11
    .line 12
    .line 13
    return-object p0
.end method
