.class public final Lw4/b;
.super Ljava/lang/Object;
.source "r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lw4/b$a;,
        Lw4/b$b;,
        Lw4/b$c;
    }
.end annotation


# static fields
.field public static final a:Lw4/b;

.field public static b:Z


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Lw4/b;

    .line 2
    .line 3
    invoke-direct {v0}, Lw4/b;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, Lw4/b;->a:Lw4/b;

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

.method public static final a(JLjava/lang/String;)Lw4/b$a;
    .locals 1

    .line 1
    const-string v0, "sectionName"

    .line 2
    .line 3
    invoke-static {p2, v0}, Lkotlin/jvm/internal/Intrinsics;->checkNotNullParameter(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    .line 5
    .line 6
    new-instance v0, Lw4/b$c;

    .line 7
    .line 8
    invoke-direct {v0, p0, p1, p2}, Lw4/b$c;-><init>(JLjava/lang/String;)V

    .line 9
    .line 10
    .line 11
    return-object v0
.end method

.method public static final b(J)Lw4/b$a;
    .locals 1

    .line 1
    new-instance v0, Lw4/b$b;

    .line 2
    .line 3
    invoke-direct {v0, p0, p1}, Lw4/b$b;-><init>(J)V

    .line 4
    .line 5
    .line 6
    return-object v0
.end method
